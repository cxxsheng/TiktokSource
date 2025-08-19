package com.bytedance.timon.network.body.decrypt.config;

import X.C1243260iLh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.api.model.BaseNetworkMatchConfig;
import com.bytedance.timon.network.api.model.PathMatchType;
import com.bytedance.timon.network.impl.NetworkComplianceBusinessServiceImpl;
import com.bytedance.timonbase.TMInjection;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.random.RandomKt;

/* loaded from: classes21.dex */
public final class DownLinkEncryptionConfigManager {
    public static C1243260iLh LIZIZ;
    public static boolean LIZJ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(300));
    public static final List<BaseNetworkMatchConfig> LIZLLL = CollectionsKt__CollectionsJVMKt.listOf(new BaseNetworkMatchConfig("/api/apps/book/query_chapter_info", CollectionsKt__CollectionsKt.emptyList(), PathMatchType.PathMatchTypeAllEqual));

    public static boolean LIZJ() {
        long jLJFF;
        C1243260iLh c1243260iLh = LIZIZ;
        if (c1243260iLh != null && c1243260iLh.LJFF() == 0) {
            return false;
        }
        C1243260iLh c1243260iLh2 = LIZIZ;
        if (c1243260iLh2 != null && c1243260iLh2.LJFF() == 1) {
            return true;
        }
        C1243260iLh c1243260iLh3 = LIZIZ;
        if (c1243260iLh3 != null) {
            jLJFF = c1243260iLh3.LJFF();
        } else {
            jLJFF = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        if (RandomKt.Random(jLJFF).nextDouble() > 1.0d) {
            return false;
        }
        return true;
    }

    public static void LIZ(JsonObject jsonObject) {
        try {
            C1243260iLh c1243260iLh = (C1243260iLh) TMInjection.LIZ().fromJson((JsonElement) jsonObject, C1243260iLh.class);
            if (c1243260iLh != null) {
                LIZIZ = c1243260iLh;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.n.body.decrypt.con1.DownLinkEncryptionConfigManager", "assignConfig", "java/lang/Exception", ProfileManager.VERSION);
            TMDataCollector.INSTANCE.reportException("DownLinkEncryptionConfigManager_assignConfig", e, String.valueOf(jsonObject), MapsKt__MapsKt.emptyMap(), false);
        }
    }

    public static BaseNetworkMatchConfig LIZIZ(String str, String str2) {
        if (!LIZJ) {
            LIZJ = true;
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(AFLambdaS325S0000000_27.get$arr$(301));
            return null;
        }
        Lazy lazy2 = LIZ;
        if (((CopyOnWriteArrayList) lazy2.getValue()).isEmpty()) {
            return null;
        }
        return NetworkComplianceBusinessServiceImpl.LIZ().LJII(str, str2, (CopyOnWriteArrayList) lazy2.getValue());
    }
}
