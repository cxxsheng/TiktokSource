package com.ss.android.ugc.aweme.topic.base;

import X.C0LV0;
import X.C898510Z6o;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes20.dex */
public abstract class BaseTopicViewModel extends ViewModel {
    public volatile boolean b;
    public final Map<String, Object> a = new HashMap();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(1010));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(1009));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(804));

    public final MutableLiveData<LoadState> Yk1() {
        return (MutableLiveData) this.d.getValue();
    }

    public final void Zk1() {
        Yk1().setValue(LoadState.FINISH);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.b = true;
        synchronized (this.a) {
            for (Object obj : ((HashMap) this.a).values()) {
                if (obj instanceof Closeable) {
                    try {
                        ((Closeable) obj).close();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.ba.bas147", "clo", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    public final void al1(Function1<? super Continuation<? super C898510Z6o>, ? extends Object> request) {
        Object obj;
        Intrinsics.checkNotNullParameter(request, "request");
        Yk1().setValue(LoadState.START);
        synchronized (this.a) {
            obj = ((HashMap) this.a).get("TopicViewModel.JOB_KEY");
        }
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        if (coroutineScope == null) {
            coroutineScope = (CoroutineScope) setTagIfAbsent("TopicViewModel.JOB_KEY", new C0LV0(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate())));
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new BaseTopicViewModel$sendRequest$1(request, this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T setTagIfAbsent(String str, T t2) throws IOException {
        Object obj;
        synchronized (this.a) {
            obj = ((HashMap) this.a).get("TopicViewModel.JOB_KEY");
            if (obj == 0) {
                Map<String, Object> map = this.a;
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type kotlin.Any");
                ((HashMap) map).put("TopicViewModel.JOB_KEY", t2);
            }
        }
        if (obj != 0) {
            t2 = obj;
        }
        if (this.b && (t2 instanceof Closeable)) {
            try {
                ((Closeable) t2).close();
                return t2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.ba.bas147", "clo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return t2;
    }
}
