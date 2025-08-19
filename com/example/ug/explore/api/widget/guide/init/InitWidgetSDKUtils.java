package com.example.ug.explore.api.widget.guide.init;

import X.C1112760exD;
import X.C1112770exE;
import X.C1116830f3m;
import X.C1116950f3y;
import X.C1117860f5R;
import X.C1122320fCd;
import X.C1669160tQd;
import X.InterfaceC1112780exF;
import X.InterfaceC1116930f3w;
import X.InterfaceC934300aJN;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.WidgetServiceImpl;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.example.ug.explore.api.keva.AppWidgetKevaHelper;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.IWidgetService;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS120S1000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class InitWidgetSDKUtils implements InterfaceC1116930f3w {
    public static volatile boolean LIZIZ;
    public static Disposable LIZJ;
    public static Disposable LIZLLL;
    public static final InitWidgetSDKUtils LIZ = new InitWidgetSDKUtils();
    public static final List<InterfaceC1112780exF> LJ = new ArrayList();

    @Override // X.InterfaceC1116920f3v
    public final long LIZIZ() {
        return AppWidgetKevaHelper.LIZ().getLong("xiaomi_jump_to_shortcut_time", 0);
    }

    @Override // X.InterfaceC1116920f3v
    public final void LJII() {
        AppWidgetKevaHelper.LIZ().erase("use_xiaomi_open_shortcut_to_add_recode");
    }

    @Override // X.InterfaceC1116920f3v
    public final void LIZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        AppWidgetKevaHelper.LIZ().storeString("use_xiaomi_open_shortcut_to_add_recode", value);
    }

    @Override // X.InterfaceC1116890f3s
    public final void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WidgetServiceImpl.LJIILJJIL().LIZJ(context);
    }

    @Override // X.InterfaceC1116920f3v
    public final void LJFF(long j) {
        AppWidgetKevaHelper.LIZ().storeLong("xiaomi_jump_to_shortcut_time", j);
    }

    @Override // X.InterfaceC1112800exH
    public final void LJI(InterfaceC1112780exF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) LJ).remove(listener);
    }

    @Override // X.InterfaceC1116900f3t
    public final Class<?> LJIIIIZZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(key);
        if (appWidgetKeyLIZIZ == null) {
            return null;
        }
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZLLL().getClass();
        return AppWidgetMappingsUtil.LIZIZ(appWidgetKeyLIZIZ);
    }

    @Override // X.InterfaceC1116900f3t
    public final boolean isWidgetInstalled(String appWidgetKey) {
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(appWidgetKey);
        if (appWidgetKeyLIZIZ == null) {
            return false;
        }
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZIZ().getClass();
        return InstallStatusUtil.LJIIIIZZ(appWidgetKeyLIZIZ);
    }

    @Override // X.InterfaceC1116890f3s
    public final void showToast(final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        WidgetServiceImpl.LJIILJJIL().LIZ("ug_desktop_client_add_success_popup_show", "toast_default", "", "", "", "");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InitWidgetSDKUtils_showToast");
        transmitHandler.postDelayed(new Runnable() { // from class: X.08U2
            public CallbackRunnable _d_p;
            public final /* synthetic */ int b = 1;

            @Override // java.lang.Runnable
            public final void run() {
                DmtToast.makeNeutralToast(ActivityStack.getValidTopActivity(), message, this.b).show();
            }
        }, 150L);
    }

    @Override // X.InterfaceC1112800exH
    public final void LIZLLL(C1116830f3m listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LIZJ == null) {
            LIZJ = AppMonitor.INSTANCE.getActivityResumedOb().subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(238), 22));
        }
        if (LIZLLL == null) {
            LIZLLL = AppMonitor.INSTANCE.getActivityPausedOb().subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(239), 22));
        }
        ((ArrayList) LJ).add(listener);
    }

    @Override // X.InterfaceC1116890f3s
    public final void LJ(Context context, String pipGuideResource, final Function0<Unit> finishShowPip) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pipGuideResource, "pipGuideResource");
        Intrinsics.checkNotNullParameter(finishShowPip, "finishShowPip");
        if (pipGuideResource.length() == 0) {
            finishShowPip.invoke();
        }
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        C1112770exE c1112770exE = new C1112770exE();
        c1112770exE.LIZIZ = new C1116950f3y(582, 1296, 0L, new ALambdaS120S1000000_25(pipGuideResource, 0), null, 0.0f, 244);
        c1112770exE.LIZJ = new InterfaceC934300aJN() { // from class: X.0exC
            @Override // X.InterfaceC934300aJN
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC934300aJN
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC934300aJN
            public final void LIZJ() {
            }

            @Override // X.InterfaceC934300aJN
            public final void onFailed() {
            }

            @Override // X.InterfaceC934300aJN
            public final void onFirstFrame() {
            }

            @Override // X.InterfaceC934300aJN
            public final void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
            }

            @Override // X.InterfaceC934300aJN
            public final void onShow() {
                String str;
                if (C1669160tQd.LIZIZ()) {
                    str = "floating_window";
                } else {
                    str = "pip_window";
                }
                WidgetServiceImpl.LJIILJJIL().LIZ("ug_desktop_client_add_tutorial_play", "", str, "", "", "widget_add_shortcut_authority");
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null) {
                    TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
                    QmiHandler.setName2(transmitHandler, "InitWidgetSDKUtils$showPipGuideInfo$config$2_onShow");
                    final Function0<Unit> function0 = finishShowPip;
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0Jad
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            function0.invoke();
                        }
                    }, 250L);
                    return;
                }
                finishShowPip.invoke();
            }
        };
        C1112760exD c1112760exD = new C1112760exD(c1112770exE);
        if (C1669160tQd.LIZIZ()) {
            IWidgetService iWidgetServiceLJIILJJIL = WidgetServiceImpl.LJIILJJIL();
            Intrinsics.checkNotNull(validTopActivity);
            iWidgetServiceLJIILJJIL.LJI(validTopActivity, c1112760exD);
            return;
        }
        Intrinsics.checkNotNull(validTopActivity);
        if (C1122320fCd.LIZ(validTopActivity)) {
            Function0<String> function0 = c1112760exD.LIZIZ.LIZLLL;
            if (function0 != null) {
                strInvoke = function0.invoke();
            } else {
                strInvoke = null;
            }
            if (StringUtilKt.isNotNullOrEmpty(strInvoke)) {
                WidgetServiceImpl.LJIILJJIL().LJII(validTopActivity, c1112760exD);
                return;
            }
        }
        finishShowPip.invoke();
    }
}
