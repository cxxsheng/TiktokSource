package com.ss.android.ugc.aweme.routemonitor.sdk_impl;

import O.O;
import X.AbstractC1254960ieZ;
import X.C0I1N;
import X.C1148920ftX;
import X.C1250890iY0;
import X.C1250900iY1;
import X.C1251090iYK;
import X.C1251100iYL;
import X.C1251120iYN;
import X.C1251140iYP;
import X.C1251150iYQ;
import X.C1252660iar;
import X.C1252790ib4;
import X.C1252820ib7;
import X.C1253420ic5;
import X.C1253650icS;
import X.C1253790icg;
import X.C1254020id3;
import X.C1254100idB;
import X.C1254160idH;
import X.C1254180idJ;
import X.C1254200idL;
import X.C1254290idU;
import X.C1254330idY;
import X.C1254370idc;
import X.C1254640ie3;
import X.C1255150ies;
import X.C1255330ifA;
import X.C1255410ifI;
import X.C1255440ifL;
import X.C1275550jBm;
import X.C14YL;
import X.C447630HaA;
import X.C815720VsV;
import X.C958940ax7;
import X.InterfaceC1254380idd;
import X.InterfaceC1254390ide;
import X.InterfaceC1254400idf;
import X.InterfaceC1254410idg;
import X.InterfaceC1254420idh;
import X.InterfaceC1254460idl;
import X.InterfaceC1255550ifW;
import android.app.Activity;
import android.app.ActivityThread;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.common.applog.GlobalEventCallback;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.SdkImpl;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.routemonitorapi.LaunchMode;
import com.ss.android.ugc.aweme.routemonitorapi.PresetRouteStage;
import com.ss.android.ugc.aweme.routemonitorapi.RouteResult;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.ss.android.ugc.route_monitor.impl.RouteInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes21.dex */
public final class SdkImpl implements IRouteMonitorApi {
    public static final /* synthetic */ KProperty<Object>[] LJFF;
    public final ArrayList<InterfaceC1254400idf> LIZ = new ArrayList<>();
    public final C1255330ifA LIZIZ = new C1255330ifA(AFLambdaS325S0000000_27.get$arr$(1348));
    public volatile long LIZJ = SystemClock.uptimeMillis();
    public final C1254200idL LIZLLL = new GlobalEventCallback() { // from class: X.0idL
        @Override // com.ss.android.common.applog.GlobalEventCallback
        public final void onEvent(String str, String str2, String str3, long j, long j2, boolean z, String str4) {
            SdkImpl sdkImpl = this.LIZ;
            synchronized (sdkImpl.LIZ) {
                Iterator<InterfaceC1254400idf> it = sdkImpl.LIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    InterfaceC1254400idf next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    next.onEvent(str, str2, str3, j, j2, z, str4);
                }
            }
        }
    };
    public boolean LJ;

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final long LIZJ() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final IInterceptor LIZLLL() {
        return C815720VsV.a;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final C1148920ftX LJIILLIIL() {
        return C1254180idJ.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final C1251120iYN LJJIJIL() {
        return C1251150iYQ.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String getReferrer() {
        return C1251150iYQ.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean isColdBoot() {
        return C1251150iYQ.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean LIZ() {
        return C1255440ifL.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LIZIZ() {
        C1255440ifL.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean LJIJJ() {
        return C1253790icg.LIZIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJIL() {
        C1255440ifL.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean LJIIJJI() {
        RouteMonitorManager.LJIIJJI.getClass();
        return !C1253650icS.LIZ.isEmpty();
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String LJIILIIL() {
        String str;
        C1251120iYN c1251120iYN = C1251150iYQ.LIZLLL;
        if (c1251120iYN == null || (str = c1251120iYN.LJII) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String LJJJI() {
        C1251100iYL c1251100iYL;
        String str;
        C1251120iYN c1251120iYN = C1251150iYQ.LIZLLL;
        if (c1251120iYN == null || (c1251100iYL = c1251120iYN.LIZ) == null || (str = c1251100iYL.LIZ) == null) {
            return "";
        }
        return str;
    }

    public final ArrayList<InterfaceC1254380idd> LJJJJLL() {
        return (ArrayList) this.LIZIZ.getValue(this, LJFF[0]);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String getUrl() {
        String str;
        C1251120iYN c1251120iYN = C1251150iYQ.LIZLLL;
        if (c1251120iYN == null || (str = c1251120iYN.LJ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean isInited() {
        RouteMonitorManager.LJIIJJI.getClass();
        return RouteMonitorManager.LJIILL();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SdkImpl.class, "globalEventListenerV2List", "getGlobalEventListenerV2List()Ljava/util/ArrayList;", 0);
        Reflection.property1(propertyReference1Impl);
        LJFF = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String LJIIZILJ() {
        C1252820ib7 c1252820ib7LIZLLL;
        String str;
        C1251120iYN c1251120iYN = C1251150iYQ.LIZLLL;
        if (c1251120iYN == null || (c1252820ib7LIZLLL = C1252660iar.LIZLLL(c1251120iYN, false)) == null || (str = c1252820ib7LIZLLL.LJFF) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJ() {
        CrashlyticsWrapper.log(4, "RouteMonitorManager", "childProcessActivityOnResume is called.");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null || (currentActivity = ActivityStack.getTopActivity()) != null) {
            LJJJIL(LJJJJJ(currentActivity));
        }
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final LaunchMode getLaunchMode() {
        C1251100iYL sdkLaunchMode = C1251150iYQ.LIZ;
        Intrinsics.checkNotNullParameter(sdkLaunchMode, "sdkLaunchMode");
        if (Intrinsics.areEqual(sdkLaunchMode, C1251100iYL.LIZIZ)) {
            return LaunchMode.MAIN;
        }
        if (Intrinsics.areEqual(sdkLaunchMode, C1251100iYL.LIZJ)) {
            return LaunchMode.PUSH;
        }
        if (Intrinsics.areEqual(sdkLaunchMode, C1251100iYL.LIZLLL)) {
            return LaunchMode.EXTERNAL;
        }
        if (Intrinsics.areEqual(sdkLaunchMode, C1251100iYL.LJ)) {
            return LaunchMode.INNER;
        }
        return LaunchMode.UNKNOWN;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJFF(InterfaceC1255550ifW interfaceC1255550ifW) {
        C1255440ifL.LIZ.LIZLLL(interfaceC1255550ifW);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String LJIIJ(Intent intent) {
        return RouteMonitorManager.LJIIJJI.LJIIIZ(intent);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIL(C1255410ifI c1255410ifI) {
        C1255440ifL.LIZ.LJFF(c1255410ifI);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJJIL(String routeSession) {
        Intrinsics.checkNotNullParameter(routeSession, "routeSession");
        RouteMonitorManager.LJIIJJI.LJIJ(routeSession);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJI(C0I1N listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RouteMonitorManager.LJIIJJI.getClass();
        RouteInstrumentation routeInstrumentation = RouteMonitorManager.LJIIIZ.LIZ;
        if (routeInstrumentation != null) {
            routeInstrumentation.addActivityBeforeOnCreateListener$route_monitor_release(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final Activity LJII(IBinder iBinder) {
        Activity activity = null;
        try {
            ActivityThread activityThreadCurrentActivityThread = ActivityThread.currentActivityThread();
            if (activityThreadCurrentActivityThread != null) {
                activity = activityThreadCurrentActivityThread.getActivity(iBinder);
                return activity;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rou1.sdk.sdk2", "gac", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return activity;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJIIIZ(InterfaceC1254380idd globalEventListener) {
        Intrinsics.checkNotNullParameter(globalEventListener, "globalEventListener");
        synchronized (LJJJJLL()) {
            LJJJJLL().remove(globalEventListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String LJIJ(String routeSession) {
        C1251120iYN c1251120iYN;
        String str;
        Intrinsics.checkNotNullParameter(routeSession, "routeSession");
        RouteMonitorManager.LJIIJJI.getClass();
        C1252820ib7 c1252820ib7LIZJ = C1252660iar.LIZJ(routeSession);
        if (c1252820ib7LIZJ == null || (c1251120iYN = c1252820ib7LIZJ.LJJIFFI) == null || (str = c1251120iYN.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String LJJII(Activity who) {
        Intrinsics.checkNotNullParameter(who, "who");
        String strLJ = C1250890iY0.LJ(who.getIntent());
        LJIIL(who, "onDeeplink", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("session", strLJ)));
        return strLJ;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIIZ(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        final C1252790ib4 c1252790ib4LJI = RouteMonitorManager.LJIIJJI.LJI();
        if (c1252790ib4LJI != null) {
            c1252790ib4LJI.LIZIZ(new Runnable() { // from class: X.0ic1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RouteMonitorManager.LJIIJJI.LJIJ(c1252790ib4LJI.LIZJ(activity));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean LJJIZ(String routeSession) {
        Intrinsics.checkNotNullParameter(routeSession, "routeSession");
        RouteMonitorManager.LJIIJJI.LIZ(routeSession, new C958940ax7("deeplink", "DeepLinkAllow", null));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJJ(C447630HaA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RouteMonitorManager.LJIIJJI.getClass();
        RouteInstrumentation routeInstrumentation = RouteMonitorManager.LJIIIZ.LIZ;
        if (routeInstrumentation != null) {
            routeInstrumentation.addActivityLifeCycleListener$route_monitor_release(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String LJJJJJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1252790ib4 c1252790ib4LJI = RouteMonitorManager.LJIIJJI.LJI();
        if (c1252790ib4LJI != null) {
            return c1252790ib4LJI.LIZJ(activity);
        }
        return C1250890iY0.LJ(activity.getIntent());
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJJJJL(final String routeSession) {
        Intrinsics.checkNotNullParameter(routeSession, "routeSession");
        C1252790ib4 c1252790ib4LJI = RouteMonitorManager.LJIIJJI.LJI();
        if (c1252790ib4LJI != null) {
            c1252790ib4LJI.LIZIZ(new Runnable() { // from class: X.0iYn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1252820ib7 c1252820ib7LIZJ = C1252660iar.LIZJ(routeSession);
                    if (c1252820ib7LIZJ != null) {
                        c1252820ib7LIZJ.LJIIJ();
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJJJL(InterfaceC1254380idd globalEventListener) {
        Intrinsics.checkNotNullParameter(globalEventListener, "globalEventListener");
        synchronized (LJJJJLL()) {
            if (!LJJJJLL().contains(globalEventListener)) {
                LJJJJLL().add(globalEventListener);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean LJJJJLI(Activity page) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intent intent = page.getIntent();
        if (intent == null) {
            return false;
        }
        return intent.getBooleanExtra("need_add_business_stage", false);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJIJI(C14YL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RouteMonitorManager.LJIIJJI.getClass();
        C1253420ic5 c1253420ic5 = RouteMonitorManager.LJIIIZ;
        HashMap<InterfaceC1254460idl, InterfaceC1254420idh> map = C1254290idU.LIZIZ;
        InterfaceC1254420idh c1254370idc = map.get(listener);
        if (c1254370idc == null) {
            c1254370idc = new C1254370idc(listener);
            map.put(listener, c1254370idc);
        }
        RouteInstrumentation routeInstrumentation = c1253420ic5.LIZ;
        if (routeInstrumentation != null) {
            routeInstrumentation.removeActivityChangeListener$route_monitor_release(c1254370idc);
        }
        map.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIIJ(InterfaceC1254410idg instrumentationListener) {
        Intrinsics.checkNotNullParameter(instrumentationListener, "instrumentationListener");
        RouteMonitorManager.LJIIJJI.getClass();
        C1253420ic5 c1253420ic5 = RouteMonitorManager.LJIIIZ;
        HashMap<InterfaceC1254410idg, InterfaceC1254390ide> map = C1254290idU.LIZ;
        InterfaceC1254390ide c1254330idY = map.get(instrumentationListener);
        if (c1254330idY == null) {
            c1254330idY = new C1254330idY(instrumentationListener);
            map.put(instrumentationListener, c1254330idY);
        }
        RouteInstrumentation routeInstrumentation = c1253420ic5.LIZ;
        if (routeInstrumentation != null) {
            routeInstrumentation.removeInstrumentationListener$route_monitor_release(c1254330idY);
        }
        map.remove(instrumentationListener);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIIZI(SsResponse<?> response) {
        String path;
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            path = Uri.parse(response.raw().getUrl()).getPath();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rou1.sdk.rou2.rou8", "notifyAppLogResponse$route_monitor_impl_release", "java/lang/Throwable", ProfileManager.VERSION);
            path = "";
        }
        if (Intrinsics.areEqual(path, "/service/2/app_log/")) {
            C1254100idB.LIZ(response);
        }
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIJ(C1255150ies instrumentationListener) {
        Intrinsics.checkNotNullParameter(instrumentationListener, "instrumentationListener");
        RouteMonitorManager.LJIIJJI.getClass();
        C1253420ic5 c1253420ic5 = RouteMonitorManager.LJIIIZ;
        HashMap<InterfaceC1254410idg, InterfaceC1254390ide> map = C1254290idU.LIZ;
        InterfaceC1254390ide c1254330idY = map.get(instrumentationListener);
        if (c1254330idY == null) {
            c1254330idY = new C1254330idY(instrumentationListener);
            map.put(instrumentationListener, c1254330idY);
        }
        RouteInstrumentation routeInstrumentation = c1253420ic5.LIZ;
        if (routeInstrumentation != null) {
            routeInstrumentation.addInstrumentationListener$route_monitor_release(c1254330idY);
        }
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean LJJIJIIJI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String name = activity.getClass().getName();
        List<String> list = C1254180idJ.LIZ;
        List<String> pushActivityClassNameList = PushService.createIPushApibyMonsterPlugin(false).getPushActivityClassNameList();
        Intrinsics.checkNotNullExpressionValue(pushActivityClassNameList, "getPushActivityClassNameList(...)");
        if (!pushActivityClassNameList.contains(name) && !C1254180idJ.LIZ(name)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String LJJIJLIJ(Intent intent) {
        String strLJIIIZ = RouteMonitorManager.LJIIJJI.LJIIIZ(intent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1250900iY1.LIZ().LJIIIIZZ());
        sb.append('_');
        sb.append(strLJIIIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJJJIZL(InterfaceC1254460idl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RouteMonitorManager.LJIIJJI.getClass();
        C1253420ic5 c1253420ic5 = RouteMonitorManager.LJIIIZ;
        HashMap<InterfaceC1254460idl, InterfaceC1254420idh> map = C1254290idU.LIZIZ;
        InterfaceC1254420idh c1254370idc = map.get(listener);
        if (c1254370idc == null) {
            c1254370idc = new C1254370idc(listener);
            map.put(listener, c1254370idc);
        }
        RouteInstrumentation routeInstrumentation = c1253420ic5.LIZ;
        if (routeInstrumentation != null) {
            routeInstrumentation.addActivityChangeListener$route_monitor_release(c1254370idc);
        }
    }

    @Subscribe
    public final void onABResponse(C1275550jBm event) {
        Intrinsics.checkNotNullParameter(event, "event");
        CrashlyticsWrapper.log(4, "RouteMonitorSdkImpl", "tfe配置更新到本地");
        Application application = C1254020id3.LIZ;
        if (RouteMonitorManager.LJIIJJI.LJ().LJIILL().LJIIIZ) {
            C1254160idH c1254160idH = C1254020id3.LIZLLL;
            if (c1254160idH != null) {
                c1254160idH.LIZIZ = "1.7.0-alpha.416";
            }
            C1254020id3.LJIILIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJIJJLI(SsResponse<?> response) {
        Object next;
        Intrinsics.checkNotNullParameter(response, "response");
        List<Header> listHeaders = response.headers();
        Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
        Iterator<T> it = listHeaders.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Header) next).getName(), "aweme_growth_customs_cert")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Header header = (Header) next;
        if (header != null) {
            String value = header.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Iterator it2 = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                String str = (String) it2.next();
                if (StringsKt__StringsJVMKt.startsWith$default(str, "hook_version=", false, 2, null)) {
                    String strSubstring = str.substring(13);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    try {
                        Application application = C1254020id3.LIZ;
                        C1254020id3.LJIIL(Integer.parseInt(strSubstring));
                        break;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rou1.sdk.rou2.rou8", "hhodve", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
        C1254100idB.LIZ(response);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01d9  */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, kotlin.jvm.internal.ALambdaS858S0100000_27] */
    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(long r11) {
        /*
            Method dump skipped, instructions count: 741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.routemonitor.sdk_impl.SdkImpl.LJJI(long):void");
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJIIIIZZ(String str, AbstractC1254960ieZ abstractC1254960ieZ) {
        C1255440ifL.LIZ.LIZJ(str, abstractC1254960ieZ);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIFFI(Intent intent, String session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(intent, "intent");
        C1250890iY0.LJIIIIZZ(intent, session);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIII(Intent deeplinkActivityIntent, String preloadTickets) {
        Intrinsics.checkNotNullParameter(preloadTickets, "preloadTickets");
        Intrinsics.checkNotNullParameter(deeplinkActivityIntent, "deeplinkActivityIntent");
        C1251140iYP.LIZLLL(deeplinkActivityIntent, preloadTickets);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIJL(Method method, Activity activity) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(activity, "activity");
        RouteMonitorManager.LJIIJJI.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, RouteMonitorManager.LJIIIZ.LIZ, new Object[]{activity});
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.lang.String r10, org.json.JSONObject r11) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.routemonitor.sdk_impl.SdkImpl.LJ(java.lang.String, org.json.JSONObject):void");
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJIILL(String routeSession, String key, String value) {
        Intrinsics.checkNotNullParameter(routeSession, "routeSession");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        RouteMonitorManager.LJIIJJI.LIZIZ(routeSession, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(key, value)));
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIJIIJIL(Intent intent, String str, String str2) {
        C1251120iYN.LJIIL.getClass();
        C1251150iYQ.LJ = C1251090iYK.LIZ(null, intent, str, str2);
        C1251120iYN c1251120iYN = C1251150iYQ.LJ;
        if (c1251120iYN != null) {
            c1251120iYN.LIZJ = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJJJ(final Activity activity, final int i, final String businessErrorMsg) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(businessErrorMsg, "businessErrorMsg");
        final C1252790ib4 c1252790ib4LJI = RouteMonitorManager.LJIIJJI.LJI();
        if (c1252790ib4LJI != null) {
            c1252790ib4LJI.LIZIZ(new Runnable() { // from class: X.0ic0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RouteMonitorManager.LJIIJJI.LJIIZILJ(i, c1252790ib4LJI.LIZJ(activity), businessErrorMsg);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean LJJJJI(String routeSession, PresetRouteStage presetRouteStage, Map map) {
        Intrinsics.checkNotNullParameter(routeSession, "routeSession");
        Intrinsics.checkNotNullParameter(presetRouteStage, "presetRouteStage");
        RouteMonitorManager.LJIIJJI.LIZ(routeSession, new C958940ax7("deeplink", presetRouteStage.name(), map));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean LJIIL(final Activity activity, String stageDescribe, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(stageDescribe, "stageDescribe");
        RouteMonitorManager routeMonitorManager = RouteMonitorManager.LJIIJJI;
        String name = activity.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        final C958940ax7 c958940ax7 = new C958940ax7(name, stageDescribe, map);
        final C1252790ib4 c1252790ib4LJI = routeMonitorManager.LJI();
        if (c1252790ib4LJI != null) {
            c1252790ib4LJI.LIZIZ(new Runnable() { // from class: X.0iby
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RouteMonitorManager.LJIIJJI.LIZ(c1252790ib4LJI.LIZJ(activity), c958940ax7);
                }
            });
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIIJZLJL(String session, RouteResult routeResult, String errMsg) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(routeResult, "routeResult");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPageStackErrorStateAndReport() called with: session = ");
        sb.append(session);
        sb.append(", routeResult = ");
        sb.append(routeResult);
        sb.append(", errMsg = ");
        sb.append(errMsg);
        CrashlyticsWrapper.log(4, "RouteMonitorSdkImpl", StringBuilderCache.release(sb));
        RouteMonitorManager.LJIIJJI.LJIIZILJ(routeResult.errorCode, session, errMsg);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJIILJJIL(Activity activity, String finalPath, String str, boolean z, String str2, String str3) {
        String strLJ;
        Intrinsics.checkNotNullParameter(finalPath, "finalPath");
        if (activity == null) {
            try {
                activity = ActivityStack.getValidTopActivity();
                if (activity == null) {
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rou1.sdk.FdslhHelper", "tryReportFdslhFeedRouteResult", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        RouteMonitorManager routeMonitorManager = RouteMonitorManager.LJIIJJI;
        C1252790ib4 c1252790ib4LJI = routeMonitorManager.LJI();
        if (c1252790ib4LJI != null) {
            strLJ = c1252790ib4LJI.LIZJ(activity);
        } else {
            strLJ = C1250890iY0.LJ(activity.getIntent());
        }
        Log.d("FdslhHelper", O.C("tryReportFdslhFeedRouteResult session ", strLJ, " gdLabel ", str, " pushGids ", str2));
        if (!TextUtils.isEmpty(strLJ) && C1254640ie3.LIZIZ(str) && C1254640ie3.LIZJ(strLJ)) {
            routeMonitorManager.LIZIZ(strLJ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("push_detail_path", finalPath)));
            if (TextUtils.isEmpty(str2)) {
                routeMonitorManager.LJIIZILJ(RouteResult.FAIL_PUSH_DETAIL_GID_EMPTY.errorCode, strLJ, "gid empty");
            } else if (!z) {
                routeMonitorManager.LJIIZILJ(RouteResult.FAIL_PUSH_DETAIL_NETWORK_ERROR.errorCode, strLJ, "network error");
            } else if (!TextUtils.equals(str3, str2)) {
                routeMonitorManager.LJIIZILJ(RouteResult.FAIL_PUSH_DETAIL_FIRST_GID_ERROR.errorCode, strLJ, "first gid error");
            }
        }
    }
}
