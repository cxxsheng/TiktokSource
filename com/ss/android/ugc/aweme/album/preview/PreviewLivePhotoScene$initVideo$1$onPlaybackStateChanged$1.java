package com.ss.android.ugc.aweme.album.preview;

import X.C1868270ybm;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumUtilsKt;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.ttvideoengine.TTVideoEngine;
import java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$initVideo$1$onPlaybackStateChanged$1", f = "PreviewLivePhotoScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class PreviewLivePhotoScene$initVideo$1$onPlaybackStateChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ TTVideoEngine $engine;
    public final /* synthetic */ int $playbackState;
    public int label;
    public final /* synthetic */ PreviewLivePhotoScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewLivePhotoScene$initVideo$1$onPlaybackStateChanged$1(PreviewLivePhotoScene previewLivePhotoScene, int i, TTVideoEngine tTVideoEngine, Continuation<? super PreviewLivePhotoScene$initVideo$1$onPlaybackStateChanged$1> continuation) {
        super(2, continuation);
        this.this$0 = previewLivePhotoScene;
        this.$playbackState = i;
        this.$engine = tTVideoEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreviewLivePhotoScene$initVideo$1$onPlaybackStateChanged$1(this.this$0, this.$playbackState, this.$engine, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String subTag;
        String fileLocalUriPath;
        LivePhotoExportModel livePhotoExportModel;
        MediaModel videoModel;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!AvAlbumUtilsKt.LIZJ(this.this$0.LLLIILIL())) {
                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onPlaybackStateChanged] video file not exist!! state:");
                sb.append(this.$playbackState);
                sb.append(" engine:");
                TTVideoEngine tTVideoEngine = this.$engine;
                String fileLocalUriPath2 = null;
                if (tTVideoEngine != null) {
                    subTag = tTVideoEngine.getSubTag();
                } else {
                    subTag = null;
                }
                sb.append(subTag);
                sb.append(" this:");
                MyMediaModel myMediaModel = this.this$0.b;
                if (myMediaModel != null) {
                    fileLocalUriPath = myMediaModel.getFileLocalUriPath();
                } else {
                    fileLocalUriPath = null;
                }
                sb.append(fileLocalUriPath);
                sb.append(" videoPath:");
                MyMediaModel myMediaModel2 = this.this$0.b;
                if (myMediaModel2 != null && (livePhotoExportModel = myMediaModel2.x) != null && (videoModel = livePhotoExportModel.getVideoModel()) != null) {
                    fileLocalUriPath2 = videoModel.getFileLocalUriPath();
                }
                sb.append(fileLocalUriPath2);
                c1868270ybm.LJFF("PreviewLivePhotoScene", StringBuilderCache.release(sb));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
