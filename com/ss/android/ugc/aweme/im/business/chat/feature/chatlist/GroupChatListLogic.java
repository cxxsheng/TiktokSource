package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist;

import X.AnonymousClass0300;
import X.C043E;
import X.C0FTI;
import X.C0KO3;
import X.C1703320uJj;
import X.C1703330uJk;
import X.C1710500uVJ;
import X.C1710510uVK;
import X.C1710870uVu;
import X.C1715090uci;
import X.C1717160ug3;
import X.C1723450uqC;
import X.C1731250v2m;
import X.C1736770vBg;
import X.C1740710vI2;
import X.C1745320vPT;
import X.C1748690vUu;
import X.C1754050vdY;
import X.C440501gm;
import X.C514470Jzm;
import X.C582190Mli;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.GroupChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.group.GroupChatListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.StepTaskUtil;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.OfflineNotificationServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupAutoCreateNoticeServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupConversationQueryServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMemberServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatRipsOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.reply.manager.PictureSwitchManager;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.ActiveType;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class GroupChatListLogic extends ChatListLogic implements GroupChatListApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1715090uci Companion;
    public boolean conversationInCache;
    public final ReadOnlyProperty conversationInfo$delegate;
    public final ReadOnlyProperty conversationQuery$delegate;
    public Message groupChatGreetEmoji;
    public final ReadOnlyProperty groupNoticeLogic$delegate;
    public final C1710870uVu groupPFPBatchInfoChangeListener;
    public final GroupSessionInfo groupSessionInfo;
    public boolean hasCheckShowGroupInviteBottomFragment;
    public boolean isFirstUpdateMessage;
    public final ReadOnlyProperty memberServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public void checkConversation() {
    }

    public final boolean getConversationInCache() {
        return this.conversationInCache;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public boolean needFirstFrameOpt() {
        return ImEnterChatRipsOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        onGroupChatListLogic();
    }

    private final ConversationInfoServiceLogic getConversationInfo() {
        return (ConversationInfoServiceLogic) this.conversationInfo$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final GroupConversationQueryServiceLogic getConversationQuery() {
        return (GroupConversationQueryServiceLogic) this.conversationQuery$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final GroupAutoCreateNoticeServiceLogic getGroupNoticeLogic() {
        return (GroupAutoCreateNoticeServiceLogic) this.groupNoticeLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final GroupMemberServiceLogic getMemberServiceLogic() {
        return (GroupMemberServiceLogic) this.memberServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final void refreshData() {
        C440501gm.LIZ();
        ImPerfMonitor.LJIILIIL(getSessionInfo().getConversationId());
        getMAdapterController().clear();
        loadInitialMessages();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onCreateOpt() {
        MutableLiveData<C1710500uVJ> mutableLiveData;
        super.onCreateOpt();
        GroupConversationQueryServiceLogic conversationQuery = getConversationQuery();
        if (conversationQuery != null && (mutableLiveData = conversationQuery.d) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514470Jzm(new ALambdaS918S0100000_34(this, 164)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.group.GroupChatListApi
    public void showOnlinePrivacyTips() throws Resources.NotFoundException {
        String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11127a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        addSystemMsgToDB(string, null, 103, true, false);
        C1754050vdY.LJ().LIZ.storeBoolean("has_show_online_privacy_tips", false);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0uci] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupChatListLogic.class, "memberServiceLogic", "getMemberServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupMemberServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupChatListLogic.class, "groupNoticeLogic", "getGroupNoticeLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupAutoCreateNoticeServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GroupChatListLogic.class, "conversationInfo", "getConversationInfo()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GroupChatListLogic.class, "conversationQuery", "getConversationQuery()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupConversationQueryServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        Companion = new Object() { // from class: X.0uci
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void observerDataAfterBootFinish() {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<C1710510uVK> mutableLiveData2;
        super.observerDataAfterBootFinish();
        ConversationInfoServiceLogic conversationInfo = getConversationInfo();
        if (conversationInfo != null && (mutableLiveData2 = conversationInfo.h) != null) {
            mutableLiveData2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514470Jzm(new ALambdaS918S0100000_34(this, 162)));
        }
        GroupPFPHelper.a.LJIIJJI(getSessionInfo().getConversationId());
        GroupPFPHelper.LJIILJJIL(this.groupPFPBatchInfoChangeListener);
        GroupMemberServiceLogic memberServiceLogic = getMemberServiceLogic();
        if (memberServiceLogic != null && (mutableLiveData = memberServiceLogic.g) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514470Jzm(new ALambdaS918S0100000_34(this, 163)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        if (getGroupNoticeLogic() != null) {
            List<Message> msgList = getMMessageModel().LIZLLL();
            Intrinsics.checkNotNullParameter(msgList, "msgList");
            C0FTI.LIZ(msgList);
        }
        if (getSessionInfo().getEnterFrom() == 9) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
            Map<String, Boolean> map = ImSceneSayHelloHelper.LIZ;
            if (conversationLJII != null && conversationLJII.isGroupChat()) {
                ConversationExtKt.LLLII(conversationLJII, "a:s_new_create_group_say_hello_scene", "0", true);
            }
        }
        GroupPFPHelper.a.LJIIL(getSessionInfo().getConversationId());
        GroupPFPHelper.LJIJI(this.groupPFPBatchInfoChangeListener);
        super.onDestroy();
    }

    private final void onGroupChatListLogic() {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<C1710510uVK> mutableLiveData2;
        MutableLiveData<C1710500uVJ> mutableLiveData3;
        GroupConversationQueryServiceLogic conversationQuery = getConversationQuery();
        if (conversationQuery != null && (mutableLiveData3 = conversationQuery.d) != null) {
            mutableLiveData3.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514470Jzm(new ALambdaS918S0100000_34(this, 165)));
        }
        ConversationInfoServiceLogic conversationInfo = getConversationInfo();
        if (conversationInfo != null && (mutableLiveData2 = conversationInfo.h) != null) {
            mutableLiveData2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514470Jzm(new ALambdaS918S0100000_34(this, 166)));
        }
        GroupMemberServiceLogic memberServiceLogic = getMemberServiceLogic();
        if (memberServiceLogic != null && (mutableLiveData = memberServiceLogic.g) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514470Jzm(new ALambdaS918S0100000_34(this, 167)));
        }
        GroupPFPHelper.a.LJIIJJI(getSessionInfo().getConversationId());
        GroupPFPHelper.LJIILJJIL(this.groupPFPBatchInfoChangeListener);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public void tryShowGroupInviteTopBar() {
        if (this.isFirstUpdateMessage && getSessionInfo() != null && getSessionInfo().isGroupChat() && getSessionInfo().getConversationId() != null) {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            String conversationId = getSessionInfo().getConversationId();
            c1754050vdYLJ.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_dismiss_group_invite_more_notice");
            sb.append(conversationId);
            if (Boolean.valueOf(c1754050vdYLJ.LIZ.getBoolean(StringBuilderCache.release(sb), true)).booleanValue()) {
                C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                String conversationId2 = getSessionInfo().getConversationId();
                c1754050vdYLJ2.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("key_dismiss_group_invite_more_notice_time");
                sb2.append(conversationId2);
                int i = c1754050vdYLJ2.LIZ.getInt(StringBuilderCache.release(sb2), 0);
                AnonymousClass0300 anonymousClass0300 = C043E.LIZ;
                SettingsManager settingsManager = SettingsManager.getInstance();
                AnonymousClass0300 anonymousClass03002 = C043E.LIZ;
                AnonymousClass0300 anonymousClass03003 = (AnonymousClass0300) settingsManager.getValueSafely("im_group_share", AnonymousClass0300.class, anonymousClass03002);
                if (anonymousClass03003 != null) {
                    anonymousClass03002 = anonymousClass03003;
                }
                if (i < anonymousClass03002.LIZ()) {
                    getMMainHandler().post(new Runnable() { // from class: X.0uV9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RecyclerView.LayoutManager layoutManager;
                            int iFindLastVisibleItemPositionInScreen;
                            GroupChatListLogic groupChatListLogic = this.a;
                            int iFindFirstVisibleItemPositionInScreen = 0;
                            groupChatListLogic.isFirstUpdateMessage = false;
                            RecyclerView mRecyclerView = groupChatListLogic.getMRecyclerView();
                            if (mRecyclerView != null) {
                                layoutManager = mRecyclerView.getLayoutManager();
                            } else {
                                layoutManager = null;
                            }
                            ChatLinearLayoutManager chatLinearLayoutManager = (ChatLinearLayoutManager) layoutManager;
                            if (chatLinearLayoutManager != null) {
                                iFindFirstVisibleItemPositionInScreen = chatLinearLayoutManager.findFirstVisibleItemPositionInScreen();
                                iFindLastVisibleItemPositionInScreen = chatLinearLayoutManager.findLastVisibleItemPositionInScreen();
                            } else {
                                iFindLastVisibleItemPositionInScreen = 0;
                            }
                            List<Message> listLJIILLIIL = this.a.getMAdapterController().LJIILLIIL(AdapterController.TypeEnum.IN_ADAPTER);
                            int size = (listLJIILLIIL.size() - 1) - iFindLastVisibleItemPositionInScreen;
                            int size2 = (listLJIILLIIL.size() - 1) - iFindFirstVisibleItemPositionInScreen;
                            if (!listLJIILLIIL.isEmpty() && size >= 0 && size < listLJIILLIIL.size() && size2 >= 0) {
                                listLJIILLIIL.size();
                            }
                        }
                    });
                }
            }
        }
    }

    public final void setConversationInCache(boolean z) {
        this.conversationInCache = z;
    }

    private final boolean canAddToAdapterController(Message message) {
        return !isFilterGroupRenameNotifyText(message);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.group.GroupChatListApi
    public void setGroupChatGreetEmoji(Message message) {
        this.groupChatGreetEmoji = message;
        getChatListMessagePipelineHandler().LJI(message, null);
    }

    private final GroupNoticeContent GsonUtilPaseGroupNoticeContent(String str) {
        try {
            return (GroupNoticeContent) GsonUtil.LJ(GroupNoticeContent.class, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.chatlist.gro47", "gsoutipas5grnotcon2", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Subscribe
    public final void onDeleteMessage(C1703330uJk event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getSessionInfo().isSameConversation(event.LIZ)) {
            setGroupChatGreetEmoji(null);
        }
    }

    @Subscribe
    public final void onDeleteOnlineGreetMessage(C1703320uJj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ != null && getSessionInfo().isSameConversation(event.LIZ)) {
            setGroupChatGreetEmoji(null);
        }
    }

    public final void onSuccess(Conversation conversation) {
        if (!this.conversationInCache && conversation != null && getMAdapterController().isEmpty()) {
            this.conversationInCache = true;
            refreshData();
        }
        updateActiceStatus$default(this, false, 1, null);
    }

    public final void updateActiceStatus(boolean z) {
        String toastContent;
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(UserActiveFetchScene.CHAT_PULL, this.groupSessionInfo.getConversationId());
        if (groupActiveInfoLJIIIZ != null) {
            toastContent = groupActiveInfoLJIIIZ.getToastContent();
        } else {
            toastContent = null;
        }
        if (C1748690vUu.LIZ(this.groupSessionInfo.getGroupDescription()) && !TextUtils.isEmpty(toastContent) && z && shouldShowOnlinePrivacyTips(groupActiveInfoLJIIIZ)) {
            showOnlinePrivacyTips();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0uVu] */
    public GroupChatListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        SessionInfo sessionInfo = getSessionInfo();
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo");
        this.groupSessionInfo = (GroupSessionInfo) sessionInfo;
        this.memberServiceLogic$delegate = getInjectionAware().LJI(this, GroupMemberServiceLogic.class, null);
        this.groupNoticeLogic$delegate = getInjectionAware().LJI(this, GroupAutoCreateNoticeServiceLogic.class, null);
        this.isFirstUpdateMessage = true;
        this.conversationInCache = true;
        this.conversationInfo$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
        this.conversationQuery$delegate = getInjectionAware().LJI(this, GroupConversationQueryServiceLogic.class, null);
        this.groupPFPBatchInfoChangeListener = new C0KO3() { // from class: X.0uVu
            @Override // X.C0KO3
            public final void LIZ(final long j) {
                RecyclerView mRecyclerView = this.LIZ.getMRecyclerView();
                if (mRecyclerView != null) {
                    final GroupChatListLogic groupChatListLogic = this.LIZ;
                    TimonTransmit.android_view_View_post(mRecyclerView, new Runnable() { // from class: X.0uVt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RecyclerView.LayoutManager layoutManager;
                            LinearLayoutManager linearLayoutManager;
                            boolean z;
                            Object objValueOf;
                            IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("notifyGroupPFPInfoChange 轮次信息更新 GroupChatListLogic batchId = ");
                            sb.append(j);
                            sb.append(" threadName = ");
                            sb.append(ThreadMethodProxy.currentThread().getName());
                            Map map = null;
                            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                            RecyclerView mRecyclerView2 = groupChatListLogic.getMRecyclerView();
                            if (mRecyclerView2 != null) {
                                layoutManager = mRecyclerView2.getLayoutManager();
                            } else {
                                layoutManager = null;
                            }
                            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                                final GroupChatListLogic groupChatListLogic2 = groupChatListLogic;
                                final long j2 = j;
                                int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                                int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                                int iMax = Math.max(Math.min(iFindFirstCompletelyVisibleItemPosition, iFindLastCompletelyVisibleItemPosition) - 3, 0);
                                int iMin = Math.min(Math.max(iFindFirstCompletelyVisibleItemPosition, iFindLastCompletelyVisibleItemPosition) + 2, groupChatListLogic2.getMAdapterController().LJIJI(AdapterController.TypeEnum.IN_MEMORY)) - 1;
                                if (iMax <= iMin) {
                                    int i = iMax;
                                    while (true) {
                                        final Message messageLJIILL = groupChatListLogic2.getMAdapterController().LJIILL(groupChatListLogic2.getMAdapterController().LIZJ(i), AdapterController.TypeEnum.IN_MEMORY);
                                        IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_PFP;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("ylqrecall 获取到的屏上消息 min = ");
                                        sb2.append(iMax);
                                        sb2.append(" max = ");
                                        sb2.append(iMin);
                                        sb2.append(" index = ");
                                        sb2.append(i);
                                        sb2.append(" messageid = ");
                                        sb2.append(messageLJIILL.getMsgId());
                                        sb2.append(" message.refMsgId = ");
                                        sb2.append(messageLJIILL.getRefMsgId());
                                        sb2.append("  message.ref = ");
                                        sb2.append(messageLJIILL.getReferenceInfo());
                                        IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), map);
                                        if (messageLJIILL.getMsgType() != 116 && messageLJIILL.getMsgType() != 111) {
                                            if (messageLJIILL.getReferenceInfo() != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            long refMsgId = 0;
                                            if (z || messageLJIILL.getRefMsgId() > 0) {
                                                C576700Mcr.LIZ.getClass();
                                                final RefMsgHint refMsgHintLJI = C576700Mcr.LJI(messageLJIILL);
                                                if (refMsgHintLJI != null) {
                                                    refMsgId = refMsgHintLJI.getRefMsgId();
                                                }
                                                Conversation conversationLJII = C1723450uqC.LIZ().LJII(groupChatListLogic2.groupSessionInfo.getConversationId());
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("ylqrecall 该消息为引用消息 msgid = ");
                                                sb3.append(refMsgId);
                                                sb3.append(" type = ");
                                                if (refMsgHintLJI != null) {
                                                    objValueOf = Integer.valueOf(refMsgHintLJI.getRefMsgType());
                                                } else {
                                                    objValueOf = map;
                                                }
                                                sb3.append(objValueOf);
                                                IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb3), map);
                                                if (refMsgHintLJI != null && (refMsgHintLJI.getRefMsgType() == 111 || refMsgHintLJI.getRefMsgType() == 116)) {
                                                    IMLog2.LIZ(iMModuleTag2, "ylqrecall 该引用消息引用内容为换图", map);
                                                    final int i2 = i;
                                                    C1745320vPT.LIZ().LJFF(refMsgId, conversationLJII, new IRequestListener<Message>() { // from class: X.0uVA
                                                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                        public final void onFailure(IMError iMError) {
                                                            IMLog2.LIZJ(IMModuleTag.GROUP_PFP, "ylqrecall 未找到引用的消息");
                                                        }

                                                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                        public final void onSuccess(Message message) {
                                                            GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                                                            if (GroupPFPHelper.LIZLLL(message) == j2) {
                                                                IMModuleTag iMModuleTag3 = IMModuleTag.GROUP_PFP;
                                                                StringBuilder sb4 = StringBuilderCache.get();
                                                                sb4.append("ylqrecall 更新引用消息 msgid = ");
                                                                sb4.append(messageLJIILL.getMsgId());
                                                                sb4.append(" 被引用消息id = ");
                                                                sb4.append(refMsgHintLJI.getRefMsgId());
                                                                sb4.append(" index = ");
                                                                sb4.append(i2);
                                                                IMLog2.LIZ(iMModuleTag3, StringBuilderCache.release(sb4), null);
                                                                groupChatListLogic2.getMAdapterController().LJIIJJI(i2, "group_pfp_batch_info_change_ref");
                                                            }
                                                        }
                                                    });
                                                    map = null;
                                                }
                                            }
                                        } else {
                                            IMLog2.LIZ(iMModuleTag2, "ylqrecall 该消息非引用消息", null);
                                            GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                                            if (GroupPFPHelper.LIZLLL(messageLJIILL) != j2) {
                                                map = null;
                                            } else {
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("ylqrecall 更新消息 msgid = ");
                                                sb4.append(messageLJIILL.getMsgId());
                                                sb4.append(" index = ");
                                                sb4.append(i);
                                                String strRelease = StringBuilderCache.release(sb4);
                                                map = null;
                                                IMLog2.LIZ(iMModuleTag2, strRelease, null);
                                                groupChatListLogic2.getMAdapterController().LJIIJJI(i, "group_pfp_batch_info_change");
                                                PictureSwitchManager.Companion.LIZLLL(messageLJIILL, "onGroupPFPInfoChange");
                                            }
                                        }
                                        if (i != iMin) {
                                            i++;
                                        } else {
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    });
                }
            }
        };
    }

    private final boolean canFirstInviteAdapterController(Message message) {
        Conversation conversationLJII;
        if (message == null || message.getMsgType() != 1001 || (conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId())) == null || !conversationLJII.isGroupChat()) {
            return false;
        }
        if (ConversationExtKt.LJJJLZIJ(conversationLJII) != LiveAudienceAvatarConfig.DEFAULT && ConversationExtKt.LJJJLZIJ(conversationLJII) != "face_to_face") {
            return false;
        }
        String content = message.getContent();
        Intrinsics.checkNotNullExpressionValue(content, "getContent(...)");
        GroupNoticeContent groupNoticeContentGsonUtilPaseGroupNoticeContent = GsonUtilPaseGroupNoticeContent(content);
        if (groupNoticeContentGsonUtilPaseGroupNoticeContent == null) {
            return false;
        }
        if ((groupNoticeContentGsonUtilPaseGroupNoticeContent.getType() != 100100 && groupNoticeContentGsonUtilPaseGroupNoticeContent.getType() != 100113) || !groupNoticeContentGsonUtilPaseGroupNoticeContent.isFirstInvite()) {
            return false;
        }
        return true;
    }

    private final boolean isFilterGroupRenameNotifyText(Message message) {
        Conversation conversationLJII;
        if (message == null || (conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId())) == null || !conversationLJII.isGroupChat()) {
            return false;
        }
        if ((ConversationExtKt.LJJJLZIJ(conversationLJII) != LiveAudienceAvatarConfig.DEFAULT && ConversationExtKt.LJJJLZIJ(conversationLJII) != "face_to_face") || message.getMsgType() != 1001) {
            return false;
        }
        String content = message.getContent();
        Intrinsics.checkNotNullExpressionValue(content, "getContent(...)");
        GroupNoticeContent groupNoticeContentGsonUtilPaseGroupNoticeContent = GsonUtilPaseGroupNoticeContent(content);
        if (groupNoticeContentGsonUtilPaseGroupNoticeContent == null || groupNoticeContentGsonUtilPaseGroupNoticeContent.getType() != 100121) {
            return false;
        }
        return true;
    }

    private final boolean shouldShowOnlinePrivacyTips(GroupActiveInfo groupActiveInfo) {
        boolean z;
        if (groupActiveInfo != null) {
            Integer activeType = groupActiveInfo.getActiveType();
            int value = ActiveType.GROUP_MEMBER_ACTIVE.getValue();
            if (activeType != null && activeType.intValue() == value) {
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                c1754050vdYLJ.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean z2 = c1754050vdYLJ.LIZ.getBoolean("has_show_online_privacy_tips", true);
                if (jCurrentTimeMillis - c1754050vdYLJ.LIZ.getLong("group_chat_show_user_active_tipshas_show_online_privacy_tips", 0L) > 259200000) {
                    z = true;
                } else {
                    z = false;
                }
                if (z2 && z) {
                    c1754050vdYLJ.LIZ.storeLong("group_chat_show_user_active_tipshas_show_online_privacy_tips", jCurrentTimeMillis);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.group.GroupChatListApi
    public void getMessageById(long j, IRequestListener<Message> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        for (Message message : getMMessageModel().LIZLLL()) {
            if (message != null && message.getMsgId() == j) {
                listener.onSuccess(message);
                return;
            }
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII == null) {
            IMError iMError = IMError.LIZIZ().LIZ;
            iMError.LIZJ = "conversation is null";
            listener.onFailure(iMError);
            return;
        }
        C1745320vPT.LIZ().LJFF(j, conversationLJII, listener);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public void updateDataBeforeNotify(int i, TraceLog traceLog) {
        boolean z;
        boolean z2;
        BaseOfflineNotificationManager baseOfflineNotificationManager;
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        TraceLog.Companion companion = TraceLog.LJI;
        traceLog.LIZIZ("updateDataG_2-1", false);
        getMAdapterController().clear();
        if (C1731250v2m.LIZ()) {
            getMAdapterController().LJIIJ(0, C1717160ug3.LIZ(getMMessageModel()));
        }
        traceLog.LIZIZ("updateDataG_2-2", false);
        List<Message> listLIZLLL = getMMessageModel().LIZLLL();
        if (getFoldMsgViewModel() != null) {
            z = true;
        } else {
            z = false;
        }
        Message message = this.groupChatGreetEmoji;
        if (message != null) {
            android.os.Message message2 = StepTaskUtil.LIZ;
            Intrinsics.checkNotNull(message);
            int iLJIIIIZZ = StepTaskUtil.LJIIIIZZ(listLIZLLL, message);
            Message message3 = this.groupChatGreetEmoji;
            Intrinsics.checkNotNull(message3);
            listLIZLLL.add(iLJIIIIZZ, message3);
        }
        traceLog.LIZIZ("updateDataG_2-3", false);
        if (getFirstHookMessageInMemory() != null) {
            Message firstHookMessageInMemory = getFirstHookMessageInMemory();
            Intrinsics.checkNotNull(firstHookMessageInMemory);
            listLIZLLL.add(firstHookMessageInMemory);
        }
        traceLog.LIZIZ("updateDataG_2-4", false);
        updateDateUseInterceptor(listLIZLLL);
        traceLog.LIZIZ("updateDataG_2-5", false);
        C582190Mli foldMsgViewModel = getFoldMsgViewModel();
        if (foldMsgViewModel != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZLLL) {
                if (!C1736770vBg.LJIIZILJ((Message) obj, getSessionInfo())) {
                    arrayList.add(obj);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            setFilterMessageSize(listLIZLLL.size() - mutableList.size());
            listLIZLLL = foldMsgViewModel.al1(getConversationId(), mutableList);
        }
        traceLog.LIZIZ("updateDataG_2-6", false);
        HashSet hashSet = new HashSet(listLIZLLL.size());
        int size = listLIZLLL.size();
        int i2 = -1;
        for (int i3 = 0; i3 < size; i3++) {
            traceLog.LIZIZ("updateDataG_2-5-1", false);
            if (!z && C1736770vBg.LJIIZILJ(listLIZLLL.get(i3), getSessionInfo())) {
                z2 = false;
            } else {
                z2 = true;
            }
            traceLog.LIZIZ("updateDataG_2-5-2", false);
            if (z2) {
                Message message4 = listLIZLLL.get(i3);
                if (!getSessionInfo().getLoadingByHalfScreen() || message4.getMsgType() != 1002) {
                    if (!hashSet.contains(message4)) {
                        traceLog.LIZIZ("updateDataG_2-5-3", false);
                        hashSet.add(message4);
                        boolean zCanFirstInviteAdapterController = canFirstInviteAdapterController(message4);
                        if (zCanFirstInviteAdapterController) {
                            i2 = i3;
                        }
                        boolean z3 = !zCanFirstInviteAdapterController;
                        traceLog.LIZIZ("updateDataG_2-5-4", false);
                        if (!canAddToAdapterController(message4)) {
                            z3 = false;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("updateDataG_2-5-5-");
                        sb.append(message4.getCreatedAt());
                        sb.append('-');
                        sb.append(i3);
                        traceLog.LIZIZ(StringBuilderCache.release(sb), false);
                        if (z3) {
                            getMAdapterController().LJIJ(message4);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("updateDataG_2-5-6-");
                        sb2.append(true);
                        sb2.append('-');
                        sb2.append(i3);
                        traceLog.LIZIZ(StringBuilderCache.release(sb2), false);
                        OfflineNotificationServiceLogic offlineNotificationServiceLogic = getOfflineNotificationServiceLogic();
                        if (offlineNotificationServiceLogic != null && (baseOfflineNotificationManager = offlineNotificationServiceLogic.c) != null) {
                            baseOfflineNotificationManager.LJIIIIZZ(message4);
                        }
                        traceLog.LIZIZ("updateDataG_2-5-7", false);
                    } else {
                        traceLog.LIZIZ("updateDataG_2-5-8", false);
                        logSameMessageInList(i3, listLIZLLL.size(), message4);
                    }
                }
            }
        }
        traceLog.LIZIZ("updateDataG_2-6", false);
        if (i2 >= 0 && i2 < listLIZLLL.size()) {
            getMAdapterController().LJIJ(listLIZLLL.get(i2));
        }
        m860getLastLightMsg();
        getMessageLoadPresenter().LIZ(getMAdapterController().LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY));
        OfflineNotificationServiceLogic offlineNotificationServiceLogic2 = getOfflineNotificationServiceLogic();
        if (offlineNotificationServiceLogic2 != null) {
            offlineNotificationServiceLogic2.LJIILLIIL(1666L);
        }
    }

    public static /* synthetic */ void updateActiceStatus$default(GroupChatListLogic groupChatListLogic, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            groupChatListLogic.updateActiceStatus(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateActiceStatus");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, X.InterfaceC1716020ueD
    public void refresh(List<Message> list, int i, String from, ReceiveMsgExtra receiveMsgExtra) {
        Intrinsics.checkNotNullParameter(from, "from");
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh type: ");
        sb.append(i);
        sb.append(", from: ");
        sb.append(from);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        realRefresh(list, i, from, receiveMsgExtra);
    }
}
