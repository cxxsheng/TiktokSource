package com.ss.android.ugc.aweme.feed.multi_device_resume.network;

import X.C12E9;
import X.C501400Jeh;
import X.InterfaceC1679430thC;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes28.dex */
public final class MultiDeviceResumePostman {
    public static long LIZIZ;
    public static InterfaceC1679430thC LIZJ;
    public static CoroutineScope LJFF;
    public static final MultiDeviceResumePostman LIZ = new MultiDeviceResumePostman();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(304));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(306));

    public final void LIZ() {
        LJ(this, new MultiDeviceResumePostman$queryResumeTask$1(null));
    }

    public final void LIZLLL() {
        LIZIZ = System.currentTimeMillis();
        MultiDeviceResumePostman$startWork$1 multiDeviceResumePostman$startWork$1 = new MultiDeviceResumePostman$startWork$1(this);
        MultiDeviceResumeLongConnClient multiDeviceResumeLongConnClient = (MultiDeviceResumeLongConnClient) LJ.getValue();
        multiDeviceResumeLongConnClient.LIZ = multiDeviceResumePostman$startWork$1;
        WsServiceManager wsServiceManager = WsServiceManager.INSTANCE;
        if (wsServiceManager.getWsMessageService().isConnected()) {
            wsServiceManager.getWsChannelBridgeService().registerDataReceiveListenerForTargetData((PsmIdentifier) multiDeviceResumeLongConnClient.LIZJ.getValue(), (WsDataReceiveListener) multiDeviceResumeLongConnClient.LJ.getValue());
            multiDeviceResumePostman$startWork$1.invoke();
        } else {
            wsServiceManager.getWsMessageService().connectMessageWS("MDRLongConnClient");
            wsServiceManager.getWsChannelBridgeService().registerConnectStateListener((C12E9) multiDeviceResumeLongConnClient.LIZLLL.getValue());
        }
    }

    public static void LJ(MultiDeviceResumePostman multiDeviceResumePostman, Function2 block) {
        CoroutineDispatcher context = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        CoroutineStart start = CoroutineStart.DEFAULT;
        multiDeviceResumePostman.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(block, "block");
        CoroutineScope CoroutineScope = LJFF;
        if (CoroutineScope == null) {
            CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C501400Jeh(CoroutineExceptionHandler.Key)));
            LJFF = CoroutineScope;
        }
        BuildersKt.launch(CoroutineScope, context, start, block);
    }

    public final void LIZIZ(Aweme aweme, long j, int i, String str, int i2, Integer num) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJ(this, new MultiDeviceResumePostman$recordResumeTask$1(aweme, j, i, i2, num, str, null));
    }
}
