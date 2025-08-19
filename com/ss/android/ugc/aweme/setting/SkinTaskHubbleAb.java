package com.ss.android.ugc.aweme.setting;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("skin_task_hubble_ab")
/* loaded from: classes.dex */
public final class SkinTaskHubbleAb {

    @Group(isDefault = true, value = "线上对照")
    public static final int GROUP_A = 0;

    @Group("实验组1")
    public static final int GROUP_B = 1;
    public static final SkinTaskHubbleAb INSTANCE = new SkinTaskHubbleAb();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy((SkinTaskHubbleAb$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.SkinTaskHubbleAb$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(SkinTaskHubbleAb.GROUP_A, "skin_task_hubble_ab", "com/ss/android/ugc/aweme/setting/SkinTaskHubbleAb", "ExpGroup1") != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((SkinTaskHubbleAb$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.setting.SkinTaskHubbleAb$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(SkinTaskHubbleAb.GROUP_A, "skin_task_hubble_ab", "com/ss/android/ugc/aweme/setting/SkinTaskHubbleAb", "ExpGroup1"));
        }
    });

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
