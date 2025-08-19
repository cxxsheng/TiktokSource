package com.bytedance.sdk.account.settings;

import X.C803780VYf;
import X.InterfaceC802610VTs;
import com.ss.android.TTAccountConfig;
import com.ss.android.account.TTAccountInit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class SettingsGetterImpl implements ISettingsGetter {
    @Override // com.bytedance.sdk.account.settings.ISettingsGetter
    public JSONObject getSettings(String str) {
        TTAccountConfig tTAccountConfig = TTAccountInit.LIZIZ;
        if (tTAccountConfig == null) {
            return null;
        }
        InterfaceC802610VTs interfaceC802610VTsLJIIIIZZ = C803780VYf.LJIIIIZZ(tTAccountConfig.getApplicationContext());
        Intrinsics.checkExpressionValueIsNotNull(interfaceC802610VTsLJIIIIZZ, "BDAccountDelegateInner\n ….getApplicationContext())");
        JSONObject jSONObjectLJFF = interfaceC802610VTsLJIIIIZZ.LJFF();
        if (jSONObjectLJFF == null) {
            return null;
        }
        return jSONObjectLJFF.optJSONObject(str);
    }
}
