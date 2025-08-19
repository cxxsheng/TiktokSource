package com.ss.android.ugc.aweme.detail.arch;

import X.C564160Lxj;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EzSingletonManager extends C564160Lxj {
    public static final EzSingletonManager INSTANCE;
    public static final ConcurrentHashMap<String, List<Object>> a;
    public static final ConcurrentHashMap<String, Map<String, Object>> b;

    public final ConcurrentHashMap<String, Map<String, Object>> getSingletonMapForKey() {
        return b;
    }

    static {
        EzSingletonManager ezSingletonManager = new EzSingletonManager();
        INSTANCE = ezSingletonManager;
        a = new ConcurrentHashMap<>();
        b = new ConcurrentHashMap<>();
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(ezSingletonManager);
    }

    @Override // X.C564160Lxj, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        String stringExtra;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.getIntent().getBooleanExtra("EZ_SINGLETON_AUTO_RELEASE", true)) {
            if ((!activity.getIntent().getBooleanExtra("EZ_SINGLETON_NOT_RELEASE_WHEN_REBUILD", false) || activity.isFinishing()) && (stringExtra = activity.getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY")) != null) {
                INSTANCE.getClass();
                a.remove(stringExtra);
                b.remove(stringExtra);
            }
        }
    }

    public static void LIZIZ(String pageKey, Object singleton) {
        List<Object> listPutIfAbsent;
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(singleton, "singleton");
        ConcurrentHashMap<String, List<Object>> concurrentHashMap = a;
        List<Object> arrayList = concurrentHashMap.get(pageKey);
        if (arrayList == null && (listPutIfAbsent = concurrentHashMap.putIfAbsent(pageKey, (arrayList = new ArrayList<>()))) != null) {
            arrayList = listPutIfAbsent;
        }
        arrayList.add(singleton);
    }

    public static void LIZ(Object singleton, String pageKey, String paramKey) {
        Map<String, Object> mapPutIfAbsent;
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        Intrinsics.checkNotNullParameter(singleton, "singleton");
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap = b;
        Map<String, Object> concurrentHashMap2 = concurrentHashMap.get(pageKey);
        if (concurrentHashMap2 == null && (mapPutIfAbsent = concurrentHashMap.putIfAbsent(pageKey, (concurrentHashMap2 = new ConcurrentHashMap<>()))) != null) {
            concurrentHashMap2 = mapPutIfAbsent;
        }
        concurrentHashMap2.put(paramKey, singleton);
    }
}
