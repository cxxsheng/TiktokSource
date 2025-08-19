package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.api;

import X.C975720bOB;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.api.VideoDoubleFeedApi;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedResponse;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.api.VideoDoubleFeedRepository$fetchAwemeListLoadMore$2", f = "VideoDoubleFeedRepository.kt", i = {}, l = {MotionEventCompat.AXIS_GAS}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class VideoDoubleFeedRepository$fetchAwemeListLoadMore$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VideoDoubleFeedResponse>, Object> {
    public final /* synthetic */ String $awemeId;
    public final /* synthetic */ int $count;
    public final /* synthetic */ int $cursor;
    public final /* synthetic */ String $labelName;
    public final /* synthetic */ String $penetrateData;
    public final /* synthetic */ int $sceneType;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoDoubleFeedRepository$fetchAwemeListLoadMore$2(String str, String str2, int i, int i2, int i3, String str3, Continuation<? super VideoDoubleFeedRepository$fetchAwemeListLoadMore$2> continuation) {
        super(2, continuation);
        this.$awemeId = str;
        this.$penetrateData = str2;
        this.$cursor = i;
        this.$count = i2;
        this.$sceneType = i3;
        this.$labelName = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoDoubleFeedRepository$fetchAwemeListLoadMore$2(this.$awemeId, this.$penetrateData, this.$cursor, this.$count, this.$sceneType, this.$labelName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VideoDoubleFeedResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                String str = this.$awemeId;
                String str2 = this.$penetrateData;
                int i2 = this.$cursor;
                int i3 = this.$count;
                int i4 = this.$sceneType;
                String str3 = this.$labelName;
                VideoDoubleFeedApi.Companion companion = VideoDoubleFeedApi.LIZ;
                String str4 = "";
                if (str == null) {
                    str = "";
                }
                if (str2 == null) {
                    str2 = "";
                }
                if (str3 != null) {
                    str4 = str3;
                }
                C975720bOB c975720bOB = new C975720bOB(str, str2, i2, i3, i4, str4);
                this.label = 1;
                obj = companion.LIZ(c975720bOB, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objCreateFailure = (VideoDoubleFeedResponse) obj;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.videoexpandcontent.videodoublefeeddetail.api.VideoDoubleFeedRepository$fetchAwemeListLoadMore$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return null;
        }
        return objCreateFailure;
    }
}
