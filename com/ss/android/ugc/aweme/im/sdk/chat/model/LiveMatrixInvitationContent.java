package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0FEA;
import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LiveMatrixInvitationContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("body_text")
    public String body;

    @SerializedName("hint")
    public String hint;

    @SerializedName("invite_token")
    public String inviteToken;

    @SerializedName("push_detail")
    public String pushDetail;

    @JvmStatic
    public static final LiveMatrixInvitationContent obtain(String str, String str2) {
        return Companion.obtain(str, str2);
    }

    public final String getBody() {
        return this.body;
    }

    public final String getHint() {
        return this.hint;
    }

    public final String getInviteToken() {
        return this.inviteToken;
    }

    public final String getPushDetail() {
        return this.pushDetail;
    }

    public final void setBody(String str) {
        this.body = str;
    }

    public final void setHint(String str) {
        this.hint = str;
    }

    public final void setInviteToken(String str) {
        this.inviteToken = str;
    }

    public final void setPushDetail(String str) {
        this.pushDetail = str;
    }

    public static final class Companion {
        @JvmStatic
        public final LiveMatrixInvitationContent obtain(String bodyText, String inviteToken) {
            Intrinsics.checkNotNullParameter(bodyText, "bodyText");
            Intrinsics.checkNotNullParameter(inviteToken, "inviteToken");
            LiveMatrixInvitationContent liveMatrixInvitationContent = new LiveMatrixInvitationContent();
            liveMatrixInvitationContent.type = 11900;
            liveMatrixInvitationContent.setBody(bodyText);
            liveMatrixInvitationContent.setInviteToken(inviteToken);
            liveMatrixInvitationContent.setPushDetail(C0FEA.LIZ(R.string.__res_0x7f1143db));
            liveMatrixInvitationContent.setHint(bodyText);
            return liveMatrixInvitationContent;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        String str2 = this.hint;
        if (str2 == null) {
            return "";
        }
        return str2;
    }
}
