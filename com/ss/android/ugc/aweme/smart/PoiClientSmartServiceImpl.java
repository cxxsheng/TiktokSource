package com.ss.android.ugc.aweme.smart;

import X.AnonymousClass1373;
import X.C19929112rW;
import X.C594802Dn;
import X.C595102Dq;
import X.C987680bhT;
import X.InterfaceC1013140cMX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.pitaya.api.feature.IFeatureSchema;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.poi.service.IPoiClientSmartService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class PoiClientSmartServiceImpl implements IPoiClientSmartService {
    public static volatile PoiClientSmartServiceImpl LIZ;

    public static PoiClientSmartServiceImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (PoiClientSmartServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PoiClientSmartServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IPoiClientSmartService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiClientSmartService.class, false);
        if (serviceFromMap != null) {
            return (IPoiClientSmartService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiClientSmartService
    public final Map<String, Object> LIZJ(List<String> keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Lazy lazy = PoiSmartFeatureCenter.LIZ;
        HashMap map = new HashMap();
        for (String str : keys) {
            PortraitCenterService.LJIIJ.getClass();
            ConcurrentHashMap<String, String> concurrentHashMapLJIIIZ = C19929112rW.LIZ().LJIIIZ(str);
            if (concurrentHashMapLJIIIZ != null) {
                map.put(str, concurrentHashMapLJIIIZ);
            }
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiClientSmartService
    public final Map<String, Object> LIZ(List<String> keys) {
        IFeatureSchema iFeatureSchemaSharedFeatureSchema;
        JSONObject jSONObjectCollectFeatures;
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(keys, "keys");
        Lazy lazy = PoiSmartFeatureCenter.LIZ;
        HashMap map = new HashMap();
        IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        if (featureCore != null && (iFeatureSchemaSharedFeatureSchema = featureCore.sharedFeatureSchema()) != null && (jSONObjectCollectFeatures = iFeatureSchemaSharedFeatureSchema.collectFeatures("local_life_feature_center", keys, null)) != null && (itKeys = jSONObjectCollectFeatures.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObjectCollectFeatures.opt(next);
                if (objOpt != null) {
                    map.put(next, objOpt);
                }
            }
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiClientSmartService
    public final Map<String, Object> LIZLLL(List<String> keys) throws JSONException {
        ?? jSONObject;
        Intrinsics.checkNotNullParameter(keys, "keys");
        Lazy lazy = PoiSmartFeatureCenter.LIZ;
        HashMap map = new HashMap();
        C594802Dn c594802DnLIZ = C595102Dq.LIZ();
        for (String str : keys) {
            if (Intrinsics.areEqual(str, "pythia")) {
                jSONObject = new JSONObject();
                InterfaceC1013140cMX interfaceC1013140cMX = ((C987680bhT) AnonymousClass1373.LIZ()).LIZ;
                jSONObject.put("recent", Float.valueOf(interfaceC1013140cMX.LIZIZ()));
                jSONObject.put("instant", Float.valueOf(interfaceC1013140cMX.LIZJ()));
                jSONObject.put("stable", Float.valueOf(interfaceC1013140cMX.LIZ()));
            } else {
                jSONObject = c594802DnLIZ.LJFF(str, null);
                if (jSONObject != 0) {
                }
            }
            map.put(str, jSONObject);
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiClientSmartService
    public final boolean LIZIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Lazy lazy = PoiSmartFeatureCenter.LIZ;
        Lazy lazy2 = PoiSmartFeatureCenter.LIZ;
        ((ConcurrentHashMap) lazy2.getValue()).put(key, obj);
        return ((ConcurrentHashMap) lazy2.getValue()).contains(key);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiClientSmartService
    public final Object LJFF(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Lazy lazy = PoiSmartFeatureCenter.LIZ;
        Object obj2 = ((ConcurrentHashMap) PoiSmartFeatureCenter.LIZ.getValue()).get(key);
        if (obj2 != null) {
            return obj2;
        }
        return obj;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiClientSmartService
    public final Object LJ(Object obj, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Lazy lazy = PoiSmartFeatureCenter.LIZ;
        if (Intrinsics.areEqual(key, "pythia")) {
            JSONObject jSONObject = new JSONObject();
            InterfaceC1013140cMX interfaceC1013140cMX = ((C987680bhT) AnonymousClass1373.LIZ()).LIZ;
            jSONObject.put("recent", Float.valueOf(interfaceC1013140cMX.LIZIZ()));
            jSONObject.put("instant", Float.valueOf(interfaceC1013140cMX.LIZJ()));
            jSONObject.put("stable", Float.valueOf(interfaceC1013140cMX.LIZ()));
            return jSONObject;
        }
        Object objLJFF = C595102Dq.LIZ().LJFF(key, null);
        if (objLJFF != null) {
            return objLJFF;
        }
        return obj;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiClientSmartService
    public final Object LJI(Object obj, String key) {
        IFeatureSchema iFeatureSchemaSharedFeatureSchema;
        JSONObject jSONObjectCollectFeatures;
        Object objOpt;
        Intrinsics.checkNotNullParameter(key, "key");
        Lazy lazy = PoiSmartFeatureCenter.LIZ;
        IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        Object obj2 = null;
        if (featureCore != null) {
            iFeatureSchemaSharedFeatureSchema = featureCore.sharedFeatureSchema();
        } else {
            iFeatureSchemaSharedFeatureSchema = null;
        }
        if (iFeatureSchemaSharedFeatureSchema != null) {
            jSONObjectCollectFeatures = iFeatureSchemaSharedFeatureSchema.collectFeatures("local_life_feature_center", CollectionsKt__CollectionsJVMKt.listOf(key), null);
        } else {
            jSONObjectCollectFeatures = null;
        }
        if (jSONObjectCollectFeatures != null) {
            try {
                objOpt = jSONObjectCollectFeatures.opt(key);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sma.poi213", "glocliffea", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            objOpt = null;
        }
        if (objOpt != null) {
            obj2 = objOpt;
        }
        if (obj2 != null) {
            return obj2;
        }
        return obj;
    }
}
