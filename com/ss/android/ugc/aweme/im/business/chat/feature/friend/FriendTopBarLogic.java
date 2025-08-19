package com.ss.android.ugc.aweme.im.business.chat.feature.friend;

import X.C1730130v0y;
import X.C1857860yKz;
import X.C1857870yL0;
import X.C1857880yL1;
import X.C1857900yL3;
import X.C1857910yL4;
import X.C1866710yZG;
import X.C2286108qm;
import X.InterfaceC1851520yAl;
import X.InterfaceC19315710am;
import X.InterfaceC19380510lE;
import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.aweme.im.platform.host.business.friends.wrapper.AddMateActionTypeStub;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.friend.FriendTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomTopBannerServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ConversationTopBannerConf;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS43S0010000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class FriendTopBarLogic extends PriorityLogic<C1857860yKz> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public List<ConversationTopBannerConf> bannerList;
    public final ReadOnlyProperty chatBusinessServiceLogic$delegate;
    public final ReadOnlyProperty chatRoomTopBarServiceLogic$delegate;
    public final SingleSessionInfo currentSessionInfo;
    public boolean hasShowCount;
    public InfoOtherResponse infoOtherResponse;
    public boolean needHide;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        refreshFriendTopBar();
    }

    private final ChatBusinessServiceLogic getChatBusinessServiceLogic() {
        return (ChatBusinessServiceLogic) this.chatBusinessServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final ChatRoomTopBannerServiceLogic getChatRoomTopBarServiceLogic() {
        return (ChatRoomTopBannerServiceLogic) this.chatRoomTopBarServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        postState(AFLambdaS394S0000000_36.get$arr$(48));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        postState(AFLambdaS394S0000000_36.get$arr$(49));
    }

    private final C1857880yL1 getAddMateExtraParamsStub() {
        C1857880yL1 c1857880yL1 = new C1857880yL1();
        c1857880yL1.LIZ = 0;
        c1857880yL1.LIZIZ = this.currentSessionInfo.getConversationId();
        c1857880yL1.LIZJ = "chat";
        c1857880yL1.LIZLLL = "click_chat_tab";
        return c1857880yL1;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FriendTopBarLogic.class, "chatBusinessServiceLogic", "getChatBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FriendTopBarLogic.class, "chatRoomTopBarServiceLogic", "getChatRoomTopBarServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomTopBannerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onBannerShow() {
        String str;
        String uid;
        int i;
        String uid2;
        if (this.hasShowCount) {
            return;
        }
        this.hasShowCount = true;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1857860yKz c1857860yKz = (C1857860yKz) getState();
        if (c1857860yKz != null && c1857860yKz.c) {
            str = "add_pass";
        } else {
            str = "add_friend";
        }
        linkedHashMap.put("status", str);
        IMUser fromUser = this.currentSessionInfo.getFromUser();
        String str2 = "";
        if (fromUser == null || (uid = fromUser.getUid()) == null) {
            uid = "";
        }
        linkedHashMap.put("to_user_id", uid);
        C1866710yZG.LJFF("im_add_friend_btn_show", linkedHashMap);
        InterfaceC1851520yAl friends = PlatformAbility.LIZIZ.getFriends();
        C1857860yKz c1857860yKz2 = (C1857860yKz) getState();
        if (c1857860yKz2 != null && c1857860yKz2.c) {
            i = 30;
        } else {
            i = 28;
        }
        IMUser fromUser2 = this.currentSessionInfo.getFromUser();
        if (fromUser2 != null && (uid2 = fromUser2.getUid()) != null) {
            str2 = uid2;
        }
        friends.LJJJIL(new C1857900yL3(i, CollectionsKt__CollectionsJVMKt.listOf(str2)));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        MutableLiveData<InfoOtherResponse> mutableLiveData;
        MutableLiveData<List<ConversationTopBannerConf>> mutableLiveData2;
        super.onCreate();
        ChatRoomTopBannerServiceLogic chatRoomTopBarServiceLogic = getChatRoomTopBarServiceLogic();
        if (chatRoomTopBarServiceLogic != null && (mutableLiveData2 = chatRoomTopBarServiceLogic.f) != null) {
            mutableLiveData2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2286108qm(new ALambdaS920S0100000_36(this, 113)));
        }
        ChatBusinessServiceLogic chatBusinessServiceLogic = getChatBusinessServiceLogic();
        if (chatBusinessServiceLogic != null && (mutableLiveData = chatBusinessServiceLogic.c) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2286108qm(new ALambdaS920S0100000_36(this, 114)));
        }
    }

    public final void refreshFriendTopBar() {
        C1857910yL4 c1857910yL4LJLJJLL;
        Object next;
        boolean zAreEqual;
        if (this.needHide) {
            requestToHide();
            return;
        }
        InfoOtherResponse infoOtherResponse = this.infoOtherResponse;
        if (infoOtherResponse != null && (c1857910yL4LJLJJLL = infoOtherResponse.LJLJJLL()) != null) {
            Iterator<T> it = this.bannerList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    ConversationTopBannerConf conversationTopBannerConf = (ConversationTopBannerConf) next;
                    String strLIZ = conversationTopBannerConf.LIZ();
                    C1730130v0y c1730130v0y = ChatRoomTopBannerServiceLogic.g;
                    c1730130v0y.getClass();
                    if (Intrinsics.areEqual(strLIZ, ChatRoomTopBannerServiceLogic.i)) {
                        break;
                    }
                    String strLIZ2 = conversationTopBannerConf.LIZ();
                    c1730130v0y.getClass();
                    if (Intrinsics.areEqual(strLIZ2, ChatRoomTopBannerServiceLogic.j)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ConversationTopBannerConf conversationTopBannerConf2 = (ConversationTopBannerConf) next;
            if (conversationTopBannerConf2 != null) {
                String strLIZ3 = conversationTopBannerConf2.LIZ();
                ChatRoomTopBannerServiceLogic.g.getClass();
                boolean zAreEqual2 = Intrinsics.areEqual(strLIZ3, ChatRoomTopBannerServiceLogic.i);
                setState(new ALambdaS43S0010000_36(zAreEqual2, 0));
                if (zAreEqual2) {
                    zAreEqual = Intrinsics.areEqual(c1857910yL4LJLJJLL.LIZ(), Boolean.TRUE);
                } else {
                    zAreEqual = Intrinsics.areEqual(c1857910yL4LJLJJLL.LIZIZ(), Boolean.TRUE);
                }
                if (zAreEqual) {
                    requestToShow();
                    return;
                }
            }
            requestToHide();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendTopBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Object obj = getInjectionAware().get(SessionInfo.class, null);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        this.currentSessionInfo = (SingleSessionInfo) obj;
        this.chatBusinessServiceLogic$delegate = getInjectionAware().LJI(this, ChatBusinessServiceLogic.class, null);
        this.chatRoomTopBarServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomTopBannerServiceLogic.class, null);
        this.bannerList = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void mobClickEvent(String str) {
        String str2;
        String uid;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1857860yKz c1857860yKz = (C1857860yKz) getState();
        if (c1857860yKz != null && c1857860yKz.c) {
            str2 = "add_pass";
        } else {
            str2 = "add_friend";
        }
        linkedHashMap.put("status", str2);
        IMUser fromUser = this.currentSessionInfo.getFromUser();
        if (fromUser == null || (uid = fromUser.getUid()) == null) {
            uid = "";
        }
        linkedHashMap.put("to_user_id", uid);
        linkedHashMap.put("action_type", str);
        C1866710yZG.LJFF("im_add_friend_btn_click", linkedHashMap);
    }

    public final void onClickClose(boolean z) {
        int i;
        String uid;
        this.needHide = true;
        requestToHide();
        mobClickEvent("click_x");
        InterfaceC1851520yAl friends = PlatformAbility.LIZIZ.getFriends();
        if (!z) {
            i = 29;
        } else {
            i = 31;
        }
        IMUser fromUser = this.currentSessionInfo.getFromUser();
        if (fromUser == null || (uid = fromUser.getUid()) == null) {
            uid = "";
        }
        friends.LJJJIL(new C1857900yL3(i, CollectionsKt__CollectionsJVMKt.listOf(uid)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0yL5] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0yL2] */
    public final void onClickBtn(boolean z) {
        String uid;
        mobClickEvent("add_friend");
        IMUser fromUser = this.currentSessionInfo.getFromUser();
        if (fromUser != null && (uid = fromUser.getUid()) != null) {
            PlatformAbility.LIZIZ.getFriends().LJJIIJZLJL(ZoomUtils.LJII((Activity) getInjectionAware().get(Activity.class, null)), getAddMateUserParamsStub(uid, !z), getAddMateExtraParamsStub(), new InterfaceC19380510lE() { // from class: X.0yL5
                @Override // X.InterfaceC19380510lE
                public final void onDialogDismiss() {
                }

                @Override // X.InterfaceC19380510lE
                public final void onDialogShow() {
                }
            }, new InterfaceC19315710am() { // from class: X.0yL2
                @Override // X.InterfaceC19315710am
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC19315710am
                public final void LJJJJJ() {
                }

                @Override // X.InterfaceC19315710am
                public final void LIZ() {
                    FriendTopBarLogic friendTopBarLogic = this.LIZ;
                    friendTopBarLogic.needHide = true;
                    friendTopBarLogic.requestToHide();
                }
            });
        }
    }

    private final C1857870yL0 getAddMateUserParamsStub(String str, boolean z) {
        AddMateActionTypeStub addMateActionTypeStub;
        C1857870yL0 c1857870yL0 = new C1857870yL0(str);
        if (z) {
            addMateActionTypeStub = AddMateActionTypeStub.ADD;
        } else {
            addMateActionTypeStub = AddMateActionTypeStub.PASS;
        }
        c1857870yL0.LIZJ = addMateActionTypeStub;
        IMUser.Companion companion = IMUser.Companion;
        IMUser fromUser = this.currentSessionInfo.getFromUser();
        companion.getClass();
        c1857870yL0.LIZIZ = IMUser.Companion.LIZLLL(fromUser);
        return c1857870yL0;
    }
}
