package com.ss.android.ugc.aweme.crash.proxyinstance;

import X.C1278290jGC;
import X.C2373561Hp1;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.proxyinstance.ProxyInstance;
import java.util.Arrays;

/* loaded from: classes21.dex */
public final class TryProxy {

    public static class ProxyMethod {
        public String clazz;
        public String name;
        public String[] parameterTypes;
        public boolean sInvokeSuper = true;
        public boolean sLog;
        public Object sReturnVal;
        public String sSwitchFlagName;
        public Object sSwitchFlagVal;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ProxyMethod{clazz='");
            sb.append(this.clazz);
            sb.append('\'');
            sb.append(", name='");
            sb.append(this.name);
            sb.append('\'');
            sb.append(", parameterTypes=");
            sb.append(Arrays.toString(this.parameterTypes));
            sb.append(", sLog=");
            sb.append(this.sLog);
            sb.append(", sInvokeSuper=");
            sb.append(this.sInvokeSuper);
            sb.append(", sSwitchFlagName='");
            sb.append(this.sSwitchFlagName);
            sb.append('\'');
            sb.append(", sSwitchFlagVal=");
            sb.append(this.sSwitchFlagVal);
            sb.append(", sReturnVal=");
            sb.append(this.sReturnVal);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static void LIZ(Context context, ProxyMethod proxyMethod) {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        C1278290jGC c1278290jGC = new C1278290jGC();
        c1278290jGC.LIZ = context;
        c1278290jGC.LIZJ = proxyMethod.clazz;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(proxyMethod.clazz);
        sb.append("$ProxyInstance$0");
        c1278290jGC.LIZIZ = StringBuilderCache.release(sb);
        c1278290jGC.LIZLLL = proxyMethod.name;
        String[] strArr = proxyMethod.parameterTypes;
        if (strArr != null) {
            c1278290jGC.LJ = new Class[strArr.length];
            int i = 0;
            while (true) {
                Class[] clsArr = c1278290jGC.LJ;
                if (i < clsArr.length) {
                    String str = proxyMethod.parameterTypes[i];
                    char cCharAt = str.charAt(0);
                    if (cCharAt != 'F') {
                        if (cCharAt != 'L') {
                            if (cCharAt != 'S') {
                                if (cCharAt != 'I') {
                                    if (cCharAt != 'J') {
                                        if (cCharAt != 'Z') {
                                            if (cCharAt != '[') {
                                                switch (cCharAt) {
                                                    case 'B':
                                                        clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = Byte.TYPE;
                                                        break;
                                                    case 'C':
                                                        clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = Character.TYPE;
                                                        break;
                                                    case 'D':
                                                        clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = Double.TYPE;
                                                        break;
                                                    default:
                                                        throw new IllegalArgumentException("illegal signature");
                                                }
                                            } else {
                                                try {
                                                    clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str.replace("/", "."));
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cr.pro43.try1", "sig4cla", "java/lang/Exception", ProfileManager.VERSION);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                    clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
                                                    clsArr[i] = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                                                    i++;
                                                }
                                            }
                                        } else {
                                            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = Boolean.TYPE;
                                        }
                                    } else {
                                        clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = Long.TYPE;
                                    }
                                } else {
                                    clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = Integer.TYPE;
                                }
                            } else {
                                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = Short.TYPE;
                            }
                        } else {
                            try {
                                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str.substring(1, str.length() - 1).replace("/", "."));
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cr.pro43.try1", "sig4cla", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
                                clsArr[i] = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                                i++;
                            }
                        }
                    } else {
                        clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = Float.TYPE;
                    }
                    clsArr[i] = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                    i++;
                }
            }
        }
        c1278290jGC.LJFF = proxyMethod.sLog;
        c1278290jGC.LJI = proxyMethod.sInvokeSuper;
        c1278290jGC.LJII = proxyMethod.sSwitchFlagName;
        c1278290jGC.LJIIIIZZ = proxyMethod.sSwitchFlagVal;
        c1278290jGC.LJIIIZ = proxyMethod.sReturnVal;
        try {
            ProxyInstance.add(c1278290jGC.LIZJ, true, c1278290jGC.LIZ.getClassLoader(), c1278290jGC.LIZIZ, true, C2373561Hp1.LIZ(c1278290jGC));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cr.pro43.try1", "a", "java/lang/Throwable", ProfileManager.VERSION);
            ProxyInstance.ICallback callback = ProxyInstance.getCallback();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("add() called with: context = [");
            sb2.append(c1278290jGC.LIZ);
            sb2.append("], superClassName = [");
            sb2.append(c1278290jGC.LIZJ);
            sb2.append("], methodName = [");
            sb2.append(c1278290jGC.LIZLLL);
            sb2.append("], parameterTypes = [");
            sb2.append(c1278290jGC.LJ);
            sb2.append("]");
            callback.e("TryProxy", StringBuilderCache.release(sb2), th);
        }
    }
}
