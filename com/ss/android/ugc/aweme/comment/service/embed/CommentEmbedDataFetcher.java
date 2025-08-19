package com.ss.android.ugc.aweme.comment.service.embed;

import X.C1008460cEz;
import Y.ACallableS411S0100000_24;
import android.os.Handler;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentEmbedDataFetcher<T> {
    public static final /* synthetic */ int LJII = 0;
    public final Callable<?> LIZ;
    public final Task<T> LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 336));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 337));
    public final List<Function1<T, Unit>> LJFF = new ArrayList();
    public final List<Function1<Throwable, Unit>> LJI = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL() {
        Callable<?> callable = this.LIZ;
        if (callable != null) {
            if (this.LIZJ) {
                try {
                    LIZIZ(callable.call());
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.se.emb.com229", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    LIZ(e);
                    return;
                }
            }
            C1008460cEz.LIZIZ().LIZ((Handler) this.LJ.getValue(), this.LIZ, 1052688);
            return;
        }
        if (this.LIZIZ != null) {
            Task.call(new ACallableS411S0100000_24(this, 7), ThreadPoolHelper.getIOExecutor());
        }
    }

    public final void LIZJ(Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ((ArrayList) this.LJFF).add(action);
    }

    public final void LIZ(Throwable th) {
        Iterator<Function1<Throwable, Unit>> it = this.LJI.iterator();
        while (it.hasNext()) {
            it.next().invoke(th);
        }
        ((ArrayList) this.LJI).clear();
    }

    public final void LIZIZ(T t2) {
        Iterator<Function1<T, Unit>> it = this.LJFF.iterator();
        while (it.hasNext()) {
            it.next().invoke(t2);
        }
        ((ArrayList) this.LJFF).clear();
    }

    public CommentEmbedDataFetcher(Callable callable, Task task) {
        this.LIZ = callable;
        this.LIZIZ = task;
    }
}
