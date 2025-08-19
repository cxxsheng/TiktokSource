package com.bytedance.android.livesdk.module;

import X.AbstractC1419370mvk;
import X.AbstractC1429590nCE;
import X.AbstractC904960ZVj;
import X.C04KM;
import X.C04YG;
import X.C06N6;
import X.C078V;
import X.C07GT;
import X.C0B36;
import X.C0BVR;
import X.C0C73;
import X.C0C7H;
import X.C1139804Rd;
import X.C1408660meT;
import X.C1419060mvF;
import X.C1429550nCA;
import X.C1429650nCK;
import X.C1449230nhu;
import X.C1478660oTN;
import X.C1478670oTO;
import X.C1478810oTc;
import X.C1486070ofK;
import X.C1534205sn;
import X.C1559805wv;
import X.C1596160rWt;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1673306a8;
import X.C1673506aA;
import X.C1689506ck;
import X.C1697606e3;
import X.C1713006gX;
import X.C1748306mE;
import X.C183P;
import X.C18561078q;
import X.C1862907Bg;
import X.C1888807Lf;
import X.C19845312e0;
import X.C1989907k6;
import X.C1EL5;
import X.C2572909vw;
import X.C274600Ail;
import X.C276310AlW;
import X.C277080Aml;
import X.C277990AoE;
import X.C278020AoH;
import X.C278460Aoz;
import X.C285200Azr;
import X.C285720B1r;
import X.C442650HHg;
import X.C672690QKa;
import X.C672700QKb;
import X.C940080aSh;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1322470kPS;
import X.InterfaceC1478710oTS;
import X.InterfaceC1627390sLG;
import X.InterfaceC1698806eF;
import X.InterfaceC1702506eq;
import X.InterfaceC1795706ts;
import X.InterfaceC18534077p;
import X.InterfaceC1901807Qf;
import X.InterfaceC1901907Qg;
import X.InterfaceC1944907cq;
import X.InterfaceC2278981E2b;
import X.InterfaceC277070Amk;
import X.InterfaceC919620Zvh;
import X.InterfaceC940100aSj;
import X.InterfaceC947030adu;
import X.InterfaceC953260anx;
import X.InterfaceC953270any;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS119S0100000_32;
import Y.AConsumerS187S0000000_30;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.api.IUserHonor;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.jsbridge.base.IJsbridgeProviderService;
import com.bytedance.android.live.browser.jsbridge.base.LiveAddStickerResultModel;
import com.bytedance.android.live.browser.jsbridge.base.LiveGetStickerInfoResultModel;
import com.bytedance.android.live.browser.jsbridge.base.LiveRemoveStickerResultModel;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.OpenPanelType;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.android.live.recharge.IRechargeServiceExternal;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.IToolbarManagerHelper;
import com.bytedance.android.live.room.PermissionGrantStatus;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.BanTalkApi;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.event.OpenStickerEventKt;
import com.bytedance.android.livesdk.chatroom.event.ShowPayCancelChargePanelEvent;
import com.bytedance.android.livesdk.chatroom.event.StartInteractivePlayEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomCacheManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageDialogV2;
import com.bytedance.android.livesdk.chatroom.utils.LiveMultiTabHandler;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoader;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.TopRightBannerWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.utils.LiveBgPlayUtil;
import com.bytedance.android.livesdk.chatroom.widget.unionlive.UnionAnchorWidget;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenLogUtils;
import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.ThenKt;
import com.bytedance.android.livesdk.end.EndingPageGuideCardInfo;
import com.bytedance.android.livesdk.end.LiveEndPageData;
import com.bytedance.android.livesdk.enter.LivePreEnterLeaveApi;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource;
import com.bytedance.android.livesdk.interactivity.api.IEnterAnimService;
import com.bytedance.android.livesdk.jsbridge.methods.LiveGetRecordingStatusResultModel;
import com.bytedance.android.livesdk.jsbridge.methods.LiveScreenRecordActionResultModel;
import com.bytedance.android.livesdk.jsbridge.methods.account.LiveCanSwitchAccountResultModel;
import com.bytedance.android.livesdk.jsbridge.methods.subscribe.VipRecordMethod;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.live.listprovider.FeedCacheListProvider;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.notification.multilink.MultiLinkCaptureNotificationManager;
import com.bytedance.android.livesdk.notification.multilink.MultiLinkCaptureNotificationService;
import com.bytedance.android.livesdk.profilevisitor.EnsureKickOutDialog;
import com.bytedance.android.livesdk.record.admin.AdminRecordManager;
import com.bytedance.android.livesdk.room.placeholder.widget.RightCardPlaceHolder;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.wgamex.gameinvite.AnchorInviteViewModel;
import com.bytedance.android.livesdkapi.depend.live.EntryType;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.live.IRoomCreatedListener;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer;
import com.bytedance.android.livesdkapi.paramtransfer.produce.RoomParamsProduceManager;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class RoomService implements IRoomService {
    public PublishSubject<Boolean> followChangeSubject;
    public boolean isLiveBroadcastActivityDirectlyShow;
    public boolean isOnFullProfilePage;
    public boolean isOpenCropImagePage;
    public Context mContext;
    public Room mCurRoom;
    public boolean mHasAddInteractObserve;
    public Room mStreamerRoom;
    public C1478670oTO sCrossRoomGift;
    public int curType = -1;
    public PermissionGrantStatus permissionGrantStatus = PermissionGrantStatus.GRANT_DONE;
    public final List<InterfaceC277070Amk> mListeners = new ArrayList();
    public final InterfaceC1698806eF<Integer> mInteractObserver = new InterfaceC1698806eF() { // from class: X.0oTQ
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Object obj) {
            this.a.lambda$new$0((Integer) obj);
        }
    };
    public InterfaceC953260anx mEnterConfigManager = null;

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public boolean checkOrLoadAudioResource() {
        return true;
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public String getIntentRecognition() {
        return null;
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public int getInteractionLayoutId() {
        return R.id.l34;
    }

    @Override // com.bytedance.android.live.room.IRoomService, com.bytedance.android.live.room.IMiddlewareRoomService
    public boolean isNewStyleForTTLite(DataCenter dataCenter) {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public final /* synthetic */ void liveLog(String str, Map map, boolean z) {
        ILiveRoomService.CC.$default$liveLog(this, str, map, z);
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public void onRoomFragmentDestroy() {
        this.mContext = null;
    }

    @Override // com.bytedance.android.live.room.IRoomService, com.bytedance.android.live.room.IMiddlewareRoomService
    public boolean isClearScreenDisableGuide() {
        String str = C1534205sn.LIZ;
        return false;
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public InterfaceC919620Zvh backToRoomDataUtil() {
        return new InterfaceC919620Zvh() { // from class: X.0oTU
        };
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public InterfaceC947030adu followTeaAndTraceMonitor() {
        return C1862907Bg.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public boolean getBroadcastActivityDirectlyShow() {
        return this.isLiveBroadcastActivityDirectlyShow;
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public Class<? extends AbsMergeWidget> getCardPlaceWidgetClass() {
        return RightCardPlaceHolder.class;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public Room getCurrentRoom() {
        return this.mCurRoom;
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public int getLiveCurType() {
        return this.curType;
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public InterfaceC2278981E2b getLiveMultiTabHandler() {
        return LiveMultiTabHandler.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public Context getRoomContext() {
        return this.mContext;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public Room getStreamerRoom() {
        return this.mStreamerRoom;
    }

    @Override // com.bytedance.android.live.room.IRoomService, com.bytedance.android.live.room.IMiddlewareRoomService
    public Class<? extends Widget> getToolbarWidgetClass() {
        return LiveToolbarWidget.class;
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public Class<? extends Widget> getTopRightBannerWidgetClass() {
        return TopRightBannerWidget.class;
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public Class<? extends LiveRecyclableWidget> getVSRoomRankWidget() {
        return C1689506ck.class;
    }

    @Override // com.bytedance.android.live.room.IRoomService, com.bytedance.android.live.room.IMiddlewareRoomService
    public boolean isOnNeedMuteAudioFullPage() {
        return this.isOnFullProfilePage;
    }

    @Override // com.bytedance.android.live.room.IRoomService, com.bytedance.android.live.room.IMiddlewareRoomService
    public boolean isOpenCropImagePage() {
        return this.isOpenCropImagePage;
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public PermissionGrantStatus obtainPermissionGrantStatus() {
        return this.permissionGrantStatus;
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public InterfaceC940100aSj roomInteractService() {
        return C940080aSh.LIZ;
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public void showRecordTipDialog() {
        AdminRecordManager.LJIIJ();
    }

    @Override // com.bytedance.android.live.room.IRoomService, com.bytedance.android.live.room.IMiddlewareRoomService
    public void userInfoAutoAntiDeterioration() {
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public AbsMergeWidget getCardPlaceWidgetInstance() {
        return new RightCardPlaceHolder();
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public String getIfClearModeValueWithClick() {
        return ClearScreenLogUtils.Companion.LIZ();
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public String getIfClearModeValueWithIntroCardShow() {
        return ClearScreenLogUtils.Companion.LIZIZ();
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public C0B36 getLiveOntologyRecord() {
        return C278020AoH.LJIILL();
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public ILiveRecordService getMiddlewareRecordService() {
        return getRecordService();
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public boolean isSlideUpTipShowing() {
        return C274600Ail.LJFF();
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public InterfaceC1901907Qg messageManagerHelper() {
        return new InterfaceC1901907Qg() { // from class: X.0oTT
        };
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public IToolbarManagerHelper toolbarManagerHelper() {
        return new IToolbarManagerHelper() { // from class: X.078Q
            @Override // com.bytedance.android.live.room.IToolbarManagerHelper
            public final InterfaceC1673906aE both() {
                return C1673506aA.LIZ();
            }

            @Override // com.bytedance.android.live.room.IToolbarManagerHelper
            public final InterfaceC1673906aE folder() {
                return C1673506aA.LIZJ();
            }

            @Override // com.bytedance.android.live.room.IToolbarManagerHelper
            public final InterfaceC1673906aE unfolder() {
                return C1673506aA.LJFF();
            }

            @Override // com.bytedance.android.live.room.IToolbarManagerHelper
            public final InterfaceC18534077p toolbarHelper(DataCenter dataCenter) {
                return new C078P(dataCenter);
            }
        };
    }

    @Override // com.bytedance.android.live.room.IRoomService, com.bytedance.android.live.room.IMiddlewareRoomService
    public ILiveActionHandler actionHandler() {
        return C1713006gX.LIZLLL().LIZ();
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public InterfaceC1901807Qf getAnimatedButtonController() {
        return new C1478660oTN(7);
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public InterfaceC953260anx getEnterConfigManager() {
        if (this.mEnterConfigManager == null) {
            this.mEnterConfigManager = new InterfaceC953260anx() { // from class: X.0oTR
            };
        }
        return this.mEnterConfigManager;
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public ILiveRecordService getRecordService() {
        return C1713006gX.LIZLLL().LJ();
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public InterfaceC1795706ts getToolbarConfig() {
        return C1713006gX.LIZLLL().LJFF();
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public HashMap<String, String> initLiveParams() {
        return C277080Aml.LJ(getCurrentRoom());
    }

    @Override // com.bytedance.android.live.room.IRoomService, com.bytedance.android.live.room.IMiddlewareRoomService
    public boolean isClearRecord() {
        return C1713006gX.LIZLLL().LJ().LJ();
    }

    @Override // com.bytedance.android.live.room.IRoomService, com.bytedance.android.live.room.IMiddlewareRoomService
    public boolean isRecording() {
        return C1713006gX.LIZLLL().LJ().isRecording();
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public LiveRoomCacheManager roomCacheManager() {
        Lazy<LiveRoomCacheManager> lazy = LiveRoomCacheManager.LIZLLL;
        return C04KM.LIZ();
    }

    public static void registerOpenKtvPanelAction() {
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            C1429650nCK.LIZIZ().LIZJ(iKtvService.providerSchemaActionImpl("webcast_inroom_ktv_order_panel"));
        }
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public C1478670oTO getCrossRoomGift() {
        C1478670oTO c1478670oTO = this.sCrossRoomGift;
        if (c1478670oTO == null) {
            return null;
        }
        String str = c1478670oTO.LIZ;
        C1478670oTO c1478670oTO2 = new C1478670oTO(c1478670oTO.LIZJ, c1478670oTO.LIZIZ, str);
        this.sCrossRoomGift = null;
        return c1478670oTO2;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public Room getCurrentRoomFromRoomContext() {
        InterfaceC1162204Zt<Room> room;
        RoomContext.R9.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(0L, null);
        if (roomContextLIZ == null || (room = roomContextLIZ.getRoom()) == null) {
            return null;
        }
        return room.getValue();
    }

    @Override // com.bytedance.android.live.room.IRoomService, com.bytedance.android.live.room.IMiddlewareRoomService
    public InterfaceC1322470kPS getFontManager() {
        C1713006gX.LIZLLL().getClass();
        return ((InterfaceC1478710oTS) C19845312e0.LIZIZ(InterfaceC1478710oTS.class)).LIZ();
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public HashMap<String, Class<? extends LiveRecyclableWidget>> getWidgetPool() {
        HashMap<String, Class<? extends LiveRecyclableWidget>> map = new HashMap<>();
        map.put("enterAni_widget", ((IEnterAnimService) ServiceManager.getService(IEnterAnimService.class)).getEnterAnimWidgetClass());
        map.put("gameToolbar_widget", C1673306a8.class);
        return map;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public boolean inLivingRoom() {
        if (getCurrentRoom() == null && getCurrentRoomFromRoomContext() == null && !isStreaming()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public boolean isStopPlayingOnBg() {
        if (LiveBgPlayUtil.LIZ().LIZ() && !LiveBgPlayUtil.LIZIZ) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public boolean isStreaming() {
        if (getStreamerRoom() == null && getLiveCurType() != 3) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public PublishSubject<Boolean> onFollowStatusChange() {
        if (this.followChangeSubject == null) {
            synchronized (this) {
                if (this.followChangeSubject == null) {
                    this.followChangeSubject = PublishSubject.create();
                }
            }
        }
        return this.followChangeSubject;
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public InterfaceC953270any share() {
        C1486070ofK c1486070ofK = (C1486070ofK) TTLiveSDKContext.getHostService();
        if (c1486070ofK.LIZJ == null) {
            c1486070ofK.LIZJ = new C1419060mvF(c1486070ofK.LIZ.LJIIZILJ());
        }
        return c1486070ofK.LIZJ;
    }

    private void addInteractObserve() {
        ILiveService liveService = TTLiveSDKContext.getLiveService();
        if (liveService == null) {
            ALogger.e("RoomService", "addInteractObserve failed case of liveService is null");
        } else {
            if (liveService.getInteractStateMonitor() == null) {
                ALogger.e("RoomService", "addInteractObserve failed case of interactStateMonitor is null");
                return;
            }
            C0C7H.LJIIJ().LJI(this.mInteractObserver);
            this.mHasAddInteractObserve = true;
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public void checkAndFinishBroadcastActivityBefore() {
        ALogger.i("RoomService", "checkAndFinishBroadcastActivityBefore");
        if (C672700QKb.LIZIZ().booleanValue() && !getBroadcastActivityDirectlyShow() && !isStreaming()) {
            C672690QKa.LIZIZ();
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public String getIfClearModeValueWithIconShow() {
        InterfaceC1162204Zt<Integer> cleanMode;
        InterfaceC1162204Zt<Integer> cleanMode2;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (cleanMode2 = roomContextLIZLLL.getCleanMode()) != null && cleanMode2.getValue().intValue() == 2) {
            return "2";
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (cleanMode = roomContextLIZLLL2.getCleanMode()) != null && cleanMode.getValue().intValue() == 3) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public List<Long> getLivingRoomIds() {
        C1713006gX.LIZLLL().getClass();
        return ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).getLivingRoomIds().execute().body().LIZIZ;
    }

    @Override // com.bytedance.android.live.room.IRoomService, com.bytedance.android.live.room.IMiddlewareRoomService
    public void stopMultiLinkNotification() {
        MultiLinkCaptureNotificationManager.LIZIZ.getValue().getClass();
        try {
            ALogger.d("MultiLinkCaptureNotificationService", "livesdk_multilink_backstage_stop_service");
            C442650HHg.LIZ().stopService(new Intent(C442650HHg.LIZ(), (Class<?>) MultiLinkCaptureNotificationService.class));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.no.mul3.mul70", "stoser", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public RoomService() {
        ServiceManager.registerService(IRoomService.class, this);
        ServiceManager.registerService(IMiddlewareRoomService.class, this);
        registerActions();
        ((IBrowserService) ServiceManager.getService(IBrowserService.class)).registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: X.0mwF
            @Override // X.AbstractC1419370mvk
            public final Map<String, IJavaMethod> LIZ() {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("userStatusChange", new IJavaMethod() { // from class: X.0Bjx
                    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
                    public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
                        JSONObject jSONObject2;
                        int i = 0;
                        if ("follow".equals(JSONObjectProtectorUtils.getString(jsMsg.params, "type")) && (jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jsMsg.params, "args")) != null) {
                            try {
                                C1485210odw c1485210odw = (C1485210odw) JsonUtil.parse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), C1485210odw.class);
                                if (c1485210odw != null) {
                                    ((IUserService) ServiceManager.getService(IUserService.class)).user().LLIZLLLIL(c1485210odw);
                                }
                                i = 1;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.use41", "hfol", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        try {
                            jSONObject.put("code", i);
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.j.met1.use41", "cal", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                }));
            }

            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatelessMethod<?, ?>> LJI() {
                final int i = 0;
                final int i2 = 1;
                final int i3 = 2;
                return MapsKt__MapsKt.mapOf(TuplesKt.to("showDouPlusDialog", new C1427890n9U()), TuplesKt.to("showProfileManageDialog", new C07J2()), TuplesKt.to("reportUser", new C076J()), TuplesKt.to("showPoiInfoDialogForAudience", new C954830aqU()), TuplesKt.to("atUser", new C1420260mxB()), TuplesKt.to("ecDirectSplash", new C1941707cK()), TuplesKt.to("destroyShortTouch", new BaseStatelessMethod<JSONObject, Object>(i) { // from class: X.0mwo
                    public final int a;

                    {
                        this.a = i;
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final Object invoke(JSONObject jSONObject, CallContext callContext) {
                        RxBus.LIZJ().LIZ(new C1420170mx2(this.a, jSONObject.optInt("type"), null));
                        return null;
                    }
                }), TuplesKt.to("shakeShortTouch", new BaseStatelessMethod<JSONObject, Object>(i2) { // from class: X.0mwo
                    public final int a;

                    {
                        this.a = i2;
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final Object invoke(JSONObject jSONObject, CallContext callContext) {
                        RxBus.LIZJ().LIZ(new C1420170mx2(this.a, jSONObject.optInt("type"), null));
                        return null;
                    }
                }), TuplesKt.to("moveTopShortTouch", new BaseStatelessMethod<JSONObject, Object>(i3) { // from class: X.0mwo
                    public final int a;

                    {
                        this.a = i3;
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final Object invoke(JSONObject jSONObject, CallContext callContext) {
                        RxBus.LIZJ().LIZ(new C1420170mx2(this.a, jSONObject.optInt("type"), null));
                        return null;
                    }
                }), TuplesKt.to("showShortTouchArea", new C267320ASx()), TuplesKt.to("activityMagicGestureStatusChange", new C1423110n1m()), TuplesKt.to("setTopRightBannerWidth", new C270040AbP()));
            }

            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatefulMethod.Provider> LIZLLL() {
                return MapsKt__MapsKt.mapOf(TuplesKt.to("userInfo", new BaseStatefulMethod.Provider() { // from class: X.0mwe
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1420220mx7();
                    }
                }), TuplesKt.to("showToolTip", new BaseStatefulMethod.Provider() { // from class: X.06yP
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1823506yM();
                    }
                }), TuplesKt.to("finishLottieAnimation", new BaseStatefulMethod.Provider() { // from class: X.0mnN
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1414170mnM();
                    }
                }), TuplesKt.to("vcdAuthorize", new BaseStatefulMethod.Provider() { // from class: X.0mwg
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1420210mx6();
                    }
                }), TuplesKt.to("lottieAnimation", new BaseStatefulMethod.Provider() { // from class: X.0mnK
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1414140mnJ();
                    }
                }), TuplesKt.to("login", new BaseStatefulMethod.Provider() { // from class: X.0mwh
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1485670oeg();
                    }
                }), TuplesKt.to("userAction", new BaseStatefulMethod.Provider() { // from class: X.0mwj
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1485190odu();
                    }
                }), TuplesKt.to("aweme_broadcast", new BaseStatefulMethod.Provider() { // from class: X.0mwL
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1410410mhI("aweme_broadcast");
                    }
                }), TuplesKt.to("setNativeItem", new BaseStatefulMethod.Provider() { // from class: X.0mhX
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1410410mhI("setNativeItem");
                    }
                }), TuplesKt.to("getNativeItem", new BaseStatefulMethod.Provider() { // from class: X.0mwI
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1410410mhI("getNativeItem");
                    }
                }), TuplesKt.to("on", new BaseStatefulMethod.Provider() { // from class: X.0mhW
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1410410mhI("on");
                    }
                }), TuplesKt.to("accountLogout", new BaseStatefulMethod.Provider() { // from class: X.0mwJ
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1410410mhI("accountLogout");
                    }
                }), TuplesKt.to("aweme_openH5", new BaseStatefulMethod.Provider() { // from class: X.0mwK
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1410410mhI("aweme_openH5");
                    }
                }), TuplesKt.to("syncCertificationStatus", new BaseStatefulMethod.Provider() { // from class: X.0mhP
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1410410mhI("syncCertificationStatus");
                    }
                }), TuplesKt.to("syncReplayStatus", new BaseStatefulMethod.Provider() { // from class: X.0mwb
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1439490nSC();
                    }
                }), TuplesKt.to("uploadTraceMonitor", new BaseStatefulMethod.Provider() { // from class: X.0BpE
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C304050BpA();
                    }
                }), TuplesKt.to("ocrUploadPhoto", new BaseStatefulMethod.Provider() { // from class: X.0mrL
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1416580mrF();
                    }
                }), TuplesKt.to("showToolTip", new BaseStatefulMethod.Provider() { // from class: X.06yO
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1823506yM();
                    }
                }), TuplesKt.to("finishLottieAnimation", new BaseStatefulMethod.Provider() { // from class: X.0mnO
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1414170mnM();
                    }
                }), TuplesKt.to("vcdAuthorize", new BaseStatefulMethod.Provider() { // from class: X.0mwf
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1420210mx6();
                    }
                }), TuplesKt.to("lottieAnimation", new BaseStatefulMethod.Provider() { // from class: X.0mnL
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1414140mnJ();
                    }
                }), TuplesKt.to("userAction", new BaseStatefulMethod.Provider() { // from class: X.0mwi
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1485190odu();
                    }
                }), TuplesKt.to("aweme_broadcast", new BaseStatefulMethod.Provider() { // from class: X.0mwM
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1410410mhI("aweme_broadcast");
                    }
                }), TuplesKt.to("setNativeItem", new BaseStatefulMethod.Provider() { // from class: X.0mhY
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1410410mhI("setNativeItem");
                    }
                }), TuplesKt.to("getNativeItem", new BaseStatefulMethod.Provider() { // from class: X.0mwN
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1410410mhI("getNativeItem");
                    }
                }), TuplesKt.to("on", new BaseStatefulMethod.Provider() { // from class: X.0mhZ
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1410410mhI("on");
                    }
                }), TuplesKt.to("accountLogout", new BaseStatefulMethod.Provider() { // from class: X.0mwO
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1410410mhI("accountLogout");
                    }
                }), TuplesKt.to("aweme_openH5", new BaseStatefulMethod.Provider() { // from class: X.0mwP
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1410410mhI("aweme_openH5");
                    }
                }), TuplesKt.to("syncCertificationStatus", new BaseStatefulMethod.Provider() { // from class: X.0mhQ
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1410410mhI("syncCertificationStatus");
                    }
                }), TuplesKt.to("syncReplayStatus", new BaseStatefulMethod.Provider() { // from class: X.0mwc
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1439490nSC();
                    }
                }), TuplesKt.to("startPrivateVIPLive", new BaseStatefulMethod.Provider() { // from class: X.0mgc
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1409970mga();
                    }
                }), TuplesKt.to("openLiveCert", new BaseStatefulMethod.Provider() { // from class: X.0mqJ
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new BaseStatefulMethod<JSONObject, JSONObject>() { // from class: X.0mqI
                            public final CompositeDisposable a = new CompositeDisposable();

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void onTerminate() {
                                this.a.clear();
                            }

                            /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void invoke(org.json.JSONObject r10, com.bytedance.ies.web.jsbridge2.CallContext r11) {
                                /*
                                    Method dump skipped, instructions count: 464
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1415990mqI.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
                            }
                        };
                    }
                }), TuplesKt.to("openAliCloudCert", new BaseStatefulMethod.Provider() { // from class: X.0mqS
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1416060mqP();
                    }
                }), TuplesKt.to("getAliCloudMetaInfo", new BaseStatefulMethod.Provider() { // from class: X.0mqh
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1416100mqT();
                    }
                }), TuplesKt.to("getAliCloudMetaInfo", new BaseStatefulMethod.Provider() { // from class: X.0mqi
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1416100mqT();
                    }
                }), TuplesKt.to("ocrUploadPhoto", new BaseStatefulMethod.Provider() { // from class: X.0mrK
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1416580mrF();
                    }
                }), TuplesKt.to("switchFlashConfig", new BaseStatefulMethod.Provider() { // from class: X.0aCs
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C930260aCr();
                    }
                }), TuplesKt.to("refreshPromotions", new BaseStatefulMethod.Provider() { // from class: X.0mnW
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1414260mnV();
                    }
                }), TuplesKt.to("modifiedPromotions", new BaseStatefulMethod.Provider() { // from class: X.0mmG
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1413480mmF();
                    }
                }), TuplesKt.to("createFansGroup", new BaseStatefulMethod.Provider() { // from class: X.0mwQ
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1420050mwq("createFansGroup");
                    }
                }), TuplesKt.to("enterFansGroupChat", new BaseStatefulMethod.Provider() { // from class: X.0mwR
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1420050mwq("enterFansGroupChat");
                    }
                }), TuplesKt.to("joinFansGroup", new BaseStatefulMethod.Provider() { // from class: X.0mwS
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1420050mwq("joinFansGroup");
                    }
                }), TuplesKt.to("openFansGroupSetting", new BaseStatefulMethod.Provider() { // from class: X.0mwT
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1420050mwq("openFansGroupSetting");
                    }
                }), TuplesKt.to("directFlashPurchaseCategories", new BaseStatefulMethod.Provider() { // from class: X.0Blq
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C288540BCn();
                    }
                }), TuplesKt.to("roomBannerAnimation", new BaseStatefulMethod.Provider() { // from class: X.06rf
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1781906re();
                    }
                }), TuplesKt.to("activityNameBar", new BaseStatefulMethod.Provider() { // from class: X.0Blr
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C288370BBw();
                    }
                }), TuplesKt.to("openProductList", new BaseStatefulMethod.Provider() { // from class: X.06oB
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1759906o6();
                    }
                }), TuplesKt.to("handleDetainmentDialog", new BaseStatefulMethod.Provider() { // from class: X.06oD
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1760506oC();
                    }
                }), TuplesKt.to("pixarActivityDidLoad", new BaseStatefulMethod.Provider() { // from class: X.0Bls
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C287250B7o();
                    }
                }), TuplesKt.to("pixActivity", new BaseStatefulMethod.Provider() { // from class: X.0BmX
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C302400BmV();
                    }
                }), TuplesKt.to("closeLiveRoom", new BaseStatefulMethod.Provider() { // from class: X.0mlb
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1413060mlZ();
                    }
                }), TuplesKt.to("closeAnchorLiveRoom", new BaseStatefulMethod.Provider() { // from class: X.06oR
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1761906oQ();
                    }
                }), TuplesKt.to("privilege_wear_notification", new BaseStatefulMethod.Provider() { // from class: X.0mwD
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1419630mwA();
                    }
                }), TuplesKt.to("showShortTouchBubble", new BaseStatefulMethod.Provider() { // from class: X.0mwn
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1420040mwp();
                    }
                }), TuplesKt.to("secondValid", new BaseStatefulMethod.Provider() { // from class: X.0mkf
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1412490mke();
                    }
                }), TuplesKt.to("openLiveNotificationPanel", new BaseStatefulMethod.Provider() { // from class: X.0ajT
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C950410ajM();
                    }
                }), TuplesKt.to("openByteCert", new BaseStatefulMethod.Provider() { // from class: X.0mrV
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1416690mrQ();
                    }
                }), TuplesKt.to("doLiveCert", new BaseStatefulMethod.Provider() { // from class: X.0mrB
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1416430mr0();
                    }
                }), TuplesKt.to("getLiveLocalLifeRoomInfo", new BaseStatefulMethod.Provider() { // from class: X.0mwV
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1420430mxS();
                    }
                }), TuplesKt.to("commentPin", new BaseStatefulMethod.Provider() { // from class: X.0mwY
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1585960rGR();
                    }
                }), TuplesKt.to("openLiveLifeGrouponPage", new BaseStatefulMethod.Provider() { // from class: X.0mwa
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1420280mxD();
                    }
                }), TuplesKt.to("set_session_info", new BaseStatefulMethod.Provider() { // from class: X.0mls
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1413210mlo();
                    }
                }), TuplesKt.to("fetch_session_info", new BaseStatefulMethod.Provider() { // from class: X.0PG7
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C0PG5();
                    }
                }), TuplesKt.to("sendPoiLog", new BaseStatefulMethod.Provider() { // from class: X.0PFT
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C0PFR();
                    }
                }), TuplesKt.to("getLiveLifeCouponInfo", new BaseStatefulMethod.Provider() { // from class: X.0PGA
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C0PG8();
                    }
                }), TuplesKt.to("registerLiveLifeMsgCenter", new BaseStatefulMethod.Provider() { // from class: X.0mli
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1413140mlh();
                    }
                }), TuplesKt.to("unRegisterLiveLifeMsgCenter", new BaseStatefulMethod.Provider() { // from class: X.0mlj
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1413130mlg();
                    }
                }), TuplesKt.to("postLiveLifeMsg", new BaseStatefulMethod.Provider() { // from class: X.0mly
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1413280mlv();
                    }
                }), TuplesKt.to("localLife.getPageBtm", new BaseStatefulMethod.Provider() { // from class: X.0PGd
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C646180PGb();
                    }
                }), TuplesKt.to("localLife.getBcmChain", new BaseStatefulMethod.Provider() { // from class: X.0PGa
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C0PGX();
                    }
                }), TuplesKt.to("localLife.createBtmSourceToken", new BaseStatefulMethod.Provider() { // from class: X.0PGS
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C0PGO();
                    }
                }), TuplesKt.to("localLife.setBcmParam", new BaseStatefulMethod.Provider() { // from class: X.0PGT
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C0PGP();
                    }
                }), TuplesKt.to("localLife.registerBtmPage", new BaseStatefulMethod.Provider() { // from class: X.0PGW
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C0PGU();
                    }
                }), TuplesKt.to("getPushOpenType", new BaseStatefulMethod.Provider() { // from class: X.0PGD
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C0PGC();
                    }
                }), TuplesKt.to("live.getRecordingStatus", new BaseStatefulMethod.Provider() { // from class: X.0PGG
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC667660Q0r<JsonObject, LiveGetRecordingStatusResultModel>() { // from class: X.0PGE
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r1v2, types: [X.0PGF] */
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object params, CallContext context) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                boolean zIsRecording = C1713006gX.LIZLLL().LJ().isRecording();
                                String source = C1713006gX.LIZLLL().LJ().getSource();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("isRecording=");
                                sb.append(zIsRecording);
                                sb.append(" curSource=");
                                sb.append(source);
                                ALogger.i("GetRecordingStatusMethod", StringBuilderCache.release(sb));
                                LiveGetRecordingStatusResultModel liveGetRecordingStatusResultModel = new LiveGetRecordingStatusResultModel();
                                liveGetRecordingStatusResultModel.LIZ(LiveGetRecordingStatusResultModel.Code.Success);
                                ?? r1 = new Object() { // from class: X.0PGF

                                    @SerializedName("isRecording")
                                    public Boolean LIZ;

                                    @SerializedName("source")
                                    public String LIZIZ;

                                    public final void LIZ(Boolean bool) {
                                        this.LIZ = bool;
                                    }

                                    public final void LIZIZ(String str) {
                                        this.LIZIZ = str;
                                    }
                                };
                                r1.LIZ(Boolean.valueOf(zIsRecording));
                                r1.LIZIZ(source);
                                liveGetRecordingStatusResultModel.LIZIZ(r1);
                                finishWithResult(liveGetRecordingStatusResultModel);
                            }
                        };
                    }
                }), TuplesKt.to("live.screenRecordAction", new BaseStatefulMethod.Provider() { // from class: X.0PGJ
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC667670Q0s<C0PGI, LiveScreenRecordActionResultModel>() { // from class: X.0PGH
                            public final void LJIIIIZZ(String str) {
                                ALogger.e("ScreenRecordActionMethod", str);
                                LiveScreenRecordActionResultModel liveScreenRecordActionResultModel = new LiveScreenRecordActionResultModel();
                                liveScreenRecordActionResultModel.LIZ(LiveScreenRecordActionResultModel.Code.Failed);
                                liveScreenRecordActionResultModel.LIZIZ(str);
                                finishWithResult(liveScreenRecordActionResultModel);
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:35:0x00f0, code lost:
                            
                                if (r1 == null) goto L36;
                             */
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void invoke(java.lang.Object r8, com.bytedance.ies.web.jsbridge2.CallContext r9) {
                                /*
                                    Method dump skipped, instructions count: 361
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C0PGH.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
                            }
                        };
                    }
                }), TuplesKt.to("set_admin_permission_result", new BaseStatefulMethod.Provider() { // from class: X.07IQ
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C07II();
                    }
                }), TuplesKt.to("community.getEnableLiveHistory", new BaseStatefulMethod.Provider() { // from class: X.0moz
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1415160mox();
                    }
                }), TuplesKt.to("getBatchClientSettings", new BaseStatefulMethod.Provider() { // from class: X.0Blt
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C0B3D();
                    }
                }), TuplesKt.to("live.canSwitchAccount", new BaseStatefulMethod.Provider() { // from class: X.0PFV
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C0Q0M<JsonObject, LiveCanSwitchAccountResultModel>() { // from class: X.0PFU
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object params, CallContext context) {
                                int level;
                                InterfaceC1485280oe3 interfaceC1485280oe3User;
                                IUser currentUser;
                                IUserHonor userHonor;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                                if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null && (userHonor = currentUser.getUserHonor()) != null) {
                                    level = userHonor.getLevel();
                                } else {
                                    level = 0;
                                }
                                LiveCanSwitchAccountResultModel liveCanSwitchAccountResultModel = new LiveCanSwitchAccountResultModel();
                                liveCanSwitchAccountResultModel.LIZ(LiveCanSwitchAccountResultModel.Code.Success);
                                liveCanSwitchAccountResultModel.LIZIZ(Boolean.valueOf(C282300AvB.LIZ(level)));
                                finishWithResult(liveCanSwitchAccountResultModel);
                            }
                        };
                    }
                }), TuplesKt.to("live.openStickerList", new BaseStatefulMethod.Provider() { // from class: X.0mwU
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1762106oS<JsonObject, Object>() { // from class: X.0mwx
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object params, CallContext context) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                C1420340mxJ c1420340mxJLIZ = C1420150mx0.LIZ();
                                if (c1420340mxJLIZ == null) {
                                    finishWithFailure();
                                } else {
                                    c1420340mxJLIZ.ib();
                                    finishWithSuccess();
                                }
                            }
                        };
                    }
                }), TuplesKt.to("live.getStickerInfo", new BaseStatefulMethod.Provider() { // from class: X.0mwW
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1412140mk5<C1420140mwz, LiveGetStickerInfoResultModel>() { // from class: X.0mwy
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                Long longOrNull;
                                C1420140mwz params = (C1420140mwz) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                C1420340mxJ c1420340mxJLIZ = C1420150mx0.LIZ();
                                String strLIZ = params.LIZ();
                                if (strLIZ != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ)) != null) {
                                    long jLongValue = longOrNull.longValue();
                                    if (jLongValue != -1 && c1420340mxJLIZ != null) {
                                        int iCf = c1420340mxJLIZ.cf(jLongValue);
                                        LiveGetStickerInfoResultModel liveGetStickerInfoResultModel = new LiveGetStickerInfoResultModel();
                                        liveGetStickerInfoResultModel.LIZ(LiveGetStickerInfoResultModel.Code.Success);
                                        boolean z = true;
                                        if (iCf != 1) {
                                            z = false;
                                        }
                                        liveGetStickerInfoResultModel.LIZIZ(Boolean.valueOf(z));
                                        finishWithResult(liveGetStickerInfoResultModel);
                                        return;
                                    }
                                }
                                LiveGetStickerInfoResultModel liveGetStickerInfoResultModel2 = new LiveGetStickerInfoResultModel();
                                liveGetStickerInfoResultModel2.LIZ(LiveGetStickerInfoResultModel.Code.Failed);
                                liveGetStickerInfoResultModel2.LIZIZ(Boolean.FALSE);
                                finishWithResult(liveGetStickerInfoResultModel2);
                            }
                        };
                    }
                }), TuplesKt.to("live.addSticker", new BaseStatefulMethod.Provider() { // from class: X.0mwX
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1411640mjH<C1420360mxL, LiveAddStickerResultModel>() { // from class: X.0mxI
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                C1480460oWH c1480460oWHT6;
                                Long longOrNull;
                                C1420360mxL params = (C1420360mxL) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                C1420340mxJ c1420340mxJLIZ = C1420150mx0.LIZ();
                                if (c1420340mxJLIZ != null && (c1480460oWHT6 = c1420340mxJLIZ.t6()) != null) {
                                    String strLIZ = params.LIZ();
                                    if (strLIZ != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ)) != null) {
                                        long jLongValue = longOrNull.longValue();
                                        if (jLongValue != -1 && c1480460oWHT6.LIZ(jLongValue) != null) {
                                            boolean zE0 = c1420340mxJLIZ.e0(jLongValue);
                                            LiveAddStickerResultModel liveAddStickerResultModel = new LiveAddStickerResultModel();
                                            liveAddStickerResultModel.LIZ((LiveAddStickerResultModel.Code) OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(zE0), LiveAddStickerResultModel.Code.Success), LiveAddStickerResultModel.Code.CanNotOperateSticker));
                                            finishWithResult(liveAddStickerResultModel);
                                            return;
                                        }
                                    }
                                    LiveAddStickerResultModel.Code code = LiveAddStickerResultModel.Code.NotFoundSticker;
                                    LiveAddStickerResultModel liveAddStickerResultModel2 = new LiveAddStickerResultModel();
                                    liveAddStickerResultModel2.LIZ(code);
                                    finishWithResult(liveAddStickerResultModel2);
                                    return;
                                }
                                LiveAddStickerResultModel.Code code2 = LiveAddStickerResultModel.Code.FetchStickerListFail;
                                LiveAddStickerResultModel liveAddStickerResultModel3 = new LiveAddStickerResultModel();
                                liveAddStickerResultModel3.LIZ(code2);
                                finishWithResult(liveAddStickerResultModel3);
                            }
                        };
                    }
                }), TuplesKt.to("live.removeSticker", new BaseStatefulMethod.Provider() { // from class: X.0mwZ
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1411570mjA<C1420310mxG, LiveRemoveStickerResultModel>() { // from class: X.0mxH
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                C1480460oWH c1480460oWHT6;
                                Long longOrNull;
                                C1420310mxG params = (C1420310mxG) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                C1420340mxJ c1420340mxJLIZ = C1420150mx0.LIZ();
                                if (c1420340mxJLIZ != null && (c1480460oWHT6 = c1420340mxJLIZ.t6()) != null) {
                                    String strLIZ = params.LIZ();
                                    if (strLIZ != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ)) != null) {
                                        long jLongValue = longOrNull.longValue();
                                        if (jLongValue != -1 && c1480460oWHT6.LIZ(jLongValue) != null) {
                                            boolean zHd = c1420340mxJLIZ.hd(jLongValue);
                                            LiveRemoveStickerResultModel liveRemoveStickerResultModel = new LiveRemoveStickerResultModel();
                                            liveRemoveStickerResultModel.LIZ((LiveRemoveStickerResultModel.Code) OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(zHd), LiveRemoveStickerResultModel.Code.Success), LiveRemoveStickerResultModel.Code.CanNotOperateSticker));
                                            finishWithResult(liveRemoveStickerResultModel);
                                            return;
                                        }
                                    }
                                    LiveRemoveStickerResultModel.Code code = LiveRemoveStickerResultModel.Code.NotFoundSticker;
                                    LiveRemoveStickerResultModel liveRemoveStickerResultModel2 = new LiveRemoveStickerResultModel();
                                    liveRemoveStickerResultModel2.LIZ(code);
                                    finishWithResult(liveRemoveStickerResultModel2);
                                    return;
                                }
                                LiveRemoveStickerResultModel.Code code2 = LiveRemoveStickerResultModel.Code.FetchStickerListFail;
                                LiveRemoveStickerResultModel liveRemoveStickerResultModel3 = new LiveRemoveStickerResultModel();
                                liveRemoveStickerResultModel3.LIZ(code2);
                                finishWithResult(liveRemoveStickerResultModel3);
                            }
                        };
                    }
                }), TuplesKt.to("live.getReplaySetting", new BaseStatefulMethod.Provider() { // from class: X.0mlJ
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                        if (iBroadcastService != null) {
                            return iBroadcastService.getGetReplaySettingMethod();
                        }
                        return null;
                    }
                }), TuplesKt.to("live.updateReplaySetting", new BaseStatefulMethod.Provider() { // from class: X.0mlK
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                        if (iBroadcastService != null) {
                            return iBroadcastService.getUpdateReplaySettingMethod();
                        }
                        return null;
                    }
                }), TuplesKt.to("live.runAiService", new BaseStatefulMethod.Provider() { // from class: X.0mwd
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1423950n38();
                    }
                }));
            }

            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatelessMethod<?, ?>> LJIIIIZZ(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // X.AbstractC1419370mvk
            public final Map<String, IJavaMethod> LIZJ(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("openBindPhone", new IJavaMethod(new WeakReference(manager.getActivity())) { // from class: X.0abm
                    public final WeakReference<Context> a;

                    {
                        this.a = weakReference;
                    }

                    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
                    public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
                        if (this.a.get() instanceof Activity) {
                            ((IHostApp) ServiceManager.getService(IHostApp.class)).startBindPhoneDialogFragment((Activity) this.a.get(), "", "", new InterfaceC1034210cuW() { // from class: X.0abn
                                @Override // X.InterfaceC1034210cuW
                                public final void LIZ(boolean z) {
                                }
                            });
                            jSONObject.put("code", 1);
                        } else {
                            jSONObject.put("code", 0);
                        }
                    }
                }));
            }

            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatefulMethod.Provider> LJFF(final InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return MapsKt__MapsKt.mapOf(TuplesKt.to("zhimaOpen", new BaseStatefulMethod.Provider() { // from class: X.0mrn
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1416050mqO(new WeakReference(manager.getActivity()));
                    }
                }), TuplesKt.to("publishVideo", new BaseStatefulMethod.Provider() { // from class: X.0ak2
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        C950810ak0 c950810ak0 = new C950810ak0();
                        c950810ak0.a = new WeakReference<>(manager.getActivity());
                        return c950810ak0;
                    }
                }), TuplesKt.to("publishVideo", new BaseStatefulMethod.Provider() { // from class: X.0ak3
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        C950810ak0 c950810ak0 = new C950810ak0();
                        c950810ak0.a = new WeakReference<>(manager.getActivity());
                        return c950810ak0;
                    }
                }), TuplesKt.to("zhimaOpen", new BaseStatefulMethod.Provider() { // from class: X.0mro
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1416050mqO(new WeakReference(manager.getActivity()));
                    }
                }), TuplesKt.to("rechargeScreenShield", new BaseStatefulMethod.Provider() { // from class: X.0aai
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC945030aag<C945010aae, Object>(new WeakReference(manager.getActivity())) { // from class: X.0aaf
                            {
                                Intrinsics.checkNotNullParameter(contextRef, "contextRef");
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                Window window;
                                Window window2;
                                C945010aae params = (C945010aae) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                if (new SettingKey<Boolean>() { // from class: X.081I
                                    {
                                        Boolean bool = Boolean.TRUE;
                                    }
                                }.getValue().booleanValue()) {
                                    Activity activityLIZ = C1295704vQ.LIZ(context.getContext());
                                    Integer numLIZ = params.LIZ();
                                    if (numLIZ != null && numLIZ.intValue() == 1) {
                                        if (activityLIZ != null && (window2 = activityLIZ.getWindow()) != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window2, 8192, 8192);
                                        }
                                    } else if (activityLIZ != null && (window = activityLIZ.getWindow()) != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8192);
                                    }
                                    finishWithSuccess();
                                    return;
                                }
                                finishWithSuccess();
                            }
                        };
                    }
                }), TuplesKt.to("openMultiSelectPhotoLibrary", new BaseStatefulMethod.Provider() { // from class: X.0mwG
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1443070nXy(new WeakReference(manager.getActivity()));
                    }
                }), TuplesKt.to("selectMedia", new BaseStatefulMethod.Provider() { // from class: X.0mwk
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1420230mx8();
                    }
                }), TuplesKt.to("vipRecord", new BaseStatefulMethod.Provider() { // from class: X.0mwl
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new VipRecordMethod();
                    }
                }), TuplesKt.to("uploadMedia", new BaseStatefulMethod.Provider() { // from class: X.0mwm
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1485880of1();
                    }
                }), TuplesKt.to("live.updateCacheData", new BaseStatefulMethod.Provider() { // from class: X.0mhA
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1410310mh8();
                    }
                }), TuplesKt.to("saveDraft", new BaseStatefulMethod.Provider() { // from class: X.0mwH
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C16MZ(manager.getActivity());
                    }
                }));
            }
        }).subscribe();
        ((IBrowserService) ServiceManager.getService(IBrowserService.class)).registerExternalMethodFactory(((IJsbridgeProviderService) ServiceManager.LJIIJ(IJsbridgeProviderService.class)).provideRoomJsbridgeFactory()).subscribe();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public boolean isInteracting() {
        ILiveService liveService = TTLiveSDKContext.getLiveService();
        if (liveService == null) {
            ALogger.e("RoomService", "get isInteracting status failed case of liveService is null");
            return false;
        }
        if (liveService.getInteractStateMonitor() == null) {
            ALogger.e("RoomService", "get isInteracting status failed case of interactStateMonitor is null");
            return false;
        }
        if (((Integer) C0C7H.LJIIJ().LIZIZ).intValue() != 2 && !Boolean.valueOf(((IInteractService) ServiceManager.getService(IInteractService.class)).isGuestLinker()).booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public void registerActions() {
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<Void>() { // from class: X.06qZ
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                Object obj = ((HashMap) map).get(MiPushMessage.KEY_CONTENT);
                if (obj != null) {
                    ToastUtil.centerToast(obj.toString());
                    LIZIZ(null);
                }
            }
        });
        if (new SettingKey<Boolean>() { // from class: X.0807
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            C1429650nCK.LIZIZ().LIZJ(new C1429550nCA());
        }
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<Void>() { // from class: X.0nwb
            /* JADX WARN: Removed duplicated region for block: B:110:0x01d8  */
            /* JADX WARN: Removed duplicated region for block: B:112:0x01e3  */
            /* JADX WARN: Removed duplicated region for block: B:114:0x01fa  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x0127  */
            /* JADX WARN: Removed duplicated region for block: B:85:0x013d  */
            @Override // X.AbstractC1429590nCE
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(java.util.Map r24) throws java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 510
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1458340nwb.LIZJ(java.util.Map):void");
            }
        });
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<JSONObject>() { // from class: X.0nCD
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                String string;
                HashMap map2 = (HashMap) map;
                Object obj = map2.get("event_name");
                Object obj2 = map2.get("params");
                if (obj2 != null) {
                    string = obj2.toString();
                } else {
                    string = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("event_name = ");
                sb.append(obj);
                sb.append(", logParams");
                sb.append(string);
                StringBuilderCache.release(sb);
                try {
                    final JSONObject jSONObject = new JSONObject("");
                    if (obj != null) {
                        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                        String string2 = obj.toString();
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        iLiveLoggerLIZLLL.sendLog(string2, MapsKt__MapsKt.toMap(SequencesKt___SequencesKt.map(SequencesKt__SequencesKt.asSequence(itKeys), new Function1<String, Pair<? extends String, ? extends String>>() { // from class: com.bytedance.android.livesdk.action.instance.LiveLogAction$asMap$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Pair<? extends String, ? extends String> invoke(String str) throws JSONException {
                                String string3;
                                String str2 = str;
                                Object obj3 = jSONObject.get(str2);
                                if (obj3 == null || (string3 = obj3.toString()) == null) {
                                    string3 = "";
                                }
                                return TuplesKt.to(str2, string3);
                            }
                        })), Room.class, C274780Aj3.class);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("event_name = ");
                        sb2.append(obj);
                        sb2.append(", logParams");
                        sb2.append(string);
                        StringBuilderCache.release(sb2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.act1.ins3.liv412", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("event_name = ");
                    sb3.append(obj);
                    sb3.append(", logParams=");
                    sb3.append(string);
                    sb3.append(", exception=");
                    sb3.append(e.getMessage());
                    StringBuilderCache.release(sb3);
                }
                LIZIZ(null);
            }
        });
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<Void>() { // from class: X.0nCN
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v9, types: [X.0nCI] */
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                List<C1429690nCO> list = (List) GsonProtectorUtils.fromJson(GsonHelper.get(), String.valueOf(((HashMap) map).get("actions")), new TypeToken<List<C1429690nCO>>() { // from class: X.0FfV
                }.getType());
                if (Lists.isEmpty(list)) {
                    return;
                }
                for (C1429690nCO c1429690nCO : list) {
                    String str = c1429690nCO.LIZ;
                    final List<String> list2 = c1429690nCO.LIZIZ;
                    C1429650nCK.LIZIZ().LIZ(str, new InterfaceC1429600nCF() { // from class: X.0nCI
                        @Override // X.InterfaceC1429600nCF
                        public final void LIZ(Throwable th) {
                        }

                        @Override // X.InterfaceC1429600nCF
                        public final void onSuccess(Object obj) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                C1429650nCK.LIZIZ().LIZ((String) it.next(), null);
                            }
                        }
                    });
                }
                LIZIZ(null);
            }
        });
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<JSONObject>() { // from class: X.0soO
            public String LIZJ;
            public String LIZLLL = "";
            public Disposable LJ;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                HashMap map2 = (HashMap) map;
                long jLJFF = C918490Zts.LJFF(String.valueOf(map2.get("gift_id")));
                int iLIZLLL = C918490Zts.LIZLLL(String.valueOf(map2.get("count")));
                if (map2.get("allow_charge") != null) {
                    C918490Zts.LIZLLL(String.valueOf(map2.get("allow_charge")));
                }
                this.LIZJ = String.valueOf(map2.get("gift_type"));
                this.LIZLLL = String.valueOf(map2.get("gift_source"));
                if (jLJFF > 0 && iLIZLLL > 0) {
                    IGiftServiceExternal iGiftServiceExternal = (IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class);
                    SendGiftSource sendGiftFrom = SendGiftSource.Schema;
                    String giftSourceLog = this.LIZLLL;
                    String requestSourceLog = this.LIZJ;
                    Intrinsics.checkNotNullParameter(sendGiftFrom, "sendGiftFrom");
                    Intrinsics.checkNotNullParameter(giftSourceLog, "giftSourceLog");
                    Intrinsics.checkNotNullParameter(requestSourceLog, "requestSourceLog");
                    long j = 0;
                    Object[] objArr = 0 == true ? 1 : 0;
                    Object[] objArr2 = 0 == true ? 1 : 0;
                    Object[] objArr3 = 0 == true ? 1 : 0;
                    Object[] objArr4 = 0 == true ? 1 : 0;
                    Object[] objArr5 = 0 == true ? 1 : 0;
                    Object[] objArr6 = 0 == true ? 1 : 0;
                    Object[] objArr7 = 0 == true ? 1 : 0;
                    Object[] objArr8 = 0 == true ? 1 : 0;
                    Object[] objArr9 = 0 == true ? 1 : 0;
                    Object[] objArr10 = 0 == true ? 1 : 0;
                    Object[] objArr11 = 0 == true ? 1 : 0;
                    Object[] objArr12 = 0 == true ? 1 : 0;
                    Object[] objArr13 = 0 == true ? 1 : 0;
                    Object[] objArr14 = 0 == true ? 1 : 0;
                    Object[] objArr15 = 0 == true ? 1 : 0;
                    Object[] objArr16 = 0 == true ? 1 : 0;
                    Object[] objArr17 = 0 == true ? 1 : 0;
                    Object[] objArr18 = 0 == true ? 1 : 0;
                    Object[] objArr19 = 0 == true ? 1 : 0;
                    Object[] objArr20 = 0 == true ? 1 : 0;
                    Object[] objArr21 = 0 == true ? 1 : 0;
                    Object[] objArr22 = 0 == true ? 1 : 0;
                    Object[] objArr23 = 0 == true ? 1 : 0;
                    Object[] objArr24 = 0 == true ? 1 : 0;
                    Object[] objArr25 = 0 == true ? 1 : 0;
                    Object[] objArr26 = 0 == true ? 1 : 0;
                    Object[] objArr27 = 0 == true ? 1 : 0;
                    Object[] objArr28 = 0 == true ? 1 : 0;
                    Observable<ExtraResponse<ISendGiftResult, ? extends Extra>> observableSendGift = iGiftServiceExternal.sendGift(new C1645340soD(jLJFF, sendGiftFrom, null, objArr, 0, 0 == true ? 1 : 0, giftSourceLog, requestSourceLog, objArr2, objArr3, 0 == true ? 1 : 0, objArr4, objArr5, 0 == true ? 1 : 0, objArr6, 0 == true ? 1 : 0, 0 == true ? 1 : 0, objArr7, j, objArr8, 0 == true ? 1 : 0, objArr9, 0 == true ? 1 : 0, 0 == true ? 1 : 0, objArr10, objArr11, objArr12, objArr13, objArr14, objArr15, objArr16, 0 == true ? 1 : 0, j, objArr17, objArr18, 0 == true ? 1 : 0, objArr19, objArr20, objArr21, objArr22, objArr23, objArr24, 0 == true ? 1 : 0, objArr25, objArr26, objArr27, objArr28, -256, 262143), iLIZLLL);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    this.LJ = observableSendGift.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32(this, 98), new AConsumerS117S0100000_30(this, 448));
                }
            }
        });
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<Void>() { // from class: X.0ohq
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                InterfaceC957220auL interfaceC957220auLSD;
                InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
                if (interfaceC1614080rznLIZJ != null && (interfaceC957220auLSD = interfaceC1614080rznLIZJ.SD(new FansClubEntranceParams(FansClubEntranceParams.Page.Default, false, "", "", "", FansClubEntranceParams.Entrance.Unspecified, false, ""))) != null) {
                    interfaceC957220auLSD.show();
                }
                LIZIZ(null);
            }
        });
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<Void>() { // from class: X.0oTX
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                String str;
                String str2;
                String str3;
                Activity currentActivity;
                String str4;
                String str5;
                Object obj = ((HashMap) map).get("enter_from");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                String str6 = "other";
                if (str == null) {
                    str = "other";
                }
                Object obj2 = ((HashMap) map).get("click_type");
                if (!(obj2 instanceof String) || (str2 = (String) obj2) == null) {
                    str2 = "other";
                }
                Object obj3 = ((HashMap) map).get("charge_reason");
                if ((obj3 instanceof String) && (str5 = (String) obj3) != null) {
                    str6 = str5;
                }
                if (Intrinsics.areEqual("pay_cancel_recover", str6)) {
                    Object obj4 = ((HashMap) map).get("pre_order_id");
                    if (obj4 instanceof String) {
                        str3 = (String) obj4;
                    } else {
                        str3 = null;
                    }
                    String str7 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    Object obj5 = ((HashMap) map).get("gs");
                    if ((obj5 instanceof String) && (str4 = (String) obj5) != null) {
                        str7 = str4;
                    }
                    IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
                    if (iHostApp != null) {
                        currentActivity = iHostApp.getCurrentActivity();
                    } else {
                        currentActivity = null;
                    }
                    ShowPayCancelChargePanelEvent showPayCancelChargePanelEvent = new ShowPayCancelChargePanelEvent(str3, str7);
                    if (currentActivity != null) {
                        ((IRechargeServiceExternal) ServiceManager.LJIIJ(IRechargeServiceExternal.class)).showPayCancelChargePanel(currentActivity, showPayCancelChargePanelEvent);
                    }
                } else {
                    RxBus.LIZJ().LIZ(new C1645230so2(1, str, str2, str6));
                }
                LIZIZ(null);
            }
        });
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<Void>() { // from class: X.06o4
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().LJJLIIIJ();
                LIZIZ(null);
            }
        });
        if (!C1408660meT.LIZ.getValue().booleanValue()) {
            C1429650nCK.LIZIZ().LIZJ(new C1748306mE());
        }
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<Void>() { // from class: X.0nCB
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                RxBus.LIZJ().LIZ(new OpenStickerEventKt(null));
            }
        });
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<Void>() { // from class: X.0nDy
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                RxBus.LIZJ().LIZ(new C1430660nDx());
            }
        });
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<JSONObject>() { // from class: X.0nwc
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                ((IInteractService) ServiceManager.getService(IInteractService.class)).getVideoTalkService().LJFF("webcast_inroom_bigparty");
                LIZIZ(null);
            }
        });
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<JSONObject>() { // from class: X.0oTD
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                ((IInteractService) ServiceManager.getService(IInteractService.class)).getAudioTalkService().S("webcast_audiotalk_invite");
                LIZIZ(null);
            }
        });
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<Void>() { // from class: X.07cL
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                String str;
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_EC_FLASH_RED_DOT_CLICK_EVER;
                Boolean bool = Boolean.TRUE;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, bool);
                Object obj = ((HashMap) map).get("targetId");
                if (obj instanceof String) {
                    str = (String) obj;
                    if (str != null && str.length() == 0) {
                        return;
                    }
                } else {
                    str = null;
                }
                Activity topActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTopActivity();
                if (topActivity == null) {
                    return;
                }
                Bundle bundle = new Bundle();
                if (str == null) {
                    str = "";
                }
                bundle.putString("target_id", str);
                bundle.putLong("click_time", System.currentTimeMillis());
                ((IHostCommerceServiceLive) ServiceManager.LJIIJ(IHostCommerceServiceLive.class)).tryShowLiveFlashFragment(topActivity, bundle, null);
            }
        });
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<Void>() { // from class: X.0CNB
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                final String str;
                final String str2;
                final String str3;
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
                HashMap map2 = (HashMap) map;
                Object obj = map2.get("nickName");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                Object obj2 = map2.get("uid");
                if (!(obj2 instanceof String) || (str2 = (String) obj2) == null) {
                    str2 = "";
                }
                Object obj3 = map2.get("secId");
                if (!(obj3 instanceof String) || (str3 = (String) obj3) == null) {
                    str3 = "";
                }
                if (!Intrinsics.areEqual(str2, "") && !Intrinsics.areEqual(str3, "")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("确认要与 ");
                    sb.append(LinkPlayerInfo.getUserNameWithCut(str));
                    sb.append("断开连线吗");
                    String strRelease = StringBuilderCache.release(sb);
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: X.05W6
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialog, int i) {
                            Intrinsics.checkNotNullParameter(dialog, "dialog");
                            dialog.dismiss();
                            try {
                                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).kickOutLinkUserInChatRoom(str2, str3, str);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.act1.ins3.KickOutUserInLinkAction$invoke$1", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                                ALogger.d("KickOutUserInLinkAction", "kickOutLinkUserInChatRoom-error");
                            }
                        }
                    };
                    Activity topActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTopActivity();
                    if (topActivity == null) {
                        return;
                    }
                    C07KC c07kc = new C07KC(topActivity);
                    c07kc.LIZIZ = strRelease;
                    c07kc.LJ = onClickListener;
                    c07kc.LJFF = "断开";
                    Intrinsics.checkNotNull(strLJJIII);
                    c07kc.LIZ(strLJJIII, new DialogInterface.OnClickListener() { // from class: X.0COG
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.dismiss();
                        }
                    });
                    c07kc.LIZJ();
                }
            }
        });
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<Unit>() { // from class: X.0o0b
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                Long longOrNull;
                long jLongValue;
                String string;
                String string2;
                String string3;
                String string4;
                Integer intOrNull;
                String string5;
                String string6;
                String string7;
                InterfaceC1616790s4A interfaceC1616790s4A;
                String string8;
                String string9;
                Long longOrNull2;
                String string10;
                Object obj = ((HashMap) map).get("type");
                if (obj != null && (string10 = obj.toString()) != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string10);
                } else {
                    longOrNull = null;
                }
                Object obj2 = ((HashMap) map).get("game_id");
                if (obj2 != null && (string9 = obj2.toString()) != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(string9)) != null) {
                    jLongValue = longOrNull2.longValue();
                } else {
                    jLongValue = 0;
                }
                String strValueOf = String.valueOf(((HashMap) map).get(Constants.APP_ID));
                String strValueOf2 = String.valueOf(((HashMap) map).get("schema"));
                String strValueOf3 = String.valueOf(((HashMap) map).get("version"));
                String strValueOf4 = String.valueOf(((HashMap) map).get("name"));
                Object obj3 = ((HashMap) map).get("source");
                if (obj3 == null || (string = obj3.toString()) == null) {
                    string = "schema";
                }
                Object obj4 = ((HashMap) map).get("activity_name");
                if (obj4 != null) {
                    string2 = obj4.toString();
                } else {
                    string2 = null;
                }
                Object obj5 = ((HashMap) map).get("cast_screen_switch");
                if (obj5 == null || (string3 = obj5.toString()) == null) {
                    string3 = "";
                }
                Object obj6 = ((HashMap) map).get("explain_card_switch");
                if (obj6 == null || (string4 = obj6.toString()) == null) {
                    string4 = "";
                }
                Object obj7 = ((HashMap) map).get("record_tool_auth");
                if (obj7 != null && (string8 = obj7.toString()) != null) {
                    intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string8);
                } else {
                    intOrNull = null;
                }
                Object obj8 = ((HashMap) map).get("page_source");
                if (obj8 == null || (string5 = obj8.toString()) == null) {
                    string5 = "";
                }
                Object obj9 = ((HashMap) map).get("oe_source");
                if (obj9 == null || (string6 = obj9.toString()) == null) {
                    string6 = "";
                }
                Object obj10 = ((HashMap) map).get("url_params");
                if (obj10 == null || (string7 = obj10.toString()) == null) {
                    string7 = "";
                }
                if (longOrNull != null) {
                    if (longOrNull.longValue() == 0) {
                        RxBus.LIZJ().LIZ(new C1430680nDz(CollectionsKt__CollectionsKt.emptyList()));
                        return;
                    }
                    if (longOrNull.longValue() == 1) {
                        ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).openKsong(string);
                        return;
                    } else if (longOrNull.longValue() == 2) {
                        RxBus.LIZJ().LIZ(new C968270bCA(Long.valueOf(jLongValue), null, null, 6));
                        return;
                    } else if (longOrNull.longValue() == 3) {
                        RxBus.LIZJ().LIZ(new C968270bCA(null, strValueOf, string2, 1));
                        return;
                    }
                }
                if (longOrNull != null) {
                    if (longOrNull.longValue() == 4) {
                        C1859907Ac c1859907Ac = new C1859907Ac("from_jsb");
                        c1859907Ac.LIZIZ = new C1465860o8j(jLongValue, strValueOf3, strValueOf, strValueOf2, strValueOf4, (int) longOrNull.longValue(), true, string, null, 256);
                        RxBus.LIZJ().LIZ(c1859907Ac);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("schema open gama appid ");
                        sb.append(strValueOf);
                        ALogger.i("webcast_inroom_interactive", StringBuilderCache.release(sb));
                        return;
                    }
                    if (longOrNull.longValue() == 5) {
                        RxBus.LIZJ().LIZ(new StartInteractivePlayEvent(string3, string4, intOrNull, string5, string6));
                        LiveTraceLogger.inst().getClass();
                        AbstractC212611182c.LJIIJ("start interactive play", "");
                        return;
                    } else if (longOrNull.longValue() == 6) {
                        C0QFP.f.getClass();
                        C0QFP c0qfpLIZ = C0QFO.LIZ();
                        if (c0qfpLIZ == null || (interfaceC1616790s4A = (InterfaceC1616790s4A) c0qfpLIZ.e.LIZ(c0qfpLIZ, C0QFP.g[3])) == null) {
                            return;
                        }
                        interfaceC1616790s4A.LIZ(string7);
                        return;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("type=");
                sb2.append(longOrNull);
                sb2.append(" not be support");
                ALogger.e("webcast_inroom_interactive", StringBuilderCache.release(sb2));
            }
        });
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<JSONObject>() { // from class: X.0nCU
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                String str;
                Object obj = ((HashMap) map).get("from");
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                RxBus.LIZJ().LIZ(new C1429760nCV(str));
            }
        });
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<JSONObject>() { // from class: X.06mJ
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                String str;
                Object obj = ((HashMap) map).get("source");
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "banner";
                }
                ((IGiftServiceExternal) ServiceManager.LJIIJ(IGiftServiceExternal.class)).openGroupLiveDialog(str);
            }
        });
        registerOpenKtvPanelAction();
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<Unit>() { // from class: X.06mH
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                C078W c078wLJIILIIL;
                C078V c078vLJFF = C1673506aA.LJFF();
                if ((c078vLJFF instanceof C078V) && c078vLJFF != null && (c078wLJIILIIL = c078vLJFF.LJIILIIL(ToolbarButton.MORE)) != null) {
                    c078wLJIILIIL.onClick(null);
                }
                LIZIZ(null);
            }
        });
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<Unit>() { // from class: X.0CBR
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) throws NumberFormatException {
                LiveMode value;
                InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
                int i = Integer.parseInt(String.valueOf(((HashMap) map).get("open_panel_type")));
                String strValueOf = String.valueOf(((HashMap) map).get("platform_activity_id"));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive params : openPanelType = ");
                sb.append(i);
                sb.append(", platformActivityId = ");
                sb.append(strValueOf);
                ALogger.d("receive_open_panel_for_schema_event", StringBuilderCache.release(sb));
                C0CB7.LJJJJLL(i, strValueOf);
                C04YG c04yg = RoomContext.R9;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1702306eoYl1 = roomContextLIZLLL.Yl1()) != null) {
                    value = interfaceC1702306eoYl1.getValue();
                } else {
                    value = null;
                }
                LiveMode liveMode = LiveMode.AUDIO;
                if (value == liveMode) {
                    if (i == OpenPanelType.LINK_METHOD_SETTING_PANEL.getValue()) {
                        ToastUtil.centerToast(R.string.__res_0x7f11a84d);
                        return;
                    }
                    if (i != OpenPanelType.PAID_LINK_SETTING_PANEL.getValue()) {
                        return;
                    }
                    RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                    if (roomContextLIZLLL2 != null) {
                        roomContextLIZLLL2.im1().setValue(Integer.valueOf(i));
                        roomContextLIZLLL2.vm1().setValue(strValueOf);
                    }
                    RxBus.LIZJ().LIZ(new C300240Bj1(liveMode));
                    return;
                }
                LiveMode liveMode2 = LiveMode.VIDEO;
                if (value != liveMode2) {
                    return;
                }
                RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL3 != null) {
                    roomContextLIZLLL3.im1().setValue(Integer.valueOf(i));
                    roomContextLIZLLL3.vm1().setValue(strValueOf);
                }
                RxBus.LIZJ().LIZ(new C300240Bj1(liveMode2));
            }
        });
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<Unit>() { // from class: X.06mK
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                IHostCommerceServiceLive iHostCommerceServiceLiveLIZJ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZJ();
                if (iHostCommerceServiceLiveLIZJ != null) {
                    iHostCommerceServiceLiveLIZJ.handleWebcastInRoomSchema(map);
                }
                LIZIZ(null);
            }
        });
        C1429650nCK.LIZIZ().LIZJ(new AbstractC1429590nCE<Unit>() { // from class: X.06s1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1429590nCE
            public final void LIZJ(Map<String, Object> map) {
                String string;
                Long l;
                Object objValueOf;
                String string2;
                String string3;
                String str = "";
                int i = 2;
                Object obj = null;
                try {
                    Object obj2 = ((HashMap) map).get("gift_id");
                    if (obj2 != null && (string3 = obj2.toString()) != null) {
                        objValueOf = Long.valueOf(Long.parseLong(string3));
                    } else {
                        objValueOf = null;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    Object obj3 = ((HashMap) map).get("source_from");
                    if (obj3 != null && (string2 = obj3.toString()) != null) {
                        i = Integer.parseInt(string2);
                    }
                    Object obj4 = ((HashMap) map).get("click_from");
                    if (obj4 != null && (string = obj4.toString()) != null) {
                        try {
                            obj = Unit.INSTANCE;
                            str = string;
                        } catch (Throwable th2) {
                            th = th2;
                            obj = objValueOf;
                            CatcherTrace.reportThrowable(th, "c.b.a.li.act1.ins3.int95", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            str = string;
                            l = obj;
                            ((IGiftCoreService) ServiceManager.LJIIJ(IGiftCoreService.class)).openInteractGiftDialog(null, i, l, str, null, null);
                        }
                    }
                    Result.m1866constructorimpl(obj);
                    l = objValueOf;
                } catch (Throwable th3) {
                    th = th3;
                    obj = objValueOf;
                    string = str;
                    CatcherTrace.reportThrowable(th, "c.b.a.li.act1.ins3.int95", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    str = string;
                    l = obj;
                    ((IGiftCoreService) ServiceManager.LJIIJ(IGiftCoreService.class)).openInteractGiftDialog(null, i, l, str, null, null);
                }
                ((IGiftCoreService) ServiceManager.LJIIJ(IGiftCoreService.class)).openInteractGiftDialog(null, i, l, str, null, null);
            }
        });
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public void onRoomFragmentCreate(Context context) {
        this.mContext = context;
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public void savePermissionGrantStatus(PermissionGrantStatus permissionGrantStatus) {
        this.permissionGrantStatus = permissionGrantStatus;
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public C1478670oTO setCrossRoomGift(C1478670oTO c1478670oTO) {
        this.sCrossRoomGift = c1478670oTO;
        return c1478670oTO;
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public void setIsOnNeedMuteAudioFullPage(boolean z) {
        this.isOnFullProfilePage = z;
    }

    @Override // com.bytedance.android.live.room.IRoomService, com.bytedance.android.live.room.IMiddlewareRoomService
    public void setIsOpenCropImagePage(boolean z) {
        this.isOpenCropImagePage = z;
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public void setLiveRoomDetail(DataCenter dataCenter) {
        C1EL5.LJFF(dataCenter);
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public void setOnNeedMuteAudioFullPage(boolean z) {
        this.isOnFullProfilePage = z;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public void setStreamerRoom(Room room) {
        this.mStreamerRoom = room;
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public LiveRecyclableWidget getUnionAnchorInfoWidget(boolean z) {
        return new UnionAnchorWidget(z);
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public boolean isAudienceNewMorePanel(DataCenter dataCenter) {
        return C18561078q.LIZ(dataCenter);
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public boolean isDrawerEnable(Room room) {
        return C285200Azr.LIZIZ(room);
    }

    @Override // com.bytedance.android.live.room.IRoomService, com.bytedance.android.live.room.IMiddlewareRoomService
    public boolean isNewFeedStyle(DataCenter dataCenter) {
        return C277990AoE.LIZLLL(dataCenter);
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public boolean isVrCamera(DataCenter dataCenter) {
        return VrUtils.LJIJI(dataCenter);
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public void removeInteractStateChangeListener(InterfaceC277070Amk interfaceC277070Amk) {
        this.mListeners.remove(interfaceC277070Amk);
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public void setCurrentRoom(Room room) {
        this.mCurRoom = room;
        loggerForRoomChange(room);
    }

    public static void lambda$inviteUserForGame$1(C1989907k6 c1989907k6) {
        if (c1989907k6.LIZIZ == 2) {
            ToastUtil.centerToast(R.string.__res_0x7f11b37b);
        }
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public boolean isAudienceNewMorePanelLightTheme(DataCenter dataCenter) {
        if (C18561078q.LIZ(dataCenter) && C18561078q.LIZIZ()) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ void lambda$inviteUserForGame$2(Throwable th) {
        if (th instanceof CustomApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (!TextUtils.isEmpty(apiServerException.getPrompt())) {
                ToastUtil.centerToast(apiServerException.getPrompt());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Integer num) {
        isInteracting();
        Iterator<InterfaceC277070Amk> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().onChange();
        }
    }

    private void loggerForRoomChange(Room room) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("room_is_null = ");
        if (room == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public void doOnToolbarViewModelInit(DataCenter dataCenter) {
        if (C1888807Lf.LIZIZ()) {
            SkinLoader.LIZIZ.clear();
            C1888807Lf.LJ();
        }
        ToolbarComponentCheckManager.LIZIZ(dataCenter);
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public String getLiveType(Room room) {
        if (room == null) {
            return "other";
        }
        if (room.isScreenshot) {
            return "game";
        }
        if (room.isThirdParty) {
            return "thirdparty";
        }
        if (room.isLiveTypeAudio()) {
            return "audio";
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public MiddlewareRoomContext getMiddlewareRoomContextFromRoomSession(AbstractC904960ZVj abstractC904960ZVj) {
        if (abstractC904960ZVj instanceof RoomSession) {
            return ((RoomSession) abstractC904960ZVj).LJJJJJL();
        }
        throw new RuntimeException("Can only pass instance of RoomSession in livesdk logic currently");
    }

    public RoomContext getRoomDataContext(DataCenter dataCenter) {
        long id;
        Room room = this.mCurRoom;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        RoomContext.R9.getClass();
        return C04YG.LIZ(id, dataCenter);
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public InterfaceC1627390sLG getShortTermIndicatorManager(DataCenter dataCenter) {
        RoomContext roomDataContext = getRoomDataContext(dataCenter);
        if (roomDataContext != null) {
            return roomDataContext.Om1().getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public boolean needHideShare(IUser iUser) {
        if (iUser == null || !LiveFlavorUtils.isDouyin || iUser.getSecret() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public void recordEnterStart(EntryType entryType) {
        ILiveService liveService = TTLiveSDKContext.getLiveService();
        if (liveService == null) {
            ALogger.e("RoomService", "recordEnterStart failed case of liveService is null");
        } else {
            liveService.recordEnterStart(entryType.typeName);
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public void registerInteractStateChangeListener(InterfaceC277070Amk interfaceC277070Amk) {
        if (!this.mHasAddInteractObserve) {
            addInteractObserve();
        }
        if (!this.mListeners.contains(interfaceC277070Amk)) {
            this.mListeners.add(interfaceC277070Amk);
        }
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public void setBroadcastActivityDirectlyShow(boolean z) {
        if (C1559805wv.LIZ.getValue().booleanValue()) {
            this.isLiveBroadcastActivityDirectlyShow = z;
        }
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public void setLiveCurType(int i) {
        if (!new SSettingKey<Boolean>() { // from class: X.0Ul9
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            this.curType = i;
        }
    }

    private AnchorInviteViewModel getWGameXInviteAnchorViewModel(DataCenter dataCenter) {
        InterfaceC1944907cq interfaceC1944907cq;
        RoomContext roomContext = (RoomContext) C183P.LJ(RoomContext.class, Integer.valueOf(dataCenter.hashCode()));
        if (roomContext != null && roomContext.isAnchor().getValue().booleanValue() && (interfaceC1944907cq = (InterfaceC1944907cq) ((InterfaceC1702506eq) roomContext.K8.LIZ(roomContext, RoomContext.S9[10])).getValue()) != null && (interfaceC1944907cq.LIZ() instanceof AnchorInviteViewModel)) {
            return interfaceC1944907cq.LIZ();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public void interceptLinkRequest(String path) {
        C0C73 value;
        String next;
        MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) C183P.LJFF(RoomContext.class);
        if (middlewareRoomContext != null && middlewareRoomContext.Vl1() != null && (value = middlewareRoomContext.Vl1().getValue()) != null) {
            Intrinsics.checkNotNullParameter(path, "path");
            Iterator<String> it = value.f.getBlackList().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            do {
                Integer numValueOf = null;
                if (it.hasNext()) {
                    next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                } else {
                    if (value.d.containsKey(path)) {
                        ConcurrentHashMap<String, Integer> concurrentHashMap = value.d;
                        Integer num = concurrentHashMap.get(path);
                        if (num != null) {
                            numValueOf = Integer.valueOf(num.intValue() + 1);
                        }
                        concurrentHashMap.put(path, numValueOf);
                        return;
                    }
                    value.d.put(path, 1);
                    return;
                }
            } while (!StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) next, false, 2, (Object) null));
        }
    }

    @Override // com.bytedance.android.live.room.IRoomService, com.bytedance.android.live.room.IMiddlewareRoomService
    public void updateMultiLinkNotificationStatus(boolean z) throws JSONException {
        if (z) {
            MultiLinkCaptureNotificationManager value = MultiLinkCaptureNotificationManager.LIZIZ.getValue();
            value.getClass();
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJJJZ(true);
            ALogger.i("MultiLinkCaptureNotify", "showBackgroundNotification");
            Intent intent = new Intent(value.LIZ, (Class<?>) MultiLinkCaptureNotificationService.class);
            intent.setAction("com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.audio_action.SHOW");
            MultiLinkCaptureNotificationManager.LIZ(value.LIZ, intent);
            return;
        }
        MultiLinkCaptureNotificationManager value2 = MultiLinkCaptureNotificationManager.LIZIZ.getValue();
        value2.getClass();
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJJZ(false);
        ALogger.i("MultiLinkCaptureNotify", "hideBackgroundNotification");
        Intent intent2 = new Intent(value2.LIZ, (Class<?>) MultiLinkCaptureNotificationService.class);
        intent2.setAction("com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.audio_action.CANCEL");
        MultiLinkCaptureNotificationManager.LIZ(value2.LIZ, intent2);
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public void prepareLiveFeedCache(long j, Bundle bundle) {
        FeedCacheListProvider.LIZ(j, bundle);
    }

    public static /* synthetic */ void lambda$createAudioRoomForTest$5(IRoomCreatedListener iRoomCreatedListener, C1449230nhu c1449230nhu) {
        iRoomCreatedListener.onRoomCreated((IRoom) c1449230nhu.LIZIZ);
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public InterfaceC1901807Qf getAnimatedButtonController(long j, long j2) {
        return new C1478660oTN(4);
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public Spannable parsePatternAndGetSpannable(String str, Text text) {
        return C1596160rWt.LJIIIIZZ(str, text);
    }

    @Override // com.bytedance.android.live.room.IRoomService, com.bytedance.android.live.room.IMiddlewareRoomService
    public boolean shouldFeedbackInterceptLeaveRoom(DataCenter dataCenter, int i) {
        return C1697606e3.LIZLLL(i, dataCenter);
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public LiveEndPageData getDynamicComponentFromHost(boolean z, EndingPageGuideCardInfo endingPageGuideCardInfo) {
        return ((IHostAction) ServiceManager.getService(IHostAction.class)).getDynamicComponent(z, endingPageGuideCardInfo);
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public Spannable parsePatternAndGetSpannable(Text text, String str) {
        return C1596160rWt.LJII(text, str, false);
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public boolean preEnterRoom(long j, Bundle bundle) {
        if (ServiceManager.getService(IRoomModuleService.class) == null) {
            return false;
        }
        return ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getPreEnterRoomManager().preEnterRoom(j, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public void switchOrientation(int i, String str) {
        if ((i == 1 || i == 2) && !TextUtils.isEmpty(str)) {
            RxBus.LIZJ().LIZ(new C1139804Rd(i, str));
        }
    }

    public static void lambda$checkUerLiveFilterReason$3(Function1 function1, C0BVR c0bvr) {
        String strLIZ;
        List<C06N6> listLIZ;
        C06N6 c06n6;
        List<C276310AlW> listLIZIZ;
        C276310AlW c276310AlW;
        if (c0bvr != null && (listLIZ = c0bvr.LIZ()) != null && (c06n6 = (C06N6) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) != null && (listLIZIZ = c06n6.LIZIZ()) != null && (c276310AlW = (C276310AlW) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, 0)) != null) {
            strLIZ = c276310AlW.LIZ();
        } else {
            strLIZ = null;
        }
        function1.invoke(strLIZ);
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public void createAudioRoomForTest(HashMap<String, String> map, IRoomCreatedListener iRoomCreatedListener) {
        C1713006gX.LIZLLL().getClass();
        Observable<C1449230nhu<Room>> observableCreateRoom = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).createRoom(map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableCreateRoom.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30(iRoomCreatedListener, 537), new AConsumerS117S0100000_30(iRoomCreatedListener, 538));
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public Observable<C941030aUE<Room>> getRoomInfoByScene(long j, String str) {
        C1713006gX.LIZLLL().getClass();
        return ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).getRoomInfoByScene(j, str).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public Disposable inviteUserForGame(DataCenter dataCenter, long j) {
        AnchorInviteViewModel wGameXInviteAnchorViewModel = getWGameXInviteAnchorViewModel(dataCenter);
        if (wGameXInviteAnchorViewModel == null) {
            ALogger.i("RoomService", "inviteUserForGame-WGameViewModel is null");
            return null;
        }
        if (!NetworkUtils.isNetworkAvailable(C1621630sBy.LJI())) {
            C1478810oTc.LIZ(C1621630sBy.LJI(), R.string.__res_0x7f11947c);
            return null;
        }
        return wGameXInviteAnchorViewModel.Zk1(j).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS187S0000000_30(1), new AConsumerS187S0000000_30(2));
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public void sendLiveLogger(String str, HashMap<String, String> map) {
        int iLJIIIIZZ;
        str.getClass();
        if (str.equals("livesdk_toolbar_icon_click")) {
            C07GT c07gtLIZLLL = C07GT.LIZLLL();
            String str2 = map.get("btn_type");
            c07gtLIZLLL.getClass();
            ExtendedToolbarButton extendedToolbarButton = (ExtendedToolbarButton) C07GT.LIZLLL.get(str2);
            if (extendedToolbarButton != null) {
                C078V c078vLJFF = C1673506aA.LJFF();
                if (c078vLJFF.LJIIJJI) {
                    HashMap<String, Integer> map2 = C07GT.LIZJ;
                    if (map2.get(str2) != null) {
                        int iIntValue = map2.get(str2).intValue();
                        C07GT.LJ(null, str, iIntValue, C07GT.LIZIZ(iIntValue), null);
                        return;
                    }
                }
                InterfaceC18534077p interfaceC18534077p = c078vLJFF.LJIIIZ;
                if (interfaceC18534077p != null) {
                    iLJIIIIZZ = interfaceC18534077p.LJIIIIZZ(extendedToolbarButton);
                } else {
                    iLJIIIIZZ = -1;
                }
                C07GT.LJI(str, extendedToolbarButton, iLJIIIIZZ);
            }
        }
    }

    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public void checkUerLiveFilterReason(String str, String str2, Function1<? super String, Unit> function1) {
        String str3 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.livesdk.module.RoomService.3
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        C1713006gX.LIZLLL().getClass();
        ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).checkUserLiveStatus(str3, str, str2).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS117S0100000_30((Function1) function1, 539), new AConsumerS117S0100000_30((Function1) function1, 540));
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public Room getPreviewRoomFromRoomContext(Long l, String str, String str2) {
        RoomContext.R9.getClass();
        RoomContext roomContextLIZJ = C04YG.LIZJ(null, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("=roomID=");
        sb.append(l);
        sb.append(" ;uniqueKey=");
        sb.append(str);
        sb.append(" ;name=");
        sb.append(str2);
        sb.append(";roomContext=");
        sb.append(roomContextLIZJ);
        ALogger.i("ComponentsAlignService", StringBuilderCache.release(sb));
        if (roomContextLIZJ == null) {
            return null;
        }
        return roomContextLIZJ.getRoom().getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.room.IMiddlewareRoomService
    public Object configRoomParamsProducer(Object obj, Set<?> set, Bundle bundle) {
        Object objCreateRoomParamsProducer;
        Object objCreateRoomParamsProducer2;
        Object objCreateRoomParamsProducer3;
        Object objCreateRoomParamsProducer4;
        Object objCreateRoomParamsProducer5;
        Object objCreateRoomParamsProducer6;
        Object objCreateRoomParamsProducer7;
        IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IHostAction.class);
        RoomParamsProduceManager roomParamsProduceManager = null;
        if (iMiddlewareHostAction != null) {
            objCreateRoomParamsProducer = iMiddlewareHostAction.createRoomParamsProducer("comminity", obj);
        } else {
            objCreateRoomParamsProducer = null;
        }
        if ((objCreateRoomParamsProducer instanceof BaseRoomParamsProducer) && objCreateRoomParamsProducer != null) {
            IMiddlewareHostAction iMiddlewareHostAction2 = (IMiddlewareHostAction) ServiceManager.getService(IHostAction.class);
            if (iMiddlewareHostAction2 != null) {
                objCreateRoomParamsProducer2 = iMiddlewareHostAction2.createRoomParamsProducer("enter", obj);
            } else {
                objCreateRoomParamsProducer2 = null;
            }
            if ((objCreateRoomParamsProducer2 instanceof BaseRoomParamsProducer) && objCreateRoomParamsProducer2 != null) {
                IMiddlewareHostAction iMiddlewareHostAction3 = (IMiddlewareHostAction) ServiceManager.getService(IHostAction.class);
                if (iMiddlewareHostAction3 != null) {
                    objCreateRoomParamsProducer3 = iMiddlewareHostAction3.createRoomParamsProducer("ad", obj);
                } else {
                    objCreateRoomParamsProducer3 = null;
                }
                if ((objCreateRoomParamsProducer3 instanceof BaseRoomParamsProducer) && objCreateRoomParamsProducer3 != null) {
                    IMiddlewareHostAction iMiddlewareHostAction4 = (IMiddlewareHostAction) ServiceManager.getService(IHostAction.class);
                    if (iMiddlewareHostAction4 != null) {
                        objCreateRoomParamsProducer4 = iMiddlewareHostAction4.createRoomParamsProducer("event", obj);
                    } else {
                        objCreateRoomParamsProducer4 = null;
                    }
                    if ((objCreateRoomParamsProducer4 instanceof BaseRoomParamsProducer) && objCreateRoomParamsProducer4 != null) {
                        IMiddlewareHostAction iMiddlewareHostAction5 = (IMiddlewareHostAction) ServiceManager.getService(IHostAction.class);
                        if (iMiddlewareHostAction5 != null) {
                            objCreateRoomParamsProducer5 = iMiddlewareHostAction5.createRoomParamsProducer("ecom", obj);
                        } else {
                            objCreateRoomParamsProducer5 = null;
                        }
                        if ((objCreateRoomParamsProducer5 instanceof BaseRoomParamsProducer) && objCreateRoomParamsProducer5 != null) {
                            IMiddlewareHostAction iMiddlewareHostAction6 = (IMiddlewareHostAction) ServiceManager.getService(IHostAction.class);
                            if (iMiddlewareHostAction6 != null) {
                                objCreateRoomParamsProducer6 = iMiddlewareHostAction6.createRoomParamsProducer("life", obj);
                            } else {
                                objCreateRoomParamsProducer6 = null;
                            }
                            if ((objCreateRoomParamsProducer6 instanceof BaseRoomParamsProducer) && objCreateRoomParamsProducer6 != null) {
                                IMiddlewareHostAction iMiddlewareHostAction7 = (IMiddlewareHostAction) ServiceManager.getService(IHostAction.class);
                                if (iMiddlewareHostAction7 != null) {
                                    objCreateRoomParamsProducer7 = iMiddlewareHostAction7.createRoomParamsProducer(MiPushMessage.KEY_EXTRA, obj);
                                } else {
                                    objCreateRoomParamsProducer7 = null;
                                }
                                if ((objCreateRoomParamsProducer7 instanceof BaseRoomParamsProducer) && objCreateRoomParamsProducer7 != null) {
                                    roomParamsProduceManager = new RoomParamsProduceManager();
                                    roomParamsProduceManager.addRoomParamsProducers(CollectionsKt__CollectionsKt.mutableListOf(objCreateRoomParamsProducer, objCreateRoomParamsProducer2, objCreateRoomParamsProducer5, objCreateRoomParamsProducer3, objCreateRoomParamsProducer4, objCreateRoomParamsProducer7, objCreateRoomParamsProducer6));
                                    Function2<Set<?>, Bundle, Unit> onPutRoomParams = roomParamsProduceManager.getOnPutRoomParams();
                                    if (onPutRoomParams != null) {
                                        onPutRoomParams.invoke(set, bundle);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return roomParamsProduceManager;
    }

    @Override // com.bytedance.android.live.room.IRoomService, com.bytedance.android.live.room.IMiddlewareRoomService
    public boolean judgeTargetOnClearScreenForSingleView(int i, int i2, View view, MotionEvent motionEvent) {
        String str = C1534205sn.LIZ;
        return false;
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public void openDrawer(Activity activity, boolean z, Bundle bundle, DataCenter dataCenter) {
        C1EL5.LIZJ(activity, z, bundle, dataCenter);
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public void preOpenLynxDrawer(Activity activity, boolean z, Bundle bundle, DataCenter dataCenter) {
        C1EL5.LIZLLL(activity, z, bundle, dataCenter, true);
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public Disposable silenceAnonymousUser(long j, boolean z, Consumer<C941030aUE<Object>> consumer, Consumer<Throwable> consumer2) {
        C1713006gX.LIZLLL().getClass();
        Observable<C941030aUE<Object>> observableSilenceAnonymousUser = ((BanTalkApi) LiveClient.get().getService(BanTalkApi.class)).silenceAnonymousUser(j, z);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return observableSilenceAnonymousUser.compose(new C945080aal()).subscribe(consumer, consumer2);
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public Dialog getEnsureKickOutDialog(Context context, long j, String str, String str2, String str3) {
        return new EnsureKickOutDialog(context, j, str, str2, str3);
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.ILiveRoomService
    public Observable<C941030aUE<Object>> preEnter(long j, long j2, int i, long j3, HashMap<String, String> map) {
        C1713006gX.LIZLLL().getClass();
        return ((LivePreEnterLeaveApi) LiveClient.get().getService(LivePreEnterLeaveApi.class)).preEnterRoom(j, j2, i, j3, map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public void gotoLiveByProfile(Activity activity, DataCenter dataCenter, String str, String str2, long j) {
        Bundle bundle = new Bundle();
        Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
        bundle.putString("enter_from_merge", "live_detail");
        bundle.putString("enter_method", "right_anchor");
        bundle.putString("enter_from", "live_detail");
        bundle.putString("source", "right_anchor");
        bundle.putString("enter_method", "right_anchor");
        bundle.putLong("from_room_id", currentRoom.getId());
        bundle.putString("superior_page_from", str);
        bundle.putString("anchor_id", str2);
        bundle.putInt("back_source", 2);
        C278460Aoz.LIZIZ(activity, dataCenter, bundle);
        C285720B1r c285720B1r = new C285720B1r(j, "live_detail", bundle);
        c285720B1r.LJIIIIZZ = "sourceJumpTpOtherGoToLiveJsb";
        RxBus.LIZJ().LIZ(c285720B1r);
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public IMessage getRoomPushMessage(long j, ImageModel imageModel, String str, int i, String str2, String str3, String str4, String str5) {
        return C2572909vw.LIZLLL(j, imageModel, str, i, str2, str3, str4, str5);
    }

    @Override // com.bytedance.android.live.room.IRoomService
    public Dialog getManageDialog(Context context, Room room, User user, boolean z, boolean z2, boolean z3, UserProfileEvent userProfileEvent, Bundle bundle, boolean z4) {
        return new LiveProfileManageDialogV2(context, room, user, z, z2, z3, userProfileEvent, bundle, z4);
    }
}
