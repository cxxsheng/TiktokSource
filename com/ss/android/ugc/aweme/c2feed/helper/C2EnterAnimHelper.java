package com.ss.android.ugc.aweme.c2feed.helper;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

/* loaded from: classes24.dex */
public final class C2EnterAnimHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(170));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(82));

    public static void LIZ(FragmentActivity fragmentActivity) {
        ICleanModeService iCleanModeService = (ICleanModeService) LIZ.getValue();
        if (iCleanModeService != null) {
            iCleanModeService.toggleCleanMode(fragmentActivity, "homepage_hot", ((CleanModeCommand) LIZIZ.getValue()).LJ());
        }
    }
}
