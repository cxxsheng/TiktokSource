package com.bytedance.android.xr.ringtone.ui.select.page.viewmodel;

import X.C533380KpB;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.xr.ringtone.net.IXrRingToneApi;
import com.ss.android.ugc.aweme.music.model.MusicChartListResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneHotPageViewModel$fetch$2$response$1", f = "XrRingToneHotPageViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_TILT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class XrRingToneHotPageViewModel$fetch$2$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MusicChartListResponse>, Object> {
    public int label;
    public final /* synthetic */ XrRingToneHotPageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrRingToneHotPageViewModel$fetch$2$response$1(XrRingToneHotPageViewModel xrRingToneHotPageViewModel, Continuation<? super XrRingToneHotPageViewModel$fetch$2$response$1> continuation) {
        super(2, continuation);
        this.this$0 = xrRingToneHotPageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XrRingToneHotPageViewModel$fetch$2$response$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MusicChartListResponse> continuation) {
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
            IXrRingToneApi iXrRingToneApi = C533380KpB.LIZ;
            IXrRingToneApi iXrRingToneApi2 = C533380KpB.LIZ;
            String strValueOf = String.valueOf(this.this$0.e);
            String str = this.this$0.f7409m;
            this.label = 1;
            obj = iXrRingToneApi2.getRingToneHotList("7088298745502646280", strValueOf, 50, str, "aweme_im_voip", this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
