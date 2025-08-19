package com.ss.android.ugc.aweme.commerce.sdk.push;

import X.C2247031CqQ;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ShoppingMallLowerPriceContent extends BannerInfo {
    public static final C2247031CqQ Companion = new Object() { // from class: X.1CqQ
    };
    public String avatarUrl;
    public InnerPushMessage pushMessage;
    public String schema;
    public String title = "";
    public String text = "";
    public String tailText = "查看";
    public String businessType = "";
    public String keyParams = "common_mall_push_shopping_product";
    public String planParams = "default";

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getBusinessType() {
        return this.businessType;
    }

    public final String getKeyParams() {
        return this.keyParams;
    }

    public final String getPlanParams() {
        return this.planParams;
    }

    public final InnerPushMessage getPushMessage() {
        return this.pushMessage;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTailText() {
        return this.tailText;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public final void setBusinessType(String str) {
        this.businessType = str;
    }

    public final void setPushMessage(InnerPushMessage innerPushMessage) {
        this.pushMessage = innerPushMessage;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setKeyParams(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.keyParams = str;
    }

    public final void setPlanParams(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.planParams = str;
    }

    public final void setTailText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tailText = str;
    }
}
