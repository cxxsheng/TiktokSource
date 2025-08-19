package com.bytedance.ug.sdk.luckydog.service;

import X.AbstractC1155800g4d;
import android.content.Context;
import com.bytedance.ug.sdk.luckydog.service.model.InjectDataRule;
import com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel;
import com.bytedance.ug.sdk.service.IUgService;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface ILuckyDogService extends IUgService {
    boolean LIZLLL();

    void LJIJI(long j, long j2, String str);

    boolean LJIJJLI();

    boolean LJIL(String str);

    boolean LJJIJ(Context context, String str);

    void LJJJJJL(String str, String str2);

    void LJJJJL(String str, String str2);

    void LJJJLL(String str, String str2, String str3, JSONObject jSONObject, IDoActionCallback iDoActionCallback);

    void LJJLIIIJJIZ(AbstractC1155800g4d abstractC1155800g4d);

    void LJJLIIIJL(String str);

    void addSettingsListener(SettingsListener<JSONObject> settingsListener, boolean z);

    String checkEnableV8Engine(String str);

    void cleanDogPluginInitListener();

    void doActionWithToken(String str, String str2, IDoActionCallback iDoActionCallback);

    boolean enableBulletContainer(String str);

    boolean enableStaticSettingService();

    boolean firstStaticSettingHasRequestBack();

    String getActHash(String str);

    ArrayList<PollSettingsModel.StageConfig> getCurrentPollingSettingsDataByStageName(String str);

    long getCurrentTimeStamp();

    JSONObject getDogInjectSettingsByUrl(String str);

    int getDynamicSettingVersionCode();

    JSONObject getFallbackConfigData(String str);

    JSONObject getInjectDynamicSettingsData(String str, List<InjectDataRule> list);

    JSONObject getInjectPollSettingsData(String str, List<InjectDataRule> list);

    JSONObject getInjectStaticSettingsData(String str, List<InjectDataRule> list);

    int getPollSettingVersionCode();

    int getStaticSettingVersionCode();

    Object getStaticSettingsByKey(String str);

    boolean isABTestKeyHit(String str);

    boolean isDowngradeScheme();

    boolean isEnableTigerBlockRequest();

    int maxTigerBlockRequestTimeout();

    void notifyDogPluginInitListener();

    JSONObject settings();

    void updateStaticSettingFromRedirect();
}
