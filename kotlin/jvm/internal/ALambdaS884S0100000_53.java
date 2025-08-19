package kotlin.jvm.internal;

import X.AbstractRunnableC1574660qyD;
import X.C0GO5;
import X.C0T61;
import X.C0TQB;
import X.C1374850llw;
import X.C1400580mRR;
import X.C1IXN;
import X.C2389001IXf;
import X.C2397801In1;
import X.C2397811In2;
import X.C2397831In4;
import X.C2397911InC;
import X.C309270Bxa;
import X.C309280Bxb;
import X.C458560Hrn;
import X.C458590Hrq;
import X.C736340Snl;
import X.InterfaceC1385860m3h;
import X.InterfaceC565180LzN;
import X.InterfaceC709600Rlj;
import X.InterfaceC741680SwN;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.PopupScreenManager;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastLoadingView;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastMatchRoomLandScapeAnimCallback;
import com.bytedance.aweme.fluent.view.FluentImageButton;
import com.bytedance.aweme.fluent.view.FluentImageView;
import com.bytedance.aweme.fluent.view.FluentView;
import com.bytedance.aweme.fluent.view.viewgroup.FluentAbsoluteLayout;
import com.bytedance.aweme.fluent.view.viewgroup.FluentFrameLayout;
import com.bytedance.aweme.fluent.view.viewgroup.FluentGridLayout;
import com.bytedance.aweme.fluent.view.viewgroup.FluentLinearLayout;
import com.bytedance.aweme.fluent.view.viewgroup.FluentListView;
import com.bytedance.aweme.fluent.view.viewgroup.FluentRadioGroup;
import com.bytedance.aweme.fluent.view.viewgroup.FluentRelativeLayout;
import com.bytedance.aweme.fluent.view.viewgroup.FluentScrollView;
import com.bytedance.aweme.fluent.view.viewgroup.FluentSearchView;
import com.bytedance.aweme.fluent.view.viewgroup.FluentTableLayout;
import com.bytedance.aweme.fluent.view.viewgroup.FluentViewGroup;
import com.bytedance.hardcode.TransmissionDetectionRules;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.mediapublic.DefaultNLESingleEditorPlayer;
import com.bytedance.ies.nle.mediapublic.nlesession.ExecutorType;
import com.bytedance.ies.nle.mediapublic.nlesession.NLESingleEditorMediaSessionPublic;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.ies.nlemedia.DefaultNLEExecutor;
import com.bytedance.ies.nlemedia.SingleTaskFIFOExecutor;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.ab.BaseSchedulePriorityTaskConfig;
import com.ss.android.ugc.aweme.ai.activity.ECAiSearchActivity;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme.MomentImageImpByAweme;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.IncentiveChatServiceLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatGroupInviteViewHolder;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatPrivateInviteViewHolder;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatGroupInviteCellUI;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatGroupReceiveCellUI;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatPrivateInviteCellUI;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatPrivateReceiveCellUI;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.music.core.player.AsyncTTMusicPlayer;
import com.ss.android.ugc.aweme.music.core.player.TTMusicPlayer;
import com.ss.android.ugc.aweme.property.AICreationCancelInProgressTask;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.search.activity.SearchPartShowWithAssignUiModePoiLifeActivity;
import com.ss.android.ugc.aweme.search.activity.SearchResultWithAssignUiModeActivity;
import com.ss.android.ugc.aweme.search.common.activity.ECSearchActivity;
import com.ss.android.ugc.aweme.search.settings.ConfigurationMccSettings;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.vision.PhotoSearchWithAssignUiModeActivity;
import com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchActivity;
import com.ss.android.ugc.aweme.search.vos.SearchAsrCoreImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$4;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.sidebar.utils.HomeSideBarImgHelper;
import com.ss.android.ugc.aweme.social.edit.EditComposerSilentStickerParser;
import com.ss.android.ugc.aweme.social.modelparser.ModelSilentStickerParser;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.text.CategoryTabLayout;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.tools.infini.exit.InfiniExitPageExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.EditPageBackBubbleLogicUnified;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.InfiniExitStateDialogComponent;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AICreationLoadingActionDescriptorProducer;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AICreationMobActionDescriptorProducer;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILivePhotoActionDescriptorProducer;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILoraUgcInvalidKeywordsActionDescriptorProducer;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.CommerceActionDescriptorProducer;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.FallbackExitActionDescriptorProducer;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.FlowControlActionDescriptorProducer;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.IMAIGCDescriptorProducer;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.MemoriesDescriptorProducer;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.NativeTextExitActionDescriptorProducer;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.ShareToStoryExitActionDescriptorProducer;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.SocialTextExitActionDescriptorProducer;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UIConfigActionDescriptorProducer;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UploadExitActionDescriptorProducer;
import com.ss.android.ugc.aweme.update.settings.FavoriteSettingStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.helper.style.fetcher.HashTagExtraStyleFetcher;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.helper.style.fetcher.MentionExtraStyleFetcher;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public class ALambdaS884S0100000_53 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(C309270Bxa c309270Bxa, int i) {
        super(0);
        this.$t = i;
        this.l0 = c309270Bxa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(C309280Bxb c309280Bxb, int i) {
        super(0);
        this.$t = i;
        this.l0 = c309280Bxb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(AbstractRunnableC1574660qyD abstractRunnableC1574660qyD, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractRunnableC1574660qyD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(C2397801In1 c2397801In1, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2397801In1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(C2397811In2 c2397811In2, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2397811In2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(C2397831In4 c2397831In4, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2397831In4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(C2397911InC c2397911InC, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2397911InC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(PopupScreenManager popupScreenManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = popupScreenManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(ILiveCastLoadingView iLiveCastLoadingView, int i) {
        super(0);
        this.$t = i;
        this.l0 = iLiveCastLoadingView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(ILiveCastMatchRoomLandScapeAnimCallback iLiveCastMatchRoomLandScapeAnimCallback, int i) {
        super(0);
        this.$t = i;
        this.l0 = iLiveCastMatchRoomLandScapeAnimCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(FluentImageButton fluentImageButton, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentImageButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(FluentImageView fluentImageView, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(FluentView fluentView, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(FluentAbsoluteLayout fluentAbsoluteLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentAbsoluteLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(FluentFrameLayout fluentFrameLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentFrameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(FluentGridLayout fluentGridLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentGridLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(FluentLinearLayout fluentLinearLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentLinearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(FluentRelativeLayout fluentRelativeLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentRelativeLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(FluentSearchView fluentSearchView, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentSearchView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(FluentTableLayout fluentTableLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentTableLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(FluentViewGroup fluentViewGroup, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentViewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(ExecutorType executorType, int i) {
        super(0);
        this.$t = i;
        this.l0 = executorType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(NLESingleEditorMediaSessionPublic nLESingleEditorMediaSessionPublic, int i) {
        super(0);
        this.$t = i;
        this.l0 = nLESingleEditorMediaSessionPublic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(BaseSchedulePriorityTaskConfig baseSchedulePriorityTaskConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseSchedulePriorityTaskConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(ECAiSearchActivity eCAiSearchActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCAiSearchActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(MomentImageImpByAweme momentImageImpByAweme, int i) {
        super(0);
        this.$t = i;
        this.l0 = momentImageImpByAweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(IncentiveChatPrivateInviteViewHolder incentiveChatPrivateInviteViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = incentiveChatPrivateInviteViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(IncentiveChatGroupInviteCellUI incentiveChatGroupInviteCellUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = incentiveChatGroupInviteCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(IncentiveChatPrivateInviteCellUI incentiveChatPrivateInviteCellUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = incentiveChatPrivateInviteCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(IncentiveChatPrivateReceiveCellUI incentiveChatPrivateReceiveCellUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = incentiveChatPrivateReceiveCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(AsyncTTMusicPlayer asyncTTMusicPlayer, int i) {
        super(0);
        this.$t = i;
        this.l0 = asyncTTMusicPlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(SearchPartShowWithAssignUiModePoiLifeActivity searchPartShowWithAssignUiModePoiLifeActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchPartShowWithAssignUiModePoiLifeActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(SearchResultWithAssignUiModeActivity searchResultWithAssignUiModeActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchResultWithAssignUiModeActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(ECSearchActivity eCSearchActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCSearchActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(PhotoSearchWithAssignUiModeActivity photoSearchWithAssignUiModeActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = photoSearchWithAssignUiModeActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(VisualIntermediateActivity visualIntermediateActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = visualIntermediateActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(VisualSearchActivity visualSearchActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = visualSearchActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(SearchAsrCoreImpl searchAsrCoreImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchAsrCoreImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(ModelSilentStickerParser modelSilentStickerParser, int i) {
        super(0);
        this.$t = i;
        this.l0 = modelSilentStickerParser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(TextStickerInputLayoutV3 textStickerInputLayoutV3, int i) {
        super(0);
        this.$t = i;
        this.l0 = textStickerInputLayoutV3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(InfiniExitStateDialogComponent infiniExitStateDialogComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniExitStateDialogComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(AILivePhotoActionDescriptorProducer aILivePhotoActionDescriptorProducer, int i) {
        super(0);
        this.$t = i;
        this.l0 = aILivePhotoActionDescriptorProducer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(AILoraUgcInvalidKeywordsActionDescriptorProducer aILoraUgcInvalidKeywordsActionDescriptorProducer, int i) {
        super(0);
        this.$t = i;
        this.l0 = aILoraUgcInvalidKeywordsActionDescriptorProducer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(FallbackExitActionDescriptorProducer fallbackExitActionDescriptorProducer, int i) {
        super(0);
        this.$t = i;
        this.l0 = fallbackExitActionDescriptorProducer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(IMAIGCDescriptorProducer iMAIGCDescriptorProducer, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMAIGCDescriptorProducer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(NativeTextExitActionDescriptorProducer nativeTextExitActionDescriptorProducer, int i) {
        super(0);
        this.$t = i;
        this.l0 = nativeTextExitActionDescriptorProducer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(UnifyAIGCLoadingActionDescriptorProducer unifyAIGCLoadingActionDescriptorProducer, int i) {
        super(0);
        this.$t = i;
        this.l0 = unifyAIGCLoadingActionDescriptorProducer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(UploadExitActionDescriptorProducer uploadExitActionDescriptorProducer, int i) {
        super(0);
        this.$t = i;
        this.l0 = uploadExitActionDescriptorProducer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(FavoriteSettingStruct favoriteSettingStruct, int i) {
        super(0);
        this.$t = i;
        this.l0 = favoriteSettingStruct;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            case 102:
                return invoke$102(this);
            case 103:
                return invoke$103(this);
            case 104:
                return invoke$104(this);
            case 105:
                return invoke$105(this);
            case 106:
                return invoke$106(this);
            case 107:
                return invoke$107(this);
            case 108:
                return invoke$108(this);
            case 109:
                return invoke$109(this);
            case 110:
                return invoke$110(this);
            case 111:
                return invoke$111(this);
            case 112:
                return invoke$112(this);
            case 113:
                return invoke$113(this);
            case 114:
                return invoke$114(this);
            case 115:
                return invoke$115(this);
            case 116:
                return invoke$116(this);
            case 117:
                return invoke$117(this);
            case 118:
                return invoke$118(this);
            case 119:
                return invoke$119(this);
            case 120:
                return invoke$120(this);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this);
            case 122:
                return invoke$122(this);
            case 123:
                return invoke$123(this);
            case 124:
                return invoke$124(this);
            case 125:
                return invoke$125(this);
            case 126:
                return invoke$126(this);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this);
            case 128:
                return invoke$128(this);
            case 129:
                return invoke$129(this);
            case 130:
                return invoke$130(this);
            case 131:
                return invoke$131(this);
            case 132:
                return invoke$132(this);
            case 133:
                return invoke$133(this);
            case 134:
                return invoke$134(this);
            case 135:
                return invoke$135(this);
            case 136:
                return invoke$136(this);
            case 137:
                return invoke$137(this);
            case 138:
                return invoke$138(this);
            case 139:
                return invoke$139(this);
            case 140:
                return invoke$140(this);
            case 141:
                return invoke$141(this);
            case 142:
                return invoke$142(this);
            case 143:
                return invoke$143(this);
            case 144:
                return invoke$144(this);
            case 145:
                return invoke$145(this);
            case 146:
                return invoke$146(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this);
            case 148:
                return invoke$148(this);
            case 149:
                return invoke$149(this);
            case 150:
                return invoke$150(this);
            case 151:
                return invoke$151(this);
            case 152:
                return invoke$152(this);
            case 153:
                return invoke$153(this);
            case 154:
                return invoke$154(this);
            case 155:
                return invoke$155(this);
            case 156:
                return invoke$156(this);
            case 157:
                return invoke$157(this);
            case 158:
                return invoke$158(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        return (Context) aLambdaS884S0100000_53.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        return (Context) aLambdaS884S0100000_53.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        return ((PopupScreenManager) aLambdaS884S0100000_53.l0).LJ.LJ().LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C309270Bxa) aLambdaS884S0100000_53.l0).LIZ.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C309280Bxb) aLambdaS884S0100000_53.l0).LIZ.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397831In4) aLambdaS884S0100000_53.l0).b.LIZLLL().LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397831In4) aLambdaS884S0100000_53.l0).b.LIZLLL().LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397831In4) aLambdaS884S0100000_53.l0).b.LIZLLL().LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((NativeTextExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZJ().LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((NativeTextExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((NativeTextExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C309280Bxb) aLambdaS884S0100000_53.l0).LIZ.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((NativeTextExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((NativeTextExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397811In2) aLambdaS884S0100000_53.l0).b.LIZJ().LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397811In2) aLambdaS884S0100000_53.l0).b.LIZJ().LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397811In2) aLambdaS884S0100000_53.l0).b.LIZJ().LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397811In2) aLambdaS884S0100000_53.l0).b.LIZJ().LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397811In2) aLambdaS884S0100000_53.l0).b.LIZJ().LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397811In2) aLambdaS884S0100000_53.l0).b.LIZJ().LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C309280Bxb) aLambdaS884S0100000_53.l0).LIZ.LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397811In2) aLambdaS884S0100000_53.l0).b.LIZJ().LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397811In2) aLambdaS884S0100000_53.l0).b.LIZJ().LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397811In2) aLambdaS884S0100000_53.l0).b.LIZJ().LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397801In1) aLambdaS884S0100000_53.l0).b.LIZ().LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397801In1) aLambdaS884S0100000_53.l0).b.LIZ().LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397801In1) aLambdaS884S0100000_53.l0).b.LIZ().LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397801In1) aLambdaS884S0100000_53.l0).b.LIZ().LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397801In1) aLambdaS884S0100000_53.l0).b.LIZ().LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397801In1) aLambdaS884S0100000_53.l0).b.LIZ().LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C309280Bxb) aLambdaS884S0100000_53.l0).LIZ.LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397801In1) aLambdaS884S0100000_53.l0).b.LIZ().LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397801In1) aLambdaS884S0100000_53.l0).b.LIZ().LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397801In1) aLambdaS884S0100000_53.l0).b.LIZ().LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).LJI(AigcClickType.STAY_WINDOW_NOTICE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZJ().LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C309280Bxb) aLambdaS884S0100000_53.l0).LIZ.LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).LJI(AigcClickType.BACK_TO_ASYNC);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UploadExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZJ().LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UploadExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UploadExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UploadExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        super/*android.widget.ImageButton*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UploadExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UploadExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UploadExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UploadExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UploadExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UploadExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UploadExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        super/*android.widget.ImageView*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        super/*android.view.View*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        super/*android.widget.AbsoluteLayout*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        super/*android.widget.FrameLayout*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C309270Bxa) aLambdaS884S0100000_53.l0).LIZ.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        super/*android.widget.GridLayout*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        super/*android.widget.LinearLayout*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        super/*android.widget.ListView*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        super/*android.widget.RadioGroup*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        super/*android.widget.RelativeLayout*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        super/*android.widget.ScrollView*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        super/*android.widget.SearchView*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        super/*android.widget.TableLayout*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        super/*android.view.ViewGroup*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C309270Bxa) aLambdaS884S0100000_53.l0).LIZ.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((AbstractRunnableC1574660qyD) aLambdaS884S0100000_53.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((AbstractRunnableC1574660qyD) aLambdaS884S0100000_53.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        NLESingleEditorMediaSessionPublic nLESingleEditorMediaSessionPublic = (NLESingleEditorMediaSessionPublic) aLambdaS884S0100000_53.l0;
        return new DefaultNLESingleEditorPlayer(nLESingleEditorMediaSessionPublic.LIZIZ, nLESingleEditorMediaSessionPublic.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C309270Bxa) aLambdaS884S0100000_53.l0).LIZ.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        return ((IncentiveChatGroupInviteViewHolder) aLambdaS884S0100000_53.l0).m3();
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        return ((IncentiveChatPrivateInviteViewHolder) aLambdaS884S0100000_53.l0).m3();
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        return ((IncentiveChatGroupInviteCellUI) aLambdaS884S0100000_53.l0).getToUserIdIfSingleChat();
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        return ((IncentiveChatPrivateInviteCellUI) aLambdaS884S0100000_53.l0).getToUserIdIfSingleChat();
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        return ((IncentiveChatPrivateReceiveCellUI) aLambdaS884S0100000_53.l0).getToUserIdIfSingleChat();
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C309270Bxa) aLambdaS884S0100000_53.l0).LIZ.pauseLive();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        TTMusicPlayer tTMusicPlayer = ((AsyncTTMusicPlayer) aLambdaS884S0100000_53.l0).LIZ;
        if (tTMusicPlayer != null) {
            tTMusicPlayer.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        TTMusicPlayer tTMusicPlayer = ((AsyncTTMusicPlayer) aLambdaS884S0100000_53.l0).LIZ;
        if (tTMusicPlayer != null) {
            tTMusicPlayer.pause();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        TTMusicPlayer tTMusicPlayer = ((AsyncTTMusicPlayer) aLambdaS884S0100000_53.l0).LIZ;
        if (tTMusicPlayer != null) {
            tTMusicPlayer.resume();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        return new C2389001IXf((ILiveCastLoadingView) aLambdaS884S0100000_53.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        return new C1IXN((ILiveCastMatchRoomLandScapeAnimCallback) aLambdaS884S0100000_53.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C309270Bxa) aLambdaS884S0100000_53.l0).LIZ.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((SearchAsrCoreImpl) aLambdaS884S0100000_53.l0).LIZ.onFailed();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((SearchAsrCoreImpl) aLambdaS884S0100000_53.l0).LIZ.onFinished();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        return ((SearchAsrCoreImpl) aLambdaS884S0100000_53.l0).LIZIZ.getAppkey();
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        return ((SearchAsrCoreImpl) aLambdaS884S0100000_53.l0).LIZIZ.getExtra();
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        return ((SearchAsrCoreImpl) aLambdaS884S0100000_53.l0).LIZIZ.getToken();
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        final HomeSideBarImgHelper homeSideBarImgHelper = (HomeSideBarImgHelper) aLambdaS884S0100000_53.l0;
        return new ImageDisplayListener() { // from class: X.1IjU
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
                ImageDisplayListener imageDisplayListener = homeSideBarImgHelper.LIZLLL;
                if (imageDisplayListener != null) {
                    imageDisplayListener.onRelease(uri);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                ImageDisplayListener imageDisplayListener = homeSideBarImgHelper.LIZLLL;
                if (imageDisplayListener != null) {
                    imageDisplayListener.onIntermediateImageFailed(uri, th);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                ImageDisplayListener imageDisplayListener = homeSideBarImgHelper.LIZLLL;
                if (imageDisplayListener != null) {
                    imageDisplayListener.onIntermediateImageSet(uri, imageInfo);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
                ImageDisplayListener imageDisplayListener = homeSideBarImgHelper.LIZLLL;
                if (imageDisplayListener != null) {
                    imageDisplayListener.onStart(uri, view);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                HomeSideBarImgHelper homeSideBarImgHelper2 = homeSideBarImgHelper;
                homeSideBarImgHelper2.LJ = true;
                InterfaceC829820Wa9 interfaceC829820Wa9 = homeSideBarImgHelper2.LIZ;
                if (interfaceC829820Wa9 != null) {
                    interfaceC829820Wa9.LJIJJLI(homeSideBarImgHelper2.LIZIZ, (C2395621IjV) homeSideBarImgHelper2.LJI.getValue());
                }
                ImageDisplayListener imageDisplayListener = homeSideBarImgHelper.LIZLLL;
                if (imageDisplayListener != null) {
                    imageDisplayListener.onFailed(uri, view, th);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                HomeSideBarImgHelper homeSideBarImgHelper2 = homeSideBarImgHelper;
                if (homeSideBarImgHelper2.LJ) {
                    homeSideBarImgHelper2.LJ = false;
                    InterfaceC829820Wa9 interfaceC829820Wa9 = homeSideBarImgHelper2.LIZ;
                    if (interfaceC829820Wa9 != null) {
                        interfaceC829820Wa9.LJJJJZ((C2395621IjV) homeSideBarImgHelper2.LJI.getValue());
                    }
                }
                ImageDisplayListener imageDisplayListener = homeSideBarImgHelper.LIZLLL;
                if (imageDisplayListener != null) {
                    imageDisplayListener.onComplete(uri, view, imageInfo, animatable);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        final HomeSideBarImgHelper homeSideBarImgHelper = (HomeSideBarImgHelper) aLambdaS884S0100000_53.l0;
        return new InterfaceC565180LzN() { // from class: X.1IjV
            @Override // X.InterfaceC565180LzN
            public final void onClose() {
            }

            @Override // X.InterfaceC565180LzN
            public final void onOpen() {
                if (homeSideBarImgHelper.LJ) {
                    ALog.i("HomeSideBarImgHelper", "retry load img, when sidebar open");
                    HomeSideBarImgHelper homeSideBarImgHelper2 = homeSideBarImgHelper;
                    homeSideBarImgHelper2.LIZ(homeSideBarImgHelper2.LIZJ, homeSideBarImgHelper2.LIZLLL);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C309280Bxb) aLambdaS884S0100000_53.l0).LIZ.pauseLive();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        HashTagExtraStyleFetcher hashTagExtraStyleFetcher = ((EditComposerSilentStickerParser) aLambdaS884S0100000_53.l0).LIZLLL;
        Intrinsics.checkNotNull(hashTagExtraStyleFetcher);
        return hashTagExtraStyleFetcher;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        MentionExtraStyleFetcher mentionExtraStyleFetcher = ((EditComposerSilentStickerParser) aLambdaS884S0100000_53.l0).LJ;
        Intrinsics.checkNotNull(mentionExtraStyleFetcher);
        return mentionExtraStyleFetcher;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        HashTagExtraStyleFetcher hashTagExtraStyleFetcher = ((ModelSilentStickerParser) aLambdaS884S0100000_53.l0).LIZLLL;
        Intrinsics.checkNotNull(hashTagExtraStyleFetcher);
        return hashTagExtraStyleFetcher;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        MentionExtraStyleFetcher mentionExtraStyleFetcher = ((ModelSilentStickerParser) aLambdaS884S0100000_53.l0).LJ;
        Intrinsics.checkNotNull(mentionExtraStyleFetcher);
        return mentionExtraStyleFetcher;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C309280Bxb) aLambdaS884S0100000_53.l0).LIZ.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397911InC) aLambdaS884S0100000_53.l0).b.LIZJ().LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((AILivePhotoActionDescriptorProducer) aLambdaS884S0100000_53.l0).LIZLLL(AigcClickType.STAY_WINDOW_NOTICE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((AILivePhotoActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZJ().LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((AILivePhotoActionDescriptorProducer) aLambdaS884S0100000_53.l0).LIZLLL(AigcClickType.BACK_TO_ASYNC);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((AILoraUgcInvalidKeywordsActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C309280Bxb) aLambdaS884S0100000_53.l0).LIZ.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((AILoraUgcInvalidKeywordsActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((AILoraUgcInvalidKeywordsActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZJ().LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((AILoraUgcInvalidKeywordsActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        FallbackExitActionDescriptorProducer fallbackExitActionDescriptorProducer = (FallbackExitActionDescriptorProducer) aLambdaS884S0100000_53.l0;
        return new C2397811In2(fallbackExitActionDescriptorProducer.a, fallbackExitActionDescriptorProducer.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((IMAIGCDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((IMAIGCDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((IMAIGCDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((IMAIGCDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397831In4) aLambdaS884S0100000_53.l0).b.LIZLLL().LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((C2397831In4) aLambdaS884S0100000_53.l0).b.LIZLLL().LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        InfiniExitPageExtKt.LIZJ(((C2397831In4) aLambdaS884S0100000_53.l0).LIZIZ());
        ((C2397831In4) aLambdaS884S0100000_53.l0).b.LIZLLL().LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        InfiniExitPageExtKt.LIZJ(((NativeTextExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).LIZJ());
        ((NativeTextExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((NativeTextExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJII();
        C0TQB.LIZ(((NativeTextExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).LIZJ(), "aigc_cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        InfiniExitPageExtKt.LIZJ(((C2397811In2) aLambdaS884S0100000_53.l0).LIZIZ());
        ((C2397811In2) aLambdaS884S0100000_53.l0).b.LIZJ().LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        InfiniExitPageExtKt.LIZJ(((C2397801In1) aLambdaS884S0100000_53.l0).LIZIZ());
        ((C2397801In1) aLambdaS884S0100000_53.l0).b.LIZ().LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJ();
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJ();
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LIZJ();
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJ();
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJ();
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJ();
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        InfiniExitPageExtKt.LIZJ(((UploadExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).LIZJ());
        ((UploadExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        ((UploadExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LJII();
        C0TQB.LIZ(((UploadExitActionDescriptorProducer) aLambdaS884S0100000_53.l0).LIZJ(), "aigc_cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        int iLIZ = ((BaseSchedulePriorityTaskConfig) aLambdaS884S0100000_53.l0).LIZ();
        BaseSchedulePriorityTaskConfig baseSchedulePriorityTaskConfig = (BaseSchedulePriorityTaskConfig) aLambdaS884S0100000_53.l0;
        return Long.valueOf((iLIZ >> baseSchedulePriorityTaskConfig.LIZLLL) & baseSchedulePriorityTaskConfig.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        boolean z;
        if ((((BaseSchedulePriorityTaskConfig) aLambdaS884S0100000_53.l0).LIZ() & ((BaseSchedulePriorityTaskConfig) aLambdaS884S0100000_53.l0).LIZIZ) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        int iLIZ = ((BaseSchedulePriorityTaskConfig) aLambdaS884S0100000_53.l0).LIZ();
        BaseSchedulePriorityTaskConfig baseSchedulePriorityTaskConfig = (BaseSchedulePriorityTaskConfig) aLambdaS884S0100000_53.l0;
        return Integer.valueOf(((iLIZ >> baseSchedulePriorityTaskConfig.LIZJ) & baseSchedulePriorityTaskConfig.LIZ) - 20);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        return Long.valueOf(((BaseSchedulePriorityTaskConfig) aLambdaS884S0100000_53.l0).LIZ() & ((BaseSchedulePriorityTaskConfig) aLambdaS884S0100000_53.l0).LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        return C1400580mRR.LIZ(((MomentImageImpByAweme) aLambdaS884S0100000_53.l0).getWidth(), ((MomentImageImpByAweme) aLambdaS884S0100000_53.l0).getHeight());
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        Context context = ((IncentiveChatGroupInviteCellUI) aLambdaS884S0100000_53.l0).getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return (IncentiveChatServiceLogic) RipsDslKt.getRipsService(context, IncentiveChatServiceLogic.class, RipsScene.ChatRoom);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        Context context = ((IncentiveChatGroupReceiveCellUI) aLambdaS884S0100000_53.l0).getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return (IncentiveChatServiceLogic) RipsDslKt.getRipsService(context, IncentiveChatServiceLogic.class, RipsScene.ChatRoom);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        Context context = ((IncentiveChatPrivateInviteCellUI) aLambdaS884S0100000_53.l0).getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return (IncentiveChatServiceLogic) RipsDslKt.getRipsService(context, IncentiveChatServiceLogic.class, RipsScene.ChatRoom);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        Context context = ((IncentiveChatPrivateReceiveCellUI) aLambdaS884S0100000_53.l0).getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return (IncentiveChatServiceLogic) RipsDslKt.getRipsService(context, IncentiveChatServiceLogic.class, RipsScene.ChatRoom);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        TTMusicPlayer tTMusicPlayer = ((AsyncTTMusicPlayer) aLambdaS884S0100000_53.l0).LIZ;
        if (tTMusicPlayer != null) {
            tTMusicPlayer.release();
        }
        ((AsyncTTMusicPlayer) aLambdaS884S0100000_53.l0).LIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        C736340Snl c736340Snl = ((EditComposerSilentStickerParser) aLambdaS884S0100000_53.l0).LIZJ;
        if (c736340Snl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerContainerService");
            c736340Snl = null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(c736340Snl);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        C736340Snl c736340Snl = ((EditComposerSilentStickerParser) aLambdaS884S0100000_53.l0).LIZJ;
        if (c736340Snl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerContainerService");
            c736340Snl = null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(c736340Snl);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        C736340Snl c736340Snl = ((ModelSilentStickerParser) aLambdaS884S0100000_53.l0).LIZJ;
        if (c736340Snl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerContainerService");
            c736340Snl = null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(c736340Snl);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        C736340Snl c736340Snl = ((ModelSilentStickerParser) aLambdaS884S0100000_53.l0).LIZJ;
        if (c736340Snl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerContainerService");
            c736340Snl = null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(c736340Snl);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        InfiniExitPageExtKt.LIZJ(((AILoraUgcInvalidKeywordsActionDescriptorProducer) aLambdaS884S0100000_53.l0).LIZJ());
        ((AILoraUgcInvalidKeywordsActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        if (CreationReviewerExtKt.LLIIIZ(((C2397831In4) aLambdaS884S0100000_53.l0).LIZIZ())) {
            ((C2397831In4) aLambdaS884S0100000_53.l0).b.LIZLLL().LJII();
        } else {
            ((C2397831In4) aLambdaS884S0100000_53.l0).b.LIZLLL().LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        if (CreationReviewerExtKt.LLIIIZ(((C2397831In4) aLambdaS884S0100000_53.l0).LIZIZ())) {
            ((C2397831In4) aLambdaS884S0100000_53.l0).b.LIZLLL().LJII();
        } else {
            ((C2397831In4) aLambdaS884S0100000_53.l0).b.LIZLLL().LJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        if (((ExecutorType) aLambdaS884S0100000_53.l0) == ExecutorType.SINGLE_TASK_FIFO) {
            NLE nle = NLE.LIZ;
            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
            if (nLELoggerListener != null) {
                nLELoggerListener.onLog(LogLevel.LEVEL_INFO, "use SINGLE_TASK_FIFO thread executor...");
            }
            return new SingleTaskFIFOExecutor();
        }
        NLE nle2 = NLE.LIZ;
        NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
        if (nLELoggerListener2 != null) {
            nLELoggerListener2.onLog(LogLevel.LEVEL_INFO, "use DEFAULT thread executor...");
        }
        return new DefaultNLEExecutor(1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        if (SearchTool.LJIIIZ()) {
            ECAiSearchActivity eCAiSearchActivity = (ECAiSearchActivity) aLambdaS884S0100000_53.l0;
            eCAiSearchActivity.getClass();
            return new C458560Hrn(eCAiSearchActivity, 16, ConfigurationMccSettings.LIZ());
        }
        ECAiSearchActivity eCAiSearchActivity2 = (ECAiSearchActivity) aLambdaS884S0100000_53.l0;
        eCAiSearchActivity2.getClass();
        return new C458590Hrq(eCAiSearchActivity2, 16, ConfigurationMccSettings.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        if (SearchTool.LJIIIZ()) {
            SearchPartShowWithAssignUiModePoiLifeActivity searchPartShowWithAssignUiModePoiLifeActivity = (SearchPartShowWithAssignUiModePoiLifeActivity) aLambdaS884S0100000_53.l0;
            searchPartShowWithAssignUiModePoiLifeActivity.getClass();
            return new C458560Hrn(searchPartShowWithAssignUiModePoiLifeActivity, 16, ConfigurationMccSettings.LIZ());
        }
        SearchPartShowWithAssignUiModePoiLifeActivity searchPartShowWithAssignUiModePoiLifeActivity2 = (SearchPartShowWithAssignUiModePoiLifeActivity) aLambdaS884S0100000_53.l0;
        searchPartShowWithAssignUiModePoiLifeActivity2.getClass();
        return new C458590Hrq(searchPartShowWithAssignUiModePoiLifeActivity2, 16, ConfigurationMccSettings.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        if (SearchTool.LJIIIZ()) {
            SearchResultWithAssignUiModeActivity searchResultWithAssignUiModeActivity = (SearchResultWithAssignUiModeActivity) aLambdaS884S0100000_53.l0;
            return new C458560Hrn(searchResultWithAssignUiModeActivity, searchResultWithAssignUiModeActivity.L4(), ConfigurationMccSettings.LIZ());
        }
        SearchResultWithAssignUiModeActivity searchResultWithAssignUiModeActivity2 = (SearchResultWithAssignUiModeActivity) aLambdaS884S0100000_53.l0;
        return new C458590Hrq(searchResultWithAssignUiModeActivity2, searchResultWithAssignUiModeActivity2.L4(), ConfigurationMccSettings.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        if (SearchTool.LJIIIZ()) {
            ECSearchActivity eCSearchActivity = (ECSearchActivity) aLambdaS884S0100000_53.l0;
            eCSearchActivity.getClass();
            return new C458560Hrn(eCSearchActivity, 16, ConfigurationMccSettings.LIZ());
        }
        ECSearchActivity eCSearchActivity2 = (ECSearchActivity) aLambdaS884S0100000_53.l0;
        eCSearchActivity2.getClass();
        return new C458590Hrq(eCSearchActivity2, 16, ConfigurationMccSettings.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        if (SearchTool.LJIIIZ()) {
            PhotoSearchWithAssignUiModeActivity photoSearchWithAssignUiModeActivity = (PhotoSearchWithAssignUiModeActivity) aLambdaS884S0100000_53.l0;
            photoSearchWithAssignUiModeActivity.getClass();
            return new C458560Hrn(photoSearchWithAssignUiModeActivity, 16, ConfigurationMccSettings.LIZ());
        }
        PhotoSearchWithAssignUiModeActivity photoSearchWithAssignUiModeActivity2 = (PhotoSearchWithAssignUiModeActivity) aLambdaS884S0100000_53.l0;
        photoSearchWithAssignUiModeActivity2.getClass();
        return new C458590Hrq(photoSearchWithAssignUiModeActivity2, 16, ConfigurationMccSettings.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        if (SearchTool.LJIIIZ()) {
            return new C458560Hrn((VisualIntermediateActivity) aLambdaS884S0100000_53.l0, 16, ConfigurationMccSettings.LIZ());
        }
        return new C458590Hrq((VisualIntermediateActivity) aLambdaS884S0100000_53.l0, 16, ConfigurationMccSettings.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        if (SearchTool.LJIIIZ()) {
            return new C458560Hrn((VisualSearchActivity) aLambdaS884S0100000_53.l0, 16, ConfigurationMccSettings.LIZ());
        }
        return new C458590Hrq((VisualSearchActivity) aLambdaS884S0100000_53.l0, 16, ConfigurationMccSettings.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        InterfaceC741680SwN interfaceC741680SwN;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AIGCUGCLORAData ugcLoraData;
        Integer numIsCreateRole;
        if (AICreationCancelInProgressTask.LIZIZ() && (interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.firstOrNull((List) ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).g.LJJIJLIJ())) != null && (data = interfaceC741680SwN.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null && (numIsCreateRole = ugcLoraData.isCreateRole()) != null && numIsCreateRole.intValue() == 1) {
            UnifyAIGCLoadingActionDescriptorProducer unifyAIGCLoadingActionDescriptorProducer = (UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0;
            C0GO5.LIZIZ((Activity) unifyAIGCLoadingActionDescriptorProducer.c.getValue(unifyAIGCLoadingActionDescriptorProducer, UnifyAIGCLoadingActionDescriptorProducer.l[0]));
        }
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).b.LIZIZ().LIZJ();
        ((UnifyAIGCLoadingActionDescriptorProducer) aLambdaS884S0100000_53.l0).LIZJ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$133(kotlin.jvm.internal.ALambdaS884S0100000_53 r13) {
        /*
            java.lang.Object r0 = r13.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer r0 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer) r0
            r0.LIZIZ()
            java.lang.Object r0 = r13.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer r0 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer) r0
            X.0GLs r1 = new X.0GLs
            r2 = 0
            com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum r3 = com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum.AIGC_EXIT
            com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType r8 = com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType.BACK_EXIT
            r12 = 1981(0x7bd, float:2.776E-42)
            r4 = r2
            r5 = r2
            r6 = r2
            r7 = r2
            r9 = r2
            r10 = r2
            r11 = r2
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r0.LJII(r1)
            java.lang.Object r0 = r13.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer r0 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.LJ()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            java.lang.String r1 = r0.getEnterMethod()
            java.lang.String r0 = "create_portrait_lora"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r3 = 0
            if (r0 == 0) goto L64
            java.lang.Object r0 = r13.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer r0 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer) r0
            X.1In7 r0 = r0.b
            X.1In3 r0 = r0.LIZJ()
            r0.LIZJ()
            java.lang.Object r2 = r13.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer r2 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer) r2
            X.0QfK r1 = r2.c
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer.l
            r0 = r0[r3]
            java.lang.Object r0 = r1.getValue(r2, r0)
            android.app.Activity r0 = (android.app.Activity) r0
            X.C0GO5.LIZIZ(r0)
        L5a:
            java.lang.Object r0 = r13.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer r0 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer) r0
            r0.LIZJ()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L64:
            java.lang.Object r0 = r13.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer r0 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer) r0
            X.0GLq r0 = r0.LIZLLL()
            r4 = 1
            if (r0 == 0) goto L83
            boolean r0 = r0.Y0()
            if (r0 != r4) goto L83
        L75:
            java.lang.Object r0 = r13.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer r0 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer) r0
            X.1In7 r0 = r0.b
            X.1In8 r0 = r0.LIZIZ()
            r0.LIZJ()
            goto L5a
        L83:
            java.lang.Object r3 = r13.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer r3 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer) r3
            X.0QfL r2 = r3.k
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer.l
            r0 = 5
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            X.0TeT r0 = (X.InterfaceC756060TeT) r0
            if (r0 == 0) goto L9d
            boolean r0 = r0.Y0()
            if (r0 != r4) goto L9d
            goto L75
        L9d:
            java.lang.Object r0 = r13.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer r0 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.UnifyAIGCLoadingActionDescriptorProducer) r0
            X.1In7 r0 = r0.b
            X.1In3 r0 = r0.LIZJ()
            r0.LIZJ()
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS884S0100000_53.invoke$133(kotlin.jvm.internal.ALambdaS884S0100000_53):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("button_desc", ((FavoriteSettingStruct) aLambdaS884S0100000_53.l0).LIZ()), TuplesKt.to("button_desc_sub", ((FavoriteSettingStruct) aLambdaS884S0100000_53.l0).LIZIZ()), TuplesKt.to("button_sub_desc_all", ((FavoriteSettingStruct) aLambdaS884S0100000_53.l0).LIZJ()), TuplesKt.to("button_sub_desc_mutual_follow", ((FavoriteSettingStruct) aLambdaS884S0100000_53.l0).LIZLLL()), TuplesKt.to("button_sub_desc_mutual_follow_second", ((FavoriteSettingStruct) aLambdaS884S0100000_53.l0).LJ()), TuplesKt.to("button_sub_desc_nobody", ((FavoriteSettingStruct) aLambdaS884S0100000_53.l0).LJFF()), TuplesKt.to("button_sub_desc_nobody_second_1", ((FavoriteSettingStruct) aLambdaS884S0100000_53.l0).LJI()), TuplesKt.to("button_sub_desc_nobody_toast_1", ((FavoriteSettingStruct) aLambdaS884S0100000_53.l0).LJIIIIZZ()), TuplesKt.to("button_sub_desc_nobody_second_2", ((FavoriteSettingStruct) aLambdaS884S0100000_53.l0).LJII()), TuplesKt.to("button_sub_desc_nobody_toast_2", ((FavoriteSettingStruct) aLambdaS884S0100000_53.l0).LJIIIZ()), TuplesKt.to("favorite_on_item_setting_title", ((FavoriteSettingStruct) aLambdaS884S0100000_53.l0).LJIIJJI()), TuplesKt.to("favorite_on_item_setting_text", ((FavoriteSettingStruct) aLambdaS884S0100000_53.l0).LJIIJ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        Object obj;
        EffectCategoryModel effectCategoryModel;
        CategoryTabLayout categoryTabLayout;
        C1374850llw curSelectedTab;
        BaseTextStickerInputLayoutV3.TabState tabState = ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getTabState();
        BaseTextStickerInputLayoutV3.TabState tabState2 = BaseTextStickerInputLayoutV3.TabState.NEW_STYLE;
        if (tabState != tabState2) {
            ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).LJJIZ(tabState2, false, false);
            InterfaceC709600Rlj mTextStickerInputMobListener = ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getMTextStickerInputMobListener();
            if (mTextStickerInputMobListener != null) {
                Effect curEffect = ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getCurEffect();
                TextStickerInputLayoutV3.Template template = ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getTemplate();
                TrackExtKt$asTrackingContext$4 trackExtKt$asTrackingContext$4LJ = null;
                if (template != null && (categoryTabLayout = template.LJIILL) != null && (curSelectedTab = categoryTabLayout.getCurSelectedTab()) != null) {
                    obj = curSelectedTab.LIZ;
                } else {
                    obj = null;
                }
                if (obj instanceof EffectCategoryModel) {
                    effectCategoryModel = (EffectCategoryModel) obj;
                } else {
                    effectCategoryModel = null;
                }
                Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_text_template_used", String.valueOf(((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getTemplateUsed())));
                IEditDataDelegate editData = ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getEditData();
                if (editData != null) {
                    trackExtKt$asTrackingContext$4LJ = C0T61.LJ(editData);
                }
                mTextStickerInputMobListener.onTextTemplateEvent("click_text_style_entrance", curEffect, effectCategoryModel, mapMapOf, trackExtKt$asTrackingContext$4LJ);
            }
        } else if (((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getCurEffect() == null) {
            ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).LJJIZ(BaseTextStickerInputLayoutV3.TabState.STYLE, false, false);
        } else {
            ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).LJJIZ(BaseTextStickerInputLayoutV3.TabState.TEMPLATE_INPUT, false, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        Object obj;
        EffectCategoryModel effectCategoryModel;
        CategoryTabLayout categoryTabLayout;
        C1374850llw curSelectedTab;
        BaseTextStickerInputLayoutV3.TabState tabState = ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getTabState();
        BaseTextStickerInputLayoutV3.TabState tabState2 = BaseTextStickerInputLayoutV3.TabState.TEMPLATE;
        if (tabState != tabState2) {
            ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).LJJIZ(tabState2, false, false);
            InterfaceC709600Rlj mTextStickerInputMobListener = ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getMTextStickerInputMobListener();
            if (mTextStickerInputMobListener != null) {
                Effect curEffect = ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getCurEffect();
                TextStickerInputLayoutV3.Template template = ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getTemplate();
                TrackExtKt$asTrackingContext$4 trackExtKt$asTrackingContext$4LJ = null;
                if (template != null && (categoryTabLayout = template.LJIILL) != null && (curSelectedTab = categoryTabLayout.getCurSelectedTab()) != null) {
                    obj = curSelectedTab.LIZ;
                } else {
                    obj = null;
                }
                if (obj instanceof EffectCategoryModel) {
                    effectCategoryModel = (EffectCategoryModel) obj;
                } else {
                    effectCategoryModel = null;
                }
                Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_text_template_used", String.valueOf(((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getTemplateUsed())));
                IEditDataDelegate editData = ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getEditData();
                if (editData != null) {
                    trackExtKt$asTrackingContext$4LJ = C0T61.LJ(editData);
                }
                mTextStickerInputMobListener.onTextTemplateEvent("click_text_template_entrance", curEffect, effectCategoryModel, mapMapOf, trackExtKt$asTrackingContext$4LJ);
            }
        } else if (((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getCurEffect() == null) {
            ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).LJJIZ(BaseTextStickerInputLayoutV3.TabState.STYLE, false, false);
        } else {
            ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).LJJIZ(BaseTextStickerInputLayoutV3.TabState.TEMPLATE_INPUT, false, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        Object obj;
        EffectCategoryModel effectCategoryModel;
        CategoryTabLayout categoryTabLayout;
        C1374850llw curSelectedTab;
        BaseTextStickerInputLayoutV3.TabState tabState = ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getTabState();
        BaseTextStickerInputLayoutV3.TabState tabState2 = BaseTextStickerInputLayoutV3.TabState.FONT;
        if (tabState != tabState2) {
            ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).LJJIZ(tabState2, false, false);
            InterfaceC709600Rlj mTextStickerInputMobListener = ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getMTextStickerInputMobListener();
            if (mTextStickerInputMobListener != null) {
                Effect curEffect = ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getCurEffect();
                TextStickerInputLayoutV3.Template template = ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getTemplate();
                TrackExtKt$asTrackingContext$4 trackExtKt$asTrackingContext$4LJ = null;
                if (template != null && (categoryTabLayout = template.LJIILL) != null && (curSelectedTab = categoryTabLayout.getCurSelectedTab()) != null) {
                    obj = curSelectedTab.LIZ;
                } else {
                    obj = null;
                }
                if (obj instanceof EffectCategoryModel) {
                    effectCategoryModel = (EffectCategoryModel) obj;
                } else {
                    effectCategoryModel = null;
                }
                Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_text_template_used", String.valueOf(((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getTemplateUsed())));
                IEditDataDelegate editData = ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getEditData();
                if (editData != null) {
                    trackExtKt$asTrackingContext$4LJ = C0T61.LJ(editData);
                }
                mTextStickerInputMobListener.onTextTemplateEvent("click_text_font_entrance", curEffect, effectCategoryModel, mapMapOf, trackExtKt$asTrackingContext$4LJ);
            }
        } else if (((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).getCurEffect() == null) {
            ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).LJJIZ(BaseTextStickerInputLayoutV3.TabState.STYLE, false, false);
        } else {
            ((TextStickerInputLayoutV3) aLambdaS884S0100000_53.l0).LJJIZ(BaseTextStickerInputLayoutV3.TabState.TEMPLATE_INPUT, false, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$84(kotlin.jvm.internal.ALambdaS884S0100000_53 r5) {
        /*
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILivePhotoActionDescriptorProducer r0 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILivePhotoActionDescriptorProducer) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.LIZIZ()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            java.lang.String r1 = r0.getEnterMethod()
            java.lang.String r0 = "create_portrait_lora"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r3 = 0
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILivePhotoActionDescriptorProducer r0 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILivePhotoActionDescriptorProducer) r0
            X.1In7 r0 = r0.b
            X.1In3 r0 = r0.LIZJ()
            r0.LIZJ()
            java.lang.Object r2 = r5.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILivePhotoActionDescriptorProducer r2 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILivePhotoActionDescriptorProducer) r2
            X.0QfK r1 = r2.c
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILivePhotoActionDescriptorProducer.f13333m
            r0 = r0[r3]
            java.lang.Object r0 = r1.getValue(r2, r0)
            android.app.Activity r0 = (android.app.Activity) r0
            X.C0GO5.LIZIZ(r0)
        L39:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3c:
            java.lang.Object r2 = r5.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILivePhotoActionDescriptorProducer r2 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILivePhotoActionDescriptorProducer) r2
            X.0QfL r1 = r2.j
            kotlin.reflect.KProperty<java.lang.Object>[] r4 = com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILivePhotoActionDescriptorProducer.f13333m
            r0 = 4
            r0 = r4[r0]
            java.lang.Object r0 = r1.getValue(r2, r0)
            X.0GLq r0 = (X.InterfaceC418310GLq) r0
            r3 = 1
            if (r0 == 0) goto L64
            boolean r0 = r0.Y0()
            if (r0 != r3) goto L64
        L56:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILivePhotoActionDescriptorProducer r0 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILivePhotoActionDescriptorProducer) r0
            X.1In7 r0 = r0.b
            X.1In8 r0 = r0.LIZIZ()
            r0.LIZJ()
            goto L39
        L64:
            java.lang.Object r2 = r5.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILivePhotoActionDescriptorProducer r2 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILivePhotoActionDescriptorProducer) r2
            X.0QfL r1 = r2.k
            r0 = 5
            r0 = r4[r0]
            java.lang.Object r0 = r1.getValue(r2, r0)
            X.0TeT r0 = (X.InterfaceC756060TeT) r0
            if (r0 == 0) goto L7c
            boolean r0 = r0.Y0()
            if (r0 != r3) goto L7c
            goto L56
        L7c:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILivePhotoActionDescriptorProducer r0 = (com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.AILivePhotoActionDescriptorProducer) r0
            X.1In7 r0 = r0.b
            X.1In3 r0 = r0.LIZJ()
            r0.LIZJ()
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS884S0100000_53.invoke$84(kotlin.jvm.internal.ALambdaS884S0100000_53):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"mac_address\"}", JsonObject.class);
        JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"android_id_detection\"}", JsonObject.class);
        JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"contact_detection\"}", JsonObject.class);
        JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"tac_detecion\"}", JsonObject.class);
        JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"ssid_detection\"}", JsonObject.class);
        JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"bssid_detection\"}", JsonObject.class);
        JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"iccid_detection\"}", JsonObject.class);
        JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"imsi_detection\"}", JsonObject.class);
        JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"oaid_detection\"}", JsonObject.class);
        JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"station_detection\"}", JsonObject.class);
        JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"bluetooth_detection\"}", JsonObject.class);
        JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"storage_detection\"}", JsonObject.class);
        JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"applist_detection\"}", JsonObject.class);
        JsonObject jsonObject14 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"location_detection\"}", JsonObject.class);
        JsonObject jsonObject15 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"clipboard_detection\"}", JsonObject.class);
        Intrinsics.checkNotNull(jsonObject);
        Intrinsics.checkNotNull(jsonObject2);
        Intrinsics.checkNotNull(jsonObject3);
        Intrinsics.checkNotNull(jsonObject4);
        Intrinsics.checkNotNull(jsonObject5);
        Intrinsics.checkNotNull(jsonObject6);
        Intrinsics.checkNotNull(jsonObject7);
        Intrinsics.checkNotNull(jsonObject8);
        Intrinsics.checkNotNull(jsonObject9);
        Intrinsics.checkNotNull(jsonObject10);
        Intrinsics.checkNotNull(jsonObject11);
        Intrinsics.checkNotNull(jsonObject12);
        Intrinsics.checkNotNull(jsonObject13);
        Intrinsics.checkNotNull(jsonObject14);
        Intrinsics.checkNotNull(jsonObject15);
        return CollectionsKt__CollectionsKt.arrayListOf(new RuleHardCodeModel("MacAddress回传策略检测", jsonObject, "true", "MacAddress回传策略检测", AFLambdaS413S0000000_53.get$arr$(114)), new RuleHardCodeModel("AndroidID回传检测策略", jsonObject2, "true", "AndroidID回传检测策略", AFLambdaS413S0000000_53.get$arr$(115)), new RuleHardCodeModel("通讯录回传检测策略", jsonObject3, "true", "通讯录回传检测策略", AFLambdaS413S0000000_53.get$arr$(116)), new RuleHardCodeModel("TAC回传检测策略", jsonObject4, "true", "TAC回传检测策略", AFLambdaS413S0000000_53.get$arr$(117)), new RuleHardCodeModel("SSID回传检测策略", jsonObject5, "true", "SSID回传检测策略", AFLambdaS413S0000000_53.get$arr$(118)), new RuleHardCodeModel("BSSID回传检测策略", jsonObject6, "true", "BSSID回传检测策略", AFLambdaS413S0000000_53.get$arr$(119)), new RuleHardCodeModel("iccid回传检测策略", jsonObject7, "true", "iccid回传检测策略", AFLambdaS413S0000000_53.get$arr$(120)), new RuleHardCodeModel("IMSI回传检测策略", jsonObject8, "true", "IMSI回传检测策略", AFLambdaS413S0000000_53.get$arr$(BuildConfig.VERSION_CODE)), new RuleHardCodeModel("OAID回传检测策略", jsonObject9, "true", "OAID回传检测策略", AFLambdaS413S0000000_53.get$arr$(122)), new RuleHardCodeModel("基站回传检测策略", jsonObject10, "true", "基站回传检测策略", AFLambdaS413S0000000_53.get$arr$(108)), new RuleHardCodeModel("蓝牙回传检测策略", jsonObject11, "true", "蓝牙回传检测策略", AFLambdaS413S0000000_53.get$arr$(109)), new RuleHardCodeModel("存储空间回传检测", jsonObject12, "true", "存储空间回传检测", AFLambdaS413S0000000_53.get$arr$(110)), new RuleHardCodeModel("AppList回传检测策略", jsonObject13, "true", "AppList回传检测策略", AFLambdaS413S0000000_53.get$arr$(111)), new RuleHardCodeModel("地理位置回传检测策略", jsonObject14, "true", "地理位置回传检测策略", AFLambdaS413S0000000_53.get$arr$(112)), new RuleHardCodeModel("剪切板回传检测策略(数据维度)", jsonObject15, "true", "剪切板回传检测策略(数据维度)", AFLambdaS413S0000000_53.get$arr$(113)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"mac_address\"}", JsonObject.class);
        JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"android_id_detection\"}", JsonObject.class);
        JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"contact_detection\"}", JsonObject.class);
        JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"tac_detecion\"}", JsonObject.class);
        JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"ssid_detection\"}", JsonObject.class);
        JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"bssid_detection\"}", JsonObject.class);
        JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"iccid_detection\"}", JsonObject.class);
        JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"imsi_detection\"}", JsonObject.class);
        JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"oaid_detection\"}", JsonObject.class);
        JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"station_detection\"}", JsonObject.class);
        JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"bluetooth_detection\"}", JsonObject.class);
        JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"storage_detection\"}", JsonObject.class);
        JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"applist_detection\"}", JsonObject.class);
        JsonObject jsonObject14 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"location_detection\"}", JsonObject.class);
        JsonObject jsonObject15 = (JsonObject) GsonProtectorUtils.fromJson(((TransmissionDetectionRules) aLambdaS884S0100000_53.l0).LIZ, "{\"strategy\":\"clipboard_detection\"}", JsonObject.class);
        Intrinsics.checkNotNull(jsonObject);
        Intrinsics.checkNotNull(jsonObject2);
        Intrinsics.checkNotNull(jsonObject3);
        Intrinsics.checkNotNull(jsonObject4);
        Intrinsics.checkNotNull(jsonObject5);
        Intrinsics.checkNotNull(jsonObject6);
        Intrinsics.checkNotNull(jsonObject7);
        Intrinsics.checkNotNull(jsonObject8);
        Intrinsics.checkNotNull(jsonObject9);
        Intrinsics.checkNotNull(jsonObject10);
        Intrinsics.checkNotNull(jsonObject11);
        Intrinsics.checkNotNull(jsonObject12);
        Intrinsics.checkNotNull(jsonObject13);
        Intrinsics.checkNotNull(jsonObject14);
        Intrinsics.checkNotNull(jsonObject15);
        return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("strategyModel0", new RuleHardCodeModel("MacAddress回传策略检测", jsonObject, "true", "MacAddress回传策略检测", AFLambdaS413S0000000_53.get$arr$(129))), TuplesKt.to("strategyModel1", new RuleHardCodeModel("AndroidID回传检测策略", jsonObject2, "true", "AndroidID回传检测策略", AFLambdaS413S0000000_53.get$arr$(130))), TuplesKt.to("strategyModel2", new RuleHardCodeModel("通讯录回传检测策略", jsonObject3, "true", "通讯录回传检测策略", AFLambdaS413S0000000_53.get$arr$(131))), TuplesKt.to("strategyModel3", new RuleHardCodeModel("TAC回传检测策略", jsonObject4, "true", "TAC回传检测策略", AFLambdaS413S0000000_53.get$arr$(132))), TuplesKt.to("strategyModel4", new RuleHardCodeModel("SSID回传检测策略", jsonObject5, "true", "SSID回传检测策略", AFLambdaS413S0000000_53.get$arr$(133))), TuplesKt.to("strategyModel5", new RuleHardCodeModel("BSSID回传检测策略", jsonObject6, "true", "BSSID回传检测策略", AFLambdaS413S0000000_53.get$arr$(134))), TuplesKt.to("strategyModel6", new RuleHardCodeModel("iccid回传检测策略", jsonObject7, "true", "iccid回传检测策略", AFLambdaS413S0000000_53.get$arr$(135))), TuplesKt.to("strategyModel7", new RuleHardCodeModel("IMSI回传检测策略", jsonObject8, "true", "IMSI回传检测策略", AFLambdaS413S0000000_53.get$arr$(136))), TuplesKt.to("strategyModel8", new RuleHardCodeModel("OAID回传检测策略", jsonObject9, "true", "OAID回传检测策略", AFLambdaS413S0000000_53.get$arr$(137))), TuplesKt.to("strategyModel9", new RuleHardCodeModel("基站回传检测策略", jsonObject10, "true", "基站回传检测策略", AFLambdaS413S0000000_53.get$arr$(123))), TuplesKt.to("strategyModel10", new RuleHardCodeModel("蓝牙回传检测策略", jsonObject11, "true", "蓝牙回传检测策略", AFLambdaS413S0000000_53.get$arr$(124))), TuplesKt.to("strategyModel11", new RuleHardCodeModel("存储空间回传检测", jsonObject12, "true", "存储空间回传检测", AFLambdaS413S0000000_53.get$arr$(125))), TuplesKt.to("strategyModel12", new RuleHardCodeModel("AppList回传检测策略", jsonObject13, "true", "AppList回传检测策略", AFLambdaS413S0000000_53.get$arr$(126))), TuplesKt.to("strategyModel13", new RuleHardCodeModel("地理位置回传检测策略", jsonObject14, "true", "地理位置回传检测策略", AFLambdaS413S0000000_53.get$arr$(NitaOptAB.OPEN_ALL))), TuplesKt.to("strategyModel14", new RuleHardCodeModel("剪切板回传检测策略(数据维度)", jsonObject15, "true", "剪切板回传检测策略(数据维度)", AFLambdaS413S0000000_53.get$arr$(128))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS884S0100000_53 aLambdaS884S0100000_53) {
        if (EditPageBackBubbleLogicUnified.LIZ()) {
            InfiniExitStateDialogComponent infiniExitStateDialogComponent = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent2 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent3 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent4 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent5 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent6 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent7 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent8 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent9 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent10 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent11 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent12 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent13 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent14 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent15 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent16 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent17 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent18 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            InfiniExitStateDialogComponent infiniExitStateDialogComponent19 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1385860m3h[]{new IMAIGCDescriptorProducer(infiniExitStateDialogComponent.a, infiniExitStateDialogComponent.s0()), new AICreationLoadingActionDescriptorProducer(infiniExitStateDialogComponent2.a, infiniExitStateDialogComponent2.s0()), new AILivePhotoActionDescriptorProducer(infiniExitStateDialogComponent3.a, infiniExitStateDialogComponent3.s0()), new UnifyAIGCLoadingActionDescriptorProducer(infiniExitStateDialogComponent4.a, infiniExitStateDialogComponent4.s0()), new AILoraUgcInvalidKeywordsActionDescriptorProducer(infiniExitStateDialogComponent5.a, infiniExitStateDialogComponent5.s0()), new AICreationMobActionDescriptorProducer(infiniExitStateDialogComponent6.a, infiniExitStateDialogComponent6.s0()), new C2397911InC(infiniExitStateDialogComponent7.a, infiniExitStateDialogComponent7.s0()), new NativeTextExitActionDescriptorProducer(infiniExitStateDialogComponent8.a, infiniExitStateDialogComponent8.s0()), new MemoriesDescriptorProducer(infiniExitStateDialogComponent9.a, infiniExitStateDialogComponent9.s0()), new FlowControlActionDescriptorProducer(infiniExitStateDialogComponent10.a, infiniExitStateDialogComponent10.s0()), new CommerceActionDescriptorProducer(infiniExitStateDialogComponent11.a, infiniExitStateDialogComponent11.s0()), new UIConfigActionDescriptorProducer(infiniExitStateDialogComponent12.a, infiniExitStateDialogComponent12.s0()), new ShareToStoryExitActionDescriptorProducer(infiniExitStateDialogComponent13.a, infiniExitStateDialogComponent13.s0()), new SocialTextExitActionDescriptorProducer(infiniExitStateDialogComponent14.a, infiniExitStateDialogComponent14.s0()), new UploadExitActionDescriptorProducer(infiniExitStateDialogComponent15.a, infiniExitStateDialogComponent15.s0()), new C2397811In2(infiniExitStateDialogComponent16.a, infiniExitStateDialogComponent16.s0()), new C2397831In4(infiniExitStateDialogComponent17.a, infiniExitStateDialogComponent17.s0()), new C2397801In1(infiniExitStateDialogComponent18.a, infiniExitStateDialogComponent18.s0()), new FallbackExitActionDescriptorProducer(infiniExitStateDialogComponent19.a, infiniExitStateDialogComponent19.s0())});
        }
        InfiniExitStateDialogComponent infiniExitStateDialogComponent20 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        InfiniExitStateDialogComponent infiniExitStateDialogComponent21 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        InfiniExitStateDialogComponent infiniExitStateDialogComponent22 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        InfiniExitStateDialogComponent infiniExitStateDialogComponent23 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        InfiniExitStateDialogComponent infiniExitStateDialogComponent24 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        InfiniExitStateDialogComponent infiniExitStateDialogComponent25 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        InfiniExitStateDialogComponent infiniExitStateDialogComponent26 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        InfiniExitStateDialogComponent infiniExitStateDialogComponent27 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        InfiniExitStateDialogComponent infiniExitStateDialogComponent28 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        InfiniExitStateDialogComponent infiniExitStateDialogComponent29 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        InfiniExitStateDialogComponent infiniExitStateDialogComponent30 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        InfiniExitStateDialogComponent infiniExitStateDialogComponent31 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        InfiniExitStateDialogComponent infiniExitStateDialogComponent32 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        InfiniExitStateDialogComponent infiniExitStateDialogComponent33 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        InfiniExitStateDialogComponent infiniExitStateDialogComponent34 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        InfiniExitStateDialogComponent infiniExitStateDialogComponent35 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        InfiniExitStateDialogComponent infiniExitStateDialogComponent36 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        InfiniExitStateDialogComponent infiniExitStateDialogComponent37 = (InfiniExitStateDialogComponent) aLambdaS884S0100000_53.l0;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1385860m3h[]{new IMAIGCDescriptorProducer(infiniExitStateDialogComponent20.a, infiniExitStateDialogComponent20.s0()), new AICreationLoadingActionDescriptorProducer(infiniExitStateDialogComponent21.a, infiniExitStateDialogComponent21.s0()), new AILivePhotoActionDescriptorProducer(infiniExitStateDialogComponent22.a, infiniExitStateDialogComponent22.s0()), new UnifyAIGCLoadingActionDescriptorProducer(infiniExitStateDialogComponent23.a, infiniExitStateDialogComponent23.s0()), new AILoraUgcInvalidKeywordsActionDescriptorProducer(infiniExitStateDialogComponent24.a, infiniExitStateDialogComponent24.s0()), new AICreationMobActionDescriptorProducer(infiniExitStateDialogComponent25.a, infiniExitStateDialogComponent25.s0()), new C2397911InC(infiniExitStateDialogComponent26.a, infiniExitStateDialogComponent26.s0()), new MemoriesDescriptorProducer(infiniExitStateDialogComponent27.a, infiniExitStateDialogComponent27.s0()), new FlowControlActionDescriptorProducer(infiniExitStateDialogComponent28.a, infiniExitStateDialogComponent28.s0()), new CommerceActionDescriptorProducer(infiniExitStateDialogComponent29.a, infiniExitStateDialogComponent29.s0()), new UIConfigActionDescriptorProducer(infiniExitStateDialogComponent30.a, infiniExitStateDialogComponent30.s0()), new ShareToStoryExitActionDescriptorProducer(infiniExitStateDialogComponent31.a, infiniExitStateDialogComponent31.s0()), new SocialTextExitActionDescriptorProducer(infiniExitStateDialogComponent32.a, infiniExitStateDialogComponent32.s0()), new UploadExitActionDescriptorProducer(infiniExitStateDialogComponent33.a, infiniExitStateDialogComponent33.s0()), new C2397811In2(infiniExitStateDialogComponent34.a, infiniExitStateDialogComponent34.s0()), new C2397831In4(infiniExitStateDialogComponent35.a, infiniExitStateDialogComponent35.s0()), new C2397801In1(infiniExitStateDialogComponent36.a, infiniExitStateDialogComponent36.s0()), new FallbackExitActionDescriptorProducer(infiniExitStateDialogComponent37.a, infiniExitStateDialogComponent37.s0())});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(IncentiveChatGroupReceiveCellUI incentiveChatGroupReceiveCellUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = incentiveChatGroupReceiveCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(IncentiveChatGroupInviteViewHolder incentiveChatGroupInviteViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = incentiveChatGroupInviteViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(EditComposerSilentStickerParser editComposerSilentStickerParser, int i) {
        super(0);
        this.$t = i;
        this.l0 = editComposerSilentStickerParser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(FluentListView fluentListView, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(HomeSideBarImgHelper homeSideBarImgHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = homeSideBarImgHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(FluentScrollView fluentScrollView, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentScrollView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(FluentRadioGroup fluentRadioGroup, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentRadioGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS884S0100000_53(TransmissionDetectionRules transmissionDetectionRules, int i) {
        super(0);
        this.$t = i;
        this.l0 = transmissionDetectionRules;
    }
}
