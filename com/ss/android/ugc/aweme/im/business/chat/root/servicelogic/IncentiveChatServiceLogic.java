package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C037M;
import X.C0K13;
import X.C1736990vC2;
import X.C1754270vdu;
import X.C1855070yGU;
import X.C1855830yHi;
import X.C1855860yHl;
import X.C1855870yHm;
import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.IP2PMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.IncentiveChatServiceLogic;
import com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatFakeWriteSetting;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatP2PPushExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class IncentiveChatServiceLogic extends RipsServiceLogic {
    public static final C1855860yHl g;
    public static final /* synthetic */ KProperty<Object>[] h;
    public final SessionInfo c;
    public final ReadOnlyProperty d;
    public final MutableLiveData<C1855870yHm> e;
    public final MutableLiveData<C1855830yHi> f;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(IncentiveChatServiceLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
        g = new C1855860yHl();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        boolean z;
        super.onCreate();
        if (!C1754270vdu.LIZ().getProxy().imDiskCacheOptEnable()) {
            C1736990vC2 c1736990vC2 = CommonResourceManager.LIZ;
            CommonResourceManager.LIZIZ("激励聊天全屏动画", CommonResourceManager.SceneFrom.SCENE_STRATEGY.getValue(), null);
        }
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        c1855070yGU.LJIIIIZZ().LJIJJ("IncentiveChatServiceLogic_onCreate", false, null);
        if (Intrinsics.areEqual(((C037M) IncentiveChatFakeWriteSetting.LIZIZ.getValue()).LIZ(), Boolean.TRUE)) {
            ((ListLogicApi) this.d.getValue(this, h[0])).registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0up5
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
                public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z2) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onUpdateMessage(List list) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void queryMessage(List list, String str) {
                }

                @Override // X.InterfaceC1714660uc1
                public final void newMessageArrive(List<Message> list, int i) {
                    if (!this.a.c.getIncentiveMark() && list != null) {
                        IncentiveChatServiceLogic incentiveChatServiceLogic = this.a;
                        for (Message message : list) {
                            if (message.getMsgType() == 138) {
                                incentiveChatServiceLogic.c.setIncentiveMark(true);
                            } else if (message.getMsgType() == 110 && CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{110191, 110192}).contains(Integer.valueOf(C1731290v2q.LIZJ(message)))) {
                                incentiveChatServiceLogic.c.setIncentiveMark(true);
                            }
                        }
                    }
                }
            }, false);
        }
        c1855070yGU.LJI().LJJIIJ(this.c.getConversationId(), this.c.isGroupChat()).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K13(new ALambdaS920S0100000_36(this, 134)));
        boolean z2 = true;
        c1855070yGU.LJI().LJFF(this.c.getConversationId(), this.c.isGroupChat(), true).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K13(new ALambdaS920S0100000_36(this, 135)));
        c1855070yGU.LJI().LJJIIZI(this.c.isGroupChat()).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K13(new ALambdaS918S0100000_34(this, 668)));
        if (this.c.isSingleChat()) {
            c1855070yGU.LJI().LJIIJJI(this.c.getConversationId()).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K13(new ALambdaS918S0100000_34(this, 669)));
        }
        Lazy lazy = IncentiveChatP2PPushExp.LIZ;
        if ((((Number) lazy.getValue()).intValue() & 1) == 1 && this.c.isSingleChat()) {
            z = true;
        } else {
            z = false;
        }
        if ((((Number) lazy.getValue()).intValue() & 2) != 2 || !this.c.isGroupChat()) {
            z2 = false;
        }
        if (z || z2) {
            ((ListLogicApi) this.d.getValue(this, h[0])).getMessageModel().LJIJJLI(new IP2PMessageObserver() { // from class: X.0v1A
                @Override // com.bytedance.im.core.model.IP2PMessageObserver
                public final int supportP2PMsgType() {
                    return MessageType.MESSAGE_TYPE_PUSH_INCENTIVE_CHAT_PROGRESS_DATA.getValue();
                }

                @Override // com.bytedance.im.core.model.IP2PMessageObserver
                public final void onGetP2PMessage(int i, int i2, Message message) {
                    if (message == null || !Intrinsics.areEqual(this.a.c.getConversationId(), message.getConversationId())) {
                        return;
                    }
                    C1855070yGU.LIZIZ.LJIIIIZZ().LJIIIIZZ(message);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.e = new MutableLiveData<>(null);
        this.f = new MutableLiveData<>(null);
    }

    public static void LJIILLIIL(C1855830yHi c1855830yHi) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveChatServiceLogic relationUpdate: relationId=");
        sb.append(c1855830yHi.LIZIZ);
        sb.append(", relationStatus=");
        sb.append(c1855830yHi.LIZ);
        sb.append(", selfNoQuote=");
        sb.append(c1855830yHi.LJ);
        sb.append(", otherNoQuote=");
        sb.append(c1855830yHi.LJFF);
        sb.append(", groupNoQuota=");
        sb.append(c1855830yHi.LJII);
        IMLog.i(StringBuilderCache.release(sb));
    }
}
