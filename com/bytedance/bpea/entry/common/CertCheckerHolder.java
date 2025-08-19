package com.bytedance.bpea.entry.common;

import X.C1243830iMc;
import X.C1243840iMd;
import X.InterfaceC1243850iMe;
import X.InterfaceC1243900iMj;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEALogUtil;
import com.bytedance.bpea.basics.CertChecker;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.jvm.internal.AFLambdaS440S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CertCheckerHolder {
    public static final CertChecker LIZ;

    static {
        Object obj;
        try {
            Field getInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bpea.core.checker.CorePowerProvider").getDeclaredField("INSTANCE");
            Intrinsics.checkExpressionValueIsNotNull(getInstance, "getInstance");
            getInstance.setAccessible(true);
            obj = getInstance.get(null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bp.ent53.com.CertCheckerHolder", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (obj != null) {
            LIZ = ((InterfaceC1243900iMj) obj).checker();
            BPEALogUtil.INSTANCE.d("get corePowerProvider success");
            if (LIZ != null) {
                BPEALogUtil.INSTANCE.d("checker working");
                return;
            } else {
                BPEALogUtil.INSTANCE.d("checker not work");
                return;
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.bpea.basics.ICorePowerProvider");
    }

    public static CheckResult LIZ(CertContext certContext) {
        CheckResult checkResultCheck;
        boolean z;
        Iterator<InterfaceC1243850iMe> it = C1243830iMc.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(certContext);
        }
        CertChecker certChecker = LIZ;
        if (certChecker != null) {
            checkResultCheck = certChecker.check(certContext);
        } else {
            checkResultCheck = null;
        }
        AFLambdaS440S0000000_27 aFLambdaS440S0000000_27 = AFLambdaS440S0000000_27.get$arr$(0);
        int i = 0;
        C1243840iMd c1243840iMd = new C1243840iMd(0, "invokeStartSuccess");
        Iterator<InterfaceC1243850iMe> it2 = C1243830iMc.LIZ.iterator();
        String strRelease = "";
        loop1: while (true) {
            z = false;
            while (it2.hasNext()) {
                c1243840iMd = it2.next().LIZJ(certContext);
                if (c1243840iMd.LIZIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append('_');
                    sb.append(c1243840iMd.LIZIZ);
                    strRelease = StringBuilderCache.release(sb);
                }
                if (z || c1243840iMd.LIZIZ()) {
                    z = true;
                }
            }
        }
        if (z) {
            if (!c1243840iMd.LIZIZ()) {
                i = -1;
            }
            aFLambdaS440S0000000_27.invoke(Integer.valueOf(i), strRelease);
        }
        return checkResultCheck;
    }
}
