package com.ss.android.ugc.aweme.bullet.impl;

import X.C1152650fzY;
import X.C1527180pjd;
import X.C1548960qIl;
import X.C1GXE;
import android.webkit.WebView;
import com.bytedance.android.monitor.lynx.LynxMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bullet.api.IBulletMonitorService;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletMonitorService implements IBulletMonitorService {
    public static volatile BulletMonitorService singletonServiceImplInstanceOfSPI;

    public static BulletMonitorService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (BulletMonitorService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new BulletMonitorService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static IBulletMonitorService createIBulletMonitorServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBulletMonitorService.class, z);
        if (serviceFromMap != null) {
            return (IBulletMonitorService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletMonitorService
    public void reportXRequestError(XContextProviderFactory xContextProviderFactory, Map<String, ? extends Object> params) {
        WebView webView;
        Object objCreateFailure;
        String str;
        String str2;
        String str3;
        int iIntValue;
        Integer num;
        Integer num2;
        Object objCreateFailure2;
        String str4;
        String str5;
        String str6;
        int iIntValue2;
        Integer num3;
        Integer num4;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("platform");
        int iIntValue3 = -99;
        if (Intrinsics.areEqual(obj, "LYNX")) {
            LynxView lynxView = (LynxView) C1152650fzY.LIZ(xContextProviderFactory, LynxView.class);
            if (lynxView != null) {
                try {
                    LynxMonitor lynxMonitor = LynxMonitor.LJIIIIZZ;
                    C1548960qIl c1548960qIl = new C1548960qIl();
                    Object obj2 = params.get("url");
                    if (obj2 instanceof String) {
                        str4 = (String) obj2;
                    } else {
                        str4 = null;
                    }
                    c1548960qIl.LIZJ = str4;
                    Object obj3 = params.get("requestErrorCode");
                    if ((obj3 instanceof Integer) && (num4 = (Integer) obj3) != null) {
                        iIntValue3 = num4.intValue();
                    }
                    c1548960qIl.LJ = iIntValue3;
                    Object obj4 = params.get("requestErrorMsg");
                    if (obj4 instanceof String) {
                        str5 = (String) obj4;
                    } else {
                        str5 = null;
                    }
                    c1548960qIl.LJFF = str5;
                    Object obj5 = params.get("method");
                    if (obj5 instanceof String) {
                        str6 = (String) obj5;
                    } else {
                        str6 = null;
                    }
                    c1548960qIl.LIZIZ = str6;
                    Object obj6 = params.get("statusCode");
                    if (!(obj6 instanceof Integer) || (num3 = (Integer) obj6) == null) {
                        iIntValue2 = 0;
                    } else {
                        iIntValue2 = num3.intValue();
                    }
                    c1548960qIl.LIZLLL = iIntValue2;
                    lynxMonitor.LJIIJ(lynxView, c1548960qIl);
                    objCreateFailure2 = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.im.bul21", "rxreer", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                Result.m1865boximpl(objCreateFailure2);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(obj, "WEB") && (webView = (WebView) C1152650fzY.LIZ(xContextProviderFactory, WebView.class)) != null) {
            try {
                C1GXE c1gxe = C1GXE.LJII;
                C1527180pjd c1527180pjd = new C1527180pjd();
                Object obj7 = params.get("url");
                if (obj7 instanceof String) {
                    str = (String) obj7;
                } else {
                    str = null;
                }
                c1527180pjd.LIZIZ = str;
                Object obj8 = params.get("requestErrorCode");
                if ((obj8 instanceof Integer) && (num2 = (Integer) obj8) != null) {
                    iIntValue3 = num2.intValue();
                }
                c1527180pjd.LIZLLL = iIntValue3;
                Object obj9 = params.get("requestErrorMsg");
                if (obj9 instanceof String) {
                    str2 = (String) obj9;
                } else {
                    str2 = null;
                }
                c1527180pjd.LJ = str2;
                Object obj10 = params.get("method");
                if (obj10 instanceof String) {
                    str3 = (String) obj10;
                } else {
                    str3 = null;
                }
                c1527180pjd.LIZ = str3;
                Object obj11 = params.get("statusCode");
                if (!(obj11 instanceof Integer) || (num = (Integer) obj11) == null) {
                    iIntValue = 0;
                } else {
                    iIntValue = num.intValue();
                }
                c1527180pjd.LIZJ = iIntValue;
                c1gxe.handleFetchError(webView, c1527180pjd);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bul.im.bul21", "rxreer", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }
}
