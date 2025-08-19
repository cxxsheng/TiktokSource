package com.ss.android.ugc.aweme.trade.goods.container.view;

import X.C0XNL;
import X.C16RH;
import X.C16RO;
import X.C16UD;
import X.C1907590zdC;
import X.C1909840zgp;
import X.C20954082r;
import X.C605002Hl;
import X.InterfaceC1915780zqP;
import X.InterfaceC20806616Nh;
import X.InterfaceC20811916Pi;
import X.InterfaceC20812616Pp;
import X.InterfaceC20813116Pu;
import X.InterfaceC20822816Tn;
import X.InterfaceC2178208Yn;
import X.ViewTreeObserverOnGlobalLayoutListenerC20822016Tf;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.trade.goods.biz.common.frame.FrameInfo;
import com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailBizContainerLynxView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class GoodsDetailBizContainerLynxView extends GoodsDetailBaseLynxView {
    public final InterfaceC20806616Nh P3;
    public Boolean V3;
    public boolean b4;
    public Rect k4;
    public ViewTreeObserverOnGlobalLayoutListenerC20822016Tf l4;
    public int m4;
    public int n4;
    public final CopyOnWriteArrayList<InterfaceC1915780zqP<?>> o4;

    @Override // com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailBaseLynxView, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    private final Rect getWindowBounds() {
        return this.k4;
    }

    @Override // com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailBaseLynxView
    public final void LJLJL() {
        LJLLILLLL();
    }

    private final Rect getLynxViewBounds() {
        int width = getWidth();
        int height = getHeight();
        int i = this.m4;
        int i2 = this.n4;
        return new Rect(i, i2, width + i, height + i2);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJJLIIIJLLLLLLLZ() {
        super.LJJLIIIJLLLLLLLZ();
        Iterator<InterfaceC1915780zqP<?>> it = this.o4.iterator();
        while (it.hasNext()) {
            it.next().onAppEnterBackground();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJJLL() {
        super.LJJLL();
        Iterator<InterfaceC1915780zqP<?>> it = this.o4.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJJZ() {
        super.LJJZ();
        Iterator<InterfaceC1915780zqP<?>> it = this.o4.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailBaseLynxView
    public final void LJLJLLL() {
        super.LJLJLLL();
        this.k4 = new Rect();
        this.m4 = 0;
        this.n4 = 0;
        this.l4 = null;
    }

    @Override // com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailBaseLynxView, com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onResume() {
        super.onResume();
        Iterator<InterfaceC1915780zqP<?>> it = this.o4.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailBaseLynxView, com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        ViewTreeObserverOnGlobalLayoutListenerC20822016Tf viewTreeObserverOnGlobalLayoutListenerC20822016Tf = this.l4;
        if (viewTreeObserverOnGlobalLayoutListenerC20822016Tf != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC20822016Tf);
        }
        super.onDestroy();
        Iterator<InterfaceC1915780zqP<?>> it = this.o4.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        this.o4.clear();
    }

    public final void LJLLILLLL() {
        if (this.b4) {
            ALog.i("GoodsDetailBizContainerL", "startPayFooterVisibleCheck: already start");
            return;
        }
        this.b4 = true;
        ALog.i("GoodsDetailBizContainerL", "startPayFooterVisibleCheck");
        Disposable disposableSubscribe = Observable.just("").delay(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 518), 105));
        if (disposableSubscribe != null) {
            getCompositeDisposable().add(disposableSubscribe);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.16Tf] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailBaseLynxView, com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() throws NumberFormatException {
        String str;
        String str2;
        boolean z;
        DitoNode ditoNode;
        Map<String, String> template;
        DitoNode ditoNode2;
        Map<String, String> template2;
        super.LJJJJI();
        ?? model = getModel();
        LynxView lynxView = null;
        if (model != 0 && (ditoNode2 = model.LIZIZ.LIZ) != null && (template2 = ditoNode2.getTemplate()) != null) {
            str = template2.get("url");
        } else {
            str = null;
        }
        String strLIZJ = C605002Hl.LIZJ(str);
        ?? model2 = getModel();
        if (model2 != 0 && (ditoNode = model2.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
            str2 = template.get("url");
        } else {
            str2 = null;
        }
        String strLIZIZ = C605002Hl.LIZIZ(str2);
        if (this.V3 == null) {
            String strLIZ = getRecoverProvider().LIZ();
            String strLIZJ2 = C605002Hl.LIZJ(strLIZ);
            String strLIZIZ2 = C605002Hl.LIZIZ(strLIZ);
            if (Intrinsics.areEqual(strLIZJ, strLIZJ2) && Intrinsics.areEqual(strLIZIZ, strLIZIZ2)) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            this.V3 = boolValueOf;
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                this.l4 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.16Tf
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a, iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        GoodsDetailBizContainerLynxView goodsDetailBizContainerLynxView = this.a;
                        goodsDetailBizContainerLynxView.m4 = i;
                        goodsDetailBizContainerLynxView.n4 = i2;
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), this.l4);
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.16TL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GoodsDetailBizContainerLynxView goodsDetailBizContainerLynxView = this.a;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(goodsDetailBizContainerLynxView, goodsDetailBizContainerLynxView.k4);
                        DitoUIUtils ditoUIUtils = DitoUIUtils.INSTANCE;
                        GoodsDetailBizContainerLynxView goodsDetailBizContainerLynxView2 = this.a;
                        ditoUIUtils.getClass();
                        ViewGroup viewGroupLIZLLL = DitoUIUtils.LIZLLL(goodsDetailBizContainerLynxView2);
                        if (viewGroupLIZLLL != null) {
                            GoodsDetailBizContainerLynxView goodsDetailBizContainerLynxView3 = this.a;
                            if (viewGroupLIZLLL.getHeight() == 0 && goodsDetailBizContainerLynxView3.k4.top == 0) {
                                int statusBarHeight = StatusBarUtils.getStatusBarHeight(goodsDetailBizContainerLynxView3.getContext());
                                Rect rect = goodsDetailBizContainerLynxView3.k4;
                                rect.set(rect.left, rect.top + statusBarHeight, rect.right, rect.bottom + statusBarHeight);
                            }
                        }
                    }
                });
            }
        }
        ?? model3 = getModel();
        if (model3 != 0 && C1909840zgp.LJ(model3)) {
            return;
        }
        String str3 = getDitoViewModel().y.get("dito_trace_session_id");
        String str4 = getDitoViewModel().y.get("product_id");
        DitoPage ditoPage = getDitoViewModel().x;
        IPoiLynxKitDelegate delegate = getDelegate();
        View view = getPage().getFragment().getView();
        View realView = getRealView();
        if (realView instanceof LynxView) {
            lynxView = (LynxView) realView;
        }
        C16UD c16ud = new C16UD(str3, str4, strLIZIZ, ditoPage, delegate, view, lynxView, getDitoViewModel().A);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C20954082r.LIZ(c16ud, context);
    }

    public final void LJLLI() {
        DelegateStatus delegateStatus;
        Boolean bool = this.V3;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            IPoiLynxKitDelegate delegate = getDelegate();
            if (delegate != null) {
                delegateStatus = delegate.getDelegateStatus();
            } else {
                delegateStatus = null;
            }
            if (delegateStatus == DelegateStatus.SUCCESS) {
                Rect lynxViewBounds = getLynxViewBounds();
                if (lynxViewBounds.isEmpty()) {
                    getPage().z4().g.postValue(bool2);
                    getTrackManagerProvider().LJFF("footer_nerver_appear_after3S", null, MapsKt__MapsKt.mapOf(TuplesKt.to("type", "2"), TuplesKt.to("view_bounds", lynxViewBounds.toString())));
                    return;
                }
                Rect rect2 = getWindowBounds();
                Intrinsics.checkNotNullParameter(rect2, "rect2");
                if (lynxViewBounds.left >= rect2.left && lynxViewBounds.top >= rect2.top && lynxViewBounds.right <= rect2.right && lynxViewBounds.bottom <= rect2.bottom) {
                    return;
                }
                getTrackManagerProvider().LJFF("footer_nerver_appear_after3S", null, MapsKt__MapsKt.mapOf(TuplesKt.to("type", ProfileManager.VERSION), TuplesKt.to("view_bounds", lynxViewBounds.toString())));
                return;
            }
            getPage().z4().g.postValue(bool2);
            getTrackManagerProvider().LJFF("footer_nerver_appear_after3S", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "0")));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailBaseLynxView, com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        String str;
        String str2;
        DitoNode ditoNode;
        Map<String, String> template;
        DitoNode ditoNode2;
        Map<String, String> template2;
        super.onCreate();
        if (ABManager.getInstance().getIntValue(true, "gd_android_fmp_exclude_footer", 31744, 0) == 1) {
            ?? model = getModel();
            if (model != 0 && (ditoNode2 = model.LIZIZ.LIZ) != null && (template2 = ditoNode2.getTemplate()) != null) {
                str = template2.get("url");
            } else {
                str = null;
            }
            String strLIZJ = C605002Hl.LIZJ(str);
            ?? model2 = getModel();
            if (model2 != 0 && (ditoNode = model2.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
                str2 = template.get("url");
            } else {
                str2 = null;
            }
            String strLIZIZ = C605002Hl.LIZIZ(str2);
            if (StringsKt__StringsKt.contains$default((CharSequence) strLIZJ, (CharSequence) "goodsdetail_groupon_lynx_components", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) strLIZIZ, (CharSequence) "detail_pay_footer", false, 2, (Object) null)) {
                setTag(C1907590zdC.LIZIZ, Boolean.TRUE);
            }
        }
        ?? model3 = getModel();
        if (model3 == 0 || !C1909840zgp.LJ(model3)) {
            LJLLILLLL();
        }
        FrameInfo frameInfoLIZ = this.P3.LIZ(getModel(), getTrackManagerProvider());
        if (frameInfoLIZ != null) {
            LJIIIZ(frameInfoLIZ.LIZ());
        }
    }

    @Override // com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailBaseLynxView, com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.con.v.GoodsDetailBizContainerLynxView", "com_ss_android_ugc_aweme_trade_goods_container_view_GoodsDetailBizContainerLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (getWidth() > 1 && getHeight() > 1) {
            this.P3.LIZIZ(getModel(), getTrackManagerProvider(), DimensUtilKt.getPx2Dp(Integer.valueOf(getWidth())), DimensUtilKt.getPx2Dp(Integer.valueOf(getHeight())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodsDetailBizContainerLynxView(Context context, C16RH pages, InterfaceC20811916Pi preloadManagerProvider, InterfaceC20813116Pu preBizApiRequestProvider, InterfaceC20812616Pp trackManagerProvider, InterfaceC2178208Yn recoverProvider, C16RO renderStateManager, InterfaceC20806616Nh frameInfoProvider, InterfaceC20822816Tn breakPointProvider) {
        super(context, pages, preloadManagerProvider, preBizApiRequestProvider, trackManagerProvider, recoverProvider, renderStateManager, breakPointProvider);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(preloadManagerProvider, "preloadManagerProvider");
        Intrinsics.checkNotNullParameter(preBizApiRequestProvider, "preBizApiRequestProvider");
        Intrinsics.checkNotNullParameter(trackManagerProvider, "trackManagerProvider");
        Intrinsics.checkNotNullParameter(recoverProvider, "recoverProvider");
        Intrinsics.checkNotNullParameter(renderStateManager, "renderStateManager");
        Intrinsics.checkNotNullParameter(frameInfoProvider, "frameInfoProvider");
        Intrinsics.checkNotNullParameter(breakPointProvider, "breakPointProvider");
        this.P3 = frameInfoProvider;
        this.k4 = new Rect();
        this.o4 = new CopyOnWriteArrayList<>();
    }
}
