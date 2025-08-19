package com.ss.android.ugc.aweme.hubble.api.service;

import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public interface IHubbleSidebarService {
    public static final Companion LIZ = Companion.LIZ;

    Class<? extends CommonPageFragment> LIZ();

    int LIZIZ();

    String LIZJ();

    int LIZLLL();

    Class<? extends CommonPageFragment> LJ();

    String LJFF();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<IHubbleSidebarService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(460));

        public static IHubbleSidebarService LIZ() {
            IHubbleSidebarService value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}
