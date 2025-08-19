package com.bytedance.android.shopping.yata.frontier;

import X.C362120E1n;
import X.C363050E5c;
import X.C363130E5k;
import android.content.Context;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.common.utils.YataThreadExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.ChannelInfo;
import com.bytedance.common.wschannel.WsChannel;
import com.bytedance.common.wschannel.WsChannelSdk2;
import com.bytedance.common.wschannel.app.OnMessageReceiveListener;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Completable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class YataFrontierManager {
    public static final Map<String, YataFrontierManager> LJ = new LinkedHashMap();
    public final C362120E1n LIZ;
    public final Lazy LIZIZ;
    public volatile WsChannel LIZJ;
    public volatile ConnectionState LIZLLL;

    public final void LIZ() {
        if (this.LIZLLL != ConnectionState.CONNECTING && this.LIZLLL != ConnectionState.CONNECTED) {
            Disposable disposableSubscribe = Completable.fromAction(new Action() { // from class: com.bytedance.android.shopping.yata.frontier.YataFrontierManager$createConnectAction$1
                @Override // io.reactivex.functions.Action
                public final void run() {
                    Integer intOrNull;
                    ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                    String appVersion = eCAppInfoService.getAppVersion();
                    if (appVersion != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(appVersion)) != null) {
                        int iIntValue = intOrNull.intValue();
                        Context applicationContext = eCAppInfoService.getApplicationContext();
                        if (applicationContext == null) {
                            return;
                        }
                        HashMap map = new HashMap();
                        map.put("ttnet_ignore_offline", ProfileManager.VERSION);
                        String sessionKey = eCAppInfoService.getSessionKey();
                        if (sessionKey == null) {
                            sessionKey = "";
                        }
                        map.put("sid", sessionKey);
                        this.a.LIZIZ(ConnectionState.CONNECTING);
                        ChannelInfo.Builder builderCreate = ChannelInfo.Builder.create(this.a.LIZ.LIZLLL);
                        builderCreate.setAid(this.a.LIZ.LIZ);
                        builderCreate.setAppKey(this.a.LIZ.LIZIZ);
                        builderCreate.setFPID(this.a.LIZ.LIZJ);
                        builderCreate.setAppVersion(iIntValue);
                        builderCreate.setDeviceId(eCAppInfoService.getServerDeviceId());
                        builderCreate.setInstallId(eCAppInfoService.getInstallId());
                        builderCreate.urls(CollectionsKt__CollectionsJVMKt.listOf("wss://frontier.snssdk.com/ws/v2"));
                        builderCreate.extras(map);
                        ChannelInfo channelInfoBuilder = builderCreate.builder();
                        final YataFrontierManager yataFrontierManager = this.a;
                        yataFrontierManager.LIZJ = WsChannelSdk2.registerChannel(applicationContext, channelInfoBuilder, new OnMessageReceiveListener() { // from class: com.bytedance.android.shopping.yata.frontier.YataFrontierManager$createConnectAction$1$run$1
                            @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
                            public final void onReceiveMsg(WsChannelMsg wsChannelMsg) {
                                Object objCreateFailure;
                                Object objCreateFailure2;
                                DownLinkData downLinkDataLIZ;
                                IDebugShoppingService iDebugShoppingServiceDebugShopping;
                                if (wsChannelMsg != null && wsChannelMsg.getChannelId() == yataFrontierManager.LIZ.LIZLLL) {
                                    try {
                                        byte[] payload = wsChannelMsg.getPayload();
                                        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
                                        objCreateFailure = new String(payload, Charsets.UTF_8);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.sh.y.fro.YataFrontierManager$createConnectAction$1$run$1", "orec1ms", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    Object obj = null;
                                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                                        objCreateFailure = null;
                                    }
                                    String str = (String) objCreateFailure;
                                    if (str == null) {
                                        return;
                                    }
                                    IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
                                    if (eCLocalService != null && (iDebugShoppingServiceDebugShopping = eCLocalService.debugShopping()) != null) {
                                        iDebugShoppingServiceDebugShopping.LIZIZ();
                                    }
                                    try {
                                        objCreateFailure2 = (C363050E5c) C363130E5k.LIZ().fromJson(str, C363050E5c.class);
                                        Result.m1866constructorimpl(objCreateFailure2);
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.b.a.sh.y.fro.YataFrontierManager$createConnectAction$1$run$1", "orec1ms", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure2 = ResultKt.createFailure(th2);
                                        Result.m1866constructorimpl(objCreateFailure2);
                                    }
                                    if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                                        obj = objCreateFailure2;
                                    }
                                    C363050E5c c363050E5c = (C363050E5c) obj;
                                    if (c363050E5c != null && (downLinkDataLIZ = c363050E5c.LIZ()) != null) {
                                        YataThreadExtKt.LIZJ(new ALambdaS281S0300000_7(yataFrontierManager, downLinkDataLIZ, wsChannelMsg, 74));
                                        return;
                                    }
                                    return;
                                }
                                YaTaLog.INSTANCE.d("YataFrontierManager", AFLambdaS346S0000000_48.get$arr$(9));
                            }

                            @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
                            public void onReceiveConnectEvent(ConnectEvent connectEvent, JSONObject jSONObject) {
                                if (connectEvent == null) {
                                    return;
                                }
                                if (connectEvent.mChannelId != yataFrontierManager.LIZ.LIZLLL) {
                                    YaTaLog.INSTANCE.d("YataFrontierManager", AFLambdaS346S0000000_48.get$arr$(8));
                                } else {
                                    YaTaLog.INSTANCE.d("YataFrontierManager", new ALambdaS841S0100000_10(connectEvent, 13));
                                    yataFrontierManager.LIZIZ(connectEvent.connectionState);
                                }
                            }
                        });
                    }
                }
            }).subscribe();
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            DisposableScopeKt.globalScope(disposableSubscribe);
            return;
        }
        YaTaLog.INSTANCE.d("YataFrontierManager", new ALambdaS879S0100000_48(this, 11));
    }

    public YataFrontierManager(C362120E1n wsInfo) {
        Intrinsics.checkNotNullParameter(wsInfo, "wsInfo");
        this.LIZ = wsInfo;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(10));
    }

    public final void LIZIZ(ConnectionState connectionState) {
        IDebugShoppingService iDebugShoppingServiceDebugShopping;
        IDebugShoppingService iDebugShoppingServiceDebugShopping2;
        if (connectionState == ConnectionState.CONNECTED) {
            IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
            if (eCLocalService != null && (iDebugShoppingServiceDebugShopping2 = eCLocalService.debugShopping()) != null) {
                iDebugShoppingServiceDebugShopping2.LIZIZ();
            }
        } else {
            IECLocalService eCLocalService2 = ECLocalService.INSTANCE.getInstance();
            if (eCLocalService2 != null && (iDebugShoppingServiceDebugShopping = eCLocalService2.debugShopping()) != null) {
                iDebugShoppingServiceDebugShopping.LIZIZ();
            }
        }
        this.LIZLLL = connectionState;
    }
}
