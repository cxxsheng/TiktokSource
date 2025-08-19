package com.bytedance.android.shopping.new_cart.viewmodel;

import X.C337620D5h;
import X.C346400DbH;
import X.C358740DvB;
import X.C359840Dwx;
import X.C359890Dx2;
import X.C359990DxC;
import X.C360400Dxr;
import X.C360930Dyi;
import X.C617002Mb;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.shopping.new_cart.container.CartSliceCustomWidgetAdapterComponent;
import com.bytedance.android.shopping.new_cart.params.CartParams;
import com.bytedance.android.shopping.new_cart.repo.CartRepository;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS112S0101000_7;
import kotlin.jvm.internal.ALambdaS78S0110000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CartViewModel extends JediViewModel<CartState> {
    public static final /* synthetic */ int j = 0;
    public C358740DvB a;
    public final C346400DbH b = new C346400DbH();
    public final MutableLiveData<C359890Dx2> c;
    public final MutableLiveData d;
    public final MutableLiveData<C359840Dwx> e;
    public final MutableLiveData f;
    public C360930Dyi g;
    public final Lazy h;
    public final Lazy i;

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new CartState(true, 0);
    }

    public final C359990DxC cl1() {
        return (C359990DxC) this.h.getValue();
    }

    public CartViewModel() {
        MutableLiveData<C359890Dx2> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = mutableLiveData;
        MutableLiveData<C359840Dwx> mutableLiveData2 = new MutableLiveData<>();
        this.e = mutableLiveData2;
        this.f = mutableLiveData2;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 735));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 734));
    }

    public final void el1(boolean z) {
        withState(new ALambdaS78S0110000_7(this, z, 7));
    }

    public final void Yk1(int i) {
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            withState(new ALambdaS112S0101000_7(this, i, 10));
        }
    }

    public final void bl1(final String queryScene, final Function0 function0, final boolean z) {
        Intrinsics.checkNotNullParameter(queryScene, "queryScene");
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        C360400Dxr.LJFF(new Runnable() { // from class: X.0Dwz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.c.setValue(new C359890Dx2(queryScene, z));
            }
        });
        C359990DxC c359990DxCCl1 = cl1();
        if (c359990DxCCl1 != null) {
            final long jLJIILIIL = c359990DxCCl1.LJIILIIL();
            CartRepository cartRepository = CartRepository.INSTANCE;
            C360930Dyi c360930Dyi = this.g;
            if (c360930Dyi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                c360930Dyi = null;
            }
            cartRepository.query(c360930Dyi, queryScene, jLJIILIIL).subscribeOn(Schedulers.newThread()).subscribe(new Observer<SsResponse<String>>() { // from class: X.0Dwy
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(final Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    C360400Dxr c360400Dxr2 = C360400Dxr.LIZ;
                    final CartViewModel cartViewModel = this.a;
                    final String str = queryScene;
                    final long j2 = jLJIILIIL;
                    C360400Dxr.LJFF(new Runnable() { // from class: X.0Dx0
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            CartViewModel cartViewModel2 = cartViewModel;
                            Throwable th = e;
                            cartViewModel2.dl1(j2, str, th);
                        }
                    });
                }

                @Override // io.reactivex.Observer
                public final void onNext(SsResponse<String> ssResponse) {
                    SsResponse<String> o = ssResponse;
                    Intrinsics.checkNotNullParameter(o, "o");
                    final DownLinkDataResponse downLinkDataResponseTransformToDTO = CartRepository.INSTANCE.transformToDTO(o);
                    if (downLinkDataResponseTransformToDTO != null) {
                        final CartViewModel cartViewModel = this.a;
                        final String str = queryScene;
                        final long j2 = jLJIILIIL;
                        final Function0<Unit> function02 = function0;
                        C360400Dxr c360400Dxr2 = C360400Dxr.LIZ;
                        C360400Dxr.LJFF(new Runnable() { // from class: X.0Dwt
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C360400Dxr c360400Dxr3 = C360400Dxr.LIZ;
                                final CartViewModel cartViewModel2 = cartViewModel;
                                final DownLinkDataResponse downLinkDataResponse = downLinkDataResponseTransformToDTO;
                                final String str2 = str;
                                final long j3 = j2;
                                final Function0<Unit> function03 = function02;
                                C360400Dxr.LIZJ(cartViewModel2, "CartVM onNext ERROR", new Runnable() { // from class: X.0Dws
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        final CartViewModel cartViewModel3 = cartViewModel2;
                                        final DownLinkDataResponse downLinkDataResponse2 = downLinkDataResponse;
                                        final String str3 = str2;
                                        long j4 = j3;
                                        Function0<Unit> function04 = function03;
                                        C359990DxC c359990DxCCl12 = cartViewModel3.cl1();
                                        if (c359990DxCCl12 != null && c359990DxCCl12.LJIILJJIL(j4, downLinkDataResponse2)) {
                                            C360400Dxr c360400Dxr4 = C360400Dxr.LIZ;
                                            C360400Dxr.LIZJ(cartViewModel3, "refreshProtocol", new Runnable() { // from class: X.0DuS
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    Strategy strategy;
                                                    if (downLinkDataResponse2.isSuccess() || !ECSettingKeys.INSTANCE.getYATA_CART_REFRESH_PROTOCOL_CHECK()) {
                                                        C360930Dyi c360930Dyi2 = null;
                                                        if (ECSettingKeys.INSTANCE.getYATA_CART_OPEN_CLEAR_LOGIC()) {
                                                            C360930Dyi c360930Dyi3 = cartViewModel3.g;
                                                            if (c360930Dyi3 == null) {
                                                                Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                                                            } else {
                                                                c360930Dyi2 = c360930Dyi3;
                                                            }
                                                            YaTaInstance yaTaInstanceInvoke = c360930Dyi2.LIZIZ.LIZ.invoke();
                                                            DownLinkData yataData = downLinkDataResponse2.getYataData();
                                                            C0E6D c0e6d = C0E6D.LIZIZ;
                                                            StringBuilder sb = StringBuilderCache.get();
                                                            sb.append("biz_");
                                                            sb.append(str3);
                                                            yaTaInstanceInvoke.LJIJJLI(yataData, c0e6d, new YataRefreshPerfMonitor(System.currentTimeMillis(), StringBuilderCache.release(sb)), downLinkDataResponse2.getLogId());
                                                            return;
                                                        }
                                                        if (Intrinsics.areEqual(str3, "load_more")) {
                                                            strategy = C0E6E.LIZIZ;
                                                        } else {
                                                            strategy = C0E6D.LIZIZ;
                                                        }
                                                        C360930Dyi c360930Dyi4 = cartViewModel3.g;
                                                        if (c360930Dyi4 == null) {
                                                            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
                                                        } else {
                                                            c360930Dyi2 = c360930Dyi4;
                                                        }
                                                        YaTaInstance yaTaInstanceInvoke2 = c360930Dyi2.LIZIZ.LIZ.invoke();
                                                        DownLinkData yataData2 = downLinkDataResponse2.getYataData();
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append("biz_");
                                                        sb2.append(str3);
                                                        yaTaInstanceInvoke2.LJIJJLI(yataData2, strategy, new YataRefreshPerfMonitor(System.currentTimeMillis(), StringBuilderCache.release(sb2)), downLinkDataResponse2.getLogId());
                                                    }
                                                }
                                            }, null);
                                            C360400Dxr.LJFF(new Runnable() { // from class: X.0Dwv
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    cartViewModel3.e.setValue(new C359840Dwx(str3, downLinkDataResponse2));
                                                }
                                            });
                                            if (function04 != null) {
                                                function04.invoke();
                                                return;
                                            }
                                            return;
                                        }
                                        ECLogService.INSTANCE.tag("CartViewModel").i("onGetQuery reject");
                                    }
                                }, new Runnable() { // from class: X.0Dwu
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        CartViewModel cartViewModel3 = cartViewModel2;
                                        Throwable th = new Throwable("onGetQuery ERROR");
                                        cartViewModel3.dl1(j3, str2, th);
                                    }
                                });
                            }
                        });
                    }
                }
            });
        }
    }

    public final void dl1(long j2, final String str, Throwable th) {
        String message;
        C359990DxC c359990DxCCl1 = cl1();
        if (c359990DxCCl1 != null && c359990DxCCl1.LJIILJJIL(j2, null)) {
            C360400Dxr c360400Dxr = C360400Dxr.LIZ;
            C360400Dxr.LJFF(new Runnable() { // from class: X.0Dww
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.e.setValue(new C359840Dwx(str, null));
                }
            });
            String message2 = th.getMessage();
            if (message2 == null) {
                message2 = "";
            }
            if (message2.length() == 0) {
                EnsureManager.ensureNotReachHere(th);
                message2 = C617002Mb.LIZ(th);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(message2);
            sb.append("; cause: ");
            Throwable cause = th.getCause();
            if (cause != null) {
                message = cause.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            C360400Dxr.LJIIIIZZ("PREFETCH-ON-Error", StringBuilderCache.release(sb), null, MapsKt__MapsKt.emptyMap());
            return;
        }
        ECLogService.INSTANCE.tag("CartViewModel").i("onGetQueryErr reject");
    }

    public final void Zk1(String name, String str, Map params) {
        String newSourceType;
        String historyPath;
        String str2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C360930Dyi c360930Dyi = this.g;
        C360930Dyi c360930Dyi2 = null;
        if (c360930Dyi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi = null;
        }
        CartParams cartParams = c360930Dyi.LIZIZ.LJIIL;
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("EVENT_PAGE_TECHNOLOGY", "YATA_Android");
        pairArr[1] = TuplesKt.to("area_type", "104");
        pairArr[2] = TuplesKt.to("page_name", "product_cart_page");
        if (cartParams == null || (newSourceType = cartParams.getNewSourceType()) == null) {
            newSourceType = "local_test";
        }
        pairArr[3] = TuplesKt.to("new_source_type", newSourceType);
        if (cartParams == null || (historyPath = cartParams.getHistoryPath()) == null) {
            historyPath = "";
        }
        pairArr[4] = TuplesKt.to("previous_page", historyPath);
        CartSliceCustomWidgetAdapterComponent cartSliceCustomWidgetAdapterComponent = (CartSliceCustomWidgetAdapterComponent) this.i.getValue();
        if (cartSliceCustomWidgetAdapterComponent == null || (str2 = cartSliceCustomWidgetAdapterComponent.LIZLLL) == null) {
            str2 = "MAIN";
        }
        pairArr[5] = TuplesKt.to("top_tab_name", str2);
        C360930Dyi c360930Dyi3 = this.g;
        if (c360930Dyi3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi3 = null;
        }
        String str3 = c360930Dyi3.LIZIZ.LJII;
        if (str3 == null) {
            str3 = "none";
        }
        pairArr[6] = TuplesKt.to("session_id", str3);
        C360930Dyi c360930Dyi4 = this.g;
        if (c360930Dyi4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            c360930Dyi4 = null;
        }
        pairArr[7] = TuplesKt.to("is_split_screen", Integer.valueOf(C337620D5h.LJIILIIL(Boolean.valueOf(c360930Dyi4.LIZIZ.LJIIJ))));
        linkedHashMap.putAll(MapsKt__MapsKt.mapOf(pairArr));
        linkedHashMap.putAll(params);
        C346400DbH c346400DbH = this.b;
        C360930Dyi c360930Dyi5 = this.g;
        if (c360930Dyi5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
        } else {
            c360930Dyi2 = c360930Dyi5;
        }
        c346400DbH.LIZ(name, str, c360930Dyi2.LIZIZ.LJ, linkedHashMap);
    }
}
