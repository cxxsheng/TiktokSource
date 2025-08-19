package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C1497305mq;
import X.C1864820yWD;
import X.C1864870yWI;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMessageTabShowLoadingSetting;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.SessionNetWorkUnConnectedApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class NetworkDisConnectedLogic extends PriorityLogic<C1864820yWD> implements SessionNetWorkUnConnectedApi {
    public static final C1864870yWI Companion = new Object() { // from class: X.0yWI
    };
    public final NetworkDisConnectedLogic$handler$1 handler;

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        hide();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        show();
    }

    public final void hide() {
        if (QmiHandler.hasMessages2(this.handler, 1006)) {
            IMLog2.LJIIJ(IMModuleTag.NETWORK_LOADING_MSG_TAB, "has disconnected msg remove", null);
            QmiHandler.removeMessages2(this.handler, 1006);
        }
        setState(AFLambdaS394S0000000_36.get$arr$(124));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void show() {
        C1864820yWD c1864820yWD = (C1864820yWD) getState();
        if ((c1864820yWD != null && c1864820yWD.a) || QmiHandler.hasMessages2(this.handler, 1006)) {
            return;
        }
        Message messageObtainMessage = obtainMessage(1006);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        sendMessageDelayed(messageObtainMessage, ((C1497305mq) ImMessageTabShowLoadingSetting.LIZIZ.getValue()).LIZ());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.SessionNetWorkUnConnectedApi
    public void onNetWorkStatusChange(boolean z) {
        if (z) {
            requestToHide();
        } else {
            requestToShow();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkDisConnectedLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.NetworkDisConnectedLogic$handler$1
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 1006) {
                        this.r.setState(AFLambdaS394S0000000_36.get$arr$(123));
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "NetworkDisConnectedLogic_<init>_handler");
        this.handler = (NetworkDisConnectedLogic$handler$1) transmitHandler;
    }
}
