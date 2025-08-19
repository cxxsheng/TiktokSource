package com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop;

import Y.AConsumerS99S0100000_12;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.im.abtest.ImBizCellTopStatusMigrationExp;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class BusinessSessionStickTopManager {
    public static final boolean LIZ = ImBizCellTopStatusMigrationExp.LIZ();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(274));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(273));

    public static void LIZLLL(List cellTags) {
        Object value;
        Object value2;
        Intrinsics.checkNotNullParameter(cellTags, "cellTags");
        if (cellTags.isEmpty()) {
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "BusinessSessionStickTopManager_updateSessionStatus", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cellTags", cellTags.toString())));
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("BusinessSessionStickTopManager_updateSessionStatus", true);
        for (Object obj : cellTags) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ.getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey(), obj)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Map.Entry entryLIZJ = IMExtKt.LIZJ(linkedHashMap);
            if (entryLIZJ != null) {
                value = entryLIZJ.getValue();
            } else {
                value = null;
            }
            if (value != null) {
                BaseSessionListLogic.Companion.getClass();
                BaseCellModel baseCellModel = BaseSessionListLogic.businessSessionMapGlobal.get(value);
                if (baseCellModel != null) {
                    BaseSessionListLogic.Companion.LJIILIIL(CollectionsKt__CollectionsKt.mutableListOf(baseCellModel), traceLog);
                }
            } else {
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) LIZJ.getValue();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : concurrentHashMap2.entrySet()) {
                    if (Intrinsics.areEqual(entry2.getKey(), obj)) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                Map.Entry entryLIZJ2 = IMExtKt.LIZJ(linkedHashMap2);
                if (entryLIZJ2 != null && (value2 = entryLIZJ2.getValue()) != null) {
                    BaseSessionListLogic.Companion.getClass();
                    ConcurrentHashMap<String, BaseCellModel> concurrentHashMap3 = BaseSessionListLogic.businessSessionMapGlobal;
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    for (Map.Entry<String, BaseCellModel> entry3 : concurrentHashMap3.entrySet()) {
                        if (Intrinsics.areEqual(entry3.getValue().getCardType(), value2)) {
                            linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                        }
                    }
                    if (!linkedHashMap3.isEmpty()) {
                        BaseSessionListLogic.Companion.LJIILIIL(CollectionsKt___CollectionsKt.toMutableList(linkedHashMap3.values()), traceLog);
                    }
                }
            }
        }
    }

    public static boolean LIZIZ(String sessionId, BaseCellModel model) {
        boolean zBooleanValue;
        String strLIZ;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(model, "model");
        Boolean boolIsTop = model.isTop();
        if (boolIsTop != null) {
            zBooleanValue = boolIsTop.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!LIZ || (strLIZ = LIZ(model.getCardType(), sessionId)) == null) {
            return zBooleanValue;
        }
        return BizStickTopCommonAbility.LIZIZ(strLIZ, zBooleanValue);
    }

    public static String LIZ(Integer num, String sessionId) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue(), sessionId)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Map.Entry entryLIZJ = IMExtKt.LIZJ(linkedHashMap);
        if (entryLIZJ != null && (str2 = (String) entryLIZJ.getKey()) != null) {
            return str2;
        }
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) LIZJ.getValue();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : concurrentHashMap2.entrySet()) {
            int iIntValue = ((Number) entry2.getValue()).intValue();
            if (num != null && iIntValue == num.intValue()) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        Map.Entry entryLIZJ2 = IMExtKt.LIZJ(linkedHashMap2);
        if (entryLIZJ2 != null && (str = (String) entryLIZJ2.getKey()) != null) {
            return str;
        }
        return null;
    }

    public static Observable LIZJ(String sessionId, BaseCellModel model, boolean z) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(model, "model");
        if (!LIZ) {
            Observable observableEmpty = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
            return observableEmpty;
        }
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "BusinessSessionStickTopManager_setPinStatus", MapsKt__MapsKt.mapOf(TuplesKt.to("sessionId", sessionId), TuplesKt.to("cardType", model.getCardType()), TuplesKt.to("isPin", Boolean.valueOf(z))));
        String strLIZ = LIZ(model.getCardType(), sessionId);
        if (strLIZ == null) {
            Observable observableEmpty2 = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty2, "empty(...)");
            return observableEmpty2;
        }
        Observable observableObserveOn = BizStickTopCommonAbility.LIZJ(strLIZ, z, true).doOnNext(new AConsumerS99S0100000_12((Function1) new ALambdaS63S1000000_12(strLIZ, 95), 56)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
