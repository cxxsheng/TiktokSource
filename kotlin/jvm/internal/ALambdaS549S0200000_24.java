package kotlin.jvm.internal;

import X.AbstractC1035870cxC;
import X.AbstractC1069060doj;
import X.AbstractC1081750e9C;
import X.AbstractC1082920eB5;
import X.AbstractC1083370eBo;
import X.AbstractC20650215kX;
import X.C03B7;
import X.C03D0;
import X.C0G0D;
import X.C1034450cuu;
import X.C1037040cz5;
import X.C1037960d0Z;
import X.C1040310d4M;
import X.C1040510d4g;
import X.C1041470d6E;
import X.C1044620dBJ;
import X.C1050240dKN;
import X.C1052230dNa;
import X.C1052640dOF;
import X.C1053000dOp;
import X.C1055130dSG;
import X.C1055690dTA;
import X.C1063490dfk;
import X.C1064170dgq;
import X.C1064180dgr;
import X.C1064190dgs;
import X.C1065070diI;
import X.C1068800doJ;
import X.C1068830doM;
import X.C1068860doP;
import X.C1069070dok;
import X.C1070250dqe;
import X.C1071950dtO;
import X.C1072280dtv;
import X.C1072360du3;
import X.C1072380du5;
import X.C1072440duB;
import X.C1072450duC;
import X.C1073420dvl;
import X.C1073610dw4;
import X.C1078970e4i;
import X.C1081350e8Y;
import X.C1082510eAQ;
import X.C1082790eAs;
import X.C1088970eKq;
import X.C1089070eL0;
import X.C1089090eL2;
import X.C1090580eNR;
import X.C1090900eNx;
import X.C1090930eO0;
import X.C1091200eOR;
import X.C1091460eOr;
import X.C1092190eQ2;
import X.C1092510eQY;
import X.C1092520eQZ;
import X.C1226630hus;
import X.C12ZW;
import X.C1345490l0a;
import X.C14J8;
import X.C14JA;
import X.C15DJ;
import X.C1621630sBy;
import X.C1671290tU4;
import X.C16EO;
import X.C19VK;
import X.C2002107m4;
import X.C20651915ko;
import X.C21591719Vg;
import X.C21629519e6;
import X.C2301708tI;
import X.C2396821IlR;
import X.C511980Jvl;
import X.C512000Jvn;
import X.C689430QuI;
import X.C819830Vz8;
import X.C840780Wrp;
import X.C903920ZRj;
import X.C962650b36;
import X.InterfaceC1037010cz2;
import X.InterfaceC1038780d1t;
import X.InterfaceC1043230d94;
import X.InterfaceC1049000dIN;
import X.InterfaceC1051330dM8;
import X.InterfaceC1058160dX9;
import X.InterfaceC1064200dgt;
import X.InterfaceC1073430dvm;
import X.InterfaceC1073640dw7;
import X.InterfaceC1655406Tl;
import X.InterfaceC1992507kW;
import X.InterfaceC544340LGj;
import X.InterfaceC945000aad;
import Y.ACListenerS0S0600000_24;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS6S0500000_24;
import Y.AObjectS27S0301000_19;
import Y.AObjectS80S0200000_24;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.gamecp.business.commentlynx.FeedGameCommentCardPresenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.reply.CommentTrackNodeForSearch;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.PhotosPageFragment;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar.CmtEditPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.CommentListPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter2;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.comment.fragment.AdCommentFragmentAdapter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlaybackModeHelper;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ImageCommentComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive.InteractiveViewModel;
import com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioCommentPreviewModule2;
import com.ss.android.ugc.aweme.comment.audiocomment.keyboard.ToolsAudioIconEntity;
import com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.PublishPresenter;
import com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.VideoReplyPresenter;
import com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.editText.EditTextPresenterV2;
import com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.image.CommentInputBarImageModule;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListDataFetchHelper;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.action.DiggAction;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentLivePhotoPublishExp;
import com.ss.android.ugc.aweme.comment.experiment.CommentSinglePushGuideExperiment;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.multi.items.AudioMultiItem;
import com.ss.android.ugc.aweme.comment.model.ClickPublishParams;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentFoldTipsStruct;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedManager;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedPostManager;
import com.ss.android.ugc.aweme.comment.service.embed.DefaultCommentEmbedInputController;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.comment.ui.list.monitor.CommentPushGuideMonitor;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressDialogFragment;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListActionListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListLongPressAndShareListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnImageAndAvatarClickListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentVHHelper;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.DisplayCommentManager;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.PostCommentManager;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.bravo.InputControllerBravo;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.markpage.MarkDialogFragment;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.markpage.MarkDialogFullFragment;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.markpage.view.MarkDialogFragmentLynxView;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.view.StatusView;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.SearchHotSpotDiscussViewHolder;
import com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.mob.PostCommentMobEvent;
import com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.view.AutoLooperRecyclerView;
import com.ss.android.ugc.aweme.discover.discuss.comment.CommentJumpUtils;
import com.ss.android.ugc.aweme.discover.discuss.ui.content.DescPresenter;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.feed.pinch.experiment.PinchLargeFontExperiment;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPBlurBackgroundExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.impl.LongPressPanelFragmentImpl;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBgPlaySettingsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework.LPPBlurBackgroundModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMContactAdapter;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMShareView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.FeedActivityButtonResourcePresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedVideoAbstractPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.BaseFeedVideoAbstractPresenter;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.hotspot.discuss.adapter.HotSpotDiscussAdapter;
import com.ss.android.ugc.aweme.hotspot.discuss.view.HotSpotDiscussView;
import com.ss.android.ugc.aweme.hotspot.discuss.view.discuss.HotSpotDiscussOriginDiscussViewHolder;
import com.ss.android.ugc.aweme.im.sdk.share.panel.FriendItemHolder;
import com.ss.android.ugc.aweme.im.sdk.share.panel.adapter.v2.viewholder.SharePanelHeadViewHolder;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.IMShareChannelModel;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialFriendItemModel;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMShareFlowContact;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.pinch.experiment.JXPinchLayoutOpt;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchButtonBarGroupPresenter;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSlidesButtonBarPresenter;
import com.ss.android.ugc.aweme.qrcode.platform.QrErrorView;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ShareToDailyChannel;
import com.ss.android.ugc.aweme.search.DownGradeSearchService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog;
import com.ss.android.ugc.aweme.share.qrcode.loop.LoopItemModel;
import com.ss.android.ugc.aweme.share.qrcode.loop.LoopItemPresenter;
import com.ss.android.ugc.aweme.share.qrcode.loop.land.LoopItemLandModel;
import com.ss.android.ugc.aweme.share.qrcode.loop.land.LoopLandItemPresenter;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.sharefeed.dialog.core.ScrollPresenter;
import com.ss.android.ugc.aweme.sharefeed.dialog.sharepanelmodel.SocialEditPanelPresenter;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.DialogPanel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.social.at.BaseAtModule2;
import com.ss.android.ugc.aweme.social.at.utils.MentionHintHelper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.ImageFilterAnchorDetailPageModel;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class ALambdaS549S0200000_24 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C03B7 c03b7, C1068860doP c1068860doP, int i) {
        super(0);
        this.$t = i;
        this.l1 = c03b7;
        this.l0 = c1068860doP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C03B7 c03b7, CommentTrackNodeForSearch commentTrackNodeForSearch, int i) {
        super(0);
        this.$t = i;
        this.l0 = c03b7;
        this.l1 = commentTrackNodeForSearch;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C03B7 c03b7, PhotosPageFragment photosPageFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = c03b7;
        this.l1 = photosPageFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C03B7 c03b7, FastCommentPresenter2 fastCommentPresenter2, int i) {
        super(0);
        this.$t = i;
        this.l0 = c03b7;
        this.l1 = fastCommentPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C03B7 c03b7, FastCommentPresenter fastCommentPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c03b7;
        this.l1 = fastCommentPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C03B7 c03b7, CommentEmbedManager commentEmbedManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = c03b7;
        this.l1 = commentEmbedManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C03B7 c03b7, DisplayCommentManager displayCommentManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = c03b7;
        this.l1 = displayCommentManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C03B7 c03b7, InputControllerBravo inputControllerBravo, int i) {
        super(0);
        this.$t = i;
        this.l0 = c03b7;
        this.l1 = inputControllerBravo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C03B7 c03b7, CommentJumpUtils.CommentTrackNode commentTrackNode, int i) {
        super(0);
        this.$t = i;
        this.l0 = c03b7;
        this.l1 = commentTrackNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(AbstractC1035870cxC abstractC1035870cxC, Integer num, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractC1035870cxC;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C1037960d0Z c1037960d0Z, C1037040cz5 c1037040cz5, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1037960d0Z;
        this.l1 = c1037040cz5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C1040510d4g c1040510d4g, Comment comment, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1040510d4g;
        this.l0 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C1050240dKN c1050240dKN, Comment comment, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1050240dKN;
        this.l0 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C1055130dSG c1055130dSG, EditTextPresenterV2 editTextPresenterV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1055130dSG;
        this.l1 = editTextPresenterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C1055690dTA c1055690dTA, AudioCommentPreviewModule2 audioCommentPreviewModule2, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1055690dTA;
        this.l1 = audioCommentPreviewModule2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C1064190dgs c1064190dgs, C1064180dgr c1064180dgr, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1064190dgs;
        this.l0 = c1064180dgr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C1070250dqe c1070250dqe, SharePanelModel sharePanelModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1070250dqe;
        this.l0 = sharePanelModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(AbstractC1081750e9C abstractC1081750e9C, IMContact iMContact, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractC1081750e9C;
        this.l0 = iMContact;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS549S0200000_24(C1082510eAQ c1082510eAQ, C1082510eAQ c1082510eAQ2, List<IMShareChannelModel> list) {
        super(0);
        this.$t = list;
        this.l1 = c1082510eAQ;
        this.l0 = c1082510eAQ2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C1082790eAs c1082790eAs, SimpleDraweeView simpleDraweeView, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1082790eAs;
        this.l1 = simpleDraweeView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(AbstractC1083370eBo abstractC1083370eBo, View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC1083370eBo;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C1090900eNx c1090900eNx, LongPressPanelParams longPressPanelParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1090900eNx;
        this.l0 = longPressPanelParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C1226630hus c1226630hus, C03B7 c03b7, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1226630hus;
        this.l0 = c03b7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C21591719Vg c21591719Vg, UrlModel urlModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = c21591719Vg;
        this.l0 = urlModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(View view, Bitmap bitmap, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(View view, FeedGameCommentCardPresenter feedGameCommentCardPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = feedGameCommentCardPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(View view, HotSpotDiscussOriginDiscussViewHolder hotSpotDiscussOriginDiscussViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = hotSpotDiscussOriginDiscussViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(View view, SharePanelHeadViewHolder sharePanelHeadViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = sharePanelHeadViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(View view, com.ss.android.ugc.aweme.im.sdk.share.panel.viewholder.SharePanelHeadViewHolder sharePanelHeadViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = sharePanelHeadViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(View view, PinchButtonBarGroupPresenter pinchButtonBarGroupPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = pinchButtonBarGroupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(CommentListPresenter commentListPresenter, C03B7 c03b7, int i) {
        super(0);
        this.$t = i;
        this.l1 = commentListPresenter;
        this.l0 = c03b7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(ImageCommentComponent imageCommentComponent, Comment comment, int i) {
        super(0);
        this.$t = i;
        this.l1 = imageCommentComponent;
        this.l0 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(InteractiveViewModel interactiveViewModel, C1040310d4M c1040310d4M, int i) {
        super(0);
        this.$t = i;
        this.l1 = interactiveViewModel;
        this.l0 = c1040310d4M;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(PublishPresenter publishPresenter, ClickPublishParams clickPublishParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = publishPresenter;
        this.l0 = clickPublishParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(CommentInputBarImageModule commentInputBarImageModule, ImageModel imageModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = commentInputBarImageModule;
        this.l0 = imageModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(DiggAction diggAction, C1041470d6E c1041470d6E, int i) {
        super(0);
        this.$t = i;
        this.l1 = diggAction;
        this.l0 = c1041470d6E;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS549S0200000_24(AudioMultiItem audioMultiItem, AudioMultiItem audioMultiItem2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = audioMultiItem;
        this.l0 = audioMultiItem2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(Comment comment, CommentListActionListener commentListActionListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = comment;
        this.l1 = commentListActionListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(Comment comment, CommentListOnImageAndAvatarClickListener commentListOnImageAndAvatarClickListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = comment;
        this.l1 = commentListOnImageAndAvatarClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(CommentEmbedPostManager commentEmbedPostManager, Comment comment, int i) {
        super(0);
        this.$t = i;
        this.l1 = commentEmbedPostManager;
        this.l0 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(CommentPushGuideMonitor commentPushGuideMonitor, CommentListFragment commentListFragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = commentPushGuideMonitor;
        this.l0 = commentListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(CommentLongPressDialogFragment commentLongPressDialogFragment, DialogPanel dialogPanel, int i) {
        super(0);
        this.$t = i;
        this.l1 = commentLongPressDialogFragment;
        this.l0 = dialogPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(CommentListLongPressAndShareListener commentListLongPressAndShareListener, Comment comment, int i) {
        super(0);
        this.$t = i;
        this.l1 = commentListLongPressAndShareListener;
        this.l0 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(DisplayCommentManager displayCommentManager, Comment comment, int i) {
        super(0);
        this.$t = i;
        this.l1 = displayCommentManager;
        this.l0 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(PostCommentManager postCommentManager, Comment comment, int i) {
        super(0);
        this.$t = i;
        this.l1 = postCommentManager;
        this.l0 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(MarkDialogFragment markDialogFragment, StatusView statusView, int i) {
        super(0);
        this.$t = i;
        this.l1 = markDialogFragment;
        this.l0 = statusView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(StatusView statusView, MarkDialogFullFragment markDialogFullFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = statusView;
        this.l1 = markDialogFullFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(DescPresenter descPresenter, Comment comment, int i) {
        super(0);
        this.$t = i;
        this.l1 = descPresenter;
        this.l0 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(LongPressPanelFragmentImpl longPressPanelFragmentImpl, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = longPressPanelFragmentImpl;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(LPPBgPlaySettingsModule lPPBgPlaySettingsModule, Ref.BooleanRef booleanRef, int i) {
        super(0);
        this.$t = i;
        this.l1 = lPPBgPlaySettingsModule;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(LPPBlurBackgroundModule lPPBlurBackgroundModule, LongPressPanelParams longPressPanelParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = lPPBlurBackgroundModule;
        this.l0 = longPressPanelParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(LongPressPanelIMShareView longPressPanelIMShareView, LongPressPanelIMContactAdapter longPressPanelIMContactAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = longPressPanelIMShareView;
        this.l1 = longPressPanelIMContactAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(VideoItemParams videoItemParams, BottomBarInfo bottomBarInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoItemParams;
        this.l0 = bottomBarInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedActivityButtonResourcePresenter;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(FeedVideoAbstractPresenter feedVideoAbstractPresenter, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedVideoAbstractPresenter;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(BaseFeedVideoAbstractPresenter baseFeedVideoAbstractPresenter, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseFeedVideoAbstractPresenter;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(HotSpotDiscussView hotSpotDiscussView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = hotSpotDiscussView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(FriendItemHolder friendItemHolder, QContext qContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = friendItemHolder;
        this.l0 = qContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(Query query, Query query2, int i) {
        super(0);
        this.$t = i;
        this.l0 = query;
        this.l1 = query2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(ShareToDailyChannel shareToDailyChannel, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = shareToDailyChannel;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(BottomSheetDeleteDialog bottomSheetDeleteDialog, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = bottomSheetDeleteDialog;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(LoopItemPresenter loopItemPresenter, QModel qModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = loopItemPresenter;
        this.l0 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(LoopLandItemPresenter loopLandItemPresenter, QModel qModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = loopLandItemPresenter;
        this.l0 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(ScrollPresenter scrollPresenter, SharePanelModel sharePanelModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = scrollPresenter;
        this.l0 = sharePanelModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(BaseAtModule2 baseAtModule2, C1055690dTA c1055690dTA, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseAtModule2;
        this.l0 = c1055690dTA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(ImageFilterAnchorDetailPageModel imageFilterAnchorDetailPageModel, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = imageFilterAnchorDetailPageModel;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(Object obj, BtmItem btmItem, int i) {
        super(0);
        this.$t = i;
        this.l1 = obj;
        this.l0 = btmItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(Runnable runnable, CommentListPresenter commentListPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = runnable;
        this.l1 = commentListPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS549S0200000_24(Pair pair, Pair<CommentFoldTipsStruct, ? extends InterfaceC1043230d94> pair2, CommentListDataFetchHelper commentListDataFetchHelper) {
        super(0);
        this.$t = commentListDataFetchHelper;
        this.l0 = pair;
        this.l1 = pair2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(Function0 function0, ComponentActivity componentActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = function0;
        this.l1 = componentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS549S0200000_24(Function0 function0, Function0<Unit> function02, BottomSheetDeleteDialog bottomSheetDeleteDialog) {
        super(0);
        this.$t = bottomSheetDeleteDialog;
        this.l0 = function0;
        this.l1 = function02;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((PublishPresenter) aLambdaS549S0200000_24.l1).X31((ClickPublishParams) aLambdaS549S0200000_24.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        final C1055130dSG c1055130dSG = (C1055130dSG) aLambdaS549S0200000_24.l0;
        final VideoReplyPresenter videoReplyPresenter = (VideoReplyPresenter) aLambdaS549S0200000_24.l1;
        return new InterfaceC544340LGj() { // from class: X.0dSR
            @Override // X.InterfaceC544340LGj
            public final void beforeInterceptor(String eventName) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
            }

            @Override // X.InterfaceC544340LGj
            public final void interceptor(String eventName, Map paramsMap) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
                if (Intrinsics.areEqual(eventName, "enter_video_shoot_page")) {
                    Object obj = paramsMap.get("enter_method");
                    if (Intrinsics.areEqual(obj, "comment_press") || Intrinsics.areEqual(obj, "comment_click")) {
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1056030dTi(c1055130dSG.getEventType()));
                        if (TypeIntrinsics.isMutableMap(paramsMap)) {
                            videoReplyPresenter.getClass();
                            C03B7 c03b7LIZ = C03BC.LIZ(eventName, null, listListOf);
                            if (c03b7LIZ != null) {
                                for (Map.Entry entry : ((LinkedHashMap) C1067440dm7.LIZJ(c03b7LIZ, new ArrayList())).entrySet()) {
                                    String str = (String) entry.getKey();
                                    Object value = entry.getValue();
                                    if (str.length() > 0 && value != null && (!paramsMap.containsKey(str) || C11IU.LIZ(eventName, str))) {
                                        paramsMap.put(str, value.toString());
                                    }
                                }
                            }
                        }
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        return new AObjectS80S0200000_24((C1055130dSG) aLambdaS549S0200000_24.l0, (EditTextPresenterV2) aLambdaS549S0200000_24.l1, 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((DiggAction) aLambdaS549S0200000_24.l1).LJIILJJIL((C1041470d6E) aLambdaS549S0200000_24.l0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((C1050240dKN) aLambdaS549S0200000_24.l1).LIZ((Comment) aLambdaS549S0200000_24.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((C1050240dKN) aLambdaS549S0200000_24.l1).LIZ((Comment) aLambdaS549S0200000_24.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((DisplayCommentManager) aLambdaS549S0200000_24.l1).LJI((Comment) aLambdaS549S0200000_24.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((DisplayCommentManager) aLambdaS549S0200000_24.l1).LJI((Comment) aLambdaS549S0200000_24.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((PostCommentManager) aLambdaS549S0200000_24.l1).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((DescPresenter) aLambdaS549S0200000_24.l1).V((Comment) aLambdaS549S0200000_24.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        return super/*com.bytedance.dux.panel.DuxBasicPanelFragment*/.onCreateDialog((Bundle) aLambdaS549S0200000_24.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        return super/*com.bytedance.dux.panel.DuxBasicPanelFragment*/.onCreateDialog((Bundle) aLambdaS549S0200000_24.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((ScrollPresenter) aLambdaS549S0200000_24.l1).U(0, (SharePanelModel) aLambdaS549S0200000_24.l0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterPageCallback page=");
        sb.append(aLambdaS549S0200000_24.l1);
        sb.append(" btmItem=");
        sb.append((BtmItem) aLambdaS549S0200000_24.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ThreadUtils.runOnUiThread((Runnable) aLambdaS549S0200000_24.l0);
        ((CommentListPresenter) aLambdaS549S0200000_24.l1).l = (Runnable) aLambdaS549S0200000_24.l0;
        return Unit.INSTANCE;
    }

    public static final Object invoke$100(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        Bundle bundle = new Bundle();
        ImageFilterAnchorDetailPageModel imageFilterAnchorDetailPageModel = (ImageFilterAnchorDetailPageModel) aLambdaS549S0200000_24.l1;
        Aweme aweme = (Aweme) aLambdaS549S0200000_24.l0;
        bundle.putSerializable("filter_detail_info", imageFilterAnchorDetailPageModel);
        bundle.putSerializable("aweme", aweme);
        return bundle;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        C1068800doJ.LIZJ((C03B7) aLambdaS549S0200000_24.l0, "graphic_detail_enter_method", ((FastCommentPresenter) aLambdaS549S0200000_24.l1).LJJJIL().y, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        C1068800doJ.LIZJ((C03B7) aLambdaS549S0200000_24.l0, "graphic_detail_enter_method", ((FastCommentPresenter2) aLambdaS549S0200000_24.l1).LJJJIL().y, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((C03B7) aLambdaS549S0200000_24.l0).LIZJ(((AdCommentFragmentAdapter) aLambdaS549S0200000_24.l1).n, "comment_board_tab_name", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        final C14J8 c14j8 = new C14J8(((C1055690dTA) aLambdaS549S0200000_24.l0).b);
        final AudioCommentPreviewModule2 audioCommentPreviewModule2 = (AudioCommentPreviewModule2) aLambdaS549S0200000_24.l1;
        final C1055690dTA c1055690dTA = (C1055690dTA) aLambdaS549S0200000_24.l0;
        c14j8.b = new C14JA() { // from class: X.0dfu
            @Override // X.C14JA
            public final void LIZ() {
                if (c14j8.LJI()) {
                    FragmentActivity fragmentActivity = c1055690dTA.b;
                    if ((fragmentActivity instanceof FragmentActivity) && fragmentActivity != null) {
                        C1063530dfo.LJ(fragmentActivity, new C1063660dg1("input_preview", "loss_focus"));
                    }
                }
            }

            @Override // X.C14JA
            public final void LIZIZ(boolean z) {
                if (c14j8.LJII()) {
                    AudioCommentPreviewModule2.LJJIJ(audioCommentPreviewModule2, false, true, false, z, 4);
                    if (!z) {
                        C1063530dfo.LIZJ(new C1063640dfz(null, "input_preview", "loss_focus"));
                    }
                }
            }
        };
        return c14j8;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        CreationExtras creationExtras;
        Function0 function0 = (Function0) aLambdaS549S0200000_24.l0;
        if (function0 == null || (creationExtras = (CreationExtras) function0.invoke()) == null) {
            CreationExtras defaultViewModelCreationExtras = ((ComponentActivity) aLambdaS549S0200000_24.l1).getDefaultViewModelCreationExtras();
            Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
        return creationExtras;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        final CommentInputBarImageModule commentInputBarImageModule = (CommentInputBarImageModule) aLambdaS549S0200000_24.l1;
        final ImageModel imageModel = (ImageModel) aLambdaS549S0200000_24.l0;
        ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.0dML
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                commentInputBarImageModule.LJJIIJ(imageModel);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        C1068800doJ.LIZ((C03B7) aLambdaS549S0200000_24.l0, "enter_method", ((CommentEmbedManager) aLambdaS549S0200000_24.l1).LJIIIIZZ, InterfaceC1992507kW.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        Comment comment = (Comment) aLambdaS549S0200000_24.l0;
        CommentListActionListener commentListActionListener = (CommentListActionListener) aLambdaS549S0200000_24.l1;
        Fragment fragment = commentListActionListener.b;
        FragmentActivity fragmentActivity = commentListActionListener.a;
        VideoCommentPageParam videoCommentPageParamLJJIIZ = commentListActionListener.LJJIIZ();
        CommentListActionListener commentListActionListener2 = (CommentListActionListener) aLambdaS549S0200000_24.l1;
        CommentVHHelper.LIZLLL(comment, fragment, fragmentActivity, videoCommentPageParamLJJIIZ, commentListActionListener2.e, commentListActionListener2.g);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        CommentListLongPressAndShareListener commentListLongPressAndShareListener = (CommentListLongPressAndShareListener) aLambdaS549S0200000_24.l1;
        CommentVHHelper.LIZLLL((Comment) aLambdaS549S0200000_24.l0, commentListLongPressAndShareListener.b, commentListLongPressAndShareListener.a, commentListLongPressAndShareListener.LJJIIZ(), commentListLongPressAndShareListener.f, commentListLongPressAndShareListener.c);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        CommentListLongPressAndShareListener commentListLongPressAndShareListener = (CommentListLongPressAndShareListener) aLambdaS549S0200000_24.l1;
        CommentVHHelper.LIZLLL((Comment) aLambdaS549S0200000_24.l0, commentListLongPressAndShareListener.b, commentListLongPressAndShareListener.a, commentListLongPressAndShareListener.LJJIIZ(), commentListLongPressAndShareListener.f, commentListLongPressAndShareListener.c);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        Comment comment = (Comment) aLambdaS549S0200000_24.l0;
        CommentListOnImageAndAvatarClickListener commentListOnImageAndAvatarClickListener = (CommentListOnImageAndAvatarClickListener) aLambdaS549S0200000_24.l1;
        Fragment fragment = commentListOnImageAndAvatarClickListener.b;
        FragmentActivity fragmentActivity = commentListOnImageAndAvatarClickListener.a;
        VideoCommentPageParam videoCommentPageParamLJJIJIIJIL = commentListOnImageAndAvatarClickListener.LJJIJIIJIL();
        CommentListOnImageAndAvatarClickListener commentListOnImageAndAvatarClickListener2 = (CommentListOnImageAndAvatarClickListener) aLambdaS549S0200000_24.l1;
        CommentVHHelper.LIZLLL(comment, fragment, fragmentActivity, videoCommentPageParamLJJIJIIJIL, commentListOnImageAndAvatarClickListener2.i, commentListOnImageAndAvatarClickListener2.e);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        CreationExtras creationExtras;
        Function0 function0 = (Function0) aLambdaS549S0200000_24.l0;
        if (function0 == null || (creationExtras = (CreationExtras) function0.invoke()) == null) {
            CreationExtras defaultViewModelCreationExtras = ((ComponentActivity) aLambdaS549S0200000_24.l1).getDefaultViewModelCreationExtras();
            Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
        return creationExtras;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        C1064190dgs c1064190dgs = (C1064190dgs) aLambdaS549S0200000_24.l1;
        c1064190dgs.LIZLLL = true;
        C1064170dgq.LIZ(c1064190dgs, (C1064180dgr) aLambdaS549S0200000_24.l0);
        InterfaceC1064200dgt interfaceC1064200dgt = ((C1064180dgr) aLambdaS549S0200000_24.l0).LJII;
        if (interfaceC1064200dgt != null) {
            interfaceC1064200dgt.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        C1064190dgs c1064190dgs = (C1064190dgs) aLambdaS549S0200000_24.l1;
        c1064190dgs.LIZLLL = false;
        C1064170dgq.LIZ(c1064190dgs, (C1064180dgr) aLambdaS549S0200000_24.l0);
        InterfaceC1064200dgt interfaceC1064200dgt = ((C1064180dgr) aLambdaS549S0200000_24.l0).LJII;
        if (interfaceC1064200dgt != null) {
            interfaceC1064200dgt.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        AbstractC1035870cxC abstractC1035870cxC = (AbstractC1035870cxC) aLambdaS549S0200000_24.l1;
        if (abstractC1035870cxC.c) {
            Integer num = (Integer) aLambdaS549S0200000_24.l0;
            Intrinsics.checkNotNull(num);
            abstractC1035870cxC.X(num.intValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((Query) aLambdaS549S0200000_24.l0).image(R.drawable.__res_0x7f0833a5);
        Query query = (Query) aLambdaS549S0200000_24.l1;
        query.text("动图");
        return query;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((Query) aLambdaS549S0200000_24.l0).image(R.drawable.__res_0x7f0833a4);
        Query query = (Query) aLambdaS549S0200000_24.l1;
        query.text("静图");
        return query;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        CreationExtras creationExtras;
        Function0 function0 = (Function0) aLambdaS549S0200000_24.l0;
        if (function0 == null || (creationExtras = (CreationExtras) function0.invoke()) == null) {
            CreationExtras defaultViewModelCreationExtras = ((ComponentActivity) aLambdaS549S0200000_24.l1).getDefaultViewModelCreationExtras();
            Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
        return creationExtras;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((StatusView) aLambdaS549S0200000_24.l0).setECStatus(0);
        MarkDialogFragmentLynxView markDialogFragmentLynxView = ((MarkDialogFullFragment) aLambdaS549S0200000_24.l1).markDialogFragmentLynxView;
        if (markDialogFragmentLynxView != null) {
            markDialogFragmentLynxView.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0dvr] */
    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        Context context = ((View) aLambdaS549S0200000_24.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final SearchHotSpotDiscussViewHolder searchHotSpotDiscussViewHolder = (SearchHotSpotDiscussViewHolder) aLambdaS549S0200000_24.l1;
        return new C1073420dvl(context, new InterfaceC1073430dvm() { // from class: X.0dvr
            @Override // X.InterfaceC1073430dvm
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1073430dvm
            public final void LIZ(Comment comment) {
                String strLIZIZ;
                C1073510dvu c1073510dvuLJIIIZ;
                String strLIZIZ2;
                C1073510dvu c1073510dvuLJIIIZ2;
                SearchHotSpotDiscussViewHolder searchHotSpotDiscussViewHolder2 = searchHotSpotDiscussViewHolder;
                AutoLooperRecyclerView autoLooperRecyclerView = searchHotSpotDiscussViewHolder2.i;
                String strLJFF = null;
                int[] iArrFindLastVisibleItemPositions = searchHotSpotDiscussViewHolder2.q.findLastVisibleItemPositions(null);
                Intrinsics.checkNotNullExpressionValue(iArrFindLastVisibleItemPositions, "findLastVisibleItemPositions(...)");
                int iLJIJJLI = autoLooperRecyclerView.LJIJJLI(iArrFindLastVisibleItemPositions);
                C1073380dvh c1073380dvh = searchHotSpotDiscussViewHolder2.p;
                if (c1073380dvh != null) {
                    Intrinsics.checkNotNullParameter(comment, "comment");
                    int i = iLJIJJLI + 1;
                    c1073380dvh.a.add(c1073380dvh.LLILL(i), comment);
                    c1073380dvh.notifyItemInserted(i);
                }
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LLJJJJJIL(searchHotSpotDiscussViewHolder2.h.getActivity());
                HashMap<String, ArrayList<Comment>> map = C1073490dvs.LIZ;
                C887790YlS c887790YlS = searchHotSpotDiscussViewHolder2.o;
                if (c887790YlS != null && (c1073510dvuLJIIIZ2 = c887790YlS.LJIIIZ()) != null) {
                    strLIZIZ = c1073510dvuLJIIIZ2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                ArrayList<Comment> arrayList = map.get(strLIZIZ);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(comment);
                C887790YlS c887790YlS2 = searchHotSpotDiscussViewHolder2.o;
                if (c887790YlS2 != null && (c1073510dvuLJIIIZ = c887790YlS2.LJIIIZ()) != null && (strLIZIZ2 = c1073510dvuLJIIIZ.LIZIZ()) != null) {
                    map.put(strLIZIZ2, arrayList);
                }
                PostCommentMobEvent postCommentMobEvent = new PostCommentMobEvent();
                ItemMobParam item = searchHotSpotDiscussViewHolder2.LJJJIL();
                Intrinsics.checkNotNullParameter(item, "item");
                postCommentMobEvent.LJJLIIIJL(item.LJIILLIIL);
                postCommentMobEvent.LJJZ(item.LJFF);
                postCommentMobEvent.LJJLIIIJ(item.LJIILJJIL);
                postCommentMobEvent.LJJLL(item.LJIIL);
                C887790YlS c887790YlS3 = searchHotSpotDiscussViewHolder2.o;
                if (c887790YlS3 != null) {
                    strLJFF = c887790YlS3.LJFF();
                }
                postCommentMobEvent.LJLI(strLJFF);
                postCommentMobEvent.LJJI("from_search_hotspot", ProfileManager.VERSION);
                postCommentMobEvent.post();
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((DescPresenter) aLambdaS549S0200000_24.l1).V((Comment) aLambdaS549S0200000_24.l0);
        Function1<? super String, Unit> function1 = ((DescPresenter) aLambdaS549S0200000_24.l1).f;
        if (function1 != null) {
            function1.invoke("click_show_more");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        CreationExtras creationExtras;
        Function0 function0 = (Function0) aLambdaS549S0200000_24.l0;
        if (function0 == null || (creationExtras = (CreationExtras) function0.invoke()) == null) {
            CreationExtras defaultViewModelCreationExtras = ((ComponentActivity) aLambdaS549S0200000_24.l1).getDefaultViewModelCreationExtras();
            Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
        return creationExtras;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        Activity activity = (Activity) aLambdaS549S0200000_24.l0;
        final View view = (View) aLambdaS549S0200000_24.l1;
        TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0e6j
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setVisibility(8);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        C1068800doJ.LIZJ((C03B7) aLambdaS549S0200000_24.l0, "graphic_detail_enter_method", ((PhotosPageFragment) aLambdaS549S0200000_24.l1).wV().y, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((C1092510eQY) ((AbstractC1083370eBo) aLambdaS549S0200000_24.l0)).b.LIZIZ((View) aLambdaS549S0200000_24.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((C1092520eQZ) ((AbstractC1083370eBo) aLambdaS549S0200000_24.l0)).b.LIZIZ((View) aLambdaS549S0200000_24.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((C1092510eQY) ((AbstractC1083370eBo) aLambdaS549S0200000_24.l0)).b.LIZIZ((View) aLambdaS549S0200000_24.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        View view = (View) aLambdaS549S0200000_24.l0;
        final SharePanelHeadViewHolder sharePanelHeadViewHolder = (SharePanelHeadViewHolder) aLambdaS549S0200000_24.l1;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0dpV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                sharePanelHeadViewHolder.s2();
                sharePanelHeadViewHolder.l2();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        return Boolean.valueOf(((C1082510eAQ) aLambdaS549S0200000_24.l1).LJI.addAll(0, (List) aLambdaS549S0200000_24.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        View view = (View) aLambdaS549S0200000_24.l0;
        final com.ss.android.ugc.aweme.im.sdk.share.panel.viewholder.SharePanelHeadViewHolder sharePanelHeadViewHolder = (com.ss.android.ugc.aweme.im.sdk.share.panel.viewholder.SharePanelHeadViewHolder) aLambdaS549S0200000_24.l1;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0e9c
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                sharePanelHeadViewHolder.v2();
                sharePanelHeadViewHolder.m2();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        CreationExtras creationExtras;
        Function0 function0 = (Function0) aLambdaS549S0200000_24.l0;
        if (function0 == null || (creationExtras = (CreationExtras) function0.invoke()) == null) {
            CreationExtras defaultViewModelCreationExtras = ((ComponentActivity) aLambdaS549S0200000_24.l1).getDefaultViewModelCreationExtras();
            Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
        return creationExtras;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        View view = (View) aLambdaS549S0200000_24.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((PinchButtonBarGroupPresenter) aLambdaS549S0200000_24.l1).l, R.id._4cz_res_0x7f0ac520);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return new C1071950dtO(view, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        C1068800doJ.LIZJ((C03B7) aLambdaS549S0200000_24.l0, "graphic_detail_enter_method", ((CmtEditPresenter) aLambdaS549S0200000_24.l1).LJJJJ().y, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        View view = (View) aLambdaS549S0200000_24.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((PinchButtonBarGroupPresenter) aLambdaS549S0200000_24.l1).l, R.id._4c0_res_0x7f0ac521);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return new C1072450duC(view, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((Function0) aLambdaS549S0200000_24.l0).invoke();
        ((BottomSheetDeleteDialog) aLambdaS549S0200000_24.l1).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        C1070250dqe c1070250dqe = (C1070250dqe) aLambdaS549S0200000_24.l1;
        SharePackage sharePackage = ((SharePanelModel) aLambdaS549S0200000_24.l0).LJIIJ().LJFF;
        c1070250dqe.getClass();
        SocialEditPanelPresenter.X(sharePackage, "create_group_fail", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        DefaultCommentEmbedInputController defaultCommentEmbedInputController = (DefaultCommentEmbedInputController) ((CommentEmbedPostManager) aLambdaS549S0200000_24.l1).LJI.getValue();
        Comment comment = (Comment) aLambdaS549S0200000_24.l0;
        defaultCommentEmbedInputController.getClass();
        Intrinsics.checkNotNullParameter(comment, "comment");
        ((InterfaceC1051330dM8) defaultCommentEmbedInputController.LIZLLL.getValue()).LIZIZ().LIZ(comment);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        CommentImageStruct commentImageStruct;
        List<CommentImageStruct> imageList;
        ViewStubDelegate<ConstraintLayout> viewStubDelegate = ((C1040510d4g) aLambdaS549S0200000_24.l1).k;
        if (viewStubDelegate != null) {
            viewStubDelegate.LJII(0);
        }
        C1040510d4g c1040510d4g = (C1040510d4g) aLambdaS549S0200000_24.l1;
        Comment comment = (Comment) aLambdaS549S0200000_24.l0;
        if (comment != null && (imageList = comment.getImageList()) != null) {
            commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList, 0);
        } else {
            commentImageStruct = null;
        }
        c1040510d4g.LJJIIJZLJL(comment, commentImageStruct);
        ((C1040510d4g) aLambdaS549S0200000_24.l1).LJJIJ((Comment) aLambdaS549S0200000_24.l0);
        ((C1040510d4g) aLambdaS549S0200000_24.l1).LJJIIZI((Comment) aLambdaS549S0200000_24.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(((View) aLambdaS549S0200000_24.l1).getContext().getResources(), (Bitmap) aLambdaS549S0200000_24.l0);
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        bitmapDrawable.setTileModeXY(tileMode, tileMode);
        ((View) aLambdaS549S0200000_24.l1).setBackground(bitmapDrawable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        Long l = null;
        ((C03B7) aLambdaS549S0200000_24.l0).LIZJ("comment_product_tab", "product_scene", false, "default");
        C03B7 c03b7 = (C03B7) aLambdaS549S0200000_24.l0;
        PostCommentManager postCommentManager = ((DisplayCommentManager) aLambdaS549S0200000_24.l1).LIZJ;
        Long l2 = null;
        if (postCommentManager != null) {
            l = postCommentManager.e;
        }
        c03b7.LIZJ(l, "product_id", false, "default");
        C03B7 c03b72 = (C03B7) aLambdaS549S0200000_24.l0;
        PostCommentManager postCommentManager2 = ((DisplayCommentManager) aLambdaS549S0200000_24.l1).LIZJ;
        if (postCommentManager2 != null) {
            l2 = postCommentManager2.d;
        }
        c03b72.LIZJ(l2, "product_comment_id", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        Long l = null;
        ((C03B7) aLambdaS549S0200000_24.l0).LIZJ("comment_product_tab", "product_scene", false, "default");
        C03B7 c03b7 = (C03B7) aLambdaS549S0200000_24.l0;
        PostCommentManager postCommentManager = ((DisplayCommentManager) aLambdaS549S0200000_24.l1).LIZJ;
        Long l2 = null;
        if (postCommentManager != null) {
            l = postCommentManager.e;
        }
        c03b7.LIZJ(l, "product_id", false, "default");
        C03B7 c03b72 = (C03B7) aLambdaS549S0200000_24.l0;
        PostCommentManager postCommentManager2 = ((DisplayCommentManager) aLambdaS549S0200000_24.l1).LIZJ;
        if (postCommentManager2 != null) {
            l2 = postCommentManager2.d;
        }
        c03b72.LIZJ(l2, "product_comment_id", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((C03B7) aLambdaS549S0200000_24.l0).LIZJ("comment_product_tab", "product_scene", false, "default");
        ((C03B7) aLambdaS549S0200000_24.l0).LIZJ(((InputControllerBravo) aLambdaS549S0200000_24.l1).LIZ.e, "product_id", false, "default");
        ((C03B7) aLambdaS549S0200000_24.l0).LIZJ(((InputControllerBravo) aLambdaS549S0200000_24.l1).LIZ.d, "product_comment_id", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        MarkDialogFragmentLynxView markDialogFragmentLynxView = ((MarkDialogFragment) aLambdaS549S0200000_24.l1).markDialogFragmentLynxView;
        if (markDialogFragmentLynxView != null) {
            markDialogFragmentLynxView.setVisibility(0);
        }
        ((StatusView) aLambdaS549S0200000_24.l0).setECStatus(0);
        MarkDialogFragmentLynxView markDialogFragmentLynxView2 = ((MarkDialogFragment) aLambdaS549S0200000_24.l1).markDialogFragmentLynxView;
        if (markDialogFragmentLynxView2 != null) {
            markDialogFragmentLynxView2.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        DescPresenter descPresenter = (DescPresenter) aLambdaS549S0200000_24.l1;
        Comment comment = (Comment) aLambdaS549S0200000_24.l0;
        if (descPresenter.c != null) {
            CommentViewHolderParam commentViewHolderParam = comment.getCommentViewHolderParam();
            if (commentViewHolderParam != null) {
                commentViewHolderParam.setFolded(Boolean.TRUE);
                commentViewHolderParam.setOnSpanClick(new ALambdaS549S0200000_24(descPresenter, comment, 57));
            }
            descPresenter.X(comment);
        }
        Function1<? super String, Unit> function1 = ((DescPresenter) aLambdaS549S0200000_24.l1).f;
        if (function1 != null) {
            function1.invoke("click_text");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        DescPresenter descPresenter = (DescPresenter) aLambdaS549S0200000_24.l1;
        Comment comment = (Comment) aLambdaS549S0200000_24.l0;
        if (descPresenter.c != null) {
            CommentViewHolderParam commentViewHolderParam = comment.getCommentViewHolderParam();
            if (commentViewHolderParam != null) {
                commentViewHolderParam.setFolded(Boolean.TRUE);
                commentViewHolderParam.setOnSpanClick(new ALambdaS549S0200000_24(descPresenter, comment, 57));
            }
            descPresenter.X(comment);
        }
        Function1<? super String, Unit> function1 = ((DescPresenter) aLambdaS549S0200000_24.l1).f;
        if (function1 != null) {
            function1.invoke("click_text");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        boolean z;
        List<String> list = C819830Vz8.LIZ;
        Aweme aweme = ((VideoItemParams) aLambdaS549S0200000_24.l1).getAweme();
        String str = ((BottomBarInfo) aLambdaS549S0200000_24.l0).id;
        if (C21629519e6.LJJIJL(aweme) && str != null && !C819830Vz8.LIZ.contains(str)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        Context context = ((LongPressPanelFragmentImpl) aLambdaS549S0200000_24.l1).getContext();
        if (context != null) {
            LongPressPanelFragmentImpl longPressPanelFragmentImpl = (LongPressPanelFragmentImpl) aLambdaS549S0200000_24.l1;
            Dialog dialogLJIIZILJ = PadCustomViewServiceImpl.LIZIZ().LJIIZILJ(longPressPanelFragmentImpl, context, 0, new ALambdaS549S0200000_24(longPressPanelFragmentImpl, (Bundle) aLambdaS549S0200000_24.l0, 63));
            if (dialogLJIIZILJ != null) {
                return dialogLJIIZILJ;
            }
        }
        return super/*com.bytedance.dux.panel.DuxBasicPanelFragment*/.onCreateDialog((Bundle) aLambdaS549S0200000_24.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        LongPressPanelParams longPressPanelParamsLJIL = ((C1090900eNx) aLambdaS549S0200000_24.l1).a.LJIL();
        String strLJFF = C1090930eO0.LJFF(((C1090900eNx) aLambdaS549S0200000_24.l1).a);
        LongPressPanelAbsModule longPressPanelAbsModule = ((C1090900eNx) aLambdaS549S0200000_24.l1).a;
        C1072280dtv.LIZIZ(longPressPanelParamsLJIL, strLJFF, null, longPressPanelAbsModule.LJIIZILJ(longPressPanelAbsModule.LJIL()), null, 20);
        ((LongPressPanelParams) aLambdaS549S0200000_24.l0).p = C1090580eNR.LIZIZ(((C1090900eNx) aLambdaS549S0200000_24.l1).a.LJJ());
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        LongPressPanelParams longPressPanelParamsLJIL = ((C1090900eNx) aLambdaS549S0200000_24.l1).a.LJIL();
        String strLJFF = C1090930eO0.LJFF(((C1090900eNx) aLambdaS549S0200000_24.l1).a);
        LongPressPanelAbsModule longPressPanelAbsModule = ((C1090900eNx) aLambdaS549S0200000_24.l1).a;
        C1072280dtv.LIZIZ(longPressPanelParamsLJIL, strLJFF, null, longPressPanelAbsModule.LJIIZILJ(longPressPanelAbsModule.LJIL()), null, 20);
        ((LongPressPanelParams) aLambdaS549S0200000_24.l0).p = C1090580eNR.LIZIZ(((C1090900eNx) aLambdaS549S0200000_24.l1).a.LJJ());
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        SocialIMViewModel socialIMViewModelLJ;
        MutableLiveData<List<IMContact>> mutableLiveData;
        List<IMContact> value;
        boolean z = false;
        if (1 == ((LongPressPanelIMShareView) aLambdaS549S0200000_24.l0).getViewType() && (socialIMViewModelLJ = ((LongPressPanelIMContactAdapter) aLambdaS549S0200000_24.l1).b.LIZIZ.LJ()) != null && (mutableLiveData = socialIMViewModelLJ.e) != null && (value = mutableLiveData.getValue()) != null && value.isEmpty()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        C19VK.LIZLLL(0, ((FeedVideoAbstractPresenter) aLambdaS549S0200000_24.l1).getQContext().context(), (Aweme) aLambdaS549S0200000_24.l0, null, ((FeedVideoAbstractPresenter) aLambdaS549S0200000_24.l1).h, "auto_click_search_abstract", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        C19VK.LIZLLL(0, ((BaseFeedVideoAbstractPresenter) aLambdaS549S0200000_24.l1).getQContext().context(), (Aweme) aLambdaS549S0200000_24.l0, null, ((BaseFeedVideoAbstractPresenter) aLambdaS549S0200000_24.l1).h, "auto_click_search_abstract", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        AObjectS27S0301000_19 aObjectS27S0301000_19;
        if (!((Fragment) aLambdaS549S0200000_24.l0).isDetached() && ((Fragment) aLambdaS549S0200000_24.l0).isAdded() && (aObjectS27S0301000_19 = ((BaseFeedVideoAbstractPresenter) aLambdaS549S0200000_24.l1).w) != null) {
            Fragment fragment = (Fragment) aLambdaS549S0200000_24.l0;
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LLLFF(fragment.getActivity(), aObjectS27S0301000_19);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0dw9] */
    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        Aweme awemeAl1 = ((HotSpotDiscussView) aLambdaS549S0200000_24.l1).k;
        if (awemeAl1 == null) {
            Activity activity = ViewUtils.getActivity((Context) aLambdaS549S0200000_24.l0);
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            awemeAl1 = C2002107m4.al1((FragmentActivity) activity);
        }
        Intrinsics.checkNotNull(awemeAl1);
        final Context context = (Context) aLambdaS549S0200000_24.l0;
        final HotSpotDiscussView hotSpotDiscussView = (HotSpotDiscussView) aLambdaS549S0200000_24.l1;
        return new C1073610dw4(awemeAl1, context, new InterfaceC1073640dw7() { // from class: X.0dw9
            @Override // X.InterfaceC1073640dw7
            public final void LIZIZ() {
                HotSpotDiscussView hotSpotDiscussView2 = hotSpotDiscussView;
                if (hotSpotDiscussView2.s == 0) {
                    hotSpotDiscussView2.l = false;
                    hotSpotDiscussView2.LJII();
                }
            }

            @Override // X.InterfaceC1073640dw7
            public final void LIZ(Comment comment) {
                String word;
                String enterFrom;
                String sentenceId;
                HotSpotDiscussView hotSpotDiscussView2 = hotSpotDiscussView;
                Context context2 = context;
                int iFindLastVisibleItemPosition = hotSpotDiscussView2.getMLayoutManager().findLastVisibleItemPosition();
                hotSpotDiscussView2.getMLayoutManager().findViewByPosition(iFindLastVisibleItemPosition);
                final HotSpotDiscussAdapter mDiscussAdapter = hotSpotDiscussView2.getMDiscussAdapter();
                if (mDiscussAdapter != null) {
                    int i = hotSpotDiscussView2.s;
                    Intrinsics.checkNotNullParameter(comment, "comment");
                    int size = 0;
                    if (i == 0) {
                        List<? extends Comment> list = mDiscussAdapter.c;
                        if (list != null && list.size() == mDiscussAdapter.d.size()) {
                            List<? extends Comment> list2 = mDiscussAdapter.c;
                            Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type java.util.ArrayList<com.ss.android.ugc.aweme.comment.model.Comment>");
                            ((ArrayList) list2).add(mDiscussAdapter.d.size(), comment);
                            TimonTransmit.android_view_View_post(mDiscussAdapter.a, new Runnable() { // from class: X.0dwA
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    mDiscussAdapter.LLLLIL();
                                }
                            });
                        } else {
                            List<? extends Comment> list3 = mDiscussAdapter.c;
                            Intrinsics.checkNotNull(list3, "null cannot be cast to non-null type java.util.ArrayList<com.ss.android.ugc.aweme.comment.model.Comment>");
                            ((ArrayList) list3).add(mDiscussAdapter.d.size(), comment);
                        }
                    } else {
                        List<? extends Comment> list4 = mDiscussAdapter.c;
                        if (list4 != null) {
                            size = list4.size();
                        }
                        if (iFindLastVisibleItemPosition > size) {
                            iFindLastVisibleItemPosition--;
                        }
                        List<? extends Comment> list5 = mDiscussAdapter.c;
                        Intrinsics.checkNotNull(list5, "null cannot be cast to non-null type java.util.ArrayList<com.ss.android.ugc.aweme.comment.model.Comment>");
                        ((ArrayList) list5).add(iFindLastVisibleItemPosition, comment);
                        mDiscussAdapter.d.add(iFindLastVisibleItemPosition, comment);
                        int i2 = iFindLastVisibleItemPosition + 1;
                        mDiscussAdapter.notifyItemInserted(i2);
                        mDiscussAdapter.a.getMCommentListView().scrollToPosition(i2);
                    }
                }
                HotSpotParam hotSpotParam = hotSpotDiscussView2.getHotSpotParam();
                HotSearchItem hotSearchItem = hotSpotDiscussView2.getHotSearchItem();
                String previousPage = null;
                if (hotSearchItem != null) {
                    word = hotSearchItem.getWord();
                } else {
                    word = null;
                }
                String strLJIJ = C1044620dBJ.LJIJ(comment);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (hotSpotParam != null) {
                    enterFrom = hotSpotParam.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                if (hotSpotParam != null) {
                    previousPage = hotSpotParam.getPreviousPage();
                }
                eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
                eventMapBuilderNewBuilder.appendParam("trending_topic", word);
                eventMapBuilderNewBuilder.appendParam("is_comment_card", ProfileManager.VERSION);
                eventMapBuilderNewBuilder.appendParam("parent_comment_id", strLJIJ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("post_comment", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussMobHelper", "com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussMobHelper", "sendPostComment", "(Lcom/ss/android/ugc/aweme/search/model/HotSpotParam;Ljava/lang/String;ZLjava/lang/String;)V", "0");
                CommentService.LIZ.getClass();
                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                Activity activity2 = ViewUtils.getActivity(context2);
                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                commentServiceLLLL.LLJJJJJIL((FragmentActivity) activity2);
                HashMap<String, ArrayList<Comment>> mapLLIFFJFJJ = ((ISearchService) ServiceManagerExt.getOrDefault((Class<DownGradeSearchService>) ISearchService.class, new DownGradeSearchService())).LLIFFJFJJ();
                HotSearchItem hotSearchItem2 = hotSpotDiscussView2.getHotSearchItem();
                if (hotSearchItem2 == null || (sentenceId = hotSearchItem2.getSentenceId()) == null) {
                    sentenceId = "";
                }
                ArrayList<Comment> arrayList = mapLLIFFJFJJ.get(sentenceId);
                if (arrayList != null) {
                    arrayList.add(comment);
                }
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS549S0200000_24.l0, R.id._1y4_res_0x7f0ab5b3);
        double d = ((HotSpotDiscussOriginDiscussViewHolder) aLambdaS549S0200000_24.l1).i;
        int i = HotSpotDiscussOriginDiscussViewHolder.q;
        int i2 = HotSpotDiscussOriginDiscussViewHolder.q;
        textView.setMaxWidth((int) (d - i2));
        textView.setMinWidth((int) (((HotSpotDiscussOriginDiscussViewHolder) aLambdaS549S0200000_24.l1).h - i2));
        return textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((C03B7) aLambdaS549S0200000_24.l1).LIZJ("graphic_minidetail", "from_page", false, "default");
        String searchParams = ((C1068860doP) aLambdaS549S0200000_24.l0).LIZ.getSearchParams();
        if (searchParams != null) {
            ((C03B7) aLambdaS549S0200000_24.l1).LIZJ(searchParams, "search_params", false, "default");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        List<IMContact> listZk1;
        C1034450cuu c1034450cuu = ((AbstractC1081750e9C) aLambdaS549S0200000_24.l1).b;
        boolean z = false;
        if (c1034450cuu == null || (listZk1 = c1034450cuu.Zk1()) == null || listZk1.size() <= 0) {
            IMContact iMContact = (IMContact) aLambdaS549S0200000_24.l0;
            if ((iMContact instanceof IMUser) || (iMContact instanceof IMConversation) || (iMContact instanceof IMShareFlowContact)) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        if (C2396821IlR.LIZIZ.LJIILIIL()) {
            final View view = (View) aLambdaS549S0200000_24.l0;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((PinchButtonBarGroupPresenter) aLambdaS549S0200000_24.l1).l, R.id.ykm);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            final ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            return new PinchSlidesButtonBarPresenter(view, viewGroup) { // from class: X.0dtL
                public final ViewGroup A;

                @Override // com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSlidesButtonBarPresenter, X.InterfaceC1072480duF
                public final void LJI() {
                }

                @Override // com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSlidesButtonBarPresenter
                public final int LJIJI() {
                    return R.layout.__res_0x7f0d10af;
                }

                @Override // com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSlidesButtonBarPresenter
                public final void LJIL() {
                }

                @Override // com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSlidesButtonBarPresenter
                public final void LJIIZILJ() {
                    ViewGroup.LayoutParams layoutParams;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    ViewGroup.LayoutParams layoutParams2;
                    if (PinchLargeFontExperiment.LIZ()) {
                        FrameLayout frameLayout = this.l;
                        if (frameLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.c_x_res_0x7f0a19ab)) != null && (layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
                            float f = 23;
                            layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.ntg);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams()) != null) {
                            float f2 = 23;
                            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                        View view2 = this.z;
                        if (view2 != null) {
                            view2.requestLayout();
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(view, viewGroup);
                    Intrinsics.checkNotNullParameter(view, "rootView");
                    Intrinsics.checkNotNullParameter(viewGroup, "parentView");
                    this.A = viewGroup;
                }
            };
        }
        View view2 = (View) aLambdaS549S0200000_24.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((PinchButtonBarGroupPresenter) aLambdaS549S0200000_24.l1).l, R.id.ykm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        return new PinchSlidesButtonBarPresenter(view2, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ((BottomSheetDeleteDialog) aLambdaS549S0200000_24.l1).privacyPresenter.sendRequest(C16EO.LIZIZ((Aweme) aLambdaS549S0200000_24.l0), 2, null, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        Context context;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = ((View) aLambdaS549S0200000_24.l0).animate();
        if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null) {
            View containerView = ((FeedGameCommentCardPresenter) aLambdaS549S0200000_24.l1).getContainerView();
            if (containerView != null) {
                context = containerView.getContext();
            } else {
                context = null;
            }
            ViewPropertyAnimator viewPropertyAnimatorTranslationX = viewPropertyAnimatorAlpha.translationX(-UIUtils.dip2Px(context, 294.0f));
            if (viewPropertyAnimatorTranslationX != null && (duration = viewPropertyAnimatorTranslationX.setDuration(250L)) != null) {
                duration.start();
            }
        }
        FeedGameCommentCardPresenter feedGameCommentCardPresenter = (FeedGameCommentCardPresenter) aLambdaS549S0200000_24.l1;
        feedGameCommentCardPresenter.getQuery().LJJ(new ALambdaS137S0110000_24(feedGameCommentCardPresenter, true, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(((CommentListPresenter) aLambdaS549S0200000_24.l1).k);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c03161.d129676", pageFinderVia);
        if (mapCreateReportParams != null) {
            C03B7 c03b7 = (C03B7) aLambdaS549S0200000_24.l0;
            for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                c03b7.LIZJ(entry.getValue(), entry.getKey(), false, "default");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        Comment comment;
        View viewLIZJ;
        FoldableViewComponent foldableViewComponent;
        List<CommentImageStruct> imageList;
        CommentItemViewState commentItemViewState;
        C1037960d0Z c1037960d0Z = (C1037960d0Z) ((ImageCommentComponent) aLambdaS549S0200000_24.l1).LIZLLL;
        CommentImageStruct commentImageStruct = null;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        if (Intrinsics.areEqual(comment, (Comment) aLambdaS549S0200000_24.l0)) {
            ViewStubDelegate<ConstraintLayout> viewStubDelegate = ((ImageCommentComponent) aLambdaS549S0200000_24.l1).LJIILLIIL;
            if (viewStubDelegate != null) {
                viewStubDelegate.LJII(0);
            }
            ImageCommentComponent imageCommentComponent = (ImageCommentComponent) aLambdaS549S0200000_24.l1;
            Comment comment2 = (Comment) aLambdaS549S0200000_24.l0;
            if (comment2 != null && (imageList = comment2.getImageList()) != null) {
                commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList, 0);
            }
            imageCommentComponent.LJJIIJZLJL(comment2, commentImageStruct);
            ViewStubDelegate<ConstraintLayout> viewStubDelegate2 = ((ImageCommentComponent) aLambdaS549S0200000_24.l1).LJIILLIIL;
            if (viewStubDelegate2 != null && (viewLIZJ = viewStubDelegate2.LIZJ()) != null && (foldableViewComponent = (FoldableViewComponent) ((ImageCommentComponent) aLambdaS549S0200000_24.l1).LJIIIIZZ(FoldableViewComponent.class)) != null) {
                foldableViewComponent.LJJ(viewLIZJ);
            }
            ((ImageCommentComponent) aLambdaS549S0200000_24.l1).LJJIJIL((Comment) aLambdaS549S0200000_24.l0);
            ((ImageCommentComponent) aLambdaS549S0200000_24.l1).LJJIJIIJIL((Comment) aLambdaS549S0200000_24.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        InterfaceC1038780d1t interfaceC1038780d1t;
        InterfaceC1037010cz2 interfaceC1037010cz2;
        InterfaceC1058160dX9 interfaceC1058160dX9;
        InterfaceC1049000dIN interfaceC1049000dIN;
        InputContent inputContentLJI = ((C1055690dTA) aLambdaS549S0200000_24.l0).LJI();
        if (inputContentLJI != null) {
            inputContentLJI.LIZ();
        }
        Fragment fragment = ((C1055690dTA) aLambdaS549S0200000_24.l0).e;
        if (fragment != null && (interfaceC1049000dIN = (InterfaceC1049000dIN) C840780Wrp.LIZ(InterfaceC1049000dIN.class, fragment)) != null) {
            interfaceC1049000dIN.Sx0();
        }
        Fragment fragment2 = ((C1055690dTA) aLambdaS549S0200000_24.l0).e;
        if (fragment2 != null && (interfaceC1058160dX9 = (InterfaceC1058160dX9) C840780Wrp.LIZ(InterfaceC1058160dX9.class, fragment2)) != null) {
            interfaceC1058160dX9.clearInput();
        }
        Fragment fragment3 = ((C1055690dTA) aLambdaS549S0200000_24.l0).e;
        if (fragment3 != null && (interfaceC1037010cz2 = (InterfaceC1037010cz2) C840780Wrp.LIZ(InterfaceC1037010cz2.class, fragment3)) != null) {
            interfaceC1037010cz2.mI0();
        }
        ToolsAudioIconEntity toolsAudioIconEntity = (ToolsAudioIconEntity) aLambdaS549S0200000_24.l1;
        C1055690dTA c1055690dTA = (C1055690dTA) aLambdaS549S0200000_24.l0;
        toolsAudioIconEntity.getClass();
        ToolsAudioIconEntity.LJIIIIZZ(c1055690dTA);
        Fragment fragment4 = ((C1055690dTA) aLambdaS549S0200000_24.l0).e;
        if (fragment4 != null && (interfaceC1038780d1t = (InterfaceC1038780d1t) C840780Wrp.LIZ(InterfaceC1038780d1t.class, fragment4)) != null) {
            interfaceC1038780d1t.jp(true);
        }
        C1055690dTA c1055690dTA2 = (C1055690dTA) aLambdaS549S0200000_24.l0;
        C1063490dfk.LJFF(c1055690dTA2.d, c1055690dTA2.q);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        long jLongValue;
        C1052230dNa.LIZJ("tryPublishComment: remove limit live photo");
        InputContent inputContent = ((PublishPresenter) aLambdaS549S0200000_24.l1).c.u;
        if (inputContent != null) {
            int iLIZ = CommentLivePhotoPublishExp.LIZ();
            List<ImageModel> list = inputContent.LJFF;
            if (list != null) {
                for (ImageModel imageModel : list) {
                    Long liveDuration = imageModel.getLiveDuration();
                    if (liveDuration != null) {
                        jLongValue = liveDuration.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (jLongValue > iLIZ) {
                        imageModel.setLiveVideo(null);
                        imageModel.setLiveProgress(null);
                        imageModel.setLiveDuration(null);
                    }
                }
            }
        }
        ((PublishPresenter) aLambdaS549S0200000_24.l1).X31((ClickPublishParams) aLambdaS549S0200000_24.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        InterfaceC1038780d1t interfaceC1038780d1t;
        InterfaceC1037010cz2 interfaceC1037010cz2;
        InterfaceC1058160dX9 interfaceC1058160dX9;
        InterfaceC1049000dIN interfaceC1049000dIN;
        InputContent inputContentNa = ((AudioMultiItem) aLambdaS549S0200000_24.l1).LIZ.Na();
        if (inputContentNa != null) {
            inputContentNa.LIZ();
        }
        Fragment fragmentJd = ((AudioMultiItem) aLambdaS549S0200000_24.l1).LIZ.Jd();
        if (fragmentJd != null && (interfaceC1049000dIN = (InterfaceC1049000dIN) C840780Wrp.LIZ(InterfaceC1049000dIN.class, fragmentJd)) != null) {
            interfaceC1049000dIN.Sx0();
        }
        Fragment fragmentJd2 = ((AudioMultiItem) aLambdaS549S0200000_24.l1).LIZ.Jd();
        if (fragmentJd2 != null && (interfaceC1058160dX9 = (InterfaceC1058160dX9) C840780Wrp.LIZ(InterfaceC1058160dX9.class, fragmentJd2)) != null) {
            interfaceC1058160dX9.clearInput();
        }
        Fragment fragmentJd3 = ((AudioMultiItem) aLambdaS549S0200000_24.l1).LIZ.Jd();
        if (fragmentJd3 != null && (interfaceC1037010cz2 = (InterfaceC1037010cz2) C840780Wrp.LIZ(InterfaceC1037010cz2.class, fragmentJd3)) != null) {
            interfaceC1037010cz2.mI0();
        }
        Fragment fragmentJd4 = ((AudioMultiItem) aLambdaS549S0200000_24.l1).LIZ.Jd();
        if (fragmentJd4 != null && (interfaceC1038780d1t = (InterfaceC1038780d1t) C840780Wrp.LIZ(InterfaceC1038780d1t.class, fragmentJd4)) != null) {
            interfaceC1038780d1t.jp(true);
        }
        ((Function0) aLambdaS549S0200000_24.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        String rhapRetrieverNames;
        if (((Aweme) aLambdaS549S0200000_24.l0).getExtraInfoModel() != null) {
            C03B7 c03b7 = (C03B7) aLambdaS549S0200000_24.l1;
            ExtraInfoModel extraInfoModel = ((Aweme) aLambdaS549S0200000_24.l0).getExtraInfoModel();
            String gRecallReason = null;
            if (extraInfoModel != null) {
                rhapRetrieverNames = extraInfoModel.getRhapRetrieverNames();
            } else {
                rhapRetrieverNames = null;
            }
            c03b7.LIZJ(rhapRetrieverNames, "rhap_retriever_names", false, "default");
            C03B7 c03b72 = (C03B7) aLambdaS549S0200000_24.l1;
            ExtraInfoModel extraInfoModel2 = ((Aweme) aLambdaS549S0200000_24.l0).getExtraInfoModel();
            if (extraInfoModel2 != null) {
                gRecallReason = extraInfoModel2.getGRecallReason();
            }
            c03b72.LIZJ(gRecallReason, "g_recall_reason", false, "default");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iDp2px;
        View view = ((FeedActivityButtonResourcePresenter) aLambdaS549S0200000_24.l1).L;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (C1078970e4i.LIZ(((FeedActivityButtonResourcePresenter) aLambdaS549S0200000_24.l1).LJJIJLIJ())) {
                Lazy lazy = UtilsKt.LIZ;
                iDp2px = UnitUtils.dp2px(4);
            } else {
                Lazy lazy2 = UtilsKt.LIZ;
                iDp2px = UnitUtils.dp2px(2);
            }
            marginLayoutParams.bottomMargin = iDp2px;
        }
        ((FeedActivityButtonResourcePresenter) aLambdaS549S0200000_24.l1).LJJJJLI(true);
        ((View) aLambdaS549S0200000_24.l0).requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        SmartCircleImageView smartCircleImageView = (SmartCircleImageView) ((C21591719Vg) aLambdaS549S0200000_24.l1).getQuery().LJIIJ(R.id.nt6).LJJIJL();
        if (smartCircleImageView != null) {
            UrlModel urlModel = (UrlModel) aLambdaS549S0200000_24.l0;
            C21591719Vg c21591719Vg = (C21591719Vg) aLambdaS549S0200000_24.l1;
            FrescoHelper.LIZJ(smartCircleImageView, urlModel);
            Context context = smartCircleImageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            smartCircleImageView.setPlaceholderImage(C12ZW.LIZJ(context, R.drawable.ic_img_signin_defaultavatar));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartCircleImageView, new ACListenerS16S0200000_2(smartCircleImageView, c21591719Vg, 553));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        if (C2396821IlR.LIZIZ.LJIILIIL()) {
            View view = (View) aLambdaS549S0200000_24.l0;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((PinchButtonBarGroupPresenter) aLambdaS549S0200000_24.l1).l, R.id._4cz_res_0x7f0ac520);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            return new C1072380du5(view, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        if (JXPinchLayoutOpt.LIZ()) {
            View view2 = (View) aLambdaS549S0200000_24.l0;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((PinchButtonBarGroupPresenter) aLambdaS549S0200000_24.l1).l, R.id._4cz_res_0x7f0ac520);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            return new C1072440duB(view2, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        View view3 = (View) aLambdaS549S0200000_24.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((PinchButtonBarGroupPresenter) aLambdaS549S0200000_24.l1).l, R.id._4cz_res_0x7f0ac520);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        return new C1072360du3(view3, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        Object objCreateFailure;
        Context context = (Context) aLambdaS549S0200000_24.l0;
        final ShareToDailyChannel shareToDailyChannel = (ShareToDailyChannel) aLambdaS549S0200000_24.l1;
        try {
            C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
            DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE;
            InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.0eSD
                @Override // X.InterfaceC1655406Tl
                public final void LIZ() {
                    shareToDailyChannel.e.set(true);
                }
            };
            c1345490l0a.getClass();
            objCreateFailure = C1345490l0a.LIZIZ(context, cancelType, interfaceC1655406Tl);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.re.dou.sha.imp.cha1.ShareToDailyChannel$loadingDialogShow$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        DoubleBallLoadingDialog doubleBallLoadingDialog = (DoubleBallLoadingDialog) objCreateFailure;
        if (doubleBallLoadingDialog != null) {
            doubleBallLoadingDialog.setMessage(C1621630sBy.LJJIII(R.string.__res_0x7f111aec));
        }
        ((ShareToDailyChannel) aLambdaS549S0200000_24.l1).c = doubleBallLoadingDialog;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1226630hus c1226630hus = (C1226630hus) aLambdaS549S0200000_24.l1;
        C1068830doM.LIZ(eventMapBuilderNewBuilder, c1226630hus.c, c1226630hus.b, "a1128.b94652");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C03B7 c03b7 = (C03B7) aLambdaS549S0200000_24.l0;
        for (Map.Entry<String, String> entry : mapBuilder.entrySet()) {
            String key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            C1068800doJ.LIZJ(c03b7, key, entry.getValue(), "default");
        }
        C1068800doJ.LIZJ((C03B7) aLambdaS549S0200000_24.l0, "page_name", "long_graphic", "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        int inputMaxWordCount;
        MentionHintHelper mentionHintHelper = new MentionHintHelper();
        BaseAtModule2 baseAtModule2 = (BaseAtModule2) aLambdaS549S0200000_24.l1;
        C1055690dTA c1055690dTA = (C1055690dTA) aLambdaS549S0200000_24.l0;
        mentionHintHelper.LIZLLL = baseAtModule2.LJJIZ();
        CommentRoot<?> commentRoot = c1055690dTA.d;
        if (commentRoot != null) {
            commentRoot.LIZIZ();
        }
        InputFunctionConfig inputFunctionConfig = c1055690dTA.A;
        if (inputFunctionConfig != null) {
            inputMaxWordCount = inputFunctionConfig.getInputMaxWordCount();
        } else {
            inputMaxWordCount = -1;
        }
        mentionHintHelper.LIZIZ = C1052640dOF.LIZ(false, inputMaxWordCount, c1055690dTA.LJIIIIZZ());
        mentionHintHelper.LJII = baseAtModule2.LJJ().getString(R.string.__res_0x7f1109b5);
        CommentColorMode commentColorMode = c1055690dTA.g;
        Intrinsics.checkNotNullParameter(commentColorMode, "<set-?>");
        mentionHintHelper.LJIIIIZZ = commentColorMode;
        return mentionHintHelper;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        CommentItemViewState commentItemViewState;
        View viewLIZJ;
        FoldableViewComponent foldableViewComponent;
        View viewLIZJ2;
        View viewLIZJ3;
        CommentItemViewState commentItemViewState2 = ((C1037960d0Z) aLambdaS549S0200000_24.l0).LIZ;
        C1037960d0Z c1037960d0Z = (C1037960d0Z) ((C1037040cz5) aLambdaS549S0200000_24.l1).LIZLLL;
        if (c1037960d0Z != null) {
            commentItemViewState = c1037960d0Z.LIZ;
        } else {
            commentItemViewState = null;
        }
        if (Intrinsics.areEqual(commentItemViewState2, commentItemViewState)) {
            ViewStubDelegate<LinearLayout> viewStubDelegate = ((C1037040cz5) aLambdaS549S0200000_24.l1).LJII;
            if (viewStubDelegate != null && (viewLIZJ3 = viewStubDelegate.LIZJ()) != null) {
                C1044620dBJ.LJJJJZI(viewLIZJ3, null, null, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null);
            }
            ViewStubDelegate<LinearLayout> viewStubDelegate2 = ((C1037040cz5) aLambdaS549S0200000_24.l1).LJII;
            if (viewStubDelegate2 != null && (viewLIZJ2 = viewStubDelegate2.LIZJ()) != null) {
                C1044620dBJ.LJJJJZI(viewLIZJ2, null, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null);
            }
            ViewStubDelegate<LinearLayout> viewStubDelegate3 = ((C1037040cz5) aLambdaS549S0200000_24.l1).LJII;
            if (viewStubDelegate3 != null) {
                viewStubDelegate3.LJII(0);
            }
            ViewStubDelegate<LinearLayout> viewStubDelegate4 = ((C1037040cz5) aLambdaS549S0200000_24.l1).LJII;
            if (viewStubDelegate4 != null && (viewLIZJ = viewStubDelegate4.LIZJ()) != null && (foldableViewComponent = (FoldableViewComponent) ((C1037040cz5) aLambdaS549S0200000_24.l1).LJIIIIZZ(FoldableViewComponent.class)) != null) {
                foldableViewComponent.LJJ(viewLIZJ);
            }
            ((C1037040cz5) aLambdaS549S0200000_24.l1).LJJ();
            ((C1037040cz5) aLambdaS549S0200000_24.l1).LJJI();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$25(kotlin.jvm.internal.ALambdaS549S0200000_24 r8) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS549S0200000_24.invoke$25(kotlin.jvm.internal.ALambdaS549S0200000_24):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        String string;
        String string2;
        String string3;
        String string4;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        C03B7 c03b7 = (C03B7) aLambdaS549S0200000_24.l0;
        Map<String, ? extends Object> map = ((CommentTrackNodeForSearch) aLambdaS549S0200000_24.l1).a;
        String string5 = null;
        if (map != null && (obj5 = map.get("search_params")) != null) {
            string = obj5.toString();
        } else {
            string = null;
        }
        c03b7.LIZJ(string, "search_params", false, "default");
        C03B7 c03b72 = (C03B7) aLambdaS549S0200000_24.l0;
        Map<String, ? extends Object> map2 = ((CommentTrackNodeForSearch) aLambdaS549S0200000_24.l1).a;
        if (map2 != null && (obj4 = map2.get("hotspot_params")) != null) {
            string2 = obj4.toString();
        } else {
            string2 = null;
        }
        c03b72.LIZJ(string2, "hotspot_params", false, "default");
        C03B7 c03b73 = (C03B7) aLambdaS549S0200000_24.l0;
        Map<String, ? extends Object> map3 = ((CommentTrackNodeForSearch) aLambdaS549S0200000_24.l1).a;
        if (map3 != null && (obj3 = map3.get(MiPushMessage.KEY_TOPIC)) != null) {
            string3 = obj3.toString();
        } else {
            string3 = null;
        }
        c03b73.LIZJ(string3, MiPushMessage.KEY_TOPIC, false, "default");
        C03B7 c03b74 = (C03B7) aLambdaS549S0200000_24.l0;
        Map<String, ? extends Object> map4 = ((CommentTrackNodeForSearch) aLambdaS549S0200000_24.l1).a;
        if (map4 != null && (obj2 = map4.get("impr_id")) != null) {
            string4 = obj2.toString();
        } else {
            string4 = null;
        }
        c03b74.LIZJ(string4, "impr_id", false, "default");
        C03B7 c03b75 = (C03B7) aLambdaS549S0200000_24.l0;
        Map<String, ? extends Object> map5 = ((CommentTrackNodeForSearch) aLambdaS549S0200000_24.l1).a;
        if (map5 != null && (obj = map5.get("log_pb")) != null) {
            string5 = obj.toString();
        }
        c03b75.LIZJ(string5, "log_pb", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS549S0200000_24 aLambdaS549S0200000_24) throws JSONException {
        CommentPushGuideMonitor commentPushGuideMonitor = (CommentPushGuideMonitor) aLambdaS549S0200000_24.l1;
        CommentListFragment commentListFragment = (CommentListFragment) aLambdaS549S0200000_24.l0;
        commentPushGuideMonitor.getClass();
        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        PermissionScene permissionScene = PermissionScene.SCENE_BROWSER_COMMENT_LIST;
        iPushApiCreateIPushApibyMonsterPlugin.registerPitayaPushPermissionGuideTriggerListener(permissionScene, new C15DJ(commentListFragment));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", permissionScene.getScene());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("event_type", permissionScene.getScene());
            jSONObject.put("single_scene", "rec_push");
            if (CommentSinglePushGuideExperiment.LIZ().LIZIZ() == 2) {
                jSONObject.put("open_all_scene", ProfileManager.VERSION);
            }
            jSONObject.put("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("browse_comment_notify", jSONObject, "com.ss.android.ugc.aweme.comment.ui.list.monitor.CommentPushGuideMonitor", "com.ss.android.ugc.aweme.comment.ui.list.monitor.CommentPushGuideMonitor", "reportCommentStayEvent", "()V", "0");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.lis.mon.CommentPushGuideMonitor", "rcom1sta9e", "org/json/JSONException", ProfileManager.VERSION);
            C1053000dOp.LJ("reportStayEvent: e=" + e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        C1069070dok model;
        SocialIMViewModel socialIMViewModel;
        MutableLiveData<List<IMContact>> mutableLiveData;
        List<IMContact> value;
        SocialIMViewModel socialIMViewModel2;
        SocialIMViewModel socialIMViewModel3;
        MutableLiveData<Boolean> mutableLiveData2;
        if (C962650b36.LIZ() && (model = ((CommentLongPressDialogFragment) aLambdaS549S0200000_24.l1).getModel()) != null && (socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(model, SocialIMViewModel.class, null)) != null && (mutableLiveData = socialIMViewModel.e) != null && (value = mutableLiveData.getValue()) != null && value.size() > 0) {
            C1069070dok model2 = ((CommentLongPressDialogFragment) aLambdaS549S0200000_24.l1).getModel();
            if (model2 != null && (socialIMViewModel3 = (SocialIMViewModel) C1065070diI.LIZ(model2, SocialIMViewModel.class, null)) != null && (mutableLiveData2 = socialIMViewModel3.f12338m) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
                KeyboardUtils.dismissKeyboard(((DialogPanel) aLambdaS549S0200000_24.l0).findViewById(R.id.hek));
            } else {
                C1069070dok model3 = ((CommentLongPressDialogFragment) aLambdaS549S0200000_24.l1).getModel();
                if (model3 != null && (socialIMViewModel2 = (SocialIMViewModel) C1065070diI.LIZ(model3, SocialIMViewModel.class, null)) != null) {
                    socialIMViewModel2.Zk1();
                }
            }
        } else {
            ((DialogPanel) aLambdaS549S0200000_24.l0).dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        String string;
        String string2;
        String string3;
        String string4;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        C03B7 c03b7 = (C03B7) aLambdaS549S0200000_24.l0;
        Map<String, ? extends Object> map = ((CommentJumpUtils.CommentTrackNode) aLambdaS549S0200000_24.l1).a;
        String string5 = null;
        if (map != null && (obj5 = map.get("search_params")) != null) {
            string = obj5.toString();
        } else {
            string = null;
        }
        c03b7.LIZJ(string, "search_params", false, "default");
        C03B7 c03b72 = (C03B7) aLambdaS549S0200000_24.l0;
        Map<String, ? extends Object> map2 = ((CommentJumpUtils.CommentTrackNode) aLambdaS549S0200000_24.l1).a;
        if (map2 != null && (obj4 = map2.get("hotspot_params")) != null) {
            string2 = obj4.toString();
        } else {
            string2 = null;
        }
        c03b72.LIZJ(string2, "hotspot_params", false, "default");
        C03B7 c03b73 = (C03B7) aLambdaS549S0200000_24.l0;
        Map<String, ? extends Object> map3 = ((CommentJumpUtils.CommentTrackNode) aLambdaS549S0200000_24.l1).a;
        if (map3 != null && (obj3 = map3.get(MiPushMessage.KEY_TOPIC)) != null) {
            string3 = obj3.toString();
        } else {
            string3 = null;
        }
        c03b73.LIZJ(string3, MiPushMessage.KEY_TOPIC, false, "default");
        C03B7 c03b74 = (C03B7) aLambdaS549S0200000_24.l0;
        Map<String, ? extends Object> map4 = ((CommentJumpUtils.CommentTrackNode) aLambdaS549S0200000_24.l1).a;
        if (map4 != null && (obj2 = map4.get("impr_id")) != null) {
            string4 = obj2.toString();
        } else {
            string4 = null;
        }
        c03b74.LIZJ(string4, "impr_id", false, "default");
        C03B7 c03b75 = (C03B7) aLambdaS549S0200000_24.l0;
        Map<String, ? extends Object> map5 = ((CommentJumpUtils.CommentTrackNode) aLambdaS549S0200000_24.l1).a;
        if (map5 != null && (obj = map5.get("log_pb")) != null) {
            string5 = obj.toString();
        }
        c03b75.LIZJ(string5, "log_pb", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        Object objCreateFailure;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Integer numValueOf;
        int screenWidth2;
        Lazy lazy = LPPBlurBackgroundExp.LIZIZ;
        int iLIZLLL = ((C1091200eOR) lazy.getValue()).LIZLLL();
        float f = ((LPPBlurBackgroundModule) aLambdaS549S0200000_24.l1).h;
        float[] fArr = {f, f, 0.0f, 0.0f};
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(((C1091200eOR) lazy.getValue()).LIZ()));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.lon1.mod1.fra1.LPPBlurBackgroundModule", "getBlurColor", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Integer numValueOf2 = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = num.intValue();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#85FFFFFF");
        }
        Integer numValueOf3 = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        LPPBlurBackgroundModule lPPBlurBackgroundModule = (LPPBlurBackgroundModule) aLambdaS549S0200000_24.l1;
        FrameLayout frameLayoutLJJIL = lPPBlurBackgroundModule.LJJIL();
        if (frameLayoutLJJIL != null) {
            numValueOf = Integer.valueOf(frameLayoutLJJIL.getWidth());
        } else {
            numValueOf = null;
        }
        if (C0G0D.LJI(numValueOf) > 0) {
            FrameLayout frameLayoutLJJIL2 = lPPBlurBackgroundModule.LJJIL();
            if (frameLayoutLJJIL2 != null) {
                numValueOf2 = Integer.valueOf(frameLayoutLJJIL2.getWidth());
            }
            screenWidth2 = C0G0D.LJI(numValueOf2);
        } else {
            screenWidth2 = ScreenUtils.getScreenWidth2(lPPBlurBackgroundModule.LJIJ().LIZIZ());
        }
        return new C1091460eOr(iLIZLLL, fArr, numValueOf3, new Rect(0, 0, screenWidth2, ((LongPressPanelParams) aLambdaS549S0200000_24.l0).L0), ((LPPBlurBackgroundModule) aLambdaS549S0200000_24.l1).LJJIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        Aweme awemeLIZ;
        String string;
        String string2;
        SharePackage sharePackageLJJ;
        Bundle extras;
        String string3;
        SharePackage sharePackageLJJ2;
        Bundle extras2;
        SharePackage sharePackageLJJ3;
        Bundle extras3;
        AbstractC1082920eB5 abstractC1082920eB5;
        final QContext qContext = (QContext) aLambdaS549S0200000_24.l0;
        final FriendItemHolder friendItemHolder = (FriendItemHolder) aLambdaS549S0200000_24.l1;
        InterfaceC945000aad interfaceC945000aad = new InterfaceC945000aad() { // from class: X.0e8Z
            @Override // X.InterfaceC945000aad
            public final Context getContext() {
                return qContext.context();
            }

            @Override // X.InterfaceC945000aad
            public final void dismiss(String str) {
            }
        };
        SocialFriendItemModel socialFriendItemModel = friendItemHolder.s;
        if (socialFriendItemModel != null && (abstractC1082920eB5 = socialFriendItemModel.p) != null) {
            awemeLIZ = C1081350e8Y.LIZ(abstractC1082920eB5);
        } else {
            awemeLIZ = null;
        }
        SocialFriendItemModel socialFriendItemModel2 = ((FriendItemHolder) aLambdaS549S0200000_24.l1).s;
        String str = "";
        if (socialFriendItemModel2 == null || (sharePackageLJJ3 = socialFriendItemModel2.LJJ()) == null || (extras3 = sharePackageLJJ3.getExtras()) == null || (string = extras3.getString(ExtraKey.enterFrom.getValue(), "")) == null) {
            string = "";
        }
        SocialFriendItemModel socialFriendItemModel3 = ((FriendItemHolder) aLambdaS549S0200000_24.l1).s;
        if (socialFriendItemModel3 == null || (sharePackageLJJ2 = socialFriendItemModel3.LJJ()) == null || (extras2 = sharePackageLJJ2.getExtras()) == null || (string2 = extras2.getString("enter_method", "")) == null) {
            string2 = "";
        }
        Context context = ((QContext) aLambdaS549S0200000_24.l0).context();
        SocialFriendItemModel socialFriendItemModel4 = ((FriendItemHolder) aLambdaS549S0200000_24.l1).s;
        if (socialFriendItemModel4 != null && (sharePackageLJJ = socialFriendItemModel4.LJJ()) != null && (extras = sharePackageLJJ.getExtras()) != null && (string3 = extras.getString(Scene.SCENE_SERVICE, "")) != null) {
            str = string3;
        }
        return new ActionsManager(interfaceC945000aad, awemeLIZ, string, "", string2, context, str, "", "", null, null, null, 3584);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$85(kotlin.jvm.internal.ALambdaS549S0200000_24 r5) {
        /*
            java.lang.Object r0 = r5.l0
            X.0eAs r0 = (X.C1082790eAs) r0
            int r1 = r0.LIZJ()
            r0 = 2
            r3 = 0
            if (r0 != r1) goto L39
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.Object r0 = r5.l0
            X.0eAs r0 = (X.C1082790eAs) r0
            java.lang.String r0 = r0.LIZIZ()
            com.bytedance.im.core.model.Conversation r4 = r1.LJII(r0)
            if (r4 == 0) goto Lba
            java.lang.Object r2 = r5.l1
            com.facebook.drawee.view.SimpleDraweeView r2 = (com.facebook.drawee.view.SimpleDraweeView) r2
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLLFF(r4)
            if (r0 != 0) goto L7d
            X.0xko r0 = X.C1838770xqC.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = X.C1835430xko.LIZIZ(r4)
            java.lang.String r0 = "ImSpService"
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.LIZ(r2, r1, r0)
        L36:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L39:
            java.lang.Object r0 = r5.l0
            X.0eAs r0 = (X.C1082790eAs) r0
            int r0 = r0.LIZJ()
            r1 = 1
            if (r1 != r0) goto L79
            java.lang.Object r0 = r5.l0
            X.0eAs r0 = (X.C1082790eAs) r0
            int r0 = r0.LIZ()
            if (r0 != r1) goto L68
            java.lang.Object r1 = r5.l1
            com.facebook.drawee.view.SimpleDraweeView r1 = (com.facebook.drawee.view.SimpleDraweeView) r1
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            com.im.platform.aweme.ug.IShareAbility r0 = r0.getShare()
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = r0.getSharePanelFlowContact()
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = r0.getDisplayAvatar()
        L62:
            java.lang.String r0 = "ImSpService1"
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.LIZ(r1, r3, r0)
            goto L36
        L68:
            java.lang.Object r0 = r5.l0
            X.0eAs r0 = (X.C1082790eAs) r0
            java.lang.String r2 = r0.LJ()
            java.lang.Object r0 = r5.l0
            X.0eAs r0 = (X.C1082790eAs) r0
            java.lang.String r3 = r0.LIZLLL()
            goto L99
        L79:
            java.lang.String r3 = ""
            r2 = r3
            goto L99
        L7d:
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r4.getCoreInfo()
            if (r0 == 0) goto Lba
            long r0 = r0.getOwner()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r2 = r0.toString()
        L8f:
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r4.getCoreInfo()
            if (r0 == 0) goto L99
            java.lang.String r3 = r0.getSecOwner()
        L99:
            X.0FF8 r1 = new X.0FF8
            r1.<init>()
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r1.LIZ
            r0.LIZ = r2
            r0.LIZIZ = r3
            java.lang.String r0 = "recent_share_avatar"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r3 = r1.LIZ
            r3.LJ = r0
            kotlin.jvm.internal.ALambdaS908S0100000_24 r2 = new kotlin.jvm.internal.ALambdaS908S0100000_24
            java.lang.Object r1 = r5.l1
            com.facebook.drawee.view.SimpleDraweeView r1 = (com.facebook.drawee.view.SimpleDraweeView) r1
            r0 = 534(0x216, float:7.48E-43)
            r2.<init>(r1, r0)
            com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJIILJJIL(r3, r2)
            goto L36
        Lba:
            r2 = r3
            if (r4 == 0) goto L99
            goto L8f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS549S0200000_24.invoke$85(kotlin.jvm.internal.ALambdaS549S0200000_24):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$17(kotlin.jvm.internal.ALambdaS549S0200000_24 r10) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS549S0200000_24.invoke$17(kotlin.jvm.internal.ALambdaS549S0200000_24):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        String str;
        String mob;
        LPPBgPlaySettingsModule lPPBgPlaySettingsModule = (LPPBgPlaySettingsModule) aLambdaS549S0200000_24.l1;
        DuxSwitch duxSwitch = lPPBgPlaySettingsModule.h;
        if (duxSwitch != null) {
            duxSwitch.setChecked(lPPBgPlaySettingsModule.LJJIL().LIZ());
        }
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS549S0200000_24.l0;
        if (!booleanRef.element) {
            booleanRef.element = true;
            LPPBgPlaySettingsModule lPPBgPlaySettingsModule2 = (LPPBgPlaySettingsModule) aLambdaS549S0200000_24.l1;
            lPPBgPlaySettingsModule2.getClass();
            EventMapBuilder eventMapBuilderLIZ = C2301708tI.LIZ(lPPBgPlaySettingsModule2.getAweme(), 1, lPPBgPlaySettingsModule2.LJIL().b, "bg_play_settings", "portrait");
            String str2 = "off";
            if (!KeepBgPlayServiceImpl.LJFF().LIZJ()) {
                str = "off";
            } else {
                str = "on";
            }
            eventMapBuilderLIZ.appendParam("status", str);
            if (C1671290tU4.LJFF() && BgAudioPlaybackModeConfig.LIZLLL()) {
                mob = BgPlaybackModeHelper.LIZIZ().getMob();
            } else {
                mob = "";
            }
            eventMapBuilderLIZ.appendParam("play_mode", mob);
            Map<String, ? extends Object> map = lPPBgPlaySettingsModule2.LJIL().f9889J;
            if (map != null) {
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    eventMapBuilderLIZ.appendParam(entry.getKey(), entry.getValue());
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("background_play_entrance_show", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBgPlaySettingsModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBgPlaySettingsModule", "mobKeepBGPlaySwitchShow", "()V", "0");
            LPPBgPlaySettingsModule lPPBgPlaySettingsModule3 = (LPPBgPlaySettingsModule) aLambdaS549S0200000_24.l1;
            lPPBgPlaySettingsModule3.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", lPPBgPlaySettingsModule3.LJIL().b);
            eventMapBuilderNewBuilder.appendParam("enter_method", "bg_play_settings");
            if (lPPBgPlaySettingsModule3.LJJIL().LIZ()) {
                str2 = "open";
            }
            eventMapBuilderNewBuilder.appendParam("show_status", str2);
            Map<String, ? extends Object> map2 = lPPBgPlaySettingsModule3.LJIL().f9889J;
            if (map2 != null) {
                for (Map.Entry<String, ? extends Object> entry2 : map2.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry2.getKey(), entry2.getValue());
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_mode_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBgPlaySettingsModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBgPlaySettingsModule", "mobPiPPlaySwitchShow", "()V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        SharePackage sharePackageLIZIZ;
        LiveSharePackage liveSharePackage;
        final ShareQrcodeConfig shareQrcodeConfigLIZ;
        DialogFragment dialogFragment;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Function2<Integer, Bitmap, Unit>> mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3;
        int i;
        LoopLandItemPresenter loopLandItemPresenter = (LoopLandItemPresenter) aLambdaS549S0200000_24.l1;
        Object obj = ((LinkedHashMap) ((C1069070dok) ((QModel) aLambdaS549S0200000_24.l0)).j).get(loopLandItemPresenter);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.qrcode.loop.land.LoopItemLandModel");
        loopLandItemPresenter.c = (LoopItemLandModel) obj;
        AbstractC1069060doj abstractC1069060doj = ((C1069070dok) ((QModel) aLambdaS549S0200000_24.l0)).l;
        if (abstractC1069060doj != null) {
            sharePackageLIZIZ = abstractC1069060doj.LIZIZ();
        } else {
            sharePackageLIZIZ = null;
        }
        if ((sharePackageLIZIZ instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackageLIZIZ) != null) {
            ShareQrCodeParams shareQrCodeParamsLIZJ = C20651915ko.LIZJ(liveSharePackage);
            int i2 = 0;
            if (shareQrCodeParamsLIZJ != null) {
                LoopLandItemPresenter loopLandItemPresenter2 = (LoopLandItemPresenter) aLambdaS549S0200000_24.l1;
                LoopItemLandModel loopItemLandModel = loopLandItemPresenter2.c;
                if (loopItemLandModel != null) {
                    i = loopItemLandModel.g;
                } else {
                    i = 0;
                }
                shareQrcodeConfigLIZ = C20651915ko.LIZ(i, shareQrCodeParamsLIZJ, liveSharePackage, loopLandItemPresenter2.getQContext().context());
            } else {
                shareQrcodeConfigLIZ = null;
            }
            final LoopLandItemPresenter loopLandItemPresenter3 = (LoopLandItemPresenter) aLambdaS549S0200000_24.l1;
            C1069070dok c1069070dok = (C1069070dok) ((QModel) aLambdaS549S0200000_24.l0);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(loopLandItemPresenter3.getView().getContext());
            View view = loopLandItemPresenter3.getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            View viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d09fa, (ViewGroup) view);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uje);
            final DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
            dmtStatusView.setVisibility(0);
            dmtStatusView.showLoading();
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x0x);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lj7);
            final QrErrorView qrErrorView = (QrErrorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u_i_res_0x7f0a8b91);
            if (C1089070eL0.LIZ(loopLandItemPresenter3.getQContext().context())) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                layoutParams.width = C689430QuI.LIZ(170);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
            }
            if (shareQrcodeConfigLIZ != null) {
                dmtStatusView.setTag(shareQrcodeConfigLIZ);
                shareQrcodeConfigLIZ.LJII.put("download_finish", Boolean.FALSE);
                ShareQrCodeManager.LIZIZ(shareQrcodeConfigLIZ, new AbstractC20650215kX() { // from class: X.0eKx
                    @Override // X.AbstractC20650215kX
                    public final void LIZ(final int i3, final boolean z) {
                        final DmtStatusView dmtStatusView2 = dmtStatusView;
                        final ShareQrcodeConfig shareQrcodeConfig = shareQrcodeConfigLIZ;
                        final LoopLandItemPresenter loopLandItemPresenter4 = loopLandItemPresenter3;
                        final QrErrorView qrErrorView2 = qrErrorView;
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0eKw
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (z && Intrinsics.areEqual(dmtStatusView2.getTag(), shareQrcodeConfig)) {
                                    shareQrcodeConfig.LJII.put("download_finish", Boolean.FALSE);
                                    LoopLandItemPresenter loopLandItemPresenter5 = loopLandItemPresenter4;
                                    DmtStatusView dmtStatusView3 = dmtStatusView2;
                                    loopLandItemPresenter5.getClass();
                                    dmtStatusView3.reset();
                                    dmtStatusView3.setVisibility(8);
                                    QrErrorView qrErrorView3 = qrErrorView2;
                                    Intrinsics.checkNotNull(qrErrorView3);
                                    ViewExtensionsKt.LJIIJJI(qrErrorView3, true);
                                    ViewExtensionsKt.LJIIJJI(qrErrorView2.D1(R.id.hv4), true);
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onBindViewHolder position load fail key ");
                                sb.append(i3);
                                sb.append(" isFinish ");
                                sb.append(z);
                                CrashlyticsWrapper.log("LoopLandItemPresenter", StringBuilderCache.release(sb));
                            }
                        });
                    }

                    @Override // X.AbstractC20650215kX
                    public final void LIZIZ(int i3, boolean z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onBindViewHolder position load success key ");
                        sb.append(i3);
                        sb.append(" isFinish ");
                        sb.append(z);
                        CrashlyticsWrapper.log("LoopLandItemPresenter", StringBuilderCache.release(sb));
                        if (z && Intrinsics.areEqual(dmtStatusView.getTag(), shareQrcodeConfigLIZ)) {
                            shareQrcodeConfigLIZ.LJII.put("download_finish", Boolean.TRUE);
                            final LoopLandItemPresenter loopLandItemPresenter4 = loopLandItemPresenter3;
                            final DmtStatusView dmtStatusView2 = dmtStatusView;
                            final QrErrorView qrErrorView2 = qrErrorView;
                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0eL1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    LoopLandItemPresenter loopLandItemPresenter5 = loopLandItemPresenter4;
                                    DmtStatusView dmtStatusView3 = dmtStatusView2;
                                    loopLandItemPresenter5.getClass();
                                    dmtStatusView3.reset();
                                    dmtStatusView3.setVisibility(8);
                                    QrErrorView qrErrorView3 = qrErrorView2;
                                    Intrinsics.checkNotNull(qrErrorView3);
                                    ViewExtensionsKt.LJIIJJI(qrErrorView3, false);
                                }
                            });
                        }
                    }
                });
                ViewGroup viewGroupLJI = ShareQrCodeManager.LJI(shareQrcodeConfigLIZ, "preview_card");
                viewGroup.addView(viewGroupLJI);
                Ref.IntRef intRef = new Ref.IntRef();
                C1092190eQ2 c1092190eQ2 = new C1092190eQ2();
                c1092190eQ2.LIZ = 0;
                int iLIZIZ = C20651915ko.LIZIZ(liveSharePackage);
                if (viewGroupLJI != null) {
                    C1088970eKq c1088970eKq = C1088970eKq.LIZ;
                    StringBuilder sb = new StringBuilder("海报预览图第");
                    LoopItemLandModel loopItemLandModel2 = loopLandItemPresenter3.c;
                    if (loopItemLandModel2 != null) {
                        i2 = loopItemLandModel2.g;
                    }
                    sb.append(i2 + 1);
                    sb.append("张共");
                    sb.append(iLIZIZ);
                    sb.append((char) 24352);
                    C1088970eKq.LIZ(c1088970eKq, viewGroupLJI, sb.toString(), null, new ALambdaS497S0200000_24(c1069070dok, loopLandItemPresenter3, 158), 2);
                }
                AbstractC1069060doj abstractC1069060doj2 = c1069070dok.l;
                if (abstractC1069060doj2 != null && (dialogFragment = abstractC1069060doj2.LIZLLL) != null) {
                    C1089090eL2 c1089090eL2 = (C1089090eL2) C1065070diI.LIZ(c1069070dok, C1089090eL2.class, null);
                    if (c1089090eL2 != null && (mutableLiveData3 = c1089090eL2.a) != null) {
                        mutableLiveData3.observe(dialogFragment, new C512000Jvn(new ALambdaS497S0200000_24(loopLandItemPresenter3, intRef, 159)));
                    }
                    C903920ZRj c903920ZRj = (C903920ZRj) C1065070diI.LIZ(c1069070dok, C903920ZRj.class, null);
                    if (c903920ZRj != null && (mutableLiveData2 = c903920ZRj.a) != null) {
                        mutableLiveData2.observe(dialogFragment, new C512000Jvn(new ALambdaS102S0400000_24(intRef, shareQrcodeConfigLIZ, loopLandItemPresenter3, c1092190eQ2, 15)));
                    }
                    C1089090eL2 c1089090eL22 = (C1089090eL2) C1065070diI.LIZ(c1069070dok, C1089090eL2.class, null);
                    if (c1089090eL22 != null && (mutableLiveData = c1089090eL22.a) != null) {
                        mutableLiveData.observe(dialogFragment, new C512000Jvn(new ALambdaS497S0200000_24(loopLandItemPresenter3, intRef, BalanceExecutionNormalLow.ID)));
                    }
                }
            }
            CrashlyticsWrapper.log("LoopLandItemPresenter", "initLoopItemView config " + shareQrcodeConfigLIZ + " model" + c1069070dok + " param " + shareQrCodeParamsLIZJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS549S0200000_24 aLambdaS549S0200000_24) {
        SharePackage sharePackageLIZIZ;
        LiveSharePackage liveSharePackage;
        ShareQrcodeConfig shareQrcodeConfigLIZ;
        ShareQrCodeParams shareQrCodeParams;
        Integer numValueOf;
        C1069070dok c1069070dok;
        DialogFragment dialogFragment;
        C1089090eL2 c1089090eL2;
        MutableLiveData<Integer> mutableLiveData;
        int i;
        DialogFragment dialogFragment2;
        C03D0 c03d0;
        MutableLiveData<Function1<Integer, Unit>> mutableLiveData2;
        int i2;
        LoopItemPresenter loopItemPresenter = (LoopItemPresenter) aLambdaS549S0200000_24.l1;
        Object obj = ((LinkedHashMap) ((C1069070dok) ((QModel) aLambdaS549S0200000_24.l0)).j).get(loopItemPresenter);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.qrcode.loop.LoopItemModel");
        loopItemPresenter.c = (LoopItemModel) obj;
        AbstractC1069060doj abstractC1069060doj = ((C1069070dok) ((QModel) aLambdaS549S0200000_24.l0)).l;
        if (abstractC1069060doj != null) {
            sharePackageLIZIZ = abstractC1069060doj.LIZIZ();
        } else {
            sharePackageLIZIZ = null;
        }
        if ((sharePackageLIZIZ instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackageLIZIZ) != null) {
            ShareQrCodeParams shareQrCodeParamsLIZJ = C20651915ko.LIZJ(liveSharePackage);
            if (shareQrCodeParamsLIZJ != null) {
                LoopItemPresenter loopItemPresenter2 = (LoopItemPresenter) aLambdaS549S0200000_24.l1;
                LoopItemModel loopItemModel = loopItemPresenter2.c;
                if (loopItemModel != null) {
                    i2 = loopItemModel.g;
                } else {
                    i2 = 0;
                }
                shareQrcodeConfigLIZ = C20651915ko.LIZ(i2, shareQrCodeParamsLIZJ, liveSharePackage, loopItemPresenter2.getQContext().context());
            } else {
                shareQrcodeConfigLIZ = null;
            }
            final LoopItemPresenter loopItemPresenter3 = (LoopItemPresenter) aLambdaS549S0200000_24.l1;
            C1069070dok c1069070dok2 = (C1069070dok) ((QModel) aLambdaS549S0200000_24.l0);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(loopItemPresenter3.getView().getContext());
            View view = loopItemPresenter3.getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            View viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d09fb, (ViewGroup) view);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uje);
            final DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
            dmtStatusView.setVisibility(0);
            dmtStatusView.showLoading();
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.e0h);
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gdg);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(4);
            C1088970eKq c1088970eKq = C1088970eKq.LIZ;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            String string = loopItemPresenter3.getQContext().context().getString(R.string.__res_0x7f1152aa);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String name = Button.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            C1088970eKq.LIZ(c1088970eKq, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, string, name, null, 4);
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x0x);
            final QrErrorView qrErrorView = (QrErrorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u_b);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lj7);
            if (C1089070eL0.LIZ(loopItemPresenter3.getQContext().context())) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
                layoutParams.width = C689430QuI.LIZ(182);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, layoutParams);
            }
            Ref.IntRef intRef = new Ref.IntRef();
            if (shareQrcodeConfigLIZ != null) {
                AbstractC1069060doj abstractC1069060doj2 = c1069070dok2.l;
                if (abstractC1069060doj2 != null && (dialogFragment2 = abstractC1069060doj2.LIZLLL) != null && (c03d0 = (C03D0) C1065070diI.LIZ(c1069070dok2, C03D0.class, null)) != null && (mutableLiveData2 = c03d0.a) != null) {
                    shareQrCodeParams = shareQrCodeParamsLIZJ;
                    mutableLiveData2.observe(dialogFragment2, new C511980Jvl(new ALambdaS26S0600000_24(intRef, loopItemPresenter3, shareQrcodeConfigLIZ, c1069070dok2, shareQrCodeParams, liveSharePackage, 2)));
                } else {
                    shareQrCodeParams = shareQrCodeParamsLIZJ;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pos ");
                sb.append(intRef.element);
                sb.append(" item pos ");
                LoopItemModel loopItemModel2 = loopItemPresenter3.c;
                if (loopItemModel2 != null) {
                    numValueOf = Integer.valueOf(loopItemModel2.g);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(' ');
                CrashlyticsWrapper.log("LoopItemPresenter", StringBuilderCache.release(sb));
                shareQrcodeConfigLIZ.LJII.put("download_finish", Boolean.FALSE);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                Intrinsics.checkNotNull(qrErrorView);
                final int i3 = intRef.element;
                dmtStatusView.setTag(shareQrcodeConfigLIZ);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setTag(shareQrcodeConfigLIZ);
                qrErrorView.setTag(shareQrcodeConfigLIZ);
                final ShareQrcodeConfig shareQrcodeConfig = shareQrcodeConfigLIZ;
                ShareQrCodeManager.LIZIZ(shareQrcodeConfigLIZ, new AbstractC20650215kX() { // from class: X.0eKy
                    @Override // X.AbstractC20650215kX
                    public final void LIZ(final int i4, final boolean z) {
                        final View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        final ShareQrcodeConfig shareQrcodeConfig2 = shareQrcodeConfig;
                        final LoopItemPresenter loopItemPresenter4 = loopItemPresenter3;
                        final DmtStatusView dmtStatusView2 = dmtStatusView;
                        final QrErrorView qrErrorView2 = qrErrorView;
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0eKv
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (z && Intrinsics.areEqual(view2.getTag(), shareQrcodeConfig2)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("same tag config ");
                                    sb2.append(shareQrcodeConfig2);
                                    CrashlyticsWrapper.log("LoopItemPresenter", StringBuilderCache.release(sb2));
                                    shareQrcodeConfig2.LJII.put("download_finish", Boolean.FALSE);
                                    LoopItemPresenter loopItemPresenter5 = loopItemPresenter4;
                                    DmtStatusView dmtStatusView3 = dmtStatusView2;
                                    loopItemPresenter5.getClass();
                                    dmtStatusView3.reset();
                                    dmtStatusView3.setVisibility(8);
                                    ViewExtensionsKt.LJII(view2);
                                    ViewExtensionsKt.LJIIJJI(qrErrorView2, true);
                                    ViewExtensionsKt.LJIIJJI(qrErrorView2.D1(R.id.hv4), true);
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onBindViewHolder position load fail key ");
                                sb3.append(i4);
                                sb3.append(" isFinish ");
                                sb3.append(z);
                                CrashlyticsWrapper.log("LoopItemPresenter", StringBuilderCache.release(sb3));
                            }
                        });
                    }

                    @Override // X.AbstractC20650215kX
                    public final void LIZIZ(int i4, boolean z) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onBindViewHolder position load success key ");
                        sb2.append(i4);
                        sb2.append(" isFinish ");
                        sb2.append(z);
                        CrashlyticsWrapper.log("LoopItemPresenter", StringBuilderCache.release(sb2));
                        if (z) {
                            final ShareQrcodeConfig shareQrcodeConfig2 = shareQrcodeConfig;
                            final View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                            final LoopItemPresenter loopItemPresenter4 = loopItemPresenter3;
                            final DmtStatusView dmtStatusView2 = dmtStatusView;
                            final int i5 = i3;
                            final QrErrorView qrErrorView2 = qrErrorView;
                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0eKu
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    shareQrcodeConfig2.LJII.put("download_finish", Boolean.TRUE);
                                    if (Intrinsics.areEqual(view2.getTag(), shareQrcodeConfig2)) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("same tag config ");
                                        sb3.append(shareQrcodeConfig2);
                                        CrashlyticsWrapper.log("LoopItemPresenter", StringBuilderCache.release(sb3));
                                        LoopItemPresenter loopItemPresenter5 = loopItemPresenter4;
                                        DmtStatusView dmtStatusView3 = dmtStatusView2;
                                        loopItemPresenter5.getClass();
                                        dmtStatusView3.reset();
                                        dmtStatusView3.setVisibility(8);
                                        LoopItemModel loopItemModel3 = loopItemPresenter4.c;
                                        if (loopItemModel3 != null && i5 == loopItemModel3.g) {
                                            ViewExtensionsKt.LJIIJJI(view2, true);
                                        }
                                        ViewExtensionsKt.LJIIJJI(qrErrorView2, false);
                                    }
                                }
                            });
                        }
                    }
                });
                ViewGroup viewGroupLJI = ShareQrCodeManager.LJI(shareQrcodeConfigLIZ, "preview_card");
                if (viewGroupLJI != null) {
                    viewGroup.addView(viewGroupLJI);
                }
                int iLIZIZ = C20651915ko.LIZIZ(liveSharePackage);
                if (viewInflate != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("海报预览图第");
                    LoopItemModel loopItemModel3 = loopItemPresenter3.c;
                    if (loopItemModel3 != null) {
                        i = loopItemModel3.g;
                    } else {
                        i = 0;
                    }
                    sb2.append(i + 1);
                    sb2.append("张共");
                    sb2.append(iLIZIZ);
                    sb2.append((char) 24352);
                    C1088970eKq.LIZ(c1088970eKq, viewInflate, StringBuilderCache.release(sb2), null, new ALambdaS497S0200000_24(c1069070dok2, loopItemPresenter3, 157), 2);
                }
                AbstractC1069060doj abstractC1069060doj3 = c1069070dok2.l;
                if (abstractC1069060doj3 != null && (dialogFragment = abstractC1069060doj3.LIZLLL) != null && (c1089090eL2 = (C1089090eL2) C1065070diI.LIZ(c1069070dok2, C1089090eL2.class, null)) != null && (mutableLiveData = c1089090eL2.a) != null) {
                    mutableLiveData.observe(dialogFragment, new C511980Jvl(new ALambdaS102S0400000_24(loopItemPresenter3, intRef, shareQrcodeConfigLIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 13)));
                }
                if (viewInflate != null) {
                    c1069070dok = c1069070dok2;
                    shareQrcodeConfigLIZ = shareQrcodeConfigLIZ;
                    liveSharePackage = liveSharePackage;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS0S0600000_24(intRef, loopItemPresenter3, shareQrcodeConfigLIZ, c1069070dok2, shareQrCodeParams, liveSharePackage, 8));
                } else {
                    c1069070dok = c1069070dok2;
                }
                C1092190eQ2 c1092190eQ2 = new C1092190eQ2();
                c1092190eQ2.LIZ = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS6S0500000_24(shareQrCodeParams, liveSharePackage, shareQrcodeConfigLIZ, c1069070dok, c1092190eQ2, 4));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C1055690dTA c1055690dTA, ToolsAudioIconEntity toolsAudioIconEntity, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1055690dTA;
        this.l1 = toolsAudioIconEntity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(Aweme aweme, C03B7 c03b7, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = c03b7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(Fragment fragment, BaseFeedVideoAbstractPresenter baseFeedVideoAbstractPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = baseFeedVideoAbstractPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C03B7 c03b7, CmtEditPresenter cmtEditPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c03b7;
        this.l1 = cmtEditPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(View view, SearchHotSpotDiscussViewHolder searchHotSpotDiscussViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = searchHotSpotDiscussViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C1055130dSG c1055130dSG, VideoReplyPresenter videoReplyPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1055130dSG;
        this.l1 = videoReplyPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(Activity activity, View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS549S0200000_24(C03B7 c03b7, AdCommentFragmentAdapter adCommentFragmentAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c03b7;
        this.l1 = adCommentFragmentAdapter;
    }
}
