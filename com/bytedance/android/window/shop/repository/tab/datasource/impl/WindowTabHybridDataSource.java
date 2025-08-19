package com.bytedance.android.window.shop.repository.tab.datasource.impl;

import X.AbstractC611300NrZ;
import X.C0LU2;
import X.C0NPE;
import X.C605410Ni4;
import X.C606080Nj9;
import X.C607210Nky;
import X.C607670Nli;
import X.C607700Nll;
import X.C608240Nmd;
import X.InterfaceC607170Nku;
import Y.AConsumerS101S0100000_14;
import Y.AFunctionS447S0100000_14;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.repository.ShopRepository;
import com.bytedance.android.window.shop.repository.api.WindowProductTabRequestParam;
import com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS29S0200100_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowTabHybridDataSource {
    public final String LIZ;
    public final C607210Nky LIZIZ;
    public int LIZJ;
    public final CompositeDisposable LIZLLL;
    public final C0LU2 LJ;
    public Long LJFF;
    public Function1<? super WindowProductTabRequestParam, ? extends Observable<WindowHybridTabDataListResponseDTO>> LJI;

    public final void LIZ(InterfaceC607170Nku callback) {
        Observable<WindowHybridTabDataListResponseDTO> observableInvoke;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0LU2 c0lu2 = this.LJ;
        if (c0lu2.LIZIZ || !c0lu2.LIZ) {
            return;
        }
        c0lu2.LIZIZ = true;
        long jNanoTime = System.nanoTime();
        callback.LLIL(this.LIZIZ.LIZIZ().getPageNum(), jNanoTime, this.LJFF);
        WindowProductTabRequestParam windowProductTabRequestParamLIZIZ = this.LIZIZ.LIZIZ();
        if (windowProductTabRequestParamLIZIZ.getPageNum() == 0 && this.LIZIZ.LIZJ != null) {
            windowProductTabRequestParamLIZIZ.setFirstEnter(true);
            C607210Nky c607210Nky = this.LIZIZ;
            WindowHybridTabDataListResponseDTO windowHybridTabDataListResponseDTO = c607210Nky.LIZJ;
            c607210Nky.LIZJ = null;
            observableInvoke = Observable.just(windowHybridTabDataListResponseDTO);
            Intrinsics.checkNotNullExpressionValue(observableInvoke, "just(...)");
        } else {
            windowProductTabRequestParamLIZIZ.setFirstEnter(false);
            observableInvoke = this.LJI.invoke(windowProductTabRequestParamLIZIZ);
        }
        Observable<R> map = observableInvoke.map(new AFunctionS447S0100000_14(AFLambdaS368S0000000_14.get$arr$(236), 14));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(map).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS29S0200100_14(callback, jNanoTime, this, 3), 100), new AConsumerS101S0100000_14((Function1) new ALambdaS29S0200100_14(this, jNanoTime, callback, 4), 100));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LIZLLL.add(disposableSubscribe);
    }

    public WindowTabHybridDataSource(String categoryId, C607210Nky config) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = categoryId;
        this.LIZIZ = config;
        config.LIZIZ().setTargetCategory(categoryId);
        this.LIZLLL = new CompositeDisposable();
        this.LJ = new C0LU2();
        this.LJI = new WindowTabHybridDataSource$currentFetcher$1(ShopRepository.LIZ);
    }

    public static void LIZIZ(int i, Object obj) {
        C0NPE c0npe;
        C606080Nj9 c606080Nj9;
        if ((obj instanceof C0NPE) && (c0npe = (C0NPE) obj) != null) {
            if (c0npe instanceof C607700Nll) {
                c606080Nj9 = ((C607700Nll) c0npe).j.C;
            } else if (c0npe instanceof AbstractC611300NrZ) {
                WindowV2ProductItemVO windowV2ProductItemVO = ((AbstractC611300NrZ) c0npe).k;
                if (windowV2ProductItemVO != null) {
                    c606080Nj9 = windowV2ProductItemVO.C;
                } else {
                    return;
                }
            } else if (c0npe instanceof C607670Nli) {
                c606080Nj9 = ((C607670Nli) c0npe).j.C;
            } else {
                WindowV2ProductItemVO windowV2ProductItemVOLIZIZ = c0npe.LIZIZ();
                if (windowV2ProductItemVOLIZIZ != null) {
                    c606080Nj9 = windowV2ProductItemVOLIZIZ.C;
                } else {
                    return;
                }
            }
            if (c606080Nj9 != null) {
                C605410Ni4<Integer> c605410Ni4 = C608240Nmd.LJJIII;
                Integer num = c0npe.c;
                if (num != null) {
                    i = num.intValue();
                }
                c606080Nj9.LIZIZ(c605410Ni4, Integer.valueOf(i));
            }
        }
    }
}
