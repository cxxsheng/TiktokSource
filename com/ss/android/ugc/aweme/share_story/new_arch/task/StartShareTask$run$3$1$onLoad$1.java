package com.ss.android.ugc.aweme.share_story.new_arch.task;

import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.share_story.abs.ShareStoryNewArchV2SupportedVideoTypes;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataOutput;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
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
import kotlin.jvm.internal.Ref;

@DebugMetadata(c = "com.ss.android.ugc.aweme.share_story.new_arch.task.StartShareTask$run$3$1$onLoad$1", f = "StartShareTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class StartShareTask$run$3$1$onLoad$1 extends SuspendLambda implements Function2<Intent, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ Ref.IntRef $endColor;
    public final /* synthetic */ ShareDataOutput $shareDataOutput;
    public final /* synthetic */ Ref.IntRef $startColor;
    public final /* synthetic */ ShareVideoToStoryModel $videoModel;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartShareTask$run$3$1$onLoad$1(ShareVideoToStoryModel shareVideoToStoryModel, Aweme aweme, ShareDataOutput shareDataOutput, Ref.IntRef intRef, Ref.IntRef intRef2, Continuation<? super StartShareTask$run$3$1$onLoad$1> continuation) {
        super(2, continuation);
        this.$videoModel = shareVideoToStoryModel;
        this.$aweme = aweme;
        this.$shareDataOutput = shareDataOutput;
        this.$startColor = intRef;
        this.$endColor = intRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StartShareTask$run$3$1$onLoad$1 startShareTask$run$3$1$onLoad$1 = new StartShareTask$run$3$1$onLoad$1(this.$videoModel, this.$aweme, this.$shareDataOutput, this.$startColor, this.$endColor, continuation);
        startShareTask$run$3$1$onLoad$1.L$0 = obj;
        return startShareTask$run$3$1$onLoad$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Intent intent, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(intent, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String originUri;
        VideoUrlModel playAddr;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Intent intent = (Intent) this.L$0;
            if (!TextUtils.isEmpty(this.$videoModel.getEnterMethod())) {
                intent.putExtra("enter_method", this.$videoModel.getEnterMethod());
            }
            Video video = this.$aweme.getVideo();
            if (video != null && (playAddr = video.getPlayAddr()) != null) {
                originUri = playAddr.getOriginUri();
            } else {
                originUri = null;
            }
            if (!TextUtils.isEmpty(originUri)) {
                intent.putExtra("key_origin_video_resource_id", originUri);
                intent.putExtra("key_remote_video_scene", "3");
            }
            intent.putExtra("extra_import_video_voice_volume", 1.0f);
            intent.putExtra("key_publish_model_publish_cover", this.$shareDataOutput.getCoverPath());
            intent.putExtra("key_non_compile_share_info", (Parcelable) new NonCompileShareInfo(this.$shareDataOutput.getCoverTos(), this.$shareDataOutput.getCoverWidth(), this.$shareDataOutput.getCoverHeight(), this.$shareDataOutput.getValidReusedVid()));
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
            intent.putExtra("key_repost_bg_start_color", ToolsExternalBusinessServiceImpl.LJJJJZI().LJJIIZI(this.$startColor.element));
            intent.putExtra("key_repost_bg_end_color", ToolsExternalBusinessServiceImpl.LJJJJZI().LJJIIZI(this.$endColor.element));
            return Boxing.boxBoolean(true);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
