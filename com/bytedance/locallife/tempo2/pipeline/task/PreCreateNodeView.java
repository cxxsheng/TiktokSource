package com.bytedance.locallife.tempo2.pipeline.task;

import X.AbstractC1870310yf4;
import X.C1869880yeN;
import X.C1869890yeO;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes32.dex */
public final class PreCreateNodeView {
    public final TempoEngine engine;

    public final TempoEngine getEngine() {
        return this.engine;
    }

    public PreCreateNodeView(TempoEngine tempoEngine) {
        this.engine = tempoEngine;
    }

    @DebugMetadata(c = "com.bytedance.locallife.tempo2.pipeline.task.PreCreateNodeView$preCreate$1", f = "StretchTreeTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.locallife.tempo2.pipeline.task.PreCreateNodeView$preCreate$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $tagName;
        public final /* synthetic */ TempoEngine $tempoEngine;
        public int label;
        public final /* synthetic */ PreCreateNodeView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TempoEngine tempoEngine, String str, PreCreateNodeView preCreateNodeView, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$tempoEngine = tempoEngine;
            this.$tagName = str;
            this.this$0 = preCreateNodeView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$tempoEngine, this.$tagName, this.this$0, continuation);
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
                AbstractC1870310yf4 abstractC1870310yf4LIZLLL = this.$tempoEngine.LIZLLL(this.$tagName);
                if (abstractC1870310yf4LIZLLL != null) {
                    this.$tempoEngine.LJFF(abstractC1870310yf4LIZLLL, this.this$0.getEngine().LJ.LJFF);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.bytedance.locallife.tempo2.pipeline.task.PreCreateNodeView$preCreate$2", f = "StretchTreeTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.locallife.tempo2.pipeline.task.PreCreateNodeView$preCreate$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $tagName;
        public final /* synthetic */ TempoEngine $tempoEngine;
        public int label;
        public final /* synthetic */ PreCreateNodeView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TempoEngine tempoEngine, String str, PreCreateNodeView preCreateNodeView, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$tempoEngine = tempoEngine;
            this.$tagName = str;
            this.this$0 = preCreateNodeView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$tempoEngine, this.$tagName, this.this$0, continuation);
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
                AbstractC1870310yf4 abstractC1870310yf4LIZLLL = this.$tempoEngine.LIZLLL(this.$tagName);
                if (abstractC1870310yf4LIZLLL != null) {
                    this.$tempoEngine.LJFF(abstractC1870310yf4LIZLLL, this.this$0.getEngine().LJ.LJFF);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void preCreate(String str, PreCreateScene scene) {
        TempoEngine tempoEngine;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (str == null || (tempoEngine = this.engine) == null) {
            return;
        }
        C1869890yeO c1869890yeO = tempoEngine.LJ;
        if (!c1869890yeO.LIZ && !c1869890yeO.LIZLLL) {
            int i = C1869880yeN.LIZ[scene.ordinal()];
            if (i != 1) {
                if (i != 2 || !tempoEngine.LJ.LIZIZ) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(tempoEngine.LJIILL, null, null, new AnonymousClass2(tempoEngine, str, this, null), 3, null);
                return;
            }
            if (!tempoEngine.LJ.LIZJ) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(tempoEngine.LJIILL, null, null, new AnonymousClass1(tempoEngine, str, this, null), 3, null);
        }
    }
}
