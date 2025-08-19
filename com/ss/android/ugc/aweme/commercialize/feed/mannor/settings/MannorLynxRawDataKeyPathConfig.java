package com.ss.android.ugc.aweme.commercialize.feed.mannor.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("mannor_lynx_raw_data_key_path_config")
/* loaded from: classes.dex */
public final class MannorLynxRawDataKeyPathConfig {

    @Group(isDefault = true)
    public static final JsonObject LIZ;
    public static final Lazy LIZIZ;

    public static JsonObject LIZ() {
        return (JsonObject) LIZIZ.getValue();
    }

    static {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("2837", "strong_info.data");
        jsonObject.addProperty("2838", "weak_info.data");
        LIZ = jsonObject;
        LIZIZ = LazyKt__LazyJVMKt.lazy((MannorLynxRawDataKeyPathConfig$value$2) new Function0<JsonObject>() { // from class: com.ss.android.ugc.aweme.commercialize.feed.mannor.settings.MannorLynxRawDataKeyPathConfig$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JsonObject invoke() {
                Object objCreateFailure;
                try {
                    objCreateFailure = (JsonObject) SettingsManager.getInstance().getValueSafely("mannor_lynx_raw_data_key_path_config", JsonObject.class, MannorLynxRawDataKeyPathConfig.LIZ);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.man1.set1.MannorLynxRawDataKeyPathConfig$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                JsonObject jsonObject2 = (JsonObject) objCreateFailure;
                if (jsonObject2 == null) {
                    JsonObject jsonObject3 = MannorLynxRawDataKeyPathConfig.LIZ;
                    return MannorLynxRawDataKeyPathConfig.LIZ;
                }
                return jsonObject2;
            }
        });
    }
}
