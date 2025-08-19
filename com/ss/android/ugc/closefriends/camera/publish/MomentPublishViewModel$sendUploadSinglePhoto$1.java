package com.ss.android.ugc.closefriends.camera.publish;

import X.C1770950w4o;
import X.C1773190w8Q;
import android.app.Application;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel$sendUploadSinglePhoto$1", f = "MomentPublishViewModel.kt", i = {}, l = {622, 623}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class MomentPublishViewModel$sendUploadSinglePhoto$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $createType;
    public final /* synthetic */ C1770950w4o $fileHandler;
    public final /* synthetic */ boolean $isDirectSend;
    public final /* synthetic */ IMomentCameraImCallback $sendCallback;
    public int label;
    public final /* synthetic */ MomentPublishViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentPublishViewModel$sendUploadSinglePhoto$1(C1770950w4o c1770950w4o, MomentPublishViewModel momentPublishViewModel, IMomentCameraImCallback iMomentCameraImCallback, int i, boolean z, Continuation<? super MomentPublishViewModel$sendUploadSinglePhoto$1> continuation) {
        super(2, continuation);
        this.$fileHandler = c1770950w4o;
        this.this$0 = momentPublishViewModel;
        this.$sendCallback = iMomentCameraImCallback;
        this.$createType = i;
        this.$isDirectSend = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MomentPublishViewModel$sendUploadSinglePhoto$1(this.$fileHandler, this.this$0, this.$sendCallback, this.$createType, this.$isDirectSend, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object objFirstOrNull = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objFirstOrNull);
                    str = (String) objFirstOrNull;
                    if (str == null && FileUtils.LIZJ(str)) {
                        this.this$0.j.LIZ(false);
                        IMomentCameraImCallback iMomentCameraImCallback = this.$sendCallback;
                        if (iMomentCameraImCallback != null) {
                            iMomentCameraImCallback.send(str, this.this$0.d, false, this.$createType, this.$isDirectSend);
                        }
                        return Unit.INSTANCE;
                    }
                    C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                    Application applicationLIZ = CukaieManifest.LIZ();
                    c1773190w8Q.getClass();
                    C1773190w8Q.LIZ(R.string.__res_0x7f11114d, 0, applicationLIZ).LIZ();
                    this.this$0.j.LIZ(false);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFirstOrNull);
        } else {
            ResultKt.throwOnFailure(objFirstOrNull);
            this.label = 1;
            if (DelayKt.delay(100L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Flow<String> flowLIZIZ = this.$fileHandler.LIZIZ();
        this.label = 2;
        objFirstOrNull = FlowKt.firstOrNull(flowLIZIZ, this);
        if (objFirstOrNull == coroutine_suspended) {
            return coroutine_suspended;
        }
        str = (String) objFirstOrNull;
        if (str == null) {
        }
        C1773190w8Q c1773190w8Q2 = CukaieToast.LJ;
        Application applicationLIZ2 = CukaieManifest.LIZ();
        c1773190w8Q2.getClass();
        C1773190w8Q.LIZ(R.string.__res_0x7f11114d, 0, applicationLIZ2).LIZ();
        this.this$0.j.LIZ(false);
        return Unit.INSTANCE;
    }
}
