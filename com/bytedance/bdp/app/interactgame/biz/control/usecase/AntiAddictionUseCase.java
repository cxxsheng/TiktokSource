package com.bytedance.bdp.app.interactgame.biz.control.usecase;

import X.C480540Im9;
import X.C480610ImG;
import X.HandlerC480590ImE;
import X.InterfaceC480730ImS;
import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.control.InteractControlViewManager;
import com.bytedance.bdp.app.interactgame.biz.control.usecase.AntiAddictionUseCase;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AntiAddictionUseCase {
    public final BdpAppContext LIZ;
    public final InterfaceC480730ImS LIZIZ;
    public final InteractControlViewManager LIZJ;
    public final HandlerC480590ImE LIZLLL;

    public static final class AntiAddictionRequestCallback implements RequestCallback<C480540Im9> {
        public final WeakReference<AntiAddictionUseCase> LIZ;

        public AntiAddictionRequestCallback(AntiAddictionUseCase instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            this.LIZ = new WeakReference<>(instance);
        }

        @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
        public final void onResult(NetResult<C480540Im9> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            AntiAddictionUseCase antiAddictionUseCase = this.LIZ.get();
            if (antiAddictionUseCase == null) {
                return;
            }
            C480540Im9 c480540Im9 = result.data;
            if (c480540Im9 != null) {
                Intrinsics.checkNotNull(c480540Im9);
                JSONObject jSONObject = c480540Im9.LIZ;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                C480610ImG c480610ImG = new C480610ImG(jSONObject);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request anti-addiction info success, info=");
                sb.append(c480610ImG);
                BdpLogger.i("InteractControlAntiAddiction", StringBuilderCache.release(sb));
                if (c480610ImG.LIZ) {
                    Chain<Object> chainCreate = Chain.Companion.create();
                    chainCreate.runOnMain();
                    chainCreate.map(new ALambdaS948S0100000_11(antiAddictionUseCase, 8)).start();
                    return;
                } else {
                    BdpLogger.i("InteractControlAntiAddiction", "start poll");
                    QmiHandler.removeMessages2(antiAddictionUseCase.LIZLLL, 1);
                    antiAddictionUseCase.LIZLLL.sendEmptyMessageDelayed(1, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                    return;
                }
            }
            ErrorInfo errorInfo = result.errInfo;
            BdpLogger.i("InteractControlAntiAddiction", "request anti-addiction info fail", ", errCode=", Integer.valueOf(result.errInfo.errCode), ", msg=", errorInfo.msg, ", tr=", errorInfo.tr);
            BdpLogger.i("InteractControlAntiAddiction", "start poll");
            QmiHandler.removeMessages2(antiAddictionUseCase.LIZLLL, 1);
            antiAddictionUseCase.LIZLLL.sendEmptyMessageDelayed(1, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        }
    }

    public AntiAddictionUseCase(BdpAppContext appContext, InterfaceC480730ImS controlManager, InteractControlViewManager viewManager) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(controlManager, "controlManager");
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        this.LIZ = appContext;
        this.LIZIZ = controlManager;
        this.LIZJ = viewManager;
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.0ImE
            public final WeakReference<AntiAddictionUseCase> r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                Intrinsics.checkNotNullParameter(this, "instance");
                this.r = new WeakReference<>(this);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    AntiAddictionUseCase antiAddictionUseCase = this.r.get();
                    if (antiAddictionUseCase != null && msg.what == 1) {
                        Chain<Object> chainCreate = Chain.Companion.create();
                        chainCreate.runOnIO();
                        chainCreate.map(new ALambdaS948S0100000_11(antiAddictionUseCase, 9)).start();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "AntiAddictionUseCase_<init>_myHandler");
        this.LIZLLL = (HandlerC480590ImE) transmitHandler;
        appContext.addLifeObserver(new ILifecycleObserver() { // from class: X.0ImF
            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public final void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    AntiAddictionUseCase antiAddictionUseCase = this.a;
                    antiAddictionUseCase.getClass();
                    BdpLogger.i("InteractControlAntiAddiction", "remove pending poll msg");
                    QmiHandler.removeCallbacksAndMessages2(antiAddictionUseCase.LIZLLL, null);
                }
            }
        });
    }
}
