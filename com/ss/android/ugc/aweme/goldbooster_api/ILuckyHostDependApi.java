package com.ss.android.ugc.aweme.goldbooster_api;

import X.InterfaceC1144120fln;
import X.InterfaceC1145480fnz;
import X.InterfaceC1159510gAc;
import X.InterfaceC1159620gAn;
import X.InterfaceC968180bC1;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig;
import com.bytedance.ug.sdk.luckyhost.api.depend.ILuckyHostBridgeConfig;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface ILuckyHostDependApi {
    InterfaceC1159510gAc LIZ();

    InterfaceC968180bC1 LIZIZ();

    ILuckyCatUIConfig LIZJ();

    ILuckyHostBridgeConfig LIZLLL();

    void LJ(Activity activity, String str, Bundle bundle, InterfaceC1144120fln interfaceC1144120fln);

    InterfaceC1159620gAn LJFF();

    void LJI(Context context, String str, String str2, JSONObject jSONObject, InterfaceC1145480fnz interfaceC1145480fnz);
}
