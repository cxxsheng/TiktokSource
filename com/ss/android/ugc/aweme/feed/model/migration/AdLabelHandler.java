package com.ss.android.ugc.aweme.feed.model.migration;

import X.InterfaceC891803Tt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdLabelHandler implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) {
        Object objCreateFailure;
        Object obj;
        String bgColor;
        String labelName;
        String colorText;
        int labelType;
        String whiteBgColor;
        int adTagPosition;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        ComponentData componentData = componentDataMap.get("1269");
        if (componentData != null) {
            String whiteTextColor = null;
            if (componentData.getDataModel() != null) {
                Object dataModel = componentData.getDataModel();
                if (!(dataModel instanceof TemplateData)) {
                    dataModel = null;
                }
                obj = (TemplateData) dataModel;
            } else {
                try {
                    objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.AdLabelHandler$doMigration$lambda$2$lambda$1$$inlined$getDecodedDataModel$1
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.mig.adl21", "domig", "java/lang/Throwable", ProfileManager.VERSION);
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
            AwemeTextLabelModel awemeTextLabelModel = new AwemeTextLabelModel();
            if (templateData != null) {
                bgColor = templateData.getBgColor();
            } else {
                bgColor = null;
            }
            awemeTextLabelModel.setBgColor(bgColor);
            if (templateData != null) {
                labelName = templateData.getLabelName();
            } else {
                labelName = null;
            }
            awemeTextLabelModel.setLabelName(labelName);
            if (templateData != null) {
                colorText = templateData.getColorText();
            } else {
                colorText = null;
            }
            awemeTextLabelModel.setTextColor(colorText);
            boolean disableShowAdLink = false;
            if (templateData != null) {
                labelType = templateData.getLabelType();
            } else {
                labelType = 0;
            }
            awemeTextLabelModel.setLabelType(labelType);
            if (templateData != null) {
                whiteBgColor = templateData.getWhiteBgColor();
            } else {
                whiteBgColor = null;
            }
            awemeTextLabelModel.setWhiteBgColor(whiteBgColor);
            if (templateData != null) {
                whiteTextColor = templateData.getWhiteTextColor();
            }
            awemeTextLabelModel.setWhiteTextColor(whiteTextColor);
            awemeRawAd.setLabel(awemeTextLabelModel);
            if (templateData != null) {
                adTagPosition = templateData.getAdTagPosition();
            } else {
                adTagPosition = 0;
            }
            awemeRawAd.setAdTagPosition(adTagPosition);
            if (templateData != null) {
                disableShowAdLink = templateData.getDisableShowAdLink();
            }
            awemeRawAd.setDisableShowLinkLabel(disableShowAdLink);
        }
    }
}
