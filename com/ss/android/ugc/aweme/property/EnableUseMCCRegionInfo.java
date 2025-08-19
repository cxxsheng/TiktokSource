package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("tools_enable_use_region_info")
/* loaded from: classes.dex */
public final class EnableUseMCCRegionInfo {

    @Group(isDefault = true, value = "白名单")
    public static final int[] LIZ = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((EnableUseMCCRegionInfo$config$2) new Function0<int[]>() { // from class: com.ss.android.ugc.aweme.property.EnableUseMCCRegionInfo$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ int[] invoke() {
            return (int[]) ABManager.getInstance().getValueSafely(true, "tools_enable_use_region_info", 31744, int[].class, EnableUseMCCRegionInfo.LIZ);
        }
    });
}
