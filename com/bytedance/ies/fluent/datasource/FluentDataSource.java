package com.bytedance.ies.fluent.datasource;

import X.AbstractC2180521AFj;
import X.AbstractC620810OGm;
import X.C10FM;
import X.C10FO;
import X.C192269103s;
import X.C1ADA;
import X.C1ADE;
import X.C1ADK;
import X.C1ADU;
import X.C1AFU;
import X.C1AFV;
import X.C1AJB;
import X.C2180431AFa;
import X.C2180591AFq;
import X.C620800OGl;
import X.C621190OHy;
import X.InterfaceC2180461AFd;
import X.InterfaceC2180601AFr;
import X.InterfaceC2180871AGs;
import X.InterfaceC431330Goy;
import Y.AConsumerS133S0100000_46;
import Y.AConsumerS50S0400000_46;
import Y.ARunnableS41S0400000_46;
import androidx.paging.PageKeyedDataSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.fluent.datasource.FluentDataSource;
import com.bytedance.ies.fluent.net.RequestType;
import com.bytedance.ies.fluent.status.RefreshStatus;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FluentDataSource<RequestParam, Item, Response> extends PageKeyedDataSource<RequestParam, Item> {
    public final InterfaceC2180601AFr<Item, Response, RequestParam> LJFF;
    public final List<InterfaceC431330Goy<Item, Response>> LJI;
    public final C1ADK<RequestParam> LJII;
    public final C1AFV<RequestParam, Item, Response> LJIIIIZZ;
    public final C1ADU<RequestParam, Item> LJIIIZ;
    public final boolean LJIIJ;
    public final CompositeDisposable LJIIJJI;
    public final InterfaceC2180461AFd<Item> LJIIL;
    public final C2180431AFa<Item> LJIILIIL;
    public final Object LJIILJJIL;
    public final Object LJIILL;

    @Override // X.C1AJ8
    public final void LJFF() {
        super.LJFF();
    }

    public static void LJIJI(FluentDataSource this$0, AbstractC2180521AFj abstractC2180521AFj) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!(abstractC2180521AFj.LIZ instanceof FluentDataSource)) {
            this$0.LJII.LJI = abstractC2180521AFj.LIZJ;
            super.LJFF();
        }
    }

    @Override // androidx.paging.PageKeyedDataSource
    public final void LJIILJJIL(AbstractC620810OGm callback, C620800OGl params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this.LJIILL) {
            LJIJJLI(RequestType.LOAD_MORE, params, callback);
        }
    }

    @Override // androidx.paging.PageKeyedDataSource
    public final void LJIILL(C1AJB callback, C620800OGl params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this.LJIILJJIL) {
            LJIJJLI(RequestType.LOAD_BEFORE, params, callback);
        }
    }

    public static void LJIJJ(FluentDataSource this$0, Boolean it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C1ADK<RequestParam> c1adk = this$0.LJII;
        RefreshStatus refreshStatus = RefreshStatus.LOADING;
        c1adk.getClass();
        Intrinsics.checkNotNullParameter(refreshStatus, "<set-?>");
        c1adk.LJ = refreshStatus;
        this$0.LJII.LJI = false;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        if (it.booleanValue()) {
            super.LJFF();
            return;
        }
        C1AFV<RequestParam, Item, Response> c1afv = this$0.LJIIIIZZ;
        ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(this$0, (FluentDataSource<Object, Object, Object>) 22);
        c1afv.getClass();
        c1afv.LIZ.LJ(new C1AFU(this$0)).clear().LJ(new ALambdaS571S0200000_46(c1afv, (C1AFV<Object, Object, Object>) aLambdaS877S0100000_46, (Function0<Unit>) 17));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    @Override // androidx.paging.PageKeyedDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(final X.C621190OHy<RequestParam> r21, final androidx.paging.PageKeyedDataSource.LoadInitialCallback<RequestParam, Item> r22) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.fluent.datasource.FluentDataSource.LJIILLIIL(X.0OHy, androidx.paging.PageKeyedDataSource$LoadInitialCallback):void");
    }

    public final void LJIJJLI(final RequestType requestType, final C620800OGl<RequestParam> c620800OGl, final AbstractC620810OGm<RequestParam, Item> abstractC620810OGm) {
        final C192269103s<Response> c192269103s;
        final RequestParam requestparam = c620800OGl.LIZ;
        this.LJII.LIZIZ(requestType, requestparam);
        C1AFV<RequestParam, Item, Response> c1afv = this.LJIIIIZZ;
        c1afv.getClass();
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        C2180591AFq<Response, RequestParam> c2180591AFqLIZ = c1afv.LIZ();
        if (c2180591AFqLIZ != null) {
            int i = C1ADA.LIZ[requestType.ordinal()];
            boolean z = true;
            if (i != 1) {
                if (i == 2) {
                    c192269103s = c2180591AFqLIZ.LJII;
                } else {
                    throw new IllegalArgumentException(Intrinsics.stringPlus("invalid requestType: ", requestType));
                }
            } else {
                c192269103s = c2180591AFqLIZ.LJI;
            }
            try {
                PublishSubject<Response> publishSubject = c192269103s.LIZ;
                if (publishSubject != null && !publishSubject.hasComplete() && !publishSubject.hasThrowable()) {
                    z = false;
                } else {
                    c192269103s.LIZ = PublishSubject.create();
                }
                AConsumerS50S0400000_46 aConsumerS50S0400000_46 = new AConsumerS50S0400000_46(this, requestType, requestparam, abstractC620810OGm, 0);
                Consumer<? super Throwable> consumer = new Consumer() { // from class: X.1AFn
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        FluentDataSource this$0 = this.a;
                        C192269103s reuseTask = c192269103s;
                        RequestType requestType2 = requestType;
                        Object obj2 = requestparam;
                        C620800OGl params = c620800OGl;
                        AbstractC620810OGm callback = abstractC620810OGm;
                        Throwable it = (Throwable) obj;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(reuseTask, "$reuseTask");
                        Intrinsics.checkNotNullParameter(requestType2, "$requestType");
                        Intrinsics.checkNotNullParameter(params, "$params");
                        Intrinsics.checkNotNullParameter(callback, "$callback");
                        Intrinsics.checkNotNullExpressionValue(it, "it");
                        this$0.getClass();
                        reuseTask.LIZ();
                        C1ADK<RequestParam> c1adk = this$0.LJII;
                        C10FM c10fm = C1ADE.LIZ;
                        c1adk.LIZ(new C10FO(requestType2, it), obj2);
                        this$0.LJIIIZ.LIZ(requestType2, new ARunnableS41S0400000_46(this$0, requestType2, params, callback, 0));
                    }
                };
                PublishSubject<Response> publishSubject2 = c192269103s.LIZ;
                Intrinsics.checkNotNull(publishSubject2);
                Disposable disposable = publishSubject2.subscribe(aConsumerS50S0400000_46, consumer);
                List<Disposable> list = c192269103s.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(disposable, "disposable");
                ((ArrayList) list).add(disposable);
                this.LJIIJJI.add(disposable);
                if (z) {
                    ALambdaS268S0300000_46 aLambdaS268S0300000_46 = new ALambdaS268S0300000_46((FluentDataSource) this, (FluentDataSource<int, Item, Response>) requestType, (RequestType) requestparam, 0);
                    PublishSubject<Response> publishSubject3 = c192269103s.LIZ;
                    Intrinsics.checkNotNull(publishSubject3);
                    aLambdaS268S0300000_46.invoke(publishSubject3);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.flu.dat3.flu2", "re", "java/lang/Exception", ProfileManager.VERSION);
                c192269103s.LIZ();
                C1ADK<RequestParam> c1adk = this.LJII;
                C10FM c10fm = C1ADE.LIZ;
                c1adk.LIZ(new C10FO(requestType, e), requestparam);
                this.LJIIIZ.LIZ(requestType, new ARunnableS41S0400000_46(this, requestType, c620800OGl, abstractC620810OGm, 0));
                return;
            }
        }
        throw new IllegalArgumentException("invalid extra, extra is null");
    }

    public static void LJIJ(boolean z, FluentDataSource this$0, C621190OHy params, PageKeyedDataSource.LoadInitialCallback callback) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(params, "$params");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        if (z) {
            super.LJFF();
        } else {
            this$0.LJIILLIIL(params, callback);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FluentDataSource(InterfaceC2180601AFr<Item, Response, RequestParam> repository, List<? extends InterfaceC431330Goy<Item, Response>> interceptors, C1ADK<RequestParam> eventDispatcher, C1AFV<RequestParam, Item, Response> reuseHandler, C1ADU<RequestParam, Item> retryHandler, boolean z) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        Intrinsics.checkNotNullParameter(reuseHandler, "reuseHandler");
        Intrinsics.checkNotNullParameter(retryHandler, "retryHandler");
        this.LJFF = repository;
        this.LJI = interceptors;
        this.LJII = eventDispatcher;
        this.LJIIIIZZ = reuseHandler;
        this.LJIIIZ = retryHandler;
        this.LJIIJ = z;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJIIJJI = compositeDisposable;
        InterfaceC2180461AFd<Item> interfaceC2180461AFd = reuseHandler.LIZ;
        this.LJIIL = interfaceC2180461AFd;
        this.LJIILIIL = new C2180431AFa<>(interfaceC2180461AFd);
        this.LJIILJJIL = new Object();
        this.LJIILL = new Object();
        Disposable disposableSubscribe = retryHandler.LIZ.LIZIZ.observeOn(Schedulers.io()).subscribe(new AConsumerS133S0100000_46(retryHandler, 6), new AConsumerS133S0100000_46(retryHandler, 7));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "eventDispatcher.provideR…iled\", it)\n            })");
        compositeDisposable.add(disposableSubscribe);
        Disposable disposableSubscribe2 = eventDispatcher.LIZJ.subscribe(new AConsumerS133S0100000_46(this, 2), new AConsumerS133S0100000_46(this, 3));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "eventDispatcher.provideR…iled\", it)\n            })");
        compositeDisposable.add(disposableSubscribe2);
        Disposable disposableSubscribe3 = interfaceC2180461AFd.LIZLLL().subscribe(new AConsumerS133S0100000_46(this, 4), new AConsumerS133S0100000_46(this, 5));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "cache.observeSource(null…e failed\", it)\n        })");
        compositeDisposable.add(disposableSubscribe3);
        LJ(new InterfaceC2180871AGs() { // from class: X.1AFx
            @Override // X.InterfaceC2180871AGs
            public final void z2() {
                FluentDataSource this$0 = this.LIZ;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.LJIIJJI.clear();
            }
        });
    }
}
