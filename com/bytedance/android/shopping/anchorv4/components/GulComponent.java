package com.bytedance.android.shopping.anchorv4.components;

import X.AbstractC333690Cvs;
import X.C0D3Q;
import X.C0D4A;
import X.C0DU9;
import X.C327560Clz;
import X.C331740Csj;
import X.C331970Ct6;
import X.C334320Cwt;
import X.C361400DzT;
import X.InterfaceC327480Clr;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.anchorv3.PdpTaskManager;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv4.components.GulComponent;
import com.bytedance.android.shopping.anchorv4.containers.page.PdContext;
import com.bytedance.android.shopping.anchorv4.dto.Control;
import com.bytedance.android.shopping.anchorv4.log.GULShowManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedState;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedStateListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GulComponent extends AbstractC333690Cvs implements InterfaceC327480Clr {
    public final PdContext c;
    public boolean d;
    public IECMallFeedComponent e;
    public boolean f;
    public boolean g;
    public final int h;
    public final Lazy i;

    @Override // X.InterfaceC327480Clr
    public final boolean LJJIII() {
        C327560Clz c327560Clz;
        C331740Csj c331740Csj = this.c.LJFF;
        if (c331740Csj != null) {
            c327560Clz = c331740Csj.LJIIIIZZ;
        } else {
            c327560Clz = null;
        }
        boolean z = false;
        if (c327560Clz != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c327560Clz) < c327560Clz.getMainFeedDefaultVisibleHeight()) {
            z = true;
        }
        return !z;
    }

    public final IECMallFeedComponent LJJJZ() {
        int i;
        Lazy<Boolean> lazy = GULShowManager.LIZJ;
        PdContext pdContext = this.c;
        Context context = pdContext.LIZ;
        AnchorV4VM anchorV4VM = pdContext.LIZJ;
        if (((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getRecommendStatus()) {
            i = R.string.__res_0x7f11171e;
        } else {
            i = R.string.__res_0x7f11171f;
        }
        return C361400DzT.LIZ(anchorV4VM, context, PluginResourcesKt.string(context, i));
    }

    @Override // X.InterfaceC327480Clr
    public final void LJIIJJI() {
        final C327560Clz c327560Clz;
        this.g = false;
        LJJLI();
        C331740Csj c331740Csj = this.c.LJFF;
        if (c331740Csj != null && (c327560Clz = c331740Csj.LJIIIIZZ) != null) {
            RecyclerView recyclerView = c327560Clz.b;
            if (recyclerView != null) {
                recyclerView.stopScroll();
            }
            RecyclerView recyclerView2 = c327560Clz.c;
            if (recyclerView2 != null) {
                recyclerView2.stopScroll();
            }
            C331970Ct6.LJ(c327560Clz.getRvTop());
            RecyclerView rvBottom = c327560Clz.getRvBottom();
            if (rvBottom != null) {
                rvBottom.scrollToPosition(0);
            }
            final RecyclerView rvBottom2 = c327560Clz.getRvBottom();
            if (rvBottom2 != null) {
                if (rvBottom2.getHeight() > 0) {
                    c327560Clz.scrollTo(0, c327560Clz.getMainFeedDefaultVisibleHeight());
                } else {
                    rvBottom2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Ct5
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            if (rvBottom2.getHeight() > 0) {
                                rvBottom2.removeOnLayoutChangeListener(this);
                                C327560Clz c327560Clz2 = c327560Clz;
                                c327560Clz2.smoothScrollTo(0, c327560Clz2.getMainFeedDefaultVisibleHeight());
                                RecyclerView rvTop = c327560Clz.getRvTop();
                                if (rvTop != null && rvTop.canScrollVertically(1)) {
                                    C331970Ct6.LJ(c327560Clz.getRvTop());
                                }
                            }
                        }
                    });
                }
            }
        }
    }

    public final void LJJLI() {
        C327560Clz c327560Clz;
        if (!this.f) {
            this.f = true;
            if (this.e == null) {
                this.e = LJJJZ();
            }
            final IECMallFeedComponent iECMallFeedComponent = this.e;
            if (iECMallFeedComponent != null) {
                RecyclerView feedView = iECMallFeedComponent.getFeedView();
                if (feedView != null) {
                    feedView.setOverScrollMode(2);
                    C0DU9.LIZ(feedView);
                    C331740Csj c331740Csj = this.c.LJFF;
                    if (c331740Csj != null && (c327560Clz = c331740Csj.LJIIIIZZ) != null) {
                        int i = C331970Ct6.g;
                        if (c327560Clz.c == null) {
                            c327560Clz.c = feedView;
                            c327560Clz.a.addView(feedView);
                            feedView.addOnScrollListener(c327560Clz.f);
                        }
                    }
                }
                iECMallFeedComponent.setFeedStateListener(new IECMallFeedStateListener() { // from class: X.0Ct9
                    public boolean LIZ;

                    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedStateListener
                    public final void onFeedStateChanged(ECMallFeedState state) {
                        Intrinsics.checkNotNullParameter(state, "state");
                        int i2 = C588350Mve.LIZ[state.ordinal()];
                        if (i2 != 1) {
                            if (i2 != 4 && i2 != 5) {
                                return;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("gul init success state=");
                            sb.append(state);
                            C0D4A.LIZIZ(StringBuilderCache.release(sb), "gul", 4);
                            iECMallFeedComponent.refreshLayout();
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("gul init failed state=");
                        sb2.append(state);
                        C0D4A.LIZIZ(StringBuilderCache.release(sb2), "gul", 4);
                        if (this.LIZ) {
                            return;
                        }
                        this.LIZ = true;
                        this.LIZIZ.LJJL(iECMallFeedComponent);
                    }
                });
                LJJL(iECMallFeedComponent);
            }
        }
    }

    public final void LJJL(IECMallFeedComponent iECMallFeedComponent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call handleGulInit fromScroll=");
        sb.append(this.g);
        C0D4A.LIZIZ(StringBuilderCache.release(sb), "gul", 4);
        if (this.g) {
            iECMallFeedComponent.initOrRefreshWithBehavior("product_detail_scroll_to_gyl");
        } else {
            iECMallFeedComponent.initOrRefreshWithBehavior("product_detail_click_recommend");
        }
    }

    public GulComponent(PdContext pdContext) {
        Object value;
        Object value2;
        Intrinsics.checkNotNullParameter(pdContext, "pdContext");
        this.c = pdContext;
        this.g = true;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            hostSettings = OptSettingManager.getHostSettings("product_detail_gul_preload", (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("product_detail_gul_preload", hostSettings, true)) == null) ? hostSettings : value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("product_detail_gul_preload", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        this.h = ((Number) hostSettings).intValue();
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 288));
        PdpTaskManager pdpTaskManager = pdContext.LIZJ.P2;
        C0D3Q c0d3q = new C0D3Q() { // from class: com.bytedance.android.shopping.anchorv4.components.GulComponent.1
            @Override // X.C0D3Q
            public final void LIZLLL() throws Throwable {
                Control control = GulComponent.this.c.LIZJ.v;
                if (control != null && control.getGulControl()) {
                    boolean z = C334320Cwt.LIZ;
                    if (C334320Cwt.LIZLLL) {
                        final GulComponent gulComponent = GulComponent.this;
                        final ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(gulComponent, 287);
                        gulComponent.getClass();
                        Single.create(new SingleOnSubscribe() { // from class: X.0CtB
                            @Override // io.reactivex.SingleOnSubscribe
                            public final void subscribe(SingleEmitter<IECMallFeedComponent> it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                Lazy<Boolean> lazy = GULShowManager.LIZJ;
                                C361400DzT.LIZIZ(gulComponent.c.LIZ);
                                IECMallFeedComponent iECMallFeedComponentLJJJZ = gulComponent.LJJJZ();
                                if (iECMallFeedComponentLJJJZ != null) {
                                    it.onSuccess(iECMallFeedComponentLJJJZ);
                                }
                            }
                        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<IECMallFeedComponent>() { // from class: X.0CtD
                            @Override // io.reactivex.SingleObserver
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onError(Throwable e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                C0D4A.LIZ("gul preload error", e);
                                aLambdaS838S0100000_7.invoke();
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onSuccess(IECMallFeedComponent iECMallFeedComponent) {
                                IECMallFeedComponent t2 = iECMallFeedComponent;
                                Intrinsics.checkNotNullParameter(t2, "t");
                                GulComponent gulComponent2 = gulComponent;
                                if (gulComponent2.e == null) {
                                    gulComponent2.e = t2;
                                }
                                aLambdaS838S0100000_7.invoke();
                            }
                        });
                    }
                }
            }

            {
                super(3);
            }
        };
        TransmitHandler transmitHandler = PdpTaskManager.LJIIJ;
        pdpTaskManager.LJII(c0d3q, false);
    }
}
