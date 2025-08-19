package com.bytedance.ug.sdk.luckydog.base.pagerelease;

import X.AnonymousClass1540;
import X.AnonymousClass1542;
import X.AnonymousClass1544;
import X.AnonymousClass1545;
import X.AnonymousClass1546;
import X.C19911012ob;
import X.C470970ISe;
import X.InterfaceC205015153y;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.base.pagerelease.ContainerInfo;
import com.bytedance.ug.sdk.luckydog.base.pagerelease.PageReleaseManager;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleListener;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class PageReleaseManager extends EmptyLifecycleCallback implements AnonymousClass1546, ILuckyDogContainerLifeCycleListener, ComponentCallbacks2 {
    public static final /* synthetic */ KProperty[] a;
    public static final AnonymousClass1540 b;
    public static final Map<String, ContainerInfo> c;
    public static final ConcurrentHashMap<String, Boolean> d;
    public static final ConcurrentHashMap<String, InterfaceC205015153y> e;
    public static final Lazy f;
    public static final Map<String, ScheduledFuture<?>> g;
    public static ScheduledFuture<?> h;
    public static final AtomicBoolean i;
    public static final PageReleaseManager j;

    public static int LJIJ(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo)) {
            return runningAppProcessInfo.importance;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo, objArr)) {
            return runningAppProcessInfo.importance;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "I");
        extraInfo.setHashTokenValue(-1584566923);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int i2 = runningAppProcessInfo.importance;
        heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, Integer.valueOf(i2), extraInfo, true);
        return i2;
    }

    public static List LJIJI(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-1584566923);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, runningAppProcesses, extraInfo, true);
        return runningAppProcesses;
    }

    public static List LJIJJ(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101301, activityManager)) {
            return activityManager.getRunningTasks(1);
        }
        Object[] objArr = {1};
        if (HeliosOptimize.shouldSkip(101301, activityManager, objArr)) {
            return activityManager.getRunningTasks(1);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/util/List;");
        extraInfo.setHashTokenValue(-1584566923);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101301, "android/app/ActivityManager", "getRunningTasks", activityManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : activityManager.getRunningTasks(1);
    }

    public static String LJIJJLI(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1584566923);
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

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleListener
    public final void onPageCreated(String str, Bundle bundle) {
    }

    public static void LJIL() {
        LuckyDogLogger.i("PageReleaseManager", "destroyGlobalMemoryCheckTask()");
        if (!b.LIZ()) {
            return;
        }
        try {
            ScheduledFuture<?> scheduledFuture = h;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            h = null;
            kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.pagerelease.PageReleaseManager", "destroyGlobalMemoryCheckTask", "java/lang/Throwable", ProfileManager.VERSION);
            kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PageReleaseManager.class), "scheduledExecutorService", "getScheduledExecutorService()Ljava/util/concurrent/ScheduledExecutorService;");
        Reflection.property1(propertyReference1Impl);
        a = new KProperty[]{propertyReference1Impl};
        j = new PageReleaseManager();
        b = new AnonymousClass1540();
        c = new LinkedHashMap();
        d = new ConcurrentHashMap<>();
        e = new ConcurrentHashMap<>();
        f = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(88));
        g = new LinkedHashMap();
        i = new AtomicBoolean(false);
    }

    public final void LJJIII() {
        LuckyDogLogger.i("PageReleaseManager", "initGlobalMemoryCheckTask()");
        if (!b.LIZ()) {
            return;
        }
        try {
            ScheduledFuture<?> scheduledFuture = h;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            Lazy lazy = f;
            KProperty[] kPropertyArr = a;
            h = ((ScheduledExecutorService) lazy.getValue()).scheduleAtFixedRate(new Runnable() { // from class: X.1541
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException, IOException {
                    PageReleaseManager pageReleaseManager = this.a;
                    pageReleaseManager.getClass();
                    LuckyDogLogger.i("PageReleaseManager", "checkAllPageMemory()");
                    Map<String, ContainerInfo> map = PageReleaseManager.c;
                    if (!map.isEmpty()) {
                        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                        while (it.hasNext()) {
                            ContainerInfo containerInfo = (ContainerInfo) ((Map.Entry) it.next()).getValue();
                            AnonymousClass1544 anonymousClass1544 = PageReleaseManager.b.LJ.get(containerInfo.LIZIZ);
                            if (anonymousClass1544 != null) {
                                C19911012ob c19911012obLJJIIJ = PageReleaseManager.LJJIIJ(anonymousClass1544.LIZIZ());
                                if (c19911012obLJJIIJ.LIZ && PageReleaseManager.LJJII(containerInfo)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("release memory, path = ");
                                    sb.append(containerInfo.LIZIZ);
                                    LuckyDogLogger.i("PageReleaseManager", StringBuilderCache.release(sb));
                                    PageReleaseManager.LJJIIZI(pageReleaseManager, "page_hide_mem", c19911012obLJJIIJ, containerInfo, anonymousClass1544.LIZIZ(), null, 0, containerInfo.LIZIZ(true, true), 48);
                                }
                            }
                        }
                    }
                }
            }, 0L, r2.LIZIZ, TimeUnit.SECONDS);
            kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.pagerelease.PageReleaseManager", "initGlobalMemoryCheckTask", "java/lang/Throwable", ProfileManager.VERSION);
            kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        super.onEnterBackground(activity);
        LJIL();
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterForeground(Activity activity) {
        super.onEnterForeground(activity);
        LJJIII();
    }

    public final String LJJIFFI(String str) {
        if (str != null && str.length() != 0) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(url)");
            return LJJI(uri);
        }
        return "";
    }

    @Override // X.AnonymousClass1546
    public final void LJIILL(Activity activity) throws JSONException, IOException {
        if (Build.VERSION.SDK_INT < 29) {
            ComponentName componentName = activity.getComponentName();
            Intrinsics.checkExpressionValueIsNotNull(componentName, "activity.componentName");
            String className = componentName.getClassName();
            Intrinsics.checkExpressionValueIsNotNull(className, "activity.componentName.className");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onActivityStart()..className =");
            sb.append(className);
            LuckyDogLogger.i("PageReleaseManager", StringBuilderCache.release(sb));
            LJIIJJI(activity);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) throws JSONException, IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTrimMemory()..level = ");
        sb.append(i2);
        LuckyDogLogger.i("PageReleaseManager", StringBuilderCache.release(sb));
        if (i2 >= 15) {
            AnonymousClass1545 anonymousClass1545 = b.LIZJ;
            C19911012ob c19911012obLJJIIJ = LJJIIJ(anonymousClass1545);
            if (c19911012obLJJIIJ.LIZ) {
                LJJIIZ("memory_warning", c19911012obLJJIIJ, anonymousClass1545, "", true, true);
            }
        }
    }

    public static boolean LJJII(ContainerInfo containerInfo) {
        IBulletContainer iBulletContainer = containerInfo.LIZJ.get();
        if (iBulletContainer instanceof BulletCardView) {
            if (((BulletCardView) iBulletContainer).hasKitView()) {
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("already release: ");
            sb.append(containerInfo.LIZIZ);
            LuckyDogLogger.i("PageReleaseManager", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("not BulletCardView: ");
        sb2.append(containerInfo.LIZIZ);
        LuckyDogLogger.i("PageReleaseManager", StringBuilderCache.release(sb2));
        return false;
    }

    public static void LJJIJ(String str) {
        LuckyDogLogger.i("PageReleaseManager", "stopPageFutureTask()");
        ScheduledFuture<?> scheduledFutureRemove = g.remove(str);
        if (scheduledFutureRemove != null) {
            try {
                if (!scheduledFutureRemove.isDone() && !scheduledFutureRemove.isCancelled()) {
                    scheduledFutureRemove.cancel(true);
                    d.put(str, Boolean.FALSE);
                    e.remove(str);
                }
                kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.pagerelease.PageReleaseManager", "stopPageFutureTask", "java/lang/Throwable", ProfileManager.VERSION);
                kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final String LJJI(Uri uri) {
        String queryParameter = uri.getQueryParameter("surl");
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (TextUtils.equals(uri.getHost(), "flower") && TextUtils.equals(uri.getPath(), "/lynxview") && (queryParameter = uri.getQueryParameter("url")) == null) {
            queryParameter = "";
        }
        if (queryParameter.length() == 0) {
            String path = uri.getPath();
            if (path == null) {
                return "";
            }
            return path;
        }
        Uri uri2 = Uri.parse(queryParameter);
        Intrinsics.checkExpressionValueIsNotNull(uri2, "Uri.parse(surl)");
        String path2 = uri2.getPath();
        if (path2 == null) {
            return "";
        }
        return path2;
    }

    public final void LJJIIJZLJL(Application application) {
        AtomicBoolean atomicBoolean = i;
        if (atomicBoolean.get()) {
            return;
        }
        AnonymousClass1542 anonymousClass1542 = AnonymousClass1542.c;
        anonymousClass1542.getClass();
        AtomicBoolean atomicBoolean2 = AnonymousClass1542.b;
        if (atomicBoolean2.get()) {
            LuckyDogLogger.i("LuckyRouteMonitor", "has already init");
        } else {
            atomicBoolean2.set(true);
            application.registerActivityLifecycleCallbacks(anonymousClass1542);
        }
        anonymousClass1542.getClass();
        LinkedList<AnonymousClass1546> linkedList = AnonymousClass1542.a;
        synchronized (linkedList) {
            if (!linkedList.contains(this)) {
                linkedList.add(this);
            }
        }
        ILuckyDogContainerLifeCycleService iLuckyDogContainerLifeCycleService = (ILuckyDogContainerLifeCycleService) UgServiceMgr.get(ILuckyDogContainerLifeCycleService.class);
        if (iLuckyDogContainerLifeCycleService != null) {
            iLuckyDogContainerLifeCycleService.registerListener(this);
        }
        LifecycleSDK.registerAppLifecycleCallback(this);
        application.registerComponentCallbacks(this);
        atomicBoolean.set(true);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:26|(2:68|28)|(2:70|29)|66|43) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0098, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0099, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.ug.sd.luc.ba.ut.mem.mem8", "closeSafety", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a8, code lost:
    
        if (r2 <= r16.LIZLLL) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C19911012ob LJJIIJ(X.AnonymousClass1545 r16) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.base.pagerelease.PageReleaseManager.LJJIIJ(X.1545):X.12ob");
    }

    @Override // X.AnonymousClass1546
    public final void LJIIJJI(Activity activity) throws JSONException, IOException {
        AnonymousClass1545 anonymousClass1545;
        AnonymousClass1540 anonymousClass1540 = b;
        if (anonymousClass1540.LJ.size() != 0) {
            HashMap<String, AnonymousClass1544> map = anonymousClass1540.LJ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, AnonymousClass1544> entry : map.entrySet()) {
                if (entry.getValue().LJII == 1) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (!linkedHashMap.isEmpty()) {
                String stringExtra = activity.getIntent().getStringExtra("lucky_schema");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                ComponentName componentName = activity.getComponentName();
                Intrinsics.checkExpressionValueIsNotNull(componentName, "activity.componentName");
                String className = componentName.getClassName();
                Intrinsics.checkExpressionValueIsNotNull(className, "activity.componentName.className");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onActivityBeCreating()..className = ");
                sb.append(className);
                sb.append(" url = ");
                sb.append(stringExtra);
                LuckyDogLogger.i("PageReleaseManager", StringBuilderCache.release(sb));
                String strLJJIFFI = LJJIFFI(stringExtra);
                if (strLJJIFFI.length() == 0) {
                    LuckyDogLogger.w("PageReleaseManager", "onPageDestroy()...path is empty");
                    HashMap<String, AnonymousClass1545> map2 = b.LIZLLL.LIZIZ;
                    ComponentName componentName2 = activity.getComponentName();
                    Intrinsics.checkExpressionValueIsNotNull(componentName2, "activity.componentName");
                    anonymousClass1545 = map2.get(componentName2.getClassName());
                } else {
                    anonymousClass1545 = b.LIZLLL.LIZ.get(strLJJIFFI);
                    className = stringExtra;
                }
                if (anonymousClass1545 == null) {
                    LuckyDogLogger.e("PageReleaseManager", "onActivityBeCreating strategy is empty");
                    return;
                }
                C19911012ob c19911012obLJJIIJ = LJJIIJ(anonymousClass1545);
                if (c19911012obLJJIIJ.LIZ) {
                    LJJIIZ("page_appear", c19911012obLJJIIJ, anonymousClass1545, className, false, false);
                }
            }
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleListener
    public final void onPageDestroy(String str, Bundle bundle) {
        LuckyDogLogger.i("PageReleaseManager", "onPageDestroy()");
        String strLJJIFFI = LJJIFFI(str);
        if (strLJJIFFI.length() == 0) {
            LuckyDogLogger.w("PageReleaseManager", "onPageDestroy()...path is empty");
        } else {
            LJJIJ(strLJJIFFI);
            c.remove(strLJJIFFI);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleListener
    public final void onPageShow(String str, Bundle bundle) {
        LuckyDogLogger.i("PageReleaseManager", "onPageShow()");
        String strLJJIFFI = LJJIFFI(str);
        if (strLJJIFFI.length() == 0) {
            LuckyDogLogger.w("PageReleaseManager", "onPageShow()...path is empty");
            return;
        }
        ContainerInfo containerInfo = (ContainerInfo) ((LinkedHashMap) c).get(strLJJIFFI);
        if (containerInfo != null) {
            containerInfo.LIZLLL = true;
        }
        LJJIJ(strLJJIFFI);
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleListener
    public final void onPageHide(String str, Bundle bundle) {
        LuckyDogLogger.i("PageReleaseManager", "onPageHide()");
        final String strLJJIFFI = LJJIFFI(str);
        if (strLJJIFFI.length() == 0) {
            LuckyDogLogger.w("PageReleaseManager", "onPageHide()...path is empty");
            return;
        }
        Map<String, ContainerInfo> map = c;
        ContainerInfo containerInfo = (ContainerInfo) ((LinkedHashMap) map).get(strLJJIFFI);
        if (containerInfo != null) {
            containerInfo.LIZLLL = false;
        }
        LuckyDogLogger.i("PageReleaseManager", "startPageFutureTask()");
        final AnonymousClass1544 anonymousClass1544 = b.LJ.get(strLJJIFFI);
        if (anonymousClass1544 != null) {
            if (anonymousClass1544.LJI > 0) {
                try {
                    final ContainerInfo containerInfo2 = (ContainerInfo) ((LinkedHashMap) map).get(strLJJIFFI);
                    if (containerInfo2 != null) {
                        if (LJJIIJ(anonymousClass1544.LIZIZ()).LIZ) {
                            d.put(strLJJIFFI, Boolean.TRUE);
                            Lazy lazy = f;
                            KProperty[] kPropertyArr = a;
                            ScheduledFuture<?> future = ((ScheduledExecutorService) lazy.getValue()).schedule(new Runnable() { // from class: X.1543
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws JSONException {
                                    PageReleaseManager pageReleaseManager = this.a;
                                    ContainerInfo containerInfo3 = containerInfo2;
                                    pageReleaseManager.getClass();
                                    if (PageReleaseManager.LJJII(containerInfo3)) {
                                        boolean zLIZIZ = containerInfo2.LIZIZ(true, true);
                                        if (!zLIZIZ) {
                                            PageReleaseManager pageReleaseManager2 = this.a;
                                            String str2 = strLJJIFFI;
                                            pageReleaseManager2.getClass();
                                            PageReleaseManager.d.put(str2, Boolean.FALSE);
                                            PageReleaseManager.e.remove(str2);
                                        }
                                        PageReleaseManager.LJJIIZI(this.a, "page_hide_timed", null, containerInfo2, anonymousClass1544.LIZIZ(), null, anonymousClass1544.LJI, zLIZIZ, 18);
                                        return;
                                    }
                                    PageReleaseManager pageReleaseManager3 = this.a;
                                    String str3 = strLJJIFFI;
                                    pageReleaseManager3.getClass();
                                    PageReleaseManager.d.put(str3, Boolean.FALSE);
                                    PageReleaseManager.e.remove(str3);
                                }
                            }, anonymousClass1544.LJI, TimeUnit.MILLISECONDS);
                            Map<String, ScheduledFuture<?>> map2 = g;
                            Intrinsics.checkExpressionValueIsNotNull(future, "future");
                            map2.put(strLJJIFFI, future);
                        }
                        kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.pagerelease.PageReleaseManager", "startPageFutureTask", "java/lang/Throwable", ProfileManager.VERSION);
                    kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startPageFutureTask()...delay = ");
            sb.append(anonymousClass1544.LJI);
            LuckyDogLogger.i("PageReleaseManager", StringBuilderCache.release(sb));
        }
    }

    public final void LJJ(Application application, JSONObject jSONObject) {
        boolean z;
        int iOptInt;
        AnonymousClass1540 anonymousClass1540 = b;
        anonymousClass1540.getClass();
        if (jSONObject.optInt("page_release_enable") == 1) {
            z = true;
        } else {
            z = false;
        }
        anonymousClass1540.LIZ = z;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("memory_checker_setting");
        if (jSONObjectOptJSONObject != null) {
            iOptInt = jSONObjectOptJSONObject.optInt("memory_polling_interval", 0);
        } else {
            iOptInt = 0;
        }
        anonymousClass1540.LIZIZ = iOptInt;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("memory_warning_strategy");
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = new JSONObject();
        }
        anonymousClass1540.LIZJ = AnonymousClass1540.LIZIZ(jSONObjectOptJSONObject2);
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("other_page_appear_strategy");
        if (jSONObjectOptJSONObject3 == null) {
            jSONObjectOptJSONObject3 = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("frontend_scenes");
        if (jSONObjectOptJSONObject4 == null) {
            jSONObjectOptJSONObject4 = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject3.optJSONObject("native_scenes");
        if (jSONObjectOptJSONObject5 == null) {
            jSONObjectOptJSONObject5 = new JSONObject();
        }
        anonymousClass1540.LIZLLL = new C470970ISe(AnonymousClass1540.LIZJ(jSONObjectOptJSONObject4), AnonymousClass1540.LIZJ(jSONObjectOptJSONObject5));
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("page_hide_strategy");
        if (jSONObjectOptJSONObject6 == null) {
            jSONObjectOptJSONObject6 = new JSONObject();
        }
        HashMap<String, AnonymousClass1544> map = new HashMap<>();
        Iterator<String> itKeys = jSONObjectOptJSONObject6.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "pageHideConfig.keys()");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6.optJSONObject(key);
            if (jSONObjectOptJSONObject7 == null) {
                jSONObjectOptJSONObject7 = new JSONObject();
            }
            AnonymousClass1544 anonymousClass1544 = new AnonymousClass1544(jSONObjectOptJSONObject7.optInt("java_release_strategy"), jSONObjectOptJSONObject7.optInt("java_available_memory"), jSONObjectOptJSONObject7.optInt("physics_release_strategy"), jSONObjectOptJSONObject7.optInt("physics_available_memory"), jSONObjectOptJSONObject7.optInt("virtual_release_strategy"), jSONObjectOptJSONObject7.optInt("virtual_available_memory"), jSONObjectOptJSONObject7.optInt("delay", 0), jSONObjectOptJSONObject7.optInt("other_page_appear_enabled"));
            Intrinsics.checkExpressionValueIsNotNull(key, "key");
            map.put(key, anonymousClass1544);
        }
        anonymousClass1540.LJ = map;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("int()... pageReleaseEnable = ");
        AnonymousClass1540 anonymousClass15402 = b;
        sb.append(anonymousClass15402.LIZ);
        LuckyDogLogger.i("PageReleaseManager", StringBuilderCache.release(sb));
        if (anonymousClass15402.LIZ) {
            LJJIIJZLJL(application);
            LJJIII();
            return;
        }
        AtomicBoolean atomicBoolean = i;
        if (atomicBoolean.get()) {
            AnonymousClass1542.c.getClass();
            LinkedList<AnonymousClass1546> linkedList = AnonymousClass1542.a;
            synchronized (linkedList) {
                linkedList.remove(this);
            }
            ILuckyDogContainerLifeCycleService iLuckyDogContainerLifeCycleService = (ILuckyDogContainerLifeCycleService) UgServiceMgr.get(ILuckyDogContainerLifeCycleService.class);
            if (iLuckyDogContainerLifeCycleService != null) {
                iLuckyDogContainerLifeCycleService.unRegister(this);
            }
            LifecycleSDK.unRegisterAppLifecycleCallback(this);
            application.unregisterComponentCallbacks(this);
            atomicBoolean.set(false);
        }
        LJIL();
        LuckyDogLogger.i("PageReleaseManager", "stopAllPageFutureTask()");
        try {
            Iterator it = ((LinkedHashMap) g).entrySet().iterator();
            while (it.hasNext()) {
                ScheduledFuture scheduledFuture = (ScheduledFuture) ((Map.Entry) it.next()).getValue();
                if (!scheduledFuture.isDone() && !scheduledFuture.isCancelled()) {
                    scheduledFuture.cancel(true);
                }
            }
            kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.pagerelease.PageReleaseManager", "stopAllPageFutureTask", "java/lang/Throwable", ProfileManager.VERSION);
            kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJJIIZ(String str, C19911012ob c19911012ob, AnonymousClass1545 anonymousClass1545, String str2, boolean z, boolean z2) throws JSONException {
        LuckyDogLogger.i("PageReleaseManager", "releaseAllPageMemory()");
        for (Map.Entry entry : ((LinkedHashMap) c).entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseAllPageMemory, path = ");
            sb.append(((ContainerInfo) entry.getValue()).LIZIZ);
            LuckyDogLogger.i("PageReleaseManager", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(str, "page_appear")) {
                AnonymousClass1540 anonymousClass1540 = b;
                String str3 = ((ContainerInfo) entry.getValue()).LIZIZ;
                if (anonymousClass1540.LJ.size() != 0 && str3.length() != 0) {
                    HashMap<String, AnonymousClass1544> map = anonymousClass1540.LJ;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, AnonymousClass1544> entry2 : map.entrySet()) {
                        if (Intrinsics.areEqual(entry2.getKey(), str3) && entry2.getValue().LJII == 1) {
                            linkedHashMap.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    if (!(!linkedHashMap.isEmpty())) {
                    }
                }
            }
            if (LJJII((ContainerInfo) entry.getValue())) {
                LJJIIZI(this, str, c19911012ob, (ContainerInfo) entry.getValue(), anonymousClass1545, str2, 0, ((ContainerInfo) entry.getValue()).LIZIZ(z, z2), 32);
            }
        }
    }

    public static void LJJIIZI(PageReleaseManager pageReleaseManager, String str, C19911012ob c19911012ob, ContainerInfo containerInfo, AnonymousClass1545 anonymousClass1545, String str2, int i2, boolean z, int i3) throws JSONException {
        String queryParameter;
        boolean z2 = false;
        if ((i3 & 2) != 0) {
            c19911012ob = new C19911012ob(0);
        }
        String str3 = "";
        if ((i3 & 16) != 0) {
            str2 = "";
        }
        if ((i3 & 32) != 0) {
            i2 = 0;
        }
        pageReleaseManager.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, str);
        jSONObject.put("page", containerInfo.LIZ.toString());
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, containerInfo.LIZIZ);
        jSONObject.put("java_mem_strategy", anonymousClass1545.LIZ);
        jSONObject.put("java_mem_level", anonymousClass1545.LIZIZ);
        jSONObject.put("java_avail_mem", c19911012ob.LIZIZ);
        jSONObject.put("physics_mem_strategy", anonymousClass1545.LIZJ);
        jSONObject.put("physics_mem_level", anonymousClass1545.LIZLLL);
        jSONObject.put("physics_avail_mem", c19911012ob.LIZJ);
        jSONObject.put("virtual_strategy", anonymousClass1545.LJ);
        jSONObject.put("virtual_mem_level", anonymousClass1545.LJFF);
        jSONObject.put("virtual_sys_avail_mem", c19911012ob.LIZLLL);
        jSONObject.put("release_reason", c19911012ob.LJ);
        String queryParameter2 = containerInfo.LIZ.getQueryParameter("surl");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        PageReleaseManager pageReleaseManager2 = j;
        Uri uri = containerInfo.LIZ;
        pageReleaseManager2.getClass();
        if (TextUtils.equals(uri.getHost(), "flower") && TextUtils.equals(uri.getPath(), "/lynxview") && (queryParameter2 = containerInfo.LIZ.getQueryParameter("url")) == null) {
            queryParameter2 = "";
        }
        if (queryParameter2.length() == 0) {
            z2 = true;
        }
        if (!z2 ? (queryParameter = Uri.parse(queryParameter2).getQueryParameter("enter_from")) != null : (queryParameter = containerInfo.LIZ.getQueryParameter("enter_from")) != null) {
            str3 = queryParameter;
        }
        jSONObject.put("enter_from", str3);
        jSONObject.put("page_appeared", str2);
        jSONObject.put("delay", i2);
        jSONObject.put("release_result", z ? 1 : 0);
        LuckyDogAppLog.onAppLogEvent("luckydog_memory_downgrade_event", jSONObject);
    }
}
