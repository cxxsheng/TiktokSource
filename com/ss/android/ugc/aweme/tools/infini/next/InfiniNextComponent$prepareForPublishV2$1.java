package com.ss.android.ugc.aweme.tools.infini.next;

import X.C0SE0;
import X.C1G59;
import X.C2274291DtI;
import X.C2276561Dwx;
import X.C757440Tgh;
import X.C760830TmA;
import X.C760850TmC;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import Y.AConsumerS105S0100000_18;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import com.ss.android.ugc.gamora.editor.next.task.NextStepSchedules;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS32S0200100_18;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent$prepareForPublishV2$1", f = "InfiniNextComponent.kt", i = {}, l = {1012, 1024, 1028, 1049, 1052, 1061}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class InfiniNextComponent$prepareForPublishV2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<CreationData, Unit> $callback;
    public final /* synthetic */ int $compileStickerCount;
    public final /* synthetic */ InterfaceC756950Tfu $infiniProject;
    public final /* synthetic */ boolean $isPrePublish;
    public final /* synthetic */ boolean $productCover;
    public int label;
    public final /* synthetic */ InfiniNextComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniNextComponent$prepareForPublishV2$1(boolean z, InfiniNextComponent infiniNextComponent, int i, InterfaceC756950Tfu interfaceC756950Tfu, boolean z2, Function1<? super CreationData, Unit> function1, Continuation<? super InfiniNextComponent$prepareForPublishV2$1> continuation) {
        super(2, continuation);
        this.$isPrePublish = z;
        this.this$0 = infiniNextComponent;
        this.$compileStickerCount = i;
        this.$infiniProject = interfaceC756950Tfu;
        this.$productCover = z2;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniNextComponent$prepareForPublishV2$1(this.$isPrePublish, this.this$0, this.$compileStickerCount, this.$infiniProject, this.$productCover, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent$prepareForPublishV2$1$1", f = "InfiniNextComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent$prepareForPublishV2$1$1, reason: invalid class name */
    /* loaded from: classes9.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC756950Tfu $infiniProject;
        public int label;
        public final /* synthetic */ InfiniNextComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InfiniNextComponent infiniNextComponent, InterfaceC756950Tfu interfaceC756950Tfu, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = infiniNextComponent;
            this.$infiniProject = interfaceC756950Tfu;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$infiniProject, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                new C757440Tgh(C2274291DtI.LJ(this.this$0), this.$infiniProject, this.this$0.getCreationData(), NextStepSchedules.LIZ()).LIZ();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent$prepareForPublishV2$1$2", f = "InfiniNextComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent$prepareForPublishV2$1$2, reason: invalid class name */
    /* loaded from: classes9.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ InfiniNextComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(InfiniNextComponent infiniNextComponent, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = infiniNextComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                InfiniNextComponent infiniNextComponent = this.this$0;
                new C0SE0(infiniNextComponent.a, TuplesKt.to(Boxing.boxInt(infiniNextComponent.z0().k20().width()), Boxing.boxInt(this.this$0.z0().k20().height())), false, 12).LIZJ((InterfaceC756950Tfu) this.this$0.a.LJII(null, InterfaceC756950Tfu.class));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent$prepareForPublishV2$1$3", f = "InfiniNextComponent.kt", i = {}, l = {1062}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent$prepareForPublishV2$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC756950Tfu $infiniProject;
        public int label;
        public final /* synthetic */ InfiniNextComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(InfiniNextComponent infiniNextComponent, InterfaceC756950Tfu interfaceC756950Tfu, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = infiniNextComponent;
            this.$infiniProject = interfaceC756950Tfu;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$infiniProject, continuation);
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
                C760830TmA c760830TmA = new C760830TmA(C2274291DtI.LJFF(this.this$0), this.$infiniProject);
                this.label = 1;
                SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "InfiniProductSingleCoverTask: start ");
                InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.firstOrNull((List) c760830TmA.LIZIZ.LJJIJLIJ());
                if (interfaceC741680SwN == null) {
                    c760830TmA.LIZIZ(3, jCurrentTimeMillis, c760830TmA.LIZ());
                    Unit unit = Unit.INSTANCE;
                    Result.m1866constructorimpl(unit);
                    safeContinuation.resumeWith(unit);
                } else {
                    C760850TmC.LIZIZ.LIZ(1001, c760830TmA.LIZ, interfaceC741680SwN, PreviewFrameConfig.TaskFrom.INFINI_PRODUCT_SINGLE_COVER_TASK, C2276561Dwx.LIZIZ(c760830TmA.LIZJ)).timeout(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS32S0200100_18(c760830TmA, (C760830TmA) jCurrentTimeMillis, (long) safeContinuation, (Continuation<? super Unit>) 6), 69), new AConsumerS105S0100000_18((Function1) new ALambdaS32S0200100_18(c760830TmA, (C760830TmA) jCurrentTimeMillis, (long) safeContinuation, (Continuation<? super Unit>) 7), 69));
                }
                Object orThrow = safeContinuation.getOrThrow();
                if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (orThrow != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    orThrow = Unit.INSTANCE;
                }
                if (orThrow == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0161 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01cf  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent$prepareForPublishV2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
