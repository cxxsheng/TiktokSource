package com.ss.android.ugc.aweme.social.familiarrecommend.tip;

import X.C19295510Uc;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public final class FamiliarRecommendTipVM extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(1003));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(1002));

    /* loaded from: classes33.dex */
    public static final class Companion {
        public static FamiliarRecommendTipVM LIZ(Fragment host) {
            Intrinsics.checkNotNullParameter(host, "host");
            if (C19295510Uc.LIZIZ(host)) {
                return (FamiliarRecommendTipVM) new ViewModelLazy(Reflection.getOrCreateKotlinClass(FamiliarRecommendTipVM.class), new ALambdaS857S0100000_26(new ALambdaS869S0100000_38(host, 752), 1169), new ALambdaS850S0100000_19(host, 579)).getValue();
            }
            return null;
        }
    }
}
