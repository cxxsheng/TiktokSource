package com.ss.android.ugc.aweme.routemonitor;

import X.AbstractC1254960ieZ;
import X.C0I1N;
import X.C1148920ftX;
import X.C1251120iYN;
import X.C1251150iYQ;
import X.C1254180idJ;
import X.C1255150ies;
import X.C1255410ifI;
import X.C14YL;
import X.C447630HaA;
import X.C815720VsV;
import X.InterfaceC1254380idd;
import X.InterfaceC1254410idg;
import X.InterfaceC1254460idl;
import X.InterfaceC1255550ifW;
import android.app.Activity;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.SdkImpl;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.routemonitorapi.LaunchMode;
import com.ss.android.ugc.aweme.routemonitorapi.PresetRouteStage;
import com.ss.android.ugc.aweme.routemonitorapi.RouteResult;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class RouteMonitor implements IRouteMonitorApi {
    public static volatile RouteMonitor LIZIZ;
    public final /* synthetic */ SdkImpl LIZ = new SdkImpl();

    public static RouteMonitor LJJJJZ() {
        if (LIZIZ == null) {
            synchronized (RouteMonitor.class) {
                if (LIZIZ == null) {
                    LIZIZ = new RouteMonitor();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final IInterceptor LIZLLL() {
        this.LIZ.getClass();
        return C815720VsV.a;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJ(String str, JSONObject jSONObject) {
        this.LIZ.LJ(str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJFF(InterfaceC1255550ifW interfaceC1255550ifW) {
        this.LIZ.LJFF(interfaceC1255550ifW);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJI(C0I1N listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJI(listener);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final Activity LJII(IBinder iBinder) {
        return this.LIZ.LJII(iBinder);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJIIIIZZ(String str, AbstractC1254960ieZ abstractC1254960ieZ) {
        this.LIZ.LJIIIIZZ("startActivity", abstractC1254960ieZ);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJIIIZ(InterfaceC1254380idd globalEventListener) {
        Intrinsics.checkNotNullParameter(globalEventListener, "globalEventListener");
        this.LIZ.LJIIIZ(globalEventListener);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String LJIIJ(Intent intent) {
        return this.LIZ.LJIIJ(intent);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean LJIIL(Activity activity, String stageDescribe, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(stageDescribe, "stageDescribe");
        this.LIZ.LJIIL(activity, stageDescribe, map);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJIILJJIL(Activity activity, String finalPath, String str, boolean z, String str2, String str3) {
        Intrinsics.checkNotNullParameter(finalPath, "finalPath");
        this.LIZ.LJIILJJIL(activity, finalPath, str, z, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJIILL(String routeSession, String key, String value) {
        Intrinsics.checkNotNullParameter(routeSession, "routeSession");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.LJIILL(routeSession, key, value);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String LJIJ(String routeSession) {
        Intrinsics.checkNotNullParameter(routeSession, "routeSession");
        return this.LIZ.LJIJ(routeSession);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJIJI(C14YL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJIJI(listener);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean LJIJJ() {
        return this.LIZ.LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJIJJLI(SsResponse<?> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ.LJIJJLI(response);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJ() {
        this.LIZ.LJJ();
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJI(long j) {
        this.LIZ.LJJI(j);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIFFI(Intent intent, String session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.LIZ.LJJIFFI(intent, session);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String LJJII(Activity who) {
        Intrinsics.checkNotNullParameter(who, "who");
        return this.LIZ.LJJII(who);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIII(Intent deeplinkActivityIntent, String preloadTickets) {
        Intrinsics.checkNotNullParameter(preloadTickets, "preloadTickets");
        Intrinsics.checkNotNullParameter(deeplinkActivityIntent, "deeplinkActivityIntent");
        this.LIZ.LJJIII(deeplinkActivityIntent, preloadTickets);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIIJ(InterfaceC1254410idg instrumentationListener) {
        Intrinsics.checkNotNullParameter(instrumentationListener, "instrumentationListener");
        this.LIZ.LJJIIJ(instrumentationListener);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIIJZLJL(String session, RouteResult routeResult, String errMsg) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(routeResult, "routeResult");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.LIZ.LJJIIJZLJL(session, routeResult, errMsg);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LJJIIZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIIZI(SsResponse<?> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ.LJJIIZI(response);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIJ(C1255150ies instrumentationListener) {
        Intrinsics.checkNotNullParameter(instrumentationListener, "instrumentationListener");
        this.LIZ.LJJIJ(instrumentationListener);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean LJJIJIIJI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJJIJIIJI(activity);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIJIIJIL(Intent intent, String str, String str2) {
        this.LIZ.LJJIJIIJIL(intent, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIJL(Method method, Activity activity) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LJJIJL(method, activity);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String LJJIJLIJ(Intent intent) {
        return this.LIZ.LJJIJLIJ(intent);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJIL(C1255410ifI c1255410ifI) {
        this.LIZ.LJJIL(c1255410ifI);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean LJJIZ(String routeSession) {
        Intrinsics.checkNotNullParameter(routeSession, "routeSession");
        this.LIZ.LJJIZ(routeSession);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJJ(C447630HaA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJJJ(listener);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String LJJJI() {
        return this.LIZ.LJJJI();
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJJIL(String routeSession) {
        Intrinsics.checkNotNullParameter(routeSession, "routeSession");
        this.LIZ.LJJJIL(routeSession);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJJJ(Activity activity, int i, String businessErrorMsg) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(businessErrorMsg, "businessErrorMsg");
        this.LIZ.LJJJJ(activity, i, businessErrorMsg);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean LJJJJI(String routeSession, PresetRouteStage presetRouteStage, Map map) {
        Intrinsics.checkNotNullParameter(routeSession, "routeSession");
        Intrinsics.checkNotNullParameter(presetRouteStage, "presetRouteStage");
        this.LIZ.LJJJJI(routeSession, presetRouteStage, map);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJJJIZL(InterfaceC1254460idl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJJJJIZL(listener);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String LJJJJJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJJJJJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJJJJL(String routeSession) {
        Intrinsics.checkNotNullParameter(routeSession, "routeSession");
        this.LIZ.LJJJJJL(routeSession);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJJJJL(InterfaceC1254380idd globalEventListener) {
        Intrinsics.checkNotNullParameter(globalEventListener, "globalEventListener");
        this.LIZ.LJJJJL(globalEventListener);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean LJJJJLI(Activity page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return this.LIZ.LJJJJLI(page);
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final LaunchMode getLaunchMode() {
        return this.LIZ.getLaunchMode();
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String getUrl() {
        return this.LIZ.getUrl();
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean isInited() {
        return this.LIZ.isInited();
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final long LIZJ() {
        return this.LIZ.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final C1148920ftX LJIILLIIL() {
        this.LIZ.getClass();
        return C1254180idJ.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final void LJIL() {
        this.LIZ.LJIL();
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final C1251120iYN LJJIJIL() {
        this.LIZ.getClass();
        return C1251150iYQ.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final String getReferrer() {
        this.LIZ.getClass();
        return C1251150iYQ.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi
    public final boolean isColdBoot() {
        this.LIZ.getClass();
        return C1251150iYQ.LIZJ;
    }

    public static IRouteMonitorApi LJJJJLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRouteMonitorApi.class, false);
        if (serviceFromMap != null) {
            return (IRouteMonitorApi) serviceFromMap;
        }
        return LJJJJZ();
    }
}
