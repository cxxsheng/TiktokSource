package com.bytedance.ug.sdk.luckycat.offline;

import X.C1155510g4A;
import X.C1156170g5E;
import X.C1156270g5O;
import X.C1160410gC4;
import X.C818870Vxa;
import X.C827310WQs;
import X.InterfaceC1156200g5H;
import X.InterfaceC1156210g5I;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.google.gson.Gson;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyCatGeckoClientManager implements ILuckyCatGeckoClientManager {
    public C1156270g5O mDefaultGeckoConfigInfo;
    public volatile boolean mHasInitDefaultGeckoClient;
    public final Map<String, InterfaceC1156200g5H> clients = new LinkedHashMap();
    public final Map<String, C1156170g5E> mGeckoDetectors = new LinkedHashMap();

    @Override // com.bytedance.ug.sdk.luckycat.offline.ILuckyCatGeckoClientManager
    public C1156270g5O getDefaultGeckoConfigInfo() {
        return this.mDefaultGeckoConfigInfo;
    }

    @Override // com.bytedance.ug.sdk.luckycat.offline.ILuckyCatGeckoClientManager
    public String getDefaultGeckoKey() {
        C1156270g5O c1156270g5O = this.mDefaultGeckoConfigInfo;
        if (c1156270g5O != null) {
            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
            if (luckyCatConfigManager.isDebug()) {
                return c1156270g5O.LIZJ();
            }
            return c1156270g5O.LJII();
        }
        return null;
    }

    private final C1156270g5O getDefaultGeckoConfig() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        C1160410gC4.LIZJ("LuckyCatGeckoClientManager", "get default gecko config");
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(luckyCatSettingsManger, "LuckyCatSettingsManger.getInstance()");
        C1155510g4A c1155510g4A = luckyCatSettingsManger.LIZ;
        c1155510g4A.LIZ();
        JSONObject jSONObject = c1155510g4A.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("app settings : ");
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        C1160410gC4.LIZJ("LuckyCatGeckoClientManager", StringBuilderCache.release(sb));
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("GeckoOffline");
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("gecko config: ");
            sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            C1160410gC4.LIZJ("LuckyCatGeckoClientManager", StringBuilderCache.release(sb2));
            if (jSONObjectOptJSONObject != null) {
                C1156270g5O c1156270g5O = (C1156270g5O) GsonProtectorUtils.fromJson(new Gson(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, C1156270g5O.class);
                c1156270g5O.LJIIJ(c1156270g5O.LIZIZ());
                c1156270g5O.LJIIIZ();
                if (c1156270g5O.LIZ()) {
                    return c1156270g5O;
                }
                C1160410gC4.LIZJ("LuckyCatGeckoClientManager", "config is invalid");
            }
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.offline.ILuckyCatGeckoClientManager
    public void initDefaultGeckoClient() {
        String strLJII;
        C1156270g5O defaultGeckoConfig;
        if (this.mHasInitDefaultGeckoClient) {
            return;
        }
        if (this.mDefaultGeckoConfigInfo == null && (defaultGeckoConfig = getDefaultGeckoConfig()) != null && defaultGeckoConfig.LIZ()) {
            this.mDefaultGeckoConfigInfo = defaultGeckoConfig;
        }
        C1156270g5O c1156270g5O = this.mDefaultGeckoConfigInfo;
        if (c1156270g5O != null) {
            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
            String did = luckyCatConfigManager.getDeviceId();
            if (TextUtils.isEmpty(did)) {
                return;
            }
            this.mHasInitDefaultGeckoClient = true;
            LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
            if (luckyCatConfigManager2.isDebug()) {
                GeckoLogger.enable();
            }
            C1160410gC4.LIZJ("LuckyCatGeckoClientManager", "config is valid");
            LuckyCatConfigManager luckyCatConfigManager3 = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager3, "LuckyCatConfigManager.getInstance()");
            if (luckyCatConfigManager3.isDebug()) {
                strLJII = c1156270g5O.LIZJ();
            } else {
                strLJII = c1156270g5O.LJII();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("access key + ");
            sb.append(strLJII);
            C1160410gC4.LIZJ("LuckyCatGeckoClientManager", StringBuilderCache.release(sb));
            Intrinsics.checkExpressionValueIsNotNull(did, "did");
            if (strLJII == null) {
                Intrinsics.throwNpe();
            }
            LuckyCatGeckoClient luckyCatGeckoClient = new LuckyCatGeckoClient(did, strLJII, c1156270g5O);
            this.clients.put(strLJII, luckyCatGeckoClient);
            C1160410gC4.LIZJ("LuckyCatGeckoClientManager", "init gecko client success");
            luckyCatGeckoClient.LIZJ(c1156270g5O.LIZLLL());
            synchronized (this.mGeckoDetectors) {
                C1156170g5E c1156170g5E = new C1156170g5E(strLJII, luckyCatGeckoClient);
                c1156170g5E.LIZIZ();
                this.mGeckoDetectors.put(strLJII, c1156170g5E);
            }
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.offline.ILuckyCatGeckoClientManager
    public String getGeckoBaseDir(Context context) {
        return C827310WQs.LIZ(context);
    }

    @Override // com.bytedance.ug.sdk.luckycat.offline.ILuckyCatGeckoClientManager
    public InterfaceC1156210g5I getGeckoClient(String str) {
        InterfaceC1156200g5H interfaceC1156200g5H;
        if (str != null && (interfaceC1156200g5H = this.clients.get(str)) != null) {
            return interfaceC1156200g5H;
        }
        return null;
    }
}
