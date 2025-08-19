package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh;

import X.C558860LpB;
import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.GreetingEmojiServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class GreetingEmojiServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final TransmitHandler c;
    public final ReadOnlyProperty d;
    public final SessionInfo e;
    public final String f;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GreetingEmojiServiceLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((ListLogicApi) this.d.getValue(this, g[0])).registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0MQ0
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

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                if (list == null) {
                    return;
                }
                for (Message message : list) {
                    String str = this.a.f;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("msg.id = ");
                    sb.append(message.getMsgId());
                    sb.append(", msg.type = ");
                    sb.append(message.getMsgType());
                    IMLog.LIZIZ(str, StringBuilderCache.release(sb));
                    if (message.getMsgType() != 1 && message.getMsgType() != 1006 && !message.isRecalled() && !message.isDeleted() && !CommonExtKt.LJJJLL(message) && !C1731290v2q.LJIIL(message) && message.isSelf()) {
                        final GreetingEmojiServiceLogic greetingEmojiServiceLogic = this.a;
                        greetingEmojiServiceLogic.c.post(new Runnable() { // from class: X.0MQ1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                EventBusWrapper.post(new C0MQ2(greetingEmojiServiceLogic.e));
                            }
                        });
                        return;
                    }
                }
            }
        }, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GreetingEmojiServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "GreetingEmojiServiceLogic_<init>_mMainHandler");
        this.c = transmitHandler;
        this.d = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.e = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.f = "GreetingEmojiServiceLogic";
    }
}
