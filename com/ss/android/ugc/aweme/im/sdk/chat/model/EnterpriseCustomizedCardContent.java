package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.AbstractC575740MbJ;
import X.C1724980usf;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public final class EnterpriseCustomizedCardContent extends EnterpriseIMBaseContent {

    @SerializedName("card_id")
    public final String cardId;

    @SerializedName("templates")
    public final String templates;

    public final String getCardId() {
        return this.cardId;
    }

    public final String getTemplates() {
        return this.templates;
    }

    public EnterpriseCustomizedCardContent() {
        this(null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMBaseContent
    public AbstractC575740MbJ fromIMContent() {
        return new C1724980usf(this.templates, this.cardId);
    }

    public EnterpriseCustomizedCardContent(String str, String str2) {
        this.cardId = str;
        this.templates = str2;
    }
}
