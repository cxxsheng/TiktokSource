package kotlin.jvm.internal;

import X.C0L97;
import X.C530350KkI;
import android.content.Intent;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.composer.common.CallbackDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallbackDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditorCanvasConfigCompat;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Canvas;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.ugc.aweme.EditorCanvasConfig;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.EditorInstance;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS0S1600200_12 extends Lambda implements Function1 {
    public final int $t;
    public long j7;
    public long j8;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1600200_12 aLambdaS0S1600200_12, Object obj) {
        EditCallbackDsl editCallback = (EditCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(editCallback, "$this$editCallback");
        editCallback.onIntentTransient(new ALambdaS0S1600200_12((Aweme) aLambdaS0S1600200_12.l1, (ShareVideoToStoryModel) aLambdaS0S1600200_12.l5, (ShareVideoToStoryModel) aLambdaS0S1600200_12.l6, (C530350KkI) null, aLambdaS0S1600200_12.j8, aLambdaS0S1600200_12.j7, (Creation) aLambdaS0S1600200_12.l3, aLambdaS0S1600200_12.s0, (VideoShareToDailyListener) aLambdaS0S1600200_12.l2, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1600200_12 aLambdaS0S1600200_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.editCallback(new ALambdaS0S1600200_12((Aweme) aLambdaS0S1600200_12.l1, (ShareVideoToStoryModel) aLambdaS0S1600200_12.l5, (ShareVideoToStoryModel) aLambdaS0S1600200_12.l6, (C530350KkI) null, aLambdaS0S1600200_12.j8, aLambdaS0S1600200_12.j7, (Creation) aLambdaS0S1600200_12.l3, aLambdaS0S1600200_12.s0, (VideoShareToDailyListener) aLambdaS0S1600200_12.l2, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1600200_12 aLambdaS0S1600200_12, Object obj) {
        String authorUid;
        String enterMethod;
        Boolean showMusicCapsule;
        String shareFromType;
        String enterFrom;
        String originUri;
        EditorCanvasConfigCompat editorCanvasConfigCompat;
        String apiDownloadUrl;
        List<EditorInstance> instances;
        EditorInstance editorInstance;
        String originUri2;
        Video video;
        VideoUrlModel playAddr;
        Video video2;
        VideoUrlModel playAddr2;
        LandingStrategy landingStrategy;
        Music music;
        com.ss.ugc.aweme.music.Music music2;
        String enterMethod2;
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Aweme aweme = (Aweme) aLambdaS0S1600200_12.l1;
        EditorCanvasConfig canvasConfig = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        intent.putExtra("is_own_video", Intrinsics.areEqual(authorUid, AccountProxyService.userService().getCurUserId()));
        ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) aLambdaS0S1600200_12.l5;
        if (shareVideoToStoryModel != null) {
            enterMethod = shareVideoToStoryModel.getEnterMethod();
        } else {
            enterMethod = null;
        }
        if (!TextUtils.isEmpty(enterMethod)) {
            ShareVideoToStoryModel shareVideoToStoryModel2 = (ShareVideoToStoryModel) aLambdaS0S1600200_12.l5;
            if (shareVideoToStoryModel2 != null) {
                enterMethod2 = shareVideoToStoryModel2.getEnterMethod();
            } else {
                enterMethod2 = null;
            }
            intent.putExtra("enter_method", enterMethod2);
        }
        ShareVideoToStoryModel shareVideoToStoryModel3 = (ShareVideoToStoryModel) aLambdaS0S1600200_12.l6;
        if (shareVideoToStoryModel3 != null && (music2 = shareVideoToStoryModel3.getMusic()) != null) {
            showMusicCapsule = music2.getShowMusicCapsule();
        } else {
            showMusicCapsule = null;
        }
        if (Intrinsics.areEqual(showMusicCapsule, Boolean.TRUE)) {
            intent.putExtra("key_show_music_choose_scene", showMusicCapsule.booleanValue());
        }
        Aweme aweme2 = (Aweme) aLambdaS0S1600200_12.l1;
        if (aweme2 != null && (music = aweme2.getMusic()) != null) {
            intent.putExtra("key_share_music_id", String.valueOf(music.getId()));
        }
        intent.putExtra("key_without_save_local", true);
        ShareVideoToStoryModel shareVideoToStoryModel4 = (ShareVideoToStoryModel) aLambdaS0S1600200_12.l5;
        if (shareVideoToStoryModel4 != null) {
            shareFromType = shareVideoToStoryModel4.getShareFromType();
        } else {
            shareFromType = null;
        }
        intent.putExtra("key_share_from_key", shareFromType);
        ShareVideoToStoryModel shareVideoToStoryModel5 = (ShareVideoToStoryModel) aLambdaS0S1600200_12.l6;
        if (shareVideoToStoryModel5 != null) {
            enterFrom = shareVideoToStoryModel5.getEnterFrom();
        } else {
            enterFrom = null;
        }
        intent.putExtra("enter_from", enterFrom);
        intent.putExtra("music_origin", "others_share");
        intent.putExtra("extra_start_forward", aLambdaS0S1600200_12.j8);
        intent.putExtra("extra_real_forward", aLambdaS0S1600200_12.j7);
        ShareVideoToStoryModel shareVideoToStoryModel6 = (ShareVideoToStoryModel) aLambdaS0S1600200_12.l6;
        if (shareVideoToStoryModel6 != null && (landingStrategy = shareVideoToStoryModel6.getLandingStrategy()) != null && landingStrategy.getNoLanding()) {
            intent.putExtra("extra_publish_no_landing", true);
            intent.putExtra("extra_publish_no_landing_stack", PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        }
        Aweme aweme3 = (Aweme) aLambdaS0S1600200_12.l1;
        if (aweme3 != null && (video2 = aweme3.getVideo()) != null && (playAddr2 = video2.getPlayAddr()) != null) {
            originUri = playAddr2.getOriginUri();
        } else {
            originUri = null;
        }
        if (!TextUtils.isEmpty(originUri)) {
            Aweme aweme4 = (Aweme) aLambdaS0S1600200_12.l1;
            if (aweme4 != null && (video = aweme4.getVideo()) != null && (playAddr = video.getPlayAddr()) != null) {
                originUri2 = playAddr.getOriginUri();
            } else {
                originUri2 = null;
            }
            intent.putExtra("key_origin_video_resource_id", originUri2);
            intent.putExtra("key_remote_video_scene", "2");
        }
        EditorComposer infiniEditor = ((Creation) aLambdaS0S1600200_12.l3).getInfiniEditor();
        if (infiniEditor != null && (instances = infiniEditor.getInstances()) != null && (editorInstance = (EditorInstance) CollectionsKt___CollectionsKt.firstOrNull((List) instances)) != null) {
            canvasConfig = editorInstance.getCanvasConfig();
        }
        if ((canvasConfig instanceof EditorCanvasConfigCompat) && (editorCanvasConfigCompat = (EditorCanvasConfigCompat) canvasConfig) != null && (apiDownloadUrl = editorCanvasConfigCompat.getApiDownloadUrl()) != null) {
            intent.putExtra("key_api_download_url", apiDownloadUrl);
        }
        C0L97.LIZIZ(1, "allReady", aLambdaS0S1600200_12.s0);
        ((VideoShareToDailyListener) aLambdaS0S1600200_12.l2).onAllReady();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S1600200_12 aLambdaS0S1600200_12, Object obj) {
        String authorUid;
        String enterMethod;
        Boolean showMusicCapsule;
        String shareFromType;
        String enterFrom;
        String originUri;
        String apiDownloadUrl;
        Video video;
        VideoUrlModel playAddr;
        Video video2;
        VideoUrlModel playAddr2;
        LandingStrategy landingStrategy;
        Music music;
        com.ss.ugc.aweme.music.Music music2;
        String enterMethod2;
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Aweme aweme = (Aweme) aLambdaS0S1600200_12.l1;
        String originUri2 = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        intent.putExtra("is_own_video", Intrinsics.areEqual(authorUid, AccountProxyService.userService().getCurUserId()));
        ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) aLambdaS0S1600200_12.l5;
        if (shareVideoToStoryModel != null) {
            enterMethod = shareVideoToStoryModel.getEnterMethod();
        } else {
            enterMethod = null;
        }
        if (!TextUtils.isEmpty(enterMethod)) {
            ShareVideoToStoryModel shareVideoToStoryModel2 = (ShareVideoToStoryModel) aLambdaS0S1600200_12.l5;
            if (shareVideoToStoryModel2 != null) {
                enterMethod2 = shareVideoToStoryModel2.getEnterMethod();
            } else {
                enterMethod2 = null;
            }
            intent.putExtra("enter_method", enterMethod2);
        }
        ShareVideoToStoryModel shareVideoToStoryModel3 = (ShareVideoToStoryModel) aLambdaS0S1600200_12.l6;
        if (shareVideoToStoryModel3 != null && (music2 = shareVideoToStoryModel3.getMusic()) != null) {
            showMusicCapsule = music2.getShowMusicCapsule();
        } else {
            showMusicCapsule = null;
        }
        if (Intrinsics.areEqual(showMusicCapsule, Boolean.TRUE)) {
            intent.putExtra("key_show_music_choose_scene", showMusicCapsule.booleanValue());
        }
        Aweme aweme2 = (Aweme) aLambdaS0S1600200_12.l1;
        if (aweme2 != null && (music = aweme2.getMusic()) != null) {
            intent.putExtra("key_share_music_id", String.valueOf(music.getId()));
        }
        intent.putExtra("key_without_save_local", true);
        ShareVideoToStoryModel shareVideoToStoryModel4 = (ShareVideoToStoryModel) aLambdaS0S1600200_12.l5;
        if (shareVideoToStoryModel4 != null) {
            shareFromType = shareVideoToStoryModel4.getShareFromType();
        } else {
            shareFromType = null;
        }
        intent.putExtra("key_share_from_key", shareFromType);
        ShareVideoToStoryModel shareVideoToStoryModel5 = (ShareVideoToStoryModel) aLambdaS0S1600200_12.l6;
        if (shareVideoToStoryModel5 != null) {
            enterFrom = shareVideoToStoryModel5.getEnterFrom();
        } else {
            enterFrom = null;
        }
        intent.putExtra("enter_from", enterFrom);
        intent.putExtra("music_origin", "others_share");
        intent.putExtra("extra_start_forward", aLambdaS0S1600200_12.j8);
        intent.putExtra("extra_real_forward", aLambdaS0S1600200_12.j7);
        ShareVideoToStoryModel shareVideoToStoryModel6 = (ShareVideoToStoryModel) aLambdaS0S1600200_12.l6;
        if (shareVideoToStoryModel6 != null && (landingStrategy = shareVideoToStoryModel6.getLandingStrategy()) != null && landingStrategy.getNoLanding()) {
            intent.putExtra("extra_publish_no_landing", true);
            intent.putExtra("extra_publish_no_landing_stack", PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        }
        Aweme aweme3 = (Aweme) aLambdaS0S1600200_12.l1;
        if (aweme3 != null && (video2 = aweme3.getVideo()) != null && (playAddr2 = video2.getPlayAddr()) != null) {
            originUri = playAddr2.getOriginUri();
        } else {
            originUri = null;
        }
        if (!TextUtils.isEmpty(originUri)) {
            Aweme aweme4 = (Aweme) aLambdaS0S1600200_12.l1;
            if (aweme4 != null && (video = aweme4.getVideo()) != null && (playAddr = video.getPlayAddr()) != null) {
                originUri2 = playAddr.getOriginUri();
            }
            intent.putExtra("key_origin_video_resource_id", originUri2);
            intent.putExtra("key_remote_video_scene", "2");
        }
        Canvas canvas = ((VideoComposer) aLambdaS0S1600200_12.l3).getCanvas();
        if (canvas != null && (apiDownloadUrl = canvas.getApiDownloadUrl()) != null) {
            intent.putExtra("key_api_download_url", apiDownloadUrl);
        }
        C0L97.LIZIZ(1, "allReady", aLambdaS0S1600200_12.s0);
        ((VideoShareToDailyListener) aLambdaS0S1600200_12.l2).onAllReady();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1600200_12(Aweme aweme, ShareVideoToStoryModel shareVideoToStoryModel, ShareVideoToStoryModel shareVideoToStoryModel2, C530350KkI c530350KkI, long j, long j2, Creation creation, String str, VideoShareToDailyListener videoShareToDailyListener, int i) {
        super(1);
        this.$t = i;
        this.l1 = aweme;
        this.l5 = shareVideoToStoryModel;
        this.l6 = shareVideoToStoryModel2;
        this.j8 = j;
        this.j7 = j2;
        this.l3 = creation;
        this.s0 = str;
        this.l2 = videoShareToDailyListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1600200_12(Aweme aweme, ShareVideoToStoryModel shareVideoToStoryModel, ShareVideoToStoryModel shareVideoToStoryModel2, C530350KkI c530350KkI, long j, long j2, VideoComposer videoComposer, String str, VideoShareToDailyListener videoShareToDailyListener, int i) {
        super(1);
        this.$t = i;
        this.l1 = aweme;
        this.l5 = shareVideoToStoryModel;
        this.l6 = shareVideoToStoryModel2;
        this.j8 = j;
        this.j7 = j2;
        this.l3 = videoComposer;
        this.s0 = str;
        this.l2 = videoShareToDailyListener;
    }
}
