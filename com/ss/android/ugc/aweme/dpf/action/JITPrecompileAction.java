package com.ss.android.ugc.aweme.dpf.action;

import X.AbstractC1268410j0G;
import X.C1268490j0O;
import android.os.Build;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.jit.JitCompiler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class JITPrecompileAction extends AbstractC1268410j0G {
    public final List<String> LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JITPrecompileAction(clazzList=");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZ, null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(198), 31, null));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZIZ() {
        if (Build.VERSION.SDK_INT < 29) {
            return -10;
        }
        if (!Process.is64Bit()) {
            return -12;
        }
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) it.next(), false, C1268490j0O.class.getClassLoader());
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
                return -13;
            }
            Iterator it2 = ArrayIteratorKt.iterator(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethods());
            while (it2.hasNext()) {
                JitCompiler.compile(it2.next());
            }
        }
        return 0;
    }

    public JITPrecompileAction(List<String> clazzList) {
        Intrinsics.checkNotNullParameter(clazzList, "clazzList");
        this.LIZ = clazzList;
    }

    @Override // X.AbstractC1268410j0G
    public final int LIZ(ScenarioAndActionContext actionContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        try {
            return LIZIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dp.act1.JITPrecompileAction", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }
}
