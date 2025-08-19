package com.bytedance.locallife.aweme.groupon.guesslike.biz.behaviorquery;

import X.InterfaceC525700Kcn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import java.lang.reflect.Type;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GlobalStorageMap {
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<JsonObject>> LIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(97));

    public static List LIZIZ(String biz, String key) {
        Object objCreateFailure;
        Object objLIZ;
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(biz);
        sb.append(':');
        sb.append(key);
        String strRelease = StringBuilderCache.release(sb);
        ConcurrentHashMap<String, CopyOnWriteArrayList<JsonObject>> concurrentHashMap = LIZ;
        CopyOnWriteArrayList<JsonObject> copyOnWriteArrayList = concurrentHashMap.get(strRelease);
        if (copyOnWriteArrayList != null) {
            return copyOnWriteArrayList;
        }
        try {
            objLIZ = ((InterfaceC525700Kcn) LIZIZ.getValue()).LIZ(biz, key, "native", null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.biz.behaviorquery.GlobalStorageMap", "gli", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (objLIZ != null && (objLIZ instanceof String)) {
            Type type = new TypeToken<List<? extends JsonObject>>() { // from class: X.01m7
            }.getType();
            GsonUtil.LIZ.getClass();
            CopyOnWriteArrayList<JsonObject> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>((List) GsonUtil.LIZ((String) objLIZ, type));
            concurrentHashMap.put(strRelease, copyOnWriteArrayList2);
            return copyOnWriteArrayList2;
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        return null;
    }

    public static void LIZ(String biz, JsonObject element, String key) {
        Object objCreateFailure;
        CopyOnWriteArrayList<JsonObject> copyOnWriteArrayListPutIfAbsent;
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(biz);
        sb.append(':');
        sb.append(key);
        String strRelease = StringBuilderCache.release(sb);
        ConcurrentHashMap<String, CopyOnWriteArrayList<JsonObject>> concurrentHashMap = LIZ;
        CopyOnWriteArrayList<JsonObject> copyOnWriteArrayList = concurrentHashMap.get(strRelease);
        if (copyOnWriteArrayList == null && (copyOnWriteArrayListPutIfAbsent = concurrentHashMap.putIfAbsent(strRelease, (copyOnWriteArrayList = new CopyOnWriteArrayList<>()))) != null) {
            copyOnWriteArrayList = copyOnWriteArrayListPutIfAbsent;
        }
        CopyOnWriteArrayList<JsonObject> copyOnWriteArrayList2 = copyOnWriteArrayList;
        if (copyOnWriteArrayList2.size() >= 30) {
            copyOnWriteArrayList2.remove(0);
        }
        copyOnWriteArrayList2.add(element);
        try {
            GsonUtil.LIZ.getClass();
            ((InterfaceC525700Kcn) LIZIZ.getValue()).LIZIZ(biz, key, GsonUtil.LIZIZ(copyOnWriteArrayList), "native", null);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.biz.behaviorquery.GlobalStorageMap", "addElement", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }
}
