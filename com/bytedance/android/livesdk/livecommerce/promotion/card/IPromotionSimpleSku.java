package com.bytedance.android.livesdk.livecommerce.promotion.card;

import kotlin.Pair;

/* loaded from: classes7.dex */
public interface IPromotionSimpleSku {
    Pair<String[], Long> getSelectedSkuState(String str);

    void updateSkuRestoreStateMap(String str, String[] strArr, long j);
}
