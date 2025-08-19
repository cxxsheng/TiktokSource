package com.ss.android.ugc.aweme.im.format.rips.publish;

import X.C1709410uTY;
import X.C1709620uTt;
import X.C1745390vPa;
import X.C2275308p2;
import Y.AObjectS171S0100000_34;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import com.xiaomi.camera.sdk.BuildConfig;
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
public final class FormatBottomMsgPublishLogic extends NestedRipsLogic<C1709410uTY> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final C1709620uTt actionParam;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final SessionInfo sessionInfo;

    public final C1709620uTt getActionParam() {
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
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatBottomMsgPublishLogic.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatBottomMsgPublishLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = getChatRoomStateServiceLogic();
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(new AObjectS171S0100000_34(this, BuildConfig.VERSION_CODE));
        }
        getListLogicApi().getSelectedData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2275308p2(new ALambdaS918S0100000_34(this, 733)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormatBottomMsgPublishLogic(InjectionAware injectionAware) {
        this(injectionAware, null);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void clickBtn(View view) {
        List<Message> listEmptyList;
        Intrinsics.checkNotNullParameter(view, "view");
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = getChatRoomStateServiceLogic();
        if (chatRoomStateServiceLogic != null && Intrinsics.areEqual(chatRoomStateServiceLogic.f.getValue(), "long_click_panel") && Intrinsics.areEqual(chatRoomStateServiceLogic.e.getValue(), "multi_select")) {
            chatRoomStateServiceLogic.d.getValue();
            ChatRoomState chatRoomState = ChatRoomState.NORMAL;
        }
        List<Integer> list = C1745390vPa.LIZ;
        SessionInfo sessionInfo = this.sessionInfo;
        C1709410uTY c1709410uTY = (C1709410uTY) getState();
        if (c1709410uTY == null || (listEmptyList = c1709410uTY.b) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C1745390vPa.LIZIZ(null, sessionInfo, listEmptyList, this.sessionInfo.getPreviousPage(), "bottom_tool_bar", MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatBottomMsgPublishLogic(InjectionAware injectionAware, C1709620uTt c1709620uTt) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.actionParam = c1709620uTt;
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.listLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
