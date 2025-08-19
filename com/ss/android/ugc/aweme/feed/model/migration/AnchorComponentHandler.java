package com.ss.android.ugc.aweme.feed.model.migration;

import X.InterfaceC891803Tt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AnchorComponentHandler implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) {
        Object objCreateFailure;
        Object obj;
        Boolean disableRevealButton;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        ComponentData componentData = componentDataMap.get("1530");
        if (componentData != null) {
            Object obj2 = null;
            if (componentData.getDataModel() != null) {
                Object dataModel = componentData.getDataModel();
                if (dataModel instanceof TemplateData) {
                    obj2 = dataModel;
                }
                obj = (TemplateData) obj2;
            } else {
                try {
                    objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.AnchorComponentHandler$doMigration$lambda$0$$inlined$getDecodedDataModel$1
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.mig.anc86", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj2 = objCreateFailure;
                }
                obj = (InterfaceC891803Tt) obj2;
                componentData.setDataModel(obj);
            }
            TemplateData templateData = (TemplateData) obj;
            if (templateData == null || (disableRevealButton = templateData.getDisableRevealButton()) == null) {
                disableRevealButton = Boolean.FALSE;
            }
            awemeRawAd.setDisableRevealButton(disableRevealButton);
        }
    }
}
