package com.ss.avframework.livestreamv2.core;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.utils.TEBundle;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class GameLauncherParameter extends TEBundle {
    public WeakReference<Activity> mActivityWeakReference;
    public JSONObject mLaunchOpt;
    public final String mSchemaKey;

    public JSONObject getLaunchOpt() {
        return this.mLaunchOpt;
    }

    public GameLauncherParameter() {
        this.mSchemaKey = "schema";
    }

    public Activity getActivity() {
        WeakReference<Activity> weakReference = this.mActivityWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public String getSchema() {
        if (contains("schema")) {
            return getString("schema");
        }
        return null;
    }

    public boolean isTest() {
        if (contains("game-test") && getBool("game-test")) {
            return true;
        }
        return false;
    }

    @Override // com.ss.avframework.utils.TEBundle
    public String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(",activity(");
        sb.append(this.mActivityWeakReference);
        sb.append("),launchOpt:");
        JSONObject jSONObject = this.mLaunchOpt;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return StringBuilderCache.release(sb);
    }

    public GameLauncherParameter setLaunchOpt(JSONObject jSONObject) {
        this.mLaunchOpt = jSONObject;
        return this;
    }

    public GameLauncherParameter(TEBundle tEBundle) {
        super(tEBundle);
        this.mSchemaKey = "schema";
    }

    public GameLauncherParameter setActivity(Activity activity) {
        this.mActivityWeakReference = new WeakReference<>(activity);
        return this;
    }

    public GameLauncherParameter setSchema(String str) {
        if (str != null) {
            setString("schema", str);
        }
        return this;
    }

    public GameLauncherParameter setTest(boolean z) {
        setBool("game-test", z);
        return this;
    }
}
