package com.ss.android.ugc.aweme.shortvideo.ui.creationflow;

import X.C761920Tnv;
import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.creationflow.InfiniComposerRecordVideoBuilder$openVideoEditActivityForResult$1", f = "InfiniComposerRecordVideoBuilder.kt", i = {0, 0}, l = {294}, m = "invokeSuspend", n = {"creationId", "infiniComposer"}, s = {"L$0", "L$1"})
/* loaded from: classes9.dex */
public final class InfiniComposerRecordVideoBuilder$openVideoEditActivityForResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $ctx;
    public final /* synthetic */ Intent $intent;
    public final /* synthetic */ ShortVideoContext $shortVideoContext;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ InfiniComposerRecordVideoBuilder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniComposerRecordVideoBuilder$openVideoEditActivityForResult$1(ShortVideoContext shortVideoContext, InfiniComposerRecordVideoBuilder infiniComposerRecordVideoBuilder, Activity activity, Intent intent, Continuation<? super InfiniComposerRecordVideoBuilder$openVideoEditActivityForResult$1> continuation) {
        super(2, continuation);
        this.$shortVideoContext = shortVideoContext;
        this.this$0 = infiniComposerRecordVideoBuilder;
        this.$ctx = activity;
        this.$intent = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniComposerRecordVideoBuilder$openVideoEditActivityForResult$1(this.$shortVideoContext, this.this$0, this.$ctx, this.$intent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.creationflow.InfiniComposerRecordVideoBuilder$openVideoEditActivityForResult$1$1", f = "InfiniComposerRecordVideoBuilder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.creationflow.InfiniComposerRecordVideoBuilder$openVideoEditActivityForResult$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C761920Tnv, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InfiniComposer $infiniComposer;
        public final /* synthetic */ Intent $intent;
        public final /* synthetic */ ShortVideoContext $shortVideoContext;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ InfiniComposerRecordVideoBuilder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InfiniComposerRecordVideoBuilder infiniComposerRecordVideoBuilder, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext, Intent intent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = infiniComposerRecordVideoBuilder;
            this.$infiniComposer = infiniComposer;
            this.$shortVideoContext = shortVideoContext;
            this.$intent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$infiniComposer, this.$shortVideoContext, this.$intent, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C761920Tnv c761920Tnv, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(c761920Tnv, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C761920Tnv c761920Tnv = (C761920Tnv) this.L$0;
                InfiniComposerRecordVideoBuilder infiniComposerRecordVideoBuilder = this.this$0;
                InfiniComposer infiniComposer = this.$infiniComposer;
                ShortVideoContext shortVideoContext = this.$shortVideoContext;
                Intent intent = this.$intent;
                infiniComposerRecordVideoBuilder.getClass();
                CreationData creationDataLIZIZ = InfiniComposerRecordVideoBuilder.LIZIZ(intent, infiniComposer, shortVideoContext);
                creationDataLIZIZ.setFromDraft(false);
                CreationData creationDataLIZ = CreationDataDraftExtKt.LIZ(creationDataLIZIZ);
                c761920Tnv.LIZ(InfiniComposer.class, this.$infiniComposer);
                c761920Tnv.LIZ(CreationData.class, creationDataLIZ);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01cc  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.creationflow.InfiniComposerRecordVideoBuilder$openVideoEditActivityForResult$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
