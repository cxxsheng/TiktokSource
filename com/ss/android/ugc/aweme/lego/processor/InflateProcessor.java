package com.ss.android.ugc.aweme.lego.processor;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoInflate;
import com.ss.android.ugc.aweme.lego.common.LegoInterceptor;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class InflateProcessor implements IProcessor {
    public static Context context;
    public static final InflateProcessor INSTANCE = new InflateProcessor();
    public static final Map<String, LegoInflate> inflates = new ConcurrentHashMap();
    public static final Map<String, LegoInflate> inflateProviders = new ConcurrentHashMap();
    public static final Map<Class<? extends Activity>, WeakReference<Activity>> activityCache = new HashMap();

    public static final class ActivityMonitor implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            InflateProcessor.activityCache.remove(activity.getClass());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            InflateProcessor.activityCache.put(activity.getClass(), new WeakReference(activity));
        }
    }

    public final boolean hasInflate(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return inflates.containsKey(name);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void addActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activityCache.put(activity.getClass(), new WeakReference(activity));
    }

    public final <T> T getInflate(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        T t2 = (T) inflates.get(name);
        if (t2 == null) {
            return (T) inflate(name);
        }
        return t2;
    }

    @Override // com.ss.android.ugc.aweme.lego.processor.IProcessor
    public void init(Context context2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        context = context2;
        ((Application) context2).registerActivityLifecycleCallbacks(new ActivityMonitor());
    }

    private final void inflateInner(LegoInflate legoInflate) {
        Context contextThemeWrapper = context;
        Activity activity = null;
        if (contextThemeWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            contextThemeWrapper = null;
        }
        if (legoInflate.theme() != 0) {
            Context context2 = context;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            contextThemeWrapper = new ContextThemeWrapper(context2, legoInflate.theme());
        }
        WeakReference<Activity> weakReference = activityCache.get(legoInflate.activity());
        if (weakReference != null) {
            activity = weakReference.get();
        }
        Lego lego = Lego.INSTANCE;
        LegoInterceptor legoInterceptor$lego_release = lego.getLegoInterceptor$lego_release();
        if (legoInterceptor$lego_release != null) {
            legoInterceptor$lego_release.begin(legoInflate);
        }
        legoInflate.inflate(contextThemeWrapper, activity);
        LegoInterceptor legoInterceptor$lego_release2 = lego.getLegoInterceptor$lego_release();
        if (legoInterceptor$lego_release2 != null) {
            legoInterceptor$lego_release2.end(legoInflate);
        }
    }

    public final LegoInflate inflate(String name) {
        LegoInflate legoInflate;
        Intrinsics.checkNotNullParameter(name, "name");
        Map<String, LegoInflate> map = inflateProviders;
        LegoInflate legoInflate2 = map.get(name);
        if (legoInflate2 == null) {
            legoInflate2 = InflateProvider.get(name);
            if (legoInflate2 != null) {
                map.put(name, legoInflate2);
            } else {
                return null;
            }
        }
        LegoInflate legoInflate3 = legoInflate2;
        if (legoInflate3.threadSafe()) {
            Map<String, LegoInflate> map2 = inflates;
            if (!map2.containsKey(name)) {
                inflateInner(legoInflate3);
                map2.put(name, legoInflate2);
            }
            return legoInflate3;
        }
        synchronized (legoInflate2) {
            Map<String, LegoInflate> map3 = inflates;
            if (!map3.containsKey(name)) {
                INSTANCE.inflateInner(legoInflate2);
                map3.put(name, legoInflate2);
            }
            legoInflate = legoInflate2;
        }
        return legoInflate;
    }

    public final boolean addProvider(String name, LegoInflate inflate) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(inflate, "inflate");
        Map<String, LegoInflate> map = inflateProviders;
        if (!map.containsKey(name)) {
            map.put(name, inflate);
            return true;
        }
        return false;
    }
}
