package kotlin.jvm.internal;

import X.AbstractC315820CJl;
import X.C0B21;
import X.C0B22;
import X.C0B2N;
import X.C0B5R;
import X.C0B8V;
import X.C0B94;
import X.C0BL8;
import X.C0BUS;
import X.C0BVM;
import X.C0BVO;
import X.C0BXO;
import X.C0BY4;
import X.C0BYG;
import X.C0C07;
import X.C0C0I;
import X.C0C0N;
import X.C0C3I;
import X.C0C71;
import X.C0C72;
import X.C0C7H;
import X.C0C7U;
import X.C0CB7;
import X.C0CBT;
import X.C0CP1;
import X.C0Q6W;
import X.C1124304Le;
import X.C1161304Zk;
import X.C12M5;
import X.C1407680mct;
import X.C1407905Wg;
import X.C1417120ms7;
import X.C1428350nAE;
import X.C1430690nE0;
import X.C1430760nE7;
import X.C1450600nk7;
import X.C1472505iq;
import X.C1615680s2N;
import X.C1621630sBy;
import X.C197347123a;
import X.C21237017wz;
import X.C2238908jA;
import X.C259820A0b;
import X.C269880Ab9;
import X.C272650Afc;
import X.C276210AlM;
import X.C276950AmY;
import X.C284330AyS;
import X.C289910BHu;
import X.C291370BNk;
import X.C291400BNn;
import X.C291760BOx;
import X.C294340BYv;
import X.C295180Bar;
import X.C295300Bb3;
import X.C295730Bbk;
import X.C295760Bbn;
import X.C295940Bc5;
import X.C301930Blk;
import X.C308920Bx1;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C312970C8m;
import X.C317200COt;
import X.C426180Ggf;
import X.C941030aUE;
import X.InterfaceC1485280oe3;
import X.InterfaceC2168008Up;
import X.InterfaceC272660Afd;
import X.InterfaceC278950Apm;
import X.InterfaceC287750B9m;
import X.InterfaceC295410BbE;
import X.InterfaceC296020BcD;
import X.InterfaceC310640Bzn;
import X.InterfaceC312560C6x;
import X.InterfaceC313390CAc;
import X.InterfaceC315850CJo;
import X.InterfaceC639450Ovs;
import Y.ACListenerS19S0200000_6;
import Y.AComparatorS59S0000000_5;
import Y.AConsumerS94S0100000_6;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.format.profile.FormatProfileDialog;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastMultiCameraService;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.presenter.ConnectSubDevicePresenter;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.presenter.SwitchCameraViewPresenter;
import com.bytedance.android.live.broadcast.dialog.theme.VoiceLiveThemeAdapter;
import com.bytedance.android.live.broadcast.panel.SwitchCameraViewDialog;
import com.bytedance.android.live.broadcast.widget.LiveSettingOGCActivityDeclareWidget;
import com.bytedance.android.live.broadcast.widget.PreviewDailyVisibilityWidget;
import com.bytedance.android.live.broadcast.widget.PreviewLocationWidget;
import com.bytedance.android.live.browser.jsbridge.base.SendQuickInteractResultModel;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseFeedMonitor;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.model.api.GroupInfo;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.AdjustGuestPositionDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkResultDialogFragment;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkResultDialogFragmentV2;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkmicAdjustPositionPingType;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListPresenter;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoDigitAvatarWidget;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.RoomModeFragment;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.VideoTalkSettingFragment;
import com.bytedance.android.live.liveinteract.linkpanel.viewholder.LinkPanelGuestViewHolder;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IListPairUsersData;
import com.bytedance.android.live.liveinteract.plantform.model.IPairUser;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.PrepareApplyUser;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomGuestWidget;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.dialog.SelfDisciplineTargetAdapterV2;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.ui.SelfDisciplineTimerView;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog;
import com.bytedance.android.live.liveinteract.widget.widget.VideoFriendPairDialog;
import com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceInviteListFragment;
import com.bytedance.android.live.livepkaudience.presenter.PkAudienceInviteListPresenter;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.model.AudienceLeaveSourceEnum;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeApplyResponse;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabGuideManager;
import com.bytedance.android.livesdk.config.link.VideoTalkIntegrationUtils;
import com.bytedance.android.livesdk.gift.effect.normal.utils.BitmapTranslateUtils;
import com.bytedance.android.livesdk.interactivity.roomintro.v2.RoomIntroDataSource;
import com.bytedance.android.livesdk.interactivity.roomintro.v2.adapter.RoomIntroLabelAdapter;
import com.bytedance.android.livesdk.interactivity.roomintro.v2.secondarydialog.RoomIntroLabelSelectDialog;
import com.bytedance.android.livesdk.ktvimpl.base.view.KtvGroupJoinDialogFragment;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoManager;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.microom.MicRoomAudienceTimeControlWidget;
import com.bytedance.android.livesdk.padutils.PadOrientationHelperKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.share.ShareTicketFragment;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerSysKickOutContent;
import com.bytedance.bdp.app.interactgame.biz.control.dialog.CertificateGuideDialog;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.diversion.model.ComplianceInfo;
import com.ss.android.ugc.aweme.diversion.model.VideoCutComplianceInfoResponse;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.AntiAddictionMask;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.ui.AntiAddictionExtraViewCallbackType;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.prop.widget.StickerTitleBarWidget;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS479S0200000_6 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(C294340BYv c294340BYv, LinkPlayerInfo linkPlayerInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = c294340BYv;
        this.l0 = linkPlayerInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(C295300Bb3 c295300Bb3, LinkPlayerInfo linkPlayerInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = c295300Bb3;
        this.l0 = linkPlayerInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(C301930Blk c301930Blk, C0B2N c0b2n, int i) {
        super(1);
        this.$t = i;
        this.l0 = c301930Blk;
        this.l1 = c0b2n;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(C0C0I c0c0i, TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0c0i;
        this.l0 = talkRoomBaseDynamicEmoji;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(C0C0N c0c0n, SendQuickInteractResultModel sendQuickInteractResultModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0c0n;
        this.l0 = sendQuickInteractResultModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(C317200COt c317200COt, C0CP1 c0cp1, int i) {
        super(1);
        this.$t = i;
        this.l1 = c317200COt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(DialogInterface dialogInterface, InterfaceC287750B9m interfaceC287750B9m, int i) {
        super(1);
        this.$t = i;
        this.l0 = dialogInterface;
        this.l1 = interfaceC287750B9m;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(View view, DataCenter dataCenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS479S0200000_6(MediatorLiveData mediatorLiveData, MediatorLiveData<Pair<Double, Double>> mediatorLiveData2, LiveData<Double> liveData) {
        super(1);
        this.$t = liveData;
        this.l1 = mediatorLiveData;
        this.l0 = mediatorLiveData2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(RecyclerView.ViewHolder viewHolder, SelfDisciplineTargetAdapterV2 selfDisciplineTargetAdapterV2, int i) {
        super(1);
        this.$t = i;
        this.l0 = viewHolder;
        this.l1 = selfDisciplineTargetAdapterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(FormatProfileDialog formatProfileDialog, ObjectAnimator objectAnimator, int i) {
        super(1);
        this.$t = i;
        this.l1 = formatProfileDialog;
        this.l0 = objectAnimator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS479S0200000_6(ConnectSubDevicePresenter connectSubDevicePresenter, ConnectSubDevicePresenter connectSubDevicePresenter2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = connectSubDevicePresenter;
        this.l0 = connectSubDevicePresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS479S0200000_6(SwitchCameraViewPresenter switchCameraViewPresenter, SwitchCameraViewPresenter switchCameraViewPresenter2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = switchCameraViewPresenter;
        this.l0 = switchCameraViewPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(VoiceLiveThemeAdapter voiceLiveThemeAdapter, IVoiceLiveTheme iVoiceLiveTheme, int i) {
        super(1);
        this.$t = i;
        this.l1 = voiceLiveThemeAdapter;
        this.l0 = iVoiceLiveTheme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(LiveSettingOGCActivityDeclareWidget liveSettingOGCActivityDeclareWidget, RoomCreateInfo roomCreateInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveSettingOGCActivityDeclareWidget;
        this.l0 = roomCreateInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS479S0200000_6(PreviewDailyVisibilityWidget previewDailyVisibilityWidget, PreviewDailyVisibilityWidget previewDailyVisibilityWidget2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = previewDailyVisibilityWidget;
        this.l0 = previewDailyVisibilityWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(PreviewLocationWidget previewLocationWidget, IUser iUser, int i) {
        super(1);
        this.$t = i;
        this.l1 = previewLocationWidget;
        this.l0 = iUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(LinkmicAdjustPositionPingType linkmicAdjustPositionPingType, AdjustGuestPositionDialog adjustGuestPositionDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = linkmicAdjustPositionPingType;
        this.l1 = adjustGuestPositionDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(BaseTalkApplyListPresenter baseTalkApplyListPresenter, IRoom iRoom, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseTalkApplyListPresenter;
        this.l0 = iRoom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(VideoDigitAvatarWidget videoDigitAvatarWidget, InterfaceC313390CAc interfaceC313390CAc, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoDigitAvatarWidget;
        this.l0 = interfaceC313390CAc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(RoomModeFragment.RoomModeItemViewHolder roomModeItemViewHolder, RoomModeFragment roomModeFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = roomModeItemViewHolder;
        this.l1 = roomModeFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter baseTalkApplyListPresenter, IRoom iRoom, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseTalkApplyListPresenter;
        this.l0 = iRoom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(LinkPanelGuestViewHolder linkPanelGuestViewHolder, ILinkPlayerInfoBridge iLinkPlayerInfoBridge, int i) {
        super(1);
        this.$t = i;
        this.l1 = linkPanelGuestViewHolder;
        this.l0 = iLinkPlayerInfoBridge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(ILinkPlayerInfoBridge iLinkPlayerInfoBridge, C295760Bbn c295760Bbn, int i) {
        super(1);
        this.$t = i;
        this.l0 = iLinkPlayerInfoBridge;
        this.l1 = c295760Bbn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(IWaitingListUser iWaitingListUser, IBaseUser iBaseUser, int i) {
        super(1);
        this.$t = i;
        this.l1 = iWaitingListUser;
        this.l0 = iBaseUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(LinkPlayerInfo linkPlayerInfo, PkAudienceInviteListPresenter pkAudienceInviteListPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = linkPlayerInfo;
        this.l1 = pkAudienceInviteListPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(PrepareApplyUser prepareApplyUser, C295940Bc5 c295940Bc5, int i) {
        super(1);
        this.$t = i;
        this.l0 = prepareApplyUser;
        this.l1 = c295940Bc5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(WaitingListUser waitingListUser, User user, int i) {
        super(1);
        this.$t = i;
        this.l1 = waitingListUser;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(MultiLinkVoiceBaseGuestLinkWidget multiLinkVoiceBaseGuestLinkWidget, C312970C8m c312970C8m, int i) {
        super(1);
        this.$t = i;
        this.l1 = multiLinkVoiceBaseGuestLinkWidget;
        this.l0 = c312970C8m;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget, C0CBT c0cbt, int i) {
        super(1);
        this.$t = i;
        this.l1 = multiLinkVideoTalkRoomGuestWidget;
        this.l0 = c0cbt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget, Runnable runnable, int i) {
        super(1);
        this.$t = i;
        this.l1 = multiLinkVideoTalkRoomGuestWidget;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(SelfDisciplineTimerView selfDisciplineTimerView, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = selfDisciplineTimerView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(ChatMatchViewModel chatMatchViewModel, IRoom iRoom, int i) {
        super(1);
        this.$t = i;
        this.l1 = chatMatchViewModel;
        this.l0 = iRoom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(ILinkmicAudienceSetting.LinkmicSettingStatus linkmicSettingStatus, LinkDistributeSettingDialog linkDistributeSettingDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = linkmicSettingStatus;
        this.l1 = linkDistributeSettingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(LiveInnerTabGuideManager liveInnerTabGuideManager, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveInnerTabGuideManager;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS479S0200000_6(RoomIntroLabelAdapter roomIntroLabelAdapter, RoomIntroLabelAdapter roomIntroLabelAdapter2, Function0<Integer> function0) {
        super(1);
        this.$t = function0;
        this.l1 = roomIntroLabelAdapter;
        this.l0 = roomIntroLabelAdapter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(RoomIntroLabelSelectDialog roomIntroLabelSelectDialog, C1407905Wg c1407905Wg, int i) {
        super(1);
        this.$t = i;
        this.l1 = roomIntroLabelSelectDialog;
        this.l0 = c1407905Wg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(KtvGroupJoinDialogFragment ktvGroupJoinDialogFragment, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = ktvGroupJoinDialogFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(KtvVideoManager ktvVideoManager, AbstractC315820CJl abstractC315820CJl, int i) {
        super(1);
        this.$t = i;
        this.l1 = ktvVideoManager;
        this.l0 = abstractC315820CJl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(KtvVideoManager ktvVideoManager, SurfaceView surfaceView, int i) {
        super(1);
        this.$t = i;
        this.l1 = ktvVideoManager;
        this.l0 = surfaceView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS479S0200000_6(DrawRoomListProvider drawRoomListProvider, DrawRoomListProvider drawRoomListProvider2, InterfaceC278950Apm<Integer> interfaceC278950Apm) {
        super(1);
        this.$t = interfaceC278950Apm;
        this.l1 = drawRoomListProvider;
        this.l0 = drawRoomListProvider2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(MicRoomAudienceTimeControlWidget micRoomAudienceTimeControlWidget, OfficialChannelInfo officialChannelInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = micRoomAudienceTimeControlWidget;
        this.l0 = officialChannelInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS479S0200000_6(ShareTicketFragment shareTicketFragment, ShareTicketFragment shareTicketFragment2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = shareTicketFragment;
        this.l0 = shareTicketFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(IRoom iRoom, VideoFriendPairDialog videoFriendPairDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = iRoom;
        this.l1 = videoFriendPairDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(Room room, BasePkAudienceInviteListFragment basePkAudienceInviteListFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = room;
        this.l1 = basePkAudienceInviteListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(CertificateGuideDialog certificateGuideDialog, C0BL8 c0bl8, int i) {
        super(1);
        this.$t = i;
        this.l1 = certificateGuideDialog;
        this.l0 = c0bl8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(AntiAddictionMask antiAddictionMask, C0B94 c0b94, int i) {
        super(1);
        this.$t = i;
        this.l1 = antiAddictionMask;
        this.l0 = c0b94;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(CheckableImageView checkableImageView, StickerTitleBarWidget stickerTitleBarWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = checkableImageView;
        this.l1 = stickerTitleBarWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(DraftBoxFragment draftBoxFragment, C0B8V c0b8v, int i) {
        super(1);
        this.$t = i;
        this.l1 = draftBoxFragment;
        this.l0 = c0b8v;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS479S0200000_6(ObservableEmitter observableEmitter, ObservableEmitter<Pair<AVMusic, String>> observableEmitter2, AVMusic aVMusic) {
        super(1);
        this.$t = aVMusic;
        this.l0 = observableEmitter;
        this.l1 = observableEmitter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(Boolean bool, VideoTalkSettingFragment videoTalkSettingFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = bool;
        this.l1 = videoTalkSettingFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(Boolean bool, Boolean bool2, int i) {
        super(1);
        this.$t = i;
        this.l0 = bool;
        this.l1 = bool2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(Runnable runnable, MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = runnable;
        this.l1 = multiLinkVideoTalkRoomGuestWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS479S0200000_6(Function0 function0, Function0<Boolean> function02, FragmentManager fragmentManager) {
        super(1);
        this.$t = fragmentManager;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS479S0200000_6(Function0 function0, Function0<Unit> function02, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS479S0200000_6(Function1 function1, Function1<? super ComplianceInfo, Unit> function12, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(Ref.IntRef intRef, ChatMatchViewModel chatMatchViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = intRef;
        this.l1 = chatMatchViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS479S0200000_6(Ref.ObjectRef objectRef, Ref.ObjectRef<C0BVM> objectRef2, SwitchCameraViewDialog switchCameraViewDialog) {
        super(1);
        this.$t = switchCameraViewDialog;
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
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        ((C0BL8) aLambdaS479S0200000_6.l0).LIZJ.invoke((CertificateGuideDialog) aLambdaS479S0200000_6.l1, obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        ((C0BL8) aLambdaS479S0200000_6.l0).LIZIZ.invoke((CertificateGuideDialog) aLambdaS479S0200000_6.l1, obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        ((C0BL8) aLambdaS479S0200000_6.l0).LIZJ.invoke((CertificateGuideDialog) aLambdaS479S0200000_6.l1, obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LiveSettingOGCActivityDeclareWidget) aLambdaS479S0200000_6.l1).uh((RoomCreateInfo) aLambdaS479S0200000_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        if (((C1430690nE0) obj).LIZ == 2) {
            ((PreviewLocationWidget) aLambdaS479S0200000_6.l1).Ch((IUser) aLambdaS479S0200000_6.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        ((Function0) aLambdaS479S0200000_6.l0).invoke();
        ((C308920Bx1) aLambdaS479S0200000_6.l1).LJIJJ.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        if (((LinkmicAdjustPositionPingType) aLambdaS479S0200000_6.l0) == LinkmicAdjustPositionPingType.AdjustPositionPingType_Cancel) {
            ((AdjustGuestPositionDialog) aLambdaS479S0200000_6.l1).recycleResources();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        ((MultiLinkVoiceBaseGuestLinkWidget) aLambdaS479S0200000_6.l1).x4((C312970C8m) aLambdaS479S0200000_6.l0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Runnable runnable = (Runnable) aLambdaS479S0200000_6.l0;
        if (runnable != null) {
            runnable.run();
        }
        ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1).cm();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Runnable runnable = (Runnable) aLambdaS479S0200000_6.l0;
        if (runnable != null) {
            runnable.run();
        }
        ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1).cm();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        ((SwitchCameraViewPresenter) aLambdaS479S0200000_6.l1).LIZJ().dismiss();
        ((Function1) aLambdaS479S0200000_6.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        PrepareApplyUser prepareApplyUser = (PrepareApplyUser) aLambdaS479S0200000_6.l0;
        if (!prepareApplyUser.LJFF) {
            prepareApplyUser.LJFF = true;
            InterfaceC296020BcD interfaceC296020BcD = ((C295940Bc5) aLambdaS479S0200000_6.l1).a;
            if (interfaceC296020BcD != null) {
                interfaceC296020BcD.LIZ(prepareApplyUser);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC2168008Up interfaceC2168008Up = ((C0C0I) aLambdaS479S0200000_6.l1).f;
        if (interfaceC2168008Up != null) {
            interfaceC2168008Up.onEmojiClick((TalkRoomBaseDynamicEmoji) aLambdaS479S0200000_6.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        PluginProperty<ILinkmicAudienceSetting.LinkmicSettingStatus> pluginProperty = LiveInfraPluginProperties.CHATROOM_DISTRIBUTE_RANGE;
        ILinkmicAudienceSetting.LinkmicSettingStatus linkmicSettingStatus = (ILinkmicAudienceSetting.LinkmicSettingStatus) aLambdaS479S0200000_6.l0;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, linkmicSettingStatus);
        ((LinkDistributeSettingDialog) aLambdaS479S0200000_6.l1).logDistributionItemSelect();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C294340BYv) aLambdaS479S0200000_6.l1).c.invoke((LinkPlayerInfo) aLambdaS479S0200000_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Throwable th = (Throwable) obj;
        ((DrawRoomListProvider) aLambdaS479S0200000_6.l1).LJJJJL().LJIJJ(th, BaseFeedMonitor.RequestType.SERVICE_REQUEST_TYPE_REFRESH);
        InterfaceC278950Apm interfaceC278950Apm = (InterfaceC278950Apm) aLambdaS479S0200000_6.l0;
        if (interfaceC278950Apm != null) {
            interfaceC278950Apm.onError(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC310640Bzn interfaceC310640Bzn = ((VoiceLiveThemeAdapter) aLambdaS479S0200000_6.l1).c;
        if (interfaceC310640Bzn != null) {
            interfaceC310640Bzn.deleteTheme((IVoiceLiveTheme) aLambdaS479S0200000_6.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        ((MicRoomAudienceTimeControlWidget) aLambdaS479S0200000_6.l1).uh((OfficialChannelInfo) aLambdaS479S0200000_6.l0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        ComplianceInfo complianceInfo = ((VideoCutComplianceInfoResponse) obj).getComplianceInfo();
        if (complianceInfo != null) {
            ((Function1) aLambdaS479S0200000_6.l1).invoke(complianceInfo);
        } else {
            ((Function0) aLambdaS479S0200000_6.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        if (((Boolean) ((Function1) aLambdaS479S0200000_6.l0).invoke(obj)).booleanValue()) {
            ((MediatorLiveData) aLambdaS479S0200000_6.l1).setValue(obj);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((DraftBoxFragment) aLambdaS479S0200000_6.l1).uV((C0B8V) aLambdaS479S0200000_6.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((DraftBoxFragment) aLambdaS479S0200000_6.l1).uV((C0B8V) aLambdaS479S0200000_6.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LiveSettingOGCActivityDeclareWidget) aLambdaS479S0200000_6.l1).uh((RoomCreateInfo) aLambdaS479S0200000_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        String file = (String) obj;
        Intrinsics.checkNotNullParameter(file, "file");
        ((ObservableEmitter) aLambdaS479S0200000_6.l0).onNext(TuplesKt.to((AVMusic) aLambdaS479S0200000_6.l1, file));
        ((ObservableEmitter) aLambdaS479S0200000_6.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        String file = (String) obj;
        Intrinsics.checkNotNullParameter(file, "file");
        ((ObservableEmitter) aLambdaS479S0200000_6.l0).onNext(TuplesKt.to((AVMusic) aLambdaS479S0200000_6.l1, file));
        ((ObservableEmitter) aLambdaS479S0200000_6.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        String file = (String) obj;
        Intrinsics.checkNotNullParameter(file, "file");
        ((ObservableEmitter) aLambdaS479S0200000_6.l0).onNext(TuplesKt.to((AVMusic) aLambdaS479S0200000_6.l1, file));
        ((ObservableEmitter) aLambdaS479S0200000_6.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Integer value = ((ConnectSubDevicePresenter) aLambdaS479S0200000_6.l1).LIZIZ.LIZJ.getValue();
        boolean z = false;
        if (value == null || value.intValue() <= 1) {
            z = true;
        }
        DataCenter dataCenter = ((ConnectSubDevicePresenter) aLambdaS479S0200000_6.l1).LIZJ;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_multi_camera_stauts_visiable", Boolean.valueOf(!z));
        }
        ((Function1) aLambdaS479S0200000_6.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        if (((IBaseUser) ((C1430760nE7) obj).data).getSecret() == 1) {
            ((PreviewDailyVisibilityWidget) aLambdaS479S0200000_6.l1).r = true;
        }
        ((PreviewDailyVisibilityWidget) aLambdaS479S0200000_6.l1).s = true;
        ((Function0) aLambdaS479S0200000_6.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        String string;
        Long l = (Long) obj;
        String strLIZ = ((C301930Blk) aLambdaS479S0200000_6.l0).LIZ();
        if (strLIZ != null) {
            if (l != null) {
                string = l.toString();
            } else {
                string = null;
            }
            if (strLIZ.equals(string)) {
                ((C0B2N) aLambdaS479S0200000_6.l1).finishWithSuccess();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        boolean z;
        float f;
        C291400BNn c291400BNn = (C291400BNn) obj;
        if (c291400BNn != null) {
            Boolean bool = (Boolean) aLambdaS479S0200000_6.l0;
            Boolean bool2 = (Boolean) aLambdaS479S0200000_6.l1;
            Boolean bool3 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool3) && Intrinsics.areEqual(bool2, bool3)) {
                z = true;
            } else {
                z = false;
            }
            c291400BNn.LIZJ = z;
            if (Intrinsics.areEqual(bool2, bool3)) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            c291400BNn.LJ = f;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        if (error instanceof CustomApiServerException) {
            ALogger.e(AdjustGuestPositionDialog.TAG, String.valueOf(((ApiException) error).getErrorCode()));
        } else {
            ALogger.e(AdjustGuestPositionDialog.TAG, error.getMessage());
        }
        if (((LinkmicAdjustPositionPingType) aLambdaS479S0200000_6.l0) == LinkmicAdjustPositionPingType.AdjustPositionPingType_Cancel) {
            ((AdjustGuestPositionDialog) aLambdaS479S0200000_6.l1).recycleResources();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((ILinkPlayerInfoBridge) aLambdaS479S0200000_6.l0).isAnonymous()) {
            ALogger.i("ttlive_link_apply_user_view_binder", "click on the anonymous user avatar for apply , do not pull up the profile card");
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a6));
        } else {
            ((C295730Bbk) aLambdaS479S0200000_6.l1).LJIIIIZZ(((ILinkPlayerInfoBridge) aLambdaS479S0200000_6.l0).getUser());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((ILinkPlayerInfoBridge) aLambdaS479S0200000_6.l0).isAnonymous()) {
            ALogger.i("ttlive_link_apply_user_view_binder", "click on the anonymous user avatar for apply , do not pull up the profile card");
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a6));
        } else {
            ((C295730Bbk) aLambdaS479S0200000_6.l1).LJIIIIZZ(((ILinkPlayerInfoBridge) aLambdaS479S0200000_6.l0).getUser());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Throwable th = (Throwable) obj;
        ((BaseTalkApplyListPresenter) aLambdaS479S0200000_6.l1).LJFF = false;
        long id = ((IRoom) aLambdaS479S0200000_6.l0).getId();
        String anchorId = ((IRoom) aLambdaS479S0200000_6.l0).getAnchorId();
        Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
        C0CB7.LJJJI(id, anchorId, th);
        C0BYG c0byg = (C0BYG) ((BaseTalkApplyListPresenter) aLambdaS479S0200000_6.l1).LIZIZ;
        Intrinsics.checkNotNull(th);
        c0byg.onFailed(th);
        ((C0BYG) ((BaseTalkApplyListPresenter) aLambdaS479S0200000_6.l1).LIZIZ).vV(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        VideoDigitAvatarWidget videoDigitAvatarWidget = (VideoDigitAvatarWidget) aLambdaS479S0200000_6.l1;
        InterfaceC313390CAc interfaceC313390CAc = (InterfaceC313390CAc) aLambdaS479S0200000_6.l0;
        videoDigitAvatarWidget.getClass();
        if (!C309430Bxq.LJJII() && interfaceC313390CAc != null && interfaceC313390CAc.getVideoCapture() == 5) {
            interfaceC313390CAc.setVideoCapture(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        SendQuickInteractResultModel.Code code;
        int iIntValue = ((Number) obj).intValue();
        if (((C0C0N) aLambdaS479S0200000_6.l1).getCallContext() != null) {
            SendQuickInteractResultModel sendQuickInteractResultModel = (SendQuickInteractResultModel) aLambdaS479S0200000_6.l0;
            if (iIntValue == 1) {
                code = SendQuickInteractResultModel.Code.Success;
            } else {
                code = SendQuickInteractResultModel.Code.Failed;
            }
            sendQuickInteractResultModel.setCode(code);
            ((C0C0N) aLambdaS479S0200000_6.l1).finishWithResult((SendQuickInteractResultModel) aLambdaS479S0200000_6.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LJFF;
        Boolean bool = (Boolean) aLambdaS479S0200000_6.l0;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        ALogger.e("VideoTalkSettingFragment", "UpdateEnlargeGuestSettings error");
        C0BUS c0bus = ((VideoTalkSettingFragment) aLambdaS479S0200000_6.l1).c;
        if (c0bus != null) {
            c0bus.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Throwable th = (Throwable) obj;
        ((com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter) aLambdaS479S0200000_6.l1).LJFF = false;
        long id = ((IRoom) aLambdaS479S0200000_6.l0).getId();
        String ownerUserIdString = ((IRoom) aLambdaS479S0200000_6.l0).getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        C0CB7.LJJJI(id, ownerUserIdString, th);
        C0BY4 c0by4 = (C0BY4) ((com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter) aLambdaS479S0200000_6.l1).LIZIZ;
        Intrinsics.checkNotNull(th);
        c0by4.onFailed(th);
        ((C0BY4) ((com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter) aLambdaS479S0200000_6.l1).LIZIZ).Jg(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = ((LinkPanelGuestViewHolder) aLambdaS479S0200000_6.l1).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1450600nk7.LIZ(context, new ALambdaS531S0200000_6((LinkPanelGuestViewHolder) aLambdaS479S0200000_6.l1, (ILinkPlayerInfoBridge) aLambdaS479S0200000_6.l0, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = ((LinkPanelGuestViewHolder) aLambdaS479S0200000_6.l1).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1450600nk7.LIZ(context, new ALambdaS531S0200000_6((LinkPanelGuestViewHolder) aLambdaS479S0200000_6.l1, (ILinkPlayerInfoBridge) aLambdaS479S0200000_6.l0, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Throwable th = (Throwable) obj;
        ((SwitchCameraViewPresenter) aLambdaS479S0200000_6.l1).LIZJ().dismiss();
        ((Function1) aLambdaS479S0200000_6.l0).invoke(Boolean.FALSE);
        Intrinsics.checkNotNull(th);
        String strLIZIZ = C1428350nAE.LIZIZ(th);
        if (strLIZIZ == null) {
            strLIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11a784);
        }
        ToastUtil.centerToast(strLIZIZ);
        th.getMessage();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        if (((IWaitingListUser) aLambdaS479S0200000_6.l1).isAnonymous()) {
            ALogger.i("ttlive_simple_guest_apply_view_holder", "click on the anonymous user avatar for apply , do not pull up the profile card");
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a6));
        } else {
            RxBus.LIZJ().LIZ(new UserProfileEvent((IBaseUser) aLambdaS479S0200000_6.l0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        String str;
        C12M5 c12m5 = (C12M5) obj;
        SimpleDateFormat simpleDateFormat = C1472505iq.LIZ;
        Activity activity = (Activity) aLambdaS479S0200000_6.l0;
        Intrinsics.checkNotNull(c12m5);
        if (((C1417120ms7) aLambdaS479S0200000_6.l1).LIZ == 1) {
            str = "video_live_link";
        } else {
            str = "radio_live_link";
        }
        C1472505iq.LIZIZ(activity, c12m5, R.string.__res_0x7f119be0, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DataCenter dataCenter = ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1).dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_close_room_from_small_window_play", Boolean.FALSE);
        }
        Runnable runnable = (Runnable) aLambdaS479S0200000_6.l0;
        if (runnable != null) {
            runnable.run();
        }
        ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1).cm();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DataCenter dataCenter = ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1).dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_close_room_from_small_window_play", Boolean.FALSE);
        }
        Runnable runnable = (Runnable) aLambdaS479S0200000_6.l0;
        if (runnable != null) {
            runnable.run();
        }
        ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1).cm();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ILinkPlayerInfoBridge mPlayerInfo = ((SelfDisciplineTimerView) aLambdaS479S0200000_6.l1).getMPlayerInfo();
        if (mPlayerInfo != null) {
            Context context = (Context) aLambdaS479S0200000_6.l0;
            IBaseUser user = mPlayerInfo.getUser();
            Intrinsics.checkNotNull(user);
            C0C71.LIZ(context, user.getIdString());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        if (C0Q6W.LJLJJI().LJIIIZ() && ((View) aLambdaS479S0200000_6.l1).getWidth() > 0 && ((View) aLambdaS479S0200000_6.l1).getHeight() > 0) {
            ((DataCenter) aLambdaS479S0200000_6.l0).lambda$put$1("cmd_multi_leave_room_show_view_mock", BitmapTranslateUtils.LJ((View) aLambdaS479S0200000_6.l1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        String prompt;
        Throwable th = (Throwable) obj;
        if ((th instanceof ApiServerException) && (prompt = ((ApiServerException) th).getPrompt()) != null) {
            ToastUtil.centerToast(prompt);
        }
        ((DialogInterface) aLambdaS479S0200000_6.l0).dismiss();
        ((InterfaceC287750B9m) aLambdaS479S0200000_6.l1).onFinish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        CompositeDisposable compositeDisposable;
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS479S0200000_6.l0;
        int i = intRef.element - 1;
        intRef.element = i;
        if (i == 0) {
            ChatMatchViewModel chatMatchViewModel = (ChatMatchViewModel) aLambdaS479S0200000_6.l1;
            Disposable disposable = chatMatchViewModel.u;
            if (disposable != null && (compositeDisposable = chatMatchViewModel.w) != null) {
                compositeDisposable.remove(disposable);
            }
            ((ChatMatchViewModel) aLambdaS479S0200000_6.l1).f.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Throwable th = (Throwable) obj;
        ((SwitchCameraViewPresenter) aLambdaS479S0200000_6.l1).LIZJ().dismiss();
        ((Function1) aLambdaS479S0200000_6.l0).invoke(Boolean.FALSE);
        Intrinsics.checkNotNull(th);
        String strLIZIZ = C1428350nAE.LIZIZ(th);
        if (strLIZIZ == null) {
            strLIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11a784);
        }
        ToastUtil.centerToast(strLIZIZ);
        th.getMessage();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        IMiddlewareHostSocial.InviteFriendsConfig inviteFriendByIM = (IMiddlewareHostSocial.InviteFriendsConfig) obj;
        Intrinsics.checkNotNullParameter(inviteFriendByIM, "$this$inviteFriendByIM");
        C0C7U.LIZ(inviteFriendByIM, (Room) aLambdaS479S0200000_6.l0, ((BasePkAudienceInviteListFragment) aLambdaS479S0200000_6.l1).EV(), ((BasePkAudienceInviteListFragment) aLambdaS479S0200000_6.l1).FV());
        inviteFriendByIM.setUserListFilter(((BasePkAudienceInviteListFragment) aLambdaS479S0200000_6.l1).z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        IMiddlewareHostSocial.InviteFriendsConfig inviteFriendsByIM = (IMiddlewareHostSocial.InviteFriendsConfig) obj;
        Intrinsics.checkNotNullParameter(inviteFriendsByIM, "$this$inviteFriendsByIM");
        C0C7U.LIZ(inviteFriendsByIM, (Room) aLambdaS479S0200000_6.l0, ((BasePkAudienceInviteListFragment) aLambdaS479S0200000_6.l1).EV(), ((BasePkAudienceInviteListFragment) aLambdaS479S0200000_6.l1).FV());
        inviteFriendsByIM.setUserListFilter(((BasePkAudienceInviteListFragment) aLambdaS479S0200000_6.l1).z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        InterfaceC295410BbE interfaceC295410BbE;
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        C295300Bb3 c295300Bb3 = (C295300Bb3) aLambdaS479S0200000_6.l1;
        if (c295300Bb3.a == 0) {
            LinkPlayerInfo linkPlayerInfo = (LinkPlayerInfo) aLambdaS479S0200000_6.l0;
            if (!linkPlayerInfo.isHasApplied) {
                linkPlayerInfo.isHasApplied = true;
                InterfaceC295410BbE interfaceC295410BbE2 = c295300Bb3.b;
                if (interfaceC295410BbE2 != null) {
                    c295300Bb3.getAdapterPosition();
                    interfaceC295410BbE2.LIZJ(linkPlayerInfo);
                }
            }
        } else {
            LinkPlayerInfo linkPlayerInfo2 = (LinkPlayerInfo) aLambdaS479S0200000_6.l0;
            if (!linkPlayerInfo2.isHasInvited && (interfaceC295410BbE = c295300Bb3.b) != null) {
                interfaceC295410BbE.LIZIZ(linkPlayerInfo2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        if (((WaitingListUser) aLambdaS479S0200000_6.l1).isAnonymous()) {
            ALogger.i("ttlive_simple_pk_guest_apply_view_holder", "click on the anonymous user avatar for apply , do not pull up the profile card");
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a6));
        } else {
            RxBus.LIZJ().LIZ(new UserProfileEvent((User) aLambdaS479S0200000_6.l0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        User user;
        C0BXO c0bxo;
        IBaseUser user2 = ((LinkPlayerInfo) aLambdaS479S0200000_6.l0).getUser();
        if (user2 != null && (user = (User) ModelXCastToKt.toModel(user2)) != null && (c0bxo = (C0BXO) ((PkAudienceInviteListPresenter) aLambdaS479S0200000_6.l1).LIZIZ) != null) {
            c0bxo.zV(user);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ((SwitchCameraViewPresenter) aLambdaS479S0200000_6.l1).LIZJ().dismiss();
        ((Function1) aLambdaS479S0200000_6.l0).invoke(Boolean.FALSE);
        String strLIZIZ = C1428350nAE.LIZIZ(throwable);
        if (strLIZIZ == null) {
            strLIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11a784);
        }
        ToastUtil.centerToast(strLIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        boolean z;
        float f;
        C291400BNn c291400BNn = (C291400BNn) obj;
        if (c291400BNn != null) {
            Boolean bool = (Boolean) aLambdaS479S0200000_6.l0;
            Boolean bool2 = (Boolean) aLambdaS479S0200000_6.l1;
            Boolean bool3 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool3) && Intrinsics.areEqual(bool2, bool3)) {
                z = true;
            } else {
                z = false;
            }
            c291400BNn.LIZJ = z;
            if (Intrinsics.areEqual(bool2, bool3)) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            c291400BNn.LJ = f;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        String strLJJLIIIJILLIZJL;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update audio linkType failed ");
        sb.append(it);
        ALogger.e("ttlive_link_camera", StringBuilderCache.release(sb));
        KtvVideoManager ktvVideoManager = (KtvVideoManager) aLambdaS479S0200000_6.l1;
        if (ktvVideoManager.c) {
            strLJJLIIIJILLIZJL = "";
        } else {
            strLJJLIIIJILLIZJL = ktvVideoManager.e.LJJLIIIJILLIZJL();
        }
        if (((AbstractC315820CJl) aLambdaS479S0200000_6.l0).LIZIZ) {
            ((KtvVideoManager) aLambdaS479S0200000_6.l1).LJJIJ("", strLJJLIIIJILLIZJL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        KtvVideoManager ktvVideoManager = (KtvVideoManager) aLambdaS479S0200000_6.l1;
        InterfaceC315850CJo interfaceC315850CJo = ktvVideoManager.k;
        if (interfaceC315850CJo != null) {
            interfaceC315850CJo.LJI((SurfaceView) aLambdaS479S0200000_6.l0, ktvVideoManager.LJIIZILJ(), true);
        }
        ((KtvVideoManager) aLambdaS479S0200000_6.l1).LJJIII("openCamera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        FragmentActivity activity;
        String str = (String) obj;
        Function0 function0 = (Function0) aLambdaS479S0200000_6.l1;
        if (function0 == null || !((Boolean) function0.invoke()).booleanValue()) {
            List<Fragment> fragments = ((FragmentManager) aLambdaS479S0200000_6.l0).getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            Fragment fragment = (Fragment) CollectionsKt___CollectionsKt.getOrNull(fragments, 0);
            if (fragment != null && (activity = fragment.getActivity()) != null) {
                ECRouterService.INSTANCE.openAllSchema(str, activity);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        String str = (String) obj;
        ((ShareTicketFragment) aLambdaS479S0200000_6.l1).B = false;
        Intrinsics.checkNotNull(str);
        if (str.length() > 0) {
            Function0 function0 = (Function0) aLambdaS479S0200000_6.l0;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11ab3e);
        }
        ((ShareTicketFragment) aLambdaS479S0200000_6.l1).F.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        double dDoubleValue;
        double dDoubleValue2;
        Double d = (Double) obj;
        MediatorLiveData mediatorLiveData = (MediatorLiveData) aLambdaS479S0200000_6.l1;
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            int i = C284330AyS.LIZIZ;
            dDoubleValue = C284330AyS.LIZ;
        }
        Double dValueOf = Double.valueOf(dDoubleValue);
        Double d2 = (Double) ((LiveData) aLambdaS479S0200000_6.l0).getValue();
        if (d2 != null) {
            dDoubleValue2 = d2.doubleValue();
        } else {
            dDoubleValue2 = 0.0d;
        }
        mediatorLiveData.setValue(new Pair(dValueOf, Double.valueOf(dDoubleValue2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        double dDoubleValue;
        double dDoubleValue2;
        Double d = (Double) obj;
        MediatorLiveData mediatorLiveData = (MediatorLiveData) aLambdaS479S0200000_6.l1;
        Double d2 = (Double) ((LiveData) aLambdaS479S0200000_6.l0).getValue();
        if (d2 != null) {
            dDoubleValue = d2.doubleValue();
        } else {
            int i = C284330AyS.LIZIZ;
            dDoubleValue = C284330AyS.LIZ;
        }
        Double dValueOf = Double.valueOf(dDoubleValue);
        if (d != null) {
            dDoubleValue2 = d.doubleValue();
        } else {
            dDoubleValue2 = 0.0d;
        }
        mediatorLiveData.setValue(new Pair(dValueOf, Double.valueOf(dDoubleValue2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Dialog dialog = ((CertificateGuideDialog) aLambdaS479S0200000_6.l1).LIZJ;
        if (dialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            dialog = null;
        }
        dialog.dismiss();
        ((C0BL8) aLambdaS479S0200000_6.l0).LIZIZ.invoke((CertificateGuideDialog) aLambdaS479S0200000_6.l1, obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Boolean bool = (Boolean) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get init Success State: ");
        sb.append(bool);
        sb.append(' ');
        C197347123a.LIZLLL("PlayEvent", StringBuilderCache.release(sb));
        if (bool.booleanValue()) {
            Function0 function0 = (Function0) aLambdaS479S0200000_6.l1;
            if (function0 != null) {
                function0.invoke();
            }
            Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS479S0200000_6.l0).element;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C197347123a.LIZIZ("PlayEvent", "get init Success State error", th);
        Function0 function0 = (Function0) aLambdaS479S0200000_6.l1;
        if (function0 != null) {
            function0.invoke();
        }
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS479S0200000_6.l0).element;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View.OnClickListener second = ((AntiAddictionMask) aLambdaS479S0200000_6.l1).getPrimaryButton().getSecond();
        if (second != null) {
            second.onClick(it);
        }
        C0B94 c0b94 = (C0B94) aLambdaS479S0200000_6.l0;
        if (c0b94 != null) {
            c0b94.LIZ(AntiAddictionExtraViewCallbackType.FEEDBACK);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        int i;
        float fFloatValue = ((Number) obj).floatValue();
        if (((CheckableImageView) aLambdaS479S0200000_6.l0).isEnabled()) {
            CheckableImageView checkableImageView = (CheckableImageView) aLambdaS479S0200000_6.l0;
            int i2 = 1;
            if (fFloatValue == 1.0f && ((StickerTitleBarWidget) aLambdaS479S0200000_6.l1).i) {
                i = 0;
            } else {
                i = 8;
            }
            checkableImageView.setVisibility(i);
            CheckableImageView checkableImageView2 = (CheckableImageView) aLambdaS479S0200000_6.l0;
            if (checkableImageView2.getAlpha() != 1.0f) {
                i2 = 2;
            }
            checkableImageView2.setImportantForAccessibility(i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        ((SwitchCameraViewPresenter) aLambdaS479S0200000_6.l1).LIZJ().dismiss();
        ((Function1) aLambdaS479S0200000_6.l0).invoke(Boolean.TRUE);
        Integer value = ((SwitchCameraViewPresenter) aLambdaS479S0200000_6.l1).LIZJ.LIZLLL.getValue();
        boolean z = false;
        if (value == null || value.intValue() <= 1) {
            z = true;
        }
        DataCenter dataCenter = ((SwitchCameraViewPresenter) aLambdaS479S0200000_6.l1).LIZLLL;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_multi_camera_stauts_visiable", Boolean.valueOf(!z));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LJFF;
        Boolean boolValueOf = Boolean.valueOf(!((Boolean) aLambdaS479S0200000_6.l0).booleanValue());
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        Switch r1 = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((VideoTalkSettingFragment) aLambdaS479S0200000_6.l1).JV(), R.id.zn3);
        if (r1 != null) {
            r1.setChecked(!((Boolean) aLambdaS479S0200000_6.l0).booleanValue());
        }
        C0BUS c0bus = ((VideoTalkSettingFragment) aLambdaS479S0200000_6.l1).c;
        if (c0bus != null) {
            c0bus.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((ILinkPlayerInfoBridge) aLambdaS479S0200000_6.l0).isActive() && ((ILinkPlayerInfoBridge) aLambdaS479S0200000_6.l0).getListUserType() == 1) {
            C295760Bbn c295760Bbn = (C295760Bbn) aLambdaS479S0200000_6.l1;
            IBaseUser user = ((ILinkPlayerInfoBridge) aLambdaS479S0200000_6.l0).getUser();
            c295760Bbn.getClass();
            if (user != null) {
                RxBus rxBusLIZJ = RxBus.LIZJ();
                UserProfileEvent userProfileEvent = new UserProfileEvent(user);
                userProfileEvent.setClickUserPosition("pk_linked_audience");
                userProfileEvent.setReportSource("audience_audio");
                userProfileEvent.setReportType("data_card_linked_audience");
                rxBusLIZJ.LIZ(userProfileEvent);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Context context = ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1).context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        LinkResultDialogFragment.Companion.getClass();
        String str = LinkResultDialogFragment.TAG;
        if (supportFragmentManager.findFragmentByTag(str) == null) {
            MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget = (MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1;
            C291760BOx c291760BOx = LinkResultDialogFragmentV2.Companion;
            ILinkerKickOutContent iLinkerKickOutContent = ((C0CBT) aLambdaS479S0200000_6.l0).LJJIJ;
            Intrinsics.checkNotNull(iLinkerKickOutContent);
            AudienceLeaveSourceEnum audienceLeaveSourceEnum = AudienceLeaveSourceEnum.AudienceLeave_Kick_Out;
            c291760BOx.getClass();
            multiLinkVideoTalkRoomGuestWidget.Vj(C291760BOx.LIZIZ(iLinkerKickOutContent, audienceLeaveSourceEnum, null));
            LinkResultDialogFragmentV2 linkResultDialogFragmentV2Vi = ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1).Vi();
            if (linkResultDialogFragmentV2Vi != null) {
                Context context2 = ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1).context;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager2 = ((FragmentActivity) context2).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                linkResultDialogFragmentV2Vi.showNow(supportFragmentManager2, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Context context = ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1).context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        LinkResultDialogFragment.Companion.getClass();
        String str = LinkResultDialogFragment.TAG;
        if (supportFragmentManager.findFragmentByTag(str) == null) {
            MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget = (MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1;
            C291760BOx c291760BOx = LinkResultDialogFragmentV2.Companion;
            LinkerSysKickOutContent linkerSysKickOutContent = ((C0CBT) aLambdaS479S0200000_6.l0).LJJIJIIJI;
            Intrinsics.checkNotNull(linkerSysKickOutContent);
            AudienceLeaveSourceEnum audienceLeaveSourceEnum = AudienceLeaveSourceEnum.AudienceLeave_Sys_Kick_Out;
            c291760BOx.getClass();
            multiLinkVideoTalkRoomGuestWidget.Vj(C291760BOx.LIZJ(linkerSysKickOutContent, audienceLeaveSourceEnum, null));
            LinkResultDialogFragmentV2 linkResultDialogFragmentV2Vi = ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1).Vi();
            if (linkResultDialogFragmentV2Vi != null) {
                Context context2 = ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1).context;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager2 = ((FragmentActivity) context2).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                linkResultDialogFragmentV2Vi.showNow(supportFragmentManager2, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Context context = ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1).context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        LinkResultDialogFragment.Companion.getClass();
        String str = LinkResultDialogFragment.TAG;
        if (supportFragmentManager.findFragmentByTag(str) == null) {
            MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget = (MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1;
            C291760BOx c291760BOx = LinkResultDialogFragmentV2.Companion;
            ILeaveChannelResponse iLeaveChannelResponse = ((C0CBT) aLambdaS479S0200000_6.l0).LJJIJIIJIL;
            Intrinsics.checkNotNull(iLeaveChannelResponse);
            AudienceLeaveSourceEnum audienceLeaveSourceEnum = AudienceLeaveSourceEnum.AudienceLeave_Leave;
            c291760BOx.getClass();
            multiLinkVideoTalkRoomGuestWidget.Vj(C291760BOx.LIZ(iLeaveChannelResponse, audienceLeaveSourceEnum, null));
            LinkResultDialogFragmentV2 linkResultDialogFragmentV2Vi = ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1).Vi();
            if (linkResultDialogFragmentV2Vi != null) {
                Context context2 = ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS479S0200000_6.l1).context;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager2 = ((FragmentActivity) context2).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                linkResultDialogFragmentV2Vi.showNow(supportFragmentManager2, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = !((C0C72) ((RecyclerView.ViewHolder) aLambdaS479S0200000_6.l0)).b.isSelected();
        ((C0C72) ((RecyclerView.ViewHolder) aLambdaS479S0200000_6.l0)).a.setSelected(z);
        ((C0C72) ((RecyclerView.ViewHolder) aLambdaS479S0200000_6.l0)).b.setSelected(z);
        ((SelfDisciplineTargetAdapterV2) aLambdaS479S0200000_6.l1).c = ((C0C72) ((RecyclerView.ViewHolder) aLambdaS479S0200000_6.l0)).a.getText().toString();
        SelfDisciplineTargetAdapterV2 selfDisciplineTargetAdapterV2 = (SelfDisciplineTargetAdapterV2) aLambdaS479S0200000_6.l1;
        InterfaceC312560C6x interfaceC312560C6x = selfDisciplineTargetAdapterV2.d;
        String str = selfDisciplineTargetAdapterV2.c;
        Intrinsics.checkNotNull(str);
        interfaceC312560C6x.onTargetConfirmed(str);
        ((SelfDisciplineTargetAdapterV2) aLambdaS479S0200000_6.l1).notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Throwable th = (Throwable) obj;
        ALogger.w(ChatMatchViewModel.x, th);
        new C1417120ms7(2, new ALambdaS531S0200000_6((ChatMatchViewModel) aLambdaS479S0200000_6.l1, (IRoom) aLambdaS479S0200000_6.l0, 21), AFLambdaS302S0000000_6.get$arr$(157)).LIZJ(th);
        VideoTalkIntegrationUtils.INSTANCE.updateAudiencePrepareApplyFlag(((ChatMatchViewModel) aLambdaS479S0200000_6.l1).b, false);
        C0C7H.LJIIJ().LJIILL(0);
        ((ChatMatchViewModel) aLambdaS479S0200000_6.l1).k.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[RadioSubtitleComponent] requestInitRtcInfo suc: ");
        Object obj2 = null;
        if (c12m5 != null) {
            obj2 = c12m5.LIZJ;
        }
        sb.append(obj2);
        sb.append(" isDestroy:");
        sb.append(((C317200COt) aLambdaS479S0200000_6.l1).LJI);
        ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
        C317200COt c317200COt = (C317200COt) aLambdaS479S0200000_6.l1;
        if (!c317200COt.LJI) {
            if (c12m5 != null && c12m5.LIZJ != 0) {
                DATA data = c12m5.LIZJ;
                c317200COt.LJII = (C259820A0b) data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                c317200COt.LJII((C259820A0b) data);
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f11ac7f);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        Integer numValueOf;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[RadioSubtitleComponent] request error: ");
        String message = null;
        if (th != null) {
            numValueOf = Integer.valueOf(C21237017wz.LIZ(th));
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(',');
        if (th != null) {
            message = th.getMessage();
        }
        sb.append(message);
        ALogger.e("RadioStageContainerWidget", StringBuilderCache.release(sb));
        final C317200COt c317200COt = (C317200COt) aLambdaS479S0200000_6.l1;
        if (!c317200COt.LJI && c317200COt.LJFF < 3) {
            MainThreadPostUtils.LIZJ(new Runnable() { // from class: X.0COx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c317200COt.LJIIIIZZ();
                    c317200COt.LJFF++;
                }
            }, 2000L);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036 A[PHI: r0
      0x0036: PHI (r0v9 java.lang.String) = (r0v6 java.lang.String), (r0v15 java.lang.String) binds: [B:21:0x004b, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$58(kotlin.jvm.internal.ALambdaS479S0200000_6 r6, java.lang.Object r7) {
        /*
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            java.lang.Object r0 = r6.l0
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            if (r0 == 0) goto L3e
            java.lang.Class<com.bytedance.android.livesdkapi.resolution.IResolutionService> r0 = com.bytedance.android.livesdkapi.resolution.IResolutionService.class
            com.bytedance.android.live.base.IService r5 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdkapi.resolution.IResolutionService r5 = (com.bytedance.android.livesdkapi.resolution.IResolutionService) r5
            r4 = 0
            if (r5 == 0) goto L43
            java.lang.Object r0 = r6.l1
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            long r2 = r0.getRoomId()
            java.lang.Object r1 = r6.l1
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r1
            boolean r0 = r1 instanceof com.bytedance.android.livesdkapi.depend.model.live.Room
            if (r0 == 0) goto L41
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r1
            if (r1 == 0) goto L41
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r1 = r1.getStreamUrl()
        L2b:
            r0 = 0
            X.0ZUV r0 = r5.getPullStreamResolutionNew(r2, r1, r0)
            if (r0 == 0) goto L43
            java.lang.String r0 = r0.LIZ
            if (r0 == 0) goto L43
        L36:
            r4 = r0
        L37:
            java.lang.Object r0 = r6.l0
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r4)
        L3e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L41:
            r1 = r4
            goto L2b
        L43:
            java.lang.Object r0 = r6.l1
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            java.lang.String r0 = r0.getMultiStreamDefaultQualitySdkKey()
            if (r0 != 0) goto L36
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS479S0200000_6.invoke$58(kotlin.jvm.internal.ALambdaS479S0200000_6, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        C276210AlM c276210AlM;
        C1161304Zk c1161304ZkLJI;
        Room room = (Room) obj;
        Intrinsics.checkNotNullParameter(room, "room");
        String strValueOf = String.valueOf(room.getId());
        boolean z = false;
        if (((Map) aLambdaS479S0200000_6.l0).containsKey(strValueOf) && (c276210AlM = (C276210AlM) ((Map) aLambdaS479S0200000_6.l0).get(strValueOf)) != null && !c276210AlM.LIZIZ && (c1161304ZkLJI = ((C272650Afc) aLambdaS479S0200000_6.l1).LJI()) != null && ((InterfaceC272660Afd) c1161304ZkLJI.LIZ(InterfaceC272660Afd.class)).S71(strValueOf)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        UpdateLinkTypeApplyResponse resp = (UpdateLinkTypeApplyResponse) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (!resp.isValid()) {
            ALogger.e("ttlive_link_camera", "update audio linkType resp invalid");
        }
        String strLJJLIIIJILLIZJL = resp.rtcExtInfo;
        String str = "";
        if (strLJJLIIIJILLIZJL == null) {
            KtvVideoManager ktvVideoManager = (KtvVideoManager) aLambdaS479S0200000_6.l1;
            if (ktvVideoManager.c) {
                strLJJLIIIJILLIZJL = "";
            } else {
                strLJJLIIIJILLIZJL = ktvVideoManager.e.LJJLIIIJILLIZJL();
            }
        }
        String str2 = resp.liveCoreExtInfo;
        if (str2 != null) {
            str = str2;
        }
        if (((AbstractC315820CJl) aLambdaS479S0200000_6.l0).LIZIZ) {
            ((KtvVideoManager) aLambdaS479S0200000_6.l1).LJJIJ(strLJJLIIIJILLIZJL, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) aLambdaS479S0200000_6.l0;
        ((KtvVideoManager) aLambdaS479S0200000_6.l1).getClass();
        int i = 1;
        jSONObject.put("song_type", 1);
        JSONObject jSONObject2 = (JSONObject) aLambdaS479S0200000_6.l0;
        if (((KtvVideoManager) aLambdaS479S0200000_6.l1).LJIIZILJ().LIZ != 1) {
            i = 0;
        }
        jSONObject2.put("camera_open", i);
        InterfaceC639450Ovs interfaceC639450OvsLJIJ = ((KtvVideoManager) aLambdaS479S0200000_6.l1).LJIJ();
        if (interfaceC639450OvsLJIJ != null) {
            interfaceC639450OvsLJIJ.addSeiField(((KtvVideoManager) aLambdaS479S0200000_6.l1).y, (JSONObject) aLambdaS479S0200000_6.l0, 1, false, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        String str;
        String str2;
        IBroadcastMultiCameraService iBroadcastMultiCameraService;
        if (((Boolean) obj).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 19982);
            C0BVM c0bvm = (C0BVM) ((Ref.ObjectRef) aLambdaS479S0200000_6.l0).element;
            if (c0bvm == null || (str = c0bvm.LIZIZ) == null) {
                str = "副设备";
            }
            sb.append(str);
            sb.append("的连接已断开");
            PadOrientationHelperKt.centerToast(StringBuilderCache.release(sb));
            C0BVM c0bvm2 = (C0BVM) ((Ref.ObjectRef) aLambdaS479S0200000_6.l0).element;
            String strLJIIJJI = null;
            if (c0bvm2 != null) {
                str2 = c0bvm2.LIZ;
            } else {
                str2 = null;
            }
            C0BVO c0bvo = ((SwitchCameraViewDialog) aLambdaS479S0200000_6.l1).rtcManager;
            if (c0bvo != null) {
                strLJIIJJI = c0bvo.LJIIJJI();
            }
            if (Intrinsics.areEqual(str2, strLJIIJJI) && (iBroadcastMultiCameraService = (IBroadcastMultiCameraService) ServiceManager.getService(IBroadcastMultiCameraService.class)) != null) {
                iBroadcastMultiCameraService.switchToLocalCameraView(((SwitchCameraViewDialog) aLambdaS479S0200000_6.l1).getDataCenter());
            }
        }
        ((SwitchCameraViewDialog) aLambdaS479S0200000_6.l1).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        AICreationQueueInfo aICreationQueueInfoLIZIZ;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((DraftBoxFragment) aLambdaS479S0200000_6.l1).uV((C0B8V) aLambdaS479S0200000_6.l0));
        Set<BriefAwemeDraft> set = ((DraftBoxFragment) aLambdaS479S0200000_6.l1).B;
        ArrayList arrayList = new ArrayList();
        for (BriefAwemeDraft briefAwemeDraft : set) {
            BriefAwemeDraft briefAwemeDraft2 = briefAwemeDraft;
            if ((briefAwemeDraft2 instanceof AwemeDraft) && (aICreationQueueInfoLIZIZ = C426180Ggf.LIZIZ((AwemeDraft) briefAwemeDraft2)) != null && aICreationQueueInfoLIZIZ.isInProgress()) {
                arrayList.add(briefAwemeDraft);
            }
        }
        creativeMobEvent.appendParam("draft_ai_loading_cnt", arrayList.size());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        String string;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        HSImageView hSImageView = ((FormatProfileDialog) aLambdaS479S0200000_6.l1).ivButtonFollowIcon;
        AppCompatTextView appCompatTextView = null;
        if (hSImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivButtonFollowIcon");
            hSImageView = null;
        }
        hSImageView.setVisibility(8);
        AppCompatTextView appCompatTextView2 = ((FormatProfileDialog) aLambdaS479S0200000_6.l1).tvButtonFollowText;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
            appCompatTextView2 = null;
        }
        appCompatTextView2.setVisibility(0);
        AppCompatTextView appCompatTextView3 = ((FormatProfileDialog) aLambdaS479S0200000_6.l1).tvButtonFollowText;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
            appCompatTextView3 = null;
        }
        Context context = ((FormatProfileDialog) aLambdaS479S0200000_6.l1).getContext();
        if (context == null || (string = context.getString(R.string.__res_0x7f11976c)) == null) {
            string = "";
        }
        appCompatTextView3.setText(string);
        AppCompatTextView appCompatTextView4 = ((FormatProfileDialog) aLambdaS479S0200000_6.l1).tvButtonFollowText;
        if (appCompatTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
            appCompatTextView4 = null;
        }
        ViewGroup.LayoutParams layoutParams = appCompatTextView4.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            FormatProfileDialog formatProfileDialog = (FormatProfileDialog) aLambdaS479S0200000_6.l1;
            marginLayoutParams.setMarginStart(DuxUnitExtensionKt.dp2px(0));
            AppCompatTextView appCompatTextView5 = formatProfileDialog.tvButtonFollowText;
            if (appCompatTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvButtonFollowText");
            } else {
                appCompatTextView = appCompatTextView5;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView, marginLayoutParams);
        }
        ((ObjectAnimator) aLambdaS479S0200000_6.l0).start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        View view;
        C0C3I audioTalkService;
        String idString;
        String str;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        RoomModeFragment.RoomModeItemViewHolder roomModeItemViewHolder = (RoomModeFragment.RoomModeItemViewHolder) aLambdaS479S0200000_6.l0;
        RoomModeFragment.RoomMode roomMode = roomModeItemViewHolder.a;
        if (roomMode != null) {
            RoomModeFragment roomModeFragment = (RoomModeFragment) aLambdaS479S0200000_6.l1;
            roomModeFragment.getClass();
            Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
            if (currentRoom != null) {
                HashMap map = new HashMap();
                map.put("request_page", "room_mode_panel");
                IBaseUser owner = currentRoom.getOwner();
                if (owner == null || (idString = owner.getIdString()) == null) {
                    idString = "";
                }
                map.put("anchor_id", idString);
                map.put("room_id", String.valueOf(currentRoom.getId()));
                if (currentRoom.isLiveTypeAudio()) {
                    str = "voice_live";
                } else {
                    str = "video_live";
                }
                map.put("live_type", str);
                map.put("play_mode", C295180Bar.LIZLLL());
                map.put("playmode_type", RoomModeFragment.uV(roomMode));
                map.put("room_mode", RoomModeFragment.vV(roomMode));
                MiddlewareLiveLogger.inst().sendLog("livesdk_live_function_interact_playmode_panel_item_click", map, new Object[0]);
            }
            if (roomModeFragment.d.getValue() != roomMode) {
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null && iInteractService.getTalkRoomLogUtils() != null) {
                    TalkRoomLogUtils.LJFF = "room_mode_panel";
                }
                IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService2 != null && iInteractService2.getTalkRoomLogUtils() != null) {
                    TalkRoomLogUtils.LLIILZL("room_mode_panel");
                }
                IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService3 != null && (audioTalkService = iInteractService3.getAudioTalkService()) != null) {
                    audioTalkService.switchVoiceSceneWithCheck(roomModeFragment.getContext(), roomMode.getValue());
                }
            }
            if (roomMode == roomModeFragment.d.getValue() && (view = roomModeItemViewHolder.b) != null) {
                view.setSelected(true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        String idString;
        Integer numValueOf;
        List<IPairUser> users;
        List<IPairUser> users2;
        C12M5 c12m5 = (C12M5) obj;
        IListPairUsersData iListPairUsersData = (IListPairUsersData) c12m5.LIZJ;
        if (iListPairUsersData != null && (users2 = iListPairUsersData.getUsers()) != null) {
            VideoFriendPairDialog videoFriendPairDialog = (VideoFriendPairDialog) aLambdaS479S0200000_6.l1;
            if (users2.size() > 0) {
                videoFriendPairDialog.findViewById(R.id.wo3).setVisibility(0);
                videoFriendPairDialog.findViewById(R.id.hsp).setVisibility(8);
                C2238908jA adapter = videoFriendPairDialog.getAdapter();
                adapter.getClass();
                adapter.c.clear();
                adapter.c.addAll(users2);
                videoFriendPairDialog.getAdapter().notifyDataSetChanged();
            }
        }
        HashMap map = new HashMap();
        IBaseUser owner = ((IRoom) aLambdaS479S0200000_6.l0).getOwner();
        if (owner == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        map.put("anchor_id", idString);
        map.put("room_id", String.valueOf(((IRoom) aLambdaS479S0200000_6.l0).getId()));
        map.put("live_type", "video_live");
        map.put("function_type", "party");
        IListPairUsersData iListPairUsersData2 = (IListPairUsersData) c12m5.LIZJ;
        if (iListPairUsersData2 != null && (users = iListPairUsersData2.getUsers()) != null) {
            numValueOf = Integer.valueOf(users.size());
        } else {
            numValueOf = null;
        }
        map.put("pair_cnt", String.valueOf(numValueOf));
        TalkRoomLogUtils.LJLZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_date_pairing_panel_show", map, new Object[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        C0B21 c0b21LIZ;
        C276950AmY c276950AmYLIZJ;
        List<FeedItem> listLIZ;
        long roomId;
        FeedItem feedItem;
        Room room;
        C0B22 c0b22 = (C0B22) obj;
        if (c0b22 != null && (c0b21LIZ = c0b22.LIZ()) != null && (c276950AmYLIZJ = c0b21LIZ.LIZJ()) != null && (listLIZ = c276950AmYLIZJ.LIZ()) != null && listLIZ.size() >= 2) {
            ((LiveInnerTabGuideManager) aLambdaS479S0200000_6.l1).p = c0b22;
            List<FeedItem> listLIZ2 = c0b22.LIZ().LIZJ().LIZ();
            if (listLIZ2 != null && (feedItem = listLIZ2.get(0)) != null && (room = feedItem.getRoom()) != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            Room room2 = new Room();
            room2.setId(roomId);
            ((LiveInnerTabGuideManager) aLambdaS479S0200000_6.l1).g = FeedItem.create(100001, room2);
            FeedItem feedItem2 = ((LiveInnerTabGuideManager) aLambdaS479S0200000_6.l1).g;
            if (feedItem2 != null) {
                feedItem2.setRoom(room2);
            }
            LiveInnerTabGuideManager liveInnerTabGuideManager = (LiveInnerTabGuideManager) aLambdaS479S0200000_6.l1;
            Context context = ((Fragment) aLambdaS479S0200000_6.l0).getContext();
            if (context != null) {
                IMessageManager iMessageManager = liveInnerTabGuideManager.n;
                if (iMessageManager != null) {
                    iMessageManager.removeMessageListener(liveInnerTabGuideManager.f6329m);
                }
                IMessageManager iMessageManager2 = liveInnerTabGuideManager.n;
                if (iMessageManager2 != null) {
                    iMessageManager2.stopMessage(false);
                }
                IMessageManager iMessageManager3 = liveInnerTabGuideManager.n;
                if (iMessageManager3 != null) {
                    iMessageManager3.release();
                }
                liveInnerTabGuideManager.n = null;
                IMessageManager iMessageManagerLIZIZ = C1407680mct.LIZIZ("inner_card", roomId, context, new LinkedHashMap());
                liveInnerTabGuideManager.n = iMessageManagerLIZIZ;
                iMessageManagerLIZIZ.addMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getWsMethod(), liveInnerTabGuideManager.f6329m);
                IMessageManager iMessageManager4 = liveInnerTabGuideManager.n;
                if (iMessageManager4 != null) {
                    iMessageManager4.addMessageListener(MessageType.CONTROL.getWsMethod(), liveInnerTabGuideManager.f6329m);
                }
                IMessageManager iMessageManager5 = liveInnerTabGuideManager.n;
                if (iMessageManager5 != null) {
                    iMessageManager5.addMessageListener(MessageType.PREVIEW_USER_BLOCK_MESSAGE.getWsMethod(), liveInnerTabGuideManager.f6329m);
                }
                IMessageManager iMessageManager6 = liveInnerTabGuideManager.n;
                if (iMessageManager6 != null) {
                    iMessageManager6.startMessage();
                }
            } else {
                liveInnerTabGuideManager.getClass();
            }
            ((LiveInnerTabGuideManager) aLambdaS479S0200000_6.l1).al1();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        RoomIntroLabel label;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RoomIntroDataSource roomIntroDataSource = ((RoomIntroLabelSelectDialog) aLambdaS479S0200000_6.l1).dataSource;
        if (roomIntroDataSource != null && (label = ((C1407905Wg) aLambdaS479S0200000_6.l0).getLabel()) != null) {
            boolean z = !label.selected;
            if (z) {
                if (((Number) roomIntroDataSource.LJIJI.c).intValue() >= 3) {
                    ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a487, 3));
                } else {
                    List<RoomIntroLabel> list = roomIntroDataSource.LJFF.c;
                    label.selected = z;
                    list.add(label);
                    if (list.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new AComparatorS59S0000000_5(15));
                    }
                    roomIntroDataSource.LJFF.LIZJ(list);
                    roomIntroDataSource.LJI.LIZJ(Integer.valueOf(list.size()));
                }
            } else {
                PropertyOwner<List<RoomIntroLabel>> propertyOwner = roomIntroDataSource.LJFF;
                List<RoomIntroLabel> list2 = propertyOwner.c;
                label.selected = z;
                list2.remove(label);
                propertyOwner.LIZJ(list2);
                roomIntroDataSource.LJI.LIZJ(Integer.valueOf(roomIntroDataSource.LJFF.c.size()));
            }
            C1407905Wg c1407905Wg = (C1407905Wg) aLambdaS479S0200000_6.l0;
            RoomIntroLabel roomIntroLabel = c1407905Wg.d;
            if (roomIntroLabel != null) {
                boolean z2 = c1407905Wg.e;
                boolean z3 = roomIntroLabel.selected;
                if (z2 != z3) {
                    c1407905Wg.LIZ(z3);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        GroupInfo groupInfo = (GroupInfo) obj;
        if (groupInfo != null) {
            ((KtvGroupJoinDialogFragment) aLambdaS479S0200000_6.l1).groupInfo = groupInfo;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("in group status:");
            sb.append(groupInfo.getUser_in_group_status());
            String strRelease = StringBuilderCache.release(sb);
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", invoke class :");
            sb2.append("KtvGroupJoinDialogFragment");
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
            KtvGroupJoinDialogFragment ktvGroupJoinDialogFragment = (KtvGroupJoinDialogFragment) aLambdaS479S0200000_6.l1;
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS479S0200000_6.l0, R.id.nz__res_0x7f0a5d97);
            if (textView != null) {
                textView.setVisibility(0);
            } else {
                textView = null;
            }
            ktvGroupJoinDialogFragment.mAccessBtn = textView;
            if ((KtvGroupJoinDialogFragment.source_type == 24 && groupInfo.getUser_in_group_status() == GroupInfo.UserInGroupStatus.Clear.getValue()) || (KtvGroupJoinDialogFragment.source_type == 23 && KtvGroupJoinDialogFragment.enter_type == 0)) {
                KtvGroupJoinDialogFragment ktvGroupJoinDialogFragment2 = (KtvGroupJoinDialogFragment) aLambdaS479S0200000_6.l1;
                ktvGroupJoinDialogFragment2.accessOnClicklistener.onClick(ktvGroupJoinDialogFragment2.mAccessBtn);
                KtvGroupJoinDialogFragment ktvGroupJoinDialogFragment3 = (KtvGroupJoinDialogFragment) aLambdaS479S0200000_6.l1;
                TextView textView2 = ktvGroupJoinDialogFragment3.mAccessBtn;
                if (textView2 != null) {
                    ktvGroupJoinDialogFragment3.checkBtnState(textView2, GroupInfo.UserInGroupStatus.Engaged.getValue());
                }
            } else {
                KtvGroupJoinDialogFragment ktvGroupJoinDialogFragment4 = (KtvGroupJoinDialogFragment) aLambdaS479S0200000_6.l1;
                TextView textView3 = ktvGroupJoinDialogFragment4.mAccessBtn;
                if (textView3 != null) {
                    ktvGroupJoinDialogFragment4.checkBtnState(textView3, groupInfo.getUser_in_group_status());
                }
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS479S0200000_6.l0, R.id.nz8);
            if (imageView != null) {
                C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView.getContext());
                c1615680s2NLJIIJJI.LJI = groupInfo.getAvatar();
                c1615680s2NLJIIJJI.LJIIJ();
                c1615680s2NLJIIJJI.LJFF(imageView);
            }
            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS479S0200000_6.l0, R.id.n0d);
            if (textView4 != null) {
                textView4.setText(groupInfo.getName());
            }
            TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS479S0200000_6.l0, R.id.nz_);
            if (textView5 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(groupInfo.getPopulation());
                sb3.append("位歌友");
                textView5.setText(StringBuilderCache.release(sb3));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        long j;
        Long lValueOf;
        OfficialChannelInfo officialChannelInfo;
        String str = MicRoomAudienceTimeControlWidget.f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mic room: request next room failed. use backup id. msg = ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.e(str, StringBuilderCache.release(sb));
        MicRoomAudienceTimeControlWidget micRoomAudienceTimeControlWidget = (MicRoomAudienceTimeControlWidget) aLambdaS479S0200000_6.l1;
        Room room = micRoomAudienceTimeControlWidget.a;
        if (room != null && (officialChannelInfo = room.officialChannelInfo) != null) {
            j = officialChannelInfo.backupRoomId;
        } else {
            j = 0;
        }
        micRoomAudienceTimeControlWidget.b = j;
        long j2 = ((OfficialChannelInfo) aLambdaS479S0200000_6.l0).endTimeStamp;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mic room: requestNextRoom: next room: ");
        sb2.append(((MicRoomAudienceTimeControlWidget) aLambdaS479S0200000_6.l1).b);
        sb2.append(", current room: ");
        Room room2 = ((MicRoomAudienceTimeControlWidget) aLambdaS479S0200000_6.l1).a;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        sb2.append(lValueOf);
        sb2.append('}');
        ALogger.d(str, StringBuilderCache.release(sb2));
        ((MicRoomAudienceTimeControlWidget) aLambdaS479S0200000_6.l1).vh(j2 - (LiveNtpUtil.currentTimeMillis() / 1000), (OfficialChannelInfo) aLambdaS479S0200000_6.l0, false, 0L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) throws Throwable {
        List list = (List) ((RoomIntroLabelAdapter) aLambdaS479S0200000_6.l1).LIZ.LJIILLIIL.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectedLabels change, new labels: ");
        sb.append(list);
        ALogger.i("RoomIntroDialogV2", StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(((RoomIntroLabelAdapter) aLambdaS479S0200000_6.l1).LIZIZ);
        RoomIntroLabelAdapter roomIntroLabelAdapter = (RoomIntroLabelAdapter) aLambdaS479S0200000_6.l1;
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            RoomIntroLabel label = (RoomIntroLabel) obj2;
            C291370BNk c291370BNk = (C291370BNk) CollectionsKt___CollectionsKt.getOrNull(roomIntroLabelAdapter.LJII, i);
            if (c291370BNk == null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(roomIntroLabelAdapter.LIZIZ.getContext()), R.layout.__res_0x7f0d4190, roomIntroLabelAdapter.LIZIZ, false);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.text);
                HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNull(textView);
                Intrinsics.checkNotNull(hSImageView);
                c291370BNk = new C291370BNk(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, textView, hSImageView);
                ((ArrayList) roomIntroLabelAdapter.LJII).add(c291370BNk);
            }
            ViewGroup container = roomIntroLabelAdapter.LIZIZ;
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(container, "container");
            if (c291370BNk.LIZ.getParent() == null) {
                container.addView(c291370BNk.LIZ);
            }
            c291370BNk.LIZIZ.setText(label.showText);
            String labelIconForAnchorSettingDialog = label.getLabelIconForAnchorSettingDialog();
            if (labelIconForAnchorSettingDialog != null && labelIconForAnchorSettingDialog.length() != 0) {
                UtilityKotlinExtentionsKt.LJIL(c291370BNk.LIZJ);
                ImageLoader.LJIIJ(c291370BNk.LIZJ, labelIconForAnchorSettingDialog);
            } else {
                UtilityKotlinExtentionsKt.LJIJI(c291370BNk.LIZJ);
            }
            i = i2;
        }
        RoomIntroLabelAdapter roomIntroLabelAdapter2 = (RoomIntroLabelAdapter) aLambdaS479S0200000_6.l1;
        Function0 function0 = (Function0) aLambdaS479S0200000_6.l0;
        if (!roomIntroLabelAdapter2.LIZ.LIZLLL.isEmpty()) {
            View view = roomIntroLabelAdapter2.LIZLLL;
            if (view != null) {
                if (view.getParent() == null) {
                    roomIntroLabelAdapter2.LIZIZ.addView(roomIntroLabelAdapter2.LIZLLL);
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(roomIntroLabelAdapter2.LIZIZ.getContext()), R.layout.__res_0x7f0d418f, roomIntroLabelAdapter2.LIZIZ, false);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 != null) {
                    roomIntroLabelAdapter2.LIZIZ.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    roomIntroLabelAdapter2.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
                    roomIntroLabelAdapter2.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id._4n_res_0x7f0a051e);
                    roomIntroLabelAdapter2.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id._4k_res_0x7f0a051b);
                    roomIntroLabelAdapter2.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id._4l_res_0x7f0a051c);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new ACListenerS19S0200000_6(roomIntroLabelAdapter2, function0, 43));
                }
            }
        }
        RoomIntroLabelAdapter roomIntroLabelAdapter3 = (RoomIntroLabelAdapter) aLambdaS479S0200000_6.l1;
        if (roomIntroLabelAdapter3.LIZLLL != null) {
            if (list.isEmpty()) {
                View view2 = roomIntroLabelAdapter3.LJ;
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view2);
                }
                View view3 = roomIntroLabelAdapter3.LJFF;
                if (view3 != null) {
                    UtilityKotlinExtentionsKt.LJIL(view3);
                }
                View view4 = roomIntroLabelAdapter3.LJI;
                if (view4 != null) {
                    UtilityKotlinExtentionsKt.LJIL(view4);
                }
            } else {
                View view5 = roomIntroLabelAdapter3.LJ;
                if (view5 != null) {
                    UtilityKotlinExtentionsKt.LJIL(view5);
                }
                View view6 = roomIntroLabelAdapter3.LJFF;
                if (view6 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view6);
                }
                View view7 = roomIntroLabelAdapter3.LJI;
                if (view7 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view7);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS479S0200000_6 aLambdaS479S0200000_6, Object obj) {
        long j;
        OfficialChannelInfo officialChannelInfo;
        long j2;
        Long lValueOf;
        String idStr;
        Long lValueOf2;
        long jNextLong;
        IUser currentUser;
        StreamUrl streamUrl;
        C0B5R c0b5r;
        C0B5R c0b5r2;
        C941030aUE c941030aUE = (C941030aUE) obj;
        MicRoomAudienceTimeControlWidget micRoomAudienceTimeControlWidget = (MicRoomAudienceTimeControlWidget) aLambdaS479S0200000_6.l1;
        if (c941030aUE != null && (c0b5r2 = (C0B5R) c941030aUE.data) != null) {
            j = c0b5r2.LIZ;
        } else {
            Room room = micRoomAudienceTimeControlWidget.a;
            if (room != null && (officialChannelInfo = room.officialChannelInfo) != null) {
                j = officialChannelInfo.backupRoomId;
            } else {
                j = 0;
            }
        }
        micRoomAudienceTimeControlWidget.b = j;
        C0B5R c0b5r3 = (C0B5R) c941030aUE.data;
        micRoomAudienceTimeControlWidget.c = c0b5r3.LIZIZ;
        Boolean boolValueOf = null;
        String idString = null;
        if (Long.valueOf(c0b5r3.LIZJ) == null || ((c0b5r = (C0B5R) c941030aUE.data) != null && c0b5r.LIZJ == 0)) {
            j2 = ((OfficialChannelInfo) aLambdaS479S0200000_6.l0).endTimeStamp;
        } else {
            j2 = c0b5r.LIZJ;
        }
        String str = MicRoomAudienceTimeControlWidget.f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mic room: requestNextRoom: data start: ");
        sb.append(((C0B5R) c941030aUE.data).LIZJ);
        sb.append(", info end: ");
        sb.append(((OfficialChannelInfo) aLambdaS479S0200000_6.l0).endTimeStamp);
        ALogger.d(str, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mic room: requestNextRoom: next room: ");
        sb2.append(((C0B5R) c941030aUE.data).LIZ);
        sb2.append(", current room: ");
        Room room2 = ((MicRoomAudienceTimeControlWidget) aLambdaS479S0200000_6.l1).a;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        sb2.append(lValueOf);
        sb2.append('}');
        ALogger.d(str, StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("mic room: requestNextRoom: pull stream optimize: ");
        sb3.append(C1124304Le.LIZ.getValue());
        sb3.append(", real room id: ");
        Room room3 = ((C0B5R) c941030aUE.data).LIZIZ;
        if (room3 != null) {
            idStr = room3.getIdStr();
        } else {
            idStr = null;
        }
        sb3.append(idStr);
        ALogger.d(str, StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("mic room: requestNextRoom: real room stream url id: ");
        Room room4 = ((C0B5R) c941030aUE.data).LIZIZ;
        if (room4 != null && (streamUrl = room4.getStreamUrl()) != null) {
            lValueOf2 = Long.valueOf(streamUrl.getId());
        } else {
            lValueOf2 = null;
        }
        sb4.append(lValueOf2);
        ALogger.d(str, StringBuilderCache.release(sb4));
        long jCurrentTimeMillis = j2 - (LiveNtpUtil.currentTimeMillis() / 1000);
        ((MicRoomAudienceTimeControlWidget) aLambdaS479S0200000_6.l1).getClass();
        if (MicRoomAudienceTimeControlWidget.Lg()) {
            InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            if (interfaceC1485280oe3User != null) {
                currentUser = interfaceC1485280oe3User.getCurrentUser();
            } else {
                currentUser = null;
            }
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null) {
                if (currentUser != null) {
                    idString = currentUser.getIdString();
                }
                boolValueOf = Boolean.valueOf(iInteractService.isMicRoomHost(idString));
            }
            jNextLong = 1;
            if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                jNextLong = Random.Default.nextLong(1L, Math.max(2L, ((MicRoomAudienceTimeControlWidget) aLambdaS479S0200000_6.l1).Ig((OfficialChannelInfo) aLambdaS479S0200000_6.l0)));
            }
            long jMax = Math.max(jCurrentTimeMillis, 0L) + jNextLong;
            MicRoomAudienceTimeControlWidget micRoomAudienceTimeControlWidget2 = (MicRoomAudienceTimeControlWidget) aLambdaS479S0200000_6.l1;
            micRoomAudienceTimeControlWidget2.Kg(jMax, micRoomAudienceTimeControlWidget2.c);
            Room room5 = ((MicRoomAudienceTimeControlWidget) aLambdaS479S0200000_6.l1).c;
            if (room5 != null && room5.getOwner() != null) {
                MicRoomAudienceTimeControlWidget micRoomAudienceTimeControlWidget3 = (MicRoomAudienceTimeControlWidget) aLambdaS479S0200000_6.l1;
                long j3 = micRoomAudienceTimeControlWidget3.e;
                if (jMax > j3) {
                    long j4 = jMax - j3;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("mic room: center count down after ");
                    sb5.append(j4);
                    ALogger.d(str, StringBuilderCache.release(sb5));
                    micRoomAudienceTimeControlWidget3.d.add(Observable.timer(j4, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS887S0100000_3(micRoomAudienceTimeControlWidget3, 814), 401), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(249), 401)));
                }
            }
        } else {
            jNextLong = 0;
        }
        ((MicRoomAudienceTimeControlWidget) aLambdaS479S0200000_6.l1).vh(jCurrentTimeMillis, (OfficialChannelInfo) aLambdaS479S0200000_6.l0, false, jNextLong);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS479S0200000_6(Function1 function1, Function1<Object, Boolean> function12, MediatorLiveData<Object> mediatorLiveData) {
        super(1);
        this.$t = mediatorLiveData;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(Activity activity, C1417120ms7 c1417120ms7, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = c1417120ms7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(ILinkPlayerInfoBridge iLinkPlayerInfoBridge, C295730Bbk c295730Bbk, int i) {
        super(1);
        this.$t = i;
        this.l0 = iLinkPlayerInfoBridge;
        this.l1 = c295730Bbk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS479S0200000_6(Function0 function0, Function0<Unit> function02, C308920Bx1 c308920Bx1) {
        super(1);
        this.$t = c308920Bx1;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS479S0200000_6(Function1 function1, Function1<? super String, Unit> function12, IRoom iRoom) {
        super(1);
        this.$t = iRoom;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(C0BL8 c0bl8, CertificateGuideDialog certificateGuideDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0bl8;
        this.l1 = certificateGuideDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS479S0200000_6(JSONObject jSONObject, KtvVideoManager ktvVideoManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = ktvVideoManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS479S0200000_6(Map map, Map<String, ? extends C276210AlM> map2, C272650Afc c272650Afc) {
        super(1);
        this.$t = c272650Afc;
        this.l0 = map;
        this.l1 = map2;
    }
}
