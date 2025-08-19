package com.bytedance.kmp.play_feedback.ui.component;

import X.AnonymousClass0974;
import X.C384570Evk;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.bytedance.kmp.play_feedback.model.UploadImageResponse;
import com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.play_feedback.ui.component.UploadScreenShotPanelKt$UploadScreenShotPanel$1$2$1$1$1", f = "UploadScreenShotPanel.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UploadScreenShotPanelKt$UploadScreenShotPanel$1$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AnonymousClass0974<Boolean> $isUploadingScreenShot;
    public final /* synthetic */ Function1<UploadImageResponse, Unit> $onScreenShotsUploaded;
    public final /* synthetic */ SnapshotStateList<String> $uris;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UploadScreenShotPanelKt$UploadScreenShotPanel$1$2$1$1$1(AnonymousClass0974<Boolean> anonymousClass0974, SnapshotStateList<String> snapshotStateList, Function1<? super UploadImageResponse, Unit> function1, Continuation<? super UploadScreenShotPanelKt$UploadScreenShotPanel$1$2$1$1$1> continuation) {
        super(2, continuation);
        this.$isUploadingScreenShot = anonymousClass0974;
        this.$uris = snapshotStateList;
        this.$onScreenShotsUploaded = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadScreenShotPanelKt$UploadScreenShotPanel$1$2$1$1$1(this.$isUploadingScreenShot, this.$uris, this.$onScreenShotsUploaded, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UploadImageResponse uploadImageResponse;
        String str;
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
            this.$isUploadingScreenShot.setValue(Boxing.boxBoolean(true));
            IPlayerFeedbackKmpService iPlayerFeedbackKmpService = C384570Evk.LIZ;
            if (iPlayerFeedbackKmpService != null) {
                this.label = 1;
                obj = iPlayerFeedbackKmpService.LJJIL(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                uploadImageResponse = null;
                this.$isUploadingScreenShot.setValue(Boxing.boxBoolean(false));
                if (uploadImageResponse != null && (str = uploadImageResponse.LIZJ) != null) {
                    this.$uris.add(str);
                    this.$onScreenShotsUploaded.invoke(uploadImageResponse);
                }
                return Unit.INSTANCE;
            }
        }
        uploadImageResponse = (UploadImageResponse) obj;
        this.$isUploadingScreenShot.setValue(Boxing.boxBoolean(false));
        if (uploadImageResponse != null) {
            this.$uris.add(str);
            this.$onScreenShotsUploaded.invoke(uploadImageResponse);
        }
        return Unit.INSTANCE;
    }
}
