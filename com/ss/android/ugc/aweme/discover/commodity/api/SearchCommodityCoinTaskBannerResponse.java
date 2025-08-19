package com.ss.android.ugc.aweme.discover.commodity.api;

import X.C1185950grG;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.SearchApiResult;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class SearchCommodityCoinTaskBannerResponse extends SearchApiResult {

    @SerializedName("is_show_banner")
    public Boolean a = Boolean.FALSE;

    @SerializedName("banner")
    public String b;

    @SerializedName("toast")
    public String c;

    @SerializedName("log_extra")
    public Map<String, ? extends Object> d;

    public final String LJJLL() {
        return this.b;
    }

    public final Map<String, Object> LJJZZI() {
        return this.d;
    }

    public final Boolean LJJZZIII() {
        return this.a;
    }

    public final String getToast() {
        return this.c;
    }

    public final C1185950grG LJJLJLI() {
        return LJJZ(this.b);
    }

    public final C1185950grG LJLI() {
        return LJJZ(this.c);
    }

    public static C1185950grG LJJZ(String str) {
        try {
            return (C1185950grG) GsonProtectorUtils.fromJson(new Gson(), str, C1185950grG.class);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.api.sea426", "gcoita", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
