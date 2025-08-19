package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("tools_ai_creation_aigc_save_path_fix")
/* loaded from: classes2.dex */
public final class AIBugfixSavePathLost {

    @Group(isDefault = true, value = "开启")
    public static final boolean DEFAULT = true;

    @Group("关闭")
    public static final boolean DISABLE = false;
    public static final AIBugfixSavePathLost INSTANCE = new AIBugfixSavePathLost();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(529));

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
