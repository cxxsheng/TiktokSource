package com.bytedance.android.xr.ringtone.ui.select.page.viewmodel;

import X.C533380KpB;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.xr.ringtone.net.IXrRingToneApi;
import com.ss.android.ugc.aweme.music.model.CollectedMusicList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneCollectPageViewModel$fetch$2$response$1", f = "XrRingToneCollectPageViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class XrRingToneCollectPageViewModel$fetch$2$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CollectedMusicList>, Object> {
    public int label;
    public final /* synthetic */ XrRingToneCollectPageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrRingToneCollectPageViewModel$fetch$2$response$1(XrRingToneCollectPageViewModel xrRingToneCollectPageViewModel, Continuation<? super XrRingToneCollectPageViewModel$fetch$2$response$1> continuation) {
        super(2, continuation);
        this.this$0 = xrRingToneCollectPageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XrRingToneCollectPageViewModel$fetch$2$response$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CollectedMusicList> continuation) {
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
            XrRingToneCollectPageViewModel xrRingToneCollectPageViewModel = this.this$0;
            int i2 = xrRingToneCollectPageViewModel.e;
            String str = xrRingToneCollectPageViewModel.f7408m;
            String str2 = xrRingToneCollectPageViewModel.n;
            this.label = 1;
            obj = iXrRingToneApi.getRingToneCollectList(i2, 20, str, str2, 1, "aweme_im_voip", this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
