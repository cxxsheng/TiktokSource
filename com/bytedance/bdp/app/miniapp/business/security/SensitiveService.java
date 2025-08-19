package com.bytedance.bdp.app.miniapp.business.security;

import X.C477850Iho;
import X.C477860Ihp;
import X.InterfaceC475130IdQ;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface SensitiveService extends IBdpService {
    String decrypt(String str, String str2);

    String desensitizeText(String str);

    void detectAndMaskSensitiveWords(String str, List<String> list, boolean z, DetectionCallback detectionCallback);

    void detectAndReportDetectionResults(AppInfo appInfo, Policy policy, String str, String str2, Integer num, InternalDetectCallback internalDetectCallback);

    void detectSensitiveWords(List<String> list, InterfaceC475130IdQ<C477860Ihp> interfaceC475130IdQ);

    @Deprecated(message = "该接口基本没有调用了")
    void detectSensitiveWords(JSONObject jSONObject, String str, DetectionCallback detectionCallback);

    JSONObject getWordFileInfo();

    boolean isServiceEnable();

    boolean isServiceEnableForThis(String str);

    Chain<Unit> loadServiceIfNeed();

    void maskSensitiveWords(List<String> list, InterfaceC475130IdQ<C477850Iho> interfaceC475130IdQ);

    void onMemoryWarning(int i, int i2);

    void preloadService();

    void updateCorpus();

    void updateSalt(String str, String str2);
}
