package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AR7;
import X.C0AR8;
import X.C0B2E;
import X.C21546819Dz;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class HotsoonAd implements C0B2E {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String A;

    @SerializedName("label")
    public String B;

    @SerializedName("display_type")
    public int C;

    @SerializedName("play_track_url_list")
    public List<String> D;

    @SerializedName("playover_track_url_list")
    public List<String> E;

    @SerializedName("effective_play_track_url_list")
    public List<String> F;

    @SerializedName("effective_play_time")
    public int G;

    @SerializedName("use_compound_land_page")
    public boolean H;

    @SerializedName("id")
    public long a;

    @SerializedName("type")
    public String b;

    @SerializedName("log_extra")
    public String c;

    @SerializedName("image_list")
    public List<C0AR7> d;

    @SerializedName("author")
    public C0AR8 e;

    @SerializedName("open_url")
    public String f;

    @SerializedName("web_url")
    public String g;

    @SerializedName("web_title")
    public String h;

    @SerializedName("appleid")
    public String i;

    @SerializedName("package")
    public String j;

    @SerializedName("app_name")
    public String k;

    @SerializedName("download_url")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("hide_if_exists")
    public int f6975m;

    @SerializedName("auto_open")
    public int n;

    @SerializedName("button_text")
    public String o;

    @SerializedName("track_url_list")
    public List<String> p;

    @SerializedName("click_track_url_list")
    public List<String> q;

    @SerializedName("allow_comment")
    public boolean r;

    @SerializedName("allow_dislike")
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("allow_share")
    public boolean f6976t;

    @SerializedName("digg_count")
    public long u;

    @SerializedName("video_info")
    public C21546819Dz v;

    @SerializedName("filter_words")
    public List<Object> w;

    @SerializedName("show_button_seconds")
    public int x;

    @SerializedName("learn_more_bg_color")
    public String y;

    @SerializedName("show_mask_times")
    public int z;

    public final String LIZIZ() {
        return this.o;
    }

    public final int LIZJ() {
        return this.C;
    }

    public final List<C0AR7> LIZLLL() {
        return this.d;
    }

    public final String LJ() {
        return this.B;
    }

    public final String LJFF() {
        return this.A;
    }

    public final String LJI() {
        return this.b;
    }

    public final C21546819Dz LJII() {
        return this.v;
    }

    @Override // X.C0B2E
    public final long getId() {
        return this.a;
    }

    @Override // X.C0B2E
    public final String getMixId() {
        return String.valueOf(this.a);
    }

    public final JSONObject LIZ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_ad_event", 1);
            jSONObject.put("log_extra", this.c);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("refer", str);
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.l.hot40", "buecomp", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }
}
