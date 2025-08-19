package com.ss.android.ugc.aweme.tools.external.forward.photos;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.tools.external.forward.FowardUtilKt;
import com.ss.ugc.aweme.creation.Activity;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosShareSingleImageComposerKt$startSilentPublishSingleImage$1$1$onLoad$1$1", f = "PhotosShareSingleImageComposer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PhotosShareSingleImageComposerKt$startSilentPublishSingleImage$1$1$onLoad$1$1 extends SuspendLambda implements Function2<Intent, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ VideoShareToDailyListener $callback;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ ShareImageToStoryModel $shareImageToStoryModel;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotosShareSingleImageComposerKt$startSilentPublishSingleImage$1$1$onLoad$1$1(ShareImageToStoryModel shareImageToStoryModel, String str, Context context, VideoShareToDailyListener videoShareToDailyListener, Continuation<? super PhotosShareSingleImageComposerKt$startSilentPublishSingleImage$1$1$onLoad$1$1> continuation) {
        super(2, continuation);
        this.$shareImageToStoryModel = shareImageToStoryModel;
        this.$enterFrom = str;
        this.$context = context;
        this.$callback = videoShareToDailyListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PhotosShareSingleImageComposerKt$startSilentPublishSingleImage$1$1$onLoad$1$1 photosShareSingleImageComposerKt$startSilentPublishSingleImage$1$1$onLoad$1$1 = new PhotosShareSingleImageComposerKt$startSilentPublishSingleImage$1$1$onLoad$1$1(this.$shareImageToStoryModel, this.$enterFrom, this.$context, this.$callback, continuation);
        photosShareSingleImageComposerKt$startSilentPublishSingleImage$1$1$onLoad$1$1.L$0 = obj;
        return photosShareSingleImageComposerKt$startSilentPublishSingleImage$1$1$onLoad$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Intent intent, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(intent, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        int i;
        String str;
        String activityVideoType;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Intent intent = (Intent) this.L$0;
            long jLJII = PhotosShareSingleImageComposerKt.LJII(this.$shareImageToStoryModel);
            if (jLJII != -1001) {
                intent.putExtra("key_room_id", jLJII);
            }
            if (PhotosShareSingleImageComposerKt.LJ(this.$shareImageToStoryModel)) {
                intent.putExtra("is_first_living", true);
            }
            intent.putExtra("is_own_video", Intrinsics.areEqual(this.$shareImageToStoryModel.getExtraInfo().get("authorUid"), AccountProxyService.userService().getCurUserId()));
            intent.putExtra("enter_from", this.$enterFrom);
            if (!TextUtils.isEmpty(this.$shareImageToStoryModel.getEnterMethod())) {
                intent.putExtra("enter_method", this.$shareImageToStoryModel.getEnterMethod());
            }
            Activity activity = this.$shareImageToStoryModel.getActivity();
            if (activity != null && (activityVideoType = activity.getActivityVideoType()) != null) {
                i = Integer.parseInt(activityVideoType);
            } else {
                i = -1;
            }
            intent.putExtra("activity_video_type", i);
            intent.putExtra("KEY_NEED_EXPAND_VIDEO_SIZE", true);
            intent.putExtra("key_is_quick_share_to_story_publish", true);
            List<String> urlList = this.$shareImageToStoryModel.getUrlList();
            if (urlList != null) {
                str = (String) CollectionsKt___CollectionsKt.first((List) urlList);
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                IExternalService.Companion companion = IExternalService.Companion;
                if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().getFirstFrameBitmap() != null) {
                    Context context = this.$context;
                    Intrinsics.checkNotNull(str);
                    String strLIZJ = FowardUtilKt.LIZJ(context, str);
                    if (FowardUtilKt.LJII(IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().getFirstFrameBitmap(), strLIZJ)) {
                        intent.putExtra("key_publish_model_publish_cover", strLIZJ);
                    }
                }
            }
            this.$callback.onAllReady();
            return Boxing.boxBoolean(true);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
