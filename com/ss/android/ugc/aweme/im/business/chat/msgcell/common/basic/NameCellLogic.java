package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1723450uqC;
import X.C1729700v0H;
import X.C1853250yDY;
import X.C1858710yMM;
import X.C577070MdS;
import X.C581680Mkt;
import android.text.TextUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.PFPMessageTipsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.PFPMessageTipsState;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUpdateImUserForEnterProfileSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS364S0300000_13;
import kotlin.jvm.internal.ALambdaS45S1300000_13;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS64S1000000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class NameCellLogic extends AbsCellLogic<NameState, NameCellUI> {
    public final IMUser mMine;
    public String mWaitRefreshUid;
    public boolean originalShow;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public Disposable petAINameDispose;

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
        Disposable disposable = this.petAINameDispose;
        if (disposable != null) {
            disposable.dispose();
        }
        this.petAINameDispose = null;
    }

    public final void hideName() {
        setState(AFLambdaS367S0000000_13.get$arr$(92));
    }

    public final void hideNameCell() {
        this.originalShow = false;
        setState(AFLambdaS367S0000000_13.get$arr$(93));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        disposeState();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        disposeState();
        setState(new ALambdaS897S0100000_13(this, 222));
        this.originalShow = ((NameState) getStateReference().LIZ).getVisible();
    }

    public final NameState parseShareMergeState() {
        StateHelper stateHelper = StateHelper.LIZ;
        Message currentMessage = getCurrentMessage();
        stateHelper.getClass();
        return new NameState(C1729700v0H.LJIIJ(getCurrentMessage(), StateHelper.LJFF(currentMessage), getConversationId()), true);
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

    public final NameState parseAIDoubleSate() {
        IMUser singleChatFromUser;
        if (isSelfMessage()) {
            singleChatFromUser = this.mMine;
        } else {
            SessionInfo sessionInfo = getSessionInfo();
            if (sessionInfo != null) {
                singleChatFromUser = sessionInfo.getSingleChatFromUser();
            } else {
                singleChatFromUser = null;
            }
        }
        return new NameState(C1729700v0H.LJIIJ(getCurrentMessage(), singleChatFromUser, getConversationId()), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final NameState parseConsultState() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        StateHelper stateHelper = StateHelper.LIZ;
        SessionInfo sessionInfo = getSessionInfo();
        Message currentMessage = getCurrentMessage();
        ALambdaS364S0300000_13 aLambdaS364S0300000_13 = new ALambdaS364S0300000_13(objectRef, (Ref.ObjectRef<String>) this, (NameCellLogic) booleanRef, (Ref.BooleanRef) 2);
        stateHelper.getClass();
        StateHelper.LIZJ(sessionInfo, currentMessage, aLambdaS364S0300000_13);
        return new NameState((String) objectRef.element, booleanRef.element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.String] */
    public final NameState parseGroupState() {
        boolean z;
        ?? LJIIJ;
        Member member;
        String alias;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.mWaitRefreshUid = String.valueOf(getCurrentMessage().getSender());
        String conversationId = getConversationId();
        StateHelper stateHelper = StateHelper.LIZ;
        Message currentMessage = getCurrentMessage();
        ALambdaS45S1300000_13 aLambdaS45S1300000_13 = new ALambdaS45S1300000_13(objectRef, (Ref.ObjectRef<String>) conversationId, (String) booleanRef, (Ref.BooleanRef) this, (NameCellLogic) 0);
        stateHelper.getClass();
        boolean zLIZLLL = StateHelper.LIZLLL(conversationId, currentMessage, aLambdaS45S1300000_13);
        booleanRef.element = true;
        if (!zLIZLLL) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(getConversationId());
            if (conversationLJII != null && ConversationExtKt.LJLLILLLL(conversationLJII) && conversationLJII.isMember()) {
                z = true;
            } else {
                z = false;
            }
            if (!isSelfMessage()) {
                if (z) {
                    return new NameState((String) objectRef.element, true);
                }
                return new NameState("", false);
            }
            if (conversationLJII != null && (member = conversationLJII.getMember()) != null && (alias = member.getAlias()) != null && alias.length() > 0) {
                String alias2 = conversationLJII.getMember().getAlias();
                Intrinsics.checkNotNull(alias2);
                LJIIJ = alias2;
            } else {
                LJIIJ = C1729700v0H.LJIIJ(null, this.mMine, conversationId);
            }
            objectRef.element = LJIIJ;
            if (z) {
                return new NameState(LJIIJ, true);
            }
            return new NameState("", true);
        }
        return new NameState((String) objectRef.element, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NameCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.mMine = (IMUser) getInjectionAware().LIZ(IMUser.class, "mine");
    }

    @Subscribe
    public final void onUserUpdate(C1853250yDY event) {
        String uid;
        String strLJIIJ;
        Intrinsics.checkNotNullParameter(event, "event");
        IMUser iMUser = event.LIZJ;
        if (iMUser != null && (uid = iMUser.getUid()) != null && uid.length() != 0) {
            IMConsultSessionInfo iMConsultSessionInfo = null;
            if (!false) {
                if (TextUtils.equals(this.mWaitRefreshUid, event.LIZ)) {
                    if (getSessionInfo().isConsultChat()) {
                        int i = C1858710yMM.LIZ;
                        SessionInfo sessionInfo = getSessionInfo();
                        if (sessionInfo instanceof IMConsultSessionInfo) {
                            iMConsultSessionInfo = (IMConsultSessionInfo) sessionInfo;
                        }
                        if (C1858710yMM.LIZLLL(C577070MdS.LIZJ(iMConsultSessionInfo, getCurrentMessage()))) {
                            return;
                        }
                    }
                    this.originalShow = true;
                    setState(new ALambdaS486S0200000_13(this, iMUser, 53));
                    return;
                }
                if (Intrinsics.areEqual(String.valueOf(getCurrentMessage().getSender()), iMUser.getUid())) {
                    if (getSessionInfo().isGroupChat() || getSessionInfo().isThreadChat()) {
                        if (ImUpdateImUserForEnterProfileSetting.LIZ()) {
                            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                            String conversationId = getConversationId();
                            long sender = getCurrentMessage().getSender();
                            getCurrentMessage().getSecSender();
                            IMMember iMMemberLJIILL = GroupMemberManager.LJIILL(sender, null, conversationId, "NameCell-onUserUpdate");
                            if (iMMemberLJIILL != null) {
                                strLJIIJ = C1729700v0H.LJIIJJI(iMMemberLJIILL, getConversationId());
                            } else {
                                strLJIIJ = C1729700v0H.LJIIJ(getCurrentMessage(), iMUser, getConversationId());
                            }
                        } else {
                            strLJIIJ = C1729700v0H.LJIIJ(getCurrentMessage(), iMUser, getConversationId());
                        }
                        if (!Intrinsics.areEqual(strLJIIJ, ((NameState) getStateReference().LIZ).getName())) {
                            setState(new ALambdaS64S1000000_13(strLJIIJ, 6));
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        boolean z;
        boolean z2;
        ImBulletViewContent imBulletViewContent;
        C581680Mkt stateReference;
        MentionState mentionState;
        C581680Mkt stateReference2;
        PFPMessageTipsState pFPMessageTipsState;
        C581680Mkt stateReference3;
        AvatarState avatarState;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        AbsCellLogic absCellLogic = (AbsCellLogic) getCellInteract().LJIJI(AvatarCellLogic.class);
        boolean z3 = true;
        boolean zAreEqual = false;
        if (absCellLogic != null && (stateReference3 = absCellLogic.getStateReference()) != null && (avatarState = (AvatarState) stateReference3.LIZ) != null && avatarState.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        AbsCellLogic absCellLogic2 = (AbsCellLogic) getCellInteract().LJIJI(PFPMessageTipsCellLogic.class);
        if (absCellLogic2 != null && (stateReference2 = absCellLogic2.getStateReference()) != null && (pFPMessageTipsState = (PFPMessageTipsState) stateReference2.LIZ) != null && pFPMessageTipsState.getShow()) {
            z2 = true;
        } else {
            z2 = false;
        }
        AbsCellLogic absCellLogic3 = (AbsCellLogic) getCellInteract().LJIJI(MentionTipsCellLogic.class);
        if (absCellLogic3 == null || (stateReference = absCellLogic3.getStateReference()) == null || (mentionState = (MentionState) stateReference.LIZ) == null || !mentionState.getShow()) {
            z3 = false;
        }
        T t2 = getSplitData().LIZIZ;
        if ((t2 instanceof ImBulletViewContent) && (imBulletViewContent = (ImBulletViewContent) t2) != null) {
            zAreEqual = Intrinsics.areEqual(imBulletViewContent.isSystemType(), Boolean.TRUE);
        }
        if (z && !z3 && !z2 && !zAreEqual) {
            setState(new ALambdaS897S0100000_13(this, 224));
        } else {
            setState(AFLambdaS367S0000000_13.get$arr$(94));
        }
    }
}
