package com.ss.android.ugc.aweme.im.format.chatroom.single;

import X.C0FXV;
import X.C0K1I;
import X.C0UUX;
import X.C1717240ugB;
import X.C1717280ugF;
import X.C1723010upU;
import X.C1723020upV;
import X.C1723100upd;
import X.C1723280upv;
import X.C1723290upw;
import X.C1723450uqC;
import X.C1728220uxt;
import X.C1729600v07;
import X.C1731290v2q;
import X.C1736770vBg;
import X.C1747530vT2;
import X.C1866710yZG;
import X.C1AK7;
import X.C2348771Gq8;
import X.C559630LqQ;
import X.C568800MCl;
import X.C574440MYd;
import X.C575770MbM;
import X.C582190Mli;
import X.C970200bFH;
import X.InterfaceC1714660uc1;
import X.InterfaceC2348781Gq9;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ABIMMedicalConvMsgDelSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMMedicalConvMsgLimitSetting;
import com.ss.android.ugc.aweme.im.abtest.IMEnterChatReflowSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.urgereply.UrgeReplyUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.single.SlideLeftHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.utils.ChatLocalMessageSender;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.OfflineNotificationServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.format.chatroom.single.FormatSingleChatListNewLogic;
import com.ss.android.ugc.aweme.im.proto.InsertNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatRipsOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.EnterChatResponse;
import com.ss.android.ugc.aweme.im.service.model.BackFlowInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class FormatSingleChatListNewLogic extends ChatListLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1723100upd Companion;
    public final ReadOnlyProperty businessServiceLogic$delegate;
    public boolean hasRequestedEnterChat;
    public boolean isConversationReady;
    public boolean isFetchStrangeMessageEmpty;
    public boolean isFetchUserStatus;
    public boolean isQueryMsgStatus;
    public Message lastNonSystemMessage;
    public IMUser mLocalUser;
    public List<Message> queryList;
    public final ReadOnlyProperty singleEnterChatRequestServiceLogic$delegate;
    public final SingleSessionInfo singleSessionInfo;
    public final SlideLeftHelper slideLeftHelper;
    public final ReadOnlyProperty userInfoServiceLogic$delegate;

    public final int tryBuildIdentityMessage() {
        return 23;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void doLogicAfterFirstFrame() {
        super.doLogicAfterFirstFrame();
        this.isFetchStrangeMessageEmpty = true;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public boolean needFirstFrameOpt() {
        return ImEnterChatRipsOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        onFormatChatListLogicCreate();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        initSessionMsgBlockStatus();
    }

    private final AbsEnterChatRequestServiceLogic getSingleEnterChatRequestServiceLogic() {
        return (AbsEnterChatRequestServiceLogic) this.singleEnterChatRequestServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final AbsUserInfoServiceLogic getUserInfoServiceLogic() {
        return (AbsUserInfoServiceLogic) this.userInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public void checkConversation() {
        BaseChatBusinessServiceLogic businessServiceLogic = getBusinessServiceLogic();
        if (businessServiceLogic != null) {
            businessServiceLogic.LJIILLIIL(0);
        }
    }

    public final BaseChatBusinessServiceLogic getBusinessServiceLogic() {
        return (BaseChatBusinessServiceLogic) this.businessServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onCreateOpt() {
        registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0upR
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
            public final void onSendMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onUpdateMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                C1731680v3T.LJIIJ(this.a.getSessionInfo().getConversationId(), list);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String from) {
                Intrinsics.checkNotNullParameter(from, "from");
                if (list != null && !list.isEmpty()) {
                    EventBusWrapper.postSticky(new C581730Mky(this.a.getSessionInfo(), list));
                }
                FormatSingleChatListNewLogic formatSingleChatListNewLogic = this.a;
                formatSingleChatListNewLogic.isQueryMsgStatus = true;
                formatSingleChatListNewLogic.queryList = list;
                Message message = null;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (!C1729600v07.LJJJJIZL((Message) next)) {
                            message = next;
                            break;
                        }
                    }
                    message = message;
                }
                formatSingleChatListNewLogic.lastNonSystemMessage = message;
                this.a.tryRequestEnterChatWhenUserAndMsgReady();
            }
        }, false);
        super.onCreateOpt();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onStop() {
        super.onStop();
        UrgeReplyUtils urgeReplyUtils = UrgeReplyUtils.LIZ;
        String conversationId = getSessionInfo().getConversationId();
        urgeReplyUtils.getClass();
        UrgeReplyUtils.LIZIZ(conversationId);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0upd] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatSingleChatListNewLogic.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatSingleChatListNewLogic.class, "businessServiceLogic", "getBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/BaseChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatSingleChatListNewLogic.class, "singleEnterChatRequestServiceLogic", "getSingleEnterChatRequestServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsEnterChatRequestServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        Companion = new Object() { // from class: X.0upd
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037 A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:4:0x0013, B:6:0x0019, B:8:0x0023, B:10:0x0029, B:11:0x0037), top: B:22:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initSessionMsgBlockStatus() {
        /*
            r6 = this;
            X.14qf r1 = X.C1723450uqC.LIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r6.getSessionInfo()
            java.lang.String r0 = r0.getConversationId()
            com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)
            r5 = 0
            if (r0 == 0) goto L37
            java.util.Map r1 = r0.getExt()     // Catch: java.lang.Throwable -> L40
            if (r1 == 0) goto L37
            java.lang.String r0 = "a:ec_shop_card_msg_block_setting"
            java.lang.Object r2 = r1.get(r0)     // Catch: java.lang.Throwable -> L40
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L40
            if (r2 == 0) goto L37
            int r0 = r2.length()     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L37
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Throwable -> L40
            r1.<init>()     // Catch: java.lang.Throwable -> L40
            java.lang.Class<X.0upW> r0 = X.C1723030upW.class
            java.lang.Object r3 = r1.fromJson(r2, r0)     // Catch: java.lang.Throwable -> L40
            X.0upW r3 = (X.C1723030upW) r3     // Catch: java.lang.Throwable -> L40
            goto L59
        L37:
            X.0upW r3 = new X.0upW     // Catch: java.lang.Throwable -> L40
            java.lang.String r1 = "1"
            r0 = r1
            r3.<init>(r1, r0)     // Catch: java.lang.Throwable -> L40
            goto L59
        L40:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.for.ch.sin.FormatSingleChatListNewLogic"
            java.lang.String r2 = "insesmsblsta"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r0 = 12
            X.C559630LqQ.LJI(r4, r5, r5, r0)
            X.0upW r3 = new X.0upW
            java.lang.String r1 = "1"
            r0 = r1
            r3.<init>(r1, r0)
        L59:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r6.getSessionInfo()
            java.util.Map r0 = r0.getBlockMsgLocalStatus()
            if (r0 != 0) goto L6f
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r6.getSessionInfo()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.setBlockMsgLocalStatus(r0)
        L6f:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r6.getSessionInfo()
            java.util.Map r2 = r0.getBlockMsgLocalStatus()
            if (r2 == 0) goto L8b
            java.lang.String r1 = r3.LIZ()
            java.lang.String r0 = "daily_activity_goods_card"
            r2.put(r0, r1)
            java.lang.String r1 = "shop_coupon_card"
            java.lang.String r0 = r3.LIZJ()
            r2.put(r1, r0)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.chatroom.single.FormatSingleChatListNewLogic.initSessionMsgBlockStatus():void");
    }

    private final void onFormatChatListLogicCreate() {
        MutableLiveData<IMUser> mutableLiveDataLJIIZILJ;
        C1AK7<IMUser> c1ak7LJIJ;
        MutableLiveData<Conversation> mutableLiveDataLJIIZILJ2;
        registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0upS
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
            public final void onSendMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onUpdateMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                C1731680v3T.LJIIJ(this.a.getSessionInfo().getConversationId(), list);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String from) {
                Intrinsics.checkNotNullParameter(from, "from");
                if (list != null && !list.isEmpty()) {
                    EventBusWrapper.postSticky(new C581730Mky(this.a.getSessionInfo(), list));
                }
                FormatSingleChatListNewLogic formatSingleChatListNewLogic = this.a;
                formatSingleChatListNewLogic.isQueryMsgStatus = true;
                formatSingleChatListNewLogic.queryList = list;
                Message message = null;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (!C1729600v07.LJJJJIZL((Message) next)) {
                            message = next;
                            break;
                        }
                    }
                    message = message;
                }
                formatSingleChatListNewLogic.lastNonSystemMessage = message;
                this.a.tryRequestEnterChatWhenUserAndMsgReady();
            }
        }, false);
        super.onCreate();
        this.isFetchStrangeMessageEmpty = true;
        BaseChatBusinessServiceLogic businessServiceLogic = getBusinessServiceLogic();
        if (businessServiceLogic != null && (mutableLiveDataLJIIZILJ2 = businessServiceLogic.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 116));
        }
        AbsUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (c1ak7LJIJ = userInfoServiceLogic.LJIJ()) != null) {
            c1ak7LJIJ.LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(this, 712), 118));
        }
        AbsUserInfoServiceLogic userInfoServiceLogic2 = getUserInfoServiceLogic();
        if (userInfoServiceLogic2 != null && (mutableLiveDataLJIIZILJ = userInfoServiceLogic2.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K1I(new ALambdaS918S0100000_34(this, 713)));
        }
        RecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null) {
            mRecyclerView.addOnScrollListener(this.slideLeftHelper);
        }
        AbsEnterChatRequestServiceLogic singleEnterChatRequestServiceLogic = getSingleEnterChatRequestServiceLogic();
        if (singleEnterChatRequestServiceLogic != null) {
            singleEnterChatRequestServiceLogic.LJIIZILJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 117));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void observerDataAfterBootFinish() {
        MutableLiveData<IMUser> mutableLiveDataLJIIZILJ;
        C1AK7<IMUser> c1ak7LJIJ;
        MutableLiveData<Conversation> mutableLiveDataLJIIZILJ2;
        super.observerDataAfterBootFinish();
        BaseChatBusinessServiceLogic businessServiceLogic = getBusinessServiceLogic();
        if (businessServiceLogic != null && (mutableLiveDataLJIIZILJ2 = businessServiceLogic.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 114));
        }
        AbsUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (c1ak7LJIJ = userInfoServiceLogic.LJIJ()) != null) {
            c1ak7LJIJ.LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(this, 710), 118));
        }
        AbsEnterChatRequestServiceLogic singleEnterChatRequestServiceLogic = getSingleEnterChatRequestServiceLogic();
        if (singleEnterChatRequestServiceLogic != null) {
            singleEnterChatRequestServiceLogic.LJIIZILJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 115));
        }
        RecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null) {
            mRecyclerView.addOnScrollListener(this.slideLeftHelper);
        }
        AbsUserInfoServiceLogic userInfoServiceLogic2 = getUserInfoServiceLogic();
        if (userInfoServiceLogic2 != null && (mutableLiveDataLJIIZILJ = userInfoServiceLogic2.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K1I(new ALambdaS918S0100000_34(this, 711)));
        }
    }

    public final void tryMobEnterChatAfter() {
        String str;
        HashMap map = new HashMap();
        if (getSessionInfo().isSingleChat()) {
            str = "private";
        } else {
            str = "group";
        }
        map.put("chat_type", str);
        map.put("conversation_id", getSessionInfo().getConversationId());
        map.put("enter_from", getSessionInfo().getEnterFromForMob());
        map.put("enter_method", getSessionInfo().getEnterMethodForMob());
        map.put("to_user_id", getSessionInfo().getSingleChatFromUserId());
        for (Map.Entry entry : ((LinkedHashMap) C1717280ugF.LJFF(getSessionInfo().getSingleChatFromUserId())).entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
        map.put("online_dot", "0");
        C1866710yZG.LJFF("enter_chat_after", map);
    }

    public final void tryRequestEnterChatWhenUserAndMsgReady() {
        LinkedHashMap linkedHashMap;
        Boolean boolIsRepeat;
        BackFlowInfo backFlowInfo;
        String activityType;
        String jumpSchema;
        Map<String, String> ext;
        String str;
        if (!this.isConversationReady) {
            IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_REQUEST, "conversation not ready", null);
            return;
        }
        if (!this.isFetchUserStatus) {
            IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_REQUEST, "user not ready", null);
            return;
        }
        if (!this.isQueryMsgStatus) {
            IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_REQUEST, "message not ready", null);
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII == null) {
            IMLog2.LIZJ(IMModuleTag.ENTER_CHAT_REQUEST, "conversation=null");
            return;
        }
        if (this.hasRequestedEnterChat) {
            IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_REQUEST, "has request source 2", null);
            return;
        }
        boolean z = true;
        this.hasRequestedEnterChat = true;
        IMModuleTag iMModuleTag = IMModuleTag.ENTER_CHAT_REQUEST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEnterChatRequest 2 for ");
        sb.append(conversationLJII.getConversationId());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!IMEnterChatReflowSetting.LIZ() && getSessionInfo().getBackFlowInfo() != null && ((backFlowInfo = getSessionInfo().getBackFlowInfo()) == null || !Intrinsics.areEqual(backFlowInfo.isRepeat(), Boolean.TRUE))) {
            linkedHashMap = new LinkedHashMap();
            BackFlowInfo backFlowInfo2 = getSessionInfo().getBackFlowInfo();
            String str2 = "";
            if (backFlowInfo2 == null || (activityType = backFlowInfo2.getActivityType()) == null) {
                activityType = "";
            }
            linkedHashMap.put("mango_activity_type", activityType);
            BackFlowInfo backFlowInfo3 = getSessionInfo().getBackFlowInfo();
            if (backFlowInfo3 == null || (jumpSchema = backFlowInfo3.getJumpSchema()) == null) {
                jumpSchema = "";
            }
            linkedHashMap.put("mango_schema", jumpSchema);
            BackFlowInfo backFlowInfo4 = getSessionInfo().getBackFlowInfo();
            if (backFlowInfo4 != null && (ext = backFlowInfo4.getExt()) != null && (str = ext.get("reflow_channel")) != null) {
                str2 = str;
            }
            linkedHashMap.put("mango_reflow_channel", str2);
        } else {
            linkedHashMap = null;
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.MANGO_CONTACT;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("backflow sendEnterChatRequest extra : ");
        sb2.append(linkedHashMap);
        sb2.append(", backFlowInfo = ");
        sb2.append(getSessionInfo().getBackFlowInfo());
        sb2.append(", repeat: ");
        BackFlowInfo backFlowInfo5 = getSessionInfo().getBackFlowInfo();
        if (backFlowInfo5 != null) {
            boolIsRepeat = backFlowInfo5.isRepeat();
        } else {
            boolIsRepeat = null;
        }
        sb2.append(boolIsRepeat);
        sb2.append(' ');
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        AbsEnterChatRequestServiceLogic singleEnterChatRequestServiceLogic = getSingleEnterChatRequestServiceLogic();
        if (singleEnterChatRequestServiceLogic != null) {
            IMUser iMUser = this.mLocalUser;
            Message message = this.lastNonSystemMessage;
            if (linkedHashMap == null) {
                z = false;
            }
            singleEnterChatRequestServiceLogic.LJIJI(conversationLJII, 2, linkedHashMap, iMUser, message, null, Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public boolean canUpdateBottomOrderIndex(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return !C1717240ugB.LIZ(message);
    }

    public final boolean forceResend(Message message) {
        if (!C1729600v07.LJJJIL(message) && !C1729600v07.LJJJJ(message)) {
            return false;
        }
        return true;
    }

    public final void realResendMessage(final Message message) {
        new C2348771Gq8((Context) getInjectionAware().get(Context.class, null), new InterfaceC2348781Gq9() { // from class: X.0upY
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                C1736770vBg.LJIJI(message);
            }
        }).sendMsg();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.format.chatroom.single.FormatSingleChatListNewLogic$isMessageShowOnScreen$1", f = "FormatSingleChatListNewLogic.kt", i = {}, l = {338}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.format.chatroom.single.FormatSingleChatListNewLogic$isMessageShowOnScreen$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Message $message;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Message message, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$message = message;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$message, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C1736770vBg.LIZJ(this.$message, true, null);
            return Unit.INSTANCE;
        }
    }

    @Subscribe
    public final void onEvent(C0FXV event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(getSessionInfo().getConversationId(), event.LIZIZ)) {
            return;
        }
        UrgeReplyUtils urgeReplyUtils = UrgeReplyUtils.LIZ;
        Context context = (Context) getInjectionAware().get(Context.class, null);
        String conversationId = getSessionInfo().getConversationId();
        AdapterController<Message> mAdapterController = getMAdapterController();
        int i = event.LIZ;
        FragmentManager fragmentManagerLIZJ = C1728220uxt.LIZJ(this, 15);
        urgeReplyUtils.getClass();
        UrgeReplyUtils.LIZ(context, conversationId, mAdapterController, i, fragmentManagerLIZJ);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public void resendMessage(final Message message) {
        if (message != null) {
            int iLJIJJ = getMAdapterController().LJIJJ(message, AdapterController.TypeEnum.IN_MEMORY);
            if (iLJIJJ == 0) {
                realResendMessage(message);
            } else {
                if (iLJIJJ <= 0) {
                    return;
                }
                C1736770vBg.LIZJ(message, message.isIndexLocal(), new IRequestListener<Message>() { // from class: X.0ule
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        IMLog.e(this.a.getTAG(), "delete fail");
                        this.a.realResendMessage(message);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Message message2) {
                        IMLog.e(this.a.getTAG(), "delete");
                        message.clearLocalExt("s:send_response_check_msg");
                        if (this.a.forceResend(message)) {
                            this.a.realResendMessage(message);
                        } else {
                            C1736770vBg.LJIL(message);
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatSingleChatListNewLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        SessionInfo sessionInfo = getSessionInfo();
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        SingleSessionInfo singleSessionInfo = (SingleSessionInfo) sessionInfo;
        this.singleSessionInfo = singleSessionInfo;
        this.userInfoServiceLogic$delegate = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        this.businessServiceLogic$delegate = getInjectionAware().LJI(this, BaseChatBusinessServiceLogic.class, null);
        this.singleEnterChatRequestServiceLogic$delegate = getInjectionAware().LJI(this, AbsEnterChatRequestServiceLogic.class, null);
        this.slideLeftHelper = new SlideLeftHelper(singleSessionInfo);
    }

    private final boolean overIsSelfJudge(Message message) {
        SystemContent systemContent;
        SystemContent.Key[] template;
        String str;
        if (C575770MbM.LIZ() && message.getMsgType() == 1 && (systemContent = (SystemContent) CommonExtKt.LJJJZ(message, SystemContent.class, true)) != null && (template = systemContent.getTemplate()) != null) {
            for (SystemContent.Key key : template) {
                Map<String, String> extra = key.getExtra();
                if (extra != null) {
                    str = extra.get("single_chat_ignore_for_sender");
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void handleEnterChatResponse(EnterChatResponse enterChatResponse) {
        String string;
        String string2;
        List<C1723290upw> listLIZ;
        if (enterChatResponse == null) {
            IMLog2.LIZJ(IMModuleTag.CHAT_ROOM, "response=null");
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII == null) {
            IMLog2.LIZJ(IMModuleTag.CHAT_ROOM, "conversation=null");
            return;
        }
        C0UUX c0uuxLJJLJLI = enterChatResponse.LJJLJLI();
        if (c0uuxLJJLJLI != null && (listLIZ = c0uuxLJJLJLI.LIZ()) != null) {
            ChatLocalMessageSender.LIZIZ(listLIZ, conversationLJII, this);
        }
        C1723010upU c1723010upULJJLIIIJLJLI = enterChatResponse.LJJLIIIJLJLI();
        if (c1723010upULJJLIIIJLJLI != null) {
            C1723020upV c1723020upVLIZ = c1723010upULJJLIIIJLJLI.LIZ();
            String str = "";
            if (c1723020upVLIZ == null || (string = Long.valueOf(c1723020upVLIZ.LIZIZ()).toString()) == null) {
                string = "";
            }
            ConversationExtKt.LLLII(conversationLJII, "enterpriseUID", string, true);
            C1723020upV c1723020upVLIZ2 = c1723010upULJJLIIIJLJLI.LIZ();
            if (c1723020upVLIZ2 != null && (string2 = Long.valueOf(c1723020upVLIZ2.LIZ()).toString()) != null) {
                str = string2;
            }
            ConversationExtKt.LLLII(conversationLJII, "customerUID", str, true);
            buildBizMessageMobParams();
        }
    }

    @Subscribe
    public final void onEvent(C970200bFH event) {
        List<C1723280upv> mutableList;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(getSessionInfo().getConversationId(), event.LIZIZ)) {
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII == null) {
            IMLog.LIZJ("process PushInsertNoticeEvent skipped because conversation=null");
            return;
        }
        List<InsertNoticeContent> list = event.LIZJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C1747530vT2.LIZ((InsertNoticeContent) it.next()));
        }
        if (!arrayList.isEmpty() && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList)) != null) {
            tryInsertNotice(mutableList, conversationLJII);
        }
    }

    private final boolean isMessageShowOnScreen(Message message) {
        Boolean boolValueOf;
        BaseContent baseContent;
        Integer numValueOf;
        CoroutineScope coroutineScope;
        boolean z;
        List<Long> roleIds;
        if (110 == message.getMsgType()) {
            ArrayList arrayList = (ArrayList) ABIMMedicalConvMsgLimitSetting.LIZIZ.getValue();
            if (arrayList != null) {
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        IMUser iMUser = this.mLocalUser;
                        if (iMUser != null && (roleIds = iMUser.getRoleIds()) != null && roleIds.contains(Long.valueOf(iIntValue))) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                    boolValueOf = Boolean.valueOf(z);
                } else {
                    z = false;
                    boolValueOf = Boolean.valueOf(z);
                }
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                if (message.getContentObj() == null) {
                    message.setContentObj(C574440MYd.LIZ(message, null));
                }
                Object contentObj = message.getContentObj();
                if ((contentObj instanceof BaseContent) && (baseContent = (BaseContent) contentObj) != null && (numValueOf = Integer.valueOf(baseContent.getType())) != null && numValueOf.intValue() == 1102000) {
                    IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("medical conv filter bullet card  todel:");
                    sb.append(ABIMMedicalConvMsgDelSetting.LIZ());
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    if (ABIMMedicalConvMsgDelSetting.LIZ() && (coroutineScope = getCoroutineScope()) != null) {
                        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(message, null), 2, null);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public void updateDataBeforeNotifyInternal(TraceLog traceLog) {
        boolean z;
        boolean z2;
        BaseOfflineNotificationManager baseOfflineNotificationManager;
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        TraceLog.Companion companion = TraceLog.LJI;
        traceLog.LIZIZ("updateDataS_2-1", false);
        boolean z3 = true;
        if (getFoldMsgViewModel() != null) {
            z = true;
        } else {
            z = false;
        }
        traceLog.LIZIZ("updateDataS_2-2", false);
        traceLog.LIZIZ("updateDataS_2-3", false);
        getMAdapterController().clear();
        List<Message> listLIZLLL = getMMessageModel().LIZLLL();
        traceLog.LIZIZ("updateDataS_2-4", false);
        updateDateUseInterceptor(listLIZLLL);
        traceLog.LIZIZ("updateDataS_2-5", false);
        if (z) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZLLL) {
                if (!C1736770vBg.LJIIZILJ((Message) obj, getSessionInfo())) {
                    arrayList.add(obj);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            setFilterMessageSize(listLIZLLL.size() - mutableList.size());
            C582190Mli foldMsgViewModel = getFoldMsgViewModel();
            if (foldMsgViewModel != null) {
                listLIZLLL = foldMsgViewModel.al1(getConversationId(), mutableList);
            }
        }
        traceLog.LIZIZ("updateDataS_2-6", false);
        HashSet hashSet = new HashSet(listLIZLLL.size());
        long jLIZLLL = C568800MCl.LIZLLL();
        int size = listLIZLLL.size();
        Message message = null;
        int i = 0;
        while (i < size) {
            Message message2 = listLIZLLL.get(i);
            if (jLIZLLL == message2.getSender()) {
                z2 = true;
                if (!getHasMessageMySelfSendAfterJudge() && !overIsSelfJudge(message2)) {
                    setHasMessageMySelfSendAfterJudge(z3);
                }
                if (!getHasMessageMySelfSend()) {
                    setHasMessageMySelfSend(z3);
                }
            } else {
                z2 = false;
            }
            if (z || !C1736770vBg.LJIIZILJ(message2, getSessionInfo())) {
                if (!hashSet.contains(message2)) {
                    if (!isMessageShowOnScreen(message2)) {
                        String tag = getTAG();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("position=");
                        sb.append(i);
                        sb.append("Not_need_show_on_screen");
                        IMLog.e(tag, StringBuilderCache.release(sb));
                    } else if (message2.getMsgType() == 9987) {
                        message = message2;
                    } else {
                        hashSet.add(message2);
                        getMAdapterController().LJIJ(message2);
                        OfflineNotificationServiceLogic offlineNotificationServiceLogic = getOfflineNotificationServiceLogic();
                        if (offlineNotificationServiceLogic != null && (baseOfflineNotificationManager = offlineNotificationServiceLogic.c) != null) {
                            baseOfflineNotificationManager.LJIIIZ(message2, z2);
                        }
                    }
                } else {
                    logSameMessageInList(i, listLIZLLL.size(), message2);
                }
            }
            i++;
            z3 = true;
        }
        traceLog.LIZIZ("updateDataS_2-6", false);
        if (message != null) {
            getMAdapterController().LJIJ(message);
        }
        traceLog.LIZIZ("updateDataS_2-7", false);
        getMessageLoadPresenter().LIZ(getMAdapterController().LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY));
        traceLog.LIZIZ("updateDataS_2-8", false);
    }

    private final void tryInsertNotice(List<C1723280upv> list, Conversation conversation) {
        Integer numLJ;
        if (list != null && !list.isEmpty()) {
            List<Message> listLJIILLIIL = getMAdapterController().LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                C1723280upv c1723280upv = (C1723280upv) obj;
                if (c1723280upv != null && (numLJ = c1723280upv.LJ()) != null && numLJ.intValue() > 0) {
                    Iterator it = CollectionsKt___CollectionsKt.take(listLJIILLIIL, numLJ.intValue()).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        Message message = (Message) next;
                        if (message.getMsgType() == 1) {
                            int iLIZJ = C1731290v2q.LIZJ(message);
                            Integer numLJIIIZ = c1723280upv.LJIIIZ();
                            if (numLJIIIZ != null && iLIZJ == numLJIIIZ.intValue() && !C1729600v07.LJJII(message)) {
                                if (next != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("tryInsertNotice, skipped an item with aweType: ");
                                    sb.append(c1723280upv.LJIIIZ());
                                    IMLog.i(StringBuilderCache.release(sb));
                                }
                            }
                        }
                    }
                } else {
                    IMLog iMLog = IMLog.LIZ;
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C1723280upv c1723280upv2 = (C1723280upv) it2.next();
                if (c1723280upv2 != null) {
                    ChatLocalMessageSender.LIZJ(c1723280upv2, conversation);
                }
            }
            return;
        }
        C559630LqQ.LJI(new IllegalStateException(" insertNoticeResponses is null"), false, false, 4);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic
    public void trySlideLeft(float f, float f2, float f3, float f4, float f5) {
        this.slideLeftHelper.LLJJJIL(f, f2, f3, f4, f5, getMRecyclerView());
    }
}
