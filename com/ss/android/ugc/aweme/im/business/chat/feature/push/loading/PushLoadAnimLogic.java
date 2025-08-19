package com.ss.android.ugc.aweme.im.business.chat.feature.push.loading;

import X.C1750410vXg;
import X.C1750420vXh;
import X.HandlerC1750390vXe;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class PushLoadAnimLogic extends PriorityLogic<C1750410vXg> implements PushLoadingApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1750420vXh Companion;
    public final ReadOnlyProperty businessTopBarApi$delegate;
    public final HandlerC1750390vXe handler;
    public final ReadOnlyProperty listApi$delegate;
    public final boolean needNotifyDrawTopBarWhenHide;

    private final ChatStickTopBarApi getBusinessTopBarApi() {
        return (ChatStickTopBarApi) this.businessTopBarApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final ListLogicApi getListApi() {
        return (ListLogicApi) this.listApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.push.loading.PushLoadingApi
    public void hideLoading() {
        IMLog2.LJIIJ(IMModuleTag.NETWORK_LOADING_CHAT_ROOM, "hideLoading", null);
        post(new Runnable() { // from class: X.0vXf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMLog2.LJIIJ(IMModuleTag.NETWORK_LOADING_CHAT_ROOM, "request hide", null);
                this.a.requestToHide();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        requestToShow();
        HandlerC1750390vXe handlerC1750390vXe = this.handler;
        handlerC1750390vXe.sendMessageDelayed(Message.obtain(handlerC1750390vXe, 1001), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0vXh] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PushLoadAnimLogic.class, "businessTopBarApi", "getBusinessTopBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/foundation/chatsticktopbar/ChatStickTopBarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PushLoadAnimLogic.class, "listApi", "getListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0vXh
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        C1750410vXg c1750410vXg = (C1750410vXg) getState();
        if (c1750410vXg != null && !c1750410vXg.b) {
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.NETWORK_LOADING_CHAT_ROOM, "performHide", null);
        setState(AFLambdaS392S0000000_34.get$arr$(99));
        ListLogicApi listApi = getListApi();
        if (listApi != null) {
            listApi.scrollToBottom("hidePushLoading", true, null, -1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        C1750410vXg c1750410vXg = (C1750410vXg) getState();
        if (c1750410vXg != null && c1750410vXg.b) {
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.NETWORK_LOADING_CHAT_ROOM, "performShow ", null);
        if (QmiHandler.hasMessages2(this.handler, 1001)) {
            QmiHandler.removeMessages2(this.handler, 1001);
        }
        setState(AFLambdaS392S0000000_34.get$arr$(100));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushLoadAnimLogic(InjectionAware injectionAware, boolean z) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.needNotifyDrawTopBarWhenHide = z;
        this.businessTopBarApi$delegate = getInjectionAware().LJIIIZ(this, ChatStickTopBarApi.class, null);
        this.listApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0vXe
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 1001) {
                        IMLog2.LJIIJ(IMModuleTag.NETWORK_LOADING_CHAT_ROOM, "timeout", null);
                        this.r.performHide();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "PushLoadAnimLogic_<init>_handler");
        this.handler = (HandlerC1750390vXe) transmitHandler;
    }
}
