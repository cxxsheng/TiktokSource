package com.bytedance.ies.ugc.aweme.learning.setting;

import X.C1109150erO;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class InterestSelectionDialogConfigFetcher {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((InterestSelectionDialogConfigFetcher$interestDialogConfigJson$2) new Function0<JsonObject>() { // from class: com.bytedance.ies.ugc.aweme.learning.setting.InterestSelectionDialogConfigFetcher$interestDialogConfigJson$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JsonObject invoke() {
            Object valueSafely = SettingsManager.getInstance().getValueSafely("learning_tab_interest_alert_config", JsonObject.class, null);
            if (!(valueSafely instanceof JsonObject)) {
                return null;
            }
            return (JsonObject) valueSafely;
        }
    });
    public static final Map<String, C1109150erO> LIZIZ = new LinkedHashMap();

    public static C1109150erO LIZ() {
        if (TextUtils.isEmpty("learning_tab_interest_alert_config")) {
            return null;
        }
        Map<String, C1109150erO> map = LIZIZ;
        if (map.containsKey("learning_tab_interest_alert_config")) {
            return (C1109150erO) ((LinkedHashMap) map).get("learning_tab_interest_alert_config");
        }
        JsonElement jsonElement = (JsonElement) LIZ.getValue();
        if (jsonElement != null) {
            try {
                C1109150erO c1109150erO = (C1109150erO) GsonProvider.CC.get().getGson().fromJson(jsonElement, C1109150erO.class);
                if (c1109150erO != null) {
                    map.put("learning_tab_interest_alert_config", c1109150erO);
                    return c1109150erO;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.set.int140", "gcon", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        return null;
    }
}
