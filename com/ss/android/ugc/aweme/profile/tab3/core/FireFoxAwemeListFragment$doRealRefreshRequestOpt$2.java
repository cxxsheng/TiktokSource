package com.ss.android.ugc.aweme.profile.tab3.core;

import X.C098S;
import X.C0LQG;
import X.InterfaceC2262671DaY;
import X.InterfaceC561830Lty;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment$doRealRefreshRequestOpt$2", f = "FireFoxAwemeListFragment.kt", i = {}, l = {576, 578}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FireFoxAwemeListFragment$doRealRefreshRequestOpt$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FireFoxAwemeListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FireFoxAwemeListFragment$doRealRefreshRequestOpt$2(FireFoxAwemeListFragment fireFoxAwemeListFragment, Continuation<? super FireFoxAwemeListFragment$doRealRefreshRequestOpt$2> continuation) {
        super(2, continuation);
        this.this$0 = fireFoxAwemeListFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FireFoxAwemeListFragment$doRealRefreshRequestOpt$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0058 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 0
            r3 = 2
            r2 = 1
            if (r0 == 0) goto L15
            if (r0 == r2) goto L3e
            if (r0 != r3) goto L59
            kotlin.ResultKt.throwOnFailure(r7)
        L12:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L15:
            kotlin.ResultKt.throwOnFailure(r7)
            com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment r1 = r6.this$0
            r1.getClass()
            java.lang.Class<X.0LQ7> r0 = X.C0LQ7.class
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = r1.uV(r0)
            X.0LQ7 r0 = (X.C0LQ7) r0
            if (r0 == 0) goto L2a
            r0.jC0()
        L2a:
            com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment r0 = r6.this$0
            r0.PV()
            com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment r0 = r6.this$0
            X.1DaY r0 = r0.x
            if (r0 == 0) goto L44
            r6.label = r2
            java.lang.Object r7 = r0.LJJJJJ()
            if (r7 != r5) goto L41
            return r5
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
        L41:
            java.util.List r7 = (java.util.List) r7
            goto L45
        L44:
            r7 = r4
        L45:
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment$doRealRefreshRequestOpt$2$1 r1 = new com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment$doRealRefreshRequestOpt$2$1
            com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment r0 = r6.this$0
            r1.<init>(r7, r0, r4)
            r6.label = r3
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
            if (r0 != r5) goto L12
            return r5
        L59:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment$doRealRefreshRequestOpt$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment$doRealRefreshRequestOpt$2$1", f = "FireFoxAwemeListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment$doRealRefreshRequestOpt$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Aweme> $result;
        public int label;
        public final /* synthetic */ FireFoxAwemeListFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<Aweme> list, FireFoxAwemeListFragment fireFoxAwemeListFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$result = list;
            this.this$0 = fireFoxAwemeListFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$result, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Boolean boolBoxBoolean;
            C0LQG c0lqgLJJJJJL;
            Boolean boolBoxBoolean2;
            Boolean boolBoxBoolean3;
            C0LQG c0lqgLJJJJJL2;
            C0LQG c0lqgLJJJJJL3;
            Throwable th;
            Exception exc;
            C0LQG c0lqgLJJJJJL4;
            C0LQG c0lqgLJJJJJL5;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<Aweme> list = this.$result;
                Throwable th2 = null;
                if (list == null) {
                    FireFoxAwemeListFragment fireFoxAwemeListFragment = this.this$0;
                    InterfaceC2262671DaY interfaceC2262671DaY = fireFoxAwemeListFragment.x;
                    if (interfaceC2262671DaY != null && (c0lqgLJJJJJL5 = interfaceC2262671DaY.LJJJJJL()) != null) {
                        th = c0lqgLJJJJJL5.LJI;
                    } else {
                        th = null;
                    }
                    if (th instanceof Exception) {
                        exc = (Exception) th;
                    } else {
                        exc = null;
                    }
                    fireFoxAwemeListFragment.showLoadError(exc);
                    FireFoxAwemeListFragment fireFoxAwemeListFragment2 = this.this$0;
                    InterfaceC2262671DaY interfaceC2262671DaY2 = fireFoxAwemeListFragment2.x;
                    if (interfaceC2262671DaY2 != null && (c0lqgLJJJJJL4 = interfaceC2262671DaY2.LJJJJJL()) != null) {
                        th2 = c0lqgLJJJJJL4.LJI;
                    }
                    fireFoxAwemeListFragment2.RV(th2, false);
                } else if (list.isEmpty()) {
                    FireFoxAwemeListFragment fireFoxAwemeListFragment3 = this.this$0;
                    List<Aweme> list2 = this.$result;
                    InterfaceC2262671DaY interfaceC2262671DaY3 = fireFoxAwemeListFragment3.x;
                    if (interfaceC2262671DaY3 != null && (c0lqgLJJJJJL3 = interfaceC2262671DaY3.LJJJJJL()) != null) {
                        boolBoxBoolean2 = Boxing.boxBoolean(c0lqgLJJJJJL3.LIZLLL);
                    } else {
                        boolBoxBoolean2 = null;
                    }
                    fireFoxAwemeListFragment3.onRefreshResult(list2, C098S.LIZIZ(boolBoxBoolean2));
                    InterfaceC2262671DaY interfaceC2262671DaY4 = this.this$0.x;
                    if (interfaceC2262671DaY4 != null && (c0lqgLJJJJJL2 = interfaceC2262671DaY4.LJJJJJL()) != null) {
                        boolBoxBoolean3 = Boxing.boxBoolean(c0lqgLJJJJJL2.LIZLLL);
                    } else {
                        boolBoxBoolean3 = null;
                    }
                    if (C098S.LIZ(boolBoxBoolean3)) {
                        this.this$0.showLoadEmpty();
                    }
                    this.this$0.RV(null, true);
                } else {
                    FireFoxAwemeListFragment fireFoxAwemeListFragment4 = this.this$0;
                    List<Aweme> list3 = this.$result;
                    InterfaceC2262671DaY interfaceC2262671DaY5 = fireFoxAwemeListFragment4.x;
                    if (interfaceC2262671DaY5 != null && (c0lqgLJJJJJL = interfaceC2262671DaY5.LJJJJJL()) != null) {
                        boolBoxBoolean = Boxing.boxBoolean(c0lqgLJJJJJL.LIZLLL);
                    } else {
                        boolBoxBoolean = null;
                    }
                    fireFoxAwemeListFragment4.onRefreshResult(list3, C098S.LIZIZ(boolBoxBoolean));
                    InterfaceC561830Lty interfaceC561830Lty = (InterfaceC561830Lty) this.this$0.uV(InterfaceC561830Lty.class);
                    if (interfaceC561830Lty != null) {
                        interfaceC561830Lty.SS0();
                    }
                    this.this$0.RV(null, true);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
