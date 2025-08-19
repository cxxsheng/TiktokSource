package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.utils;

import X.C01YY;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CategoryTabAnimationKeva {
    public static boolean LIZJ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CategoryTabAnimationKeva$keva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.utils.CategoryTabAnimationKeva$keva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("mall_category_tab_animation", 0);
        }
    });
    public static final Map<String, List<String>> LIZIZ = new LinkedHashMap();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((CategoryTabAnimationKeva$singleThread$2) new Function0<ExecutorService>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.utils.CategoryTabAnimationKeva$singleThread$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ExecutorService invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        }
    });

    public static Map LIZ() {
        Map<String, ?> all;
        String[] strArr;
        List mutableList;
        if (LIZJ) {
            return LIZIZ;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Keva keva = (Keva) LIZ.getValue();
        if (keva != null && (all = keva.getAll()) != null) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                try {
                    Object value = entry.getValue();
                    List<String> listLIZ = null;
                    if (value instanceof String[]) {
                        strArr = (String[]) value;
                    } else {
                        strArr = null;
                    }
                    if (strArr != null && (mutableList = ArraysKt___ArraysKt.toMutableList(strArr)) != null) {
                        listLIZ = C01YY.LIZ(mutableList);
                    }
                    if (listLIZ != null) {
                        Intrinsics.checkNotNull(key);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.ut.cat8", "gald", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        Map<String, List<String>> map = LIZIZ;
        ((LinkedHashMap) map).clear();
        map.putAll(linkedHashMap);
        LIZJ = true;
        return linkedHashMap;
    }
}
