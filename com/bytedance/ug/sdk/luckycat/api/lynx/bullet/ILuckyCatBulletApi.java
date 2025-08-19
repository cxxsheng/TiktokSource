package com.bytedance.ug.sdk.luckycat.api.lynx.bullet;

import X.C1157710g7i;
import X.InterfaceC1155450g44;
import android.content.Context;
import com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService;
import com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView;
import com.bytedance.ug.sdk.route.IRouteRequestCallback;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface ILuckyCatBulletApi extends ILuckyCatLynxPopupService {
    String getBid();

    String getBulletTracertSessionID(Context context, String str);

    String getBulletTracertSessionIDKey();

    ILuckyLynxView getLuckyLynxView(Context context);

    InterfaceC1155450g44 getLynxView(Context context, C1157710g7i c1157710g7i);

    void initBulletServices();

    boolean injectBulletTracertCategory(Context context, String str, String str2, String str3);

    void onDogSettingUpdate();

    void onFeedLoadFinish();

    void onGeckoUpdate(JSONObject jSONObject);

    void onSettingsUpdate();

    void onUpdateDogCommonPrams();

    boolean openSchema(Context context, String str, IRouteRequestCallback iRouteRequestCallback, JSONObject jSONObject);

    void sendEventToBulletEventCenter(String str, JSONObject jSONObject);

    void sendEventToLynxView(String str, JSONObject jSONObject);
}
