package com.bytedance.avframework.live;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public enum VeLivePusherDef$VeLiveVideoRotation {
    VeLiveVideoRotation0(0),
    VeLiveVideoRotation90(90),
    VeLiveVideoRotation180(180),
    VeLiveVideoRotation270(270);

    public final int mDegree;

    public int value() {
        return this.mDegree;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Enum[]] */
    public static VeLivePusherDef$VeLiveVideoRotation fromValue(int i, VeLivePusherDef$VeLiveVideoRotation veLivePusherDef$VeLiveVideoRotation) throws NoSuchMethodException, SecurityException {
        Integer numValueOf = Integer.valueOf(i);
        try {
            Method declaredMethod = VeLivePusherDef$VeLiveVideoRotation.class.getDeclaredMethod("values", new Class[0]);
            Method declaredMethod2 = VeLivePusherDef$VeLiveVideoRotation.class.getDeclaredMethod("value", new Class[0]);
            ?? r4 = (Enum[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            if (r4 != 0) {
                int length = r4.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    ?? r1 = r4[i2];
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, r1, new Object[0]);
                    if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null || !objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.equals(numValueOf)) {
                        i2++;
                    } else {
                        veLivePusherDef$VeLiveVideoRotation = r1;
                        break;
                    }
                }
            }
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.av.l.VeLivePusherDef", "enumFromValue", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.av.l.VeLivePusherDef", "enumFromValue", "java/lang/Exception", ProfileManager.VERSION);
        }
        return veLivePusherDef$VeLiveVideoRotation;
    }

    VeLivePusherDef$VeLiveVideoRotation(int i) {
        this.mDegree = i;
    }
}
