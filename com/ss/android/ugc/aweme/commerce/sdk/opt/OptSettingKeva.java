package com.ss.android.ugc.aweme.commerce.sdk.opt;

import X.AnonymousClass0000;
import X.C02EJ;
import X.C02EM;
import X.C02EO;
import X.C02F2;
import X.InterfaceC583640Mo3;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigItem;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECHybridSettingsFixLeakAB;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECHybridSettingsOptAB;
import com.ss.android.ugc.aweme.commerce.sdk.mall.service.ECMallOpenService;
import com.ss.android.ugc.aweme.commerce.sdk.opt.OptSettingKeva;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallOpenService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class OptSettingKeva {
    public static Set<String> LIZIZ;
    public static Set<String> LIZJ;
    public static int LIZLLL;
    public static volatile boolean LJ;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;
    public static boolean LJIIIZ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(589));
    public static final CopyOnWriteArraySet<String> LJFF = new CopyOnWriteArraySet<>();
    public static final ConcurrentHashMap<String, Object> LJI = new ConcurrentHashMap<>();

    public static void LJ() {
        if (!LJ) {
            LJ = true;
            if (LJFF.size() <= LIZLLL) {
                return;
            }
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0NHu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (OptSettingKeva.LJFF.size() > OptSettingKeva.LIZLLL) {
                        OptSettingKeva.LJ = C02EJ.LIZIZ();
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        Set<String> set = OptSettingKeva.LIZJ;
                        if (set != null) {
                            for (String str : set) {
                                if (OptSettingKeva.LIZLLL(str)) {
                                    linkedHashSet.add(str);
                                }
                            }
                        }
                        Iterator<String> it = OptSettingKeva.LJFF.iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            Intrinsics.checkNotNull(next);
                            if (OptSettingKeva.LIZLLL(next)) {
                                linkedHashSet.add(next);
                            }
                        }
                        if (!Intrinsics.areEqual(linkedHashSet, OptSettingKeva.LIZJ)) {
                            OptSettingKeva.LIZJ = linkedHashSet;
                            ((Keva) OptSettingKeva.LIZ.getValue()).storeStringSet("ecom_unregistered_config_key_list", linkedHashSet);
                        }
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                        Set<String> set2 = OptSettingKeva.LIZIZ;
                        if (set2 != null) {
                            for (Object obj : set2) {
                                if (((HashMap) AnonymousClass0000.LIZ).get(obj) != null) {
                                    linkedHashSet2.add(obj);
                                }
                            }
                        }
                        Iterator<String> it2 = OptSettingKeva.LJFF.iterator();
                        while (it2.hasNext()) {
                            String next2 = it2.next();
                            if (((HashMap) AnonymousClass0000.LIZ).get(next2) != null) {
                                Intrinsics.checkNotNull(next2);
                                linkedHashSet2.add(next2);
                            }
                        }
                        if (!Intrinsics.areEqual(linkedHashSet2, OptSettingKeva.LIZIZ)) {
                            OptSettingKeva.LIZIZ = linkedHashSet2;
                            ((Keva) OptSettingKeva.LIZ.getValue()).storeStringSet("ecom_config_container_key_list", linkedHashSet2);
                        }
                        OptSettingKeva.LIZLLL = OptSettingKeva.LJFF.size();
                    }
                }
            });
        }
    }

    public static boolean LIZJ() {
        Set<String> stringSet = LIZIZ;
        if (stringSet == null) {
            stringSet = ((Keva) LIZ.getValue()).getStringSet("ecom_config_container_key_list", new HashSet());
            LIZIZ = stringSet;
            Intrinsics.checkNotNullExpressionValue(stringSet, "apply(...)");
        }
        return stringSet.isEmpty();
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((OptSettingKeva$enableOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.opt.OptSettingKeva$enableOpt$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z;
                if (((Number) ECHybridSettingsOptAB.LIZ.getValue()).intValue() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        LJII = lazy;
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy((OptSettingKeva$enableFixUnregisteredConfigCenterLeak$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.opt.OptSettingKeva$enableFixUnregisteredConfigCenterLeak$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z;
                if (((Number) ECHybridSettingsFixLeakAB.LIZ.getValue()).intValue() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        if (((Boolean) lazy.getValue()).booleanValue()) {
            final IECMallOpenService iECMallOpenServiceLIZ = ECMallOpenService.LIZ();
            iECMallOpenServiceLIZ.LIZJ(new InterfaceC583640Mo3() { // from class: X.0NHv
                @Override // X.InterfaceC583640Mo3
                public final void LIZIZ(Map extraInfo, boolean z) {
                    Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                    OptSettingKeva.LJIIIZ = true;
                    iECMallOpenServiceLIZ.LIZLLL(this);
                }
            });
        }
    }

    public static boolean LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (C02EJ.LIZIZ()) {
            LJ();
            return LIZLLL(key);
        }
        Set<String> stringSet = LIZJ;
        if (stringSet == null) {
            stringSet = ((Keva) LIZ.getValue()).getStringSet("ecom_unregistered_config_key_list", new HashSet());
            LIZJ = stringSet;
            Intrinsics.checkNotNullExpressionValue(stringSet, "apply(...)");
        }
        return stringSet.contains(key);
    }

    public static boolean LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        boolean zLIZIZ = C02EJ.LIZIZ();
        if (zLIZIZ) {
            LJ();
        }
        if (zLIZIZ) {
            Map<String, ConfigItem> map = AnonymousClass0000.LIZ;
            if (map != null) {
                HashMap map2 = (HashMap) map;
                if ((!map2.isEmpty()) && map2.containsKey(key)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        Set<String> stringSet = LIZIZ;
        if (stringSet == null) {
            stringSet = ((Keva) LIZ.getValue()).getStringSet("ecom_config_container_key_list", new HashSet());
            LIZIZ = stringSet;
            Intrinsics.checkNotNullExpressionValue(stringSet, "apply(...)");
        }
        if (stringSet.contains(key) || C02F2.INSTANCE.contains(key)) {
            Set<String> stringSet2 = LIZJ;
            if (stringSet2 == null) {
                stringSet2 = ((Keva) LIZ.getValue()).getStringSet("ecom_unregistered_config_key_list", new HashSet());
                LIZJ = stringSet2;
                Intrinsics.checkNotNullExpressionValue(stringSet2, "apply(...)");
            }
            if (!stringSet2.contains(key)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZLLL(String key) {
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(key, "key");
        if (((Boolean) LJIIIIZZ.getValue()).booleanValue()) {
            JsonObject jsonObjectLIZLLL = C02EM.LJ.LIZLLL();
            if (jsonObjectLIZLLL == null) {
                return false;
            }
            return jsonObjectLIZLLL.has(key);
        }
        C02EO c02eo = C02EO.LJ;
        synchronized (c02eo) {
            if (c02eo.LIZJ == null) {
                try {
                    String string = c02eo.LIZ.getString("key_unregistered_config", "{}");
                    if (c02eo.LIZIZ == null) {
                        c02eo.LIZIZ = new Gson();
                    }
                    c02eo.LIZJ = (JsonObject) c02eo.LIZIZ.fromJson(string, JsonObject.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.hu.t.UnregisteredConfigCenterRepo", "getUnregisteredJsonObject", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                jsonObject = c02eo.LIZJ;
            } else {
                jsonObject = c02eo.LIZJ;
            }
        }
        if (jsonObject == null) {
            return false;
        }
        return jsonObject.has(key);
    }
}
