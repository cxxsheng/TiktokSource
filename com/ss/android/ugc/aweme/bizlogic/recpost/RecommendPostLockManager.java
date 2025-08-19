package com.ss.android.ugc.aweme.bizlogic.recpost;

import X.C2412711JQk;
import X.InterfaceC505550JlO;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes5.dex */
public final class RecommendPostLockManager implements InterfaceC505550JlO, ByteXGenericLifecycleObserver {
    public final Lazy a;
    public final Function1<? super String, Object> b;
    public final Map<String, C2412711JQk> c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        CoroutineScopeKt.cancel$default((CoroutineScope) this.a.getValue(), null, 1, null);
    }

    @Override // X.InterfaceC505550JlO
    public final Aweme LIZ(String str) {
        Object obj = ((LinkedHashMap) this.c).get(str);
        if (obj != null) {
            obj.getClass();
            return null;
        }
        return null;
    }

    public RecommendPostLockManager(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(70));
        this.b = AFLambdaS365S0000000_12.get$arr$(159);
        Intrinsics.checkNotNullExpressionValue(PublishSubject.create(), "create(...)");
        this.c = new LinkedHashMap();
    }
}
