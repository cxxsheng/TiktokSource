package com.ss.android.ugc.aweme.trade.goods.container;

import X.C1908480zed;
import X.C1914680zod;
import X.C1916760zrz;
import X.C1916780zs1;
import X.C20802816Lv;
import X.InterfaceC1908500zef;
import X.InterfaceC1916740zrx;
import X.InterfaceC1918100zu9;
import X.InterfaceC20812616Pp;
import Y.AConsumerS124S0100000_37;
import Y.AFunctionS469S0100000_37;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GoodsDetailIDitoApiRequestBizWrapper implements InterfaceC1908500zef {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final InterfaceC1916740zrx LIZ;
    public final InterfaceC20812616Pp LIZIZ;
    public final InterfaceC1918100zu9 LIZJ;
    public final Function0<Map<String, String>> LIZLLL;
    public final C20802816Lv LJ;
    public final Function1<DitoPage, Unit> LJFF;
    public final Function1<Throwable, Unit> LJI;
    public final C1916760zrz LJII;

    @Override // X.InterfaceC1908500zef
    public final Observable<C1914680zod> LIZ(C1908480zed requestData) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        C1916780zs1 c1916780zs1 = new C1916780zs1();
        Observable<C1914680zod> observableDoOnError = this.LIZ.LIZ(this.LIZJ, requestData, this.LIZLLL, c1916780zs1, this.LJII).doOnNext(new AConsumerS124S0100000_37((Function1) new ALambdaS510S0200000_37(this, c1916780zs1, 92), 51)).map(new AFunctionS469S0100000_37((Function1) new ALambdaS921S0100000_37(this, 588), 14)).doOnError(new AConsumerS124S0100000_37((Function1) new ALambdaS510S0200000_37(this, c1916780zs1, 93), 51));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GoodsDetailIDitoApiRequestBizWrapper(InterfaceC1916740zrx requestProvider, InterfaceC20812616Pp trackManagerProvider, InterfaceC1918100zu9 context, Function0<? extends Map<String, String>> defaultParamsBuilder, C20802816Lv containerViewModel, Function1<? super DitoPage, Unit> sourceDitoPageGetCallback, Function1<? super Throwable, Unit> sourceDitoPageGetErrorCallback, C1916760zrz c1916760zrz) {
        Intrinsics.checkNotNullParameter(requestProvider, "requestProvider");
        Intrinsics.checkNotNullParameter(trackManagerProvider, "trackManagerProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(defaultParamsBuilder, "defaultParamsBuilder");
        Intrinsics.checkNotNullParameter(containerViewModel, "containerViewModel");
        Intrinsics.checkNotNullParameter(sourceDitoPageGetCallback, "sourceDitoPageGetCallback");
        Intrinsics.checkNotNullParameter(sourceDitoPageGetErrorCallback, "sourceDitoPageGetErrorCallback");
        this.LIZ = requestProvider;
        this.LIZIZ = trackManagerProvider;
        this.LIZJ = context;
        this.LIZLLL = defaultParamsBuilder;
        this.LJ = containerViewModel;
        this.LJFF = sourceDitoPageGetCallback;
        this.LJI = sourceDitoPageGetErrorCallback;
        this.LJII = c1916760zrz;
    }
}
