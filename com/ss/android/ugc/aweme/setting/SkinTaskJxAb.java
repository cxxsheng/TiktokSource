package com.ss.android.ugc.aweme.setting;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("skin_task_jx_ab")
/* loaded from: classes.dex */
public final class SkinTaskJxAb {

    @Group(isDefault = true, value = "线上对照")
    public static final int GROUP_A = 0;

    @Group(defaultIn = {4}, value = "实验组1")
    public static final int GROUP_B = 1;
    public static final SkinTaskJxAb INSTANCE = new SkinTaskJxAb();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy((SkinTaskJxAb$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.SkinTaskJxAb$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(SkinTaskJxAb.GROUP_A, "skin_task_jx_ab", "com/ss/android/ugc/aweme/setting/SkinTaskJxAb", "default") != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
