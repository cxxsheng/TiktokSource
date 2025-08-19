package com.ss.android.ugc.aweme.feed.model.migration;

import X.InterfaceC891803Tt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MixedAreaHandler implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) {
        Object objCreateFailure;
        Object obj;
        int lynxType;
        int buttonStyle;
        int showButtonSeconds;
        int showButtonColorSeconds;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        ComponentData componentData = componentDataMap.get("1274");
        if (componentData == null || componentData.getMannorEnable()) {
            return;
        }
        String lynxRawData = null;
        if (componentData.getDataModel() != null) {
            Object dataModel = componentData.getDataModel();
            if (!(dataModel instanceof TemplateData)) {
                dataModel = null;
            }
            obj = (TemplateData) dataModel;
        } else {
            try {
                objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.MixedAreaHandler$doMigration$lambda$1$$inlined$getDecodedDataModel$1
                }.getType());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.mig.mix31", "domig", "java/lang/Throwable", ProfileManager.VERSION);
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
        List<AdLynxContainerModel> adLynxContainerModel = awemeRawAd.getAdLynxContainerModel();
        int animationType = 0;
        if (adLynxContainerModel != null) {
            AdLynxContainerModel adLynxContainerModel2 = new AdLynxContainerModel();
            if (templateData != null) {
                lynxRawData = templateData.getLynxRawData();
            }
            adLynxContainerModel2.setLynxRawData(lynxRawData);
            if (templateData != null) {
                lynxType = templateData.getLynxType();
            } else {
                lynxType = 0;
            }
            adLynxContainerModel2.setLynxType(lynxType);
            adLynxContainerModel2.setTemplateUrl(componentData.getUri());
            if (templateData != null) {
                buttonStyle = (int) templateData.getButtonStyle();
            } else {
                buttonStyle = 0;
            }
            adLynxContainerModel2.setButtonStyle(buttonStyle);
            if (templateData != null) {
                showButtonSeconds = templateData.getShowButtonSeconds();
            } else {
                showButtonSeconds = 0;
            }
            adLynxContainerModel2.setShowButtonSeconds(showButtonSeconds);
            if (templateData != null) {
                showButtonColorSeconds = templateData.getShowButtonColorSeconds();
            } else {
                showButtonColorSeconds = 0;
            }
            adLynxContainerModel2.setShowButtonColorSeconds(showButtonColorSeconds);
            adLynxContainerModel.add(adLynxContainerModel2);
        }
        if (templateData != null) {
            animationType = templateData.getAnimationType();
        }
        awemeRawAd.setAnimationType(animationType);
    }
}
