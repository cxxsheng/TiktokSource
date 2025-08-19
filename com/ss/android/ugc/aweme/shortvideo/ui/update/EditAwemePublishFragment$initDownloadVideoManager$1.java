package com.ss.android.ugc.aweme.shortvideo.ui.update;

import X.C0MDO;
import X.C715310Ruw;
import X.C749750TMk;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.vesdk.VEUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment$initDownloadVideoManager$1", f = "EditAwemePublishFragment.kt", i = {}, l = {1149}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditAwemePublishFragment$initDownloadVideoManager$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<String> $deAk;
    public final /* synthetic */ Ref.ObjectRef<String> $finalPath;
    public final /* synthetic */ String $fullPath;
    public final /* synthetic */ Ref.ObjectRef<String> $fullPathU;
    public int label;
    public final /* synthetic */ EditAwemePublishFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditAwemePublishFragment$initDownloadVideoManager$1(String str, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<String> objectRef3, EditAwemePublishFragment editAwemePublishFragment, Continuation<? super EditAwemePublishFragment$initDownloadVideoManager$1> continuation) {
        super(2, continuation);
        this.$fullPath = str;
        this.$fullPathU = objectRef;
        this.$deAk = objectRef2;
        this.$finalPath = objectRef3;
        this.this$0 = editAwemePublishFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditAwemePublishFragment$initDownloadVideoManager$1(this.$fullPath, this.$fullPathU, this.$deAk, this.$finalPath, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment$initDownloadVideoManager$1$1", f = "EditAwemePublishFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment$initDownloadVideoManager$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ EditAwemePublishFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EditAwemePublishFragment editAwemePublishFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = editAwemePublishFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
                C715310Ruw.LJ("initDownloadVideoManager#generateNLEModel", new ALambdaS848S0100000_17(this.this$0, 233));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T] */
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
            System.currentTimeMillis();
            if (VEUtils.decryptVideo(this.$fullPath, this.$fullPathU.element, this.$deAk.element) == 0) {
                this.$finalPath.element = this.$fullPathU.element;
            }
            VideoPublishEditModel videoPublishEditModel = this.this$0.d;
            if (videoPublishEditModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel = null;
            }
            C749750TMk.LJ(videoPublishEditModel, this.$finalPath.element);
            HandlerDispatcher handlerDispatcher = C0MDO.LIZ;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(handlerDispatcher, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
