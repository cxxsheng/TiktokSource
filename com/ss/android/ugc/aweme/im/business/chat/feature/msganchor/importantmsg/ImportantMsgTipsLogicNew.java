package com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg;

import X.C0FF8;
import X.C1716380uen;
import X.C1720370ulE;
import X.C1720410ulI;
import X.C1720420ulJ;
import X.C1720440ulL;
import X.C1720500ulR;
import X.C1720600ulb;
import X.C1723450uqC;
import X.C1729600v07;
import X.C1740710vI2;
import X.C1745320vPT;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C396240FYt;
import X.C558860LpB;
import X.C559630LqQ;
import X.HandlerC790900UtZ;
import Y.AObserverS264S0100000_34;
import android.content.Context;
import android.os.Looper;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearSmoothScroller;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.abtest.SettingImportantMsgCrashFix2560;
import com.ss.android.ugc.aweme.im.abtest.SettingImportantMsgTipsBugfix;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsLogicNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.unread.UnreadTipsApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS3S1211000_34;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class ImportantMsgTipsLogicNew extends PriorityLogic<C1720410ulI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1720440ulL Companion;
    public int adapterItemCount;
    public int allShowSkipMuteCount;
    public final Conversation conversation;
    public int currentUnreadPosition;
    public long firstToPosition;
    public boolean flagAllShowUnreadMsg;
    public final HandlerC790900UtZ handler;
    public boolean hasClickUnreadSkipMuteTips;
    public boolean hasUnreadSkipMuteMsgTips;
    public boolean isFetchMsgComplete;
    public boolean isLoadingMore;
    public boolean isReportAnchorShow;
    public boolean isReportScrollComplete;
    public boolean isToFirstImportantMsg;
    public long lastMsgOrderIndex;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final ReadOnlyProperty listUiApi$delegate;
    public long manualScrollOldestMsgOrderIndex;
    public long newestUnreadMsgOrderIndex;
    public long oldestUnreadMsgOrderIndex;
    public int preListSize;
    public int pullDataCount;
    public long readMsgIndex;
    public boolean scrollComplete;
    public final SessionInfo sessionInfo;
    public final C1720500ulR smoothScroller;
    public long stTime;
    public boolean uiHasClickBtn;
    public long unreadImportantMsgCount;
    public final List<Message> unreadImportantMsgList;
    public Set<String> unreadImportantMsgTypeSet;
    public long unreadMsgCount;
    public final ReadOnlyProperty unreadTipsApi$delegate;
    public boolean usePriority;

    public final Conversation getConversation() {
        return this.conversation;
    }

    public final boolean getUsePriority() {
        return this.usePriority;
    }

    private final UnreadTipsApi getUnreadTipsApi() {
        return (UnreadTipsApi) this.unreadTipsApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final ListApi getListUiApi() {
        return (ListApi) this.listUiApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final Set<String> getUnreadSkipMuteMsgTypeSet() {
        return (Set) getInjectionAware().LIZ(HashSet.class, "UnreadSkipMuteMsgTypeSet");
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        init();
        observe();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS392S0000000_34.get$arr$(80));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        setState(AFLambdaS392S0000000_34.get$arr$(81));
        reportAnchorShow();
    }

    private final void observe() {
        getListLogicApi().getRefreshLiveData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObserverS264S0100000_34(this, 1));
    }

    private final boolean tryHideUnreadSkipMuteMessageTips() {
        List<Message> list = this.unreadImportantMsgList;
        if (list != null && !list.isEmpty()) {
            return false;
        }
        hideTips();
        return true;
    }

    public final void hideTips() {
        if (this.usePriority) {
            requestToHide();
        }
        setState(AFLambdaS392S0000000_34.get$arr$(79));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        updateLocalExt();
        this.unreadImportantMsgList.clear();
        EventBusWrapper.unregister(this);
        reportScrollComplete();
        QmiHandler.removeMessages2(this.handler, 100001);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0ulL] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ImportantMsgTipsLogicNew.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ImportantMsgTipsLogicNew.class, "listUiApi", "getListUiApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ImportantMsgTipsLogicNew.class, "unreadTipsApi", "getUnreadTipsApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/msganchor/unread/UnreadTipsApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        Companion = new Object() { // from class: X.0ulL
        };
    }

    private final void reportScrollComplete() {
        if (!this.isReportScrollComplete && this.stTime > 0) {
            this.isReportScrollComplete = true;
            C1720600ulb.LIZIZ.LIZJ(this.sessionInfo.getConversationId(), "group", ConversationExtKt.LJJIJIIJIL(this.conversation), System.currentTimeMillis() - this.stTime, this.unreadMsgCount, this.isFetchMsgComplete, "3");
        }
    }

    private final void resetStatus() {
        long orderIndex;
        this.uiHasClickBtn = false;
        this.isLoadingMore = false;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII != null) {
            this.unreadImportantMsgCount = conversationLJII.getUnreadImportantMsgCount();
            this.unreadMsgCount = conversationLJII.getUnreadCount();
            Message lastMessage = conversationLJII.getLastMessage();
            if (lastMessage != null) {
                orderIndex = lastMessage.getOrderIndex();
            } else {
                orderIndex = 0;
            }
            this.lastMsgOrderIndex = orderIndex;
            this.readMsgIndex = conversationLJII.getReadIndex();
        }
    }

    private final void updateLocalExt() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII == null) {
            return;
        }
        Map<String, String> localExt = conversationLJII.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        localExt.put("a:s_oldest_unread_important_msg", "0");
        C1754620veT.LIZ(this.sessionInfo.getConversationId()).LJJ(localExt, new IRequestListener<Conversation>() { // from class: X.0Ehz
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                IMLog.i("updateLocalExt success");
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                String string;
                if (iMError == null || (string = iMError.toString()) == null) {
                    string = "";
                }
                IMLog.LIZJ(string);
            }
        });
    }

    public final void reportAnchorShow() {
        if (!this.isReportAnchorShow) {
            this.isReportAnchorShow = true;
            C1720600ulb c1720600ulb = C1720600ulb.LIZIZ;
            String conversationId = this.sessionInfo.getConversationId();
            String strLJJIJIIJIL = ConversationExtKt.LJJIJIIJIL(this.conversation);
            long j = this.unreadMsgCount;
            c1720600ulb.getClass();
            C1720600ulb.LIZLLL(j, conversationId, "group", strLJJIJIIJIL, "3");
        }
    }

    private final void fillDownUnreadTypeSet() {
        for (Message message : this.unreadImportantMsgList) {
            if (message.getMsgType() == 74 || message.getMsgType() == 140) {
                this.unreadImportantMsgTypeSet.add("unread_red_packet_send_by_owner");
            }
            if (message.isBeenMentionedAnyway()) {
                this.unreadImportantMsgTypeSet.add("mentioned_by_user");
            }
            if (message.isGroupOwnerMessage().booleanValue()) {
                this.unreadImportantMsgTypeSet.add("send_by_group_owner");
            }
        }
    }

    private final Message getLastImportantMsg() {
        int size;
        int i;
        if (((Boolean) SettingImportantMsgCrashFix2560.LIZ.getValue()).booleanValue()) {
            try {
                size = this.unreadImportantMsgList.size();
                i = size - 1;
                if (i >= 0 && i < size) {
                    try {
                        return this.unreadImportantMsgList.get(i);
                    } catch (IndexOutOfBoundsException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.msganchor.importantmsg.imp15", "glasimp6ms", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 14);
                        IMLog.e(e);
                        mobImportantMsgTipsCrash(e, i, size);
                        return null;
                    } catch (NoSuchElementException e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.msganchor.importantmsg.imp15", "glasimp6ms", "java/util/NoSuchElementException", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 14);
                        IMLog.e(e);
                        mobImportantMsgTipsCrash(e, i, size);
                        return null;
                    }
                }
                return null;
            } catch (IndexOutOfBoundsException e3) {
                e = e3;
                size = 0;
                i = 0;
            } catch (NoSuchElementException e4) {
                e = e4;
                size = 0;
                i = 0;
            }
        } else {
            if (!this.unreadImportantMsgList.isEmpty()) {
                return (Message) CollectionsKt___CollectionsKt.last((List) this.unreadImportantMsgList);
            }
            return null;
        }
    }

    private final String getUnreadCountStr() {
        Context context = (Context) getInjectionAware().get(Context.class, null);
        long j = this.unreadImportantMsgCount;
        if (j > 99) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(context.getString(R.string.__res_0x7f114c62));
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
        if (j > 0) {
            String string = context.getString(R.string.__res_0x7f11414d, Long.valueOf(j));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return "";
    }

    private final void init() {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        Long l = (Long) getInjectionAware().LIZ(Long.class, "initUnreadSkipCount");
        long jLongValue4 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        this.unreadImportantMsgCount = jLongValue;
        Long l2 = (Long) getInjectionAware().LIZ(Long.class, "initReadCount");
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = 0;
        }
        this.unreadMsgCount = jLongValue2;
        Long l3 = (Long) getInjectionAware().LIZ(Long.class, "lastMsgOrderIndex");
        if (l3 != null) {
            jLongValue3 = l3.longValue();
        } else {
            jLongValue3 = 0;
        }
        this.lastMsgOrderIndex = jLongValue3;
        Long l4 = (Long) getInjectionAware().LIZ(Long.class, "initReadIndex");
        if (l4 != null) {
            jLongValue4 = l4.longValue();
        }
        this.readMsgIndex = jLongValue4;
    }

    public final void highLightMsg() {
        int iFindFirstCompletelyItemPositionInScreen = getListUiApi().findFirstCompletelyItemPositionInScreen();
        int iFindLastCompletelyItemPositionInScreen = getListUiApi().findLastCompletelyItemPositionInScreen();
        if (iFindFirstCompletelyItemPositionInScreen != -1 && iFindLastCompletelyItemPositionInScreen != -1 && iFindLastCompletelyItemPositionInScreen >= iFindFirstCompletelyItemPositionInScreen) {
            IMLog.i("highLightMsg");
            if (iFindFirstCompletelyItemPositionInScreen > iFindLastCompletelyItemPositionInScreen) {
                return;
            }
            while (true) {
                Message messageByItemPositionInAdapter = getListLogicApi().getMessageByItemPositionInAdapter(iFindFirstCompletelyItemPositionInScreen);
                if (messageByItemPositionInAdapter != null && C1729600v07.LJJJ(messageByItemPositionInAdapter) && messageByItemPositionInAdapter.getIndex() > this.readMsgIndex && messageByItemPositionInAdapter.getOrderIndex() > this.oldestUnreadMsgOrderIndex && messageByItemPositionInAdapter.getOrderIndex() < this.newestUnreadMsgOrderIndex) {
                    getListUiApi().highLightViewHolderByPosition(iFindFirstCompletelyItemPositionInScreen);
                }
                if (iFindFirstCompletelyItemPositionInScreen != iFindLastCompletelyItemPositionInScreen) {
                    iFindFirstCompletelyItemPositionInScreen++;
                } else {
                    return;
                }
            }
        }
    }

    private final boolean checkIsAllUnreadSkipMuteMsgCount() {
        if (this.hasClickUnreadSkipMuteTips) {
            return true;
        }
        IMLog.i("checkIsAllUnreadSkipMuteMsgCount");
        int iFindMessagePositionByOrderIndex = getListLogicApi().findMessagePositionByOrderIndex(this.manualScrollOldestMsgOrderIndex, AdapterController.TypeEnum.IN_MEMORY);
        this.unreadImportantMsgList.clear();
        int sizeInAdapter = getListLogicApi().getSizeInAdapter();
        boolean z = false;
        int i = 0;
        for (int i2 = iFindMessagePositionByOrderIndex + 1; i2 < sizeInAdapter; i2++) {
            Message dataPositioned = getListLogicApi().getDataPositioned(i2, AdapterController.TypeEnum.IN_ADAPTER);
            if (dataPositioned.getIndex() <= this.readMsgIndex) {
                break;
            }
            if (C1729600v07.LJJJ(dataPositioned)) {
                i++;
                this.unreadImportantMsgList.add(dataPositioned);
                if (i >= this.unreadImportantMsgCount) {
                    break;
                }
            }
        }
        if (i >= this.unreadImportantMsgCount) {
            z = true;
        }
        this.hasClickUnreadSkipMuteTips = z;
        if (getListLogicApi().getSizeInAdapter() >= this.unreadMsgCount && !this.hasClickUnreadSkipMuteTips && getListLogicApi().findLastUnreadMessageItemPosition(this.readMsgIndex) != -1) {
            this.hasClickUnreadSkipMuteTips = true;
            C1720600ulb c1720600ulb = C1720600ulb.LIZIZ;
            String conversationId = this.sessionInfo.getConversationId();
            long j = this.unreadMsgCount;
            c1720600ulb.getClass();
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("cid", conversationId);
            c1849320y7D.LJIJJLI(j, "unread_count");
            c1720600ulb.LIZ("im_message_list_top_anchor_load_fail", conversationId, c1849320y7D.builder());
        }
        if (this.hasClickUnreadSkipMuteTips) {
            fillDownUnreadTypeSet();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkIsAllUnreadSkipMuteMsgCount count: ");
        sb.append(i);
        sb.append("  unreadSkipMuteCount: ");
        sb.append(this.unreadImportantMsgCount);
        sb.append("   adapterItemCount: ");
        sb.append(getListLogicApi().getSizeInAdapter());
        IMLog.i(StringBuilderCache.release(sb));
        return this.hasClickUnreadSkipMuteTips;
    }

    public final void onScrollStateChanged() {
        if (getUnreadTipsApi().getFlagOfShowUnreadTips()) {
            return;
        }
        boolean z = this.uiHasClickBtn;
        if (this.isToFirstImportantMsg) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("adapterItemCount: ");
            sb.append(this.adapterItemCount);
            sb.append("   currentAdapterItemCount: ");
            sb.append(getListLogicApi().getSizeInAdapter());
            IMLog.i(StringBuilderCache.release(sb));
            if (this.adapterItemCount != getListLogicApi().getSizeInAdapter()) {
                this.adapterItemCount = getListLogicApi().getSizeInAdapter();
                this.currentUnreadPosition = getListLogicApi().switchPositionInAdapter(getListLogicApi().findMessagePositionByOrderIndex(this.firstToPosition, AdapterController.TypeEnum.IN_MEMORY));
            }
            int iFindFirstVisibleItemPositionInScreen = getListUiApi().findFirstVisibleItemPositionInScreen();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lastVisiblePos=");
            sb2.append(iFindFirstVisibleItemPositionInScreen);
            sb2.append(" currentUnreadPosition=");
            sb2.append(this.currentUnreadPosition);
            IMLog.i(StringBuilderCache.release(sb2));
            int i = this.currentUnreadPosition;
            if (iFindFirstVisibleItemPositionInScreen != i) {
                scrollToTargetPosition(i);
                getListLogicApi().setScrollingToUnReadMsg(true);
                return;
            } else {
                this.isToFirstImportantMsg = false;
                getListLogicApi().setScrollingToUnReadMsg(false);
                updateDataAndHighLight(z);
                return;
            }
        }
        updateDataAndHighLight(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onUnreadSkipClick() {
        long orderIndex;
        String str;
        Conversation conversationLJII;
        if (!this.scrollComplete) {
            return;
        }
        if (!this.uiHasClickBtn) {
            this.stTime = System.currentTimeMillis();
            smoothToFirstUnreadSkipMuteMessageTips("clickBtn");
            C1720410ulI c1720410ulI = (C1720410ulI) getState();
            if (c1720410ulI != null) {
                str = c1720410ulI.d;
            } else {
                str = null;
            }
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141b8);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (str != null && str.length() > 0 && StringsKt__StringsJVMKt.startsWith(str, string, true) && C1754050vdY.LJ().LIZ.getInt("view_group_owner_msg", 0) < 2 && (conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId())) != null) {
                C1754270vdu.LJFF().LJJJJ(conversationLJII);
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                int i = c1754050vdYLJ.LIZ.getInt("view_group_owner_msg", 0);
                if (i < 2) {
                    c1754050vdYLJ.LIZ.storeInt("view_group_owner_msg", i + 1);
                }
            }
        } else {
            if (tryHideUnreadSkipMuteMessageTips()) {
                return;
            }
            if (this.unreadImportantMsgList.isEmpty()) {
                orderIndex = -1;
            } else {
                orderIndex = ((Message) CollectionsKt___CollectionsKt.last((List) this.unreadImportantMsgList)).getOrderIndex();
                if (orderIndex != Long.MAX_VALUE) {
                }
            }
            scrollToTargetPosition(getListLogicApi().switchPositionInAdapter(getListLogicApi().findMessagePositionByOrderIndex(orderIndex, AdapterController.TypeEnum.IN_MEMORY)));
        }
        this.uiHasClickBtn = true;
    }

    public final void setUsePriority(boolean z) {
        this.usePriority = z;
    }

    private final void scrollToTargetPosition(int i) {
        getListUiApi().scrollToPositionWithOffset(i, 0, "ImportantMsgTipsLogicNew");
        this.preListSize = this.unreadImportantMsgList.size();
        sendEmptyMessageDelayed(100001, 500L);
        this.scrollComplete = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void newMessageTipsViewHide(C1716380uen event) {
        C1720410ulI c1720410ulI;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.sessionInfo.isSameConversation(event.LIZ) && (c1720410ulI = (C1720410ulI) getState()) != null && c1720410ulI.a && this.uiHasClickBtn) {
            hideTips();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onClearMsgEvent(C396240FYt clearMsgActionEvent) {
        Intrinsics.checkNotNullParameter(clearMsgActionEvent, "clearMsgActionEvent");
        IMLog.i("yyyyyyyyyyyyyyy onClearMsgEvent");
        if (Intrinsics.areEqual(this.sessionInfo.getConversationId(), clearMsgActionEvent.LIZ)) {
            IMLog.i("yyyyyyyyyyyyyyy hideTips");
            hideTips();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onHidden(boolean z) {
        super.onHidden(z);
        if (z) {
            this.unreadImportantMsgCount = 0L;
            this.unreadMsgCount = 0L;
            C1720410ulI c1720410ulI = (C1720410ulI) getState();
            if (c1720410ulI != null && c1720410ulI.a) {
                hideTips();
                return;
            }
            return;
        }
        resetStatus();
        checkIsAllUnreadSkipMuteMsgCount();
        checkShowUnreadSkipMuteMessageTips(false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUnreadTipsGoneEvent(C1720370ulE event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.sessionInfo.isSameConversation(event.LIZ)) {
            if (((Boolean) SettingImportantMsgTipsBugfix.LIZ.getValue()).booleanValue() && event.LIZIZ) {
                this.unreadImportantMsgCount = 0L;
                if (this.usePriority) {
                    hideTips();
                    return;
                }
                return;
            }
            this.uiHasClickBtn = true;
            checkIsAllUnreadSkipMuteMsgCount();
            checkShowUnreadSkipMuteMessageTips(true);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsLogicNew$showTips$1", f = "ImportantMsgTipsLogicNew.kt", i = {0, 0, 0}, l = {466}, m = "invokeSuspend", n = {"$this$launch", MiPushMessage.KEY_TITLE, "arrowDrawableRes"}, s = {"L$0", "L$1", "I$0"})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsLogicNew$showTips$1, reason: invalid class name */
    /* loaded from: classes17.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $elevatorToUp;
        public final /* synthetic */ boolean $isLoadingOld;
        public int I$0;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, boolean z2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$elevatorToUp = z;
            this.$isLoadingOld = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ImportantMsgTipsLogicNew.this.new AnonymousClass1(this.$elevatorToUp, this.$isLoadingOld, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            String displayTitle;
            int i;
            Object displayAvatar = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    i = this.I$0;
                    displayTitle = (String) this.L$1;
                    obj2 = this.L$0;
                    ResultKt.throwOnFailure(displayAvatar);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(displayAvatar);
                obj2 = this.L$0;
                displayTitle = ImportantMsgTipsLogicNew.this.getDisplayTitle(this.$elevatorToUp);
                ImportantMsgTipsLogicNew importantMsgTipsLogicNew = ImportantMsgTipsLogicNew.this;
                if (!importantMsgTipsLogicNew.isLoadingMore && !this.$isLoadingOld) {
                    if (this.$elevatorToUp) {
                        i = R.drawable.im_ic_message_tips_arrow_up;
                    } else {
                        i = R.drawable.im_ic_message_tips_arrow_down;
                    }
                } else {
                    i = R.drawable.im_ic_refresh_small;
                }
                boolean z = this.$elevatorToUp;
                this.L$0 = obj2;
                this.L$1 = displayTitle;
                this.I$0 = i;
                this.label = 1;
                displayAvatar = importantMsgTipsLogicNew.getDisplayAvatar(z, this);
                if (displayAvatar == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            NoticeSessionUtilsKt.runOnMain(obj2, new ALambdaS3S1211000_34(ImportantMsgTipsLogicNew.this, i, (C1720420ulJ) displayAvatar, displayTitle, this.$elevatorToUp, 0));
            return Unit.INSTANCE;
        }
    }

    public final void checkShowUnreadSkipMuteMessageTips(final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentAdapterItemCount: ");
        sb.append(getListLogicApi().getSizeInAdapter());
        IMLog.i(StringBuilderCache.release(sb));
        if (getUnreadTipsApi().getFlagOfShowUnreadTips() || getListLogicApi().getSizeInAdapter() <= 0 || this.hasUnreadSkipMuteMsgTips) {
            return;
        }
        this.hasUnreadSkipMuteMsgTips = true;
        if (this.unreadImportantMsgCount <= 0) {
            if (this.usePriority) {
                hideTips();
            }
        } else {
            TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
            QmiHandler.setName2(transmitHandler, "ImportantMsgTipsLogicNew_checkShowUnreadSkipMuteMessageTips");
            transmitHandler.post(new Runnable() { // from class: X.0ulK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    long orderIndex;
                    int iFindFirstVisibleItemPosition = this.a.getListUiApi().findFirstVisibleItemPosition();
                    int iFindLastVisibleItemPosition = this.a.getListUiApi().findLastVisibleItemPosition();
                    if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                        int i2 = iFindFirstVisibleItemPosition;
                        i = 0;
                        while (true) {
                            if (i2 >= 0 && i2 < this.a.getListLogicApi().getSizeInAdapter()) {
                                Message messageByItemPositionInAdapter = this.a.getListLogicApi().getMessageByItemPositionInAdapter(i2);
                                if (messageByItemPositionInAdapter != null && C1729600v07.LJJJ(messageByItemPositionInAdapter)) {
                                    i++;
                                }
                            }
                            if (i2 == iFindLastVisibleItemPosition) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    this.a.highLightMsg();
                    long j = i;
                    ImportantMsgTipsLogicNew importantMsgTipsLogicNew = this.a;
                    long j2 = importantMsgTipsLogicNew.unreadImportantMsgCount;
                    if (j >= j2) {
                        importantMsgTipsLogicNew.hideTips();
                    } else {
                        importantMsgTipsLogicNew.unreadImportantMsgCount = j2 - j;
                        importantMsgTipsLogicNew.showTips(!z, false);
                    }
                    if (!z) {
                        ImportantMsgTipsLogicNew importantMsgTipsLogicNew2 = this.a;
                        Message messageByItemPositionInAdapter2 = importantMsgTipsLogicNew2.getListLogicApi().getMessageByItemPositionInAdapter(iFindFirstVisibleItemPosition);
                        if (messageByItemPositionInAdapter2 != null) {
                            orderIndex = messageByItemPositionInAdapter2.getOrderIndex();
                        } else {
                            orderIndex = Long.MAX_VALUE;
                        }
                        importantMsgTipsLogicNew2.newestUnreadMsgOrderIndex = orderIndex;
                    }
                    ImportantMsgTipsLogicNew importantMsgTipsLogicNew3 = this.a;
                    importantMsgTipsLogicNew3.manualScrollOldestMsgOrderIndex = importantMsgTipsLogicNew3.newestUnreadMsgOrderIndex;
                    importantMsgTipsLogicNew3.allShowSkipMuteCount = i;
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0ulR] */
    public ImportantMsgTipsLogicNew(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.sessionInfo = sessionInfo;
        this.conversation = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        this.unreadImportantMsgList = new ArrayList();
        this.unreadImportantMsgTypeSet = new LinkedHashSet();
        this.newestUnreadMsgOrderIndex = Long.MAX_VALUE;
        this.oldestUnreadMsgOrderIndex = Long.MIN_VALUE;
        this.listLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.listUiApi$delegate = getInjectionAware().LJIIIZ(this, ListApi.class, null);
        this.unreadTipsApi$delegate = getInjectionAware().LJIIIZ(this, UnreadTipsApi.class, null);
        this.scrollComplete = true;
        final Looper looperLIZ = C558860LpB.LIZ();
        TransmitHandler transmitHandler = new TransmitHandler(looperLIZ) { // from class: X.0UtZ
            @Override // android.os.Handler
            public final void handleMessage(android.os.Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(android.os.Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                if (msg.what == 100001) {
                    int size = this.r.unreadImportantMsgList.size();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("check scroll state, currentSize: ");
                    sb.append(size);
                    sb.append(", preListSize: ");
                    sb.append(this.r.preListSize);
                    IMLog.i(StringBuilderCache.release(sb));
                    QmiHandler.removeMessages2(this, 100001);
                    ImportantMsgTipsLogicNew importantMsgTipsLogicNew = this.r;
                    if (size == importantMsgTipsLogicNew.preListSize) {
                        importantMsgTipsLogicNew.onScrollStateChanged();
                        int size2 = this.r.unreadImportantMsgList.size();
                        ImportantMsgTipsLogicNew importantMsgTipsLogicNew2 = this.r;
                        if (size2 == importantMsgTipsLogicNew2.preListSize) {
                            sendEmptyMessageDelayed(100001, 500L);
                            return;
                        } else {
                            importantMsgTipsLogicNew2.scrollComplete = true;
                            return;
                        }
                    }
                    importantMsgTipsLogicNew.scrollComplete = true;
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ImportantMsgTipsLogicNew_<init>_handler");
        this.handler = (HandlerC790900UtZ) transmitHandler;
        final Context context = (Context) getInjectionAware().get(Context.class, null);
        this.smoothScroller = new LinearSmoothScroller(context) { // from class: X.0ulR
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int getVerticalSnapPreference() {
                return -1;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getDisplayTitle(boolean r10) {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.rips.InjectionAware r2 = r9.getInjectionAware()
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            r0 = 0
            java.lang.Object r6 = r2.get(r1, r0)
            android.content.Context r6 = (android.content.Context) r6
            r7 = 2131837368(0x7f1141b8, float:1.930793E38)
            r8 = 2131838019(0x7f114443, float:1.930925E38)
            r5 = 1
            java.lang.String r4 = "getString(...)"
            r3 = 2131837585(0x7f114291, float:1.930837E38)
            if (r10 == 0) goto L6a
            java.util.Set r1 = r9.getUnreadSkipMuteMsgTypeSet()
            if (r1 == 0) goto L39
            int r0 = r1.size()
            if (r0 != r5) goto L65
            java.lang.Object r1 = kotlin.collections.CollectionsKt.first(r1)
            java.lang.String r0 = "mentioned_by_user"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L53
            java.lang.String r2 = r6.getString(r8)
        L37:
            if (r2 != 0) goto L40
        L39:
            java.lang.String r2 = r6.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
        L40:
            java.lang.String r1 = r9.getUnreadCountStr()
        L44:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            return r0
        L53:
            java.lang.String r0 = "send_by_group_owner"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L60
            java.lang.String r2 = r6.getString(r7)
            goto L37
        L60:
            java.lang.String r2 = r6.getString(r3)
            goto L37
        L65:
            java.lang.String r2 = r6.getString(r3)
            goto L37
        L6a:
            com.bytedance.im.core.model.Message r2 = r9.getLastImportantMsg()
            if (r2 == 0) goto L7c
            boolean r0 = r2.isBeenMentionedAnyway()
            if (r0 == 0) goto L8e
            java.lang.String r2 = r6.getString(r8)
        L7a:
            if (r2 != 0) goto L83
        L7c:
            java.lang.String r2 = r6.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
        L83:
            java.util.Set<java.lang.String> r0 = r9.unreadImportantMsgTypeSet
            int r0 = r0.size()
            if (r0 <= r5) goto Lba
            java.lang.String r1 = ""
            goto L44
        L8e:
            int r1 = r2.getMsgType()
            r0 = 74
            if (r1 == r0) goto Lb2
            int r1 = r2.getMsgType()
            r0 = 140(0x8c, float:1.96E-43)
            if (r1 == r0) goto Lb2
            java.lang.Boolean r0 = r2.isGroupOwnerMessage()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lad
            java.lang.String r2 = r6.getString(r7)
            goto L7a
        Lad:
            java.lang.String r2 = r6.getString(r3)
            goto L7a
        Lb2:
            r0 = 2131838944(0x7f1147e0, float:1.9311126E38)
            java.lang.String r2 = r6.getString(r0)
            goto L7a
        Lba:
            java.lang.String r1 = r9.getUnreadCountStr()
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsLogicNew.getDisplayTitle(boolean):java.lang.String");
    }

    private final void updateDataAndHighLight(boolean z) {
        long orderIndex;
        long orderIndex2;
        highLightMsg();
        if (z) {
            Message messageByItemPositionInAdapter = getListLogicApi().getMessageByItemPositionInAdapter(getListUiApi().findLastCompletelyItemPositionInScreen());
            if (messageByItemPositionInAdapter != null) {
                orderIndex2 = messageByItemPositionInAdapter.getOrderIndex();
            } else {
                orderIndex2 = Long.MIN_VALUE;
            }
            if (orderIndex2 >= this.oldestUnreadMsgOrderIndex) {
                this.oldestUnreadMsgOrderIndex = orderIndex2;
            }
            ArrayList arrayList = new ArrayList();
            for (Message message : this.unreadImportantMsgList) {
                long j = this.oldestUnreadMsgOrderIndex + 1;
                long j2 = this.newestUnreadMsgOrderIndex;
                long orderIndex3 = message.getOrderIndex();
                if (j <= orderIndex3 && orderIndex3 < j2) {
                    arrayList.add(message);
                }
            }
            this.unreadImportantMsgList.clear();
            this.unreadImportantMsgList.addAll(arrayList);
            this.unreadImportantMsgCount = this.unreadImportantMsgList.size();
        } else {
            Message messageByItemPositionInAdapter2 = getListLogicApi().getMessageByItemPositionInAdapter(getListUiApi().findFirstCompletelyItemPositionInScreen());
            if (messageByItemPositionInAdapter2 != null) {
                orderIndex = messageByItemPositionInAdapter2.getOrderIndex();
            } else {
                orderIndex = Long.MAX_VALUE;
            }
            if (orderIndex <= this.newestUnreadMsgOrderIndex) {
                this.newestUnreadMsgOrderIndex = orderIndex;
            }
            if (this.manualScrollOldestMsgOrderIndex <= this.newestUnreadMsgOrderIndex) {
                return;
            }
            int iFindMessagePositionByOrderIndex = getListLogicApi().findMessagePositionByOrderIndex(this.manualScrollOldestMsgOrderIndex, AdapterController.TypeEnum.IN_MEMORY);
            int iFindMessagePositionByOrderIndex2 = getListLogicApi().findMessagePositionByOrderIndex(this.newestUnreadMsgOrderIndex, AdapterController.TypeEnum.IN_MEMORY);
            int i = iFindMessagePositionByOrderIndex + 1;
            int i2 = 0;
            if (i <= iFindMessagePositionByOrderIndex2) {
                while (true) {
                    if (C1729600v07.LJJJ(getListLogicApi().getDataPositioned(i, AdapterController.TypeEnum.IN_MEMORY))) {
                        i2++;
                    }
                    if (i == iFindMessagePositionByOrderIndex2) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            this.allShowSkipMuteCount += i2;
            this.unreadImportantMsgCount -= i2;
            this.manualScrollOldestMsgOrderIndex = this.newestUnreadMsgOrderIndex;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkHideSkipMuteTips allShowSkipMuteCount: ");
            sb.append(this.allShowSkipMuteCount);
            sb.append("  unreadSkipMuteCount: ");
            sb.append(this.unreadImportantMsgCount);
            IMLog.i(StringBuilderCache.release(sb));
        }
        IMLog.i("updateView unreadSkipMuteCount: " + this.unreadImportantMsgCount);
        if (this.unreadImportantMsgCount <= 0) {
            hideTips();
        } else {
            showTips(!z, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void smoothToFirstUnreadSkipMuteMessageTips(String str) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("smoothToFirstUnreadSkipMuteMessageTips from: ");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        boolean z2 = false;
        if (!getListLogicApi().isEmpty() && !checkIsAllUnreadSkipMuteMsgCount()) {
            this.isLoadingMore = true;
            int i = this.pullDataCount;
            if (i > 600) {
                this.pullDataCount = 0;
                this.isLoadingMore = false;
                hideTips();
                return;
            }
            this.pullDataCount = i + 1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("load allUnreadCount ");
            sb2.append(this.unreadMsgCount);
            IMLog.i(StringBuilderCache.release(sb2));
            if (this.unreadMsgCount > 50) {
                getListLogicApi().loadOld(((int) this.unreadMsgCount) + 1, "JumpUnread");
            } else {
                getListLogicApi().loadOld(51, "JumpUnread");
            }
            C1720410ulI c1720410ulI = (C1720410ulI) getState();
            if (c1720410ulI != null) {
                z2 = c1720410ulI.e;
            }
            showTips(z2, true);
            return;
        }
        this.isFetchMsgComplete = true;
        reportScrollComplete();
        this.isLoadingMore = false;
        if (!this.unreadImportantMsgList.isEmpty()) {
            long orderIndex = ((Message) CollectionsKt___CollectionsKt.last((List) this.unreadImportantMsgList)).getOrderIndex();
            if (orderIndex != -1) {
                this.isToFirstImportantMsg = true;
                this.firstToPosition = orderIndex;
                this.currentUnreadPosition = getListLogicApi().switchPositionInAdapter(getListLogicApi().findMessagePositionByOrderIndex(this.firstToPosition, AdapterController.TypeEnum.IN_MEMORY));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("currentUnreadPosition: ");
                sb3.append(this.currentUnreadPosition);
                sb3.append("  adapter.itemCount: ");
                sb3.append(getListLogicApi().getSizeInAdapter());
                IMLog.i(StringBuilderCache.release(sb3));
                this.adapterItemCount = getListLogicApi().getSizeInAdapter();
                C1720410ulI c1720410ulI2 = (C1720410ulI) getState();
                if (c1720410ulI2 != null) {
                    z = c1720410ulI2.e;
                } else {
                    z = false;
                }
                showTips(z, false);
                scrollToTargetPosition(this.currentUnreadPosition);
                getListLogicApi().setScrollingToUnReadMsg(true);
            }
        }
    }

    public final void showTips(boolean z, boolean z2) {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        if (getUnreadTipsApi().getFlagOfShowUnreadTips() || (lifecycleOwner = ContextExtKt.getLifecycleOwner((Context) getInjectionAware().get(Context.class, null))) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(z, z2, null), 2, null);
    }

    private final void getDisplayAvatarFromMsg(Message message, Function1<? super C1720420ulJ, Unit> function1) {
        if (message == null) {
            function1.invoke(null);
            return;
        }
        if (message.getMsgType() != 74 && message.getMsgType() != 140) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = String.valueOf(message.getSender());
            c0ff8.LIZ.LIZIZ = message.getSecSender();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "ImportantMsgTipsLogicNew-getDisplayAvatar";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS918S0100000_34(function1, (Function1<? super List<? extends Emoji>, Unit>) 351));
            return;
        }
        function1.invoke(new C1720420ulJ(false, null, R.drawable.im_elevator_red_packet_icon));
    }

    public final void logTipsEvent(String event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = (int) this.unreadImportantMsgCount;
        if (this.conversation != null) {
            String str2 = C1848800y6N.LIZ;
            String conversationId = this.sessionInfo.getConversationId();
            String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(this.conversation);
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("group_type", strLJJJLZIJ);
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            c1849320y7D.LJJIFFI("anchor_type", str);
            if (i > 0) {
                c1849320y7D.LJIL(i, "message_cnt");
            }
            C1866710yZG.LJFF(event, c1849320y7D.builder());
        }
    }

    public final Object getDisplayAvatar(boolean z, Continuation<? super C1720420ulJ> continuation) {
        String str;
        Message messageLJII;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (z) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
            if (conversationLJII != null) {
                String conversationId = conversationLJII.getConversationId();
                Map<String, String> localExt = conversationLJII.getLocalExt();
                if (localExt != null && (str = localExt.get("a:s_oldest_unread_important_msg")) != null && str.length() > 0 && !Intrinsics.areEqual(str, "0") && (messageLJII = C1745320vPT.LIZ().LJII(conversationId, str)) != null && !messageLJII.isRecalled() && !messageLJII.isDeleted()) {
                    getDisplayAvatarFromMsg(messageLJII, new ALambdaS907S0100000_23(safeContinuation, (Continuation<? super C1720420ulJ>) 409));
                } else {
                    Result.m1866constructorimpl(null);
                    safeContinuation.resumeWith(null);
                }
            } else {
                Result.m1866constructorimpl(null);
                safeContinuation.resumeWith(null);
            }
        } else {
            getDisplayAvatarFromMsg(getLastImportantMsg(), new ALambdaS907S0100000_23(safeContinuation, (Continuation<? super C1720420ulJ>) 410));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    private final void mobImportantMsgTipsCrash(Exception exc, int i, int i2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("crash_msg", exc.getMessage());
        c1849320y7D.LJI(exc.getCause(), "crash_cause");
        c1849320y7D.LJI(exc.getStackTrace(), "crash_stack_trace");
        c1849320y7D.LJIL(i, "index");
        c1849320y7D.LJIL(i2, "size");
        C1866710yZG.LJFF("important_msg_tips_crash", c1849320y7D.builder());
    }
}
