package com.ss.android.ugc.aweme.bullet.initialize;

import com.bytedance.android.anniex.base.service.AnnieXSettingsService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class DefaultAnnieXSettingsService extends AnnieXSettingsService {
    public static final Lazy<Keva> a = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(466));
    public static final Lazy<Gson> b = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(467));

    @Override // com.bytedance.android.anniex.base.service.AnnieXSettingsService
    public final JSONObject LIZ() {
        try {
            Keva value = a.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            String string = value.getString("hybrid_optimize_initialization_config", null);
            if (string == null) {
                JsonElement jsonElement = (JsonElement) ConfigCenter.getInstance().getValue("hybrid_optimize_initialization_config", false, true, JsonElement.class);
                if (jsonElement != null) {
                    string = GsonProtectorUtils.toJson(b.getValue(), jsonElement);
                } else {
                    string = null;
                }
            }
            if (string == null) {
                return null;
            }
            return new JSONObject(string);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.DefaultAnnieXSettingsService", "getSettingsValue", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }
}
