package kotlin.jvm.internal;

import X.AbstractC283120AwV;
import X.AbstractC316930CNs;
import X.C04NE;
import X.C04O4;
import X.C04O6;
import X.C0BAJ;
import X.C0BC0;
import X.C0BTH;
import X.C0CAZ;
import X.C0CFI;
import X.C0CID;
import X.C0CIE;
import X.C0CIO;
import X.C0CJV;
import X.C0CJX;
import X.C0E5W;
import X.C1161304Zk;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1713006gX;
import X.C20804016Mh;
import X.C2359291HGy;
import X.C267220ASn;
import X.C271530Ado;
import X.C271670Ae2;
import X.C271890AeO;
import X.C272170Aeq;
import X.C272640Afb;
import X.C273340Agj;
import X.C273960Ahj;
import X.C274100Ahx;
import X.C274600Ail;
import X.C274670Ais;
import X.C274690Aiu;
import X.C274760Aj1;
import X.C274780Aj3;
import X.C276330AlY;
import X.C279220AqD;
import X.C279790Ar8;
import X.C282860Aw5;
import X.C292240BQt;
import X.C294060BXt;
import X.C295180Bar;
import X.C297250BeC;
import X.C297790Bf4;
import X.C302670Bmw;
import X.C305070Bqo;
import X.C307320BuR;
import X.C309270Bxa;
import X.C313120C9b;
import X.C313200C9j;
import X.C317090COi;
import X.C644420P9h;
import X.C654320Pel;
import X.C917970Zt2;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1418980mv7;
import X.InterfaceC272480AfL;
import X.InterfaceC272500AfN;
import X.InterfaceC272860Afx;
import X.InterfaceC272870Afy;
import X.InterfaceC275220Ajl;
import X.InterfaceC279540Aqj;
import X.InterfaceC295530BbQ;
import X.InterfaceC299520Bhr;
import X.InterfaceC299630Bi2;
import X.InterfaceC299640Bi3;
import X.InterfaceC299690Bi8;
import X.InterfaceC299710BiA;
import X.InterfaceC312730C7o;
import X.InterfaceC313390CAc;
import X.InterfaceC315710CJa;
import Y.AConsumerS109S0100000_22;
import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import android.app.Dialog;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.widget.LiveSettingOGCActivityDeclareWidget;
import com.bytedance.android.live.browser.GsonMap;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.core.feed.RealtimeFeatureApi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongWidget;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.linkpanel.viewholder.LinkPanelGuestViewHolder;
import com.bytedance.android.live.liveinteract.linkpanel.vm.VideoRoomAudiencePreApplyViewModel;
import com.bytedance.android.live.liveinteract.linkpanel.widget.LinkInviteListWidget;
import com.bytedance.android.live.liveinteract.manager.MultiLinkGuestManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomAnchorWidget;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomGuestWidget;
import com.bytedance.android.live.liveinteract.voicechat.match.view.ChatMatchDialog;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.livelink.guestlink.GuestLinkService;
import com.bytedance.android.live.livelink.guestlink.pipeline.GuestLinkPipeLineManager;
import com.bytedance.android.live.livepkaudience.PkAudienceLinkServiceImp;
import com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceInviteListFragment;
import com.bytedance.android.live.livepkaudience.seat.PkDynamicEmojiTask;
import com.bytedance.android.live.livepkaudience.seat.SeatAnimTaskState;
import com.bytedance.android.live.livepkaudience.vm.PkAudiencePreApplyViewModel;
import com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomAnchorWidget;
import com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomGuestWidget;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostSocial;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdk.chatroom.model.IFastMatchData;
import com.bytedance.android.livesdk.chatroom.multitask.LiveInnerIndependentManager;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.session.SessionContainerContextInitBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.session.virtual.business.SessionRoomConnectionBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.session.virtual.business.VirtualContainerInitBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.ai.LiveSessionAiBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.basecomponents.session.CommonComponentsBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.community.innerfeed.SessionCheckLiveBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.community.slidetip.session.LiveRoomSlideTipsBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.network.NetworkComponentsBusiness;
import com.bytedance.android.livesdk.chatroom.utils.LiveInnerFeedHelper;
import com.bytedance.android.livesdk.chatroom.view.NoPaddingTextView;
import com.bytedance.android.livesdk.config.LIVE_END_PAGE_DISABLE_SCREEN_ON;
import com.bytedance.android.livesdk.drawer.drawerlynx.LiveDrawerLynxCard;
import com.bytedance.android.livesdk.ktvimpl.base.util.FragmentManagerHelper;
import com.bytedance.android.livesdk.ktvimpl.feed.KtvRoomFeedContainer;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdk.performance.LiveRoomNumberCounter;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.user.UnFollowWithVerifyParams;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.widget.LiveSwipeRefreshLayout;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.brightness.ILiveBrightnessService;
import com.bytedance.android.livesdkapi.depend.message.IMicrophoneItem;
import com.bytedance.android.livesdkapi.depend.message.IOrderSingInfoV2;
import com.bytedance.android.livesdkapi.depend.message.IUserMicrophoneItem;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import com.bytedance.android.shopping.sku.inner.controller.SkuYataRecyclerBottomSheetController;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.miniapp.views.anchor.CenterLoadingDialog;
import com.ss.android.ugc.aweme.social.relation.HorizontalGestureFixRecyclerView;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS531S0200000_6 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(C1161304Zk c1161304Zk, SessionCheckLiveBusiness sessionCheckLiveBusiness, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1161304Zk;
        this.l1 = sessionCheckLiveBusiness;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(C1161304Zk c1161304Zk, LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1161304Zk;
        this.l1 = liveRoomSlideTipsBusiness;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(InterfaceC272870Afy interfaceC272870Afy, InterfaceC279540Aqj interfaceC279540Aqj, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC272870Afy;
        this.l0 = interfaceC279540Aqj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(AbstractC283120AwV abstractC283120AwV, C309270Bxa c309270Bxa, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC283120AwV;
        this.l1 = c309270Bxa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS531S0200000_6(C0BAJ c0baj, C0BAJ c0baj2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c0baj;
        this.l0 = c0baj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(C292240BQt c292240BQt, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = c292240BQt;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS531S0200000_6(C305070Bqo c305070Bqo, C305070Bqo c305070Bqo2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c305070Bqo;
        this.l0 = c305070Bqo2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(C307320BuR c307320BuR, ILinkPlayerInfoBridge iLinkPlayerInfoBridge, int i) {
        super(0);
        this.$t = i;
        this.l1 = c307320BuR;
        this.l0 = iLinkPlayerInfoBridge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(C0CJV c0cjv, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0cjv;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(ClipboardManager clipboardManager, CharSequence charSequence, int i) {
        super(0);
        this.$t = i;
        this.l1 = clipboardManager;
        this.l0 = charSequence;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(android.text.ClipboardManager clipboardManager, CharSequence charSequence, int i) {
        super(0);
        this.$t = i;
        this.l1 = clipboardManager;
        this.l0 = charSequence;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(LiveSettingOGCActivityDeclareWidget liveSettingOGCActivityDeclareWidget, RoomCreateInfo roomCreateInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveSettingOGCActivityDeclareWidget;
        this.l0 = roomCreateInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(InteractiveSongWidget interactiveSongWidget, IOrderSingInfoV2 iOrderSingInfoV2, int i) {
        super(0);
        this.$t = i;
        this.l1 = interactiveSongWidget;
        this.l0 = iOrderSingInfoV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(LinkPanelGuestViewHolder linkPanelGuestViewHolder, ILinkPlayerInfoBridge iLinkPlayerInfoBridge, int i) {
        super(0);
        this.$t = i;
        this.l1 = linkPanelGuestViewHolder;
        this.l0 = iLinkPlayerInfoBridge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(VideoRoomAudiencePreApplyViewModel videoRoomAudiencePreApplyViewModel, IRoom iRoom, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoRoomAudiencePreApplyViewModel;
        this.l0 = iRoom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(LinkInviteListWidget linkInviteListWidget, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = linkInviteListWidget;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(MultiLinkVoiceBaseGuestLinkWidget multiLinkVoiceBaseGuestLinkWidget, ILinkMicMessageBridge iLinkMicMessageBridge, int i) {
        super(0);
        this.$t = i;
        this.l1 = multiLinkVoiceBaseGuestLinkWidget;
        this.l0 = iLinkMicMessageBridge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(MultiLinkVideoTalkRoomAnchorWidget multiLinkVideoTalkRoomAnchorWidget, IBaseUser iBaseUser, int i) {
        super(0);
        this.$t = i;
        this.l1 = multiLinkVideoTalkRoomAnchorWidget;
        this.l0 = iBaseUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget, IBaseUser iBaseUser, int i) {
        super(0);
        this.$t = i;
        this.l1 = multiLinkVideoTalkRoomGuestWidget;
        this.l0 = iBaseUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget, ILinkMicMessageBridge iLinkMicMessageBridge, int i) {
        super(0);
        this.$t = i;
        this.l1 = multiLinkVideoTalkRoomGuestWidget;
        this.l0 = iLinkMicMessageBridge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget, Runnable runnable, int i) {
        super(0);
        this.$t = i;
        this.l1 = multiLinkVideoTalkRoomGuestWidget;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(ChatMatchDialog chatMatchDialog, IFastMatchData iFastMatchData, int i) {
        super(0);
        this.$t = i;
        this.l1 = chatMatchDialog;
        this.l0 = iFastMatchData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(ChatMatchViewModel chatMatchViewModel, ChatMatchDialog chatMatchDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = chatMatchViewModel;
        this.l1 = chatMatchDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(ChatMatchViewModel chatMatchViewModel, IRoom iRoom, int i) {
        super(0);
        this.$t = i;
        this.l1 = chatMatchViewModel;
        this.l0 = iRoom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(PkAudienceLinkServiceImp pkAudienceLinkServiceImp, C297790Bf4 c297790Bf4, int i) {
        super(0);
        this.$t = i;
        this.l1 = pkAudienceLinkServiceImp;
        this.l0 = c297790Bf4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(BasePkAudienceInviteListFragment basePkAudienceInviteListFragment, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = basePkAudienceInviteListFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(PkDynamicEmojiTask pkDynamicEmojiTask, C317090COi c317090COi, int i) {
        super(0);
        this.$t = i;
        this.l1 = pkDynamicEmojiTask;
        this.l0 = c317090COi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(PkAudiencePreApplyViewModel pkAudiencePreApplyViewModel, Room room, int i) {
        super(0);
        this.$t = i;
        this.l1 = pkAudiencePreApplyViewModel;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS531S0200000_6(SessionRoomConnectionBusiness sessionRoomConnectionBusiness, SessionRoomConnectionBusiness sessionRoomConnectionBusiness2, List<C0BC0<C1161304Zk, ?>> list) {
        super(0);
        this.$t = list;
        this.l1 = sessionRoomConnectionBusiness;
        this.l0 = sessionRoomConnectionBusiness2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(LiveSessionAiBusiness liveSessionAiBusiness, C1161304Zk c1161304Zk, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveSessionAiBusiness;
        this.l0 = c1161304Zk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(CommonComponentsBusiness commonComponentsBusiness, C1161304Zk c1161304Zk, int i) {
        super(0);
        this.$t = i;
        this.l1 = commonComponentsBusiness;
        this.l0 = c1161304Zk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(KVData kVData, MultiLinkVoiceChatRoomAnchorWidget multiLinkVoiceChatRoomAnchorWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = kVData;
        this.l1 = multiLinkVoiceChatRoomAnchorWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(KVData kVData, MultiLinkVoiceChatRoomGuestWidget multiLinkVoiceChatRoomGuestWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = kVData;
        this.l1 = multiLinkVoiceChatRoomGuestWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS531S0200000_6(AccountOverseasEmailInputEmailContainerFragment accountOverseasEmailInputEmailContainerFragment, AccountOverseasEmailInputEmailContainerFragment accountOverseasEmailInputEmailContainerFragment2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = accountOverseasEmailInputEmailContainerFragment;
        this.l0 = accountOverseasEmailInputEmailContainerFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS531S0200000_6(BaseSmsLoginInputPhoneLogic baseSmsLoginInputPhoneLogic, BaseSmsLoginInputPhoneLogic baseSmsLoginInputPhoneLogic2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = baseSmsLoginInputPhoneLogic;
        this.l0 = baseSmsLoginInputPhoneLogic2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(HorizontalGestureFixRecyclerView horizontalGestureFixRecyclerView, MotionEvent motionEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = horizontalGestureFixRecyclerView;
        this.l0 = motionEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(Runnable runnable, MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = runnable;
        this.l1 = multiLinkVideoTalkRoomGuestWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(Throwable th, MultiLinkGuestManager multiLinkGuestManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = th;
        this.l1 = multiLinkGuestManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS531S0200000_6(List list, List<C0BC0<C1161304Zk, ?>> list2, C1161304Zk c1161304Zk) {
        super(0);
        this.$t = c1161304Zk;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS531S0200000_6(List list, List<C0BC0<C1161304Zk, ?>> list2, SessionContainerContextInitBusiness sessionContainerContextInitBusiness) {
        super(0);
        this.$t = sessionContainerContextInitBusiness;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS531S0200000_6(List list, List<C0BC0<C1161304Zk, ?>> list2, VirtualContainerInitBusiness virtualContainerInitBusiness) {
        super(0);
        this.$t = virtualContainerInitBusiness;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS531S0200000_6(Ref.ObjectRef objectRef, Ref.ObjectRef<Dialog> objectRef2, Activity activity) {
        super(0);
        this.$t = activity;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS531S0200000_6(Ref.ObjectRef objectRef, Ref.ObjectRef<DuxBasicPanel> objectRef2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS531S0200000_6(JSONObject jSONObject, JSONObject jSONObject2, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l0 = jSONObject;
        this.l1 = jSONObject2;
    }

    public static void com_bytedance_bpea_entry_api_clipboard_ClipboardEntry$Companion$setText$1_1426403943_android_content_ClipboardManager_setText$0(ClipboardManager clipboardManager, CharSequence charSequence) {
        if (HeliosOptimize.shouldSkip(101808, clipboardManager)) {
            clipboardManager.setText(charSequence);
            return;
        }
        Object[] objArr = {charSequence};
        if (HeliosOptimize.shouldSkip(101808, clipboardManager, objArr)) {
            clipboardManager.setText(charSequence);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/CharSequence;)V");
        extraInfo.setHashTokenValue(1426403943);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(101808, "android/content/ClipboardManager", "setText", clipboardManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        clipboardManager.setText(charSequence);
    }

    public static void com_bytedance_bpea_entry_api_clipboard_ClipboardEntry$Companion$setText$2_1426403944_android_text_ClipboardManager_setText$1(android.text.ClipboardManager clipboardManager, CharSequence charSequence) {
        if (HeliosOptimize.shouldSkip(101812, clipboardManager)) {
            clipboardManager.setText(charSequence);
            return;
        }
        Object[] objArr = {charSequence};
        if (HeliosOptimize.shouldSkip(101812, clipboardManager, objArr)) {
            clipboardManager.setText(charSequence);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/CharSequence;)V");
        extraInfo.setHashTokenValue(1426403944);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(101812, "android/text/ClipboardManager", "setText", clipboardManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        clipboardManager.setText(charSequence);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ((LiveSettingOGCActivityDeclareWidget) aLambdaS531S0200000_6.l1).uh((RoomCreateInfo) aLambdaS531S0200000_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ((ChatMatchDialog) aLambdaS531S0200000_6.l1).updateMatchedStyleV2((IFastMatchData) aLambdaS531S0200000_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ((ChatMatchViewModel) aLambdaS531S0200000_6.l1).bl1((IRoom) aLambdaS531S0200000_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        return new C644420P9h((Context) aLambdaS531S0200000_6.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ((PkAudienceLinkServiceImp) aLambdaS531S0200000_6.l1).infoCenterCallbacks.remove((C297790Bf4) aLambdaS531S0200000_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ((PkAudiencePreApplyViewModel) aLambdaS531S0200000_6.l1).al1((Room) aLambdaS531S0200000_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        return new C279790Ar8((InterfaceC272870Afy) aLambdaS531S0200000_6.l1, (InterfaceC279540Aqj) aLambdaS531S0200000_6.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ((VideoRoomAudiencePreApplyViewModel) aLambdaS531S0200000_6.l1).bl1((IRoom) aLambdaS531S0200000_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        com_bytedance_bpea_entry_api_clipboard_ClipboardEntry$Companion$setText$1_1426403943_android_content_ClipboardManager_setText$0((ClipboardManager) aLambdaS531S0200000_6.l1, (CharSequence) aLambdaS531S0200000_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        com_bytedance_bpea_entry_api_clipboard_ClipboardEntry$Companion$setText$2_1426403944_android_text_ClipboardManager_setText$1((android.text.ClipboardManager) aLambdaS531S0200000_6.l1, (CharSequence) aLambdaS531S0200000_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ((LinkInviteListWidget) aLambdaS531S0200000_6.l1).zh((View) aLambdaS531S0200000_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        HybridCard hybridCard = (HybridCard) aLambdaS531S0200000_6.l0;
        Map<String, ? extends Object> mapEmptyMap = (Map) aLambdaS531S0200000_6.l1;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        hybridCard.load(null, mapEmptyMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ((MultiLinkVoiceBaseGuestLinkWidget) aLambdaS531S0200000_6.l1).Bj(((ILinkMicMessageBridge) aLambdaS531S0200000_6.l0).getActionSource());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget = (MultiLinkVideoTalkRoomGuestWidget) aLambdaS531S0200000_6.l1;
        multiLinkVideoTalkRoomGuestWidget.invite(new C313120C9b(multiLinkVideoTalkRoomGuestWidget.getMRoom(), (IBaseUser) aLambdaS531S0200000_6.l0, -1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS531S0200000_6.l1).Nj(((ILinkMicMessageBridge) aLambdaS531S0200000_6.l0).getActionSource());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ChatMatchViewModel chatMatchViewModel = (ChatMatchViewModel) aLambdaS531S0200000_6.l0;
        IRoom room = ((ChatMatchDialog) aLambdaS531S0200000_6.l1).getRoom();
        chatMatchViewModel.release();
        chatMatchViewModel.fl1(0, room, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ChatMatchViewModel chatMatchViewModel = (ChatMatchViewModel) aLambdaS531S0200000_6.l0;
        IRoom room = ((ChatMatchDialog) aLambdaS531S0200000_6.l1).getRoom();
        chatMatchViewModel.release();
        chatMatchViewModel.fl1(1, room, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        AbstractC283120AwV abstractC283120AwV = (AbstractC283120AwV) aLambdaS531S0200000_6.l0;
        if (abstractC283120AwV instanceof C282860Aw5) {
            ((C309270Bxa) aLambdaS531S0200000_6.l1).LIZ.LJFF(((C282860Aw5) abstractC283120AwV).LIZJ, ((C282860Aw5) abstractC283120AwV).LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        AbstractC283120AwV abstractC283120AwV = (AbstractC283120AwV) aLambdaS531S0200000_6.l0;
        if (abstractC283120AwV instanceof C282860Aw5) {
            ((C309270Bxa) aLambdaS531S0200000_6.l1).LIZ.LJFF(((C282860Aw5) abstractC283120AwV).LIZJ, ((C282860Aw5) abstractC283120AwV).LIZIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        List list = (List) aLambdaS531S0200000_6.l0;
        C0BC0<C1161304Zk, C271890AeO> c0bc0 = new C0BC0<C1161304Zk, C271890AeO>() { // from class: X.0Adt
            @Override // X.InterfaceC2270431Dn4
            public final String taskID() {
                return "SessionContainerViewInitTask";
            }

            @Override // X.InterfaceC2270431Dn4
            public final LiveTaskType taskType() {
                return LiveTaskType.BOOT;
            }

            @Override // X.InterfaceC2270431Dn4
            public final void run() {
                FrameLayout frameLayout;
                Resources resources;
                FrameLayout frameLayout2;
                boolean z;
                LiveVerticalViewPager liveVerticalViewPager;
                LiveVerticalViewPager liveVerticalViewPager2;
                ViewGroup viewGroup;
                FrameLayout frameLayout3;
                if (LJI().LJIIJJI != null) {
                    C271890AeO c271890AeOLJ = LJ();
                    View view = LJ().LJIIIIZZ;
                    Lifecycle lifecycle = null;
                    if (view != null) {
                        frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container);
                    } else {
                        frameLayout = null;
                    }
                    c271890AeOLJ.LJIIIZ = frameLayout;
                    if (!LIVE_END_PAGE_DISABLE_SCREEN_ON.INSTANCE.getValue().booleanValue() && (frameLayout3 = LJ().LJIIIZ) != null) {
                        frameLayout3.setKeepScreenOn(true);
                    }
                    Boolean bool = LJI().LJIIIZ;
                    Boolean bool2 = Boolean.TRUE;
                    if (Intrinsics.areEqual(bool, bool2)) {
                        FrameLayout frameLayout4 = LJ().LJIIIZ;
                        if (frameLayout4 != null) {
                            frameLayout4.setBackgroundColor(0);
                        }
                    } else {
                        Activity activity = LJI().LJIIJJI;
                        if (activity != null && (resources = activity.getResources()) != null && (frameLayout2 = LJ().LJIIIZ) != null) {
                            frameLayout2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06123a));
                        }
                    }
                    InterfaceC272730Afk interfaceC272730Afk = (InterfaceC272730Afk) LJI().LIZ(InterfaceC272730Afk.class);
                    if (C278480Ap1.LIZJ()) {
                        C271890AeO c271890AeOLJ2 = LJ();
                        View view2 = LJ().LJIIIIZZ;
                        if (view2 != null) {
                            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.bky);
                        } else {
                            viewGroup = null;
                        }
                        c271890AeOLJ2.LJIILIIL = viewGroup;
                        C271890AeO c271890AeOLJ3 = LJ();
                        Activity activity2 = LJI().LJIIJJI;
                        Fragment fragmentLT0 = interfaceC272730Afk.lT0();
                        if (fragmentLT0 != null) {
                            lifecycle = fragmentLT0.getLifecycle();
                        }
                        c271890AeOLJ3.LJIILJJIL = new C0B2A(activity2, lifecycle, LJ().LJIILIIL);
                    }
                    C271890AeO c271890AeOLJ4 = LJ();
                    Bundle bundle = LJI().LJIILJJIL;
                    if (bundle != null) {
                        z = bundle.getBoolean("live.intent.extra.is_multi_tab_container", false);
                    } else {
                        z = false;
                    }
                    c271890AeOLJ4.LJIIJ = z;
                    View view3 = LJ().LJIIIIZZ;
                    if (view3 != null) {
                        C271670Ae2 c271670Ae2 = (C271670Ae2) LJI().LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.viewpager);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        LiveVerticalViewPager viewPager = (LiveVerticalViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        c271670Ae2.LJ = viewPager;
                        LiveInnerFeedHelper liveInnerFeedHelper = c271670Ae2.LJIL;
                        liveInnerFeedHelper.getClass();
                        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
                        liveInnerFeedHelper.LJIIJ = viewPager;
                        LiveSwipeRefreshLayout liveSwipeRefreshLayout = (LiveSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.zlz);
                        c271670Ae2.LJI = liveSwipeRefreshLayout;
                        if (liveSwipeRefreshLayout != null) {
                            FrameLayout frameLayout5 = LJ().LJIIIZ;
                            liveSwipeRefreshLayout.E = viewPager;
                            liveSwipeRefreshLayout.F = frameLayout5;
                        }
                        if (LJ().LJIJJLI && Intrinsics.areEqual(C273430Ags.LIZ.getValue(), bool2) && c271670Ae2.LJ != null && (liveVerticalViewPager2 = c271670Ae2.LJ) != null) {
                            liveVerticalViewPager2.setCanScroll(false);
                        }
                        C078C c078cLLJLIL = ((InterfaceC272660Afd) LJI().LIZ(InterfaceC272660Afd.class)).LLJLIL();
                        if (c078cLLJLIL != null && c078cLLJLIL.f6(EXTERNAL_CONFIG_TYPE.Gesture, "upDownScroll") && (liveVerticalViewPager = c271670Ae2.LJ) != null) {
                            liveVerticalViewPager.setCanScroll(false);
                        }
                    }
                }
            }
        };
        ?? r0 = ((SessionContainerContextInitBusiness) aLambdaS531S0200000_6.l1).a;
        if (r0 != 0) {
            c0bc0.LJFF = r0;
        }
        list.add(c0bc0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        C274670Ais c274670Ais = ((SessionRoomConnectionBusiness) aLambdaS531S0200000_6.l1).c;
        if (c274670Ais != null) {
            List list = (List) aLambdaS531S0200000_6.l0;
            c274670Ais.LJIIIIZZ = "action_select";
            list.add(c274670Ais);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        C274670Ais c274670Ais = ((SessionRoomConnectionBusiness) aLambdaS531S0200000_6.l1).c;
        if (c274670Ais != null) {
            List list = (List) aLambdaS531S0200000_6.l0;
            c274670Ais.LJIIIIZZ = "action_commit";
            list.add(c274670Ais);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        C274690Aiu c274690Aiu = ((SessionRoomConnectionBusiness) aLambdaS531S0200000_6.l1).d;
        if (c274690Aiu != null) {
            List list = (List) aLambdaS531S0200000_6.l0;
            c274690Aiu.LJIIIIZZ = "action_pause";
            list.add(c274690Aiu);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        C274690Aiu c274690Aiu = ((SessionRoomConnectionBusiness) aLambdaS531S0200000_6.l1).d;
        if (c274690Aiu != null) {
            List list = (List) aLambdaS531S0200000_6.l0;
            c274690Aiu.LJIIIIZZ = "action_stop";
            list.add(c274690Aiu);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        C274690Aiu c274690Aiu = ((SessionRoomConnectionBusiness) aLambdaS531S0200000_6.l1).d;
        if (c274690Aiu != null) {
            List list = (List) aLambdaS531S0200000_6.l0;
            c274690Aiu.LJIIIIZZ = "action_destroy";
            list.add(c274690Aiu);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        List list = (List) aLambdaS531S0200000_6.l0;
        C0BC0<C1161304Zk, C271890AeO> c0bc0 = new C0BC0<C1161304Zk, C271890AeO>() { // from class: X.0AeR
            @Override // X.InterfaceC2270431Dn4
            public final String taskID() {
                return "VirtualContainerViewInitTask";
            }

            @Override // X.InterfaceC2270431Dn4
            public final LiveTaskType taskType() {
                return LiveTaskType.MAIN;
            }

            @Override // X.InterfaceC2270431Dn4
            public final void run() {
                Activity activity;
                Resources resources;
                C271890AeO c271890AeOLJ;
                FrameLayout frameLayout;
                FrameLayout frameLayout2;
                C271890AeO c271890AeOLJ2;
                FrameLayout frameLayout3;
                KeyEvent.Callback callback;
                C1161304Zk c1161304ZkLJI = LJI();
                if (c1161304ZkLJI != null && c1161304ZkLJI.LJIIJJI != null) {
                    C271890AeO c271890AeOLJ3 = LJ();
                    if (c271890AeOLJ3 != null) {
                        C271890AeO c271890AeOLJ4 = LJ();
                        FrameLayout frameLayout4 = null;
                        if (c271890AeOLJ4 != null) {
                            callback = c271890AeOLJ4.LJIIIIZZ;
                        } else {
                            callback = null;
                        }
                        if (callback instanceof FrameLayout) {
                            frameLayout4 = (FrameLayout) callback;
                        }
                        c271890AeOLJ3.LJIIIZ = frameLayout4;
                    }
                    if (!LIVE_END_PAGE_DISABLE_SCREEN_ON.INSTANCE.getValue().booleanValue() && (c271890AeOLJ2 = LJ()) != null && (frameLayout3 = c271890AeOLJ2.LJIIIZ) != null) {
                        frameLayout3.setKeepScreenOn(true);
                    }
                    C1161304Zk c1161304ZkLJI2 = LJI();
                    if (c1161304ZkLJI2 != null && Intrinsics.areEqual(c1161304ZkLJI2.LJIIIZ, Boolean.TRUE)) {
                        C271890AeO c271890AeOLJ5 = LJ();
                        if (c271890AeOLJ5 != null && (frameLayout2 = c271890AeOLJ5.LJIIIZ) != null) {
                            frameLayout2.setBackgroundColor(0);
                        }
                    } else {
                        C1161304Zk c1161304ZkLJI3 = LJI();
                        if (c1161304ZkLJI3 != null && (activity = c1161304ZkLJI3.LJIIJJI) != null && (resources = activity.getResources()) != null && (c271890AeOLJ = LJ()) != null && (frameLayout = c271890AeOLJ.LJIIIZ) != null) {
                            frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06123a));
                        }
                    }
                }
                C1161304Zk c1161304ZkLJI4 = LJI();
                if (c1161304ZkLJI4 != null) {
                    c1161304ZkLJI4.LJIILL = 0;
                }
            }
        };
        ?? r0 = ((VirtualContainerInitBusiness) aLambdaS531S0200000_6.l1).a;
        if (r0 != 0) {
            c0bc0.LJFF = r0;
        }
        list.add(c0bc0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ((List) aLambdaS531S0200000_6.l1).add(new C272170Aeq());
        ((InterfaceC272480AfL) ((C1161304Zk) aLambdaS531S0200000_6.l0).LIZ(InterfaceC272480AfL.class)).pF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        if (NetworkUtils.LIZJ(((C1161304Zk) aLambdaS531S0200000_6.l0).LJIIJJI, NetworkComponentsBusiness.i)) {
            ((NetworkComponentsBusiness) aLambdaS531S0200000_6.l1).LJIIIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ViewExtensionsKt.makeGone((C305070Bqo) aLambdaS531S0200000_6.l1);
        Function0 function0 = (Function0) aLambdaS531S0200000_6.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ((C0BAJ) aLambdaS531S0200000_6.l1).setVisibility(0);
        ((Function0) aLambdaS531S0200000_6.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        if (((AccountOverseasEmailInputEmailContainerFragment) aLambdaS531S0200000_6.l1).f8385t) {
            ((Function0) aLambdaS531S0200000_6.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        if (!((BaseSmsLoginInputPhoneLogic) aLambdaS531S0200000_6.l1).f8385t) {
            AccountLog.LIZJ("BaseSmsLoginInputPhoneLogic", "remindAcceptPrivacy, view not valid");
        } else {
            ((Function0) aLambdaS531S0200000_6.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aLambdaS531S0200000_6.l1).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        Function0 function0 = (Function0) aLambdaS531S0200000_6.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        return Boolean.valueOf(super/*android.view.ViewGroup*/.dispatchTouchEvent((MotionEvent) aLambdaS531S0200000_6.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = ((C0CJV) aLambdaS531S0200000_6.l1).LIZJ;
        if (interfaceC315710CJa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            interfaceC315710CJa = null;
        }
        C0CJX c0cjx = ((C0CJV) aLambdaS531S0200000_6.l1).LIZ;
        int i = c0cjx.LIZJ;
        OperateType operateType = c0cjx.LIZIZ;
        BaseCheckException.CheckType checkType = BaseCheckException.CheckType.ServerPermission;
        Throwable th = (Throwable) aLambdaS531S0200000_6.l0;
        Intrinsics.checkNotNull(th);
        interfaceC315710CJa.LIZ(new BaseCheckException(i, operateType, checkType, "check server permission failed.", th));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        MultiLinkVideoTalkRoomAnchorWidget multiLinkVideoTalkRoomAnchorWidget = (MultiLinkVideoTalkRoomAnchorWidget) aLambdaS531S0200000_6.l1;
        multiLinkVideoTalkRoomAnchorWidget.invite(new C313120C9b(multiLinkVideoTalkRoomAnchorWidget.getMRoom(), (IBaseUser) aLambdaS531S0200000_6.l0, -1));
        TalkRoomLogUtils.LJJIIJ(-1, "anchor", ((IBaseUser) aLambdaS531S0200000_6.l0).getIdString(), "card");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        C04NE interactFloatWindowService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interactFloatWindowService = iInteractService.getInteractFloatWindowService()) != null) {
            ((C0CAZ) interactFloatWindowService).LIZJ(false);
        }
        Runnable runnable = (Runnable) aLambdaS531S0200000_6.l0;
        if (runnable != null) {
            runnable.run();
        }
        DataCenter dataCenter = ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS531S0200000_6.l1).dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_close_room_from_small_window_play", Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        final MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget = (MultiLinkVideoTalkRoomGuestWidget) aLambdaS531S0200000_6.l1;
        final Runnable runnable = (Runnable) aLambdaS531S0200000_6.l0;
        InterfaceC312730C7o interfaceC312730C7o = new InterfaceC312730C7o() { // from class: X.0CAp
            @Override // X.InterfaceC312730C7o
            public final void onSuccess() {
                multiLinkVideoTalkRoomGuestWidget.Pm(true);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }

            @Override // X.InterfaceC312730C7o
            public final void onError(Exception error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
                multiLinkVideoTalkRoomGuestWidget.cm();
            }
        };
        InterfaceC313390CAc interfaceC313390CAc = multiLinkVideoTalkRoomGuestWidget.p2;
        if (interfaceC313390CAc != null && interfaceC313390CAc.LJJJLL()) {
            ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS531S0200000_6.l1).Yk(interfaceC312730C7o);
        } else {
            ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS531S0200000_6.l1).Pm(true);
            Runnable runnable2 = (Runnable) aLambdaS531S0200000_6.l0;
            if (runnable2 != null) {
                runnable2.run();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ((PkDynamicEmojiTask) aLambdaS531S0200000_6.l1).LIZIZ.LIZ(SeatAnimTaskState.IDLE);
        AbstractC316930CNs abstractC316930CNs = ((PkDynamicEmojiTask) aLambdaS531S0200000_6.l1).LIZ;
        if (abstractC316930CNs != null) {
            abstractC316930CNs.LIZ((C317090COi) aLambdaS531S0200000_6.l0);
        }
        HSImageView hSImageView = ((PkDynamicEmojiTask) aLambdaS531S0200000_6.l1).LIZLLL;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        InterfaceC295530BbQ interfaceC295530BbQ;
        LinkPanelGuestViewHolder linkPanelGuestViewHolder = (LinkPanelGuestViewHolder) aLambdaS531S0200000_6.l1;
        ILinkPlayerInfoBridge linkPlayerInfo = (ILinkPlayerInfoBridge) aLambdaS531S0200000_6.l0;
        linkPanelGuestViewHolder.getClass();
        Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
        if (!linkPlayerInfo.isHasApplied() && (interfaceC295530BbQ = linkPanelGuestViewHolder.b) != null) {
            interfaceC295530BbQ.kF(linkPanelGuestViewHolder.getAdapterPosition(), linkPlayerInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        LinkPanelGuestViewHolder linkPanelGuestViewHolder = (LinkPanelGuestViewHolder) aLambdaS531S0200000_6.l1;
        ILinkPlayerInfoBridge linkPlayerInfo = (ILinkPlayerInfoBridge) aLambdaS531S0200000_6.l0;
        linkPanelGuestViewHolder.getClass();
        Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
        if (!linkPlayerInfo.isHasInvited()) {
            linkPlayerInfo.setHasInvited(true);
            InterfaceC295530BbQ interfaceC295530BbQ = linkPanelGuestViewHolder.b;
            if (interfaceC295530BbQ != null) {
                interfaceC295530BbQ.sc(linkPlayerInfo);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ((LiveSessionAiBusiness) aLambdaS531S0200000_6.l1).getClass();
        ServiceManager.getService(IFeatureService.class);
        Handler handler = ((C1161304Zk) aLambdaS531S0200000_6.l0).LJIJI;
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, ((LiveSessionAiBusiness) aLambdaS531S0200000_6.l1).d);
        }
        ((LiveSessionAiBusiness) aLambdaS531S0200000_6.l1).getClass();
        if (C917970Zt2.LJII.getValue().getSubmitRequestEnable()) {
            TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.newcontainer.business.common.ai.LiveSessionAiBusiness$submitFeatureRequest$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                    if (iFeatureService != null) {
                        C1713006gX.LIZLLL().getClass();
                        if (LiveClient.get().getService(RealtimeFeatureApi.class) != null) {
                            C1713006gX.LIZLLL().getClass();
                            Observable<C941030aUE<Object>> observableSubmitFeatureRequest = ((RealtimeFeatureApi) LiveClient.get().getService(RealtimeFeatureApi.class)).submitFeatureRequest(iFeatureService.getRealtimeSequenceJson(2, null));
                            C1637570sbg c1637570sbg = RxUtil.LIZ;
                            observableSubmitFeatureRequest.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(192), 308), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(193), 308));
                        }
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        InterfaceC275220Ajl currentFragment;
        C04O4.LIZLLL("onResume", true);
        Bundle bundle = ((C1161304Zk) aLambdaS531S0200000_6.l0).LJIILJJIL;
        C1161304Zk c1161304Zk = ((CommonComponentsBusiness) aLambdaS531S0200000_6.l1).c;
        if (c1161304Zk != null) {
            currentFragment = ((InterfaceC272500AfN) c1161304Zk.LIZ(InterfaceC272500AfN.class)).getCurrentFragment();
        } else {
            currentFragment = null;
        }
        C1161304Zk c1161304Zk2 = (C1161304Zk) aLambdaS531S0200000_6.l0;
        LiveInnerIndependentManager.LJ(bundle, currentFragment, (FragmentActivity) c1161304Zk2.LJIIJJI, c1161304Zk2.LJIILL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        if (C274600Ail.LJ()) {
            C271890AeO c271890AeO = (C271890AeO) ((C1161304Zk) aLambdaS531S0200000_6.l0).LIZIZ("RoomSessionTaskConst_live_room_container_data");
            C271530Ado.LIZIZ(((LiveRoomSlideTipsBusiness) aLambdaS531S0200000_6.l1).b, c271890AeO.LJIILLIIL, c271890AeO.LJIIIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C292240BQt) aLambdaS531S0200000_6.l1, R.id.ao8);
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        textView.setMaxWidth(SharedUtils.Companion.getSCREEN_WIDTH() - ((int) UIUtils.dip2Px((Context) aLambdaS531S0200000_6.l0, 195.0f)));
        return textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ((Ref.IntRef) aLambdaS531S0200000_6.l0).element = -1;
        RecyclerView recyclerView = ((SkuYataRecyclerBottomSheetController) aLambdaS531S0200000_6.l1).LIZ;
        if (recyclerView != null) {
            recyclerView.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        final MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget = (MultiLinkVideoTalkRoomGuestWidget) aLambdaS531S0200000_6.l1;
        final Runnable runnable = (Runnable) aLambdaS531S0200000_6.l0;
        InterfaceC312730C7o interfaceC312730C7o = new InterfaceC312730C7o() { // from class: X.0CAh
            @Override // X.InterfaceC312730C7o
            public final void onSuccess() {
                multiLinkVideoTalkRoomGuestWidget.Pm(false);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
                DataCenter dataCenter = multiLinkVideoTalkRoomGuestWidget.dataCenter;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("data_close_room_from_small_window_play", Boolean.FALSE);
                }
            }

            @Override // X.InterfaceC312730C7o
            public final void onError(Exception error) {
                Intrinsics.checkNotNullParameter(error, "error");
                DataCenter dataCenter = multiLinkVideoTalkRoomGuestWidget.dataCenter;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("data_close_room_from_small_window_play", Boolean.FALSE);
                }
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
                multiLinkVideoTalkRoomGuestWidget.cm();
            }
        };
        InterfaceC313390CAc interfaceC313390CAc = multiLinkVideoTalkRoomGuestWidget.p2;
        if (interfaceC313390CAc != null && interfaceC313390CAc.LJJJLL()) {
            ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS531S0200000_6.l1).Yk(interfaceC312730C7o);
        } else {
            ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS531S0200000_6.l1).Pm(false);
            Runnable runnable2 = (Runnable) aLambdaS531S0200000_6.l0;
            if (runnable2 != null) {
                runnable2.run();
            }
            DataCenter dataCenter = ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS531S0200000_6.l1).dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_close_room_from_small_window_play", Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        return new GuestLinkPipeLineManager((Context) aLambdaS531S0200000_6.l0, (InterfaceC299710BiA) ((GuestLinkService) aLambdaS531S0200000_6.l1).LIZLLL.getValue(), (InterfaceC299640Bi3) ((GuestLinkService) aLambdaS531S0200000_6.l1).LIZJ.getValue(), (InterfaceC299690Bi8) ((GuestLinkService) aLambdaS531S0200000_6.l1).LJ.getValue(), (InterfaceC299630Bi2) ((GuestLinkService) aLambdaS531S0200000_6.l1).LJFF.getValue(), (InterfaceC299520Bhr) ((GuestLinkService) aLambdaS531S0200000_6.l1).LJI.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        String str;
        Pair[] pairArr = new Pair[3];
        if (((BasePkAudienceInviteListFragment) aLambdaS531S0200000_6.l1).EV()) {
            str = "voice_live";
        } else {
            str = "video_live";
        }
        pairArr[0] = TuplesKt.to("live_type", str);
        pairArr[1] = C294060BXt.LIZ();
        pairArr[2] = TuplesKt.to("request_page", "invite");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C297250BeC.LJIIJ(mapMutableMapOf);
        C297250BeC.LJIILIIL(Integer.valueOf(C267220ASn.LIZ()), mapMutableMapOf);
        C294060BXt.LJI("anchor_invite_user_button_click", mapMutableMapOf, new Object[0]);
        ((IMiddlewareRoomService) ServiceManager.LJIIJ(IRoomService.class)).setOnNeedMuteAudioFullPage(true);
        IMiddlewareHostSocial iMiddlewareHostSocial = (IMiddlewareHostSocial) ServiceManager.LJIIJ(IHostSocial.class);
        Context context = ((View) aLambdaS531S0200000_6.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        iMiddlewareHostSocial.showInviteFriendActivity(context, new ALambdaS890S0100000_6((BasePkAudienceInviteListFragment) aLambdaS531S0200000_6.l1, 455));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        IBaseUser iBaseUser = (IBaseUser) ((KVData) aLambdaS531S0200000_6.l0).getData();
        C313120C9b c313120C9b = new C313120C9b(((MultiLinkVoiceChatRoomAnchorWidget) aLambdaS531S0200000_6.l1).getMRoom(), iBaseUser, -1);
        if (((MultiLinkVoiceChatRoomAnchorWidget) aLambdaS531S0200000_6.l1).G3 != null) {
            c313120C9b.LJII = 3;
        }
        MultiLinkVoiceChatRoomAnchorWidget multiLinkVoiceChatRoomAnchorWidget = (MultiLinkVoiceChatRoomAnchorWidget) aLambdaS531S0200000_6.l1;
        multiLinkVoiceChatRoomAnchorWidget.G3 = null;
        multiLinkVoiceChatRoomAnchorWidget.invite(c313120C9b);
        Intrinsics.checkNotNull(iBaseUser);
        TalkRoomLogUtils.LJJIIJ(-1, "anchor", iBaseUser.getIdString(), "card");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        String idString;
        IBaseUser iBaseUser = (IBaseUser) ((KVData) aLambdaS531S0200000_6.l0).getData();
        C313120C9b c313120C9b = new C313120C9b(((MultiLinkVoiceChatRoomGuestWidget) aLambdaS531S0200000_6.l1).getMRoom(), iBaseUser, -1);
        if (((MultiLinkVoiceChatRoomGuestWidget) aLambdaS531S0200000_6.l1).v4 != null) {
            c313120C9b.LJII = 3;
        }
        MultiLinkVoiceChatRoomGuestWidget multiLinkVoiceChatRoomGuestWidget = (MultiLinkVoiceChatRoomGuestWidget) aLambdaS531S0200000_6.l1;
        multiLinkVoiceChatRoomGuestWidget.v4 = null;
        multiLinkVoiceChatRoomGuestWidget.invite(c313120C9b);
        if (iBaseUser == null || (idString = iBaseUser.getIdString()) == null) {
            idString = "0";
        }
        TalkRoomLogUtils.LJJIIJ(-1, "administrator", idString, "card");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        GsonMap gsonMapLIZLLL;
        JsonObject jsonObject;
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
        Context context = (Context) aLambdaS531S0200000_6.l0;
        Uri uri = ((LiveDrawerLynxCard) aLambdaS531S0200000_6.l1).getUri();
        Intrinsics.checkNotNullExpressionValue(uri, "access$getUri(...)");
        HybridCard hybridCard = iBaseBrowserService.getHybridCard(context, uri, new CommonLifecycle() { // from class: X.0BIn
        });
        if (hybridCard == null) {
            return null;
        }
        final LiveDrawerLynxCard liveDrawerLynxCard = (LiveDrawerLynxCard) aLambdaS531S0200000_6.l1;
        hybridCard.setJSBridgeListener(new InterfaceC1418980mv7() { // from class: X.0aSK
            @Override // X.InterfaceC1418980mv7
            public final void onJSBridgeCreated(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                final LiveDrawerLynxCard liveDrawerLynxCard2 = liveDrawerLynxCard;
                manager.registerMethod("community.drawerUnfollow", new BaseStatefulMethod.Provider() { // from class: X.0aSJ
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        final LiveDrawerLynxCard liveDrawerLynxCard3 = liveDrawerLynxCard2;
                        liveDrawerLynxCard3.getClass();
                        return new AbstractC930910aDu<C939790aSE, Object>() { // from class: X.0aSI
                            public Disposable a;

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void onTerminate() {
                                Disposable disposable = this.a;
                                if (disposable != null) {
                                    disposable.dispose();
                                }
                            }

                            /* JADX WARN: Type inference failed for: r10v0, types: [T, com.bytedance.android.livesdk.log.model.LiveVSLog] */
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext cxt) throws NumberFormatException {
                                int iIntValue;
                                long j;
                                Disposable disposableSubscribe;
                                InterfaceC1485280oe3 interfaceC1485280oe3User;
                                Observable<C1485210odw> observableUnFollowWithRobotVerify;
                                Observable<C1485210odw> observableSubscribeOn;
                                Observable<C1485210odw> observableObserveOn;
                                String strLIZ;
                                C939790aSE params = (C939790aSE) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(cxt, "cxt");
                                UnFollowWithVerifyParams.BuilderForKt builderForKt = new UnFollowWithVerifyParams.BuilderForKt();
                                builderForKt.setActivity(C1295704vQ.LIZ(liveDrawerLynxCard3.getContext()));
                                Integer numLIZLLL = params.LIZLLL();
                                int iOptInt = 0;
                                if (numLIZLLL != null) {
                                    iIntValue = numLIZLLL.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                builderForKt.setFollowStatus(iIntValue);
                                String strLJ = params.LJ();
                                if (strLJ != null) {
                                    j = Long.parseLong(strLJ);
                                } else {
                                    j = 0;
                                }
                                builderForKt.setRoomId(j);
                                builderForKt.setUserId(params.LJFF());
                                UnFollowWithVerifyParams.BuilderForKt builderForKt2 = builderForKt;
                                builderForKt2.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.LIVE_DRAWER));
                                UnFollowWithVerifyParams unFollowWithVerifyParamsBuild = builderForKt2.build();
                                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                C939810aSG c939810aSGLIZ = params.LIZ();
                                if (c939810aSGLIZ != null && (strLIZ = c939810aSGLIZ.LIZ()) != null) {
                                    JSONObject jSONObject = new JSONObject(strLIZ);
                                    String strOptString = jSONObject.optString("item_id", "");
                                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                    String strLJ2 = params.LJ();
                                    if (strLJ2 == null) {
                                        strLJ2 = "";
                                    }
                                    String strValueOf = String.valueOf(jSONObject.optLong("episode_id", 0L));
                                    String strOptString2 = jSONObject.optString("season_id", "");
                                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mod");
                                    if (jSONObjectOptJSONObject != null) {
                                        iOptInt = jSONObjectOptJSONObject.optInt("episode_stage");
                                    }
                                    objectRef.element = new LiveVSLog(strOptString, strLJ2, strValueOf, strOptString2, iOptInt, 8112);
                                }
                                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                                if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (observableUnFollowWithRobotVerify = interfaceC1485280oe3User.unFollowWithRobotVerify(unFollowWithVerifyParamsBuild)) != null && (observableSubscribeOn = observableUnFollowWithRobotVerify.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                                    disposableSubscribe = observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS245S0300000_22(this, (C939830aSI) params, (C939790aSE) objectRef, (Ref.ObjectRef<LiveVSLog>) 17), 72), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 187), 72));
                                } else {
                                    disposableSubscribe = null;
                                }
                                this.a = disposableSubscribe;
                            }
                        };
                    }
                });
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JsonElement jsonTree = GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, liveDrawerLynxCard.getPayLoad());
        if ((jsonTree instanceof JsonObject) && (jsonObject = (JsonObject) jsonTree) != null) {
            gsonMapLIZLLL = UtilsKt.LIZLLL(jsonObject);
        } else {
            gsonMapLIZLLL = null;
        }
        linkedHashMap.put("container_payload", gsonMapLIZLLL);
        hybridCard.load(null, linkedHashMap);
        return hybridCard;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS531S0200000_6 aLambdaS531S0200000_6) throws JSONException {
        JSONObject jSONObject = (JSONObject) aLambdaS531S0200000_6.l0;
        Object obj = ((Map) aLambdaS531S0200000_6.l1).get("enter_from_merge");
        Object obj2 = "";
        if (obj == null) {
            obj = "";
        }
        jSONObject.put("enter_from_merge", obj);
        JSONObject jSONObject2 = (JSONObject) aLambdaS531S0200000_6.l0;
        Object obj3 = ((Map) aLambdaS531S0200000_6.l1).get("entrance_from");
        if (obj3 == null) {
            obj3 = "";
        }
        jSONObject2.put("entrance_from", obj3);
        JSONObject jSONObject3 = (JSONObject) aLambdaS531S0200000_6.l0;
        Object obj4 = ((Map) aLambdaS531S0200000_6.l1).get("enter_method");
        if (obj4 != null) {
            obj2 = obj4;
        }
        jSONObject3.put("enter_method", obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        String str;
        Pair[] pairArr = new Pair[3];
        if (((LinkInviteListWidget) aLambdaS531S0200000_6.l1).G) {
            str = "voice_live";
        } else {
            str = "video_live";
        }
        pairArr[0] = TuplesKt.to("live_type", str);
        pairArr[1] = C295180Bar.LJFF();
        pairArr[2] = TuplesKt.to("request_page", "invite");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C295180Bar.LJJIII(Integer.valueOf(C0BTH.LIZ()), null, mapMutableMapOf);
        C295180Bar.LJJIJIIJI(Integer.valueOf(LinkPanelUtilKt.LIZJ()), mapMutableMapOf);
        C295180Bar.LJJIJLIJ("anchor_invite_user_button_click", mapMutableMapOf, new Object[0]);
        ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).setOnNeedMuteAudioFullPage(true);
        ((LinkInviteListWidget) aLambdaS531S0200000_6.l1).zh((View) aLambdaS531S0200000_6.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, com.ss.android.ugc.aweme.miniapp.views.anchor.CenterLoadingDialog] */
    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS531S0200000_6.l1;
        Activity activity = (Activity) aLambdaS531S0200000_6.l0;
        objectRef.element = new CenterLoadingDialog(activity, com.bytedance.bdp.bdpbase.util.UIUtils.getString(activity, R.string.__res_0x7f115990));
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aLambdaS531S0200000_6.l1).element;
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = (Dialog) ((Ref.ObjectRef) aLambdaS531S0200000_6.l1).element;
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
        Dialog dialog3 = (Dialog) ((Ref.ObjectRef) aLambdaS531S0200000_6.l1).element;
        if (dialog3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dialog3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, android.app.Dialog] */
    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS531S0200000_6.l1;
        BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
        Activity activity = (Activity) aLambdaS531S0200000_6.l0;
        objectRef.element = bdpHostBaseUIService.getLoadingDialog(activity, com.bytedance.bdp.bdpbase.util.UIUtils.getString(activity, R.string.__res_0x7f115b32));
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aLambdaS531S0200000_6.l1).element;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
        Dialog dialog2 = (Dialog) ((Ref.ObjectRef) aLambdaS531S0200000_6.l1).element;
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
        Dialog dialog3 = (Dialog) ((Ref.ObjectRef) aLambdaS531S0200000_6.l1).element;
        if (dialog3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        Throwable th = (Throwable) aLambdaS531S0200000_6.l0;
        if ((th instanceof ApiServerException) && (((ApiException) th).getErrorCode() == 30010 || ((ApiException) ((Throwable) aLambdaS531S0200000_6.l0)).getErrorCode() == 4004272)) {
            ToastUtil.centerToast(R.string.__res_0x7f119fe1);
        } else {
            MultiLinkGuestManager multiLinkGuestManager = (MultiLinkGuestManager) aLambdaS531S0200000_6.l1;
            C313200C9j c313200C9j = multiLinkGuestManager.l;
            long j = c313200C9j.LIZ;
            multiLinkGuestManager.LJIIIZ(new C313200C9j(c313200C9j.LIZLLL, 0, c313200C9j.LIZIZ, j, c313200C9j.LIZJ, 48));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        C307320BuR c307320BuR = (C307320BuR) aLambdaS531S0200000_6.l1;
        c307320BuR.g = true;
        HSImageView hSImageView = c307320BuR.d;
        if (hSImageView != null) {
            UtilityKotlinExtentionsKt.LJIJI(hSImageView);
        }
        C307320BuR c307320BuR2 = (C307320BuR) aLambdaS531S0200000_6.l1;
        long paidCount = ((ILinkPlayerInfoBridge) aLambdaS531S0200000_6.l0).getPaidCount();
        NoPaddingTextView noPaddingTextView = c307320BuR2.f;
        if (noPaddingTextView != null) {
            noPaddingTextView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119d53, Long.valueOf(paidCount)));
        }
        LinearLayout linearLayout = ((C307320BuR) aLambdaS531S0200000_6.l1).e;
        if (linearLayout != null) {
            UtilityKotlinExtentionsKt.LJIL(linearLayout);
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MultiLinkPaidViewBinder$ItemViewHolder$bind$2$onFinalImageSet$1_invoke");
        final ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) aLambdaS531S0200000_6.l0;
        final C307320BuR c307320BuR3 = (C307320BuR) aLambdaS531S0200000_6.l1;
        transmitHandler.postDelayed(new Runnable() { // from class: X.0BuQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC307300BuP interfaceC307300BuPLIZ = C307040Btz.LIZ();
                if (interfaceC307300BuPLIZ != null) {
                    interfaceC307300BuPLIZ.LJFF();
                }
                RxBus rxBusLIZJ = RxBus.LIZJ();
                String interactId = iLinkPlayerInfoBridge.getInteractId();
                if (interactId == null) {
                    interactId = "";
                }
                rxBusLIZJ.LIZ(new C307280BuN(interactId));
                ImageLoader.LIZIZ(c307320BuR3.c, R.drawable.__res_0x7f08678d);
                LinearLayout linearLayout2 = c307320BuR3.e;
                if (linearLayout2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(linearLayout2);
                }
                c307320BuR3.g = false;
            }
        }, PageSessionHandleDelay.DEFAULT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        ConcurrentHashMap<String, C0CIO> concurrentHashMapBl1;
        String idString;
        int microPhoneNum;
        InteractiveSongWidget interactiveSongWidget = (InteractiveSongWidget) aLambdaS531S0200000_6.l1;
        List<IUserMicrophoneItem> userMicrophoneList = ((IOrderSingInfoV2) aLambdaS531S0200000_6.l0).getUserMicrophoneList();
        interactiveSongWidget.getClass();
        InteractiveSongContext.x.getClass();
        if (C0CID.LJFF() && userMicrophoneList != null && !userMicrophoneList.isEmpty()) {
            InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ != null) {
                concurrentHashMapBl1 = interactiveSongContextLIZIZ.bl1();
            } else {
                concurrentHashMapBl1 = null;
            }
            for (IUserMicrophoneItem iUserMicrophoneItem : userMicrophoneList) {
                IBaseUser orderUser = iUserMicrophoneItem.getOrderUser();
                if (orderUser == null || (idString = orderUser.getIdString()) == null) {
                    idString = "";
                }
                if (IsNotNullOrEmptyKt.isNotNullOrEmpty(idString)) {
                    IMicrophoneItem iMicrophoneItemLIZIZ = C302670Bmw.LIZIZ(iUserMicrophoneItem.getMicrophoneList());
                    if (iMicrophoneItemLIZIZ != null) {
                        microPhoneNum = iMicrophoneItemLIZIZ.getMicroPhoneNum();
                    } else {
                        microPhoneNum = 0;
                    }
                    C0CIO c0cio = new C0CIO(idString, microPhoneNum, null, null, null, 28);
                    if (concurrentHashMapBl1 != null) {
                        concurrentHashMapBl1.put(idString, c0cio);
                    }
                    interactiveSongWidget.Ch(c0cio);
                }
            }
        }
        InteractiveSongContext.x.getClass();
        C0CID.LJI("19", true, true);
        C0CIE c0cie = ((InteractiveSongWidget) aLambdaS531S0200000_6.l1).n;
        if (c0cie != null) {
            c0cie.LJFF(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS531S0200000_6 aLambdaS531S0200000_6) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        LiveVerticalViewPager liveVerticalViewPager;
        CommonComponentsBusiness commonComponentsBusiness = (CommonComponentsBusiness) aLambdaS531S0200000_6.l1;
        C1161304Zk c1161304Zk = (C1161304Zk) aLambdaS531S0200000_6.l0;
        commonComponentsBusiness.getClass();
        C271670Ae2 c271670Ae2 = (C271670Ae2) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
        C20804016Mh c20804016MhLIZ = C273960Ahj.LIZ();
        if (c20804016MhLIZ != null) {
            c20804016MhLIZ.e = c271670Ae2.LJ;
        }
        C276330AlY value = C274100Ahx.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.LJ()) {
            C279220AqD.LIZ().LIZIZ(c271670Ae2.LJ);
        }
        if (Build.VERSION.SDK_INT >= 31 && C04O6.LIZJ() && (liveVerticalViewPager = c271670Ae2.LJ) != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean zLJIIIIZZ = liveVerticalViewPager.LJIIIIZZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("forceEdgeEffectGlow 耗时:");
            sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            sb.append(" result:");
            sb.append(zLJIIIIZZ);
            ALogger.d("CommonComponentBusiness", StringBuilderCache.release(sb));
            if (!zLJIIIIZZ) {
                SafetyGuard.ensureNotReachHere(new Throwable("forceEdgeEffectGlow false"), "forceEdgeEffectGlow false");
            }
        }
        ILiveBrightnessService iLiveBrightnessService = (ILiveBrightnessService) ServiceManager.getService(ILiveBrightnessService.class);
        if (iLiveBrightnessService != null) {
            iLiveBrightnessService.autoBrightnessSet(c1161304Zk.LJIIJJI, c271670Ae2.LJJIFFI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        long j;
        ((InterfaceC272860Afx) ((C1161304Zk) aLambdaS531S0200000_6.l0).LIZ(InterfaceC272860Afx.class)).Bu();
        C272640Afb c272640Afb = (C272640Afb) ((SessionCheckLiveBusiness) aLambdaS531S0200000_6.l1).a;
        HashMap map = new HashMap();
        int roomCount = LiveRoomNumberCounter.getRoomCount();
        map.put("watch_room_numbers", String.valueOf(roomCount));
        if (roomCount < 2) {
            j = -1;
        } else {
            j = C274760Aj1.LIZ / (roomCount - 1);
        }
        map.put("avg_scroll_duration", String.valueOf(j));
        List<Long> list = C274760Aj1.LIZIZ;
        map.put("avg_room_duration", String.valueOf(CollectionsKt___CollectionsKt.sumOfLong(list) / Math.max(1, ((ArrayList) list).size())));
        map.put("median_room_duration", String.valueOf(C274760Aj1.LIZJ()));
        map.put("max_room_duration", String.valueOf(CollectionsKt___CollectionsKt.maxOrNull((Iterable) list)));
        map.put("min_room_duration", String.valueOf(CollectionsKt___CollectionsKt.minOrNull((Iterable) list)));
        map.put("total_inner_duration", String.valueOf(CollectionsKt___CollectionsKt.sumOfLong(list)));
        map.put("fast_scroll_correct_rate", String.valueOf(C274760Aj1.LIZIZ(C917970Zt2.LJIIL.getValue().intValue(), C273340Agj.LIZ.getValue().intValue())));
        if (c272640Afb != null) {
            map.put("check_alive_times", String.valueOf(c272640Afb.LJII));
            map.put("effective_times", String.valueOf(c272640Afb.LJ));
            map.put("first_effective_interval", String.valueOf(c272640Afb.LJIIIIZZ));
            map.put("replace_room_numbers", String.valueOf(c272640Afb.LJFF));
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_check_alive_monitor", map, C274780Aj3.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        Context contextLIZLLL;
        Context contextLIZLLL2;
        FragmentActivity fragmentActivity;
        Fragment fragment;
        FragmentManager childFragmentManager;
        List<Fragment> fragments;
        Object next;
        FragmentActivity fragmentActivity2 = null;
        if (KtvSettingHelper.LJII()) {
            Context context = (Context) aLambdaS531S0200000_6.l0;
            if (!(context instanceof FragmentActivity) || (contextLIZLLL2 = (FragmentActivity) context) == null) {
                ActivityUtil.LIZ.getClass();
                contextLIZLLL2 = ActivityUtil.LIZLLL();
            }
            if (contextLIZLLL2 instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) contextLIZLLL2;
            } else {
                fragmentActivity = null;
            }
            Fragment fragmentLIZ = C0CFI.LIZ(fragmentActivity);
            if (fragmentLIZ != null && !FragmentManagerHelper.INSTANCE.isExecutingActions(fragmentLIZ.getChildFragmentManager())) {
                return RecyclableWidgetManager.GV(fragmentLIZ, (KtvRoomFeedContainer) aLambdaS531S0200000_6.l1);
            }
            if (fragmentActivity != null && !FragmentManagerHelper.INSTANCE.isExecutingActions(fragmentActivity.getSupportFragmentManager())) {
                return RecyclableWidgetManager.of(fragmentActivity, (View) aLambdaS531S0200000_6.l1);
            }
            if (fragmentLIZ != null && (childFragmentManager = fragmentLIZ.getChildFragmentManager()) != null && (fragments = childFragmentManager.getFragments()) != null) {
                Iterator<T> it = fragments.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof RecyclableWidgetManager) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                fragment = (Fragment) next;
            } else {
                fragment = null;
            }
            if (!(fragment instanceof RecyclableWidgetManager)) {
                return null;
            }
            return (RecyclableWidgetManager) fragment;
        }
        Context context2 = (Context) aLambdaS531S0200000_6.l0;
        if (!(context2 instanceof FragmentActivity) || (contextLIZLLL = (FragmentActivity) context2) == null) {
            ActivityUtil.LIZ.getClass();
            contextLIZLLL = ActivityUtil.LIZLLL();
        }
        if (contextLIZLLL instanceof FragmentActivity) {
            fragmentActivity2 = (FragmentActivity) contextLIZLLL;
        }
        return RecyclableWidgetManager.of(fragmentActivity2, (View) aLambdaS531S0200000_6.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS531S0200000_6 aLambdaS531S0200000_6) {
        Context contextLIZLLL;
        Context contextLIZLLL2;
        FragmentActivity fragmentActivity;
        Fragment fragment;
        FragmentManager childFragmentManager;
        List<Fragment> fragments;
        Object next;
        FragmentActivity fragmentActivity2 = null;
        if (KtvSettingHelper.LJII()) {
            Context context = (Context) aLambdaS531S0200000_6.l0;
            if (!(context instanceof FragmentActivity) || (contextLIZLLL2 = (FragmentActivity) context) == null) {
                ActivityUtil.LIZ.getClass();
                contextLIZLLL2 = ActivityUtil.LIZLLL();
            }
            if (contextLIZLLL2 instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) contextLIZLLL2;
            } else {
                fragmentActivity = null;
            }
            Fragment fragmentLIZ = C0CFI.LIZ(fragmentActivity);
            if (fragmentLIZ != null && !FragmentManagerHelper.INSTANCE.isExecutingActions(fragmentLIZ.getChildFragmentManager())) {
                return RecyclableWidgetManager.GV(fragmentLIZ, (C654320Pel) aLambdaS531S0200000_6.l1);
            }
            if (fragmentActivity != null && !FragmentManagerHelper.INSTANCE.isExecutingActions(fragmentActivity.getSupportFragmentManager())) {
                return RecyclableWidgetManager.of(fragmentActivity, (View) aLambdaS531S0200000_6.l1);
            }
            if (fragmentLIZ != null && (childFragmentManager = fragmentLIZ.getChildFragmentManager()) != null && (fragments = childFragmentManager.getFragments()) != null) {
                Iterator<T> it = fragments.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof RecyclableWidgetManager) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                fragment = (Fragment) next;
            } else {
                fragment = null;
            }
            if (!(fragment instanceof RecyclableWidgetManager)) {
                return null;
            }
            return (RecyclableWidgetManager) fragment;
        }
        Context context2 = (Context) aLambdaS531S0200000_6.l0;
        if (!(context2 instanceof FragmentActivity) || (contextLIZLLL = (FragmentActivity) context2) == null) {
            ActivityUtil.LIZ.getClass();
            contextLIZLLL = ActivityUtil.LIZLLL();
        }
        if (contextLIZLLL instanceof FragmentActivity) {
            fragmentActivity2 = (FragmentActivity) contextLIZLLL;
        }
        return RecyclableWidgetManager.of(fragmentActivity2, (View) aLambdaS531S0200000_6.l1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(Context context, GuestLinkService guestLinkService, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = guestLinkService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(Ref.IntRef intRef, SkuYataRecyclerBottomSheetController skuYataRecyclerBottomSheetController, int i) {
        super(0);
        this.$t = i;
        this.l0 = intRef;
        this.l1 = skuYataRecyclerBottomSheetController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(Context context, LiveDrawerLynxCard liveDrawerLynxCard, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = liveDrawerLynxCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(Context context, KtvRoomFeedContainer ktvRoomFeedContainer, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = ktvRoomFeedContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(C1161304Zk c1161304Zk, NetworkComponentsBusiness networkComponentsBusiness, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1161304Zk;
        this.l1 = networkComponentsBusiness;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS531S0200000_6(HybridCard hybridCard, HybridCard hybridCard2, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.l0 = hybridCard;
        this.l1 = hybridCard2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(Context context, C654320Pel c654320Pel, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c654320Pel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS531S0200000_6(C1161304Zk c1161304Zk, CommonComponentsBusiness commonComponentsBusiness, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1161304Zk;
        this.l1 = commonComponentsBusiness;
    }
}
