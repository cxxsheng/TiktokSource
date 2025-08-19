package kotlin.jvm.internal;

import X.AnonymousClass0436;
import X.C052Y;
import X.C053M;
import X.C053O;
import X.C053P;
import X.C05BR;
import X.C05L6;
import X.C05SO;
import X.C05WA;
import X.C06ZD;
import X.C0HHR;
import X.C0MU8;
import X.C0QY6;
import X.C1070420dqv;
import X.C1109750esM;
import X.C1126504Ma;
import X.C1163504a6;
import X.C1163604a7;
import X.C1185104da;
import X.C11ET;
import X.C1241740iJF;
import X.C1262004pz;
import X.C1264704qQ;
import X.C1264804qR;
import X.C1300104w8;
import X.C1328630kZO;
import X.C1389190m94;
import X.C1449205f5;
import X.C1449705fA;
import X.C1471605ih;
import X.C1477505je;
import X.C1499005n7;
import X.C1499305nA;
import X.C1499605nD;
import X.C1500005nH;
import X.C1501005nR;
import X.C1503905nu;
import X.C1504205nx;
import X.C1740710vI2;
import X.C1754050vdY;
import X.C1756906nc;
import X.C1773190w8Q;
import X.C1867610yai;
import X.C1972707hK;
import X.C1987907jm;
import X.C20048813Pv;
import X.C2359291HGy;
import X.C264480AHz;
import X.C289910BHu;
import X.C383001Ub;
import X.C693490R2a;
import X.C826900WPd;
import X.C882420Ycn;
import X.C941030aUE;
import X.InterfaceC1108100eph;
import X.InterfaceC1110690ets;
import X.InterfaceC1162704Zy;
import X.InterfaceC1876707Go;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS1S0400000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import Y.AConsumerS90S0100000_2;
import Y.AObjectS142S0100000_2;
import Y.AObjectS64S0200000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub;
import com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient;
import com.bytedance.android.ec.adapter.api.player.IECPlayerView;
import com.bytedance.android.ec.core.widget.liveboxview.HybridLiveBoxView;
import com.bytedance.android.gamecp.business.comment.CommentReplyListView;
import com.bytedance.android.gamecp.business.comment.data.CommentDetail;
import com.bytedance.android.gamecp.business.comment.data.EvaluationInfo;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.CommentDeleteConfirmDialog;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.GamePromoteCommentDetailAdapterV2;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.model.GPTrackAction;
import com.bytedance.android.gamecp.common.ui.actionsheet.ActionSheetBuilder;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.livepkaudience.dialog.PkWithAudienceSettingDialog;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.config.LIVE_GUEST_SEND_GIFT_RULE;
import com.bytedance.android.livesdk.interactivity.api.anchorsetting.CommentSettingDialog;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.RoomChatChannelCreator;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.ResolutionServiceWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.gamecp.cloudgame_impl.dialog.CloudGameSimpleDialog;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.ECLiveBoxForLynx;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.HybridLiveBoxForLynxV2;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.adapter.DownloadedAdapter;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.adapter.DownloadingAdapter;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.DownloadedFragment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.DownloadingFragment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.UserInfoComponent;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupinvite.GroupInviteTitleCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase.ShareTitleState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.FeedVoipShareInviteViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.model.FeedVoipShareContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerHomePageCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerHomePageState;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg.ChatBGPreviewSettingDialog;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.emojiupload.colect.CollectToEmojiHelper;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgBaseViewHolder;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.listen.guide.component.FirstListenAwemeGuideComponent;
import com.ss.android.ugc.aweme.lvideo.DiversionInfo;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView;
import com.ss.android.ugc.aweme.notification.disturb.NoticeConfigApi;
import com.ss.android.ugc.aweme.notification.disturb.NoticeConfigModel;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.adapter.delegate.decorator.DislikeDelegateDecorator;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumTagLayout;
import com.ss.android.ugc.aweme.poi.ui.comment.CommentGradeAutoWarpAdapter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.quick.presenter.ProfileFeedBottomCollectPresenter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabPublishGuideComponent;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingKeyboardFragment;
import com.ss.android.ugc.aweme.shortvideo.payment.presenter.PreviewTimeConfigPresenter;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeConfigStruct;
import com.ss.android.ugc.aweme.teen.commonfeed.flashmob.FlashMobDetailRVAdapter;
import com.ss.android.ugc.aweme.teen.commonfeed.flashmob.FlashMobDetailViewModel;
import com.ss.android.ugc.aweme.teen.notice.message.BasicNoticeViewHolder;
import com.ss.android.ugc.aweme.teen.notice.message.TeenNoticeMoreFragment;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootScene;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.watchlater.fragment.BaseListFragment;
import com.ss.android.ugc.aweme.watchlater.quick.presenter.WatchLaterRecDataPresenter$upsertWatchLater$1;
import com.ss.android.ugc.aweme.watchlater.utils.WatchLaterDiversionUtils;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.view.anim.Dimension;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class ALambdaS475S0200000_2 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(C1264704qQ c1264704qQ, C1264804qR c1264804qR, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1264704qQ;
        this.l1 = c1264804qR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(C05L6 c05l6, CommentGradeAutoWarpAdapter commentGradeAutoWarpAdapter, int i) {
        super(1);
        this.$t = i;
        this.l0 = c05l6;
        this.l1 = commentGradeAutoWarpAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(C05WA c05wa, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = c05wa;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(C1503905nu c1503905nu, BaseListFragment baseListFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1503905nu;
        this.l1 = baseListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(C1504205nx c1504205nx, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1504205nx;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS475S0200000_2(InterfaceC1110690ets interfaceC1110690ets, InterfaceC1110690ets interfaceC1110690ets2, Ref.ObjectRef<DuxPopupNotice> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = interfaceC1110690ets;
        this.l0 = interfaceC1110690ets2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(Activity activity, DuxPopupNotice.Builder builder, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(Activity activity, IMContact iMContact, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = iMContact;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS475S0200000_2(Activity activity, Activity activity2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l0 = activity;
        this.l1 = activity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(View view, DuxTextView duxTextView, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l0 = duxTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(View view, ProfileFeedBottomCollectPresenter profileFeedBottomCollectPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = profileFeedBottomCollectPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(View view, PaymentSettingKeyboardFragment paymentSettingKeyboardFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = paymentSettingKeyboardFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS475S0200000_2(View view, View view2, Ref.ObjectRef<C1499005n7> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = view;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(ViewGroup viewGroup, C693490R2a c693490R2a, int i) {
        super(1);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = c693490R2a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(ViewGroup viewGroup, View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(FrameLayout frameLayout, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = frameLayout;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(FragmentActivity fragmentActivity, EditText editText, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = editText;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(RecyclerView.ViewHolder viewHolder, DislikeDelegateDecorator dislikeDelegateDecorator, int i) {
        super(1);
        this.$t = i;
        this.l0 = viewHolder;
        this.l1 = dislikeDelegateDecorator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS475S0200000_2(HybridLiveBoxView hybridLiveBoxView, HybridLiveBoxView hybridLiveBoxView2, Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = hybridLiveBoxView;
        this.l0 = hybridLiveBoxView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(CommentReplyListView commentReplyListView, CommentDetail commentDetail, int i) {
        super(1);
        this.$t = i;
        this.l1 = commentReplyListView;
        this.l0 = commentDetail;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2, RecyclerView.ViewHolder viewHolder, int i) {
        super(1);
        this.$t = i;
        this.l1 = gamePromoteCommentDetailAdapterV2;
        this.l0 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(ReplayABSToolBarPresenter replayABSToolBarPresenter, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = replayABSToolBarPresenter;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS475S0200000_2(RoomChatChannelCreator roomChatChannelCreator, RoomChatChannelCreator roomChatChannelCreator2, InterfaceC1162704Zy<Room> interfaceC1162704Zy) {
        super(1);
        this.$t = interfaceC1162704Zy;
        this.l1 = roomChatChannelCreator;
        this.l0 = roomChatChannelCreator2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(RoomChatChannelCreator roomChatChannelCreator, RoomContext roomContext, int i) {
        super(1);
        this.$t = i;
        this.l1 = roomChatChannelCreator;
        this.l0 = roomContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(ResolutionServiceWidget resolutionServiceWidget, Room room, int i) {
        super(1);
        this.$t = i;
        this.l1 = resolutionServiceWidget;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(Room room, DataCenter dataCenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = room;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(DuxButton duxButton, View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = duxButton;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(DuxPopupNotice.Builder builder, C1109750esM c1109750esM, int i) {
        super(1);
        this.$t = i;
        this.l0 = builder;
        this.l1 = c1109750esM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS475S0200000_2(ECLiveBoxForLynx eCLiveBoxForLynx, ECLiveBoxForLynx eCLiveBoxForLynx2, Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = eCLiveBoxForLynx;
        this.l0 = eCLiveBoxForLynx2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS475S0200000_2(HybridLiveBoxForLynxV2 hybridLiveBoxForLynxV2, HybridLiveBoxForLynxV2 hybridLiveBoxForLynxV22, Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = hybridLiveBoxForLynxV2;
        this.l0 = hybridLiveBoxForLynxV22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(DownloadedAdapter.DownloadingEntranceViewHolder downloadingEntranceViewHolder, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = downloadingEntranceViewHolder;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(DownloadedFragment downloadedFragment, DownloadedAdapter downloadedAdapter, int i) {
        super(1);
        this.$t = i;
        this.l1 = downloadedFragment;
        this.l0 = downloadedAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(Aweme aweme, FlashMobDetailRVAdapter flashMobDetailRVAdapter, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = flashMobDetailRVAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(UserInfoComponent userInfoComponent, User user, int i) {
        super(1);
        this.$t = i;
        this.l1 = userInfoComponent;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(StrangerHomePageCellLogic strangerHomePageCellLogic, Drawable drawable, int i) {
        super(1);
        this.$t = i;
        this.l1 = strangerHomePageCellLogic;
        this.l0 = drawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(ChatBGPreviewSettingDialog chatBGPreviewSettingDialog, Conversation conversation, int i) {
        super(1);
        this.$t = i;
        this.l1 = chatBGPreviewSettingDialog;
        this.l0 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(OwnerMsgBaseViewHolder ownerMsgBaseViewHolder, Message message, int i) {
        super(1);
        this.$t = i;
        this.l1 = ownerMsgBaseViewHolder;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(FirstListenAwemeGuideComponent firstListenAwemeGuideComponent, DuxPopupNotice.Builder builder, int i) {
        super(1);
        this.$t = i;
        this.l1 = firstListenAwemeGuideComponent;
        this.l0 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(PostTabPublishGuideComponent postTabPublishGuideComponent, C11ET c11et, int i) {
        super(1);
        this.$t = i;
        this.l1 = postTabPublishGuideComponent;
        this.l0 = c11et;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(PreviewTimeConfigPresenter previewTimeConfigPresenter, DuxTextView duxTextView, int i) {
        super(1);
        this.$t = i;
        this.l1 = previewTimeConfigPresenter;
        this.l0 = duxTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(NoticeConfigStruct noticeConfigStruct, C1262004pz c1262004pz, int i) {
        super(1);
        this.$t = i;
        this.l0 = noticeConfigStruct;
        this.l1 = c1262004pz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(BasicNoticeViewHolder basicNoticeViewHolder, BaseNotice baseNotice, int i) {
        super(1);
        this.$t = i;
        this.l1 = basicNoticeViewHolder;
        this.l0 = baseNotice;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(NewCoverTextRootScene newCoverTextRootScene, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = newCoverTextRootScene;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS475S0200000_2(Map map, Map<String, String> map2, PkWithAudienceSettingDialog pkWithAudienceSettingDialog) {
        super(1);
        this.$t = pkWithAudienceSettingDialog;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS475S0200000_2(Function0 function0, Function0<Unit> function02, Function0<Unit> function03) {
        super(1);
        this.$t = function03;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS475S0200000_2(Function1 function1, Function1<? super Boolean, Unit> function12, Context context) {
        super(1);
        this.$t = context;
        this.l1 = function1;
        this.l0 = function12;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS475S0200000_2(kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1<? super X.C1443470nYc, kotlin.Unit> r4, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 4: goto Lf;
                case 5: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS475S0200000_2.<init>(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS475S0200000_2(Function2 function2, Function2<? super String, ? super Map<String, ? extends Object>, Unit> function22, ECLiveBoxForLynx eCLiveBoxForLynx) {
        super(1);
        this.$t = eCLiveBoxForLynx;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS475S0200000_2(Function2 function2, Function2<? super String, ? super Map<String, ? extends Object>, Unit> function22, HybridLiveBoxForLynxV2 hybridLiveBoxForLynxV2) {
        super(1);
        this.$t = hybridLiveBoxForLynxV2;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(Ref.IntRef intRef, CommentSettingDialog commentSettingDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = intRef;
        this.l1 = commentSettingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS475S0200000_2(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, GroupInviteTitleCellLogic groupInviteTitleCellLogic) {
        super(1);
        this.$t = groupInviteTitleCellLogic;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS475S0200000_2(Ref.ObjectRef objectRef, Ref.ObjectRef<Job> objectRef2, Ref.ObjectRef<Job> objectRef3) {
        super(1);
        this.$t = objectRef3;
        this.l0 = objectRef;
        this.l1 = objectRef2;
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
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        RoomChatChannelCreator roomChatChannelCreator = (RoomChatChannelCreator) aLambdaS475S0200000_2.l1;
        Object model = ModelXCastToKt.toModel((FlexModel) ((InterfaceC1162704Zy) aLambdaS475S0200000_2.l0).getValue());
        Intrinsics.checkNotNull(model);
        roomChatChannelCreator.LJFF((Room) model);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        C1126504Ma inviteInfo = (C1126504Ma) obj;
        Intrinsics.checkNotNullParameter(inviteInfo, "inviteInfo");
        ((RoomChatChannelCreator) aLambdaS475S0200000_2.l1).LIZJ(inviteInfo.LIZ);
        final RoomContext roomContext = (RoomContext) aLambdaS475S0200000_2.l0;
        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.04PF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                roomContext.ko1().setValue(null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            ((FrameLayout) aLambdaS475S0200000_2.l1).setBackground(ContextCompat.getDrawable(((Fragment) aLambdaS475S0200000_2.l0).requireContext(), num.intValue()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        final ViewGroup viewGroup = (ViewGroup) aLambdaS475S0200000_2.l0;
        if (viewGroup != null) {
            final View view = (View) aLambdaS475S0200000_2.l1;
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.04Wg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view2 = view;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                }
            }, 1000L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ((DuxButton) aLambdaS475S0200000_2.l0).setIcon(new BitmapDrawable(((View) aLambdaS475S0200000_2.l1).getContext().getResources(), bitmap));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        StrangerHomePageState setState = (StrangerHomePageState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(((StrangerHomePageCellLogic) aLambdaS475S0200000_2.l1).clickListener, (Drawable) aLambdaS475S0200000_2.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        DialogFragment it = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ChatBGPreviewSettingDialog) aLambdaS475S0200000_2.l1).submit((Conversation) aLambdaS475S0200000_2.l0, false);
        C1754050vdY.LJ().LJLIIIL();
        it.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        DialogFragment it = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ChatBGPreviewSettingDialog) aLambdaS475S0200000_2.l1).submit((Conversation) aLambdaS475S0200000_2.l0, true);
        C1754050vdY.LJ().LJLIIIL();
        it.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PoiUgcFlowFeedView poiUgcFlowFeedView = (PoiUgcFlowFeedView) aLambdaS475S0200000_2.l1;
        Context context = it.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        poiUgcFlowFeedView.LJJLL(context, (PoiUgcFeedItem) aLambdaS475S0200000_2.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        ((PoiAlbumTagLayout) aLambdaS475S0200000_2.l1).LIZJ(((Number) obj).intValue(), (Function1) aLambdaS475S0200000_2.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        Function0 proxy = (Function0) obj;
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        View view = (View) aLambdaS475S0200000_2.l0;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(proxy, (ProfileFeedBottomCollectPresenter) aLambdaS475S0200000_2.l1, 898));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        ((PostTabPublishGuideComponent) aLambdaS475S0200000_2.l1).LJIIJ(view, 2, (C11ET) aLambdaS475S0200000_2.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        List<? extends SearchHistory> list = (List) obj;
        if (list != null) {
            C05WA c05wa = (C05WA) aLambdaS475S0200000_2.l1;
            c05wa.j = list;
            c05wa.i2((FragmentActivity) aLambdaS475S0200000_2.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            ((C05WA) aLambdaS475S0200000_2.l1).k = bool.booleanValue();
            ((C05WA) aLambdaS475S0200000_2.l1).i2((FragmentActivity) aLambdaS475S0200000_2.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            ((C05WA) aLambdaS475S0200000_2.l1).l = bool.booleanValue();
            ((C05WA) aLambdaS475S0200000_2.l1).i2((FragmentActivity) aLambdaS475S0200000_2.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        final ViewGroup viewGroup = (ViewGroup) aLambdaS475S0200000_2.l0;
        final C693490R2a c693490R2a = (C693490R2a) aLambdaS475S0200000_2.l1;
        return AnonymousClass0436.LIZJ(parent, new Function3<TextView, TextView, TextView, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.dylite.theme.adapter.ThemeTabAdapter$ThemeTabContentViewHolder$providePageStateView$providers$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(TextView textView, TextView textView2, TextView textView3) {
                TextView title = textView;
                TextView desc = textView2;
                TextView button = textView3;
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(desc, "desc");
                Intrinsics.checkNotNullParameter(button, "button");
                title.setVisibility(8);
                desc.setText(R.string.__res_0x7f11b489);
                button.setText(R.string.__res_0x7f11b495);
                button.setTextSize(14.0f);
                ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
                layoutParams.height = (int) C1300104w8.LIZ(viewGroup.getContext(), 25.0f);
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, layoutParams);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(c693490R2a, 3901));
                return Unit.INSTANCE;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f084a2c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2((InterfaceC1110690ets) aLambdaS475S0200000_2.l1, (Ref.ObjectRef) aLambdaS475S0200000_2.l0, 169));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setText(((Activity) aLambdaS475S0200000_2.l0).getString(R.string.__res_0x7f112d7d, ((IMContact) aLambdaS475S0200000_2.l1).getDisplayName()));
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE)) {
            ((Function2) aLambdaS475S0200000_2.l0).invoke("play", null);
            ((ECLiveBoxForLynx) aLambdaS475S0200000_2.l1).handlePoster(true);
        } else {
            ((Function2) aLambdaS475S0200000_2.l0).invoke("pause", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE)) {
            ((Function2) aLambdaS475S0200000_2.l0).invoke("play", null);
            ((HybridLiveBoxForLynxV2) aLambdaS475S0200000_2.l1).handlePoster(true);
        } else {
            ((Function2) aLambdaS475S0200000_2.l0).invoke("pause", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ecc);
        imageView.setImageTintList(null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2((DuxPopupNotice.Builder) aLambdaS475S0200000_2.l0, (C1109750esM) aLambdaS475S0200000_2.l1, 598));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        ShareTitleState setState = (ShareTitleState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new ShareTitleState((String) ((Ref.ObjectRef) aLambdaS475S0200000_2.l0).element, Integer.valueOf(((GroupInviteTitleCellLogic) aLambdaS475S0200000_2.l1).getTextColor()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FeedVoipShareContent feedVoipShareContent = ((FeedVoipShareInviteViewHolder) aLambdaS475S0200000_2.l1).R4;
        if (feedVoipShareContent != null) {
            feedVoipShareContent.setRemoteRoomAlive(zBooleanValue);
        }
        ((FeedVoipShareInviteViewHolder) aLambdaS475S0200000_2.l1).o4(zBooleanValue);
        FeedVoipShareInviteViewHolder feedVoipShareInviteViewHolder = (FeedVoipShareInviteViewHolder) aLambdaS475S0200000_2.l1;
        ContentViewContainer contentViewContainer = feedVoipShareInviteViewHolder.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS16S0200000_2(feedVoipShareInviteViewHolder, (C0MU8) aLambdaS475S0200000_2.l0, 642));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        WeakReference<Activity> weakReference;
        final Activity activity;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CollectToEmojiHelper) aLambdaS475S0200000_2.l1).LIZJ((Aweme) aLambdaS475S0200000_2.l0, it);
        CollectToEmojiHelper collectToEmojiHelper = (CollectToEmojiHelper) aLambdaS475S0200000_2.l1;
        final Dialog dialog = collectToEmojiHelper.LIZJ;
        if (dialog != null && (weakReference = collectToEmojiHelper.LIZ) != null && (activity = weakReference.get()) != null) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.04RM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!activity.isFinishing() && dialog.isShowing()) {
                        dialog.dismiss();
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        FirstListenAwemeGuideComponent firstListenAwemeGuideComponent = (FirstListenAwemeGuideComponent) aLambdaS475S0200000_2.l1;
        DuxPopupNotice.Builder builder = (DuxPopupNotice.Builder) aLambdaS475S0200000_2.l0;
        firstListenAwemeGuideComponent.getClass();
        imageView.setImageResource(R.drawable.__res_0x7f082ecc);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.TextReverse));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(builder, 3016));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ecc);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS475S0200000_2.l0, R.color.TextReverse));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2((DuxPopupNotice.Builder) aLambdaS475S0200000_2.l1, 3126));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE != null && c941030aUE.statusCode == 0) {
            T t2 = c941030aUE.data;
            if (t2 != 0) {
                ((Function1) aLambdaS475S0200000_2.l1).invoke(t2);
            }
        } else {
            ((Function1) aLambdaS475S0200000_2.l0).invoke(new Throwable());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        C1477505je build = (C1477505je) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        Context context = ((RecyclerView.ViewHolder) aLambdaS475S0200000_2.l0).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        build.getClass();
        build.LIZ = context;
        DislikeDelegateDecorator dislikeDelegateDecorator = (DislikeDelegateDecorator) aLambdaS475S0200000_2.l1;
        build.LIZIZ = dislikeDelegateDecorator.LIZLLL;
        build.LIZJ = dislikeDelegateDecorator.LJ;
        build.LIZLLL = dislikeDelegateDecorator.LIZJ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE != null && c941030aUE.statusCode == 0) {
            T t2 = c941030aUE.data;
            if (t2 != 0) {
                ((Function1) aLambdaS475S0200000_2.l1).invoke(t2);
            }
        } else {
            ((Function1) aLambdaS475S0200000_2.l0).invoke(new Throwable());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        Job job = (Job) ((Ref.ObjectRef) aLambdaS475S0200000_2.l0).element;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = (Job) ((Ref.ObjectRef) aLambdaS475S0200000_2.l1).element;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        Job job = (Job) ((Ref.ObjectRef) aLambdaS475S0200000_2.l0).element;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = (Job) ((Ref.ObjectRef) aLambdaS475S0200000_2.l1).element;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        Job job = (Job) ((Ref.ObjectRef) aLambdaS475S0200000_2.l0).element;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = (Job) ((Ref.ObjectRef) aLambdaS475S0200000_2.l1).element;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_audience_connection_profit_info_click", (Map) aLambdaS475S0200000_2.l0, Room.class);
        ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler().handle(((PkWithAudienceSettingDialog) aLambdaS475S0200000_2.l1).getContext(), LIVE_GUEST_SEND_GIFT_RULE.INSTANCE.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        List<RecCoverTitleBean> list = (List) obj;
        if (list != null) {
            NewCoverTextRootScene newCoverTextRootScene = (NewCoverTextRootScene) aLambdaS475S0200000_2.l1;
            View view = (View) aLambdaS475S0200000_2.l0;
            if (!list.isEmpty()) {
                C05BR c05br = newCoverTextRootScene.r;
                if (c05br != null) {
                    c05br.LLLLIL(list);
                }
                if (view != null) {
                    view.setVisibility(8);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        if (((Number) obj).intValue() == 7004) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b7e5, (FragmentActivity) aLambdaS475S0200000_2.l0);
            ((EditText) aLambdaS475S0200000_2.l1).setText("");
        } else {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b7e4, (FragmentActivity) aLambdaS475S0200000_2.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        Set<String> setKl1;
        if (((Boolean) obj).booleanValue()) {
            ((C1503905nu) aLambdaS475S0200000_2.l0).setInvalid(false);
            WatchLaterDataFlow watchLaterDataFlow = ((BaseListFragment) aLambdaS475S0200000_2.l1).getWatchLaterDataFlow();
            if (watchLaterDataFlow != null && (setKl1 = watchLaterDataFlow.kl1()) != null) {
                setKl1.clear();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        C1499305nA c1499305nA = (C1499305nA) obj;
        if (!c1499305nA.LIZIZ.isEmpty()) {
            C1504205nx c1504205nx = (C1504205nx) aLambdaS475S0200000_2.l1;
            List<Aweme> list = c1499305nA.LIZIZ;
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS475S0200000_2.l0;
            boolean z = c1499305nA.LIZ;
            c1504205nx.getClass();
            if (!list.isEmpty()) {
                BuildersKt__Builders_commonKt.launch$default(QPresenterKt.LIZ(c1504205nx), null, null, new WatchLaterRecDataPresenter$upsertWatchLater$1(list, c1504205nx, z, fragmentActivity, null), 3, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        Function1 function1 = (Function1) aLambdaS475S0200000_2.l1;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        C1773190w8Q c1773190w8Q = CukaieToast.LJ;
        Context context = (Context) aLambdaS475S0200000_2.l0;
        C1773190w8Q.LIZLLL(c1773190w8Q, context, context.getString(R.string.__res_0x7f112d29)).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        IECLivePlayerClient playerClient;
        IECRoomEventHub eventHub;
        LifecycleOwner it = (LifecycleOwner) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IECPlayerView iECPlayerView = ((HybridLiveBoxView) aLambdaS475S0200000_2.l1).playerView;
        if (iECPlayerView != null && (playerClient = iECPlayerView.getPlayerClient()) != null && (eventHub = playerClient.getEventHub()) != null) {
            MutableLiveData<Boolean> playing = eventHub.getPlaying();
            if (playing != null) {
                playing.observe(it, new AObjectS64S0200000_2((HybridLiveBoxView) aLambdaS475S0200000_2.l1, (Function2) aLambdaS475S0200000_2.l0, 1));
            }
            MutableLiveData<Boolean> playResume = eventHub.getPlayResume();
            if (playResume != null) {
                playResume.observe(it, new AObjectS142S0100000_2((Function2) aLambdaS475S0200000_2.l0, 1));
            }
            MutableLiveData<Boolean> playComplete = eventHub.getPlayComplete();
            if (playComplete != null) {
                playComplete.observe(it, new AObjectS142S0100000_2((Function2) aLambdaS475S0200000_2.l0, 2));
            }
            MutableLiveData<String> playerMediaError = eventHub.getPlayerMediaError();
            if (playerMediaError != null) {
                final Function2 function2 = (Function2) aLambdaS475S0200000_2.l0;
                playerMediaError.observe(it, new Observer() { // from class: X.01W6
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj2) {
                        Function2<String, Map<String, ? extends Object>, Unit> function22 = function2;
                        Pair[] pairArr = new Pair[1];
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        pairArr[0] = TuplesKt.to("msg", obj2);
                        function22.invoke("error", MapsKt__MapsKt.mutableMapOf(pairArr));
                    }
                });
            }
            MutableLiveData<String> seiUpdate = eventHub.getSeiUpdate();
            if (seiUpdate != null) {
                final Function2 function22 = (Function2) aLambdaS475S0200000_2.l0;
                seiUpdate.observe(it, new Observer() { // from class: X.01WM
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj2) {
                        Function2<String, Map<String, ? extends Object>, Unit> function23 = function22;
                        Pair[] pairArr = new Pair[1];
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        pairArr[0] = TuplesKt.to("sei", obj2);
                        function23.invoke("sei", MapsKt__MapsKt.mutableMapOf(pairArr));
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f113573);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
        arrayList.add(new C053O(strLJIIJ));
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LIZ.LJIIL(it, GPTrackAction.SHOW, MapsKt__MapsKt.emptyMap(), new HashMap(), false, 0.0f);
        ActionSheetBuilder actionSheetBuilder = new ActionSheetBuilder();
        Context context = ((CommentReplyListView) aLambdaS475S0200000_2.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        actionSheetBuilder.LIZ = context;
        actionSheetBuilder.LIZLLL = arrayList;
        actionSheetBuilder.LJ = new ALambdaS939S0100000_2((CommentDetail) aLambdaS475S0200000_2.l0, 2);
        final CommentReplyListView commentReplyListView = (CommentReplyListView) aLambdaS475S0200000_2.l1;
        final CommentDetail commentDetail = (CommentDetail) aLambdaS475S0200000_2.l0;
        actionSheetBuilder.LIZIZ = new C053M() { // from class: X.053L
            @Override // X.C053M
            public final void LIZ(Dialog actionSheet, View view, C053O item) {
                Long lValueOf;
                Intrinsics.checkNotNullParameter(actionSheet, "actionSheet");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(item, "item");
                Context context2 = commentReplyListView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                CommentDeleteConfirmDialog commentDeleteConfirmDialog = new CommentDeleteConfirmDialog(context2, "main_comment_report_delete", "comment_report_confirm");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commentDeleteConfirmDialog.getLeftButton(), new ACListenerS1S0400000_2(commentReplyListView, commentDeleteConfirmDialog, actionSheet, commentDetail, 0));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commentDeleteConfirmDialog.getRightButton(), new ACListenerS1S0400000_2(commentReplyListView, commentDeleteConfirmDialog, actionSheet, commentDetail, 1));
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commentDeleteConfirmDialog);
                CommentReplyListView commentReplyListView2 = commentReplyListView;
                EvaluationInfo evaluationInfo = commentDetail.h;
                if (evaluationInfo != null) {
                    lValueOf = Long.valueOf(evaluationInfo.a);
                } else {
                    lValueOf = null;
                }
                String strValueOf = String.valueOf(lValueOf);
                commentReplyListView2.getClass();
                CommentReplyListView.LIZIZ(view, "delete", strValueOf);
            }
        };
        final CommentReplyListView commentReplyListView2 = (CommentReplyListView) aLambdaS475S0200000_2.l1;
        final CommentDetail commentDetail2 = (CommentDetail) aLambdaS475S0200000_2.l0;
        actionSheetBuilder.LIZJ = new C053P() { // from class: X.053Q
            @Override // X.C053P
            public final void LIZ(View view, boolean z) {
                Long lValueOf;
                Intrinsics.checkNotNullParameter(view, "view");
                CommentReplyListView commentReplyListView3 = commentReplyListView2;
                EvaluationInfo evaluationInfo = commentDetail2.h;
                if (evaluationInfo != null) {
                    lValueOf = Long.valueOf(evaluationInfo.a);
                } else {
                    lValueOf = null;
                }
                String strValueOf = String.valueOf(lValueOf);
                commentReplyListView3.getClass();
                CommentReplyListView.LIZIZ(view, "cancel", strValueOf);
            }
        };
        actionSheetBuilder.LIZ().LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        String str;
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE.statusCode == 0) {
            if (((Ref.IntRef) aLambdaS475S0200000_2.l0).element == 1) {
                ToastUtil.centerToast(R.string.__res_0x7f1193c1);
            } else if (((CommentSettingDialog) aLambdaS475S0200000_2.l1).getInitCommentSwitch() == 1) {
                ToastUtil.centerToast(R.string.__res_0x7f1193c2);
            } else {
                int i = ((Ref.IntRef) aLambdaS475S0200000_2.l0).element;
                if (i != 3) {
                    if (i != 5) {
                        if (i == 9) {
                            ToastUtil.centerToast(R.string.__res_0x7f1193c0);
                        }
                    } else {
                        ToastUtil.centerToast(R.string.__res_0x7f1193cc);
                    }
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f1193cb);
                }
            }
            PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_SETTING_COMMENT_V2_CHAT_SWITCH;
            Integer numValueOf = Integer.valueOf(((CommentSettingDialog) aLambdaS475S0200000_2.l1).getChangedCommentSwitch());
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, numValueOf);
            ((CommentSettingDialog) aLambdaS475S0200000_2.l1).logCommentDialogDismiss();
        } else {
            RequestError requestError = c941030aUE.error;
            if (requestError != null && (str = requestError.prompts) != null && !StringsKt__StringsKt.isBlank(str)) {
                ToastUtil.centerToast(str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        VSCameraInfo vSCameraInfoLJIILLIIL;
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
        if (interfaceC1876707GoLJIIJJI != null && interfaceC1876707GoLJIIJJI.LIZ(((ResolutionServiceWidget) aLambdaS475S0200000_2.l1).dataCenter)) {
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI();
            if (interfaceC1876707GoLJIIJJI2 != null && (vSCameraInfoLJIILLIIL = interfaceC1876707GoLJIIJJI2.LJIILLIIL(((ResolutionServiceWidget) aLambdaS475S0200000_2.l1).dataCenter)) != null) {
                ResolutionServiceWidget resolutionServiceWidget = (ResolutionServiceWidget) aLambdaS475S0200000_2.l1;
                resolutionServiceWidget.d = (StreamUrl) ModelUtilsKt.LIZ(StreamUrl.class, vSCameraInfoLJIILLIIL.streamUrl);
                resolutionServiceWidget.c = resolutionServiceWidget.Ig();
            }
        } else {
            ((ResolutionServiceWidget) aLambdaS475S0200000_2.l1).d = ((Room) aLambdaS475S0200000_2.l0).getStreamUrl();
            ResolutionServiceWidget resolutionServiceWidget2 = (ResolutionServiceWidget) aLambdaS475S0200000_2.l1;
            resolutionServiceWidget2.c = resolutionServiceWidget2.Ig();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        Context innerCtx = (Context) obj;
        Intrinsics.checkNotNullParameter(innerCtx, "innerCtx");
        CloudGameSimpleDialog cloudGameSimpleDialog = new CloudGameSimpleDialog(innerCtx);
        Function0 function0 = (Function0) aLambdaS475S0200000_2.l1;
        Function0 function02 = (Function0) aLambdaS475S0200000_2.l0;
        cloudGameSimpleDialog.setTitle(C826900WPd.LJIIJ(R.string.__res_0x7f1134ed));
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1134ec);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
        cloudGameSimpleDialog.setDesc(strLJIIJ);
        cloudGameSimpleDialog.setMainBtn(C826900WPd.LJIIJ(R.string.__res_0x7f1134ea), new ALambdaS527S0200000_2(cloudGameSimpleDialog, (CloudGameSimpleDialog) function0, (Function0<Unit>) 30));
        cloudGameSimpleDialog.setSubBtn(C826900WPd.LJIIJ(R.string.__res_0x7f1134eb), new ALambdaS527S0200000_2(cloudGameSimpleDialog, (CloudGameSimpleDialog) function02, (Function0<Unit>) 31));
        cloudGameSimpleDialog.setCancelable(false);
        cloudGameSimpleDialog.setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(cloudGameSimpleDialog);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 1) {
                GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2 = (GamePromoteCommentDetailAdapterV2) aLambdaS475S0200000_2.l1;
                View itemView = ((RecyclerView.ViewHolder) aLambdaS475S0200000_2.l0).itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                gamePromoteCommentDetailAdapterV2.getClass();
                GamePromoteCommentDetailAdapterV2.LLLLLLJ(itemView);
            } else if (num.intValue() == 3) {
                GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV22 = (GamePromoteCommentDetailAdapterV2) aLambdaS475S0200000_2.l1;
                View itemView2 = ((RecyclerView.ViewHolder) aLambdaS475S0200000_2.l0).itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                gamePromoteCommentDetailAdapterV22.getClass();
                itemView2.setVisibility(0);
                ViewGroup.LayoutParams layoutParams = itemView2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.height = -2;
                marginLayoutParams.width = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView2, marginLayoutParams);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        NextLiveData<Integer> nextLiveData;
        Task it = (Task) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((List) it.getResult()).isEmpty()) {
            DmtStatusView statusView = ((DownloadingFragment) aLambdaS475S0200000_2.l1).getStatusView();
            if (statusView != null) {
                ViewExtensionsKt.LJIIIIZZ(statusView);
            }
            DmtStatusView statusView2 = ((DownloadingFragment) aLambdaS475S0200000_2.l1).getStatusView();
            if (statusView2 != null) {
                statusView2.showEmpty();
            }
        } else {
            DmtStatusView statusView3 = ((DownloadingFragment) aLambdaS475S0200000_2.l1).getStatusView();
            if (statusView3 != null) {
                ViewExtensionsKt.makeGone(statusView3);
            }
        }
        DownloadingAdapter downloadingAdapter = (DownloadingAdapter) aLambdaS475S0200000_2.l0;
        Object result = it.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        downloadingAdapter.setData(CollectionsKt___CollectionsKt.toMutableList((Collection) result));
        C1501005nR c1501005nRVV = ((DownloadingFragment) aLambdaS475S0200000_2.l1).vV();
        if (c1501005nRVV != null && (nextLiveData = c1501005nRVV.a) != null) {
            nextLiveData.setValue(2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setText(((Activity) aLambdaS475S0200000_2.l0).getResources().getString(R.string.__res_0x7f111a98));
        duxButton.setTextSize(1, 15.0f);
        duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS475S0200000_2.l0, R.color.__res_0x7f060280));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS40S0100000_2((Function0) aLambdaS475S0200000_2.l1, 2099));
        ViewExtensionFunctionsKt.setMargin(duxButton, -1, -1, DuxUnitExtensionKt.dp2px(10), -1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 1) {
                GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2 = (GamePromoteCommentDetailAdapterV2) aLambdaS475S0200000_2.l1;
                View itemView = ((RecyclerView.ViewHolder) aLambdaS475S0200000_2.l0).itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                gamePromoteCommentDetailAdapterV2.getClass();
                GamePromoteCommentDetailAdapterV2.LLLLLLJ(itemView);
            } else if (num.intValue() == 3 && ((GamePromoteCommentDetailAdapterV2) aLambdaS475S0200000_2.l1).LLLLLL() == 0) {
                GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV22 = (GamePromoteCommentDetailAdapterV2) aLambdaS475S0200000_2.l1;
                View itemView2 = ((RecyclerView.ViewHolder) aLambdaS475S0200000_2.l0).itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                gamePromoteCommentDetailAdapterV22.getClass();
                itemView2.setVisibility(0);
                ViewGroup.LayoutParams layoutParams = itemView2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.height = -2;
                marginLayoutParams.width = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView2, marginLayoutParams);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        String nickName;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            ImFrescoHelper.LIZ((SimpleDraweeView) ((OwnerMsgBaseViewHolder) aLambdaS475S0200000_2.l1).a.getValue(), iMUser.getAvatarThumb(), "OwnerMsgBaseViewHolder");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) ((OwnerMsgBaseViewHolder) aLambdaS475S0200000_2.l1).a.getValue(), new ACListenerS16S0200000_2(iMUser, (Message) aLambdaS475S0200000_2.l0, 722));
        } else {
            ((SimpleDraweeView) ((OwnerMsgBaseViewHolder) aLambdaS475S0200000_2.l1).a.getValue()).setActualImageResource(R.drawable.im_ic_img_signin_defaultavatar);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) ((OwnerMsgBaseViewHolder) aLambdaS475S0200000_2.l1).a.getValue(), null);
        }
        TextView textView = (TextView) ((OwnerMsgBaseViewHolder) aLambdaS475S0200000_2.l1).b.getValue();
        if (iMUser == null || (nickName = iMUser.getNickName()) == null) {
            nickName = "";
        }
        textView.setText(nickName);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        final int iIntValue = ((Number) obj).intValue();
        final String key = ((NoticeConfigStruct) aLambdaS475S0200000_2.l0).getKey();
        if (key != null) {
            NoticeConfigApi noticeConfigApi = NoticeConfigModel.LIZ;
            Observable<BaseResponse> observableObserveOn = NoticeConfigModel.LIZ.setItem(key, iIntValue).doOnNext(new AConsumerS90S0100000_2((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.notification.disturb.NoticeConfigModel$setOther$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                    EventBusWrapper.post(new C1449705fA(key, iIntValue));
                    return Unit.INSTANCE;
                }
            }, 89)).doOnError(new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(159), 89)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            observableObserveOn.subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS57S0201000_2((NoticeConfigStruct) aLambdaS475S0200000_2.l0, iIntValue, (C1262004pz) aLambdaS475S0200000_2.l1, 4), 91), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(BalanceExecutionNormalLow.ID), 91));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((C05L6) aLambdaS475S0200000_2.l0).LIZJ.isChecked()) {
            ((C05L6) aLambdaS475S0200000_2.l0).LIZJ.toggle();
            boolean zIsChecked = ((C05L6) aLambdaS475S0200000_2.l0).LIZJ.isChecked();
            Iterator<C05L6> it2 = ((CommentGradeAutoWarpAdapter) aLambdaS475S0200000_2.l1).LJIIJ.iterator();
            while (it2.hasNext()) {
                it2.next().LIZ(false);
            }
            ((C05L6) aLambdaS475S0200000_2.l0).LIZ(zIsChecked);
            CommentGradeAutoWarpAdapter commentGradeAutoWarpAdapter = (CommentGradeAutoWarpAdapter) aLambdaS475S0200000_2.l1;
            Function1<? super Integer, Unit> function1 = commentGradeAutoWarpAdapter.LJIIIIZZ;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(commentGradeAutoWarpAdapter.LJIIJJI));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        imageView.setImageResource(R.drawable.__res_0x7f082ecc);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2((C1328630kZO) aLambdaS475S0200000_2.l1, (Map) aLambdaS475S0200000_2.l0, 892));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        C05SO c05so = (C05SO) obj;
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS475S0200000_2.l0, R.id.s76)).setText(c05so.LIZ);
        EditText editText = ((PaymentSettingKeyboardFragment) aLambdaS475S0200000_2.l1).getEditText();
        if (editText != null) {
            PaymentSettingKeyboardFragment paymentSettingKeyboardFragment = (PaymentSettingKeyboardFragment) aLambdaS475S0200000_2.l1;
            editText.setHint(c05so.LIZIZ);
            if (c05so.LIZJ.length() > 0) {
                editText.setText(c05so.LIZJ);
                editText.setSelection(c05so.LIZJ.length());
            }
            editText.setFilters(c05so.LIZLLL);
            Integer num = c05so.LJFF;
            if (num != null) {
                editText.setInputType(num.intValue());
            }
            paymentSettingKeyboardFragment.mobPageShow(c05so.LJI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        Integer num = (Integer) obj;
        C1389190m94 c1389190m94LLJJL = ((PreviewTimeConfigPresenter) aLambdaS475S0200000_2.l1).LLJJL();
        Intrinsics.checkNotNull(num);
        if (c1389190m94LLJJL.bl1(num.intValue())) {
            ((DuxTextView) aLambdaS475S0200000_2.l0).setText(C0QY6.LIZ(num.intValue()));
        } else {
            ((DuxTextView) aLambdaS475S0200000_2.l0).setText(((PreviewTimeConfigPresenter) aLambdaS475S0200000_2.l1).getQContext().context().getString(R.string.__res_0x7f116662));
        }
        ((PreviewTimeConfigPresenter) aLambdaS475S0200000_2.l1).c.notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        String aid;
        String authorUid;
        String str;
        Integer numValueOf;
        EventMapBuilder onEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(onEvent, "$this$onEvent");
        Aweme aweme = (Aweme) aLambdaS475S0200000_2.l0;
        String requestId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        onEvent.appendParam("group_id", aid);
        Aweme aweme2 = (Aweme) aLambdaS475S0200000_2.l0;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        onEvent.appendParam("author_id", authorUid);
        FlashMobDetailViewModel flashMobDetailViewModel = ((FlashMobDetailRVAdapter) aLambdaS475S0200000_2.l1).a;
        if (flashMobDetailViewModel != null) {
            str = flashMobDetailViewModel.w;
        } else {
            str = null;
        }
        onEvent.appendParam("activity_id", str);
        onEvent.appendParam("effect_id", ((FlashMobDetailRVAdapter) aLambdaS475S0200000_2.l1).b);
        Aweme aweme3 = (Aweme) aLambdaS475S0200000_2.l0;
        if (aweme3 != null) {
            numValueOf = Integer.valueOf(aweme3.getAwemeType());
        } else {
            numValueOf = null;
        }
        onEvent.appendParam("aweme_type", numValueOf);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme4 = (Aweme) aLambdaS475S0200000_2.l0;
        if (aweme4 != null) {
            requestId = aweme4.getRequestId();
        }
        onEvent.appendParam("log_pb", c882420Ycn.LJFF(requestId));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1471605ih c1471605ih = TeenNoticeMoreFragment.Companion;
        Context context = ((BasicNoticeViewHolder) aLambdaS475S0200000_2.l1).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BaseNotice baseNotice = (BaseNotice) aLambdaS475S0200000_2.l0;
        c1471605ih.getClass();
        Intrinsics.checkNotNullParameter(baseNotice, "baseNotice");
        TeenNoticeMoreFragment teenNoticeMoreFragment = new TeenNoticeMoreFragment();
        teenNoticeMoreFragment.setConfirmBlock(new ALambdaS553S0200000_28(baseNotice, teenNoticeMoreFragment, 88));
        teenNoticeMoreFragment.setBaseNoticeItem(baseNotice);
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        teenNoticeMoreFragment.show(supportFragmentManager, "more");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        List list = (List) obj;
        Intrinsics.checkNotNull(list);
        if (!list.isEmpty()) {
            View view = (View) aLambdaS475S0200000_2.l1;
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
            }
            DuxTextView duxTextView = (DuxTextView) aLambdaS475S0200000_2.l0;
            if (duxTextView != null) {
                ViewExtensionsKt.LJIIIIZZ(duxTextView);
            }
            boolean zIsPersonalRecommendOn = ComplianceBusinessServiceImpl.LIZ().isPersonalRecommendOn();
            if (!C1987907jm.LIZIZ && !zIsPersonalRecommendOn) {
                DuxTextView duxTextView2 = (DuxTextView) aLambdaS475S0200000_2.l0;
                if (duxTextView2 != null) {
                    duxTextView2.setText("推荐可以添加至稍后再看的视频");
                }
            } else {
                DuxTextView duxTextView3 = (DuxTextView) aLambdaS475S0200000_2.l0;
                if (duxTextView3 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(list.size());
                    sb.append("条未看完视频，可添加至稍后再看");
                    duxTextView3.setText(StringBuilderCache.release(sb));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        String string;
        boolean z;
        String str = (String) obj;
        Function1 function1 = (Function1) aLambdaS475S0200000_2.l1;
        if (function1 != null) {
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            function1.invoke(Boolean.valueOf(true ^ z));
        }
        C1773190w8Q c1773190w8Q = CukaieToast.LJ;
        Context context = (Context) aLambdaS475S0200000_2.l0;
        if (TextUtils.isEmpty(str)) {
            string = ((Context) aLambdaS475S0200000_2.l0).getString(R.string.__res_0x7f112d29);
        } else {
            string = ((Context) aLambdaS475S0200000_2.l0).getString(R.string.__res_0x7f112d2a);
        }
        C1773190w8Q.LIZLLL(c1773190w8Q, context, string).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        Integer num = (Integer) obj;
        ViewGroup.LayoutParams layoutParams = ((View) aLambdaS475S0200000_2.l1).getLayoutParams();
        if (layoutParams != null) {
            int i = C1185104da.LIZ[((Dimension) aLambdaS475S0200000_2.l0).ordinal()];
            if (i != 1) {
                if (i == 2) {
                    Intrinsics.checkNotNull(num);
                    layoutParams.height = num.intValue();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                Intrinsics.checkNotNull(num);
                layoutParams.width = num.intValue();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aLambdaS475S0200000_2.l1, layoutParams);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        T t2;
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE != null && (t2 = c941030aUE.data) != 0) {
            Function1 function1 = (Function1) aLambdaS475S0200000_2.l0;
            if (function1 != null) {
                function1.invoke(t2);
            }
            if (((C264480AHz) c941030aUE.data).b == 1) {
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GIFT_AUDIENCE_RECEIVE_GIFT;
                Boolean bool = Boolean.TRUE;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, bool);
                ((Function1) aLambdaS475S0200000_2.l1).invoke(0L);
            } else {
                PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_GIFT_AUDIENCE_RECEIVE_GIFT;
                Boolean bool2 = Boolean.FALSE;
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, bool2);
                ((Function1) aLambdaS475S0200000_2.l1).invoke(Long.valueOf(((C264480AHz) c941030aUE.data).c));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("do onApplyButtonCountForMetricsZero in error scope,e:");
        sb.append((Throwable) obj);
        ALogger.e("VS_TOOLBAR", StringBuilderCache.release(sb));
        com.bytedance.ies.sdk.widgets.NextLiveData<Integer> nextLiveData = ((ReplayABSToolBarPresenter) aLambdaS475S0200000_2.l1).h;
        if (nextLiveData.getValue() != null) {
            numValueOf = Integer.valueOf(r0.intValue() - 1);
        } else {
            numValueOf = null;
        }
        nextLiveData.setValue(numValueOf);
        View view = (View) aLambdaS475S0200000_2.l0;
        if (view != null) {
            view.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        C06ZD loggerHelper = (C06ZD) obj;
        Intrinsics.checkNotNullParameter(loggerHelper, "loggerHelper");
        HashMap map = new HashMap();
        map.put("vr_type", String.valueOf(((Room) aLambdaS475S0200000_2.l1).getVRType()));
        map.put("is_vr_machine", VrUtils.LJIIJJI((DataCenter) aLambdaS475S0200000_2.l0));
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
        if (interfaceC1876707GoLJIIJJI != null) {
            interfaceC1876707GoLJIIJJI.LJJ((DataCenter) aLambdaS475S0200000_2.l0, map);
        }
        loggerHelper.LIZIZ("livesdk_live_machine_play", map);
        loggerHelper.LIZIZ("livesdk_live_content_play", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        IRenderView renderView;
        LivePlayerView livePlayerView;
        ILivePlayerClient client;
        ILivePlayerClient client2;
        IRoomEventHub eventHub;
        LifecycleOwner it = (LifecycleOwner) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LivePlayerView livePlayerView2 = ((ECLiveBoxForLynx) aLambdaS475S0200000_2.l1).h;
        if (livePlayerView2 != null && (client2 = livePlayerView2.getClient()) != null && (eventHub = client2.getEventHub()) != null) {
            MutableLiveData<Boolean> playing = eventHub.getPlaying();
            if (playing != null) {
                playing.observe(it, new C1163504a6(new ALambdaS475S0200000_2((Function2) aLambdaS475S0200000_2.l0, (Function2<? super String, ? super Map<String, ? extends Object>, Unit>) aLambdaS475S0200000_2.l1, (ECLiveBoxForLynx) 19)));
            }
            MutableLiveData<Boolean> playResume = eventHub.getPlayResume();
            if (playResume != null) {
                playResume.observe(it, new C1163504a6(new ALambdaS886S0100000_2((Function2) aLambdaS475S0200000_2.l0, (Function2<? super String, Object, Unit>) 184)));
            }
            MutableLiveData<Boolean> playComplete = eventHub.getPlayComplete();
            if (playComplete != null) {
                playComplete.observe(it, new C1163504a6(new ALambdaS886S0100000_2((Function2) aLambdaS475S0200000_2.l0, (Function2<? super String, Object, Unit>) 185)));
            }
            MutableLiveData<String> playerMediaError = eventHub.getPlayerMediaError();
            if (playerMediaError != null) {
                final Function2 function2 = (Function2) aLambdaS475S0200000_2.l0;
                playerMediaError.observe(it, new C1163504a6(new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.ECLiveBoxForLynx$stream$1$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        String str2 = str;
                        Function2<String, Map<String, ? extends Object>, Unit> function22 = function2;
                        Pair[] pairArr = new Pair[1];
                        if (str2 == null) {
                            str2 = "";
                        }
                        pairArr[0] = TuplesKt.to("msg", str2);
                        function22.invoke("error", MapsKt__MapsKt.mutableMapOf(pairArr));
                        return Unit.INSTANCE;
                    }
                }));
            }
            MutableLiveData<String> seiUpdate = eventHub.getSeiUpdate();
            if (seiUpdate != null) {
                final Function2 function22 = (Function2) aLambdaS475S0200000_2.l0;
                seiUpdate.observe(it, new C1163504a6(new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.ECLiveBoxForLynx$stream$1$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        String str2 = str;
                        Function2<String, Map<String, ? extends Object>, Unit> function23 = function22;
                        Pair[] pairArr = new Pair[1];
                        if (str2 == null) {
                            str2 = "";
                        }
                        pairArr[0] = TuplesKt.to("sei", str2);
                        function23.invoke("sei", MapsKt__MapsKt.mutableMapOf(pairArr));
                        return Unit.INSTANCE;
                    }
                }));
            }
        }
        LivePlayerView livePlayerView3 = ((ECLiveBoxForLynx) aLambdaS475S0200000_2.l1).h;
        if (livePlayerView3 != null && (renderView = livePlayerView3.getRenderView()) != null && (livePlayerView = ((ECLiveBoxForLynx) aLambdaS475S0200000_2.l1).h) != null && (client = livePlayerView.getClient()) != null) {
            client.bindRenderView(renderView);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        IECRoomEventHub eventHub;
        LifecycleOwner it = (LifecycleOwner) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IECLivePlayerClient iECLivePlayerClient = ((HybridLiveBoxForLynxV2) aLambdaS475S0200000_2.l1).k;
        if (iECLivePlayerClient != null && (eventHub = iECLivePlayerClient.getEventHub()) != null) {
            MutableLiveData<Boolean> playing = eventHub.getPlaying();
            if (playing != null) {
                playing.observe(it, new C1163604a7(new ALambdaS475S0200000_2((Function2) aLambdaS475S0200000_2.l0, (Function2<? super String, ? super Map<String, ? extends Object>, Unit>) aLambdaS475S0200000_2.l1, (HybridLiveBoxForLynxV2) 21)));
            }
            MutableLiveData<Boolean> playResume = eventHub.getPlayResume();
            if (playResume != null) {
                playResume.observe(it, new C1163604a7(new ALambdaS886S0100000_2((Function2) aLambdaS475S0200000_2.l0, (Function2<? super String, Object, Unit>) 186)));
            }
            MutableLiveData<Boolean> playComplete = eventHub.getPlayComplete();
            if (playComplete != null) {
                playComplete.observe(it, new C1163604a7(new ALambdaS886S0100000_2((Function2) aLambdaS475S0200000_2.l0, (Function2<? super String, Object, Unit>) 187)));
            }
            MutableLiveData<String> playerMediaError = eventHub.getPlayerMediaError();
            if (playerMediaError != null) {
                final Function2 function2 = (Function2) aLambdaS475S0200000_2.l0;
                playerMediaError.observe(it, new C1163604a7(new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.HybridLiveBoxForLynxV2$stream$1$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        String str2 = str;
                        Function2<String, Map<String, ? extends Object>, Unit> function22 = function2;
                        Pair[] pairArr = new Pair[1];
                        if (str2 == null) {
                            str2 = "";
                        }
                        pairArr[0] = TuplesKt.to("msg", str2);
                        function22.invoke("error", MapsKt__MapsKt.mutableMapOf(pairArr));
                        return Unit.INSTANCE;
                    }
                }));
            }
            MutableLiveData<String> seiUpdate = eventHub.getSeiUpdate();
            if (seiUpdate != null) {
                final Function2 function22 = (Function2) aLambdaS475S0200000_2.l0;
                seiUpdate.observe(it, new C1163604a7(new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.HybridLiveBoxForLynxV2$stream$1$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        String str2 = str;
                        Function2<String, Map<String, ? extends Object>, Unit> function23 = function22;
                        Pair[] pairArr = new Pair[1];
                        if (str2 == null) {
                            str2 = "";
                        }
                        pairArr[0] = TuplesKt.to("sei", str2);
                        function23.invoke("sei", MapsKt__MapsKt.mutableMapOf(pairArr));
                        return Unit.INSTANCE;
                    }
                }));
            }
        }
        IECLivePlayerClient iECLivePlayerClient2 = ((HybridLiveBoxForLynxV2) aLambdaS475S0200000_2.l1).k;
        if (iECLivePlayerClient2 != null) {
            iECLivePlayerClient2.bindRenderView();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        List<Aweme> listLJIJ = OfflineActiveDownloadManager.LJIJ();
        DownloadedAdapter.DownloadingEntranceViewHolder downloadingEntranceViewHolder = (DownloadedAdapter.DownloadingEntranceViewHolder) aLambdaS475S0200000_2.l1;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS475S0200000_2.l0;
        for (Aweme aweme : listLJIJ) {
            OfflineActiveDownloadManager offlineActiveDownloadManager2 = OfflineActiveDownloadManager.LIZ;
            Integer numLJIILLIIL = OfflineActiveDownloadManager.LJIILLIIL(aweme.getAid());
            if (numLJIILLIIL != null && (numLJIILLIIL.intValue() == 2 || numLJIILLIIL.intValue() == 1)) {
                AppCompatImageView appCompatImageView = downloadingEntranceViewHolder.h;
                if (appCompatImageView != null) {
                    appCompatImageView.setImageResource(R.drawable.__res_0x7f082bb9);
                }
                AppCompatTextView appCompatTextView = downloadingEntranceViewHolder.i;
                if (appCompatTextView != null) {
                    appCompatTextView.setText("缓存中");
                }
                C1241740iJF.LIZ.getClass();
                long averageSpeedInKBps = C20048813Pv.LIZ().getSpeedManager().getAverageSpeedInKBps() * 1024;
                AppCompatTextView appCompatTextView2 = downloadingEntranceViewHolder.f;
                if (appCompatTextView2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1500005nH.LIZ(averageSpeedInKBps));
                    sb.append("/s");
                    appCompatTextView2.setText(StringBuilderCache.release(sb));
                }
                AppCompatTextView appCompatTextView3 = downloadingEntranceViewHolder.f;
                if (appCompatTextView3 != null) {
                    appCompatTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f060198));
                }
                return Unit.INSTANCE;
            }
            AppCompatImageView appCompatImageView2 = downloadingEntranceViewHolder.h;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setImageResource(R.drawable.__res_0x7f082de2);
            }
            AppCompatTextView appCompatTextView4 = downloadingEntranceViewHolder.i;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setText("已暂停");
            }
            AppCompatTextView appCompatTextView5 = downloadingEntranceViewHolder.f;
            if (appCompatTextView5 != null) {
                appCompatTextView5.setText("已暂停");
            }
            AppCompatTextView appCompatTextView6 = downloadingEntranceViewHolder.f;
            if (appCompatTextView6 != null) {
                appCompatTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f060156));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        Task it = (Task) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List list = (List) it.getResult();
        if (list.isEmpty()) {
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            if (!OfflineActiveDownloadManager.LJIJJ()) {
                DmtStatusView statusView = ((DownloadedFragment) aLambdaS475S0200000_2.l1).getStatusView();
                if (statusView != null) {
                    ViewExtensionsKt.LJIIIIZZ(statusView);
                }
                DmtStatusView statusView2 = ((DownloadedFragment) aLambdaS475S0200000_2.l1).getStatusView();
                if (statusView2 != null) {
                    statusView2.showEmpty();
                }
                TextView textViewWV = ((DownloadedFragment) aLambdaS475S0200000_2.l1).wV();
                if (textViewWV != null) {
                    ViewExtensionsKt.makeGone(textViewWV);
                }
            }
        } else {
            TextView textViewWV2 = ((DownloadedFragment) aLambdaS475S0200000_2.l1).wV();
            if (textViewWV2 != null) {
                ViewExtensionsKt.LJIIIIZZ(textViewWV2);
            }
            DmtStatusView statusView3 = ((DownloadedFragment) aLambdaS475S0200000_2.l1).getStatusView();
            if (statusView3 != null) {
                ViewExtensionsKt.makeGone(statusView3);
            }
        }
        if (C1499605nD.LIZ) {
            DownloadedAdapter downloadedAdapter = (DownloadedAdapter) aLambdaS475S0200000_2.l0;
            Intrinsics.checkNotNull(list);
            downloadedAdapter.setData(new CopyOnWriteArrayList(CollectionsKt___CollectionsKt.take(list, 10)));
        } else {
            ((DownloadedAdapter) aLambdaS475S0200000_2.l0).setData(new CopyOnWriteArrayList(list));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        FragmentActivity fragmentActivity;
        C383001Ub c383001Ub = (C383001Ub) obj;
        if (c383001Ub.LIZJ() && c383001Ub.LIZ() != null) {
            C1109750esM c1109750esM = (C1109750esM) aLambdaS475S0200000_2.l1;
            C052Y c052y = (C052Y) c383001Ub.LIZ();
            InterfaceC1108100eph interfaceC1108100eph = (InterfaceC1108100eph) aLambdaS475S0200000_2.l0;
            c1109750esM.getClass();
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) currentActivity;
                if (fragmentActivity != null && c052y != null) {
                    if (interfaceC1108100eph != null) {
                        interfaceC1108100eph.LIZ(true);
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "lowmau_incentive_back");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("snack_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskpage.backincentive.IncentiveBackTask", "com.ss.android.ugc.aweme.goldbooster.taskpage.backincentive.IncentiveBackTask", "mobShow", "()V", "0");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(MiPushMessage.KEY_CONTENT);
                    sb.append(c052y);
                    ALog.i("IncentiveBackTask", StringBuilderCache.release(sb));
                    DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                    DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(fragmentActivity, NoticeBizProxy.INSTANCE.LIZJ());
                    builder.setLeftTitle(c052y.LIZIZ());
                    builder.setLeftIconAttrs(AFLambdaS353S0000000_1.get$arr$(298));
                    builder.setOutsideTouchable(true);
                    builder.setUseButtonStyleAtEnd(true);
                    builder.setRightTextAttrs(new ALambdaS83S0400000_2(c052y, fragmentActivity, c1109750esM, builder, 2));
                    builder.setRightIconAttrs(new ALambdaS475S0200000_2(builder, c1109750esM, 28));
                    builder.build().show();
                }
            } else {
                fragmentActivity = null;
            }
            if (interfaceC1108100eph != null) {
                interfaceC1108100eph.LIZ(false);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("show false activity");
            sb2.append(fragmentActivity);
            ALog.i("IncentiveBackTask", StringBuilderCache.release(sb2));
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("error api ");
            sb3.append(c383001Ub.LIZIZ());
            sb3.append(", error data ");
            sb3.append(c383001Ub.LIZ());
            ALog.e("IncentiveBackTask", StringBuilderCache.release(sb3));
            InterfaceC1108100eph interfaceC1108100eph2 = (InterfaceC1108100eph) aLambdaS475S0200000_2.l0;
            if (interfaceC1108100eph2 != null) {
                interfaceC1108100eph2.LIZ(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Activity activity = ViewUtils.getActivity(((UserInfoComponent) aLambdaS475S0200000_2.l1).LIZ.getContext());
        if (!TextUtils.isEmpty(((User) aLambdaS475S0200000_2.l0).getUid())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://user/profile/");
            sb.append(((User) aLambdaS475S0200000_2.l0).getUid());
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, StringBuilderCache.release(sb));
            smartRouteBuildRoute.withParam("enter_from", "hotspot_discussion");
            smartRouteBuildRoute.withParam("sec_user_id", ((User) aLambdaS475S0200000_2.l0).getSecUid());
            smartRouteBuildRoute.open();
            Function2<String, HashMap<String, String>, Unit> function2 = ((UserInfoComponent) aLambdaS475S0200000_2.l1).LIZIZ;
            if (function2 != null) {
                HashMap<String, String> map = new HashMap<>();
                String uid = ((User) aLambdaS475S0200000_2.l0).getUid();
                if (uid == null) {
                    uid = "";
                }
                map.put("to_user_id", uid);
                function2.invoke("enter_personal_detail", map);
            }
            Function2<String, HashMap<String, String>, Unit> function22 = ((UserInfoComponent) aLambdaS475S0200000_2.l1).LIZIZ;
            if (function22 != null) {
                HashMap<String, String> map2 = new HashMap<>();
                map2.put("click_target", "click_comment_author_head");
                function22.invoke("hotspot_discussion_item_click", map2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        final String string;
        List v = (List) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        CharSequence text = ((C1264704qQ) aLambdaS475S0200000_2.l0).getText();
        if (text != null) {
            string = text.toString();
        } else {
            string = null;
        }
        C1867610yai.LIZJ(((C1264804qR) aLambdaS475S0200000_2.l1).getAccountType(), string, null);
        final C1264804qR c1264804qR = (C1264804qR) aLambdaS475S0200000_2.l1;
        c1264804qR.getClass();
        IMInternalProxy.get().getSessionLongClickPopoverService().LJ(c1264804qR);
        int i = 0;
        for (Object obj2 : v) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final C1449205f5 c1449205f5 = (C1449205f5) obj2;
            final String strLIZ = c1449205f5.LIZ();
            IMInternalProxy.get().getSessionLongClickPopoverService().LIZIZ(-1, strLIZ, false, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.notification.general.tab.TabIconViewWrapper$showNewTabsOnTop$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C1867610yai.LIZJ(c1264804qR.getAccountType(), string, strLIZ);
                    String strLIZIZ = c1449205f5.LIZIZ();
                    if (strLIZIZ != null) {
                        PlatformAbility.LIZIZ.getLegacy().LJIIL(C1070420dqv.LIZIZ(strLIZIZ));
                    }
                    return Unit.INSTANCE;
                }
            });
            i = i2;
        }
        if (C0HHR.LIZIZ(c1264804qR.getContext())) {
            IMInternalProxy.get().getSessionLongClickPopoverService().LIZIZ(-1, c1264804qR.getResources().getString(R.string.__res_0x7f110110), false, new ALambdaS179S1100000_2(c1264804qR, string, 0));
        }
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null) {
            IMInternalProxy.get().getSessionLongClickPopoverService().LIZ(activityLJ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS475S0200000_2 aLambdaS475S0200000_2, Object obj) {
        DiversionInfo diversionInfo = (DiversionInfo) obj;
        if (diversionInfo != null && diversionInfo.getShouldShow()) {
            WatchLaterDiversionUtils.LIZ = true;
            ((View) aLambdaS475S0200000_2.l0).setVisibility(0);
            String title = diversionInfo.getTitle();
            if (title == null) {
                title = "";
            }
            WatchLaterDiversionUtils.LIZ("douyin_select_diversion_show", title);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS475S0200000_2.l0, R.id.f___res_0x7f0a2c92);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) diversionInfo.getIconUri());
            lightenImageRequestBuilderLoad.with(imageView.getContext());
            lightenImageRequestBuilderLoad.intoImageView(imageView);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.display();
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS475S0200000_2.l0, R.id.f___res_0x7f0a2c93);
            duxTextView.setText(diversionInfo.getTitle());
            Intrinsics.checkNotNull(duxTextView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS4S0300000_2(duxTextView, diversionInfo, duxTextView, 164));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS475S0200000_2.l0, R.id.f___res_0x7f0a2c91);
            View view = (View) aLambdaS475S0200000_2.l0;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS475S0200000_2.l1;
            DuxImageView duxImageView = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            Intrinsics.checkNotNull(duxImageView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS4S0300000_2(duxImageView, view, objectRef, 165));
            C1499005n7 c1499005n7 = (C1499005n7) ((Ref.ObjectRef) aLambdaS475S0200000_2.l1).element;
            if (c1499005n7 != null && !c1499005n7.c) {
                c1499005n7.c = true;
                c1499005n7.a.LIZLLL("douyin_select", "page_banner", "watch_later", "watch_later", null, null);
            }
        } else {
            WatchLaterDiversionUtils.LIZ = false;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(CollectToEmojiHelper collectToEmojiHelper, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = collectToEmojiHelper;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(View view, Dimension dimension, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l0 = dimension;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(PoiUgcFlowFeedView poiUgcFlowFeedView, PoiUgcFeedItem poiUgcFeedItem, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiUgcFlowFeedView;
        this.l0 = poiUgcFeedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS475S0200000_2(C1328630kZO c1328630kZO, C1328630kZO c1328630kZO2, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = c1328630kZO;
        this.l0 = c1328630kZO2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS475S0200000_2(PoiAlbumTagLayout poiAlbumTagLayout, PoiAlbumTagLayout poiAlbumTagLayout2, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = poiAlbumTagLayout;
        this.l0 = poiAlbumTagLayout2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(C1109750esM c1109750esM, InterfaceC1108100eph interfaceC1108100eph, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1109750esM;
        this.l0 = interfaceC1108100eph;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(FeedVoipShareInviteViewHolder feedVoipShareInviteViewHolder, C0MU8 c0mu8, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedVoipShareInviteViewHolder;
        this.l0 = c0mu8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS475S0200000_2(DownloadingFragment downloadingFragment, DownloadingAdapter downloadingAdapter, int i) {
        super(1);
        this.$t = i;
        this.l1 = downloadingFragment;
        this.l0 = downloadingAdapter;
    }
}
