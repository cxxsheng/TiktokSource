package com.bytedance.live.artist.core;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelKt;

@DebugMetadata(c = "com.bytedance.live.artist.core.CoreEngine$start$1", f = "CoreEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class CoreEngine$start$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public CoroutineScope p$;
    public final /* synthetic */ CoreEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreEngine$start$1(CoreEngine coreEngine, Continuation continuation) {
        super(2, continuation);
        this.this$0 = coreEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoreEngine$start$1 coreEngine$start$1 = new CoreEngine$start$1(this.this$0, continuation);
        coreEngine$start$1.p$ = (CoroutineScope) obj;
        return coreEngine$start$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.live.artist.core.CoreEngine$start$1$1", f = "CoreEngine.kt", i = {0, 0}, l = {169}, m = "invokeSuspend", n = {"$this$launch", "channel"}, s = {"L$0", "L$1"})
    /* renamed from: com.bytedance.live.artist.core.CoreEngine$start$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public Object L$1;
        public int label;
        public CoroutineScope p$;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = CoreEngine$start$1.this.new AnonymousClass1(continuation);
            anonymousClass1.p$ = (CoroutineScope) obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0045 -> B:6:0x0010). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r8.label
                r5 = 1
                if (r0 == 0) goto L16
                if (r0 != r5) goto L48
                java.lang.Object r4 = r8.L$0
                kotlin.ResultKt.throwOnFailure(r9)
            L10:
                java.lang.Runnable r9 = (java.lang.Runnable) r9
                r9.run()     // Catch: java.lang.Throwable -> L1c
                goto L33
            L16:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.CoroutineScope r4 = r8.p$
                goto L33
            L1c:
                r7 = move-exception
                java.lang.String r3 = "c.b.l.artist.co.CoreEngine$start$1$1"
                java.lang.String r2 = "invokeSuspend"
                java.lang.String r1 = "java/lang/Throwable"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r3, r2, r1, r0)
                com.bytedance.live.artist.core.CoreEngine$start$1 r0 = com.bytedance.live.artist.core.CoreEngine$start$1.this
                com.bytedance.live.artist.core.CoreEngine r0 = r0.this$0
                X.0rgb r1 = r0.LJIJ
                java.lang.String r0 = "task exception"
                r1.LIZIZ(r0, r7)
            L33:
                com.bytedance.live.artist.core.CoreEngine$start$1 r0 = com.bytedance.live.artist.core.CoreEngine$start$1.this
                com.bytedance.live.artist.core.CoreEngine r0 = r0.this$0
                kotlinx.coroutines.channels.Channel<java.lang.Runnable> r0 = r0.LJII
                if (r0 == 0) goto L50
                r8.L$0 = r4
                r8.L$1 = r0
                r8.label = r5
                java.lang.Object r9 = r0.receive(r8)
                if (r9 != r6) goto L10
                return r6
            L48:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L50:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.live.artist.core.CoreEngine$start$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoreEngine coreEngine = this.this$0;
            if (!coreEngine.LJFF && !coreEngine.LJI) {
                coreEngine.LJFF = true;
                coreEngine.LJIIZILJ.LIZ(AFLambdaS390S0000000_32.get$arr$(322));
                this.this$0.LJIJI.LIZIZ();
                this.this$0.LJII = ChannelKt.Channel(UserPublishActiveness.INVALID_VALUE);
                CoreEngine coreEngine2 = this.this$0;
                coreEngine2.LJIIIIZZ = BuildersKt__Builders_commonKt.launch$default(coreEngine2.LIZLLL, null, null, new AnonymousClass1(null), 3, null);
                CoreEngine coreEngine3 = this.this$0;
                coreEngine3.LJIIJ = BuildersKt__Builders_commonKt.launch$default(coreEngine3.LIZLLL, null, null, new AnonymousClass2(null), 3, null);
                this.this$0.LJI(0.0f);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @DebugMetadata(c = "com.bytedance.live.artist.core.CoreEngine$start$1$2", f = "CoreEngine.kt", i = {0, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3}, l = {180, 249, 194, 199}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "deltaTimeInMs", "$this$withPermit$iv", "action$iv", "$this$launch", "deltaTimeInMs", "renderRequest", "$this$launch", "deltaTimeInMs", "renderRequest"}, s = {"L$0", "L$0", "F$0", "L$1", "L$2", "L$0", "F$0", "L$1", "L$0", "F$0", "L$1"})
    /* renamed from: com.bytedance.live.artist.core.CoreEngine$start$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public float F$0;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public CoroutineScope p$;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = CoreEngine$start$1.this.new AnonymousClass2(continuation);
            anonymousClass2.p$ = (CoroutineScope) obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0042 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0076 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x008f  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00c6  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00ca A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00cb  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00fd A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00fb -> B:9:0x001d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instructions count: 274
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.live.artist.core.CoreEngine$start$1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
