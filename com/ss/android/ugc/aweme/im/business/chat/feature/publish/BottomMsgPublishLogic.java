package com.ss.android.ugc.aweme.im.business.chat.feature.publish;

import X.C1709390uTW;
import X.C1709900uUL;
import X.C1709910uUM;
import X.C1838840xqJ;
import X.C2275108p0;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.group.impl.service.sub.GroupMsgPublishServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class BottomMsgPublishLogic extends NestedRipsLogic<C1709900uUL> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final C1709390uTW actionParam;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final SessionInfo sessionInfo;

    public final C1709390uTW getActionParam() {
        return this.actionParam;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final ChatRoomStateServiceLogic getChatRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BottomMsgPublishLogic.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BottomMsgPublishLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = getChatRoomStateServiceLogic();
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(new AObjectS171S0100000_34(this, 46));
        }
        getListLogicApi().getSelectedData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2275108p0(new ALambdaS918S0100000_34(this, 390)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onClickPublish() {
        List<Message> listEmptyList;
        String str;
        C1709900uUL c1709900uUL = (C1709900uUL) getState();
        if (c1709900uUL == null || (listEmptyList = c1709900uUL.b) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (this.sessionInfo.isSingleChat()) {
            SessionInfo sessionInfo = this.sessionInfo;
            C1709910uUM.LIZLLL(sessionInfo.getConversationId(), listEmptyList, sessionInfo);
            return;
        }
        C1838840xqJ.LIZIZ.LJI().jg();
        GroupMsgPublishServiceImpl groupMsgPublishServiceImpl = GroupMsgPublishServiceImpl.LIZ;
        SessionInfo sessionInfo2 = this.sessionInfo;
        if (sessionInfo2.getLoadingByHalfScreen()) {
            str = "chat_half";
        } else {
            str = "chat";
        }
        groupMsgPublishServiceImpl.LIZIZ(sessionInfo2, listEmptyList, str, MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomMsgPublishLogic(InjectionAware injectionAware) {
        this(injectionAware, null);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomMsgPublishLogic(InjectionAware injectionAware, C1709390uTW c1709390uTW) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.actionParam = c1709390uTW;
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.listLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
