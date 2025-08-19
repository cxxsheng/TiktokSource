package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("enable_dyeh_ai_real_camera_loading_unify")
/* loaded from: classes9.dex */
public final class EnableUnifyRecordAIGCEffectLoading {

    @Group("关闭")
    public static final boolean DEFAULT = false;

    @Group(isDefault = true, value = "开启")
    public static final boolean ENABLE = true;
    public static final EnableUnifyRecordAIGCEffectLoading INSTANCE = new EnableUnifyRecordAIGCEffectLoading();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(449));

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
