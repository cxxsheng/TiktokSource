package kotlin.jvm.internal;

import X.AbstractC1814990xDq;
import X.AbstractC1852350yC6;
import X.AbstractC1861480yQp;
import X.C0E3Z;
import X.C0E77;
import X.C0FF8;
import X.C0GDR;
import X.C0P0B;
import X.C0RSW;
import X.C1084600eDn;
import X.C14BS;
import X.C1723450uqC;
import X.C1729700v0H;
import X.C1744080vNT;
import X.C1748520vUd;
import X.C1754140vdh;
import X.C1811500x8D;
import X.C1812550x9u;
import X.C1812810xAK;
import X.C1812970xAa;
import X.C1813010xAe;
import X.C1814420xCv;
import X.C1816950xH0;
import X.C1817100xHF;
import X.C1818070xIo;
import X.C1820480xMh;
import X.C1820490xMi;
import X.C1820980xNV;
import X.C1821670xOc;
import X.C1821850xOu;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1823180xR3;
import X.C1824140xSb;
import X.C1824690xTU;
import X.C1825320xUV;
import X.C1828450xZY;
import X.C1833240xhH;
import X.C1833540xhl;
import X.C1833690xi0;
import X.C1836410xmO;
import X.C1845760y1T;
import X.C1846530y2i;
import X.C1848800y6N;
import X.C1848950y6c;
import X.C1849320y7D;
import X.C1852400yCB;
import X.C1852440yCF;
import X.C1854550yFe;
import X.C1861990yRe;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C2253641D2p;
import X.C2348771Gq8;
import X.C363680E7n;
import X.C396680FaB;
import X.C580120MiN;
import X.C904190ZSk;
import X.C963210b40;
import X.C970390bFa;
import X.InterfaceC1087550eIY;
import X.InterfaceC1390080mAV;
import X.InterfaceC1492660opx;
import X.InterfaceC1492680opz;
import X.InterfaceC1745960vQV;
import X.InterfaceC1811610x8O;
import X.InterfaceC1817150xHK;
import X.InterfaceC1823710xRu;
import X.InterfaceC1848940y6b;
import X.InterfaceC1852290yC0;
import X.InterfaceC1853100yDJ;
import X.InterfaceC1861800yRL;
import X.InterfaceC2334901GLd;
import X.InterfaceC2348781Gq9;
import X.InterfaceC515840K4t;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xferrari.network.INetworkCallBack;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xr.business.effect.panel.XRGameListPanel$effectInfoCallback$1;
import com.bytedance.android.xr.business.effect.panel.XrBottomPanelWrapper;
import com.bytedance.android.xr.business.effect.panel.view.GamePanelStyle;
import com.bytedance.android.xr.business.manager.ring.XrBaseRingManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl;
import com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion;
import com.bytedance.android.xr.business.rtcmanager.systemservice.RingMode;
import com.bytedance.android.xr.business.rtcmanager.systemservice.RingPlayer;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.floating.XrFloatingWindow;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.fusion.AvCallViewDelegate$getComponentListener$1;
import com.bytedance.android.xr.fusion.XrAvCallManager;
import com.bytedance.android.xr.fusion.presenter.AVCallPresenter;
import com.bytedance.android.xr.fusion.resource.XrEffectResourceManager;
import com.bytedance.android.xr.fusion.view.XrFeedShareSceneDispatcher;
import com.bytedance.android.xr.fusion.view.XrFusionTextureViewController;
import com.bytedance.android.xr.group.room.RoomUpdateReason;
import com.bytedance.android.xr.group.room.VoipRoomCore$startAvCall$permissionCallback$1$callback$1;
import com.bytedance.android.xr.group.room.VoipRoomCore$startAvCall1v1$permissionCallback$1$callback$1;
import com.bytedance.android.xr.group.room.VoipRoomCore$startCallFeedShare$callback$1;
import com.bytedance.android.xr.group.room.VoipRoomInfoManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.SafeNotifyHelper;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.model.Call;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenterV2;
import com.ss.android.ugc.aweme.im.feedguide.displayer.FeedImShareGuideDisplayV2;
import com.ss.android.ugc.aweme.im.feedguide.displayer.RemoteFeedImShareGuideDisplayV2;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateRouteAction;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.CommentGroupChatHelper;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.CommentSelectPublicGroupOtherGroupItemView;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.ForceRefreshEvent;
import com.ss.android.ugc.aweme.im.scheduler.fluency.FluencyTaskType;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolExperimentV1;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolMgr;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABDelayOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABDelayTimeExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CheckMsg;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckResponse;
import com.ss.android.ugc.aweme.im.sdk.module.session.StoryColorRingUtil;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic$refreshRequester$1;
import com.ss.android.ugc.aweme.im.sdk.providedservices.BusinessSessionProxyManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment;
import com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.search.view.SearchGenericEffectTabView;
import com.ss.android.ugc.aweme.sticker.generic.search.view.SearchGenericEffectViewContainer;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Required;
import com.ss.android.ugc.aweme.sticker.generic.view.page.adapter.CategoryGenericEffectAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.CategoryStickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerCategoryTabView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.vh.HViewHolder;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.bytertc.engine.data.StreamIndex;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.channels.ProducerScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class ALambdaS310S0300000_36 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS310S0300000_36(C363680E7n c363680E7n, View view, C0E77 c0e77, int i) {
        super(0);
        this.$t = i;
        this.l2 = c363680E7n;
        this.l1 = view;
        this.l0 = c0e77;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(InterfaceC1492680opz interfaceC1492680opz, InterfaceC1492680opz interfaceC1492680opz2, CompletionBlock<InterfaceC1492660opx> completionBlock, C1848950y6c c1848950y6c) {
        super(0);
        this.$t = c1848950y6c;
        this.l1 = interfaceC1492680opz;
        this.l0 = interfaceC1492680opz2;
        this.l2 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(InterfaceC1853100yDJ interfaceC1853100yDJ, InterfaceC1853100yDJ interfaceC1853100yDJ2, InterfaceC1390080mAV interfaceC1390080mAV, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = interfaceC1853100yDJ;
        this.l1 = interfaceC1853100yDJ2;
        this.l0 = interfaceC1390080mAV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS310S0300000_36(Bundle bundle, GroupActionCheckResponse groupActionCheckResponse, Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = bundle;
        this.l2 = groupActionCheckResponse;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS310S0300000_36(LayoutInflater layoutInflater, SearchShareFragment searchShareFragment, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = layoutInflater;
        this.l2 = searchShareFragment;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS310S0300000_36(FragmentActivity fragmentActivity, SearchGenericEffectTabView searchGenericEffectTabView, GenericEffectDependency$Required genericEffectDependency$Required, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l2 = searchGenericEffectTabView;
        this.l1 = genericEffectDependency$Required;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS310S0300000_36(XrBaseRingManager xrBaseRingManager, Intent intent, Object obj, int i) {
        super(0);
        this.$t = i;
        this.l2 = xrBaseRingManager;
        this.l1 = intent;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(XrCallingCoreImpl xrCallingCoreImpl, XrCallingCoreImpl xrCallingCoreImpl2, C1828450xZY c1828450xZY, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = xrCallingCoreImpl;
        this.l1 = xrCallingCoreImpl2;
        this.l0 = c1828450xZY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS310S0300000_36(RingPlayer ringPlayer, RingMode ringMode, Context context, int i) {
        super(0);
        this.$t = i;
        this.l2 = ringPlayer;
        this.l1 = ringMode;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS310S0300000_36(XrFloatingWindow.FloatingView floatingView, XrFloatingWindow xrFloatingWindow, MotionEvent motionEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = floatingView;
        this.l2 = xrFloatingWindow;
        this.l0 = motionEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS310S0300000_36(AvCallViewDelegate avCallViewDelegate, AvCallViewDelegate$getComponentListener$1 avCallViewDelegate$getComponentListener$1, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = avCallViewDelegate;
        this.l2 = avCallViewDelegate$getComponentListener$1;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(AvCallViewDelegate avCallViewDelegate, AvCallViewDelegate avCallViewDelegate2, Function0<Unit> function0, Function0<Unit> function02) {
        super(0);
        this.$t = function02;
        this.l2 = avCallViewDelegate;
        this.l1 = avCallViewDelegate2;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS310S0300000_36(XrAvCallManager xrAvCallManager, C1828450xZY c1828450xZY, Boolean bool, int i) {
        super(0);
        this.$t = i;
        this.l2 = xrAvCallManager;
        this.l1 = c1828450xZY;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS310S0300000_36(XrFeedShareSceneDispatcher.XrInteractDelegateHolder xrInteractDelegateHolder, VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion, VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion2, int i) {
        super(0);
        this.$t = i;
        this.l2 = xrInteractDelegateHolder;
        this.l0 = videoWindowPreviewConfig$VideoWindowPreviewRegion;
        this.l1 = videoWindowPreviewConfig$VideoWindowPreviewRegion2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(VoipRoomCore$startAvCall$permissionCallback$1$callback$1 voipRoomCore$startAvCall$permissionCallback$1$callback$1, VoipRoomCore$startAvCall$permissionCallback$1$callback$1 voipRoomCore$startAvCall$permissionCallback$1$callback$12, C1824690xTU c1824690xTU, List<? extends XQNameValuePair> list) {
        super(0);
        this.$t = list;
        this.l2 = voipRoomCore$startAvCall$permissionCallback$1$callback$1;
        this.l0 = voipRoomCore$startAvCall$permissionCallback$1$callback$12;
        this.l1 = c1824690xTU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(VoipRoomCore$startAvCall1v1$permissionCallback$1$callback$1 voipRoomCore$startAvCall1v1$permissionCallback$1$callback$1, VoipRoomCore$startAvCall1v1$permissionCallback$1$callback$1 voipRoomCore$startAvCall1v1$permissionCallback$1$callback$12, C1824690xTU c1824690xTU, List<? extends XQNameValuePair> list) {
        super(0);
        this.$t = list;
        this.l2 = voipRoomCore$startAvCall1v1$permissionCallback$1$callback$1;
        this.l0 = voipRoomCore$startAvCall1v1$permissionCallback$1$callback$12;
        this.l1 = c1824690xTU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(VoipRoomCore$startCallFeedShare$callback$1 voipRoomCore$startCallFeedShare$callback$1, VoipRoomCore$startCallFeedShare$callback$1 voipRoomCore$startCallFeedShare$callback$12, C1824690xTU c1824690xTU, List<? extends XQNameValuePair> list) {
        super(0);
        this.$t = list;
        this.l2 = voipRoomCore$startCallFeedShare$callback$1;
        this.l0 = voipRoomCore$startCallFeedShare$callback$12;
        this.l1 = c1824690xTU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS310S0300000_36(VoipRoomInfoManager voipRoomInfoManager, C1817100xHF c1817100xHF, RoomUpdateReason roomUpdateReason, int i) {
        super(0);
        this.$t = i;
        this.l2 = voipRoomInfoManager;
        this.l0 = c1817100xHF;
        this.l1 = roomUpdateReason;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(XrRoomInfo xrRoomInfo, XrRoomInfo xrRoomInfo2, Function0<Unit> function0, AvCallViewDelegate avCallViewDelegate) {
        super(0);
        this.$t = avCallViewDelegate;
        this.l1 = xrRoomInfo;
        this.l0 = xrRoomInfo2;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(RemoteFeedImShareGuideDisplayV2 remoteFeedImShareGuideDisplayV2, RemoteFeedImShareGuideDisplayV2 remoteFeedImShareGuideDisplayV22, CopyOnWriteArrayList<FastShareTarget> copyOnWriteArrayList, FeedImShareGuidePresenterV2 feedImShareGuidePresenterV2) {
        super(0);
        this.$t = feedImShareGuidePresenterV2;
        this.l2 = remoteFeedImShareGuideDisplayV2;
        this.l1 = remoteFeedImShareGuideDisplayV22;
        this.l0 = copyOnWriteArrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS310S0300000_36(SessionListLogic sessionListLogic, TraceLog traceLog, AbstractC1861480yQp abstractC1861480yQp, int i) {
        super(0);
        this.$t = i;
        this.l2 = sessionListLogic;
        this.l1 = traceLog;
        this.l0 = abstractC1861480yQp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(SessionListLogic sessionListLogic, SessionListLogic sessionListLogic2, List<BaseCellModel> list, TraceLog traceLog) {
        super(0);
        this.$t = traceLog;
        this.l2 = sessionListLogic;
        this.l0 = sessionListLogic2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(SharePanelWidget sharePanelWidget, SharePanelWidget sharePanelWidget2, List<IMContact> list, Ref.ObjectRef<Aweme> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l2 = sharePanelWidget;
        this.l1 = sharePanelWidget2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(CategoryGenericEffectAdapter categoryGenericEffectAdapter, CategoryGenericEffectAdapter categoryGenericEffectAdapter2, DiffUtil.DiffResult diffResult, List<? extends GenericEffectPanelModel> list) {
        super(0);
        this.$t = list;
        this.l2 = categoryGenericEffectAdapter;
        this.l1 = categoryGenericEffectAdapter2;
        this.l0 = diffResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(CategoryStickerAdapter categoryStickerAdapter, CategoryStickerAdapter categoryStickerAdapter2, DiffUtil.DiffResult diffResult, List<? extends Effect> list) {
        super(0);
        this.$t = list;
        this.l2 = categoryStickerAdapter;
        this.l1 = categoryStickerAdapter2;
        this.l0 = diffResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS310S0300000_36(HViewHolder hViewHolder, ViewGroup viewGroup, View view, int i) {
        super(0);
        this.$t = i;
        this.l2 = hViewHolder;
        this.l1 = viewGroup;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(HViewHolder hViewHolder, HViewHolder hViewHolder2, Iterable<? extends C1852440yCF> iterable, UpdateStateFrom updateStateFrom) {
        super(0);
        this.$t = updateStateFrom;
        this.l2 = hViewHolder;
        this.l1 = hViewHolder2;
        this.l0 = iterable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(List list, List<BaseCellModel> list2, ServiceTabListLogic serviceTabListLogic, List<? extends SessionInteract> list3) {
        super(0);
        this.$t = list3;
        this.l0 = list;
        this.l2 = list2;
        this.l1 = serviceTabListLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(Ref.ObjectRef objectRef, Ref.ObjectRef<Effect> objectRef2, Function0<Unit> function0, C1820980xNV c1820980xNV) {
        super(0);
        this.$t = c1820980xNV;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.l0 = function0;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        ((INetworkCallBack) aLambdaS310S0300000_36.l0).onSuccess(aLambdaS310S0300000_36.l1, (List) aLambdaS310S0300000_36.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        ((INetworkCallBack) aLambdaS310S0300000_36.l0).onError((C1824690xTU) aLambdaS310S0300000_36.l1, (List) aLambdaS310S0300000_36.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        XrFusionTextureViewController xrFusionTextureViewController = ((XrAvCallManager) aLambdaS310S0300000_36.l2).f7370m;
        if (xrFusionTextureViewController != null) {
            xrFusionTextureViewController.LJII((C1828450xZY) aLambdaS310S0300000_36.l1, (Boolean) aLambdaS310S0300000_36.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        XrFusionTextureViewController xrFusionTextureViewController = ((XrAvCallManager) aLambdaS310S0300000_36.l2).f7370m;
        if (xrFusionTextureViewController != null) {
            xrFusionTextureViewController.LJII((C1828450xZY) aLambdaS310S0300000_36.l1, (Boolean) aLambdaS310S0300000_36.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        C1822620xQ9.LJ(new ALambdaS310S0300000_36((XrAvCallManager) aLambdaS310S0300000_36.l2, (C1828450xZY) aLambdaS310S0300000_36.l1, (Boolean) aLambdaS310S0300000_36.l0, 11));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS310S0300000_36 aLambdaS310S0300000_36) throws JSONException {
        super/*X.0xGc*/.onError((C1824690xTU) aLambdaS310S0300000_36.l0, (List) aLambdaS310S0300000_36.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS310S0300000_36 aLambdaS310S0300000_36) throws JSONException {
        super/*X.0xGc*/.onError((C1824690xTU) aLambdaS310S0300000_36.l0, (List) aLambdaS310S0300000_36.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS310S0300000_36 aLambdaS310S0300000_36) throws JSONException {
        super/*X.0xGc*/.onError((C1824690xTU) aLambdaS310S0300000_36.l0, (List) aLambdaS310S0300000_36.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        InterfaceC1853100yDJ interfaceC1853100yDJ = (InterfaceC1853100yDJ) aLambdaS310S0300000_36.l2;
        Map<String, Integer> map = StoryColorRingUtil.LIZ;
        interfaceC1853100yDJ.LIZIZ(StoryColorRingUtil.LIZ((IconInfo) ((InterfaceC1390080mAV) aLambdaS310S0300000_36.l1), null), null);
        Function0 function0 = (Function0) aLambdaS310S0300000_36.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        RemoteFeedImShareGuideDisplayV2 remoteFeedImShareGuideDisplayV2 = (RemoteFeedImShareGuideDisplayV2) aLambdaS310S0300000_36.l2;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) aLambdaS310S0300000_36.l1;
        FeedImShareGuidePresenterV2 feedImShareGuidePresenterV2 = (FeedImShareGuidePresenterV2) aLambdaS310S0300000_36.l0;
        remoteFeedImShareGuideDisplayV2.getClass();
        FeedImShareGuideDisplayV2.LIZJ(copyOnWriteArrayList, feedImShareGuidePresenterV2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        CommentGroupChatHelper.LIZJ((CommentSelectPublicGroupOtherGroupItemView) aLambdaS310S0300000_36.l0, (C1833540xhl) aLambdaS310S0300000_36.l1, (ForceRefreshEvent) aLambdaS310S0300000_36.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS310S0300000_36 aLambdaS310S0300000_36) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) aLambdaS310S0300000_36.l1, ((SearchShareFragment) aLambdaS310S0300000_36.l2).getLayoutResId(), (ViewGroup) aLambdaS310S0300000_36.l0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        C1821850xOu c1821850xOu;
        C1821670xOc c1821670xOc = ((XrFeedShareSceneDispatcher.XrInteractDelegateHolder) aLambdaS310S0300000_36.l2).LIZJ;
        if (c1821670xOc != null) {
            c1821850xOu = c1821670xOc.g;
        } else {
            c1821850xOu = null;
        }
        Intrinsics.checkNotNull(c1821850xOu, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.AbsorbWindowDetectListener");
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion = (VideoWindowPreviewConfig$VideoWindowPreviewRegion) aLambdaS310S0300000_36.l0;
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion2 = (VideoWindowPreviewConfig$VideoWindowPreviewRegion) aLambdaS310S0300000_36.l1;
        c1821850xOu.getClass();
        Intrinsics.checkNotNullParameter(videoWindowPreviewConfig$VideoWindowPreviewRegion, "<set-?>");
        c1821850xOu.LJIIIZ = videoWindowPreviewConfig$VideoWindowPreviewRegion;
        Intrinsics.checkNotNullParameter(videoWindowPreviewConfig$VideoWindowPreviewRegion2, "<set-?>");
        c1821850xOu.LJIIJ = videoWindowPreviewConfig$VideoWindowPreviewRegion2;
        c1821850xOu.LJIILL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        Unit unit;
        ConnectivityManager connectivityManager = (ConnectivityManager) aLambdaS310S0300000_36.l2;
        C1833690xi0 c1833690xi0 = (C1833690xi0) aLambdaS310S0300000_36.l1;
        if (connectivityManager == null) {
            unit = null;
        } else {
            try {
                connectivityManager.unregisterNetworkCallback(c1833690xi0);
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.servicelogic.UploadAuthKeyPreloadServiceLogical$getNetworkFlow$1$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(unit);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        ((SessionListLogic) aLambdaS310S0300000_36.l2).updateBusinessData((List) aLambdaS310S0300000_36.l0);
        ALambdaS561S0200000_36 aLambdaS561S0200000_36 = new ALambdaS561S0200000_36((SessionListLogic) aLambdaS310S0300000_36.l2, (TraceLog) aLambdaS310S0300000_36.l1, 114);
        long jLIZ = ABDelayTimeExperiment.LIZ();
        if (ABDelayOptExperiment.LIZ()) {
            NoticeSessionUtilsKt.LIZ((SessionListLogic) aLambdaS310S0300000_36.l2, "SessionListLogic_onUpdateBusinessData_debounceTime", jLIZ, aLambdaS561S0200000_36);
        } else {
            NoticeSessionUtilsKt.LIZIZ((SessionListLogic) aLambdaS310S0300000_36.l2, "SessionListLogic_onUpdateBusinessData_delay", jLIZ, aLambdaS561S0200000_36);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        AbstractC1814990xDq abstractC1814990xDq;
        XrEvnModel xrEvnModel;
        XrRoomInfo xrRoomInfo = ((XrBaseRingManager) aLambdaS310S0300000_36.l2).LJFF;
        if (xrRoomInfo != null && (abstractC1814990xDq = xrRoomInfo.LJJIIZ) != null && abstractC1814990xDq.LJIIIIZZ()) {
            XrRoomInfo xrRoomInfo2 = ((XrBaseRingManager) aLambdaS310S0300000_36.l2).LJFF;
            if (xrRoomInfo2 != null && (xrEvnModel = xrRoomInfo2.LJI) != null) {
                xrEvnModel.setEnterPushInCall(true);
            }
            ((XrBaseRingManager) aLambdaS310S0300000_36.l2).LJII(aLambdaS310S0300000_36.l0, (Intent) aLambdaS310S0300000_36.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS310S0300000_36.l0;
        SearchGenericEffectTabView searchGenericEffectTabView = (SearchGenericEffectTabView) aLambdaS310S0300000_36.l2;
        LifecycleOwner lifecycleOwner = searchGenericEffectTabView.LIZ;
        Object value = searchGenericEffectTabView.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        GenericEffectDependency$Required genericEffectDependency$Required = (GenericEffectDependency$Required) aLambdaS310S0300000_36.l1;
        SearchGenericEffectTabView searchGenericEffectTabView2 = (SearchGenericEffectTabView) aLambdaS310S0300000_36.l2;
        return new SearchGenericEffectViewContainer(fragmentActivity, lifecycleOwner, (View) value, genericEffectDependency$Required, searchGenericEffectTabView2.LIZIZ, 1, 1, searchGenericEffectTabView2.LIZJ, searchGenericEffectTabView2.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        List<T> list = ((CategoryGenericEffectAdapter) aLambdaS310S0300000_36.l2).d;
        List list2 = (List) aLambdaS310S0300000_36.l0;
        list.clear();
        if (!list2.isEmpty()) {
            list.addAll(list2);
        }
        CategoryGenericEffectAdapter categoryGenericEffectAdapter = (CategoryGenericEffectAdapter) aLambdaS310S0300000_36.l2;
        Collection data = categoryGenericEffectAdapter.d;
        Intrinsics.checkNotNullParameter(data, "data");
        categoryGenericEffectAdapter.d = CollectionsKt___CollectionsKt.toMutableList(data);
        ((DiffUtil.DiffResult) aLambdaS310S0300000_36.l1).dispatchUpdatesTo((CategoryGenericEffectAdapter) aLambdaS310S0300000_36.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        List<T> list = ((CategoryStickerAdapter) aLambdaS310S0300000_36.l2).d;
        List list2 = (List) aLambdaS310S0300000_36.l0;
        list.clear();
        if (!list2.isEmpty()) {
            list.addAll(list2);
        }
        CategoryStickerAdapter categoryStickerAdapter = (CategoryStickerAdapter) aLambdaS310S0300000_36.l2;
        Collection data = categoryStickerAdapter.d;
        Intrinsics.checkNotNullParameter(data, "data");
        categoryStickerAdapter.d = CollectionsKt___CollectionsKt.toMutableList(data);
        ((DiffUtil.DiffResult) aLambdaS310S0300000_36.l1).dispatchUpdatesTo((CategoryStickerAdapter) aLambdaS310S0300000_36.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS310S0300000_36.l0;
        SearchStickerCategoryTabView searchStickerCategoryTabView = (SearchStickerCategoryTabView) aLambdaS310S0300000_36.l2;
        LifecycleOwner lifecycleOwner = searchStickerCategoryTabView.LIZ;
        Object value = searchStickerCategoryTabView.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C0RSW c0rsw = (C0RSW) aLambdaS310S0300000_36.l1;
        SearchStickerCategoryTabView searchStickerCategoryTabView2 = (SearchStickerCategoryTabView) aLambdaS310S0300000_36.l2;
        return new C1825320xUV(fragmentActivity, lifecycleOwner, (View) value, c0rsw, searchStickerCategoryTabView2.LIZIZ, 1, 1, searchStickerCategoryTabView2.LIZJ, searchStickerCategoryTabView2.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        List<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> listH2 = ((HViewHolder) aLambdaS310S0300000_36.l2).h2((Iterable) aLambdaS310S0300000_36.l1, false);
        if (listH2 != null) {
            UpdateStateFrom updateStateFrom = (UpdateStateFrom) aLambdaS310S0300000_36.l0;
            Iterator it = ((ArrayList) listH2).iterator();
            while (it.hasNext()) {
                AbstractC1852350yC6 abstractC1852350yC6 = (AbstractC1852350yC6) it.next();
                if (abstractC1852350yC6.LJIIIIZZ) {
                    abstractC1852350yC6.LJJJLL(updateStateFrom);
                    if (C963210b40.LIZ && abstractC1852350yC6.LIZ) {
                        abstractC1852350yC6.LJJLIIIJJIZ();
                        abstractC1852350yC6.LIZ = false;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        if (C0E3Z.LIZ((View) aLambdaS310S0300000_36.l1, ((C363680E7n) aLambdaS310S0300000_36.l2).LIZJ.LJIILJJIL.LJFF)) {
            YaTaLog.INSTANCE.d("AutoExposureActionHelper", new ALambdaS867S0100000_36(aLambdaS310S0300000_36, 4));
            C363680E7n c363680E7n = (C363680E7n) aLambdaS310S0300000_36.l2;
            C0E77 c0e77 = (C0E77) aLambdaS310S0300000_36.l0;
            View view = (View) aLambdaS310S0300000_36.l1;
            c363680E7n.LIZIZ.remove(view);
            c363680E7n.LIZ(view, c0e77.getKey());
        } else {
            YaTaLog.INSTANCE.d("AutoExposureActionHelper", new ALambdaS867S0100000_36(aLambdaS310S0300000_36, 5));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        Long lValueOf;
        InterfaceC1817150xHK interfaceC1817150xHK = ((VoipRoomInfoManager) aLambdaS310S0300000_36.l2).LIZ;
        Call call = ((C1817100xHF) aLambdaS310S0300000_36.l0).LIZLLL;
        if (call != null) {
            lValueOf = Long.valueOf(call.getCall_id());
        } else {
            lValueOf = null;
        }
        if (interfaceC1817150xHK.LIZJ(String.valueOf(lValueOf)) == null) {
            C1817100xHF c1817100xHF = (C1817100xHF) aLambdaS310S0300000_36.l0;
            VoipInfoV2 voipInfoV2 = new VoipInfoV2(c1817100xHF.LIZLLL, c1817100xHF.LJ, null, null, null, null, null, null);
            ((VoipRoomInfoManager) aLambdaS310S0300000_36.l2).getClass();
            ((VoipRoomInfoManager) aLambdaS310S0300000_36.l2).LIZLLL(VoipRoomInfoManager.LJIIIZ(voipInfoV2, VoipRoomInfoManager.LJIIJ(voipInfoV2), ((C1817100xHF) aLambdaS310S0300000_36.l0).LIZJ, (RoomUpdateReason) aLambdaS310S0300000_36.l1, false), (RoomUpdateReason) aLambdaS310S0300000_36.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        EffectManager effectManager;
        if (((Ref.ObjectRef) aLambdaS310S0300000_36.l1).element != 0) {
            XrEffectResourceManager xrEffectResourceManagerLIZ = XrEffectResourceManager.LJ.LIZ();
            T t2 = ((Ref.ObjectRef) aLambdaS310S0300000_36.l1).element;
            Intrinsics.checkNotNull(t2);
            Effect effect = (Effect) t2;
            xrEffectResourceManagerLIZ.getClass();
            Intrinsics.checkNotNullParameter(effect, "effect");
            C0GDR c0gdrLIZLLL = xrEffectResourceManagerLIZ.LIZLLL();
            if (c0gdrLIZLLL != null && (effectManager = c0gdrLIZLLL.getEffectManager()) != null && effectManager.isEffectDownloaded(effect)) {
                ((Function0) aLambdaS310S0300000_36.l2).invoke();
                return Unit.INSTANCE;
            }
        }
        Effect effect2 = (Effect) ((Ref.ObjectRef) aLambdaS310S0300000_36.l1).element;
        if (effect2 != null) {
            XrEffectResourceManager.LJ.LIZ().LIZJ(effect2, (C1820980xNV) aLambdaS310S0300000_36.l0);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS310S0300000_36 aLambdaS310S0300000_36) throws JSONException {
        JSONObject jSONObject;
        String string = ((Bundle) aLambdaS310S0300000_36.l0).getString("mob_ext");
        if (string != null && string.length() != 0) {
            jSONObject = new JSONObject(string);
        } else {
            jSONObject = new JSONObject();
        }
        ((GroupActionCheckResponse) aLambdaS310S0300000_36.l2).LJJLJLI(1);
        jSONObject.put("is_exempt", ProfileManager.VERSION);
        ((Bundle) aLambdaS310S0300000_36.l0).putString("mob_ext", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        C1833240xhH c1833240xhH = PublicGroupCreateRouteAction.Companion;
        Context context = (Context) aLambdaS310S0300000_36.l1;
        Bundle bundle = (Bundle) aLambdaS310S0300000_36.l0;
        GroupActionCheckResponse groupActionCheckResponse = (GroupActionCheckResponse) aLambdaS310S0300000_36.l2;
        c1833240xhH.getClass();
        C1833240xhH.LIZLLL(context, bundle, groupActionCheckResponse);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update size ");
        sb.append(((List) aLambdaS310S0300000_36.l0).size());
        sb.append(", all size ");
        sb.append(((ServiceTabListLogic) aLambdaS310S0300000_36.l2).getNoticeInteracts().size());
        sb.append(", refresh size ");
        sb.append(((List) aLambdaS310S0300000_36.l1).size());
        NoticeSessionUtilsKt.LIZLLL("ripsSession/queryExternalData", StringBuilderCache.release(sb));
        SessionListLogic.onRefreshUI$default((ServiceTabListLogic) aLambdaS310S0300000_36.l2, (List) aLambdaS310S0300000_36.l1, null, false, false, null, null, "serv_update", 62, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        final List<SessionInteract> listAssembleListData = ((SessionListLogic) aLambdaS310S0300000_36.l2).assembleListData();
        if (IMFluencyTaskPoolExperimentV1.LIZ()) {
            InterfaceC1745960vQV interfaceC1745960vQVLIZLLL = IMFluencyTaskPoolMgr.LIZLLL("session_list");
            final SessionListLogic sessionListLogic = (SessionListLogic) aLambdaS310S0300000_36.l2;
            final TraceLog traceLog = (TraceLog) aLambdaS310S0300000_36.l1;
            final AbstractC1861480yQp abstractC1861480yQp = (AbstractC1861480yQp) aLambdaS310S0300000_36.l0;
            interfaceC1745960vQVLIZLLL.LIZJ(new InterfaceC2334901GLd() { // from class: X.0JiP
                @Override // X.InterfaceC2334901GLd
                public final boolean LIZ() {
                    return true;
                }

                @Override // X.InterfaceC2334901GLd
                public final void doPause() {
                }

                @Override // X.InterfaceC2334901GLd
                public final String getKey() {
                    return "SessionListLogic_onUpdateExternalInteract";
                }

                @Override // X.InterfaceC2334901GLd
                public final void doResume() {
                    LIZIZ();
                }

                @Override // X.InterfaceC2334901GLd
                public final FluencyTaskType getScheduleType() {
                    return FluencyTaskType.DEFAULT;
                }

                @Override // X.InterfaceC2334901GLd
                public final void LIZIZ() {
                    sessionListLogic.trySetEnableUpdateFoldBoundary();
                    IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "SessionListLogic_onUpdateExternalInteract", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("target", abstractC1861480yQp.LJIIJ().getTitle()), TuplesKt.to("size", Integer.valueOf(listAssembleListData.size()))));
                    MessageListPerfMonitor.LIZ.LJIIJJI("updateExternal");
                    SessionListLogic.onRefreshUI$default(sessionListLogic, listAssembleListData, null, false, false, null, traceLog, "onUpExtern", 22, null);
                }
            });
        } else {
            SessionListLogic sessionListLogic2 = (SessionListLogic) aLambdaS310S0300000_36.l2;
            NoticeSessionUtilsKt.runOnMain(sessionListLogic2, new ALambdaS132S0400000_12(sessionListLogic2, (SessionListLogic) aLambdaS310S0300000_36.l1, (TraceLog) aLambdaS310S0300000_36.l0, (AbstractC1861480yQp) listAssembleListData, (List<? extends SessionInteract>) 10));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        BaseSessionListLogic.Companion companion = BaseSessionListLogic.Companion;
        AbstractC1861480yQp abstractC1861480yQp = (AbstractC1861480yQp) aLambdaS310S0300000_36.l0;
        Context context = (Context) ((SessionListLogic) aLambdaS310S0300000_36.l2).getInjectionAware().get(Context.class, null);
        InterfaceC1861800yRL interactContext = ((SessionListLogic) aLambdaS310S0300000_36.l2).getInteractContext();
        companion.getClass();
        BaseSessionListLogic.Companion.LJIIIIZZ(abstractC1861480yQp, context, interactContext);
        ConcurrentHashMap<String, SessionInteract> noticeInteracts = ((SessionListLogic) aLambdaS310S0300000_36.l2).getNoticeInteracts();
        AbstractC1861480yQp abstractC1861480yQp2 = (AbstractC1861480yQp) aLambdaS310S0300000_36.l0;
        noticeInteracts.put(abstractC1861480yQp2.a, abstractC1861480yQp2);
        MessageListPerfMonitor.LIZIZ();
        ALambdaS310S0300000_36 aLambdaS310S0300000_362 = new ALambdaS310S0300000_36((SessionListLogic) aLambdaS310S0300000_36.l2, (TraceLog) aLambdaS310S0300000_36.l1, (AbstractC1861480yQp) aLambdaS310S0300000_36.l0, 28);
        long jLIZ = ABDelayTimeExperiment.LIZ();
        if (ABDelayOptExperiment.LIZ()) {
            NoticeSessionUtilsKt.LIZ((SessionListLogic) aLambdaS310S0300000_36.l2, "SessionListLogic_onUpdateExternalInteract_debounceTime", jLIZ, aLambdaS310S0300000_362);
        } else {
            NoticeSessionUtilsKt.LIZIZ((SessionListLogic) aLambdaS310S0300000_36.l2, "SessionListLogic_onUpdateExternalInteract_delay", jLIZ, aLambdaS310S0300000_362);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        C0P0B c0p0b;
        XrCallingCoreImpl xrCallingCoreImpl = (XrCallingCoreImpl) aLambdaS310S0300000_36.l2;
        C1818070xIo c1818070xIo = xrCallingCoreImpl.N;
        if (c1818070xIo != null && xrCallingCoreImpl.M != null) {
            String strLIZ = C1820490xMi.LIZ();
            Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
            c1818070xIo.LJII = strLIZ;
            XrCallingCoreImpl xrCallingCoreImpl2 = (XrCallingCoreImpl) aLambdaS310S0300000_36.l2;
            String str = xrCallingCoreImpl2.M;
            Intrinsics.checkNotNull(str);
            C1818070xIo c1818070xIo2 = ((XrCallingCoreImpl) aLambdaS310S0300000_36.l2).N;
            Intrinsics.checkNotNull(c1818070xIo2);
            xrCallingCoreImpl2.LJIJJ(str, c1818070xIo2, "initLocalPreview");
        }
        C1824140xSb c1824140xSb = ((XrCallingCoreImpl) aLambdaS310S0300000_36.l2).f7374m;
        if (c1824140xSb != null && (c0p0b = c1824140xSb.LIZ) != null) {
            c0p0b.LJI(StreamIndex.STREAM_INDEX_MAIN, ((C1828450xZY) aLambdaS310S0300000_36.l1).getLocalVideoCanvas());
        }
        ((Function0) aLambdaS310S0300000_36.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        if (((XrFloatingWindow.FloatingView) aLambdaS310S0300000_36.l1).getLastSingleClickTime() != 0) {
            if (Math.abs(((XrFloatingWindow.FloatingView) aLambdaS310S0300000_36.l1).getFoldPercent()) >= 1.0f) {
                XrFloatingWindow.FloatingView.LIZIZ((XrFloatingWindow.FloatingView) aLambdaS310S0300000_36.l1, false, true, 2);
            } else {
                CopyOnWriteArrayList<InterfaceC1823710xRu> copyOnWriteArrayList = ((XrFloatingWindow) aLambdaS310S0300000_36.l2).LIZJ;
                MotionEvent motionEvent = (MotionEvent) aLambdaS310S0300000_36.l0;
                Iterator<InterfaceC1823710xRu> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    it.next().LJ(Float.valueOf(motionEvent.getRawX()), Float.valueOf(motionEvent.getRawY()), null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        Lazy lazy = SafeNotifyHelper.LIZ;
        XrRoomInfo xrRoomInfo = ((AvCallViewDelegate) aLambdaS310S0300000_36.l1).e;
        if (SafeNotifyHelper.LJ(xrRoomInfo, C1816950xH0.LIZ(xrRoomInfo), C1816950xH0.LIZLLL(((AvCallViewDelegate) aLambdaS310S0300000_36.l1).e), new ALambdaS561S0200000_36((AvCallViewDelegate$getComponentListener$1) aLambdaS310S0300000_36.l2, (View) aLambdaS310S0300000_36.l0, 34), new ALambdaS561S0200000_36((AvCallViewDelegate$getComponentListener$1) aLambdaS310S0300000_36.l2, (View) aLambdaS310S0300000_36.l0, 35))) {
            ((AvCallViewDelegate) aLambdaS310S0300000_36.l1).p4 = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        List<String> urlList;
        String str;
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LJ = "ImGetUserInfoMethod-handle";
        List<String> secUids = ((InterfaceC1492680opz) aLambdaS310S0300000_36.l1).getSecUids();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZLLL = secUids;
        List<IMUser> listLJIJ = IMUserRepository.LJIJ(userRequestParam);
        XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1492660opx.class);
        C1848950y6c c1848950y6c = (C1848950y6c) aLambdaS310S0300000_36.l2;
        InterfaceC1492660opx interfaceC1492660opx = (InterfaceC1492660opx) xBaseModelCreateModel;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (listLJIJ != null) {
            for (IMUser iMUser : listLJIJ) {
                if (!C1754140vdh.LIZJ(iMUser.getSecUid())) {
                    String secUid = iMUser.getSecUid();
                    String str2 = "";
                    if (secUid == null) {
                        secUid = "";
                    }
                    c1848950y6c.getClass();
                    String strLJIILL = C1729700v0H.LJIILL(iMUser, true, "contact.name", null);
                    InterfaceC1848940y6b interfaceC1848940y6b = (InterfaceC1848940y6b) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1848940y6b.class);
                    UrlModel displayAvatar = iMUser.getDisplayAvatar();
                    if (displayAvatar != null && (urlList = displayAvatar.getUrlList()) != null && (str = urlList.get(0)) != null) {
                        str2 = str;
                    }
                    interfaceC1848940y6b.setAvatar(str2);
                    interfaceC1848940y6b.setName(strLJIILL);
                    interfaceC1848940y6b.setUid(iMUser.getUid());
                    interfaceC1848940y6b.setSecUid(iMUser.getSecUid());
                    linkedHashMap.put(secUid, interfaceC1848940y6b);
                }
            }
        }
        interfaceC1492660opx.setUserInfoDict(linkedHashMap);
        CompletionBlock.DefaultImpls.onSuccess$default((CompletionBlock) aLambdaS310S0300000_36.l0, interfaceC1492660opx, null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        ((SessionInteract) aLambdaS310S0300000_36.l0).LJIIL();
        Integer numValueOf = null;
        final TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("SessionListLogic_refresh", true);
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("opID", Long.valueOf(traceLog.LIZ));
        pairArr[1] = TuplesKt.to("id", ((SessionInteract) aLambdaS310S0300000_36.l0).a);
        pairArr[2] = TuplesKt.to(MiPushMessage.KEY_TITLE, ((SessionInteract) aLambdaS310S0300000_36.l0).LJIIJ().getTitle());
        UnreadState unreadStateLIZIZ = ((SessionInteract) aLambdaS310S0300000_36.l0).LJIIJ().LIZIZ();
        if (unreadStateLIZIZ != null) {
            numValueOf = Integer.valueOf(unreadStateLIZIZ.LIZLLL());
        }
        pairArr[3] = TuplesKt.to("unreadCount", numValueOf);
        IMLog2.LJIIJ(iMModuleTag, "SessionListLogic_refresh One Item", MapsKt__MapsKt.mapOf(pairArr));
        if (IMFluencyTaskPoolExperimentV1.LIZ()) {
            InterfaceC1745960vQV interfaceC1745960vQVLIZLLL = IMFluencyTaskPoolMgr.LIZLLL("session_list");
            final SessionListLogic sessionListLogic = (SessionListLogic) aLambdaS310S0300000_36.l2;
            interfaceC1745960vQVLIZLLL.LIZJ(new InterfaceC2334901GLd() { // from class: X.0yQw
                @Override // X.InterfaceC2334901GLd
                public final boolean LIZ() {
                    return true;
                }

                @Override // X.InterfaceC2334901GLd
                public final void doPause() {
                }

                @Override // X.InterfaceC2334901GLd
                public final String getKey() {
                    return "SessionListLogic_refresh";
                }

                @Override // X.InterfaceC2334901GLd
                public final void doResume() {
                    LIZIZ();
                }

                @Override // X.InterfaceC2334901GLd
                public final FluencyTaskType getScheduleType() {
                    return FluencyTaskType.DEFAULT;
                }

                @Override // X.InterfaceC2334901GLd
                public final void LIZIZ() {
                    SessionListLogic.onRefreshUI$default(sessionListLogic, null, null, false, false, null, traceLog, "refreshReq", 23, null);
                }
            });
        } else {
            NoticeSessionUtilsKt.runOnMain((SessionListLogic$refreshRequester$1) aLambdaS310S0300000_36.l1, new ALambdaS561S0200000_36((SessionListLogic) aLambdaS310S0300000_36.l2, traceLog, 116));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        HViewHolder hViewHolder = (HViewHolder) aLambdaS310S0300000_36.l2;
        for (AbstractC1852350yC6<? extends InterfaceC1852290yC0> abstractC1852350yC6 : hViewHolder.b) {
            TreeMap<C1852440yCF, Set<AbstractC1852350yC6<? extends InterfaceC1852290yC0>>> treeMap = hViewHolder.c;
            C1852400yCB c1852400yCB = abstractC1852350yC6.LJIIIZ;
            C1852400yCB c1852400yCB2 = null;
            if (c1852400yCB == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                c1852400yCB = null;
            }
            Set<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> linkedHashSet = treeMap.get(c1852400yCB.LIZ);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>();
            }
            linkedHashSet.add(abstractC1852350yC6);
            TreeMap<C1852440yCF, Set<AbstractC1852350yC6<? extends InterfaceC1852290yC0>>> treeMap2 = hViewHolder.c;
            C1852400yCB c1852400yCB3 = abstractC1852350yC6.LJIIIZ;
            if (c1852400yCB3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            } else {
                c1852400yCB2 = c1852400yCB3;
            }
            treeMap2.put(c1852400yCB2.LIZ, linkedHashSet);
        }
        HViewHolder hViewHolder2 = (HViewHolder) aLambdaS310S0300000_36.l2;
        Iterable<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> iterable = hViewHolder2.b;
        ViewGroup viewGroup = (ViewGroup) aLambdaS310S0300000_36.l1;
        View view = (View) aLambdaS310S0300000_36.l0;
        Iterator<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> it = iterable.iterator();
        while (it.hasNext()) {
            it.next().LJJLIIIJLLLLLLLZ(viewGroup, view, hViewHolder2, hViewHolder2.e, hViewHolder2.a);
        }
        Iterable<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> iterable2 = ((HViewHolder) aLambdaS310S0300000_36.l2).b;
        View itemView = (View) aLambdaS310S0300000_36.l0;
        Iterator<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> it2 = iterable2.iterator();
        while (it2.hasNext()) {
            it2.next().getClass();
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        AbstractC1814990xDq abstractC1814990xDq;
        AbstractC1814990xDq abstractC1814990xDq2;
        XrEvnModel xrEvnModel;
        C1811500x8D c1811500x8D = ((AvCallViewDelegate) aLambdaS310S0300000_36.l2).f;
        if (c1811500x8D != null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", "initRTC. single", 1);
            ((Function0) aLambdaS310S0300000_36.l1).invoke();
            AVCallPresenter aVCallPresenterLJJIJLIJ = ((AvCallViewDelegate) aLambdaS310S0300000_36.l2).LJJIJLIJ();
            XrRoomInfo xrRoomInfo = ((AvCallViewDelegate) aLambdaS310S0300000_36.l2).e;
            if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null) {
                xrEvnModel.getShowType();
            }
            if (!aVCallPresenterLJJIJLIJ.LJIILL(c1811500x8D, (AvCallViewDelegate) aLambdaS310S0300000_36.l2)) {
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", "initRTC error ", 1);
                AvCallViewDelegate avCallViewDelegate = (AvCallViewDelegate) aLambdaS310S0300000_36.l2;
                if (avCallViewDelegate.e != null) {
                    if (avCallViewDelegate.LJJJJZI()) {
                        C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.CANCELLED.getValue()), "305", "init_failed", 3);
                        XrRoomInfo xrRoomInfo2 = ((AvCallViewDelegate) aLambdaS310S0300000_36.l2).e;
                        if (xrRoomInfo2 != null && (abstractC1814990xDq2 = xrRoomInfo2.LJJIIZ) != null) {
                            abstractC1814990xDq2.LIZIZ(c1814420xCv);
                        }
                    } else {
                        C1814420xCv c1814420xCv2 = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.REFUSED.getValue()), "305", "init_failed", 3);
                        XrRoomInfo xrRoomInfo3 = ((AvCallViewDelegate) aLambdaS310S0300000_36.l2).e;
                        if (xrRoomInfo3 != null && (abstractC1814990xDq = xrRoomInfo3.LJJIIZ) != null) {
                            abstractC1814990xDq.LIZIZ(c1814420xCv2);
                        }
                    }
                }
                ((AvCallViewDelegate) aLambdaS310S0300000_36.l2).a.finish();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initRTC success mRtcEnterData.rtcConversationId = ");
                sb.append(c1811500x8D.LIZIZ);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", StringBuilderCache.release(sb), 1);
                ((AvCallViewDelegate) aLambdaS310S0300000_36.l2).LJJLIL();
                ((Function0) aLambdaS310S0300000_36.l0).invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        String string;
        String string2;
        int i;
        Conversation conversationLJII;
        DmtEditText dmtEditText = ((SharePanelWidget) aLambdaS310S0300000_36.l2).k;
        SharePanelViewModel sharePanelViewModel = null;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            dmtEditText = null;
        }
        Editable text = dmtEditText.getText();
        SharePanelWidget sharePanelWidget = (SharePanelWidget) aLambdaS310S0300000_36.l2;
        sharePanelWidget.z.logSendEmoji(sharePanelWidget.e, (List) aLambdaS310S0300000_36.l1, text);
        C396680FaB.LIZIZ(((SharePanelWidget) aLambdaS310S0300000_36.l2).b.LIZIZ, ((List) aLambdaS310S0300000_36.l1).size());
        SharePackage sharePackage = ((SharePanelWidget) aLambdaS310S0300000_36.l2).b.LIZIZ;
        if (text != null) {
            string = text.toString();
        } else {
            string = null;
        }
        LegacyLoggerKt.LJII(sharePackage, string, (List) aLambdaS310S0300000_36.l1);
        SharePackage sharePackage2 = ((SharePanelWidget) aLambdaS310S0300000_36.l2).b.LIZIZ;
        if (text != null) {
            string2 = text.toString();
        } else {
            string2 = null;
        }
        List contactList = (List) aLambdaS310S0300000_36.l1;
        String str = C1848800y6N.LIZ;
        Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : contactList) {
            if (obj instanceof IMConversation) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        boolean z = false;
        int i2 = 0;
        while (it.hasNext()) {
            IMConversation iMConversation = (IMConversation) it.next();
            if (iMConversation.isFansGroup() || ((conversationLJII = C1723450uqC.LIZ().LJII(iMConversation.getConversationId())) != null && ConversationExtKt.LLD(conversationLJII))) {
                i2++;
            }
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i2, "sharegroup_count");
        if (string2 != null && string2.length() != 0) {
            i = 0;
        } else {
            i = 1;
        }
        c1849320y7D.LJIL(i ^ 1, "is_content");
        C1866710yZG.LJFF("livesdk_live_quickshare_success", c1849320y7D.builder());
        SharePanelViewModel sharePanelViewModel2 = ((SharePanelWidget) aLambdaS310S0300000_36.l2).f;
        if (sharePanelViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            sharePanelViewModel = sharePanelViewModel2;
        }
        SharePackage sharePackage3 = sharePanelViewModel.b;
        if (sharePackage3 != null) {
            List list = (List) aLambdaS310S0300000_36.l1;
            if (text == null || text.length() == 0) {
                z = true;
            }
            C1084600eDn.LIZIZ(sharePackage3, list, "share_merge", !z, null, 8);
        }
        final SharePanelWidget sharePanelWidget2 = (SharePanelWidget) aLambdaS310S0300000_36.l2;
        Context context = sharePanelWidget2.e;
        final List list2 = (List) aLambdaS310S0300000_36.l1;
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS310S0300000_36.l0;
        new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget$doRealShare$action$1$1
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() throws JSONException {
                String itemType;
                String uid;
                String string3;
                Long lValueOf;
                String aid;
                int size;
                Object obj2 = sharePanelWidget2.b.LIZIZ.getExtras().get("function_type");
                SharePanelViewModel sharePanelViewModel3 = null;
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                if (Intrinsics.areEqual(obj2, "group")) {
                    C970390bFa.LIZ(sharePanelWidget2.b.LIZIZ.getIdentifier());
                }
                String string4 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                new C1854550yFe();
                C1854550yFe.LJII(list2.size());
                C580120MiN.LIZIZ(sharePanelWidget2.b.LIZIZ, string4, list2);
                DmtEditText dmtEditText2 = sharePanelWidget2.k;
                if (dmtEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editText");
                    dmtEditText2 = null;
                }
                KeyboardUtils.dismissKeyboard(dmtEditText2);
                SharePanelWidget sharePanelWidget3 = sharePanelWidget2;
                sharePanelWidget3.c.onShareSuccessWithUser(sharePanelWidget3.b.LIZIZ, list2);
                SharePackage sharePackage4 = sharePanelWidget2.b.LIZIZ;
                List<IMContact> list3 = list2;
                if (sharePackage4 != null) {
                    itemType = sharePackage4.getItemType();
                } else {
                    itemType = null;
                }
                String str2 = "";
                if (Intrinsics.areEqual(itemType, "emoji_resource")) {
                    String str3 = C1848800y6N.LIZ;
                    if (list3 != null) {
                        size = list3.size();
                    } else {
                        size = 0;
                    }
                    C1848800y6N.LJLJJI(size, sharePackage4);
                } else if (sharePackage4 != null && sharePackage4.isFeedLiveShare() && list3 != null && list3.size() > 0) {
                    String string5 = sharePackage4.getExtras().getString("enter_from");
                    long j = sharePackage4.getExtras().getLong("anchor_id");
                    long j2 = sharePackage4.getExtras().getLong("room_id");
                    long j3 = sharePackage4.getExtras().getLong("privacy_status");
                    String string6 = sharePackage4.getExtras().getString("event_page");
                    if (list3 != null) {
                        for (IMContact iMContact : list3) {
                            if (!(iMContact instanceof IMUser)) {
                                uid = "";
                            } else {
                                uid = ((IMUser) iMContact).getUid();
                            }
                            C14BS.LIZIZ.getMobService().LIZJ(Long.valueOf(j), string5, string6, Long.valueOf(j2), Long.valueOf(j3), uid, C1748520vUd.LIZLLL(iMContact), "", "");
                        }
                    }
                }
                C1846530y2i c1846530y2i = sharePanelWidget2.b;
                C1744080vNT.LJI(c1846530y2i, c1846530y2i.LIZIZ, LinkScene.OUT_SHARE);
                sharePanelWidget2.b.LIZIZ.getExtras().putBoolean("check_praise", true);
                SharePanelWidget sharePanelWidget4 = sharePanelWidget2;
                sharePanelWidget4.L.LIZ(sharePanelWidget4.b.LIZIZ);
                List<IMContact> list4 = list2;
                DmtEditText dmtEditText3 = sharePanelWidget2.k;
                if (dmtEditText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editText");
                    dmtEditText3 = null;
                }
                Editable text2 = dmtEditText3.getText();
                if (text2 != null) {
                    string3 = text2.toString();
                } else {
                    string3 = null;
                }
                final SharePanelWidget sharePanelWidget5 = sharePanelWidget2;
                boolean zLJFF = C1845760y1T.LJFF(list4, string3, sharePanelWidget5.b.LIZIZ, null, new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget$doRealShare$action$1$1$success$1
                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onDataNotReady(SharePackage unreadySharePackage, Function1<? super SharePackage, Unit> onDataReady) {
                        Intrinsics.checkNotNullParameter(unreadySharePackage, "unreadySharePackage");
                        Intrinsics.checkNotNullParameter(onDataReady, "onDataReady");
                        InterfaceC1087550eIY iMHooker = sharePanelWidget5.c.getIMHooker();
                        if (iMHooker != null) {
                            iMHooker.onDataNotReady(unreadySharePackage, onDataReady);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onShareFailedWithUser(SharePackage sharePackage5, List<? extends IMContact> contractList, IMError iMError) {
                        Object obj3;
                        String checkMsg;
                        CheckMsg checkMsg2;
                        String strLJJJJ;
                        Integer numValueOf;
                        String string7;
                        Bundle extras;
                        Intrinsics.checkNotNullParameter(contractList, "contractList");
                        Integer numValueOf2 = null;
                        if (sharePackage5 != null && (extras = sharePackage5.getExtras()) != null) {
                            obj3 = extras.get("function_type");
                        } else {
                            obj3 = null;
                        }
                        if (!(obj3 instanceof String)) {
                            obj3 = null;
                        }
                        if (Intrinsics.areEqual(obj3, "group")) {
                            if (iMError == null) {
                                checkMsg = null;
                            } else {
                                try {
                                    checkMsg = iMError.getCheckMsg();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.pa.SharePanelWidget$doRealShare$action$1$1$success$1", "onShareFailedWithUser", "java/lang/Exception", ProfileManager.VERSION);
                                    checkMsg2 = null;
                                }
                            }
                            checkMsg2 = (CheckMsg) GsonUtil.LJ(CheckMsg.class, checkMsg);
                            Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(sharePackage5.getIdentifier());
                            String str4 = "";
                            if (conversationLJII2 == null) {
                                strLJJJJ = "";
                            } else {
                                strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII2);
                            }
                            C1836410xmO c1836410xmO = C1836410xmO.LIZIZ;
                            String identifier = sharePackage5.getIdentifier();
                            Bundle extras2 = sharePackage5.getExtras();
                            if (extras2 != null && (string7 = extras2.getString("enter_from")) != null) {
                                str4 = string7;
                            }
                            if (iMError != null) {
                                numValueOf = Integer.valueOf((int) iMError.getCheck());
                            } else {
                                numValueOf = null;
                            }
                            if (checkMsg2 != null) {
                                numValueOf2 = Integer.valueOf(checkMsg2.getStatusCode());
                            }
                            c1836410xmO.getClass();
                            C1836410xmO.LIZIZ(numValueOf, identifier, numValueOf2, strLJJJJ, str4, "friend_list", "send_message_fail");
                        }
                    }
                }, sharePanelWidget2.b.LIZJ);
                String string7 = sharePanelWidget2.b.LIZIZ.getExtras().getString("enter_from");
                if (string7 != null) {
                    str2 = string7;
                }
                C2253641D2p.LIZIZ.LJJZZIII(objectRef.element, str2, null);
                if (zLJFF) {
                    if (Intrinsics.areEqual(sharePanelWidget2.b.LIZIZ.getExtras().getString("is_with_create_group"), ProfileManager.VERSION) && !sharePanelWidget2.b.LIZIZ.getExtras().getBoolean("hideToast", false)) {
                        AppContextManager appContextManager = AppContextManager.INSTANCE;
                        DmtToast.makePositiveToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f113dd8)).show();
                    }
                    SharePanelViewModel sharePanelViewModel4 = sharePanelWidget2.f;
                    if (sharePanelViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        sharePanelViewModel4 = null;
                    }
                    sharePanelViewModel4.getClass();
                    Aweme aweme = objectRef.element;
                    if (aweme != null) {
                        AwemeStatistics statistics = aweme.getStatistics();
                        if (statistics != null) {
                            lValueOf = Long.valueOf(statistics.getShareCount());
                        } else {
                            lValueOf = null;
                        }
                        Aweme aweme2 = objectRef.element;
                        if (aweme2 != null) {
                            aid = aweme2.getAid();
                        } else {
                            aid = null;
                        }
                        EventBusWrapper.post(new IMFakeWriteAwemeShareCountEvent("long_press_panel_share", aid, 1, lValueOf));
                    }
                    SharePanelWidget sharePanelWidget6 = sharePanelWidget2;
                    SharePanelViewModel sharePanelViewModel5 = sharePanelWidget6.f;
                    if (sharePanelViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        sharePanelViewModel3 = sharePanelViewModel5;
                    }
                    sharePanelViewModel3.getClass();
                    if (sharePanelWidget6.LJIIIIZZ()) {
                        sharePanelWidget2.LIZLLL();
                    }
                }
            }
        }).sendMsg();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        GamePanelStyle gamePanelStyle;
        XrBottomPanelWrapper xrBottomPanelWrapper;
        String roomId;
        ServerRoom serverRoom;
        ServerRoom serverRoom2;
        Context contextSecurity = XQContext.INSTANCE.getContextSecurity();
        XrRoomInfo xrRoomInfo = (XrRoomInfo) aLambdaS310S0300000_36.l1;
        if (C1820480xMh.LIZ(xrRoomInfo)) {
            gamePanelStyle = GamePanelStyle.COMBINED_PANEL;
        } else {
            gamePanelStyle = GamePanelStyle.SINGLE_PANEL;
        }
        final C1812970xAa c1812970xAa = new C1812970xAa(contextSecurity, xrRoomInfo, gamePanelStyle.getValue(), new ALambdaS561S0200000_36((XrRoomInfo) aLambdaS310S0300000_36.l1, (AvCallViewDelegate) aLambdaS310S0300000_36.l2, 36), new ALambdaS509S0200000_36((AvCallViewDelegate) aLambdaS310S0300000_36.l2, (XrRoomInfo) aLambdaS310S0300000_36.l1, 3));
        Function0 initCallback = (Function0) aLambdaS310S0300000_36.l0;
        Intrinsics.checkNotNullParameter(initCallback, "initCallback");
        if (c1812970xAa.LJI == null) {
            Context context = c1812970xAa.LIZ;
            XrRoomInfo xrRoomInfo2 = c1812970xAa.LIZJ;
            if (xrRoomInfo2 == null || (serverRoom2 = xrRoomInfo2.LIZJ) == null || (roomId = serverRoom2.getRoomId()) == null) {
                roomId = "";
            }
            C904190ZSk c904190ZSk = new C904190ZSk(context, roomId, c1812970xAa.LIZLLL);
            c1812970xAa.LJI = c904190ZSk;
            C1812810xAK callback = c1812970xAa.LJII;
            Intrinsics.checkNotNullParameter(callback, "callback");
            c904190ZSk.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c904190ZSk, R.id.jqn);
            c904190ZSk.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c904190ZSk, R.id._35d_res_0x7f0ac34e);
            c904190ZSk.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c904190ZSk, R.id.wg4);
            int i = c904190ZSk.a;
            String roomId2 = null;
            if (i == GamePanelStyle.COMBINED_PANEL.getValue()) {
                View view = c904190ZSk.d;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = c904190ZSk.e;
                if (view2 != null) {
                    view2.setBackground(null);
                }
            } else if (i == GamePanelStyle.SINGLE_PANEL.getValue()) {
                View view3 = c904190ZSk.d;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                View view4 = c904190ZSk.e;
                if (view4 != null) {
                    view4.setBackground(ContextCompat.getDrawable(c904190ZSk.getContext(), R.drawable.__res_0x7f0874f8));
                }
            }
            RecyclerView recyclerView = c904190ZSk.c;
            if (recyclerView != null) {
                recyclerView.setAdapter(c904190ZSk.f);
            }
            C1812550x9u c1812550x9u = c904190ZSk.f;
            c1812550x9u.getClass();
            c1812550x9u.d.add(callback);
            RecyclerView recyclerView2 = c904190ZSk.c;
            if (recyclerView2 != null) {
                recyclerView2.setLayoutManager(new LinearLayoutManager(c904190ZSk.getContext(), 1, false));
            }
            RecyclerView recyclerView3 = c904190ZSk.c;
            if (recyclerView3 != null) {
                DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(c904190ZSk.getContext(), 1);
                dividerItemDecoration.setDrawable(c904190ZSk.getResources().getDrawable(R.drawable.__res_0x7f087518));
                recyclerView3.addItemDecoration(dividerItemDecoration);
            }
            if (NetworkUtils.isNetworkAvailable(c1812970xAa.LIZ)) {
                C1823180xR3 c1823180xR3 = XrEffectResourceManager.LJ;
                XrEffectResourceManager xrEffectResourceManagerLIZ = c1823180xR3.LIZ();
                XRGameListPanel$effectInfoCallback$1 effectInfoCallback = c1812970xAa.LJIIIZ;
                xrEffectResourceManagerLIZ.getClass();
                Intrinsics.checkNotNullParameter(effectInfoCallback, "effectInfoCallback");
                if (!xrEffectResourceManagerLIZ.LIZJ.contains(effectInfoCallback)) {
                    xrEffectResourceManagerLIZ.LIZJ.add(effectInfoCallback);
                }
                c1823180xR3.LIZ().LIZ(c1812970xAa.LIZIZ);
            } else {
                XrToast xrToast = XrToast.a;
                XrRoomInfo xrRoomInfo3 = c1812970xAa.LIZJ;
                if (xrRoomInfo3 != null && (serverRoom = xrRoomInfo3.LIZJ) != null) {
                    roomId2 = serverRoom.getRoomId();
                }
                XrToast.LIZLLL(xrToast, roomId2, R.string.__res_0x7f11bb05, null, null, 12);
                XQContextImpl.LJIIIIZZ().LIZ(c1812970xAa.LJIIIIZZ);
            }
            initCallback.invoke();
        } else {
            initCallback.invoke();
        }
        InterfaceC1811610x8O interfaceC1811610x8O = new InterfaceC1811610x8O() { // from class: X.0xAb
            @Override // X.InterfaceC1811610x8O
            public final C904190ZSk getLayout() {
                return c1812970xAa.LJI;
            }

            @Override // X.InterfaceC1811610x8O
            public final void onShow() {
                RecyclerView recyclerView4;
                C904190ZSk c904190ZSk2 = c1812970xAa.LJI;
                if (c904190ZSk2 != null && (recyclerView4 = c904190ZSk2.c) != null) {
                    recyclerView4.scrollToPosition(0);
                }
            }

            @Override // X.InterfaceC1811610x8O
            public final void onRelease() {
                C1812970xAa c1812970xAa2 = c1812970xAa;
                c1812970xAa2.getClass();
                XrEffectResourceManager xrEffectResourceManagerLIZ2 = XrEffectResourceManager.LJ.LIZ();
                XRGameListPanel$effectInfoCallback$1 effectInfoCallback2 = c1812970xAa2.LJIIIZ;
                xrEffectResourceManagerLIZ2.getClass();
                Intrinsics.checkNotNullParameter(effectInfoCallback2, "effectInfoCallback");
                xrEffectResourceManagerLIZ2.LIZJ.remove(effectInfoCallback2);
                synchronized (C1820310xMQ.LIZ) {
                    C1822360xPj.LJ(C1820310xMQ.LIZIZ, null);
                }
                c1812970xAa2.LJ = null;
                c1812970xAa2.LJFF = null;
            }

            @Override // X.InterfaceC1811610x8O
            public final void LIZ(Effect effect, boolean z) {
                List<C1813080xAl> list;
                String effectId;
                C904190ZSk c904190ZSk2 = c1812970xAa.LJI;
                if (c904190ZSk2 != null && (list = c904190ZSk2.g) != null) {
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        C1813080xAl c1813080xAl = (C1813080xAl) it.next();
                        String effectId2 = c1813080xAl.LIZ.getEffectId();
                        if (effect != null) {
                            effectId = effect.getEffectId();
                        } else {
                            effectId = null;
                        }
                        if (Intrinsics.areEqual(effectId2, effectId)) {
                            c1813080xAl.LIZIZ = z;
                        } else {
                            c1813080xAl.LIZIZ = false;
                        }
                    }
                    C1812550x9u c1812550x9u2 = c904190ZSk2.f;
                    c1812550x9u2.getClass();
                    ((ArrayList) c1812550x9u2.a).clear();
                    ((ArrayList) c1812550x9u2.a).addAll(list);
                    c1812550x9u2.notifyDataSetChanged();
                }
            }
        };
        AvCallViewDelegate avCallViewDelegate = (AvCallViewDelegate) aLambdaS310S0300000_36.l2;
        if (C1820480xMh.LIZ(avCallViewDelegate.e)) {
            C1813010xAe c1813010xAe = new C1813010xAe();
            c1813010xAe.LIZIZ = interfaceC1811610x8O;
            xrBottomPanelWrapper = c1813010xAe;
        } else {
            FrameLayout frameLayout = (FrameLayout) ((AvCallViewDelegate) aLambdaS310S0300000_36.l2).L1.getValue();
            Intrinsics.checkNotNullExpressionValue(frameLayout, "access$getGamePanelRoot(...)");
            XrBottomPanelWrapper xrBottomPanelWrapper2 = new XrBottomPanelWrapper(frameLayout, (View) ((AvCallViewDelegate) aLambdaS310S0300000_36.l2).V1.getValue());
            xrBottomPanelWrapper2.LJIIIIZZ = c1812970xAa.LJI;
            xrBottomPanelWrapper2.LJIIIZ = interfaceC1811610x8O;
            xrBottomPanelWrapper2.LIZ.setVisibility(0);
            xrBottomPanelWrapper2.LIZ.getLayoutParams().height = (int) xrBottomPanelWrapper2.LIZLLL();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 80;
            xrBottomPanelWrapper2.LIZ.addView(xrBottomPanelWrapper2.LJIIIIZZ, layoutParams);
            View view5 = xrBottomPanelWrapper2.LJIIIIZZ;
            if (view5 != null) {
                view5.setTranslationY(xrBottomPanelWrapper2.LIZLLL());
            }
            View view6 = xrBottomPanelWrapper2.LJIIIIZZ;
            xrBottomPanelWrapper = xrBottomPanelWrapper2;
            if (view6 != null) {
                view6.setVisibility(8);
                xrBottomPanelWrapper = xrBottomPanelWrapper2;
            }
        }
        avCallViewDelegate.I = xrBottomPanelWrapper;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS310S0300000_36 aLambdaS310S0300000_36) {
        int i;
        int i2;
        String string;
        Integer cardType;
        String uid;
        Long timestamp;
        int iLongValue;
        int iLongValue2;
        int iLongValue3;
        Integer cardType2;
        Iterator it = ((ArrayList) aLambdaS310S0300000_36.l0).iterator();
        while (true) {
            i = 20001;
            i2 = 10001;
            if (!it.hasNext()) {
                break;
            }
            BaseCellModel baseCellModel = (BaseCellModel) it.next();
            String conversationId = baseCellModel.getConversationId();
            if (conversationId != null) {
                DefaultMessageTabFlavorService.LJIJI().LJIILJJIL();
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                if (platformAbility.getAwemeNotice().isMsgTabDowngradeExpOpen()) {
                    Integer cardType3 = baseCellModel.getCardType();
                    if ((cardType3 != null && cardType3.intValue() == 20001 && platformAbility.getAwemeNotice().LJJIJIIJIL(9901)) || ((cardType2 = baseCellModel.getCardType()) != null && cardType2.intValue() == 10001 && platformAbility.getAwemeNotice().LJJIJIIJIL(99001))) {
                        Map<String, String> extraParams = baseCellModel.getExtraParams();
                        if (extraParams != null) {
                            extraParams.put("is_unread_downgraded", ProfileManager.VERSION);
                        }
                    } else {
                        Map<String, String> extraParams2 = baseCellModel.getExtraParams();
                        if (extraParams2 != null) {
                            extraParams2.put("is_unread_downgraded", "0");
                        }
                    }
                }
                BaseSessionListLogic.Companion.getClass();
                BaseSessionListLogic.businessSessionMapGlobal.put(conversationId, baseCellModel);
            }
        }
        BaseSessionListLogic.Companion companion = BaseSessionListLogic.Companion;
        TraceLog traceLog = (TraceLog) aLambdaS310S0300000_36.l2;
        companion.getClass();
        Collection<BaseCellModel> collectionValues = BaseSessionListLogic.businessSessionMapGlobal.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        int i3 = 0;
        int i4 = 0;
        for (BaseCellModel baseCellModel2 : collectionValues) {
            Boolean boolIsDelete = baseCellModel2.isDelete();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(boolIsDelete, bool) && !Intrinsics.areEqual(baseCellModel2.getMute(), bool) && !Intrinsics.areEqual(baseCellModel2.isShowRedDot(), bool) && baseCellModel2.getConversationId() != null && (cardType = baseCellModel2.getCardType()) != null && cardType.intValue() != 0 && (uid = baseCellModel2.getUid()) != null && uid.length() > 0 && (timestamp = baseCellModel2.getTimestamp()) != null && timestamp.longValue() > 0) {
                Integer cardType4 = baseCellModel2.getCardType();
                if (cardType4 != null && cardType4.intValue() == i2) {
                    Long unreadCnt = baseCellModel2.getUnreadCnt();
                    if (unreadCnt != null) {
                        iLongValue3 = (int) unreadCnt.longValue();
                    } else {
                        iLongValue3 = 0;
                    }
                    i3 += iLongValue3;
                } else {
                    Integer cardType5 = baseCellModel2.getCardType();
                    if (cardType5 != null && cardType5.intValue() == i) {
                        Long unreadCnt2 = baseCellModel2.getUnreadCnt();
                        if (unreadCnt2 != null) {
                            iLongValue = (int) unreadCnt2.longValue();
                        } else {
                            iLongValue = 0;
                        }
                        i4 += iLongValue;
                    }
                }
                IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("opID", Long.valueOf(traceLog.LIZ));
                pairArr[1] = TuplesKt.to("cid", baseCellModel2.getConversationId());
                Long unreadCnt3 = baseCellModel2.getUnreadCnt();
                if (unreadCnt3 != null) {
                    iLongValue2 = (int) unreadCnt3.longValue();
                } else {
                    iLongValue2 = 0;
                }
                pairArr[2] = TuplesKt.to("unreadCnt", Integer.valueOf(iLongValue2));
                IMLog2.LJIIJ(iMModuleTag, "BaseSessionListLogic_calculateUnreadCount", MapsKt__MapsKt.mapOf(pairArr));
            }
            i = 20001;
            i2 = 10001;
        }
        C1861990yRe.LJFF().LJII(i3);
        if (BusinessSessionProxyManager.INSTANCE.flowExpOpen()) {
            C1865790yXm.LJIJJLI(i4, "flowExpOpen true");
        } else {
            C1865790yXm.LJIJJLI(0, "flowExpOpen false");
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.SESSION_LIST;
        Pair[] pairArr2 = new Pair[4];
        pairArr2[0] = TuplesKt.to("opID", Long.valueOf(((TraceLog) aLambdaS310S0300000_36.l2).LIZ));
        pairArr2[1] = TuplesKt.to("callPath", ((TraceLog) aLambdaS310S0300000_36.l2).LIZ());
        pairArr2[2] = TuplesKt.to("size", Integer.valueOf(((List) aLambdaS310S0300000_36.l1).size()));
        BaseCellModel baseCellModel3 = (BaseCellModel) CollectionsKt___CollectionsKt.getOrNull((List) aLambdaS310S0300000_36.l1, 0);
        if (baseCellModel3 != null) {
            string = baseCellModel3.toString();
        } else {
            string = null;
        }
        pairArr2[3] = TuplesKt.to("first", string);
        IMLog2.LJIIJ(iMModuleTag2, "BaseSessionListLogic_updateBusinessSessionList", MapsKt__MapsKt.mapOf(pairArr2));
        CopyOnWriteArrayList<InterfaceC515840K4t> copyOnWriteArrayList = BaseSessionListLogic.mCallbacks;
        TraceLog traceLog2 = (TraceLog) aLambdaS310S0300000_36.l2;
        Iterator<InterfaceC515840K4t> it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            InterfaceC515840K4t next = it2.next();
            if (next != null) {
                BaseSessionListLogic.Companion.getClass();
                Collection<BaseCellModel> collectionValues2 = BaseSessionListLogic.businessSessionMapGlobal.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                next.onUpdateBusinessData(CollectionsKt___CollectionsKt.toMutableList((Collection) collectionValues2), traceLog2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0262  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS310S0300000_36 r15) throws java.lang.IllegalStateException, java.io.IOException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS310S0300000_36.invoke$5(kotlin.jvm.internal.ALambdaS310S0300000_36):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(INetworkCallBack iNetworkCallBack, INetworkCallBack<Object> iNetworkCallBack2, Object obj, List<? extends XQNameValuePair> list) {
        super(0);
        this.$t = list;
        this.l0 = iNetworkCallBack;
        this.l1 = iNetworkCallBack2;
        this.l2 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS310S0300000_36(SessionInteract sessionInteract, SessionListLogic$refreshRequester$1 sessionListLogic$refreshRequester$1, SessionListLogic sessionListLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = sessionInteract;
        this.l1 = sessionListLogic$refreshRequester$1;
        this.l2 = sessionListLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(INetworkCallBack iNetworkCallBack, INetworkCallBack<Object> iNetworkCallBack2, C1824690xTU c1824690xTU, List<? extends XQNameValuePair> list) {
        super(0);
        this.$t = list;
        this.l0 = iNetworkCallBack;
        this.l1 = iNetworkCallBack2;
        this.l2 = c1824690xTU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS310S0300000_36(CommentSelectPublicGroupOtherGroupItemView commentSelectPublicGroupOtherGroupItemView, C1833540xhl c1833540xhl, ForceRefreshEvent forceRefreshEvent, int i) {
        super(0);
        this.$t = i;
        this.l0 = commentSelectPublicGroupOtherGroupItemView;
        this.l1 = c1833540xhl;
        this.l2 = forceRefreshEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(ProducerScope producerScope, ProducerScope<? super Boolean> producerScope2, ConnectivityManager connectivityManager, C1833690xi0 c1833690xi0) {
        super(0);
        this.$t = c1833690xi0;
        this.l0 = producerScope;
        this.l2 = producerScope2;
        this.l1 = connectivityManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS310S0300000_36(ArrayList arrayList, ArrayList<Object> arrayList2, TraceLog traceLog, List<Object> list) {
        super(0);
        this.$t = list;
        this.l0 = arrayList;
        this.l2 = arrayList2;
        this.l1 = traceLog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS310S0300000_36(AbstractC1861480yQp abstractC1861480yQp, SessionListLogic sessionListLogic, TraceLog traceLog, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC1861480yQp;
        this.l2 = sessionListLogic;
        this.l1 = traceLog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS310S0300000_36(FragmentActivity fragmentActivity, SearchStickerCategoryTabView searchStickerCategoryTabView, C0RSW c0rsw, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l2 = searchStickerCategoryTabView;
        this.l1 = c0rsw;
    }
}
