package com.ss.android.ugc.aweme.profile.tab3.core.common;

import X.C098S;
import X.C0LQD;
import X.C0LQG;
import X.InterfaceC2262671DaY;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent$doRealRefreshRequestOpt$2", f = "FireFoxCommonDataComponent.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15, 48}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FireFoxCommonDataComponent$doRealRefreshRequestOpt$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0LQD $callback;
    public int label;
    public final /* synthetic */ FireFoxCommonDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FireFoxCommonDataComponent$doRealRefreshRequestOpt$2(FireFoxCommonDataComponent fireFoxCommonDataComponent, C0LQD c0lqd, Continuation<? super FireFoxCommonDataComponent$doRealRefreshRequestOpt$2> continuation) {
        super(2, continuation);
        this.this$0 = fireFoxCommonDataComponent;
        this.$callback = c0lqd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FireFoxCommonDataComponent$doRealRefreshRequestOpt$2(this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent$doRealRefreshRequestOpt$2$1", f = "FireFoxCommonDataComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent$doRealRefreshRequestOpt$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0LQD $callback;
        public final /* synthetic */ List<Aweme> $result;
        public int label;
        public final /* synthetic */ FireFoxCommonDataComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<Aweme> list, C0LQD c0lqd, FireFoxCommonDataComponent fireFoxCommonDataComponent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$result = list;
            this.$callback = c0lqd;
            this.this$0 = fireFoxCommonDataComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$result, this.$callback, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Boolean boolBoxBoolean;
            C0LQG c0lqgLJJJJJL;
            Throwable th;
            Exception exc;
            C0LQG c0lqgLJJJJJL2;
            C0LQG c0lqgLJJJJJL3;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<Aweme> list = this.$result;
                Throwable th2 = null;
                if (list == null) {
                    C0LQD c0lqd = this.$callback;
                    InterfaceC2262671DaY interfaceC2262671DaY = this.this$0.d;
                    if (interfaceC2262671DaY != null && (c0lqgLJJJJJL3 = interfaceC2262671DaY.LJJJJJL()) != null) {
                        th = c0lqgLJJJJJL3.LJI;
                    } else {
                        th = null;
                    }
                    if (th instanceof Exception) {
                        exc = (Exception) th;
                    } else {
                        exc = null;
                    }
                    c0lqd.LIZ(exc);
                    FireFoxCommonDataComponent fireFoxCommonDataComponent = this.this$0;
                    InterfaceC2262671DaY interfaceC2262671DaY2 = fireFoxCommonDataComponent.d;
                    if (interfaceC2262671DaY2 != null && (c0lqgLJJJJJL2 = interfaceC2262671DaY2.LJJJJJL()) != null) {
                        th2 = c0lqgLJJJJJL2.LJI;
                    }
                    fireFoxCommonDataComponent.LJIIJ(th2, false);
                } else {
                    C0LQD c0lqd2 = this.$callback;
                    InterfaceC2262671DaY interfaceC2262671DaY3 = this.this$0.d;
                    if (interfaceC2262671DaY3 != null && (c0lqgLJJJJJL = interfaceC2262671DaY3.LJJJJJL()) != null) {
                        boolBoxBoolean = Boxing.boxBoolean(c0lqgLJJJJJL.LIZLLL);
                    } else {
                        boolBoxBoolean = null;
                    }
                    C098S.LIZIZ(boolBoxBoolean);
                    c0lqd2.LIZIZ(list);
                    this.this$0.LJIIJ(null, true);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r6 = 0
            r4 = 2
            r2 = 1
            if (r0 == 0) goto L15
            if (r0 == r2) goto L3e
            if (r0 != r4) goto L5b
            kotlin.ResultKt.throwOnFailure(r8)
        L12:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L15:
            kotlin.ResultKt.throwOnFailure(r8)
            com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent r1 = r7.this$0
            r1.getClass()
            java.lang.Class<X.0LQ7> r0 = X.C0LQ7.class
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = r1.LIZJ(r0)
            X.0LQ7 r0 = (X.C0LQ7) r0
            if (r0 == 0) goto L2a
            r0.jC0()
        L2a:
            com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent r0 = r7.this$0
            r0.LJIIIZ()
            com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent r0 = r7.this$0
            X.1DaY r0 = r0.d
            if (r0 == 0) goto L44
            r7.label = r2
            java.lang.Object r8 = r0.LJJJJJ()
            if (r8 != r5) goto L41
            return r5
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
        L41:
            java.util.List r8 = (java.util.List) r8
            goto L45
        L44:
            r8 = r6
        L45:
            kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent$doRealRefreshRequestOpt$2$1 r2 = new com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent$doRealRefreshRequestOpt$2$1
            X.0LQD r1 = r7.$callback
            com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent r0 = r7.this$0
            r2.<init>(r8, r1, r0, r6)
            r7.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r7)
            if (r0 != r5) goto L12
            return r5
        L5b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent$doRealRefreshRequestOpt$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
