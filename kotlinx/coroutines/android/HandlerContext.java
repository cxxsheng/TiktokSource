package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.CoroutineHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.NonDisposableHandle;
import kotlinx.coroutines.android.HandlerContext;

/* loaded from: classes6.dex */
public final class HandlerContext extends HandlerDispatcher {
    public final Handler handler;
    public final HandlerContext immediate;
    public final boolean invokeImmediately;
    public final String name;

    @Override // kotlinx.coroutines.android.HandlerDispatcher, kotlinx.coroutines.MainCoroutineDispatcher
    public HandlerContext getImmediate() {
        return this.immediate;
    }

    public int hashCode() {
        int i;
        int iIdentityHashCode = System.identityHashCode(this.handler);
        if (this.invokeImmediately) {
            i = 1231;
        } else {
            i = 1237;
        }
        return iIdentityHashCode ^ i;
    }

    @Override // kotlinx.coroutines.MainCoroutineDispatcher, kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        String stringInternalImpl = toStringInternalImpl();
        if (stringInternalImpl == null) {
            String string = this.name;
            if (string == null) {
                string = this.handler.toString();
            }
            if (this.invokeImmediately) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(string);
                sb.append(".immediate");
                return StringBuilderCache.release(sb);
            }
            return string;
        }
        return stringInternalImpl;
    }

    public boolean equals(Object obj) {
        if (obj instanceof HandlerContext) {
            HandlerContext handlerContext = (HandlerContext) obj;
            if (handlerContext.handler == this.handler && handlerContext.invokeImmediately == this.invokeImmediately) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        if (this.invokeImmediately && Intrinsics.areEqual(Looper.myLooper(), this.handler.getLooper())) {
            return false;
        }
        return true;
    }

    public HandlerContext(Handler handler, String str) {
        this(handler, str, false);
    }

    public static final void invokeOnTimeout$lambda$2(HandlerContext handlerContext, Runnable runnable) {
        QmiHandler.removeCallbacks2(handlerContext.handler, runnable);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: dispatch */
    public void mo3551dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        if (!this.handler.post(runnable)) {
            cancelOnRejection(coroutineContext, runnable);
        }
    }

    private final void cancelOnRejection(CoroutineContext coroutineContext, Runnable runnable) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The task was rejected, the handler underlying the dispatcher '");
        sb.append(this);
        sb.append("' was closed");
        JobKt.cancel(coroutineContext, new CancellationException(StringBuilderCache.release(sb)));
        CoroutineHook.dispatch(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.Delay
    /* renamed from: scheduleResumeAfterDelay */
    public void mo3552scheduleResumeAfterDelay(long j, final CancellableContinuation<? super Unit> cancellableContinuation) {
        Runnable runnable = new Runnable() { // from class: kotlinx.coroutines.android.HandlerContext$scheduleResumeAfterDelay$$inlined$Runnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                cancellableContinuation.resumeUndispatched(this, Unit.INSTANCE);
            }
        };
        if (this.handler.postDelayed(runnable, RangesKt___RangesKt.coerceAtMost(j, 4611686018427387903L))) {
            cancellableContinuation.invokeOnCancellation(new ALambdaS486S0200000_13(this, runnable, 128));
        } else {
            cancelOnRejection(cancellableContinuation.getContext(), runnable);
        }
    }

    public HandlerContext(Handler handler, String str, boolean z) {
        HandlerContext handlerContext;
        super(null);
        this.handler = handler;
        this.name = str;
        this.invokeImmediately = z;
        if (z) {
            handlerContext = this;
        } else {
            handlerContext = new HandlerContext(handler, str, true);
        }
        this.immediate = handlerContext;
    }

    @Override // kotlinx.coroutines.android.HandlerDispatcher, kotlinx.coroutines.Delay
    public DisposableHandle invokeOnTimeout(long j, final Runnable runnable, CoroutineContext coroutineContext) {
        if (this.handler.postDelayed(runnable, RangesKt___RangesKt.coerceAtMost(j, 4611686018427387903L))) {
            return new DisposableHandle() { // from class: X.0LWO
                @Override // kotlinx.coroutines.DisposableHandle
                public final void dispose() {
                    HandlerContext.invokeOnTimeout$lambda$2(this.a, runnable);
                }
            };
        }
        cancelOnRejection(coroutineContext, runnable);
        return NonDisposableHandle.INSTANCE;
    }

    public /* synthetic */ HandlerContext(Handler handler, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i & 2) != 0 ? null : str);
    }
}
