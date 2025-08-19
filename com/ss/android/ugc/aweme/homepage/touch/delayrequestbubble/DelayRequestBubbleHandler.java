package com.ss.android.ugc.aweme.homepage.touch.delayrequestbubble;

import X.AbstractC1021500ca1;
import X.AbstractC21647719h2;
import X.C1013470cN4;
import X.C1021680caJ;
import X.C1021720caN;
import X.C1BUJ;
import X.C1FKJ;
import X.C565630M0g;
import X.C968590bCg;
import android.app.Activity;
import android.os.Handler;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachDelayRequestBubbleConfig;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DelayRequestBubbleHandler implements Handler.Callback {
    public final Function0<Unit> a;
    public long b;
    public final AtomicInteger c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final ConcurrentLinkedDeque<C1021720caN> LIZJ() {
        return (ConcurrentLinkedDeque) this.f.getValue();
    }

    public final int LIZLLL() {
        return ((Number) this.d.getValue()).intValue();
    }

    public final void LJI() {
        if (this.c.get() >= LIZLLL()) {
            return;
        }
        long j = this.b;
        if (j > 0 && (!LIZJ().isEmpty()) && !QmiHandler.hasMessages2((Handler) this.e.getValue(), 1)) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            ((Handler) this.e.getValue()).sendMessageDelayed(messageObtain, j);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("real startDelayTask: cycleTime:");
            sb.append(j);
            sb.append(" size:");
            sb.append(LIZJ().size());
            ALog.i("RequestBubbleHandler", StringBuilderCache.release(sb));
        }
    }

    public final C1021720caN LIZIZ(AbstractC1021500ca1 abstractC1021500ca1) {
        C1021720caN next;
        Iterator<C1021720caN> it = LIZJ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                AbstractC1021500ca1 abstractC1021500ca12 = next.LIZ;
                if (Intrinsics.areEqual(abstractC1021500ca12, abstractC1021500ca1) || Intrinsics.areEqual(abstractC1021500ca12.getClass(), abstractC1021500ca1.getClass())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    public final void LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshDelayTime from:");
        sb.append(str);
        ALog.i("RequestBubbleHandler", StringBuilderCache.release(sb));
        QmiHandler.removeMessages2((Handler) this.e.getValue(), 1);
        LJI();
    }

    public final void LJFF(C1021720caN c1021720caN) {
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf(LIZJ(), c1021720caN);
        LIZJ().remove(c1021720caN);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeOldRequest: index:");
        sb.append(iIndexOf);
        ALog.i("RequestBubbleHandler", StringBuilderCache.release(sb));
        if (iIndexOf == 0) {
            LJ("removeFirstRequest");
        }
    }

    public DelayRequestBubbleHandler(Function0<Unit> onTriggerMaxCount) {
        Intrinsics.checkNotNullParameter(onTriggerMaxCount, "onTriggerMaxCount");
        this.a = onTriggerMaxCount;
        this.c = new AtomicInteger(0);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(629));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 476));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(628));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS305S0000000_9.get$arr$(247));
    }

    public final boolean LIZ(Message msg) {
        Object objCreateFailure;
        boolean zBooleanValue;
        FragmentActivity fragmentActivity;
        C1013470cN4 c1013470cN4;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what != 1) {
            return false;
        }
        C1021720caN c1021720caNPoll = LIZJ().poll();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMessage trigger:");
        sb.append(c1021720caNPoll.LIZ);
        sb.append(" from:");
        sb.append(c1021720caNPoll.LIZIZ.LIZLLL);
        sb.append(" tab:");
        sb.append(c1021720caNPoll.LIZIZ.LIZ);
        ALog.i("RequestBubbleHandler", StringBuilderCache.release(sb));
        String str = c1021720caNPoll.LIZIZ.LIZ;
        if (((Boolean) MsgReachDelayRequestBubbleConfig.LIZJ.getValue()).booleanValue()) {
            try {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                AbstractC21647719h2 abstractC21647719h2LIZ = null;
                if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                    AbstractC21647719h2.w.getClass();
                    abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
                }
                objCreateFailure = C1FKJ.LIZ(str, abstractC21647719h2LIZ, currentActivity);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tou.delayrequestbubble.DelayRequestBubbleHandler", "canShowByAppEnvironment", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
                C1BUJ.LIZIZ.LIZ("Bubble", "RequestBubbleHandler canShowByAppEnvironment error by params empty. " + thM1869exceptionOrNullimpl.getMessage());
            } else if (Result.m1873isSuccessimpl(objCreateFailure)) {
                Pair pair = (Pair) objCreateFailure;
                zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
                ALog.i("RequestBubbleHandler", "verifyResult:" + zBooleanValue + ". failMsg:" + pair.getSecond());
            }
            zBooleanValue = true;
        } else {
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            if (this.c.get() >= LIZLLL()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("realSendBubbleRequest failed requestCount:");
                sb2.append(this.c.get());
                sb2.append(" maxRequestCount:");
                sb2.append(LIZLLL());
                ALog.i("RequestBubbleHandler", StringBuilderCache.release(sb2));
            } else {
                this.c.incrementAndGet();
                C1021680caJ c1021680caJ = new C1021680caJ(c1021720caNPoll.LIZ);
                C968590bCg c968590bCg = new C968590bCg(c1021720caNPoll.LIZ.LIZ(), c1021720caNPoll.LIZIZ.LIZLLL.getType(), CollectionsKt___CollectionsKt.toList((Set) this.g.getValue()), c1021720caNPoll.LIZIZ.LJ);
                C1013470cN4 c1013470cN42 = c1021720caNPoll.LIZIZ.LIZJ;
                if (c1013470cN42 != null) {
                    c1013470cN4 = new C1013470cN4(c1013470cN42.LIZ, c1013470cN42.LIZIZ, c1013470cN42.LIZJ, c1013470cN42.LIZLLL, null, c1013470cN42.LJFF, c1013470cN42.LJI, null, c968590bCg, c1013470cN42.LJIIIZ);
                } else {
                    c1013470cN4 = new C1013470cN4(null, null, null, null, null, false, null, null, c968590bCg, null, 767);
                }
                MsgReachFetcher.b.LJIIJ(c1021680caJ, c1013470cN4);
            }
        } else {
            LIZJ().offerFirst(c1021720caNPoll);
            ALog.i("RequestBubbleHandler", "can not show bubble, delay request");
        }
        if (this.c.get() >= LIZLLL()) {
            this.a.invoke();
            LIZJ().clear();
            QmiHandler.removeMessages2((Handler) this.e.getValue(), 1);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("end queue: requestCount:");
            sb3.append(this.c.get());
            sb3.append(" maxRequestCount:");
            sb3.append(LIZLLL());
            ALog.i("RequestBubbleHandler", StringBuilderCache.release(sb3));
        } else {
            LJI();
        }
        return true;
    }
}
