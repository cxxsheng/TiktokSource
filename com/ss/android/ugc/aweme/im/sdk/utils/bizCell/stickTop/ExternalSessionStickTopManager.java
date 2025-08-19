package com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop;

import X.AbstractC1861480yQp;
import X.C1859830yOA;
import Y.AConsumerS99S0100000_12;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.im.abtest.ImBizCellTopStatusMigrationExp;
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
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ExternalSessionStickTopManager {
    public static final boolean LIZ = ImBizCellTopStatusMigrationExp.LIZ();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(275));

    public static String LIZ() {
        String str;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue(), "work_bench_cell_session_id")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Map.Entry entryLIZJ = IMExtKt.LIZJ(linkedHashMap);
        if (entryLIZJ != null && (str = (String) entryLIZJ.getKey()) != null) {
            return str;
        }
        return null;
    }

    public static Observable LIZIZ(boolean z) {
        if (!LIZ) {
            Observable observableEmpty = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
            return observableEmpty;
        }
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "ExternalSessionStickTopManager_setPinStatus", MapsKt__MapsKt.mapOf(TuplesKt.to("sessionId", "work_bench_cell_session_id"), TuplesKt.to("isPin", Boolean.valueOf(z))));
        String strLIZ = LIZ();
        if (strLIZ == null) {
            Observable observableEmpty2 = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty2, "empty(...)");
            return observableEmpty2;
        }
        Observable observableObserveOn = BizStickTopCommonAbility.LIZJ(strLIZ, z, true).doOnNext(new AConsumerS99S0100000_12((Function1) new ALambdaS63S1000000_12(strLIZ, 96), 57)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static void LIZJ(List cellTags) {
        String str;
        Intrinsics.checkNotNullParameter(cellTags, "cellTags");
        if (cellTags.isEmpty()) {
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "ExternalSessionStickTopManager_updateSessionStatus", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cellTags", cellTags.toString())));
        for (Object obj : cellTags) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ.getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey(), obj)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Map.Entry entryLIZJ = IMExtKt.LIZJ(linkedHashMap);
            if (entryLIZJ != null && (str = (String) entryLIZJ.getValue()) != null) {
                C1859830yOA.LJIIIIZZ().getClass();
                AbstractC1861480yQp abstractC1861480yQpLJII = C1859830yOA.LJII(str);
                if (abstractC1861480yQpLJII != null) {
                    abstractC1861480yQpLJII.LJIJJ(true);
                }
            }
        }
    }
}
