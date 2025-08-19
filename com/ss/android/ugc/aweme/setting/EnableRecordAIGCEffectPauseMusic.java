package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("enable_dyeh_ai_real_camera_native_loading_view_pause_music")
/* loaded from: classes9.dex */
public final class EnableRecordAIGCEffectPauseMusic {

    @Group(isDefault = true, value = "关闭")
    public static final boolean DEFAULT = false;

    @Group("开启")
    public static final boolean ENABLE = true;
    public static final EnableRecordAIGCEffectPauseMusic INSTANCE = new EnableRecordAIGCEffectPauseMusic();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(448));

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
