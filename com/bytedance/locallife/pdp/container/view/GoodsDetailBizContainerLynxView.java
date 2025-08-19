package com.bytedance.locallife.pdp.container.view;

import X.C0XNL;
import X.C16PC;
import X.C16RG;
import X.C16RN;
import X.C16UC;
import X.C16UE;
import X.C16VR;
import X.C1906080zal;
import X.C1907580zdB;
import X.C1910160zhL;
import X.C605102Hm;
import X.InterfaceC1912620zlJ;
import X.InterfaceC1916930zsG;
import X.InterfaceC1918250zuO;
import X.InterfaceC20811816Ph;
import X.InterfaceC20812516Po;
import X.InterfaceC20822716Tm;
import X.InterfaceC2177708Yi;
import X.ViewTreeObserverOnGlobalLayoutListenerC20821916Te;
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
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.DelegateStatus;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.pdp.biz.common.frame.FrameInfo;
import com.bytedance.locallife.pdp.container.view.GoodsDetailBizContainerLynxView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class GoodsDetailBizContainerLynxView extends GoodsDetailBaseLynxView {
    public final InterfaceC1918250zuO P3;
    public Boolean V3;
    public boolean b4;
    public Rect k4;
    public ViewTreeObserverOnGlobalLayoutListenerC20821916Te l4;
    public int m4;
    public int n4;
    public final CopyOnWriteArrayList<InterfaceC1916930zsG<?>> o4;

    @Override // com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    private final Rect getWindowBounds() {
        return this.k4;
    }

    @Override // com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView
    public final void LJLJJI() {
        LJLJLLL();
    }

    private final Rect getLynxViewBounds() {
        int width = getWidth();
        int height = getHeight();
        int i = this.m4;
        int i2 = this.n4;
        return new Rect(i, i2, width + i, height + i2);
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final void LJJLIIIIJ() {
        super.LJJLIIIIJ();
        Iterator<InterfaceC1916930zsG<?>> it = this.o4.iterator();
        while (it.hasNext()) {
            it.next().onAppEnterBackground();
        }
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final void LJJLIIIJLLLLLLLZ() {
        super.LJJLIIIJLLLLLLLZ();
        Iterator<InterfaceC1916930zsG<?>> it = this.o4.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final void LJJLIIJ() {
        super.LJJLIIJ();
        Iterator<InterfaceC1916930zsG<?>> it = this.o4.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
    }

    @Override // com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView
    public final void LJLJJL() {
        super.LJLJJL();
        this.k4 = new Rect();
        this.m4 = 0;
        this.n4 = 0;
        this.l4 = null;
    }

    @Override // com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView, com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void onResume() {
        super.onResume();
        Iterator<InterfaceC1916930zsG<?>> it = this.o4.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    @Override // com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView, com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        ViewTreeObserverOnGlobalLayoutListenerC20821916Te viewTreeObserverOnGlobalLayoutListenerC20821916Te = this.l4;
        if (viewTreeObserverOnGlobalLayoutListenerC20821916Te != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC20821916Te);
        }
        super.onDestroy();
        Iterator<InterfaceC1916930zsG<?>> it = this.o4.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        this.o4.clear();
    }

    public final void LJLJLLL() {
        if (this.b4) {
            InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
            if (interfaceC1912620zlJLJIIIIZZ != null) {
                interfaceC1912620zlJLJIIIIZZ.i("GoodsDetailBizContainerL", "startPayFooterVisibleCheck: already start");
                return;
            }
            return;
        }
        this.b4 = true;
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ2 = HostServiceUtilsKt.LJIIIIZZ();
        if (interfaceC1912620zlJLJIIIIZZ2 != null) {
            interfaceC1912620zlJLJIIIIZZ2.i("GoodsDetailBizContainerL", "startPayFooterVisibleCheck");
        }
        Disposable disposableSubscribe = Observable.just("").delay(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42(this, 33));
        if (disposableSubscribe != null) {
            getCompositeDisposable().add(disposableSubscribe);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.16Te] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView, com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() throws NumberFormatException {
        String str;
        String str2;
        boolean z;
        DitoNode ditoNode;
        Map<String, String> template;
        DitoNode ditoNode2;
        Map<String, String> template2;
        super.LJJIL();
        ?? model = getModel();
        LynxView lynxView = null;
        if (model != 0 && (ditoNode2 = model.LIZIZ.LIZ) != null && (template2 = ditoNode2.getTemplate()) != null) {
            str = template2.get("url");
        } else {
            str = null;
        }
        String strLIZJ = C605102Hm.LIZJ(str);
        ?? model2 = getModel();
        if (model2 != 0 && (ditoNode = model2.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
            str2 = template.get("url");
        } else {
            str2 = null;
        }
        String strLIZIZ = C605102Hm.LIZIZ(str2);
        if (this.V3 == null) {
            String strLIZ = getRecoverProvider().LIZ();
            String strLIZJ2 = C605102Hm.LIZJ(strLIZ);
            String strLIZIZ2 = C605102Hm.LIZIZ(strLIZ);
            if (Intrinsics.areEqual(strLIZJ, strLIZJ2) && Intrinsics.areEqual(strLIZIZ, strLIZIZ2)) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            this.V3 = boolValueOf;
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                this.l4 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.16Te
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
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.16Sl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GoodsDetailBizContainerLynxView goodsDetailBizContainerLynxView = this.a;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(goodsDetailBizContainerLynxView, goodsDetailBizContainerLynxView.k4);
                        boolean z2 = C1910470zhq.LIZ;
                        ViewGroup viewGroupLIZLLL = C1910470zhq.LIZLLL(this.a);
                        if (viewGroupLIZLLL != null) {
                            GoodsDetailBizContainerLynxView goodsDetailBizContainerLynxView2 = this.a;
                            if (viewGroupLIZLLL.getHeight() == 0 && goodsDetailBizContainerLynxView2.k4.top == 0) {
                                int statusBarHeight = StatusBarUtils.getStatusBarHeight(goodsDetailBizContainerLynxView2.getContext());
                                Rect rect = goodsDetailBizContainerLynxView2.k4;
                                rect.set(rect.left, rect.top + statusBarHeight, rect.right, rect.bottom + statusBarHeight);
                            }
                        }
                    }
                });
            }
        }
        ?? model3 = getModel();
        if (model3 != 0 && C1910160zhL.LJ(model3)) {
            return;
        }
        String str3 = getDitoViewModel().z.get("dito_trace_session_id");
        String str4 = getDitoViewModel().z.get("product_id");
        DitoPage ditoPage = getDitoViewModel().y;
        IPoiLynxKitDelegate delegate = getDelegate();
        View view = getPage().getFragment().getView();
        View realView = getRealView();
        if (realView instanceof LynxView) {
            lynxView = (LynxView) realView;
        }
        C16UE c16ue = new C16UE(str3, str4, strLIZIZ, ditoPage, delegate, view, lynxView, getDitoViewModel().B);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C16VR c16vrLIZ = C16UC.LIZ(c16ue, context);
        if (c16vrLIZ == null) {
            return;
        }
        this.o4.addIfAbsent(c16vrLIZ);
    }

    public final void LJLJL() {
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
    /* JADX WARN: Type inference failed for: r0v12, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView, com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        String str;
        String str2;
        DitoNode ditoNode;
        Map<String, String> template;
        DitoNode ditoNode2;
        Map<String, String> template2;
        super.onCreate();
        Integer num = (Integer) HostServiceUtilsKt.LJIJJ().LIZJ("gd_android_fmp_exclude_footer", Integer.TYPE, 0);
        if (num != null && num.intValue() == 1) {
            ?? model = getModel();
            if (model != 0 && (ditoNode2 = model.LIZIZ.LIZ) != null && (template2 = ditoNode2.getTemplate()) != null) {
                str = template2.get("url");
            } else {
                str = null;
            }
            String strLIZJ = C605102Hm.LIZJ(str);
            ?? model2 = getModel();
            if (model2 != 0 && (ditoNode = model2.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
                str2 = template.get("url");
            } else {
                str2 = null;
            }
            String strLIZIZ = C605102Hm.LIZIZ(str2);
            if (StringsKt__StringsKt.contains$default((CharSequence) strLIZJ, (CharSequence) "goodsdetail_groupon_lynx_components", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) strLIZIZ, (CharSequence) "detail_pay_footer", false, 2, (Object) null)) {
                setTag(C1907580zdB.LIZIZ, Boolean.TRUE);
            }
        }
        ?? model3 = getModel();
        if (model3 == 0 || !C1910160zhL.LJ(model3)) {
            LJLJLLL();
        }
        FrameInfo frameInfoLIZ = this.P3.LIZ(getModel(), getTrackManagerProvider());
        if (frameInfoLIZ != null) {
            LJIIIZ(frameInfoLIZ.LIZ());
        }
    }

    @Override // com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView, com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.con.v.GoodsDetailBizContainerLynxView", "com_bytedance_locallife_pdp_container_view_GoodsDetailBizContainerLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (getWidth() > 1 && getHeight() > 1) {
            this.P3.LIZIZ(getModel(), getTrackManagerProvider(), C1906080zal.LIZLLL(Integer.valueOf(getWidth())), C1906080zal.LIZLLL(Integer.valueOf(getHeight())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodsDetailBizContainerLynxView(Context context, C16RG pages, InterfaceC20811816Ph preloadManagerProvider, C16PC preBizApiRequestProvider, InterfaceC20812516Po trackManagerProvider, InterfaceC2177708Yi recoverProvider, C16RN renderStateManager, InterfaceC1918250zuO frameInfoProvider, InterfaceC20822716Tm breakPointProvider) {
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
