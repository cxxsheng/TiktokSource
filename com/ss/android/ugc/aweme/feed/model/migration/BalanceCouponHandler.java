package com.ss.android.ugc.aweme.feed.model.migration;

import X.InterfaceC891803Tt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BalanceCouponHandler implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) {
        Object objCreateFailure;
        Object obj;
        String qcpxInfo;
        Object obj2;
        Object objFromJson;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        ComponentData componentData = componentDataMap.get("1522");
        if (componentData != null) {
            Object obj3 = null;
            if (componentData.getDataModel() != null) {
                Object dataModel = componentData.getDataModel();
                if (!(dataModel instanceof TemplateData)) {
                    dataModel = null;
                }
                obj = (TemplateData) dataModel;
            } else {
                try {
                    objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.BalanceCouponHandler$doMigration$lambda$1$$inlined$getDecodedDataModel$1
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.mig.bal", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                obj = (InterfaceC891803Tt) objCreateFailure;
                componentData.setDataModel(obj);
            }
            TemplateData templateData = (TemplateData) obj;
            if (templateData != null) {
                qcpxInfo = templateData.getQcpxInfo();
            } else {
                qcpxInfo = null;
            }
            try {
                AwemeRawAdMigrationUtils.INSTANCE.getClass();
                Gson gsonLIZIZ = AwemeRawAdMigrationUtils.LIZIZ();
                if (gsonLIZIZ != null) {
                    objFromJson = gsonLIZIZ.fromJson(qcpxInfo, new TypeToken<CardStruct>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.BalanceCouponHandler$doMigration$lambda$1$$inlined$stringToBean$1
                    }.getType());
                } else {
                    objFromJson = null;
                }
                Result.m1866constructorimpl(objFromJson);
                obj2 = objFromJson;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.mo.mig.bal", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
                obj2 = objCreateFailure2;
            }
            if (!Result.m1872isFailureimpl(obj2)) {
                obj3 = obj2;
            }
            CardStruct cardStruct = (CardStruct) obj3;
            if (cardStruct != null) {
                cardStruct.setCardUrl(componentData.getUri());
                Map<String, CardStruct> cardInfos = awemeRawAd.getCardInfos();
                if (cardInfos != null) {
                    cardInfos.put("3", cardStruct);
                }
            }
        }
    }
}
