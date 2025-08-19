package com.bytedance.locallife.poi.fragment;

import X.C1909210zfo;
import X.C1913900znN;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS450S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiFragmentDelegate {
    public static volatile C1909210zfo<PoiDetailBizContainerFragment> LIZ;

    static {
        String name = PoiDetailBizContainerFragment.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "PoiDetailBizContainerFragment::class.java.name");
        LIZ = new C1909210zfo<>(name, AFLambdaS450S0000000_37.get$arr$(23));
    }

    public static void LIZIZ(String className, Function2 getIns) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(getIns, "getIns");
        if (Intrinsics.areEqual(LIZ.LIZ, className)) {
            return;
        }
        synchronized (LIZ) {
            if (!Intrinsics.areEqual(LIZ.LIZ, className)) {
                LIZ = new C1909210zfo<>(className, getIns);
            }
        }
    }

    public static PoiDetailBizContainerFragment LIZ(PoiBundle poiBundle, C1913900znN pageParams, long j, boolean z, String str, Bundle bundle, String str2) {
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        Object objInvoke = LIZ.LIZIZ.invoke(poiBundle, str);
        PoiDetailBizContainerFragment poiDetailBizContainerFragment = (PoiDetailBizContainerFragment) objInvoke;
        if (bundle == null) {
            bundle = new Bundle();
        }
        poiDetailBizContainerFragment.g1 = j;
        ConcurrentHashMap<String, Object> concurrentHashMap = poiDetailBizContainerFragment.eW().A;
        concurrentHashMap.put("dito_argument", bundle);
        concurrentHashMap.put("PoiDetailNewPageParams", pageParams);
        if (poiBundle != null) {
            concurrentHashMap.put("poi_bundle", poiBundle);
        }
        concurrentHashMap.put("PoiDetailNewMobEnter", Boolean.valueOf(z));
        if (str != null) {
            concurrentHashMap.put("PoiDetailNewMobExtraParams", str);
        }
        concurrentHashMap.put("default_load_more_bottom_padding_offset", -40);
        concurrentHashMap.put("poi_detail_status_view_bg_color", "#F3F3F4");
        String str8 = "";
        if (str2 == null) {
            str3 = "";
        } else {
            str3 = str2;
        }
        concurrentHashMap.put("schema_url", str3);
        concurrentHashMap.put("activity_create_timestamp", Long.valueOf(j));
        ConcurrentHashMap<String, String> concurrentHashMap2 = poiDetailBizContainerFragment.eW().C;
        if (poiBundle == null || (str4 = poiBundle.poiId) == null) {
            str4 = "";
        }
        concurrentHashMap2.put("poi_id", str4);
        if (poiBundle == null || (str5 = poiBundle.from) == null) {
            str5 = "";
        }
        concurrentHashMap2.put("enter_from", str5);
        if (str2 == null) {
            str2 = "";
        }
        concurrentHashMap2.put("schema_url", str2);
        if (poiBundle != null) {
            str6 = ProfileManager.VERSION;
        } else {
            str6 = "0";
        }
        concurrentHashMap2.put("has_poi_bundle", str6);
        if (poiBundle != null && (str7 = poiBundle.enterMethod) != null) {
            str8 = str7;
        }
        concurrentHashMap2.put("enter_method", str8);
        poiDetailBizContainerFragment.setArguments(bundle);
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type T of com.bytedance.locallife.poi.fragment.PoiFragmentDelegate.newInstance");
        return poiDetailBizContainerFragment;
    }
}
