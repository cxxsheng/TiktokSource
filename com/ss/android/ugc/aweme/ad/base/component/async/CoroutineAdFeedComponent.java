package com.ss.android.ugc.aweme.ad.base.component.async;

import X.AnonymousClass1926;
import X.AnonymousClass1927;
import X.AnonymousClass1928;
import X.AnonymousClass1929;
import X.C146D;
import X.C21401518iQ;
import X.C215148191r;
import X.C215149191s;
import X.C951810alc;
import X.InterfaceC374620Efh;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.exp.AsyncAdFeedComponentTimeoutExp;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.base.settings.CoroutineComponentOptAB;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ReceiveChannel;

/* loaded from: classes40.dex */
public abstract class CoroutineAdFeedComponent extends BaseAdFeedComponent implements CoroutineScope {
    public Channel<InterfaceC374620Efh> A;
    public CoroutineContext B;
    public final ArrayList<AnonymousClass1926> C;
    public Deferred<Unit> D;
    public final int E;
    public final AtomicBoolean F;

    public abstract Object LJJLIIIJLJLI(Continuation<? super Unit> continuation);

    public abstract Object LJJLIIIJLLLLLLLZ(boolean z, Continuation<? super Unit> continuation);

    public abstract Object LJJLIIJ(InterfaceC374620Efh interfaceC374620Efh, Continuation<? super Unit> continuation);

    public abstract Object LJJLIL(Continuation continuation);

    public abstract Object LJJLJ(String str, Continuation<? super Unit> continuation);

    public abstract Unit LJJLJLI(C951810alc c951810alc);

    public abstract Object LJJLL(Continuation continuation);

    public abstract Object LJJZ(Continuation<? super Unit> continuation);

    public abstract Object LJJZZI(Continuation<? super Unit> continuation);

