package com.tt.miniapp.mock;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SettingsMockHandler extends AbsMockHandler {
    @Override // com.tt.miniapp.mock.AbsMockHandler
    public JSONObject stopMock() {
        MiniAppSettingsHelper.clearMockSettings();
        return MiniAppSettingsHelper.getSettings();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsMockHandler(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
    }

    @Override // com.tt.miniapp.mock.AbsMockHandler
    public JSONObject startMock(JSONObject mockParam) throws JSONException {
        Intrinsics.checkNotNullParameter(mockParam, "mockParam");
        Iterator<String> itKeys = mockParam.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "mockParam.keys()");
        while (itKeys.hasNext()) {
            String mockKey = itKeys.next();
            Object obj = mockParam.get(mockKey);
            Intrinsics.checkNotNullExpressionValue(mockKey, "mockKey");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) mockKey, new String[]{"."}, false, 0, 6, (Object) null);
            if (!listSplit$default.isEmpty()) {
                String str = (String) listSplit$default.get(0);
                JSONObject jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(MiniAppSettingsHelper.getSettingsNonNull(str)));
                int size = listSplit$default.size() - 1;
                JSONObject jSONObjectOptJSONObject = jSONObject;
                for (int i = 1; i < size; i++) {
                    String str2 = (String) listSplit$default.get(i);
                    if (jSONObjectOptJSONObject != null) {
                        jSONObjectOptJSONObject = jSONObjectOptJSONObject.optJSONObject(str2);
                    } else {
                        jSONObjectOptJSONObject = null;
                    }
                }
                String str3 = (String) listSplit$default.get(listSplit$default.size() - 1);
                if (jSONObjectOptJSONObject != null) {
                    jSONObjectOptJSONObject.put(str3, obj);
                }
                MiniAppSettingsHelper.setMockSettings(str, jSONObject);
            }
        }
        return MiniAppSettingsHelper.getSettings();
    }
}
