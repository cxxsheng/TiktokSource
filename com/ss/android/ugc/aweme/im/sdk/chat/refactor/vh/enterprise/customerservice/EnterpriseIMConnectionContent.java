package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.customerservice;

import X.AbstractC575740MbJ;
import X.C1704960uMN;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMBaseContent;

/* loaded from: classes29.dex */
public final class EnterpriseIMConnectionContent extends EnterpriseIMBaseContent {

    @SerializedName("push_detail")
    public final String pushDetail;

    public final String getPushDetail() {
        return this.pushDetail;
    }

    public EnterpriseIMConnectionContent() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        String str = this.pushDetail;
        if (str == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0uMN] */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMBaseContent
    public C1704960uMN fromIMContent() {
        return new AbstractC575740MbJ() { // from class: X.0uMN
        };
    }

    public EnterpriseIMConnectionContent(String str) {
        this.pushDetail = str;
    }
}
