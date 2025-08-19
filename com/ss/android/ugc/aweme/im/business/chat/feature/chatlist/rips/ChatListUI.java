package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips;

import X.C0MGQ;
import X.C0MPX;
import X.C0MX6;
import X.C0O9E;
import X.C1299040jnf;
import X.C1702440uIJ;
import X.C1708080uRP;
import X.C1712500uYX;
import X.C1715470udK;
import X.C1720620uld;
import X.C1722370uoS;
import X.C1723450uqC;
import X.C1727070uw2;
import X.C1728090uxg;
import X.C1728220uxt;
import X.C1728670uyc;
import X.C1728680uyd;
import X.C1728740uyj;
import X.C1728770uym;
import X.C1728810uyq;
import X.C1728830uys;
import X.C1728870uyw;
import X.C1728950uz4;
import X.C1728990uz8;
import X.C1729060uzF;
import X.C1729090uzI;
import X.C1729330uzg;
import X.C1731240v2l;
import X.C1731460v37;
import X.C1737950vDa;
import X.C1737970vDc;
import X.C1740710vI2;
import X.C1751130vYq;
import X.C1751140vYr;
import X.C1754080vdb;
import X.C1754270vdu;
import X.C1838840xqJ;
import X.C1858430yLu;
import X.C1858640yMF;
import X.C319750CYo;
import X.C514500Jzp;
import X.C559490LqC;
import X.C559630LqQ;
import X.C573750MVm;
import X.C576540Mcb;
import X.C576550Mcc;
import X.InterfaceC1710720uVf;
import X.InterfaceC1714660uc1;
import X.InterfaceC1720030ukg;
import X.InterfaceC1728110uxi;
import X.InterfaceC1728980uz7;
import X.ViewTreeObserverOnGlobalLayoutListenerC1725820uu1;
import Y.AConsumerS100S0100000_13;
import Y.AObjectS171S0100000_34;
import Y.ASListenerS10S0200000_34;
import Y.ASListenerS23S0100000_34;
import Y.ATListenerS454S0200000_34;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.common.utils.UExKt;
import com.google.gson.JsonParseException;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMChatLongClickOptSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMIMExperienceOptTrack;
import com.ss.android.ugc.aweme.im.abtest.ABIMMsgFoldConfigSettings;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp;
import com.ss.android.ugc.aweme.im.abtest.ImHighlightBgOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SACombineApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SASuggestApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.fold.FoldStatus;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutTrackManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutTrackSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.chapter.ChapterShareMessageUpdateHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.collects.CollectsCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.GoodsMessageCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.GoodsShareCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.LiveChatChannelShareCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.ShareAwemeAnchorCommerceInfoHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.incentivechat.IncentiveInviteCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.mentioncomment.MediaCommentCardRequestHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.mentioncomment.MentionCommentCardRequestHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.poi.PoiMessageCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.webinvite.WebInviteCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellAdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIChatStatusServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.pineapple.PineappleVideoRedPacketViewModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.preload.CellHolderPreloader2;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.detail.FailBackScanStrategy;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.group.impl.business.album.cardrequest.SharedAlbumMediaCardRequestHandler;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMCFSaveStatusWithMsgSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatThreadPriorityOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cardrequest.DspMusicCardHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContentKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HotspotCommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.view.ChatDiggLayout;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.UpsetSettingsExtHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import com.ss.android.ugc.aweme.im.utils.CloseFriendRelationUtils;
import com.ss.android.ugc.aweme.im.widget.CustomRecyclerView;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImChatFpsReportUseNewExperiment;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS151S0101000_4;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class ChatListUI extends RipsUI<ChatListLogic, C1708080uRP> implements ListApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty aiChatStatusServiceLogic$delegate;
    public final ReadOnlyProperty businessServiceLogic$delegate;
    public final Lazy chatFpsHelperV2$delegate;
    public C0O9E chatListOnItemTouchListener;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public int curMarginBottom;
    public Integer currentVelocityY;
    public C1731460v37 fpsMobHelper;
    public final FpsTracer fpsTracer;
    public final Lazy iMVHBackgroundManager$delegate;
    public int liftedHeight;
    public final Lazy lostFrameMobHelper$delegate;
    public final AdapterController<Message> mAdapterController;
    public final ChatLinearLayoutManager mLinearLayoutManager;
    public CustomRecyclerView mRecyclerView;
    public final Lazy mRecyclerViewGestureDetector$delegate;
    public C1728990uz8 mScrollPreloadManager;
    public final Lazy messageCardRequestManager$delegate;
    public final ReadOnlyProperty panelApi$delegate;
    public C1728810uyq preBindWrapper;
    public final ReadOnlyProperty saCombineApi$delegate;
    public final ReadOnlyProperty saSuggestApi$delegate;
    public final SessionInfo sessionInfo;
    public final C1728670uyc simpleOnGestureListener;
    public C576540Mcb sireCellCachePool;
    public final C1728770uym smoothScroller;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final Integer getCurrentVelocityY() {
        return this.currentVelocityY;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi
    public int findFirstCompletelyItemPositionInScreen() {
        return this.mLinearLayoutManager.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi
    public int findFirstVisibleItemPosition() {
        return this.mLinearLayoutManager.findFirstVisibleItemPosition();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi
    public int findFirstVisibleItemPositionInScreen() {
        return this.mLinearLayoutManager.findFirstVisibleItemPositionInScreen();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi
    public int findLastCompletelyItemPositionInScreen() {
        return this.mLinearLayoutManager.LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi
    public int findLastVisibleItemPosition() {
        return this.mLinearLayoutManager.findLastVisibleItemPosition();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi
    public int findLastVisibleItemPositionInScreen() {
        return this.mLinearLayoutManager.findLastVisibleItemPositionInScreen();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi
    public Map<String, InterfaceC1720030ukg> getCellShowMap() {
        return this.mAdapterController.getCellShowMap();
    }

    private final AIChatStatusServiceLogic getAiChatStatusServiceLogic() {
        return (AIChatStatusServiceLogic) this.aiChatStatusServiceLogic$delegate.getValue(this, $$delegatedProperties[6]);
    }

    private final C1737950vDa getChatFpsHelperV2() {
        return (C1737950vDa) this.chatFpsHelperV2$delegate.getValue();
    }

    private final ChatRoomStateServiceLogic getChatRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final ChatBusinessServiceLogic getBusinessServiceLogic() {
        return (ChatBusinessServiceLogic) this.businessServiceLogic$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final C1722370uoS getIMVHBackgroundManager() {
        return (C1722370uoS) this.iMVHBackgroundManager$delegate.getValue();
    }

    public final C1737970vDc getLostFrameMobHelper() {
        return (C1737970vDc) this.lostFrameMobHelper$delegate.getValue();
    }

    public final CustomRecyclerView getMRecyclerView() {
        CustomRecyclerView customRecyclerView = this.mRecyclerView;
        if (customRecyclerView != null) {
            return customRecyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        return null;
    }

    public final GestureDetector getMRecyclerViewGestureDetector() {
        return (GestureDetector) this.mRecyclerViewGestureDetector$delegate.getValue();
    }

    public final MessageCardRequestManager getMessageCardRequestManager() {
        return (MessageCardRequestManager) this.messageCardRequestManager$delegate.getValue();
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi
    public int getRecyclerViewHeight() {
        if (this.mRecyclerView != null) {
            return getMRecyclerView().getHeight();
        }
        return 0;
    }

    public final SACombineApi getSaCombineApi() {
        return (SACombineApi) this.saCombineApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final SASuggestApi getSaSuggestApi() {
        return (SASuggestApi) this.saSuggestApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi
    public boolean hasFocusedViewInRecyclerView() {
        if (C1720620uld.LIZIZ(getMRecyclerView()) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        if (this.sessionInfo.isInPadMode()) {
            return R.layout.__res_0x7f0d16d4;
        }
        return R.layout.__res_0x7f0d16d5;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        this.mAdapterController.onResume();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        RipsDslKt.scopedData(this, new ALambdaS918S0100000_34(this, 177));
        C1737950vDa.LJIILIIL = 0;
        EventBusWrapper.register(this);
    }

    private final void injectParam() {
        Fragment fragment = (Fragment) getInjectionAware().get(Fragment.class, null);
        C1727070uw2.LIZ(fragment, "sessionInfo", getInjectionAware().get(SessionInfo.class, null));
        C1727070uw2.LIZ(fragment, "DelegateAdapter", this.mAdapterController);
        C1727070uw2.LIZ(fragment, "recycler_view", getMRecyclerView());
        C1727070uw2.LIZ(fragment, "message_card_request_manager", getMessageCardRequestManager());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi
    public boolean canScrollDown() {
        if (this.mRecyclerView != null) {
            boolean zCanScrollVertically = getMRecyclerView().canScrollVertically(1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canScrollDown:");
            sb.append(zCanScrollVertically);
            IMLog.e("GhostScroll", StringBuilderCache.release(sb));
            return zCanScrollVertically;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatListUI.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChatListUI.class, "saSuggestApi", "getSaSuggestApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/b2c/smartassistant/SASuggestApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChatListUI.class, "saCombineApi", "getSaCombineApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/b2c/smartassistant/SACombineApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ChatListUI.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ChatListUI.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ChatListUI.class, "businessServiceLogic", "getBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ChatListUI.class, "aiChatStatusServiceLogic", "getAiChatStatusServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/msgcell/common/content/root/ai/AIChatStatusServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl7);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0uzf] */
    private final void addScrollPreloadManager() {
        this.mScrollPreloadManager = new C1728990uz8(getMRecyclerView(), this.mAdapterController);
        final FailBackScanStrategy failBackScanStrategy = new FailBackScanStrategy(this.mAdapterController.getAdapter());
        final Activity activity = (Activity) getInjectionAware().get(Activity.class, null);
        ?? r3 = new C1729330uzg(activity, failBackScanStrategy) { // from class: X.0uzf
            public final FailBackScanStrategy LJIILJJIL;

            @Override // X.C1729330uzg, androidx.recyclerview.widget.RecyclerView.RecycledViewPool
            public final void putRecycledView(RecyclerView.ViewHolder viewHolder) {
                if (viewHolder == null) {
                    super.putRecycledView(viewHolder);
                    return;
                }
                C986390bfO c986390bfO = this.mScrap.get(viewHolder.getItemViewType());
                if (c986390bfO.LIZIZ == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fail back strategy by ");
                    sb.append(viewHolder.getItemViewType());
                    sb.append(' ');
                    IMLog.i("chat_room_scroll_preload_tag", StringBuilderCache.release(sb));
                    FailBackScanStrategy failBackScanStrategy2 = this.LJIILJJIL;
                    failBackScanStrategy2.LIZIZ = (C1729250uzY) failBackScanStrategy2.LIZ.getValue();
                    super.putRecycledView(viewHolder);
                    return;
                }
                if (c986390bfO.LIZ.size() >= c986390bfO.LIZIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("enlarge cache size ");
                    sb2.append(viewHolder.getItemViewType());
                    sb2.append(' ');
                    IMLog.i("chat_room_scroll_preload_tag", StringBuilderCache.release(sb2));
                    setMaxRecycledViews(viewHolder.getItemViewType(), 15);
                }
                super.putRecycledView(viewHolder);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(activity);
                C1704810uM8 layoutProvider = C1704810uM8.LIZ;
                Intrinsics.checkNotNullParameter(layoutProvider, "layoutProvider");
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(failBackScanStrategy, "strategy");
                this.LJIILJJIL = failBackScanStrategy;
            }
        };
        C1728680uyd c1728680uyd = C1728680uyd.LIZ;
        C1729090uzI c1729090uzI = new C1729090uzI(failBackScanStrategy, r3);
        C1728990uz8 c1728990uz8 = this.mScrollPreloadManager;
        if (c1728990uz8 != null && !c1728990uz8.LIZJ.contains(c1729090uzI)) {
            c1729090uzI.LJIIIIZZ(c1728990uz8.LIZ);
            c1728990uz8.LIZJ.add(c1729090uzI);
        }
        C1728990uz8 c1728990uz82 = this.mScrollPreloadManager;
        if (c1728990uz82 != null) {
            C1728950uz4 c1728950uz4 = new C1728950uz4();
            if (!c1728990uz82.LIZJ.contains(c1728950uz4)) {
                c1728950uz4.LIZ(c1728990uz82.LIZ);
                c1728990uz82.LIZJ.add(c1728950uz4);
            }
        }
        C1728990uz8 c1728990uz83 = this.mScrollPreloadManager;
        if (c1728990uz83 != null) {
            c1728990uz83.LIZ.addOnScrollListener(c1728990uz83.LJIIIZ);
            c1728990uz83.LJ.registerAdapterDataObserver(c1728990uz83.LJIIJ);
            c1728990uz83.LJIIJ.onChanged();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        int iLIZIZ;
        ImThreadPoolExecutor imThreadPoolExecutorLIZ;
        super.onAttach();
        C1728090uxg.LJII = System.currentTimeMillis();
        C1712500uYX c1712500uYX = C1712500uYX.LIZIZ;
        final InjectionAware ia = getInjectionAware();
        String cid = this.sessionInfo.getConversationId();
        c1712500uYX.getClass();
        Intrinsics.checkNotNullParameter(ia, "ia");
        Intrinsics.checkNotNullParameter(cid, "cid");
        C1712500uYX.LIZLLL = cid;
        List<Message> list = (List) ((LinkedHashMap) C1712500uYX.LIZJ).get(cid);
        if (list != null) {
            int screenHeight = (UIUtils.getScreenHeight(C1740710vI2.LIZJ()) - UExKt.LIZIZ(72)) - UExKt.LIZIZ(60);
            int i = 0;
            for (final Message message : list) {
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                Integer num = (Integer) ((LinkedHashMap) C1715470udK.LIZ).get(Integer.valueOf(message.getMsgType()));
                if (num != null) {
                    iLIZIZ = num.intValue();
                } else {
                    iLIZIZ = UExKt.LIZIZ(99);
                }
                if (i < screenHeight) {
                    booleanRef.element = true;
                    i += iLIZIZ;
                }
                if (ImEnterChatThreadPriorityOptExp.getIS_OPEN()) {
                    ImThreadManager imThreadManager = ImThreadManager.LIZ;
                    imThreadPoolExecutorLIZ = ImThreadManager.LIZJ();
                } else {
                    imThreadPoolExecutorLIZ = ImThreadManager.LIZ();
                }
                imThreadPoolExecutorLIZ.submit(new Runnable() { // from class: X.0ua6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CellInteract cellInteractLJI;
                        C577040MdP c577040MdP;
                        if (C1728090uxg.LIZJ == 0) {
                            C1728090uxg.LIZJ = System.currentTimeMillis();
                        }
                        try {
                            IMLog2.LIZ(ImPreloadHelper.LIZ, "startPreload cellinteract", null);
                            SplitDataEx<?> splitDataExLIZLLL = C1715240ucx.LIZ.LIZLLL(message);
                            if ((splitDataExLIZLLL instanceof C577040MdP) && (c577040MdP = (C577040MdP) splitDataExLIZLLL) != null) {
                                cellInteractLJI = c577040MdP.LJI(ia);
                                if (cellInteractLJI != null) {
                                    cellInteractLJI.LJIILIIL();
                                }
                                if (c577040MdP != null) {
                                    c577040MdP.LJFF = cellInteractLJI;
                                }
                            } else {
                                cellInteractLJI = null;
                            }
                            if (booleanRef.element && cellInteractLJI != null) {
                                Lazy lazy = CellHolderPreloader2.LIZ;
                                int type = cellInteractLJI.getType();
                                C0MXR<?> c0mxr = cellInteractLJI.b;
                                Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx<*>");
                                CellHolderPreloader2.LIZ(type, ((SplitDataEx) c0mxr).LJIIIIZZ());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.pre1.loa.CellInteractPreloader$onAttach$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            StackTraceElement[] stackTrace = e.getStackTrace();
                            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                            for (StackTraceElement stackTraceElement : stackTrace) {
                                IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("cacheInteract error -> ");
                                sb.append(stackTraceElement);
                                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                            }
                        }
                    }
                });
            }
        }
    }

    public final void onLongClick() {
        AIChatStatusServiceLogic aiChatStatusServiceLogic;
        MutableLiveData<Integer> mutableLiveDataLJIIZILJ;
        Integer value;
        Integer numValueOf;
        IMUser fromUser;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LIZLLL || platformAbility.getAccount().LJI()) {
            return;
        }
        SessionInfo sessionInfo = this.sessionInfo;
        if ((!(sessionInfo instanceof SingleSessionInfo) || (fromUser = ((SingleSessionInfo) sessionInfo).getFromUser()) == null || fromUser.isOverSeaUser() != 1) && !this.sessionInfo.getFromHalfScreen()) {
            ChatRoomStateServiceLogic chatRoomStateServiceLogic = getChatRoomStateServiceLogic();
            if ((chatRoomStateServiceLogic != null && !chatRoomStateServiceLogic.LJIJI(ChatRoomState.NORMAL)) || this.sessionInfo.isThreadChat()) {
                return;
            }
            if (this.sessionInfo.isGroupChat()) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                if (!GroupConfigsManager.LLIIJI(conversationLJII) || !GroupConfigsManager.LJJLIIIJLJLI(conversationLJII)) {
                    return;
                }
            } else if (!this.sessionInfo.isConsultChat() && !this.sessionInfo.isFormatChat()) {
                if (ConversationExtKt.LLJJJ(this.sessionInfo) && (aiChatStatusServiceLogic = getAiChatStatusServiceLogic()) != null && (mutableLiveDataLJIIZILJ = aiChatStatusServiceLogic.LJIIZILJ()) != null && (value = mutableLiveDataLJIIZILJ.getValue()) != null && value.intValue() == 0) {
                    return;
                }
            } else {
                return;
            }
            AhaUtil.Companion.getClass();
            Hardware.LIZ.vibrate().getClass();
            C559490LqC.LIZIZ(25L);
            Context context = getMRecyclerView().getContext();
            String uid = null;
            if ((context instanceof FragmentActivity) && context != null) {
                if (IMMsgSupportBubbleExp.LIZ()) {
                    IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                    String conversationId = this.sessionInfo.getConversationId();
                    HashMap<String, String> map = new HashMap<>();
                    map.put("enter_from", "chat");
                    map.put("chat_type", String.valueOf(this.sessionInfo.getChatType()));
                    IMUser singleChatFromUser = this.sessionInfo.getSingleChatFromUser();
                    if (singleChatFromUser != null) {
                        numValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
                    } else {
                        numValueOf = null;
                    }
                    map.put("relation_tag", String.valueOf(numValueOf));
                    map.put("conversation_id", this.sessionInfo.getConversationId());
                    IMUser singleChatFromUser2 = this.sessionInfo.getSingleChatFromUser();
                    if (singleChatFromUser2 != null) {
                        uid = singleChatFromUser2.getUid();
                    }
                    map.put("to_user_id", String.valueOf(uid));
                    iChatRoomServiceLIZIZ.LJIL(context, conversationId, map);
                    return;
                }
                if (C1754270vdu.LIZIZ().LJLLJ()) {
                    C1754270vdu.LIZIZ().LLJ(context, this.sessionInfo.getConversationId(), "chat");
                } else {
                    C1754270vdu.LIZIZ().LJJI(context, this.sessionInfo.getConversationId(), "chat", null, C1728220uxt.LIZJ(this, 5));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() throws JSONException {
        super.onDestroy();
        getMRecyclerView().setAdapter(null);
        if (getMRecyclerView().getRecycledViewPool() instanceof C1728870uyw) {
            RecyclerView.RecycledViewPool recycledViewPool = getMRecyclerView().getRecycledViewPool();
            Intrinsics.checkNotNull(recycledViewPool, "null cannot be cast to non-null type androidx.recyclerview.widget.ChatRecyclerViewPool");
            C1728870uyw c1728870uyw = (C1728870uyw) recycledViewPool;
            for (Map.Entry entry : ((LinkedHashMap) c1728870uyw.LIZIZ).entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                long jLongValue = ((Number) entry.getValue()).longValue() / 1000000;
                String strLIZ = C1702440uIJ.LIZ.LIZ(iIntValue);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("view_type", iIntValue);
                jSONObject.put(Scene.SCENE_SERVICE, "message_list");
                jSONObject.put("data_class", strLIZ);
                jSONObject.put("use_time", jLongValue);
                jSONObject.put("operation", "bind");
                C1754080vdb.LIZIZ("im_view_holder_performance", jSONObject);
            }
            for (Map.Entry entry2 : ((LinkedHashMap) c1728870uyw.LIZJ).entrySet()) {
                int iIntValue2 = ((Number) entry2.getKey()).intValue();
                long jLongValue2 = ((Number) entry2.getValue()).longValue() / 1000000;
                String strLIZ2 = C1702440uIJ.LIZ.LIZ(iIntValue2);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("view_type", iIntValue2);
                jSONObject2.put(Scene.SCENE_SERVICE, "message_list");
                jSONObject2.put("data_class", strLIZ2);
                jSONObject2.put("use_time", jLongValue2);
                jSONObject2.put("operation", "create");
                C1754080vdb.LIZIZ("im_view_holder_performance", jSONObject2);
            }
        }
        getMRecyclerView().clearOnScrollListeners();
        C576540Mcb c576540Mcb = this.sireCellCachePool;
        if (c576540Mcb != null) {
            Iterator<Integer> it = RangesKt___RangesKt.until(0, c576540Mcb.LIZ.size()).iterator();
            while (it.hasNext()) {
                ((ArrayList) c576540Mcb.LIZ.valueAt(((IntIterator) it).nextInt()).LIZ).clear();
            }
        }
        this.mAdapterController.onDestroy();
        C1728990uz8 c1728990uz8 = this.mScrollPreloadManager;
        if (c1728990uz8 != null) {
            Iterator<InterfaceC1728980uz7> it2 = c1728990uz8.LIZJ.iterator();
            while (it2.hasNext()) {
                it2.next().onDestroy();
            }
        }
        C1722370uoS iMVHBackgroundManager = getIMVHBackgroundManager();
        if (iMVHBackgroundManager != null) {
            EventBusWrapper.unregister(iMVHBackgroundManager);
            ((ArrayList) iMVHBackgroundManager.LIZJ).clear();
        }
        if (ImChatFpsReportUseNewExperiment.LIZ()) {
            getChatFpsHelperV2().LJ();
        }
        EventBusWrapper.unregister(this);
        PineappleVideoRedPacketViewModel pineappleVideoRedPacketViewModelLIZ = C1729060uzF.LIZ((Context) getInjectionAware().get(Context.class, null));
        if (pineappleVideoRedPacketViewModelLIZ != null) {
            ((HashSet) pineappleVideoRedPacketViewModelLIZ.c.getValue()).clear();
            pineappleVideoRedPacketViewModelLIZ.b.clear();
            pineappleVideoRedPacketViewModelLIZ.d = null;
            pineappleVideoRedPacketViewModelLIZ.e = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mMissCache = ");
        sb.append(C1728090uxg.LIZ);
        sb.append("， mTotalCount = ");
        sb.append(C1728090uxg.LIZIZ);
        sb.append(", miss = ");
        sb.append(C1728090uxg.LIZ / C1728090uxg.LIZIZ);
        sb.append(", start preload use = ");
        sb.append(C1728090uxg.LIZJ - C1728090uxg.LJII);
        sb.append(", preload cost = ");
        sb.append(C1728090uxg.LIZLLL - C1728090uxg.LIZJ);
        sb.append(", preload end with = ");
        sb.append(C1728090uxg.LIZLLL - C1728090uxg.LJII);
        sb.append(", layout in ");
        sb.append(C1728090uxg.LJFF - C1728090uxg.LJII);
        sb.append(", concurrency use = ");
        sb.append(C1728090uxg.LJ - C1728090uxg.LJII);
        sb.append(", compute data use ");
        sb.append(C1728090uxg.LJFF - C1728090uxg.LJ);
        sb.append(", layout&bind use ");
        sb.append(C1728090uxg.LJI - C1728090uxg.LJFF);
        sb.append(", total time = ");
        sb.append(C1728090uxg.LJI - C1728090uxg.LJIIIIZZ);
        IMLog.i("CellPerformanceTracking", StringBuilderCache.release(sb));
        C1728090uxg.LIZ = 0;
        C1728090uxg.LIZIZ = 0;
        C1728090uxg.LIZJ = 0L;
        C1728090uxg.LIZLLL = 0L;
        C1728090uxg.LJFF = 0L;
        C1728090uxg.LJ = 0L;
        C1728090uxg.LJII = 0L;
        C1728090uxg.LJIIIIZZ = 0L;
        C1728090uxg.LJI = 0L;
        PlatformAbility.LIZIZ.getBullet().clearBulletCache(this.sessionInfo.getConversationId());
    }

    public final void setCurrentVelocityY(Integer num) {
        this.currentVelocityY = num;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi
    public void scrollToPosition(int i) {
        getMRecyclerView().scrollToPosition(i);
    }

    public final void setMRecyclerView(CustomRecyclerView customRecyclerView) {
        Intrinsics.checkNotNullParameter(customRecyclerView, "<set-?>");
        this.mRecyclerView = customRecyclerView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi
    public void addOnScrollListener(RecyclerView.OnScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getMRecyclerView().addOnScrollListener(listener);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi
    public RecyclerView.ViewHolder findViewHolderByPosition(int i) {
        return getMRecyclerView().findViewHolderForAdapterPosition(this.mAdapterController.switchPositionInAdapter(i));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi
    public void highLightViewHolderByPosition(final int i) {
        TimonTransmit.android_view_View_post(getMRecyclerView(), new Runnable() { // from class: X.0uct
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C1702830uIw c1702830uIw;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.a.getMRecyclerView().findViewHolderForAdapterPosition(i);
                if ((viewHolderFindViewHolderForAdapterPosition instanceof C1702830uIw) && (c1702830uIw = (C1702830uIw) viewHolderFindViewHolderForAdapterPosition) != null) {
                    if (((Boolean) ImHighlightBgOptExp.LIZ.getValue()).booleanValue()) {
                        View view = c1702830uIw.itemView;
                        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getResources(), R.color.__res_0x7f06002e));
                    } else {
                        View view2 = c1702830uIw.itemView;
                        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view2.getResources(), R.color.__res_0x7f060040));
                    }
                    TimonTransmit.android_view_View_postDelayed(c1702830uIw.itemView, new Runnable() { // from class: X.0uVs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c1702830uIw.itemView.setBackgroundColor(0);
                        }
                    }, 250L);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onHidden(boolean z) {
        super.onHidden(z);
        if (!z) {
            this.mAdapterController.onHidden(z);
        }
    }

    public void dispatchScrollStateChangeToDomino(int i) {
        C1728740uyj c1728740uyj = C1728740uyj.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    c1728740uyj.LIZJ();
                    return;
                }
                return;
            }
            c1728740uyj.LIZ();
            return;
        }
        c1728740uyj.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi
    public void scrollToBottom(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        getMRecyclerView().stopScroll();
        this.mLinearLayoutManager.scrollToBottom(from);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0MGQ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.sessionInfo.isSameConversation(event.LIZIZ)) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = getMRecyclerView().getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() == event.LIZ) {
            getMRecyclerView().smoothScrollToPosition(event.LIZ);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(final C1299040jnf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.sessionInfo.isSameConversation(event.LIZIZ)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handling LiftChatListEvent. height=");
        sb.append(event.LIZ);
        IMLog.i("cardToKeyboardSafeDistance", StringBuilderCache.release(sb));
        int i = event.LIZ;
        if (i != Integer.MIN_VALUE) {
            this.liftedHeight += i;
            int iComputeVerticalScrollRange = (getMRecyclerView().computeVerticalScrollRange() - getMRecyclerView().computeVerticalScrollOffset()) - getMRecyclerView().computeVerticalScrollExtent();
            int i2 = event.LIZ;
            if (iComputeVerticalScrollRange < i2) {
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0uyf
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        this.a.getMRecyclerView().smoothScrollBy(0, event.LIZ, null, 100);
                        ViewTreeObserver viewTreeObserver = this.a.getMRecyclerView().getViewTreeObserver();
                        if (viewTreeObserver != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
                        }
                    }
                };
                this.curMarginBottom += i2 - iComputeVerticalScrollRange;
                ViewTreeObserver viewTreeObserver = getMRecyclerView().getViewTreeObserver();
                if (viewTreeObserver != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, onGlobalLayoutListener);
                }
                IMViewExtKt.setBottomMargin(getMRecyclerView(), this.curMarginBottom);
                return;
            }
            getMRecyclerView().smoothScrollBy(0, event.LIZ, null, 100);
            return;
        }
        if (this.curMarginBottom != 0) {
            IMViewExtKt.setBottomMargin(getMRecyclerView(), 0);
            this.curMarginBottom = 0;
        }
        this.liftedHeight = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v37, types: [X.0uym] */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.0uyc] */
    public ChatListUI(InterfaceC1728110uxi ripsContext) {
        ChatLinearLayoutManager chatLinearLayoutManager;
        super(ripsContext, false, false, TaskPriority.High, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.mAdapterController = new CellAdapterController(ripsContext.LJI(), (Context) getInjectionAware().get(Context.class, null), (SessionInfo) getInjectionAware().get(SessionInfo.class, null), ripsContext.LJ(), true);
        this.panelApi$delegate = getInjectionAware().LJI(this, PanelApi.class, null);
        this.saSuggestApi$delegate = getInjectionAware().LJIIIZ(this, SASuggestApi.class, null);
        this.saCombineApi$delegate = getInjectionAware().LJIIIZ(this, SACombineApi.class, null);
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.businessServiceLogic$delegate = getInjectionAware().LJI(this, ChatBusinessServiceLogic.class, null);
        this.aiChatStatusServiceLogic$delegate = getInjectionAware().LJI(this, AIChatStatusServiceLogic.class, null);
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.sessionInfo = sessionInfo;
        if (((Boolean) ChatLinearLayoutTrackSettings.LIZ.getValue()).booleanValue()) {
            chatLinearLayoutManager = new ChatLinearLayoutTrackManager((Context) getInjectionAware().get(Context.class, null), sessionInfo.getConversationId());
        } else {
            chatLinearLayoutManager = new ChatLinearLayoutManager((Context) getInjectionAware().get(Context.class, null), sessionInfo.getConversationId());
        }
        this.mLinearLayoutManager = chatLinearLayoutManager;
        this.messageCardRequestManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 221));
        this.lostFrameMobHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(319));
        FpsTracer fpsTracer = new FpsTracer("message_list");
        if (!ImChatFpsReportUseNewExperiment.LIZ()) {
            fpsTracer.setDropFrameCallback(new FpsTracer.IDropFrameCallback() { // from class: X.0uye
                @Override // com.bytedance.apm.trace.fps.FpsTracer.IDropFrameCallback
                public final void LIZ(JSONObject jSONObject) {
                    C1737970vDc lostFrameMobHelper = this.LIZ.getLostFrameMobHelper();
                    Intrinsics.checkNotNull(jSONObject);
                    C1737970vDc.LIZ(lostFrameMobHelper, jSONObject, "message_list", this.LIZ.getSessionInfo(), this.LIZ.mAdapterController.LJIJI(AdapterController.TypeEnum.IN_MEMORY), false, 16);
                }
            });
            fpsTracer.setIFPSCallBack(new FpsTracer.IFPSCallBack() { // from class: X.0uyh
                @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
                public final void fpsCallBack(double d) {
                    this.LIZ.getLostFrameMobHelper().LIZJ = d;
                }
            });
        }
        this.fpsTracer = fpsTracer;
        this.chatFpsHelperV2$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 218));
        this.iMVHBackgroundManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 219));
        final Context context = (Context) getInjectionAware().get(Context.class, null);
        this.smoothScroller = new LinearSmoothScroller(context) { // from class: X.0uym
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int getVerticalSnapPreference() {
                return -1;
            }
        };
        this.simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: X.0uyc
            public final int a = 600;
            public final int b = 1000;

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return super.onDown(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.c.onLongClick();
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                InputMethodManager inputMethodManager;
                Intrinsics.checkNotNullParameter(e, "e");
                if (C1720620uld.LIZ(this.c.getRootView())) {
                    Object systemService = ((Context) this.c.getInjectionAware().get(Context.class, null)).getSystemService("input_method");
                    if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                        ChatListUI chatListUI = this.c;
                        inputMethodManager.hideSoftInputFromWindow(chatListUI.getRootView().getWindowToken(), 0);
                        View viewLIZIZ = C1720620uld.LIZIZ(chatListUI.getRootView());
                        if (viewLIZIZ != null) {
                            viewLIZIZ.clearFocus();
                        }
                    }
                } else {
                    PanelApi panelApi = this.c.getPanelApi();
                    if (panelApi != null) {
                        panelApi.resetPanel(1, "GestureDetector", true, true);
                    }
                    SASuggestApi saSuggestApi = this.c.getSaSuggestApi();
                    if (saSuggestApi != null) {
                        saSuggestApi.onTouchTap();
                    }
                    SACombineApi saCombineApi = this.c.getSaCombineApi();
                    if (saCombineApi != null) {
                        saCombineApi.onTouchTap();
                    }
                }
                return onSingleTapConfirmed(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                float x;
                Conversation conversationLJII;
                Intrinsics.checkNotNullParameter(e2, "e2");
                float y = 0.0f;
                if (motionEvent != null) {
                    x = motionEvent.getX();
                } else {
                    x = 0.0f;
                }
                float x2 = e2.getX();
                if (motionEvent != null) {
                    y = motionEvent.getY();
                }
                float y2 = e2.getY();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(x);
                sb.append('-');
                sb.append(x2);
                sb.append(' ');
                sb.append(y);
                sb.append('-');
                sb.append(y2);
                sb.append(' ');
                sb.append(f);
                sb.append('-');
                sb.append(f2);
                IMLog.LIZ(StringBuilderCache.release(sb));
                this.c.getLogic().trySlideLeft(x, x2, y, y2, f);
                if (x - x2 > this.a && Math.abs(f) > this.b && Math.abs(y - y2) < this.a && (conversationLJII = C1723450uqC.LIZ().LJII(this.c.getSessionInfo().getConversationId())) != null) {
                    GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                    Function2 function2LJJIIJZLJL = GroupConfigsManager.LJJIIJZLJL(conversationLJII);
                    if (function2LJJIIJZLJL != null) {
                        function2LJJIIJZLJL.invoke(conversationLJII, this.c.getInjectionAware().get(Context.class, null));
                    }
                }
                return super.onFling(motionEvent, e2, f, f2);
            }
        };
        this.mRecyclerViewGestureDetector$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS865S0100000_34(this, 220));
    }

    /* JADX WARN: Type inference failed for: r0v78, types: [X.0Mlh] */
    /* JADX WARN: Type inference failed for: r1v41, types: [X.0uyg, androidx.recyclerview.widget.RecyclerView$AdapterDataObserver] */
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        CustomRecyclerView mRecyclerView;
        ConversationSettingInfo settingInfo;
        ConversationSettingInfo settingInfo2;
        Map<String, String> ext;
        String str;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.vp6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setMRecyclerView((CustomRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        getRipsContext().LJI().LIZLLL(RecyclerView.class, getMRecyclerView(), null);
        injectParam();
        ChatDiggLayout chatDiggLayout = (ChatDiggLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.ix9);
        if (chatDiggLayout == null) {
            chatDiggLayout = (ChatDiggLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.ix8);
        }
        final CustomRecyclerView mRecyclerView2 = getMRecyclerView();
        PineappleVideoRedPacketViewModel pineappleVideoRedPacketViewModelLIZ = C1729060uzF.LIZ((Context) getInjectionAware().get(Context.class, null));
        if (pineappleVideoRedPacketViewModelLIZ != null) {
            LifecycleOwner owner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
            CustomRecyclerView rv = getMRecyclerView();
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(rv, "rv");
            pineappleVideoRedPacketViewModelLIZ.d = owner;
            pineappleVideoRedPacketViewModelLIZ.e = rv;
        }
        mRecyclerView2.setClickable(true);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator(this) { // from class: X.0uyt
            @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
            public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
                BasicViewHolder basicViewHolder;
                Message messageZ2;
                if ((viewHolder instanceof BasicViewHolder) && (basicViewHolder = (BasicViewHolder) viewHolder) != null && (messageZ2 = basicViewHolder.Z2()) != null && basicViewHolder.y3() && (messageZ2.getMsgStatus() == 1 || messageZ2.getMsgStatus() == 0)) {
                    Context context = basicViewHolder.itemView.getContext();
                    if (context instanceof FragmentActivity) {
                        C1711120uWJ c1711120uWJLIZ = C579690Mhg.LIZ((FragmentActivity) context);
                        c1711120uWJLIZ.getClass();
                        if (((List) c1711120uWJLIZ.a.LIZIZ.getValue()).indexOf(messageZ2) == 0) {
                            C1728860uyv c1728860uyv = C1728850uyu.LIZ;
                            setAddDuration(c1728860uyv.LIZ());
                            setMoveDuration(c1728860uyv.LIZIZ());
                            boolean zAnimateAdd = super.animateAdd(viewHolder);
                            if (zAnimateAdd) {
                                basicViewHolder.itemView.setAlpha(1.0f);
                            }
                            return zAnimateAdd;
                        }
                    }
                }
                setAddDuration(120L);
                setMoveDuration(250L);
                return super.animateAdd(viewHolder);
            }

            @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
            public final boolean animateChange(RecyclerView.ViewHolder oldHolder, RecyclerView.ViewHolder newHolder, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(oldHolder, "oldHolder");
                Intrinsics.checkNotNullParameter(newHolder, "newHolder");
                if (oldHolder == newHolder) {
                    return super.animateChange(oldHolder, newHolder, i, i2, i3, i4);
                }
                oldHolder.itemView.animate().cancel();
                newHolder.itemView.animate().cancel();
                oldHolder.itemView.animate().alpha(0.0f).setDuration(125L).start();
                return true;
            }
        };
        defaultItemAnimator.setSupportsChangeAnimations(false);
        mRecyclerView2.setItemAnimator(defaultItemAnimator);
        this.mLinearLayoutManager.f = getLogic().supportThread();
        ChatLinearLayoutManager chatLinearLayoutManager = this.mLinearLayoutManager;
        chatLinearLayoutManager.setReverseLayout(false);
        chatLinearLayoutManager.setStackFromEnd(true);
        C319750CYo c319750CYo = (C319750CYo) ABIMMsgFoldConfigSettings.LIZIZ.getValue();
        if (c319750CYo != null && Intrinsics.areEqual(c319750CYo.LIZIZ(), Boolean.TRUE) && this.sessionInfo.getTargetMsgOrderIndex() != 0) {
            chatLinearLayoutManager.LJJ(false);
        }
        mRecyclerView2.setLayoutManager(chatLinearLayoutManager);
        mRecyclerView2.setVerticalScrollBarEnabled(true);
        mRecyclerView2.setScrollBarStyle(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
        mRecyclerView2.setAdapter(this.mAdapterController.getAdapter());
        mRecyclerView2.requestDisallowInterceptTouchEvent(true);
        if (((C1728830uys) ABIMChatLongClickOptSetting.LIZIZ.getValue()).LIZIZ()) {
            getMRecyclerViewGestureDetector().setIsLongpressEnabled(false);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(mRecyclerView2, new ATListenerS454S0200000_34(mRecyclerView2, this, 1));
        mRecyclerView2.setOnFlingListener(new RecyclerView.OnFlingListener() { // from class: X.0uyi
            @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
            public final boolean onFling(int i, int i2) {
                this.LIZ.setCurrentVelocityY(Integer.valueOf(i2));
                return false;
            }
        });
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final ChatDiggLayout chatDiggLayout2 = chatDiggLayout;
        mRecyclerView2.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListUI$onViewCreated$2$6
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, i);
                MessageCardRequestManager messageCardRequestManager = this.a.getMessageCardRequestManager();
                if (i == 0) {
                    messageCardRequestManager.LJIIIZ();
                } else {
                    messageCardRequestManager.getClass();
                }
                if (i != 0) {
                    if (i == 1) {
                        if (booleanRef.element) {
                            List<Long> list = ImDropMonitor.LIZ;
                            ImDropMonitor.LJIIIIZZ("first_scroll", ProfileManager.VERSION);
                            booleanRef.element = false;
                        }
                        PlatformAbility.LIZIZ.getPerfOpt().LJJIJIIJI().LJJIIZI();
                        if (C1720620uld.LIZ(mRecyclerView2.getRootView())) {
                            InputMethodManager inputMethodManager = (InputMethodManager) ContextCompat.getSystemService((Context) this.a.getInjectionAware().get(Context.class, null), InputMethodManager.class);
                            if (inputMethodManager != null) {
                                CustomRecyclerView customRecyclerView = mRecyclerView2;
                                inputMethodManager.hideSoftInputFromWindow(customRecyclerView.getRootView().getWindowToken(), 0);
                                View viewLIZIZ = C1720620uld.LIZIZ(customRecyclerView.getRootView());
                                if (viewLIZIZ != null) {
                                    viewLIZIZ.clearFocus();
                                }
                            }
                        } else {
                            PanelApi panelApi = this.a.getPanelApi();
                            if (panelApi != null) {
                                panelApi.resetPanel(0, "onScrollStateChange", true, false);
                            }
                        }
                    }
                } else {
                    PlatformAbility.LIZIZ.getPerfOpt().LJJIJIIJI().LJIILLIIL();
                    intRef.element = 0;
                }
                this.a.getLogic().onScrollStateChange(recyclerView, i);
                this.a.dispatchScrollStateChangeToDomino(i);
                if (i == 0) {
                    this.a.getClass();
                    try {
                        this.a.getClass();
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.chatlist.ri.ChatListUI$onViewCreated$2$6", "oscr1sta1cha1", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 12);
                        return;
                    }
                }
                this.a.getClass();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, i, i2);
                Ref.IntRef intRef2 = intRef;
                intRef2.element = Math.max(intRef2.element, i2);
                List<Long> list = ImDropMonitor.LIZ;
                ImDropMonitor.LJIIIIZZ("max_scroll", String.valueOf(intRef.element));
                ImDropMonitor.LJFF(ActionType.CHAT_LIST_SCROLL_OBSERVE, new ALambdaS151S0101000_4(chatDiggLayout2, i2, 4), null);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(mRecyclerView2.getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC1725820uu1(this, mRecyclerView2));
        addScrollPreloadManager();
        mRecyclerView2.getRecycledViewPool().setMaxRecycledViews(C1731240v2l.LIZLLL(C573750MVm.class), 5);
        mRecyclerView2.getRecycledViewPool().setMaxRecycledViews(C1731240v2l.LJ(C573750MVm.class), 5);
        mRecyclerView2.getRecycledViewPool().setMaxRecycledViews(C1731240v2l.LIZLLL(C0MX6.class), 0);
        mRecyclerView2.getRecycledViewPool().setMaxRecycledViews(C1731240v2l.LJ(C0MX6.class), 0);
        mRecyclerView2.setHandle(getLogic());
        C1731460v37 c1731460v37 = new C1731460v37("message_list", getMRecyclerView(), AFLambdaS392S0000000_34.get$arr$(46));
        this.fpsMobHelper = c1731460v37;
        c1731460v37.LIZIZ();
        if (ImChatFpsReportUseNewExperiment.LIZ()) {
            C1737950vDa chatFpsHelperV2 = getChatFpsHelperV2();
            CustomRecyclerView recyclerView = getMRecyclerView();
            chatFpsHelperV2.getClass();
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            chatFpsHelperV2.LIZLLL(recyclerView);
            recyclerView.addOnScrollListener(new ASListenerS23S0100000_34(chatFpsHelperV2, 16));
        } else {
            final C1737970vDc lostFrameMobHelper = getLostFrameMobHelper();
            final FpsTracer fpsTracer = this.fpsTracer;
            CustomRecyclerView recyclerView2 = getMRecyclerView();
            final String conversationId = this.sessionInfo.getConversationId();
            lostFrameMobHelper.getClass();
            Intrinsics.checkNotNullParameter(fpsTracer, "fpsTracer");
            Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            recyclerView2.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0uzB
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView3, int i) {
                    Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                    if (i != 0) {
                        if (i != 1) {
                            if (!lostFrameMobHelper.LIZLLL) {
                                C1738040vDj.LIZIZ();
                                fpsTracer.start();
                                C1729010uzA.LIZIZ = new C1729030uzC();
                                C1729010uzA.LIZLLL = true;
                                PlatformAbility.LIZIZ.getBullet().LJFF(conversationId);
                                lostFrameMobHelper.LIZLLL = true;
                                return;
                            }
                            return;
                        }
                        if (lostFrameMobHelper.LIZLLL) {
                            return;
                        }
                        C1738040vDj.LIZIZ();
                        fpsTracer.start();
                        C1729010uzA.LIZIZ = new C1729030uzC();
                        C1729010uzA.LIZLLL = true;
                        PlatformAbility.LIZIZ.getBullet().LJFF(conversationId);
                        lostFrameMobHelper.LIZLLL = true;
                        return;
                    }
                    fpsTracer.stop();
                    C1738040vDj.LIZ();
                    C1729030uzC c1729030uzC = C1729010uzA.LIZIZ;
                    C1729010uzA.LIZJ = c1729030uzC;
                    c1729030uzC.LIZIZ = System.currentTimeMillis();
                    C1729010uzA.LIZLLL = false;
                    lostFrameMobHelper.LIZLLL = false;
                }
            });
        }
        final MessageCardRequestManager messageCardRequestManager = getMessageCardRequestManager();
        AdapterController<Message> adapterController = this.mAdapterController;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
        ChatLinearLayoutManager chatLinearLayoutManager2 = this.mLinearLayoutManager;
        messageCardRequestManager.getClass();
        EventBusWrapper.register(messageCardRequestManager);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        DspMusicCardHandler dspMusicCardHandlerLIZIZ = platformAbility.getDsp().LIZIZ();
        if ((dspMusicCardHandlerLIZIZ instanceof AbsMessageCardRequestHandler) && dspMusicCardHandlerLIZIZ != null && dspMusicCardHandlerLIZIZ.LJIIIZ()) {
            messageCardRequestManager.h.add(dspMusicCardHandlerLIZIZ);
        }
        PoiMessageCardHandler poiMessageCardHandler = new PoiMessageCardHandler();
        if (poiMessageCardHandler.LJIIIZ()) {
            messageCardRequestManager.h.add(poiMessageCardHandler);
        }
        GoodsMessageCardHandler goodsMessageCardHandler = new GoodsMessageCardHandler();
        if (goodsMessageCardHandler.LJIIIZ()) {
            messageCardRequestManager.h.add(goodsMessageCardHandler);
        }
        C0MPX c0mpx = new C0MPX();
        if (c0mpx.LJIIIZ()) {
            messageCardRequestManager.h.add(c0mpx);
        }
        AbsMessageCardRequestHandler absMessageCardRequestHandler = new AbsMessageCardRequestHandler() { // from class: X.0MPa
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final C20453214tr LJIIJJI() {
                C20453214tr c20453214tr = new C20453214tr();
                c20453214tr.LJI(120);
                c20453214tr.LJII(1);
                c20453214tr.LJIIIIZZ(300);
                c20453214tr.LJIIJ(0);
                return c20453214tr;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final boolean LIZ(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                if (message.getMsgType() == 120) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final String LJFF(Message message) {
                HotspotCommentShareContent hotspotCommentShareContent;
                String commentId;
                Intrinsics.checkNotNullParameter(message, "message");
                BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                if (!(baseContentLIZ instanceof HotspotCommentShareContent) || (hotspotCommentShareContent = (HotspotCommentShareContent) baseContentLIZ) == null || (commentId = hotspotCommentShareContent.getCommentId()) == null) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                }
                return commentId;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final List<Disposable> LJIIL(List<Message> messages) {
                String strLJIIJJI;
                HotspotCommentShareContent hotspotCommentShareContent;
                String commentId;
                Intrinsics.checkNotNullParameter(messages, "messages");
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Long lValueOf = 0L;
                for (Message message : messages) {
                    lValueOf = Long.valueOf(message.getConversationShortId());
                    BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                    String hotspotId = null;
                    if (baseContentLIZ instanceof HotspotCommentShareContent) {
                        hotspotCommentShareContent = (HotspotCommentShareContent) baseContentLIZ;
                    } else {
                        hotspotCommentShareContent = null;
                    }
                    if (hotspotCommentShareContent != null) {
                        commentId = hotspotCommentShareContent.getCommentId();
                    } else {
                        commentId = null;
                    }
                    long jLIZLLL = C522410KUa.LIZLLL(0L, commentId);
                    if (hotspotCommentShareContent != null) {
                        hotspotId = hotspotCommentShareContent.getHotspotId();
                    }
                    long jLIZLLL2 = C522410KUa.LIZLLL(0L, hotspotId);
                    if (jLIZLLL != 0) {
                        linkedHashMap.put(Long.valueOf(jLIZLLL), new C572100MPd(Long.valueOf(jLIZLLL), Long.valueOf(jLIZLLL2)));
                    }
                }
                lValueOf.longValue();
                List list = CollectionsKt___CollectionsKt.toList(linkedHashMap.values());
                long jLongValue = lValueOf.longValue();
                ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
                try {
                    strLJIIJJI = GsonUtil.LJIIJJI(new C572110MPe(list));
                } catch (JsonParseException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.roomapi.cha6", "ghot2com1stai", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                    C559630LqQ.LJ(e);
                    strLJIIJJI = "";
                }
                Disposable disposableSubscribe = ChatRoomApiUtil.LIZ.getHotspotCommentStatusInfo(jLongValue, strLJIIJJI).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(this, (C572070MPa) messages, (List<Message>) 48), 41), new AConsumerS100S0100000_13((Function1) AFLambdaS356S0000000_4.get$arr$(349), 41));
                if (disposableSubscribe != null) {
                    arrayList.add(disposableSubscribe);
                }
                return arrayList;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final void LJIILIIL(Message message, Object obj) {
                String str2;
                Intrinsics.checkNotNullParameter(message, "message");
                BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                if ((baseContentLIZ instanceof HotspotCommentShareContent) && baseContentLIZ != null && (obj instanceof C572090MPc)) {
                    Map<String, String> localExt = message.getLocalExt();
                    if (localExt != null) {
                        str2 = localExt.get("comment_valid_key");
                    } else {
                        str2 = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateCommentStatus newState ");
                    C572090MPc c572090MPc = (C572090MPc) obj;
                    sb.append(c572090MPc.LIZIZ());
                    sb.append(" originStatus ");
                    sb.append(str2);
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    if (TextUtils.isEmpty(str2) || (c572090MPc.LIZIZ() != null && !Intrinsics.areEqual(c572090MPc.LIZIZ().toString(), str2))) {
                        Map<String, String> localExt2 = message.getLocalExt();
                        if (localExt2 != null) {
                            localExt2.put("comment_valid_key", String.valueOf(c572090MPc.LIZIZ()));
                        }
                        UpdateMessageParam.LJIIIIZZ.getClass();
                        C1745320vPT.LIZ().LJIILJJIL(message, null, UpdateMessageParam.LJIIJJI);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("updateCommentStatus suc, msg id ");
                        sb2.append(message.getMsgId());
                        sb2.append(' ');
                        IMLog.LIZ(StringBuilderCache.release(sb2));
                    }
                }
            }
        };
        if (absMessageCardRequestHandler.LJIIIZ()) {
            messageCardRequestManager.h.add(absMessageCardRequestHandler);
        }
        ChapterShareMessageUpdateHandler chapterShareMessageUpdateHandler = new ChapterShareMessageUpdateHandler();
        if (chapterShareMessageUpdateHandler.LJIIIZ()) {
            messageCardRequestManager.h.add(chapterShareMessageUpdateHandler);
        }
        GoodsShareCardHandler goodsShareCardHandler = new GoodsShareCardHandler();
        if (goodsShareCardHandler.LJIIIZ()) {
            messageCardRequestManager.h.add(goodsShareCardHandler);
        }
        CollectsCardHandler collectsCardHandler = new CollectsCardHandler();
        if (collectsCardHandler.LJIIIZ()) {
            messageCardRequestManager.h.add(collectsCardHandler);
        }
        MediaCommentCardRequestHandler mediaCommentCardRequestHandler = new MediaCommentCardRequestHandler();
        if (mediaCommentCardRequestHandler.LJIIIZ()) {
            messageCardRequestManager.h.add(mediaCommentCardRequestHandler);
        }
        WebInviteCardHandler webInviteCardHandler = new WebInviteCardHandler();
        if (webInviteCardHandler.LJIIIZ()) {
            messageCardRequestManager.h.add(webInviteCardHandler);
        }
        MentionCommentCardRequestHandler mentionCommentCardRequestHandler = new MentionCommentCardRequestHandler();
        if (mentionCommentCardRequestHandler.LJIIIZ()) {
            messageCardRequestManager.h.add(mentionCommentCardRequestHandler);
        }
        ShareAwemeAnchorCommerceInfoHandler shareAwemeAnchorCommerceInfoHandler = new ShareAwemeAnchorCommerceInfoHandler();
        if (shareAwemeAnchorCommerceInfoHandler.LJIIIZ()) {
            messageCardRequestManager.h.add(shareAwemeAnchorCommerceInfoHandler);
        }
        C1751140vYr c1751140vYr = new C1751140vYr() { // from class: X.0v5h
            @Override // X.C1751140vYr, com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final C20453214tr LJIIJJI() {
                C20453214tr c20453214trLJIIJJI = super.LJIIJJI();
                c20453214trLJIIJJI.LJI(17);
                return c20453214trLJIIJJI;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final boolean LIZ(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                if (C1754050vdY.LJ().LJII("key_enable_auto_audio_to_text")) {
                    message.getMsgType();
                    return false;
                }
                return false;
            }
        };
        if (c1751140vYr.LJIIIZ()) {
            messageCardRequestManager.h.add(c1751140vYr);
        }
        C1751140vYr c1751140vYr2 = new C1751140vYr() { // from class: X.0v5g
            @Override // X.C1751140vYr, com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final C20453214tr LJIIJJI() {
                C20453214tr c20453214trLJIIJJI = super.LJIIJJI();
                c20453214trLJIIJJI.LJI(501);
                return c20453214trLJIIJJI;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final boolean LIZ(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                if (C1754050vdY.LJ().LJII("key_enable_auto_audio_to_text")) {
                    message.getMsgType();
                    return false;
                }
                return false;
            }
        };
        if (c1751140vYr2.LJIIIZ()) {
            messageCardRequestManager.h.add(c1751140vYr2);
        }
        AbsMessageCardRequestHandler absMessageCardRequestHandler2 = new AbsMessageCardRequestHandler() { // from class: X.0LpI
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final C20453214tr LJIIJJI() {
                C20453214tr c20453214tr = new C20453214tr();
                c20453214tr.LJI(146);
                c20453214tr.LJII(1);
                c20453214tr.LJIIIIZZ(1);
                return c20453214tr;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final boolean LIZ(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                if (message.getMsgType() == 146) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final String LJFF(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                String strValueOf = String.valueOf(message.getMsgId());
                if (strValueOf == null) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                }
                return strValueOf;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final List<Disposable> LJIIL(List<Message> messages) {
                Intrinsics.checkNotNullParameter(messages, "messages");
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = messages.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C20453114tq(this, (Message) it.next(), null, true, 0L, 56));
                    LJIILJJIL(arrayList);
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final void LJIILIIL(Message message, Object obj) {
                Intrinsics.checkNotNullParameter(message, "message");
                C1736770vBg.LJJII(message);
            }
        };
        if (absMessageCardRequestHandler2.LJIIIZ()) {
            messageCardRequestManager.h.add(absMessageCardRequestHandler2);
        }
        C1751140vYr c1751140vYr3 = new C1751140vYr() { // from class: X.0v5f
            @Override // X.C1751140vYr, com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final C20453214tr LJIIJJI() {
                C20453214tr c20453214trLJIIJJI = super.LJIIJJI();
                c20453214trLJIIJJI.LJI(109);
                return c20453214trLJIIJJI;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final boolean LIZ(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                message.getMsgType();
                return false;
            }
        };
        if (c1751140vYr3.LJIIIZ()) {
            messageCardRequestManager.h.add(c1751140vYr3);
        }
        C1751130vYq c1751130vYq = new C1751130vYq() { // from class: X.0v5e
            @Override // X.C1751130vYq, com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final C20453214tr LJIIJJI() {
                C20453214tr c20453214trLJIIJJI = super.LJIIJJI();
                c20453214trLJIIJJI.LJI(17);
                return c20453214trLJIIJJI;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final boolean LIZ(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return false;
            }
        };
        if (c1751130vYq.LJIIIZ()) {
            messageCardRequestManager.h.add(c1751130vYq);
        }
        C1751130vYq c1751130vYq2 = new C1751130vYq() { // from class: X.0v5d
            @Override // X.C1751130vYq, com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final C20453214tr LJIIJJI() {
                C20453214tr c20453214trLJIIJJI = super.LJIIJJI();
                c20453214trLJIIJJI.LJI(501);
                return c20453214trLJIIJJI;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final boolean LIZ(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return false;
            }
        };
        if (c1751130vYq2.LJIIIZ()) {
            messageCardRequestManager.h.add(c1751130vYq2);
        }
        C1751130vYq c1751130vYq3 = new C1751130vYq() { // from class: X.0v5c
            @Override // X.C1751130vYq, com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final C20453214tr LJIIJJI() {
                C20453214tr c20453214trLJIIJJI = super.LJIIJJI();
                c20453214trLJIIJJI.LJI(109);
                return c20453214trLJIIJJI;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final boolean LIZ(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return false;
            }
        };
        if (c1751130vYq3.LJIIIZ()) {
            messageCardRequestManager.h.add(c1751130vYq3);
        }
        ShareAwemeAnchorCommerceInfoHandler shareAwemeAnchorCommerceInfoHandler2 = new ShareAwemeAnchorCommerceInfoHandler() { // from class: X.0v5Z
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.ShareAwemeAnchorCommerceInfoHandler, com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final C20453214tr LJIIJJI() {
                C20453214tr c20453214tr = new C20453214tr();
                c20453214tr.LJI(77);
                c20453214tr.LJII(1);
                c20453214tr.LJIIIZ(1);
                c20453214tr.LJIIIIZZ(86400);
                c20453214tr.LJIIJ(0);
                return c20453214tr;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.ShareAwemeAnchorCommerceInfoHandler, com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final boolean LIZ(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                if (message.getMsgType() == 77 && C1732760v5D.LIZLLL(message)) {
                    return true;
                }
                return false;
            }
        };
        if (shareAwemeAnchorCommerceInfoHandler2.LJIIIZ()) {
            messageCardRequestManager.h.add(shareAwemeAnchorCommerceInfoHandler2);
        }
        ShareAwemeAnchorCommerceInfoHandler shareAwemeAnchorCommerceInfoHandler3 = new ShareAwemeAnchorCommerceInfoHandler() { // from class: X.0v5a
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.ShareAwemeAnchorCommerceInfoHandler, com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final C20453214tr LJIIJJI() {
                C20453214tr c20453214tr = new C20453214tr();
                c20453214tr.LJI(168);
                c20453214tr.LJII(1);
                c20453214tr.LJIIIZ(1);
                c20453214tr.LJIIIIZZ(86400);
                c20453214tr.LJIIJ(0);
                return c20453214tr;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.ShareAwemeAnchorCommerceInfoHandler, com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final boolean LIZ(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                if (message.getMsgType() == 168 && C1732760v5D.LIZLLL(message)) {
                    return true;
                }
                return false;
            }
        };
        if (shareAwemeAnchorCommerceInfoHandler3.LJIIIZ()) {
            messageCardRequestManager.h.add(shareAwemeAnchorCommerceInfoHandler3);
        }
        messageCardRequestManager.h.add(new LiveChatChannelShareCardHandler());
        AbsMessageCardRequestHandler absMessageCardRequestHandler3 = new AbsMessageCardRequestHandler() { // from class: X.0LpM
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final C20453214tr LJIIJJI() {
                C20453214tr c20453214tr = new C20453214tr();
                c20453214tr.LJI(115);
                c20453214tr.LJII(1);
                return c20453214tr;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final boolean LIZ(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                if (message.getMsgType() == 115 && !message.isSelf()) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final String LJFF(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                String strValueOf = String.valueOf(message.getMsgId());
                if (strValueOf == null) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                }
                return strValueOf;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final List<Disposable> LJIIL(List<Message> messages) {
                Intrinsics.checkNotNullParameter(messages, "messages");
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = messages.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C20453114tq(this, (Message) it.next(), null, true, 0L, 56));
                    LJIILJJIL(arrayList);
                }
                return null;
            }

            public static String LJIILL(Message message, Conversation conversation) {
                if (CommonExtKt.LJJJLL(message)) {
                    return C0FEA.LIZ(R.string.__res_0x7f113cf8);
                }
                if (message.isSelf()) {
                    return C0FEA.LIZ(R.string.__res_0x7f113cf9);
                }
                long jLIZLLL = C558280LoF.LIZLLL(conversation);
                int iLIZJ = C558280LoF.LIZJ(conversation);
                if (jLIZLLL == message.getMsgId()) {
                    if (iLIZJ != 0) {
                        if (iLIZJ != 1) {
                            if (iLIZJ != 2) {
                                return C0FEA.LIZ(R.string.__res_0x7f113cf6);
                            }
                            return C0FEA.LIZ(R.string.__res_0x7f113cf5);
                        }
                        return C0FEA.LIZ(R.string.__res_0x7f113cf7);
                    }
                    return C0FEA.LIZ(R.string.__res_0x7f113cf6);
                }
                return C0FEA.LIZ(R.string.__res_0x7f113cf6);
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final void LJIILIIL(Message message, Object obj) {
                Intrinsics.checkNotNullParameter(message, "message");
                String str2 = message.getLocalExt().get("l:chat_wallpaper_card_local_desc");
                Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(message.getConversationShortId()));
                if (!Intrinsics.areEqual(str2, LJIILL(message, conversationLJI))) {
                    Map<String, String> localExt = message.getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                    localExt.put("l:chat_wallpaper_card_local_desc", LJIILL(message, conversationLJI));
                    UpdateMessageParam.LJIIIIZZ.getClass();
                    C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
                }
            }
        };
        if (absMessageCardRequestHandler3.LJIIIZ()) {
            messageCardRequestManager.h.add(absMessageCardRequestHandler3);
        }
        IncentiveInviteCardHandler incentiveInviteCardHandler = new IncentiveInviteCardHandler();
        if (incentiveInviteCardHandler.LJIIIZ()) {
            messageCardRequestManager.h.add(incentiveInviteCardHandler);
        }
        AbsMessageCardRequestHandler absMessageCardRequestHandler4 = new AbsMessageCardRequestHandler() { // from class: X.0LpQ
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final void LJIILIIL(Message message, Object obj) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final C20453214tr LJIIJJI() {
                C20453214tr c20453214tr = new C20453214tr();
                c20453214tr.LJI(111);
                c20453214tr.LJII(1);
                c20453214tr.LJIIIZ(1);
                return c20453214tr;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final String LJFF(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                return String.valueOf(GroupPFPHelper.LIZLLL(message));
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final boolean LIZ(Message message) {
                ExchangeMediaContent exchangeMediaContent;
                Intrinsics.checkNotNullParameter(message, "message");
                BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                if (baseContentLIZ instanceof StoryPictureContent) {
                    exchangeMediaContent = (ExchangeMediaContent) baseContentLIZ;
                } else {
                    exchangeMediaContent = null;
                }
                if (exchangeMediaContent == null || message.getMsgType() != 111 || !ExchangeMediaContentKt.isGroupPFPType(exchangeMediaContent)) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final List<Disposable> LJIIL(List<Message> messages) {
                Intrinsics.checkNotNullParameter(messages, "messages");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                String conversationId2 = "";
                long conversationShortId = -1;
                for (Message message : messages) {
                    GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                    long jLIZLLL = GroupPFPHelper.LIZLLL(message);
                    if (conversationShortId == -1) {
                        conversationShortId = message.getConversationShortId();
                    }
                    if (conversationId2.length() == 0) {
                        conversationId2 = message.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                    }
                    if (jLIZLLL != 0) {
                        linkedHashSet.add(String.valueOf(jLIZLLL));
                    }
                }
                GroupPFPHelper groupPFPHelper2 = GroupPFPHelper.a;
                Disposable disposableLJIILLIIL = GroupPFPHelper.LJIILLIIL(conversationShortId, conversationId2, linkedHashSet);
                if (disposableLJIILLIIL == null) {
                    return new ArrayList();
                }
                return CollectionsKt__CollectionsKt.mutableListOf(disposableLJIILLIIL);
            }
        };
        if (absMessageCardRequestHandler4.LJIIIZ()) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GroupPFPCardRequestHandler messageCardRequestHandlers size = ");
            sb.append(messageCardRequestManager.h.size());
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            messageCardRequestManager.h.add(absMessageCardRequestHandler4);
        }
        AbsMessageCardRequestHandler absMessageCardRequestHandler5 = new AbsMessageCardRequestHandler() { // from class: X.0LpP
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final void LJIILIIL(Message message, Object obj) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final C20453214tr LJIIJJI() {
                C20453214tr c20453214tr = new C20453214tr();
                c20453214tr.LJI(116);
                c20453214tr.LJII(1);
                c20453214tr.LJIIIZ(1);
                return c20453214tr;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final String LJFF(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                return String.valueOf(GroupPFPHelper.LIZLLL(message));
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final boolean LIZ(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                if (!(baseContentLIZ instanceof StoryVideoContent)) {
                    baseContentLIZ = null;
                }
                if (baseContentLIZ == null || message.getMsgType() != 116 || baseContentLIZ.getType() != 11602) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
            public final List<Disposable> LJIIL(List<Message> messages) {
                Intrinsics.checkNotNullParameter(messages, "messages");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                String conversationId2 = "";
                long conversationShortId = -1;
                for (Message message : messages) {
                    GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                    long jLIZLLL = GroupPFPHelper.LIZLLL(message);
                    if (conversationShortId == -1) {
                        conversationShortId = message.getConversationShortId();
                    }
                    if (conversationId2.length() == 0) {
                        conversationId2 = message.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                    }
                    if (jLIZLLL != 0) {
                        linkedHashSet.add(String.valueOf(jLIZLLL));
                    }
                }
                GroupPFPHelper groupPFPHelper2 = GroupPFPHelper.a;
                Disposable disposableLJIILLIIL = GroupPFPHelper.LJIILLIIL(conversationShortId, conversationId2, linkedHashSet);
                if (disposableLJIILLIIL == null) {
                    return new ArrayList();
                }
                return CollectionsKt__CollectionsKt.mutableListOf(disposableLJIILLIIL);
            }
        };
        if (absMessageCardRequestHandler5.LJIIIZ()) {
            IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_PFP;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("GroupPFPVideoCardRequestHandler messageCardRequestHandlers size = ");
            sb2.append(messageCardRequestManager.h.size());
            IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            messageCardRequestManager.h.add(absMessageCardRequestHandler5);
        }
        SharedAlbumMediaCardRequestHandler sharedAlbumMediaCardRequestHandlerLIZJ = C1838840xqJ.LIZIZ.LIZLLL().LIZJ();
        if ((sharedAlbumMediaCardRequestHandlerLIZJ instanceof AbsMessageCardRequestHandler) && sharedAlbumMediaCardRequestHandlerLIZJ != null && sharedAlbumMediaCardRequestHandlerLIZJ.LJIIIZ()) {
            IMLog2.LIZ(IMModuleTag.SHARED_ALBUM, "SharedAlbumMediaCardRequestHandler register", null);
            messageCardRequestManager.h.add(sharedAlbumMediaCardRequestHandlerLIZJ);
        }
        messageCardRequestManager.i = true;
        messageCardRequestManager.k = adapterController;
        messageCardRequestManager.f10484m = lifecycleOwner;
        messageCardRequestManager.n = new WeakReference<>(chatLinearLayoutManager2);
        LifecycleOwner lifecycleOwner2 = messageCardRequestManager.f10484m;
        if (lifecycleOwner2 != null && (lifecycle = lifecycleOwner2.getLifecycle()) != null) {
            lifecycle.addObserver(messageCardRequestManager);
        }
        ?? r1 = new RecyclerView.AdapterDataObserver(messageCardRequestManager) { // from class: X.0uyg
            public final MessageCardRequestManager LIZ;

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                super.onChanged();
                MessageCardRequestManager messageCardRequestManager2 = this.LIZ;
                if (messageCardRequestManager2.i) {
                    messageCardRequestManager2.LJIIIZ();
                }
            }

            {
                Intrinsics.checkNotNullParameter(messageCardRequestManager, "manager");
                this.LIZ = messageCardRequestManager;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                super.onItemRangeInserted(i, i2);
                this.LIZ.LJIIIZ();
            }
        };
        messageCardRequestManager.l = r1;
        AdapterController<Message> adapterController2 = messageCardRequestManager.k;
        if (adapterController2 != null) {
            adapterController2.LJIILJJIL(r1);
        }
        getLogic().setMRecyclerView(getMRecyclerView());
        this.mAdapterController.LJIILIIL(new InterfaceC1710720uVf() { // from class: X.0Mlh
            @Override // X.InterfaceC1710720uVf
            public final void LIZ(int i, int i2, Message msg) {
                int size;
                Intrinsics.checkNotNullParameter(msg, "msg");
                C582190Mli foldMsgViewModel = this.LIZ.getLogic().getFoldMsgViewModel();
                if (foldMsgViewModel != null) {
                    CopyOnWriteArrayList<Pair<Message, List<Message>>> copyOnWriteArrayList = foldMsgViewModel.a;
                    ArrayList arrayList = new ArrayList();
                    Iterator<Pair<Message, List<Message>>> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        Pair<Message, List<Message>> next = it.next();
                        if (Intrinsics.areEqual(next.getFirst().getExtValue("fold_status"), FoldStatus.FOLD.getValue())) {
                            arrayList.add(next);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        for (Object obj : (Iterable) ((Pair) it2.next()).getSecond()) {
                            if (!arrayList2.contains(obj)) {
                                arrayList2.add(obj);
                            }
                        }
                    }
                    size = arrayList2.size() - foldMsgViewModel.a.size();
                } else {
                    size = 0;
                }
                int filterMessageSize = this.LIZ.getLogic().getFilterMessageSize();
                IMModuleTag iMModuleTag3 = IMModuleTag.FOLD_MSG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("SimplePagingLog onMessageBind,,,,position = ");
                sb3.append(i);
                sb3.append(", foldMsgSize = ");
                sb3.append(size);
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                this.LIZ.getLogic().onViewHolderBind(msg, i, i2, filterMessageSize + size);
            }
        });
        getLogic().getLoadMoreSizeChangeEvent().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514500Jzp(new ALambdaS918S0100000_34(this, 178)));
        final C1722370uoS iMVHBackgroundManager = getIMVHBackgroundManager();
        if (iMVHBackgroundManager != null) {
            LifecycleOwner lifecycleOwner3 = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
            ChatListLogic chatListApi = getLogic();
            Intrinsics.checkNotNullParameter(lifecycleOwner3, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(chatListApi, "chatListApi");
            if (!IMChatThemeEntranceSettings.LIZ()) {
                String singleChatFromUserId = iMVHBackgroundManager.LIZ.getSingleChatFromUserId();
                AObjectS171S0100000_34 aObjectS171S0100000_34 = new AObjectS171S0100000_34(iMVHBackgroundManager, 75);
                if (singleChatFromUserId != null) {
                    platformAbility.getFriends().LJIJJLI(singleChatFromUserId, lifecycleOwner3, aObjectS171S0100000_34);
                }
                EventBusWrapper.register(iMVHBackgroundManager);
                if (((Boolean) IMCFSaveStatusWithMsgSetting.LIZ.getValue()).booleanValue()) {
                    chatListApi.registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0uoX
                        @Override // X.InterfaceC1714660uc1
                        public final /* synthetic */ void onDelMessage(Message message) {
                        }

                        @Override // X.InterfaceC1714660uc1
                        public final /* synthetic */ void onLoadOlderMessage(List list) {
                        }

                        @Override // X.InterfaceC1714660uc1
                        public final /* synthetic */ void onLoading() {
                        }

                        @Override // X.InterfaceC1714660uc1
                        public final /* synthetic */ void onRecallMessage(Message message) {
                        }

                        @Override // X.InterfaceC1714660uc1
                        public final /* synthetic */ void onSendMessage(Message message) {
                        }

                        @Override // X.InterfaceC1714660uc1
                        public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
                        }

                        @Override // X.InterfaceC1714660uc1
                        public final /* synthetic */ void onUpdateMessage(List list) {
                        }

                        @Override // X.InterfaceC1714660uc1
                        public final void queryMessage(List<Message> list, String str2) {
                        }

                        @Override // X.InterfaceC1714660uc1
                        public final void newMessageArrive(List<Message> list, int i) {
                            int i2;
                            if (list != null) {
                                C1722370uoS c1722370uoS = iMVHBackgroundManager;
                                for (Message message : list) {
                                    if (message.getMsgType() == 137 && !message.isSelf()) {
                                        if (C1731290v2q.LIZJ(message) == 13701) {
                                            PlatformAbility.LIZIZ.getFriends().LJIILIIL();
                                            i2 = 3;
                                        } else if (C1731290v2q.LIZJ(message) == 13700) {
                                            PlatformAbility.LIZIZ.getFriends().LJIILJJIL();
                                            i2 = 2;
                                        }
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("newMessageArrive,setFakeLocalStatus ");
                                        sb3.append(i2);
                                        sb3.append(' ');
                                        IMLog.i(StringBuilderCache.release(sb3));
                                        String singleChatFromUserId2 = c1722370uoS.LIZ.getSingleChatFromUserId();
                                        if (singleChatFromUserId2 != null && singleChatFromUserId2.length() != 0) {
                                            PlatformAbility.LIZIZ.getFriends().LJII(i2, singleChatFromUserId2);
                                        }
                                    }
                                }
                            }
                        }
                    }, false);
                }
                if (CloseFriendRelationUtils.LIZIZ()) {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMVHBackgroundManager.LIZ.getConversationId());
                    if (CloseFriendRelationUtils.LIZLLL(iMVHBackgroundManager.LIZ.getSingleChatFromUserId()) && conversationLJII != null && (settingInfo = conversationLJII.getSettingInfo()) != null && settingInfo.getExt() != null && ((settingInfo2 = conversationLJII.getSettingInfo()) == null || (ext = settingInfo2.getExt()) == null || (str = ext.get("a:cell_bubble_color")) == null || str.length() == 0)) {
                        IMLog.i("setExt bubble close_friend");
                        String conversationId2 = conversationLJII.getConversationId();
                        if (conversationId2 == null) {
                            conversationId2 = "";
                        }
                        UpsetSettingsExtHelper.LIZJ(conversationId2, CollectionsKt__CollectionsJVMKt.listOf(new C1858430yLu("a:cell_bubble_color", "close_friend")), null, 12);
                    }
                }
            }
        }
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = getChatRoomStateServiceLogic();
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(new AObjectS171S0100000_34(this, 20));
        }
        ChatRoomStateServiceLogic chatRoomStateServiceLogic2 = getChatRoomStateServiceLogic();
        if (chatRoomStateServiceLogic2 != null) {
            chatRoomStateServiceLogic2.LJIILLIIL(new AObjectS171S0100000_34(this, 21));
        }
        this.sireCellCachePool = C576550Mcc.LIZ(myView.getContext());
        if (platformAbility.getAccount().getCurUser().isOverseaNewUser()) {
            CustomRecyclerView mRecyclerView3 = getMRecyclerView();
            mRecyclerView3.e = true;
            mRecyclerView3.setClickable(false);
        }
        if (ABIMIMExperienceOptTrack.LIZ() && (mRecyclerView = getMRecyclerView()) != null) {
            mRecyclerView.addOnScrollListener(new ASListenerS10S0200000_34(this, 2));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi
    public void smoothScrollBy(int i, int i2) {
        getMRecyclerView().smoothScrollBy(i, i2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi
    public void scrollToPositionWithOffset(int i, int i2, final String from) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(from, "from");
        this.mLinearLayoutManager.scrollToPositionWithOffset(i, i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateInBottom before2, from:");
        sb.append(from);
        sb.append("，canScrollVertically:");
        CustomRecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null) {
            boolValueOf = Boolean.valueOf(mRecyclerView.canScrollVertically(1));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        IMLog.i("TAG", StringBuilderCache.release(sb));
        getLogic().setInBottom(false);
        TimonTransmit.android_view_View_post(getMRecyclerView(), new Runnable() { // from class: X.0ucu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getLogic().updateInBottom(from);
            }
        });
    }
}
