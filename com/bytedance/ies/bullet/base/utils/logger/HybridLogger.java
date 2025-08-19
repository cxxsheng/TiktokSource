package com.bytedance.ies.bullet.base.utils.logger;

import X.C1500990p3O;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.service.base.settings.CommonConfig;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS4S2210000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class HybridLogger {
    public static final HybridLogger INSTANCE = new HybridLogger();
    public static int LIZ;
    public static final Lazy LIZIZ;

    static {
        int iLLJJIJIIJIL;
        CommonConfig commonConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            iLLJJIJIIJIL = commonConfig.LLJJIJIIJIL();
        } else {
            iLLJJIJIIJIL = 4;
        }
        LIZ = iLLJJIJIIJIL;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(34));
    }

    public static void LIZ(final Function0 function0) {
        ((Handler) LIZIZ.getValue()).post(new Runnable(function0) { // from class: X.0Uq0
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(function0, "function");
                this.a = function0;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        });
    }

    public static String LJI(String str) {
        StringBuilder sb = new StringBuilder("HybridLogger");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            sb.append("_");
            sb.append(str);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    public static String LJFF(String str, Map map, LoggerContext loggerContext) throws JSONException {
        List<C1500990p3O> list;
        List<C1500990p3O> list2;
        if ((map == null || map.isEmpty()) && loggerContext == null) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(str);
        if (map != null && !map.isEmpty()) {
            stringBuffer.append("|xParam:");
            stringBuffer.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
        }
        if (loggerContext != null && (list = loggerContext.LIZ) != null && !list.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            if (loggerContext != null && (list2 = loggerContext.LIZ) != null) {
                Iterator it = ((ArrayList) list2).iterator();
                while (it.hasNext()) {
                    C1500990p3O c1500990p3O = (C1500990p3O) it.next();
                    jSONObject.put(c1500990p3O.LIZ, c1500990p3O.LIZIZ);
                }
            }
            stringBuffer.append("|xContext:");
            stringBuffer.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    public static void LIZIZ(String moduleTag, String msg, Map map, LoggerContext loggerContext) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZJ(true, moduleTag, msg, map, loggerContext);
    }

    public static void LJIIIIZZ(String moduleTag, String msg, Map map, LoggerContext loggerContext) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJIIIZ(true, moduleTag, msg, map, loggerContext);
    }

    public final void e(String moduleTag, String msg, Map<String, ? extends Object> map, LoggerContext loggerContext) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJ(true, moduleTag, msg, map, loggerContext);
    }

    public final void i(String moduleTag, String msg, Map<String, ? extends Object> map, LoggerContext loggerContext) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJII(true, moduleTag, msg, map, loggerContext);
    }

    public static void LIZJ(boolean z, String moduleTag, String msg, Map map, LoggerContext loggerContext) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ <= 3 || BulletEnv.Companion.getInstance().LIZ) {
            LIZ(new ALambdaS4S2210000_31(z, (boolean) moduleTag, msg, (String) map, (Map<String, ? extends Object>) loggerContext, (LoggerContext) 0));
        }
    }

    public static void LJ(boolean z, String moduleTag, String msg, Map map, LoggerContext loggerContext) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ <= 6 || BulletEnv.Companion.getInstance().LIZ) {
            LIZ(new ALambdaS4S2210000_31(z, (boolean) moduleTag, msg, (String) map, (Map<String, ? extends Object>) loggerContext, (LoggerContext) 1));
        }
    }

    public static void LJII(boolean z, String moduleTag, String msg, Map map, LoggerContext loggerContext) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ <= 4 || BulletEnv.Companion.getInstance().LIZ) {
            LIZ(new ALambdaS4S2210000_31(z, (boolean) moduleTag, msg, (String) map, (Map<String, ? extends Object>) loggerContext, (LoggerContext) 2));
        }
    }

    public static void LJIIIZ(boolean z, String moduleTag, String msg, Map map, LoggerContext loggerContext) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ <= 5 || BulletEnv.Companion.getInstance().LIZ) {
            LIZ(new ALambdaS4S2210000_31(z, (boolean) moduleTag, msg, (String) map, (Map<String, ? extends Object>) loggerContext, (LoggerContext) 3));
        }
    }
}
