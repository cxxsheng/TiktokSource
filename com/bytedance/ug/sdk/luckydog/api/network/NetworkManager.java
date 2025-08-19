package com.bytedance.ug.sdk.luckydog.api.network;

import X.C151N;
import X.C151U;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogUtils;
import com.bytedance.ug.sdk.luckydog.tokenunion.TokenUnionSDK;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes19.dex */
public class NetworkManager {
    public static volatile NetworkManager LIZIZ;
    public static final List<String> LIZJ = Arrays.asList("/invoke/getCaseList", "/invoke/getProductionList", "/invoke/getGroupCaseList", "/invoke/createReport");
    public HashMap<String, Long> LIZ;

    public static NetworkManager getInstance() {
        if (LIZIZ == null) {
            synchronized (NetworkManager.class) {
                if (LIZIZ == null) {
                    LIZIZ = new NetworkManager();
                }
            }
        }
        return LIZIZ;
    }

    public static void LIZ(Map map) {
        LuckyDogLogger.i("NetworkManager", "putCommonParams called");
        if (map == null) {
            map = new HashMap();
        }
        TokenUnionSDK.putCommonParams(map);
        map.put("luckydog_sdk_version", LuckyDogUtils.getLuckyDogSdkVersionName());
        map.put("luckydog_api_version", LuckyDogUtils.getLuckyDogApiVersionName());
        C151U c151u = C151N.LIZ;
        map.put("static_settings_version", String.valueOf(C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.STATIC)));
        map.put("dynamic_settings_version", String.valueOf(C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.DYNAMIC)));
        map.put("polling_settings_version", String.valueOf(C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.POLL)));
    }

    public String addCommonParams(String str) throws UnsupportedEncodingException {
        String strEncode;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str);
        if (sb.toString().indexOf(63) < 0) {
            sb.append("?");
        } else {
            sb.append("&");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (LuckyDogApiConfigManager.INSTANCE.isDebug()) {
            boolean z = false;
            int i = 0;
            while (true) {
                List<String> list = LIZJ;
                if (i >= list.size()) {
                    break;
                }
                if (str.contains(list.get(i))) {
                    z = true;
                    break;
                }
                i++;
            }
            if (z) {
                return sb.toString();
            }
        }
        TokenUnionSDK.putCommonParams(linkedHashMap);
        linkedHashMap.put("luckydog_sdk_version", LuckyDogUtils.getLuckyDogSdkVersionName());
        linkedHashMap.put("luckydog_api_version", LuckyDogUtils.getLuckyDogApiVersionName());
        C151U c151u = C151N.LIZ;
        linkedHashMap.put("static_settings_version", String.valueOf(C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.STATIC)));
        linkedHashMap.put("dynamic_settings_version", String.valueOf(C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.DYNAMIC)));
        linkedHashMap.put("polling_settings_version", String.valueOf(C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.POLL)));
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String strEncode2 = null;
            try {
                strEncode = URLEncoder.encode((String) pair.first, "UTF-8");
            } catch (UnsupportedEncodingException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.url6", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                strEncode = null;
            }
            String str2 = (String) pair.second;
            if (str2 == null) {
                strEncode2 = "";
            } else {
                try {
                    strEncode2 = URLEncoder.encode(str2, "UTF-8");
                } catch (UnsupportedEncodingException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.api.uti.url6", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                }
            }
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append(strEncode);
            sb2.append("=");
            sb2.append(strEncode2);
        }
        sb.append(sb2.toString());
        return sb.toString();
    }
}
