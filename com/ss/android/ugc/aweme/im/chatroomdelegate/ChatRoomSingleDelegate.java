package com.ss.android.ugc.aweme.im.chatroomdelegate;

import X.AbstractC1712730uYu;
import X.C1708080uRP;
import X.C1709040uSx;
import X.C1713140uZZ;
import X.C1713180uZd;
import X.C1719800ukJ;
import X.C1720090ukm;
import X.C1720120ukp;
import X.C1720900um5;
import X.C1720940um9;
import X.C1720970umC;
import X.C1721370umq;
import X.C1721420umv;
import X.C529630Kj8;
import X.InterfaceC1703370uJo;
import X.InterfaceC1728110uxi;
import Y.AConsumerS121S0100000_34;
import Y.AFunctionS466S0100000_34;
import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMPetAIMsgPublishExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.SingleActionBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.at.SingleChatAtLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.at.SingleChatAtUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SmartAssistantCombinedLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SmartAssistantCombinedUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SmartAssistantSuggestMsgLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SmartAssistantSuggestMsgUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.AutoGreetingEmojiBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatAvatarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatCallUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatTitleUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTypingLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTypingUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatHintLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatTitleLogical;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS115S1200000_34;
import kotlin.jvm.internal.ALambdaS85S1000000_34;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ChatRoomSingleDelegate implements IChatRoomSingleDelegate {
    public static volatile ChatRoomSingleDelegate LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(201));

    public static ChatRoomSingleDelegate LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (ChatRoomSingleDelegate.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ChatRoomSingleDelegate();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final InterfaceC1703370uJo LIZIZ() {
        return (C529630Kj8) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LIZLLL(SessionInfo sessionInfo, List<Message> messageList) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        new AbstractC1712730uYu() { // from class: X.0ueV
            @Override // X.AbstractC1712730uYu
            public final void LJ(SessionInfo sessionInfo2, List<Message> list) {
                boolean z;
                SingleSessionInfo singleSessionInfo;
                SingleSessionInfo singleSessionInfo2;
                IMUser fromUser;
                String secUid;
                Intrinsics.checkNotNullParameter(sessionInfo2, "sessionInfo");
                if (list != null && ((z = sessionInfo2 instanceof SingleSessionInfo)) && (singleSessionInfo = (SingleSessionInfo) sessionInfo2) != null && singleSessionInfo.getFromUser() != null) {
                    AutoGreetingEmojiBarLogic.Companion.getClass();
                    if (C0UMR.LIZIZ && z && (singleSessionInfo2 = (SingleSessionInfo) sessionInfo2) != null && singleSessionInfo2.getOpenSayHello() && (fromUser = singleSessionInfo2.getFromUser()) != null && (secUid = fromUser.getSecUid()) != null) {
                        Disposable disposable = AutoGreetingEmojiBarLogic.disposed;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        AutoGreetingEmojiBarLogic.curLoadSecUid.postValue("AutoGreetingEmojiBarLogic_loading");
                        AutoGreetingEmojiBarLogic.disposed = ChatRoomApiUtil.LIZ.fetchMileStoneEmojiForSingle(secUid, "8").map(new AFunctionS466S0100000_34(new ALambdaS85S1000000_34(secUid, 2), 5)).timeout(10L, TimeUnit.SECONDS).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS121S0100000_34(new ALambdaS85S1000000_34(secUid, 3), 30), new AConsumerS121S0100000_34(new ALambdaS85S1000000_34(secUid, 4), 30));
                    }
                }
            }
        }.LJ(sessionInfo, messageList);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LIZ(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SingleChatHintUI singleChatHintUI = new SingleChatHintUI(ripsContext);
        nestedRipsUI.linkToParent(singleChatHintUI);
        nestedRipsUI.getRipsContext().bindInternal(singleChatHintUI, R.id.dfr, SingleChatHintUI.class, ChatHintLogical.class, C1721420umv.class);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LJFF(NestedRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SmartAssistantSuggestMsgUI smartAssistantSuggestMsgUI = new SmartAssistantSuggestMsgUI(ripsContext);
        nestedRipsUI.linkToParent(smartAssistantSuggestMsgUI);
        nestedRipsUI.getRipsContext().bindInternal(smartAssistantSuggestMsgUI, R.id.ymk, SmartAssistantSuggestMsgUI.class, SmartAssistantSuggestMsgLogic.class, C1713140uZZ.class);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LJI(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SingleChatAvatarUI singleChatAvatarUI = new SingleChatAvatarUI(ripsContext);
        nestedRipsUI.linkToParent(singleChatAvatarUI);
        nestedRipsUI.getRipsContext().bindInternal(singleChatAvatarUI, R.id.avatar, SingleChatAvatarUI.class, ChatAvatarLogical.class, C1721370umq.class);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final boolean LJIIIZ(Message message, SessionInfo sessionInfo) {
        if (sessionInfo == null || message == null || !IMPetAIMsgPublishExp.LIZJ || !C1709040uSx.LJIILL(message) || MessageExtKt.LJ(message) || message.getCreatedAt() < IMPetAIMsgPublishExp.LIZLLL || !C1709040uSx.LJFF(message)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LJIIJ(IdleTipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SingleChatAtUI singleChatAtUI = new SingleChatAtUI(ripsContext);
        nestedRipsUI.linkToParent(singleChatAtUI);
        nestedRipsUI.getRipsContext().bindInternal(singleChatAtUI, R.id.j9x, SingleChatAtUI.class, SingleChatAtLogic.class, C1719800ukJ.class);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LJIIJJI(NestedRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SmartAssistantCombinedUI smartAssistantCombinedUI = new SmartAssistantCombinedUI(ripsContext);
        nestedRipsUI.linkToParent(smartAssistantCombinedUI);
        nestedRipsUI.getRipsContext().bindInternal(smartAssistantCombinedUI, R.id.ymj, SmartAssistantCombinedUI.class, SmartAssistantCombinedLogic.class, C1713180uZd.class);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LJ(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SingleTypingUI singleTypingUI = new SingleTypingUI(ripsContext);
        nestedRipsUI.linkToParent(singleTypingUI);
        int iGenerateViewId = View.generateViewId();
        nestedRipsUI.getRipsContext().LJFF(new C1720940um9(nestedRipsUI, iGenerateViewId), singleTypingUI, SingleTypingUI.class, SingleTypingLogic.class, C1720090ukm.class);
        Map<Integer, List<C1720900um5>> slotMap = nestedRipsUI.getSlotMap();
        Integer numValueOf = Integer.valueOf(R.id.dgy);
        List<C1720900um5> arrayList = slotMap.get(numValueOf);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            slotMap.put(numValueOf, arrayList);
        }
        arrayList.add(new C1720900um5(singleTypingUI, iGenerateViewId));
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LJII(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SingleChatTitleUI singleChatTitleUI = new SingleChatTitleUI(ripsContext);
        nestedRipsUI.linkToParent(singleChatTitleUI);
        int iGenerateViewId = View.generateViewId();
        nestedRipsUI.getRipsContext().LJFF(new C1720940um9(nestedRipsUI, iGenerateViewId), singleChatTitleUI, SingleChatTitleUI.class, ChatTitleLogical.class, C1720970umC.class);
        Map<Integer, List<C1720900um5>> slotMap = nestedRipsUI.getSlotMap();
        Integer numValueOf = Integer.valueOf(R.id.dgy);
        List<C1720900um5> arrayList = slotMap.get(numValueOf);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            slotMap.put(numValueOf, arrayList);
        }
        arrayList.add(new C1720900um5(singleChatTitleUI, iGenerateViewId));
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LJIIIIZZ(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SingleChatCallUI singleChatCallUI = new SingleChatCallUI(ripsContext);
        nestedRipsUI.linkToParent(singleChatCallUI);
        int iGenerateViewId = View.generateViewId();
        nestedRipsUI.getRipsContext().LJFF(new C1720940um9(nestedRipsUI, iGenerateViewId), singleChatCallUI, SingleChatCallUI.class, ChatCallLogical.class, C1708080uRP.class);
        Map<Integer, List<C1720900um5>> slotMap = nestedRipsUI.getSlotMap();
        Integer numValueOf = Integer.valueOf(R.id.jpg);
        List<C1720900um5> arrayList = slotMap.get(numValueOf);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            slotMap.put(numValueOf, arrayList);
        }
        arrayList.add(new C1720900um5(singleChatCallUI, iGenerateViewId));
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LJIIL(IdleTipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SingleActionBarUI singleActionBarUI = new SingleActionBarUI(ripsContext, displayTiming);
        nestedRipsUI.linkToParent(singleActionBarUI);
        nestedRipsUI.getRipsContext().bindInternal(singleActionBarUI, R.id.sw, SingleActionBarUI.class, ActionBarLogic.class, C1720120ukp.class);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomSingleDelegate
    public final void LIZJ(Context context, SessionInfo sessionInfo, String uid, String secUid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        ChatRoomApiUtil.LIZ.getSmartAssistantSuggestMsg(secUid).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS115S1200000_34(context, sessionInfo, uid, 6), 72), new AConsumerS121S0100000_34(new ALambdaS888S0100000_4(context, 272), 72));
    }
}
