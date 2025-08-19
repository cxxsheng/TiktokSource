package com.ss.android.ugc.aweme.launcher.config.impl;

import X.InterfaceC1520030pY6;
import X.InterfaceC1520050pY8;
import X.InterfaceC1520380pYf;
import android.view.View;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator;
import com.bytedance.ies.web.jsbridge2.IJsBridge2Config;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.ies.web.jsbridge2.SwitchConfigEnum;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.launcher.config.jsbridge2.JsBridge2PermissionConfigurator;
import com.ss.android.ugc.aweme.legoImp.task.JsBridge2InitTask;
import com.ss.android.ugc.aweme.openplatform_ofg_impl.jsbridge.service.OpenForGoodJsbServiceImpl;

/* loaded from: classes26.dex */
public class JsBridge2ConfigImpl implements IJsBridge2Config {
    public static JsBridge2ConfigImpl LJFF() {
        return new JsBridge2ConfigImpl();
    }

    @Override // com.bytedance.ies.web.jsbridge2.IJsBridge2Config
    public final InterfaceC1520050pY8 LIZ() {
        return new InterfaceC1520050pY8() { // from class: X.08Gc
            @Override // X.InterfaceC1520050pY8
            public final boolean LIZ(SwitchConfigEnum switchConfigEnum) {
                C2025107pm c2025107pm;
                int i = C2130408Gd.LIZ[switchConfigEnum.ordinal()];
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i != 4) {
                        return false;
                    }
                    return C3233017c.LIZ();
                }
                try {
                    SettingsManager settingsManager = SettingsManager.getInstance();
                    c2025107pm = C2025207pn.LIZ;
                    C2025107pm c2025107pm2 = (C2025107pm) settingsManager.getValueSafely("js2_xss_config", C2025107pm.class, c2025107pm);
                    if (c2025107pm2 != null) {
                        c2025107pm = c2025107pm2;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.js2", "g", "java/lang/Throwable", ProfileManager.VERSION);
                    c2025107pm = C2025207pn.LIZ;
                }
                return c2025107pm.LIZIZ();
            }
        };
    }

    @Override // com.bytedance.ies.web.jsbridge2.IJsBridge2Config
    public final InterfaceC1520380pYf LIZIZ() {
        return new InterfaceC1520380pYf() { // from class: X.0pY1
            @Override // X.InterfaceC1520380pYf
            public final void LIZ(Js2JavaCall js2JavaCall, CallContext callContext) {
                String strLIZJ = JsBridge2InitTask.LIZJ(callContext);
                String str = js2JavaCall.methodName;
                if (str != null) {
                    Task.callInBackground(new CallableC1520590pZ0(str, strLIZJ, "iesjsbridge"));
                }
            }

            @Override // X.InterfaceC1520380pYf
            public final void LIZJ(Js2JavaCall js2JavaCall, CallContext callContext) {
                String strLIZJ = JsBridge2InitTask.LIZJ(callContext);
                String str = js2JavaCall.methodName;
                if (str != null) {
                    Task.callInBackground(new CallableC1520590pZ0(str, strLIZJ, "iesjsbridge"));
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
            @Override // X.InterfaceC1520380pYf
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(com.bytedance.ies.web.jsbridge2.Js2JavaCall r5, X.AbstractC1520010pY4 r6, com.bytedance.ies.web.jsbridge2.CallContext r7) {
                /*
                    r4 = this;
                    java.lang.String r3 = com.ss.android.ugc.aweme.legoImp.task.JsBridge2InitTask.LIZJ(r7)
                    java.lang.String r2 = r5.methodName
                    if (r2 == 0) goto L2e
                    boolean r0 = r6 instanceof X.C1519960pXz
                    if (r0 == 0) goto L35
                    X.0pXz r6 = (X.C1519960pXz) r6
                    com.bytedance.ies.web.jsbridge.IJavaMethod r1 = r6.b
                    boolean r0 = r1 instanceof com.bytedance.ies.web.jsbridge.ISupportJavaMethod
                    if (r0 == 0) goto L2f
                    com.bytedance.ies.web.jsbridge.ISupportJavaMethod r1 = (com.bytedance.ies.web.jsbridge.ISupportJavaMethod) r1
                    java.util.Map r1 = r1.getMetaInfo()
                L1a:
                    java.lang.String r0 = "bridge_type"
                    java.lang.Object r1 = r1.get(r0)
                    java.lang.String r0 = "IDL_XBRIDGE"
                    if (r0 != r1) goto L35
                    java.lang.String r1 = "xbridge"
                L26:
                    X.0pZ0 r0 = new X.0pZ0
                    r0.<init>(r2, r3, r1)
                    bolts.Task.callInBackground(r0)
                L2e:
                    return
                L2f:
                    java.util.HashMap r1 = new java.util.HashMap
                    r1.<init>()
                    goto L1a
                L35:
                    java.lang.String r1 = "iesjsbridge"
                    goto L26
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1519980pY1.LIZIZ(com.bytedance.ies.web.jsbridge2.Js2JavaCall, X.0pY4, com.bytedance.ies.web.jsbridge2.CallContext):void");
            }
        };
    }

    @Override // com.bytedance.ies.web.jsbridge2.IJsBridge2Config
    public final IBridgePermissionConfigurator LIZJ() {
        return new JsBridge2PermissionConfigurator();
    }

    @Override // com.bytedance.ies.web.jsbridge2.IJsBridge2Config
    public final InterfaceC1520030pY6 LIZLLL() {
        return new InterfaceC1520030pY6() { // from class: X.0pYC
            @Override // X.InterfaceC1520030pY6
            public final boolean LIZIZ(View view, String str, Js2JavaCall js2JavaCall) {
                return OpenForGoodJsbServiceImpl.LJII().LIZIZ(view, str, js2JavaCall.methodName);
            }

            @Override // X.InterfaceC1520030pY6
            public final void LIZ(View view, String str, Js2JavaCall js2JavaCall, C1520070pYA c1520070pYA) {
                OpenForGoodJsbServiceImpl.LJII().LJ(str, js2JavaCall.methodName, js2JavaCall.params, new C1520080pYB(str, c1520070pYA, js2JavaCall));
            }
        };
    }

    public static IJsBridge2Config LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IJsBridge2Config.class, false);
        if (serviceFromMap != null) {
            return (IJsBridge2Config) serviceFromMap;
        }
        return new JsBridge2ConfigImpl();
    }
}
