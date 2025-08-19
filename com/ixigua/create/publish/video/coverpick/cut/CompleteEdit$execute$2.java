package com.ixigua.create.publish.video.coverpick.cut;

import X.C1777350wF8;
import X.C1777370wFA;
import X.C1777550wFS;
import X.C1777560wFT;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.vesdk.VEImage;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.cut.CompleteEdit$execute$2", f = "CompleteEdit.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CompleteEdit$execute$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
    public final /* synthetic */ float $bx;
    public final /* synthetic */ float $by;
    public final /* synthetic */ Ref.IntRef $code;
    public final /* synthetic */ C1777350wF8 $project;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C1777370wFA this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompleteEdit$execute$2(C1777370wFA c1777370wFA, C1777350wF8 c1777350wF8, float f, float f2, Ref.IntRef intRef, Continuation<? super CompleteEdit$execute$2> continuation) {
        super(2, continuation);
        this.this$0 = c1777370wFA;
        this.$project = c1777350wF8;
        this.$bx = f;
        this.$by = f2;
        this.$code = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CompleteEdit$execute$2 completeEdit$execute$2 = new CompleteEdit$execute$2(this.this$0, this.$project, this.$bx, this.$by, this.$code, continuation);
        completeEdit$execute$2.L$0 = obj;
        return completeEdit$execute$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Job> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.L$0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(this.this$0, this.$project, this.$bx, this.$by, this.$code, null), 2, null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.cut.CompleteEdit$execute$2$1", f = "CompleteEdit.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {"vECoverEditManager"}, s = {"L$0"})
    /* renamed from: com.ixigua.create.publish.video.coverpick.cut.CompleteEdit$execute$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ float $bx;
        public final /* synthetic */ float $by;
        public final /* synthetic */ Ref.IntRef $code;
        public final /* synthetic */ C1777350wF8 $project;
        public Object L$0;
        public int label;
        public final /* synthetic */ C1777370wFA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C1777370wFA c1777370wFA, C1777350wF8 c1777350wF8, float f, float f2, Ref.IntRef intRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c1777370wFA;
            this.$project = c1777350wF8;
            this.$bx = f;
            this.$by = f2;
            this.$code = intRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$project, this.$bx, this.$by, this.$code, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C1777550wFS c1777550wFS;
            C1777560wFT c1777560wFT;
            VEImage vEImage;
            C1777560wFT c1777560wFT2;
            VEImage vEImage2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    c1777550wFS = (C1777550wFS) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        c1777560wFT2 = c1777550wFS.LIZ;
                        if (c1777560wFT2 != null && (vEImage2 = c1777560wFT2.LIZIZ) != null) {
                            vEImage2.LIZLLL();
                        }
                        c1777550wFS.LIZ = null;
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        c1777560wFT = c1777550wFS.LIZ;
                        if (c1777560wFT != null) {
                            vEImage.LIZLLL();
                        }
                        c1777550wFS.LIZ = null;
                        throw th;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            c1777550wFS = new C1777550wFS(false);
            try {
                C1777370wFA c1777370wFA = this.this$0;
                long j = c1777370wFA.LIZIZ;
                C01661 c01661 = new C01661(this.$project, this.$bx, this.$by, c1777370wFA, this.$code, null);
                this.L$0 = c1777550wFS;
                this.label = 1;
                if (TimeoutKt.withTimeout(j, c01661, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c1777560wFT2 = c1777550wFS.LIZ;
                if (c1777560wFT2 != null) {
                    vEImage2.LIZLLL();
                }
                c1777550wFS.LIZ = null;
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                c1777560wFT = c1777550wFS.LIZ;
                if (c1777560wFT != null && (vEImage = c1777560wFT.LIZIZ) != null) {
                    vEImage.LIZLLL();
                }
                c1777550wFS.LIZ = null;
                throw th;
            }
        }

        @DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.cut.CompleteEdit$execute$2$1$1", f = "CompleteEdit.kt", i = {0, 0, 0, 0, 1}, l = {MotionEventCompat.AXIS_GENERIC_13, MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {"cropImageParam", "vECoverEditManager", "newTranX", "newTranY", "vECoverEditManager"}, s = {"L$0", "L$1", "F$0", "F$1", "L$0"})
        /* renamed from: com.ixigua.create.publish.video.coverpick.cut.CompleteEdit$execute$2$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes30.dex */
        public static final class C01661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ float $bx;
            public final /* synthetic */ float $by;
            public final /* synthetic */ Ref.IntRef $code;
            public final /* synthetic */ C1777350wF8 $project;
            public float F$0;
            public float F$1;
            public Object L$0;
            public Object L$1;
            public int label;
            public final /* synthetic */ C1777370wFA this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01661(C1777350wF8 c1777350wF8, float f, float f2, C1777370wFA c1777370wFA, Ref.IntRef intRef, Continuation<? super C01661> continuation) {
                super(2, continuation);
                this.$project = c1777350wF8;
                this.$bx = f;
                this.$by = f2;
                this.this$0 = c1777370wFA;
                this.$code = intRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01661(this.$project, this.$bx, this.$by, this.this$0, this.$code, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x00c7  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
            /* JADX WARN: Type inference failed for: r12v2, types: [X.0Jjh] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r21) {
                /*
                    Method dump skipped, instructions count: 398
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ixigua.create.publish.video.coverpick.cut.CompleteEdit$execute$2.AnonymousClass1.C01661.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }
    }
}