    public abstract Object LJJZZIII(Continuation<? super Unit> continuation);

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.B;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            Iterator<AnonymousClass1926> it = this.C.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                AnonymousClass1926 next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                AnonymousClass1926 anonymousClass1926 = next;
                if (anonymousClass1926.LIZ() == this.E) {
                    anonymousClass1926.LIZJ(fragment);
                }
            }
        }
        LJJLIIIJL(new C215148191r(), true);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            Iterator<AnonymousClass1926> it = this.C.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                AnonymousClass1926 next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                AnonymousClass1926 anonymousClass1926 = next;
                if (anonymousClass1926.LIZ() == this.E) {
                    anonymousClass1926.LIZIZ(fragment);
                }
            }
        }
        LJJLIIIJL(new C215149191s(), true);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        int i;
        super.LJJIJLIJ();
        CoroutineContext coroutineContextPlus = this.B.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
        Intrinsics.checkNotNullParameter(coroutineContextPlus, "<set-?>");
        this.B = coroutineContextPlus;
        int i2 = 0;
        if (CoroutineComponentOptAB.LIZIZ() && CoroutineComponentOptAB.LIZJ().LIZJ() == 1) {
            i = 7;
        } else {
            i2 = UserPublishActiveness.INVALID_VALUE;
            i = 6;
        }
        this.A = ChannelKt.Channel$default(i2, null, null, i, null);
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            Iterator<AnonymousClass1926> it = this.C.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                AnonymousClass1926 next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                AnonymousClass1926 anonymousClass1926 = next;
                if (anonymousClass1926.LIZ() == 0) {
                    anonymousClass1926.LIZJ(fragment);
                }
            }
        }
        this.F.set(true);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new CoroutineAdFeedComponent$onBind$2(this, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJJL() {
        boolean z;
        Object objCreateFailure;
        super.LJJJJL();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            Iterator<AnonymousClass1926> it = this.C.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                AnonymousClass1926 next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                AnonymousClass1926 anonymousClass1926 = next;
                if (anonymousClass1926.LIZ() == 0) {
                    anonymousClass1926.LIZIZ(fragment);
                }
            }
        }
        if (CoroutineComponentOptAB.LIZLLL()) {
            CoroutineContext coroutineContext = this.B;
            Job.Key key = Job.Key;
            Job job = (Job) coroutineContext.get(key);
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.B.minusKey(key);
            CoroutineContext coroutineContextPlus = this.B.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
            Intrinsics.checkNotNullParameter(coroutineContextPlus, "<set-?>");
            this.B = coroutineContextPlus;
            this.D = BuildersKt__Builders_commonKt.async$default(this, null, null, new CoroutineAdFeedComponent$onUnBind$2(this, null), 3, null);
            if (!CoroutineComponentOptAB.LIZ()) {
                Channel<InterfaceC374620Efh> channel = this.A;
                if (channel != null) {
                    ReceiveChannel.DefaultImpls.cancel$default(channel, null, 1, null);
                }
                this.A = null;
            }
        } else {
            if (CoroutineComponentOptAB.LIZIZ() && CoroutineComponentOptAB.LIZJ().LJII()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent$onUnBind$3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass1(this, null), 1, null);
                        countDownLatch.countDown();
                    }

                    @DebugMetadata(c = "com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent$onUnBind$3$1", f = "CoroutineAdFeedComponent.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent$onUnBind$3$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public /* synthetic */ Object L$0;
                        public int label;
                        public final /* synthetic */ CoroutineAdFeedComponent this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(CoroutineAdFeedComponent coroutineAdFeedComponent, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.this$0 = coroutineAdFeedComponent;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                            anonymousClass1.L$0 = obj;
                            return anonymousClass1;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i != 0) {
                                if (i == 1) {
                                    ResultKt.throwOnFailure(obj);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                ResultKt.throwOnFailure(obj);
                                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                                if (CoroutineComponentOptAB.LIZ()) {
                                    Channel<InterfaceC374620Efh> channel = this.this$0.A;
                                    if (channel != null) {
                                        Boxing.boxBoolean(channel.close(new OnUnBindCancellationException(coroutineScope)));
                                    }
                                    this.this$0.A = null;
                                }
                                Job job = (Job) this.this$0.B.get(Job.Key);
                                if (job == null) {
                                    return null;
                                }
                                job.cancel((CancellationException) new OnUnBindCancellationException(coroutineScope));
                                this.label = 1;
                                if (job.join(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                }, "CoroutineAdFeedComponentOnUnBindThread"));
                try {
                    countDownLatch.await(((Number) AsyncAdFeedComponentTimeoutExp.LIZ.getValue()).longValue(), TimeUnit.MILLISECONDS);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ba.com3.asy.cor5", "ounbi", "java/lang/Exception", ProfileManager.VERSION);
                    AdALogHelper.LIZLLL("BaseAdFeedComponent", "CountDownloadLatch timeout", e);
                    EnsureManager.ensureNotReachHere(e);
                }
                CoroutineContext coroutineContextMinusKey = this.B.minusKey(Job.Key);
                Intrinsics.checkNotNullParameter(coroutineContextMinusKey, "<set-?>");
                this.B = coroutineContextMinusKey;
                if (!CoroutineComponentOptAB.LIZ()) {
                    Channel<InterfaceC374620Efh> channel2 = this.A;
                    if (channel2 != null) {
                        ReceiveChannel.DefaultImpls.cancel$default(channel2, null, 1, null);
                    }
                    this.A = null;
                }
            } else {
                try {
                    Channel<InterfaceC374620Efh> channel3 = this.A;
                    if (channel3 != null) {
                        ReceiveChannel.DefaultImpls.cancel$default(channel3, null, 1, null);
                    }
                    this.A = null;
                    CoroutineContext coroutineContext2 = this.B;
                    Job.Key key2 = Job.Key;
                    Job job2 = (Job) coroutineContext2.get(key2);
                    if (job2 != null) {
                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                    }
                    this.B.minusKey(key2);
                    CoroutineContext coroutineContextPlus2 = this.B.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
                    Intrinsics.checkNotNullParameter(coroutineContextPlus2, "<set-?>");
                    this.B = coroutineContextPlus2;
                    objCreateFailure = BuildersKt__Builders_commonKt.async$default(this, null, null, new CoroutineAdFeedComponent$onUnBind$4$1(this, null), 3, null);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ba.com3.asy.cor5", "ounbi", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    AdALogHelper.LIZLLL("BaseAdFeedComponent", "onUnBind catch exception", thM1869exceptionOrNullimpl);
                    if ((!CoroutineComponentOptAB.LIZIZ() || !CoroutineComponentOptAB.LIZJ().LJIIIIZZ()) && this.F.get()) {
                        throw thM1869exceptionOrNullimpl;
                    }
                }
                Result.m1865boximpl(objCreateFailure);
            }
        }
        this.F.set(false);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(final int i) {
        LJJLIIIJL(new InterfaceC374620Efh(i) { // from class: X.192A
        }, true);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJ(String str) {
        super.LJJJ(str);
        LJJLIIIJL(new AnonymousClass1929(str), false);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(final String str) {
        super.LJJJJI(str);
        LJJLIIIJL(new InterfaceC374620Efh(str) { // from class: X.192B
        }, true);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(final int i) {
        LJJLIIIJL(new InterfaceC374620Efh(i) { // from class: X.192C
        }, true);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJ(final String str) {
        super.LJJJJJ(str);
        LJJLIIIJL(new InterfaceC374620Efh(str) { // from class: X.192D
        }, false);
    }

    public final void LJJLIIIJJIZ(AnonymousClass1926 liveDataChannelTransmitter) {
        Intrinsics.checkNotNullParameter(liveDataChannelTransmitter, "liveDataChannelTransmitter");
        this.C.add(liveDataChannelTransmitter);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        LJJLIIIJL(new AnonymousClass1928(command.LIZ), false);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJI(C951810alc params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJJI(params);
        LJJLIIIJL(new AnonymousClass1927(params), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineAdFeedComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        this.C = new ArrayList<>();
        this.E = 1;
        this.F = new AtomicBoolean(false);
    }

    public final void LJJLIIIJL(InterfaceC374620Efh lifecycle, boolean z) {
        Channel<InterfaceC374620Efh> channel;
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        if (CoroutineComponentOptAB.LIZIZ() && CoroutineComponentOptAB.LIZJ().LIZIZ() && (channel = this.A) != null && channel.isClosedForSend()) {
            return;
        }
        if (CoroutineComponentOptAB.LIZIZ() && CoroutineComponentOptAB.LIZJ().LIZJ() == 1) {
            if (!z) {
                Channel<InterfaceC374620Efh> channel2 = this.A;
                if (channel2 == null) {
                    return;
                }
                ChannelResult.m3534isSuccessimpl(channel2.mo3514trySendJP2dKIU(lifecycle));
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new CoroutineAdFeedComponent$offer$1(this, lifecycle, null), 3, null);
            return;
        }
        Channel<InterfaceC374620Efh> channel3 = this.A;
        if (channel3 == null) {
            return;
        }
        ChannelResult.m3534isSuccessimpl(channel3.mo3514trySendJP2dKIU(lifecycle));
    }
}
