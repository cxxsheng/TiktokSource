package com.ss.android.ugc.gamora.editor.text;

import X.C0S6W;
import X.C760360TlP;
import android.app.Activity;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.port.internal.ShareMsgParam;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.gamora.editor.text.ab.TextModeIsOpenSnapshotAsyncWhenShare;
import com.ss.android.ugc.gamora.editor.text.util.TextMobKt;
import com.ss.android.ugc.gamora.editor.text.util.TextModeQuitType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.text.EditTextRootScene$initObserver$5$1$1", f = "EditTextRootScene.kt", i = {0}, l = {255}, m = "invokeSuspend", n = {"startTime"}, s = {"J$0"})
/* loaded from: classes10.dex */
public final class EditTextRootScene$initObserver$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ShareMsgParam $param;
    public long J$0;
    public int label;
    public final /* synthetic */ EditTextRootScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTextRootScene$initObserver$5$1$1(EditTextRootScene editTextRootScene, ShareMsgParam shareMsgParam, Continuation<? super EditTextRootScene$initObserver$5$1$1> continuation) {
        super(2, continuation);
        this.this$0 = editTextRootScene;
        this.$param = shareMsgParam;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditTextRootScene$initObserver$5$1$1(this.this$0, this.$param, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.J$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            jCurrentTimeMillis = System.currentTimeMillis();
            if (((Boolean) TextModeIsOpenSnapshotAsyncWhenShare.LIZ.getValue()).booleanValue()) {
                EditTextRootScene editTextRootScene = this.this$0;
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                if (editTextRootScene.LLJJIJIL(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.this$0.LLJJIJIIJIL();
            }
        }
        VideoPublishEditModel videoPublishEditModel = this.this$0.b;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        TextMobKt.LIZ(videoPublishEditModel, System.currentTimeMillis() - jCurrentTimeMillis, TextModeQuitType.Share);
        C0S6W c0s6wShareMsgService = AVServiceImpl.LIZIZ().shareMsgService();
        Activity activityRequireActivity = this.this$0.requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        ShareMsgParam shareMsgParam = this.$param;
        Intrinsics.checkNotNull(shareMsgParam);
        ((C760360TlP) c0s6wShareMsgService).LIZ(activityRequireActivity, shareMsgParam);
        return Unit.INSTANCE;
    }
}
