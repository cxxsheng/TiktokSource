package com.ss.android.ugc.aweme.bizmodule.common.ai;

import X.C0USI;
import X.C1002310c54;
import X.C1294070jfe;
import X.C13DW;
import X.C13F3;
import X.C20016013Df;
import X.C709802j7;
import X.C979410bU8;
import X.C979420bU9;
import X.InterfaceC20015613Db;
import X.InterfaceC979440bUB;
import bytekn.foundation.logger.Log;
import com.bytedance.aweme.smart_client_api.SmartClientLiteModeConfig;
import com.bytedance.aweme.smart_client_api.SmartClientPluginInitListener;
import com.bytedance.locallife.aweme.groupon.ai.NearbyClientAiBusiness;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.main.smartclient.SmartClientPluginInitHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class NearbyClientAiManager implements InterfaceC979440bUB {
    public static boolean LJ;
    public static final NearbyClientAiManager LIZ = new NearbyClientAiManager();
    public static final Map<String, NearbyClientAiMsgHandler> LIZIZ = new LinkedHashMap();
    public static long LIZJ = -1;
    public static long LIZLLL = -1;
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(BalanceExecutionNormalLow.ID));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(159));
    public static final List<NearbyClientAiBusiness> LJII = CollectionsKt__CollectionsJVMKt.listOf(NearbyClientAiBusiness.FEED_BUTTON);

    @Override // X.InterfaceC979440bUB
    public final boolean hasInit() {
        return LJ;
    }

    @Override // X.InterfaceC979440bUB
    public final boolean LJFF() {
        return HostSetupWatcher.INSTANCE.isHostSetup();
    }

    public static IPitayaCore LJII() {
        return (IPitayaCore) LJFF.getValue();
    }

    @Override // X.InterfaceC979440bUB
    public final C13DW getFeatureCenter() {
        return (C13DW) LJI.getValue();
    }

    @Override // X.InterfaceC979440bUB
    public final void LIZIZ(NearbyClientAiBusiness business) {
        Intrinsics.checkNotNullParameter(business, "business");
        LJII().removeMessageHandler(business.getBusinessName());
    }

    @Override // X.InterfaceC979440bUB
    public final void LJI(final NearbyClientAiBusiness business) {
        Intrinsics.checkNotNullParameter(business, "business");
        LJII().downloadPackage(business.getBusinessName(), new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.bizmodule.common.ai.NearbyClientAiManager$preDownloadPackage$1
            @Override // com.bytedance.pitaya.api.PTYPackageCallback
            public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
                NearbyClientAiBusiness business2 = business;
                Intrinsics.checkNotNullParameter(business2, "business");
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mobDownloadResult...businessName = ");
                sb.append(business2.getBusinessName());
                log.d("AiMobUtil", StringBuilderCache.release(sb));
                Map<String, String> mapBuilder = C20016013Df.LIZ(business2, z, pTYError, pTYPackageInfo).builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("nearby_client_ai_package_download_result", mapBuilder);
            }
        });
    }

    @Override // X.InterfaceC979440bUB
    public final void LIZLLL(final C979410bU8 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        SmartClientPluginInitHelper.INSTANCE.loadPlugin(new SmartClientLiteModeConfig(C1294070jfe.LIZ().LJFF(), C1294070jfe.LIZ().LIZLLL()), false, new SmartClientPluginInitListener() { // from class: X.13Da
            @Override // com.bytedance.aweme.smart_client_api.SmartClientPluginInitListener
            public final void onFailed() {
                callback.onResult(null);
            }

            @Override // com.bytedance.aweme.smart_client_api.SmartClientPluginInitListener
            public final void onSuccess() {
                callback.onResult(new JSONObject());
            }
        });
    }

    @Override // X.InterfaceC979440bUB
    public final void LIZ(NearbyClientAiBusiness business, final C13F3 packageCallback) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(packageCallback, "packageCallback");
        LJII().queryPackage(business.getBusinessName(), new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.bizmodule.common.ai.NearbyClientAiManager$queryPackage$1
            @Override // com.bytedance.pitaya.api.PTYPackageCallback
            public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
                C0USI c0usi;
                InterfaceC20015613Db interfaceC20015613Db = packageCallback;
                NearbyClientAiManager nearbyClientAiManager = NearbyClientAiManager.LIZ;
                if (pTYPackageInfo != null) {
                    c0usi = new C0USI(pTYPackageInfo.getVersion());
                } else {
                    c0usi = null;
                }
                interfaceC20015613Db.LIZ(z, c0usi);
            }
        });
    }

    @Override // X.InterfaceC979440bUB
    public final void LJ(NearbyClientAiBusiness business, final C979420bU9 handler) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(handler, "handler");
        LJII().registerMessageHandler(business.getBusinessName(), new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.bizmodule.common.ai.NearbyClientAiManager$registerMessageHandler$1
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) {
                Intrinsics.checkNotNullParameter(message, "message");
                handler.onMessage(message);
                return null;
            }
        });
    }

    @Override // X.InterfaceC979440bUB
    public final void LIZJ(long j, long j2) {
        if (LJ || !C709802j7.LIZIZ()) {
            return;
        }
        LIZJ = j;
        LIZLLL = j2;
        for (NearbyClientAiBusiness nearbyClientAiBusiness : LJII) {
            NearbyClientAiMsgHandler nearbyClientAiMsgHandler = new NearbyClientAiMsgHandler(nearbyClientAiBusiness);
            LJII().registerMessageHandler(nearbyClientAiBusiness.getBusinessName(), nearbyClientAiMsgHandler);
            LIZIZ.put(nearbyClientAiBusiness.getBusinessName(), nearbyClientAiMsgHandler);
        }
        HostSetupWatcher.INSTANCE.registerHostSetupListener(new HostSetupListener() { // from class: com.ss.android.ugc.aweme.bizmodule.common.ai.NearbyClientAiManager$waitSdkReady$1
            @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
            public void onHostSetup(boolean z) {
                if (z) {
                    NearbyClientAiManager nearbyClientAiManager = NearbyClientAiManager.LIZ;
                    C20016013Df.LIZIZ(NearbyClientAiManager.LIZJ, NearbyClientAiManager.LIZLLL, System.currentTimeMillis());
                    for (final NearbyClientAiBusiness nearbyClientAiBusiness2 : NearbyClientAiBusiness.values()) {
                        NearbyClientAiManager nearbyClientAiManager2 = NearbyClientAiManager.LIZ;
                        NearbyClientAiManager.LJII().queryPackage(nearbyClientAiBusiness2.getBusinessName(), new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.bizmodule.common.ai.NearbyClientAiManager$checkPackageStatus$1$1
                            @Override // com.bytedance.pitaya.api.PTYPackageCallback
                            public void onResult(boolean z2, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
                                NearbyClientAiBusiness business = nearbyClientAiBusiness2;
                                Intrinsics.checkNotNullParameter(business, "business");
                                Log log = Log.INSTANCE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("mobPackageStatus...businessName = ");
                                sb.append(business.getBusinessName());
                                log.d("AiMobUtil", StringBuilderCache.release(sb));
                                Map<String, String> mapBuilder = C20016013Df.LIZ(business, z2, pTYError, pTYPackageInfo).builder();
                                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                                C1002310c54.LIZJ("nearby_client_ai_package_status", mapBuilder);
                                if (!z2) {
                                    NearbyClientAiManager.LIZ.LJI(nearbyClientAiBusiness2);
                                }
                            }
                        });
                    }
                    return;
                }
                NearbyClientAiManager nearbyClientAiManager3 = NearbyClientAiManager.LIZ;
                C20016013Df.LIZIZ(NearbyClientAiManager.LIZJ, NearbyClientAiManager.LIZLLL, -1L);
            }
        });
        LJ = true;
    }
}
