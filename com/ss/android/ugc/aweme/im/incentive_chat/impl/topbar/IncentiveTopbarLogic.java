package com.ss.android.ugc.aweme.im.incentive_chat.impl.topbar;

import X.C0FQE;
import X.C1711230uWU;
import X.C1723450uqC;
import X.C1750190vXK;
import X.C1750870vYQ;
import X.C1838840xqJ;
import X.C1849320y7D;
import X.C1855070yGU;
import X.C1855180yGf;
import X.C1855640yHP;
import X.C1855750yHa;
import X.C1855830yHi;
import X.C1855860yHl;
import X.C1856100yI9;
import X.C1856110yIA;
import X.C1857800yKt;
import X.C2288208r7;
import X.InterfaceC1844340xzB;
import X.InterfaceC1866720yZH;
import Y.AActionS596S0100000_36;
import Y.AConsumerS123S0100000_36;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.IncentiveChatServiceLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.ImIncentivePrivateChatAcceptBannerConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.RelationIdentity;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ShareScene;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS32S2000000_36;
import kotlin.jvm.internal.ALambdaS34S0000100_36;
import kotlin.jvm.internal.ALambdaS60S0100100_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class IncentiveTopbarLogic extends PriorityLogic<C1857800yKt> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1856110yIA Companion;
    public final ReadOnlyProperty chatListApi$delegate;
    public long closeCount;
    public C1855830yHi currentIncentiveRelationState;
    public ChatRelation currentRelationInfo;
    public Disposable disposable;
    public long firstPagePosition;
    public final ReadOnlyProperty incentiveChatServiceLogic$delegate;
    public final Keva keva;
    public final AdapterController<Message> mAdapterController;
    public final SessionInfo sessionInfo;
    public int showCount;

    private final ListLogicApi getChatListApi() {
        return (ListLogicApi) this.chatListApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final IncentiveChatServiceLogic getIncentiveChatServiceLogic() {
        return (IncentiveChatServiceLogic) this.incentiveChatServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS394S0000000_36.get$arr$(71));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        logIncentiveTopBarEvent("show", "accept");
        setShowCount(this.showCount + 1);
        setState(AFLambdaS394S0000000_36.get$arr$(72));
    }

    public final void tryHide() {
        setState(AFLambdaS394S0000000_36.get$arr$(73)).LIZ(new ALambdaS973S0100000_36(this, 17));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0yIA] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(IncentiveTopbarLogic.class, "incentiveChatServiceLogic", "getIncentiveChatServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/IncentiveChatServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(IncentiveTopbarLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0yIA
        };
    }

    public final void onClose() {
        setShowCount(0);
        ChatRelation chatRelation = this.currentRelationInfo;
        if (chatRelation != null) {
            logIncentiveTopBarEvent("click", "cancel");
            this.keva.storeLong(generateStoreKey("close_count", this.sessionInfo.getConversationId(), chatRelation.getRelationId()), this.closeCount + 1);
        }
        tryHide();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        MutableLiveData<C1855830yHi> mutableLiveData;
        super.onCreate();
        this.mAdapterController.LIZLLL(new ALambdaS920S0100000_36(this, 216), true);
        IncentiveChatServiceLogic incentiveChatServiceLogic = getIncentiveChatServiceLogic();
        if (incentiveChatServiceLogic != null && (mutableLiveData = incentiveChatServiceLogic.f) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2288208r7(new ALambdaS920S0100000_36(this, 217)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean checkInviteMessage() {
        /*
            r8 = this;
            long r3 = r8.firstPagePosition
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r4 = 0
            if (r0 > 0) goto La
            return r4
        La:
            com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi r0 = r8.getChatListApi()
            java.util.List r0 = r0.getMessageList()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r5 = r0.iterator()
        L1b:
            boolean r0 = r5.hasNext()
            r3 = 1
            if (r0 == 0) goto L39
            java.lang.Object r2 = r5.next()
            r1 = r2
            com.bytedance.im.core.model.Message r1 = (com.bytedance.im.core.model.Message) r1
            boolean r0 = r1.isRecalled()
            if (r0 != 0) goto L1b
            boolean r0 = r1.isDeleted()
            if (r0 != 0) goto L1b
            r7.add(r2)
            goto L1b
        L39:
            int r0 = r7.size()
            long r5 = (long) r0
            long r1 = r8.firstPagePosition
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto L53
            com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi r0 = r8.getChatListApi()
            java.util.List r5 = r0.getMessageList()
            long r1 = r8.firstPagePosition
            int r0 = (int) r1
            java.util.List r7 = r5.subList(r4, r0)
        L53:
            java.util.Iterator r6 = r7.iterator()
        L57:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L8d
            java.lang.Object r5 = r6.next()
            r2 = r5
            com.bytedance.im.core.model.Message r2 = (com.bytedance.im.core.model.Message) r2
            int r1 = r2.getMsgType()
            r0 = 110(0x6e, float:1.54E-43)
            if (r1 == r0) goto L8e
            r0 = 138(0x8a, float:1.93E-43)
            if (r1 != r0) goto L57
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent.class
            java.lang.Object r2 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJZ(r2, r0, r3)
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r2
            if (r2 == 0) goto L57
            int r1 = r2.getType()
            r0 = 13803(0x35eb, float:1.9342E-41)
            if (r1 == r0) goto L8a
            int r1 = r2.getType()
            r0 = 13801(0x35e9, float:1.934E-41)
            if (r1 != r0) goto L57
        L8a:
            if (r5 == 0) goto L8d
            r4 = 1
        L8d:
            return r4
        L8e:
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJZ(r2, r0, r3)
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r0
            if (r0 == 0) goto L57
            int r1 = r0.getType()
            r0 = 110191(0x1ae6f, float:1.5441E-40)
            if (r1 != r0) goto L57
            goto L8a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.topbar.IncentiveTopbarLogic.checkInviteMessage():boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void checkShouldShow() {
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        C1750870vYQ c1750870vYQ = (C1750870vYQ) c1855070yGU.LJI().LJJIII().getValue();
        boolean zIsGroupChat = this.sessionInfo.isGroupChat();
        if (zIsGroupChat) {
            tryHide();
            return;
        }
        if (c1750870vYQ != null) {
            C1855180yGf c1855180yGf = c1750870vYQ.LJ;
            if ((c1750870vYQ != null && c1750870vYQ.LIZIZ(zIsGroupChat)) || (c1855180yGf != null && c1855180yGf.LJI() == 0)) {
                tryHide();
                return;
            }
        }
        if (this.sessionInfo.getLoadingByHalfScreen()) {
            tryHide();
            return;
        }
        if (checkInviteMessage()) {
            tryHide();
            return;
        }
        ChatRelation chatRelation = (ChatRelation) c1855070yGU.LJI().LJJIIJ(this.sessionInfo.getConversationId(), zIsGroupChat).getValue();
        this.currentRelationInfo = chatRelation;
        if (chatRelation != null && this.currentIncentiveRelationState != null) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
            if (conversationLJII == null) {
                return;
            }
            C1855830yHi c1855830yHi = this.currentIncentiveRelationState;
            Intrinsics.checkNotNull(c1855830yHi);
            checkSingleChat(conversationLJII, chatRelation, c1855830yHi);
            return;
        }
        tryHide();
    }

    public final void onAccept() {
        int value;
        Integer numValueOf;
        Observable observableObserveOn;
        Observable observableSubscribeOn;
        Observable observableDoFinally;
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        setShowCount(0);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Disposable disposableSubscribe = null;
        if (!NetworkUtils.isNetworkAvailable(platformAbility.getApplication().getApplicationContext())) {
            DuxToast.showToast(platformAbility.getApplication().getApplicationContext(), "当前无网络，请稍后重试", (Drawable) null);
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII == null) {
            return;
        }
        if (C1711230uWU.LIZLLL(conversationLJII.getMember())) {
            DuxToast.showToast(platformAbility.getApplication().getApplicationContext(), "群内禁言中，暂无法接受", 0);
            return;
        }
        ChatRelation chatRelation = this.currentRelationInfo;
        if (chatRelation != null) {
            logIncentiveTopBarEvent("click", "accept");
            Disposable disposable = this.disposable;
            if (disposable != null) {
                disposable.dispose();
            }
            if (this.sessionInfo.isSingleChat()) {
                value = ShareScene.PRIVATE.getValue();
            } else if (this.sessionInfo.isGroupChat()) {
                value = ShareScene.GROUP.getValue();
            } else {
                value = ShareScene.NONE.getValue();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC1844340xzB interfaceC1844340xzBLJFF = C1855070yGU.LIZIZ.LJFF();
            if (interfaceC1844340xzBLJFF != null) {
                String inviterIdentityId = chatRelation.getInviterIdentityId();
                String curUserId = platformAbility.getAccount().getCurUserId();
                String relationId = chatRelation.getRelationId();
                String conversationShortId = chatRelation.getConversationShortId();
                C1855860yHl c1855860yHl = IncentiveChatServiceLogic.g;
                SessionInfo sessionInfo = this.sessionInfo;
                if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && (fromUser = singleSessionInfo.getFromUser()) != null) {
                    numValueOf = Integer.valueOf(fromUser.getFollowStatus());
                } else {
                    numValueOf = null;
                }
                c1855860yHl.getClass();
                Observable observableLJJIIJ = interfaceC1844340xzBLJFF.LJJIIJ(inviterIdentityId, false, curUserId, relationId, Integer.valueOf(C1855860yHl.LIZJ(numValueOf)), conversationShortId, "banner", value);
                if (observableLJJIIJ != null && (observableObserveOn = observableLJJIIJ.observeOn(AndroidSchedulers.mainThread())) != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null && (observableDoFinally = observableSubscribeOn.doFinally(new AActionS596S0100000_36(this, 3))) != null) {
                    disposableSubscribe = observableDoFinally.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS60S0100100_36(this, jCurrentTimeMillis, 22), 30), new AConsumerS123S0100000_36((Function1) new ALambdaS34S0000100_36(jCurrentTimeMillis, 7), 30));
                }
            }
            this.disposable = disposableSubscribe;
        }
    }

    private final void setShowCount(int i) {
        ChatRelation chatRelation = this.currentRelationInfo;
        if (chatRelation != null) {
            this.showCount = i;
            this.keva.storeInt(generateStoreKey("show_count", this.sessionInfo.getConversationId(), chatRelation.getRelationId()), i);
        }
    }

    public final String checkNameLength(String str) {
        if (str.length() > 4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) str.subSequence(0, 4));
            sb.append("...");
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveTopbarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.incentiveChatServiceLogic$delegate = getInjectionAware().LJI(this, IncentiveChatServiceLogic.class, null);
        this.mAdapterController = (AdapterController) getInjectionAware().get(AdapterController.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.chatListApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        IMKevaConfig.Companion.getClass();
        this.keva = C1750190vXK.LIZ().getUidKeva();
    }

    private final void tryShow(String str, String str2) {
        setState(new ALambdaS32S2000000_36(str, str2, 1)).LIZ(new ALambdaS973S0100000_36(this, 18));
    }

    private final void logIncentiveTopBarEvent(String str, String str2) {
        String str3;
        String identityId;
        List<RelationIdentity> identityList;
        RelationIdentity relationIdentity;
        ChatRelation chatRelation = this.currentRelationInfo;
        if (chatRelation != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
            C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
            if (this.sessionInfo.isGroupChat()) {
                str3 = "group";
            } else {
                str3 = "private";
            }
            c1849320y7DLJI.LJJIFFI("chat_type", str3);
            c1849320y7DLJI.LJJIFFI("from_user_id", chatRelation.getInviterIdentityId());
            c1849320y7DLJI.LJJIFFI("conversation_id", this.sessionInfo.getConversationId());
            if (!this.sessionInfo.isGroupChat() && (identityList = chatRelation.getIdentityList()) != null && (relationIdentity = (RelationIdentity) CollectionsKt___CollectionsKt.firstOrNull((List) identityList)) != null) {
                identityId = relationIdentity.getIdentityId();
            } else {
                identityId = null;
            }
            c1849320y7DLJI.LJJIFFI("to_user_id", identityId);
            c1849320y7DLJI.LJJIFFI("event_type", str);
            c1849320y7DLJI.LJJIFFI("click_location", str2);
            mobEvent.onEventV3("invite_chat_accept_notice", c1849320y7DLJI.builder());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkGroupChat(Conversation conversation, ChatRelation chatRelation) {
        boolean z;
        C1855750yHa c1855750yHa;
        C1855750yHa c1855750yHa2;
        Long longOrNull;
        this.closeCount = this.keva.getLong(generateStoreKey("close_count", conversation.getConversationId(), chatRelation.getRelationId()), 0L);
        MutableLiveData mutableLiveDataLJJIIZI = C1855070yGU.LIZIZ.LJI().LJJIIZI(this.sessionInfo.isGroupChat());
        List<RelationIdentity> identityList = chatRelation.getIdentityList();
        Object obj = null;
        if (identityList != null) {
            Iterator<T> it = identityList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((RelationIdentity) next).getIdentityId(), PlatformAbility.LIZIZ.getAccount().getCurUserId())) {
                    obj = next;
                    break;
                }
            }
        }
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        if (C1855640yHP.LIZJ(chatRelation, this.sessionInfo.isGroupChat()) && (c1855750yHa = (C1855750yHa) mutableLiveDataLJJIIZI.getValue()) != null && c1855750yHa.LIZJ() && (c1855750yHa2 = (C1855750yHa) mutableLiveDataLJJIIZI.getValue()) != null && c1855750yHa2.LIZLLL(this.sessionInfo.isGroupChat()) && !z && ConversationExtKt.LLJLLL(conversation) && !C1838840xqJ.LIZIZ.LIZJ().LJII(conversation) && !conversation.isDissolved() && this.closeCount < 1) {
            String inviterIdentityId = chatRelation.getInviterIdentityId();
            if (inviterIdentityId != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(inviterIdentityId)) != null) {
                long jLongValue = longOrNull.longValue();
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                GroupMemberManager.LJIILL(jLongValue, new ALambdaS920S0100000_36(this, 215), this.sessionInfo.getConversationId(), "GroupExcitationLogic");
                return;
            }
            return;
        }
        tryHide();
    }

    private final String generateStoreKey(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveTopbarLogic_");
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        sb.append('_');
        sb.append(str3);
        return StringBuilderCache.release(sb);
    }

    private final void checkSingleChat(Conversation conversation, ChatRelation chatRelation, C1855830yHi c1855830yHi) {
        Boolean boolValueOf;
        boolean z;
        RelationIdentity singleReceiver;
        C1855180yGf c1855180yGfLJIL = C1855070yGU.LIZIZ.LJI().LJIL(false, false);
        String identityId = null;
        if (c1855180yGfLJIL != null) {
            boolValueOf = Boolean.valueOf(c1855180yGfLJIL.LJII());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            z = c1855830yHi.LJ;
        } else if (!c1855830yHi.LJFF && !c1855830yHi.LJ) {
            z = false;
        } else {
            z = true;
        }
        this.closeCount = this.keva.getLong(generateStoreKey("close_count", conversation.getConversationId(), chatRelation.getRelationId()), 0L);
        this.showCount = this.keva.getInt(generateStoreKey("show_count", conversation.getConversationId(), chatRelation.getRelationId()), 0);
        C1856100yI9 c1856100yI9 = (C1856100yI9) ImIncentivePrivateChatAcceptBannerConfig.LIZIZ.getValue();
        if (C1855640yHP.LIZJ(chatRelation, false) && !z && this.closeCount < 1) {
            RelationIdentity singleReceiver2 = chatRelation.getSingleReceiver();
            if (singleReceiver2 != null) {
                identityId = singleReceiver2.getIdentityId();
            }
            if (Intrinsics.areEqual(identityId, C0FQE.LIZIZ().getUid()) && (((singleReceiver = chatRelation.getSingleReceiver()) == null || singleReceiver.getInteractionType() != 2) && this.showCount < c1856100yI9.LIZIZ())) {
                tryShow(c1856100yI9.LIZJ(), c1856100yI9.LIZ());
                return;
            }
        }
        tryHide();
    }

    public static /* synthetic */ void tryShow$default(IncentiveTopbarLogic incentiveTopbarLogic, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        incentiveTopbarLogic.tryShow(str, str2);
    }
}
