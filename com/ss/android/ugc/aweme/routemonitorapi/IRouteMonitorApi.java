package com.ss.android.ugc.aweme.routemonitorapi;

import X.AbstractC1254960ieZ;
import X.C0I1N;
import X.C1148920ftX;
import X.C1251120iYN;
import X.C1255150ies;
import X.C1255410ifI;
import X.C14YL;
import X.C447630HaA;
import X.InterfaceC1254380idd;
import X.InterfaceC1254410idg;
import X.InterfaceC1254460idl;
import X.InterfaceC1255550ifW;
import android.app.Activity;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.router.interceptor.IInterceptor;
import java.lang.reflect.Method;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public interface IRouteMonitorApi {
    boolean LIZ();

    void LIZIZ();

    long LIZJ();

    IInterceptor LIZLLL();

    void LJ(String str, JSONObject jSONObject);

    void LJFF(InterfaceC1255550ifW interfaceC1255550ifW);

    void LJI(C0I1N c0i1n);

    Activity LJII(IBinder iBinder);

    void LJIIIIZZ(String str, AbstractC1254960ieZ abstractC1254960ieZ);

    void LJIIIZ(InterfaceC1254380idd interfaceC1254380idd);

    String LJIIJ(Intent intent);

    boolean LJIIJJI();

    boolean LJIIL(Activity activity, String str, Map<String, String> map);

    String LJIILIIL();

    void LJIILJJIL(Activity activity, String str, String str2, boolean z, String str3, String str4);

    void LJIILL(String str, String str2, String str3);

    C1148920ftX LJIILLIIL();

    String LJIIZILJ();

    String LJIJ(String str);

    void LJIJI(C14YL c14yl);

    boolean LJIJJ();

    void LJIJJLI(SsResponse<?> ssResponse);

    void LJIL();

    void LJJ();

    void LJJI(long j);

    void LJJIFFI(Intent intent, String str);

    String LJJII(Activity activity);

    void LJJIII(Intent intent, String str);

    void LJJIIJ(InterfaceC1254410idg interfaceC1254410idg);

    void LJJIIJZLJL(String str, RouteResult routeResult, String str2);

    void LJJIIZ(Activity activity);

    void LJJIIZI(SsResponse<?> ssResponse);

    void LJJIJ(C1255150ies c1255150ies);

    boolean LJJIJIIJI(Activity activity);

    void LJJIJIIJIL(Intent intent, String str, String str2);

    C1251120iYN LJJIJIL();

    void LJJIJL(Method method, Activity activity);

    String LJJIJLIJ(Intent intent);

    void LJJIL(C1255410ifI c1255410ifI);

    boolean LJJIZ(String str);

    void LJJJ(C447630HaA c447630HaA);

    String LJJJI();

    void LJJJIL(String str);

    void LJJJJ(Activity activity, int i, String str);

    boolean LJJJJI(String str, PresetRouteStage presetRouteStage, Map map);

    void LJJJJIZL(InterfaceC1254460idl interfaceC1254460idl);

    String LJJJJJ(Activity activity);

    void LJJJJJL(String str);

    void LJJJJL(InterfaceC1254380idd interfaceC1254380idd);

    boolean LJJJJLI(Activity activity);

    LaunchMode getLaunchMode();

    String getReferrer();

    String getUrl();

    boolean isColdBoot();

    boolean isInited();
}
