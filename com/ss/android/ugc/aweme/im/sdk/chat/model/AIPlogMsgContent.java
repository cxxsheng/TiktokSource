package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1740710vI2;
import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemTextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemType;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AIPlogMsgContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("suggestions")
    public List<String> aiGuidanceWords;

    @SerializedName("answer_finish")
    public Boolean answerFinished;

    @SerializedName("sub_elements")
    public List<PlogElement> plogElements;

    @SerializedName("stream_id")
    public String streamId;

    @SerializedName("stream_status")
    public int streamStatus;

    @SerializedName("sub_elements_sign")
    public String subElementsSign;

    public final List<String> getAiGuidanceWords() {
        return this.aiGuidanceWords;
    }

    public final Boolean getAnswerFinished() {
        return this.answerFinished;
    }

    public final List<PlogElement> getPlogElements() {
        return this.plogElements;
    }

    public final String getStreamId() {
        return this.streamId;
    }

    public final int getStreamStatus() {
        return this.streamStatus;
    }

    public final String getSubElementsSign() {
        return this.subElementsSign;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getSearchContent() {
        return catchAllText();
    }

    private final AIPlogMsgContent getShareContent() {
        AIPlogMsgContent aIPlogMsgContent = new AIPlogMsgContent();
        aIPlogMsgContent.copyFrom(this);
        aIPlogMsgContent.type = 15500;
        aIPlogMsgContent.plogElements = this.plogElements;
        aIPlogMsgContent.subElementsSign = this.subElementsSign;
        return aIPlogMsgContent;
    }

    public final String catchAllText() {
        StringBuilder sb = new StringBuilder();
        List<PlogElement> list = this.plogElements;
        if (list != null) {
            for (PlogElement plogElement : list) {
                if (plogElement.getRealContent() instanceof PlogStreamContent) {
                    PlogItemBaseContent realContent = plogElement.getRealContent();
                    Intrinsics.checkNotNull(realContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent");
                    sb.append(((PlogStreamContent) realContent).getTextOnly());
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("plog_msg");
        sharePackageLIZ.getExtras().putSerializable("plog_content", getShareContent());
        sharePackageLIZ.getExtras().putString("enter_from", "system_share");
        sharePackageLIZ.getExtras().putString("enter_method", "system_share");
        return sharePackageLIZ;
    }

    public final void setAiGuidanceWords(List<String> list) {
        this.aiGuidanceWords = list;
    }

    public final void setAnswerFinished(Boolean bool) {
        this.answerFinished = bool;
    }

    public final void setPlogElements(List<PlogElement> list) {
        this.plogElements = list;
    }

    public final void setStreamId(String str) {
        this.streamId = str;
    }

    public final void setStreamStatus(int i) {
        this.streamStatus = i;
    }

    public final void setSubElementsSign(String str) {
        this.subElementsSign = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent getForwardContent(int i) {
        return getShareContent();
    }

    public static final class Companion {
        public final AIPlogMsgContent fromSharePackage(SharePackage sharePackage) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Serializable serializable = sharePackage.getExtras().getSerializable("plog_content");
            if (serializable instanceof AIPlogMsgContent) {
                return (AIPlogMsgContent) serializable;
            }
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent fillContent(Message message) {
        List<PlogElement> list = this.plogElements;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((PlogElement) it.next()).generalRealContent();
            }
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String generatePlogHint(boolean r8) {
        /*
            r7 = this;
            android.content.Context r5 = X.C1740710vI2.LIZJ()
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r0 = r7.plogElements
            r6 = 0
            if (r0 == 0) goto L4a
            java.util.Iterator r3 = r0.iterator()
        Ld:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L48
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement) r0
            java.lang.String r1 = r0.getType()
            com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemType r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemType.INSTANCE
            java.lang.String r0 = r0.getTEXT()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Ld
        L2a:
            com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement) r2
        L2c:
            r4 = 2131838082(0x7f114482, float:1.9309377E38)
            if (r2 == 0) goto L65
            com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBaseContent r1 = r2.getRealContent()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemTextContent
            if (r0 == 0) goto L3c
            r6 = r1
            com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemTextContent r6 = (com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemTextContent) r6
        L3c:
            java.lang.String r1 = "getString(...)"
            if (r6 != 0) goto L4c
            java.lang.String r0 = r5.getString(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
        L48:
            r2 = r6
            goto L2a
        L4a:
            r2 = r6
            goto L2c
        L4c:
            if (r8 == 0) goto L55
            java.lang.String r0 = r6.getTextOnly()
            r7.msgHint = r0
            goto L9c
        L55:
            java.lang.String r0 = r6.getText()
            if (r0 != 0) goto L62
            java.lang.String r0 = r5.getString(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        L62:
            r7.msgHint = r0
            goto L9c
        L65:
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r0 = r7.plogElements
            if (r0 == 0) goto L89
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L72:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L90
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement) r0
            boolean r0 = r0.isValid()
            if (r0 == 0) goto L72
            r3.add(r1)
            goto L72
        L89:
            java.lang.String r0 = r5.getString(r4)
            r7.msgHint = r0
            goto L9c
        L90:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L89
            java.lang.String r0 = r5.getString(r4)
            r7.msgHint = r0
        L9c:
            java.lang.String r1 = r7.msgHint
            java.lang.String r0 = "msgHint"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent.generatePlogHint(boolean):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        PlogElement plogElement;
        String string;
        PlogStreamContent plogStreamContent;
        Object next;
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (this.streamStatus == 1 && this.type == 15501 && message != null && message.getCreatedAt() + 60000 > TimeUtils.getServerTimeMillis() && !CommonExtKt.LJJJJ(message)) {
            String msgHint = contextLIZJ.getString(R.string.__res_0x7f113b1a);
            this.msgHint = msgHint;
            Intrinsics.checkNotNullExpressionValue(msgHint, "msgHint");
            return msgHint;
        }
        List<PlogElement> list = this.plogElements;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((PlogElement) next).getType(), PlogItemType.INSTANCE.getTEXT())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            plogElement = (PlogElement) next;
        } else {
            plogElement = null;
        }
        if (plogElement != null) {
            PlogItemBaseContent realContent = plogElement.getRealContent();
            if (!(realContent instanceof PlogItemTextContent) || (plogStreamContent = (PlogStreamContent) realContent) == null || (string = plogStreamContent.getTextOnly()) == null) {
                string = contextLIZJ.getString(R.string.__res_0x7f114482);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            this.msgHint = string;
        } else {
            this.msgHint = contextLIZJ.getString(R.string.__res_0x7f114482);
        }
        String msgHint2 = this.msgHint;
        Intrinsics.checkNotNullExpressionValue(msgHint2, "msgHint");
        return msgHint2;
    }
}
