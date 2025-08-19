package com.ss.android.ugc.aweme.im.format.chatroom.single.logic;

import X.C1709040uSx;
import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatDisturbStreamLogic extends RipsServiceLogic implements InterfaceC1714660uc1 {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ReadOnlyProperty c;
    public final SessionInfo d;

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
    public final /* synthetic */ void onSendMessage(Message message) {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onUpdateMessage(List list) {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void queryMessage(List list, String str) {
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatDisturbStreamLogic.class, "chatListLogic", "getChatListLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((ListLogicApi) this.c.getValue(this, e[0])).registerMessageListener(this, false);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        ((ListLogicApi) this.c.getValue(this, e[0])).unregisterMessageListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatDisturbStreamLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.d = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    @Override // X.InterfaceC1714660uc1
    public final void newMessageArrive(List<Message> list, int i) {
        Message message;
        if (list != null && (message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && !C1709040uSx.LIZLLL(message) && !message.isSelf()) {
            List<String> list2 = StreamRepository.LIZLLL;
            StreamRepository.LIZIZ(0, this.d.getConversationId(), null);
        }
    }
}
