package com.ss.android.ugc.aweme.sandbox.data;

import X.AbstractC21421318lc;
import X.C1440650nU4;
import X.C21421118la;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes40.dex */
public class DevelopApp implements Serializable {

    @SerializedName("appid")
    public String appId;

    @SerializedName("name")
    public String appName;

    @SerializedName("app_type")
    public int appType;

    @SerializedName("version")
    public String appVersion;

    @SerializedName("sandbox")
    public boolean isSandbox;

    public String getAppId() {
        return this.appId;
    }

    public String getAppName() {
        return this.appName;
    }

    public int getAppType() {
        return this.appType;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public boolean getIsSandbox() {
        return this.isSandbox;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DevelopApp{appId='");
        sb.append(this.appId);
        sb.append('\'');
        sb.append(", appName='");
        sb.append(this.appName);
        sb.append('\'');
        sb.append(", appVersion='");
        sb.append(this.appVersion);
        sb.append('\'');
        sb.append(", isSandbox='");
        sb.append(this.isSandbox);
        sb.append('\'');
        sb.append(", appType='");
        sb.append(this.appType);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setAppType(int i) {
        this.appType = i;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setIsSandbox(boolean z) {
        this.isSandbox = z;
    }

    public static DevelopApp fromAuthInfo(AbstractC21421318lc abstractC21421318lc) {
        DevelopApp developApp = new DevelopApp();
        developApp.setAppId(abstractC21421318lc.LIZJ);
        developApp.setAppName(abstractC21421318lc.LIZIZ);
        developApp.setAppVersion(abstractC21421318lc.LJI);
        developApp.setIsSandbox(abstractC21421318lc instanceof C21421118la);
        developApp.setAppType(abstractC21421318lc.LIZ());
        return developApp;
    }

    public String toUri(String str) {
        C1440650nU4 c1440650nU4 = new C1440650nU4(str);
        c1440650nU4.LIZLLL("appid", this.appId);
        c1440650nU4.LIZLLL("name", this.appName);
        c1440650nU4.LIZLLL("version", this.appVersion);
        c1440650nU4.LIZIZ("app_type", this.appType);
        if (this.isSandbox) {
            c1440650nU4.LIZLLL("sandbox", "true");
        } else {
            c1440650nU4.LIZLLL("sandbox", "false");
        }
        return c1440650nU4.LJ();
    }

    public static DevelopApp fromUriData(Uri uri) {
        DevelopApp developApp = new DevelopApp();
        try {
            developApp.setAppId(uri.getQueryParameter("appid"));
            developApp.setAppName(uri.getQueryParameter("name"));
            developApp.setAppVersion(uri.getQueryParameter("version"));
            String queryParameter = uri.getQueryParameter("sandbox");
            if (queryParameter != null) {
                developApp.setIsSandbox(queryParameter.equals("true"));
            }
            String queryParameter2 = uri.getQueryParameter("app_type");
            if (queryParameter2 != null) {
                developApp.setAppType(Integer.parseInt(queryParameter2));
                return developApp;
            }
            developApp.setAppType(0);
            return developApp;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.san.dat.dev23", "furid", "java/lang/Exception", ProfileManager.VERSION);
            return developApp;
        }
    }
}
