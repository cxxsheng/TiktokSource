package com.ss.android.ugc.aweme.im.sdk.components.common.request;

import X.C1831510xeU;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.ss.android.ugc.rxretrofit.RequestControl;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class RequestLifeController extends ViewModel implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int c = 0;
    public boolean a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(519));

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Disposable disposable;
        synchronized (this) {
            this.a = true;
            Iterator it = ((HashSet) this.b.getValue()).iterator();
            while (it.hasNext()) {
                ApiObserver apiObserver = (ApiObserver) it.next();
                WeakReference<Disposable> weakReference = apiObserver.a;
                if (weakReference != null && (disposable = weakReference.get()) != null) {
                    disposable.dispose();
                }
                RequestControl requestControl = apiObserver.c;
                if (requestControl != null) {
                    C1831510xeU.LIZ.remove(requestControl.LIZ);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("type : request_life_destroy, request : ");
                sb.append(apiObserver.getClass().getName());
                IMLog.i(StringBuilderCache.release(sb));
            }
            ((HashSet) this.b.getValue()).clear();
        }
    }

    public final void Yk1(ApiObserver<?> apiObserver) {
        if (apiObserver != null) {
            synchronized (this) {
                if (this.a) {
                    return;
                }
                ((HashSet) this.b.getValue()).add(apiObserver);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("type : request_bind, request : ");
                sb.append(apiObserver.getClass().getName());
                IMLog.i(StringBuilderCache.release(sb));
            }
        }
    }

    public final void Zk1(ApiObserver<?> apiObserver) {
        if (apiObserver != null) {
            synchronized (this) {
                ((HashSet) this.b.getValue()).remove(apiObserver);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("type : request_unbind, request : ");
                sb.append(apiObserver.getClass().getName());
                IMLog.i(StringBuilderCache.release(sb));
            }
        }
    }
}
