package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C0FF8;
import X.C0MXR;
import X.C0MXW;
import X.C1703350uJm;
import X.C1704980uMP;
import X.C1705250uMq;
import X.C1705260uMr;
import X.C1705330uMy;
import X.C1709030uSw;
import X.C1709040uSx;
import X.C1719280ujT;
import X.C1723450uqC;
import X.C1729700v0H;
import X.C1853250yDY;
import X.C1858710yMM;
import X.C226000nH;
import X.C577070MdS;
import X.C581130Mk0;
import X.C581230MkA;
import X.C581680Mkt;
import X.InterfaceC1702290uI4;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.WebcastSpInfo;
import com.ss.android.ugc.aweme.im.abtest.ImRecallMsgAvatarJumpFixSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.subscribe.SubscribeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIChatStatusServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.utils.PetAIMessageLogStatu;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUpdateImUserForEnterProfileSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS102S0110000_34;
import kotlin.jvm.internal.ALambdaS134S0101000_34;
import kotlin.jvm.internal.ALambdaS27S1400000_34;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class AvatarCellLogic extends AbsCellLogic<AvatarState, AvatarCellUI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final String AVATAR_DESC_SUFFIX;
    public final ReadOnlyProperty aiChatStatusServiceLogic$delegate;
    public final ReadOnlyProperty chatStillServiceLogic$delegate;
    public final Function1<View, Unit> doubleClick;
    public final Function1<Unit, Unit> listener;
    public final Function1<Unit, Unit> longClick;
    public final IMUser mMine;
    public String mWaitRefreshUid;
    public final Lazy messageHandle$delegate;
    public boolean needMerge;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public Disposable petAIAvatarDispose;
    public Message preMessage;
    public final Lazy rootComponent$delegate;
    public final ReadOnlyProperty tickleServiceLogic$delegate;
    public final String uid;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    private final void disposeState() {
        Disposable disposable = this.petAIAvatarDispose;
        if (disposable != null) {
            disposable.dispose();
        }
        this.petAIAvatarDispose = null;
    }

    private final AIChatStatusServiceLogic getAiChatStatusServiceLogic() {
        return (AIChatStatusServiceLogic) this.aiChatStatusServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final ChatListStillServiceLogic getChatStillServiceLogic() {
        return (ChatListStillServiceLogic) this.chatStillServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        disposeState();
        setState(new ALambdaS918S0100000_34(this, 535));
    }

    public final InterfaceC1702290uI4 getMessageHandle() {
        return (InterfaceC1702290uI4) this.messageHandle$delegate.getValue();
    }

    public final C1719280ujT getRootComponent() {
        return (C1719280ujT) this.rootComponent$delegate.getValue();
    }

    public final TickleServiceLogic getTickleServiceLogic() {
        return (TickleServiceLogic) this.tickleServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void hideAvatar() {
        setState(AFLambdaS392S0000000_34.get$arr$(139));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        disposeState();
    }

    private final boolean parseEnable() {
        if (C1709030uSw.LIZIZ(getConversationId()) && !C1709030uSw.LIZJ()) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AvatarCellLogic.class, "tickleServiceLogic", "getTickleServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/tickle/logic/TickleServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AvatarCellLogic.class, "aiChatStatusServiceLogic", "getAiChatStatusServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/msgcell/common/content/root/ai/AIChatStatusServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AvatarCellLogic.class, "chatStillServiceLogic", "getChatStillServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatListStillServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    private final void tryGetFirstMsg() {
        ChatListStillServiceLogic chatStillServiceLogic;
        if (this.preMessage == null) {
            ChatListStillServiceLogic chatStillServiceLogic2 = getChatStillServiceLogic();
            if (chatStillServiceLogic2 != null) {
                chatStillServiceLogic2.c = Long.valueOf(getCurrentMessage().getMsgId());
                return;
            }
            return;
        }
        ChatListStillServiceLogic chatStillServiceLogic3 = getChatStillServiceLogic();
        if (chatStillServiceLogic3 == null) {
            return;
        }
        Long l = chatStillServiceLogic3.c;
        long msgId = getCurrentMessage().getMsgId();
        if (l == null || l.longValue() != msgId || (chatStillServiceLogic = getChatStillServiceLogic()) == null) {
            return;
        }
        chatStillServiceLogic.c = null;
    }

    public final String getConversationId() {
        String conversationId;
        ThreadSessionInfo threadSessionInfo;
        if (getSessionInfo().isThreadChat()) {
            SessionInfo sessionInfo = getSessionInfo();
            if ((sessionInfo instanceof ThreadSessionInfo) && (threadSessionInfo = (ThreadSessionInfo) sessionInfo) != null) {
                conversationId = threadSessionInfo.getAttachedConversationId();
            }
            String conversationId2 = getCurrentMessage().getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            return conversationId2;
        }
        conversationId = getSessionInfo().getConversationId();
        if (conversationId != null) {
            return conversationId;
        }
        String conversationId22 = getCurrentMessage().getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId22, "getConversationId(...)");
        return conversationId22;
    }

    public final boolean shouldBlockByAiChatStatus() {
        AIChatStatusServiceLogic aiChatStatusServiceLogic;
        MutableLiveData<Integer> mutableLiveDataLJIIZILJ;
        Integer value;
        if (!ConversationExtKt.LLJJJ(getSessionInfo()) || (aiChatStatusServiceLogic = getAiChatStatusServiceLogic()) == null || (mutableLiveDataLJIIZILJ = aiChatStatusServiceLogic.LJIIZILJ()) == null || (value = mutableLiveDataLJIIZILJ.getValue()) == null || value.intValue() != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AvatarState parseConsultState() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        StateHelper stateHelper = StateHelper.LIZ;
        SessionInfo sessionInfo = getSessionInfo();
        Message currentMessage = getCurrentMessage();
        Function3<IMUser, Boolean, String, Unit> function3 = new Function3<IMUser, Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic.parseConsultState.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
            /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
            @Override // kotlin.jvm.functions.Function3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.im.service.model.IMUser r4, java.lang.Boolean r5, java.lang.String r6) {
                /*
                    r3 = this;
                    com.ss.android.ugc.aweme.im.service.model.IMUser r4 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r4
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    boolean r0 = r5.booleanValue()
                    java.lang.String r6 = (java.lang.String) r6
                    r2 = 0
                    if (r0 == 0) goto L2c
                    kotlin.jvm.internal.Ref$ObjectRef<com.ss.android.ugc.aweme.base.model.UrlModel> r0 = r2
                    if (r4 == 0) goto L15
                    com.ss.android.ugc.aweme.base.model.UrlModel r2 = r4.getAvatarThumb()
                L15:
                    r0.element = r2
                    kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r1 = r3
                    if (r4 == 0) goto L21
                    java.lang.String r0 = r4.getNickName()
                    if (r0 != 0) goto L23
                L21:
                    java.lang.String r0 = ""
                L23:
                    r1.element = r0
                L25:
                    com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic r0 = r4
                    r0.mWaitRefreshUid = r6
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L2c:
                    kotlin.jvm.internal.Ref$ObjectRef<com.ss.android.ugc.aweme.base.model.UrlModel> r1 = r2
                    if (r4 == 0) goto L3a
                    com.ss.android.ugc.aweme.im.WebcastSpInfo r0 = r4.getWebcastSpInfo()
                    if (r0 == 0) goto L3a
                    com.ss.android.ugc.aweme.base.model.UrlModel r2 = r0.getSpAvatar()
                L3a:
                    r1.element = r2
                    kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r1 = r3
                    com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic r0 = r4
                    com.bytedance.im.core.model.Message r0 = r0.getCurrentMessage()
                    java.lang.String r0 = X.C577070MdS.LIZLLL(r0)
                    r1.element = r0
                    goto L25
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic.AnonymousClass1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
        stateHelper.getClass();
        StateHelper.LIZJ(sessionInfo, currentMessage, function3);
        return new AvatarState(StateHelper.LJIILJJIL(getCurrentMessage(), isSelfMessage(), getSessionInfo()), (UrlModel) objectRef.element, null, false, parseEnable(), parseContentDesc((String) objectRef2.element), 0, null, null, null, false, 0);
    }

    public final AvatarState parseShareMergeState() {
        UrlModel avatarThumb;
        StateHelper stateHelper = StateHelper.LIZ;
        Message currentMessage = getCurrentMessage();
        stateHelper.getClass();
        IMUser iMUserLJFF = StateHelper.LJFF(currentMessage);
        String strLJIIJ = C1729700v0H.LJIIJ(getCurrentMessage(), iMUserLJFF, getConversationId());
        boolean zLJIILJJIL = StateHelper.LJIILJJIL(getCurrentMessage(), isSelfMessage(), getSessionInfo());
        if (iMUserLJFF != null) {
            avatarThumb = iMUserLJFF.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        return new AvatarState(zLJIILJJIL, avatarThumb, null, false, parseEnable(), parseContentDesc(strLJIIJ), 0, null, null, null, false, 0);
    }

    private final void mobPetAIAvatar() {
        String conversationId;
        PetAIMessageLogStatu showStatus;
        UrlModel urlModelLJJLL;
        if (C226000nH.LIZ && C1709040uSx.LJIILL(getCurrentMessage()) && (conversationId = getCurrentMessage().getConversationId()) != null && ImPerfMonitor.LJIJ(conversationId).LIZIZ.LIZJ > 0) {
            if (((AvatarState) getStateReference().LIZ).getUri() != null) {
                showStatus = PetAIMessageLogStatu.SHOW_FIRST_FRAME;
            } else {
                showStatus = PetAIMessageLogStatu.NOT_SHOW;
            }
            UrlModel uri = ((AvatarState) getStateReference().LIZ).getUri();
            Conversation conversation = getConversation();
            if (conversation != null) {
                urlModelLJJLL = ConversationExtKt.LJJLL(conversation);
            } else {
                urlModelLJJLL = null;
            }
            boolean z = !Intrinsics.areEqual(uri, urlModelLJJLL);
            Message message = getCurrentMessage();
            Map<String, C1705260uMr> map = C1705250uMq.LIZ;
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(showStatus, "showStatus");
            if (C1709040uSx.LJIILL(message)) {
                String conversationId2 = message.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                C1705260uMr c1705260uMrLIZ = C1705250uMq.LIZ(conversationId2);
                if (!c1705260uMrLIZ.LJIIIZ.contains(String.valueOf(message.getMsgId()))) {
                    c1705260uMrLIZ.LJIIIIZZ.add(new C1703350uJm(message, showStatus, z));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AvatarState parseGroupState() {
        T avatarThumb;
        T tLJIIJ;
        Member member;
        String alias;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.mWaitRefreshUid = String.valueOf(getCurrentMessage().getSender());
        String conversationId = getConversationId();
        StateHelper stateHelper = StateHelper.LIZ;
        Message currentMessage = getCurrentMessage();
        ALambdaS27S1400000_34 aLambdaS27S1400000_34 = new ALambdaS27S1400000_34(objectRef, (Ref.ObjectRef<UrlModel>) objectRef2, (Ref.ObjectRef<String>) conversationId, (String) booleanRef, (Ref.BooleanRef) this, (AvatarCellLogic) 1);
        stateHelper.getClass();
        boolean zLIZLLL = StateHelper.LIZLLL(conversationId, currentMessage, aLambdaS27S1400000_34);
        booleanRef.element = true;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        IMUser imUser = null;
        if (!zLIZLLL && isSelfMessage()) {
            IMUser iMUser = this.mMine;
            if (iMUser != null) {
                avatarThumb = iMUser.getAvatarThumb();
            } else {
                avatarThumb = 0;
            }
            objectRef.element = avatarThumb;
            if (conversationLJII != null && (member = conversationLJII.getMember()) != null && (alias = member.getAlias()) != null && alias.length() > 0) {
                String alias2 = conversationLJII.getMember().getAlias();
                Intrinsics.checkNotNull(alias2);
                tLJIIJ = alias2;
            } else {
                tLJIIJ = C1729700v0H.LJIIJ(null, this.mMine, conversationId);
            }
            objectRef2.element = tLJIIJ;
        }
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        long sender = getCurrentMessage().getSender();
        getCurrentMessage().getSecSender();
        IMMember iMMemberLJIILL = GroupMemberManager.LJIILL(sender, null, conversationId, "BasicViewHolder-bindAvatarAiIcon");
        if (iMMemberLJIILL != null) {
            imUser = iMMemberLJIILL.getImUser();
        }
        return new AvatarState(StateHelper.LJIILJJIL(getCurrentMessage(), isSelfMessage(), getSessionInfo()), (UrlModel) objectRef.element, null, parseShowAiIconInGroup(imUser), parseEnable(), parseContentDesc((String) objectRef2.element), 0, null, null, null, false, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c7 A[PHI: r4
      0x00c7: PHI (r4v5 java.lang.String) = (r4v1 java.lang.String), (r4v6 java.lang.String) binds: [B:10:0x003c, B:5:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarState parseSinglePetState() {
        /*
            r23 = this;
            r12 = 0
            r5 = r23
            r5.mWaitRefreshUid = r12
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper r2 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LIZ
            com.bytedance.im.core.model.Message r1 = r5.getCurrentMessage()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.getSessionInfo()
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r0.getSingleChatFromUser()
            r2.getClass()
            com.ss.android.ugc.aweme.im.service.model.IMUser r6 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LJI(r1, r0)
            X.14qf r1 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Message r0 = r5.getCurrentMessage()
            java.lang.String r0 = r0.getConversationId()
            com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)
            if (r0 == 0) goto L32
            java.lang.String r4 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJZZI(r0)
            if (r4 != 0) goto Lc7
        L32:
            if (r6 == 0) goto L3a
            java.lang.String r4 = r6.getDisplayName()
            if (r4 != 0) goto L3c
        L3a:
            java.lang.String r4 = ""
        L3c:
            if (r0 != 0) goto Lc7
            r9 = r12
            r8 = r12
        L40:
            com.bytedance.im.core.model.Message r0 = r5.getCurrentMessage()
            java.lang.String r7 = r0.getSecSender()
            com.bytedance.im.core.model.Message r0 = r5.getCurrentMessage()
            long r2 = r0.getSender()
            X.0ukc r0 = X.C1719990ukc.LIZIZ
            X.0uJo r1 = r0.LIZIZ()
            java.lang.String r0 = java.lang.String.valueOf(r2)
            io.reactivex.Observable r3 = r1.LIZIZ(r8, r0, r7)
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic$parseSinglePetState$1 r2 = new com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic$parseSinglePetState$1
            r2.<init>()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic$parseSinglePetState$1 r2 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic.C2431731) r2
            Y.AFunctionS466S0100000_34 r1 = new Y.AFunctionS466S0100000_34
            r0 = 8
            r1.<init>(r2, r0)
            io.reactivex.Observable r1 = r3.onErrorResumeNext(r1)
            if (r1 == 0) goto Lc5
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r1.observeOn(r0)
            if (r3 == 0) goto Lc5
            kotlin.jvm.internal.ALambdaS159S1100000_34 r2 = new kotlin.jvm.internal.ALambdaS159S1100000_34
            r0 = 1
            r2.<init>(r5, r7, r0)
            Y.AConsumerS121S0100000_34 r1 = new Y.AConsumerS121S0100000_34
            r0 = 46
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
        L8d:
            r5.petAIAvatarDispose = r0
        L8f:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarState r10 = new com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarState
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r2 = r5.getSessionInfo()
            com.bytedance.im.core.model.Message r1 = r5.getCurrentMessage()
            boolean r0 = r5.isSelfMessage()
            boolean r11 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LJIILJJIL(r1, r0, r2)
            if (r9 != 0) goto Lc3
            if (r6 == 0) goto La9
            com.ss.android.ugc.aweme.base.model.UrlModel r12 = r6.getDisplayAvatar()
        La9:
            r13 = 0
            boolean r14 = r5.parseShowAiIconInSingle(r6)
            java.lang.String r16 = r5.parseContentDesc(r4)
            r17 = 0
            r15 = 1
            r18 = r13
            r19 = r13
            r20 = r13
            r21 = r17
            r22 = r17
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return r10
        Lc3:
            r12 = r9
            goto La9
        Lc5:
            r0 = r12
            goto L8d
        Lc7:
            com.ss.android.ugc.aweme.base.model.UrlModel r9 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJLL(r0)
            if (r6 != 0) goto L8f
            if (r9 != 0) goto L8f
            java.lang.String r8 = r0.getConversationId()
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic.parseSinglePetState():com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarState");
    }

    public final AvatarState parseSingleState() {
        IMUser iMUserLJI;
        if (isSelfMessage()) {
            iMUserLJI = this.mMine;
        } else {
            StateHelper stateHelper = StateHelper.LIZ;
            Message currentMessage = getCurrentMessage();
            IMUser singleChatFromUser = getSessionInfo().getSingleChatFromUser();
            stateHelper.getClass();
            iMUserLJI = StateHelper.LJI(currentMessage, singleChatFromUser);
        }
        UrlModel avatarThumb = null;
        if (iMUserLJI == null || iMUserLJI.getAvatarThumb() == null || iMUserLJI.getDisplayName() == null) {
            this.mWaitRefreshUid = String.valueOf(getCurrentMessage().getSender());
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = String.valueOf(getCurrentMessage().getSender());
            String secSender = getCurrentMessage().getSecSender();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZIZ = secSender;
            userRequestParam.LJIIIIZZ = true;
            UserRequestParam userRequestParam2 = c0ff8.LIZ;
            userRequestParam2.LJ = "parseSingleState";
            IMUserRepository.LJIILJJIL(userRequestParam2, null);
        }
        String strLJIIJ = C1729700v0H.LJIIJ(null, iMUserLJI, getConversationId());
        StateHelper stateHelper2 = StateHelper.LIZ;
        SessionInfo sessionInfo = getSessionInfo();
        Message currentMessage2 = getCurrentMessage();
        boolean zIsSelfMessage = isSelfMessage();
        stateHelper2.getClass();
        boolean zLJIILJJIL = StateHelper.LJIILJJIL(currentMessage2, zIsSelfMessage, sessionInfo);
        if (iMUserLJI != null) {
            avatarThumb = iMUserLJI.getAvatarThumb();
        }
        return new AvatarState(zLJIILJJIL, avatarThumb, null, parseShowAiIconInSingle(iMUserLJI), parseEnable(), parseContentDesc(strLJIIJ), 0, null, null, null, false, 0);
    }

    private final String parseContentDesc(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(this.AVATAR_DESC_SUFFIX);
        return StringBuilderCache.release(sb);
    }

    private final boolean parseShowAiIconInGroup(IMUser iMUser) {
        return C1705330uMy.LJ(getCurrentMessage(), getSessionInfo(), iMUser, isSelfMessage());
    }

    private final boolean parseShowAiIconInSingle(IMUser iMUser) {
        return C1705330uMy.LJ(getCurrentMessage(), getSessionInfo(), iMUser, isSelfMessage());
    }

    private final boolean showAiIconInEvent(IMUser iMUser) {
        if (getSessionInfo().isSingleChat()) {
            return parseShowAiIconInSingle(iMUser);
        }
        if (getSessionInfo().isGroupChat()) {
            return parseShowAiIconInGroup(iMUser);
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AvatarCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.tickleServiceLogic$delegate = getInjectionAware().LJI(this, TickleServiceLogic.class, null);
        this.AVATAR_DESC_SUFFIX = "的头像";
        this.mMine = (IMUser) getInjectionAware().LIZ(IMUser.class, "mine");
        this.uid = String.valueOf(getCurrentMessage().getSender());
        this.aiChatStatusServiceLogic$delegate = getInjectionAware().LJI(this, AIChatStatusServiceLogic.class, null);
        this.rootComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 425));
        this.messageHandle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 424));
        this.chatStillServiceLogic$delegate = getInjectionAware().LJI(this, ChatListStillServiceLogic.class, null);
        this.needMerge = true;
        this.listener = new ALambdaS897S0100000_13(this, 214);
        this.longClick = new ALambdaS918S0100000_34(this, 538);
        this.doubleClick = new ALambdaS918S0100000_34(this, 536);
    }

    @Subscribe
    public final void onUserUpdate(C1853250yDY event) {
        String uid;
        IMConsultSessionInfo iMConsultSessionInfo;
        UrlModel spAvatar;
        Intrinsics.checkNotNullParameter(event, "event");
        IMUser iMUser = event.LIZJ;
        if (iMUser != null && (uid = iMUser.getUid()) != null && uid.length() != 0 && (!false)) {
            SubscribeCellLogic subscribeCellLogic = (SubscribeCellLogic) getCellInteract().LJIJI(SubscribeCellLogic.class);
            if (subscribeCellLogic != null) {
                subscribeCellLogic.updateUserInfo(iMUser);
            }
            if (TextUtils.equals(this.mWaitRefreshUid, event.LIZ)) {
                if (getSessionInfo().isConsultChat()) {
                    int i = C1858710yMM.LIZ;
                    SessionInfo sessionInfo = getSessionInfo();
                    if (sessionInfo instanceof IMConsultSessionInfo) {
                        iMConsultSessionInfo = (IMConsultSessionInfo) sessionInfo;
                    } else {
                        iMConsultSessionInfo = null;
                    }
                    if (C1858710yMM.LIZLLL(C577070MdS.LIZJ(iMConsultSessionInfo, getCurrentMessage()))) {
                        WebcastSpInfo webcastSpInfo = iMUser.getWebcastSpInfo();
                        if (webcastSpInfo != null && (spAvatar = webcastSpInfo.getSpAvatar()) != null && spAvatar.getUrlList() != null) {
                            List<String> urlList = spAvatar.getUrlList();
                            Intrinsics.checkNotNull(urlList);
                            if (urlList.size() != 0) {
                                setState(new ALambdaS918S0100000_34(spAvatar, 539));
                                AvatarIdentityCellLogic avatarIdentityCellLogic = (AvatarIdentityCellLogic) getCellInteract().LJIJI(AvatarIdentityCellLogic.class);
                                if (avatarIdentityCellLogic != null) {
                                    avatarIdentityCellLogic.setIdentityShowState(false);
                                    return;
                                }
                                return;
                            }
                        }
                        setState(AFLambdaS392S0000000_34.get$arr$(140));
                        AvatarIdentityCellLogic avatarIdentityCellLogic2 = (AvatarIdentityCellLogic) getCellInteract().LJIJI(AvatarIdentityCellLogic.class);
                        if (avatarIdentityCellLogic2 == null) {
                            return;
                        }
                        avatarIdentityCellLogic2.setIdentityShowState(false);
                        return;
                    }
                }
                UrlModel avatarThumb = iMUser.getAvatarThumb();
                boolean zShowAiIconInEvent = showAiIconInEvent(iMUser);
                if (avatarThumb != null && avatarThumb.getUrlList() != null) {
                    List<String> urlList2 = avatarThumb.getUrlList();
                    Intrinsics.checkNotNull(urlList2);
                    if (urlList2.size() != 0) {
                        setState(new ALambdaS102S0110000_34(avatarThumb, zShowAiIconInEvent, 5));
                        AvatarIdentityCellLogic avatarIdentityCellLogic3 = (AvatarIdentityCellLogic) getCellInteract().LJIJI(AvatarIdentityCellLogic.class);
                        if (avatarIdentityCellLogic3 == null) {
                            return;
                        }
                        avatarIdentityCellLogic3.setIdentityShowState(zShowAiIconInEvent);
                        return;
                    }
                }
                setState(new ALambdaS41S0010000_34(zShowAiIconInEvent, 12));
                AvatarIdentityCellLogic avatarIdentityCellLogic4 = (AvatarIdentityCellLogic) getCellInteract().LJIJI(AvatarIdentityCellLogic.class);
                if (avatarIdentityCellLogic4 == null) {
                    return;
                }
                avatarIdentityCellLogic4.setIdentityShowState(zShowAiIconInEvent);
                return;
            }
            if (!ImUpdateImUserForEnterProfileSetting.LIZ() || !Intrinsics.areEqual(String.valueOf(getCurrentMessage().getSender()), iMUser.getUid())) {
                return;
            }
            if (!getSessionInfo().isGroupChat() && !getSessionInfo().isThreadChat()) {
                return;
            }
            UrlModel displayAvatar = iMUser.getDisplayAvatar();
            UrlModel uri = ((AvatarState) getStateReference().LIZ).getUri();
            if (uri != null && uri.equals(displayAvatar)) {
                return;
            }
            setState(new ALambdaS918S0100000_34(displayAvatar, 540));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Message message;
        ImBulletViewContent imBulletViewContent;
        Conversation conversation;
        UrlModel urlModelLJJLL;
        C581680Mkt stateReference;
        NoticeState noticeState;
        C581130Mk0 info;
        C581230MkA c581230MkA;
        C0MXR<?> c0mxr;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        boolean z = true;
        CellInteract cellInteractVisit = visitor.visit(i - 1);
        CharSequence charSequence = null;
        if (cellInteractVisit != null && (c0mxr = cellInteractVisit.b) != null) {
            message = c0mxr.LIZ;
        } else {
            message = null;
        }
        this.preMessage = message;
        tryGetFirstMsg();
        StateHelper stateHelper = StateHelper.LIZ;
        Message currentMessage = getCurrentMessage();
        Message message2 = this.preMessage;
        boolean zIsSelfMessage = isSelfMessage();
        AbsCellLogic absCellLogic = (AbsCellLogic) getCellInteract().LJIJI(NoticeCellLogic.class);
        if (absCellLogic != null && (stateReference = absCellLogic.getStateReference()) != null && (noticeState = (NoticeState) stateReference.LIZ) != null && (info = noticeState.getInfo()) != null && (c581230MkA = info.LIZ) != null) {
            charSequence = c581230MkA.LIZ;
        }
        stateHelper.getClass();
        this.needMerge = StateHelper.LJIILLIIL(currentMessage, message2, zIsSelfMessage, charSequence);
        if (C1709040uSx.LJIILL(getCurrentMessage()) && (conversation = getConversation()) != null && (urlModelLJJLL = ConversationExtKt.LJJLL(conversation)) != null) {
            setState(new ALambdaS918S0100000_34(urlModelLJJLL, 542));
        }
        int iLJJIJIIJI = 0;
        if (((Boolean) ImRecallMsgAvatarJumpFixSetting.LIZ.getValue()).booleanValue()) {
            if (!this.needMerge && StateHelper.LJIIJ(getCurrentMessage())) {
                z = false;
            }
        } else {
            z = this.needMerge;
        }
        if (this.param.LIZJ.LJJIJIIJI() != -1) {
            iLJJIJIIJI = this.param.LIZJ.LJJIJIIJI();
        } else {
            T t2 = getSplitData().LIZIZ;
            if ((t2 instanceof ImBulletViewContent) && (imBulletViewContent = (ImBulletViewContent) t2) != null && Intrinsics.areEqual(imBulletViewContent.isSystemType(), Boolean.TRUE)) {
                iLJJIJIIJI = 8;
            } else if (z) {
                iLJJIJIIJI = 4;
            }
        }
        setState(new ALambdaS134S0101000_34(iLJJIJIIJI, this, 8));
        mobPetAIAvatar();
    }
}
