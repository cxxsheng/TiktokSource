package com.ss.android.ugc.aweme.compliance.protection.teenmode;

import X.C0IPO;
import X.C0WXH;
import X.C858660XfZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes22.dex */
public final class TeenFrontierManager implements WsDataReceiveListener {
    public static final TeenFrontierManager a = new TeenFrontierManager();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(188));
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static boolean d;

    public final void LIZIZ() {
        AtomicBoolean atomicBoolean = c;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        ALog.i((String) b.getValue(), "register frontier service");
        WsServiceManager.INSTANCE.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(new PsmIdentifier(33554643, 1), this);
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
    public final void onReceiveMsg(WsDataHolder data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        if (ComplianceManager.LJIIJ()) {
            try {
                byte[] payload = data.getWsChannelMsg().getPayload();
                Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
                if (Intrinsics.areEqual(((C0IPO) C0WXH.LIZ(new String(payload, Charsets.UTF_8), C0IPO.class)).LIZ(), TeaAgent.getServerDeviceId())) {
                    return;
                }
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.tee51", "orec1ms", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            }
        }
        if (d) {
            ALog.i((String) b.getValue(), "ignore msg when logout");
            return;
        }
        ALog.i((String) b.getValue(), "receive frontier data: " + data);
        ThreadUtils.LIZJ(1000L, new Runnable() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenFrontierManager.onReceiveMsg.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TeenFrontierManager teenFrontierManager = TeenFrontierManager.a;
                ALog.i((String) TeenFrontierManager.b.getValue(), "request compliance settings delay 1000ms");
                ComplianceManager complianceManager2 = ComplianceManager.LIZ;
                ComplianceManager.LIZ(new C858660XfZ(TokenEnum.REGET_SETTINGS_WHEN_RECEIVE_SERVER_STATUS_CHANGE).LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenFrontierManager.onReceiveMsg.1.1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                });
            }
        });
    }

    public final void LIZ(String from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        String str = (String) b.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set ignore msg when logout, is logout: ");
        sb.append(z);
        sb.append(", from: ");
        sb.append(from);
        ALog.i(str, StringBuilderCache.release(sb));
        d = z;
    }
}
