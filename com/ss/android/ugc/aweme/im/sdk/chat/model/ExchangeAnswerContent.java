package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ExchangeAnswerContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("text")
    public String answer;

    @SerializedName("answer_req_id")
    public String answerRequestId;

    @SerializedName("answer_uuid")
    public String answerUUid;

    @SerializedName("bg_color")
    public String bgColor;

    @SerializedName("bg_id")
    public String bgId;

    @SerializedName("question")
    public String question;

    @SerializedName("request_ability")
    public Integer requestAbility;

    @JvmStatic
    public static final String generateAnswerReqId(Message message) {
        return Companion.generateAnswerReqId(message);
    }

    @JvmStatic
    public static final ExchangeAnswerContent obtainContentForShare(ExchangeAnswerContent exchangeAnswerContent) {
        return Companion.obtainContentForShare(exchangeAnswerContent);
    }

    @JvmStatic
    public static final String wrapperMessageHint(Message message, ExchangeAnswerContent exchangeAnswerContent, boolean z) {
        return Companion.wrapperMessageHint(message, exchangeAnswerContent, z);
    }

    public final String getAnswer() {
        return this.answer;
    }

    public final String getAnswerRequestId() {
        return this.answerRequestId;
    }

    public final String getAnswerUUid() {
        return this.answerUUid;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getBgId() {
        return this.bgId;
    }

    public final String getQuestion() {
        return this.question;
    }

    public final Integer getRequestAbility() {
        return this.requestAbility;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getSearchContent() {
        return String.valueOf(this.question);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        super.getMsgHint();
        String msgHint = this.msgHint;
        Intrinsics.checkNotNullExpressionValue(msgHint, "msgHint");
        return msgHint;
    }

    public final boolean isSingleAnswer() {
        if (this.type == 11801) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("exchange_answer");
        sharePackageLIZ.getExtras().putString("answer_exchange_uuid", this.answerUUid);
        return sharePackageLIZ;
    }

    public final boolean isAnswer() {
        Integer num;
        int i = this.type;
        if (i == 11801 || (i == 11800 && (num = this.requestAbility) != null && num.intValue() == 1)) {
            return true;
        }
        return false;
    }

    public final boolean isGroupAnswer() {
        Integer num;
        if (this.type == 11800 && (num = this.requestAbility) != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean isRequest() {
        if (this.type == 11800) {
            Integer num = this.requestAbility;
            if (num == null || num.intValue() != 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void setAnswer(String str) {
        this.answer = str;
    }

    public final void setAnswerRequestId(String str) {
        this.answerRequestId = str;
    }

    public final void setAnswerUUid(String str) {
        this.answerUUid = str;
    }

    public final void setBgColor(String str) {
        this.bgColor = str;
    }

    public final void setBgId(String str) {
        this.bgId = str;
    }

    public final void setQuestion(String str) {
        this.question = str;
    }

    public final void setRequestAbility(Integer num) {
        this.requestAbility = num;
    }

    public static final class Companion {
        @JvmStatic
        public final String generateAnswerReqId(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(msg.getConversationShortId());
            sb.append(':');
            sb.append(msg.getMsgId());
            return StringBuilderCache.release(sb);
        }

        @JvmStatic
        public final ExchangeAnswerContent obtainContentForShare(ExchangeAnswerContent content) {
            Intrinsics.checkNotNullParameter(content, "content");
            ExchangeAnswerContent exchangeAnswerContent = new ExchangeAnswerContent();
            exchangeAnswerContent.setQuestion(content.getQuestion());
            exchangeAnswerContent.type = 11800;
            exchangeAnswerContent.setAnswer(content.getAnswer());
            exchangeAnswerContent.setAnswerUUid(content.getAnswerUUid());
            exchangeAnswerContent.setBgColor(content.getBgColor());
            exchangeAnswerContent.setBgId(content.getBgId());
            exchangeAnswerContent.prevId = content.prevId;
            exchangeAnswerContent.rootId = content.rootId;
            return exchangeAnswerContent;
        }

        @JvmStatic
        public final String wrapperMessageHint(Message message, ExchangeAnswerContent content, boolean z) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(content, "content");
            return modifyMessageHint(message, content, z);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final java.lang.String modifyMessageHint(com.bytedance.im.core.model.Message r4, com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent r5, boolean r6) {
            /*
                r3 = this;
                boolean r0 = r5.isRequest()
                java.lang.String r2 = ""
                if (r0 == 0) goto L40
                if (r6 == 0) goto L2c
                X.0v31 r0 = X.C1731410v32.LIZ
                java.lang.String r0 = r0.LIZ()
            L10:
                if (r0 != 0) goto L64
            L12:
                if (r6 == 0) goto L2b
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                r1.append(r2)
                r0 = 58
                r1.append(r0)
                java.lang.String r0 = r5.getQuestion()
                r1.append(r0)
                java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            L2b:
                return r2
            L2c:
                boolean r0 = r4.isSelf()
                if (r0 == 0) goto L39
                X.0v31 r0 = X.C1731410v32.LIZ
                java.lang.String r0 = r0.LJ()
                goto L10
            L39:
                X.0v31 r0 = X.C1731410v32.LIZ
                java.lang.String r0 = r0.LIZJ()
                goto L10
            L40:
                boolean r0 = r5.isAnswer()
                if (r0 == 0) goto L63
                if (r6 == 0) goto L4f
                X.0v31 r0 = X.C1731410v32.LIZ
                java.lang.String r0 = r0.LIZIZ()
                goto L10
            L4f:
                boolean r0 = r4.isSelf()
                if (r0 == 0) goto L5c
                X.0v31 r0 = X.C1731410v32.LIZ
                java.lang.String r0 = r0.LJFF()
                goto L10
            L5c:
                X.0v31 r0 = X.C1731410v32.LIZ
                java.lang.String r0 = r0.LIZLLL()
                goto L10
            L63:
                r0 = r2
            L64:
                r2 = r0
                goto L12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent.Companion.modifyMessageHint(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent, boolean):java.lang.String");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgSearchContent(Message message, boolean z, boolean z2, String str, int i) {
        return getSearchContent();
    }
}
