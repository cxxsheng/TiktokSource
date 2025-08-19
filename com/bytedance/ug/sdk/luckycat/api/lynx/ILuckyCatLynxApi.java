package com.bytedance.ug.sdk.luckycat.api.lynx;

import X.C1157710g7i;
import X.InterfaceC1152050fya;
import X.InterfaceC1155450g44;
import X.InterfaceC1156830g6I;
import X.InterfaceC1525420pgn;
import android.app.Activity;
import android.content.Context;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface ILuckyCatLynxApi {
    Map<? extends String, Object> generateLynxGlobalProperties(Context context);

    InterfaceC1155450g44 getLynxView(Activity activity, InterfaceC1152050fya interfaceC1152050fya, InterfaceC1525420pgn interfaceC1525420pgn, InterfaceC1156830g6I interfaceC1156830g6I, C1157710g7i c1157710g7i, String str, boolean z);

    void initLuckyCatLynxServices();

    void onAppSettingsUpdate(JSONObject jSONObject);
}
