package com.ss.android.ugc.aweme.im.csbbox;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.ClearCacheWhenAccountChange;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ClearCacheWhenAccountChange
@NoCache
@ABKey("hit_vital_message_config")
/* loaded from: classes40.dex */
public final class IMCSBBoxExp {

    @Group(isDefault = true, value = "线上")
    public static final int DEFAULT = 0;

    @Group("真实已读才清红点")
    public static final int VALUE_1 = 1;

    @Group("点击盒子即清红点")
    public static final int VALUE_2 = 2;
    public static final IMCSBBoxExp INSTANCE = new IMCSBBoxExp();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(671));
    public static final Lazy clickClearRead$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(670));

    @JvmStatic
    public static /* synthetic */ void getClickClearRead$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void isEnable$annotations() {
    }

    public static final boolean getClickClearRead() {
        return ((Boolean) clickClearRead$delegate.getValue()).booleanValue();
    }

    public static final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
