package com.bytedance.timon.douyin.reasonable_permission.util;

import X.C1249100iV7;
import X.C1249110iV8;
import X.C1249120iV9;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.reasonable_permission.manager.ReasonablePermissionManager;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.ss.android.ugc.bytex.async.stack.StackPrinter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.net.URLDecoder;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* loaded from: classes21.dex */
public final class ReasonablePermissionUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ReasonablePermissionUtil$work$2) new Function0<Handler>() { // from class: com.bytedance.timon.douyin.reasonable_permission.util.ReasonablePermissionUtil$work$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("timon work thread");
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
            QmiHandler.setName2(transmitHandler, "ReasonablePermissionUtil$work$2_invoke");
            return transmitHandler;
        }
    });

    public static String LIZ(String str) {
        try {
            String strDecode = URLDecoder.decode(str);
            strDecode.toString();
            return strDecode;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.dou.reasonable_permission.uti.ReasonablePermissionUtil", "decur", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static void LIZLLL(String str) {
        C1249110iV8 c1249110iV8Remove = ReasonablePermissionManager.LIZJ.remove(str);
        if (c1249110iV8Remove != null) {
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(new ALambdaS858S0100000_27(c1249110iV8Remove, 87));
        }
    }

    public static String LIZIZ(Throwable th) {
        C1249100iV7 c1249100iV7 = ReasonablePermissionManager.LIZIZ;
        String strRelease = "";
        if (c1249100iV7 != null && c1249100iV7.LIZJ()) {
            String fullStack = StackPrinter.getFullStack(null);
            if (fullStack != null) {
                return fullStack;
            }
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace != null) {
                for (StackTraceElement stackTraceElement : stackTrace) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(stackTraceElement);
                    sb.append(' ');
                    strRelease = StringBuilderCache.release(sb);
                }
            }
        }
        return strRelease;
    }

    public static void LIZJ(String str, long j, String str2, int i, String str3, String str4, String str5, String str6, String str7) {
        List<C1249120iV9> listLIZ;
        long jLIZ;
        C1249120iV9 c1249120iV9 = new C1249120iV9(i, str2, j, str3, str4, str5, str6, str7);
        C1249110iV8 c1249110iV8 = ReasonablePermissionManager.LIZJ.get(str);
        if (c1249110iV8 != null && (listLIZ = c1249110iV8.LIZ()) != null) {
            long size = listLIZ.size();
            C1249100iV7 c1249100iV7 = ReasonablePermissionManager.LIZIZ;
            if (c1249100iV7 != null) {
                jLIZ = c1249100iV7.LIZ();
            } else {
                jLIZ = 0;
            }
            if (size < jLIZ) {
                listLIZ.add(c1249120iV9);
            }
        }
    }
}
