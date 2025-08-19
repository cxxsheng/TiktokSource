package com.ss.android.ugc.aweme.ad.feed.turnarounds;

import X.C21396218hZ;
import X.InterfaceC21394818hL;
import X.InterfaceC21395018hN;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes40.dex */
public interface IAdTurnaroundsService {
    public static final Companion LIZ = Companion.LIZ;

    /* loaded from: classes21.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<IAdTurnaroundsService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(409));
    }

    InterfaceC21395018hN createCNYMediaPlayer();

    InterfaceC21394818hL createMoreTurnaroundsPresenter(C21396218hZ c21396218hZ);

    InterfaceC21394818hL createTurnaroundsPresenter(C21396218hZ c21396218hZ);
}
