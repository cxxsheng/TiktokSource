package com.bytedance.timon.permission_keeper.timon_system;

import X.C833060WfN;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.TMEnv;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;

/* loaded from: classes14.dex */
public final class SettingPageIntentSystem implements TimonSystem {
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final List<Intent> LJI;
    public final List<Intent> LJII;
    public final Context LJIIIIZZ;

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
        extraInfo.setHashTokenValue(-387144607);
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

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "SettingPageIntentSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        return true;
    }

    public static final class AppLifecycleCallback implements Application.ActivityLifecycleCallbacks {
        public static final AppLifecycleCallback a = new AppLifecycleCallback();

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Pair<String, String> pair = C833060WfN.LIZ;
            CollectionsKt__MutableCollectionsKt.removeAll((List) C833060WfN.LIZIZ, (Function1) new ALambdaS904S0100000_20(activity, 94));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SettingPageIntentSystem(Context context) {
        this.LJIIIIZZ = context;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 223));
        this.LIZ = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 221));
        this.LIZIZ = lazy2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 224));
        this.LIZJ = lazy3;
        Lazy lazy4 = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 222));
        this.LIZLLL = lazy4;
        Lazy lazy5 = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 220));
        this.LJ = lazy5;
        Lazy lazy6 = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(149));
        this.LJFF = lazy6;
        this.LJI = CollectionsKt__CollectionsKt.listOf((Object[]) new Intent[]{lazy4.getValue(), lazy5.getValue(), lazy6.getValue()});
        List<Intent> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(lazy2.getValue(), lazy3.getValue());
        Object value = lazy.getValue();
        if (value != null) {
            listMutableListOf.add(value);
        }
        this.LJII = listMutableListOf;
        boolean z = TMEnv.LIZ;
        Application application = TMEnv.LJ;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(AppLifecycleCallback.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x01b2  */
    @Override // com.bytedance.timon.pipeline.TimonSystem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean preInvoke(com.bytedance.timon.pipeline.TimonEntity r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.permission_keeper.timon_system.SettingPageIntentSystem.preInvoke(com.bytedance.timon.pipeline.TimonEntity):boolean");
    }
}
