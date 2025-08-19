package kotlin.jvm.internal;

import X.C0L97;
import X.C530350KkI;
import android.content.Intent;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.services.composer.common.CallbackDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallbackDsl;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosShareSingleImageComposerKt;
import com.ss.ugc.aweme.creation.Activity;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS1S1300200_12 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public long j5;
    public Object l1;
    public Object l2;
    public Object l3;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1300200_12 aLambdaS1S1300200_12, Object obj) {
        EditCallbackDsl editCallback = (EditCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(editCallback, "$this$editCallback");
        editCallback.onIntentTransient(new ALambdaS1S1300200_12((ShareImageToStoryModel) aLambdaS1S1300200_12.l3, aLambdaS1S1300200_12.s0, aLambdaS1S1300200_12.j5, aLambdaS1S1300200_12.j4, null, (VideoShareToDailyListener) aLambdaS1S1300200_12.l1, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S1300200_12 aLambdaS1S1300200_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.editCallback(new ALambdaS1S1300200_12((ShareImageToStoryModel) aLambdaS1S1300200_12.l3, aLambdaS1S1300200_12.s0, aLambdaS1S1300200_12.j5, aLambdaS1S1300200_12.j4, null, (VideoShareToDailyListener) aLambdaS1S1300200_12.l1, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1300200_12 aLambdaS1S1300200_12, Object obj) throws NumberFormatException {
        int i;
        boolean z;
        String shareFromType;
        LandingStrategy landingStrategy;
        String activityVideoType;
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra("is_own_video", Intrinsics.areEqual(((ShareImageToStoryModel) aLambdaS1S1300200_12.l3).getExtraInfo().get("authorUid"), AccountProxyService.userService().getCurUserId()));
        intent.putExtra("enter_from", aLambdaS1S1300200_12.s0);
        intent.putExtra("extra_start_forward", aLambdaS1S1300200_12.j5);
        intent.putExtra("extra_real_forward", aLambdaS1S1300200_12.j4);
        Activity activity = ((ShareImageToStoryModel) aLambdaS1S1300200_12.l3).getActivity();
        if (activity != null && (activityVideoType = activity.getActivityVideoType()) != null) {
            i = Integer.parseInt(activityVideoType);
        } else {
            i = -1;
        }
        intent.putExtra("activity_video_type", i);
        ShareImageToStoryModel shareImageToStoryModel = (ShareImageToStoryModel) aLambdaS1S1300200_12.l3;
        if (shareImageToStoryModel != null && (landingStrategy = shareImageToStoryModel.getLandingStrategy()) != null && landingStrategy.getNoLanding()) {
            z = true;
        } else {
            z = false;
        }
        Boolean showMusicCapsule = null;
        if (z) {
            intent.putExtra("extra_publish_no_landing", true);
            intent.putExtra("extra_publish_no_landing_stack", PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        }
        long jLJII = PhotosShareSingleImageComposerKt.LJII((ShareImageToStoryModel) aLambdaS1S1300200_12.l3);
        if (jLJII != -1001) {
            intent.putExtra("key_room_id", jLJII);
        }
        if (PhotosShareSingleImageComposerKt.LJ((ShareImageToStoryModel) aLambdaS1S1300200_12.l3)) {
            intent.putExtra("is_first_living", true);
        }
        ShareImageToStoryModel shareImageToStoryModel2 = (ShareImageToStoryModel) aLambdaS1S1300200_12.l3;
        if (shareImageToStoryModel2 != null) {
            shareFromType = shareImageToStoryModel2.getShareFromType();
        } else {
            shareFromType = null;
        }
        intent.putExtra("key_share_from_key", shareFromType);
        Music music = ((ShareImageToStoryModel) aLambdaS1S1300200_12.l3).getMusic();
        if (music != null) {
            showMusicCapsule = music.getShowMusicCapsule();
        }
        if (Intrinsics.areEqual(showMusicCapsule, Boolean.TRUE)) {
            intent.putExtra("key_show_music_choose_scene", showMusicCapsule.booleanValue());
        }
        if (!TextUtils.isEmpty(((ShareImageToStoryModel) aLambdaS1S1300200_12.l3).getEnterMethod())) {
            intent.putExtra("enter_method", ((ShareImageToStoryModel) aLambdaS1S1300200_12.l3).getEnterMethod());
        }
        C0L97.LIZIZ(1, "allReady", aLambdaS1S1300200_12.s0);
        ((VideoShareToDailyListener) aLambdaS1S1300200_12.l1).onAllReady();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S1300200_12 aLambdaS1S1300200_12, Object obj) throws NumberFormatException {
        int i;
        boolean z;
        String shareFromType;
        LandingStrategy landingStrategy;
        String activityVideoType;
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra("is_own_video", Intrinsics.areEqual(((ShareImageToStoryModel) aLambdaS1S1300200_12.l3).getExtraInfo().get("authorUid"), AccountProxyService.userService().getCurUserId()));
        intent.putExtra("enter_from", aLambdaS1S1300200_12.s0);
        intent.putExtra("extra_start_forward", aLambdaS1S1300200_12.j5);
        intent.putExtra("extra_real_forward", aLambdaS1S1300200_12.j4);
        Activity activity = ((ShareImageToStoryModel) aLambdaS1S1300200_12.l3).getActivity();
        if (activity != null && (activityVideoType = activity.getActivityVideoType()) != null) {
            i = Integer.parseInt(activityVideoType);
        } else {
            i = -1;
        }
        intent.putExtra("activity_video_type", i);
        ShareImageToStoryModel shareImageToStoryModel = (ShareImageToStoryModel) aLambdaS1S1300200_12.l3;
        if (shareImageToStoryModel != null && (landingStrategy = shareImageToStoryModel.getLandingStrategy()) != null && landingStrategy.getNoLanding()) {
            z = true;
        } else {
            z = false;
        }
        Boolean showMusicCapsule = null;
        if (z) {
            intent.putExtra("extra_publish_no_landing", true);
            intent.putExtra("extra_publish_no_landing_stack", PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        }
        long jLJII = PhotosShareSingleImageComposerKt.LJII((ShareImageToStoryModel) aLambdaS1S1300200_12.l3);
        if (jLJII != -1001) {
            intent.putExtra("key_room_id", jLJII);
        }
        if (PhotosShareSingleImageComposerKt.LJ((ShareImageToStoryModel) aLambdaS1S1300200_12.l3)) {
            intent.putExtra("is_first_living", true);
        }
        ShareImageToStoryModel shareImageToStoryModel2 = (ShareImageToStoryModel) aLambdaS1S1300200_12.l3;
        if (shareImageToStoryModel2 != null) {
            shareFromType = shareImageToStoryModel2.getShareFromType();
        } else {
            shareFromType = null;
        }
        intent.putExtra("key_share_from_key", shareFromType);
        Music music = ((ShareImageToStoryModel) aLambdaS1S1300200_12.l3).getMusic();
        if (music != null) {
            showMusicCapsule = music.getShowMusicCapsule();
        }
        if (Intrinsics.areEqual(showMusicCapsule, Boolean.TRUE)) {
            intent.putExtra("key_show_music_choose_scene", showMusicCapsule.booleanValue());
        }
        if (!TextUtils.isEmpty(((ShareImageToStoryModel) aLambdaS1S1300200_12.l3).getEnterMethod())) {
            intent.putExtra("enter_method", ((ShareImageToStoryModel) aLambdaS1S1300200_12.l3).getEnterMethod());
        }
        C0L97.LIZIZ(1, "allReady", aLambdaS1S1300200_12.s0);
        ((VideoShareToDailyListener) aLambdaS1S1300200_12.l1).onAllReady();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1300200_12(ShareImageToStoryModel shareImageToStoryModel, String str, long j, long j2, C530350KkI c530350KkI, VideoShareToDailyListener videoShareToDailyListener, int i) {
        super(1);
        this.$t = i;
        this.l3 = shareImageToStoryModel;
        this.s0 = str;
        this.j5 = j;
        this.j4 = j2;
        this.l1 = videoShareToDailyListener;
    }
}
