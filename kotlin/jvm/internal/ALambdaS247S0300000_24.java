package kotlin.jvm.internal;

import X.AbstractC1069060doj;
import X.C028B;
import X.C0MPW;
import X.C1027220cjF;
import X.C1038390d1G;
import X.C1039340d2n;
import X.C1040310d4M;
import X.C1042140d7J;
import X.C1042320d7b;
import X.C1042500d7t;
import X.C1042740d8H;
import X.C1042830d8Q;
import X.C1043700d9p;
import X.C1043710d9q;
import X.C1043730d9s;
import X.C1044620dBJ;
import X.C1044780dBZ;
import X.C1045120dC7;
import X.C1045130dC8;
import X.C1045200dCF;
import X.C1045210dCG;
import X.C1045410dCa;
import X.C1045850dDI;
import X.C1046610dEW;
import X.C1049840dJj;
import X.C1050050dK4;
import X.C1050070dK6;
import X.C1050140dKD;
import X.C1052020dNF;
import X.C1053000dOp;
import X.C1053070dOw;
import X.C1053320dPL;
import X.C1061950ddG;
import X.C1061960ddH;
import X.C1064340dh7;
import X.C1066540dkf;
import X.C1066550dkg;
import X.C1069070dok;
import X.C1070780drV;
import X.C1071620dsr;
import X.C1071640dst;
import X.C1074310dxC;
import X.C1075100dyT;
import X.C1075130dyW;
import X.C1082370eAC;
import X.C10881047g;
import X.C1090390eN8;
import X.C1092190eQ2;
import X.C1092220eQ5;
import X.C1143070fk6;
import X.C1200500hEj;
import X.C1337670kny;
import X.C1615920s2l;
import X.C1671290tU4;
import X.C1680806bL;
import X.C16EO;
import X.C1754620veT;
import X.C1856210yIK;
import X.C1972707hK;
import X.C20662215mT;
import X.C20696915s4;
import X.C2082707z4;
import X.C2396821IlR;
import X.C407360FrP;
import X.C602602Gn;
import X.C677260Qaf;
import X.C819590Vyk;
import X.InterfaceC1039280d2h;
import X.InterfaceC1040320d4N;
import X.InterfaceC1041550d6M;
import X.InterfaceC1043720d9r;
import X.InterfaceC1043740d9t;
import X.InterfaceC1050150dKE;
import X.InterfaceC1061660dcn;
import X.InterfaceC1087000eHf;
import X.InterfaceC1094210eTI;
import X.InterfaceC1279604sp;
import X.InterfaceC1665920tLP;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.longpress.OpenHunterCommentLongPressPanelMethod;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.bar.PinchVisualSearchPresenter;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.observex.SyncableRegister;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayCopyRightEntranceOpt;
import com.ss.android.ugc.aweme.closefriends.moment.longpresspanel.LongPressSharePanelModel$getImFriendsPanelModel$socialListModel$1;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ReplyRelationComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive.InteractiveViewModel;
import com.ss.android.ugc.aweme.comment.adapter.vh.holders.embed.LoadMoreViewStateKt;
import com.ss.android.ugc.aweme.comment.api.CmtVhUiUpdateEvent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.VideoReplyPresenter;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.action.DeleteCommentEventHandler;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.realtree.defaultprocessor.DefaultCommentRealTreeInsertProcessor;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentDiggResponse;
import com.ss.android.ugc.aweme.comment.model.CommentDividerItem;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentPublishTipsItem;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.comment.model.TranslateBaseResponse;
import com.ss.android.ugc.aweme.comment.model.TranslateStatus;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedDataCenter;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedManager;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.WatermarkVersion;
import com.ss.android.ugc.aweme.comment.ui.page.CommentPageModule;
import com.ss.android.ugc.aweme.comment.ui.page.watermark.CommentWatermarkHelper;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.AnchorDetailResponse;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.foodtakeout.ECFoodTakeoutAnchorCache;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.foodtakeout.UpdateFailReason;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.instant.InstantAnchorInfoCache;
import com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.FeedsAnchorAbilityImpl;
import com.ss.android.ugc.aweme.commerce.sdk.util.OpenThirdPlatformUtil;
import com.ss.android.ugc.aweme.commercialize.model.LinkDiggData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceImpl;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBgPlaySettingsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPControlSpeedModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPListenAwemeModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPSpecialFollowModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPSpecialFollowModule$onCreateViewNormal$view$1$1;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMShareView;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.biz.ChapterPrefixTransform;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.LiveNotifyAction;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.OptionDescItemLayout;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.following.experiment.SpecialFollowFixExperiment;
import com.ss.android.ugc.aweme.following.special.SpecialFollowCommitResponse;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.abtest.IMFastChatKeepShowExp;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.IMFastChatFragmentVM;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentLongPressImModel;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentSharePanelHorSharePanelViewHolder;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeMoreIMContact;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.AwemeEmojiReplyResponse;
import com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IImShareService;
import com.ss.android.ugc.aweme.im.service.share.ImageSharePackage;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.aweme.only.comment.MultiShareEditPanelModelPresenter;
import com.ss.android.ugc.aweme.im.share.utils.IMShareUtils;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.log.ReportType;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.service.IMusicRecordService;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.ReuseMusicAction;
import com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module.SearchAiOriginalCommentModule;
import com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.CommentLongPressItemDelegate;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.vm.HistoryState;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchHistoryViewModel;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ICommentService;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.improve.action.ShareToThirdAppAction;
import com.ss.android.ugc.aweme.share.improve.channel.MusicQrCodeChannel;
import com.ss.android.ugc.aweme.share.improve.pkg.ChallengeSharePackage;
import com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.VideoShareQrImParams;
import com.ss.android.ugc.aweme.share.qrcode.view.CommonShareQrCodeDialog;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.DialogType;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.LinkShareToThirdDialogFragment;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.utils.AbsFragmentInfer;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tools.infini.im.ui.NewSharePanelDialog;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes18.dex */
public class ALambdaS247S0300000_24 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(C677260Qaf c677260Qaf, C677260Qaf c677260Qaf2, Ref.ObjectRef<View> objectRef, Ref.ObjectRef<TextView> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.l2 = c677260Qaf;
        this.l1 = c677260Qaf2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(C1045130dC8 c1045130dC8, C1045130dC8 c1045130dC82, List<C1045200dCF> list, C1045210dCG c1045210dCG) {
        super(1);
        this.$t = c1045210dCG;
        this.l2 = c1045130dC8;
        this.l0 = c1045130dC82;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(C1049840dJj c1049840dJj, C1050050dK4 c1050050dK4, C1050070dK6 c1050070dK6, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1049840dJj;
        this.l2 = c1050050dK4;
        this.l0 = c1050070dK6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(C1050050dK4 c1050050dK4, C1050070dK6 c1050070dK6, InterfaceC1050150dKE interfaceC1050150dKE, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1050050dK4;
        this.l0 = c1050070dK6;
        this.l1 = interfaceC1050150dKE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(C1053320dPL c1053320dPL, Emoji emoji, Comment comment, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1053320dPL;
        this.l1 = emoji;
        this.l0 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(C1070780drV c1070780drV, LongPressPanelIMShareView longPressPanelIMShareView, IMContact iMContact, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1070780drV;
        this.l1 = longPressPanelIMShareView;
        this.l0 = iMContact;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(Activity activity, Activity activity2, C1042500d7t c1042500d7t, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = activity;
        this.l2 = activity2;
        this.l1 = c1042500d7t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(Context context, LPPBgPlaySettingsModule lPPBgPlaySettingsModule, LongPressPanelCommonItemView longPressPanelCommonItemView, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l2 = lPPBgPlaySettingsModule;
        this.l1 = longPressPanelCommonItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(Context context, LPPListenAwemeModule lPPListenAwemeModule, LongPressPanelCommonItemView longPressPanelCommonItemView, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l2 = lPPListenAwemeModule;
        this.l1 = longPressPanelCommonItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(ImageView imageView, NewSharePanelDialog newSharePanelDialog, TextView textView, int i) {
        super(1);
        this.$t = i;
        this.l0 = imageView;
        this.l2 = newSharePanelDialog;
        this.l1 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(TextView textView, CommentLongPressItemDelegate commentLongPressItemDelegate, CommentActionParams commentActionParams, int i) {
        super(1);
        this.$t = i;
        this.l1 = textView;
        this.l2 = commentLongPressItemDelegate;
        this.l0 = commentActionParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(RecyclerView recyclerView, FragmentActivity fragmentActivity, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l2 = recyclerView;
        this.l0 = fragmentActivity;
        this.l1 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(ILiveService iLiveService, OptionsDialogV2 optionsDialogV2, Room room, int i) {
        super(1);
        this.$t = i;
        this.l0 = iLiveService;
        this.l2 = optionsDialogV2;
        this.l1 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(LongPressSharePanelModel$getImFriendsPanelModel$socialListModel$1 longPressSharePanelModel$getImFriendsPanelModel$socialListModel$1, View view, C1069070dok c1069070dok, int i) {
        super(1);
        this.$t = i;
        this.l2 = longPressSharePanelModel$getImFriendsPanelModel$socialListModel$1;
        this.l1 = view;
        this.l0 = c1069070dok;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(ReplyRelationComponent replyRelationComponent, ReplyRelationComponent replyRelationComponent2, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.l2 = replyRelationComponent;
        this.l1 = replyRelationComponent2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(InteractiveViewModel interactiveViewModel, InteractiveViewModel interactiveViewModel2, List<Integer> list, C1040310d4M c1040310d4M) {
        super(1);
        this.$t = c1040310d4M;
        this.l2 = interactiveViewModel;
        this.l0 = interactiveViewModel2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(VideoReplyPresenter videoReplyPresenter, RecordConfig.Builder builder, CommentVideoModel commentVideoModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = videoReplyPresenter;
        this.l0 = builder;
        this.l1 = commentVideoModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(DeleteCommentEventHandler deleteCommentEventHandler, Ref.IntRef intRef, Ref.IntRef intRef2, int i) {
        super(1);
        this.$t = i;
        this.l2 = deleteCommentEventHandler;
        this.l0 = intRef;
        this.l1 = intRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(Comment comment, OpenHunterCommentLongPressPanelMethod openHunterCommentLongPressPanelMethod, InterfaceC1061660dcn interfaceC1061660dcn, int i) {
        super(1);
        this.$t = i;
        this.l1 = comment;
        this.l2 = openHunterCommentLongPressPanelMethod;
        this.l0 = interfaceC1061660dcn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(CommentItemViewState commentItemViewState, CommentItemViewState commentItemViewState2, Function2<? super TranslateStatus, ? super Comment, Unit> function2, Comment comment) {
        super(1);
        this.$t = comment;
        this.l2 = commentItemViewState;
        this.l0 = commentItemViewState2;
        this.l1 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(CommentEmbedDataCenter commentEmbedDataCenter, CommentEmbedDataCenter commentEmbedDataCenter2, C1050140dKD c1050140dKD, Function1<? super List<? extends Object>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = commentEmbedDataCenter;
        this.l0 = commentEmbedDataCenter2;
        this.l1 = c1050140dKD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(WatermarkVersion watermarkVersion, LifecycleOwner lifecycleOwner, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = watermarkVersion;
        this.l0 = lifecycleOwner;
        this.l2 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(CommentPageModule commentPageModule, CommentNestedLayout commentNestedLayout, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l2 = commentPageModule;
        this.l1 = commentNestedLayout;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(FeedsAnchorAbilityImpl feedsAnchorAbilityImpl, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, int i) {
        super(1);
        this.$t = i;
        this.l2 = feedsAnchorAbilityImpl;
        this.l1 = videoItemParams;
        this.l0 = qUIModuleBusinessScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(Challenge challenge, SharePackage sharePackage, InterfaceC1094210eTI interfaceC1094210eTI, int i) {
        super(1);
        this.$t = i;
        this.l0 = challenge;
        this.l2 = sharePackage;
        this.l1 = interfaceC1094210eTI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(LPPControlSpeedModule lPPControlSpeedModule, Context context, LongPressPanelCommonItemView longPressPanelCommonItemView, int i) {
        super(1);
        this.$t = i;
        this.l2 = lPPControlSpeedModule;
        this.l0 = context;
        this.l1 = longPressPanelCommonItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(Aweme aweme, Aweme aweme2, Function0<Unit> function0, Function2<? super UpdateFailReason, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l0 = aweme;
        this.l2 = aweme2;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(CommentSharePanelHorSharePanelViewHolder commentSharePanelHorSharePanelViewHolder, CommentLongPressImModel commentLongPressImModel, C1069070dok c1069070dok, int i) {
        super(1);
        this.$t = i;
        this.l2 = commentSharePanelHorSharePanelViewHolder;
        this.l0 = commentLongPressImModel;
        this.l1 = c1069070dok;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(ImageSharePackage imageSharePackage, IImShareCallback iImShareCallback, FloatingTipsParams floatingTipsParams, int i) {
        super(1);
        this.$t = i;
        this.l1 = imageSharePackage;
        this.l0 = iImShareCallback;
        this.l2 = floatingTipsParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(ReuseMusicAction reuseMusicAction, FragmentActivity fragmentActivity, SharePackage sharePackage, int i) {
        super(1);
        this.$t = i;
        this.l2 = reuseMusicAction;
        this.l0 = fragmentActivity;
        this.l1 = sharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(SearchAiOriginalCommentModule searchAiOriginalCommentModule, Ref.BooleanRef booleanRef, FrameLayout frameLayout, int i) {
        super(1);
        this.$t = i;
        this.l2 = searchAiOriginalCommentModule;
        this.l0 = booleanRef;
        this.l1 = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(ShareQrcodeConfig shareQrcodeConfig, C1090390eN8 c1090390eN8, SharePackage sharePackage, int i) {
        super(1);
        this.$t = i;
        this.l1 = shareQrcodeConfig;
        this.l0 = c1090390eN8;
        this.l2 = sharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(ShareQrcodeConfig shareQrcodeConfig, SharePackage sharePackage, C1090390eN8 c1090390eN8, int i) {
        super(1);
        this.$t = i;
        this.l1 = shareQrcodeConfig;
        this.l2 = sharePackage;
        this.l0 = c1090390eN8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(ShareToThirdAppAction shareToThirdAppAction, Ref.IntRef intRef, Context context, int i) {
        super(1);
        this.$t = i;
        this.l2 = shareToThirdAppAction;
        this.l1 = intRef;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(SharePackage sharePackage, SharePackage sharePackage2, Context context, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = sharePackage;
        this.l0 = sharePackage2;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(List list, List<? extends ICommentItem> list2, DefaultCommentRealTreeInsertProcessor defaultCommentRealTreeInsertProcessor, CommentPublishTipsItem commentPublishTipsItem) {
        super(1);
        this.$t = commentPublishTipsItem;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = defaultCommentRealTreeInsertProcessor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(List list, List<Object> list2, CommentEmbedManager commentEmbedManager, RecyclerView.ViewHolder viewHolder) {
        super(1);
        this.$t = viewHolder;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = commentEmbedManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(List list, List<IMContact> list2, MultiShareEditPanelModelPresenter multiShareEditPanelModelPresenter, C1069070dok c1069070dok) {
        super(1);
        this.$t = c1069070dok;
        this.l0 = list;
        this.l2 = list2;
        this.l1 = multiShareEditPanelModelPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(Function0 function0, Function0<Boolean> function02, VideoItemParams videoItemParams, QContext qContext) {
        super(1);
        this.$t = qContext;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(Function1 function1, Function1<? super Throwable, Unit> function12, C1074310dxC c1074310dxC, Context context) {
        super(1);
        this.$t = context;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = c1074310dxC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(Function1 function1, Function1<? super Throwable, Unit> function12, C1075100dyT c1075100dyT, Context context) {
        super(1);
        this.$t = context;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = c1075100dyT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(Function1 function1, Function1<? super Throwable, Unit> function12, C1075130dyW c1075130dyW, Context context) {
        super(1);
        this.$t = context;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = c1075130dyW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(Function1 function1, Function1<? super Boolean, Unit> function12, VideoItemParams videoItemParams, Aweme aweme) {
        super(1);
        this.$t = aweme;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(Function1 function1, Function1<? super Integer, Unit> function12, VisualSearchHistoryViewModel visualSearchHistoryViewModel, Function1<? super List<ScanHistory>, Unit> function13) {
        super(1);
        this.$t = function13;
        this.l0 = function1;
        this.l2 = function12;
        this.l1 = visualSearchHistoryViewModel;
    }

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        AnchorDetailResponse resp = (AnchorDetailResponse) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        InstantAnchorInfoCache.LIZLLL(resp, ((Aweme) aLambdaS247S0300000_24.l0).getAid(), (Function0) aLambdaS247S0300000_24.l1, (Function0) aLambdaS247S0300000_24.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        AnchorDetailResponse resp = (AnchorDetailResponse) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        InstantAnchorInfoCache.LIZLLL(resp, ((Aweme) aLambdaS247S0300000_24.l0).getAid(), (Function0) aLambdaS247S0300000_24.l1, (Function0) aLambdaS247S0300000_24.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        ((TextView) aLambdaS247S0300000_24.l1).setText(((CommentLongPressItemDelegate) aLambdaS247S0300000_24.l2).LIZJ((CommentActionParams) aLambdaS247S0300000_24.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        InterfaceC1094210eTI it = (InterfaceC1094210eTI) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new MusicQrCodeChannel((InterfaceC1094210eTI) aLambdaS247S0300000_24.l0, (Music) aLambdaS247S0300000_24.l1, (SharePackage) aLambdaS247S0300000_24.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        InterfaceC1094210eTI it = (InterfaceC1094210eTI) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new CommandSharePlatformChannel(ChallengeSharePackage.Companion.LIZLLL((Challenge) aLambdaS247S0300000_24.l0), (SharePackage) aLambdaS247S0300000_24.l2, (InterfaceC1094210eTI) aLambdaS247S0300000_24.l1, (C20662215mT) null, 24);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        InterfaceC1094210eTI it = (InterfaceC1094210eTI) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new MusicQrCodeChannel((InterfaceC1094210eTI) aLambdaS247S0300000_24.l0, (Music) aLambdaS247S0300000_24.l1, (SharePackage) aLambdaS247S0300000_24.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoShareQrImParams videoShareQrImParams = VideoShareQrImParams.INSTANCE;
        ShareQrcodeConfig shareQrcodeConfig = (ShareQrcodeConfig) aLambdaS247S0300000_24.l1;
        SharePackage sharePackage = (SharePackage) aLambdaS247S0300000_24.l2;
        C1090390eN8 c1090390eN8 = (C1090390eN8) aLambdaS247S0300000_24.l0;
        videoShareQrImParams.getClass();
        VideoShareQrImParams.LJJI(shareQrcodeConfig, sharePackage, c1090390eN8, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        String cid = ((Comment) aLambdaS247S0300000_24.l1).getCid();
        OpenHunterCommentLongPressPanelMethod openHunterCommentLongPressPanelMethod = (OpenHunterCommentLongPressPanelMethod) aLambdaS247S0300000_24.l2;
        InterfaceC1061660dcn interfaceC1061660dcn = (InterfaceC1061660dcn) aLambdaS247S0300000_24.l0;
        openHunterCommentLongPressPanelMethod.getClass();
        C1061950ddG.LIZ(new C1061960ddH("commentLongPressPanelJSBEvent", "commentLongPressPanel", null, "shown", cid, null, OpenHunterCommentLongPressPanelMethod.LIZ(interfaceC1061660dcn), null, null, null, ((InterfaceC1061660dcn) aLambdaS247S0300000_24.l0).getBusinessParams(), 932));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        String cid = ((Comment) aLambdaS247S0300000_24.l1).getCid();
        OpenHunterCommentLongPressPanelMethod openHunterCommentLongPressPanelMethod = (OpenHunterCommentLongPressPanelMethod) aLambdaS247S0300000_24.l2;
        InterfaceC1061660dcn interfaceC1061660dcn = (InterfaceC1061660dcn) aLambdaS247S0300000_24.l0;
        openHunterCommentLongPressPanelMethod.getClass();
        C1061950ddG.LIZ(new C1061960ddH("commentLongPressPanelJSBEvent", "commentLongPressPanel", null, "dismissed", cid, null, OpenHunterCommentLongPressPanelMethod.LIZ(interfaceC1061660dcn), null, null, null, null, 1956));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        if ((!C2396821IlR.LIZIZ.LJIIL() || !((CommentPageModule) aLambdaS247S0300000_24.l2).e.LJ) && ((CommentNestedLayout) aLambdaS247S0300000_24.l1).LJIILL()) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJIIJJI((FragmentActivity) aLambdaS247S0300000_24.l0);
            ((CommentNestedLayout) aLambdaS247S0300000_24.l1).LJIJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        if (!((CommentPageModule) aLambdaS247S0300000_24.l2).e.LJ && ((CommentNestedLayout) aLambdaS247S0300000_24.l1).LJIILL()) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJIIJJI((FragmentActivity) aLambdaS247S0300000_24.l0);
            if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() || C2396821IlR.LIZIZ.LJJ()) {
                ((CommentNestedLayout) aLambdaS247S0300000_24.l1).LJIJ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        if (CommentWatermarkHelper.LIZIZ((WatermarkVersion) aLambdaS247S0300000_24.l1).length() > 0) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS247S0300000_24.l0;
            View view = (View) aLambdaS247S0300000_24.l2;
            String strLIZIZ = CommentWatermarkHelper.LIZIZ((WatermarkVersion) aLambdaS247S0300000_24.l1);
            WatermarkVersion watermarkVersion = (WatermarkVersion) aLambdaS247S0300000_24.l1;
            C1615920s2l.LIZ(lifecycleOwner, strLIZIZ, new C1066550dkg(watermarkVersion, strLIZIZ, view), new C1066540dkf(watermarkVersion, strLIZIZ));
        } else {
            CommentWatermarkHelper.LIZLLL((WatermarkVersion) aLambdaS247S0300000_24.l1, "image_request_error");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        Integer num = (Integer) obj;
        RecyclerView recyclerView = (RecyclerView) aLambdaS247S0300000_24.l2;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS247S0300000_24.l0;
        Fragment fragment = (Fragment) aLambdaS247S0300000_24.l1;
        C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ(fragmentActivity);
        if (c1045850dDILIZIZ == null || !c1045850dDILIZIZ.f || (fragment instanceof ReplyTreeListFragment)) {
            Intrinsics.checkNotNull(num);
            recyclerView.smoothScrollToPosition(num.intValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        String aid;
        SsResponse resp = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        Aweme aweme = (Aweme) aLambdaS247S0300000_24.l0;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        ECFoodTakeoutAnchorCache.LIZLLL(resp, aid, (Function0) aLambdaS247S0300000_24.l2, (Function2) aLambdaS247S0300000_24.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        String aid;
        SsResponse it = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = (Aweme) aLambdaS247S0300000_24.l0;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        ECFoodTakeoutAnchorCache.LIZLLL(it, aid, (Function0) aLambdaS247S0300000_24.l2, (Function2) aLambdaS247S0300000_24.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        String aid;
        SsResponse it = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = (Aweme) aLambdaS247S0300000_24.l0;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        ECFoodTakeoutAnchorCache.LIZLLL(it, aid, (Function0) aLambdaS247S0300000_24.l2, (Function2) aLambdaS247S0300000_24.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        String aid;
        AnchorDetailResponse resp = (AnchorDetailResponse) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        Aweme aweme = (Aweme) aLambdaS247S0300000_24.l0;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        InstantAnchorInfoCache.LIZLLL(resp, aid, (Function0) aLambdaS247S0300000_24.l1, (Function0) aLambdaS247S0300000_24.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        int i;
        Throwable th = (Throwable) obj;
        Function1 function1 = (Function1) aLambdaS247S0300000_24.l1;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        if (((C1075100dyT) aLambdaS247S0300000_24.l2).LIZIZ == 1) {
            i = R.string.__res_0x7f11842b;
        } else {
            i = R.string.__res_0x7f118433;
        }
        C819590Vyk.LJFF((Context) aLambdaS247S0300000_24.l0, th, i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            OpenThirdPlatformUtil.LIZIZ((Activity) aLambdaS247S0300000_24.l0, (C1042500d7t) aLambdaS247S0300000_24.l2);
            Function1 function1 = (Function1) aLambdaS247S0300000_24.l1;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
        } else {
            Function1 function12 = (Function1) aLambdaS247S0300000_24.l1;
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Float f = (Float) CollectionsKt___CollectionsKt.getOrNull(LPPControlSpeedModule.j, iIntValue);
        if (f != null) {
            ((LPPControlSpeedModule) aLambdaS247S0300000_24.l2).LJJJIL((Context) aLambdaS247S0300000_24.l0, f.floatValue(), iIntValue);
            LongPressPanelCommonItemView longPressPanelCommonItemView = (LongPressPanelCommonItemView) aLambdaS247S0300000_24.l1;
            Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
            InterfaceC1279604sp interfaceC1279604sp = longPressPanelCommonItemView.p;
            if (interfaceC1279604sp != null) {
                interfaceC1279604sp.onClick(null);
            }
            ((LPPControlSpeedModule) aLambdaS247S0300000_24.l2).LJJII();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ThreadUtilsKt.runOnMainThread(new ALambdaS298S0300000_24((C1070780drV) aLambdaS247S0300000_24.l2, (LongPressPanelIMShareView) aLambdaS247S0300000_24.l1, (IMContact) aLambdaS247S0300000_24.l0, 23));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        C2082707z4 it = (C2082707z4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Boolean) ((Function0) aLambdaS247S0300000_24.l0).invoke()).booleanValue()) {
            ChapterPrefixTransform chapterPrefixTransform = ChapterPrefixTransform.b;
            VideoItemParams videoItemParams = (VideoItemParams) aLambdaS247S0300000_24.l2;
            QContext qContext = (QContext) aLambdaS247S0300000_24.l1;
            chapterPrefixTransform.getClass();
            ChapterPrefixTransform.LJII(videoItemParams, qContext);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        C2082707z4 it = (C2082707z4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Boolean) ((Function0) aLambdaS247S0300000_24.l0).invoke()).booleanValue()) {
            ChapterPrefixTransform chapterPrefixTransform = ChapterPrefixTransform.b;
            VideoItemParams videoItemParams = (VideoItemParams) aLambdaS247S0300000_24.l2;
            QContext qContext = (QContext) aLambdaS247S0300000_24.l1;
            chapterPrefixTransform.getClass();
            ChapterPrefixTransform.LJII(videoItemParams, qContext);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        IImShareService shareService;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            ImageSharePackage imageSharePackage = (ImageSharePackage) aLambdaS247S0300000_24.l1;
            IImShareCallback iImShareCallback = (IImShareCallback) aLambdaS247S0300000_24.l0;
            FloatingTipsParams floatingTipsParams = (FloatingTipsParams) aLambdaS247S0300000_24.l2;
            imageSharePackage.getExtras().putString("conversation_id", C1754620veT.LIZJ(iMUser.getUid()));
            IIMInternalService iIMInternalService = IMInternalProxy.get();
            if (iIMInternalService != null && (shareService = iIMInternalService.getShareService()) != null) {
                shareService.shareWithCallBack(imageSharePackage, CollectionsKt__CollectionsKt.mutableListOf(iMUser), iImShareCallback, floatingTipsParams);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        IImShareService shareService;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            ImageSharePackage imageSharePackage = (ImageSharePackage) aLambdaS247S0300000_24.l1;
            IImShareCallback iImShareCallback = (IImShareCallback) aLambdaS247S0300000_24.l0;
            FloatingTipsParams floatingTipsParams = (FloatingTipsParams) aLambdaS247S0300000_24.l2;
            imageSharePackage.getExtras().putString("conversation_id", C1754620veT.LIZJ(iMUser.getUid()));
            IIMInternalService iIMInternalService = IMInternalProxy.get();
            if (iIMInternalService != null && (shareService = iIMInternalService.getShareService()) != null) {
                shareService.shareWithCallBack(imageSharePackage, CollectionsKt__CollectionsKt.mutableListOf(iMUser), iImShareCallback, floatingTipsParams);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            CommentSharePanelHorSharePanelViewHolder commentSharePanelHorSharePanelViewHolder = (CommentSharePanelHorSharePanelViewHolder) aLambdaS247S0300000_24.l2;
            CommentLongPressImModel qModelComment = (CommentLongPressImModel) aLambdaS247S0300000_24.l0;
            commentSharePanelHorSharePanelViewHolder.getClass();
            Intrinsics.checkNotNullParameter(qModelComment, "qModelComment");
            if (!(qModelComment.f10671m instanceof FakeMoreIMContact)) {
                ((CommentSharePanelHorSharePanelViewHolder) aLambdaS247S0300000_24.l2).LJI((CommentLongPressImModel) aLambdaS247S0300000_24.l0, (C1069070dok) aLambdaS247S0300000_24.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        int i;
        Throwable th = (Throwable) obj;
        Function1 function1 = (Function1) aLambdaS247S0300000_24.l1;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        if (((C1075130dyW) aLambdaS247S0300000_24.l2).LIZIZ == 1) {
            i = R.string.__res_0x7f117816;
        } else {
            i = R.string.__res_0x7f11781c;
        }
        C819590Vyk.LJFF((Context) aLambdaS247S0300000_24.l0, th, i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        int i;
        Throwable th = (Throwable) obj;
        Function1 function1 = (Function1) aLambdaS247S0300000_24.l1;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        if (((C1074310dxC) aLambdaS247S0300000_24.l2).LIZIZ == 1) {
            i = R.string.__res_0x7f112497;
        } else {
            i = R.string.__res_0x7f11b4dc;
        }
        C819590Vyk.LJFF((Context) aLambdaS247S0300000_24.l0, th, i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap == null) {
            ((Function2) aLambdaS247S0300000_24.l1).invoke(-1, null);
            DuxToast.showToast(((ShareQrcodeConfig) aLambdaS247S0300000_24.l0).getContext(), "图片加载失败，请稍后再试", (Drawable) null);
            ((C1092190eQ2) aLambdaS247S0300000_24.l2).LIZ = 3;
        } else {
            ((C1092190eQ2) aLambdaS247S0300000_24.l2).LIZ = 5;
            ((Function2) aLambdaS247S0300000_24.l1).invoke(0, bitmap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        Throwable th = (Throwable) obj;
        CommentItemViewState commentItemViewState = (CommentItemViewState) aLambdaS247S0300000_24.l2;
        TranslateStatus translateStatus = TranslateStatus.TRANSLATE_ERROR;
        C1042140d7J.LJJI(commentItemViewState, translateStatus);
        Function2 function2 = (Function2) aLambdaS247S0300000_24.l0;
        if (function2 != null) {
            function2.invoke(translateStatus, (Comment) aLambdaS247S0300000_24.l1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request translate url error message: ");
        sb.append(th.getMessage());
        CommentLoggerBuilder commentLoggerBuilderLIZ = C1053070dOw.LIZ(StringBuilderCache.release(sb));
        commentLoggerBuilderLIZ.LJ("CommentTranslateHelper", "translate");
        commentLoggerBuilderLIZ.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Context context = ((VideoReplyPresenter) aLambdaS247S0300000_24.l2).c.getContext();
        final VideoReplyPresenter videoReplyPresenter = (VideoReplyPresenter) aLambdaS247S0300000_24.l2;
        final RecordConfig.Builder builder = (RecordConfig.Builder) aLambdaS247S0300000_24.l0;
        final CommentVideoModel commentVideoModel = (CommentVideoModel) aLambdaS247S0300000_24.l1;
        execute.asyncService(context, "", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.VideoReplyPresenter$processReplyWithVideoInner$3$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                Hive.INSTANCE.loadServiceByUser(ICommentService.class, "processReplyWithVideoInner", new ALambdaS961S0100000_24(videoReplyPresenter, 14));
                service.uiService().recordService().startRecord(videoReplyPresenter.c.getContext(), builder.build());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoComment: curAct=");
                sb.append(System.identityHashCode(videoReplyPresenter.c.b));
                sb.append(", cxt=");
                sb.append(System.identityHashCode(videoReplyPresenter.c.getContext()));
                sb.append(", isInCommentList=");
                sb.append(commentVideoModel.getPublishInCommentPanel());
                sb.append(", type=");
                sb.append(commentVideoModel.getType());
                sb.append(", curAid=");
                sb.append(commentVideoModel.getAwemeId());
                sb.append(", enterFrom=");
                sb.append(C1143070fk6.LIZJ);
                sb.append(", enter=");
                sb.append(commentVideoModel.getEnterMethod());
                C1053000dOp.LJI(StringBuilderCache.release(sb));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) updateViewState.LIZ);
        List list = (List) aLambdaS247S0300000_24.l1;
        CommentReplyButtonStruct commentReplyButtonStruct = (CommentReplyButtonStruct) aLambdaS247S0300000_24.l0;
        C1045120dC7 c1045120dC7 = (C1045120dC7) aLambdaS247S0300000_24.l2;
        List listSubList = list.subList(RangesKt___RangesKt.coerceAtMost(commentReplyButtonStruct.LJIILIIL(), list.size()), list.size());
        C1045200dCF c1045200dCFLJFF = c1045120dC7.LIZIZ.LJJIIJ.LJFF(commentReplyButtonStruct.LJI());
        if (c1045200dCFLJFF != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(listSubList);
            c1045200dCFLJFF.LIZJ = arrayList;
        }
        mutableList.removeAll(C1044780dBZ.LJIJ(listSubList));
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(mutableList);
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.AUTO_DIFF);
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        CommentListModuleState commentListModuleStateLIZIZ = ((DeleteCommentEventHandler) aLambdaS247S0300000_24.l2).LIZIZ();
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ((DeleteCommentEventHandler) aLambdaS247S0300000_24.l2).LIZIZ().LIZ);
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS247S0300000_24.l0;
        mutableList.subList(intRef.element, RangesKt___RangesKt.coerceAtMost(mutableList.size(), intRef.element + ((Ref.IntRef) aLambdaS247S0300000_24.l1).element)).clear();
        List list = CollectionsKt___CollectionsKt.toList(mutableList);
        commentListModuleStateLIZIZ.getClass();
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(list);
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.AUTO_DIFF);
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        CommentItemList commentItemList = (CommentItemList) obj;
        if (commentItemList != null) {
            CommentEmbedDataCenter commentEmbedDataCenter = (CommentEmbedDataCenter) aLambdaS247S0300000_24.l2;
            C1050140dKD c1050140dKD = (C1050140dKD) aLambdaS247S0300000_24.l0;
            Function1 function1 = (Function1) aLambdaS247S0300000_24.l1;
            List<? extends Comment> list = commentItemList.items;
            if (list != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(commentEmbedDataCenter.LJI.LIZ((Comment) it.next()));
                }
                C1050070dK6 c1050070dK6 = commentEmbedDataCenter.LIZLLL.get(c1050140dKD.LIZ);
                if (c1050070dK6 != null) {
                    c1050070dK6.LIZIZ = LoadMoreViewStateKt.LIZJ.invoke(Integer.valueOf(c1050070dK6.LIZIZ), new ALambdaS855S0100000_24(commentItemList, 335)).intValue();
                }
                function1.invoke(arrayList);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        String str;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentEmbedLoadMore: fetch err ");
        CommentRoot<?> commentRoot = ((C1049840dJj) aLambdaS247S0300000_24.l1).LJIJJ;
        if (commentRoot != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" error:");
        sb.append(it.getMessage());
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        C1050050dK4 c1050050dK4 = (C1050050dK4) aLambdaS247S0300000_24.l2;
        c1050050dK4.LJFF.put(((C1050070dK6) aLambdaS247S0300000_24.l0).LJFF, Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        CmtVhUiUpdateEvent cmtVhUiUpdateEvent;
        Comment it = (Comment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object obj2 = ((List) aLambdaS247S0300000_24.l1).get(0);
        if ((obj2 instanceof CmtVhUiUpdateEvent) && (cmtVhUiUpdateEvent = (CmtVhUiUpdateEvent) obj2) != null) {
            int i = C1042740d8H.LIZ[cmtVhUiUpdateEvent.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    CommentEmbedManager commentEmbedManager = (CommentEmbedManager) aLambdaS247S0300000_24.l2;
                    Object obj3 = (RecyclerView.ViewHolder) aLambdaS247S0300000_24.l0;
                    commentEmbedManager.getClass();
                    if (obj3 instanceof InterfaceC1041550d6M) {
                        ((InterfaceC1041550d6M) obj3).V();
                    }
                }
            } else {
                CommentEmbedManager commentEmbedManager2 = (CommentEmbedManager) aLambdaS247S0300000_24.l2;
                Object obj4 = (RecyclerView.ViewHolder) aLambdaS247S0300000_24.l0;
                commentEmbedManager2.getClass();
                if (obj4 instanceof InterfaceC1041550d6M) {
                    ((InterfaceC1041550d6M) obj4).LLLI();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String string = ((SharePackage) aLambdaS247S0300000_24.l2).getExtras().getString("benefit_land_page");
        if (string != null) {
            Context context = (Context) aLambdaS247S0300000_24.l0;
            SharePackage sharePackage = (SharePackage) aLambdaS247S0300000_24.l2;
            Map<String, String> map = (Map) aLambdaS247S0300000_24.l1;
            ECRouterService.INSTANCE.openSchema(context, C028B.LIZIZ(string, "group_info", sharePackage.getExtras().getString("benefit_group_info")));
            C1027220cjF.LIZIZ().getShareService().LJIJJ("ecom_module_click", map);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$29(kotlin.jvm.internal.ALambdaS247S0300000_24 r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.PitayaDoubleAnchorInfo r8 = (com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.PitayaDoubleAnchorInfo) r8
            java.lang.Object r0 = r7.l2
            com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.FeedsAnchorAbilityImpl r0 = (com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.FeedsAnchorAbilityImpl) r0
            r6 = 0
            if (r8 == 0) goto L76
            java.lang.String r5 = r8.getAwemeId()
        Ld:
            java.lang.Object r2 = r7.l1
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r2 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r2
            java.lang.Object r1 = r7.l0
            com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r1 = (com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene) r1
            r0.getClass()
            com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r0 = com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene.COMMENT
            if (r1 == r0) goto L5b
            r4 = 1
            if (r5 == 0) goto L74
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 != 0) goto L74
            r0 = 0
        L26:
            java.lang.String r3 = "FeedsAnchorAbilityImpl"
            if (r0 != 0) goto L6e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.getAweme()
            if (r0 == 0) goto L34
            java.lang.String r6 = r0.getAid()
        L34:
            boolean r0 = android.text.TextUtils.equals(r5, r6)
            if (r0 == 0) goto L6e
            X.0cfr r2 = r2.feedItemFragment
            if (r2 == 0) goto L5b
            X.0tQi r1 = X.C1328480kZ9.LIZ(r2)
            java.lang.Class<X.19Ka> r0 = X.InterfaceC21562519Ka.class
            X.03Hy r0 = r1.getAbility(r0)
            X.19Ka r0 = (X.InterfaceC21562519Ka) r0
            if (r0 == 0) goto L5e
            X.0ctC r0 = r0.LLLIIII()
            if (r0 == 0) goto L5e
            boolean r0 = r0.LIZ
            if (r0 != r4) goto L5e
            java.lang.String r0 = "isAlready DoubleLine"
            com.ss.android.agilelogger.ALog.i(r3, r0)
        L5b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5e:
            java.lang.String r0 = "startAnchorAnimation"
            com.ss.android.agilelogger.ALog.i(r3, r0)
            kotlin.jvm.internal.ALambdaS871S0100000_40 r1 = new kotlin.jvm.internal.ALambdaS871S0100000_40
            r0 = 83
            r1.<init>(r2, r0)
            com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt.runOnUIThread(r1)
            goto L5b
        L6e:
            java.lang.String r0 = "resultId is null or not equals awemeId"
            com.ss.android.agilelogger.ALog.i(r3, r0)
            goto L5b
        L74:
            r0 = 1
            goto L26
        L76:
            r5 = r6
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS247S0300000_24.invoke$29(kotlin.jvm.internal.ALambdaS247S0300000_24, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) throws Throwable {
        FrameLayout customTail = (FrameLayout) obj;
        Intrinsics.checkNotNullParameter(customTail, "$this$customTail");
        ((LPPBgPlaySettingsModule) aLambdaS247S0300000_24.l2).g = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Context) aLambdaS247S0300000_24.l0), R.layout.__res_0x7f0d092c, customTail, true), R.id.eo__res_0x7f0a22cb);
        DuxImageView duxImageView = ((LPPBgPlaySettingsModule) aLambdaS247S0300000_24.l2).g;
        if (duxImageView != null) {
            duxImageView.setVisibility(0);
        }
        DuxImageView duxImageView2 = ((LPPBgPlaySettingsModule) aLambdaS247S0300000_24.l2).g;
        LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        longPressPanelUtils.getClass();
        LongPressPanelUtils.LJIJ(longPressPanelUtils, duxImageView2, Integer.valueOf(LongPressPanelUtils.LJIIJ(iRoundToInt)), null, null, 12);
        ((LongPressPanelCommonItemView) aLambdaS247S0300000_24.l1).D1(((LPPBgPlaySettingsModule) aLambdaS247S0300000_24.l2).g);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        User author;
        Integer followStatus;
        Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
        boolean z = false;
        if (Result.m1873isSuccessimpl(objM1875unboximpl)) {
            if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                objM1875unboximpl = null;
            }
            SpecialFollowCommitResponse specialFollowCommitResponse = (SpecialFollowCommitResponse) objM1875unboximpl;
            if (specialFollowCommitResponse != null && (followStatus = specialFollowCommitResponse.getFollowStatus()) != null && followStatus.intValue() == 1 && !SpecialFollowFixExperiment.LIZ()) {
                DmtToast.makeNeutralToast(((LPPSpecialFollowModule) aLambdaS247S0300000_24.l1).LJIJ().LIZIZ(), R.string.__res_0x7f111c44, 1).show();
            }
        } else {
            DuxSwitch switchTail = ((LongPressPanelCommonItemView) aLambdaS247S0300000_24.l0).getSwitchTail();
            if (switchTail != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(switchTail, null);
            }
            LongPressPanelCommonItemView longPressPanelCommonItemView = (LongPressPanelCommonItemView) aLambdaS247S0300000_24.l0;
            Aweme aweme = ((LPPSpecialFollowModule) aLambdaS247S0300000_24.l1).getAweme();
            if (aweme != null && (author = aweme.getAuthor()) != null && author.specialFollowStatus == 1) {
                z = true;
            }
            longPressPanelCommonItemView.a2(z, (LPPSpecialFollowModule$onCreateViewNormal$view$1$1) aLambdaS247S0300000_24.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        int notificationIconResId;
        String ownerUserIdString;
        Long l = (Long) obj;
        ILiveService iLiveService = (ILiveService) aLambdaS247S0300000_24.l0;
        if (iLiveService != null) {
            Intrinsics.checkNotNull(l);
            notificationIconResId = iLiveService.getNotificationIconResId(l.longValue());
        } else {
            notificationIconResId = R.drawable.__res_0x7f081512;
        }
        OptionsDialogV2 optionsDialogV2 = (OptionsDialogV2) aLambdaS247S0300000_24.l2;
        Intrinsics.checkNotNull(l);
        optionsDialogV2.mLivePushStatus = l.longValue();
        OptionDescItemLayout optionDescItemLayout = ((OptionsDialogV2) aLambdaS247S0300000_24.l2).mLiveNotifyView;
        if (optionDescItemLayout != null) {
            int i = 0;
            optionDescItemLayout.LIZJ(new C1092220eQ5(notificationIconResId, R.string.__res_0x7f111adc, i, 12, i));
        }
        LiveNotifyAction liveNotifyAction = ((OptionsDialogV2) aLambdaS247S0300000_24.l2).mLiveNotifyAction;
        if (liveNotifyAction != null) {
            liveNotifyAction.i = l.longValue();
        }
        if (!((OptionsDialogV2) aLambdaS247S0300000_24.l2).mIsSendLog) {
            ILiveService iLiveService2 = (ILiveService) aLambdaS247S0300000_24.l0;
            if (iLiveService2 != null) {
                long jLongValue = l.longValue();
                Room room = (Room) aLambdaS247S0300000_24.l1;
                if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
                    ownerUserIdString = "0";
                }
                iLiveService2.logNotificationShow(jLongValue, ownerUserIdString, "long_press");
            }
            ((OptionsDialogV2) aLambdaS247S0300000_24.l2).mIsSendLog = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EmojiDetailParams.Builder builder = new EmojiDetailParams.Builder();
        Context context = ((C1053320dPL) aLambdaS247S0300000_24.l2).LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder.context(context);
        builder.emoji((Emoji) aLambdaS247S0300000_24.l1);
        builder.LIZ.LJJIJIIJIL = ((Comment) aLambdaS247S0300000_24.l0).getCid();
        builder.callerType(1);
        builder.commentEnterFrom("hotspot_discussion");
        builder.enterMethod("single_click");
        EmojiServiceImpl.LJJJJI().showEmojiDetailDialog(builder.build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        List<QUIModule> data = (List) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        ViewGroup viewGroup = ((LongPressSharePanelModel$getImFriendsPanelModel$socialListModel$1) aLambdaS247S0300000_24.l2).b;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        if (!data.isEmpty()) {
            ((View) aLambdaS247S0300000_24.l1).setVisibility(0);
        }
        for (QUIModule qUIModule : data) {
            LongPressSharePanelModel$getImFriendsPanelModel$socialListModel$1 longPressSharePanelModel$getImFriendsPanelModel$socialListModel$1 = (LongPressSharePanelModel$getImFriendsPanelModel$socialListModel$1) aLambdaS247S0300000_24.l2;
            longPressSharePanelModel$getImFriendsPanelModel$socialListModel$1.T((View) aLambdaS247S0300000_24.l1, qUIModule, (C1069070dok) aLambdaS247S0300000_24.l0, longPressSharePanelModel$getImFriendsPanelModel$socialListModel$1.getQContext().context(), 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        boolean z;
        AwemeEmojiReplyResponse awemeEmojiReplyResponse = (AwemeEmojiReplyResponse) obj;
        List<String> emojiList = awemeEmojiReplyResponse.getEmojiList();
        if (emojiList != null && !emojiList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        ((Function1) aLambdaS247S0300000_24.l1).invoke(Boolean.valueOf(!z));
        if (IMFastChatKeepShowExp.LIZ()) {
            Fragment fragment = ((VideoItemParams) aLambdaS247S0300000_24.l2).fragment;
            Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
            IMFastChatFragmentVM iMFastChatFragmentVMLIZ = C10881047g.LIZ(fragment);
            if (iMFastChatFragmentVMLIZ != null) {
                Aweme aweme = (Aweme) aLambdaS247S0300000_24.l0;
                Intrinsics.checkNotNull(awemeEmojiReplyResponse);
                iMFastChatFragmentVMLIZ.bl1(aweme, awemeEmojiReplyResponse);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        SharePackage sharePackageLIZIZ;
        if (((Boolean) obj).booleanValue()) {
            List<IMContact> list = (List) aLambdaS247S0300000_24.l0;
            C1069070dok c1069070dok = (C1069070dok) aLambdaS247S0300000_24.l1;
            for (IMContact iMContact : list) {
                C0MPW awemeComment = PlatformAbility.LIZIZ.getAwemeComment();
                AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
                if (abstractC1069060doj != null) {
                    sharePackageLIZIZ = abstractC1069060doj.LIZIZ();
                } else {
                    sharePackageLIZIZ = null;
                }
                awemeComment.LJIIJ(sharePackageLIZIZ, iMContact);
            }
            MultiShareEditPanelModelPresenter multiShareEditPanelModelPresenter = (MultiShareEditPanelModelPresenter) aLambdaS247S0300000_24.l2;
            multiShareEditPanelModelPresenter.U(multiShareEditPanelModelPresenter.b);
            Dialog dialog = ((C1069070dok) aLambdaS247S0300000_24.l1).e;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        InterfaceC1087000eHf interfaceC1087000eHf;
        AbsFragmentInfer dialogFragment;
        InterfaceC1087000eHf interfaceC1087000eHf2;
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC1069060doj abstractC1069060doj = ((SharePanelModel) aLambdaS247S0300000_24.l1).l;
        AbsFragmentInfer dialogFragment2 = null;
        if (abstractC1069060doj != null) {
            abstractC1069060doj.LIZLLL(it);
            if ((it instanceof InterfaceC1087000eHf) && (interfaceC1087000eHf2 = (InterfaceC1087000eHf) it) != null) {
                dialogFragment2 = interfaceC1087000eHf2.getDialogFragment();
            }
            abstractC1069060doj.LIZLLL = dialogFragment2;
        }
        final ShareParams shareParams = (ShareParams) aLambdaS247S0300000_24.l0;
        final LiveSharePackage liveSharePackage = (LiveSharePackage) aLambdaS247S0300000_24.l2;
        it.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0eSA
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                IRoom room;
                String anchorId;
                Long lValueOf;
                String shareEnterFrom;
                String str;
                IRoom room2;
                IBaseUser owner;
                InterfaceC1093570eSG shareDialogListener = shareParams.getShareDialogListener();
                if (shareDialogListener != null) {
                    shareDialogListener.f();
                }
                EventBus.getDefault().register(LiveSharePackage.f);
                C20675815of.LIZJ(liveSharePackage, "one_level", false);
                ShareParams shareParams2 = shareParams;
                if (shareParams2 != null && shareParams2.isNeedShareToDiary()) {
                    ShareParams shareParams3 = shareParams;
                    String enterMethod = null;
                    if (shareParams3 != null) {
                        room = shareParams3.getRoom();
                    } else {
                        room = null;
                    }
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    if (room == null || (anchorId = room.getAnchorId()) == null) {
                        anchorId = null;
                    }
                    eventMapBuilder.appendParam("anchor_id", anchorId);
                    if (room != null) {
                        lValueOf = Long.valueOf(room.getId());
                    } else {
                        lValueOf = null;
                    }
                    eventMapBuilder.appendParam("room_id", String.valueOf(lValueOf));
                    if (shareParams3 != null) {
                        shareEnterFrom = shareParams3.getShareEnterFrom();
                    } else {
                        shareEnterFrom = null;
                    }
                    eventMapBuilder.appendParam("enter_from_merge", String.valueOf(shareEnterFrom));
                    eventMapBuilder.appendParam("event_page", "live_detail");
                    if (shareParams3 != null) {
                        enterMethod = shareParams3.getEnterMethod();
                    }
                    eventMapBuilder.appendParam("enter_method", String.valueOf(enterMethod));
                    eventMapBuilder.appendParam("request_page", "click_share_button");
                    if (shareParams3 != null && (room2 = shareParams3.getRoom()) != null && (owner = room2.getOwner()) != null && owner.isFollowing()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    eventMapBuilder.appendParam("is_fans", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_share_to_diary_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackageKt", "com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackageKt", "logShareToDailyBtnShow", "(Lcom/bytedance/android/livehostapi/business/depend/share/ShareParams;)V", ProfileManager.VERSION);
                    if (shareParams3 != null) {
                        shareParams3.setShareEnterMethod("click_share_button");
                    }
                }
            }
        });
        if ((it instanceof InterfaceC1087000eHf) && (interfaceC1087000eHf = (InterfaceC1087000eHf) it) != null && (dialogFragment = interfaceC1087000eHf.getDialogFragment()) != null) {
            dialogFragment.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0eLG
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    LiveSharePackage.f.LJIIL();
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        boolean z;
        Lifecycle.Event it = (Lifecycle.Event) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initCommentList: 监听当前生命周期的变化，targetState为:");
        sb.append(it.getTargetState());
        C1200500hEj.LIZIZ("SearchAiContentCommentModule", StringBuilderCache.release(sb));
        ((SearchAiOriginalCommentModule) aLambdaS247S0300000_24.l2).B = it.getTargetState().isAtLeast(Lifecycle.State.RESUMED);
        SearchAiOriginalCommentModule searchAiOriginalCommentModule = (SearchAiOriginalCommentModule) aLambdaS247S0300000_24.l2;
        if (searchAiOriginalCommentModule.B && searchAiOriginalCommentModule.C) {
            z = true;
        } else {
            z = false;
        }
        searchAiOriginalCommentModule.O0(z);
        if (!((Ref.BooleanRef) aLambdaS247S0300000_24.l0).element) {
            ((SearchAiOriginalCommentModule) aLambdaS247S0300000_24.l2).K0((FrameLayout) aLambdaS247S0300000_24.l1);
        } else {
            ((SearchAiOriginalCommentModule) aLambdaS247S0300000_24.l2).K0(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        boolean zLIZIZ;
        String replyToUserName;
        User user;
        String strLIZIZ;
        InterfaceC1039280d2h interfaceC1039280d2h;
        C1039340d2n setState = (C1039340d2n) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ((ReplyRelationComponent) aLambdaS247S0300000_24.l2);
        if (vHSharedDataComponentLIZIZ != null && (interfaceC1039280d2h = vHSharedDataComponentLIZIZ.LJII) != null) {
            zLIZIZ = interfaceC1039280d2h.LIZIZ(((ReplyRelationComponent) aLambdaS247S0300000_24.l2).LJIILIIL);
        } else {
            zLIZIZ = false;
        }
        Comment comment = ((ReplyRelationComponent) aLambdaS247S0300000_24.l2).LJIILIIL;
        String str = "";
        if (comment != null && (user = comment.getUser()) != null && (strLIZIZ = UserNameUtils.LIZIZ(user, "")) != null) {
            str = strLIZIZ;
        }
        Comment comment2 = ((ReplyRelationComponent) aLambdaS247S0300000_24.l2).LJIILIIL;
        String labelText = null;
        if (comment2 != null) {
            replyToUserName = comment2.getReplyToUserName();
        } else {
            replyToUserName = null;
        }
        Comment comment3 = ((ReplyRelationComponent) aLambdaS247S0300000_24.l2).LJIILIIL;
        if (comment3 != null) {
            labelText = comment3.getLabelText();
        }
        String str2 = (String) ((Ref.ObjectRef) aLambdaS247S0300000_24.l1).element;
        String str3 = (String) ((Ref.ObjectRef) aLambdaS247S0300000_24.l0).element;
        setState.getClass();
        return new C1039340d2n(zLIZIZ, str, replyToUserName, labelText, str3, str2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        List list = (List) obj;
        try {
            if (list == null) {
                ((Function1) aLambdaS247S0300000_24.l0).invoke(-1);
                ((VisualSearchHistoryViewModel) aLambdaS247S0300000_24.l2).Zk1().setValue(HistoryState.ERROR);
            } else if (list.isEmpty()) {
                ((Function1) aLambdaS247S0300000_24.l0).invoke(0);
                ((VisualSearchHistoryViewModel) aLambdaS247S0300000_24.l2).Zk1().setValue(HistoryState.EMPTY);
            } else {
                ((Function1) aLambdaS247S0300000_24.l0).invoke(Integer.valueOf(list.size()));
                ((Function1) aLambdaS247S0300000_24.l1).invoke(list);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis1.vm.VisualSearchHistoryViewModel$getScanHistory$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ((Function1) aLambdaS247S0300000_24.l0).invoke(-1);
            ((VisualSearchHistoryViewModel) aLambdaS247S0300000_24.l2).Zk1().setValue(HistoryState.ERROR);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        String copiedResultString = (String) obj;
        Intrinsics.checkNotNullParameter(copiedResultString, "copiedResultString");
        C1856210yIK c1856210yIK = LinkShareToThirdDialogFragment.Companion;
        String string = ((ShareToThirdAppAction) aLambdaS247S0300000_24.l2).b.getExtras().getString("enter_from");
        if (string == null) {
            string = "";
        }
        String identifier = ((ShareToThirdAppAction) aLambdaS247S0300000_24.l2).b.getIdentifier();
        int i = ((Ref.IntRef) aLambdaS247S0300000_24.l1).element;
        int type = DialogType.DEFAULT.getType();
        c1856210yIK.getClass();
        LinkShareToThirdDialogFragment linkShareToThirdDialogFragmentLIZ = C1856210yIK.LIZ(copiedResultString, string, identifier, i, true, type, null, null);
        FragmentManager supportFragmentManager = ((FragmentActivity) ((Context) aLambdaS247S0300000_24.l0)).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        linkShareToThirdDialogFragmentLIZ.showAllowingStateLoss(supportFragmentManager, "ShareToThirdDialogFragment");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        ((ImageView) aLambdaS247S0300000_24.l0).clearAnimation();
        if (((Boolean) obj).booleanValue()) {
            ((ImageView) aLambdaS247S0300000_24.l0).setImageResource(R.drawable.__res_0x7f08303f);
            ((ImageView) aLambdaS247S0300000_24.l0).startAnimation(((NewSharePanelDialog) aLambdaS247S0300000_24.l2).createSaveLoadingAnimation());
            ((TextView) aLambdaS247S0300000_24.l1).setText(R.string.__res_0x7f112a3a);
            ((TextView) aLambdaS247S0300000_24.l1).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((NewSharePanelDialog) aLambdaS247S0300000_24.l2).requireContext(), R.color.__res_0x7f060187));
        } else {
            ((ImageView) aLambdaS247S0300000_24.l0).setImageResource(R.drawable.__res_0x7f0829b1);
            ((TextView) aLambdaS247S0300000_24.l1).setText(R.string.__res_0x7f112a37);
            ((TextView) aLambdaS247S0300000_24.l1).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((NewSharePanelDialog) aLambdaS247S0300000_24.l2).requireContext(), R.color.TextPrimary));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        ((ImageView) aLambdaS247S0300000_24.l0).clearAnimation();
        if (((Boolean) obj).booleanValue()) {
            ((ImageView) aLambdaS247S0300000_24.l0).setImageResource(R.drawable.__res_0x7f08303f);
            ((ImageView) aLambdaS247S0300000_24.l0).startAnimation(((NewSharePanelDialog) aLambdaS247S0300000_24.l2).createSaveLoadingAnimation());
            ((TextView) aLambdaS247S0300000_24.l1).setText(R.string.__res_0x7f112a3a);
            ((TextView) aLambdaS247S0300000_24.l1).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((NewSharePanelDialog) aLambdaS247S0300000_24.l2).requireContext(), R.color.__res_0x7f06178e));
        } else {
            ((ImageView) aLambdaS247S0300000_24.l0).setImageResource(R.drawable.__res_0x7f0829b1);
            ((TextView) aLambdaS247S0300000_24.l1).setText(R.string.__res_0x7f112a37);
            ((TextView) aLambdaS247S0300000_24.l1).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((NewSharePanelDialog) aLambdaS247S0300000_24.l2).requireContext(), R.color.TextPrimary));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        String strLIZIZ;
        TranslateBaseResponse translateBaseResponse = (TranslateBaseResponse) obj;
        if (translateBaseResponse != null && (strLIZIZ = translateBaseResponse.LIZIZ()) != null && strLIZIZ.length() > 0) {
            ((CommentItemViewState) aLambdaS247S0300000_24.l2).LIZIZ().LJIILIIL(translateBaseResponse.LIZIZ());
            ((CommentItemViewState) aLambdaS247S0300000_24.l2).LIZIZ().LJIILJJIL(translateBaseResponse.LIZ());
            CommentItemViewState commentItemViewState = (CommentItemViewState) aLambdaS247S0300000_24.l2;
            TranslateStatus translateStatus = TranslateStatus.TRANSLATED_SHOW;
            C1042140d7J.LJJI(commentItemViewState, translateStatus);
            Function2 function2 = (Function2) aLambdaS247S0300000_24.l0;
            if (function2 != null) {
                function2.invoke(translateStatus, (Comment) aLambdaS247S0300000_24.l1);
            }
        } else {
            CommentItemViewState commentItemViewState2 = (CommentItemViewState) aLambdaS247S0300000_24.l2;
            TranslateStatus translateStatus2 = TranslateStatus.TRANSLATE_ERROR;
            C1042140d7J.LJJI(commentItemViewState2, translateStatus2);
            CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("request translate url is null");
            commentLoggerBuilderLIZIZ.LJ("CommentTranslateHelper", "translate");
            commentLoggerBuilderLIZIZ.LIZLLL();
            Function2 function22 = (Function2) aLambdaS247S0300000_24.l0;
            if (function22 != null) {
                function22.invoke(translateStatus2, (Comment) aLambdaS247S0300000_24.l1);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$13(kotlin.jvm.internal.ALambdaS247S0300000_24 r12, java.lang.Object r13) {
        /*
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState r13 = (com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState) r13
            java.lang.String r0 = "$this$updateViewState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.Object r0 = r12.l1
            java.util.List r0 = (java.util.List) r0
            java.util.List r2 = kotlin.collections.CollectionsKt.toMutableList(r0)
            java.lang.Object r4 = r12.l2
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.realtree.defaultprocessor.DefaultCommentRealTreeInsertProcessor r4 = (com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.realtree.defaultprocessor.DefaultCommentRealTreeInsertProcessor) r4
            java.lang.Object r3 = r12.l0
            com.ss.android.ugc.aweme.comment.model.CommentPublishTipsItem r3 = (com.ss.android.ugc.aweme.comment.model.CommentPublishTipsItem) r3
            java.util.Iterator r1 = r2.iterator()
            r6 = 0
        L1c:
            boolean r0 = r1.hasNext()
            r5 = -1
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r1.next()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.comment.model.CommentPublishTipsItem
            if (r0 != 0) goto L2f
            int r6 = r6 + 1
            goto L1c
        L2e:
            r6 = -1
        L2f:
            r11 = 0
            if (r6 == r5) goto L5c
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel r0 = r4.LIZ
            com.ss.android.ugc.aweme.comment.model.CommentPublishTipsItem r1 = r0.nl1()
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData r0 = r4.LIZIZ
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r7 = r0.LJII()
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData r0 = r4.LIZIZ
            com.ss.android.ugc.aweme.comment.root.CommentRoot r8 = r0.LJFF()
            if (r1 == 0) goto L91
            com.ss.android.ugc.aweme.comment.model.Comment r9 = r1.LIZ()
        L4a:
            java.lang.String r10 = "repeat_comment"
            if (r1 == 0) goto L8f
            java.lang.Integer r11 = r1.LJ()
            java.lang.Integer r12 = r1.LIZJ()
        L56:
            X.C1032360crX.LIZIZ(r7, r8, r9, r10, r11, r12)
            r2.remove(r6)
        L5c:
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r3.LIZ()
            r4.getClass()
            int r0 = X.AbstractC1045040dBz.LIZIZ(r0, r2)
            if (r0 == r5) goto Ld0
            int r4 = r0 + 1
            int r6 = r2.size()
        L6f:
            if (r4 >= r6) goto L95
            java.lang.Object r1 = r2.get(r4)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.comment.model.CommentItemViewState
            if (r0 == 0) goto L93
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r1 = (com.ss.android.ugc.aweme.comment.model.CommentItemViewState) r1
            if (r1 == 0) goto L93
            java.util.Map<java.lang.Integer, java.lang.Integer> r0 = X.C03BX.LIZ
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r1.getComment()
            if (r0 == 0) goto L93
            int r1 = X.C03BX.LIZ(r0)
            r0 = 2
            if (r1 != r0) goto L93
            int r4 = r4 + 1
            goto L6f
        L8f:
            r12 = r11
            goto L56
        L91:
            r9 = r11
            goto L4a
        L93:
            if (r4 != r5) goto L99
        L95:
            int r4 = r2.size()
        L99:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r2, r4)
            com.ss.android.ugc.aweme.comment.api.ICommentItem r0 = (com.ss.android.ugc.aweme.comment.api.ICommentItem) r0
            if (r0 == 0) goto Lab
            int r1 = r0.getViewType()
            r0 = 11
            if (r1 != r0) goto Lab
            int r4 = r4 + 1
        Lab:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r2, r4)
            com.ss.android.ugc.aweme.comment.api.ICommentItem r0 = (com.ss.android.ugc.aweme.comment.api.ICommentItem) r0
            boolean r0 = X.C1045560dCp.LIZ(r0)
            if (r0 == 0) goto Lba
            r2.remove(r4)
        Lba:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r2, r4)
            com.ss.android.ugc.aweme.comment.api.ICommentItem r0 = (com.ss.android.ugc.aweme.comment.api.ICommentItem) r0
            if (r0 == 0) goto Lcd
            int r1 = r0.getViewType()
            r0 = 502(0x1f6, float:7.03E-43)
            if (r1 != r0) goto Lcd
            r2.remove(r4)
        Lcd:
            r2.add(r4, r3)
        Ld0:
            r13.getClass()
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState r1 = com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState.LIZ(r2)
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState$ActionType r0 = com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState.ActionType.AUTO_DIFF
            r1.LIZIZ(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS247S0300000_24.invoke$13(kotlin.jvm.internal.ALambdaS247S0300000_24, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        Integer numValueOf;
        List<? extends Comment> list;
        CommentItemList commentItemList = (CommentItemList) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentEmbedLoadMore: fetch success ");
        if (commentItemList != null && (list = commentItemList.items) != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        if (commentItemList != null) {
            C1050050dK4 c1050050dK4 = (C1050050dK4) aLambdaS247S0300000_24.l2;
            C1050070dK6 commentLoadMore = (C1050070dK6) aLambdaS247S0300000_24.l0;
            InterfaceC1050150dKE interfaceC1050150dKE = (InterfaceC1050150dKE) aLambdaS247S0300000_24.l1;
            RecyclerView.Adapter adapter = c1050050dK4.LIZJ.getAdapter();
            if (adapter != null) {
                List<Object> items = c1050050dK4.LJ.getItems();
                List<? extends Object> items2 = CollectionsKt___CollectionsKt.toMutableList((Collection) items);
                List<? extends Comment> list2 = commentItemList.items;
                if (list2 != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(c1050050dK4.LIZLLL.LIZ((Comment) it.next()));
                    }
                    Intrinsics.checkNotNullParameter(items2, "items");
                    Intrinsics.checkNotNullParameter(commentLoadMore, "commentLoadMore");
                    items2.addAll(C602602Gn.LIZ(items2, new ALambdaS908S0100000_24(commentLoadMore, 242)), arrayList);
                }
                c1050050dK4.LJ.LLILIL(items2);
                C1680806bL.LIZ(adapter, items, items2);
                interfaceC1050150dKE.LJJI(LoadMoreViewStateKt.LIZJ.invoke(Integer.valueOf(commentLoadMore.LIZIZ), new ALambdaS855S0100000_24(commentItemList, 339)).intValue());
            }
        }
        ((C1050050dK4) aLambdaS247S0300000_24.l2).LJFF.put(((C1050070dK6) aLambdaS247S0300000_24.l0).LJFF, Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        String aid;
        String authorUid;
        Bitmap bitmapCopy;
        InterfaceC1665920tLP interfaceC1665920tLPLIZ;
        Bitmap bitmapLIZIZ;
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Context context = ((RelativeLayout) aLambdaS247S0300000_24.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Aweme aweme = (Aweme) aLambdaS247S0300000_24.l0;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = (Aweme) aLambdaS247S0300000_24.l0;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        VisualSearchParams visualSearchParams = new VisualSearchParams(((PinchVisualSearchPresenter) aLambdaS247S0300000_24.l2).LJJIJL().getEventType(), "visual_clear_screen_mode", null, "clear_screen_mode", null, aid, authorUid, "result", 0, Float.valueOf(-1.0f), null, null, 1, 1, Boolean.FALSE, null, null, 0, 0L, null, null, C407360FrP.LIZ((Aweme) aLambdaS247S0300000_24.l0), Boolean.FALSE, null, null, null, "scan", null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null);
        View viewAl1 = ((C1071640dst) ((PinchVisualSearchPresenter) aLambdaS247S0300000_24.l2).l.getValue()).al1();
        if (viewAl1 != null && (interfaceC1665920tLPLIZ = C1071620dsr.LIZ(viewAl1)) != null && (bitmapLIZIZ = interfaceC1665920tLPLIZ.LIZIZ()) != null) {
            bitmapCopy = bitmapLIZIZ.copy(Bitmap.Config.RGB_565, true);
        } else {
            bitmapCopy = null;
        }
        execute.LLLLLJLJLL(context, visualSearchParams, bitmapCopy);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        String string;
        SharePackage sharePackage;
        Bundle extras;
        if (((Boolean) obj).booleanValue()) {
            C677260Qaf c677260Qaf = (C677260Qaf) aLambdaS247S0300000_24.l2;
            View view = (View) ((Ref.ObjectRef) aLambdaS247S0300000_24.l1).element;
            c677260Qaf.getClass();
            if (IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getShareService().LLIFFJFJJ() && view != null) {
                view.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(c677260Qaf, 2951));
            }
            C677260Qaf c677260Qaf2 = (C677260Qaf) aLambdaS247S0300000_24.l2;
            DmtTextView dmtTextView = (DmtTextView) ((Ref.ObjectRef) aLambdaS247S0300000_24.l0).element;
            if (dmtTextView == null) {
                c677260Qaf2.getClass();
            } else {
                C1082370eAC c1082370eAC = c677260Qaf2.a;
                SharePackage sharePackage2 = null;
                if (c1082370eAC != null && (sharePackage = c1082370eAC.LIZLLL) != null && (extras = sharePackage.getExtras()) != null) {
                    string = extras.getString("im_share_notice_text");
                } else {
                    string = null;
                }
                C1082370eAC c1082370eAC2 = c677260Qaf2.a;
                if (c1082370eAC2 != null) {
                    sharePackage2 = c1082370eAC2.LIZLLL;
                }
                String strLIZIZ = IMShareUtils.LIZIZ(sharePackage2);
                if ((string != null && string.length() != 0) || (strLIZIZ != null && strLIZIZ.length() != 0)) {
                    Context context = c677260Qaf2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    dmtTextView.setText(IMShareUtils.LJFF(dmtTextView, string, strLIZIZ, context));
                    dmtTextView.setVisibility(0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        String strLJJIJ = null;
        if (bitmap != null) {
            Map<Integer, TokenCert> map = C20696915s4.LIZ;
            TokenCert tokenCertLIZ = C20696915s4.LIZ(Integer.valueOf(((ShareQrcodeConfig) aLambdaS247S0300000_24.l1).LIZIZ));
            IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
            if (iShareUtilServiceLJJJLIIL != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("group_qr_code");
                sb.append(System.currentTimeMillis());
                strLJJIJ = iShareUtilServiceLJJJLIIL.LJJIJ(bitmap, StringBuilderCache.release(sb), tokenCertLIZ);
            }
            if (((ShareQrcodeConfig) aLambdaS247S0300000_24.l1).getContext() instanceof FragmentActivity) {
                CommonShareQrCodeDialog commonShareQrCodeDialog = new CommonShareQrCodeDialog(((ShareQrcodeConfig) aLambdaS247S0300000_24.l1).getContext(), (ShareQrcodeConfig) aLambdaS247S0300000_24.l1, 32, (C1090390eN8) aLambdaS247S0300000_24.l0, (SharePackage) aLambdaS247S0300000_24.l2, strLJJIJ, "type_emoji", null);
                Activity context = ((ShareQrcodeConfig) aLambdaS247S0300000_24.l1).getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                commonShareQrCodeDialog.show(((FragmentActivity) context).getSupportFragmentManager(), "GroupShareQrCodeDialog");
                ((ShareQrcodeConfig) aLambdaS247S0300000_24.l1).getDymModel().setDialog(commonShareQrCodeDialog);
                C1090390eN8 c1090390eN8 = (C1090390eN8) aLambdaS247S0300000_24.l0;
                if (c1090390eN8 != null) {
                    c1090390eN8.LIZJ();
                }
            } else {
                IMLog2.LIZJ(IMModuleTag.GROUP_CHAT, "context is not FragmentActivity");
            }
        } else {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, ((ShareQrcodeConfig) aLambdaS247S0300000_24.l1).getContext(), ((ShareQrcodeConfig) aLambdaS247S0300000_24.l1).getContext().getString(R.string.__res_0x7f114a6a), null, null, 0, false, null, false, 252, null);
            IMLog2.LJIIJ(IMModuleTag.GROUP_CHAT, "getSaveBitmap is null", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        CommentListModuleState.ActionType actionType;
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        C1045130dC8 c1045130dC8 = (C1045130dC8) aLambdaS247S0300000_24.l2;
        List list = (List) aLambdaS247S0300000_24.l0;
        C1045210dCG c1045210dCG = (C1045210dCG) aLambdaS247S0300000_24.l1;
        ArrayList arrayList = new ArrayList();
        ((ArrayList) c1045130dC8.LIZIZ.LJIILIIL).clear();
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1045200dCF c1045200dCF = (C1045200dCF) obj2;
            c1045130dC8.LIZIZ.LIZLLL(c1045200dCF, arrayList, false);
            int size = list.size();
            if (C1042320d7b.LIZ() && i < size - 1) {
                arrayList.add(new CommentDividerItem());
            }
            ((ArrayList) c1045130dC8.LIZIZ.LJIILIIL).addAll(c1045200dCF.LIZIZ());
            i = i2;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ICommentItem iCommentItem = (ICommentItem) it.next();
            if (iCommentItem instanceof CommentItemViewState) {
                CommentItemViewState commentItemViewState = (CommentItemViewState) iCommentItem;
                c1045130dC8.LIZIZ(commentItemViewState, commentItemViewState.getComment(), c1045210dCG.LIZLLL, false);
            }
        }
        Aweme awemeById = null;
        c1045130dC8.LIZIZ.LIZ(null, arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C1045200dCF) it2.next()).LIZ);
        }
        CommentListVMData commentListVMData = c1045130dC8.LIZIZ;
        commentListVMData.getClass();
        C1046610dEW c1046610dEW = new C1046610dEW("replyCommentDataManager addFetchList data", null);
        c1046610dEW.LIZ.put("originCommentsSize", String.valueOf(arrayList2.size()));
        c1046610dEW.LIZ.put("originDataSize", String.valueOf(commentListVMData.LJJIIJ.LJIILJJIL() - arrayList2.size()));
        Iterator it3 = arrayList2.iterator();
        while (true) {
            if (it3.hasNext()) {
                awemeById = AwemeService.LJIJI().getAwemeById(((Comment) it3.next()).getAwemeId());
                if (awemeById != null) {
                    break;
                }
            } else if (awemeById != null) {
                break;
            }
        }
        c1046610dEW.LJ = awemeById.getAid();
        c1046610dEW.LIZ.put("afterDataSize", String.valueOf(commentListVMData.LJJIIJ.LJIILJJIL()));
        c1046610dEW.LIZ.put("afterAdapterSize", String.valueOf(arrayList.size()));
        C1064340dh7.LIZIZ.LIZIZ("commentlog_panel_show_list", c1046610dEW, ReportType.NORMAL);
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) updateViewState.LIZ);
        mutableList.addAll(arrayList);
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(mutableList);
        int i3 = C1045410dCa.LIZ[c1045210dCG.LIZJ.ordinal()];
        if (i3 == 1 || i3 != 2) {
            actionType = CommentListModuleState.ActionType.REPLACE;
        } else {
            actionType = CommentListModuleState.ActionType.APPEND;
        }
        commentListModuleStateLIZ.LIZIZ(actionType);
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) throws Throwable {
        int i;
        FrameLayout customTail = (FrameLayout) obj;
        Intrinsics.checkNotNullParameter(customTail, "$this$customTail");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Context) aLambdaS247S0300000_24.l0), R.layout.__res_0x7f0d092e, customTail, true);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.eph);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.epi);
        boolean z = !C1671290tU4.LJIIIIZZ(((LPPListenAwemeModule) aLambdaS247S0300000_24.l2).LJIL().getAweme());
        int i2 = 0;
        if (duxTextView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            duxTextView.setVisibility(i);
        }
        if (z) {
            if (duxTextView != null) {
                duxTextView.setTextSpec(DuxTextView.TextSpec.P1);
                duxTextView.setText((String) BgPlayCopyRightEntranceOpt.LIZJ.getValue());
            }
            if (((LPPListenAwemeModule) aLambdaS247S0300000_24.l2).LJIL().LIZ() && !((LPPListenAwemeModule) aLambdaS247S0300000_24.l2).LJIL().H0.LIZIZ()) {
                LongPressPanelUtils.LIZ.getClass();
                LongPressPanelUtils.LJIILLIIL(duxTextView, null);
            }
            if (((Boolean) BgPlayCopyRightEntranceOpt.LIZLLL.getValue()).booleanValue() && duxTextView != null) {
                ViewExtensionFunctionsKt.setMargin(duxTextView, -1, -1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1);
            }
            ((LongPressPanelCommonItemView) aLambdaS247S0300000_24.l1).E1(duxTextView);
        }
        Lazy lazy = BgPlayCopyRightEntranceOpt.LIZLLL;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            if (imageView != null) {
                if (!((Boolean) lazy.getValue()).booleanValue()) {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                longPressPanelUtils.getClass();
                LongPressPanelUtils.LJIJ(longPressPanelUtils, imageView, Integer.valueOf(LongPressPanelUtils.LJIIJ(iRoundToInt)), null, null, 12);
            }
            ((LongPressPanelCommonItemView) aLambdaS247S0300000_24.l1).D1(imageView);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int followStatus;
        String uid;
        IMUser iMUser;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = "0";
        if (((Comment) aLambdaS247S0300000_24.l0).getEmoji() == null) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        if (!C1044620dBJ.LJJIJIIJI((Comment) aLambdaS247S0300000_24.l0)) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        if (C1044620dBJ.LJJIJIIJI((Comment) aLambdaS247S0300000_24.l0) || C1044620dBJ.LJIJJ((Comment) aLambdaS247S0300000_24.l0) == null) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        if (((Comment) aLambdaS247S0300000_24.l0).getCommentAudio() == null) {
            obj5 = "0";
        } else {
            obj5 = ProfileManager.VERSION;
        }
        Emoji emoji = ((Comment) aLambdaS247S0300000_24.l0).getEmoji();
        String string = null;
        if (emoji != null) {
            string = Long.valueOf(emoji.getId()).toString();
        }
        it.put("emoji_id", string);
        it.put("contain_gif", obj2);
        it.put("contain_video", obj4);
        it.put("contain_image", obj3);
        it.put("contain_audio", obj5);
        IMContact iMContact = (IMContact) aLambdaS247S0300000_24.l1;
        if ((iMContact instanceof IMUser) && (iMUser = (IMUser) iMContact) != null) {
            followStatus = iMUser.getFollowStatus();
        } else {
            followStatus = -1;
        }
        it.put("relation_tag", String.valueOf(followStatus));
        User userLIZIZ = ((CommentRoot) aLambdaS247S0300000_24.l2).LIZIZ();
        if (userLIZIZ != null && (uid = userLIZIZ.getUid()) != null) {
            if (PlatformAbility.LIZIZ.getAccount().LIZIZ(uid)) {
                str = ProfileManager.VERSION;
            }
            it.put("is_author", str);
        }
        String sortTags = ((Comment) aLambdaS247S0300000_24.l0).getSortTags();
        if (sortTags != null && sortTags.length() != 0) {
            it.put("sort_tags", sortTags);
        }
        String parentSortTags = ((Comment) aLambdaS247S0300000_24.l0).getParentSortTags();
        if (parentSortTags != null && parentSortTags.length() != 0) {
            it.put("parent_sort_tags", parentSortTags);
        }
        it.put("is_ai_comment", String.valueOf(((Comment) aLambdaS247S0300000_24.l0).getAiCloneComment()));
        it.put("is_reply_ai_comment", String.valueOf(((Comment) aLambdaS247S0300000_24.l0).getReplyAiCloneComment()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        String aid;
        int awemeType;
        String str;
        String mid;
        MusicModel musicModelConvertToMusicModel;
        String stickerIDs;
        int videoLength;
        int iIntValue;
        String aid2;
        AVUploadMiscInfoStruct uploadMiscInfoStruct;
        String str2;
        Integer intOrNull;
        Video video;
        Music music;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        ReuseMusicAction reuseMusicAction = (ReuseMusicAction) aLambdaS247S0300000_24.l2;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS247S0300000_24.l0;
        SharePackage sharePackage = (SharePackage) aLambdaS247S0300000_24.l1;
        reuseMusicAction.getClass();
        if ((fragmentActivity instanceof FragmentActivity) && fragmentActivity != null) {
            Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            IMusicRecordService recordService = C1337670kny.LIZIZ.getRecordService();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Bundle bundle = new Bundle();
            Aweme aweme = reuseMusicAction.a;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            bundle.putString("aweme_id", aid);
            Aweme aweme2 = reuseMusicAction.a;
            if (aweme2 != null) {
                awemeType = aweme2.getAwemeType();
            } else {
                awemeType = 0;
            }
            bundle.putInt("aweme_type", awemeType);
            if (recordService != null) {
                Aweme aweme3 = reuseMusicAction.a;
                if (aweme3 != null && (music = aweme3.getMusic()) != null) {
                    musicModelConvertToMusicModel = music.convertToMusicModel();
                } else {
                    musicModelConvertToMusicModel = null;
                }
                Aweme aweme4 = reuseMusicAction.a;
                if (aweme4 != null) {
                    stickerIDs = aweme4.getStickerIDs();
                } else {
                    stickerIDs = null;
                }
                Aweme aweme5 = reuseMusicAction.a;
                if (aweme5 != null && (video = aweme5.getVideo()) != null) {
                    videoLength = video.getVideoLength();
                } else {
                    videoLength = -1;
                }
                Aweme aweme6 = reuseMusicAction.a;
                if (aweme6 != null && (uploadMiscInfoStruct = aweme6.getUploadMiscInfoStruct()) != null && (str2 = uploadMiscInfoStruct.musicBeginTime) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 0;
                }
                Aweme aweme7 = reuseMusicAction.a;
                if (aweme7 != null) {
                    aid2 = aweme7.getAid();
                } else {
                    aid2 = null;
                }
                str = string;
                recordService.startRecord(fragmentActivity, fragmentActivity, musicModelConvertToMusicModel, stickerIDs, videoLength, iIntValue, "similarly_shoot", aid2, string, null, bundle, reuseMusicAction.b);
            } else {
                str = string;
            }
            try {
                Music music2 = reuseMusicAction.a.getMusic();
                String str3 = "";
                if (music2 == null || (mid = music2.getMid()) == null) {
                    mid = "";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("creation_id", str);
                eventMapBuilderNewBuilder.appendParam("shoot_way", "similarly_shoot");
                eventMapBuilderNewBuilder.appendParam("enter_from", reuseMusicAction.b);
                eventMapBuilderNewBuilder.appendParam("music_id", mid);
                String string2 = sharePackage.getExtras().getString("enter_method");
                if (string2 != null) {
                    str3 = string2;
                }
                eventMapBuilderNewBuilder.appendParam("enter_method", str3);
                eventMapBuilderNewBuilder.appendParam("author_id", reuseMusicAction.a.getAuthorUid());
                eventMapBuilderNewBuilder.appendParam("is_ui_shoot", Boolean.FALSE);
                eventMapBuilderNewBuilder.appendParam("prop_id", C16EO.LJJIJIIJIL(reuseMusicAction.a));
                eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIIZI(0, reuseMusicAction.a.getAid())));
                eventMapBuilderNewBuilder.appendParam("group_id", reuseMusicAction.a.getAid());
                eventMapBuilderNewBuilder.appendParam("from_group_id", reuseMusicAction.a.getAid());
                eventMapBuilderNewBuilder.appendParam("last_group_id", reuseMusicAction.a.getAid());
                eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideMobService().onEventV3("shoot", eventMapBuilderNewBuilder.builder());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.re.dou.sha.imp.act1.reu2", "msho4", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("ReuseMusicAction", th);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS247S0300000_24 aLambdaS247S0300000_24, Object obj) {
        boolean z;
        CommentItemViewState commentItemViewState;
        Comment comment;
        Class<?> clsLIZ;
        String cid;
        CommentRoot<?> commentRoot;
        Aweme awemeLIZIZ;
        LinkDiggData linkDiggData;
        CommentDiggResponse commentDiggResponse = (CommentDiggResponse) obj;
        CommentRoot<?> commentRoot2 = ((InteractiveViewModel) aLambdaS247S0300000_24.l2).LIZLLL;
        int i = 1;
        if (commentRoot2 != null && C1052020dNF.LJIILJJIL(commentRoot2)) {
            z = true;
        } else {
            z = false;
        }
        Long lValueOf = null;
        if (z) {
            if (commentDiggResponse != null) {
                cid = commentDiggResponse.getCid();
            } else {
                cid = null;
            }
            if (Intrinsics.areEqual(cid, "10") && (commentRoot = ((InteractiveViewModel) aLambdaS247S0300000_24.l2).LIZLLL) != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && (linkDiggData = awemeLIZIZ.linkDiggData) != null) {
                Long diggCount = linkDiggData.getDiggCount();
                if (diggCount != null) {
                    long jLongValue = diggCount.longValue();
                    if (Intrinsics.areEqual(linkDiggData.getUserDigged(), Boolean.TRUE)) {
                        i = -1;
                    }
                    lValueOf = Long.valueOf(RangesKt___RangesKt.coerceAtLeast(jLongValue + i, 0L));
                }
                linkDiggData.setDiggCount(lValueOf);
                Boolean userDigged = linkDiggData.getUserDigged();
                Boolean bool = Boolean.FALSE;
                linkDiggData.setUserDigged(Boolean.valueOf(Intrinsics.areEqual(userDigged, bool)));
                linkDiggData.setUserBuried(bool);
            }
        }
        List list = (List) aLambdaS247S0300000_24.l0;
        InteractiveViewModel interactiveViewModel = (InteractiveViewModel) aLambdaS247S0300000_24.l2;
        C1040310d4M c1040310d4M = (C1040310d4M) aLambdaS247S0300000_24.l1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC1040320d4N interfaceC1040320d4N = (InterfaceC1040320d4N) ((LinkedHashMap) interactiveViewModel.LIZ).get(Integer.valueOf(((Number) it.next()).intValue()));
            if (interfaceC1040320d4N != null) {
                interfaceC1040320d4N.LIZLLL(c1040310d4M, commentDiggResponse);
            }
        }
        ICommentItem iCommentItem = ((InteractiveViewModel) aLambdaS247S0300000_24.l2).LJFF;
        if ((iCommentItem instanceof CommentItemViewState) && (commentItemViewState = (CommentItemViewState) iCommentItem) != null && (comment = commentItemViewState.getComment()) != null) {
            Map<Class<?>, SyncableRegister> map = C1043700d9p.LIZ;
            Class<?> clazz = comment.getClass();
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            SyncableRegister syncableRegister = (SyncableRegister) ((LinkedHashMap) C1043700d9p.LIZ).get(clazz);
            if (syncableRegister != null && (clsLIZ = syncableRegister.LIZ()) != null) {
                InterfaceC1043720d9r interfaceC1043720d9r = (InterfaceC1043720d9r) ((LinkedHashMap) C1043710d9q.LIZIZ).get(clsLIZ);
                if (interfaceC1043720d9r == null) {
                    interfaceC1043720d9r = C1043730d9s.LIZ;
                }
                Intrinsics.checkNotNull(interfaceC1043720d9r, "null cannot be cast to non-null type com.ss.android.ugc.aweme.arch.observex.RxObservable<T of com.ss.android.ugc.aweme.arch.observex.ObservableManager.getRxObservable>");
                interfaceC1043720d9r.LIZIZ(comment);
            }
            InterfaceC1043740d9t interfaceC1043740d9tLIZ = C1043700d9p.LIZ(comment);
            if (interfaceC1043740d9tLIZ != null) {
                C1043710d9q.LIZ(interfaceC1043740d9tLIZ).LIZIZ(comment);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Syncable not found for ");
                sb.append(comment.getClass().getSimpleName());
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        }
        ((InteractiveViewModel) aLambdaS247S0300000_24.l2).LJIIIZ = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(Aweme aweme, Aweme aweme2, Function0<Unit> function0, Function0<Unit> function02) {
        super(1);
        this.$t = function02;
        this.l0 = aweme;
        this.l1 = aweme2;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(InterfaceC1094210eTI interfaceC1094210eTI, Music music, SharePackage sharePackage, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1094210eTI;
        this.l1 = music;
        this.l2 = sharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(Comment comment, Comment comment2, IMContact iMContact, CommentRoot<?> commentRoot) {
        super(1);
        this.$t = commentRoot;
        this.l0 = comment;
        this.l1 = comment2;
        this.l2 = iMContact;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(List list, List<? extends Comment> list2, CommentReplyButtonStruct commentReplyButtonStruct, C1045120dC7 c1045120dC7) {
        super(1);
        this.$t = c1045120dC7;
        this.l1 = list;
        this.l0 = list2;
        this.l2 = commentReplyButtonStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(SharePanelModel sharePanelModel, ShareParams shareParams, LiveSharePackage liveSharePackage, int i) {
        super(1);
        this.$t = i;
        this.l1 = sharePanelModel;
        this.l0 = shareParams;
        this.l2 = liveSharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS247S0300000_24(Function2 function2, Function2<? super Integer, ? super Bitmap, Unit> function22, ShareQrcodeConfig shareQrcodeConfig, C1092190eQ2 c1092190eQ2) {
        super(1);
        this.$t = c1092190eQ2;
        this.l1 = function2;
        this.l0 = function22;
        this.l2 = shareQrcodeConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(RelativeLayout relativeLayout, Aweme aweme, PinchVisualSearchPresenter pinchVisualSearchPresenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = relativeLayout;
        this.l0 = aweme;
        this.l2 = pinchVisualSearchPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS247S0300000_24(LPPSpecialFollowModule lPPSpecialFollowModule, LongPressPanelCommonItemView longPressPanelCommonItemView, LPPSpecialFollowModule$onCreateViewNormal$view$1$1 lPPSpecialFollowModule$onCreateViewNormal$view$1$1, int i) {
        super(1);
        this.$t = i;
        this.l1 = lPPSpecialFollowModule;
        this.l0 = longPressPanelCommonItemView;
        this.l2 = lPPSpecialFollowModule$onCreateViewNormal$view$1$1;
    }
}
