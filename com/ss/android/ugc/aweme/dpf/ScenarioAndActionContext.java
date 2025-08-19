package com.ss.android.ugc.aweme.dpf;

import X.C0CYR;
import android.content.Context;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ScenarioAndActionContext {
    public final PublishSubject<C0CYR> LIZ;
    public final ConcurrentHashMap<String, Object> LIZIZ;
    public Context LIZJ;

    public final Handler LIZIZ() {
        return LegoExecutor.INSTANCE.getLegoHandler();
    }

    public final ExecutorService LIZLLL() {
        return LegoExecutor.INSTANCE.workExecutor(false);
    }

    public final Context LIZ() {
        Context context = this.LIZJ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            return null;
        }
        return context;
    }

    public ScenarioAndActionContext() {
        PublishSubject<C0CYR> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZ = publishSubjectCreate;
        this.LIZIZ = new ConcurrentHashMap<>();
    }

    public final Observable<C0CYR> LJI(List<String> nameList) {
        Intrinsics.checkNotNullParameter(nameList, "nameList");
        PublishSubject<C0CYR> publishSubject = this.LIZ;
        final ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23((List) nameList, (List<String>) 362);
        Observable<C0CYR> observableFilter = publishSubject.filter(new Predicate(aLambdaS907S0100000_23) { // from class: X.0j07
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS907S0100000_23, "function");
                this.a = aLambdaS907S0100000_23;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
        return observableFilter;
    }

    public final Object LIZJ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj2 = this.LIZIZ.get(key);
        if (obj2 != null) {
            return obj2;
        }
        return obj;
    }

    public final void LJFF(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ.put(key, value);
    }

    public final void LJ(String name, Map<String, ? extends Object> map) {
        String strJoinToString$default;
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        Intrinsics.checkNotNullParameter(name, "name");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSignal ");
        sb.append(name);
        sb.append(", param = ");
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(setEntrySet, null, null, null, 0, null, null, 63, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        StringBuilderCache.release(sb);
        this.LIZ.onNext(new C0CYR(name, map));
    }
}
