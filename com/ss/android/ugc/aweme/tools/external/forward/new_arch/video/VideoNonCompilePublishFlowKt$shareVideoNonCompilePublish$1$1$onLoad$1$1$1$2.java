package com.ss.android.ugc.aweme.tools.external.forward.new_arch.video;

import X.C0L8Y;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.services.share_story.abs.ShareStoryNewArchV2SupportedVideoTypes;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Background;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Canvas;
import com.ss.ugc.aweme.creative.NonCompileShareInfo;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.external.forward.new_arch.video.VideoNonCompilePublishFlowKt$shareVideoNonCompilePublish$1$1$onLoad$1$1$1$2", f = "VideoNonCompilePublishFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class VideoNonCompilePublishFlowKt$shareVideoNonCompilePublish$1$1$onLoad$1$1$1$2 extends SuspendLambda implements Function2<Intent, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ VideoShareToDailyListener $callback;
    public final /* synthetic */ String $coverPath;
    public final /* synthetic */ VideoComposer $it;
    public final /* synthetic */ ShareVideoToStoryModel $realShareVideoModel;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoNonCompilePublishFlowKt$shareVideoNonCompilePublish$1$1$onLoad$1$1$1$2(ShareVideoToStoryModel shareVideoToStoryModel, Aweme aweme, String str, VideoComposer videoComposer, VideoShareToDailyListener videoShareToDailyListener, Continuation<? super VideoNonCompilePublishFlowKt$shareVideoNonCompilePublish$1$1$onLoad$1$1$1$2> continuation) {
        super(2, continuation);
        this.$realShareVideoModel = shareVideoToStoryModel;
        this.$aweme = aweme;
        this.$coverPath = str;
        this.$it = videoComposer;
        this.$callback = videoShareToDailyListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoNonCompilePublishFlowKt$shareVideoNonCompilePublish$1$1$onLoad$1$1$1$2 videoNonCompilePublishFlowKt$shareVideoNonCompilePublish$1$1$onLoad$1$1$1$2 = new VideoNonCompilePublishFlowKt$shareVideoNonCompilePublish$1$1$onLoad$1$1$1$2(this.$realShareVideoModel, this.$aweme, this.$coverPath, this.$it, this.$callback, continuation);
        videoNonCompilePublishFlowKt$shareVideoNonCompilePublish$1$1$onLoad$1$1$1$2.L$0 = obj;
        return videoNonCompilePublishFlowKt$shareVideoNonCompilePublish$1$1$onLoad$1$1$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Intent intent, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(intent, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String enterMethod;
        String originUri;
        int iIntValue;
        Background background;
        Integer complementaryColor;
        Background background2;
        Integer baseColor;
        Video video;
        VideoUrlModel playAddr;
        Video video2;
        VideoUrlModel playAddr2;
        String enterMethod2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Intent intent = (Intent) this.L$0;
            ShareVideoToStoryModel shareVideoToStoryModel = this.$realShareVideoModel;
            String originUri2 = null;
            if (shareVideoToStoryModel != null) {
                enterMethod = shareVideoToStoryModel.getEnterMethod();
            } else {
                enterMethod = null;
            }
            if (!TextUtils.isEmpty(enterMethod)) {
                ShareVideoToStoryModel shareVideoToStoryModel2 = this.$realShareVideoModel;
                if (shareVideoToStoryModel2 != null) {
                    enterMethod2 = shareVideoToStoryModel2.getEnterMethod();
                } else {
                    enterMethod2 = null;
                }
                intent.putExtra("enter_method", enterMethod2);
            }
            Aweme aweme = this.$aweme;
            if (aweme != null && (video2 = aweme.getVideo()) != null && (playAddr2 = video2.getPlayAddr()) != null) {
                originUri = playAddr2.getOriginUri();
            } else {
                originUri = null;
            }
            if (!TextUtils.isEmpty(originUri)) {
                Aweme aweme2 = this.$aweme;
                if (aweme2 != null && (video = aweme2.getVideo()) != null && (playAddr = video.getPlayAddr()) != null) {
                    originUri2 = playAddr.getOriginUri();
                }
                intent.putExtra("key_origin_video_resource_id", originUri2);
                intent.putExtra("key_remote_video_scene", "3");
            }
            intent.putExtra("extra_import_video_voice_volume", 1.0f);
            intent.putExtra("key_publish_model_publish_cover", this.$coverPath);
            intent.putExtra("key_non_compile_share_info", (Parcelable) new NonCompileShareInfo(null, null, null, null));
            Music music = this.$aweme.getMusic();
            if (music != null) {
                intent.putExtra("key_share_music_id", String.valueOf(music.getId()));
            }
            intent.putExtra("key_is_quick_share_to_story_publish", true);
            intent.putExtra("key_is_quick_share_video", ShareStoryNewArchV2SupportedVideoTypes.INSTANCE.isSupported(this.$aweme));
            String aid = this.$aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            intent.putExtra("key_quick_share_origin_aweme_id", aid);
            Canvas canvas = this.$it.getCanvas();
            int iIntValue2 = 0;
            if (canvas != null && (background2 = canvas.getBackground()) != null && (baseColor = background2.getBaseColor()) != null) {
                iIntValue = baseColor.intValue();
            } else {
                iIntValue = 0;
            }
            intent.putExtra("key_repost_bg_start_color", C0L8Y.LJ(iIntValue));
            Canvas canvas2 = this.$it.getCanvas();
            if (canvas2 != null && (background = canvas2.getBackground()) != null && (complementaryColor = background.getComplementaryColor()) != null) {
                iIntValue2 = complementaryColor.intValue();
            }
            intent.putExtra("key_repost_bg_end_color", C0L8Y.LJ(iIntValue2));
            this.$callback.onAllReady();
            return Boxing.boxBoolean(true);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
