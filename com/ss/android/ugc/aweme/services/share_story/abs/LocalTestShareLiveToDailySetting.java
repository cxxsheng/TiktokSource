package com.ss.android.ugc.aweme.services.share_story.abs;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

@ABKey("live_share_to_daily_add_enter_from_merge")
/* loaded from: classes5.dex */
public final class LocalTestShareLiveToDailySetting {
    public static final LocalTestShareLiveToDailySetting INSTANCE = new LocalTestShareLiveToDailySetting();

    @Group(isDefault = true)
    public static final boolean DEFAULT = true;
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(396));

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
