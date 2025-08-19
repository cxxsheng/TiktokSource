package com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.evaluatorv2;

import X.C02AR;
import X.C02AS;
import X.C02AT;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentBatchEvaluatorV2;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class ClientSmartContentEvaluatorV2 implements IContentBatchEvaluatorV2 {
    public static ClientSmartContentEvaluatorV2 LIZIZ() {
        return new ClientSmartContentEvaluatorV2();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentBatchEvaluatorV2
    public final boolean handle(String scene, String name) {
        Map<String, C02AR> mapLIZ;
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(name, "name");
        C02AS c02as = C02AT.LIZ;
        C02AS c02as2 = (C02AS) SettingsManager.getInstance().getValueSafely("client_smart_content_evaluator_config_v2", C02AS.class, C02AT.LIZ);
        if (c02as2 != null && (mapLIZ = c02as2.LIZ()) != null && (setKeySet = mapLIZ.keySet()) != null) {
            for (Object obj : setKeySet) {
                if (StringsKt__StringsJVMKt.equals(name, (String) obj, true)) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentBatchEvaluatorV2
    public final List LIZ(String scene, String paramsName, List list) {
        SmartOutputData smartOutputDataLJFF;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(paramsName, "paramsName");
        C02AS c02as = C02AT.LIZ;
        C02AS c02as2 = (C02AS) SettingsManager.getInstance().getValueSafely("client_smart_content_evaluator_config_v2", C02AS.class, C02AT.LIZ);
        if (c02as2 == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        C02AR c02ar = c02as2.LIZ().get(scene);
        if (c02ar == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (!StringsKt__StringsKt.isBlank(c02ar.LIZLLL()) && !StringsKt__StringsKt.isBlank(c02ar.LIZ()) && !StringsKt__StringsKt.isBlank(c02ar.LIZJ())) {
            SmartService service = SmartServiceManager.Companion.instance().getService(c02ar.LIZLLL());
            if (service != null && service.enable()) {
                SmartInputData smartInputData = new SmartInputData(0, 1, null);
                String strLIZ = c02ar.LIZ();
                smartInputData.importantMap().put(c02ar.LIZJ(), list);
                SmartOutputData smartOutputDataRunSync = service.runSync(smartInputData);
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Aweme aweme = (Aweme) it.next();
                    if (smartOutputDataRunSync != null) {
                        String aid = aweme.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        smartOutputDataLJFF = smartOutputDataRunSync.LJFF(strLIZ, aid);
                    } else {
                        smartOutputDataLJFF = null;
                    }
                    float fFloatValue = 0.0f;
                    if (smartOutputDataLJFF != null && smartOutputDataLJFF.success()) {
                        Float value = smartOutputDataLJFF.getValue();
                        if (value != null) {
                            fFloatValue = value.floatValue();
                        }
                        arrayList.add(Float.valueOf(fFloatValue));
                    } else {
                        arrayList.add(Float.valueOf(0.0f));
                    }
                }
                return arrayList;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
