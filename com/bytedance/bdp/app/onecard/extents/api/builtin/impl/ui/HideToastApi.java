package com.bytedance.bdp.app.onecard.extents.api.builtin.impl.ui;

import X.C1C36;
import X.C1C39;
import X.InterfaceC1809530x52;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class HideToastApi extends C1C39 {
    public boolean LIZJ;

    @Override // X.C1C39
    public final String LIZ(String str) {
        this.LIZJ = TextUtils.equals(str, "hideToast");
        return "async";
    }

    public HideToastApi(C1C36 c1c36) {
        super(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"hideToast", "hideLoading"}), c1c36);
        this.LIZJ = true;
    }

    @Override // X.C1C39
    public final void LIZJ(Map<String, ? extends Object> map, InterfaceC1809530x52 interfaceC1809530x52) throws JSONException {
        String str;
        if (this.LIZJ) {
            str = "hideToast";
        } else {
            str = "hideLoading";
        }
        BdpPool.runOnMain(new ALambdaS866S0100000_35(this, BuildConfig.VERSION_CODE));
        JSONObject jSONObject = new JSONObject();
        C1C39.LJ(str, jSONObject);
        if (interfaceC1809530x52 != null) {
            interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }
}
