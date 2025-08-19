package com.ss.android.ugc.aweme.homepage.tab.top;

import X.C1BV7;
import android.view.View;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public interface ISpecialContentViewModify {
    public static final Companion LIZ = Companion.LIZ;

    /* renamed from: com.ss.android.ugc.aweme.homepage.tab.top.ISpecialContentViewModify$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$resetIndicatorAlpha(ISpecialContentViewModify iSpecialContentViewModify, C1BV7 iTopTopViewManager, View indicator, View specialIndicator, View normalIndicator) {
            Intrinsics.checkNotNullParameter(iTopTopViewManager, "iTopTopViewManager");
            Intrinsics.checkNotNullParameter(indicator, "indicator");
            Intrinsics.checkNotNullParameter(specialIndicator, "specialIndicator");
            Intrinsics.checkNotNullParameter(normalIndicator, "normalIndicator");
        }
    }

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<List<ISpecialContentViewModify>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(336));
    }

    void LIZ(C1BV7 c1bv7, View view, View view2, View view3);
}
