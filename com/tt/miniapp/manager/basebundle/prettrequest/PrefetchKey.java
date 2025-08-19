package com.tt.miniapp.manager.basebundle.prettrequest;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class PrefetchKey {
    public static final Companion Companion = new Companion();
    public final String appId;
    public final String pagePath;
    public final String url;

    private Object[] getObjects() {
        return new Object[]{this.appId, this.pagePath, this.url};
    }

    public final PrefetchKey copy(String appId, String pagePath, String url) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        Intrinsics.checkNotNullParameter(url, "url");
        return new PrefetchKey(appId, pagePath, url);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PrefetchKey) {
            return CheckNpe.checkEqual(((PrefetchKey) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PrefetchKey:%s,%s,%s", getObjects());
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getPagePath() {
        return this.pagePath;
    }

    public final String getUrl() {
        return this.url;
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", this.appId);
        jSONObject.put("pagePath", this.pagePath);
        jSONObject.put("url", this.url);
        return jSONObject;
    }

    public static final class Companion {
        public final PrefetchKey fromJson(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            String strOptString = json.optString("appId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "json.optString(APP_ID)");
            String strOptString2 = json.optString("pagePath");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "json.optString(PAGE_PATH)");
            String strOptString3 = json.optString("url");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "json.optString(URL)");
            return new PrefetchKey(strOptString, strOptString2, strOptString3);
        }
    }

    public PrefetchKey(String appId, String pagePath, String url) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        Intrinsics.checkNotNullParameter(url, "url");
        this.appId = appId;
        this.pagePath = pagePath;
        this.url = url;
    }
}
