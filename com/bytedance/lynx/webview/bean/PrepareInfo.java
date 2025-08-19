package com.bytedance.lynx.webview.bean;

import X.C21701119pe;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.SdkSharedPrefs;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.lynx.webview.util.CoreLifeCycle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes41.dex */
public final class PrepareInfo extends C21701119pe {
    public final String c;
    public final String d;
    public final String e;
    public long f;
    public final Source g;

    public enum Source {
        SETTING,
        BUILTIN,
        ASSET_DEBUG,
        DEBUG_PAGE
    }

    @Override // X.C21701119pe
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrepareInfo{mSourceUrl='");
        sb.append(this.c);
        sb.append('\'');
        sb.append(", mHostAbi='");
        sb.append(this.d);
        sb.append('\'');
        sb.append(", mSignature='");
        sb.append(this.e);
        sb.append('\'');
        sb.append(", mDelayMs=");
        sb.append(this.f);
        sb.append(", mSource=");
        sb.append(this.g);
        sb.append(", mCoreMd5=");
        sb.append(this.b);
        sb.append(", mCoreVersino=");
        sb.append(this.a);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public PrepareInfo(String str, String str2, Source source, String str3, String str4, String str5, long j) throws JSONException {
        super(str, str2);
        this.g = source;
        this.c = str3;
        this.e = str4;
        this.d = str5;
        this.f = j;
        if (!TextUtils.isEmpty(str) && !LIZIZ()) {
            SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
            sdkSharedPrefs.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("effect_begin_time_");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (!sdkSharedPrefs.LIZIZ.contains(strRelease)) {
                Map<String, ?> all = sdkSharedPrefs.LIZIZ.getAll();
                ArrayList arrayList = new ArrayList(6);
                Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (key != null && key.startsWith("effect_begin_time_")) {
                        arrayList.add(key);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    sdkSharedPrefs.LIZIZ.edit().remove((String) it2.next());
                }
                sdkSharedPrefs.LIZIZ.edit().apply();
                sdkSharedPrefs.LIZIZ.edit().putLong(strRelease, System.currentTimeMillis()).apply();
            }
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            CoreLifeCycle.LIZIZ = str;
            try {
                CoreLifeCycle.LIZ.put("setting_info", lValueOf);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.CoreLifeCycle", "setPhaseEvent", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }
}
