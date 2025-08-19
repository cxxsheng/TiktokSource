package kotlin.jvm.internal;

import X.AbstractC19783912Ly;
import X.AbstractC293770BWq;
import X.AbstractC293880BXb;
import X.C05H2;
import X.C0AQ0;
import X.C0BV3;
import X.C0BXO;
import X.C0BXV;
import X.C0BY4;
import X.C0BZ6;
import X.C0BZC;
import X.C0C58;
import X.C0C62;
import X.C0C7H;
import X.C0C9D;
import X.C0C9I;
import X.C0CAH;
import X.C0CB7;
import X.C0CF5;
import X.C0CF9;
import X.C0CIQ;
import X.C0CJV;
import X.C0CJX;
import X.C0CJZ;
import X.C0CKR;
import X.C0CKT;
import X.C0CMN;
import X.C0COH;
import X.C0PRG;
import X.C0Q6W;
import X.C12M1;
import X.C12M5;
import X.C1417120ms7;
import X.C1428350nAE;
import X.C1484260ocP;
import X.C1485580oeX;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C2521009nZ;
import X.C261320A5v;
import X.C267220ASn;
import X.C269880Ab9;
import X.C294730Ba8;
import X.C294740Ba9;
import X.C297730Bey;
import X.C308930Bx2;
import X.C309140BxN;
import X.C309200BxT;
import X.C309360Bxj;
import X.C309420Bxp;
import X.C309430Bxq;
import X.C310650Bzo;
import X.C311320C2d;
import X.C313670CBe;
import X.C315150CGw;
import X.C316620CMn;
import X.C316640CMp;
import X.C316850CNk;
import X.C442650HHg;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC299550Bhu;
import X.InterfaceC299570Bhw;
import X.InterfaceC299660Bi5;
import X.InterfaceC299670Bi6;
import X.InterfaceC308310Bw2;
import X.InterfaceC315710CJa;
import X.InterfaceC316040CKh;
import X.InterfaceC316050CKi;
import X.InterfaceC316070CKk;
import X.InterfaceC316080CKl;
import X.InterfaceC316100CKn;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.EditLinkmicPositionDialog;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.interact.audience.presenter.InteractAudienceApplyPresenter;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.AudioTalkSettingFragment;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.SettingLynxContainerFragment;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.VideoTalkSettingFragment;
import com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter;
import com.bytedance.android.live.liveinteract.linkpanel.presenter.BaseTalkInviteListPresenter;
import com.bytedance.android.live.liveinteract.linkpanel.presenter.BaseTalkInviteListWidgetPresenter;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.linkpanel.vm.AdminInviteAndApplyViewModel;
import com.bytedance.android.live.liveinteract.linkpanel.vm.VideoRoomAudiencePreApplyViewModel;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData;
import com.bytedance.android.live.liveinteract.plantform.permission.checker.KtvCameraServerChecker;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.revenue.battle.GuestBattleWidget;
import com.bytedance.android.live.liveinteract.revenue.fight.dynamic.DynamicTeamFightWidget;
import com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkCGuest2AnchorManageDialog;
import com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkRoomManageDialog;
import com.bytedance.android.live.livelink.api.multilink.monitor.LinkMonitor;
import com.bytedance.android.live.livelink.guestlink.timer.GuestLinkCountDownManager;
import com.bytedance.android.live.livepkaudience.base.PkGuestLinkManager;
import com.bytedance.android.live.livepkaudience.presenter.PkAudienceApplyListPresenter;
import com.bytedance.android.live.livepkaudience.presenter.PkAudienceInviteListPresenter;
import com.bytedance.android.live.livepkaudience.vm.PkAudiencePreApplyViewModel;
import com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomAnchorWidget;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.IApplyResult;
import com.bytedance.android.livesdk.chatroom.model.IInteractListResponse;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingValue;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem;
import com.bytedance.android.livesdk.chatroom.model.IPrepareApplyResult;
import com.bytedance.android.livesdk.chatroom.model.LinkFinishResult;
import com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.ITeamFightInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IUpdateLinkTypeResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeApplyResponse;
import com.bytedance.android.livesdk.config.LIVE_MULTI_ORDER_SING_AUDIO;
import com.bytedance.android.livesdk.feed.drawerfeed.singledraw.SingleListDrawFragment;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvGroupViewModel;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge;
import com.bytedance.android.livesdk.live.listprovider.DouyinXTabListProvider;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkJoinLinkedChannelResponse;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.NetworkHelperKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS35S0100100_6 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, C0CIQ c0ciq, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = c0ciq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, AudioTalkSettingFragment audioTalkSettingFragment, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = audioTalkSettingFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, SettingLynxContainerFragment settingLynxContainerFragment, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = settingLynxContainerFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, VideoTalkSettingFragment videoTalkSettingFragment, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = videoTalkSettingFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, BaseTalkApplyListPresenter baseTalkApplyListPresenter, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = baseTalkApplyListPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, AdminInviteAndApplyViewModel adminInviteAndApplyViewModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = adminInviteAndApplyViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, LinkUserInfoCenterV2 linkUserInfoCenterV2, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = linkUserInfoCenterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, GuestLinkCountDownManager guestLinkCountDownManager, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = guestLinkCountDownManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, PkAudienceInviteListPresenter pkAudienceInviteListPresenter, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = pkAudienceInviteListPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, PkAudiencePreApplyViewModel pkAudiencePreApplyViewModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = pkAudiencePreApplyViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, KtvGroupViewModel ktvGroupViewModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = ktvGroupViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, IVoiceLiveTheme iVoiceLiveTheme, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = iVoiceLiveTheme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(C294730Ba8 c294730Ba8, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c294730Ba8;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(InterfaceC299570Bhw interfaceC299570Bhw, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC299570Bhw;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(InterfaceC299660Bi5 interfaceC299660Bi5, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC299660Bi5;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(InterfaceC299670Bi6 interfaceC299670Bi6, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC299670Bi6;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(C0CAH c0cah, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0cah;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(C0CF5 c0cf5, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0cf5;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(C0CJV c0cjv, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0cjv;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(InterfaceC316040CKh interfaceC316040CKh, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC316040CKh;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(InterfaceC316050CKi interfaceC316050CKi, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC316050CKi;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(InterfaceC316070CKk interfaceC316070CKk, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC316070CKk;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(InterfaceC316080CKl interfaceC316080CKl, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC316080CKl;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(InterfaceC316100CKn interfaceC316100CKn, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC316100CKn;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(EditLinkmicPositionDialog editLinkmicPositionDialog, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = editLinkmicPositionDialog;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(VideoRoomAudiencePreApplyViewModel videoRoomAudiencePreApplyViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoRoomAudiencePreApplyViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(AdminLinkManager adminLinkManager, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = adminLinkManager;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(GuestLinkManager guestLinkManager, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = guestLinkManager;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(KtvCameraServerChecker ktvCameraServerChecker, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvCameraServerChecker;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(GuestBattleWidget guestBattleWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = guestBattleWidget;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(DynamicTeamFightWidget dynamicTeamFightWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = dynamicTeamFightWidget;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(VideoTalkCGuest2AnchorManageDialog videoTalkCGuest2AnchorManageDialog, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoTalkCGuest2AnchorManageDialog;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(VideoTalkRoomManageDialog videoTalkRoomManageDialog, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoTalkRoomManageDialog;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(PkGuestLinkManager pkGuestLinkManager, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = pkGuestLinkManager;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(PkAudienceApplyListPresenter pkAudienceApplyListPresenter, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = pkAudienceApplyListPresenter;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(MultiLinkVoiceChatRoomAnchorWidget multiLinkVoiceChatRoomAnchorWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = multiLinkVoiceChatRoomAnchorWidget;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(SingleListDrawFragment singleListDrawFragment, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = singleListDrawFragment;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(DouyinXTabListProvider douyinXTabListProvider, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = douyinXTabListProvider;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS35S0100100_6) kotlin.jvm.internal.ALambdaS35S0100100_6.$t int, block:B:2:0x0000 */
    public ALambdaS35S0100100_6(Map map, Map<String, String> map2, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = map;
        this.j1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS35S0100100_6) kotlin.jvm.internal.ALambdaS35S0100100_6.$t int, block:B:2:0x0000 */
    public ALambdaS35S0100100_6(Function0 function0, Function0<Unit> function02, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function0;
        this.j1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS35S0100100_6) kotlin.jvm.internal.ALambdaS35S0100100_6.$t int, block:B:2:0x0000 */
    public ALambdaS35S0100100_6(Function1 function1, Function1<? super Throwable, Unit> function12, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function1;
        this.j1 = function12;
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
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        AbstractC19783912Ly abstractC19783912Ly = (AbstractC19783912Ly) obj;
        ((Function0) aLambdaS35S0100100_6.l0).invoke();
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        Intrinsics.checkNotNull(abstractC19783912Ly);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LIZJ(0, j, abstractC19783912Ly);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJIIJI(j, th);
        C0BY4 c0by4 = (C0BY4) ((BaseTalkApplyListPresenter) aLambdaS35S0100100_6.l0).LIZIZ;
        Intrinsics.checkNotNull(th);
        c0by4.onFailed(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJIIJI(j, th);
        C0BV3 c0bv3 = (C0BV3) ((BaseTalkInviteListPresenter) aLambdaS35S0100100_6.l0).LIZIZ;
        if (c0bv3 != null) {
            Intrinsics.checkNotNull(th);
            c0bv3.onFailed(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJIIJI(j, th);
        AbstractC293770BWq abstractC293770BWq = (AbstractC293770BWq) ((BaseTalkInviteListWidgetPresenter) aLambdaS35S0100100_6.l0).LIZIZ;
        if (abstractC293770BWq != null) {
            Intrinsics.checkNotNull(th);
            abstractC293770BWq.onFailed(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJIIJI(j, th);
        AbstractC293770BWq abstractC293770BWq = (AbstractC293770BWq) ((BaseTalkInviteListWidgetPresenter) aLambdaS35S0100100_6.l0).LIZIZ;
        Intrinsics.checkNotNull(th);
        abstractC293770BWq.onFailed(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJIIJI(j, th);
        ((AdminInviteAndApplyViewModel) aLambdaS35S0100100_6.l0).g.setValue(new Pair<>(null, th));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJIIJIL(j, str);
        ((AdminInviteAndApplyViewModel) aLambdaS35S0100100_6.l0).g.setValue(new Pair<>(c12m5, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJIIJI(j, th);
        ((AdminInviteAndApplyViewModel) aLambdaS35S0100100_6.l0).g.setValue(new Pair<>(null, th));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        if (th != null) {
            ((LinkUserInfoCenterV2) aLambdaS35S0100100_6.l0).LJIILL(th);
        }
        InteractLinkFullLinkMonitor.LJIJJLI(System.currentTimeMillis() - aLambdaS35S0100100_6.j1, "optimize_first_enter_in_list", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        AbstractC19783912Ly abstractC19783912Ly = (AbstractC19783912Ly) obj;
        ((Function0) aLambdaS35S0100100_6.l0).invoke();
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        Intrinsics.checkNotNull(abstractC19783912Ly);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LIZJ(0, j, abstractC19783912Ly);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        C316620CMn.LJIL(aLambdaS35S0100100_6.j1, th);
        AbstractC293880BXb abstractC293880BXb = (AbstractC293880BXb) ((PkAudienceApplyListPresenter) aLambdaS35S0100100_6.l0).LIZIZ;
        Intrinsics.checkNotNull(th);
        abstractC293880BXb.onFailed(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        C316620CMn.LJIJI(aLambdaS35S0100100_6.j1, th);
        AbstractC293880BXb abstractC293880BXb = (AbstractC293880BXb) ((PkAudienceApplyListPresenter) aLambdaS35S0100100_6.l0).LIZIZ;
        Intrinsics.checkNotNull(th);
        abstractC293880BXb.onFailed(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        C316620CMn.LJIJI(aLambdaS35S0100100_6.j1, th);
        C0BXO c0bxo = (C0BXO) ((PkAudienceInviteListPresenter) aLambdaS35S0100100_6.l0).LIZIZ;
        if (c0bxo != null) {
            Intrinsics.checkNotNull(th);
            c0bxo.onFailed(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        C316620CMn.LJIJI(aLambdaS35S0100100_6.j1, th);
        C0BXO c0bxo = (C0BXO) ((PkAudienceInviteListPresenter) aLambdaS35S0100100_6.l0).LIZIZ;
        Intrinsics.checkNotNull(th);
        c0bxo.onFailed(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        ((C294730Ba8) aLambdaS35S0100100_6.l0).o = false;
        C316620CMn.LJIL(aLambdaS35S0100100_6.j1, (Throwable) obj);
        C1484260ocP.LIZIZ("PkGuestApplyViewModel", "getWaitingList fail!", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectTheme.success ");
        sb.append(aLambdaS35S0100100_6.j1);
        sb.append(' ');
        sb.append(((IVoiceLiveTheme) aLambdaS35S0100100_6.l0).getImageUri());
        ALogger.i("[VideoTalk]VoiceLiveThemeManager", StringBuilderCache.release(sb));
        C0CF9.LIZIZ(null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        Function1 function1 = (Function1) aLambdaS35S0100100_6.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LIZIZ(0, j, th);
        if (th instanceof ApiServerException) {
            String strLIZIZ = C1428350nAE.LIZIZ(th);
            if (strLIZIZ != null && strLIZIZ.length() > 0) {
                ToastUtil.centerToast(strLIZIZ);
            }
        } else {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119bb1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        AbstractC19783912Ly response = (AbstractC19783912Ly) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS35S0100100_6.j1;
        String str = response.logId;
        if (str == null) {
            str = "";
        }
        InteractLinkFullLinkMonitor.LJJJJI(100101, jCurrentTimeMillis, str);
        C0CIQ c0ciq = (C0CIQ) aLambdaS35S0100100_6.l0;
        long j = aLambdaS35S0100100_6.j1;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str2 = response.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJLLL(c0ciq, j, str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        InteractLinkFullLinkMonitor.LJJJJ(100101, System.currentTimeMillis() - aLambdaS35S0100100_6.j1, throwable);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        C0CIQ c0ciq = (C0CIQ) aLambdaS35S0100100_6.l0;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJLJ(c0ciq, j, throwable);
        ALogger.stacktrace(6, "LinkmicOnlineFloatWindowManager", throwable.getStackTrace());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        AbstractC19783912Ly response = (AbstractC19783912Ly) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS35S0100100_6.j1;
        String str = response.logId;
        if (str == null) {
            str = "";
        }
        InteractLinkFullLinkMonitor.LJJJJI(100102, jCurrentTimeMillis, str);
        C0CIQ c0ciq = (C0CIQ) aLambdaS35S0100100_6.l0;
        long j = aLambdaS35S0100100_6.j1;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str2 = response.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJLLL(c0ciq, j, str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        InteractLinkFullLinkMonitor.LJJJJ(100102, System.currentTimeMillis() - aLambdaS35S0100100_6.j1, throwable);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        C0CIQ c0ciq = (C0CIQ) aLambdaS35S0100100_6.l0;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJLJ(c0ciq, j, throwable);
        ALogger.stacktrace(6, "LinkmicOnlineFloatWindowManager", throwable.getStackTrace());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIL(j, (Throwable) obj);
        ToastUtil.centerToast(R.string.__res_0x7f11a788);
        C0BZC c0bzc = (C0BZC) ((InteractAudienceApplyPresenter) aLambdaS35S0100100_6.l0).LIZIZ;
        if (c0bzc != null) {
            c0bzc.CV();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        ALogger.e("RoomEventReportHelper", "onError", (Throwable) obj);
        ((Map) aLambdaS35S0100100_6.l0).put("api_status", ProfileManager.VERSION);
        ((Map) aLambdaS35S0100100_6.l0).put("duration", String.valueOf(System.currentTimeMillis() - aLambdaS35S0100100_6.j1));
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_room_event_report", (Map) aLambdaS35S0100100_6.l0, new Object[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C315150CGw.LIZLLL(aLambdaS35S0100100_6.j1, "apply_panel");
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIZ(j, str);
        IWaitingListResponse iWaitingListResponse = (IWaitingListResponse) c12m5.LIZJ;
        if (iWaitingListResponse != null) {
            BaseTalkApplyListPresenter baseTalkApplyListPresenter = (BaseTalkApplyListPresenter) aLambdaS35S0100100_6.l0;
            List<IWaitingListUser> mWaitingUserInfo = iWaitingListResponse.getMWaitingUserInfo();
            if (mWaitingUserInfo != null) {
                ArrayList<ILinkPlayerInfoBridge> arrayListLJJJ = LinkPanelUtilKt.LJJJ(mWaitingUserInfo);
                C0BY4 c0by4 = (C0BY4) baseTalkApplyListPresenter.LIZIZ;
                if (c0by4 != null) {
                    c0by4.Kg(KotlinTypeUtilsKt.LIZ(arrayListLJJJ));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIL(j, th);
        long id = ((BaseTalkApplyListPresenter) aLambdaS35S0100100_6.l0).LIZJ.getId();
        String ownerUserIdString = ((BaseTalkApplyListPresenter) aLambdaS35S0100100_6.l0).LIZJ.getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        C0CB7.LJJIZ(id, ownerUserIdString, th);
        C0BY4 c0by4 = (C0BY4) ((BaseTalkApplyListPresenter) aLambdaS35S0100100_6.l0).LIZIZ;
        Intrinsics.checkNotNull(th);
        c0by4.onFailed(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        C0BY4 c0by4;
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJIIJIL(j, str);
        PlayerInfoListData playerInfoListData = (PlayerInfoListData) c12m5.LIZJ;
        if (playerInfoListData != null && (c0by4 = (C0BY4) ((BaseTalkApplyListPresenter) aLambdaS35S0100100_6.l0).LIZIZ) != null) {
            List<ILinkPlayerInfoBridge> playerInfo = playerInfoListData.getPlayerInfo();
            if (playerInfo == null) {
                playerInfo = CollectionsKt__CollectionsKt.emptyList();
            }
            c0by4.Lg(playerInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        C0BV3 c0bv3;
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJIIJIL(j, str);
        PlayerInfoListData playerInfoListData = (PlayerInfoListData) c12m5.LIZJ;
        if (playerInfoListData != null && (c0bv3 = (C0BV3) ((BaseTalkInviteListPresenter) aLambdaS35S0100100_6.l0).LIZIZ) != null) {
            c0bv3.EV(playerInfoListData);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        AbstractC293770BWq abstractC293770BWq;
        C12M5 c12m5 = (C12M5) obj;
        C315150CGw.LIZLLL(aLambdaS35S0100100_6.j1, "invite_panel");
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJIIJIL(j, str);
        PlayerInfoListData playerInfoListData = (PlayerInfoListData) c12m5.LIZJ;
        if (playerInfoListData != null && (abstractC293770BWq = (AbstractC293770BWq) ((BaseTalkInviteListWidgetPresenter) aLambdaS35S0100100_6.l0).LIZIZ) != null) {
            abstractC293770BWq.Lg(playerInfoListData);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        AbstractC293770BWq abstractC293770BWq;
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJIIJIL(j, str);
        PlayerInfoListData playerInfoListData = (PlayerInfoListData) c12m5.LIZJ;
        if (playerInfoListData != null && (abstractC293770BWq = (AbstractC293770BWq) ((BaseTalkInviteListWidgetPresenter) aLambdaS35S0100100_6.l0).LIZIZ) != null) {
            List<ILinkPlayerInfoBridge> playerInfo = playerInfoListData.getPlayerInfo();
            if (playerInfo == null) {
                playerInfo = CollectionsKt__CollectionsKt.emptyList();
            }
            abstractC293770BWq.Ig(playerInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = ((EditLinkmicPositionDialog) aLambdaS35S0100100_6.l0).mTargetPosition;
        long j2 = aLambdaS35S0100100_6.j1;
        String str = ((AbstractC19783912Ly) obj).logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLLI(j, j2, "", str);
        ToastUtil.centerToast(R.string.__res_0x7f11a0da);
        ((EditLinkmicPositionDialog) aLambdaS35S0100100_6.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        C315150CGw.LJFF("apply_panel", th, null, null, 12);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIL(j, th);
        ((C294740Ba9) aLambdaS35S0100100_6.l0).f1415t = false;
        ALogger.e("GuestApplyViewModel", "getWaitingList fail!");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = ((EditLinkmicPositionDialog) aLambdaS35S0100100_6.l0).mTargetPosition;
        long j2 = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLL(j, j2, "", th);
        ExceptionUtils.handleException(((EditLinkmicPositionDialog) aLambdaS35S0100100_6.l0).getContext(), th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        AbstractC19783912Ly response = (AbstractC19783912Ly) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS35S0100100_6.j1;
        String str = response.logId;
        if (str == null) {
            str = "";
        }
        InteractLinkFullLinkMonitor.LJJJJI(100101, jCurrentTimeMillis, str);
        C0CIQ c0ciq = (C0CIQ) aLambdaS35S0100100_6.l0;
        long j = aLambdaS35S0100100_6.j1;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str2 = response.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJLLL(c0ciq, j, str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        AbstractC19783912Ly response = (AbstractC19783912Ly) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS35S0100100_6.j1;
        String str = response.logId;
        if (str == null) {
            str = "";
        }
        InteractLinkFullLinkMonitor.LJJJJI(100102, jCurrentTimeMillis, str);
        C0CIQ c0ciq = (C0CIQ) aLambdaS35S0100100_6.l0;
        long j = aLambdaS35S0100100_6.j1;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str2 = response.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJLLL(c0ciq, j, str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIL(j, throwable);
        ((LinkUserInfoCenterV2) aLambdaS35S0100100_6.l0).LJIILL(throwable);
        ((LinkUserInfoCenterV2) aLambdaS35S0100100_6.l0).f5927m = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ((EditLinkmicPositionDialog) aLambdaS35S0100100_6.l0).dismiss();
        EditLinkmicPositionDialog editLinkmicPositionDialog = (EditLinkmicPositionDialog) aLambdaS35S0100100_6.l0;
        editLinkmicPositionDialog.isPositionUpdating = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = editLinkmicPositionDialog.mTargetPosition;
        long j2 = aLambdaS35S0100100_6.j1;
        String str = response.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LLD(j, j2, str);
        C0CB7.LJJJJJL(((EditLinkmicPositionDialog) aLambdaS35S0100100_6.l0).mTargetPosition, System.currentTimeMillis() - aLambdaS35S0100100_6.j1, null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long userPosition = ((VideoTalkCGuest2AnchorManageDialog) aLambdaS35S0100100_6.l0).targetUser.getUserPosition();
        long j = aLambdaS35S0100100_6.j1;
        String str = ((AbstractC19783912Ly) obj).logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLLI(userPosition, j, "", str);
        ToastUtil.centerToast(R.string.__res_0x7f11a0da);
        ((VideoTalkCGuest2AnchorManageDialog) aLambdaS35S0100100_6.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long userPosition = ((VideoTalkCGuest2AnchorManageDialog) aLambdaS35S0100100_6.l0).targetUser.getUserPosition();
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLL(userPosition, j, "", th);
        ExceptionUtils.handleException(((VideoTalkCGuest2AnchorManageDialog) aLambdaS35S0100100_6.l0).getContext(), th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        EditLinkmicPositionDialog editLinkmicPositionDialog = (EditLinkmicPositionDialog) aLambdaS35S0100100_6.l0;
        editLinkmicPositionDialog.isPositionUpdating = false;
        ExceptionUtils.handleException(editLinkmicPositionDialog.getContext(), th);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = ((EditLinkmicPositionDialog) aLambdaS35S0100100_6.l0).mTargetPosition;
        long j2 = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LL(j, th, j2);
        C0CB7.LJJJJJL(((EditLinkmicPositionDialog) aLambdaS35S0100100_6.l0).mTargetPosition, System.currentTimeMillis() - aLambdaS35S0100100_6.j1, th, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        Integer numValueOf;
        AbstractC19783912Ly abstractC19783912Ly = (AbstractC19783912Ly) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        ILinkPlayerInfoBridge targetUser = ((VideoTalkRoomManageDialog) aLambdaS35S0100100_6.l0).getTargetUser();
        if (targetUser != null) {
            numValueOf = Integer.valueOf(targetUser.getUserPosition());
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNull(numValueOf);
        long jIntValue = numValueOf.intValue();
        long j = aLambdaS35S0100100_6.j1;
        String str = abstractC19783912Ly.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLLI(jIntValue, j, "", str);
        ToastUtil.centerToast(R.string.__res_0x7f11a0da);
        ((VideoTalkRoomManageDialog) aLambdaS35S0100100_6.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        Integer numValueOf;
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        ILinkPlayerInfoBridge targetUser = ((VideoTalkRoomManageDialog) aLambdaS35S0100100_6.l0).getTargetUser();
        if (targetUser != null) {
            numValueOf = Integer.valueOf(targetUser.getUserPosition());
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNull(numValueOf);
        long jIntValue = numValueOf.intValue();
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLL(jIntValue, j, "", th);
        ExceptionUtils.handleException(((VideoTalkRoomManageDialog) aLambdaS35S0100100_6.l0).getContext(), th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        ALogger.e("GuestLinkApiManager", "finishChannel failed", th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        InterfaceC299660Bi5 interfaceC299660Bi5 = (InterfaceC299660Bi5) aLambdaS35S0100100_6.l0;
        if (interfaceC299660Bi5 != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS35S0100100_6.j1;
            Intrinsics.checkNotNull(th);
            interfaceC299660Bi5.LJIILIIL(jElapsedRealtime, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        C12M5<? extends IGuestLinkJoinLinkedChannelResponse> c12m5 = (C12M5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinChannel success duration: ");
        sb.append(SystemClock.elapsedRealtime() - aLambdaS35S0100100_6.j1);
        sb.append(", logId: ");
        sb.append(c12m5.logId);
        ALogger.i("GuestLinkApiManager", StringBuilderCache.release(sb));
        InterfaceC299570Bhw interfaceC299570Bhw = (InterfaceC299570Bhw) aLambdaS35S0100100_6.l0;
        if (interfaceC299570Bhw != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS35S0100100_6.j1;
            Intrinsics.checkNotNull(c12m5);
            interfaceC299570Bhw.LLZZ(jElapsedRealtime, c12m5);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        ALogger.e("GuestLinkApiManager", "joinChannel failed", th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        InterfaceC299570Bhw interfaceC299570Bhw = (InterfaceC299570Bhw) aLambdaS35S0100100_6.l0;
        if (interfaceC299570Bhw != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS35S0100100_6.j1;
            Intrinsics.checkNotNull(th);
            interfaceC299570Bhw.LLFII(jElapsedRealtime, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        C12M5<? extends C2521009nZ> c12m5 = (C12M5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveChannel success duration: ");
        sb.append(SystemClock.elapsedRealtime() - aLambdaS35S0100100_6.j1);
        sb.append(", logId: ");
        sb.append(c12m5.logId);
        ALogger.i("GuestLinkApiManager", StringBuilderCache.release(sb));
        InterfaceC299670Bi6 interfaceC299670Bi6 = (InterfaceC299670Bi6) aLambdaS35S0100100_6.l0;
        if (interfaceC299670Bi6 != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS35S0100100_6.j1;
            Intrinsics.checkNotNull(c12m5);
            interfaceC299670Bi6.LJIILJJIL(jElapsedRealtime, c12m5);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        ALogger.e("GuestLinkApiManager", "leaveChannel failed", th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        InterfaceC299670Bi6 interfaceC299670Bi6 = (InterfaceC299670Bi6) aLambdaS35S0100100_6.l0;
        if (interfaceC299670Bi6 != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS35S0100100_6.j1;
            Intrinsics.checkNotNull(th);
            interfaceC299670Bi6.LJIILLIIL(jElapsedRealtime, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        C12M5<? extends IApplyResult> c12m5 = (C12M5) obj;
        LinkMonitor.LIZ("LinkApiM", "apply success ", null, null, null, false, 124);
        InterfaceC316040CKh interfaceC316040CKh = (InterfaceC316040CKh) aLambdaS35S0100100_6.l0;
        if (interfaceC316040CKh != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS35S0100100_6.j1;
            Intrinsics.checkNotNull(c12m5);
            interfaceC316040CKh.n7(jElapsedRealtime, c12m5);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("apply failed duration ");
        sb.append(th);
        LinkMonitor.LIZ("LinkApiM", StringBuilderCache.release(sb), null, null, null, false, 124);
        InterfaceC316040CKh interfaceC316040CKh = (InterfaceC316040CKh) aLambdaS35S0100100_6.l0;
        if (interfaceC316040CKh != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS35S0100100_6.j1;
            Intrinsics.checkNotNull(th);
            interfaceC316040CKh.ja(jElapsedRealtime, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        Function1 function1 = (Function1) aLambdaS35S0100100_6.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        String strLIZIZ = C1428350nAE.LIZIZ(th);
        if (strLIZIZ != null && strLIZIZ.length() > 0) {
            ToastUtil.centerToast(strLIZIZ);
        }
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJLI(LinkMonitorData.GetUserWaitingOffsetData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), th, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        C12M5<LinkFinishResult> c12m5 = (C12M5) obj;
        LinkMonitor.LIZ("LinkApiM", "finish success", null, null, null, false, 124);
        InterfaceC316070CKk interfaceC316070CKk = (InterfaceC316070CKk) aLambdaS35S0100100_6.l0;
        if (interfaceC316070CKk != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS35S0100100_6.j1;
            Intrinsics.checkNotNull(c12m5);
            interfaceC316070CKk.Z1(jElapsedRealtime, c12m5);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        LinkMonitor.LIZ("LinkApiM", "finish failed", null, null, null, false, 124);
        InterfaceC316070CKk interfaceC316070CKk = (InterfaceC316070CKk) aLambdaS35S0100100_6.l0;
        if (interfaceC316070CKk != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS35S0100100_6.j1;
            Intrinsics.checkNotNull(th);
            interfaceC316070CKk.Z6(jElapsedRealtime, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        LinkMonitor.LIZ("LinkApiM", "join channel success", null, null, null, false, 124);
        Intrinsics.checkNotNull(c12m5);
        C12M5<? extends IJoinChannelResult> c12m5CastTo = NetworkHelperKt.castTo(c12m5, IJoinChannelResult.class);
        if (c12m5CastTo != null) {
            InterfaceC316050CKi interfaceC316050CKi = (InterfaceC316050CKi) aLambdaS35S0100100_6.l0;
            long j = aLambdaS35S0100100_6.j1;
            if (interfaceC316050CKi != null) {
                interfaceC316050CKi.LLZZ(SystemClock.elapsedRealtime() - j, c12m5CastTo);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("join channel failed ");
        sb.append(th);
        LinkMonitor.LIZ("LinkApiM", StringBuilderCache.release(sb), null, null, null, false, 124);
        InterfaceC316050CKi interfaceC316050CKi = (InterfaceC316050CKi) aLambdaS35S0100100_6.l0;
        if (interfaceC316050CKi != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS35S0100100_6.j1;
            Intrinsics.checkNotNull(th);
            interfaceC316050CKi.LLFII(jElapsedRealtime, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        AbstractC19783912Ly abstractC19783912Ly = (AbstractC19783912Ly) obj;
        LinkMonitor.LIZ("LinkApiM", "kickOutSuccess", null, null, null, false, 124);
        InterfaceC316100CKn interfaceC316100CKn = (InterfaceC316100CKn) aLambdaS35S0100100_6.l0;
        if (interfaceC316100CKn != null) {
            SystemClock.elapsedRealtime();
            Intrinsics.checkNotNull(abstractC19783912Ly);
            interfaceC316100CKn.LIZ(abstractC19783912Ly);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        LinkMonitor.LIZ("LinkApiM", "kickOutFailed", String.valueOf(th), null, null, false, 120);
        InterfaceC316100CKn interfaceC316100CKn = (InterfaceC316100CKn) aLambdaS35S0100100_6.l0;
        if (interfaceC316100CKn != null) {
            SystemClock.elapsedRealtime();
            Intrinsics.checkNotNull(th);
            interfaceC316100CKn.LIZIZ(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyJoinRtc failed ");
        sb.append(th);
        LinkMonitor.LIZ("LinkApiM", StringBuilderCache.release(sb), null, null, null, false, 124);
        C0CF5 c0cf5 = (C0CF5) aLambdaS35S0100100_6.l0;
        if (c0cf5 != null) {
            SystemClock.elapsedRealtime();
            Intrinsics.checkNotNull(th);
            c0cf5.LIZ(th);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0CB7.LJJLI(th, linkedHashMap);
        C0CB7.LJLJJL("notify_join_rtc_failed", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        C12M5<PermitResponse> c12m5 = (C12M5) obj;
        LinkMonitor.LIZ("LinkApiM", "permit success", null, null, null, false, 124);
        C0CAH c0cah = (C0CAH) aLambdaS35S0100100_6.l0;
        if (c0cah != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS35S0100100_6.j1;
            Intrinsics.checkNotNull(c12m5);
            c0cah.LIZ(jElapsedRealtime, c12m5);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        LinkMonitor.LIZ("LinkApiM", "permit failed", String.valueOf(th), null, null, false, 120);
        C0CAH c0cah = (C0CAH) aLambdaS35S0100100_6.l0;
        if (c0cah != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS35S0100100_6.j1;
            Intrinsics.checkNotNull(th);
            c0cah.LIZIZ(jElapsedRealtime, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        C12M5<IAudienceLinkReplyResult> c12m5 = (C12M5) obj;
        LinkMonitor.LIZ("LinkApiM", "reply success", null, null, null, false, 124);
        InterfaceC316080CKl interfaceC316080CKl = (InterfaceC316080CKl) aLambdaS35S0100100_6.l0;
        if (interfaceC316080CKl != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS35S0100100_6.j1;
            Intrinsics.checkNotNull(c12m5);
            interfaceC316080CKl.ab(jElapsedRealtime, c12m5);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        LinkMonitor.LIZ("LinkApiM", "reply failed", null, null, null, false, 124);
        InterfaceC316080CKl interfaceC316080CKl = (InterfaceC316080CKl) aLambdaS35S0100100_6.l0;
        if (interfaceC316080CKl != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS35S0100100_6.j1;
            Intrinsics.checkNotNull(th);
            interfaceC316080CKl.oe(jElapsedRealtime, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        AbstractC293880BXb abstractC293880BXb;
        List<ILinkPlayerInfoBridge> playerInfo;
        List<? extends LinkPlayerInfo> listCastToRealModelList;
        C941030aUE c941030aUE = (C941030aUE) obj;
        long j = aLambdaS35S0100100_6.j1;
        String logId = c941030aUE.logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        C316620CMn.LJIJJ(j, logId);
        PlayerInfoListData playerInfoListData = (PlayerInfoListData) c941030aUE.data;
        if (playerInfoListData != null && (abstractC293880BXb = (AbstractC293880BXb) ((PkAudienceApplyListPresenter) aLambdaS35S0100100_6.l0).LIZIZ) != null && (playerInfo = playerInfoListData.getPlayerInfo()) != null && (listCastToRealModelList = ModelXCastToKt.castToRealModelList(playerInfo)) != null) {
            abstractC293880BXb.AV(listCastToRealModelList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        ((PkAudienceApplyListPresenter) aLambdaS35S0100100_6.l0).LJ = false;
        C316620CMn.LJIL(aLambdaS35S0100100_6.j1, th);
        AbstractC293880BXb abstractC293880BXb = (AbstractC293880BXb) ((PkAudienceApplyListPresenter) aLambdaS35S0100100_6.l0).LIZIZ;
        Intrinsics.checkNotNull(th);
        abstractC293880BXb.onFailed(th);
        ((AbstractC293880BXb) ((PkAudienceApplyListPresenter) aLambdaS35S0100100_6.l0).LIZIZ).xV(false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        C0BXV c0bxv;
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE != null && (c0bxv = (C0BXV) c941030aUE.data) != null) {
            long j = aLambdaS35S0100100_6.j1;
            PkAudienceApplyListPresenter pkAudienceApplyListPresenter = (PkAudienceApplyListPresenter) aLambdaS35S0100100_6.l0;
            String logId = c941030aUE.logId;
            Intrinsics.checkNotNullExpressionValue(logId, "logId");
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "api_log_id", logId);
            C316620CMn.LJJIIZI(System.currentTimeMillis() - j, "linkmic_audience/list_friends", "", jSONObject, 0);
            AbstractC293880BXb abstractC293880BXb = (AbstractC293880BXb) pkAudienceApplyListPresenter.LIZIZ;
            if (abstractC293880BXb != null) {
                abstractC293880BXb.CV(c0bxv);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        Function1 function1 = (Function1) aLambdaS35S0100100_6.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LIZIZ(0, j, th);
        if (th instanceof ApiServerException) {
            String strLIZIZ = C1428350nAE.LIZIZ(th);
            if (strLIZIZ != null && strLIZIZ.length() > 0) {
                ToastUtil.centerToast(strLIZIZ);
            }
        } else {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119bb1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        C0BXO c0bxo;
        C941030aUE c941030aUE = (C941030aUE) obj;
        long j = aLambdaS35S0100100_6.j1;
        String logId = c941030aUE.logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        C316620CMn.LJIJJ(j, logId);
        PlayerInfoListData playerInfoListData = (PlayerInfoListData) c941030aUE.data;
        if (playerInfoListData != null && (c0bxo = (C0BXO) ((PkAudienceInviteListPresenter) aLambdaS35S0100100_6.l0).LIZIZ) != null) {
            c0bxo.BV(playerInfoListData);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        C0BXO c0bxo;
        List<ILinkPlayerInfoBridge> playerInfo;
        List<? extends LinkPlayerInfo> listCastToRealModelList;
        C941030aUE c941030aUE = (C941030aUE) obj;
        long j = aLambdaS35S0100100_6.j1;
        String logId = c941030aUE.logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        C316620CMn.LJIJJ(j, logId);
        PlayerInfoListData playerInfoListData = (PlayerInfoListData) c941030aUE.data;
        if (playerInfoListData != null && (c0bxo = (C0BXO) ((PkAudienceInviteListPresenter) aLambdaS35S0100100_6.l0).LIZIZ) != null && (playerInfo = playerInfoListData.getPlayerInfo()) != null && (listCastToRealModelList = ModelXCastToKt.castToRealModelList(playerInfo)) != null) {
            c0bxo.wV(listCastToRealModelList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        MultiLinkVoiceChatRoomAnchorWidget multiLinkVoiceChatRoomAnchorWidget = (MultiLinkVoiceChatRoomAnchorWidget) aLambdaS35S0100100_6.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show time(");
        sb.append(aLambdaS35S0100100_6.j1);
        sb.append(") out");
        multiLinkVoiceChatRoomAnchorWidget.Gj(false, 0L, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        if (((C1485580oeX) obj).LIZ()) {
            ViewGroup viewGroup = ((SingleListDrawFragment) aLambdaS35S0100100_6.l0).C;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            ((SingleListDrawFragment) aLambdaS35S0100100_6.l0).uV(aLambdaS35S0100100_6.j1, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        ALogger.d("RoomEventReportHelper", "onNext");
        if (c941030aUE != null) {
            ((Map) aLambdaS35S0100100_6.l0).put("api_status", "0");
        } else {
            ((Map) aLambdaS35S0100100_6.l0).put("api_status", "2");
        }
        ((Map) aLambdaS35S0100100_6.l0).put("duration", String.valueOf(System.currentTimeMillis() - aLambdaS35S0100100_6.j1));
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_room_event_report", (Map) aLambdaS35S0100100_6.l0, new Object[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        DouyinXTabListProvider douyinXTabListProvider = (DouyinXTabListProvider) aLambdaS35S0100100_6.l0;
        ArrayList<Room> arrayList = douyinXTabListProvider.p;
        if (arrayList != null) {
            long j = aLambdaS35S0100100_6.j1;
            int i = douyinXTabListProvider.r;
            int i2 = -1;
            if (iIntValue <= i && i > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doRemoveRoom: index degrade ");
                sb.append(douyinXTabListProvider.r);
                douyinXTabListProvider.LJJJJ(StringBuilderCache.release(sb));
                douyinXTabListProvider.r--;
            }
            Iterator<Room> it = arrayList.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().getRoomId() == j) {
                    i2 = i3;
                    break;
                }
                i3++;
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (numValueOf.intValue() >= 0) {
                arrayList.remove(numValueOf.intValue());
            }
        }
        ((DouyinXTabListProvider) aLambdaS35S0100100_6.l0).LJJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        List<IWaitingListUser> mWaitingUserInfo;
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIZ(j, str);
        IWaitingListResponse iWaitingListResponse = (IWaitingListResponse) c12m5.LIZJ;
        if (iWaitingListResponse != null && (mWaitingUserInfo = iWaitingListResponse.getMWaitingUserInfo()) != null) {
            ArrayList<ILinkPlayerInfoBridge> arrayListLJJJZ = C309430Bxq.LJJJZ(mWaitingUserInfo);
            C0BZC c0bzc = (C0BZC) ((InteractAudienceApplyPresenter) aLambdaS35S0100100_6.l0).LIZIZ;
            if (c0bzc != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<ILinkPlayerInfoBridge> it = arrayListLJJJZ.iterator();
                while (it.hasNext()) {
                    ILinkPlayerInfoBridge next = it.next();
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge = next;
                    if (iLinkPlayerInfoBridge.getUser() != null && 1 != iLinkPlayerInfoBridge.getRoleType()) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (((ILinkPlayerInfoBridge) next2).getLinkStatus() == 1) {
                        arrayList2.add(next2);
                    }
                }
                c0bzc.EV(arrayList2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchInviteList ;; duration == ");
        sb.append(System.currentTimeMillis() - aLambdaS35S0100100_6.j1);
        sb.append(" ;; logId == ");
        sb.append(c12m5.logId);
        ALogger.i("panel_first_frame_opt_tag", StringBuilderCache.release(sb));
        C315150CGw.LIZLLL(aLambdaS35S0100100_6.j1, "invite_panel");
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJIIJIL(j, str);
        ((AdminInviteAndApplyViewModel) aLambdaS35S0100100_6.l0).g.setValue(new Pair<>(c12m5, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLinkWaitingList ;; duration == ");
        sb.append(System.currentTimeMillis() - aLambdaS35S0100100_6.j1);
        sb.append(" ;; logId == ");
        sb.append(c12m5.logId);
        ALogger.i("panel_first_frame_opt_tag", StringBuilderCache.release(sb));
        C315150CGw.LIZLLL(aLambdaS35S0100100_6.j1, "apply_panel");
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIZ(j, str);
        ((AdminInviteAndApplyViewModel) aLambdaS35S0100100_6.l0).f.setValue(new Pair<>(c12m5, null));
        C0CB7.LJJJJZ(((IWaitingListResponse) c12m5.LIZJ).getTotalCount(), false, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        IPrepareApplyResult iPrepareApplyResult;
        IText displayText;
        C12M5 c12m5 = (C12M5) obj;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIILIIL = C313670CBe.LIZJ().LJIILIIL();
        if (interfaceC1162204ZtLJIILIIL != null) {
            interfaceC1162204ZtLJIILIIL.setValue(Boolean.TRUE);
        }
        ((VideoRoomAudiencePreApplyViewModel) aLambdaS35S0100100_6.l0).b.applySuccess();
        C0C58.LJIIL().LJJIJIIJI = "advance_apply";
        C0C58.LJIIL().LJJIJL = LinkApplyType.PREPARE_APPLY.getValue();
        C0C7H.LJIIJ().LJIILL(1);
        if (c12m5 != null && (iPrepareApplyResult = (IPrepareApplyResult) c12m5.LIZJ) != null && (displayText = iPrepareApplyResult.getDisplayText()) != null) {
            ((VideoRoomAudiencePreApplyViewModel) aLambdaS35S0100100_6.l0).h.setValue(displayText);
        }
        ToastUtil.centerToast(R.string.__res_0x7f119adb);
        C0CKR.LJJ(System.currentTimeMillis() - aLambdaS35S0100100_6.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        ((AdminLinkManager) aLambdaS35S0100100_6.l0).i = false;
        InteractLinkFullLinkMonitor.LJIILL(System.currentTimeMillis() - aLambdaS35S0100100_6.j1, th);
        C0CB7.LJJIFFI(System.currentTimeMillis() - aLambdaS35S0100100_6.j1, th);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJJJ(j, th);
        Iterator<C0C9I> it = ((AdminLinkManager) aLambdaS35S0100100_6.l0).f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0C9I next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJJJJJL(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ((GuestLinkManager) aLambdaS35S0100100_6.l0).f = false;
        C05H2.LIZ = false;
        InteractLinkFullLinkMonitor.LJIILL(System.currentTimeMillis() - aLambdaS35S0100100_6.j1, throwable);
        C0CB7.LJJIFFI(System.currentTimeMillis() - aLambdaS35S0100100_6.j1, throwable);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJJJ(j, throwable);
        Iterator<C0C9D> it = ((GuestLinkManager) aLambdaS35S0100100_6.l0).e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0C9D next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJJJJJL(throwable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS35S0100100_6.j1;
        Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
        JSONObject jSONObject = new JSONObject();
        C0CKT.LIZ.LJJ(LinkMonitorData.ListV2, C0CKT.LJIIZILJ(), jCurrentTimeMillis, throwable, jSONObject, false);
        long id = ((LinkUserInfoCenterV2) aLambdaS35S0100100_6.l0).a.getId();
        String ownerUserIdString = ((LinkUserInfoCenterV2) aLambdaS35S0100100_6.l0).a.getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        C0CB7.LJJJI(id, ownerUserIdString, throwable);
        ((LinkUserInfoCenterV2) aLambdaS35S0100100_6.l0).LJIILL(throwable);
        ((LinkUserInfoCenterV2) aLambdaS35S0100100_6.l0).n = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS35S0100100_6.j1;
        Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
        JSONObject jSONObject = new JSONObject();
        C0CKT.LIZ.LJJ(LinkMonitorData.ListV2, C0CKT.LJIIZILJ(), jCurrentTimeMillis, throwable, jSONObject, false);
        long id = ((LinkUserInfoCenterV2) aLambdaS35S0100100_6.l0).a.getId();
        String ownerUserIdString = ((LinkUserInfoCenterV2) aLambdaS35S0100100_6.l0).a.getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        C0CB7.LJJJI(id, ownerUserIdString, throwable);
        ((LinkUserInfoCenterV2) aLambdaS35S0100100_6.l0).LJIILL(throwable);
        ((LinkUserInfoCenterV2) aLambdaS35S0100100_6.l0).n = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        KtvCameraServerChecker ktvCameraServerChecker = (KtvCameraServerChecker) aLambdaS35S0100100_6.l0;
        ktvCameraServerChecker.LIZLLL = false;
        C0CJZ c0cjz = ktvCameraServerChecker.LIZ;
        InteractLinkFullLinkMonitor.LJJLIL(c0cjz.LIZJ, System.currentTimeMillis() - aLambdaS35S0100100_6.j1, c0cjz.LJ, c12m5.logId);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        C0CJZ c0cjz2 = ((KtvCameraServerChecker) aLambdaS35S0100100_6.l0).LIZ;
        String str = c0cjz2.LJ;
        int i = c0cjz2.LIZJ;
        long j = aLambdaS35S0100100_6.j1;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJZ(i, j, c12m5, str);
        LinkSecurityManager.LIZIZ(((KtvCameraServerChecker) aLambdaS35S0100100_6.l0).LIZ.LJ, ((UpdateLinkTypeApplyResponse) c12m5.LIZJ).ackMessage, LinkSecurityManager.AckFromSource.KTV_CAMERA_API);
        C0CJZ c0cjz3 = ((KtvCameraServerChecker) aLambdaS35S0100100_6.l0).LIZ;
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = null;
        C0CB7.LJZ(c0cjz3.LIZJ, c0cjz3.LJ, null);
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa2 = ((KtvCameraServerChecker) aLambdaS35S0100100_6.l0).LIZJ;
        if (interfaceC315710CJa2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
        } else {
            interfaceC315710CJa = interfaceC315710CJa2;
        }
        interfaceC315710CJa.onResult(new LinkCheckResult((IUpdateLinkTypeResponse) c12m5.LIZJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        DynamicTeamFightWidget dynamicTeamFightWidget = (DynamicTeamFightWidget) aLambdaS35S0100100_6.l0;
        dynamicTeamFightWidget.k = false;
        long j = aLambdaS35S0100100_6.j1;
        Intrinsics.checkNotNull(c12m5);
        dynamicTeamFightWidget.getClass();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", "create");
        dynamicTeamFightWidget.Kg(j, jsonObject, c12m5.logId);
        JsonObject jsonObject2 = new JsonObject();
        JsonObject jsonObject3 = new JsonObject();
        jsonObject2.addProperty("status_code", (Number) 0);
        ILinkMicTeamFightInfo teamFightInfo = ((ITeamFightInfoResponse) c12m5.LIZJ).getTeamFightInfo();
        if (teamFightInfo != null) {
            jsonObject3.add("teamfight_info", GsonProtectorUtils.toJsonTree(new Gson(), teamFightInfo));
        }
        jsonObject2.add("data", jsonObject3);
        jsonObject.add("data", jsonObject2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendCreateSucToMainLynx updateInfo=");
        sb.append(jsonObject);
        ALogger.d("DynamicTeamFightWidget", StringBuilderCache.release(sb));
        dynamicTeamFightWidget.Jg(jsonObject, "playmode_manage_result");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        DynamicTeamFightWidget dynamicTeamFightWidget = (DynamicTeamFightWidget) aLambdaS35S0100100_6.l0;
        dynamicTeamFightWidget.k = false;
        long j = aLambdaS35S0100100_6.j1;
        Intrinsics.checkNotNull(th);
        dynamicTeamFightWidget.getClass();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", "create");
        dynamicTeamFightWidget.Kg(j, jsonObject, null);
        JsonObject jsonObject2 = new JsonObject();
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.addProperty("prompts", C1428350nAE.LIZIZ(th));
        jsonObject2.addProperty("status_code", Integer.valueOf(C1428350nAE.LIZ(th)));
        jsonObject2.add("data", jsonObject3);
        jsonObject.add("data", jsonObject2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendCreateFailToMainLynx updateInfo=");
        sb.append(jsonObject);
        ALogger.d("DynamicTeamFightWidget", StringBuilderCache.release(sb));
        dynamicTeamFightWidget.Jg(jsonObject, "playmode_manage_result");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Long l = (Long) obj;
        long j = aLambdaS35S0100100_6.j1;
        Intrinsics.checkNotNull(l);
        long jLongValue = j - l.longValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartTimer onNext: ");
        sb.append(jLongValue);
        ALogger.d("GuestLinkCountDownManager", StringBuilderCache.release(sb));
        GuestLinkCountDownManager guestLinkCountDownManager = (GuestLinkCountDownManager) aLambdaS35S0100100_6.l0;
        Set<InterfaceC299550Bhu> set = guestLinkCountDownManager.LIZLLL;
        if (set != null) {
            Iterator<InterfaceC299550Bhu> it = set.iterator();
            while (it.hasNext()) {
                it.next().LJIILL(guestLinkCountDownManager.LIZIZ, jLongValue);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Text text;
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        C316620CMn.LJJIIZI(System.currentTimeMillis() - aLambdaS35S0100100_6.j1, "audience_pre_apply", "", new JSONObject(), 0);
        Iterator<C0CMN> it = ((PkGuestLinkManager) aLambdaS35S0100100_6.l0).d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0CMN next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C0CMN c0cmn = next;
            IText displayText = ((IPrepareApplyResult) response.LIZJ).getDisplayText();
            if (displayText instanceof Text) {
                text = (Text) displayText;
            } else {
                text = null;
            }
            c0cmn.tf(text);
        }
        ((PkGuestLinkManager) aLambdaS35S0100100_6.l0).i = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        new C1417120ms7(1, new ALambdaS837S0100000_6((PkGuestLinkManager) aLambdaS35S0100100_6.l0, 146), AFLambdaS302S0000000_6.get$arr$(174)).LIZJ(th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preApply ");
        sb.append(th);
        ALogger.w("ttlive_link", StringBuilderCache.release(sb));
        C316620CMn.LJJI(System.currentTimeMillis() - aLambdaS35S0100100_6.j1, th);
        Iterator<C0CMN> it = ((PkGuestLinkManager) aLambdaS35S0100100_6.l0).d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0CMN next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.zb(th);
        }
        ((PkGuestLinkManager) aLambdaS35S0100100_6.l0).i = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ((PkGuestLinkManager) aLambdaS35S0100100_6.l0).g = false;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS35S0100100_6.j1;
        if (throwable instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) throwable;
            int errorCode = apiServerException.getErrorCode();
            String errorMsg = apiServerException.getErrorMsg();
            if (errorMsg == null) {
                errorMsg = "";
            }
            C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_join_channel", errorMsg, new JSONObject(), errorCode);
        } else {
            C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_join_channel", throwable.toString(), new JSONObject(), 1);
        }
        Iterator<C0CMN> it = ((PkGuestLinkManager) aLambdaS35S0100100_6.l0).d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0CMN next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJJJJJL(throwable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        long j = aLambdaS35S0100100_6.j1;
        JSONObject jSONObject = new JSONObject();
        if (th != null) {
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                int errorCode = apiServerException.getErrorCode();
                String errorMsg = apiServerException.getErrorMsg();
                if (errorMsg == null) {
                    errorMsg = "";
                }
                C316620CMn.LJJIIZI(System.currentTimeMillis() - j, "linkmic_audience/list_friends", errorMsg, jSONObject, errorCode);
            } else {
                C316620CMn.LJJIIZI(System.currentTimeMillis() - j, "linkmic_audience/list_friends", th.toString(), jSONObject, 1);
            }
        }
        AbstractC293880BXb abstractC293880BXb = (AbstractC293880BXb) ((PkAudienceApplyListPresenter) aLambdaS35S0100100_6.l0).LIZIZ;
        Intrinsics.checkNotNull(th);
        abstractC293880BXb.onFailed(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        IPrepareApplyResult iPrepareApplyResult;
        IText displayText;
        C12M5 c12m5 = (C12M5) obj;
        C0C58.LJIIL().LJJIJIIJI = "advance_apply";
        C0C58.LJIIL().LJJIJL = LinkApplyType.PREPARE_APPLY.getValue();
        C0C7H.LJIIJ().LJIILL(1);
        if (c12m5 != null && (iPrepareApplyResult = (IPrepareApplyResult) c12m5.LIZJ) != null && (displayText = iPrepareApplyResult.getDisplayText()) != null) {
            LiveData liveData = ((PkAudiencePreApplyViewModel) aLambdaS35S0100100_6.l0).g;
            if (!(displayText instanceof Text)) {
                displayText = null;
            }
            liveData.setValue(displayText);
        }
        C316620CMn.LJJIIZI(System.currentTimeMillis() - aLambdaS35S0100100_6.j1, "audience_pre_apply", "", new JSONObject(), 0);
        ToastUtil.centerToast(R.string.__res_0x7f119adb);
        DataCenter dataCenter = ((PkAudiencePreApplyViewModel) aLambdaS35S0100100_6.l0).b;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_audience_pre_linkmic_waiting", Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        String token;
        Long lValueOf;
        String strLJJLI;
        String token2;
        Long lValueOf2;
        List<IAnchorLinkUserBridge> linkedUsers;
        List<IAnchorLinkUserBridge> linkedUsers2;
        C12M5<IJoinChannelResultBridge> c12m5 = (C12M5) obj;
        ((AdminLinkManager) aLambdaS35S0100100_6.l0).i = false;
        IJoinChannelResultBridge iJoinChannelResultBridge = c12m5.LIZJ;
        String strLJJLI2 = null;
        if (iJoinChannelResultBridge != null) {
            token = iJoinChannelResultBridge.getToken();
        } else {
            token = null;
        }
        IJoinChannelResultBridge iJoinChannelResultBridge2 = c12m5.LIZJ;
        if (iJoinChannelResultBridge2 != null) {
            lValueOf = Long.valueOf(iJoinChannelResultBridge2.getVersion());
        } else {
            lValueOf = null;
        }
        IJoinChannelResultBridge iJoinChannelResultBridge3 = c12m5.LIZJ;
        if (iJoinChannelResultBridge3 != null && (linkedUsers2 = iJoinChannelResultBridge3.getLinkedUsers()) != null) {
            strLJJLI = C309430Bxq.LJJLI(linkedUsers2);
        } else {
            strLJJLI = null;
        }
        InteractLinkFullLinkMonitor.LJIILLIIL(System.currentTimeMillis() - aLambdaS35S0100100_6.j1, lValueOf, token, strLJJLI, c12m5.logId);
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS35S0100100_6.j1;
        IJoinChannelResultBridge iJoinChannelResultBridge4 = c12m5.LIZJ;
        if (iJoinChannelResultBridge4 != null) {
            token2 = iJoinChannelResultBridge4.getToken();
        } else {
            token2 = null;
        }
        IJoinChannelResultBridge iJoinChannelResultBridge5 = c12m5.LIZJ;
        if (iJoinChannelResultBridge5 != null) {
            lValueOf2 = Long.valueOf(iJoinChannelResultBridge5.getVersion());
        } else {
            lValueOf2 = null;
        }
        IJoinChannelResultBridge iJoinChannelResultBridge6 = c12m5.LIZJ;
        if (iJoinChannelResultBridge6 != null && (linkedUsers = iJoinChannelResultBridge6.getLinkedUsers()) != null) {
            strLJJLI2 = C309430Bxq.LJJLI(linkedUsers);
        }
        C0CB7.LJJII(jCurrentTimeMillis, token2, lValueOf2, strLJJLI2);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        Intrinsics.checkNotNull(c12m5);
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJJJL(j, c12m5);
        Iterator<C0C9I> it = ((AdminLinkManager) aLambdaS35S0100100_6.l0).f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0C9I next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJJLIL(c12m5);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        try {
            KtvCameraServerChecker ktvCameraServerChecker = (KtvCameraServerChecker) aLambdaS35S0100100_6.l0;
            ktvCameraServerChecker.LIZLLL = false;
            C0CJZ c0cjz = ktvCameraServerChecker.LIZ;
            InteractLinkFullLinkMonitor.LJJLIIJ(System.currentTimeMillis() - aLambdaS35S0100100_6.j1, c0cjz.LIZJ, c0cjz.LJ, th);
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            C0CJZ c0cjz2 = ((KtvCameraServerChecker) aLambdaS35S0100100_6.l0).LIZ;
            String str = c0cjz2.LJ;
            int i = c0cjz2.LIZJ;
            long j = aLambdaS35S0100100_6.j1;
            talkRoomBusinessFullLinkMonitor.getClass();
            TalkRoomBusinessFullLinkMonitor.LJLZ(j, i, str, th);
            C0CJZ c0cjz3 = ((KtvCameraServerChecker) aLambdaS35S0100100_6.l0).LIZ;
            C0CB7.LJZ(c0cjz3.LIZJ, c0cjz3.LJ, th);
            if (th instanceof ApiServerException) {
                ((KtvCameraServerChecker) aLambdaS35S0100100_6.l0).LIZJ((ApiServerException) th);
            }
            InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = ((KtvCameraServerChecker) aLambdaS35S0100100_6.l0).LIZJ;
            if (interfaceC315710CJa == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consumer");
                interfaceC315710CJa = null;
            }
            C0CJZ c0cjz4 = ((KtvCameraServerChecker) aLambdaS35S0100100_6.l0).LIZ;
            int i2 = c0cjz4.LIZJ;
            OperateType operateType = c0cjz4.LIZIZ;
            BaseCheckException.CheckType checkType = BaseCheckException.CheckType.ServerPermission;
            Intrinsics.checkNotNull(th);
            interfaceC315710CJa.LIZ(new BaseCheckException(i2, operateType, checkType, "updateLinkTypeApply failed.", th));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.per.che.KtvCameraServerChecker$updateLinkTypeApplyToVideo$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        C0CJV c0cjv = (C0CJV) aLambdaS35S0100100_6.l0;
        c0cjv.LIZLLL = false;
        LinkSecurityManager.LIZIZ(c0cjv.LIZ.LJFF, ((UpdateLinkTypeApplyResponse) c12m5.LIZJ).ackMessage, LinkSecurityManager.AckFromSource.TALK_ROOM_CAMERA_API);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        C0CJX c0cjx = ((C0CJV) aLambdaS35S0100100_6.l0).LIZ;
        String str = c0cjx.LJFF;
        int i = c0cjx.LIZJ;
        long j = aLambdaS35S0100100_6.j1;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJZ(i, j, c12m5, str);
        ALogger.i("ttlive_link", "checkServerPermission success");
        C0CJX c0cjx2 = ((C0CJV) aLambdaS35S0100100_6.l0).LIZ;
        InteractLinkFullLinkMonitor.LJJLIL(c0cjx2.LIZJ, System.currentTimeMillis() - aLambdaS35S0100100_6.j1, c0cjx2.LJFF, c12m5.logId);
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = null;
        if (((Boolean) C0Q6W.LJJIIJ.getValue(null, C0Q6W.LIZ[26])).booleanValue()) {
            ((C0CJV) aLambdaS35S0100100_6.l0).LIZ.getClass();
            ((C0CJV) aLambdaS35S0100100_6.l0).LIZ.getClass();
        }
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa2 = ((C0CJV) aLambdaS35S0100100_6.l0).LIZJ;
        if (interfaceC315710CJa2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
        } else {
            interfaceC315710CJa = interfaceC315710CJa2;
        }
        interfaceC315710CJa.onResult(new LinkCheckResult((UpdateLinkTypeApplyResponse) c12m5.LIZJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        C0CJV c0cjv = (C0CJV) aLambdaS35S0100100_6.l0;
        c0cjv.LIZLLL = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        C0CJX c0cjx = c0cjv.LIZ;
        String str = c0cjx.LJFF;
        int i = c0cjx.LIZJ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLZ(j, i, str, th);
        ALogger.i("ttlive_link", "checkServerPermission failure");
        C0CJX c0cjx2 = ((C0CJV) aLambdaS35S0100100_6.l0).LIZ;
        InteractLinkFullLinkMonitor.LJJLIIJ(System.currentTimeMillis() - aLambdaS35S0100100_6.j1, c0cjx2.LIZJ, c0cjx2.LJFF, th);
        C0CJV c0cjv2 = (C0CJV) aLambdaS35S0100100_6.l0;
        new C1417120ms7(c0cjv2.LIZ.LIZJ, new ALambdaS837S0100000_6(c0cjv2, 110), new ALambdaS531S0200000_6((C0CJV) aLambdaS35S0100100_6.l0, th, 10)).LIZJ(th);
        if (!(th instanceof ApiServerException) || ((ApiException) th).getErrorCode() != 30010) {
            InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = ((C0CJV) aLambdaS35S0100100_6.l0).LIZJ;
            if (interfaceC315710CJa == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consumer");
                interfaceC315710CJa = null;
            }
            C0CJX c0cjx3 = ((C0CJV) aLambdaS35S0100100_6.l0).LIZ;
            int i2 = c0cjx3.LIZJ;
            OperateType operateType = c0cjx3.LIZIZ;
            BaseCheckException.CheckType checkType = BaseCheckException.CheckType.ServerPermission;
            Intrinsics.checkNotNull(th);
            interfaceC315710CJa.LIZ(new BaseCheckException(i2, operateType, checkType, "check server permission failed.", th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        IGuestBattleInfo iGuestBattleInfo;
        List<? extends IGuestBattleInfo.IBattleResult> arrayList;
        IGuestBattleInfoResponse iGuestBattleInfoResponse;
        IGuestBattleInfo battleInfo;
        C12M5 c12m5 = (C12M5) obj;
        FlexModel flexOriginInstance = null;
        if (c12m5 != null && (iGuestBattleInfoResponse = (IGuestBattleInfoResponse) c12m5.LIZJ) != null && (battleInfo = iGuestBattleInfoResponse.getBattleInfo()) != null) {
            flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(battleInfo);
        }
        if ((flexOriginInstance instanceof IGuestBattleInfo) && (iGuestBattleInfo = (IGuestBattleInfo) flexOriginInstance) != null) {
            iGuestBattleInfo.setSourceFrom("pause_msg");
            List<IGuestBattleInfo.IBattleResult> rawResults = iGuestBattleInfo.getRawResults();
            if (rawResults == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) rawResults)) == null) {
                arrayList = new ArrayList<>();
            }
            iGuestBattleInfo.setResults(arrayList);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pause guest battle success ");
            sb.append(iGuestBattleInfo);
            ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
            GuestBattleWidget guestBattleWidget = (GuestBattleWidget) aLambdaS35S0100100_6.l0;
            if (guestBattleWidget.isViewValid) {
                guestBattleWidget.n.LIZIZ(new C309140BxN(iGuestBattleInfo));
            }
            C309420Bxp c309420Bxp = C309420Bxp.LIZ;
            String currentState = ((GuestBattleWidget) aLambdaS35S0100100_6.l0).vh().LIZIZ;
            Intrinsics.checkNotNullParameter(currentState, "currentState");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("battle_info", iGuestBattleInfo);
            jSONObject.put("current_state", currentState);
            c309420Bxp.LJIJJ("pause_battle_success", jSONObject);
            C0CB7.LJLJJL("pause_battle_success", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))));
            LiveTracingMonitor.EventModule eventModule = C308930Bx2.LIZ;
            long j = aLambdaS35S0100100_6.j1;
            String logId = c12m5.logId;
            Intrinsics.checkNotNullParameter(logId, "logId");
            JSONObject jSONObject2 = new JSONObject();
            C308930Bx2.LIZJ(iGuestBattleInfo, jSONObject2);
            C0CKT.LJJIFFI(LinkMonitorData.PauseGuestBattleRequest, C308930Bx2.LIZ, System.currentTimeMillis() - j, logId, jSONObject2, 96);
            String str = String.format("pauseGuestBattleApiSuccess, extra: %s", Arrays.copyOf(new Object[]{jSONObject2}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ALogger.d("GuestBattleFullLinkMonitor", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        Throwable e = (Throwable) obj;
        ALogger.e("[GuestBattle]GuestBattleWidget", "GuestBattle.Request.Pause.Failed", e);
        ExceptionUtils.handleException(((GuestBattleWidget) aLambdaS35S0100100_6.l0).context, e);
        C309420Bxp c309420Bxp = C309420Bxp.LIZ;
        Intrinsics.checkNotNull(e);
        String currentState = ((GuestBattleWidget) aLambdaS35S0100100_6.l0).vh().LIZIZ;
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pause failed ");
        sb.append(e);
        ALogger.e("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        C309420Bxp.LJIJ(e, jSONObject);
        jSONObject.put("current_state", currentState);
        c309420Bxp.LJIJJ("pause_battle_failed", jSONObject);
        C0CB7.LJLJJL("pause_battle_failed", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))));
        LiveTracingMonitor.EventModule eventModule = C308930Bx2.LIZ;
        IGuestBattleInfo iGuestBattleInfoUh = ((GuestBattleWidget) aLambdaS35S0100100_6.l0).uh();
        long j = aLambdaS35S0100100_6.j1;
        JSONObject jSONObject2 = new JSONObject();
        C308930Bx2.LIZJ(iGuestBattleInfoUh, jSONObject2);
        C0CKT.LIZ.LJJ(LinkMonitorData.PauseGuestBattleRequest, C308930Bx2.LIZ, System.currentTimeMillis() - j, e, jSONObject2, false);
        String str = String.format("pauseGuestBattleApiFailed, extra: %s", Arrays.copyOf(new Object[]{jSONObject2}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ALogger.d("GuestBattleFullLinkMonitor", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        IGuestBattleInfo iGuestBattleInfo;
        List<? extends IGuestBattleInfo.IBattleResult> arrayList;
        IGuestBattleInfoResponse iGuestBattleInfoResponse;
        IGuestBattleInfo battleInfo;
        C12M5 c12m5 = (C12M5) obj;
        FlexModel flexOriginInstance = null;
        if (c12m5 != null && (iGuestBattleInfoResponse = (IGuestBattleInfoResponse) c12m5.LIZJ) != null && (battleInfo = iGuestBattleInfoResponse.getBattleInfo()) != null) {
            flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(battleInfo);
        }
        if ((flexOriginInstance instanceof IGuestBattleInfo) && (iGuestBattleInfo = (IGuestBattleInfo) flexOriginInstance) != null) {
            iGuestBattleInfo.setSourceFrom("resume_msg");
            List<IGuestBattleInfo.IBattleResult> rawResults = iGuestBattleInfo.getRawResults();
            if (rawResults == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) rawResults)) == null) {
                arrayList = new ArrayList<>();
            }
            iGuestBattleInfo.setResults(arrayList);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resume guest battle success ");
            sb.append(iGuestBattleInfo);
            ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
            GuestBattleWidget guestBattleWidget = (GuestBattleWidget) aLambdaS35S0100100_6.l0;
            if (guestBattleWidget.isViewValid) {
                guestBattleWidget.n.LIZIZ(new C309200BxT(iGuestBattleInfo));
            }
            C309420Bxp c309420Bxp = C309420Bxp.LIZ;
            String currentState = ((GuestBattleWidget) aLambdaS35S0100100_6.l0).vh().LIZIZ;
            Intrinsics.checkNotNullParameter(currentState, "currentState");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("battle_info", iGuestBattleInfo);
            jSONObject.put("current_state", currentState);
            c309420Bxp.LJIJJ("resume_battle_success", jSONObject);
            C0CB7.LJLJJL("resume_battle_success", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))));
            LiveTracingMonitor.EventModule eventModule = C308930Bx2.LIZ;
            long j = aLambdaS35S0100100_6.j1;
            String logId = c12m5.logId;
            Intrinsics.checkNotNullParameter(logId, "logId");
            JSONObject jSONObject2 = new JSONObject();
            C308930Bx2.LIZJ(iGuestBattleInfo, jSONObject2);
            C0CKT.LJJIFFI(LinkMonitorData.ResumeGuestBattleRequest, C308930Bx2.LIZ, System.currentTimeMillis() - j, logId, jSONObject2, 96);
            String str = String.format("resumeGuestBattleApiSuccess, extra: %s", Arrays.copyOf(new Object[]{jSONObject2}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ALogger.d("GuestBattleFullLinkMonitor", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        Throwable e = (Throwable) obj;
        ALogger.e("[GuestBattle]GuestBattleWidget", "GuestBattle.Request.Resume.Failed", e);
        ExceptionUtils.handleException(((GuestBattleWidget) aLambdaS35S0100100_6.l0).context, e);
        C309420Bxp c309420Bxp = C309420Bxp.LIZ;
        Intrinsics.checkNotNull(e);
        String currentState = ((GuestBattleWidget) aLambdaS35S0100100_6.l0).vh().LIZIZ;
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resume failed ");
        sb.append(e);
        ALogger.e("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        C309420Bxp.LJIJ(e, jSONObject);
        jSONObject.put("current_state", currentState);
        c309420Bxp.LJIJJ("resume_battle_failed", jSONObject);
        C0CB7.LJLJJL("resume_battle_failed", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))));
        LiveTracingMonitor.EventModule eventModule = C308930Bx2.LIZ;
        IGuestBattleInfo iGuestBattleInfoUh = ((GuestBattleWidget) aLambdaS35S0100100_6.l0).uh();
        long j = aLambdaS35S0100100_6.j1;
        JSONObject jSONObject2 = new JSONObject();
        C308930Bx2.LIZJ(iGuestBattleInfoUh, jSONObject2);
        C0CKT.LIZ.LJJ(LinkMonitorData.ResumeGuestBattleRequest, C308930Bx2.LIZ, System.currentTimeMillis() - j, e, jSONObject2, false);
        String str = String.format("resumeGuestBattleApiFailed, extra: %s", Arrays.copyOf(new Object[]{jSONObject2}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ALogger.d("GuestBattleFullLinkMonitor", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        String token;
        Long lValueOf;
        long jLongValue;
        List<IAnchorLinkUserBridge> linkedUsers;
        String idString;
        IBaseUser user;
        C12M5 c12m5 = (C12M5) obj;
        ((PkGuestLinkManager) aLambdaS35S0100100_6.l0).g = false;
        List<IAnchorLinkUserBridge> linkedUsers2 = ((IJoinChannelResultBridge) c12m5.LIZJ).getLinkedUsers();
        String strLIZ = null;
        if (linkedUsers2 != null) {
            for (IAnchorLinkUserBridge iAnchorLinkUserBridge : linkedUsers2) {
                if (iAnchorLinkUserBridge != null && (user = iAnchorLinkUserBridge.getUser()) != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, C267220ASn.LJ())) {
                    C0C58.LJIIL().LJFF = iAnchorLinkUserBridge.getLinkMicIdStr();
                    C0COH.s2.getClass();
                    C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
                    if (c316640CMpLIZ != null) {
                        c316640CMpLIZ.dl1(iAnchorLinkUserBridge.getLinkMicIdStr());
                    }
                }
            }
        }
        C0C7H.LJIIJ().LJIILL(2);
        IJoinChannelResultBridge iJoinChannelResultBridge = (IJoinChannelResultBridge) c12m5.LIZJ;
        if (iJoinChannelResultBridge != null) {
            token = iJoinChannelResultBridge.getToken();
        } else {
            token = null;
        }
        IJoinChannelResultBridge iJoinChannelResultBridge2 = (IJoinChannelResultBridge) c12m5.LIZJ;
        if (iJoinChannelResultBridge2 != null) {
            lValueOf = Long.valueOf(iJoinChannelResultBridge2.getVersion());
        } else {
            lValueOf = null;
        }
        IJoinChannelResultBridge iJoinChannelResultBridge3 = (IJoinChannelResultBridge) c12m5.LIZJ;
        if (iJoinChannelResultBridge3 != null && (linkedUsers = iJoinChannelResultBridge3.getLinkedUsers()) != null) {
            strLIZ = C0AQ0.LIZ(linkedUsers);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS35S0100100_6.j1;
        JSONObject jSONObject = new JSONObject();
        if (token == null) {
            token = "";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "token", token);
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = -1;
        }
        BaseMonitor.LJIILIIL(jSONObject, "list_version", jLongValue);
        if (strLIZ != null) {
            BaseMonitor.LJIILJJIL(jSONObject, "list_data", strLIZ);
        }
        C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_join_channel", "", jSONObject, 0);
        Iterator<C0CMN> it = ((PkGuestLinkManager) aLambdaS35S0100100_6.l0).d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0CMN next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJJLIL(new C12M1(c12m5.LIZJ, c12m5.LIZLLL));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        InterfaceC1162304Zu interfaceC1162304ZuLJII;
        List<ILinkmicInteractItem> interactItems;
        Iterator<ILinkmicInteractItem> it;
        InterfaceC308310Bw2 interfaceC308310Bw2LinkRoomFightService;
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIIZ(j, response);
        List<ILinkmicInteractItem> interactItems2 = ((IInteractListResponse) response.LIZJ).getInteractItems();
        Long lValueOf = null;
        if (interactItems2 != null && (it = interactItems2.iterator()) != null) {
            while (it.hasNext()) {
                ILinkmicInteractItem next = it.next();
                if (next.getType() == 7 && ((interfaceC308310Bw2LinkRoomFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).linkRoomFightService()) == null || !interfaceC308310Bw2LinkRoomFightService.LLLZI())) {
                    it.remove();
                }
                if (next.getType() == 10 && !((Boolean) C0Q6W.LLIIII.getValue(null, C0Q6W.LIZ[107])).booleanValue()) {
                    it.remove();
                }
            }
        }
        if (((Boolean) C0Q6W.LLII.getValue(null, C0Q6W.LIZ[106])).booleanValue() && (interactItems = ((IInteractListResponse) response.LIZJ).getInteractItems()) != null && interactItems.size() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AudioTalkSettingFragment) aLambdaS35S0100100_6.l0).EV(), R.id.poa).setVisibility(8);
        } else {
            ((AudioTalkSettingFragment) aLambdaS35S0100100_6.l0).p = ((IInteractListResponse) response.LIZJ).getInteractItems();
            ((AudioTalkSettingFragment) aLambdaS35S0100100_6.l0).n = ((IInteractListResponse) response.LIZJ).getRoomModeItemList();
            AudioTalkSettingFragment audioTalkSettingFragment = (AudioTalkSettingFragment) aLambdaS35S0100100_6.l0;
            List<Long> playingList = ((IInteractListResponse) response.LIZJ).getPlayingList();
            Intrinsics.checkNotNullExpressionValue(playingList, "getPlayingList(...)");
            audioTalkSettingFragment.q = playingList;
            AudioTalkSettingFragment audioTalkSettingFragment2 = (AudioTalkSettingFragment) aLambdaS35S0100100_6.l0;
            List<Integer> curInteractType = ((IInteractListResponse) response.LIZJ).getCurInteractType();
            Intrinsics.checkNotNullExpressionValue(curInteractType, "getCurInteractType(...)");
            audioTalkSettingFragment2.o = curInteractType;
            AudioTalkSettingFragment audioTalkSettingFragment3 = (AudioTalkSettingFragment) aLambdaS35S0100100_6.l0;
            DataCenter dataCenter = audioTalkSettingFragment3.l;
            IRoom room = audioTalkSettingFragment3.getRoom();
            if (room != null) {
                lValueOf = Long.valueOf(room.getRoomId());
            }
            C0C62 c0c62LJIIIIZZ = C309360Bxj.LJIIIIZZ(lValueOf, dataCenter);
            if (c0c62LJIIIIZZ != null && (interfaceC1162304ZuLJII = c0c62LJIIIIZZ.LJII()) != null) {
                interfaceC1162304ZuLJII.setValue(((AudioTalkSettingFragment) aLambdaS35S0100100_6.l0).p);
            }
            AudioTalkSettingFragment audioTalkSettingFragment4 = (AudioTalkSettingFragment) aLambdaS35S0100100_6.l0;
            InterfaceC1162704Zy<List<Long>> interfaceC1162704ZyLJI = C309360Bxj.LJIIIIZZ(Long.valueOf(audioTalkSettingFragment4.getRoom().getRoomId()), audioTalkSettingFragment4.l).LJI();
            if (interfaceC1162704ZyLJI != null) {
                interfaceC1162704ZyLJI.setValue(((AudioTalkSettingFragment) aLambdaS35S0100100_6.l0).q);
            }
            AudioTalkSettingFragment audioTalkSettingFragment5 = (AudioTalkSettingFragment) aLambdaS35S0100100_6.l0;
            InterfaceC1162304Zu interfaceC1162304ZuLJIIL = C309360Bxj.LJIIIIZZ(Long.valueOf(audioTalkSettingFragment5.getRoom().getRoomId()), audioTalkSettingFragment5.l).LJIIL();
            if (interfaceC1162304ZuLJIIL != null) {
                interfaceC1162304ZuLJIIL.setValue(((AudioTalkSettingFragment) aLambdaS35S0100100_6.l0).n);
            }
            AudioTalkSettingFragment audioTalkSettingFragment6 = (AudioTalkSettingFragment) aLambdaS35S0100100_6.l0;
            InterfaceC1162704Zy<List<Integer>> interfaceC1162704ZyLJIIIIZZ = C309360Bxj.LJIIIIZZ(Long.valueOf(audioTalkSettingFragment6.getRoom().getRoomId()), audioTalkSettingFragment6.l).LJIIIIZZ();
            if (interfaceC1162704ZyLJIIIIZZ != null) {
                interfaceC1162704ZyLJIIIIZZ.setValue(((AudioTalkSettingFragment) aLambdaS35S0100100_6.l0).o);
            }
            ((AudioTalkSettingFragment) aLambdaS35S0100100_6.l0).UV(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        Iterator<ILinkmicInteractItem> it;
        Integer numValueOf;
        InterfaceC308310Bw2 interfaceC308310Bw2LinkRoomFightService;
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIIZ(j, c12m5);
        List<ILinkmicInteractItem> interactItems = ((IInteractListResponse) c12m5.LIZJ).getInteractItems();
        if (interactItems != null && (it = interactItems.iterator()) != null) {
            while (it.hasNext()) {
                ILinkmicInteractItem next = it.next();
                if (next.getType() != 7 || ((interfaceC308310Bw2LinkRoomFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).linkRoomFightService()) != null && interfaceC308310Bw2LinkRoomFightService.LLLZI())) {
                    if (next.getType() == 10 && !Intrinsics.areEqual(LIVE_MULTI_ORDER_SING_AUDIO.INSTANCE.getValue(), Boolean.TRUE)) {
                        it.remove();
                    }
                } else {
                    it.remove();
                }
                if (!LinkPanelUtilKt.LJIIJJI()) {
                    int[] CURRENT_VERSION_SUPPORT_TYPE = IInteractListResponse.CURRENT_VERSION_SUPPORT_TYPE;
                    Intrinsics.checkNotNullExpressionValue(CURRENT_VERSION_SUPPORT_TYPE, "CURRENT_VERSION_SUPPORT_TYPE");
                    if (ArraysKt___ArraysKt.contains(CURRENT_VERSION_SUPPORT_TYPE, next.getType()) || ((numValueOf = Integer.valueOf(next.getGameDataType())) != null && (numValueOf.intValue() == 2 || numValueOf.intValue() == 1))) {
                        if (next.getType() == 1 && !LinkPanelUtilKt.LJJIJIIJI()) {
                            it.remove();
                        }
                    } else {
                        it.remove();
                    }
                }
            }
        }
        List<ILinkmicInteractItem> interactItems2 = ((IInteractListResponse) c12m5.LIZJ).getInteractItems();
        if (interactItems2 != null && interactItems2.size() > 0) {
            ((SettingLynxContainerFragment) aLambdaS35S0100100_6.l0).q = ((IInteractListResponse) c12m5.LIZJ).getInteractItems();
            if (!LinkPanelUtilKt.LJIIJJI()) {
                SettingLynxContainerFragment settingLynxContainerFragment = (SettingLynxContainerFragment) aLambdaS35S0100100_6.l0;
                InterfaceC1162304Zu interfaceC1162304ZuLIZLLL = C309360Bxj.LJIIIIZZ(Long.valueOf(settingLynxContainerFragment.getRoom().getRoomId()), settingLynxContainerFragment.n).LIZLLL();
                if (interfaceC1162304ZuLIZLLL != null) {
                    interfaceC1162304ZuLIZLLL.setValue(((SettingLynxContainerFragment) aLambdaS35S0100100_6.l0).q);
                }
                SettingLynxContainerFragment settingLynxContainerFragment2 = (SettingLynxContainerFragment) aLambdaS35S0100100_6.l0;
                InterfaceC1162704Zy<List<Integer>> interfaceC1162704ZyLJJIII = C309360Bxj.LJIIIIZZ(Long.valueOf(settingLynxContainerFragment2.getRoom().getRoomId()), settingLynxContainerFragment2.n).LJJIII();
                if (interfaceC1162704ZyLJJIII != null) {
                    interfaceC1162704ZyLJJIII.setValue(((IInteractListResponse) c12m5.LIZJ).getCurInteractType());
                }
            } else {
                SettingLynxContainerFragment settingLynxContainerFragment3 = (SettingLynxContainerFragment) aLambdaS35S0100100_6.l0;
                InterfaceC1162304Zu interfaceC1162304ZuLJII = C309360Bxj.LJIIIIZZ(Long.valueOf(settingLynxContainerFragment3.getRoom().getRoomId()), settingLynxContainerFragment3.n).LJII();
                if (interfaceC1162304ZuLJII != null) {
                    interfaceC1162304ZuLJII.setValue(((SettingLynxContainerFragment) aLambdaS35S0100100_6.l0).q);
                }
                SettingLynxContainerFragment settingLynxContainerFragment4 = (SettingLynxContainerFragment) aLambdaS35S0100100_6.l0;
                InterfaceC1162704Zy<List<Long>> interfaceC1162704ZyLJI = C309360Bxj.LJIIIIZZ(Long.valueOf(settingLynxContainerFragment4.getRoom().getRoomId()), settingLynxContainerFragment4.n).LJI();
                if (interfaceC1162704ZyLJI != null) {
                    interfaceC1162704ZyLJI.setValue(((IInteractListResponse) c12m5.LIZJ).getPlayingList());
                }
                SettingLynxContainerFragment settingLynxContainerFragment5 = (SettingLynxContainerFragment) aLambdaS35S0100100_6.l0;
                InterfaceC1162704Zy<List<C261320A5v>> interfaceC1162704ZyLJIIL = C309360Bxj.LJIIIIZZ(Long.valueOf(settingLynxContainerFragment5.getRoom().getRoomId()), settingLynxContainerFragment5.n).LJIIL();
                if (interfaceC1162704ZyLJIIL != null) {
                    interfaceC1162704ZyLJIIL.setValue(((IInteractListResponse) c12m5.LIZJ).getRoomModeItemList());
                }
                SettingLynxContainerFragment settingLynxContainerFragment6 = (SettingLynxContainerFragment) aLambdaS35S0100100_6.l0;
                InterfaceC1162704Zy<List<Integer>> interfaceC1162704ZyLJIIIIZZ = C309360Bxj.LJIIIIZZ(Long.valueOf(settingLynxContainerFragment6.getRoom().getRoomId()), settingLynxContainerFragment6.n).LJIIIIZZ();
                if (interfaceC1162704ZyLJIIIIZZ != null) {
                    interfaceC1162704ZyLJIIIIZZ.setValue(((IInteractListResponse) c12m5.LIZJ).getCurInteractType());
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        InterfaceC1162304Zu interfaceC1162304ZuLIZLLL;
        Iterator<ILinkmicInteractItem> it;
        InterfaceC308310Bw2 interfaceC308310Bw2LinkRoomFightService;
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIIZ(j, response);
        List<ILinkmicInteractItem> interactItems = ((IInteractListResponse) response.LIZJ).getInteractItems();
        Long lValueOf = null;
        if (interactItems != null && (it = interactItems.iterator()) != null) {
            while (it.hasNext()) {
                ILinkmicInteractItem next = it.next();
                int[] CURRENT_VERSION_SUPPORT_TYPE = IInteractListResponse.CURRENT_VERSION_SUPPORT_TYPE;
                Intrinsics.checkNotNullExpressionValue(CURRENT_VERSION_SUPPORT_TYPE, "CURRENT_VERSION_SUPPORT_TYPE");
                if (!ArraysKt___ArraysKt.contains(CURRENT_VERSION_SUPPORT_TYPE, next.getType())) {
                    Integer numValueOf = Integer.valueOf(next.getGameDataType());
                    SimpleDateFormat simpleDateFormat = LinkPanelUtilKt.LIZ;
                    if (numValueOf == null || (numValueOf.intValue() != 2 && numValueOf.intValue() != 1)) {
                        it.remove();
                    }
                }
                if (next.getType() == 1 && !LinkPanelUtilKt.LJJIJIIJI()) {
                    it.remove();
                } else if (next.getType() != 7 || ((interfaceC308310Bw2LinkRoomFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).linkRoomFightService()) != null && interfaceC308310Bw2LinkRoomFightService.LLLZI())) {
                    if (next.getType() == 10 && !((Boolean) C0Q6W.LLIIII.getValue(null, C0Q6W.LIZ[107])).booleanValue()) {
                        it.remove();
                    }
                } else {
                    it.remove();
                }
            }
        }
        ((VideoTalkSettingFragment) aLambdaS35S0100100_6.l0).s = ((IInteractListResponse) response.LIZJ).getInteractItems();
        VideoTalkSettingFragment videoTalkSettingFragment = (VideoTalkSettingFragment) aLambdaS35S0100100_6.l0;
        List<Integer> curInteractType = ((IInteractListResponse) response.LIZJ).getCurInteractType();
        Intrinsics.checkNotNullExpressionValue(curInteractType, "getCurInteractType(...)");
        videoTalkSettingFragment.f5897t = curInteractType;
        VideoTalkSettingFragment videoTalkSettingFragment2 = (VideoTalkSettingFragment) aLambdaS35S0100100_6.l0;
        DataCenter dataCenter = videoTalkSettingFragment2.n;
        IRoom room = videoTalkSettingFragment2.getRoom();
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        }
        C0C62 c0c62LJIIIIZZ = C309360Bxj.LJIIIIZZ(lValueOf, dataCenter);
        if (c0c62LJIIIIZZ != null && (interfaceC1162304ZuLIZLLL = c0c62LJIIIIZZ.LIZLLL()) != null) {
            interfaceC1162304ZuLIZLLL.setValue(((VideoTalkSettingFragment) aLambdaS35S0100100_6.l0).s);
        }
        VideoTalkSettingFragment videoTalkSettingFragment3 = (VideoTalkSettingFragment) aLambdaS35S0100100_6.l0;
        InterfaceC1162704Zy<List<Integer>> interfaceC1162704ZyLJJIII = C309360Bxj.LJIIIIZZ(Long.valueOf(videoTalkSettingFragment3.getRoom().getRoomId()), videoTalkSettingFragment3.n).LJJIII();
        if (interfaceC1162704ZyLJJIII != null) {
            interfaceC1162704ZyLJJIII.setValue(((VideoTalkSettingFragment) aLambdaS35S0100100_6.l0).f5897t);
        }
        ((VideoTalkSettingFragment) aLambdaS35S0100100_6.l0).YV();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) {
        String str;
        ILinkmicAudienceSettingResponse iLinkmicAudienceSettingResponse;
        List<ILinkmicAudienceSetting> settings;
        Integer linkmicAudienceSettingValue;
        String string;
        C12M5 c12m5 = (C12M5) obj;
        C0PRG c0prg = C0PRG.LIZIZ;
        LinkMonitorData linkMonitorData = LinkMonitorData.ApiGetAudienceSettings;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS35S0100100_6.j1;
        if (c12m5 == null || (str = c12m5.logId) == null) {
            str = "";
        }
        c0prg.LJIIJ(linkMonitorData, jCurrentTimeMillis, str, new JSONObject());
        if (c12m5 != null && (iLinkmicAudienceSettingResponse = (ILinkmicAudienceSettingResponse) c12m5.LIZJ) != null && (settings = iLinkmicAudienceSettingResponse.getSettings()) != null) {
            KtvGroupViewModel ktvGroupViewModel = (KtvGroupViewModel) aLambdaS35S0100100_6.l0;
            for (ILinkmicAudienceSetting iLinkmicAudienceSetting : settings) {
                Integer key = iLinkmicAudienceSetting.getKey();
                int iOrdinal = LinkmicAudienceSetting.LinkmicAudienceSettingKey.ENABLE_DELEGATED_TO_FRIENDS.ordinal();
                if (key != null && key.intValue() == iOrdinal) {
                    ILinkmicAudienceSettingValue value = iLinkmicAudienceSetting.getValue();
                    if (value != null) {
                        linkmicAudienceSettingValue = value.getLinkmicAudienceSettingValue();
                    } else {
                        linkmicAudienceSettingValue = null;
                    }
                    ktvGroupViewModel.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setting:");
                    sb.append(linkmicAudienceSettingValue);
                    ALogger.i("KtvGroupViewModel", StringBuilderCache.release(sb));
                    int iOrdinal2 = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_DELEGATED_TO_EVERYONE.ordinal();
                    if (linkmicAudienceSettingValue != null && linkmicAudienceSettingValue.intValue() == iOrdinal2) {
                        Lazy lazy = KtvUtilsKt.LIZ;
                        string = C442650HHg.LIZ().getString(R.string.__res_0x7f119a58);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    } else {
                        int iOrdinal3 = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.ordinal();
                        if (linkmicAudienceSettingValue != null && linkmicAudienceSettingValue.intValue() == iOrdinal3) {
                            Lazy lazy2 = KtvUtilsKt.LIZ;
                            string = C442650HHg.LIZ().getString(R.string.__res_0x7f119a5a);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else {
                            int iOrdinal4 = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.ordinal();
                            if (linkmicAudienceSettingValue == null || linkmicAudienceSettingValue.intValue() != iOrdinal4) {
                                int iOrdinal5 = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_UNSET.ordinal();
                                if (linkmicAudienceSettingValue == null || linkmicAudienceSettingValue.intValue() != iOrdinal5) {
                                }
                            }
                            Lazy lazy3 = KtvUtilsKt.LIZ;
                            string = C442650HHg.LIZ().getString(R.string.__res_0x7f119a59);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
                    }
                    NextLiveData<SpannableString> nextLiveData = ktvGroupViewModel.f;
                    SpannableString spannableString = new SpannableString(string);
                    int length = string.length() - 16;
                    int length2 = string.length() - 3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(-1), length, length2, 18);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(C1621630sBy.LIZJ(14.0f)), length, length2, 18);
                    nextLiveData.setValue(spannableString);
                }
            }
        } else {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getAudienceSettings null");
            sb2.append(", invoke class :");
            sb2.append(KtvGroupViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS35S0100100_6 aLambdaS35S0100100_6, Object obj) throws JSONException {
        String token;
        Long lValueOf;
        String strLJJLI;
        String token2;
        Long lValueOf2;
        String strLJJLI2;
        List<IAnchorLinkUserBridge> linkedUsers;
        List<IAnchorLinkUserBridge> linkedUsers2;
        List<IAnchorLinkUserBridge> linkedUsers3;
        String idString;
        IBaseUser user;
        IJoinChannelResultBridge iJoinChannelResultBridge;
        List<IAnchorLinkUserBridge> linkedUsers4;
        String idString2;
        IBaseUser user2;
        InterfaceC1162304Zu interfaceC1162304Zu;
        FlexModel flexOriginInstance;
        IJoinChannelResultBridge iJoinChannelResultBridge2;
        List<IAnchorLinkUserBridge> linkedUsers5;
        IBaseUser user3;
        String idString3;
        String currentUserIdStr;
        IImageModel avatarThumb;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        C12M5<IJoinChannelResultBridge> c12m5 = (C12M5) obj;
        ((GuestLinkManager) aLambdaS35S0100100_6.l0).f = false;
        C297730Bey.h.getClass();
        C297730Bey c297730BeyLIZ = C0BZ6.LIZ();
        String prompt = null;
        if (c297730BeyLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c297730BeyLIZ.e.LIZ(c297730BeyLIZ, C297730Bey.i[3])) != null) {
            GuestLinkManager guestLinkManager = (GuestLinkManager) aLambdaS35S0100100_6.l0;
            Intrinsics.checkNotNull(c12m5);
            C12M5 c12m5CastTo = NetworkHelperKt.castTo(c12m5, IJoinChannelResultBridge.class);
            guestLinkManager.getClass();
            if (c12m5CastTo != null && (iJoinChannelResultBridge2 = (IJoinChannelResultBridge) c12m5CastTo.LIZJ) != null && (linkedUsers5 = iJoinChannelResultBridge2.getLinkedUsers()) != null) {
                flexOriginInstance = null;
                for (IAnchorLinkUserBridge iAnchorLinkUserBridge : linkedUsers5) {
                    if (iAnchorLinkUserBridge != null && (user3 = iAnchorLinkUserBridge.getUser()) != null && user3.isAnonymous()) {
                        IBaseUser user4 = iAnchorLinkUserBridge.getUser();
                        if (user4 != null) {
                            idString3 = user4.getIdString();
                        } else {
                            idString3 = null;
                        }
                        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
                        } else {
                            currentUserIdStr = null;
                        }
                        if (Intrinsics.areEqual(idString3, currentUserIdStr)) {
                            IBaseUser user5 = iAnchorLinkUserBridge.getUser();
                            if (user5 != null) {
                                avatarThumb = user5.getAvatarThumb();
                            } else {
                                avatarThumb = null;
                            }
                            flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(avatarThumb);
                        }
                    }
                }
            } else {
                flexOriginInstance = null;
            }
            interfaceC1162304Zu.setValue(flexOriginInstance);
        }
        if (c12m5 != null && (iJoinChannelResultBridge = c12m5.LIZJ) != null && iJoinChannelResultBridge.getApplyType() == LinkApplyType.PREPARE_APPLY.getValue()) {
            IJoinChannelResultBridge iJoinChannelResultBridge3 = c12m5.LIZJ;
            if (iJoinChannelResultBridge3 != null && (linkedUsers4 = iJoinChannelResultBridge3.getLinkedUsers()) != null) {
                for (IAnchorLinkUserBridge iAnchorLinkUserBridge2 : linkedUsers4) {
                    if (iAnchorLinkUserBridge2 != null && (user2 = iAnchorLinkUserBridge2.getUser()) != null) {
                        idString2 = user2.getIdString();
                    } else {
                        idString2 = null;
                    }
                    String strLJJJJZI = C309430Bxq.LJJJJZI();
                    strLJJJJZI.toString();
                    if (Intrinsics.areEqual(idString2, strLJJJJZI)) {
                        C0C58.LJIIL().LJFF = iAnchorLinkUserBridge2.getLinkMicIdStr();
                    }
                }
            }
            C311320C2d.q.getClass();
            C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
            if (c311320C2dLIZ != null) {
                c311320C2dLIZ.ll1(VideoShowMode.AUDIO);
            }
        }
        IJoinChannelResultBridge iJoinChannelResultBridge4 = c12m5.LIZJ;
        if (iJoinChannelResultBridge4 != null && (linkedUsers3 = iJoinChannelResultBridge4.getLinkedUsers()) != null) {
            GuestLinkManager guestLinkManager2 = (GuestLinkManager) aLambdaS35S0100100_6.l0;
            for (IAnchorLinkUserBridge iAnchorLinkUserBridge3 : linkedUsers3) {
                if (iAnchorLinkUserBridge3 != null && (user = iAnchorLinkUserBridge3.getUser()) != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                String strLJJJJZI2 = C309430Bxq.LJJJJZI();
                strLJJJJZI2.toString();
                if (Intrinsics.areEqual(idString, strLJJJJZI2)) {
                    guestLinkManager2.b.setInteractId(iAnchorLinkUserBridge3.getLinkMicIdStr());
                }
            }
        }
        C0C7H.LJIIJ().LJIILL(2);
        IJoinChannelResultBridge iJoinChannelResultBridge5 = c12m5.LIZJ;
        if (iJoinChannelResultBridge5 != null) {
            token = iJoinChannelResultBridge5.getToken();
        } else {
            token = null;
        }
        IJoinChannelResultBridge iJoinChannelResultBridge6 = c12m5.LIZJ;
        if (iJoinChannelResultBridge6 != null) {
            lValueOf = Long.valueOf(iJoinChannelResultBridge6.getVersion());
        } else {
            lValueOf = null;
        }
        IJoinChannelResultBridge iJoinChannelResultBridge7 = c12m5.LIZJ;
        if (iJoinChannelResultBridge7 != null && (linkedUsers2 = iJoinChannelResultBridge7.getLinkedUsers()) != null) {
            strLJJLI = C309430Bxq.LJJLI(linkedUsers2);
        } else {
            strLJJLI = null;
        }
        InteractLinkFullLinkMonitor.LJIILLIIL(System.currentTimeMillis() - aLambdaS35S0100100_6.j1, lValueOf, token, strLJJLI, c12m5.logId);
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS35S0100100_6.j1;
        IJoinChannelResultBridge iJoinChannelResultBridge8 = c12m5.LIZJ;
        if (iJoinChannelResultBridge8 != null) {
            token2 = iJoinChannelResultBridge8.getToken();
        } else {
            token2 = null;
        }
        IJoinChannelResultBridge iJoinChannelResultBridge9 = c12m5.LIZJ;
        if (iJoinChannelResultBridge9 != null) {
            lValueOf2 = Long.valueOf(iJoinChannelResultBridge9.getVersion());
        } else {
            lValueOf2 = null;
        }
        IJoinChannelResultBridge iJoinChannelResultBridge10 = c12m5.LIZJ;
        if (iJoinChannelResultBridge10 != null && (linkedUsers = iJoinChannelResultBridge10.getLinkedUsers()) != null) {
            strLJJLI2 = C309430Bxq.LJJLI(linkedUsers);
        } else {
            strLJJLI2 = null;
        }
        C0CB7.LJJII(jCurrentTimeMillis, token2, lValueOf2, strLJJLI2);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        Intrinsics.checkNotNull(c12m5);
        long j = aLambdaS35S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJJJL(j, c12m5);
        Iterator<C0C9D> it = ((GuestLinkManager) aLambdaS35S0100100_6.l0).e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0C9D next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJJLIL(c12m5);
        }
        IJoinChannelResultBridge iJoinChannelResultBridge11 = c12m5.LIZJ;
        if (iJoinChannelResultBridge11 != null) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUa = C309360Bxj.LJIIJ().Ua();
            if (interfaceC1162204ZtUa != null && !interfaceC1162204ZtUa.getValue().booleanValue()) {
                IJoinChannelResult iJoinChannelResult = (IJoinChannelResult) iJoinChannelResultBridge11.castToOrNull(IJoinChannelResult.class);
                if (iJoinChannelResult != null) {
                    prompt = iJoinChannelResult.getPromptWithEarphone();
                }
                ToastUtil.centerToast(prompt);
            } else {
                IJoinChannelResult iJoinChannelResult2 = (IJoinChannelResult) iJoinChannelResultBridge11.castToOrNull(IJoinChannelResult.class);
                if (iJoinChannelResult2 != null) {
                    prompt = iJoinChannelResult2.getPrompt();
                }
                ToastUtil.centerToast(prompt);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, BaseTalkInviteListWidgetPresenter baseTalkInviteListWidgetPresenter, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = baseTalkInviteListWidgetPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, PkAudienceApplyListPresenter pkAudienceApplyListPresenter, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = pkAudienceApplyListPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, InterfaceC299670Bi6 interfaceC299670Bi6, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = interfaceC299670Bi6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, InteractAudienceApplyPresenter interactAudienceApplyPresenter, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = interactAudienceApplyPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, BaseTalkInviteListPresenter baseTalkInviteListPresenter, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = baseTalkInviteListPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, InterfaceC299570Bhw interfaceC299570Bhw, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = interfaceC299570Bhw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, PkGuestLinkManager pkGuestLinkManager, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = pkGuestLinkManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0100100_6(long j, C294740Ba9 c294740Ba9, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = c294740Ba9;
    }
}
