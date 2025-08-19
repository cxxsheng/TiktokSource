package com.ss.android.ugc.aweme.benchmark;

import X.C1784050wPw;
import X.C1787420wVN;
import X.C1787430wVO;
import X.C1787440wVP;
import X.C1791950wcg;
import X.C1791970wci;
import X.C2267801Dip;
import X.C2267881Dix;
import X.C2267911Dj0;
import X.C2267921Dj1;
import X.C2267971Dj6;
import X.C2267981Dj7;
import X.C2268001Dj9;
import X.InterfaceC1778310wGg;
import X.InterfaceC19515211Gp;
import X.InterfaceC2267871Diw;
import android.content.Context;
import com.GlobalProxyLancet;
import com.benchmark.collection.ByteBenchV2;
import com.benchmark.collection.CollectionSettings;
import com.benchmark.collection.service.ByteBenchProcessInterface;
import com.benchmark.netUtils.BytebenchAPI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.external.AVLegoRequest;
import com.ss.android.ugc.aweme.lego.RequestType;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class BenchmarkInitRequest extends AVLegoRequest {
    @Override // com.ss.android.ugc.aweme.lego.LegoRequest
    public final RequestType type() {
        return RequestType.NORMAL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.lego.LegoRequest
    public final void request(Context context, boolean z) throws JSONException {
        Map<String, String> mapLIZ;
        C2267801Dip c2267801Dip;
        String path;
        String path2;
        InterfaceC1778310wGg interfaceC1778310wGgLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (ABManager.getInstance().getBooleanValue(true, "enable_benchmark", 31744, true)) {
            C1787440wVP c1787440wVP = new C1787440wVP();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = "253cbc0v52933bd400qzbwg0irxc025e2fb";
            }
            c1787440wVP.LIZJ = (String) callScope.getCallResult().value;
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = "00qzdik5vc0073tbgc5n1qxpoi3dqyoc";
            }
            c1787440wVP.LIZLLL = (String) callScope2.getCallResult().value;
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            c1787440wVP.LIZIZ = appContextManager.getAppId();
            if (ABManager.getInstance().getBooleanValue(true, "bytebench_init_callback_optimize", 31744, false)) {
                c1787440wVP.LIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("strategy_callback_optimize", ProfileManager.VERSION));
            }
            if (BenchmarkStrategyFlavorConfig.LIZ() != 0) {
                c1787440wVP.LJ = 1128;
            }
            C1787430wVO c1787430wVO = new C1787430wVO(c1787440wVP);
            Intrinsics.checkNotNull(c1787430wVO);
            C1787420wVN c1787420wVNLIZJ = C1787420wVN.LIZJ();
            if (c1787420wVNLIZJ != null && (interfaceC1778310wGgLIZIZ = c1787420wVNLIZJ.LIZIZ(appContextManager.getAppId())) != null) {
                interfaceC1778310wGgLIZIZ.LJIIL();
                interfaceC1778310wGgLIZIZ.LJFF(c1787430wVO);
            }
            C2267911Dj0 c2267911Dj0 = C2267911Dj0.LIZJ;
            InterfaceC2267871Diw interfaceC2267871DiwLIZ = c2267911Dj0.LIZ();
            C2267971Dj6 c2267971Dj6 = new C2267971Dj6();
            c2267971Dj6.LIZJ = CollectionSettings.REPORT_MODE.APPLOG;
            c2267971Dj6.LIZLLL = true;
            Integer numValueOf = Integer.valueOf(SettingsManager.getInstance().getIntValue("benchmark_running_group", -1));
            if (numValueOf.intValue() > 0) {
                int iIntValue = numValueOf.intValue();
                if (iIntValue <= 0) {
                    c2267971Dj6.LIZ = false;
                } else {
                    c2267971Dj6.LIZ = true;
                    c2267971Dj6.LIZIZ = iIntValue;
                }
            }
            CollectionSettings collectionSettings = new CollectionSettings(c2267971Dj6);
            if (interfaceC2267871DiwLIZ != null) {
                ByteBenchV2 byteBenchV2 = (ByteBenchV2) interfaceC2267871DiwLIZ;
                if (C2268001Dj9.LJIJI.LIZIZ()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C2267921Dj1 c2267921Dj1 = c2267911Dj0.LIZIZ;
                    c2267921Dj1.getClass();
                    C1784050wPw.LIZJ("ByteBench");
                    c2267921Dj1.LIZ = collectionSettings.LIZ;
                    c2267921Dj1.LIZIZ = collectionSettings.LIZIZ;
                    c2267921Dj1.LIZLLL = collectionSettings.LIZJ;
                    c2267921Dj1.LJ = collectionSettings.LIZLLL;
                    byteBenchV2.LIZ = new C2267881Dix(byteBenchV2);
                    c2267911Dj0.LIZIZ.getClass();
                    c2267911Dj0.LIZIZ.LIZJ = C2268001Dj9.LJIJI.LJIILLIIL;
                    synchronized (C2267801Dip.class) {
                        if (C2267801Dip.LJII == null) {
                            C2267801Dip.LJII = new C2267801Dip();
                        }
                        c2267801Dip = C2267801Dip.LJII;
                    }
                    byteBenchV2.LIZIZ = c2267801Dip;
                    C2267881Dix c2267881Dix = byteBenchV2.LIZ;
                    c2267801Dip.getClass();
                    Context context2 = C2268001Dj9.LJIJI.LIZ;
                    c2267801Dip.LIZIZ = context2;
                    if (context2 != null) {
                        c2267801Dip.LJFF = new ByteBenchProcessInterface();
                        String str = "";
                        if (c2267911Dj0.LIZIZ.LJ) {
                            path = "";
                            path2 = "";
                        } else {
                            try {
                                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(c2267801Dip.LIZIZ);
                                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir == null) {
                                    path = "";
                                } else {
                                    path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getPath();
                                }
                                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(c2267801Dip.LIZIZ);
                                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null) {
                                    path2 = "";
                                } else {
                                    path2 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getPath();
                                }
                                if (c2267801Dip.LIZIZ.getApplicationInfo() != null) {
                                    str = c2267801Dip.LIZIZ.getApplicationInfo().nativeLibraryDir;
                                }
                            } catch (Exception unused) {
                                C1784050wPw.LIZIZ("ByteBenchServiceManager");
                            }
                        }
                        int iInit = c2267801Dip.LJFF.init(c2267911Dj0.LIZIZ.LIZJ, path, path2, str, c2267801Dip.LIZIZ);
                        if (iInit < 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("initRefactor: failed");
                            sb.append(iInit);
                            StringBuilderCache.release(sb);
                            C1784050wPw.LIZIZ("ByteBenchServiceManager");
                        } else {
                            c2267801Dip.LJFF.setByteBenchCallback(c2267801Dip.LIZLLL);
                            c2267801Dip.LJ = c2267881Dix;
                        }
                    }
                    byteBenchV2.LIZ.LIZIZ(100, "bytebench init");
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("cost_time", jCurrentTimeMillis2);
                        C1791950wcg.onEvent("bytebench_collection_init_v2", jSONObject);
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                ByteBenchV2 byteBenchV22 = (ByteBenchV2) interfaceC2267871DiwLIZ;
                if (byteBenchV22.LIZLLL != ByteBenchV2.STATUS.INIT) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("load ByteBench: invaild status: ");
                    sb2.append(byteBenchV22.LIZLLL);
                    StringBuilderCache.release(sb2);
                    C1784050wPw.LIZIZ("BytebenchV2");
                    return;
                }
                C2267911Dj0 c2267911Dj02 = C2267911Dj0.LIZJ;
                c2267911Dj02.LIZIZ.getClass();
                byteBenchV22.LIZJ = System.currentTimeMillis();
                byteBenchV22.LIZLLL = ByteBenchV2.STATUS.LOADING;
                HashMap map = new HashMap();
                InterfaceC19515211Gp interfaceC19515211Gp = C2267981Dj7.LIZ;
                if (interfaceC19515211Gp != null && (mapLIZ = interfaceC19515211Gp.LIZ()) != null) {
                    map.putAll(mapLIZ);
                }
                if (map.isEmpty()) {
                    map.put("", "");
                }
                BytebenchAPI bytebenchAPI = (BytebenchAPI) C1791970wci.LIZIZ().LIZ.create(BytebenchAPI.class);
                HashMap map2 = new HashMap(C1791970wci.LIZIZ().LIZ());
                if (c2267911Dj02.LIZIZ.LIZ) {
                    map2.put("aid", "123123");
                    map2.put("task_group_id", String.valueOf(c2267911Dj02.LIZIZ.LIZIZ));
                }
                Call<TypedInput> defaultBenchmark = bytebenchAPI.getDefaultBenchmark(map, map2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("load task url: ");
                sb3.append(defaultBenchmark.request().getUrl());
                StringBuilderCache.release(sb3);
                C1784050wPw.LIZ("BytebenchV2");
                defaultBenchmark.enqueue(byteBenchV22.LJ);
            }
        }
    }
}
