package com.ss.android.ugc.aweme.poi.utils;

import X.C520870KOc;
import com.bytedance.common.utility.io.IOUtils;
import com.ss.android.ugc.aweme.poi.bridge.helper.MaterialState;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils$mobVideoUpload$1", f = "CommentUploadUtils.kt", i = {0}, l = {717}, m = "invokeSuspend", n = {"fileSize"}, s = {"J$0"})
/* loaded from: classes5.dex */
public final class CommentUploadUtils$mobVideoUpload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $errorCode;
    public final /* synthetic */ String $filePath;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ int $success;
    public final /* synthetic */ LifeVideoResponse $videoDetail;
    public final /* synthetic */ String $videoId;
    public long J$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentUploadUtils$mobVideoUpload$1(String str, int i, long j, LifeVideoResponse lifeVideoResponse, int i2, String str2, Continuation<? super CommentUploadUtils$mobVideoUpload$1> continuation) {
        super(2, continuation);
        this.$filePath = str;
        this.$success = i;
        this.$startTime = j;
        this.$videoDetail = lifeVideoResponse;
        this.$errorCode = i2;
        this.$videoId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommentUploadUtils$mobVideoUpload$1(this.$filePath, this.$success, this.$startTime, this.$videoDetail, this.$errorCode, this.$videoId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long fileSize;
        String videoType;
        int duration;
        int statusCode;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                fileSize = this.J$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            fileSize = IOUtils.getFileSize(this.$filePath);
            String str = this.$filePath;
            this.J$0 = fileSize;
            this.label = 1;
            obj = CommentCompileUtils.LIZLLL(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        IAVProcessService.VideoInfo videoInfo = (IAVProcessService.VideoInfo) obj;
        if (videoInfo == null || (videoType = videoInfo.getFormatName()) == null) {
            videoType = this.$filePath;
        }
        if (videoInfo != null) {
            duration = videoInfo.getDuration();
        } else {
            duration = 0;
        }
        C520870KOc c520870KOc = C520870KOc.LIZ;
        int i2 = this.$success;
        long j = this.$startTime;
        LifeVideoResponse lifeVideoResponse = this.$videoDetail;
        if (lifeVideoResponse != null) {
            statusCode = lifeVideoResponse.getStatusCode();
        } else {
            statusCode = this.$errorCode;
        }
        String vid = this.$videoId;
        Intrinsics.checkNotNullParameter(videoType, "videoType");
        Intrinsics.checkNotNullParameter(vid, "vid");
        C520870KOc.LJI(c520870KOc, MaterialState.UPLOAD, i2, j, statusCode, fileSize, videoType, duration, vid, null, 256);
        C520870KOc.LIZIZ.remove(vid);
        return Unit.INSTANCE;
    }
}
