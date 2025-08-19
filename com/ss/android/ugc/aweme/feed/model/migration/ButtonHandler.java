package com.ss.android.ugc.aweme.feed.model.migration;

import X.InterfaceC891803Tt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class ButtonHandler implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) {
        Object objCreateFailure;
        Object obj;
        int animationType;
        long buttonStyle;
        int showButtonSeconds;
        int showButtonColorSeconds;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        ComponentData componentData = componentDataMap.get("1275");
        if (componentData != null) {
            Object objCreateFailure2 = null;
            if (componentData.getDataModel() != null) {
                Object dataModel = componentData.getDataModel();
                if (!(dataModel instanceof TemplateData)) {
                    dataModel = null;
                }
                obj = (TemplateData) dataModel;
            } else {
                try {
                    objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.ButtonHandler$doMigration$lambda$3$lambda$2$$inlined$getDecodedDataModel$1
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.mig.but4", "domig", "java/lang/Throwable", ProfileManager.VERSION);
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
                animationType = templateData.getAnimationType();
            } else {
                animationType = 0;
            }
            awemeRawAd.setAnimationType(animationType);
            if (templateData != null) {
                buttonStyle = templateData.getButtonStyle();
            } else {
                buttonStyle = 0;
            }
            awemeRawAd.setButtonStyle(buttonStyle);
            if (templateData != null) {
                showButtonSeconds = templateData.getShowButtonSeconds();
            } else {
                showButtonSeconds = 0;
            }
            awemeRawAd.setShowButtonSeconds(showButtonSeconds);
            if (templateData != null) {
                showButtonColorSeconds = templateData.getShowButtonColorSeconds();
            } else {
                showButtonColorSeconds = 0;
            }
            awemeRawAd.setShowButtonColorSeconds(showButtonColorSeconds);
            try {
                String data = componentData.getData();
                if (data != null) {
                    String strOptString = new JSONObject(data).optString("web_config");
                    if (LoaderUtils.INSTANCE.isNotNullOrEmpty(strOptString) && new JSONObject(strOptString).optBoolean("force_to_no_mannor")) {
                        componentData.setMannorEnable(false);
                    }
                    objCreateFailure2 = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.mo.mig.but4", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            Result.m1872isFailureimpl(objCreateFailure2);
        }
    }
}
