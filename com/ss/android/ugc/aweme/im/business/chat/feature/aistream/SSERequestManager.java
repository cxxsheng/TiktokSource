package com.ss.android.ugc.aweme.im.business.chat.feature.aistream;

import X.C1501060p3V;
import X.C1501130p3c;
import Y.AActionS115S1100000_31;
import Y.AConsumerS118S0100000_31;
import android.os.SystemClock;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS156S1100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public final class SSERequestManager {
    public static final SSERequestManager LIZ = new SSERequestManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(320));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [T, X.0p3V] */
    public final synchronized void LIZ(String uniqueId, String host, String path, Map params, Map map, C1501130p3c callback) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Lazy lazy = LIZIZ;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) lazy.getValue();
        Object obj = concurrentHashMap.get(uniqueId);
        T t2 = obj;
        if (obj == null) {
            LIZ.getClass();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C1501060p3V c1501060p3V = new C1501060p3V(uniqueId, string, new CopyOnWriteArrayList());
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(uniqueId, c1501060p3V);
            t2 = c1501060p3V;
            if (objPutIfAbsent != null) {
                t2 = objPutIfAbsent;
            }
        }
        objectRef.element = t2;
        Disposable disposable = ((C1501060p3V) t2).LIZJ;
        if (disposable != null) {
            if (!disposable.isDisposed()) {
                ((C1501060p3V) objectRef.element).LIZIZ.add(callback);
                callback.LIZIZ(((C1501060p3V) objectRef.element).LIZ);
                return;
            }
            IMLog2.LIZJ(IMModuleTag.PETAI, "openRequest job is disposed, state illegal, replace newTask");
            LIZ.getClass();
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            objectRef.element = new C1501060p3V(uniqueId, string2, new CopyOnWriteArrayList());
        }
        ((C1501060p3V) objectRef.element).LIZIZ.add(callback);
        try {
            callback.LIZIZ(((C1501060p3V) objectRef.element).LIZ);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.aistream.SSERequestManager", "openRequest", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        SSEApi.LIZ.getClass();
        SSEApi sSEApi = (SSEApi) PlatformAbility.LIZIZ.getNetwork().LIZ(SSEApi.class, host);
        if (map == null) {
            map = new LinkedHashMap();
        }
        Disposable disposableSubscribe = sSEApi.fetchGeneralStream(path, params, map).subscribeOn(Schedulers.io()).subscribe(new AConsumerS118S0100000_31((Function1) new ALambdaS915S0100000_31(objectRef, (Ref.ObjectRef<LatchOptions.ScriptContentLoader.Source>) 177), 22), new AConsumerS118S0100000_31((Function1) new ALambdaS156S1100000_31(objectRef, (Ref.ObjectRef<C1501060p3V>) uniqueId, (String) 13), 22), new AActionS115S1100000_31(objectRef, uniqueId, 1));
        T t3 = objectRef.element;
        ((C1501060p3V) t3).LIZJ = disposableSubscribe;
        ((C1501060p3V) t3).LJ = Long.valueOf(SystemClock.elapsedRealtime());
    }
}
