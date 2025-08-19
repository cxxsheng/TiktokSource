package kotlin.jvm.internal;

import O.O;
import X.AbstractC1461890o2K;
import X.C04QC;
import X.C04YG;
import X.C06KA;
import X.C0ACE;
import X.C0PAY;
import X.C0PAZ;
import X.C0XNL;
import X.C1389905Pi;
import X.C1413060mlZ;
import X.C1430760nE7;
import X.C1431600nFT;
import X.C1431860nFt;
import X.C1435400nLb;
import X.C1438120nPz;
import X.C1438930nRI;
import X.C1441490nVQ;
import X.C1456850nuC;
import X.C1456860nuD;
import X.C1459240ny3;
import X.C1461840o2F;
import X.C1461940o2P;
import X.C1462120o2h;
import X.C1462970o44;
import X.C1463260o4X;
import X.C1463270o4Y;
import X.C1463530o4y;
import X.C1464250o68;
import X.C1464280o6B;
import X.C1465310o7q;
import X.C1465390o7y;
import X.C1465630o8M;
import X.C1465740o8X;
import X.C1466870oAM;
import X.C1467060oAf;
import X.C1467100oAj;
import X.C1467400oBD;
import X.C1467420oBF;
import X.C1467750oBm;
import X.C1469740oEz;
import X.C1469960oFL;
import X.C1470520oGF;
import X.C1471910oIU;
import X.C1472830oJy;
import X.C1474590oMo;
import X.C1475040oNX;
import X.C1475110oNe;
import X.C1476550oPy;
import X.C1476560oPz;
import X.C1476950oQc;
import X.C1477500oRV;
import X.C1481550oY2;
import X.C1483850obk;
import X.C1484160ocF;
import X.C1484690od6;
import X.C1484700od7;
import X.C1486830ogY;
import X.C1614906Dw;
import X.C1621630sBy;
import X.C183P;
import X.C1929407aL;
import X.C21047817Ib;
import X.C2320471Fla;
import X.C2359291HGy;
import X.C268930AZc;
import X.C274780Aj3;
import X.C302980BnR;
import X.C309990Byk;
import X.C428201en;
import X.C828000WTj;
import X.C828130WTw;
import X.C958670awg;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1446960neF;
import X.InterfaceC1462190o2o;
import X.InterfaceC1465010o7M;
import X.InterfaceC1465380o7x;
import X.InterfaceC1466620o9x;
import X.InterfaceC1469920oFH;
import X.InterfaceC1476330oPc;
import X.InterfaceC1484020oc1;
import X.InterfaceC1484970odY;
import X.InterfaceC1485280oe3;
import X.InterfaceC1710806gB;
import X.InterfaceC1721506hu;
import X.InterfaceC2344361Gj1;
import X.InterfaceC311580C3d;
import X.RunnableC1476280oPX;
import Y.ACListenerS257S0200000_30;
import Y.AConsumerS117S0100000_30;
import Y.ADListenerS434S0200000_30;
import android.animation.Animator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.BaseLiveGameDiscoverDialogFragment;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.OpenPlatformMgInfoModel;
import com.bytedance.android.live.broadcast.api.model.PreviewStatusInfo;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.preview.externalframework.placeholder.InterceptFrameLayout;
import com.bytedance.android.live.broadcast.preview.externalframework.placeholder.SimpleWidgetPlaceHolder;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.bytedance.android.live.broadcast.preview.ui.chooseuser.ChooseLimitUserListFragment;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.PreRoomCreateInfoRequestHandleTask;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.RoomCreateInfoRequestHandleTask;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.UserPermissionRequestHandleTask;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.v2.InOrderOtherComponentsLoadTask;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.v2.InOrderP0ComponentsLoadTask;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.v2.QuickStartOtherComponentsLoadTask;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.v2.QuickStartP0ComponentsLoadTask;
import com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.v2.StartCaptureAndRenderTask;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.live.broadcast.utils.ShareUtil;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel;
import com.bytedance.android.live.broadcast.widget.PreviewAnnouncementWidget;
import com.bytedance.android.live.broadcast.widget.PreviewDouPlusWidget;
import com.bytedance.android.live.broadcast.widget.PreviewGroupPurchaseWidget;
import com.bytedance.android.live.broadcast.widget.PreviewLittleGameWidget;
import com.bytedance.android.live.broadcast.widget.PreviewStickerWidget;
import com.bytedance.android.live.broadcast.widget.PreviewVisibilityTrialSchemaHandlerWidget;
import com.bytedance.android.live.broadcastgame.AudienceGameWidget;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.api.interactgame.InteractGameLocalStatusUtils;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse;
import com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.behavior.BaseToolbarInteractBehavior;
import com.bytedance.android.live.broadcastgame.opengame.AudiencePluginManager;
import com.bytedance.android.live.broadcastgame.opengame.debug.LynxDebugBridge;
import com.bytedance.android.live.broadcastgame.opengame.dialog.OpenGameReportDialog;
import com.bytedance.android.live.broadcastgame.opengame.dialog.OpenGameReportDialogV1;
import com.bytedance.android.live.broadcastgame.opengame.dialog.control.OpenControlDialogManager;
import com.bytedance.android.live.broadcastgame.opengame.lynx.LynxOpenPlugin;
import com.bytedance.android.live.broadcastgame.opengame.message.AnchorGameMessageChannel;
import com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod;
import com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo;
import com.bytedance.android.live.broadcastgame.opengame.openapi.PayMethod;
import com.bytedance.android.live.broadcastgame.opengame.panel.FullScreenOpenPanel;
import com.bytedance.android.live.broadcastgame.opengame.panel.OpenPanel;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.opengame.sonicgame.SonicGamePlugin;
import com.bytedance.android.live.broadcastgame.opengame.view.RewardMsgContainer;
import com.bytedance.android.live.broadcastgame.opengame.view.RewardMsgContainer$startHideCountdown$2;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.business.OpenFeatureListHandler;
import com.bytedance.android.live.broadcastgame.openplatform.miniapp.OpenOPAppHelper;
import com.bytedance.android.live.broadcastgame.openplatform.miniapp.card.IntroduceCardWidget;
import com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService;
import com.bytedance.android.live.broadcastgame.xplay.XplayControlService;
import com.bytedance.android.live.broadcastgame.xplay.XplayCoreService;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.broadcastgame.xplay.XplayPanelService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.core.utils.BaseAnimatorListener;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.MiniAppChooseContainerFragment;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceExplainCardWidget;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfInfoService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.toolbar.SnowToolbarContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.jsb.MiniGameCommonJsbContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.mount.LiveMgMountContextService;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.panel.PanelName;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.depend.xplay.PlayerEvent;
import com.bytedance.android.livesdk.announcement.AnnouncementViewModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.ReplayDetailSettingDialog;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.AnchorStickerWrapperWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarGroupPurchaseWidgetBehavior;
import com.bytedance.android.livesdk.interactivity.medialink.ui.MediaMultiAnchorWindowV2;
import com.bytedance.android.livesdk.log.model.FollowLog;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.lynx.tasm.navigator.LynxNavigator;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public class ALambdaS555S0200000_30 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(C958670awg c958670awg, C1474590oMo c1474590oMo, int i) {
        super(0);
        this.$t = i;
        this.l0 = c958670awg;
        this.l1 = c1474590oMo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(C1430760nE7 c1430760nE7, C1430760nE7<C1484700od7, Extra> c1430760nE72, C1484690od6 c1484690od6) {
        super(0);
        this.$t = c1484690od6;
        this.l0 = c1430760nE7;
        this.l1 = c1430760nE72;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(C1431600nFT c1431600nFT, Sticker sticker, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1431600nFT;
        this.l0 = sticker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(C1438930nRI c1438930nRI, Sticker sticker, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1438930nRI;
        this.l0 = sticker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(InterfaceC1446960neF interfaceC1446960neF, PreRoomCreateInfoRequestHandleTask preRoomCreateInfoRequestHandleTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1446960neF;
        this.l1 = preRoomCreateInfoRequestHandleTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(InterfaceC1446960neF interfaceC1446960neF, RoomCreateInfoRequestHandleTask roomCreateInfoRequestHandleTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1446960neF;
        this.l1 = roomCreateInfoRequestHandleTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(InterfaceC1446960neF interfaceC1446960neF, UserPermissionRequestHandleTask userPermissionRequestHandleTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1446960neF;
        this.l1 = userPermissionRequestHandleTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(InterfaceC1446960neF interfaceC1446960neF, InOrderOtherComponentsLoadTask inOrderOtherComponentsLoadTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1446960neF;
        this.l1 = inOrderOtherComponentsLoadTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(InterfaceC1446960neF interfaceC1446960neF, InOrderP0ComponentsLoadTask inOrderP0ComponentsLoadTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1446960neF;
        this.l1 = inOrderP0ComponentsLoadTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(InterfaceC1446960neF interfaceC1446960neF, QuickStartOtherComponentsLoadTask quickStartOtherComponentsLoadTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1446960neF;
        this.l1 = quickStartOtherComponentsLoadTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(InterfaceC1446960neF interfaceC1446960neF, QuickStartP0ComponentsLoadTask quickStartP0ComponentsLoadTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1446960neF;
        this.l1 = quickStartP0ComponentsLoadTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(InterfaceC1446960neF interfaceC1446960neF, StartCaptureAndRenderTask startCaptureAndRenderTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1446960neF;
        this.l1 = startCaptureAndRenderTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(InterfaceC1462190o2o interfaceC1462190o2o, C1472830oJy c1472830oJy, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC1462190o2o;
        this.l0 = c1472830oJy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(C1463260o4X c1463260o4X, SSGridLayoutManager sSGridLayoutManager, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1463260o4X;
        this.l0 = sSGridLayoutManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(C1463270o4Y c1463270o4Y, SSGridLayoutManager sSGridLayoutManager, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1463270o4Y;
        this.l0 = sSGridLayoutManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(C1464250o68 c1464250o68, C1463530o4y c1463530o4y, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1464250o68;
        this.l0 = c1463530o4y;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(InterfaceC1465380o7x interfaceC1465380o7x, IOException iOException, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1465380o7x;
        this.l1 = iOException;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(InterfaceC1465380o7x interfaceC1465380o7x, Exception exc, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1465380o7x;
        this.l1 = exc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(InterfaceC1465380o7x interfaceC1465380o7x, MalformedURLException malformedURLException, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1465380o7x;
        this.l1 = malformedURLException;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(InterfaceC1465380o7x interfaceC1465380o7x, InterfaceC1465380o7x interfaceC1465380o7x2, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l0 = interfaceC1465380o7x;
        this.l1 = interfaceC1465380o7x2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(C1467420oBF c1467420oBF, C1467100oAj c1467100oAj, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1467420oBF;
        this.l1 = c1467100oAj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(InterfaceC1469920oFH interfaceC1469920oFH, IOException iOException, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1469920oFH;
        this.l1 = iOException;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(InterfaceC1469920oFH interfaceC1469920oFH, Exception exc, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1469920oFH;
        this.l1 = exc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(InterfaceC1469920oFH interfaceC1469920oFH, MalformedURLException malformedURLException, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1469920oFH;
        this.l1 = malformedURLException;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(InterfaceC1469920oFH interfaceC1469920oFH, InterfaceC1469920oFH interfaceC1469920oFH2, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l0 = interfaceC1469920oFH;
        this.l1 = interfaceC1469920oFH2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(InterfaceC1476330oPc interfaceC1476330oPc, SonicGamePlugin sonicGamePlugin, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1476330oPc;
        this.l1 = sonicGamePlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(Context context, ReplayDetailSettingDialog replayDetailSettingDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = replayDetailSettingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(Uri uri, C1486830ogY c1486830ogY, int i) {
        super(0);
        this.$t = i;
        this.l0 = uri;
        this.l1 = c1486830ogY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(Uri uri, HybridDialog hybridDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = uri;
        this.l1 = hybridDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, IntroduceCardWidget<T> introduceCardWidget) {
        super(0);
        this.$t = introduceCardWidget;
        this.l0 = onClickListener;
        this.l1 = onClickListener2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(BaseLiveGameDiscoverDialogFragment baseLiveGameDiscoverDialogFragment, BaseLiveGameDiscoverDialogFragment baseLiveGameDiscoverDialogFragment2, Class<T> cls) {
        super(0);
        this.$t = cls;
        this.l1 = baseLiveGameDiscoverDialogFragment;
        this.l0 = baseLiveGameDiscoverDialogFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(OpenPlatformMgInfoModel openPlatformMgInfoModel, PreviewLittleGameWidget previewLittleGameWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = openPlatformMgInfoModel;
        this.l1 = previewLittleGameWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(StartLiveViewModel startLiveViewModel, PreviewVisibilityTrialSchemaHandlerWidget previewVisibilityTrialSchemaHandlerWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = startLiveViewModel;
        this.l1 = previewVisibilityTrialSchemaHandlerWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(IPreviewWidget iPreviewWidget, IPreviewWidget iPreviewWidget2, Class<T> cls) {
        super(0);
        this.$t = cls;
        this.l1 = iPreviewWidget;
        this.l0 = iPreviewWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(SimpleWidgetPlaceHolder simpleWidgetPlaceHolder, InterfaceC1721506hu interfaceC1721506hu, int i) {
        super(0);
        this.$t = i;
        this.l1 = simpleWidgetPlaceHolder;
        this.l0 = interfaceC1721506hu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(PreviewSimpleToolbarItem previewSimpleToolbarItem, RecyclerView.ViewHolder viewHolder, int i) {
        super(0);
        this.$t = i;
        this.l1 = previewSimpleToolbarItem;
        this.l0 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(ChooseLimitUserListFragment chooseLimitUserListFragment, StartLiveVisibilityContext startLiveVisibilityContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = chooseLimitUserListFragment;
        this.l0 = startLiveVisibilityContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(PreviewAnnouncementWidget previewAnnouncementWidget, AnnouncementViewModel announcementViewModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = previewAnnouncementWidget;
        this.l0 = announcementViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(PreviewDouPlusWidget previewDouPlusWidget, PreviewStatusInfo previewStatusInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = previewDouPlusWidget;
        this.l0 = previewStatusInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(PreviewGroupPurchaseWidget previewGroupPurchaseWidget, C428201en c428201en, int i) {
        super(0);
        this.$t = i;
        this.l1 = previewGroupPurchaseWidget;
        this.l0 = c428201en;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(PreviewStickerWidget previewStickerWidget, ImageModel imageModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = previewStickerWidget;
        this.l0 = imageModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(AudienceGameWidget audienceGameWidget, C0ACE c0ace, int i) {
        super(0);
        this.$t = i;
        this.l1 = audienceGameWidget;
        this.l0 = c0ace;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(MiniAppEntrancePermissionResponse miniAppEntrancePermissionResponse, MiniAppChooseContainerFragment miniAppChooseContainerFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppEntrancePermissionResponse;
        this.l1 = miniAppChooseContainerFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(AudiencePluginManager audiencePluginManager, C0ACE c0ace, int i) {
        super(0);
        this.$t = i;
        this.l1 = audiencePluginManager;
        this.l0 = c0ace;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(OpenGameReportDialog openGameReportDialog, OpenGameReportDialog openGameReportDialog2, List<C1459240ny3> list) {
        super(0);
        this.$t = list;
        this.l1 = openGameReportDialog;
        this.l0 = openGameReportDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(OpenGameReportDialogV1 openGameReportDialogV1, OpenGameReportDialogV1 openGameReportDialogV12, List<C1459240ny3> list) {
        super(0);
        this.$t = list;
        this.l1 = openGameReportDialogV1;
        this.l0 = openGameReportDialogV12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(LynxOpenPlugin lynxOpenPlugin, C1476560oPz c1476560oPz, int i) {
        super(0);
        this.$t = i;
        this.l1 = lynxOpenPlugin;
        this.l0 = c1476560oPz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(AnchorGameMessageChannel anchorGameMessageChannel, C0ACE c0ace, int i) {
        super(0);
        this.$t = i;
        this.l1 = anchorGameMessageChannel;
        this.l0 = c0ace;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(PayMethod payMethod, C0ACE c0ace, int i) {
        super(0);
        this.$t = i;
        this.l1 = payMethod;
        this.l0 = c0ace;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(FullScreenOpenPanel fullScreenOpenPanel, Ref.BooleanRef booleanRef, int i) {
        super(0);
        this.$t = i;
        this.l1 = fullScreenOpenPanel;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(OpenPanel openPanel, WindowManager.LayoutParams layoutParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = openPanel;
        this.l0 = layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(SonicGamePlugin sonicGamePlugin, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = sonicGamePlugin;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(SonicGamePlugin sonicGamePlugin, SonicGamePlugin sonicGamePlugin2, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l1 = sonicGamePlugin;
        this.l0 = sonicGamePlugin2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(RewardMsgContainer rewardMsgContainer, C1389905Pi c1389905Pi, int i) {
        super(0);
        this.$t = i;
        this.l1 = rewardMsgContainer;
        this.l0 = c1389905Pi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(OpenFeatureListHandler openFeatureListHandler, Ref.BooleanRef booleanRef, int i) {
        super(0);
        this.$t = i;
        this.l1 = openFeatureListHandler;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(OpenOPAppHelper.CheckOpenPlatformPluginRunningNode checkOpenPlatformPluginRunningNode, Room room, int i) {
        super(0);
        this.$t = i;
        this.l1 = checkOpenPlatformPluginRunningNode;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(OpenOPAppHelper.CheckToolbarConflictNode checkToolbarConflictNode, C1462120o2h c1462120o2h, int i) {
        super(0);
        this.$t = i;
        this.l1 = checkToolbarConflictNode;
        this.l0 = c1462120o2h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(IntroduceCardWidget introduceCardWidget, IntroduceCardWidget<C828130WTw> introduceCardWidget2, C1476950oQc c1476950oQc) {
        super(0);
        this.$t = c1476950oQc;
        this.l1 = introduceCardWidget;
        this.l0 = introduceCardWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(XplayControlService xplayControlService, C0ACE c0ace, int i) {
        super(0);
        this.$t = i;
        this.l1 = xplayControlService;
        this.l0 = c0ace;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(XplayPanelService xplayPanelService, C0ACE c0ace, int i) {
        super(0);
        this.$t = i;
        this.l1 = xplayPanelService;
        this.l0 = c0ace;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(XplayPanelService xplayPanelService, C1477500oRV c1477500oRV, int i) {
        super(0);
        this.$t = i;
        this.l1 = xplayPanelService;
        this.l0 = c1477500oRV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(XplayPanelService xplayPanelService, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = xplayPanelService;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(AudienceExplainCardContextService audienceExplainCardContextService, ShelfInfo shelfInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = audienceExplainCardContextService;
        this.l0 = shelfInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(AudienceExplainCardWidget audienceExplainCardWidget, AudienceExplainCardWidget<C1470520oGF> audienceExplainCardWidget2, C1471910oIU c1471910oIU) {
        super(0);
        this.$t = c1471910oIU;
        this.l1 = audienceExplainCardWidget;
        this.l0 = audienceExplainCardWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(AudienceExplainCardWidget audienceExplainCardWidget, AudienceExplainCardWidget<Object> audienceExplainCardWidget2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = audienceExplainCardWidget;
        this.l0 = audienceExplainCardWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(MiniGameCommonJsbContextService miniGameCommonJsbContextService, MiniGameCommonJsbContextService miniGameCommonJsbContextService2, Function1<? super JsonObject, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = miniGameCommonJsbContextService;
        this.l0 = miniGameCommonJsbContextService2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(LiveMgMountContextService liveMgMountContextService, C1467750oBm c1467750oBm, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveMgMountContextService;
        this.l0 = c1467750oBm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(AnchorStickerWrapperWidget anchorStickerWrapperWidget, RoomDecoration roomDecoration, int i) {
        super(0);
        this.$t = i;
        this.l1 = anchorStickerWrapperWidget;
        this.l0 = roomDecoration;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(ToolbarGroupPurchaseWidgetBehavior toolbarGroupPurchaseWidgetBehavior, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = toolbarGroupPurchaseWidgetBehavior;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2, User user, int i) {
        super(0);
        this.$t = i;
        this.l1 = mediaMultiAnchorWindowV2;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(IMessageManager iMessageManager, OnMessageListener onMessageListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMessageManager;
        this.l0 = onMessageListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(Throwable th, C1475110oNe c1475110oNe, int i) {
        super(0);
        this.$t = i;
        this.l0 = th;
        this.l1 = c1475110oNe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(Function0 function0, Function0<Unit> function02, StartLiveVisibilityContext startLiveVisibilityContext) {
        super(0);
        this.$t = startLiveVisibilityContext;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(Function0 function0, Function0<Unit> function02, InteractGameContext interactGameContext) {
        super(0);
        this.$t = interactGameContext;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(Function0 function0, Function0<Unit> function02, AudienceShelfInfoService audienceShelfInfoService) {
        super(0);
        this.$t = audienceShelfInfoService;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(Ref.ObjectRef objectRef, Ref.ObjectRef<Disposable> objectRef2, XplayPanelService xplayPanelService) {
        super(0);
        this.$t = xplayPanelService;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(JSONObject jSONObject, LynxDebugBridge lynxDebugBridge, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = lynxDebugBridge;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        return ((BaseLiveGameDiscoverDialogFragment) aLambdaS555S0200000_30.l1).getDataContextInternal((Class) aLambdaS555S0200000_30.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1446960neF) aLambdaS555S0200000_30.l0).LIZ((InOrderP0ComponentsLoadTask) aLambdaS555S0200000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1446960neF) aLambdaS555S0200000_30.l0).LIZ((QuickStartOtherComponentsLoadTask) aLambdaS555S0200000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1446960neF) aLambdaS555S0200000_30.l0).LIZ((QuickStartP0ComponentsLoadTask) aLambdaS555S0200000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1446960neF) aLambdaS555S0200000_30.l0).LIZ((StartCaptureAndRenderTask) aLambdaS555S0200000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((BaseToolbarInteractBehavior) aLambdaS555S0200000_30.l1).onClick((View) aLambdaS555S0200000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((com.bytedance.android.live.broadcastgame.opengame.control.out_report.OpenGameReportDialog) aLambdaS555S0200000_30.l1).addData((List) aLambdaS555S0200000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1465380o7x) aLambdaS555S0200000_30.l0).onError((MalformedURLException) aLambdaS555S0200000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1465380o7x) aLambdaS555S0200000_30.l0).onError((IOException) aLambdaS555S0200000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1465380o7x) aLambdaS555S0200000_30.l0).onError((Exception) aLambdaS555S0200000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((OpenGameReportDialogV1) aLambdaS555S0200000_30.l1).addData((List) aLambdaS555S0200000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1446960neF) aLambdaS555S0200000_30.l0).LIZIZ((PreRoomCreateInfoRequestHandleTask) aLambdaS555S0200000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((XplayPanelService) aLambdaS555S0200000_30.l1).c.LJLIIIL((C1477500oRV) aLambdaS555S0200000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1446960neF) aLambdaS555S0200000_30.l0).LIZIZ((RoomCreateInfoRequestHandleTask) aLambdaS555S0200000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((IMessageManager) aLambdaS555S0200000_30.l1).removeMessageListener((OnMessageListener) aLambdaS555S0200000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((IMessageManager) aLambdaS555S0200000_30.l1).removeMessageListener((OnMessageListener) aLambdaS555S0200000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1446960neF) aLambdaS555S0200000_30.l0).LIZIZ((UserPermissionRequestHandleTask) aLambdaS555S0200000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1469920oFH) aLambdaS555S0200000_30.l0).onError((MalformedURLException) aLambdaS555S0200000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1469920oFH) aLambdaS555S0200000_30.l0).onError((IOException) aLambdaS555S0200000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1469920oFH) aLambdaS555S0200000_30.l0).onError((Exception) aLambdaS555S0200000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((AudienceExplainCardContextService) aLambdaS555S0200000_30.l1).LJIIIIZZ((ShelfInfo) aLambdaS555S0200000_30.l0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1446960neF) aLambdaS555S0200000_30.l0).LIZ((InOrderOtherComponentsLoadTask) aLambdaS555S0200000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1484020oc1) Annie.LJIIIZ(InterfaceC1484020oc1.class, "host")).LJIILL(((Uri) aLambdaS555S0200000_30.l0).toString(), (C1486830ogY) aLambdaS555S0200000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        Function0 function0 = (Function0) aLambdaS555S0200000_30.l0;
        if (function0 != null) {
            function0.invoke();
        }
        ((StartLiveVisibilityContext) aLambdaS555S0200000_30.l1).bl1().LIZIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        Function0 function0 = (Function0) aLambdaS555S0200000_30.l0;
        if (function0 != null) {
            function0.invoke();
        }
        ((StartLiveVisibilityContext) aLambdaS555S0200000_30.l1).cl1().LIZIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((PreviewAnnouncementWidget) aLambdaS555S0200000_30.l1).Ch(((AnnouncementViewModel) aLambdaS555S0200000_30.l0).f6226m.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((PreviewDouPlusWidget) aLambdaS555S0200000_30.l1).zh(((PreviewStatusInfo) aLambdaS555S0200000_30.l0).status());
        ((PreviewDouPlusWidget) aLambdaS555S0200000_30.l1).r = ((PreviewStatusInfo) aLambdaS555S0200000_30.l0).status();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        int iIntValue;
        PreviewGroupPurchaseWidget previewGroupPurchaseWidget = (PreviewGroupPurchaseWidget) aLambdaS555S0200000_30.l1;
        Integer numLIZ = ((C428201en) aLambdaS555S0200000_30.l0).LIZ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        previewGroupPurchaseWidget.Eh(iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        C1441490nVQ c1441490nVQ = ((PreviewStickerWidget) aLambdaS555S0200000_30.l1).h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIIL((ImageModel) aLambdaS555S0200000_30.l0, R.drawable.__res_0x7f086bbb, null, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        Context context = ((AudienceGameWidget) aLambdaS555S0200000_30.l1).context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        new OpenControlDialogManager(context).LIZJ((C0ACE) aLambdaS555S0200000_30.l0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((Function0) aLambdaS555S0200000_30.l0).invoke();
        InteractGameContext interactGameContext = (InteractGameContext) aLambdaS555S0200000_30.l1;
        if (interactGameContext != null) {
            interactGameContext.i = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1465380o7x) aLambdaS555S0200000_30.l0).onSuccess((String) ((Ref.ObjectRef) aLambdaS555S0200000_30.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        String strLIZ;
        LynxOpenPlugin lynxOpenPlugin = (LynxOpenPlugin) aLambdaS555S0200000_30.l1;
        C1476550oPy c1476550oPyLIZ = ((C1476560oPz) aLambdaS555S0200000_30.l0).LIZ();
        if (c1476550oPyLIZ != null) {
            strLIZ = c1476550oPyLIZ.LIZ();
        } else {
            strLIZ = null;
        }
        lynxOpenPlugin.LJJIFFI(strLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        OpenControlDialogManager openControlDialogManager = new OpenControlDialogManager(((PayMethod) aLambdaS555S0200000_30.l1).b.getPanelContext());
        C0ACE c0ace = (C0ACE) aLambdaS555S0200000_30.l0;
        Intrinsics.checkNotNull(c0ace);
        openControlDialogManager.LIZJ(c0ace, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        OpenControlDialogManager openControlDialogManager = new OpenControlDialogManager(((C1475040oNX) aLambdaS555S0200000_30.l1).b.getPanelContext());
        C0ACE c0ace = (C0ACE) aLambdaS555S0200000_30.l0;
        Intrinsics.checkNotNull(c0ace);
        openControlDialogManager.LIZJ(c0ace, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        Window window = ((OpenPanel) aLambdaS555S0200000_30.l1).getWindow();
        if (window != null) {
            window.setAttributes((WindowManager.LayoutParams) aLambdaS555S0200000_30.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        Window window = ((OpenPanel) aLambdaS555S0200000_30.l1).getWindow();
        if (window != null) {
            window.setAttributes((WindowManager.LayoutParams) aLambdaS555S0200000_30.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        IntroduceCardWidget introduceCardWidget = (IntroduceCardWidget) aLambdaS555S0200000_30.l1;
        introduceCardWidget.d = true;
        InterfaceC2344361Gj1 interfaceC2344361Gj1 = (InterfaceC2344361Gj1) introduceCardWidget.f.getValue();
        if (interfaceC2344361Gj1 != null) {
            interfaceC2344361Gj1.requestShow(introduceCardWidget);
        }
        ((C1476950oQc) aLambdaS555S0200000_30.l0).LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        C1463260o4X c1463260o4X = (C1463260o4X) aLambdaS555S0200000_30.l1;
        SSGridLayoutManager sSGridLayoutManager = (SSGridLayoutManager) aLambdaS555S0200000_30.l0;
        C1463260o4X.uV(sSGridLayoutManager, c1463260o4X.l, new ALambdaS914S0100000_30(c1463260o4X, 691), new ALambdaS606S0200000_30(c1463260o4X, sSGridLayoutManager, 5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        C1463270o4Y c1463270o4Y = (C1463270o4Y) aLambdaS555S0200000_30.l1;
        C1463270o4Y.vV((SSGridLayoutManager) aLambdaS555S0200000_30.l0, c1463270o4Y.A, new ALambdaS914S0100000_30(c1463270o4Y, 693), new ALambdaS967S0100000_30(c1463270o4Y, 68));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        C1465310o7q.LJI("启动小游戏, 命中购物车互斥逻辑", "OpenOPAppHelper");
        ((OpenOPAppHelper.CheckMiniGameToolbarConflictNode) aLambdaS555S0200000_30.l1).LIZ.LIZIZ();
        ((C1462120o2h) aLambdaS555S0200000_30.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        C1465310o7q.LJI("启动小程序, 命中购物车互斥逻辑", "OpenOPAppHelper");
        ((OpenOPAppHelper.CheckToolbarConflictNode) aLambdaS555S0200000_30.l1).LIZIZ.LIZIZ();
        ((C1462120o2h) aLambdaS555S0200000_30.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        View.OnClickListener onClickListener = (View.OnClickListener) aLambdaS555S0200000_30.l0;
        if (onClickListener != null) {
            C828000WTj c828000WTj = ((IntroduceCardWidget) aLambdaS555S0200000_30.l1).e;
            Intrinsics.checkNotNull(c828000WTj, "null cannot be cast to non-null type android.view.View");
            onClickListener.onClick(c828000WTj);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        View.OnClickListener onClickListener = (View.OnClickListener) aLambdaS555S0200000_30.l0;
        if (onClickListener != null) {
            C828000WTj c828000WTj = ((IntroduceCardWidget) aLambdaS555S0200000_30.l1).e;
            Intrinsics.checkNotNull(c828000WTj, "null cannot be cast to non-null type android.view.View");
            onClickListener.onClick(c828000WTj);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        C1438930nRI c1438930nRI = (C1438930nRI) aLambdaS555S0200000_30.l1;
        C1463530o4y c1463530o4y = c1438930nRI.b;
        if (c1463530o4y != null) {
            c1463530o4y.LIZ();
        }
        c1438930nRI.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        XplayControlService xplayControlService = (XplayControlService) aLambdaS555S0200000_30.l1;
        xplayControlService.d.LIZJ((C0ACE) aLambdaS555S0200000_30.l0, xplayControlService.a.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        OpenControlDialogManager openControlDialogManager = new OpenControlDialogManager(((XplayPanelService) aLambdaS555S0200000_30.l1).a.LIZ);
        C0ACE c0ace = (C0ACE) aLambdaS555S0200000_30.l0;
        Intrinsics.checkNotNull(c0ace);
        openControlDialogManager.LIZJ(c0ace, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        C268930AZc.LIZJ("MiniAppEntranceClickHandler", "toolbar mutex, user confirm replace");
        ((InterfaceC1462190o2o) aLambdaS555S0200000_30.l1).LIZIZ();
        ((C1472830oJy) aLambdaS555S0200000_30.l0).LIZ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1469920oFH) aLambdaS555S0200000_30.l0).onSuccess((String) ((Ref.ObjectRef) aLambdaS555S0200000_30.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((AudienceExplainCardWidget) aLambdaS555S0200000_30.l1).b.LJFF();
        ((C1471910oIU) aLambdaS555S0200000_30.l0).LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((AudienceExplainCardWidget) aLambdaS555S0200000_30.l1).b.LJFF();
        ((C1471910oIU) aLambdaS555S0200000_30.l0).LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        AudienceExplainCardWidget audienceExplainCardWidget = (AudienceExplainCardWidget) aLambdaS555S0200000_30.l1;
        InterfaceC2344361Gj1 interfaceC2344361Gj1 = audienceExplainCardWidget.c;
        if (interfaceC2344361Gj1 != null) {
            interfaceC2344361Gj1.LIZIZ(audienceExplainCardWidget, C1614906Dw.LIZ);
        }
        ((Function0) aLambdaS555S0200000_30.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        LiveMgMountContextService liveMgMountContextService = (LiveMgMountContextService) aLambdaS555S0200000_30.l1;
        C1467750oBm c1467750oBm = (C1467750oBm) aLambdaS555S0200000_30.l0;
        LiveMgMountContextService.LJIIIIZZ(liveMgMountContextService, c1467750oBm.LJ, c1467750oBm.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        LiveMgMountContextService liveMgMountContextService = (LiveMgMountContextService) aLambdaS555S0200000_30.l1;
        C1467750oBm c1467750oBm = (C1467750oBm) aLambdaS555S0200000_30.l0;
        LiveMgMountContextService.LJIIIIZZ(liveMgMountContextService, c1467750oBm.LJ, c1467750oBm.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        LiveMgMountContextService liveMgMountContextService = (LiveMgMountContextService) aLambdaS555S0200000_30.l1;
        C1467750oBm c1467750oBm = (C1467750oBm) aLambdaS555S0200000_30.l0;
        LiveMgMountContextService.LJIIIIZZ(liveMgMountContextService, c1467750oBm.LJ, c1467750oBm.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        LiveMgMountContextService liveMgMountContextService = (LiveMgMountContextService) aLambdaS555S0200000_30.l1;
        C1467750oBm c1467750oBm = (C1467750oBm) aLambdaS555S0200000_30.l0;
        LiveMgMountContextService.LJIIIIZZ(liveMgMountContextService, c1467750oBm.LJ, c1467750oBm.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((AnchorStickerWrapperWidget) aLambdaS555S0200000_30.l1).Ig((RoomDecoration) aLambdaS555S0200000_30.l0);
        ((AnchorStickerWrapperWidget) aLambdaS555S0200000_30.l1).vh((RoomDecoration) aLambdaS555S0200000_30.l0);
        ((AnchorStickerWrapperWidget) aLambdaS555S0200000_30.l1).Dh();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((AnchorStickerWrapperWidget) aLambdaS555S0200000_30.l1).S0((RoomDecoration) aLambdaS555S0200000_30.l0);
        ((AnchorStickerWrapperWidget) aLambdaS555S0200000_30.l1).Dh();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((C1413060mlZ) aLambdaS555S0200000_30.l1).finishWithSuccess();
        C1413060mlZ c1413060mlZ = (C1413060mlZ) aLambdaS555S0200000_30.l1;
        CallContext callContext = (CallContext) aLambdaS555S0200000_30.l0;
        c1413060mlZ.getClass();
        Context context = callContext.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        String strLIZ = ((C1484700od7) ((C1430760nE7) aLambdaS555S0200000_30.l0).data).LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        C1484690od6 c1484690od6 = (C1484690od6) aLambdaS555S0200000_30.l1;
        ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
        if (iLiveShareService != null) {
            C1484160ocF c1484160ocFLIZIZ = ShareUtil.LIZIZ(strLIZ, c1484690od6, 10);
            AnnounceChooseViewModel.f5657J.getClass();
            iLiveShareService.share(c1484160ocFLIZIZ, AnnounceChooseViewModel.L, LiveShareType.SHARE_DIALOG, new C1483850obk() { // from class: X.0BY1
                @Override // X.C1483850obk, X.C14NT
                public final void LIZ(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.C1483850obk, X.InterfaceC1440310nTW
                public final void LIZIZ(String platform, String shareType, Map<String, ? extends List<String>> map) {
                    Intrinsics.checkNotNullParameter(platform, "platform");
                    Intrinsics.checkNotNullParameter(shareType, "shareType");
                }

                @Override // X.C1483850obk
                public final void LIZLLL(String channel) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                }

                @Override // X.C1483850obk, X.C14NT
                public final void onSuccess(String platform, String shareType) {
                    Intrinsics.checkNotNullParameter(platform, "platform");
                    Intrinsics.checkNotNullParameter(shareType, "shareType");
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((StartLiveViewModel) aLambdaS555S0200000_30.l0).Rl1().setValue(11);
        ToastUtil.centerToast(R.string.__res_0x7f11abbe);
        LiveLoadingDialog liveLoadingDialog = ((PreviewVisibilityTrialSchemaHandlerWidget) aLambdaS555S0200000_30.l1).v;
        if (liveLoadingDialog != null) {
            liveLoadingDialog.dismiss();
        }
        ALogger.i(((PreviewVisibilityTrialSchemaHandlerWidget) aLambdaS555S0200000_30.l1).p, "updateAllVisibilityUsers success");
        ((StartLiveViewModel) aLambdaS555S0200000_30.l0).pm1().setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        Context panelContext;
        PluginContext context;
        InterfaceC1465010o7M interfaceC1465010o7M = ((AudiencePluginManager) aLambdaS555S0200000_30.l1).f;
        if (interfaceC1465010o7M == null || (context = interfaceC1465010o7M.getContext()) == null || (panelContext = context.getPanelContext()) == null) {
            panelContext = ((AudiencePluginManager) aLambdaS555S0200000_30.l1).b;
        }
        OpenControlDialogManager openControlDialogManager = new OpenControlDialogManager(panelContext);
        C0ACE c0ace = (C0ACE) aLambdaS555S0200000_30.l0;
        Intrinsics.checkNotNull(c0ace);
        openControlDialogManager.LIZJ(c0ace, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        InterceptFrameLayout interceptFrameLayout;
        ViewGroup viewGroup = ((SimpleWidgetPlaceHolder) aLambdaS555S0200000_30.l1).q;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("placeHolderView");
            viewGroup = null;
        }
        if ((viewGroup instanceof InterceptFrameLayout) && (interceptFrameLayout = (InterceptFrameLayout) viewGroup) != null && interceptFrameLayout.getIntercept()) {
            ViewGroup viewGroup3 = ((SimpleWidgetPlaceHolder) aLambdaS555S0200000_30.l1).q;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("placeHolderView");
            } else {
                viewGroup2 = viewGroup3;
            }
            viewGroup2.performClick();
        } else {
            ((InterfaceC1721506hu) aLambdaS555S0200000_30.l0).getView().performClick();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        OpenControlDialogManager openControlDialogManager = new OpenControlDialogManager(((AnchorGameMessageChannel) aLambdaS555S0200000_30.l1).LJII.getContext().getContext());
        C0ACE c0ace = (C0ACE) aLambdaS555S0200000_30.l0;
        Intrinsics.checkNotNull(c0ace);
        openControlDialogManager.LIZJ(c0ace, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS555S0200000_30 aLambdaS555S0200000_30) throws JSONException {
        Throwable th = (Throwable) aLambdaS555S0200000_30.l0;
        if (th instanceof TimeoutException) {
            C1475110oNe c1475110oNe = (C1475110oNe) aLambdaS555S0200000_30.l1;
            OpenApiErrorInfo openApiErrorInfo = OpenApiErrorInfo.NET_REQUEST_TIMEOUT;
            int i = BaseOpenMethod.g;
            c1475110oNe.LJIILIIL(openApiErrorInfo, null);
        } else {
            ((C1475110oNe) aLambdaS555S0200000_30.l1).LJIILIIL(OpenApiErrorInfo.NETWORK_ERROR, th);
            ALogger.d("NetworkRequestMethod", ((Throwable) aLambdaS555S0200000_30.l0).toString());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        PreviewSimpleToolbarItem previewSimpleToolbarItem = (PreviewSimpleToolbarItem) aLambdaS555S0200000_30.l1;
        String str = previewSimpleToolbarItem.C;
        if (str != null) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) aLambdaS555S0200000_30.l0;
            if (str.length() > 0 && previewSimpleToolbarItem.D > 0) {
                new C1438120nPz().LIZ(viewHolder.itemView, previewSimpleToolbarItem.D, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        InterfaceC1466620o9x interfaceC1466620o9xX3 = ((FullScreenOpenPanel) aLambdaS555S0200000_30.l1).X3();
        if (interfaceC1466620o9xX3 != null) {
            interfaceC1466620o9xX3.onPanelFromLockScreen();
        }
        FullScreenOpenPanel fullScreenOpenPanel = (FullScreenOpenPanel) aLambdaS555S0200000_30.l1;
        fullScreenOpenPanel.o = true;
        ((Ref.BooleanRef) aLambdaS555S0200000_30.l0).element = false;
        if (fullScreenOpenPanel.isAnchor()) {
            FullScreenOpenPanel fullScreenOpenPanel2 = (FullScreenOpenPanel) aLambdaS555S0200000_30.l1;
            fullScreenOpenPanel2.q = true;
            fullScreenOpenPanel2.a4(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((InterfaceC1476330oPc) aLambdaS555S0200000_30.l0).hideDoubleBallLoading();
        ((InterfaceC1476330oPc) aLambdaS555S0200000_30.l0).updateDialogBackground(true);
        SonicGamePlugin sonicGamePlugin = (SonicGamePlugin) aLambdaS555S0200000_30.l1;
        sonicGamePlugin.getClass();
        C1465310o7q.LJFF("LiveBasePlugin", "onStartSucceed");
        sonicGamePlugin.c.getRuntime().LJIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        C1465310o7q.LJFF("SonicGamePlugin", "last panel is destroyed, make a new one");
        ((SonicGamePlugin) aLambdaS555S0200000_30.l1).LJIILIIL();
        ((SonicGamePlugin) aLambdaS555S0200000_30.l1).LJIJJLI();
        ((SonicGamePlugin) aLambdaS555S0200000_30.l1).onShow((Map) aLambdaS555S0200000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        RewardMsgContainer rewardMsgContainer = (RewardMsgContainer) aLambdaS555S0200000_30.l1;
        rewardMsgContainer.getClass();
        TimonTransmit.android_view_View_postDelayed(rewardMsgContainer, new RunnableC1476280oPX(rewardMsgContainer), 2000L);
        RewardMsgContainer rewardMsgContainer2 = (RewardMsgContainer) aLambdaS555S0200000_30.l1;
        if (rewardMsgContainer2.g == null) {
            rewardMsgContainer2.g = new RewardMsgContainer$startHideCountdown$2(rewardMsgContainer2);
        }
        TimonTransmit.android_view_View_postDelayed(rewardMsgContainer2, rewardMsgContainer2.g, 5000L);
        ((RewardMsgContainer) aLambdaS555S0200000_30.l1).LIZIZ(((C1389905Pi) aLambdaS555S0200000_30.l0).LJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        String str = ((ChooseLimitUserListFragment) aLambdaS555S0200000_30.l1).TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start load more ");
        sb.append(((ChooseLimitUserListFragment) aLambdaS555S0200000_30.l1).mSelectedFilter);
        ALogger.d(str, StringBuilderCache.release(sb));
        ((StartLiveVisibilityContext) aLambdaS555S0200000_30.l0).zl1(((ChooseLimitUserListFragment) aLambdaS555S0200000_30.l1).mSelectedFilter);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        RewardMsgContainer rewardMsgContainer = (RewardMsgContainer) aLambdaS555S0200000_30.l1;
        rewardMsgContainer.getClass();
        TimonTransmit.android_view_View_postDelayed(rewardMsgContainer, new RunnableC1476280oPX(rewardMsgContainer), 2000L);
        RewardMsgContainer rewardMsgContainer2 = (RewardMsgContainer) aLambdaS555S0200000_30.l1;
        if (rewardMsgContainer2.g == null) {
            rewardMsgContainer2.g = new RewardMsgContainer$startHideCountdown$2(rewardMsgContainer2);
        }
        TimonTransmit.android_view_View_postDelayed(rewardMsgContainer2, rewardMsgContainer2.g, 5000L);
        ((RewardMsgContainer) aLambdaS555S0200000_30.l1).LIZIZ(((C1389905Pi) aLambdaS555S0200000_30.l0).LJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((OpenFeatureListHandler) aLambdaS555S0200000_30.l1).LIZIZ.al1().LIZJ();
        ((Ref.BooleanRef) aLambdaS555S0200000_30.l0).element = ((OpenFeatureListHandler) aLambdaS555S0200000_30.l1).LIZJ();
        if (!((Ref.BooleanRef) aLambdaS555S0200000_30.l0).element) {
            ((OpenFeatureListHandler) aLambdaS555S0200000_30.l1).LIZIZ.el1(true);
            C1465310o7q.LJI("no local cache, loading", "OpenFeatureListHandler");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        OpenPlatformMonitorUtils.LJIIL(((OpenOPAppHelper.CheckOpenPlatformPluginRunningNode) aLambdaS555S0200000_30.l1).LIZ, new C1465630o8M((Room) aLambdaS555S0200000_30.l0, "anchor", 12), 1, 101, "已有小程序/小游戏在运行中，用户不切换");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        C1465390o7y c1465390o7y = ((XplayCoreService) aLambdaS555S0200000_30.l1).e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("game exit: code: ");
        sb.append(((PlayerEvent) aLambdaS555S0200000_30.l0).getCode());
        sb.append(", data: ");
        sb.append(((PlayerEvent) aLambdaS555S0200000_30.l0).getData());
        c1465390o7y.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        C1465390o7y c1465390o7y = ((XplayCoreService) aLambdaS555S0200000_30.l1).e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("game exit: code: ");
        sb.append(((PlayerEvent) aLambdaS555S0200000_30.l0).getCode());
        sb.append(", data: ");
        sb.append(((PlayerEvent) aLambdaS555S0200000_30.l0).getData());
        c1465390o7y.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        C1465390o7y c1465390o7y = ((XplayCoreService) aLambdaS555S0200000_30.l1).e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("game exit: code: ");
        sb.append(((PlayerEvent) aLambdaS555S0200000_30.l0).getCode());
        sb.append(", data: ");
        sb.append(((PlayerEvent) aLambdaS555S0200000_30.l0).getData());
        c1465390o7y.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        C1465390o7y c1465390o7y = ((XplayCoreService) aLambdaS555S0200000_30.l1).e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("game exit: code: ");
        sb.append(((PlayerEvent) aLambdaS555S0200000_30.l0).getCode());
        sb.append(", data: ");
        sb.append(((PlayerEvent) aLambdaS555S0200000_30.l0).getData());
        c1465390o7y.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        C1465390o7y c1465390o7y = ((XplayCoreService) aLambdaS555S0200000_30.l1).e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("game exit: code: ");
        sb.append(((PlayerEvent) aLambdaS555S0200000_30.l0).getCode());
        sb.append(", data: ");
        sb.append(((PlayerEvent) aLambdaS555S0200000_30.l0).getData());
        c1465390o7y.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        C1465390o7y c1465390o7y = ((XplayPanelService) aLambdaS555S0200000_30.l1).f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((Number) ((Pair) aLambdaS555S0200000_30.l0).getFirst()).intValue());
        sb.append(", ");
        sb.append((String) ((Pair) aLambdaS555S0200000_30.l0).getSecond());
        c1465390o7y.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(((C1431600nFT) aLambdaS555S0200000_30.l1).d).LIZ().removeCurrentSticker(C1431860nFt.LIZLLL, (Sticker) aLambdaS555S0200000_30.l0, "tryApplySticker_changeSelectSticker_replace");
        ((C1431600nFT) aLambdaS555S0200000_30.l1).Zk1();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((AudienceExplainCardWidget) aLambdaS555S0200000_30.l1).b.setPivotX(0.0f);
        ((AudienceExplainCardWidget) aLambdaS555S0200000_30.l1).b.setPivotY(r1.getHeight());
        AudienceExplainCardWidget audienceExplainCardWidget = (AudienceExplainCardWidget) aLambdaS555S0200000_30.l1;
        Animator animator = audienceExplainCardWidget.g;
        if (animator != null) {
            BaseAnimatorListener baseAnimatorListener = (BaseAnimatorListener) aLambdaS555S0200000_30.l0;
            AnimatorUtilsKt.doOnEnd(animator, new ALambdaS914S0100000_30(audienceExplainCardWidget, (AudienceExplainCardWidget<C1470520oGF>) 943));
            if (baseAnimatorListener != null) {
                TimonTransmit.android_animation_Animator_addListener(animator, baseAnimatorListener);
            }
            animator.start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        AudienceExplainCardWidget audienceExplainCardWidget = (AudienceExplainCardWidget) aLambdaS555S0200000_30.l1;
        Animator animator = audienceExplainCardWidget.f;
        if (animator != null) {
            BaseAnimatorListener baseAnimatorListener = (BaseAnimatorListener) aLambdaS555S0200000_30.l0;
            AnimatorUtilsKt.doOnEnd(animator, new ALambdaS914S0100000_30(audienceExplainCardWidget, (AudienceExplainCardWidget<C1470520oGF>) 944));
            if (baseAnimatorListener != null) {
                TimonTransmit.android_animation_Animator_addListener(animator, baseAnimatorListener);
            }
            animator.start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((LiveMgMountContextService) ((MiniGameCommonJsbContextService) aLambdaS555S0200000_30.l1).getOpenPlatformContext().LIZIZ(LiveMgMountContextService.class)).LJIJ(new ALambdaS503S0200000_30((Function1) aLambdaS555S0200000_30.l0, (Function1<? super JsonObject, Unit>) aLambdaS555S0200000_30.l1, (MiniGameCommonJsbContextService) 109));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((ToolbarGroupPurchaseWidgetBehavior) aLambdaS555S0200000_30.l1).j = true;
        C2359291HGy.LIZLLL().sendLog("livesdk_promotion_guide_bubble_click", ((ToolbarGroupPurchaseWidgetBehavior) aLambdaS555S0200000_30.l1).k, new Object[0]);
        ((ToolbarGroupPurchaseWidgetBehavior) aLambdaS555S0200000_30.l1).onClick((View) aLambdaS555S0200000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        String strOptString = ((JSONObject) aLambdaS555S0200000_30.l0).optString("url");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        C1465310o7q.LIZJ("anchor", strOptString);
        Function3<? super String, ? super String, ? super String, Unit> function3 = ((LynxDebugBridge) aLambdaS555S0200000_30.l1).LIZJ;
        if (function3 != null) {
            String strOptString2 = ((JSONObject) aLambdaS555S0200000_30.l0).optString("prefix");
            String str = "";
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            String strOptString3 = ((JSONObject) aLambdaS555S0200000_30.l0).optString("url");
            if (strOptString3 == null) {
                strOptString3 = "";
            }
            String strOptString4 = ((JSONObject) aLambdaS555S0200000_30.l0).optString("configPath");
            if (strOptString4 != null) {
                str = strOptString4;
            }
            function3.invoke(strOptString2, strOptString3, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        String strOptString = ((JSONObject) aLambdaS555S0200000_30.l0).optString("url");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        C1465310o7q.LIZJ("audience", strOptString);
        Function3<? super String, ? super String, ? super String, Unit> function3 = ((LynxDebugBridge) aLambdaS555S0200000_30.l1).LIZJ;
        if (function3 != null) {
            String strOptString2 = ((JSONObject) aLambdaS555S0200000_30.l0).optString("prefix");
            String str = "";
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            String strOptString3 = ((JSONObject) aLambdaS555S0200000_30.l0).optString("url");
            if (strOptString3 == null) {
                strOptString3 = "";
            }
            String strOptString4 = ((JSONObject) aLambdaS555S0200000_30.l0).optString("configPath");
            if (strOptString4 != null) {
                str = strOptString4;
            }
            function3.invoke(strOptString2, strOptString3, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS555S0200000_30 aLambdaS555S0200000_30) throws JSONException {
        if (((C958670awg) aLambdaS555S0200000_30.l0).LIZ() >= 1) {
            Iterator<Integer> it = new IntRange(1, ((C958670awg) aLambdaS555S0200000_30.l0).LIZ()).iterator();
            while (it.hasNext()) {
                ((IntIterator) it).nextInt();
                LynxNavigator.inst().goBack();
            }
            ((C1474590oMo) aLambdaS555S0200000_30.l1).LJIIZILJ(null);
        } else {
            C1474590oMo c1474590oMo = (C1474590oMo) aLambdaS555S0200000_30.l1;
            OpenApiErrorInfo openApiErrorInfo = OpenApiErrorInfo.INCORRECT_PARAMS;
            int i = BaseOpenMethod.g;
            c1474590oMo.LJIILIIL(openApiErrorInfo, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        FullScreenOpenPanel fullScreenOpenPanel;
        InterfaceC1476330oPc interfaceC1476330oPc = ((SonicGamePlugin) aLambdaS555S0200000_30.l1).K;
        if ((interfaceC1476330oPc instanceof FullScreenOpenPanel) && (fullScreenOpenPanel = (FullScreenOpenPanel) interfaceC1476330oPc) != null && fullScreenOpenPanel.q) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call onShow on ");
            sb.append((Activity) aLambdaS555S0200000_30.l0);
            sb.append(" resume");
            C1465310o7q.LJFF("SonicGamePlugin", StringBuilderCache.release(sb));
            ((SonicGamePlugin) aLambdaS555S0200000_30.l1).onShow(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, io.reactivex.disposables.Disposable, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS555S0200000_30.l0;
        XplayPanelService xplayPanelService = (XplayPanelService) aLambdaS555S0200000_30.l1;
        xplayPanelService.getClass();
        Observable<Long> observableInterval = Observable.interval(200L, 500L, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableInterval, "interval(...)");
        ?? Subscribe = RxUtilKt.LJ(observableInterval).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(xplayPanelService, 725), 313));
        Intrinsics.checkNotNullExpressionValue(Subscribe, "subscribe(...)");
        objectRef.element = Subscribe;
        ((XplayPanelService) aLambdaS555S0200000_30.l1).c.LJJLIIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        ((C1467420oBF) aLambdaS555S0200000_30.l0).LIZIZ = 1.0f;
        C1467100oAj c1467100oAj = (C1467100oAj) aLambdaS555S0200000_30.l1;
        Iterator it = ((ArrayList) c1467100oAj.LIZJ).iterator();
        float f = 0.0f;
        float f2 = 0.0f;
        float fCoerceIn = 0.0f;
        while (it.hasNext()) {
            C1467420oBF c1467420oBF = (C1467420oBF) it.next();
            float f3 = c1467420oBF.LIZ;
            f2 += f3;
            fCoerceIn += f3 * RangesKt___RangesKt.coerceIn(c1467420oBF.LIZIZ, 0.0f, 1.0f);
        }
        if (f2 != 0.0f) {
            f = fCoerceIn / f2;
        }
        c1467100oAj.LIZ = f;
        c1467100oAj.LIZIZ.onNext(Float.valueOf(f));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        String queryParameter;
        String queryParameter2;
        C1481550oY2 c1481550oY2 = PanelName.Companion;
        Uri uri = (Uri) aLambdaS555S0200000_30.l0;
        c1481550oY2.getClass();
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            queryParameter = uri.getQueryParameter("panel_scene");
            if (queryParameter == null) {
                queryParameter = uri.getQueryParameter("business_type");
            }
            queryParameter2 = uri.getQueryParameter("gravity");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.api.pa.pan42", "palyuri", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!Intrinsics.areEqual(queryParameter2, "bottom")) {
            queryParameter = null;
        }
        c1481550oY2.getClass();
        final PanelName panelName = PanelName.AudienceList;
        if (!Intrinsics.areEqual(queryParameter, panelName.getPanelName())) {
            panelName = PanelName.Predictor;
            if (!Intrinsics.areEqual(queryParameter, panelName.getPanelName())) {
                panelName = PanelName.UnKnown;
            }
        }
        final WeakReference weakReference = new WeakReference(((HybridDialog) aLambdaS555S0200000_30.l1).getDialog());
        return new InterfaceC1484970odY(panelName, weakReference) { // from class: X.07eO
            public final PanelName LIZ;
            public final WeakReference<Dialog> LIZIZ;

            @Override // X.InterfaceC1484970odY
            public final PanelName LIZIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1484970odY
            public final int getUnionId() {
                return hashCode();
            }

            {
                Intrinsics.checkNotNullParameter(panelName, "panelName");
                Intrinsics.checkNotNullParameter(weakReference, "dialog");
                this.LIZ = panelName;
                this.LIZIZ = weakReference;
            }

            @Override // X.InterfaceC1484970odY
            public final void LIZ(final Function1<? super Integer, Unit> continueAction, Function1<? super String, Unit> stopAction) {
                final View viewFindViewById;
                Intrinsics.checkNotNullParameter(continueAction, "continueAction");
                Intrinsics.checkNotNullParameter(stopAction, "stopAction");
                Dialog dialog = this.LIZIZ.get();
                if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.kww)) != null) {
                    TimonTransmit.android_view_View_post(viewFindViewById, new Runnable() { // from class: X.03IH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            continueAction.invoke(Integer.valueOf(viewFindViewById.getHeight()));
                        }
                    });
                } else {
                    stopAction.invoke("root view is null");
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        Map<String, String> map;
        String str;
        MiniAppEntrancePermissionResponse miniAppEntrancePermissionResponse = (MiniAppEntrancePermissionResponse) aLambdaS555S0200000_30.l0;
        ViewPager viewPager = null;
        if (miniAppEntrancePermissionResponse != null && (map = miniAppEntrancePermissionResponse.url_list) != null && (str = map.get("help_url")) != null && !StringsKt__StringsKt.isBlank(str)) {
            ViewPager viewPager2 = ((MiniAppChooseContainerFragment) aLambdaS555S0200000_30.l1).k;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            } else {
                viewPager = viewPager2;
            }
            if (viewPager.getCurrentItem() == 1) {
                C309990Byk.LIZ(1, ((MiniAppChooseContainerFragment) aLambdaS555S0200000_30.l1).uV().getContext(), str);
            } else {
                C309990Byk.LIZ(0, ((MiniAppChooseContainerFragment) aLambdaS555S0200000_30.l1).uV().getContext(), str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        List<ShelfCardInfo> list;
        ((Function0) aLambdaS555S0200000_30.l0).invoke();
        if (C06KA.LIZ.getValue().LIZLLL()) {
            AbstractC1461890o2K.d.getClass();
            ShelfInfo shelfInfoLIZIZ = C1461940o2P.LIZIZ();
            if (shelfInfoLIZIZ != null && (list = shelfInfoLIZIZ.b) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((ShelfCardInfo) next).getStatus() == 1) {
                        if (next != null) {
                            ((AudienceShelfInfoService) aLambdaS555S0200000_30.l1).getOpenPlatformContext().LIZIZ(SnowToolbarContextService.class);
                            AbstractC1461890o2K.d.getClass();
                            SnowToolbarContextService.LJIIJ(AFLambdaS328S0000000_30.get$arr$(354), true, C1469960oFL.LIZJ(C1461940o2P.LIZIZ()));
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        C1456850nuC c1456850nuC = new C1456850nuC((Context) aLambdaS555S0200000_30.l0, 2);
        c1456850nuC.LIZ.LIZJ = R.layout.__res_0x7f0d3aa6;
        c1456850nuC.LIZIZ(R.string.__res_0x7f11b34d);
        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
        c1456860nuD.LJII = 17;
        c1456860nuD.LJIJI = true;
        c1456860nuD.LJIJJ = true;
        c1456860nuD.LJIJJLI = R.style.__res_0x7f120c12;
        c1456850nuC.LIZJ(R.string.__res_0x7f119414, new ACListenerS257S0200000_30((ReplayDetailSettingDialog) aLambdaS555S0200000_30.l1, (Context) aLambdaS555S0200000_30.l0, 19));
        c1456850nuC.LJ(R.string.__res_0x7f11a387, new DialogInterface.OnClickListener() { // from class: X.0mn2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialog, int i) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                dialog.dismiss();
            }
        });
        return c1456850nuC.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        PreviewDataContext previewDataContext;
        PreviewDataContext previewDataContext2;
        IPreviewWidget iPreviewWidget = (IPreviewWidget) aLambdaS555S0200000_30.l1;
        Class cls = (Class) aLambdaS555S0200000_30.l0;
        if (!PreviewDataContext.class.isAssignableFrom(cls)) {
            ALogger.e(iPreviewWidget.LLIZ(), "try to getDataContext which is not PreviewDataContext");
            return IPreviewWidget.DefaultImpls.LIZJ(iPreviewWidget, cls);
        }
        PreviewDataContext.c.getClass();
        PreviewDataContext previewDataContextLIZ = C302980BnR.LIZ(cls);
        if (previewDataContextLIZ != null) {
            return previewDataContextLIZ;
        }
        if (((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).usingVideoRecordFragment()) {
            Fragment lifecycleFragment = iPreviewWidget.getLifecycleFragment();
            if (lifecycleFragment != null && (previewDataContext2 = (PreviewDataContext) C183P.LIZIZ(lifecycleFragment, null).LIZ(cls)) != null) {
                previewDataContext2.share();
                return previewDataContext2;
            }
            Context contextLLLLIIL = iPreviewWidget.LLLLIIL();
            if (contextLLLLIIL != null && (contextLLLLIIL instanceof FragmentActivity)) {
                Intrinsics.checkNotNull(contextLLLLIIL, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                PreviewDataContext previewDataContext3 = (PreviewDataContext) C183P.LIZJ((FragmentActivity) contextLLLLIIL, null).LIZ(cls);
                if (previewDataContext3 != null) {
                    previewDataContext3.share();
                    return previewDataContext3;
                }
            }
        } else {
            Context contextLLLLIIL2 = iPreviewWidget.LLLLIIL();
            if (contextLLLLIIL2 != null && (contextLLLLIIL2 instanceof FragmentActivity) && (previewDataContext = (PreviewDataContext) C183P.LIZJ((FragmentActivity) contextLLLLIIL2, null).LIZ(cls)) != null) {
                previewDataContext.share();
                return previewDataContext;
            }
        }
        return IPreviewWidget.DefaultImpls.LIZJ(iPreviewWidget, cls);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        String str;
        RoomCreateInfo.ConfigItem configItem;
        String str2;
        RoomCreateInfo.ConfigItem configItem2;
        if (((OpenPlatformMgInfoModel) aLambdaS555S0200000_30.l0) != null) {
            ((PreviewLittleGameWidget) aLambdaS555S0200000_30.l1).Jg().il1().setValue((OpenPlatformMgInfoModel) aLambdaS555S0200000_30.l0);
            C1441490nVQ c1441490nVQ = ((PreviewLittleGameWidget) aLambdaS555S0200000_30.l1).h;
            if (c1441490nVQ != null) {
                c1441490nVQ.LJIJI();
            }
            C1441490nVQ c1441490nVQ2 = ((PreviewLittleGameWidget) aLambdaS555S0200000_30.l1).h;
            if (c1441490nVQ2 != null) {
                c1441490nVQ2.LJIIJ("已添加", true);
            }
            ((PreviewLittleGameWidget) aLambdaS555S0200000_30.l1).Ch();
        } else {
            C1441490nVQ c1441490nVQ3 = ((PreviewLittleGameWidget) aLambdaS555S0200000_30.l1).h;
            if (c1441490nVQ3 != null && (configItem2 = c1441490nVQ3.h) != null) {
                str = configItem2.q;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                PreviewLittleGameWidget previewLittleGameWidget = (PreviewLittleGameWidget) aLambdaS555S0200000_30.l1;
                previewLittleGameWidget.Jg().bl1(new ALambdaS914S0100000_30(previewLittleGameWidget, 403));
            } else {
                PreviewLittleGameWidget previewLittleGameWidget2 = (PreviewLittleGameWidget) aLambdaS555S0200000_30.l1;
                C1441490nVQ c1441490nVQ4 = previewLittleGameWidget2.h;
                if (c1441490nVQ4 != null && (configItem = c1441490nVQ4.h) != null && (str2 = configItem.q) != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        if (jSONObject.has("open_platform_mg")) {
                            JSONObject jSONObject2 = SchemaInfo.LJIILL;
                            String strLIZJ = C1469740oEz.LIZJ(JSONObjectProtectorUtils.getJSONObject(jSONObject, "open_platform_mg"));
                            if (strLIZJ.length() > 0) {
                                previewLittleGameWidget2.Dh((OpenPlatformMgInfoModel) GsonProtectorUtils.fromJson(GsonHelper.get(), strLIZJ, OpenPlatformMgInfoModel.class), true);
                            }
                        } else {
                            previewLittleGameWidget2.Jg().bl1(new ALambdaS914S0100000_30(previewLittleGameWidget2, 403));
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.PreviewLittleGameWidget$onCreate$6", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                        ALogger.e("PreviewLittleGameWidget", O.C("initDataToItem parse config.extra openPlatformMg error: ", e.getMessage()));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        int iLIZJ;
        int iLIZJ2;
        final OpenGameReportDialog openGameReportDialog = (OpenGameReportDialog) aLambdaS555S0200000_30.l1;
        List list = (List) aLambdaS555S0200000_30.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) openGameReportDialog._$_findCachedViewById(R.id.container));
        if (list != null && !list.isEmpty()) {
            int iLJJI = (C1621630sBy.LJJI() - C1621630sBy.LIZJ(48.0f)) / 3;
            int size = (list.size() - 1) - (((list.size() - 1) % 3) + 1);
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.android.live.broadcastgame.opengame.dialog.OpenGameReportDialog$addData$onClickListener$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, OpenGameReportDialog$addData$onClickListener$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(OpenGameReportDialog$addData$onClickListener$1 openGameReportDialog$addData$onClickListener$1, View view) {
                    boolean z = true;
                    openGameReportDialog.b = 1;
                    OpenGameReportDialog openGameReportDialog2 = openGameReportDialog;
                    Object tag = view.getTag(R.id.container);
                    Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.network.GetReportReasonListResponse.ReasonInfo");
                    C1459240ny3 c1459240ny3 = (C1459240ny3) tag;
                    String str = (String) openGameReportDialog.h.getValue();
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    long jLongValue = ((Number) openGameReportDialog.f.getValue()).longValue();
                    String str3 = (String) openGameReportDialog.i.getValue();
                    if (str3 != null) {
                        str2 = str3;
                    }
                    boolean zBooleanValue = ((Boolean) openGameReportDialog.g.getValue()).booleanValue();
                    if (((Number) openGameReportDialog.j.getValue()).intValue() == PluginType.MINI_APP.getValue()) {
                        z = false;
                    }
                    OpenGameReportSubmitDialog openGameReportSubmitDialog = new OpenGameReportSubmitDialog(openGameReportDialog2, c1459240ny3, str, jLongValue, str2, zBooleanValue, z, ((Number) openGameReportDialog.j.getValue()).intValue(), (OpenGameReportDialog.InnerPageParams) openGameReportDialog.k.getValue(), false);
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(openGameReportSubmitDialog, new ADListenerS434S0200000_30(openGameReportSubmitDialog, openGameReportDialog, 2));
                    openGameReportSubmitDialog.setOpenChoiceListener(AFLambdaS328S0000000_30.get$arr$(207));
                    openGameReportSubmitDialog.updateReasonInfo(openGameReportSubmitDialog.getReasonInfo());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(openGameReportSubmitDialog);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + openGameReportDialog$addData$onClickListener$1.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.di.OpenGameReportDialog$addData$onClickListener$1", "com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialog$addData$onClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1459240ny3 c1459240ny3 = (C1459240ny3) obj;
                int i3 = i % 3;
                GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
                layoutParams.height = C1621630sBy.LIZJ(30.0f);
                layoutParams.width = iLJJI;
                if (i3 == 2) {
                    iLIZJ = 0;
                } else {
                    iLIZJ = C1621630sBy.LIZJ(8.0f);
                }
                layoutParams.rightMargin = iLIZJ;
                if (i >= size) {
                    iLIZJ2 = 0;
                } else {
                    iLIZJ2 = C1621630sBy.LIZJ(8.0f);
                }
                layoutParams.bottomMargin = iLIZJ2;
                TextView textView = new TextView(openGameReportDialog);
                textView.setTextSize(1, 12.0f);
                textView.setGravity(17);
                textView.setSingleLine(true);
                textView.setTextColor(C1621630sBy.LJ(R.color.white));
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setPadding(12, textView.getPaddingTop(), 12, textView.getPaddingBottom());
                textView.setText(c1459240ny3.LIZIZ);
                textView.setTag(R.id.container, c1459240ny3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, onClickListener);
                textView.setBackground(openGameReportDialog.getResources().getDrawable(R.drawable.__res_0x7f0864cd));
                ((ViewGroup) openGameReportDialog._$_findCachedViewById(R.id.container)).addView(textView, layoutParams);
                i = i2;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        String strLIZIZ;
        String strLIZ;
        int iLJ;
        int iLIZJ;
        Map<String, String> mapEmptyMap;
        C0PAY c0payLIZ;
        XplayPanelService xplayPanelService = (XplayPanelService) aLambdaS555S0200000_30.l1;
        ViewGroup viewGroup = (ViewGroup) aLambdaS555S0200000_30.l0;
        switch (C1467400oBD.LIZ[xplayPanelService.c.getState().ordinal()]) {
            case 1:
                Completable completableComplete = Completable.complete();
                Intrinsics.checkNotNullExpressionValue(completableComplete, "complete(...)");
                return completableComplete;
            case 2:
                Completable completableComplete2 = Completable.complete();
                Intrinsics.checkNotNullExpressionValue(completableComplete2, "complete(...)");
                return completableComplete2;
            case 3:
            case 4:
                Completable completableComplete3 = Completable.complete();
                Intrinsics.checkNotNullExpressionValue(completableComplete3, "complete(...)");
                return completableComplete3;
            case 5:
                return xplayPanelService.LJIIJJI(IXplayCoreService.State.Loaded);
            case 6:
                C1466870oAM c1466870oAM = xplayPanelService.a.LJII.LJIIJJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("xplayInfo is ");
                sb.append(c1466870oAM);
                XplayLog.LIZJ("XplayPanelService", StringBuilderCache.release(sb));
                Long l = null;
                if (c1466870oAM != null) {
                    strLIZIZ = c1466870oAM.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                String str = "";
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                if (c1466870oAM == null || (strLIZ = c1466870oAM.LIZ()) == null) {
                    strLIZ = "";
                }
                int width = viewGroup.getWidth();
                int height = viewGroup.getHeight();
                boolean z = false;
                if (c1466870oAM != null) {
                    iLJ = c1466870oAM.LJ();
                    iLIZJ = c1466870oAM.LIZJ();
                } else {
                    iLJ = 0;
                    iLIZJ = 0;
                }
                String str2 = xplayPanelService.h;
                String str3 = xplayPanelService.a.LJI;
                if (str3 != null) {
                    str = str3;
                }
                C1461840o2F c1461840o2F = xplayPanelService.b;
                int iIntValue = ((Number) ((InterfaceC1162304Zu) c1461840o2F.g.LIZ(c1461840o2F, C1461840o2F.j[5])).getValue()).intValue();
                C1465740o8X c1465740o8X = xplayPanelService.a.LJIIIZ;
                if (c1465740o8X != null) {
                    z = c1465740o8X.LIZIZ;
                }
                if (c1465740o8X == null || (mapEmptyMap = c1465740o8X.LIZJ) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                C0PAZ c0paz = xplayPanelService.i;
                if (c0paz != null) {
                    c0payLIZ = c0paz.LIZ();
                } else {
                    c0payLIZ = null;
                }
                C1465740o8X c1465740o8X2 = xplayPanelService.a.LJIIIZ;
                if (c1465740o8X2 != null) {
                    l = c1465740o8X2.LJIIJ;
                }
                return C1467060oAf.LIZIZ(xplayPanelService.LJIIJJI(IXplayCoreService.State.Loaded), new ALambdaS555S0200000_30(xplayPanelService, new C1477500oRV(strLIZIZ, strLIZ, width, height, iLJ, iLIZJ, str2, str, iIntValue, z, mapEmptyMap, c0payLIZ, l), 68));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        InterfaceC1162704Zy<String> interfaceC1162704ZySl1;
        String value;
        InterfaceC1162704Zy<String> interfaceC1162704ZySl12;
        InterfaceC1162704Zy<String> interfaceC1162704ZyKl1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtJl1;
        C1465310o7q.LJFF("InteractGameStartupWidget", "mutex check success, start game");
        ((C1464250o68) aLambdaS555S0200000_30.l1).getClass();
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ != null && (interfaceC1162704ZySl1 = c1462970o44LIZ.sl1()) != null && (value = interfaceC1162704ZySl1.getValue()) != null) {
            C1462970o44 c1462970o44LIZ2 = C1929407aL.LIZ();
            if (c1462970o44LIZ2 != null && (interfaceC1162204ZtJl1 = c1462970o44LIZ2.jl1()) != null) {
                interfaceC1162204ZtJl1.setValue("guide");
            }
            C1462970o44 c1462970o44LIZ3 = C1929407aL.LIZ();
            if (c1462970o44LIZ3 != null && (interfaceC1162704ZyKl1 = c1462970o44LIZ3.kl1()) != null) {
                interfaceC1162704ZyKl1.setValue(value);
            }
            C1462970o44 c1462970o44LIZ4 = C1929407aL.LIZ();
            if (c1462970o44LIZ4 != null && (interfaceC1162704ZySl12 = c1462970o44LIZ4.sl1()) != null) {
                interfaceC1162704ZySl12.setValue(null);
            }
        } else {
            C1462970o44 c1462970o44LIZ5 = C1929407aL.LIZ();
            if (c1462970o44LIZ5 != null) {
                c1462970o44LIZ5.jl1().setValue(LiveAudienceAvatarConfig.DEFAULT);
                c1462970o44LIZ5.kl1().setValue(null);
            }
        }
        final C1464250o68 c1464250o68 = (C1464250o68) aLambdaS555S0200000_30.l1;
        final C1463530o4y c1463530o4y = (C1463530o4y) aLambdaS555S0200000_30.l0;
        c1464250o68.getClass();
        int i = c1463530o4y.a;
        InteractID interactID = InteractID.OpenGame;
        if (i != interactID.getValue() && c1463530o4y.a != InteractID.SonicMiniGame.getValue()) {
            c1464250o68.dataCenter.lambda$put$1("cmd_live_toolbarmore_dialog_dismiss", 0);
        }
        if (Intrinsics.areEqual(((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).getCurrentPlayingGame(), c1463530o4y)) {
            C1465310o7q.LJI("effect等游戏正在运行中", "InteractGameStartupWidget");
            ToastUtil.centerToast(R.string.__res_0x7f119904);
        } else {
            C1464280o6B c1464280o6BLIZ = c1463530o4y.LIZ();
            if (c1464280o6BLIZ != null) {
                InteractGameLocalStatusUtils.LIZJ("game_id", String.valueOf(c1464280o6BLIZ.LJIILL()));
            }
            int i2 = c1463530o4y.a;
            if (i2 == InteractID.EffectGame.getValue()) {
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).handleInteractState(c1464250o68.dataCenter, "small_game", new InterfaceC311580C3d() { // from class: X.0nRY
                    public final /* synthetic */ boolean LIZ = true;

                    @Override // X.InterfaceC311580C3d
                    public final void onSuccess() {
                        if (this.LIZ) {
                            C1463530o4y c1463530o4y2 = c1463530o4y;
                            C1464250o68 c1464250o682 = c1464250o68;
                            c1464250o682.dataCenter.lambda$put$1("cmd_broadcast_game_click", new C1438970nRM(c1463530o4y2));
                            c1464250o682.dataCenter.lambda$put$1("data_is_playing_network_game", Boolean.TRUE);
                        }
                    }

                    @Override // X.InterfaceC311580C3d
                    public final void onFailed(int i3) {
                        ToastUtil.centerToast(R.string.__res_0x7f119806);
                        if (i3 != 1) {
                            if (i3 == 2) {
                                ((IInteractGameMonitorService) ServiceManager.LJIIJ(IInteractGameMonitorService.class)).logInteractGamePreCheck(1, c1463530o4y, "103", "", "");
                                return;
                            }
                            return;
                        }
                        ((IInteractGameMonitorService) ServiceManager.LJIIJ(IInteractGameMonitorService.class)).logInteractGamePreCheck(1, c1463530o4y, "108", "", "");
                    }
                });
            } else if (i2 == interactID.getValue()) {
                C1465310o7q.LJFF("InteractGameStartupWidget", "start lynx game");
                c1464250o68.Ig(c1463530o4y);
            } else if (i2 == InteractID.SonicMiniGame.getValue()) {
                C1465310o7q.LJFF("InteractGameStartupWidget", "start sonic game");
                c1464250o68.Ig(c1463530o4y);
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f119235);
            }
        }
        LivePluginSPIManager.LJFF.getClass();
        InterfaceC1710806gB interfaceC1710806gBLIZLLL = LivePluginSPIManager.LIZLLL(IBroadcastService.class);
        final C1463530o4y c1463530o4y2 = (C1463530o4y) aLambdaS555S0200000_30.l0;
        C2320471Fla c2320471Fla = (C2320471Fla) interfaceC1710806gBLIZLLL;
        c2320471Fla.LJ(new C04QC<IBroadcastService>() { // from class: X.0n9N
            @Override // X.C04QC
            public final void onSuccess(IBroadcastService iBroadcastService, String track) {
                IBroadcastService service = iBroadcastService;
                Intrinsics.checkNotNullParameter(service, "service");
                Intrinsics.checkNotNullParameter(track, "track");
                service.justReportRoomEvent(9, c1463530o4y2.a, 15, "");
            }
        });
        c2320471Fla.LJI();
        c2320471Fla.LIZ.LIZ();
        c2320471Fla.requireByUser("InteractGameStartupWidget");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS555S0200000_30 aLambdaS555S0200000_30) {
        Object obj;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2 = (MediaMultiAnchorWindowV2) aLambdaS555S0200000_30.l1;
        User user = (User) aLambdaS555S0200000_30.l0;
        mediaMultiAnchorWindowV2.getMIsAnchor();
        String idStr = user.getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
        HashMap map = new HashMap();
        boolean zLJFF = C21047817Ib.LJFF();
        String str = ProfileManager.VERSION;
        if (!zLJFF) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_anchor", obj);
        map.put("to_user_id", idStr);
        map.put("connection_type", "manual_link");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1162204ZtLJI = roomContextLIZLLL.LJI()) == null || !interfaceC1162204ZtLJI.getValue().booleanValue()) {
            str = "0";
        }
        map.put("if_clear_mode", str);
        map.put("request_page", "shortcut_button");
        C2359291HGy.LIZLLL().sendLog("livesdk_follow", map, Room.class, new FollowLog(1), C274780Aj3.class, LiveShareLog.class, RecommendSourceLog.class, LiveAdLog.inst(), LiveEndPageLog.class);
        if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            Context context = mediaMultiAnchorWindowV2.getContext();
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11946a));
            builder.setFromType(-1);
            builder.setEnterFrom("pk");
            builder.setSource("guest");
            interfaceC1485280oe3User.login(context, builder.build()).subscribe(new LiveEmptyObserver());
        } else {
            InterfaceC1485280oe3 interfaceC1485280oe3User2 = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            FollowParams.Builder builder2 = new FollowParams.Builder();
            builder2.setUserId(user.getIdStr());
            FollowParams.Builder builder3 = builder2;
            builder3.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.MEDIA_MULTI_ANCHOR));
            mediaMultiAnchorWindowV2.e.add(interfaceC1485280oe3User2.follow(builder3.build()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(301), MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(mediaMultiAnchorWindowV2, 1130), MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(AudienceExplainCardWidget audienceExplainCardWidget, AudienceExplainCardWidget<Object> audienceExplainCardWidget2, BaseAnimatorListener baseAnimatorListener) {
        super(0);
        this.$t = baseAnimatorListener;
        this.l1 = audienceExplainCardWidget;
        this.l0 = audienceExplainCardWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(C1475040oNX c1475040oNX, C0ACE c0ace, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1475040oNX;
        this.l0 = c0ace;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(XplayCoreService xplayCoreService, PlayerEvent playerEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = xplayCoreService;
        this.l0 = playerEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(BaseToolbarInteractBehavior baseToolbarInteractBehavior, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseToolbarInteractBehavior;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(OpenOPAppHelper.CheckMiniGameToolbarConflictNode checkMiniGameToolbarConflictNode, C1462120o2h c1462120o2h, int i) {
        super(0);
        this.$t = i;
        this.l1 = checkMiniGameToolbarConflictNode;
        this.l0 = c1462120o2h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS555S0200000_30(C1413060mlZ c1413060mlZ, CallContext callContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1413060mlZ;
        this.l0 = callContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(com.bytedance.android.live.broadcastgame.opengame.control.out_report.OpenGameReportDialog openGameReportDialog, com.bytedance.android.live.broadcastgame.opengame.control.out_report.OpenGameReportDialog openGameReportDialog2, List<C1459240ny3> list) {
        super(0);
        this.$t = list;
        this.l1 = openGameReportDialog;
        this.l0 = openGameReportDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS555S0200000_30(XplayPanelService xplayPanelService, XplayPanelService xplayPanelService2, Pair<Integer, String> pair) {
        super(0);
        this.$t = pair;
        this.l1 = xplayPanelService;
        this.l0 = xplayPanelService2;
    }
}
