package com.ss.android.ugc.aweme.frontier.ws;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.MultiProcessSharedProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class WsUrlHelper {
    public static final WsUrlHelper INSTANCE = new WsUrlHelper();
    public static final Pair<String, String> replaceMap = TuplesKt.to("wss", "ws");

    public final String getLanguage() {
        return "";
    }

    private final String getProviderString() {
        return MultiProcessSharedProvider.getMultiprocessShared(AppContextManager.INSTANCE.getApplicationContext()).LIZ("frontier_urls", "");
    }

    @JvmStatic
    public static final List<String> getWsUrlList() {
        ArrayList<String> providerUrls = getProviderUrls();
        if (providerUrls.isEmpty()) {
            providerUrls.add("wss://frontier-aweme.snssdk.com/ws/v2");
        }
        return providerUrls;
    }

    @JvmStatic
    public static final ArrayList<String> getProviderUrls() {
        boolean z;
        ArrayList<String> arrayList = new ArrayList<>();
        String providerString = INSTANCE.getProviderString();
        if (providerString != null && providerString.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                JSONArray jSONArray = new JSONArray(providerString);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArray.optString(i);
                    if (!TextUtils.isEmpty(strOptString)) {
                        arrayList.add(strOptString);
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fro.ws.wsu", "gpro8url", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return arrayList;
    }
}
