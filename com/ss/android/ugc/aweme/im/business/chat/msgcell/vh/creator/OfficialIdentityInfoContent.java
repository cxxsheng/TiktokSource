package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator;

import X.C0MOR;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;

/* loaded from: classes6.dex */
public final class OfficialIdentityInfoContent extends BaseContent {

    @SerializedName("expression")
    public C0MOR expression;

    @SerializedName("is_high_merchant")
    public Boolean highMerchant;

    @SerializedName("intro")
    public String intro;

    @SerializedName("role")
    public String role;

    @SerializedName("role_id")
    public Integer roleId = 0;

    public final C0MOR getExpression() {
        return this.expression;
    }

    public final Boolean getHighMerchant() {
        return this.highMerchant;
    }

    public final String getIntro() {
        return this.intro;
    }

    public final String getRole() {
        return this.role;
    }

    public final Integer getRoleId() {
        return this.roleId;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b A[PHI: r0
      0x001b: PHI (r0v3 java.lang.String) = (r0v1 java.lang.String), (r0v4 java.lang.String) binds: [B:10:0x0018, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getMsgHint() {
        /*
            r2 = this;
            int r0 = r2.getType()
            java.lang.String r1 = ""
            switch(r0) {
                case 10300: goto L16;
                case 10301: goto Le;
                case 10302: goto Le;
                default: goto L9;
            }
        L9:
            java.lang.String r0 = r2.intro
            if (r0 != 0) goto L1b
            return r1
        Le:
            r0 = 2131836636(0x7f113edc, float:1.9306444E38)
            java.lang.String r1 = X.C0FEA.LIZ(r0)
            return r1
        L16:
            java.lang.String r0 = r2.intro
            if (r0 != 0) goto L1b
            return r1
        L1b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.OfficialIdentityInfoContent.getMsgHint():java.lang.String");
    }

    public final void setExpression(C0MOR c0mor) {
        this.expression = c0mor;
    }

    public final void setHighMerchant(Boolean bool) {
        this.highMerchant = bool;
    }

    public final void setIntro(String str) {
        this.intro = str;
    }

    public final void setRole(String str) {
        this.role = str;
    }

    public final void setRoleId(Integer num) {
        this.roleId = num;
    }
}
