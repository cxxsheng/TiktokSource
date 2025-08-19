package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("mob_aigc_file_delete_exp")
/* loaded from: classes2.dex */
public final class MobAigcFileDeleteExp {

    @Group("关闭")
    public static final boolean DISABLE = false;
    public static final MobAigcFileDeleteExp INSTANCE = new MobAigcFileDeleteExp();

    @Group(isDefault = true, value = "开启")
    public static final boolean ENABLE = true;
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(543));

    public final boolean getDISABLE() {
        return DISABLE;
    }

    public final boolean getENABLE() {
        return ENABLE;
    }

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
