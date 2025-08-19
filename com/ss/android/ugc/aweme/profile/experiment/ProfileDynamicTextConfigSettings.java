package com.ss.android.ugc.aweme.profile.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("profile_dynamic_text")
/* loaded from: classes.dex */
public final class ProfileDynamicTextConfigSettings {

    @Group(isDefault = true, value = "default")
    public static final JsonObject LIZ = new JsonObject();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<JsonObject>() { // from class: com.ss.android.ugc.aweme.profile.experiment.ProfileDynamicTextConfigSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JsonObject invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                JsonObject jsonObject = ProfileDynamicTextConfigSettings.LIZ;
                JsonObject jsonObject2 = (JsonObject) settingsManager.getValueSafely("profile_dynamic_text", JsonObject.class, jsonObject);
                if (jsonObject2 != null) {
                    return jsonObject2;
                }
                return jsonObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ex.ProfileDynamicTextConfigSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return ProfileDynamicTextConfigSettings.LIZ;
            }
        }
    });
}
