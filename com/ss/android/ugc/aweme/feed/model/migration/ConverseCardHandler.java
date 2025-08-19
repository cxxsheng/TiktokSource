package com.ss.android.ugc.aweme.feed.model.migration;

import X.InterfaceC891803Tt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.appinfo.NativeSiteConfigH5;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ConverseCardHandler implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) {
        Object objCreateFailure;
        Object obj;
        String appName;
        String appIconUrl;
        List<String> tag;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        ComponentData componentData = componentDataMap.get("1271");
        if (componentData != null && !componentData.getMannorEnable()) {
            String calcColor = null;
            if (componentData.getDataModel() != null) {
                Object dataModel = componentData.getDataModel();
                if (!(dataModel instanceof TemplateData)) {
                    dataModel = null;
                }
                obj = (TemplateData) dataModel;
            } else {
                try {
                    objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.ConverseCardHandler$doMigration$lambda$1$$inlined$getDecodedDataModel$1
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.mig.con97", "domig", "java/lang/Throwable", ProfileManager.VERSION);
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
            NativeSiteConfigH5 nativeSiteConfigH5 = new NativeSiteConfigH5();
            if (templateData != null) {
                appName = templateData.getAppName();
            } else {
                appName = null;
            }
            nativeSiteConfigH5.setAppName(appName);
            if (templateData != null) {
                appIconUrl = templateData.getAppIconUrl();
            } else {
                appIconUrl = null;
            }
            nativeSiteConfigH5.setAppIconUrl(appIconUrl);
            if (templateData != null) {
                tag = templateData.getTag();
            } else {
                tag = null;
            }
            nativeSiteConfigH5.setLabel(tag);
            if (templateData != null) {
                calcColor = templateData.getCalcColor();
            }
            nativeSiteConfigH5.setCalcColor(calcColor);
            awemeRawAd.setNativeSiteConfigH5(nativeSiteConfigH5);
        }
    }
}
