package com.ss.android.ugc.aweme.deeplink.replace;

import X.C1270350j3O;
import android.content.ComponentName;
import android.content.Context;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TransDeeplinkHelper {
    public static boolean LIZLLL;
    public static volatile Class<?> LJFF;
    public static final TransDeeplinkHelper LIZ = new TransDeeplinkHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(520));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(521));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(522));

    public static String LIZ(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(2048526725);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    public static Class LIZIZ(Context context) {
        ComponentName componentName = new ComponentName(context, "com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity");
        ComponentName componentName2 = new ComponentName(context, "com.ss.android.ugc.aweme.app.TransDeepLinkHandlerActivity");
        Intrinsics.checkNotNullParameter(context, "context");
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(componentName);
        int componentEnabledSetting2 = context.getPackageManager().getComponentEnabledSetting(componentName2);
        if (componentEnabledSetting == 0 && componentEnabledSetting2 == 0) {
            return (Class) LIZIZ.getValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRealDeeplinkActivityClass error ");
        sb.append(componentEnabledSetting);
        sb.append(' ');
        sb.append(componentEnabledSetting2);
        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getRealDeeplinkActivityClass error ");
        sb2.append(componentEnabledSetting);
        sb2.append(' ');
        sb2.append(componentEnabledSetting2);
        CrashlyticsWrapper.log(6, "TransDeeplinkHelper", StringBuilderCache.release(sb2));
        C1270350j3O.LIZIZ(componentName, context);
        C1270350j3O.LIZ(componentName2, context);
        return (Class) LIZIZ.getValue();
    }
}
