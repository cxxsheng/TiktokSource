package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title;

import X.C1354600lFH;
import X.C1740710vI2;
import X.C1753870vdG;
import X.C1865490yXI;
import X.C20437814rN;
import X.HandlerC1865480yXH;
import X.InterfaceC1865440yXD;
import X.InterfaceC1865560yXP;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMessageTabShowLoadingCodeConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMessageTabShowLoadingExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMessageTabShowLoadingSetting;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.NetworkDependImpl;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.MessageTabNetWorkDelegate;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MessageTabNetWorkDelegate implements InterfaceC1865560yXP {
    public final InterfaceC1865440yXD a;
    public final Lazy b;
    public final Lazy c;
    public final ActivityStack.OnAppBackGroundListener d;
    public C1354600lFH e;
    public C1753870vdG f;
    public final HandlerC1865480yXH g;

    public final void LIZIZ() {
        LJ(0);
        if (ImMessageTabShowLoadingExp.LIZ()) {
            C20437814rN.LJ();
            NetworkDependImpl.LIZ.LIZ(this);
            ActivityStack.removeAppBackGroundListener(this.d);
            ActivityStack.addAppBackGroundListener(this.d);
        }
    }

    public final void LIZJ() {
        if (QmiHandler.hasMessages2(this.g, 1004)) {
            return;
        }
        IMLog2.LIZ(IMModuleTag.NETWORK_LOADING_MSG_TAB, "requestingStatusTimeout start", null);
        C1753870vdG c1753870vdG = this.f;
        if (c1753870vdG != null && c1753870vdG.LIZ) {
            HandlerC1865480yXH handlerC1865480yXH = this.g;
            handlerC1865480yXH.sendMessageDelayed(Message.obtain(handlerC1865480yXH, 1004), 30000L);
        }
    }

    public final void LJII() {
        this.e = null;
        Lazy lazy = RecentLinkAndWsStatusMonitor.LIZ;
        Object listener = this.c.getValue();
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((List) RecentLinkAndWsStatusMonitor.LIZIZ.getValue()).remove(listener);
        if (QmiHandler.hasMessages2(this.g, 1002)) {
            QmiHandler.removeMessages2(this.g, 1002);
        }
    }

    public final void LJFF() {
        Iterator it;
        this.f = null;
        Lazy lazy = RecentLinkAndWsStatusMonitor.LIZ;
        Object listener = this.b.getValue();
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator it2 = RecentLinkAndWsStatusMonitor.LIZ().entrySet().iterator();
        while (it2.hasNext()) {
            List list = (List) ((Map.Entry) it2.next()).getValue();
            if (list != null && (it = list.iterator()) != null) {
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next(), listener)) {
                        it.remove();
                    }
                }
            }
        }
        if (QmiHandler.hasMessages2(this.g, 1004)) {
            QmiHandler.removeMessages2(this.g, 1004);
        }
        if (QmiHandler.hasMessages2(this.g, 1001)) {
            QmiHandler.removeMessages2(this.g, 1001);
        }
    }

    public MessageTabNetWorkDelegate(InterfaceC1865440yXD mListener) {
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.a = mListener;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 653));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 654));
        this.d = new ActivityStack.OnAppBackGroundListener() { // from class: X.0yXF
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                IMLog2.LJIIJ(IMModuleTag.NETWORK_LOADING_MSG_TAB, "onAppBackground", null);
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                IMLog2.LJIIJ(IMModuleTag.NETWORK_LOADING_MSG_TAB, "on onAppForeground", null);
                this.a.LJ(8);
            }
        };
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0yXH
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                C1354600lFH c1354600lFH;
                C1753870vdG c1753870vdG;
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                switch (i) {
                    case 1001:
                        Object obj = msg.obj;
                        if ((obj instanceof C1753870vdG) && (c1753870vdG = (C1753870vdG) obj) != null) {
                            MessageTabNetWorkDelegate messageTabNetWorkDelegate = this.r;
                            messageTabNetWorkDelegate.f = c1753870vdG;
                            messageTabNetWorkDelegate.LIZ(i);
                            break;
                        }
                        break;
                    case 1002:
                        Object obj2 = msg.obj;
                        if ((obj2 instanceof C1354600lFH) && (c1354600lFH = (C1354600lFH) obj2) != null) {
                            MessageTabNetWorkDelegate messageTabNetWorkDelegate2 = this.r;
                            messageTabNetWorkDelegate2.e = c1354600lFH;
                            messageTabNetWorkDelegate2.LIZ(i);
                            break;
                        }
                        break;
                    case 1003:
                        this.r.LIZ(i);
                        break;
                    case 1004:
                        MessageTabNetWorkDelegate messageTabNetWorkDelegate3 = this.r;
                        messageTabNetWorkDelegate3.f = null;
                        messageTabNetWorkDelegate3.LIZ(i);
                        break;
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "MessageTabNetWorkDelegate_<init>_handler");
        this.g = (HandlerC1865480yXH) transmitHandler;
    }

    @Override // X.InterfaceC1865560yXP
    public final void LIZLLL(C1865490yXI stateInfo) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        IMModuleTag iMModuleTag = IMModuleTag.NETWORK_LOADING_MSG_TAB;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stateInfo ");
        sb.append(stateInfo.LIZ);
        sb.append(' ');
        sb.append(stateInfo.LIZIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        post(new Runnable() { // from class: X.0yXE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ(3);
                Message messageObtainMessage = obtainMessage(1003);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                sendMessageDelayed(messageObtainMessage, ((C1497305mq) ImMessageTabShowLoadingSetting.LIZIZ.getValue()).LIZJ());
            }
        });
    }

    public final void LJI(String str) {
        if (ImMessageTabShowLoadingExp.LIZ()) {
            IMModuleTag iMModuleTag = IMModuleTag.NETWORK_LOADING_MSG_TAB;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unRegisterStatusIf from ");
            sb.append(str);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            LJFF();
            LJII();
        }
    }

    public final void LJ(int i) {
        if (ImMessageTabShowLoadingExp.LIZ()) {
            IMModuleTag iMModuleTag = IMModuleTag.NETWORK_LOADING_MSG_TAB;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerStatusListenerIf reason ");
            sb.append(i);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            Lazy lazy = RecentLinkAndWsStatusMonitor.LIZ;
            Function1 listener = (Function1) this.b.getValue();
            Intrinsics.checkNotNullParameter(listener, "listener");
            List arrayList = (List) RecentLinkAndWsStatusMonitor.LIZ().get(Integer.valueOf(i));
            if (arrayList == null) {
                arrayList = new ArrayList();
                RecentLinkAndWsStatusMonitor.LIZ().put(Integer.valueOf(i), arrayList);
            }
            if (!arrayList.contains(listener)) {
                arrayList.add(listener);
            }
            Object obj = ((Map) RecentLinkAndWsStatusMonitor.LIZJ.getValue()).get(Integer.valueOf(i));
            if (obj != null) {
                listener.invoke(obj);
            }
            Function1 listener2 = (Function1) this.c.getValue();
            Intrinsics.checkNotNullParameter(listener2, "listener");
            ((List) RecentLinkAndWsStatusMonitor.LIZIZ.getValue()).add(listener2);
            C1354600lFH c1354600lFH = RecentLinkAndWsStatusMonitor.LIZLLL;
            if (c1354600lFH != null) {
                listener2.invoke(c1354600lFH);
            }
        }
    }

    public final void LIZ(int i) {
        int iDoubleValue;
        Context applicationContext = C1740710vI2.LIZJ().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        boolean zIsNetworkAvailable = NetworkUtils.isNetworkAvailable(applicationContext);
        IMModuleTag iMModuleTag = IMModuleTag.NETWORK_LOADING_MSG_TAB;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mLastWsStateInfo ");
        sb.append(this.e);
        sb.append("  isNetWorkConnected ");
        sb.append(zIsNetworkAvailable);
        sb.append(" from ");
        sb.append(i);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mLastRecentLinkStatusInfo ");
        sb2.append(this.f);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        C1354600lFH c1354600lFH = this.e;
        C1753870vdG c1753870vdG = this.f;
        StringBuilder sb3 = new StringBuilder();
        if (c1753870vdG == null) {
            sb3.append('2');
        } else if (!c1753870vdG.LIZ && !c1753870vdG.LJ) {
            sb3.append('2');
        } else {
            sb3.append('1');
        }
        if (c1354600lFH == null) {
            sb3.append('2');
        } else {
            ConnectionState connectionState = c1354600lFH.LIZ;
            if (connectionState == ConnectionState.CONNECTING) {
                sb3.append('1');
            } else if (connectionState == ConnectionState.CONNECTED) {
                sb3.append('2');
            } else {
                sb3.append('3');
            }
        }
        if (zIsNetworkAvailable) {
            sb3.append('1');
        } else {
            sb3.append('2');
        }
        String string = sb3.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Map<String, Double> map = ImMessageTabShowLoadingCodeConfig.LIZ;
        Double d = (Double) ((Map) ImMessageTabShowLoadingCodeConfig.LIZIZ.getValue()).get(string);
        if (d != null) {
            iDoubleValue = (int) d.doubleValue();
        } else {
            iDoubleValue = 0;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("status code str is ");
        sb4.append(string);
        sb4.append(" code ");
        sb4.append(iDoubleValue);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
        this.a.onStatusChange(iDoubleValue);
        if (iDoubleValue != 3) {
            if (iDoubleValue == 4 && ImMessageTabShowLoadingExp.LIZ()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("unRegisterStatusIf from ");
                sb5.append("message_tab");
                sb5.append(" what ");
                sb5.append(i);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb5), null);
                if (i == 1001 || i == 1004) {
                    LJFF();
                }
                if (i == 1002) {
                    LJII();
                    return;
                }
                return;
            }
            return;
        }
        LJI("dis_connect");
    }
}
