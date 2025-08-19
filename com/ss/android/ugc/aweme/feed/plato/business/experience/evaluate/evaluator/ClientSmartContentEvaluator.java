package com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.evaluator;

import X.C02AU;
import X.C02AV;
import X.C02AW;
import X.C03TO;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentBatchEvaluator;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class ClientSmartContentEvaluator implements IContentBatchEvaluator {
    public static ClientSmartContentEvaluator LIZJ() {
        return new ClientSmartContentEvaluator();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentBatchEvaluator
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentBatchEvaluator
    public final List<Integer> LIZIZ(String scene, List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(list, "list");
        C02AU c02au = C02AV.LIZ;
        C02AU c02au2 = (C02AU) SettingsManager.getInstance().getValueSafely("client_smart_content_evaluator_config", C02AU.class, C02AV.LIZ);
        if (c02au2 == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        C02AW c02aw = c02au2.LIZ().get(scene);
        if (c02aw == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (!StringsKt__StringsKt.isBlank(c02aw.LJ()) && !StringsKt__StringsKt.isBlank(c02aw.LIZIZ()) && !StringsKt__StringsKt.isBlank(c02aw.LIZLLL())) {
            SmartService service = SmartServiceManager.Companion.instance().getService(c02aw.LJ());
            if (service != null && service.enable()) {
                SmartInputData smartInputData = new SmartInputData(0, 1, null);
                String strLIZIZ = c02aw.LIZIZ();
                smartInputData.importantMap().put(c02aw.LIZLLL(), list);
                SmartOutputData smartOutputDataRunSync = service.runSync(smartInputData);
                ArrayList arrayList = new ArrayList();
                for (Aweme aweme : list) {
                    if (smartOutputDataRunSync != null) {
                        String aid = aweme.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        SmartOutputData smartOutputDataLJFF = smartOutputDataRunSync.LJFF(strLIZIZ, aid);
                        if (smartOutputDataLJFF != null && smartOutputDataLJFF.success()) {
                            Number value = smartOutputDataLJFF.getValue();
                            if (value == null) {
                                value = 0;
                            }
                            arrayList.add(Integer.valueOf(C03TO.LIZ((int) (value.floatValue() * 100), c02aw.LIZ())));
                        }
                    }
                    arrayList.add(0);
                }
                return arrayList;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
