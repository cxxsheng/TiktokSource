package com.bytedance.ug.sdk.luckyhost.api.api;

import X.InterfaceC1150930fwm;
import X.InterfaceC1150950fwo;
import X.InterfaceC1152990g06;
import X.InterfaceC1154250g28;
import X.InterfaceC1154720g2t;
import X.InterfaceC1154730g2u;
import X.InterfaceC1154740g2v;
import X.InterfaceC1154820g33;
import X.InterfaceC1155220g3h;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.sdk.bridge.api.BridgeMonitorInterceptor;
import com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface ILuckyCatService {
    void checkForeground();

    void checkInviteCode();

    boolean checkInviteCode(String str);

    void executeGet(String str, InterfaceC1155220g3h interfaceC1155220g3h);

    void executeGet(String str, Map<String, String> map, InterfaceC1155220g3h interfaceC1155220g3h);

    void executePost(String str, JSONObject jSONObject, InterfaceC1155220g3h interfaceC1155220g3h);

    BridgeMonitorInterceptor getBridgeMonitorInterceptor();

    String getGeckoOfflinePath(String str);

    InterfaceC1154250g28 getH5TaskTabFragment();

    Object getLuckyCatBulletPackageBundle();

    List<Class<? extends XBridgeMethod>> getLuckyCatXBridges(boolean z);

    ILuckyLynxView getLuckyLynxView(Context context);

    InterfaceC1154250g28 getLynxTaskTabFragment();

    void getReward(String str, JSONObject jSONObject, InterfaceC1152990g06 interfaceC1152990g06);

    void getTaskList(String str, InterfaceC1155220g3h interfaceC1155220g3h);

    InterfaceC1154250g28 getTaskTabFragment();

    InterfaceC1154250g28 getTaskTabFragment(String str);

    InterfaceC1154720g2t getTimerTask(InterfaceC1154740g2v interfaceC1154740g2v);

    void getUserInfo(InterfaceC1154730g2u interfaceC1154730g2u);

    boolean hadShowBigRedPacket();

    void initLuckyCatLynxServices();

    boolean isTigerBlockRequest();

    void onListenStatusChange(String str);

    void onLynxPluginReady();

    void openLuckCatProjectMode(Activity activity);

    boolean openLuckyCatLynxPageWithInitData(Context context, String str, JSONObject jSONObject);

    void registerXBridges(List<Class<? extends XBridgeMethod>> list);

    void removeRedPacketRequestCallback();

    void requestRedPacketActivityData(InterfaceC1154820g33 interfaceC1154820g33);

    void requestRedPacketActivityData(InterfaceC1154820g33 interfaceC1154820g33, HashMap<String, String> map);

    void sendEventToLuckyCatWebView(String str, JSONObject jSONObject);

    void sendEventToLynxView(String str, JSONObject jSONObject);

    void setFissionEnable(boolean z);

    void setRedPacketRequestCallback(InterfaceC1150950fwo interfaceC1150950fwo);

    boolean tryShowBigRedPacket(Activity activity, InterfaceC1150930fwm interfaceC1150930fwm);

    void tryUpdatePageUrlConfig();
}
