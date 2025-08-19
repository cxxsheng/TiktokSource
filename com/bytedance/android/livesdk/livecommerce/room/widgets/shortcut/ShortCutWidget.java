package com.bytedance.android.livesdk.livecommerce.room.widgets.shortcut;

import X.C0OTH;
import X.C0OV6;
import X.C15Z7;
import X.C15ZS;
import X.C1800306uc;
import X.C1EM1;
import X.C1EM4;
import X.C20601215cd;
import X.C2319208w7;
import X.C2344151Gig;
import X.C2346411GmK;
import X.C2346791Gmw;
import X.C321390Cc2;
import X.C622230OLy;
import X.C624680OVj;
import X.InterfaceC2344321Gix;
import X.InterfaceC2344371Gj2;
import Y.AConsumerS138S0100000_51;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.ECRect;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.monitor.process.ProcessDomain;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.model.LiveCommonMessage;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.FlashController;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function4;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ShortCutWidget extends C15ZS implements InterfaceC2344321Gix {
    public static final C2346791Gmw Companion = new Object() { // from class: X.1Gmw
    };
    public final Context context;
    public CompositeDisposable disposables;
    public final C2346411GmK ecContext;
    public final FlashController flashController;
    public DialogFragment fragment;
    public final InterfaceC2344371Gj2 iLiveRoomViewHandler;
    public long lastClickTime;
    public C1EM1<?> popup;
    public View realView;
    public final C0OV6 roomContextController;

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public View getView() {
        View view = this.realView;
        if (view != null) {
            return view;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onUnload() {
        super.onUnload();
        this.disposables.clear();
        DialogFragment dialogFragment = this.fragment;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
    }

    public final void dismissPopup() {
        PopupWindow popupWindow;
        PopupWindow popupWindow2;
        C1EM1<?> c1em1 = this.popup;
        if (c1em1 != null && (popupWindow = c1em1.a) != null && popupWindow.isShowing() && (popupWindow2 = c1em1.a) != null && popupWindow2.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(c1em1.a);
        }
    }

    private final void onViewAttached() {
        ECLogService.INSTANCE.tag("ShortCutWidget").d("onViewAttached");
        handleGuide();
        reportAnchorFlashSaleEntranceShow();
    }

    private final void reportAnchorFlashSaleEntranceShow() {
        LiveRoomParams liveRoomParamsLJJJIL = this.roomContextController.LJJJIL();
        if (liveRoomParamsLJJJIL != null) {
            C622230OLy c622230OLy = new C622230OLy("livesdk_show_anchor_flash_sale_entrance", liveRoomParamsLJJJIL);
            c622230OLy.LIZJ("page_name", "live_stream");
            c622230OLy.LIZJ("entrance_name", "flash_buy");
            c622230OLy.LJII(null);
        }
    }

    public final void goShowLiveFlashFragment() {
        C15Z7.LIZJ(ProcessDomain.LIVE, "开播页", "打开闪购列表");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (System.currentTimeMillis() - 2500 >= this.lastClickTime) {
            this.lastClickTime = System.currentTimeMillis();
            FlashController flashController = this.flashController;
            Context context = this.context;
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", "sg_float");
            flashController.LJJJJZI(context, bundle, Long.valueOf(jElapsedRealtime), new ALambdaS935S0100000_51(this, 119));
        }
    }

    private final void handleGuide() {
        ECLogService eCLogService = ECLogService.INSTANCE;
        eCLogService.tag("ShortCutWidget").d("handleGuide");
        ECSPService eCSPService = ECSPService.INSTANCE;
        if (!eCSPService.getBoolean("ec_create_flash_guide", false)) {
            eCLogService.tag("ShortCutWidget").d("handleGuide show success");
            eCSPService.setBoolean("ec_create_flash_guide", true);
            View viewInflate = PluginResourcesKt.inflate(this.context, R.layout.__res_0x7f0d0d89, null, false);
            C1EM4 c1em4 = new C1EM4(this.context);
            c1em4.c = viewInflate;
            c1em4.h = true;
            c1em4.LIZ();
            this.popup = c1em4;
            View view = this.realView;
            if (view != null) {
                c1em4.LJ(view, 2, 1, C1800306uc.LIZ(40.0f), C1800306uc.LIZ(5.0f));
                Context context = this.context;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                Lifecycle lifecycle = ((ComponentActivity) context).getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                C2319208w7.LIZ(5000L, LifecycleKt.getCoroutineScope(lifecycle), new ALambdaS882S0100000_51(this, 140));
                return;
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onLoad() {
        super.onLoad();
        this.realView = PluginResourcesKt.inflate(this.context, R.layout.__res_0x7f0d0d88, null, false);
        C2344151Gig.LIZJ(this.roomContextController, this.ecContext.pl1().getValue()).LJJIIJ().LJJJJLL("LiveCommonMessage", this);
        Observable observableCombineLatest = Observable.combineLatest(this.ecContext.tl1().onValueChanged(), this.ecContext.ll1().onValueChanged(), this.ecContext.vl1().onValueChanged(), this.ecContext.ul1().onValueChanged(), new Function4() { // from class: X.1GmU
            @Override // io.reactivex.functions.Function4
            public final Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
                Boolean isFlashOpen = (Boolean) obj;
                Boolean hasFlashAuth = (Boolean) obj2;
                Boolean isInKtv = (Boolean) obj3;
                Boolean isInDrawGuessGame = (Boolean) obj4;
                Intrinsics.checkNotNullParameter(isFlashOpen, "isFlashOpen");
                Intrinsics.checkNotNullParameter(hasFlashAuth, "hasFlashAuth");
                Intrinsics.checkNotNullParameter(isInKtv, "isInKtv");
                Intrinsics.checkNotNullParameter(isInDrawGuessGame, "isInDrawGuessGame");
                return Boolean.valueOf(this.LIZ.canShowFlashEntrance(isFlashOpen.booleanValue(), hasFlashAuth.booleanValue(), isInKtv.booleanValue(), isInDrawGuessGame.booleanValue()));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCombineLatest, "combineLatest(...)");
        SchedulerUtilKt.io2main(observableCombineLatest).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this, 120), 22));
        View view = this.realView;
        if (view != null) {
            C321390Cc2.LIZIZ(view, null, null, new ALambdaS935S0100000_51(this, BuildConfig.VERSION_CODE));
        }
        handleShortCutOpen(canShowFlashEntrance(this.ecContext.tl1().getValue().booleanValue(), this.ecContext.ll1().getValue().booleanValue(), this.ecContext.vl1().getValue().booleanValue(), this.ecContext.ul1().getValue().booleanValue()), "onLoad");
    }

    private final Disposable disposeOnClear(Disposable disposable) {
        this.disposables.add(disposable);
        return disposable;
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onViewAttached(ECRect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        super.onViewAttached(viewContainerLayoutParam);
        onViewAttached();
    }

    @Override // X.C15ZS, X.InterfaceC1447650nfM
    public void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        C624680OVj.LIZ(getView());
    }

    @Override // X.C15ZS, X.InterfaceC1447650nfM
    public void onViewAttached(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        super.onViewAttached(viewContainerLayoutParam);
        onViewAttached();
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onViewWillAttach(ECRect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        C624680OVj.LIZ(getView());
    }

    @Override // X.InterfaceC2344321Gix
    public void onReceive(C0OTH c0oth) {
        if (c0oth instanceof LiveCommonMessage) {
            int i = ((LiveCommonMessage) c0oth).b;
            if (i != 1) {
                if (i == 2) {
                    this.iLiveRoomViewHandler.LJII(this);
                    dismissPopup();
                    ECLiveEntranceMonitor.trace("message hide flash", "ShortCutWidget", false);
                    return;
                }
                return;
            }
            this.iLiveRoomViewHandler.LIZ(this);
            ECLiveEntranceMonitor.trace("message show flash", "ShortCutWidget", false);
        }
    }

    public final void handleShortCutOpen(boolean z, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleShortCutOpen canShow=");
        sb.append(z);
        sb.append(" callFrom=");
        sb.append(str);
        sb.append(" open=");
        sb.append(this.ecContext.tl1().getValue().booleanValue());
        sb.append(" auth=");
        sb.append(this.ecContext.ll1().getValue().booleanValue());
        sb.append(" ktv=");
        sb.append(this.ecContext.vl1().getValue().booleanValue());
        sb.append(" draw=");
        sb.append(this.ecContext.ul1().getValue().booleanValue());
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "ShortCutWidget", false);
        if (z) {
            C20601215cd c20601215cd = new C20601215cd();
            c20601215cd.LIZLLL("biz_name", "展现闪购入口");
            c20601215cd.LJII();
            this.iLiveRoomViewHandler.LIZ(this);
            return;
        }
        this.iLiveRoomViewHandler.LJII(this);
    }

    public ShortCutWidget(Context context, InterfaceC2344371Gj2 iLiveRoomViewHandler, C2346411GmK ecContext, C0OV6 roomContextController) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iLiveRoomViewHandler, "iLiveRoomViewHandler");
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        this.context = context;
        this.iLiveRoomViewHandler = iLiveRoomViewHandler;
        this.ecContext = ecContext;
        this.roomContextController = roomContextController;
        this.disposables = new CompositeDisposable();
        this.flashController = C2344151Gig.LIZJ(roomContextController, ecContext.pl1().getValue()).LJJIIJ().LJJIJ();
    }

    public final boolean canShowFlashEntrance(boolean z, boolean z2, boolean z3, boolean z4) {
        String str;
        if (z && z2 && !z3 && !z4) {
            return true;
        }
        if (!z || !z2) {
            return false;
        }
        ECEventV3 eCEventV3 = new ECEventV3() { // from class: X.1Gmq
        };
        eCEventV3.LIZLLL("anchor_id", this.ecContext.Zk1().getValue());
        if (z3) {
            str = "KTV";
        } else {
            str = "DrawGuessGame";
        }
        eCEventV3.LIZLLL("replace_reason", str);
        eCEventV3.LJII();
        return false;
    }
}
