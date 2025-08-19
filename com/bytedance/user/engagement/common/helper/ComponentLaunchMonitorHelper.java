package com.bytedance.user.engagement.common.helper;

import X.C446270HVe;
import X.C446290HVg;
import X.C447570Ha4;
import X.C447660HaD;
import X.C463080Hz5;
import X.InterfaceC447640HaB;
import X.InterfaceC462830Hyg;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes3.dex */
public final class ComponentLaunchMonitorHelper implements InterfaceC447640HaB {
    public static final ComponentLaunchMonitorHelper a = new ComponentLaunchMonitorHelper();
    public static final Set<InterfaceC462830Hyg> b = new HashSet();

    public final void LIZ(InterfaceC462830Hyg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((HashSet) b).add(listener);
        if (C447570Ha4.g == null) {
            synchronized (C447570Ha4.class) {
                if (C447570Ha4.g == null) {
                    C447570Ha4.g = new C447570Ha4();
                }
            }
        }
        C447570Ha4.g.LIZ(this);
    }

    @Override // X.InterfaceC447640HaB
    public final C447660HaD LJIIIZ(Object obj, Method method, Object[] objArr) {
        Integer numValueOf;
        if (method != null && objArr != null && TextUtils.equals(method.getName(), "handleMessage")) {
            try {
                if (((Message) objArr[0]).what == 113) {
                    if (C446270HVe.LIZ == null) {
                        synchronized (C446270HVe.class) {
                            if (C446270HVe.LIZ == null) {
                                C446270HVe.LIZ = new C446270HVe();
                            }
                        }
                    }
                    C446270HVe.LIZ.getClass();
                    C446290HVg c446290HVgLIZ = C446270HVe.LIZ(method, objArr);
                    if (c446290HVgLIZ == null) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf(c446290HVgLIZ.LIZ);
                    }
                    C463080Hz5.LIZ("ComponentLaunchMonitorHelper", Intrinsics.stringPlus("[proxyMethodInvoke]parseLaunchComponent is ", numValueOf));
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ComponentLaunchMonitorHelper$proxyMethodInvoke$1$1$1(c446290HVgLIZ, null), 2, null);
                    return null;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.us.eng1.com.h.ComponentLaunchMonitorHelper", "pro3metinv1", "java/lang/Throwable", ProfileManager.VERSION);
                C463080Hz5.LIZJ("ComponentLaunchMonitorHelper", "[proxyMethodInvoke]error when parse receiver ", th);
            }
        }
        return null;
    }
}
