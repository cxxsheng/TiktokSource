package com.ss.android.ugc.aweme.feed.model.migration;

import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class CommonNativeComponentHandler implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) {
        Object obj;
        Object objFromJson;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        ComponentData componentData = componentDataMap.get("3401");
        if (componentData != null) {
            try {
                String data = componentData.getData();
                if (data != null && data.length() != 0) {
                    String string = JSONObjectProtectorUtils.getString(new JSONObject(data), "live_room_button_info");
                    Object obj2 = null;
                    try {
                        AwemeRawAdMigrationUtils.INSTANCE.getClass();
                        Gson gsonLIZIZ = AwemeRawAdMigrationUtils.LIZIZ();
                        if (gsonLIZIZ != null) {
                            objFromJson = gsonLIZIZ.fromJson(string, new TypeToken<PreviewExtendArea>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.CommonNativeComponentHandler$doMigration$lambda$0$$inlined$stringToBean$1
                            }.getType());
                        } else {
                            objFromJson = null;
                        }
                        Result.m1866constructorimpl(objFromJson);
                        obj = objFromJson;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.mig.com174", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        obj = objCreateFailure;
                    }
                    if (!Result.m1872isFailureimpl(obj)) {
                        obj2 = obj;
                    }
                    awemeRawAd.setAdPreviewExtendAreaInfo((PreviewExtendArea) obj2);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.mig.com174", "domig", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }
}
