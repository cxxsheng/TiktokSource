package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("ad_anchor_channel_preload")
/* loaded from: classes13.dex */
public final class AnchorChannelPreloadExp {

    @Group(isDefault = true)
    public static final boolean DEFAULT = false;
    public static final AnchorChannelPreloadExp INSTANCE = new AnchorChannelPreloadExp();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(876));

    @JvmStatic
    public static /* synthetic */ void getEnable$annotations() {
    }

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public static final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
