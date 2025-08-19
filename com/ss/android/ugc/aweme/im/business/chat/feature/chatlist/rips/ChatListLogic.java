package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips;

import X.AbstractC1714740uc9;
import X.C01N3;
import X.C0LRC;
import X.C0MG7;
import X.C0MLN;
import X.C0MNO;
import X.C0MPA;
import X.C0MQ2;
import X.C1705310uMw;
import X.C1705470uNC;
import X.C1705480uND;
import X.C1705490uNE;
import X.C1705530uNI;
import X.C1708080uRP;
import X.C1708540uS9;
import X.C1708710uSQ;
import X.C1709040uSx;
import X.C1710350uV4;
import X.C1711050uWC;
import X.C1714190ubG;
import X.C1714760ucB;
import X.C1714770ucC;
import X.C1714830ucI;
import X.C1714860ucL;
import X.C1714900ucP;
import X.C1714960ucV;
import X.C1714990ucY;
import X.C1715000ucZ;
import X.C1715010uca;
import X.C1715100ucj;
import X.C1715140ucn;
import X.C1715250ucy;
import X.C1715350ud8;
import X.C1715390udC;
import X.C1715990ueA;
import X.C1716000ueB;
import X.C1716060ueH;
import X.C1717160ug3;
import X.C1722030unu;
import X.C1722320uoN;
import X.C1722940upN;
import X.C1723450uqC;
import X.C1726180uub;
import X.C1727070uw2;
import X.C1729080uzH;
import X.C1729600v07;
import X.C1731290v2q;
import X.C1731680v3T;
import X.C1732790v5G;
import X.C1735130v92;
import X.C1736770vBg;
import X.C1737340vCb;
import X.C1737380vCf;
import X.C1737750vDG;
import X.C1738320vEB;
import X.C1743770vMy;
import X.C1744690vOS;
import X.C1744700vOT;
import X.C1744970vOu;
import X.C1745000vOx;
import X.C1747320vSh;
import X.C1753510vcg;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C194600iD;
import X.C19527011Ld;
import X.C196700iY;
import X.C20437114rG;
import X.C20967083e;
import X.C2119008Bt;
import X.C2348771Gq8;
import X.C395410FVo;
import X.C440501gm;
import X.C470940ISb;
import X.C503600JiF;
import X.C505180Jkn;
import X.C505370Jl6;
import X.C567460M7h;
import X.C568800MCl;
import X.C571780MNx;
import X.C572130MPg;
import X.C575160MaN;
import X.C575280MaZ;
import X.C576640Mcl;
import X.C580770MjQ;
import X.C580930Mjg;
import X.C582130Mlc;
import X.C582170Mlg;
import X.C582190Mli;
import X.C778890UaC;
import X.C785130UkG;
import X.C785180UkL;
import X.C960640azr;
import X.C970290bFQ;
import X.ComponentCallbacks2C1729540v01;
import X.InterfaceC1702290uI4;
import X.InterfaceC1702720uIl;
import X.InterfaceC1702760uIp;
import X.InterfaceC1709060uSz;
import X.InterfaceC1713580uaH;
import X.InterfaceC1714450ubg;
import X.InterfaceC1714660uc1;
import X.InterfaceC1714880ucN;
import X.InterfaceC1714930ucS;
import X.InterfaceC1715060ucf;
import X.InterfaceC1715150uco;
import X.InterfaceC1715160ucp;
import X.InterfaceC1715230ucw;
import X.InterfaceC1716020ueD;
import X.InterfaceC1718330uhw;
import X.InterfaceC1734660v8H;
import X.InterfaceC1745940vQT;
import X.InterfaceC1866910yZa;
import X.InterfaceC2348781Gq9;
import X.InterfaceC534120KqN;
import X.InterfaceC557060LmH;
import X.InterfaceC581000Mjn;
import X.InterfaceC619640OBz;
import Y.ACallableS117S0200000_22;
import Y.ACallableS19S1100000_34;
import Y.ACallableS30S1200000_34;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import Y.AObjectS157S0100000_19;
import Y.AObjectS171S0100000_34;
import Y.AObserverS242S0100000_12;
import Y.ASListenerS23S0100000_34;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.IP2PMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MessageReadStatusModel;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.proto.MessageStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.ABCellViewHolderExpNormal;
import com.ss.android.ugc.aweme.im.abtest.ABCellViewHolderExpPrecise;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioUnreadFixSetting;
import com.ss.android.ugc.aweme.im.abtest.ABImAwemeReplyEmojiExp;
import com.ss.android.ugc.aweme.im.abtest.EditMessageOptSettings;
import com.ss.android.ugc.aweme.im.abtest.IMNoticeInterceptSettings;
import com.ss.android.ugc.aweme.im.abtest.ImAddCardShowAndClickMobSettings;
import com.ss.android.ugc.aweme.im.abtest.ImFixLeakSetting;
import com.ss.android.ugc.aweme.im.abtest.RealTimeUpdateSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.at.ISingleChatAtApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.ILiveStateManagerService;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.load.SimplePaging;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.StepTaskUtil;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MsgEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.StrangeGreetEmojiViewModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.EmojiWidgetApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.loading.PushLoadingApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.MsgResolveOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateMarkStrategy;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateUIService;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.ReadSendStatusManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.GroupChatAILoadingService;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemNoticeMobHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.onceSee.TextOnceViewHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.MsgCardCheckAndUpdateHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MentionServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.OfflineNotificationServiceLogic;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.UrgeInfoViewModel;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgNameOptHelper;
import com.ss.android.ugc.aweme.im.business.verifypage.ResendMessageViewModel;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.group.api.exp.ABIMAddAIEntranceSetting;
import com.ss.android.ugc.aweme.im.group.api.rips.GroupAtApi;
import com.ss.android.ugc.aweme.im.internal.IMessageListService;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolExperimentV1;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolMgr;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMClearMsgExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbReadSendStatusOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatMarkReadDelayExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatPushLoadingExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImOnUpdateMsgCrashFix;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImResourceSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.UnderAgeDialogShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CheckMsg;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd.edit.ImAbMessageModifyCodeSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd.edit.ImAbMessageModifyConditionSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.ThreadInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.PushBannerApi;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.SelectableTextViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.LiveStateManagerServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.components.panel.BaseChatPanelComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.experiment.ImConvPagePerfOpt1Exp;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeReplyEmojiListViewModel;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ForceDoFrameMessage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS123S0201000_34;
import kotlin.jvm.internal.ALambdaS178S0101000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS9S0211000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public abstract class ChatListLogic extends BasicRipsLogic<C1708080uRP> implements InterfaceC619640OBz, InterfaceC1716020ueD, InterfaceC1715060ucf, ListLogicApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1715100ucj Companion;
    public static final String TAG;
    public final String TAG$1;
    public final MutableLiveData<C1715350ud8> _messageChanged;
    public final MutableLiveData<C20967083e> _messageOperation;
    public int asyncRefreshTaskCount;
    public final Lazy chatListMessagePipelineHandler$delegate;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public final CoroutineScope coroutineScope;
    public final ReadOnlyProperty drawerApi$delegate;
    public InterfaceC1714880ucN dspMusicStateManager;
    public final ReadOnlyProperty editingMsgApi$delegate;
    public final Lazy emojiListViewModel$delegate;
    public final ReadOnlyProperty emojiWidgetApi$delegate;
    public final Lazy enableFeedCardEmojiAll$delegate;
    public final Lazy enableFeedCardEmojiShowIndexFix$delegate;
    public volatile Runnable findAndJumpToSpecifiedMsgRunnable;
    public Message firstHookMessageInMemory;
    public boolean firstUpdate;
    public C582190Mli foldMsgViewModel;
    public final Lazy fragView$delegate;
    public final ReadOnlyProperty groupAtApi$delegate;
    public final ReadOnlyProperty groupChatAILoadingService$delegate;
    public boolean hasMessageMySelfSend;
    public boolean hasPreloadView;
    public boolean hasQueryMessage;
    public boolean hasRecInjectMsgFromOutPush;
    public boolean hasUnreadMsg;
    public final ReadOnlyProperty inputApi$delegate;
    public boolean isFirst;
    public boolean isFirstRefresh;
    public boolean isOldLife;
    public boolean isViewValid;
    public final InterfaceC1718330uhw lightMsgDelegate;
    public final ReadOnlyProperty listApi$delegate;
    public String loadMoreMsgFrom;
    public final LiveData<Integer> loadMoreSizeChangeEvent;
    public final AdapterController<Message> mAdapterController;
    public MsgCardCheckAndUpdateHelper mAwemeCoverPreloadHandler;
    public final Lazy mAwemeSafetyRefresher$delegate;
    public boolean mFirstResume;
    public InterfaceC1702760uIp mInsertCallbackAllScene;
    public final Handler mMainHandler;
    public AbstractC1714740uc9 mMessageModel;
    public final ArrayList<Message> mPendingUpdateMessageList;
    public final C1714830ucI mRefreshHandler;
    public final Lazy mSessionId$delegate;
    public Message mUnreadMessage;
    public int maxFrom;
    public final ReadOnlyProperty mentionApi$delegate;
    public final InterfaceC1702720uIl mentionCallback;
    public final Lazy messageCardRequestManager$delegate;
    public C1716000ueB messageLoadPresenter;
    public final C1715000ucZ messageShowMonitor;
    public final Lazy msgEditApi$delegate;
    public final ReadOnlyProperty msgEditServiceLogic$delegate;
    public final Lazy msgResolveOpt$delegate;
    public boolean needScrollToBottom;
    public final Lazy observerList$delegate;
    public final ReadOnlyProperty offlineNotificationServiceLogic$delegate;
    public final ReadOnlyProperty panelApi$delegate;
    public final ReadOnlyProperty pushBannerApi$delegate;
    public final ReadOnlyProperty pushLoadLogic$delegate;
    public final Lazy readSendStatusService$delegate;
    public final Lazy readStateUIService$delegate;
    public final ReadOnlyProperty refApi$delegate;
    public final C19527011Ld ripsTimeStatistics;
    public final Lazy scope$delegate;
    public final LiveData<String> scrollToBottomEvent;
    public HashSet<InterfaceC1715160ucp> scrollToBottomListenerSet;
    public boolean scrollingToUnReadMsg;
    public final LiveData<Set<Message>> selectedData;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty singChatAtApi$delegate;
    public final Lazy singleThreadExecutor$delegate;
    public C572130MPg textOnceViewManager;
    public C1747320vSh textPushGuideManager;
    public InterfaceC1715150uco threadInfoObserver;
    public final ReadOnlyProperty threadInfoServiceLogic$delegate;
    public final ReadOnlyProperty titleApi$delegate;

    public boolean canUpdateBottomOrderIndex(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return true;
    }

    public void checkAndTriggerShowStrangerGreetEmoji(int i, List<Message> messageList) {
        Intrinsics.checkNotNullParameter(messageList, "messageList");
    }

    public void checkAndTriggerShowStrangerGreetEmoji(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public void checkConversation() {
    }

    public boolean ignoreInsertBeforeQueue() {
        return true;
    }

    public boolean refreshWhenMessagelistEmpty() {
        return false;
    }

    public void tryShowGroupInviteTopBar() {
    }

    public void trySlideLeft(float f, float f2, float f3, float f4, float f5) {
    }

    public void updateDataBeforeNotifyInternal(TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
    }

    public final int getAsyncRefreshTaskCount() {
        return this.asyncRefreshTaskCount;
    }

    public final CoroutineScope getCoroutineScope() {
        return this.coroutineScope;
    }

    public final InterfaceC1714880ucN getDspMusicStateManager() {
        return this.dspMusicStateManager;
    }

    public final Message getFirstHookMessageInMemory() {
        return this.firstHookMessageInMemory;
    }

    public final boolean getHasMessageMySelfSend() {
        return this.hasMessageMySelfSend;
    }

    public final boolean getHasUnreadMsg() {
        return this.hasUnreadMsg;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public InterfaceC1718330uhw getLightMessageDelegate() {
        return this.lightMsgDelegate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public String getLoadMoreMsgFrom() {
        return this.loadMoreMsgFrom;
    }

    public final LiveData<Integer> getLoadMoreSizeChangeEvent() {
        return this.loadMoreSizeChangeEvent;
    }

    public final AdapterController<Message> getMAdapterController() {
        return this.mAdapterController;
    }

    public final Handler getMMainHandler() {
        return this.mMainHandler;
    }

    public final AbstractC1714740uc9 getMMessageModel() {
        return this.mMessageModel;
    }

    public final C1714830ucI getMRefreshHandler() {
        return this.mRefreshHandler;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public LiveData<C1715350ud8> getMessageChanged() {
        return this._messageChanged;
    }

    public final C1716000ueB getMessageLoadPresenter() {
        return this.messageLoadPresenter;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public AbstractC1714740uc9 getMessageModel() {
        return this.mMessageModel;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public LiveData<C20967083e> getMessageOperation() {
        return this._messageOperation;
    }

    public final LiveData<String> getScrollToBottomEvent() {
        return this.scrollToBottomEvent;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi, X.InterfaceC581000Mjn
    public LiveData<Set<Message>> getSelectedData() {
        return this.selectedData;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final String getTAG() {
        return this.TAG$1;
    }

    public final MutableLiveData<C1715350ud8> get_messageChanged() {
        return this._messageChanged;
    }

    private final void onNewLoaded() {
        setMState(0);
    }

    public final String getConversationId() {
        return this.sessionInfo.getConversationId();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public List<Message> getMessageList() {
        return this.mMessageModel.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public Map<String, C580770MjQ> getMultiMsgConfig() {
        return getDelegate().g;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public boolean hasMoreMessage() {
        return getHasMoreMessage();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public boolean isEmpty() {
        return this.mAdapterController.isEmpty();
    }

    public void loadInitialMessages() {
        this.messageLoadPresenter.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public boolean longClickWindowsIsShowing() {
        return getLongClickWindowsIsShowing();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public boolean supportThread() {
        return getSupportThread();
    }

    private final void clearSegmentMessageTips() {
        Map<String, String> localExt;
        Message message = this.mUnreadMessage;
        if (message != null && (localExt = message.getLocalExt()) != null) {
            localExt.remove("show_unread_message_tips");
        }
    }

    private final ChatRoomStateServiceLogic getChatRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final boolean getDealingMessageForbiddenScroll() {
        return getChatListMessagePipelineHandler().LIZIZ.x1;
    }

    private final EditingMsgApi getEditingMsgApi() {
        return (EditingMsgApi) this.editingMsgApi$delegate.getValue(this, $$delegatedProperties[14]);
    }

    private final AwemeReplyEmojiListViewModel getEmojiListViewModel() {
        return (AwemeReplyEmojiListViewModel) this.emojiListViewModel$delegate.getValue();
    }

    private final EmojiWidgetApi getEmojiWidgetApi() {
        return (EmojiWidgetApi) this.emojiWidgetApi$delegate.getValue(this, $$delegatedProperties[9]);
    }

    private final boolean getEnableFeedCardEmojiAll() {
        return ((Boolean) this.enableFeedCardEmojiAll$delegate.getValue()).booleanValue();
    }

    private final boolean getEnableFeedCardEmojiShowIndexFix() {
        return ((Boolean) this.enableFeedCardEmojiShowIndexFix$delegate.getValue()).booleanValue();
    }

    private final GroupChatAILoadingService getGroupChatAILoadingService() {
        return (GroupChatAILoadingService) this.groupChatAILoadingService$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final boolean getHasMoreMessage() {
        return getChatListMessagePipelineHandler().LIZIZ.f10452X;
    }

    private final ListApi getListApi() {
        return (ListApi) this.listApi$delegate.getValue(this, $$delegatedProperties[12]);
    }

    private final boolean getLongClickWindowsIsShowing() {
        return getChatListMessagePipelineHandler().LIZIZ.v1;
    }

    private final int getMAudioFailCount() {
        return getChatListMessagePipelineHandler().LIZIZ.T2;
    }

    private final int getMAudioSuccessCount() {
        return getChatListMessagePipelineHandler().LIZIZ.P2;
    }

    private final C1714860ucL getMAwemeSafetyRefresher() {
        return (C1714860ucL) this.mAwemeSafetyRefresher$delegate.getValue();
    }

    private final int getMBigEmojiSendFailCount() {
        return getChatListMessagePipelineHandler().LIZIZ.g2;
    }

    private final int getMBigEmojiSendSuccessCount() {
        return getChatListMessagePipelineHandler().LIZIZ.b2;
    }

    private final int getMDefaultLoadMorePageLimit() {
        return getChatListMessagePipelineHandler().LIZIZ.L;
    }

    private final Set<InterfaceC1714450ubg> getMMessageAdapterCallback() {
        return getChatListMessagePipelineHandler().LIZIZ.f10450J;
    }

    private final int getMPhotoFailCount() {
        return getChatListMessagePipelineHandler().LIZIZ.C2;
    }

    private final int getMPhotoSuccessCount() {
        return getChatListMessagePipelineHandler().LIZIZ.y2;
    }

    private final int getMSearchGifFailCount() {
        return getChatListMessagePipelineHandler().LIZIZ.x2;
    }

    private final int getMSearchGifSuccessCount() {
        return getChatListMessagePipelineHandler().LIZIZ.v2;
    }

    private final int getMSelfEmojiFailCount() {
        return getChatListMessagePipelineHandler().LIZIZ.u2;
    }

    private final int getMSelfEmojiSuccessCount() {
        return getChatListMessagePipelineHandler().LIZIZ.p2;
    }

    private final int getMSendFailCount() {
        return getChatListMessagePipelineHandler().LIZIZ.T1;
    }

    private final int getMSendSuccessCount() {
        return getChatListMessagePipelineHandler().LIZIZ.P1;
    }

    private final String getMSessionId() {
        return (String) this.mSessionId$delegate.getValue();
    }

    private final int getMState() {
        return getChatListMessagePipelineHandler().LIZIZ.M;
    }

    private final int getMTexFailCount() {
        return getChatListMessagePipelineHandler().LIZIZ.H2;
    }

    private final int getMTextSuccessCount() {
        return getChatListMessagePipelineHandler().LIZIZ.G2;
    }

    private final int getMUnExpectSendFailCount() {
        return getChatListMessagePipelineHandler().LIZIZ.V1;
    }

    private final UrgeInfoViewModel getMUrgeInfoViewModel() {
        return getChatListMessagePipelineHandler().LIZIZ.P;
    }

    private final int getMVideoFailCount() {
        return getChatListMessagePipelineHandler().LIZIZ.o3;
    }

    private final int getMVideoSuccessCount() {
        return getChatListMessagePipelineHandler().LIZIZ.V2;
    }

    private final List<InterfaceC1709060uSz> getMemoryMsgInterceptors() {
        return getChatListMessagePipelineHandler().LIZIZ.C;
    }

    private final MessageCardRequestManager getMessageCardRequestManager() {
        return (MessageCardRequestManager) this.messageCardRequestManager$delegate.getValue();
    }

    private final MsgResolveOpt getMsgResolveOpt() {
        return (MsgResolveOpt) this.msgResolveOpt$delegate.getValue();
    }

    private final List<IP2PMessageObserver> getObserverList() {
        return (List) this.observerList$delegate.getValue();
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[10]);
    }

    private final PushBannerApi getPushBannerApi() {
        return (PushBannerApi) this.pushBannerApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final PushLoadingApi getPushLoadLogic() {
        return (PushLoadingApi) this.pushLoadLogic$delegate.getValue(this, $$delegatedProperties[15]);
    }

    private final CoroutineScope getScope() {
        return (CoroutineScope) this.scope$delegate.getValue();
    }

    private final boolean getScrollingToUnReadMsg() {
        return getChatListMessagePipelineHandler().LIZIZ.y1;
    }

    private final TitleApi getTitleApi() {
        return (TitleApi) this.titleApi$delegate.getValue(this, $$delegatedProperties[11]);
    }

    private final MutableLiveData<Integer> get_loadMoreSizeChangeEvent() {
        return getChatListMessagePipelineHandler().LIZIZ.H;
    }

    private final MutableLiveData<String> get_scrollToBottomEvent() {
        return getChatListMessagePipelineHandler().LIZIZ.I;
    }

    private final boolean isNewestData() {
        return getChatListMessagePipelineHandler().LIZIZ.P0;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public LiveData<Message> awemeStatusPreloadLiveData() {
        AwemePreloadHandler mAwemePreloadHandler = getMAwemePreloadHandler();
        if (mAwemePreloadHandler != null) {
            return mAwemePreloadHandler.LJ;
        }
        return null;
    }

    public final void checkLastMessage() {
        android.os.Message message = StepTaskUtil.LIZ;
        StepTaskUtil.LJ(this.mAdapterController, this.sessionInfo, getLastMessageLiveData());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public List<Message> getAdapterList() {
        return this.mAdapterController.LJIILLIIL(AdapterController.TypeEnum.IN_ADAPTER);
    }

    public final C1714190ubG getChatListMessagePipelineHandler() {
        return (C1714190ubG) this.chatListMessagePipelineHandler$delegate.getValue();
    }

    public final C1708540uS9 getDelegate() {
        return getChatListMessagePipelineHandler().LIZIZ.v;
    }

    public final InputDrawerApi getDrawerApi() {
        return (InputDrawerApi) this.drawerApi$delegate.getValue(this, $$delegatedProperties[8]);
    }

    public final int getFilterMessageSize() {
        int i;
        C582190Mli foldMsgViewModel = getFoldMsgViewModel();
        if (foldMsgViewModel != null) {
            synchronized (foldMsgViewModel) {
                i = foldMsgViewModel.f;
            }
            return i;
        }
        return 0;
    }

    public final View getFragView() {
        return (View) this.fragView$delegate.getValue();
    }

    public final GroupAtApi getGroupAtApi() {
        return (GroupAtApi) this.groupAtApi$delegate.getValue(this, $$delegatedProperties[17]);
    }

    public final boolean getHasMessageMySelfSendAfterJudge() {
        return getChatListMessagePipelineHandler().LIZIZ.H0;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public boolean getInBottom() {
        return getChatListMessagePipelineHandler().LIZIZ.p1;
    }

    public final InputApi getInputApi() {
        return (InputApi) this.inputApi$delegate.getValue(this, $$delegatedProperties[6]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public long getLastInBottomOrderIndex() {
        return getChatListMessagePipelineHandler().LIZIZ.f10451O;
    }

    public final Message getLastLightMsg() {
        return getChatListMessagePipelineHandler().LIZIZ.Q;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public final MutableLiveData<Message> getLastMessageLiveData() {
        return getChatListMessagePipelineHandler().LIZIZ.G;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public final MutableLiveData<C1716060ueH> getListUpdateLiveEvent() {
        return getChatListMessagePipelineHandler().LIZIZ.F;
    }

    public final AwemePreloadHandler getMAwemePreloadHandler() {
        return getChatListMessagePipelineHandler().LIZIZ.U;
    }

    public final InterfaceC1745940vQT getMLiveStateManager() {
        return getChatListMessagePipelineHandler().LIZIZ.T;
    }

    public final AbstractSet<InterfaceC1714660uc1> getMMessageListeners() {
        return getChatListMessagePipelineHandler().LIZIZ.K;
    }

    public final RecyclerView getMRecyclerView() {
        return getChatListMessagePipelineHandler().LIZIZ.R;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public List<Message> getMemoryMsgList() {
        return this.mAdapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY);
    }

    public final MentionServiceLogic getMentionApi() {
        return (MentionServiceLogic) this.mentionApi$delegate.getValue(this, $$delegatedProperties[7]);
    }

    public final MessageEditManager getMsgEditApi() {
        return (MessageEditManager) this.msgEditApi$delegate.getValue();
    }

    public final MsgEditServiceLogic getMsgEditServiceLogic() {
        return (MsgEditServiceLogic) this.msgEditServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final OfflineNotificationServiceLogic getOfflineNotificationServiceLogic() {
        return (OfflineNotificationServiceLogic) this.offlineNotificationServiceLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final String getOtherLastMsgId() {
        return getChatListMessagePipelineHandler().LIZIZ.S;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public final MutableLiveData<List<Message>> getQueryMessageLiveData() {
        return getChatListMessagePipelineHandler().LIZIZ.E;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public ReadSendStatusManager getReadSendStatusService() {
        return (ReadSendStatusManager) this.readSendStatusService$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public ReadStateUIService getReadStateUIService() {
        return (ReadStateUIService) this.readStateUIService$delegate.getValue();
    }

    public final RefMsgApi getRefApi() {
        return (RefMsgApi) this.refApi$delegate.getValue(this, $$delegatedProperties[13]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public final MutableLiveData<Object> getRefreshLiveData() {
        return getChatListMessagePipelineHandler().LIZIZ.D;
    }

    public final ISingleChatAtApi getSingChatAtApi() {
        return (ISingleChatAtApi) this.singChatAtApi$delegate.getValue(this, $$delegatedProperties[16]);
    }

    public final ExecutorService getSingleThreadExecutor() {
        return (ExecutorService) this.singleThreadExecutor$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public int getSize() {
        return this.mAdapterController.LJIJI(AdapterController.TypeEnum.IN_MEMORY);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public int getSizeInAdapter() {
        return this.mAdapterController.LJIJI(AdapterController.TypeEnum.IN_ADAPTER);
    }

    public final C582130Mlc getStoryChangeViewManager() {
        return getChatListMessagePipelineHandler().LIZIZ.V;
    }

    public final boolean getSupportThread() {
        return getChatListMessagePipelineHandler().LIZIZ.L1;
    }

    public final ThreadInfoServiceLogic getThreadInfoServiceLogic() {
        return (ThreadInfoServiceLogic) this.threadInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[5]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void hideLoadingMsgUI() {
        PushLoadingApi pushLoadLogic = getPushLoadLogic();
        if (pushLoadLogic != null) {
            pushLoadLogic.hideLoading();
        }
    }

    public final boolean isStranger() {
        if (this.sessionInfo.getChatType() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void refresh() {
        getChatListMessagePipelineHandler().LJII("refresh");
    }

    private final void addNoticeInterceptor() {
        if (((Map) IMNoticeInterceptSettings.LIZIZ.getValue()).isEmpty()) {
            return;
        }
        addMemoryMsgInterceptor(new InterfaceC1709060uSz() { // from class: X.0uT0
            @Override // X.InterfaceC1709060uSz
            public final void LJIIIZ(List<Message> list) {
                SystemContent systemContent;
                List list2;
                Intrinsics.checkNotNullParameter(list, "list");
                Iterator<Message> it = list.iterator();
                while (it.hasNext()) {
                    Message next = it.next();
                    if (next.getMsgType() == 1 && (systemContent = (SystemContent) CommonExtKt.LJJJZ(next, SystemContent.class, true)) != null && (list2 = (List) ((Map) IMNoticeInterceptSettings.LIZIZ.getValue()).get(String.valueOf(systemContent.getType()))) != null) {
                        if (list2.isEmpty()) {
                            it.remove();
                        } else if (CollectionsKt___CollectionsKt.contains(list2, systemContent.getScene())) {
                            it.remove();
                        }
                    }
                }
            }
        });
    }

    private final boolean isInputIng() {
        PanelApi panelApi = getPanelApi();
        boolean z = false;
        if (panelApi != null && panelApi.getPanelType() == -1) {
            z = true;
        }
        return !z;
    }

    private final void mobIfHasData() {
        if (C194600iD.LIZ == 1) {
            final boolean zIsEmpty = this.mMessageModel.LIZJ().isEmpty();
            ImThreadManager.LJFF().submit(new Runnable(this) { // from class: X.0uNM
                public CallbackRunnable _d_p;
                public final /* synthetic */ ChatListLogic b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                    if (zIsEmpty) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                    c1849320y7D.LJJIFFI("has_data", str);
                    c1849320y7D.LJIL(this.b.getSessionInfo().getChatType(), "from");
                    C1866710yZG.LJFF("im_enter_chat_has_data", c1849320y7D.builder());
                }
            });
        }
    }

    private final void observeRefreshLiveData() {
        getRefreshLiveData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObserverS242S0100000_12(this, 4));
    }

    private final void onRefreshCallback() {
        getChatListMessagePipelineHandler().LIZIZ.D.postValue(new Object());
    }

    private final void scrollToBottomCallback() {
        Iterator<InterfaceC1715160ucp> it = this.scrollToBottomListenerSet.iterator();
        while (it.hasNext()) {
            it.next().scrollToBottomComplete();
        }
    }

    @Override // X.InterfaceC1716020ueD
    public InterfaceC534120KqN getComponentMessageObserver() {
        final FragmentActivity fragmentActivity = (FragmentActivity) getInjectionAware().get(FragmentActivity.class, null);
        return new InterfaceC534120KqN(fragmentActivity) { // from class: X.0Kk4
            public final WeakReference<FragmentActivity> a;

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LIZ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
                C529980Kjh.LIZIZ(this, str, str2, z);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map, Map map2) {
                C529980Kjh.LJI(this, message, map, map2);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadFrom(String str) {
                IMessageObserver.CC.$default$onLoadFrom(this, str);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
                IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onLoadOlder(List list) {
                C529980Kjh.LJIIIIZZ(this, list);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onMinIndexUpdated() {
                IMessageObserver.CC.$default$onMinIndexUpdated(this);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onRegisterStickObserver(List list) {
                C529980Kjh.LJIILJJIL(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
                C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
                C529980Kjh.LJIJI(this, str, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LJIJJ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
                C529980Kjh.LJIJJLI(this, str, z);
            }

            @Override // X.InterfaceC534120KqN
            public final void onLoading() {
                BaseChatPanelComponent baseChatPanelComponentLIZ = LIZ();
                if (baseChatPanelComponentLIZ != null) {
                    C529980Kjh.LJIIJ(baseChatPanelComponentLIZ);
                }
            }

            public final BaseChatPanelComponent LIZ() {
                FragmentActivity fragmentActivity2 = this.a.get();
                if (fragmentActivity2 != null) {
                    return C530240Kk7.LIZ(fragmentActivity2);
                }
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
                this.a = new WeakReference<>(fragmentActivity);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onDelMessage(Message message) {
                BaseChatPanelComponent baseChatPanelComponentLIZ = LIZ();
                if (baseChatPanelComponentLIZ != null) {
                    C529980Kjh.LJ(baseChatPanelComponentLIZ, message);
                }
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onRecallMessage(Message message) {
                BaseChatPanelComponent baseChatPanelComponentLIZ = LIZ();
                if (baseChatPanelComponentLIZ != null) {
                    C529980Kjh.LJIILIIL(baseChatPanelComponentLIZ, message);
                }
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final void onAddMessage(int i, Message message) {
                BaseChatPanelComponent baseChatPanelComponentLIZ = LIZ();
                if (baseChatPanelComponentLIZ != null) {
                    C529980Kjh.LIZJ(baseChatPanelComponentLIZ, i, message);
                }
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onClearMessage(String str, boolean z) {
                BaseChatPanelComponent baseChatPanelComponentLIZ = LIZ();
                if (baseChatPanelComponentLIZ != null) {
                    C529980Kjh.LIZLLL(baseChatPanelComponentLIZ, str, z);
                }
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onLoadNewer(List<Message> list, boolean z) {
                BaseChatPanelComponent baseChatPanelComponentLIZ = LIZ();
                if (baseChatPanelComponentLIZ != null) {
                    C529980Kjh.LJII(baseChatPanelComponentLIZ, list, z);
                }
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onLoadOlder(List<Message> list, boolean z) {
                BaseChatPanelComponent baseChatPanelComponentLIZ = LIZ();
                if (baseChatPanelComponentLIZ != null) {
                    C529980Kjh.LJIIIZ(baseChatPanelComponentLIZ, list, z);
                }
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final void onSendMessageAsyncResp(Message message, boolean z) {
                BaseChatPanelComponent baseChatPanelComponentLIZ = LIZ();
                if (baseChatPanelComponentLIZ != null) {
                    C529980Kjh.LJIILLIIL(baseChatPanelComponentLIZ, message, z);
                }
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onUpdateMessage(List<Message> list, int i) {
                BaseChatPanelComponent baseChatPanelComponentLIZ = LIZ();
                if (baseChatPanelComponentLIZ != null) {
                    C529980Kjh.LJIJ(baseChatPanelComponentLIZ, list, i);
                }
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onQueryMessage(List<Message> list, int i, String str) {
                BaseChatPanelComponent baseChatPanelComponentLIZ = LIZ();
                if (baseChatPanelComponentLIZ != null) {
                    C529980Kjh.LJIIL(baseChatPanelComponentLIZ, list, i, str);
                }
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
                BaseChatPanelComponent baseChatPanelComponentLIZ = LIZ();
                if (baseChatPanelComponentLIZ == null) {
                    return;
                }
                baseChatPanelComponentLIZ.onSendMessage(i, message, sendMsgMetrics);
                throw null;
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final void onGetMessage(List<Message> list, int i, ReceiveMsgExtra extra) {
                Intrinsics.checkNotNullParameter(extra, "extra");
                BaseChatPanelComponent baseChatPanelComponentLIZ = LIZ();
                if (baseChatPanelComponentLIZ == null) {
                    return;
                }
                baseChatPanelComponentLIZ.onGetMessage(list, i, extra);
                throw null;
            }

            @Override // X.InterfaceC534120KqN
            public final void onPreSendMessage(String str, List<C1733220v5x> list, boolean z, C1724660us9 c1724660us9) {
                BaseChatPanelComponent baseChatPanelComponentLIZ = LIZ();
                if (baseChatPanelComponentLIZ != null) {
                    C529980Kjh.LJIIJJI(baseChatPanelComponentLIZ, str, list, z, c1724660us9);
                }
            }
        };
    }

    public final C582190Mli getFoldMsgViewModel() {
        return C582170Mlg.LIZ((Fragment) getInjectionAware().get(Fragment.class, null));
    }

    public final boolean hasUnreadMsg() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getConversationId());
        if (conversationLJII == null || conversationLJII.getUnreadCount() <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void hideLoadingMsgUIFromOnQuery() {
        if (this.sessionInfo.getPreloadMsgSerialId() > 0 && ImEnterChatPushLoadingExp.LIZ() && this.hasRecInjectMsgFromOutPush) {
            hideLoadingMsgUI();
            this.hasRecInjectMsgFromOutPush = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onPause() {
        super.onPause();
        this.isViewValid = false;
        InterfaceC1714880ucN interfaceC1714880ucN = this.dspMusicStateManager;
        if (interfaceC1714880ucN != null) {
            interfaceC1714880ucN.onPause();
        }
        C1714860ucL mAwemeSafetyRefresher = getMAwemeSafetyRefresher();
        if (mAwemeSafetyRefresher != null) {
            mAwemeSafetyRefresher.d = false;
            C580930Mjg.LIZ(mAwemeSafetyRefresher.g);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public long realGetLastInBottomOrderIndex() {
        Message messageLJIILL;
        if (this.mAdapterController.LJIJI(AdapterController.TypeEnum.IN_MEMORY) > 0 && (messageLJIILL = this.mAdapterController.LJIILL(0, AdapterController.TypeEnum.IN_MEMORY)) != null) {
            return messageLJIILL.getOrderIndex();
        }
        return -1L;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void refreshIfStranger() {
        if (this.mMessageModel.LJIIJJI()) {
            AbstractC1714740uc9 abstractC1714740uc9 = this.mMessageModel;
            abstractC1714740uc9.LJII(abstractC1714740uc9.LJFF(), "MessageHandle.refreshStrangerMode", false);
        }
    }

    private final void checkEnterpriseMsg() {
        if (C395410FVo.LIZIZ(this.sessionInfo.getSingleChatFromUser(), (IMUser) getInjectionAware().get(IMUser.class, "mine"))) {
            C395410FVo.LIZ(this.sessionInfo.getSingleChatFromUser(), getConversationId(), this.mAdapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY));
        }
    }

    private final int getInsertPositionFilterAILoading() {
        Iterator<T> it = this.mAdapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!C1709040uSx.LIZJ((Message) it.next())) {
                return i;
            }
            i++;
        }
        return i;
    }

    private final void initLastLightMsg() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getConversationId());
        if (conversationLJII != null) {
            Message lastMessage = conversationLJII.getLastMessage();
            if (CommonExtKt.LJJIIJZLJL(lastMessage) && lastMessage.isSelf()) {
                setLastLightMsg(lastMessage);
            }
        }
    }

    private final void initRecyclerViewListener() {
        final boolean z;
        if (this.sessionInfo.getLoadingByFragmentInFullScreen() && !this.sessionInfo.isInPadMode()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("full Screen ");
        sb.append(z);
        IMLog.LIZ(StringBuilderCache.release(sb));
        RecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null) {
            mRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic.initRecyclerViewListener.1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView, int i) throws IllegalAccessException, IllegalArgumentException {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrollStateChanged(recyclerView, i);
                    if (i == 0) {
                        SelectableTextViewModel.Companion.get((FragmentActivity) ChatListLogic.this.getInjectionAware().get(FragmentActivity.class, null)).b.setValue(Boolean.TRUE);
                        PlatformAbility.LIZIZ.getBullet().LJI(recyclerView, ChatListLogic.this.getSessionInfo(), ChatListLogic.this.findFirstVisibleAndLastVisibleMsgIndex());
                        if (IMFluencyTaskPoolExperimentV1.LIZ()) {
                            IMFluencyTaskPoolMgr.LIZ("chat_room");
                            IMFluencyTaskPoolMgr.LJ("chat_room");
                        }
                        IMFluencyTaskPoolMgr.LJI(0);
                        return;
                    }
                    if (IMFluencyTaskPoolExperimentV1.LIZ()) {
                        IMFluencyTaskPoolMgr.LIZJ();
                        IMFluencyTaskPoolMgr.LIZIZ("chat_room");
                    }
                    if (i != 1 || !z) {
                        return;
                    }
                    C1726180uub c1726180uub = ImConvPagePerfOpt1Exp.LIZ;
                    ImConvPagePerfOpt1Exp.LIZJ(4, ChatListLogic.this.getFragView(), true);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrolled(recyclerView, i, i2);
                    IMFluencyTaskPoolMgr.LJI(i2);
                    List<Long> list = ImDropMonitor.LIZ;
                    ImDropMonitor.LJFF(ActionType.CHAT_LIST_SCROLL_OBSERVE, new ALambdaS123S0201000_34(recyclerView, i2, ChatListLogic.this, 3), null);
                }
            });
        }
    }

    private final void loadAIPhotoTemplateData() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getConversationId());
        if (conversationLJII != null) {
            long conversationShortId = conversationLJII.getConversationShortId();
            int conversationType = conversationLJII.getConversationType();
            String conversationId = conversationLJII.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            C0MG7.LIZLLL(conversationType, conversationShortId, conversationId);
        }
    }

    private final void onOldLoaded() {
        if (getMDefaultLoadMorePageLimit() > 0 && getMDefaultLoadMorePageLimit() != this.mMessageModel.LJFF()) {
            this.mMessageModel.LJJII(getMDefaultLoadMorePageLimit());
            setMDefaultLoadMorePageLimit(0);
        }
        setMState(0);
    }

    private final void registerMessageSender() {
        ResendMessageViewModel resendMessageViewModel = (ResendMessageViewModel) C567460M7h.LIZ((Context) getInjectionAware().get(Context.class, null), ResendMessageViewModel.class);
        if (resendMessageViewModel == null) {
            return;
        }
        ((LiveData) resendMessageViewModel.a.getValue()).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C505370Jl6(new ALambdaS918S0100000_34(this, 176)));
    }

    @Override // X.InterfaceC1716020ueD
    public void clear() {
        if (getMState() == 1) {
            setMState(0);
        }
        this.mAdapterController.clear();
        if (IMClearMsgExp.LIZ()) {
            getChatListMessagePipelineHandler().LJII("clear");
        } else {
            this.mAdapterController.LIZ("clear", -1, null);
        }
    }

    public final Pair<Integer, Integer> findFirstVisibleAndLastVisibleMsgIndex() {
        int iFindFirstVisibleItemPositionInScreen;
        ListApi listApi = getListApi();
        int iFindLastVisibleItemPositionInScreen = 0;
        if (listApi != null) {
            iFindFirstVisibleItemPositionInScreen = listApi.findFirstVisibleItemPositionInScreen();
        } else {
            iFindFirstVisibleItemPositionInScreen = 0;
        }
        ListApi listApi2 = getListApi();
        if (listApi2 != null) {
            iFindLastVisibleItemPositionInScreen = listApi2.findLastVisibleItemPositionInScreen();
        }
        return new Pair<>(Integer.valueOf(this.mAdapterController.LIZJ(iFindFirstVisibleItemPositionInScreen)), Integer.valueOf(this.mAdapterController.LIZJ(iFindLastVisibleItemPositionInScreen)));
    }

    /* renamed from: getLastLightMsg, reason: collision with other method in class */
    public final void m860getLastLightMsg() {
        Message messageLJIILL;
        if (this.mAdapterController.LJIJI(AdapterController.TypeEnum.IN_MEMORY) > 0 && CommonExtKt.LJJIIJZLJL(this.mAdapterController.LJIILL(0, AdapterController.TypeEnum.IN_MEMORY)) && this.mAdapterController.LJIILL(0, AdapterController.TypeEnum.IN_MEMORY).isSelf()) {
            messageLJIILL = this.mAdapterController.LJIILL(0, AdapterController.TypeEnum.IN_MEMORY);
        } else {
            messageLJIILL = null;
        }
        setLastLightMsg(messageLJIILL);
    }

    public final Collection<InterfaceC1714660uc1> toReadOnlyCollection() {
        if (((Boolean) ImOnUpdateMsgCrashFix.LIZ.getValue()).booleanValue()) {
            AbstractSet<InterfaceC1714660uc1> mMessageListeners = getMMessageListeners();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mMessageListeners, 10));
            Iterator<InterfaceC1714660uc1> it = mMessageListeners.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            return arrayList;
        }
        return getMMessageListeners();
    }

    public final List<Message> updateCurrentPageAwemeMessage() {
        ChatLinearLayoutManager chatLinearLayoutManager;
        int iFindFirstVisibleItemPositionInScreen;
        int iFindLastVisibleItemPositionInScreen;
        ArrayList arrayList = new ArrayList();
        RecyclerView mRecyclerView = getMRecyclerView();
        RecyclerView.LayoutManager layoutManager = null;
        if (mRecyclerView != null) {
            layoutManager = mRecyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof ChatLinearLayoutManager) && (chatLinearLayoutManager = (ChatLinearLayoutManager) layoutManager) != null && (iFindFirstVisibleItemPositionInScreen = chatLinearLayoutManager.findFirstVisibleItemPositionInScreen()) <= (iFindLastVisibleItemPositionInScreen = chatLinearLayoutManager.findLastVisibleItemPositionInScreen())) {
            while (true) {
                Message messageLJII = this.mAdapterController.LJII(iFindFirstVisibleItemPositionInScreen);
                if (messageLJII != null) {
                    arrayList.add(messageLJII);
                }
                if (iFindFirstVisibleItemPositionInScreen == iFindLastVisibleItemPositionInScreen) {
                    break;
                }
                iFindFirstVisibleItemPositionInScreen++;
            }
        }
        return arrayList;
    }

    private final void initPushTextManager() {
        if (this.sessionInfo.isSingleChat() && !ConversationExtKt.LLJJJ(this.sessionInfo)) {
            this.textPushGuideManager = new C1747320vSh(this.mAdapterController, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), this.sessionInfo, new C1714960ucV(this), (Fragment) getInjectionAware().get(Fragment.class, null));
            Fragment fragment = (Fragment) getInjectionAware().get(Fragment.class, null);
            C1747320vSh c1747320vSh = this.textPushGuideManager;
            Intrinsics.checkNotNull(c1747320vSh);
            C1727070uw2.LIZ(fragment, "text_push_guide_manager", c1747320vSh);
        }
    }

    private final void injectMsgParams() {
        C1727070uw2.LIZ((Fragment) getInjectionAware().get(Fragment.class, null), "message_model", this.mMessageModel);
        InterfaceC1702290uI4 interfaceC1702290uI4 = new InterfaceC1702290uI4() { // from class: X.0ucK
            @Override // X.InterfaceC1702290uI4
            public final InterfaceC1702720uIl LIZ() {
                return this.LIZ.mentionCallback;
            }

            @Override // X.InterfaceC1702290uI4
            public final boolean LIZIZ() {
                return this.LIZ.getHasMessageMySelfSendAfterJudge();
            }

            @Override // X.InterfaceC1702290uI4
            public final boolean LIZJ() {
                return this.LIZ.isViewValid;
            }

            @Override // X.InterfaceC1702290uI4
            public final boolean LJ() {
                return this.LIZ.getHasMessageMySelfSend();
            }

            @Override // X.InterfaceC1702290uI4
            public final String LJFF() {
                return this.LIZ.getOtherLastMsgId();
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [X.0uNL] */
            @Override // X.InterfaceC1702290uI4
            public final RunnableC1705560uNL LIZLLL(final Message message) {
                final ChatListLogic chatListLogic = this.LIZ;
                return new Runnable() { // from class: X.0uNL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        chatListLogic.resendMessage(message);
                    }
                };
            }
        };
        C1727070uw2.LIZ((Fragment) getInjectionAware().get(Fragment.class, null), "message_handle_compatible", interfaceC1702290uI4);
        InjectionAware injectionAware = getInjectionAware();
        Intrinsics.checkNotNull(injectionAware, "null cannot be cast to non-null type com.ss.android.ugc.aweme.rips.InjectionProvider");
        ((InterfaceC1866910yZa) injectionAware).LIZLLL(InterfaceC1702290uI4.class, interfaceC1702290uI4, null);
        InjectionAware injectionAware2 = getInjectionAware();
        Intrinsics.checkNotNull(injectionAware2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.rips.InjectionProvider");
        ((InterfaceC1866910yZa) injectionAware2).LIZLLL(InterfaceC581000Mjn.class, getDelegate(), null);
        InjectionAware injectionAware3 = getInjectionAware();
        Intrinsics.checkNotNull(injectionAware3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.rips.InjectionProvider");
        ((InterfaceC1866910yZa) injectionAware3).LIZLLL(AbstractC1714740uc9.class, getMMessageModel(), null);
        C1727070uw2.LIZ((Fragment) getInjectionAware().get(Fragment.class, null), "long_click_data_provider", new C0MLN() { // from class: X.0uV5
            @Override // X.C0MLN
            public final void refresh() {
                this.LIZ.refresh();
            }

            @Override // X.C0MLN
            public final void LIZ() {
                GroupAtApi groupAtApi = this.LIZ.getGroupAtApi();
                if (groupAtApi != null) {
                    groupAtApi.show(0);
                }
            }

            @Override // X.C0MLN
            public final int[] getInputViewLocation() {
                int[] inputViewLocation;
                int[] inputViewLocation2;
                if (ImInputDrawerExp.LIZ(Integer.valueOf(this.LIZ.getSessionInfo().getChatType()))) {
                    InputDrawerApi drawerApi = this.LIZ.getDrawerApi();
                    if (drawerApi == null || (inputViewLocation2 = drawerApi.getInputViewLocation()) == null) {
                        return new int[]{0, 0};
                    }
                    return inputViewLocation2;
                }
                InputApi inputApi = this.LIZ.getInputApi();
                if (inputApi != null && (inputViewLocation = inputApi.getInputViewLocation()) != null) {
                    return inputViewLocation;
                }
                return new int[]{0, 0};
            }

            @Override // X.C0MLN
            public final void LIZIZ(final Message msg) {
                long jCurrentTimeMillis;
                Intrinsics.checkNotNullParameter(msg, "msg");
                MessageEditManager.l.getClass();
                if (msg.getEditCount() >= ImAbMessageModifyConditionSettings.LIZ().LIZ()) {
                    if (EditMessageOptSettings.LIZ()) {
                        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113e94, String.valueOf(ImAbMessageModifyConditionSettings.LIZ().LIZ()));
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), string, 0, 12);
                        return;
                    } else {
                        Context contextLIZJ = C1740710vI2.LIZJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("消息最多编辑");
                        sb.append(ImAbMessageModifyConditionSettings.LIZ().LIZ());
                        sb.append((char) 27425);
                        C1745020vOz.LJIIIIZZ(contextLIZJ, StringBuilderCache.release(sb), 0, 12);
                        return;
                    }
                }
                Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
                if (lLIZIZ != null) {
                    jCurrentTimeMillis = System.currentTimeMillis() + lLIZIZ.longValue();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                if (jCurrentTimeMillis - msg.getCreatedAt() >= ImAbMessageModifyConditionSettings.LIZ().LIZLLL()) {
                    int iLIZLLL = (int) (((ImAbMessageModifyConditionSettings.LIZ().LIZLLL() / 3600) / 1000) + 0.5d);
                    if (EditMessageOptSettings.LIZ()) {
                        String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113e95, String.valueOf(iLIZLLL));
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), string2, 0, 12);
                        return;
                    } else {
                        Context contextLIZJ2 = C1740710vI2.LIZJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("消息发出已超过");
                        sb2.append(iLIZLLL);
                        sb2.append("小时, 不能被编辑");
                        C1745020vOz.LJIIIIZZ(contextLIZJ2, StringBuilderCache.release(sb2), 0, 12);
                        return;
                    }
                }
                if (!C576840Md5.LIZJ((Context) this.LIZ.getInjectionAware().get(Context.class, null), C1723450uqC.LIZ().LJII(msg.getConversationId()))) {
                    return;
                }
                this.LIZ._messageOperation.setValue(new C20967083e(msg, 2));
                MessageEditManager msgEditApi = this.LIZ.getMsgEditApi();
                if (msgEditApi != null) {
                    msgEditApi.LJIIIZ(msg, true, null);
                }
                Handler mMainHandler = this.LIZ.getMMainHandler();
                final ChatListLogic chatListLogic = this.LIZ;
                mMainHandler.postDelayed(new Runnable() { // from class: X.0uV6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        chatListLogic.jumpToSpecifiedMsg(msg.getOrderIndex(), 0, false, null);
                    }
                }, 300L);
            }

            @Override // X.C0MLN
            public final void LIZJ(Message msg, boolean z) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                MessageEditManager msgEditApi = this.LIZ.getMsgEditApi();
                if (msgEditApi != null) {
                    msgEditApi.LIZ();
                }
                if (ImInputDrawerExp.LIZ(Integer.valueOf(this.LIZ.getSessionInfo().getChatType()))) {
                    this.LIZ._messageOperation.setValue(new C20967083e(msg, 1));
                    if (z) {
                        RefMsgApi refApi = this.LIZ.getRefApi();
                        if (refApi != null) {
                            refApi.onReferenceMsg(msg, "", null, null);
                        }
                    } else {
                        RefMsgApi refApi2 = this.LIZ.getRefApi();
                        if (refApi2 != null) {
                            refApi2.onReferenceMsg(msg, null);
                        }
                    }
                } else if (z) {
                    InputApi inputApi = this.LIZ.getInputApi();
                    if (inputApi != null) {
                        inputApi.onReferenceMsg(msg, "", null);
                    }
                } else {
                    InputApi inputApi2 = this.LIZ.getInputApi();
                    if (inputApi2 != null) {
                        inputApi2.onReferenceMsg(msg, null);
                    }
                }
                RecyclerView mRecyclerView = this.LIZ.getMRecyclerView();
                if (mRecyclerView != null) {
                    mRecyclerView.scrollBy(0, UserPublishActiveness.INVALID_VALUE);
                }
            }
        });
    }

    public final void loadInitialMessagesIfHasData() {
        if (C196700iY.LIZ == 1 && this.mFirstResume) {
            mobIfHasData();
            C1716000ueB c1716000ueB = this.messageLoadPresenter;
            if (c1716000ueB.e > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mTargetMsgIndex > 0, is ");
                sb.append(c1716000ueB.e);
                IMLog.i("ChatListLogic preload data", StringBuilderCache.release(sb));
                return;
            }
            if (c1716000ueB.c.LIZJ().isEmpty()) {
                IMLog.i("ChatListLogic preload data", "mMessageHandle == null");
            } else {
                IMLog.i("ChatListLogic preload data", "preload success");
                c1716000ueB.LIZJ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void observerDataAfterBootFinish() {
        setMessageAwemeUpdateListener((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 18));
        AwemePreloadHandler mAwemePreloadHandler = getMAwemePreloadHandler();
        if (mAwemePreloadHandler != null) {
            mAwemePreloadHandler.LJIIIIZZ = new InterfaceC1715230ucw() { // from class: X.0ucT
                @Override // X.InterfaceC1715230ucw
                public final List<Message> LIZ() {
                    return this.LIZ.updateCurrentPageAwemeMessage();
                }
            };
        }
        PanelApi panelApi = getPanelApi();
        if (panelApi != null) {
            panelApi.addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0ucb
                @Override // X.InterfaceC1734660v8H
                public final /* synthetic */ void resetToTextPanel() {
                }

                @Override // X.InterfaceC1734660v8H
                public final void onPanelChange(int i, View view) {
                    boolean z;
                    InterfaceC1745940vQT mLiveStateManager = this.a.getMLiveStateManager();
                    if (mLiveStateManager != null) {
                        if (i != -1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        mLiveStateManager.LIZ(z);
                    }
                }
            });
        }
        registerMessageSender();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = getChatRoomStateServiceLogic();
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(new AObjectS157S0100000_19(this, 63));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        this.isViewValid = true;
        C1714860ucL mAwemeSafetyRefresher = getMAwemeSafetyRefresher();
        if (mAwemeSafetyRefresher != null) {
            mAwemeSafetyRefresher.d = true;
            mAwemeSafetyRefresher.LIZ();
        }
        this.mMessageModel.LJJ();
        this.mMessageModel.LJJIFFI();
        if (this.isOldLife) {
            AdapterController<Message> adapterController = this.mAdapterController;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getSimpleName());
            sb.append("_onResume");
            adapterController.LIZ(StringBuilderCache.release(sb), -1, null);
            this.isOldLife = false;
        }
        EventBusWrapper.register(this);
        InterfaceC1714880ucN interfaceC1714880ucN = this.dspMusicStateManager;
        if (interfaceC1714880ucN != null) {
            interfaceC1714880ucN.onResume();
        }
        final ChatLinearLayoutManager chatLinearLayoutManager = (ChatLinearLayoutManager) getInjectionAware().get(ChatLinearLayoutManager.class, null);
        if (!this.mFirstResume) {
            this.mMainHandler.postDelayed(new Runnable() { // from class: X.0uNK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int size;
                    int iFindFirstVisibleItemPositionInScreen = chatLinearLayoutManager.findFirstVisibleItemPositionInScreen();
                    int iFindLastVisibleItemPositionInScreen = chatLinearLayoutManager.findLastVisibleItemPositionInScreen();
                    List<Message> listLJIILLIIL = this.getMAdapterController().LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY);
                    String conversationId = this.getConversationId();
                    Map<String, C1705260uMr> map = C1705250uMq.LIZ;
                    Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                    int size2 = 0;
                    if (listLJIILLIIL != null) {
                        try {
                            if (!listLJIILLIIL.isEmpty()) {
                                int size3 = (listLJIILLIIL.size() - 1) - iFindFirstVisibleItemPositionInScreen;
                                if (listLJIILLIIL != null) {
                                    size = listLJIILLIIL.size();
                                } else {
                                    size = 0;
                                }
                                int i = (size - 1) - iFindLastVisibleItemPositionInScreen;
                                if (size3 >= 0 && i >= 0 && size3 < listLJIILLIIL.size() && i < listLJIILLIIL.size()) {
                                    ArrayList arrayList = new ArrayList(listLJIILLIIL.subList(i, size3 + 1));
                                    if (!arrayList.isEmpty()) {
                                        ImTask.callInBackground("IMChatManager_mobExposeItem", new ACallableS19S1100000_34(arrayList, conversationId, 6));
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.ut.imc20", "mexp3it", "java/lang/Throwable", ProfileManager.VERSION);
                            IMLog.e("IM_CHAT_MANAGER", th);
                        }
                    }
                    if (ImAddCardShowAndClickMobSettings.LIZ()) {
                        C1705300uMv c1705300uMvLIZ = C1710760uVj.LIZ((Context) this.getInjectionAware().get(Context.class, null));
                        int iFindFirstVisibleItemPositionInScreen2 = chatLinearLayoutManager.findFirstVisibleItemPositionInScreen();
                        int iFindLastVisibleItemPositionInScreen2 = chatLinearLayoutManager.findLastVisibleItemPositionInScreen();
                        List<Message> listLJIILLIIL2 = this.getMAdapterController().LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY);
                        String conversationId2 = this.getConversationId();
                        Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
                        if (listLJIILLIIL2 != null) {
                            try {
                                if (!listLJIILLIIL2.isEmpty()) {
                                    int size4 = (listLJIILLIIL2.size() - 1) - iFindFirstVisibleItemPositionInScreen2;
                                    if (listLJIILLIIL2 != null) {
                                        size2 = listLJIILLIIL2.size();
                                    }
                                    int i2 = (size2 - 1) - iFindLastVisibleItemPositionInScreen2;
                                    if (size4 >= 0 && i2 >= 0 && size4 < listLJIILLIIL2.size() && i2 < listLJIILLIIL2.size()) {
                                        ArrayList arrayList2 = new ArrayList(listLJIILLIIL2.subList(i2, size4 + 1));
                                        if (!arrayList2.isEmpty()) {
                                            ImTask.callInBackground("IMChatManager_mobExposeItem", new ACallableS30S1200000_34(arrayList2, c1705300uMvLIZ, conversationId2, 4));
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.cha.msgcell.ut.IMMsgCardShowExposureManager", "mexp3it", "java/lang/Throwable", ProfileManager.VERSION);
                                IMLog.e("IMMsgCardShowExposureManager", th2);
                            }
                        }
                    }
                }
            }, 1000L);
        }
        loadInitialMessagesIfHasData();
        this.mFirstResume = false;
        markReadDmLike(getConversationId());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public boolean showBulletCardForMedical() {
        RecyclerView.LayoutManager layoutManager;
        ChatLinearLayoutManager chatLinearLayoutManager;
        BaseContent baseContentLIZ;
        RecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null) {
            layoutManager = mRecyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof ChatLinearLayoutManager) {
            chatLinearLayoutManager = (ChatLinearLayoutManager) layoutManager;
        } else {
            chatLinearLayoutManager = null;
        }
        if (chatLinearLayoutManager == null) {
            return false;
        }
        int iFindFirstVisibleItemPositionInScreen = chatLinearLayoutManager.findFirstVisibleItemPositionInScreen();
        int iFindLastVisibleItemPositionInScreen = chatLinearLayoutManager.findLastVisibleItemPositionInScreen();
        if (iFindFirstVisibleItemPositionInScreen > iFindLastVisibleItemPositionInScreen) {
            return true;
        }
        while (true) {
            Message messageLJII = this.mAdapterController.LJII(iFindFirstVisibleItemPositionInScreen);
            if (messageLJII != null) {
                Object contentObj = messageLJII.getContentObj();
                if (!(contentObj instanceof BaseContent) || (baseContentLIZ = (BaseContent) contentObj) == null) {
                    baseContentLIZ = C576640Mcl.LIZ(messageLJII);
                }
                if (baseContentLIZ.getType() == 1102000) {
                    return false;
                }
            }
            if (iFindFirstVisibleItemPositionInScreen != iFindLastVisibleItemPositionInScreen) {
                iFindFirstVisibleItemPositionInScreen++;
            } else {
                return true;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ec, code lost:
    
        r2 = "";
        r4 = "";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void buildBizMessageMobParams() {
        /*
            r8 = this;
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r8.getConversationId()
            com.bytedance.im.core.model.Conversation r7 = r1.LJII(r0)
            r2 = 0
            if (r7 == 0) goto Lef
            java.util.Map r1 = r7.getLocalKV()
            if (r1 == 0) goto Lef
            java.lang.String r0 = "enterpriseUID"
            java.lang.Object r3 = r1.get(r0)
            java.lang.String r3 = (java.lang.String) r3
        L1d:
            java.util.Map r1 = r7.getLocalKV()
            if (r1 == 0) goto L2b
            java.lang.String r0 = "customerUID"
            java.lang.Object r2 = r1.get(r0)
            java.lang.String r2 = (java.lang.String) r2
        L2b:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto Le7
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto Le7
            com.ss.android.ugc.aweme.im.service.model.IMUser$Companion r1 = com.ss.android.ugc.aweme.im.service.model.IMUser.Companion
            com.ss.android.ugc.aweme.profile.model.User r0 = X.C0FQE.LIZIZ()
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r1.fromUser(r0)
            java.lang.String r0 = r0.getUid()
            boolean r0 = android.text.TextUtils.equals(r2, r0)
            if (r0 == 0) goto Le7
            java.util.List r6 = r8.getMessageList()
            int r4 = r6.size()
            r2 = 0
        L54:
            java.lang.String r3 = ""
            if (r2 >= r4) goto Lec
            java.lang.Object r5 = r6.get(r2)
            com.bytedance.im.core.model.Message r5 = (com.bytedance.im.core.model.Message) r5
            r0 = 20
            if (r2 > r0) goto Lec
            boolean r0 = r5.isSelf()
            if (r0 != 0) goto Le8
            java.util.List r1 = com.ss.android.ugc.aweme.im.abtest.BizMessageMobListSetting.LIZ()
            int r0 = r5.getMsgType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto Le8
            long r0 = r5.getMsgId()
            java.lang.String r2 = java.lang.String.valueOf(r0)
            java.util.Map r1 = r5.getExt()
            java.lang.String r0 = "a:saiyan_im_send_method"
            java.lang.Object r4 = r1.get(r0)
            java.lang.String r4 = (java.lang.String) r4
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto La9
            java.util.Map r1 = r5.getExt()
            java.lang.String r0 = "a:access"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = "aweme_openapi"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto La9
            r4 = r1
        La9:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto Lc4
            java.util.Map r1 = r5.getExt()
            java.lang.String r0 = "a:biz"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = "leads_cs_life_app"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto Lc4
            r4 = r1
        Lc4:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto Lcc
            java.lang.String r4 = "unKnown"
        Lcc:
            if (r7 == 0) goto Le7
            java.util.Map r1 = r7.getLocalKV()
            if (r1 == 0) goto Ldc
            if (r4 == 0) goto Ld7
            r3 = r4
        Ld7:
            java.lang.String r0 = "last_business_message_id_send_method"
            r1.put(r0, r3)
        Ldc:
            java.util.Map r1 = r7.getLocalKV()
            if (r1 == 0) goto Le7
            java.lang.String r0 = "last_business_message_id"
            r1.put(r0, r2)
        Le7:
            return
        Le8:
            int r2 = r2 + 1
            goto L54
        Lec:
            r2 = r3
            r4 = r3
            goto Lcc
        Lef:
            r3 = r2
            if (r7 == 0) goto L2b
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic.buildBizMessageMobParams():void");
    }

    public final boolean canSendLightNewMsg() {
        long jLongValue;
        Long lLIZIZ = ((C1735130v92) ImResourceSetting.LIZIZ.getValue()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        String lightResUrl = "";
        int i = 0;
        for (Object obj : this.mAdapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Message message = (Message) obj;
            if (message.isSelf() && message.getMsgType() == 5 && DateUtils.isSameDay(message.getCreatedAt())) {
                BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                if (baseContentLIZ instanceof EmojiContent) {
                    EmojiContent emojiContent = (EmojiContent) baseContentLIZ;
                    if (emojiContent.getType() == 506) {
                        if (TextUtils.isEmpty(lightResUrl)) {
                            jLongValue--;
                            lightResUrl = emojiContent.getLightResUrl();
                            if (lightResUrl == null) {
                                lightResUrl = "";
                            }
                            if (TextUtils.isEmpty(lightResUrl)) {
                                return false;
                            }
                        } else {
                            if (!Intrinsics.areEqual(lightResUrl, emojiContent.getLightResUrl())) {
                                if (jLongValue <= 0) {
                                    return false;
                                }
                                return true;
                            }
                            jLongValue--;
                            if (jLongValue <= 0) {
                                return false;
                            }
                        }
                        i = i2;
                    }
                }
                if (jLongValue <= 0) {
                    return false;
                }
                return true;
            }
            if (jLongValue <= 0) {
                return false;
            }
            return true;
        }
        if (jLongValue <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void doLogicAfterFirstFrame() {
        String cid = getConversationId();
        Intrinsics.checkNotNullParameter(cid, "cid");
        C1731680v3T.LJ(cid).LJ = false;
        C1708540uS9 delegate = getDelegate();
        delegate.LIZIZ();
        EventBusWrapper.register(delegate);
        this.dspMusicStateManager.onCreate();
        this.dspMusicStateManager.onResume();
        ((HashMap) RefMsgNameOptHelper.LIZ.getValue()).clear();
        loadAIPhotoTemplateData();
        MessageEditManager msgEditApi = getMsgEditApi();
        if (msgEditApi != null) {
            msgEditApi.LIZIZ(this.mMessageModel);
        }
        this.hasUnreadMsg = hasUnreadMsg();
        C1714860ucL mAwemeSafetyRefresher = getMAwemeSafetyRefresher();
        if (mAwemeSafetyRefresher != null) {
            ((ListApi) mAwemeSafetyRefresher.b.getValue(mAwemeSafetyRefresher, C1714860ucL.h[0])).addOnScrollListener(new ASListenerS23S0100000_34(mAwemeSafetyRefresher, 3));
        }
        ReadStateMarkStrategy readStateMarkStrategy = ((C1711050uWC) C1705470uNC.LIZ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null)).f.getValue()).LIZIZ;
        if (readStateMarkStrategy != null && ImEnterChatMarkReadDelayExp.LIZ()) {
            if (((Boolean) ImEnterChatMarkReadDelayExp.LIZJ.getValue()).booleanValue()) {
                readStateMarkStrategy.post((Runnable) readStateMarkStrategy.u.getValue());
            } else {
                if (!((Boolean) ImEnterChatMarkReadDelayExp.LIZLLL.getValue()).booleanValue()) {
                    return;
                }
                readStateMarkStrategy.postDelayed((Runnable) readStateMarkStrategy.u.getValue(), 2000L);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [X.0ucj] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatListLogic.class, "pushBannerApi", "getPushBannerApi()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/topbar/pushbanner/tabview/PushBannerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChatListLogic.class, "msgEditServiceLogic", "getMsgEditServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/MsgEditServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChatListLogic.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ChatListLogic.class, "offlineNotificationServiceLogic", "getOfflineNotificationServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/OfflineNotificationServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ChatListLogic.class, "groupChatAILoadingService", "getGroupChatAILoadingService()Lcom/ss/android/ugc/aweme/im/business/chat/msgcell/vh/ai/loading/GroupChatAILoadingService;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ChatListLogic.class, "threadInfoServiceLogic", "getThreadInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/ThreadInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ChatListLogic.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ChatListLogic.class, "mentionApi", "getMentionApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/MentionServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ChatListLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(ChatListLogic.class, "emojiWidgetApi", "getEmojiWidgetApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/entrances/EmojiWidgetApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(ChatListLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(ChatListLogic.class, "titleApi", "getTitleApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(ChatListLogic.class, "listApi", "getListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(ChatListLogic.class, "refApi", "getRefApi()Lcom/ss/android/ugc/aweme/im/business/refmsgpage/RefMsgApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(ChatListLogic.class, "editingMsgApi", "getEditingMsgApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/EditingMsgApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(ChatListLogic.class, "pushLoadLogic", "getPushLoadLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/push/loading/PushLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(ChatListLogic.class, "singChatAtApi", "getSingChatAtApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/at/ISingleChatAtApi;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(ChatListLogic.class, "groupAtApi", "getGroupAtApi()Lcom/ss/android/ugc/aweme/im/group/api/rips/GroupAtApi;", 0);
        Reflection.property1(propertyReference1Impl18);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18};
        Companion = new Object() { // from class: X.0ucj
        };
        TAG = "ChatListLogic";
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onCreateOpt() {
        MessageReadStatusModel messageReadStatusModelLJJIJIL;
        ILiveStateManagerService iLiveStateManagerServiceLIZIZ;
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chatListLogic onCreate conversationId:");
        sb.append(getConversationId());
        sb.append(" opt ");
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C440501gm.LIZ();
        ImPerfMonitor.LJIILIIL(getConversationId());
        this.mAdapterController.clear();
        C01N3 c01n3 = ImAbReadSendStatusOptExperiment.LIZ;
        System.currentTimeMillis();
        IMessageListService iMessageListServiceLJI = C1754270vdu.LJI();
        if (iMessageListServiceLJI != null) {
            messageReadStatusModelLJJIJIL = iMessageListServiceLJI.LJJIJIL((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null), this.sessionInfo.getConversationId());
        } else {
            messageReadStatusModelLJJIJIL = null;
        }
        C1705470uNC.LIZ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null)).cl1(this.sessionInfo, this.mMessageModel, this.mAdapterController, this, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), messageReadStatusModelLJJIJIL);
        C505180Jkn.LIZJ();
        C1705530uNI c1705530uNILIZ = C1705490uNE.LIZ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null));
        AdapterController<Message> controller = this.mAdapterController;
        c1705530uNILIZ.getClass();
        Intrinsics.checkNotNullParameter(controller, "controller");
        c1705530uNILIZ.a = controller;
        addCallback(c1705530uNILIZ);
        C572130MPg c572130MPg = this.textOnceViewManager;
        if (c572130MPg != null) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            c572130MPg.e = lifecycleOwner;
            Lifecycle lifecycle = lifecycleOwner.getLifecycle();
            if (lifecycle != null) {
                lifecycle.addObserver(c572130MPg);
            }
            C1727070uw2.LIZ((Fragment) getInjectionAware().get(Fragment.class, null), "text_once_view_manager", c572130MPg);
        }
        C582190Mli foldMsgViewModel = getFoldMsgViewModel();
        if (foldMsgViewModel != null) {
            foldMsgViewModel.d = this;
            ListLogicApi listLogicApi = foldMsgViewModel.d;
            if (listLogicApi != null) {
                listLogicApi.registerMessageListener(foldMsgViewModel.e, false);
            }
        }
        this.mMessageModel.LJIJI(this.messageLoadPresenter);
        this.mMessageModel.LJIJJ();
        initPushTextManager();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILiveStateManagerService.class, false);
        if (serviceFromMap != null) {
            iLiveStateManagerServiceLIZIZ = (ILiveStateManagerService) serviceFromMap;
        } else {
            iLiveStateManagerServiceLIZIZ = LiveStateManagerServiceImpl.LIZIZ();
        }
        setMLiveStateManager(iLiveStateManagerServiceLIZIZ.LIZ(getMRecyclerView(), (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), AFLambdaS332S0000000_34.get$arr$(317), getConversationId()));
        Fragment fragment = (Fragment) getInjectionAware().get(Fragment.class, null);
        InterfaceC1745940vQT mLiveStateManager = getMLiveStateManager();
        Intrinsics.checkNotNull(mLiveStateManager);
        C1727070uw2.LIZ(fragment, "live_state_manager", mLiveStateManager);
        setStoryChangeViewManager(new C582130Mlc(this.sessionInfo.getChatRoomId(), (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null)));
        C582130Mlc storyChangeViewManager = getStoryChangeViewManager();
        if (storyChangeViewManager != null) {
            C1727070uw2.LIZ((Fragment) getInjectionAware().get(Fragment.class, null), "story_change_view_manager", storyChangeViewManager);
        }
        if (C196700iY.LIZ != 1) {
            mobIfHasData();
        }
        loadInitialMessages();
        if (ABImAwemeReplyEmojiExp.LIZ().LIZLLL() == 2 && !getEnableFeedCardEmojiAll()) {
            getEmojiListViewModel().dl1(this, this.sessionInfo);
        }
        initRecyclerViewListener();
        C1708540uS9 delegate = getDelegate();
        delegate.f = getMRecyclerView();
        C1727070uw2.LIZ(delegate.b, "multi_choose_click", delegate);
        EventBusWrapper.register(delegate);
        addNoticeInterceptor();
        observeRefreshLiveData();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        boolean z;
        String str;
        AbstractSet<InterfaceC1714660uc1> mMessageListeners;
        super.onDestroy();
        C1726180uub c1726180uub = ImConvPagePerfOpt1Exp.LIZ;
        View fragView = getFragView();
        if (this.sessionInfo.getLoadingByFragmentInFullScreen() && !this.sessionInfo.isInPadMode()) {
            z = true;
        } else {
            z = false;
        }
        ImConvPagePerfOpt1Exp.LIZJ(0, fragView, z);
        List<Message> messageList = getMessageList();
        Intrinsics.checkNotNull(messageList, "null cannot be cast to non-null type kotlin.collections.MutableList<com.bytedance.im.core.model.Message>");
        List messages = TypeIntrinsics.asMutableList(messageList);
        SessionInfo sessionInfo = this.sessionInfo;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (sessionInfo.isSingleChat()) {
            Iterator it = messages.iterator();
            while (it.hasNext()) {
                TextOnceViewHelper.LIZIZ((Message) it.next(), true, sessionInfo);
            }
        }
        Map<String, Boolean> map = ImSceneSayHelloHelper.LIZ;
        ImSceneSayHelloHelper.LIZLLL(this.sessionInfo, messages, true, true);
        this.isViewValid = false;
        this.mMessageModel.LJJIIJZLJL();
        MsgCardCheckAndUpdateHelper msgCardCheckAndUpdateHelper = this.mAwemeCoverPreloadHandler;
        if (msgCardCheckAndUpdateHelper != null) {
            ((CompositeDisposable) msgCardCheckAndUpdateHelper.LIZJ.getValue()).clear();
            QmiHandler.removeCallbacks2((Handler) msgCardCheckAndUpdateHelper.LIZLLL.getValue(), msgCardCheckAndUpdateHelper.LJFF);
        }
        AwemePreloadHandler mAwemePreloadHandler = getMAwemePreloadHandler();
        if (mAwemePreloadHandler != null) {
            mAwemePreloadHandler.destroy();
        }
        C1714860ucL mAwemeSafetyRefresher = getMAwemeSafetyRefresher();
        if (mAwemeSafetyRefresher != null) {
            mAwemeSafetyRefresher.d = false;
            C580930Mjg.LIZ(mAwemeSafetyRefresher.g);
        }
        this.scrollToBottomListenerSet.clear();
        EventBusWrapper.unregister(this);
        C1722030unu.LIZIZ(getConversationId(), false);
        InterfaceC1714880ucN interfaceC1714880ucN = this.dspMusicStateManager;
        if (interfaceC1714880ucN != null) {
            interfaceC1714880ucN.onDestroy();
        }
        int size = ((ArrayList) this.messageShowMonitor.LIZ).size();
        if (size == 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C1866710yZG.LJFF("receive_message_show", MapsKt__MapsKt.mapOf(TuplesKt.to("success", str), TuplesKt.to("miss_size", String.valueOf(size))));
        AbstractC1714740uc9 abstractC1714740uc9 = this.mMessageModel;
        if (abstractC1714740uc9 != null) {
            abstractC1714740uc9.LJIJ();
        }
        C1708540uS9 delegate = getDelegate();
        delegate.LIZ();
        EventBusWrapper.unregister(delegate);
        C1715010uca.LIZ.evictAll();
        if (ABImAwemeReplyEmojiExp.LIZJ()) {
            AwemeReplyEmojiListViewModel emojiListViewModel = getEmojiListViewModel();
            LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
            emojiListViewModel.getClass();
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            emojiListViewModel.c.clear();
            emojiListViewModel.bl1().removeObservers(lifecycleOwner);
            emojiListViewModel.bl1().setValue(null);
            if (((Boolean) emojiListViewModel.d.getValue()).booleanValue()) {
                ((Set) emojiListViewModel.f.getValue()).clear();
                ((Set) emojiListViewModel.g.getValue()).clear();
            }
        }
        C582190Mli foldMsgViewModel = getFoldMsgViewModel();
        if (foldMsgViewModel != null) {
            IMLog2.LJIIJ(IMModuleTag.FOLD_MSG, "clearCache", null);
            foldMsgViewModel.a.clear();
            ListLogicApi listLogicApi = foldMsgViewModel.d;
            if (listLogicApi != null) {
                listLogicApi.unregisterMessageListener(foldMsgViewModel.e);
            }
            foldMsgViewModel.d = null;
            foldMsgViewModel.f = 0;
            foldMsgViewModel.c = null;
        }
        if ((getSupportThread() || ImFixLeakSetting.LIZ()) && (mMessageListeners = getMMessageListeners()) != null) {
            mMessageListeners.clear();
        }
        PlatformAbility.LIZIZ.getAwemeFund().LJFF();
        String cid = getConversationId();
        Intrinsics.checkNotNullParameter(cid, "cid");
        SystemNoticeMobHelper.LIZ.remove(cid);
        C1731680v3T.LIZIZ(getConversationId(), false);
        getChatListMessagePipelineHandler().getClass();
        if (((Boolean) ABIMAudioUnreadFixSetting.LIZ.getValue()).booleanValue()) {
            C778890UaC.LIZ.clear();
        }
        if (((Boolean) ABIMAddAIEntranceSetting.LIZ.getValue()).booleanValue()) {
            ((ArrayList) C1722940upN.LIZ).clear();
        }
        ((ArrayList) C1717160ug3.LIZ).clear();
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chatListLogic onDestroy conversationId:");
        sb.append(getConversationId());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        MessageReadStatusModel messageReadStatusModelLJJIJIL;
        ILiveStateManagerService iLiveStateManagerServiceLIZIZ;
        super.onCreate();
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chatListLogic onCreate conversationId:");
        sb.append(getConversationId());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        MessageEditManager msgEditApi = getMsgEditApi();
        if (msgEditApi != null) {
            msgEditApi.LIZIZ(this.mMessageModel);
        }
        C440501gm.LIZ();
        ImPerfMonitor.LJIILIIL(getConversationId());
        this.mAdapterController.clear();
        this.mAdapterController.LJ(new InterfaceC1713580uaH() { // from class: X.0ucW
            @Override // X.InterfaceC1713580uaH
            public final void Vp0() {
                IMLog.e("GhostScroll", "onNewestMessageVisible");
            }

            @Override // X.InterfaceC1713580uaH
            public final void uD(Message message) {
                IMLog.e("GhostScroll", "onSelfNewestMessageVisible");
            }
        });
        this.hasUnreadMsg = hasUnreadMsg();
        C01N3 c01n3 = ImAbReadSendStatusOptExperiment.LIZ;
        System.currentTimeMillis();
        IMessageListService iMessageListServiceLJI = C1754270vdu.LJI();
        if (iMessageListServiceLJI != null) {
            messageReadStatusModelLJJIJIL = iMessageListServiceLJI.LJJIJIL((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null), this.sessionInfo.getConversationId());
        } else {
            messageReadStatusModelLJJIJIL = null;
        }
        C1705470uNC.LIZ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null)).cl1(this.sessionInfo, this.mMessageModel, this.mAdapterController, this, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), messageReadStatusModelLJJIJIL);
        C1705530uNI c1705530uNILIZ = C1705490uNE.LIZ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null));
        AdapterController<Message> controller = this.mAdapterController;
        c1705530uNILIZ.getClass();
        Intrinsics.checkNotNullParameter(controller, "controller");
        c1705530uNILIZ.a = controller;
        addCallback(c1705530uNILIZ);
        C572130MPg c572130MPg = this.textOnceViewManager;
        if (c572130MPg != null) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            c572130MPg.e = lifecycleOwner;
            Lifecycle lifecycle = lifecycleOwner.getLifecycle();
            if (lifecycle != null) {
                lifecycle.addObserver(c572130MPg);
            }
            C1727070uw2.LIZ((Fragment) getInjectionAware().get(Fragment.class, null), "text_once_view_manager", c572130MPg);
        }
        C582190Mli foldMsgViewModel = getFoldMsgViewModel();
        if (foldMsgViewModel != null) {
            foldMsgViewModel.d = this;
            ListLogicApi listLogicApi = foldMsgViewModel.d;
            if (listLogicApi != null) {
                listLogicApi.registerMessageListener(foldMsgViewModel.e, false);
            }
        }
        this.mMessageModel.LJIJI(this.messageLoadPresenter);
        this.mMessageModel.LJIJJ();
        initPushTextManager();
        if (C196700iY.LIZ != 1) {
            mobIfHasData();
        }
        loadInitialMessages();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILiveStateManagerService.class, false);
        if (serviceFromMap != null) {
            iLiveStateManagerServiceLIZIZ = (ILiveStateManagerService) serviceFromMap;
        } else {
            iLiveStateManagerServiceLIZIZ = LiveStateManagerServiceImpl.LIZIZ();
        }
        setMLiveStateManager(iLiveStateManagerServiceLIZIZ.LIZ(getMRecyclerView(), (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), AFLambdaS332S0000000_34.get$arr$(316), getConversationId()));
        Fragment fragment = (Fragment) getInjectionAware().get(Fragment.class, null);
        InterfaceC1745940vQT mLiveStateManager = getMLiveStateManager();
        Intrinsics.checkNotNull(mLiveStateManager);
        C1727070uw2.LIZ(fragment, "live_state_manager", mLiveStateManager);
        setStoryChangeViewManager(new C582130Mlc(this.sessionInfo.getChatRoomId(), (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null)));
        C582130Mlc storyChangeViewManager = getStoryChangeViewManager();
        if (storyChangeViewManager != null) {
            C1727070uw2.LIZ((Fragment) getInjectionAware().get(Fragment.class, null), "story_change_view_manager", storyChangeViewManager);
        }
        setMessageAwemeUpdateListener((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 19));
        AwemePreloadHandler mAwemePreloadHandler = getMAwemePreloadHandler();
        if (mAwemePreloadHandler != null) {
            mAwemePreloadHandler.LJIIIIZZ = new InterfaceC1715230ucw() { // from class: X.0ucU
                @Override // X.InterfaceC1715230ucw
                public final List<Message> LIZ() {
                    return this.LIZ.updateCurrentPageAwemeMessage();
                }
            };
        }
        if (getMAwemePreloadHandler() != null && AwemePreloadMemoryOptExperiment.LIZ().LIZ()) {
            C580930Mjg.LIZ(ComponentCallbacks2C1729540v01.c);
        }
        C1714860ucL mAwemeSafetyRefresher = getMAwemeSafetyRefresher();
        if (mAwemeSafetyRefresher != null) {
            ((ListApi) mAwemeSafetyRefresher.b.getValue(mAwemeSafetyRefresher, C1714860ucL.h[0])).addOnScrollListener(new ASListenerS23S0100000_34(mAwemeSafetyRefresher, 3));
        }
        PanelApi panelApi = getPanelApi();
        if (panelApi != null) {
            panelApi.addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0ucc
                @Override // X.InterfaceC1734660v8H
                public final /* synthetic */ void resetToTextPanel() {
                }

                @Override // X.InterfaceC1734660v8H
                public final void onPanelChange(int i, View view) {
                    boolean z;
                    InterfaceC1745940vQT mLiveStateManager2 = this.a.getMLiveStateManager();
                    if (mLiveStateManager2 != null) {
                        if (i != -1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        mLiveStateManager2.LIZ(z);
                    }
                }
            });
        }
        if (ABImAwemeReplyEmojiExp.LIZ().LIZLLL() == 2 && !getEnableFeedCardEmojiAll()) {
            getEmojiListViewModel().dl1(this, this.sessionInfo);
        }
        initRecyclerViewListener();
        registerMessageSender();
        C1708540uS9 delegate = getDelegate();
        delegate.f = getMRecyclerView();
        delegate.LIZIZ();
        C1727070uw2.LIZ(delegate.b, "multi_choose_click", delegate);
        EventBusWrapper.register(delegate);
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = getChatRoomStateServiceLogic();
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(new AObjectS157S0100000_19(this, 64));
        }
        String cid = getConversationId();
        Intrinsics.checkNotNullParameter(cid, "cid");
        C1731680v3T.LJ(cid).LJ = false;
        ((HashMap) RefMsgNameOptHelper.LIZ.getValue()).clear();
        this.dspMusicStateManager.onCreate();
        C505180Jkn.LIZJ();
        loadAIPhotoTemplateData();
        addNoticeInterceptor();
        observeRefreshLiveData();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onStop() {
        String str;
        super.onStop();
        clearSegmentMessageTips();
        this.mMessageModel.LJJIIJ();
        setMPhotoFailCount(getMPhotoFailCount() + C1737380vCf.p);
        setMPhotoFailCount(getMPhotoFailCount() + C1737340vCb.o);
        setMPhotoFailCount(getMPhotoFailCount() + C1744690vOS.q);
        setMAudioFailCount(getMAudioFailCount() + C1745000vOx.p);
        setMAudioFailCount(getMAudioFailCount() + C1744970vOu.p);
        setMVideoFailCount(getMVideoFailCount() + C1744700vOT.f3715t);
        C1737380vCf.p = 0;
        C1737340vCb.o = 0;
        C1744690vOS.q = 0;
        C1745000vOx.p = 0;
        C1744970vOu.p = 0;
        C1744700vOT.f3715t = 0;
        new C1854550yFe();
        String mSessionId = getMSessionId();
        mSessionId.toString();
        int mSendSuccessCount = getMSendSuccessCount();
        int mSendFailCount = getMSendFailCount();
        int mBigEmojiSendSuccessCount = getMBigEmojiSendSuccessCount();
        int mBigEmojiSendFailCount = getMBigEmojiSendFailCount();
        int mSelfEmojiSuccessCount = getMSelfEmojiSuccessCount();
        int mSelfEmojiFailCount = getMSelfEmojiFailCount();
        int mSearchGifSuccessCount = getMSearchGifSuccessCount();
        int mSearchGifFailCount = getMSearchGifFailCount();
        int mPhotoSuccessCount = getMPhotoSuccessCount();
        int mPhotoFailCount = getMPhotoFailCount();
        int mTextSuccessCount = getMTextSuccessCount();
        int mTexFailCount = getMTexFailCount();
        int mAudioSuccessCount = getMAudioSuccessCount();
        int mAudioFailCount = getMAudioFailCount();
        int mVideoSuccessCount = getMVideoSuccessCount();
        int mVideoFailCount = getMVideoFailCount();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(mSendSuccessCount + mSendFailCount);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(mSendFailCount);
        sb.append("]");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[");
        sb2.append(mBigEmojiSendSuccessCount + mBigEmojiSendFailCount);
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb2.append(mBigEmojiSendFailCount);
        sb2.append("]");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[");
        sb3.append(mSelfEmojiSuccessCount + mSelfEmojiFailCount);
        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb3.append(mSelfEmojiFailCount);
        sb3.append("]");
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[");
        sb4.append(mSearchGifSuccessCount + mSearchGifFailCount);
        sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb4.append(mSearchGifFailCount);
        sb4.append("]");
        String strRelease4 = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("[");
        sb5.append(mPhotoSuccessCount + mPhotoFailCount);
        sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb5.append(mPhotoFailCount);
        sb5.append("]");
        String strRelease5 = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("[");
        sb6.append(mTextSuccessCount + mTexFailCount);
        sb6.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb6.append(mTexFailCount);
        sb6.append("]");
        String strRelease6 = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("[");
        sb7.append(mAudioSuccessCount + mAudioFailCount);
        sb7.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb7.append(mAudioFailCount);
        sb7.append("]");
        String strRelease7 = StringBuilderCache.release(sb7);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("[");
        sb8.append(mVideoSuccessCount + mVideoFailCount);
        sb8.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb8.append(mVideoFailCount);
        sb8.append("]");
        String strRelease8 = StringBuilderCache.release(sb8);
        long jLJ = C1754620veT.LJ(mSessionId);
        HashMap map = new HashMap();
        map.put("send_message", strRelease);
        map.put("send_emoji", strRelease2);
        map.put("send_favorite_emoji", strRelease3);
        map.put("send_giphy", strRelease4);
        map.put("send_pic", strRelease5);
        map.put("send_text", strRelease6);
        map.put("send_audio", strRelease7);
        map.put("send_video", strRelease8);
        map.put("to_user_id", String.valueOf(jLJ));
        map.put("process_id", C1854550yFe.LJJIIZ(mSessionId));
        C1866710yZG.LJFF("chat_stats", map);
        String mSessionId2 = getMSessionId();
        mSessionId2.toString();
        if (isStranger()) {
            str = "stranger";
        } else {
            str = "no_stranger";
        }
        int mSendSuccessCount2 = getMSendSuccessCount();
        int mUnExpectSendFailCount = getMUnExpectSendFailCount();
        HashMap map2 = new HashMap();
        map2.put("event", "chat_stats");
        map2.put("label", "message");
        map2.put("success_cnt", String.valueOf(mSendSuccessCount2));
        map2.put("fail_cnt", String.valueOf(mUnExpectSendFailCount));
        map2.put("session_id", String.valueOf(C1754620veT.LJ(mSessionId2)));
        map2.put("source_type", str);
        setMSendSuccessCount(0);
        setMSendFailCount(0);
        setMUnExpectSendFailCount(0);
        setMBigEmojiSendFailCount(0);
        setMBigEmojiSendSuccessCount(0);
        setMSelfEmojiSuccessCount(0);
        setMSelfEmojiFailCount(0);
        setMSearchGifSuccessCount(0);
        setMSearchGifFailCount(0);
        setMPhotoSuccessCount(0);
        setMPhotoFailCount(0);
        setMTextSuccessCount(0);
        setMTexFailCount(0);
        setMAudioSuccessCount(0);
        setMAudioFailCount(0);
        setMVideoSuccessCount(0);
        setMVideoFailCount(0);
        this.isOldLife = true;
        InterfaceC1714880ucN interfaceC1714880ucN = this.dspMusicStateManager;
        if (interfaceC1714880ucN != null) {
            interfaceC1714880ucN.onStop();
        }
        if (getEnableFeedCardEmojiAll() || getEnableFeedCardEmojiShowIndexFix()) {
            AwemeReplyEmojiListViewModel emojiListViewModel = getEmojiListViewModel();
            SessionInfo sessionInfo = this.sessionInfo;
            emojiListViewModel.getClass();
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
            long jMax = Math.max(emojiListViewModel.i, emojiListViewModel.j);
            if (conversationLJII != null) {
                ConversationExtKt.LLLII(conversationLJII, "key_max_self_message_index", String.valueOf(jMax), true);
            }
        }
    }

    public final void setAsyncRefreshTaskCount(int i) {
        this.asyncRefreshTaskCount = i;
    }

    public final void setFirstHookMessageInMemory(Message message) {
        this.firstHookMessageInMemory = message;
    }

    public final void setFoldMsgViewModel(C582190Mli c582190Mli) {
        this.foldMsgViewModel = c582190Mli;
    }

    public final void setHasMessageMySelfSend(boolean z) {
        this.hasMessageMySelfSend = z;
    }

    public final void setHasUnreadMsg(boolean z) {
        this.hasUnreadMsg = z;
    }

    @Override // X.InterfaceC1716020ueD
    public void setLoadMoreMsgFrom(String str) {
        this.loadMoreMsgFrom = str;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void updateLongClickWindowState(boolean z) {
        setLongClickWindowsIsShowing(z);
    }

    private final int switchPosition(int i) {
        return this.mAdapterController.LIZJ(i);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public Message getMessageByItemPositionInAdapter(int i) {
        return this.mAdapterController.LJII(i);
    }

    public final void setMMessageModel(AbstractC1714740uc9 abstractC1714740uc9) {
        Intrinsics.checkNotNullParameter(abstractC1714740uc9, "<set-?>");
        this.mMessageModel = abstractC1714740uc9;
    }

    public final void setMessageLoadPresenter(C1716000ueB c1716000ueB) {
        Intrinsics.checkNotNullParameter(c1716000ueB, "<set-?>");
        this.messageLoadPresenter = c1716000ueB;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public int switchPositionInAdapter(int i) {
        return this.mAdapterController.switchPositionInAdapter(i);
    }

    private final void setDealingMessageForbiddenScroll(boolean z) {
        getChatListMessagePipelineHandler().LIZIZ.x1 = z;
    }

    private final void setHasMoreMessage(boolean z) {
        getChatListMessagePipelineHandler().LIZIZ.f10452X = z;
    }

    private final void setLastLightMsg(Message message) {
        getChatListMessagePipelineHandler().LIZIZ.Q = message;
    }

    private final void setLongClickWindowsIsShowing(boolean z) {
        getChatListMessagePipelineHandler().LIZIZ.v1 = z;
    }

    private final void setMAudioFailCount(int i) {
        getChatListMessagePipelineHandler().LIZIZ.T2 = i;
    }

    private final void setMAudioSuccessCount(int i) {
        getChatListMessagePipelineHandler().LIZIZ.P2 = i;
    }

    private final void setMAwemePreloadHandler(AwemePreloadHandler awemePreloadHandler) {
        getChatListMessagePipelineHandler().LIZIZ.U = awemePreloadHandler;
    }

    private final void setMBigEmojiSendFailCount(int i) {
        getChatListMessagePipelineHandler().LIZIZ.g2 = i;
    }

    private final void setMBigEmojiSendSuccessCount(int i) {
        getChatListMessagePipelineHandler().LIZIZ.b2 = i;
    }

    private final void setMDefaultLoadMorePageLimit(int i) {
        getChatListMessagePipelineHandler().LIZIZ.L = i;
    }

    private final void setMLiveStateManager(InterfaceC1745940vQT interfaceC1745940vQT) {
        getChatListMessagePipelineHandler().LIZIZ.T = interfaceC1745940vQT;
    }

    private final void setMPhotoFailCount(int i) {
        getChatListMessagePipelineHandler().LIZIZ.C2 = i;
    }

    private final void setMPhotoSuccessCount(int i) {
        getChatListMessagePipelineHandler().LIZIZ.y2 = i;
    }

    private final void setMSearchGifFailCount(int i) {
        getChatListMessagePipelineHandler().LIZIZ.x2 = i;
    }

    private final void setMSearchGifSuccessCount(int i) {
        getChatListMessagePipelineHandler().LIZIZ.v2 = i;
    }

    private final void setMSelfEmojiFailCount(int i) {
        getChatListMessagePipelineHandler().LIZIZ.u2 = i;
    }

    private final void setMSelfEmojiSuccessCount(int i) {
        getChatListMessagePipelineHandler().LIZIZ.p2 = i;
    }

    private final void setMSendFailCount(int i) {
        getChatListMessagePipelineHandler().LIZIZ.T1 = i;
    }

    private final void setMSendSuccessCount(int i) {
        getChatListMessagePipelineHandler().LIZIZ.P1 = i;
    }

    private final void setMState(int i) {
        getChatListMessagePipelineHandler().LIZIZ.M = i;
    }

    private final void setMTexFailCount(int i) {
        getChatListMessagePipelineHandler().LIZIZ.H2 = i;
    }

    private final void setMTextSuccessCount(int i) {
        getChatListMessagePipelineHandler().LIZIZ.G2 = i;
    }

    private final void setMUnExpectSendFailCount(int i) {
        getChatListMessagePipelineHandler().LIZIZ.V1 = i;
    }

    private final void setMUrgeInfoViewModel(UrgeInfoViewModel urgeInfoViewModel) {
        getChatListMessagePipelineHandler().LIZIZ.P = urgeInfoViewModel;
    }

    private final void setMVideoFailCount(int i) {
        getChatListMessagePipelineHandler().LIZIZ.o3 = i;
    }

    private final void setMVideoSuccessCount(int i) {
        getChatListMessagePipelineHandler().LIZIZ.V2 = i;
    }

    private final void setOtherLastMsgId(String str) {
        getChatListMessagePipelineHandler().LIZIZ.S = str;
    }

    private final void setStoryChangeViewManager(C582130Mlc c582130Mlc) {
        getChatListMessagePipelineHandler().LIZIZ.V = c582130Mlc;
    }

    public final void addCallback(InterfaceC1714450ubg callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        getMMessageAdapterCallback().add(callback);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void addMemoryMsgInterceptor(InterfaceC1709060uSz interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        getMemoryMsgInterceptors().add(interceptor);
    }

    @Subscribe
    public final void onDeleteMessage(C503600JiF event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getChatListMessagePipelineHandler().LJII("onDeleteMessage");
    }

    @Subscribe
    public void onEvent(C960640azr e) {
        Intrinsics.checkNotNullParameter(e, "e");
        setDealingMessageForbiddenScroll(e.LIZ);
    }

    @Subscribe
    public final void onMarkReadDmLikeEvent(C1715140ucn event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.i("DmHelper on dm like event");
        markReadDmLike(event.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void registerScrollToBottomListener(InterfaceC1715160ucp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.scrollToBottomListenerSet.add(listener);
    }

    public final void setFilterMessageSize(int i) {
        C582190Mli foldMsgViewModel = getFoldMsgViewModel();
        if (foldMsgViewModel != null) {
            synchronized (foldMsgViewModel) {
                foldMsgViewModel.f = i;
            }
        }
    }

    public final void setHasMessageMySelfSendAfterJudge(boolean z) {
        getChatListMessagePipelineHandler().LIZIZ.H0 = z;
    }

    public final void setInBottomFlag(String str) {
        setInBottom(true);
        if (isNewestData()) {
            updateLastInBottomOrderIndex(str);
        }
    }

    public final void setMRecyclerView(RecyclerView recyclerView) {
        getChatListMessagePipelineHandler().LIZIZ.R = recyclerView;
    }

    public final void setOnInserMessageAllSceneBeforeNotify(InterfaceC1702760uIp interfaceC1702760uIp) {
        this.mInsertCallbackAllScene = interfaceC1702760uIp;
        getChatListMessagePipelineHandler().LIZIZ.g1 = true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void setScrollingToUnReadMsg(boolean z) {
        getChatListMessagePipelineHandler().LIZIZ.y1 = z;
    }

    public final void setSupportThread(boolean z) {
        getChatListMessagePipelineHandler().LIZIZ.L1 = z;
    }

    public final void updateData2(int i) {
        getChatListMessagePipelineHandler().LJII("updateData2");
    }

    private final void afterUpdate(String str) {
        Iterator<InterfaceC1714450ubg> it = getMMessageAdapterCallback().iterator();
        while (it.hasNext()) {
            it.next().QZ0();
        }
    }

    private final void setNewestData(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isNewestData=");
        sb.append(z);
        IMLog.e("GhostScroll", StringBuilderCache.release(sb));
        getChatListMessagePipelineHandler().LIZIZ.LJIIJJI(z);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public int getMessagePosition(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return this.mAdapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY).indexOf(message);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public int getMessagePositionInAdapter(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return this.mAdapterController.LJIILLIIL(AdapterController.TypeEnum.IN_ADAPTER).indexOf(message);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void observeSelectedData(Observer<Set<Message>> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1708540uS9 delegate = getDelegate();
        delegate.getClass();
        delegate.e.observe(delegate.b, observer);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C785180UkL event) {
        InterfaceC1714880ucN interfaceC1714880ucN;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.sessionInfo.isSameConversation(event.LIZ.getConversationId()) && (interfaceC1714880ucN = this.dspMusicStateManager) != null) {
            interfaceC1714880ucN.LIZLLL(event);
        }
    }

    @Override // X.InterfaceC1716020ueD
    public void onInitMsgFromOutSidePush(boolean z) {
        if (this.sessionInfo.getPreloadMsgSerialId() > 0 && ImEnterChatPushLoadingExp.LIZ()) {
            if (z) {
                hideLoadingMsgUI();
            } else {
                this.hasRecInjectMsgFromOutPush = true;
            }
        }
    }

    public final void onMessageAwemeUpdate(Message message) {
        if (message != null && this.mAdapterController.LJIJI(AdapterController.TypeEnum.IN_MEMORY) > 0) {
            updateMsgAwemeState(this.mAdapterController.LJIJJ(message, AdapterController.TypeEnum.IN_MEMORY), message);
        }
    }

    @Override // X.InterfaceC619640OBz
    public boolean scrollToBottom(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return scrollToBottom(from, true, null, -1);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void setFirstHookMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.firstHookMessageInMemory = message;
        getChatListMessagePipelineHandler().LJFF(message, "first_hook_message", null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void setInBottom(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inBottom=");
        sb.append(z);
        IMLog.e("GhostScroll", StringBuilderCache.release(sb));
        getChatListMessagePipelineHandler().LIZIZ.p1 = z;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void setLastInBottomOrderIndex(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lastInBottomOrderIndex=");
        sb.append(j);
        IMLog.e("GhostScroll", StringBuilderCache.release(sb));
        getChatListMessagePipelineHandler().LIZIZ.f10451O = j;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void unregisterMessageListener(final InterfaceC1714660uc1 messageListener) {
        Intrinsics.checkNotNullParameter(messageListener, "messageListener");
        if (C470940ISb.LIZ()) {
            getMMessageListeners().remove(messageListener);
        } else {
            C470940ISb.LIZIZ(new Runnable() { // from class: X.0ucQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getMMessageListeners().remove(messageListener);
                }
            });
        }
    }

    @Override // X.InterfaceC1715060ucf
    public void updateData(int i) {
        C1753510vcg.LIZ("ChatListLogic_updateData", new ALambdaS178S0101000_34(this, i, 1));
        if (this.firstUpdate) {
            this.firstUpdate = false;
            ForceDoFrameMessage.LIZ();
        }
    }

    public final void updateDateUseInterceptor(List<Message> msgList) {
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        Iterator<T> it = getMemoryMsgInterceptors().iterator();
        while (it.hasNext()) {
            ((InterfaceC1709060uSz) it.next()).LJIIIZ(msgList);
        }
    }

    private final void checkAndDismissStrangerGreetEmoji(int i) {
        StrangeGreetEmojiViewModel strangeGreetEmojiViewModelLIZ;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        if (PlatformAbility.LIZIZ.getAccount().LJI()) {
            return;
        }
        android.os.Message message = StepTaskUtil.LIZ;
        Context context = (Context) getInjectionAware().get(Context.class, null);
        if (i == 0 && (strangeGreetEmojiViewModelLIZ = C2119008Bt.LIZ(context)) != null && (mutableLiveDataYk1 = strangeGreetEmojiViewModelLIZ.Yk1()) != null) {
            mutableLiveDataYk1.postValue(Boolean.FALSE);
        }
    }

    private final boolean isUnreadMessage(Message message) {
        int msgType;
        if (!message.isSelf() && (msgType = message.getMsgType()) != 14 && msgType != 9980 && msgType != 9995 && msgType != 9997 && msgType != 1001 && msgType != 1002) {
            switch (msgType) {
            }
            return false;
        }
        return false;
    }

    private final boolean needScrollToBottom(int i) {
        boolean z = this.needScrollToBottom;
        if (i == 4) {
            this.needScrollToBottom = false;
        } else {
            z = false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("from: ");
        sb.append(i);
        sb.append(", need: ");
        sb.append(z);
        sb.append(", supportThread: ");
        sb.append(getSupportThread());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!z || !getSupportThread()) {
            return false;
        }
        return true;
    }

    private final void onItemChangeMsg(Message message) {
        if (message.isRecalled()) {
            onMessageRecalled(message);
            return;
        }
        if (C1731290v2q.LJIIL(message)) {
            onMessageHidden(message);
            return;
        }
        if (C1729600v07.LJJJJL(message)) {
            message.addLocalExt("is_recovered_from_hiding", ProfileManager.VERSION);
        } else {
            if (!C1710350uV4.LIZIZ(message)) {
                return;
            }
            C1710350uV4.LIZJ(message);
            onMessageEdit(message);
        }
    }

    private final void onMessageCracking(Message message) {
        MessageEditManager messageEditManagerLJIILLIIL;
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            this._messageChanged.setValue(new C1715350ud8(2, message, "该消息不合规"));
        } else {
            InputApi inputApi = getInputApi();
            if (inputApi != null) {
                inputApi.onMsgCreaking(message);
            }
        }
        MsgEditServiceLogic msgEditServiceLogic = getMsgEditServiceLogic();
        if (msgEditServiceLogic != null && (messageEditManagerLJIILLIIL = msgEditServiceLogic.LJIILLIIL()) != null) {
            messageEditManagerLJIILLIIL.LJIIIIZZ(message);
        }
        getDelegate().handleMsgSelected(false, message);
    }

    private final void onMessageHidden(Message message) {
        MessageEditManager messageEditManagerLJIILLIIL;
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            this._messageChanged.setValue(new C1715350ud8(4, message, "该消息不合规"));
        } else {
            InputApi inputApi = getInputApi();
            if (inputApi != null) {
                inputApi.onMsgHidden(message);
            }
        }
        MsgEditServiceLogic msgEditServiceLogic = getMsgEditServiceLogic();
        if (msgEditServiceLogic != null && (messageEditManagerLJIILLIIL = msgEditServiceLogic.LJIILLIIL()) != null) {
            messageEditManagerLJIILLIIL.LJIIIIZZ(message);
        }
    }

    private final void onRecyclerViewScrollStateChanged(int i) {
        if (i == 0) {
            RecyclerView mRecyclerView = getMRecyclerView();
            if ((mRecyclerView != null && mRecyclerView.isComputingLayout()) || this.mPendingUpdateMessageList.size() <= 0) {
                return;
            }
            Iterator<Message> it = this.mPendingUpdateMessageList.iterator();
            while (it.hasNext()) {
                onMessageAwemeUpdate(it.next());
            }
            this.mPendingUpdateMessageList.clear();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1715390udC event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Message message = event.LIZ;
        if (message == null) {
            AdapterController<Message> adapterController = this.mAdapterController;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getSimpleName());
            sb.append("_UpdateMessageEvent");
            adapterController.LIZ(StringBuilderCache.release(sb), -1, null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(message);
        refresh(arrayList, 6, "DspUpdateEvent");
    }

    @Subscribe
    public final void onFullChatEvent(C1738320vEB c1738320vEB) throws IllegalAccessException, IllegalArgumentException {
        boolean z;
        if (c1738320vEB != null && Intrinsics.areEqual(c1738320vEB.LIZ, "event_closed")) {
            C1726180uub c1726180uub = ImConvPagePerfOpt1Exp.LIZ;
            View fragView = getFragView();
            if (this.sessionInfo.getLoadingByFragmentInFullScreen() && !this.sessionInfo.isInPadMode()) {
                z = true;
            } else {
                z = false;
            }
            ImConvPagePerfOpt1Exp.LIZJ(0, fragView, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onHidden(boolean z) {
        super.onHidden(z);
        C1716000ueB c1716000ueB = this.messageLoadPresenter;
        if (z) {
            c1716000ueB.f = false;
            this.mMessageModel.LJJIIJ();
            clearSegmentMessageTips();
            EventBusWrapper.post(new C970290bFQ(z, getConversationId()));
            EventBusWrapper.post(new C0MQ2(this.sessionInfo));
            return;
        }
        c1716000ueB.getClass();
        this.mMessageModel.LJJ();
        scrollToBottom("onHidden");
        loadInitialMessages();
    }

    @Subscribe
    public final void onObserverMsgBubbleEvent(C0MNO event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onObserverMsgBubbleEvent:source=");
        sb.append(event.LIZ);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        AdapterController<Message> adapterController = this.mAdapterController;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getClass().getSimpleName());
        sb2.append("_onObserverMsgBubbleEvent");
        adapterController.LIZ(StringBuilderCache.release(sb2), -1, null);
    }

    public void resendMessage(final Message message) {
        if (message != null && this.mAdapterController.LJIJJ(message, AdapterController.TypeEnum.IN_MEMORY) >= 0) {
            new C2348771Gq8((Context) getInjectionAware().get(Context.class, null), new InterfaceC2348781Gq9() { // from class: X.0ucd
                @Override // X.InterfaceC2348781Gq9
                public final void sendMsg() {
                    C1736770vBg.LJIJI(message);
                }
            }).sendMsg();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void scrollToBottomWhenInserted(boolean z) {
        ListApi listApi;
        MsgEditServiceLogic msgEditServiceLogic;
        MessageEditManager messageEditManagerLJIILLIIL;
        if (!z || (((listApi = getListApi()) != null && listApi.hasFocusedViewInRecyclerView()) || ((msgEditServiceLogic = getMsgEditServiceLogic()) != null && (messageEditManagerLJIILLIIL = msgEditServiceLogic.LJIILLIIL()) != null && messageEditManagerLJIILLIIL.LJ() != null))) {
            IMLog2.LJIIJ(IMModuleTag.CHAT_ROOM, "scrollToBottomWhenInserted, inBottom -> false", null);
            setInBottom(false);
        } else {
            ListApi listApi2 = getListApi();
            if (listApi2 == null) {
                return;
            }
            listApi2.scrollToBottom("updatePartly ITEM_INSERTED1");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void startSmoothScrollToBottom(String from) {
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(from, "from");
        RecyclerView mRecyclerView = getMRecyclerView();
        RecyclerView.LayoutManager layoutManager2 = null;
        if (mRecyclerView != null) {
            layoutManager = mRecyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof ChatLinearLayoutManager) {
            RecyclerView mRecyclerView2 = getMRecyclerView();
            if (mRecyclerView2 != null) {
                layoutManager2 = mRecyclerView2.getLayoutManager();
            }
            ChatLinearLayoutManager chatLinearLayoutManager = (ChatLinearLayoutManager) layoutManager2;
            Intrinsics.checkNotNull(chatLinearLayoutManager);
            RecyclerView mRecyclerView3 = getMRecyclerView();
            Intrinsics.checkNotNull(mRecyclerView3);
            chatLinearLayoutManager.scrollToBottomSmooth(mRecyclerView3, from);
            setInBottomFlag("startSmoothScrollToBottom");
        }
    }

    private final void checkShowDialog(Message message) {
        SystemContent.DialogKey[] dialogType;
        int key;
        if (UnderAgeDialogShowExperiment.LIZ() && message != null && !message.isSelf() && C576640Mcl.LIZ(message) != null && C576640Mcl.LIZ(message).getExtContent() != null && (dialogType = C576640Mcl.LIZ(message).getExtContent().getDialogType()) != null && dialogType.length > 0 && 6 != (key = dialogType[0].getKey()) && !C1722320uoN.LIZ(key)) {
            if (key == 3) {
                C1754050vdY.LJ().LJLLLLLL(true);
            }
            EventBusWrapper.post(new C1705310uMw(key, getConversationId()));
        }
    }

    private final void checkShowStrongTips(Message message) {
        int i;
        if (message != null && C576640Mcl.LIZ(message) != null && C576640Mcl.LIZ(message).getExtContent() != null) {
            if (message.getMsgType() == 1007) {
                i = 4;
            } else {
                i = 3;
            }
            if (!TextUtils.isEmpty(C576640Mcl.LIZ(message).getExtContent().getStrongTips())) {
                EventBusWrapper.post(new C785130UkG(i, message));
            }
        }
    }

    private final void checkUnExpectFail(Message message) {
        if (message.getMsgStatus() != 3) {
            return;
        }
        try {
            CheckMsg checkMsg = (CheckMsg) GsonUtil.LJ(CheckMsg.class, message.getLocalExt().get("s:send_response_check_msg"));
            if (checkMsg != null) {
                int statusCode = checkMsg.getStatusCode();
                if (statusCode < 0 || statusCode == 1 || statusCode == 4) {
                    setMUnExpectSendFailCount(getMUnExpectSendFailCount() + 1);
                    return;
                }
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.chatlist.ri.cha16", "chunexp17fa", "java/lang/Exception", ProfileManager.VERSION);
        }
        setMUnExpectSendFailCount(getMUnExpectSendFailCount() + 1);
    }

    private final Pair<Boolean, Integer> doFind(long j) {
        int i;
        boolean z = false;
        try {
            int iLJIJI = this.mAdapterController.LJIJI(AdapterController.TypeEnum.IN_MEMORY) - 1;
            i = 0;
            while (true) {
                if (-1 >= iLJIJI) {
                    break;
                }
                try {
                    if (this.mAdapterController.LJIILL(iLJIJI, AdapterController.TypeEnum.IN_MEMORY).getOrderIndex() != j) {
                        i++;
                        iLJIJI--;
                    } else {
                        z = true;
                        break;
                    }
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.chatlist.ri.cha16", "doFind", "java/lang/Exception", ProfileManager.VERSION);
                    IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_ANCHOR;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("doFind() error:");
                    sb.append(e);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    return TuplesKt.to(Boolean.valueOf(z), Integer.valueOf(i));
                }
            }
        } catch (Exception e2) {
            e = e2;
            i = 0;
        }
        return TuplesKt.to(Boolean.valueOf(z), Integer.valueOf(i));
    }

    private final void markReadDmLike(String str) {
        C1715250ucy c1715250ucy = C1714990ucY.LIZ;
        if (C1714990ucY.LIZ.LIZ()) {
            Disposable disposableSubscribe = Observable.just(str).flatMap(new AFunctionS452S0100000_19((Function1) AFLambdaS392S0000000_34.get$arr$(43), 17)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS392S0000000_34.get$arr$(44), 152), new AConsumerS106S0100000_19(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic.markReadDmLike.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("req ");
                    sb.append(th.getMessage());
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            }, 152));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            IMExtKt.autoDispose(disposableSubscribe, (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null));
        }
    }

    private final void onMessageDeleted(Message message) {
        MessageEditManager messageEditManagerLJIILLIIL;
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            this._messageChanged.setValue(new C1715350ud8(1, message, "该消息已删除"));
        } else {
            InputApi inputApi = getInputApi();
            if (inputApi != null) {
                inputApi.onMsgDeleted(message);
            }
        }
        MsgEditServiceLogic msgEditServiceLogic = getMsgEditServiceLogic();
        if (msgEditServiceLogic != null && (messageEditManagerLJIILLIIL = msgEditServiceLogic.LJIILLIIL()) != null) {
            messageEditManagerLJIILLIIL.LJIIIIZZ(message);
        }
        if (message.getMsgType() == 85) {
            if (getMUrgeInfoViewModel() == null) {
                setMUrgeInfoViewModel(C1705480uND.LIZ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null)));
            }
            UrgeInfoViewModel mUrgeInfoViewModel = getMUrgeInfoViewModel();
            if (mUrgeInfoViewModel != null) {
                mUrgeInfoViewModel.el1(message);
            }
        } else if (message.getMsgType() == 87) {
            EventBusWrapper.post(new C785180UkL(message));
        }
        getDelegate().handleMsgSelected(false, message);
    }

    private final void onMessageEdit(Message message) {
        MessageEditManager messageEditManagerLJIILLIIL;
        if (ImAbMessageModifyCodeSettings.LIZ()) {
            if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
                this._messageChanged.setValue(new C1715350ud8(5, message, "该消息已编辑"));
            } else {
                InputApi inputApi = getInputApi();
                if (inputApi != null) {
                    inputApi.onMsgEdited(message);
                }
            }
            MsgEditServiceLogic msgEditServiceLogic = getMsgEditServiceLogic();
            if (msgEditServiceLogic != null && (messageEditManagerLJIILLIIL = msgEditServiceLogic.LJIILLIIL()) != null) {
                messageEditManagerLJIILLIIL.LJIIIIZZ(message);
            }
        }
        getDelegate().handleMsgSelected(false, message);
    }

    private final void updateMessage(int i) throws NumberFormatException {
        List<Message> messageList = getMessageList();
        Intrinsics.checkNotNull(messageList, "null cannot be cast to non-null type kotlin.collections.MutableList<com.bytedance.im.core.model.Message>");
        List<Message> listAsMutableList = TypeIntrinsics.asMutableList(messageList);
        Map<String, Boolean> map = ImSceneSayHelloHelper.LIZ;
        ImSceneSayHelloHelper.LIZLLL(this.sessionInfo, listAsMutableList, false, false);
        TextOnceViewHelper.LIZ(this.sessionInfo, listAsMutableList);
        TextOnceViewHelper.LJIIIIZZ(listAsMutableList, this.sessionInfo.isGroupChat());
        if (this.isFirstRefresh) {
            checkLastMessage();
            this.isFirstRefresh = false;
        }
        if (getEnableFeedCardEmojiAll() || getEnableFeedCardEmojiShowIndexFix()) {
            getEmojiListViewModel().fl1(listAsMutableList, i, this.sessionInfo);
        }
        buildBizMessageMobParams();
    }

    private final boolean updateMsgDelayOnRefresh(Message message) {
        if (message.getMsgType() != 2 && message.getMsgType() != 79 && message.getMsgType() != 78 && message.getMsgType() != 1013 && message.getMsgType() != 94 && message.getMsgType() != 80 && message.getMsgType() != 82 && message.getMsgType() != 96 && message.getMsgType() != 97 && !C1729600v07.LJJJI(message) && !C1729600v07.LJJIFFI(message)) {
            return false;
        }
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1714900ucP messageClickEvent) {
        Intrinsics.checkNotNullParameter(messageClickEvent, "messageClickEvent");
        if (this.sessionInfo.isSameConversation(messageClickEvent.LIZIZ.getConversationId())) {
            messageClickEvent.LIZJ = this.sessionInfo.getFromHalfScreen();
            InterfaceC1714880ucN interfaceC1714880ucN = this.dspMusicStateManager;
            if (interfaceC1714880ucN != null) {
                interfaceC1714880ucN.LIZ(messageClickEvent, getMessageCardRequestManager());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void setStackFromEnd(boolean z) {
        GroupChatAILoadingService groupChatAILoadingService;
        MessageEditManager messageEditManagerLJIILLIIL;
        if (z) {
            ListApi listApi = getListApi();
            if (listApi != null && listApi.hasFocusedViewInRecyclerView()) {
                return;
            }
            MsgEditServiceLogic msgEditServiceLogic = getMsgEditServiceLogic();
            RecyclerView.LayoutManager layoutManager = null;
            if ((msgEditServiceLogic != null && (messageEditManagerLJIILLIIL = msgEditServiceLogic.LJIILLIIL()) != null && messageEditManagerLJIILLIIL.LJ() != null) || (groupChatAILoadingService = getGroupChatAILoadingService()) == null) {
                return;
            }
            Iterator<T> it = groupChatAILoadingService.LJIILLIIL().getMemoryMsgList().iterator();
            while (it.hasNext()) {
                if (C1709040uSx.LIZJ((Message) it.next())) {
                    RecyclerView mRecyclerView = getMRecyclerView();
                    if (mRecyclerView != null) {
                        layoutManager = mRecyclerView.getLayoutManager();
                    }
                    ChatLinearLayoutManager chatLinearLayoutManager = (ChatLinearLayoutManager) layoutManager;
                    Intrinsics.checkNotNull(chatLinearLayoutManager);
                    chatLinearLayoutManager.LJJ(true);
                    return;
                }
            }
        }
    }

    public final void updateInBottom(String from) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(from, "from");
        String str = this.TAG$1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateInBottom before inBottom=");
        sb.append(getInBottom());
        sb.append(", from:");
        sb.append(from);
        sb.append("，canScrollVertically:");
        RecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null) {
            boolValueOf = Boolean.valueOf(mRecyclerView.canScrollVertically(1));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        IMLog.i(str, StringBuilderCache.release(sb));
        RecyclerView mRecyclerView2 = getMRecyclerView();
        if (mRecyclerView2 != null && mRecyclerView2.canScrollVertically(1)) {
            setInBottom(false);
        } else {
            setInBottomFlag(from);
        }
        String str2 = this.TAG$1;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateInBottom inBottom=");
        sb2.append(getInBottom());
        sb2.append(", from:");
        sb2.append(from);
        IMLog.i(str2, StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean itemChangeOnRefresh(com.bytedance.im.core.model.Message r5) {
        /*
            r4 = this;
            boolean r0 = r5.isRecalled()
            r3 = 0
            if (r0 != 0) goto Lbe
            boolean r0 = X.C1731290v2q.LJIIL(r5)
            if (r0 != 0) goto Lbe
            boolean r0 = X.C1729600v07.LJJJJL(r5)
            if (r0 != 0) goto Lbe
            boolean r0 = X.C1710350uV4.LIZIZ(r5)
            if (r0 != 0) goto Lbe
            java.util.Map r1 = r5.getRisksNeedToBeenDealtWith()
            java.lang.String r0 = "getRisksNeedToBeenDealtWith(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 != 0) goto Lbe
            boolean r0 = X.C1729600v07.LJJJJJL(r5)
            if (r0 != 0) goto Lbe
            int r1 = r5.getMsgType()
            r0 = 74
            if (r1 == r0) goto Lbe
            int r1 = r5.getMsgType()
            r0 = 139(0x8b, float:1.95E-43)
            if (r1 == r0) goto Lbe
            int r1 = r5.getMsgType()
            r0 = 141(0x8d, float:1.98E-43)
            if (r1 == r0) goto Lbe
            int r1 = r5.getMsgType()
            r0 = 153(0x99, float:2.14E-43)
            if (r1 == r0) goto Lbe
            int r1 = r5.getMsgType()
            r0 = 140(0x8c, float:1.96E-43)
            if (r1 == r0) goto Lbe
            int r1 = r5.getMsgType()
            r0 = 146(0x92, float:2.05E-43)
            if (r1 == r0) goto Lbe
            com.ss.android.ugc.aweme.rips.InjectionAware r2 = r4.getInjectionAware()
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            r1 = 0
            java.lang.Object r0 = r2.get(r0, r1)
            android.content.Context r0 = (android.content.Context) r0
            java.lang.String r0 = X.C1731290v2q.LIZ(r0, r5, r1)
            boolean r0 = X.C1748690vUu.LIZ(r0)
            if (r0 != 0) goto Lbe
            java.util.Map r1 = r5.getExt()
            java.lang.String r0 = "leads_scs_assistant_need_modify"
            java.lang.Object r0 = r1.get(r0)
            if (r0 != 0) goto Lbe
            boolean r0 = r5.isThreadRoot()
            if (r0 != 0) goto Lbe
            int r1 = r5.getMsgType()
            r0 = 138(0x8a, float:1.93E-43)
            if (r1 == r0) goto Lbe
            int r1 = r5.getMsgType()
            r0 = 150(0x96, float:2.1E-43)
            if (r1 == r0) goto Lbe
            java.lang.String r0 = "l:mango_has_join_flag"
            java.lang.String r0 = r5.getLocalExtValue(r0)
            if (r0 != 0) goto Lbe
            boolean r0 = X.C1729600v07.LJIJ(r5)
            if (r0 != 0) goto Lbe
            boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJIJ(r5)
            if (r0 != 0) goto Lbe
            r1 = 0
        Lae:
            boolean r0 = com.ss.android.ugc.aweme.im.service.experiment.ImConvPagePerfOpt1Exp.LIZIZ()
            if (r0 == 0) goto Lc0
            boolean r0 = X.C539450Kyy.LIZLLL(r5)
            if (r0 != 0) goto Lbc
            if (r1 == 0) goto Lbd
        Lbc:
            r3 = 1
        Lbd:
            return r3
        Lbe:
            r1 = 1
            goto Lae
        Lc0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic.itemChangeOnRefresh(com.bytedance.im.core.model.Message):boolean");
    }

    private final void onMessageRecalled(Message message) {
        MessageEditManager messageEditManagerLJIILLIIL;
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            this._messageChanged.setValue(new C1715350ud8(3, message, "该消息已撤回"));
        } else {
            InputApi inputApi = getInputApi();
            if (inputApi != null) {
                inputApi.onMsgReCalled(message);
            }
        }
        MsgEditServiceLogic msgEditServiceLogic = getMsgEditServiceLogic();
        if (msgEditServiceLogic != null && (messageEditManagerLJIILLIIL = msgEditServiceLogic.LJIILLIIL()) != null) {
            messageEditManagerLJIILLIIL.LJIIIIZZ(message);
        }
        if (message.getMsgType() == 85) {
            if (getMUrgeInfoViewModel() == null) {
                setMUrgeInfoViewModel(C1705480uND.LIZ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null)));
            }
            UrgeInfoViewModel mUrgeInfoViewModel = getMUrgeInfoViewModel();
            if (mUrgeInfoViewModel != null) {
                mUrgeInfoViewModel.el1(message);
            }
        } else if (message.getMsgType() == 87) {
            EventBusWrapper.post(new C785180UkL(message));
        } else if (ArraysKt___ArraysKt.contains(C575280MaZ.LIZLLL, message.getMsgType())) {
            String uuid = message.getUuid();
            Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
            EventBusWrapper.post(new C0LRC(uuid, message.getIndex()));
        } else if (message.getMsgType() == 104) {
            EventBusWrapper.post(new C571780MNx(message));
        }
        getDelegate().handleMsgSelected(false, message);
    }

    private final android.os.Message refreshOnUpdateMessage(Message message) {
        Message messageLJIILL;
        if (itemChangeOnRefresh(message)) {
            android.os.Message messageLIZ = this.mRefreshHandler.LIZ(4);
            onItemChangeMsg(message);
            return messageLIZ;
        }
        if (updateMsgDelayOnRefresh(message)) {
            return this.mRefreshHandler.LIZ(2);
        }
        if (updateMsgNowOnRefresh(message)) {
            if (CommonExtKt.LJJJLL(message)) {
                onMessageCracking(message);
            }
            return this.mRefreshHandler.LIZ(1);
        }
        if (message.getMsgType() == 7 && message.getReferenceInfo() != null) {
            if (message.getReferenceInfo().referenced_message_status != MessageStatus.DELETED && message.getReferenceInfo().referenced_message_status != MessageStatus.RECALLED) {
                return this.mRefreshHandler.LIZ(1);
            }
            return this.mRefreshHandler.LIZ(2);
        }
        if (this.mAdapterController.LJIJI(AdapterController.TypeEnum.IN_MEMORY) <= 0 || (messageLJIILL = this.mAdapterController.LJIILL(0, AdapterController.TypeEnum.IN_MEMORY)) == null || C1729600v07.LJJIIZ(message) || ((message.getMsgStatus() != 2 && message.getMsgStatus() != 5) || !C1729600v07.LJJIIJZLJL(messageLJIILL) || C1729600v07.LJJIIJZLJL(message) || !TextUtils.equals(message.getUuid(), messageLJIILL.getUuid()))) {
            return null;
        }
        IMLog.i("ImFixReadState change");
        return this.mRefreshHandler.LIZ(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean updateMsgNowOnRefresh(com.bytedance.im.core.model.Message r4) {
        /*
            r3 = this;
            int r1 = r4.getMsgType()
            r0 = 32
            r2 = 0
            if (r1 == r0) goto L9a
            int r1 = r4.getMsgType()
            r0 = 17
            if (r1 == r0) goto L9a
            int r1 = r4.getMsgType()
            r0 = 501(0x1f5, float:7.02E-43)
            if (r1 == r0) goto L9a
            int r1 = r4.getMsgType()
            r0 = 109(0x6d, float:1.53E-43)
            if (r1 == r0) goto L9a
            int r1 = r4.getMsgType()
            r0 = 509(0x1fd, float:7.13E-43)
            if (r1 == r0) goto L9a
            int r1 = r4.getMsgType()
            r0 = 27
            if (r1 == r0) goto L9a
            int r1 = r4.getMsgType()
            r0 = 30
            if (r1 == r0) goto L9a
            int r1 = r4.getMsgType()
            r0 = 93
            if (r1 == r0) goto L9a
            int r1 = r4.getMsgType()
            r0 = 101(0x65, float:1.42E-43)
            if (r1 == r0) goto L9a
            int r1 = r4.getMsgType()
            r0 = 118(0x76, float:1.65E-43)
            if (r1 == r0) goto L9a
            int r1 = r4.getMsgType()
            r0 = 136(0x88, float:1.9E-43)
            if (r1 == r0) goto L9a
            boolean r0 = X.C1717240ugB.LJI(r4)
            if (r0 != 0) goto L9a
            com.bytedance.im.core.model.Message r0 = com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper.LIZ
            int r1 = r4.getMsgType()
            r0 = 5
            if (r1 == r0) goto L9a
            com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager r0 = r3.getMessageCardRequestManager()
            boolean r0 = r0.LJ(r4)
            if (r0 != 0) goto L9a
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImDebugInfoSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJLL(r4)
            if (r0 != 0) goto L9a
            boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJIIZILJ(r4)
            if (r0 != 0) goto L9a
            int r1 = r4.getMsgType()
            r0 = 137(0x89, float:1.92E-43)
            if (r1 == r0) goto L9a
            r1 = 0
        L93:
            boolean r0 = com.ss.android.ugc.aweme.im.service.experiment.ImConvPagePerfOpt1Exp.LIZIZ()
            if (r0 == 0) goto L9c
            return r1
        L9a:
            r1 = 1
            goto L93
        L9c:
            boolean r0 = X.C539450Kyy.LIZLLL(r4)
            if (r0 != 0) goto La4
            if (r1 == 0) goto La6
        La4:
            r2 = 1
            return r2
        La6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic.updateMsgNowOnRefresh(com.bytedance.im.core.model.Message):boolean");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public int findLastUnreadMessageItemPosition(long j) {
        Message messageLJIILL;
        int iLJIJI = this.mAdapterController.LJIJI(AdapterController.TypeEnum.IN_MEMORY) - 1;
        if (iLJIJI < 0 || (messageLJIILL = this.mAdapterController.LJIILL(iLJIJI, AdapterController.TypeEnum.IN_MEMORY)) == null) {
            return -1;
        }
        if (messageLJIILL.getIndex() > j) {
            if (getHasMoreMessage()) {
                return -1;
            }
            while (!isUnreadMessage(this.mAdapterController.LJIILL(iLJIJI, AdapterController.TypeEnum.IN_MEMORY))) {
                iLJIJI--;
                if (-1 >= iLJIJI) {
                    return -1;
                }
            }
            Message messageLJIILL2 = this.mAdapterController.LJIILL(iLJIJI, AdapterController.TypeEnum.IN_MEMORY);
            this.mUnreadMessage = messageLJIILL2;
            if (messageLJIILL2 != null) {
                messageLJIILL2.addLocalExt("show_unread_message_tips", ProfileManager.VERSION);
            }
            int iLIZJ = this.mAdapterController.LIZJ(iLJIJI);
            AdapterController<Message> adapterController = this.mAdapterController;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getSimpleName());
            sb.append("_findLastUnreadMessageItemPosition");
            adapterController.LJIIJJI(iLIZJ, StringBuilderCache.release(sb));
            return iLIZJ;
        }
        do {
            Message messageLJIILL3 = this.mAdapterController.LJIILL(iLJIJI, AdapterController.TypeEnum.IN_MEMORY);
            if (isUnreadMessage(messageLJIILL3) && messageLJIILL3.getIndex() > j) {
                Message messageLJIILL4 = this.mAdapterController.LJIILL(iLJIJI, AdapterController.TypeEnum.IN_MEMORY);
                this.mUnreadMessage = messageLJIILL4;
                if (messageLJIILL4 != null) {
                    messageLJIILL4.addLocalExt("show_unread_message_tips", ProfileManager.VERSION);
                }
                int iLIZJ2 = this.mAdapterController.LIZJ(iLJIJI);
                AdapterController<Message> adapterController2 = this.mAdapterController;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(getClass().getSimpleName());
                sb2.append("_findLastUnreadMessageItemPosition");
                adapterController2.LJIIJJI(iLIZJ2, StringBuilderCache.release(sb2));
                return iLIZJ2;
            }
            iLJIJI--;
        } while (-1 < iLJIJI);
        return -1;
    }

    @Subscribe
    public final void onEvent(C1708710uSQ e) {
        ChatLinearLayoutManager chatLinearLayoutManager;
        ChatLinearLayoutManager chatLinearLayoutManager2;
        Intrinsics.checkNotNullParameter(e, "e");
        RecyclerView.LayoutManager layoutManager = null;
        if (e.LIZ && getInBottom() && isNewestData()) {
            RecyclerView mRecyclerView = getMRecyclerView();
            if (mRecyclerView != null) {
                layoutManager = mRecyclerView.getLayoutManager();
            }
            if ((layoutManager instanceof ChatLinearLayoutManager) && (chatLinearLayoutManager2 = (ChatLinearLayoutManager) layoutManager) != null) {
                chatLinearLayoutManager2.LJIL(true);
                return;
            }
            return;
        }
        RecyclerView mRecyclerView2 = getMRecyclerView();
        if (mRecyclerView2 != null) {
            layoutManager = mRecyclerView2.getLayoutManager();
        }
        if (!(layoutManager instanceof ChatLinearLayoutManager) || (chatLinearLayoutManager = (ChatLinearLayoutManager) layoutManager) == null) {
            return;
        }
        chatLinearLayoutManager.LJIL(false);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void updateLastInBottomOrderIndex(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("from:");
        sb.append(from);
        sb.append(", updateLastInBottomOrderIndex👇🏻");
        IMLog.e("GhostScroll", StringBuilderCache.release(sb));
        if (this.mAdapterController.LJIJI(AdapterController.TypeEnum.IN_MEMORY) > 0) {
            Message messageLJIILL = this.mAdapterController.LJIILL(0, AdapterController.TypeEnum.IN_MEMORY);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mAdapterController.getSize>0,lastMsg=[");
            sb2.append(messageLJIILL.getContent());
            sb2.append(",orderIndex=");
            sb2.append(messageLJIILL.getOrderIndex());
            sb2.append(']');
            IMLog.e("GhostScroll", StringBuilderCache.release(sb2));
            if (canUpdateBottomOrderIndex(messageLJIILL)) {
                setLastInBottomOrderIndex(messageLJIILL.getOrderIndex());
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("lastInBottomOrderIndex=");
                sb3.append(getLastInBottomOrderIndex());
                IMLog.e("GhostScroll", StringBuilderCache.release(sb3));
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("from:");
        sb4.append(from);
        sb4.append(", updateLastInBottomOrderIndex👆🏻");
        IMLog.e("GhostScroll", StringBuilderCache.release(sb4));
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean needScrollBottom(java.util.List<com.bytedance.im.core.model.Message> r11) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic.needScrollBottom(java.util.List):boolean");
    }

    public final void chatStats(Message message) {
        if (message.getMsgStatus() == 3) {
            setMSendFailCount(getMSendFailCount() + 1);
            checkUnExpectFail(message);
            if (message.getMsgType() == 5) {
                BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                if (baseContentLIZ != null) {
                    if (baseContentLIZ.getType() == 501) {
                        setMSelfEmojiFailCount(getMSelfEmojiFailCount() + 1);
                        return;
                    }
                    if (baseContentLIZ.getType() == 502) {
                        setMSearchGifFailCount(getMSearchGifFailCount() + 1);
                        return;
                    } else {
                        if (baseContentLIZ.getType() == 504 || baseContentLIZ.getType() == 505 || baseContentLIZ.getType() == 506) {
                            return;
                        }
                        setMBigEmojiSendFailCount(getMBigEmojiSendFailCount() + 1);
                        return;
                    }
                }
                return;
            }
            if (message.getMsgType() != 2 && message.getMsgType() != 27) {
                if (message.getMsgType() == 7) {
                    setMTexFailCount(getMTexFailCount() + 1);
                    return;
                } else if (C1729600v07.LJJIJIIJI(message)) {
                    setMAudioFailCount(getMAudioFailCount() + 1);
                    return;
                } else {
                    if (message.getMsgType() != 30) {
                        return;
                    }
                    setMVideoFailCount(getMVideoFailCount() + 1);
                    return;
                }
            }
            setMPhotoFailCount(getMPhotoFailCount() + 1);
            return;
        }
        if (message.getMsgStatus() != 2) {
            return;
        }
        setMSendSuccessCount(getMSendSuccessCount() + 1);
        if (message.getMsgType() == 5) {
            BaseContent baseContentLIZ2 = C576640Mcl.LIZ(message);
            if (baseContentLIZ2 == null) {
                return;
            }
            if (baseContentLIZ2.getType() == 501) {
                setMSelfEmojiSuccessCount(getMSelfEmojiSuccessCount() + 1);
                return;
            }
            if (baseContentLIZ2.getType() == 502) {
                setMSearchGifSuccessCount(getMSearchGifSuccessCount() + 1);
                return;
            } else {
                if (baseContentLIZ2.getType() == 504 || baseContentLIZ2.getType() == 505 || baseContentLIZ2.getType() == 506) {
                    return;
                }
                setMBigEmojiSendSuccessCount(getMBigEmojiSendSuccessCount() + 1);
                return;
            }
        }
        if (message.getMsgType() != 2 && message.getMsgType() != 27) {
            if (message.getMsgType() == 7) {
                setMTextSuccessCount(getMTextSuccessCount() + 1);
                return;
            } else if (C1729600v07.LJJIJIIJI(message)) {
                setMAudioSuccessCount(getMAudioSuccessCount() + 1);
                return;
            } else {
                if (message.getMsgType() != 30) {
                    return;
                }
                setMVideoSuccessCount(getMVideoSuccessCount() + 1);
                return;
            }
        }
        setMPhotoSuccessCount(getMPhotoSuccessCount() + 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0426  */
    /* JADX WARN: Type inference failed for: r0v86, types: [X.0uc2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ChatListLogic(com.ss.android.ugc.aweme.rips.InjectionAware r19) {
        /*
            Method dump skipped, instructions count: 1094
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic.<init>(com.ss.android.ugc.aweme.rips.InjectionAware):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void updateDataByInsert(int i, boolean z) {
        updateData(i);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public Message getDataPositioned(int i, AdapterController.TypeEnum typeEnum) {
        Intrinsics.checkNotNullParameter(typeEnum, "typeEnum");
        return this.mAdapterController.LJIILL(i, typeEnum);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi, X.InterfaceC581000Mjn
    public void handleMsgSelected(boolean z, Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        getDelegate().handleMsgSelected(z, msg);
    }

    private final android.os.Message refreshWhenAddOrGetMessage(Message message, boolean z) {
        if (!this.mAdapterController.contains(message)) {
            android.os.Message messageLIZ = this.mRefreshHandler.LIZ(5);
            Intrinsics.checkNotNullExpressionValue(messageLIZ, "obtainMessage(...)");
            return messageLIZ;
        }
        android.os.Message messageLIZ2 = this.mRefreshHandler.LIZ(2);
        Intrinsics.checkNotNullExpressionValue(messageLIZ2, "obtainMessage(...)");
        return messageLIZ2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public int indexOf(Message message, AdapterController.TypeEnum typeEnum) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(typeEnum, "typeEnum");
        return this.mAdapterController.LJIJJ(message, typeEnum);
    }

    private final void checkShowKeyWordAnimation(Message message, boolean z) {
        android.os.Message message2 = StepTaskUtil.LIZ;
        StepTaskUtil.LJFF(message, z, this.sessionInfo, (IMUser) getInjectionAware().get(IMUser.class, "mine"), (Context) getInjectionAware().get(Context.class, null));
    }

    private final void checkShowStrongTips(Message message, BaseContent baseContent) {
        int i;
        if (message != null && baseContent != null && baseContent.getExtContent() != null) {
            if (message.getMsgType() == 1007) {
                i = 4;
            } else {
                i = 3;
            }
            if (!TextUtils.isEmpty(baseContent.getExtContent().getStrongTips())) {
                EventBusWrapper.post(new C785130UkG(i, message));
            }
        }
    }

    private final void notifyDataSetChangedCanTrace(int i, Function0<Unit> function0) {
        boolean zIsNewestData = isNewestData();
        setNewestData(this.mMessageModel.LJIILIIL());
        AdapterController<Message> adapterController = this.mAdapterController;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append("_notifyDataSetChangedCanTrace");
        adapterController.LIZ(StringBuilderCache.release(sb), i, function0);
        if (isNewestData() && !zIsNewestData) {
            updateLastInBottomOrderIndex("notifyDataSetChangedCanTrace");
        }
    }

    private final void setMessageAwemeUpdateListener(LifecycleOwner owner, Observer<Message> observer) {
        AwemePreloadHandler mAwemePreloadHandler = getMAwemePreloadHandler();
        if (mAwemePreloadHandler != null) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(observer, "observer");
            mAwemePreloadHandler.LJ.observe(owner, observer);
        }
        MsgCardCheckAndUpdateHelper msgCardCheckAndUpdateHelper = this.mAwemeCoverPreloadHandler;
        if (msgCardCheckAndUpdateHelper != null) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(observer, "observer");
            msgCardCheckAndUpdateHelper.LIZIZ.observe(owner, observer);
        }
        C1714860ucL mAwemeSafetyRefresher = getMAwemeSafetyRefresher();
        if (mAwemeSafetyRefresher != null) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(observer, "observer");
            mAwemeSafetyRefresher.f.observe(owner, observer);
        }
    }

    public final int getInsertPosition(List<Message> messages, Message emojiMessage) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(emojiMessage, "emojiMessage");
        int i = 0;
        while (i < messages.size() && emojiMessage.getOrderIndex() <= messages.get(i).getOrderIndex()) {
            i++;
        }
        return i;
    }

    public final void onScrollStateChange(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        onRecyclerViewScrollStateChanged(i);
        RecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null && mRecyclerView.canScrollVertically(1)) {
            IMLog2.LJIIJ(IMModuleTag.CHAT_ROOM, "onScrollStateChange, inBottom -> false", null);
            setInBottom(false);
        } else {
            setInBottomFlag("onScrollStateChange");
        }
    }

    private final int excludeSpecifiedMessageTypes(int i, AdapterController.TypeEnum typeEnum) {
        BaseContent baseContentLIZ;
        if (i > 0 && C575160MaN.LIZ(getConversationId())) {
            int i2 = 0;
            int i3 = 0;
            do {
                Message messageLJIILL = this.mAdapterController.LJIILL(i2, typeEnum);
                Object contentObj = messageLJIILL.getContentObj();
                if (!(contentObj instanceof BaseContent) || (baseContentLIZ = (BaseContent) contentObj) == null) {
                    baseContentLIZ = C576640Mcl.LIZ(messageLJIILL);
                }
                if (baseContentLIZ.getType() == 100141 || baseContentLIZ.getType() == 100142 || baseContentLIZ.getType() == 100147) {
                    i3++;
                }
                i2++;
            } while (i2 < i);
            return i - i3;
        }
        return i;
    }

    private final void updateMsgAwemeState(int i, Message message) {
        int iLIZJ;
        Message lastMessage;
        if (i >= 0 && (iLIZJ = this.mAdapterController.LIZJ(i)) >= 0) {
            Boolean boolValueOf = Boolean.valueOf(C1732790v5G.LJIIIIZZ(message));
            LruCache<Message, Boolean> lruCache = C1715010uca.LIZ;
            if (!Intrinsics.areEqual(boolValueOf, lruCache.get(message))) {
                AdapterController<Message> adapterController = this.mAdapterController;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getClass().getSimpleName());
                sb.append("_onMessageAwemeUpdate");
                adapterController.LJIIIZ(iLIZJ, StringBuilderCache.release(sb));
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(getMSessionId());
                Long lValueOf = null;
                if (conversationLJII != null && (lastMessage = conversationLJII.getLastMessage()) != null) {
                    lValueOf = Long.valueOf(lastMessage.getMsgId());
                }
                if (Intrinsics.areEqual(lValueOf, Long.valueOf(message.getMsgId()))) {
                    getLastMessageLiveData().postValue(message);
                }
                lruCache.remove(message);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public int findMessagePositionByOrderIndex(long j, AdapterController.TypeEnum typeEnum) {
        Intrinsics.checkNotNullParameter(typeEnum, "typeEnum");
        int i = -1;
        if (this.mAdapterController.isEmpty()) {
            return -1;
        }
        int i2 = 0;
        if (this.mAdapterController.LJIILL(0, typeEnum).getOrderIndex() == j) {
            return 0;
        }
        int iLJIJI = this.mAdapterController.LJIJI(typeEnum) - 1;
        while (true) {
            if (i2 > iLJIJI) {
                break;
            }
            int i3 = ((iLJIJI - i2) / 2) + i2;
            Message messageLJIILL = this.mAdapterController.LJIILL(i3, typeEnum);
            if (j < messageLJIILL.getOrderIndex()) {
                i2 = i3 + 1;
            } else if (j > messageLJIILL.getOrderIndex()) {
                iLJIJI = i3 - 1;
            } else {
                i = i3;
                break;
            }
        }
        if (getSupportThread()) {
            return i;
        }
        return excludeSpecifiedMessageTypes(i, typeEnum);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void loadOld(int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadOld, pageLimit: ");
        sb.append(i);
        sb.append(", from: ");
        sb.append(from);
        sb.append(", mState = ");
        sb.append(getMState());
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(from, "JumpUnread")) {
            setInBottom(false);
        }
        setMDefaultLoadMorePageLimit(this.mMessageModel.LJFF());
        this.mMessageModel.LJJII(i);
        if (getMState() == 1) {
            return;
        }
        setMState(1);
        this.mMessageModel.LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void notifyDataSetChanged(String from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyDataSetChanged from: ");
        sb.append(from);
        sb.append(", makeUiCacheInvalid: ");
        sb.append(z);
        sb.append(" mAdapterController.getSize(): ");
        sb.append(this.mAdapterController.LJIJI(AdapterController.TypeEnum.IN_MEMORY));
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        AdapterController<Message> adapterController = this.mAdapterController;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getClass().getSimpleName());
        sb2.append("_notifyDataSetChanged");
        adapterController.LIZ(StringBuilderCache.release(sb2), -1, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void registerMessageListener(final InterfaceC1714660uc1 messageListener, final boolean z) {
        String name;
        Intrinsics.checkNotNullParameter(messageListener, "messageListener");
        if (C470940ISb.LIZ()) {
            getMMessageListeners().add(messageListener);
            if (z) {
                String str = this.TAG$1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this);
                sb.append(" registerMessageListener1 ");
                sb.append(messageListener);
                IMLog.i(str, StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        C470940ISb.LIZIZ(new Runnable() { // from class: X.0ucF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getMMessageListeners().add(messageListener);
                if (z) {
                    String tag = this.a.getTAG();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.a);
                    sb2.append(" registerMessageListener1 ");
                    sb2.append(messageListener);
                    IMLog.i(tag, StringBuilderCache.release(sb2));
                }
            }
        });
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("thread-");
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        if (threadCurrentThread != null) {
            name = threadCurrentThread.getName();
        } else {
            name = null;
        }
        sb2.append(name);
        String extra = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullParameter(extra, "extra");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(MiPushMessage.KEY_EXTRA, extra);
        C1866710yZG.LJFF("im_exchange_invalid_event", c1849320y7D.builder());
    }

    private final void checkShowDialog(Message message, BaseContent baseContent) {
        SystemContent.DialogKey[] dialogType;
        int key;
        if (UnderAgeDialogShowExperiment.LIZ() && message != null && !message.isSelf() && baseContent != null && baseContent.getExtContent() != null && (dialogType = baseContent.getExtContent().getDialogType()) != null && dialogType.length > 0 && 6 != (key = dialogType[0].getKey()) && !C1722320uoN.LIZ(key)) {
            if (key == 3) {
                C1754050vdY.LJ().LJLLLLLL(true);
            }
            EventBusWrapper.post(new C1705310uMw(key, getConversationId()));
        }
    }

    public void updateDataBeforeNotify(int i, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        TraceLog.Companion companion = TraceLog.LJI;
        traceLog.LIZIZ("updateData_2-1", false);
        updateDataBeforeNotifyInternal(traceLog);
        traceLog.LIZIZ("updateData_2-2", false);
        m860getLastLightMsg();
        traceLog.LIZIZ("updateData_2-3", false);
        InterfaceC1702760uIp interfaceC1702760uIp = this.mInsertCallbackAllScene;
        if (interfaceC1702760uIp != null) {
            interfaceC1702760uIp.LIZ(this.mAdapterController);
        }
        traceLog.LIZIZ("updateData_2-4", false);
        OfflineNotificationServiceLogic offlineNotificationServiceLogic = getOfflineNotificationServiceLogic();
        if (offlineNotificationServiceLogic != null) {
            offlineNotificationServiceLogic.LJIILLIIL(1666L);
        }
        traceLog.LIZIZ("updateData_2-5", false);
        android.os.Message message = StepTaskUtil.LIZ;
        StepTaskUtil.LIZLLL(this.sessionInfo, this.mAdapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY), (IMUser) getInjectionAware().get(IMUser.class, "mine"));
        traceLog.LIZIZ("updateData_2-6", false);
        if (this.isFirst) {
            Gson gson = C1743770vMy.LIZ;
            if (C1743770vMy.LIZIZ() && !this.mAdapterController.isEmpty()) {
                setOtherLastMsgId(this.mAdapterController.LJIILL(0, AdapterController.TypeEnum.IN_MEMORY).getUuid());
            }
            this.isFirst = false;
        }
        traceLog.LIZIZ("updateData_2-7", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0201 A[Catch: Exception -> 0x030e, TryCatch #0 {Exception -> 0x030e, blocks: (B:5:0x000d, B:6:0x001a, B:8:0x0021, B:10:0x0038, B:11:0x003c, B:17:0x0076, B:19:0x0080, B:82:0x02e7, B:83:0x02f7, B:85:0x02fd, B:86:0x0307, B:20:0x00b8, B:22:0x00c3, B:24:0x00cf, B:26:0x00e9, B:27:0x00ed, B:29:0x00f3, B:31:0x0103, B:33:0x010c, B:35:0x0115, B:36:0x0119, B:38:0x0175, B:40:0x0190, B:42:0x0196, B:43:0x019b, B:45:0x01a1, B:47:0x01ca, B:48:0x01ce, B:50:0x01d4, B:52:0x01ea, B:53:0x01ef, B:56:0x0201, B:57:0x020b, B:59:0x023a, B:60:0x023d, B:61:0x025b, B:63:0x0261, B:54:0x01f5, B:79:0x02dc, B:81:0x02e2, B:25:0x00e6, B:66:0x026e, B:67:0x0272, B:69:0x0278, B:71:0x0289, B:73:0x02aa, B:74:0x02c6, B:76:0x02cc, B:78:0x02d6), top: B:91:0x000d, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x023a A[Catch: Exception -> 0x030e, TryCatch #0 {Exception -> 0x030e, blocks: (B:5:0x000d, B:6:0x001a, B:8:0x0021, B:10:0x0038, B:11:0x003c, B:17:0x0076, B:19:0x0080, B:82:0x02e7, B:83:0x02f7, B:85:0x02fd, B:86:0x0307, B:20:0x00b8, B:22:0x00c3, B:24:0x00cf, B:26:0x00e9, B:27:0x00ed, B:29:0x00f3, B:31:0x0103, B:33:0x010c, B:35:0x0115, B:36:0x0119, B:38:0x0175, B:40:0x0190, B:42:0x0196, B:43:0x019b, B:45:0x01a1, B:47:0x01ca, B:48:0x01ce, B:50:0x01d4, B:52:0x01ea, B:53:0x01ef, B:56:0x0201, B:57:0x020b, B:59:0x023a, B:60:0x023d, B:61:0x025b, B:63:0x0261, B:54:0x01f5, B:79:0x02dc, B:81:0x02e2, B:25:0x00e6, B:66:0x026e, B:67:0x0272, B:69:0x0278, B:71:0x0289, B:73:0x02aa, B:74:0x02c6, B:76:0x02cc, B:78:0x02d6), top: B:91:0x000d, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0261 A[Catch: Exception -> 0x030e, LOOP:4: B:61:0x025b->B:63:0x0261, LOOP_END, TryCatch #0 {Exception -> 0x030e, blocks: (B:5:0x000d, B:6:0x001a, B:8:0x0021, B:10:0x0038, B:11:0x003c, B:17:0x0076, B:19:0x0080, B:82:0x02e7, B:83:0x02f7, B:85:0x02fd, B:86:0x0307, B:20:0x00b8, B:22:0x00c3, B:24:0x00cf, B:26:0x00e9, B:27:0x00ed, B:29:0x00f3, B:31:0x0103, B:33:0x010c, B:35:0x0115, B:36:0x0119, B:38:0x0175, B:40:0x0190, B:42:0x0196, B:43:0x019b, B:45:0x01a1, B:47:0x01ca, B:48:0x01ce, B:50:0x01d4, B:52:0x01ea, B:53:0x01ef, B:56:0x0201, B:57:0x020b, B:59:0x023a, B:60:0x023d, B:61:0x025b, B:63:0x0261, B:54:0x01f5, B:79:0x02dc, B:81:0x02e2, B:25:0x00e6, B:66:0x026e, B:67:0x0272, B:69:0x0278, B:71:0x0289, B:73:0x02aa, B:74:0x02c6, B:76:0x02cc, B:78:0x02d6), top: B:91:0x000d, inners: #1 }] */
    @Override // X.InterfaceC1715060ucf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updatePartly(java.lang.Object r22, int r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 797
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic.updatePartly(java.lang.Object, int):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void notifyItemRangeChanged(int i, int i2, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.mAdapterController.LJIIZILJ(i, i2, null, from);
    }

    private final void notifyUpdateEvent(List<Message> list, List<Message> list2, int i) {
        int i2 = 2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        i2 = 1;
                    } else {
                        i2 = 5;
                    }
                } else {
                    i2 = 4;
                }
            } else {
                i2 = 3;
            }
        }
        getListUpdateLiveEvent().setValue(new C1716060ueH(list2, i2, list));
    }

    private final boolean tryExpandScopeToNotifyRangeChanged(int i, int i2, Boolean bool) {
        if (i >= this.mAdapterController.LJIJI(AdapterController.TypeEnum.IN_MEMORY) || i2 < 1) {
            return false;
        }
        if (i < 0) {
            i = 0;
        }
        int iLJIJI = this.mAdapterController.LJIJI(AdapterController.TypeEnum.IN_MEMORY) - i;
        if (i2 > iLJIJI) {
            i2 = iLJIJI;
        }
        AdapterController<Message> adapterController = this.mAdapterController;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append("_tryExpandScopeToNotifyRangeChanged");
        adapterController.LJIIZILJ(i, i2, bool, StringBuilderCache.release(sb));
        return true;
    }

    private final void checkShowKeyWordAnimation(Message message, boolean z, BaseContent baseContent) {
        android.os.Message message2 = StepTaskUtil.LIZ;
        StepTaskUtil.LJI(message, z, baseContent, this.sessionInfo, (IMUser) getInjectionAware().get(IMUser.class, "mine"), (Context) getInjectionAware().get(Context.class, null));
    }

    private final android.os.Message refreshOnGetMessage(Message message, List<Message> list, ReceiveMsgExtra receiveMsgExtra) {
        if (this.sessionInfo.isStrangerChat()) {
            if (!C1709040uSx.LJIILIIL(message)) {
                this.sessionInfo.setChatType(0);
            }
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            checkShowStrongTips(message, baseContentLIZ);
            checkShowDialog(message, baseContentLIZ);
            Intrinsics.checkNotNull(baseContentLIZ);
            checkShowKeyWordAnimation(message, false, baseContentLIZ);
            android.os.Message messageLIZ = this.mRefreshHandler.LIZ(2);
            Intrinsics.checkNotNull(messageLIZ);
            return messageLIZ;
        }
        if (list.size() == 1 && !this.mAdapterController.contains(message)) {
            BaseContent baseContentLIZ2 = C576640Mcl.LIZ(message);
            checkShowStrongTips(message, baseContentLIZ2);
            checkShowDialog(message, baseContentLIZ2);
            Intrinsics.checkNotNull(baseContentLIZ2);
            checkShowKeyWordAnimation(message, false, baseContentLIZ2);
            android.os.Message messageLIZ2 = this.mRefreshHandler.LIZ(5);
            Intrinsics.checkNotNull(messageLIZ2);
            return messageLIZ2;
        }
        if (receiveMsgExtra != null && receiveMsgExtra.LIZJ == 12) {
            android.os.Message messageLIZ3 = this.mRefreshHandler.LIZ(1);
            Intrinsics.checkNotNull(messageLIZ3);
            return messageLIZ3;
        }
        android.os.Message messageLIZ4 = this.mRefreshHandler.LIZ(2);
        Intrinsics.checkNotNull(messageLIZ4);
        return messageLIZ4;
    }

    public final void logSameMessageInList(int i, int i2, Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("flag=", 2);
            jSONObject.put("position=", i);
            jSONObject.put("size=", i2);
            jSONObject.put("item", GsonUtil.LJIIJJI(msg));
            jSONObject.put("chatType", this.sessionInfo.getChatType());
            HashMap map = new HashMap();
            map.put("error_stack", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            C568800MCl.LJIIJ("im_same_msg_in_list", map);
            IMLog.e(this.TAG$1, "position=" + i + "im_same_msg_in_list=" + jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.chatlist.ri.cha16", "lsammeinli", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1716020ueD, com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void refresh(List<Message> list, int i, String from) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh thread=");
        sb.append(ThreadMethodProxy.currentThread());
        sb.append(" messageList:");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" type:");
        sb.append(i);
        sb.append(" from:");
        sb.append(from);
        sb.append(' ');
        StringBuilderCache.release(sb);
        refresh(list, i, from, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public void jumpToSpecifiedMsg(long j, int i, boolean z, Function2<? super Boolean, ? super IMError, Unit> function2) {
        findAndJumpToSpecifiedMsg(j, i, 0, z, function2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi
    public boolean scrollToBottom(String from, boolean z, IRequestListener<List<Message>> iRequestListener, int i) {
        Intrinsics.checkNotNullParameter(from, "from");
        return getChatListMessagePipelineHandler().LIZIZ.LJIIIIZZ(from, z, iRequestListener, i);
    }

    public void refresh(List<Message> list, int i, String from, ReceiveMsgExtra receiveMsgExtra) {
        Intrinsics.checkNotNullParameter(from, "from");
        realRefresh(list, i, from, receiveMsgExtra);
    }

    private final void preloadOnRefresh(List<Message> list, int i, String from, ReceiveMsgExtra receiveMsgExtra) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type:");
        sb.append(i);
        sb.append(", messageList.count = ");
        Context context = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.i("preloadOnRefresh", StringBuilderCache.release(sb));
        if (!this.hasPreloadView && i == 5) {
            if (ABCellViewHolderExpPrecise.LIZIZ()) {
                if ((ABCellViewHolderExpPrecise.LIZ() & 256) == 256) {
                    return;
                }
            } else if (ABCellViewHolderExpNormal.INSTANCE.forbidOldPreload()) {
                return;
            }
            this.hasPreloadView = true;
            RecyclerView mRecyclerView = getMRecyclerView();
            if (mRecyclerView != null) {
                context = mRecyclerView.getContext();
            }
            Intrinsics.checkNotNullParameter(from, "from");
            ImTask.callInBackground("PreloadHelper_preloadView", new ACallableS117S0200000_22(list, context, 8));
        }
    }

    public final void realRefresh(List<Message> list, int i, String from, ReceiveMsgExtra receiveMsgExtra) {
        Intrinsics.checkNotNullParameter(from, "from");
        System.currentTimeMillis();
        C1737750vDG.LJIIIIZZ = true;
        if (list != null && list.size() == 1) {
            IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refresh msgUuid=");
            Intrinsics.checkNotNull(list);
            sb.append(list.get(0).getUuid());
            sb.append(" type=");
            sb.append(i);
            sb.append(" from=");
            sb.append(from);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
        getChatListMessagePipelineHandler().LIZLLL(list, i, from, receiveMsgExtra, null);
    }

    public final void onViewHolderBind(Message msg, int i, int i2, int i3) {
        C1714760ucB c1714760ucB;
        C1714770ucC c1714770ucC;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1715000ucZ c1715000ucZ = this.messageShowMonitor;
        c1715000ucZ.getClass();
        ((ArrayList) c1715000ucZ.LIZ).remove(msg);
        if (!getScrollingToUnReadMsg()) {
            C1715990ueA c1715990ueA = (C1715990ueA) this.messageLoadPresenter;
            String str = c1715990ueA.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimplePaging ");
            sb.append(i);
            sb.append(" size = ");
            sb.append(i2);
            sb.append("foldMsgSize = ");
            sb.append(i3);
            IMLog.i(str, StringBuilderCache.release(sb));
            SimplePaging<Message> simplePaging = c1715990ueA.o;
            simplePaging.getClass();
            int i4 = i2 + i3;
            if (simplePaging.LJIIZILJ != i4) {
                simplePaging.LJIILLIIL = true;
                if (simplePaging.LJIJ) {
                    simplePaging.LIZ = 20;
                }
            }
            simplePaging.LJIIZILJ = i4;
            int i5 = simplePaging.LIZ;
            int i6 = i5 - i;
            int size = ((i5 + i) + 1) - ((ArrayList) simplePaging.LJIIL).size();
            String str2 = simplePaging.LJFF;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadAround [index] = ");
            sb2.append(i);
            sb2.append("  adapter size = ");
            sb2.append(i2);
            sb2.append("  prependItems = ");
            sb2.append(i6);
            sb2.append(",  foldMsgSize = ");
            sb2.append(i3);
            sb2.append(" mPrependItemsRequested = ");
            sb2.append(simplePaging.LJII);
            IMLog.i(str2, StringBuilderCache.release(sb2));
            int iMax = Math.max(i6, simplePaging.LJII);
            simplePaging.LJII = iMax;
            if (iMax > 0) {
                if (simplePaging.LJIILLIIL) {
                    String str3 = simplePaging.LJFF;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("schedulePrepend for ");
                    sb3.append(i);
                    IMLog.i(str3, StringBuilderCache.release(sb3));
                    simplePaging.LIZIZ();
                } else {
                    simplePaging.LJII = 0;
                    IMLog.i(simplePaging.LJFF, "disable load old");
                }
            }
            String str4 = simplePaging.LJI;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("loadAround [index] = ");
            sb4.append(i);
            sb4.append(" adapter size = ");
            sb4.append(i2);
            sb4.append("  appendItems = ");
            sb4.append(size);
            sb4.append(",  mAppendItemsRequested = ");
            sb4.append(simplePaging.LJIIIIZZ);
            sb4.append(", isUpSetNew = ");
            sb4.append(simplePaging.LJIIJJI);
            IMLog.i(str4, StringBuilderCache.release(sb4));
            int iMax2 = Math.max(size, simplePaging.LJIIIIZZ);
            simplePaging.LJIIIIZZ = iMax2;
            if (iMax2 > 0 && !simplePaging.LJIIJJI) {
                String str5 = simplePaging.LJI;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("scheduleAppend for ");
                sb5.append(i);
                IMLog.i(str5, StringBuilderCache.release(sb5));
                simplePaging.LIZ();
            }
        }
        AwemePreloadHandler mAwemePreloadHandler = getMAwemePreloadHandler();
        if (mAwemePreloadHandler != null && (c1714770ucC = mAwemePreloadHandler.LIZ) != null && (C1729080uzH.LIZ || C1729080uzH.LIZJ)) {
            AwemePreloadHandler awemePreloadHandler = c1714770ucC.a;
            awemePreloadHandler.getClass();
            if (C1729600v07.LJJIJ(msg)) {
                if (((ArrayList) awemePreloadHandler.LJII).isEmpty()) {
                    ((ArrayList) awemePreloadHandler.LJII).add(msg);
                    ((Handler) awemePreloadHandler.LJI.getValue()).postDelayed(awemePreloadHandler.LJIIJ, 800L);
                } else {
                    ((ArrayList) awemePreloadHandler.LJII).add(msg);
                }
            }
        }
        MsgCardCheckAndUpdateHelper msgCardCheckAndUpdateHelper = this.mAwemeCoverPreloadHandler;
        if (msgCardCheckAndUpdateHelper != null && (c1714760ucB = msgCardCheckAndUpdateHelper.LIZ) != null && RealTimeUpdateSetting.LIZ()) {
            MsgCardCheckAndUpdateHelper msgCardCheckAndUpdateHelper2 = c1714760ucB.a;
            Iterator it = ((ArrayList) msgCardCheckAndUpdateHelper2.LJI).iterator();
            while (it.hasNext()) {
                if (((InterfaceC1714930ucS) it.next()).LIZJ(msg)) {
                    if (((ArrayList) msgCardCheckAndUpdateHelper2.LJ).isEmpty()) {
                        ((ArrayList) msgCardCheckAndUpdateHelper2.LJ).add(msg);
                        ((Handler) msgCardCheckAndUpdateHelper2.LIZLLL.getValue()).postDelayed(msgCardCheckAndUpdateHelper2.LJFF, 800L);
                        return;
                    } else {
                        ((ArrayList) msgCardCheckAndUpdateHelper2.LJ).add(msg);
                        return;
                    }
                }
            }
        }
    }

    public final void addSystemMsgToDB(String tipsStr, SystemContent.Key[] keyArr, int i, boolean z, boolean z2) {
        long jCurrentTimeMillis;
        long orderIndex;
        long lastMessageIndex;
        Intrinsics.checkNotNullParameter(tipsStr, "tipsStr");
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message messageBuild = C20437114rG.LIZIZ.LIZ().build();
        messageBuild.setMsgType(1);
        messageBuild.setUuid(UUID.randomUUID().toString());
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getConversationId());
        if (conversationLJII != null) {
            Message lastMessage = conversationLJII.getLastMessage();
            if (lastMessage != null) {
                orderIndex = lastMessage.getOrderIndex() + 1;
            } else {
                orderIndex = 1;
            }
            messageBuild.setOrderIndex(orderIndex);
            if (lastMessage != null) {
                lastMessageIndex = lastMessage.getIndex();
            } else {
                lastMessageIndex = conversationLJII.getLastMessageIndex();
            }
            messageBuild.setIndex(lastMessageIndex + 1);
        } else {
            messageBuild.setOrderIndex(1L);
            messageBuild.setIndex(1L);
        }
        messageBuild.setConversationId(getConversationId());
        SystemContent systemContent = new SystemContent();
        systemContent.setTips(tipsStr);
        systemContent.setTemplate(keyArr);
        systemContent.setType(i);
        messageBuild.setContent(GsonUtil.LJIIJJI(systemContent));
        messageBuild.setSender(C568800MCl.LIZLLL());
        if (z2) {
            messageBuild.setCreatedAt(System.currentTimeMillis());
        } else {
            if (conversationLJII != null) {
                jCurrentTimeMillis = conversationLJII.getUpdatedTime() + 1;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            messageBuild.setCreatedAt(jCurrentTimeMillis);
            messageBuild.addLocalExt("awe:create_time", String.valueOf(System.currentTimeMillis()));
        }
        messageBuild.setMsgStatus(2);
        messageBuild.putLocalCache(-1, Boolean.TRUE);
        if (z) {
            C1736770vBg.LIZ(messageBuild, null, null, null);
            return;
        }
        List<Message> listLIZJ = this.mMessageModel.LIZJ();
        Intrinsics.checkNotNull(messageBuild);
        listLIZJ.add(messageBuild);
        this.mRefreshHandler.LIZJ.sendMessage(this.mRefreshHandler.LIZ(2));
    }

    public final void findAndJumpToSpecifiedMsg(final long j, final int i, final int i2, final boolean z, final Function2<? super Boolean, ? super IMError, Unit> function2) {
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        if (i2 > 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("findAndJumpToSpecifiedMsg findTimes > 1:");
            sb.append(i2);
            String strRelease = StringBuilderCache.release(sb);
            IMLog2.LJIIL(IMModuleTag.MESSAGE_ANCHOR, strRelease);
            if (function2 != null) {
                Boolean bool = Boolean.FALSE;
                IMError iMError = IMError.LIZIZ().LIZ;
                iMError.LIZJ = strRelease;
                function2.invoke(bool, iMError);
            }
            this.findAndJumpToSpecifiedMsgRunnable = null;
            return;
        }
        Pair<Boolean, Integer> pairDoFind = doFind(j);
        boolean zBooleanValue = pairDoFind.getFirst().booleanValue();
        int iIntValue = pairDoFind.getSecond().intValue();
        IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_ANCHOR;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doFind()= (");
        sb2.append(iIntValue);
        sb2.append(", ");
        sb2.append(zBooleanValue);
        sb2.append("),orderIdx=");
        sb2.append(j);
        sb2.append(",findTimes=");
        sb2.append(i2);
        IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb2));
        if (zBooleanValue && iIntValue >= 0) {
            int iDip2Px = ((int) UIUtils.dip2Px((Context) getInjectionAware().get(Context.class, null), 100.0f)) + ((int) UIUtils.dip2Px((Context) getInjectionAware().get(Context.class, null), i));
            int iFindMessagePositionByOrderIndex = findMessagePositionByOrderIndex(j, AdapterController.TypeEnum.IN_MEMORY);
            int iLIZJ = this.mAdapterController.LIZJ(iFindMessagePositionByOrderIndex);
            RecyclerView mRecyclerView = getMRecyclerView();
            if (mRecyclerView != null) {
                layoutManager = mRecyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if ((layoutManager instanceof ChatLinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                linearLayoutManager.scrollToPositionWithOffset(iIntValue, iDip2Px);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("findAndJumpToSpecifiedMsg: positionInAdapter=");
            sb3.append(iFindMessagePositionByOrderIndex);
            sb3.append(",switchPosition2=");
            sb3.append(iLIZJ);
            sb3.append(", pos=");
            sb3.append(iIntValue);
            sb3.append(", offest=");
            sb3.append(iDip2Px);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS9S0211000_34(this, (ChatListLogic) iIntValue, (int) z, (boolean) function2, (Function2<? super Boolean, ? super IMError, Unit>) 0));
            return;
        }
        if (i2 == 0) {
            this.sessionInfo.setTargetMsgOrderIndex(j);
            this.sessionInfo.setTargetMsgHighlight(false);
            this.mMessageModel.LJIIJ(j, new IRequestListener<List<? extends Message>>() { // from class: X.0Jht
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError2) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.MESSAGE_ANCHOR;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("handleClick-initMessageListByIndex error: ");
                    sb4.append(iMError2);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb4), null);
                    Function2<Boolean, IMError, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.FALSE, iMError2);
                    }
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(List<? extends Message> list) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.MESSAGE_ANCHOR;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("handleClick-initMessageListByIndex complete,findTimes=");
                    sb4.append(i2);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb4), null);
                    final ChatListLogic chatListLogic = this;
                    final long j2 = j;
                    final int i3 = i;
                    final int i4 = i2;
                    final boolean z2 = z;
                    final Function2<Boolean, IMError, Unit> function22 = function2;
                    chatListLogic.findAndJumpToSpecifiedMsgRunnable = new Runnable() { // from class: X.0Jhu
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            chatListLogic.findAndJumpToSpecifiedMsg(j2, i3, i4 + 1, z2, function22);
                        }
                    };
                }
            }, this.TAG$1);
            return;
        }
        IMLog2.LJIIJ(iMModuleTag, "handleClick-initMessageListByIndex error, not find", null);
    }

    public static /* synthetic */ boolean tryExpandScopeToNotifyRangeChanged$default(ChatListLogic chatListLogic, int i, int i2, Boolean bool, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 4) != 0) {
                bool = null;
            }
            return chatListLogic.tryExpandScopeToNotifyRangeChanged(i, i2, bool);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryExpandScopeToNotifyRangeChanged");
    }
}
