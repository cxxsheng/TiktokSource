package com.ss.android.ugc.aweme.miniapp.bdp.service.share;

import android.content.Intent;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.ugc.aweme.creation.LandingStrategy;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.miniapp.bdp.service.share.ShareToDailyHelper$startSharePhotosToDaily$1$3$3", f = "ShareToDailyHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ShareToDailyHelper$startSharePhotosToDaily$1$3$3 extends SuspendLambda implements Function2<Intent, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ ShareImageToStoryModel $model;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareToDailyHelper$startSharePhotosToDaily$1$3$3(ShareImageToStoryModel shareImageToStoryModel, Continuation<? super ShareToDailyHelper$startSharePhotosToDaily$1$3$3> continuation) {
        super(2, continuation);
        this.$model = shareImageToStoryModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShareToDailyHelper$startSharePhotosToDaily$1$3$3 shareToDailyHelper$startSharePhotosToDaily$1$3$3 = new ShareToDailyHelper$startSharePhotosToDaily$1$3$3(this.$model, continuation);
        shareToDailyHelper$startSharePhotosToDaily$1$3$3.L$0 = obj;
        return shareToDailyHelper$startSharePhotosToDaily$1$3$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Intent intent, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(intent, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Intent intent = (Intent) this.L$0;
            LandingStrategy landingStrategy = this.$model.getLandingStrategy();
            if (landingStrategy != null && landingStrategy.getNoLanding()) {
                intent.putExtra("extra_publish_no_landing", true);
                intent.putExtra("extra_publish_no_landing_stack", PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
            }
            intent.putExtra("shoot_way", "microapp_share_to_daily");
            intent.putExtra("enter_from", this.$model.getEnterFrom());
            intent.putExtra("key_share_from_key", this.$model.getShareFromType());
            intent.putExtra("key_show_music_choose_scene", true);
            intent.putExtra("KEY_NEED_EXPAND_VIDEO_SIZE", true);
            intent.putExtra("key_is_quick_share_to_story_publish", true);
            String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) this.$model.getUrlList());
            if (str == null) {
                str = "";
            }
            intent.putExtra("key_publish_model_publish_cover", str);
            return Boxing.boxBoolean(true);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
