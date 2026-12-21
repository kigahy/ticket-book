import re

documents = [
    "예매 취소는 공연 시작 24시간 전까지 가능합니다.",
    "좌석 변경은 기존 예매를 취소한 후 가능합니다.",
    "예매 내역은 마이페이지에서 확인할 수 있습니다."
]

def tokenize(text):
    return set(re.findall(r"\w+", text.lower()))

question = input("질문을 입력하세요: ")
query_tokens = tokenize(question)

ranked = sorted(
    documents,
    key=lambda doc: len(query_tokens & tokenize(doc)),
    reverse=True
)

results = [
    doc for doc in ranked
    if query_tokens & tokenize(doc)
][:2]

if results:
    context = "\n".join(results)

    prompt = f"""
    다음 문서만 근거로 답변하세요.
    근거가 부족하면 모른다고 답변하세요.

    문서: {context}
    질문: {question}
    """

    print(prompt)
else:
    print("관련 문서를 찾을 수 없습니다.")