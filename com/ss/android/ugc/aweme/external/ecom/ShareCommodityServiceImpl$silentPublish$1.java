package com.ss.android.ugc.aweme.external.ecom;

import X.C0TDB;
import X.C0TSO;
import X.C1FTD;
import X.C535410KsS;
import X.C747830TFa;
import X.C748930TJg;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.setting.performance.FriendsDailyStoryPermissionChange;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.sticker.text.DMTEditStickerMgr;
import com.ss.android.ugc.aweme.sticker.text.DMTEditTextStickerMgr;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.external.ecom.ShareCommodityServiceImpl$silentPublish$1", f = "ShareCommodityServiceImpl.kt", i = {}, l = {312}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ShareCommodityServiceImpl$silentPublish$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ Function1<VideoPublishEditModel, Unit> $onResult;
    public final /* synthetic */ VideoComposer $videoComposer;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShareCommodityServiceImpl$silentPublish$1(Activity activity, VideoComposer videoComposer, Function1<? super VideoPublishEditModel, Unit> function1, Continuation<? super ShareCommodityServiceImpl$silentPublish$1> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.$videoComposer = videoComposer;
        this.$onResult = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareCommodityServiceImpl$silentPublish$1(this.$activity, this.$videoComposer, this.$onResult, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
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
            DMTEditStickerMgr.LIZ();
            DMTEditTextStickerMgr.LIZ();
            DMTEditTextStickerMgr.LIZIZ();
            if (!ShareCommodityServiceImpl.LIZJ.LIZIZ()) {
                IVideoComposerService iVideoComposerServiceVideoComposerService = AVExternalServiceImpl.LIZ().videoComposerService();
                Activity activity = this.$activity;
                VideoComposer videoComposer = this.$videoComposer;
                this.label = 1;
                obj = iVideoComposerServiceVideoComposerService.composeVideoModel(activity, videoComposer, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
        BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) obj;
        VideoComposer videoComposer2 = this.$videoComposer;
        baseShortVideoContext.getPublishModel().setFromShortCutPublish(videoComposer2.isStory());
        baseShortVideoContext.getEditReportModel().setSilentPublish(true);
        if (videoComposer2.isStory()) {
            if (FriendsDailyStoryPermissionChange.INSTANCE.isOpen()) {
                baseShortVideoContext.getQuickStoryModel().setPermissionRefactor(Boxing.boxInt(1));
                QuickStoryModel quickStoryModel = baseShortVideoContext.getQuickStoryModel();
                Intrinsics.checkNotNullExpressionValue(quickStoryModel, "getQuickStoryModel(...)");
                C748930TJg.LJIIJJI(C0TSO.LIZ(false), new C1FTD(AwemePermissionModifierTag.OLD_SHARE_COMMODITY_SILENT_PUBLISH, C0TDB.LJIILIIL(baseShortVideoContext).LIZ, C535410KsS.LIZ("share_commodity_silent_publish")), quickStoryModel);
                baseShortVideoContext.getQuickStoryModel().setDownloadType("3");
                baseShortVideoContext.getQuickStoryModel().setItemShare(ProfileManager.VERSION);
                baseShortVideoContext.getQuickStoryModel().setItemDuet(ProfileManager.VERSION);
                EditPermissionModel editPermissionModel = baseShortVideoContext.getEditPermissionModel();
                if (editPermissionModel != null) {
                    C748930TJg.LJIIJ(C0TSO.LIZ(false), new C1FTD(AwemePermissionModifierTag.OLD_SHARE_COMMODITY_SILENT_PUBLISH_ATTACH, C0TDB.LJIILIIL(baseShortVideoContext).LIZ, null), editPermissionModel);
                }
                EditPermissionModel editPermissionModel2 = baseShortVideoContext.getEditPermissionModel();
                if (editPermissionModel2 != null) {
                    editPermissionModel2.setDownloadType("3");
                }
                EditPermissionModel editPermissionModel3 = baseShortVideoContext.getEditPermissionModel();
                if (editPermissionModel3 != null) {
                    editPermissionModel3.setShareToDailyType(ProfileManager.VERSION);
                }
                EditPermissionModel editPermissionModel4 = baseShortVideoContext.getEditPermissionModel();
                if (editPermissionModel4 != null) {
                    editPermissionModel4.setDuetType(ProfileManager.VERSION);
                }
            } else {
                baseShortVideoContext.getQuickStoryModel().setPermissionRefactor(Boxing.boxInt(0));
                EditPermissionModel editPermissionModel5 = baseShortVideoContext.getEditPermissionModel();
                if (editPermissionModel5 != null) {
                    C748930TJg.LJIIJ(C0TSO.LIZ(false), new C1FTD(AwemePermissionModifierTag.OLD_SHARE_COMMODITY_SILENT_PUBLISH, C0TDB.LJIILIIL(baseShortVideoContext).LIZ, null), editPermissionModel5);
                }
                EditPermissionModel editPermissionModel6 = baseShortVideoContext.getEditPermissionModel();
                if (editPermissionModel6 != null) {
                    editPermissionModel6.setDownloadType("3");
                }
                EditPermissionModel editPermissionModel7 = baseShortVideoContext.getEditPermissionModel();
                if (editPermissionModel7 != null) {
                    editPermissionModel7.setShareToDailyType(ProfileManager.VERSION);
                }
                EditPermissionModel editPermissionModel8 = baseShortVideoContext.getEditPermissionModel();
                if (editPermissionModel8 != null) {
                    editPermissionModel8.setDuetType(ProfileManager.VERSION);
                }
            }
            C747830TFa.LIZ(C0TSO.LIZ(false));
            QuickStoryModel quickStoryModel2 = baseShortVideoContext.getQuickStoryModel();
            if (quickStoryModel2 != null) {
                quickStoryModel2.setFriendPanel(Boxing.boxInt(1));
            }
            baseShortVideoContext.getQuickStoryModel().set24Story(Boxing.boxBoolean(true));
        }
        baseShortVideoContext.getEditContextModel().setOriginal(0);
        this.$onResult.invoke(baseShortVideoContext);
        return Unit.INSTANCE;
    }
}
