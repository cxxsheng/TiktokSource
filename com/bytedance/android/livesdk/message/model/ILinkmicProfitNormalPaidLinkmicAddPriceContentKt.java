package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ILinkmicProfitNormalPaidLinkmicAddPriceContentKt {
    public static final String getAddPriceUserId(ILinkmicProfitNormalPaidLinkmicAddPriceContent iLinkmicProfitNormalPaidLinkmicAddPriceContent) {
        Intrinsics.checkNotNullParameter(iLinkmicProfitNormalPaidLinkmicAddPriceContent, "<this>");
        return UserIdCompat.Companion.userId(Long.valueOf(iLinkmicProfitNormalPaidLinkmicAddPriceContent.get_addPriceUserId()), iLinkmicProfitNormalPaidLinkmicAddPriceContent.get_addPriceOpenId());
    }
}
