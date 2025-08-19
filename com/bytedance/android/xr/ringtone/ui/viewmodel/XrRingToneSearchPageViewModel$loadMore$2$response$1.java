package com.bytedance.android.xr.ringtone.ui.viewmodel;

import X.C533380KpB;
import com.bytedance.android.xr.ringtone.net.IXrRingToneApi;
import com.ss.android.ugc.aweme.music.network.bean.AwemeSearchMusicList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneSearchPageViewModel$loadMore$2$response$1", f = "XrRingToneSearchPageViewModel.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class XrRingToneSearchPageViewModel$loadMore$2$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AwemeSearchMusicList>, Object> {
    public int label;
    public final /* synthetic */ XrRingToneSearchPageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrRingToneSearchPageViewModel$loadMore$2$response$1(XrRingToneSearchPageViewModel xrRingToneSearchPageViewModel, Continuation<? super XrRingToneSearchPageViewModel$loadMore$2$response$1> continuation) {
        super(2, continuation);
        this.this$0 = xrRingToneSearchPageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XrRingToneSearchPageViewModel$loadMore$2$response$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AwemeSearchMusicList> continuation) {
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
            XrRingToneSearchPageViewModel xrRingToneSearchPageViewModel = this.this$0;
            int i2 = xrRingToneSearchPageViewModel.c;
            String str = xrRingToneSearchPageViewModel.f;
            this.label = 1;
            obj = iXrRingToneApi.searchMusic(i2, 20, str, "aweme_music", this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
