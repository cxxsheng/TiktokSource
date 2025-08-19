package com.bytedance.timon.bpea;

import X.C0USM;
import X.InterfaceC1241650iJ6;
import android.app.Application;
import com.bytedance.timonbase.ITMBusinessService;
import com.google.gson.JsonObject;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public interface IBpeaBusinessService extends ITMBusinessService {
    void LJIILIIL(Application application, JSONObject jSONObject);

    void LJIJ(Application application, JSONObject jSONObject);

    <T> void LJJI(String str, InterfaceC1241650iJ6<T> interfaceC1241650iJ6);

    Object LJJIIZ(String str);

    void LJJIIZI(Map<String, C0USM> map);

    void LJJIJL();

    void LJJIL(JsonObject jsonObject);
}
