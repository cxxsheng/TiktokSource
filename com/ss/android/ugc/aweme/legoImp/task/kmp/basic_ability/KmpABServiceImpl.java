package com.ss.android.ugc.aweme.legoImp.task.kmp.basic_ability;

import X.C02F2;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.kmp.ab.IKmpABService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class KmpABServiceImpl implements IKmpABService {
    public static volatile KmpABServiceImpl LIZIZ;
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();

    public static KmpABServiceImpl LJJLIIJ() {
        if (LIZIZ == null) {
            synchronized (KmpABServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new KmpABServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.kmp.ab.IKmpABService
    public final boolean contains(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C02F2.INSTANCE.contains(key);
    }

    @Override // com.bytedance.kmp.ab.IKmpABService
    public final String LIZJ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LIZ.containsKey(key)) {
            return this.LIZ.get(key);
        }
        if (str == null && !C02F2.INSTANCE.contains(key)) {
            return null;
        }
        String strCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue(C02F2.INSTANCE, key, str);
        if (strCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue != null) {
            this.LIZ.put(key, strCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue);
        }
        return strCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue;
    }

    @Override // com.bytedance.kmp.ab.IKmpABService
    public final Boolean LJIILL(Boolean bool, String key) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(key, "key");
        if (bool == null && !C02F2.INSTANCE.contains(key)) {
            return null;
        }
        ABManager aBManager = ABManager.getInstance();
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(aBManager.getBooleanValue(true, key, 0, zBooleanValue));
    }
}
