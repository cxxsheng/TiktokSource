package com.ss.android.ugc.tools.repository.internal.downloader;

import X.C1357650lKC;
import X.C1358250lLA;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.repository.api.DownloadState;
import io.reactivex.functions.BiFunction;
import io.reactivex.subjects.BehaviorSubject;
import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DownloadTask<KEY, RESULT> implements Runnable, Comparable<Object> {
    public CallbackRunnable _d_p;
    public final KEY a;
    public final int b;
    public final BiFunction<KEY, Function1<Integer, Unit>, RESULT> c;
    public volatile boolean d;
    public volatile Future<?> e;
    public final BehaviorSubject<C1357650lKC<KEY, RESULT>> f;

    public DownloadTask() {
        throw null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.onNext(new C1357650lKC<>(DownloadState.START, this.a, null, null));
        try {
            try {
                ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29((DownloadTask) this, 1226);
                BiFunction<KEY, Function1<Integer, Unit>, RESULT> biFunction = this.c;
                KEY key = this.a;
                Intrinsics.checkNotNull(key);
                RESULT resultApply = biFunction.apply(key, aLambdaS913S0100000_29);
                Intrinsics.checkNotNullExpressionValue(resultApply, "apply(...)");
                this.f.onNext(new C1357650lKC<>(DownloadState.SUCCESS, this.a, resultApply, null));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.rep.in.dow.dow42", "ru", "java/lang/Exception", ProfileManager.VERSION);
                this.f.onNext(new C1357650lKC<>(DownloadState.FAILED, this.a, null, e));
            }
        } finally {
            this.f.onComplete();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof DownloadTask) {
            boolean z = this.d;
            DownloadTask downloadTask = (DownloadTask) other;
            boolean z2 = downloadTask.d;
            int i = this.b;
            int i2 = downloadTask.b;
            if (z == z2) {
                return Intrinsics.compare(i, i2);
            }
            if (z) {
                return -1;
            }
            return 1;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DownloadTask(Object obj, int i, C1358250lLA function, boolean z) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = obj;
        this.b = i;
        this.c = function;
        this.d = z;
        this.e = null;
        BehaviorSubject<C1357650lKC<KEY, RESULT>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.f = behaviorSubjectCreate;
    }
}
