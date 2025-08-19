package com.bytedance.kmp.play_feedback.ui;

import X.AnonymousClass0974;
import X.C372490EcG;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.bytedance.kmp.play_feedback.model.IssueGroup;
import com.bytedance.kmp.play_feedback.model.PlayerFeedbackDetailScreenParams;
import com.bytedance.kmp.play_feedback.model.UploadImageResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.play_feedback.ui.PlayerFeedbackDetailScreenKt$PlayerFeedbackDetailScreen$1$2$2$1$1", f = "PlayerFeedbackDetailScreen.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PlayerFeedbackDetailScreenKt$PlayerFeedbackDetailScreen$1$2$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AnonymousClass0974<String> $detailIssueName$delegate;
    public final /* synthetic */ PlayerFeedbackDetailScreenParams $enterParams;
    public final /* synthetic */ AnonymousClass0974<String> $errorVideoRange$delegate;
    public final /* synthetic */ SnapshotStateList<UploadImageResponse> $screenShotList;
    public final /* synthetic */ C372490EcG $vm;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerFeedbackDetailScreenKt$PlayerFeedbackDetailScreen$1$2$2$1$1(PlayerFeedbackDetailScreenParams playerFeedbackDetailScreenParams, C372490EcG c372490EcG, SnapshotStateList<UploadImageResponse> snapshotStateList, AnonymousClass0974<String> anonymousClass0974, AnonymousClass0974<String> anonymousClass09742, Continuation<? super PlayerFeedbackDetailScreenKt$PlayerFeedbackDetailScreen$1$2$2$1$1> continuation) {
        super(2, continuation);
        this.$enterParams = playerFeedbackDetailScreenParams;
        this.$vm = c372490EcG;
        this.$screenShotList = snapshotStateList;
        this.$detailIssueName$delegate = anonymousClass0974;
        this.$errorVideoRange$delegate = anonymousClass09742;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerFeedbackDetailScreenKt$PlayerFeedbackDetailScreen$1$2$2$1$1(this.$enterParams, this.$vm, this.$screenShotList, this.$detailIssueName$delegate, this.$errorVideoRange$delegate, continuation);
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
            IssueGroup issueGroup = this.$enterParams.LIZ;
            if (issueGroup != null) {
                C372490EcG c372490EcG = this.$vm;
                SnapshotStateList<UploadImageResponse> snapshotStateList = this.$screenShotList;
                AnonymousClass0974<String> anonymousClass0974 = this.$detailIssueName$delegate;
                AnonymousClass0974<String> anonymousClass09742 = this.$errorVideoRange$delegate;
                String str = issueGroup.LIZ;
                String value = anonymousClass0974.getValue();
                String str2 = issueGroup.LIZIZ;
                String value2 = anonymousClass09742.getValue();
                this.label = 1;
                if (c372490EcG.LIZ(str, value, str2, value2, snapshotStateList, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
