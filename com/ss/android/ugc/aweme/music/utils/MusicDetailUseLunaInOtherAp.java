package com.ss.android.ugc.aweme.music.utils;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("use_luna_in_other_ap")
/* loaded from: classes22.dex */
public final class MusicDetailUseLunaInOtherAp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(420));

    @JvmStatic
    public static final boolean LIZ() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (appContextManager.getClientType() != 0 && appContextManager.getClientType() != 3) {
            return ((Boolean) LIZ.getValue()).booleanValue();
        }
        return true;
    }
}
