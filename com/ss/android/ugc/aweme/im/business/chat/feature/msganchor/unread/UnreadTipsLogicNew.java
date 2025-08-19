package com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.unread;

import X.C1720360ulD;
import X.C1720490ulQ;
import X.C1720510ulS;
import X.C1720600ulb;
import X.C1723450uqC;
import X.C1848800y6N;
import X.C396240FYt;
import X.C558860LpB;
import Y.AObserverS264S0100000_34;
import Y.ASListenerS23S0100000_34;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearSmoothScroller;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.unread.UnreadTipsLogicNew;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMClearMsgExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class UnreadTipsLogicNew extends PriorityLogic<C1720360ulD> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1720490ulQ Companion;
    public final ReadOnlyProperty businessTopBarApi$delegate;
    public int currentUnreadPosition;
    public final int dp2;
    public long firstCompletelyItemIndexInScreen;
    public final Handler handler;
    public boolean hasRead;
    public boolean isFetchMsgComplete;
    public boolean isLoadingMore;
    public boolean isReportAnchorShow;
    public boolean isReportScrollComplete;
    public final ReadOnlyProperty listLogicApi$delegate;
    public int mCurrentLoadMorePageSize;
    public long mCurrentReadIndex;
    public long mCurrentUnreadCount;
    public boolean mHasCheckUnreadTips;
    public boolean mHasClickUnreadTips;
    public int mPreAdapterSize;
    public int mScheduledGeneration;
    public int mSmoothScrollDistance;
    public boolean mSmoothToUnreadMessage;
    public boolean mTimeOut;
    public int newestUnreadMsgDataPosition;
    public final SessionInfo sessionInfo;
    public final C1720510ulS smoothScroller;
    public long stTime;
    public final ReadOnlyProperty uiApi$delegate;
    public final ReadOnlyProperty unreadTipsApi$delegate;
    public boolean usePriority;

    public final long getUnreadCount() {
        return this.mCurrentUnreadCount;
    }

    public final boolean getUsePriority() {
        return this.usePriority;
    }

    private final ChatStickTopBarApi getBusinessTopBarApi() {
        return (ChatStickTopBarApi) this.businessTopBarApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final UnreadTipsApi getUnreadTipsApi() {
        return (UnreadTipsApi) this.unreadTipsApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final void startTimeOutTask() {
        this.handler.postDelayed(new Runnable() { // from class: X.0ulN
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                IMLog.e("JumpUnRead", "timeOut force close");
                UnreadTipsLogicNew unreadTipsLogicNew = this.a;
                unreadTipsLogicNew.mTimeOut = true;
                C1720360ulD c1720360ulD = (C1720360ulD) unreadTipsLogicNew.getState();
                if ((c1720360ulD != null && c1720360ulD.a) || !this.a.hasRead) {
                    this.a.resetFlagAndHide();
                }
            }
        }, 900000L);
    }

    public final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final ListApi getUiApi() {
        return (ListApi) this.uiApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final boolean needShowImportantMsgTips() {
        if (this.mCurrentUnreadCount > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        reportScrollComplete();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS392S0000000_34.get$arr$(85));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        setState(AFLambdaS392S0000000_34.get$arr$(86));
        reportAnchorShow();
    }

    public final void hide() {
        getUnreadTipsApi().setFlagOfShowUnreadTips(false);
        if (this.usePriority) {
            requestToHide();
        }
        setState(AFLambdaS392S0000000_34.get$arr$(83));
    }

    public final void show() {
        if (this.usePriority) {
            setState(new ALambdaS918S0100000_34(this, 367));
            requestToShow();
        } else {
            setState(new ALambdaS918S0100000_34(this, 368));
            reportAnchorShow();
        }
    }

    private final void reportAnchorShow() {
        String str;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (!this.isReportAnchorShow) {
            this.isReportAnchorShow = true;
            C1720600ulb c1720600ulb = C1720600ulb.LIZIZ;
            String conversationId = this.sessionInfo.getConversationId();
            if (this.sessionInfo.isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            String strLJJIJIIJIL = ConversationExtKt.LJJIJIIJIL(conversationLJII);
            long j = this.mCurrentUnreadCount;
            c1720600ulb.getClass();
            C1720600ulb.LIZLLL(j, conversationId, str, strLJJIJIIJIL, ProfileManager.VERSION);
            logTipsEvent("chat_anchor_show");
        }
    }

    private final void resetStatus() {
        this.hasRead = false;
        this.mHasClickUnreadTips = false;
        this.mHasCheckUnreadTips = false;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII != null) {
            this.mCurrentReadIndex = conversationLJII.getReadIndex();
            this.mCurrentUnreadCount = conversationLJII.getUnreadCount();
        }
    }

    public final void checkShowUnreadMessageTips() {
        if (getListLogicApi().getSizeInAdapter() <= 0 || this.mHasCheckUnreadTips) {
            return;
        }
        this.mHasCheckUnreadTips = true;
        if (this.mCurrentUnreadCount <= 0) {
            if (this.usePriority) {
                hide();
                return;
            }
            return;
        }
        this.handler.post(new Runnable() { // from class: X.0ulM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Message messageByItemPositionInAdapter = this.a.getListLogicApi().getMessageByItemPositionInAdapter(this.a.getUiApi().findFirstVisibleItemPositionInScreen());
                if (messageByItemPositionInAdapter != null) {
                    long index = messageByItemPositionInAdapter.getIndex();
                    UnreadTipsLogicNew unreadTipsLogicNew = this.a;
                    if (index < unreadTipsLogicNew.mCurrentReadIndex) {
                        unreadTipsLogicNew.hide();
                        return;
                    }
                }
                int iFindFirstVisibleItemPosition = this.a.getUiApi().findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition = (this.a.getUiApi().findLastVisibleItemPosition() - iFindFirstVisibleItemPosition) + 1;
                UnreadTipsLogicNew unreadTipsLogicNew2 = this.a;
                long j = unreadTipsLogicNew2.mCurrentUnreadCount;
                long j2 = iFindLastVisibleItemPosition;
                if (j > j2) {
                    unreadTipsLogicNew2.mCurrentUnreadCount = j - j2;
                    unreadTipsLogicNew2.show();
                    UnreadTipsLogicNew unreadTipsLogicNew3 = this.a;
                    unreadTipsLogicNew3.newestUnreadMsgDataPosition = unreadTipsLogicNew3.getListLogicApi().switchPositionInAdapter(iFindFirstVisibleItemPosition) + 1;
                    return;
                }
                if (!unreadTipsLogicNew2.getUsePriority()) {
                    return;
                }
                this.a.hide();
            }
        });
    }

    public final void resetFlagAndHide() {
        this.mSmoothToUnreadMessage = false;
        this.hasRead = true;
        getListLogicApi().setScrollingToUnReadMsg(false);
        getUnreadTipsApi().setFlagOfShowUnreadTips(false);
        if (this.usePriority) {
            requestToHide();
        }
        setState(AFLambdaS392S0000000_34.get$arr$(87));
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0ulQ] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnreadTipsLogicNew.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnreadTipsLogicNew.class, "uiApi", "getUiApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnreadTipsLogicNew.class, "unreadTipsApi", "getUnreadTipsApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/msganchor/unread/UnreadTipsApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UnreadTipsLogicNew.class, "businessTopBarApi", "getBusinessTopBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/foundation/chatsticktopbar/ChatStickTopBarApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        Companion = new Object() { // from class: X.0ulQ
        };
    }

    private final void jump2UnReadMessagePosOpt() {
        if (this.mSmoothToUnreadMessage) {
            return;
        }
        this.isLoadingMore = false;
        this.mSmoothToUnreadMessage = true;
        this.isFetchMsgComplete = true;
        if (this.currentUnreadPosition != -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reverse=false startSmoothScroll adapterItem: ");
            sb.append(getListLogicApi().getSizeInAdapter());
            IMLog.i("JumpUnread", StringBuilderCache.release(sb));
            getListLogicApi().setScrollingToUnReadMsg(true);
            this.handler.post(new Runnable() { // from class: X.0ulO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.reportScrollComplete();
                    this.a.getUiApi().scrollToPosition(this.a.currentUnreadPosition);
                    final UnreadTipsLogicNew unreadTipsLogicNew = this.a;
                    unreadTipsLogicNew.handler.postDelayed(new Runnable() { // from class: X.0ulP
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            unreadTipsLogicNew.getUiApi().smoothScrollBy(0, -unreadTipsLogicNew.mSmoothScrollDistance);
                            unreadTipsLogicNew.resetFlagAndHide();
                        }
                    }, 500L);
                }
            });
        }
    }

    public final void handleClick() {
        long orderIndex;
        ChatStickTopBarApi businessTopBarApi = getBusinessTopBarApi();
        if (businessTopBarApi != null) {
            businessTopBarApi.close();
        }
        if (this.mCurrentReadIndex != -1 && !this.mHasClickUnreadTips) {
            Message messageByItemPositionInAdapter = getListLogicApi().getMessageByItemPositionInAdapter(getUiApi().findFirstCompletelyItemPositionInScreen());
            if (messageByItemPositionInAdapter != null) {
                orderIndex = messageByItemPositionInAdapter.getOrderIndex();
            } else {
                orderIndex = Long.MAX_VALUE;
            }
            this.firstCompletelyItemIndexInScreen = orderIndex;
            this.stTime = System.currentTimeMillis();
            this.mHasClickUnreadTips = true;
            startTimeOutTask();
            smoothToUnreadMessageTipsOpt("clickBtn");
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        long jLongValue;
        super.onCreate();
        if (IMClearMsgExp.LIZ()) {
            EventBusWrapper.register(this);
        }
        Long l = (Long) getInjectionAware().LIZ(Long.class, "initReadIndex");
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        this.mCurrentReadIndex = jLongValue;
        Long l2 = (Long) getInjectionAware().LIZ(Long.class, "initReadCount");
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        this.mCurrentUnreadCount = jLongValue2;
        getListLogicApi().getRefreshLiveData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObserverS264S0100000_34(this, 3));
        getUiApi().addOnScrollListener(new ASListenerS23S0100000_34(this, 9));
    }

    public final void reportScrollComplete() {
        String str;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (!this.isReportScrollComplete && this.stTime > 0) {
            this.isReportScrollComplete = true;
            C1720600ulb c1720600ulb = C1720600ulb.LIZIZ;
            String conversationId = this.sessionInfo.getConversationId();
            if (this.sessionInfo.isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            c1720600ulb.LIZJ(conversationId, str, ConversationExtKt.LJJIJIIJIL(conversationLJII), System.currentTimeMillis() - this.stTime, this.mCurrentUnreadCount, this.isFetchMsgComplete, ProfileManager.VERSION);
            logTipsEvent("chat_anchor_click");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void loadMoreMessageOpt() {
        if (TextUtils.equals(getListLogicApi().getLoadMoreMsgFrom(), "from_local") && getListLogicApi().hasMoreMessage() && getListLogicApi().getSizeInAdapter() - this.mPreAdapterSize < this.mCurrentLoadMorePageSize) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("diffSize ");
            sb.append(getListLogicApi().getSizeInAdapter() - this.mPreAdapterSize);
            sb.append(" mCurrentPageSize2LoadMore ");
            sb.append(this.mCurrentLoadMorePageSize);
            IMLog.e("JumpUnread", StringBuilderCache.release(sb));
            IMLog.e("JumpUnread", "localMsg not complete sdk has requested from net");
            return;
        }
        this.isLoadingMore = true;
        this.mScheduledGeneration++;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doLoadOld mCurrentUnreadCount=");
        sb2.append(this.mCurrentUnreadCount);
        sb2.append(" mScheduledGeneration=");
        sb2.append(this.mScheduledGeneration);
        IMLog.i("JumpUnread", StringBuilderCache.release(sb2));
        if (this.mScheduledGeneration <= 600 && getListLogicApi().hasMoreMessage()) {
            this.mPreAdapterSize = getListLogicApi().getSizeInAdapter();
            long j = this.mCurrentUnreadCount;
            if (j > 50) {
                this.mCurrentLoadMorePageSize = ((int) j) + 1;
                getListLogicApi().loadOld(this.mCurrentLoadMorePageSize, "JumpUnread");
            } else {
                this.mCurrentLoadMorePageSize = 51;
                getListLogicApi().loadOld(51, "JumpUnread");
            }
            setState(AFLambdaS392S0000000_34.get$arr$(84));
            return;
        }
        this.mScheduledGeneration = 0;
        this.isLoadingMore = false;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("mScheduledGeneration over limit force close or handle.hasMoreMessage ");
        sb3.append(getListLogicApi().hasMoreMessage());
        IMLog.e("JumpUnread", StringBuilderCache.release(sb3));
        C1720360ulD c1720360ulD = (C1720360ulD) getState();
        if (c1720360ulD != null && c1720360ulD.a) {
            hide();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void checkRemainUnreadMsgCount() {
        int iFindFirstVisibleItemPositionInScreen;
        Message messageByItemPositionInAdapter;
        C1720360ulD c1720360ulD;
        C1720360ulD c1720360ulD2 = (C1720360ulD) getState();
        if ((c1720360ulD2 != null && !c1720360ulD2.a) || (iFindFirstVisibleItemPositionInScreen = getUiApi().findFirstVisibleItemPositionInScreen()) < 0 || iFindFirstVisibleItemPositionInScreen >= getListLogicApi().getSizeInAdapter() || (messageByItemPositionInAdapter = getListLogicApi().getMessageByItemPositionInAdapter(iFindFirstVisibleItemPositionInScreen + 1)) == null) {
            return;
        }
        if (messageByItemPositionInAdapter.getIndex() > this.mCurrentReadIndex || ((c1720360ulD = (C1720360ulD) getState()) != null && !c1720360ulD.a)) {
            int iSwitchPositionInAdapter = getListLogicApi().switchPositionInAdapter(iFindFirstVisibleItemPositionInScreen);
            if (iSwitchPositionInAdapter == getListLogicApi().getSizeInAdapter() - 1 && !getListLogicApi().hasMoreMessage()) {
                hide();
                return;
            }
            if (iSwitchPositionInAdapter >= this.newestUnreadMsgDataPosition) {
                long j = this.mCurrentUnreadCount - ((iSwitchPositionInAdapter - r0) + 1);
                this.mCurrentUnreadCount = j;
                if (j > 0) {
                    show();
                    this.newestUnreadMsgDataPosition = iSwitchPositionInAdapter + 1;
                    return;
                } else {
                    hide();
                    return;
                }
            }
            return;
        }
        hide();
    }

    public final void setUsePriority(boolean z) {
        this.usePriority = z;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onHidden(boolean z) {
        super.onHidden(z);
        if (z) {
            this.mHasCheckUnreadTips = true;
            hide();
        } else {
            resetStatus();
            checkShowUnreadMessageTips();
        }
    }

    public final void logTipsEvent(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII != null) {
            C1848800y6N.LJIILL((int) this.mCurrentUnreadCount, event, this.sessionInfo.getConversationId(), ConversationExtKt.LJJJLZIJ(conversationLJII), "new_msg");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onClearMsgEvent(C396240FYt clearMsgActionEvent) {
        Intrinsics.checkNotNullParameter(clearMsgActionEvent, "clearMsgActionEvent");
        IMLog.i("yyyyyyyyyyyyyyy onClearMsgEvent unread");
        if (Intrinsics.areEqual(this.sessionInfo.getConversationId(), clearMsgActionEvent.LIZ)) {
            IMLog.i("yyyyyyyyyyyyyyy hideTips unread");
            hide();
        }
    }

    public final void smoothToUnreadMessageTipsOpt(String str) {
        if (this.mTimeOut) {
            return;
        }
        this.currentUnreadPosition = getListLogicApi().findLastUnreadMessageItemPosition(this.mCurrentReadIndex);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("smoothToUnreadMessageTips mCurrentUnreadCount ");
        sb.append(this.mCurrentUnreadCount);
        sb.append("  mCurrentUnreadPosition=");
        sb.append(this.currentUnreadPosition);
        sb.append(" from=");
        sb.append(str);
        sb.append(" adapterSize ");
        sb.append(getListLogicApi().getSizeInAdapter());
        sb.append(" loadMoreFrom ");
        sb.append(getListLogicApi().getLoadMoreMsgFrom());
        sb.append(" currentReadIndex ");
        sb.append(this.mCurrentReadIndex);
        IMLog.i("JumpUnread", StringBuilderCache.release(sb));
        if (this.currentUnreadPosition == -1 && !getListLogicApi().isEmpty()) {
            loadMoreMessageOpt();
        } else {
            jump2UnReadMessagePosOpt();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0ulS] */
    public UnreadTipsLogicNew(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.currentUnreadPosition = -1;
        this.firstCompletelyItemIndexInScreen = Long.MAX_VALUE;
        this.mSmoothScrollDistance = (int) UIUtils.dip2Px((Context) getInjectionAware().get(Context.class, null), 100.0f);
        this.newestUnreadMsgDataPosition = Integer.MIN_VALUE;
        this.listLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.uiApi$delegate = getInjectionAware().LJIIIZ(this, ListApi.class, null);
        this.unreadTipsApi$delegate = getInjectionAware().LJIIIZ(this, UnreadTipsApi.class, null);
        this.businessTopBarApi$delegate = getInjectionAware().LJIIIZ(this, ChatStickTopBarApi.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        final Context context = (Context) getInjectionAware().get(Context.class, null);
        this.smoothScroller = new LinearSmoothScroller(context) { // from class: X.0ulS
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int getVerticalSnapPreference() {
                return -1;
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "UnreadTipsLogicNew_<init>_handler");
        this.handler = transmitHandler;
        this.dp2 = (int) UIUtils.dip2Px((Context) getInjectionAware().get(Context.class, null), 5.0f);
    }
}
