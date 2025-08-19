package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("tools_loki_rig_effect_config")
/* loaded from: classes17.dex */
public final class ToolsLokiRigEffectConfig {

    @Group(isDefault = true, value = "不支持")
    public static final boolean DEFAULT = false;
    public static final ToolsLokiRigEffectConfig INSTANCE = new ToolsLokiRigEffectConfig();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(839));

    @JvmStatic
    public static /* synthetic */ void getEnable$annotations() {
    }

    public static final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
