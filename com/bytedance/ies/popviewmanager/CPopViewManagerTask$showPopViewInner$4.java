package com.bytedance.ies.popviewmanager;

import X.C112J;
import X.C19527511Li;
import X.C19820912a4;
import X.InterfaceC19821612aB;
import android.os.Handler;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.MobHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.bytedance.ies.popviewmanager.CPopViewManagerTask$showPopViewInner$4", f = "CPopViewManagerTask.kt", i = {}, l = {566}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class CPopViewManagerTask$showPopViewInner$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C112J $context;
    public final /* synthetic */ long $lastPopViewDismissTime;
    public final /* synthetic */ Object $popView;
    public final /* synthetic */ int $popViewExecuteCount;
    public final /* synthetic */ int $showPopViewCountInSession;
    public final /* synthetic */ C19820912a4 $this_showPopViewInner;
    public int label;
    public final /* synthetic */ CPopViewManagerTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CPopViewManagerTask$showPopViewInner$4(CPopViewManagerTask cPopViewManagerTask, C19820912a4 c19820912a4, Object obj, long j, int i, int i2, C112J c112j, Continuation<? super CPopViewManagerTask$showPopViewInner$4> continuation) {
        super(2, continuation);
        this.this$0 = cPopViewManagerTask;
        this.$this_showPopViewInner = c19820912a4;
        this.$popView = obj;
        this.$lastPopViewDismissTime = j;
        this.$showPopViewCountInSession = i;
        this.$popViewExecuteCount = i2;
        this.$context = c112j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CPopViewManagerTask$showPopViewInner$4(this.this$0, this.$this_showPopViewInner, this.$popView, this.$lastPopViewDismissTime, this.$showPopViewCountInSession, this.$popViewExecuteCount, this.$context, continuation);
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
            long millis = TimeUnit.MILLISECONDS.toMillis(50L);
            this.label = 1;
            if (DelayKt.delay(millis, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.this$0.i, Dispatchers.getMain(), null, new AnonymousClass1(this.$this_showPopViewInner, this.$popView, this.this$0, this.$lastPopViewDismissTime, this.$showPopViewCountInSession, this.$popViewExecuteCount, this.$context, null), 2, null);
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.bytedance.ies.popviewmanager.CPopViewManagerTask$showPopViewInner$4$1", f = "CPopViewManagerTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.popviewmanager.CPopViewManagerTask$showPopViewInner$4$1, reason: invalid class name */
    /* loaded from: classes35.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C112J $context;
        public final /* synthetic */ long $lastPopViewDismissTime;
        public final /* synthetic */ Object $popView;
        public final /* synthetic */ int $popViewExecuteCount;
        public final /* synthetic */ int $showPopViewCountInSession;
        public final /* synthetic */ C19820912a4 $this_showPopViewInner;
        public int label;
        public final /* synthetic */ CPopViewManagerTask this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C19820912a4 c19820912a4, Object obj, CPopViewManagerTask cPopViewManagerTask, long j, int i, int i2, C112J c112j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_showPopViewInner = c19820912a4;
            this.$popView = obj;
            this.this$0 = cPopViewManagerTask;
            this.$lastPopViewDismissTime = j;
            this.$showPopViewCountInSession = i;
            this.$popViewExecuteCount = i2;
            this.$context = c112j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_showPopViewInner, this.$popView, this.this$0, this.$lastPopViewDismissTime, this.$showPopViewCountInSession, this.$popViewExecuteCount, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            View view;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Method method = CPopViewManagerTask.v;
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
                if (method != null) {
                    objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.$this_showPopViewInner.LJI, new Object[]{this.$popView});
                }
                if ((objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof View) && (view = (View) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke) != null) {
                    PopViewManagerDelegate.LIZ.getClass();
                    if (PopViewManagerDelegate.LJIILLIIL.get()) {
                        C19527511Li.LIZ(new ALambdaS870S0100000_39(this.$this_showPopViewInner, 412));
                        this.$this_showPopViewInner.LJI.getStateWrapper().LIZJ();
                    } else {
                        MobHelper mobHelper = MobHelper.LIZ;
                        CPopViewManagerTask cPopViewManagerTask = this.this$0;
                        long j = cPopViewManagerTask.d;
                        long jLIZJ = cPopViewManagerTask.r.LIZJ(this.$this_showPopViewInner.LIZIZ);
                        long j2 = this.$lastPopViewDismissTime;
                        CPopViewManagerTask cPopViewManagerTask2 = this.this$0;
                        int i = cPopViewManagerTask2.e;
                        int i2 = cPopViewManagerTask2.s;
                        int i3 = this.$showPopViewCountInSession;
                        int i4 = this.$popViewExecuteCount;
                        C19820912a4 c19820912a4 = this.$this_showPopViewInner;
                        C112J c112j = this.$context;
                        mobHelper.getClass();
                        MobHelper.LJI(j, jLIZJ, j2, i, i2, i3, i4, c19820912a4, c112j);
                        CPopViewManagerTask cPopViewManagerTask3 = this.this$0;
                        C112J c112j2 = this.$context;
                        InterfaceC19821612aB interfaceC19821612aB = this.$this_showPopViewInner.LIZ;
                        Object obj2 = this.$popView;
                        cPopViewManagerTask3.getClass();
                        CPopViewManagerTask.LJII(c112j2, interfaceC19821612aB, obj2);
                        this.this$0.LJIIIZ(this.$this_showPopViewInner, view);
                    }
                } else {
                    C19527511Li.LIZ(new ALambdaS870S0100000_39(this.$this_showPopViewInner, 411));
                    MobHelper mobHelper2 = MobHelper.LIZ;
                    final CopyOnWriteArraySet<String> mobHistory = this.this$0.j;
                    final C19820912a4 me2 = this.$this_showPopViewInner;
                    mobHelper2.getClass();
                    Intrinsics.checkNotNullParameter(mobHistory, "mobHistory");
                    Intrinsics.checkNotNullParameter(me2, "me");
                    PopViewManager.LIZ.getClass();
                    Handler handler = PopViewManager.LIZIZ().LJI;
                    if (handler != null) {
                        handler.post(new Runnable() { // from class: X.12Zw
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!mobHistory.contains(me2.LIZIZ)) {
                                    MobHelper mobHelper3 = MobHelper.LIZ;
                                    C19820912a4 c19820912a42 = me2;
                                    mobHelper3.getClass();
                                    MobHelper.LJII(c19820912a42, 6);
                                    mobHistory.add(me2.LIZIZ);
                                }
                            }
                        });
                    } else if (!mobHistory.contains(me2.LIZIZ)) {
                        MobHelper.LJII(me2, 6);
                        mobHistory.add(me2.LIZIZ);
                    }
                    C19820912a4 c19820912a42 = this.$this_showPopViewInner;
                    MobHelper.LJFF(this.$this_showPopViewInner.LIZJ, c19820912a42.LIZIZ, c19820912a42.LIZLLL.getTag());
                    this.$this_showPopViewInner.LJI.getStateWrapper().LIZJ();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
