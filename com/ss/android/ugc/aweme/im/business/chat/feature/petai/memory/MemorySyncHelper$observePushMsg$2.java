package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.C02QB;
import X.C529720KjH;
import X.C529780KjN;
import X.C529790KjO;
import X.C529810KjQ;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes5.dex */
public final class MemorySyncHelper$observePushMsg$2<T> implements FlowCollector {
    public final /* synthetic */ MemorySyncHelper a;

    public MemorySyncHelper$observePushMsg$2(MemorySyncHelper memorySyncHelper) {
        this.a = memorySyncHelper;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$2$1", f = "MemorySyncHelper.kt", i = {}, l = {197, 201, 205}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ C529720KjH $it;
        public int label;
        public final /* synthetic */ MemorySyncHelper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C529720KjH c529720KjH, MemorySyncHelper memorySyncHelper, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$it = c529720KjH;
            this.this$0 = memorySyncHelper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$it, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1 && i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                C529720KjH c529720KjH = this.$it;
                C02QB c02qb = c529720KjH.LIZIZ;
                if (c02qb instanceof C529780KjN) {
                    this.label = 1;
                    if (this.this$0.LJII(c529720KjH, (C529780KjN) c02qb, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (c02qb instanceof C529790KjO) {
                    this.label = 2;
                    if (this.this$0.LJIIJ(c529720KjH, (C529790KjO) c02qb, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (c02qb instanceof C529810KjQ) {
                    this.label = 3;
                    if (this.this$0.LJI(c529720KjH, (C529810KjQ) c02qb, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(X.C529720KjH r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$2$emit$1
            if (r0 == 0) goto L20
            r6 = r10
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$2$emit$1 r6 = (com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$2$emit$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r7 = 1
            if (r0 == 0) goto L32
            if (r0 != r7) goto L2a
            goto L26
        L20:
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$2$emit$1 r6 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$2$emit$1
            r6.<init>(r8, r10)
            goto L12
        L26:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L87
            goto L9a
        L2a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L32:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper r0 = r8.a     // Catch: java.lang.Exception -> L87
            X.0KcG r2 = r0.LIZ     // Catch: java.lang.Exception -> L87
            java.lang.String r1 = r9.LJIIJ     // Catch: java.lang.Exception -> L87
            java.lang.String r0 = "<get-convId>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L87
            X.0KcI r0 = r2.LJI(r1)     // Catch: java.lang.Exception -> L87
            r4 = 0
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PETAI     // Catch: java.lang.Exception -> L87
            java.lang.String r0 = "handlePushMsg generating return"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r1, r0, r4)     // Catch: java.lang.Exception -> L87
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper r0 = r8.a     // Catch: java.lang.Exception -> L87
            java.lang.String r3 = r9.LIZLLL     // Catch: java.lang.Exception -> L87
            long r1 = r9.LJ     // Catch: java.lang.Exception -> L87
            r0.getClass()     // Catch: java.lang.Exception -> L87
            r0 = 6
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper.LJIIL(r0, r1, r3)     // Catch: java.lang.Exception -> L87
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L87
            return r0
        L5e:
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper r0 = r8.a     // Catch: java.lang.Exception -> L87
            X.0KcG r3 = r0.LIZ     // Catch: java.lang.Exception -> L87
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L87
            java.lang.String r0 = "handlePushMsg-"
            r1.append(r0)     // Catch: java.lang.Exception -> L87
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb.ChatAIPetMemorySyncMessage r0 = r9.LIZ     // Catch: java.lang.Exception -> L87
            java.lang.String r0 = r0.Cmd     // Catch: java.lang.Exception -> L87
            r1.append(r0)     // Catch: java.lang.Exception -> L87
            com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L87
            java.lang.String r2 = r9.LJIIIZ     // Catch: java.lang.Exception -> L87
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$2$1 r1 = new com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$2$1     // Catch: java.lang.Exception -> L87
            com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper r0 = r8.a     // Catch: java.lang.Exception -> L87
            r1.<init>(r9, r0, r4)     // Catch: java.lang.Exception -> L87
            r6.label = r7     // Catch: java.lang.Exception -> L87
            java.lang.Object r0 = r3.LJ(r2, r1, r6)     // Catch: java.lang.Exception -> L87
            if (r0 != r5) goto L9a
            return r5
        L87:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.cha.fea.petai.mem.MemorySyncHelper$observePushMsg$2"
            java.lang.String r2 = "emit"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PETAI
            java.lang.String r0 = "observePushMsg failed"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZLLL(r1, r0, r4)
        L9a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$2.emit(X.0KjH, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
