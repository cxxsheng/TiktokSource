package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey(clientExperiment = true, exposure = true, value = "new_user_use_split_db")
/* loaded from: classes17.dex */
public final class IMNewUserSplitDBExperiment {

    @Group(isDefault = true, percent = 0.25f, value = "单库", vid = "11477068")
    public static final int DISABLE = 0;

    @Group(percent = 0.25f, value = "分库分表", vid = "11477069")
    public static final int ENABLE = 1;
    public static final IMNewUserSplitDBExperiment INSTANCE = new IMNewUserSplitDBExperiment();
    public static final Lazy useSplit$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(27));
    public static final Lazy useSingle$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(26));

    @JvmStatic
    public static /* synthetic */ void getUseSingle$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getUseSplit$annotations() {
    }

    public static final boolean getUseSingle() {
        return ((Boolean) useSingle$delegate.getValue()).booleanValue();
    }

    public static final boolean getUseSplit() {
        return ((Boolean) useSplit$delegate.getValue()).booleanValue();
    }
}
