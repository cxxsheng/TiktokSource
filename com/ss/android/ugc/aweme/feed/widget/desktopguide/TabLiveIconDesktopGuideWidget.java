package com.ss.android.ugc.aweme.feed.widget.desktopguide;

import X.AbstractC925730a5Y;
import X.C0BE4;
import X.C460350Hug;
import X.C916570Zqm;
import X.C916790Zr8;
import X.C925080a4V;
import X.C925390a50;
import X.C928000a9D;
import X.InterfaceC1110430etS;
import X.InterfaceC916960ZrP;
import Y.AConsumerS112S0100000_25;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.livesdk.preview.base.PreviewDialogPriority;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.widget.desktopguide.TabLiveIconDesktopGuideWidget;
import com.ss.android.ugc.aweme.live.settings.LiveIconWidgetFuideExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class TabLiveIconDesktopGuideWidget extends AbstractC925730a5Y implements InterfaceC916960ZrP {
    public final String o = "live_desktop_business";
    public final String p = "homepage_tablive";
    public final String q = "live_widget_matched";
    public JSONObject r;
    public CompositeDisposable s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10182t;

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC916960ZrP
    public final void c0() {
        DesktopAppServiceImpl.LJIIZILJ().LIZLLL(this.o, this.p);
    }

    @Override // X.InterfaceC916960ZrP
    public final C916570Zqm Y4() {
        PreviewDialogPriority previewDialogPriority = PreviewDialogPriority.TABLIVE_ICON_DESKTOP_GUIDE;
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        C916790Zr8 c916790Zr8 = C925080a4V.LIZ;
        return new C916570Zqm(previewDialogPriority, listEmptyList, C925080a4V.LIZIZ, C925080a4V.LIZ);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        CompositeDisposable compositeDisposable = this.s;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.s = null;
        this.r = null;
        C925390a50.LIZ(this);
        this.f10182t = false;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        this.r = null;
        CompositeDisposable compositeDisposable = this.s;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.s = null;
        C925390a50.LIZ(this);
        this.f10182t = false;
    }

    @Override // X.InterfaceC916960ZrP
    public final void P2() {
        DesktopAppServiceImpl.LJIIZILJ().LJIILIIL(this.o, this.p, new InterfaceC1110430etS() { // from class: X.0fBP
            @Override // X.InterfaceC1110430etS
            public final void LJIILIIL(C1110350etK sceneInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
                Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
            }

            @Override // X.InterfaceC1110430etS
            public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LJ(c1110350etK, c1110230et8);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJFF(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                C1105450elQ.LIZLLL(c1110350etK, c1110250etA);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJII(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
                C0BE4.LIZ.LIZ(this.a.q);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILJJIL(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
                TabLiveIconDesktopGuideWidget tabLiveIconDesktopGuideWidget = this.a;
                tabLiveIconDesktopGuideWidget.getClass();
                C925390a50.LIZ(tabLiveIconDesktopGuideWidget);
            }

            @Override // X.InterfaceC1110430etS
            public final void LIZIZ(C1110350etK sceneInfo, String failType) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(failType, "failType");
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "TabLiveIconDesktopGuideWidget$showDialogAction$1_onDesktopShowFailed");
                final TabLiveIconDesktopGuideWidget tabLiveIconDesktopGuideWidget = this.a;
                transmitHandler.post(new Runnable() { // from class: X.0Zrq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TabLiveIconDesktopGuideWidget tabLiveIconDesktopGuideWidget2 = tabLiveIconDesktopGuideWidget;
                        tabLiveIconDesktopGuideWidget2.getClass();
                        C925390a50.LIZ(tabLiveIconDesktopGuideWidget2);
                    }
                });
            }
        });
        String str = this.o;
        String str2 = this.p;
        JSONObject jSONObject = this.r;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData(str, str2, "media_half_screen", LiveAudienceAvatarConfig.DEFAULT, "0", StringBuilderCache.release(sb), jSONObject);
        DesktopAppManager.INSTANCE.getClass();
        DesktopAppManager.LJIIZILJ(true, desktopRequestData);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.s = compositeDisposable;
        Disposable disposableSubscribe = C0BE4.LIZ.LIZIZ(this.q).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 81), 45));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C928000a9D.LIZ(disposableSubscribe, compositeDisposable);
        Eh().Zk1().onEvent().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 82), 45));
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        String str;
        if (((Boolean) LiveIconWidgetFuideExperiment.LIZ.getValue()).booleanValue()) {
            if (vHPreviewContext != null) {
                str = vHPreviewContext.j;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "homepage_tablive") && !C460350Hug.LIZ(AppContextManager.INSTANCE.getApplicationContext())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
