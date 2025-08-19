package com.bytedance.android.shopping.skubuy.starter;

import X.C0D14;
import com.bytedance.android.shopping.abscontainer.arch.core.starter.PageInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuBuyPageInfo extends PageInfo {
    public final String recommendInfo;

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkuBuyPageInfo(String bizCode, String sessionID, C0D14 schemaModel, String str) {
        super(bizCode, sessionID, schemaModel);
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(sessionID, "sessionID");
        Intrinsics.checkNotNullParameter(schemaModel, "schemaModel");
        this.recommendInfo = str;
    }
}
