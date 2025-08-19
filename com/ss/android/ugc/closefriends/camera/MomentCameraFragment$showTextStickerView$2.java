package com.ss.android.ugc.closefriends.camera;

import X.C730400SeB;
import android.content.Context;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel;
import com.ss.android.ugc.closefriends.camera.utils.CanvasBgResManager;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS116S1200000_35;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.closefriends.camera.MomentCameraFragment$showTextStickerView$2", f = "MomentCameraFragment.kt", i = {}, l = {550}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class MomentCameraFragment$showTextStickerView$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MomentShootInfo $info;
    public final /* synthetic */ C730400SeB $stickerData;
    public int label;
    public final /* synthetic */ MomentCameraFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentCameraFragment$showTextStickerView$2(MomentCameraFragment momentCameraFragment, MomentShootInfo momentShootInfo, C730400SeB c730400SeB, Continuation<? super MomentCameraFragment$showTextStickerView$2> continuation) {
        super(2, continuation);
        this.this$0 = momentCameraFragment;
        this.$info = momentShootInfo;
        this.$stickerData = c730400SeB;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MomentCameraFragment$showTextStickerView$2(this.this$0, this.$info, this.$stickerData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Context applicationContext;
        List<String> listYk1;
        int size;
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
            CanvasBgResManager canvasBgResManager = CanvasBgResManager.a;
            if (!CanvasBgResManager.LIZ()) {
                Context context = this.this$0.getContext();
                if (context != null && (applicationContext = context.getApplicationContext()) != null) {
                    this.label = 1;
                    if (canvasBgResManager.LIZIZ(applicationContext, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
        }
        if (this.this$0.isAdded() && this.this$0.getContext() != null) {
            MomentPublishViewModel momentPublishViewModelVV = this.this$0.vV();
            if (momentPublishViewModelVV != null && (listYk1 = momentPublishViewModelVV.Yk1()) != null && (size = listYk1.size()) != 0 && (str = (String) CollectionsKt___CollectionsKt.getOrNull(listYk1, momentPublishViewModelVV.f13779m % size)) != null) {
                MomentCameraFragment momentCameraFragment = this.this$0;
                momentCameraFragment.BV(this.$info, str, new ALambdaS116S1200000_35(momentCameraFragment, this.$stickerData, str, 1));
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
