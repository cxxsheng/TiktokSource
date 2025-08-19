package com.ss.android.ugc.aweme.commerce.sdk.proxy;

import X.C1F9I;
import X.C1F9J;
import X.C1F9K;
import X.C237600p9;
import X.InterfaceC1277160jEN;
import Y.AConsumerS111S0100000_24;
import com.bytedance.android.shopping.api.AppLifecycleObserver;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.ReplaySubject;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AppLifecycleObserverProxy implements InterfaceC1277160jEN {
    public Disposable a;
    public AppLifecycleObserver b;
    public final ReplaySubject<C1F9I> c;

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.c.onNext(new C1F9I(jCurrentTimeMillis) { // from class: X.1F9J
        });
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.c.onNext(new C1F9I(jCurrentTimeMillis) { // from class: X.1F9K
        });
    }

    public AppLifecycleObserverProxy() {
        ReplaySubject<C1F9I> replaySubjectCreate;
        if (C237600p9.LIZ) {
            replaySubjectCreate = ReplaySubject.LIZJ(2);
        } else {
            replaySubjectCreate = ReplaySubject.create();
        }
        Intrinsics.checkNotNull(replaySubjectCreate);
        this.c = replaySubjectCreate;
    }

    public final void LIZ(AppLifecycleObserver appLifecycleObserver) {
        this.b = appLifecycleObserver;
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
            this.c.a.trimHead();
        }
        this.a = this.c.subscribe(new AConsumerS111S0100000_24(new Function1<C1F9I, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.proxy.AppLifecycleObserverProxy$appLifecycleObserver$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1F9I c1f9i) {
                String str;
                C1F9I c1f9i2 = c1f9i;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("emit: ");
                if (c1f9i2 instanceof C1F9K) {
                    str = "foreground";
                } else {
                    str = "background";
                }
                sb.append(str);
                sb.append(", ");
                sb.append(c1f9i2.LIZ);
                StringBuilderCache.release(sb);
                if (c1f9i2 instanceof C1F9K) {
                    AppLifecycleObserver appLifecycleObserver2 = this.this$0.b;
                    if (appLifecycleObserver2 != null) {
                        appLifecycleObserver2.onAppEnterForeground(c1f9i2.LIZ);
                    }
                } else if (c1f9i2 instanceof C1F9J) {
                    AppLifecycleObserver appLifecycleObserver3 = this.this$0.b;
                    if (appLifecycleObserver3 != null) {
                        appLifecycleObserver3.onAppEnterBackGround(c1f9i2.LIZ);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                return Unit.INSTANCE;
            }
        }, 32), new AConsumerS111S0100000_24((AppLifecycleObserverProxy$appLifecycleObserver$3) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.proxy.AppLifecycleObserverProxy$appLifecycleObserver$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                EnsureManager.ensureNotReachHere(th);
                return Unit.INSTANCE;
            }
        }, 32));
    }
}
