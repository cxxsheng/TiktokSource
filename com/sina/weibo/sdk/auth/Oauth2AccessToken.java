package com.sina.weibo.sdk.auth;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class Oauth2AccessToken {
    public Bundle bundle;
    public String mAccessToken;
    public long mExpiresTime;
    public String mPhoneNum;
    public String mRefreshToken;
    public String mUid;

    public Bundle getBundle() {
        return this.bundle;
    }

    public long getExpiresTime() {
        return this.mExpiresTime;
    }

    public String getPhoneNum() {
        return this.mPhoneNum;
    }

    public String getRefreshToken() {
        return this.mRefreshToken;
    }

    public String getToken() {
        return this.mAccessToken;
    }

    public String getUid() {
        return this.mUid;
    }

    public Oauth2AccessToken() {
        this.mUid = "";
        this.mAccessToken = "";
        this.mRefreshToken = "";
        this.mPhoneNum = "";
    }

    public boolean isSessionValid() {
        return !TextUtils.isEmpty(this.mAccessToken);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uid: ");
        sb.append(this.mUid);
        sb.append(", ");
        sb.append("access_token");
        sb.append(": ");
        sb.append(this.mAccessToken);
        sb.append(", ");
        sb.append("refresh_token");
        sb.append(": ");
        sb.append(this.mRefreshToken);
        sb.append(", ");
        sb.append("phone_num");
        sb.append(": ");
        sb.append(this.mPhoneNum);
        sb.append(", ");
        sb.append("expires_in");
        sb.append(": ");
        sb.append(Long.toString(this.mExpiresTime));
        return StringBuilderCache.release(sb);
    }

    private void setPhoneNum(String str) {
        this.mPhoneNum = str;
    }

    public void setBundle(Bundle bundle) {
        this.bundle = bundle;
    }

    public void setExpiresTime(long j) {
        this.mExpiresTime = j;
    }

    public void setRefreshToken(String str) {
        this.mRefreshToken = str;
    }

    public void setToken(String str) {
        this.mAccessToken = str;
    }

    public void setUid(String str) {
        this.mUid = str;
    }

    public void setExpiresIn(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals("0")) {
            setExpiresTime(System.currentTimeMillis() + (Long.parseLong(str) * 1000));
        }
    }

    public static Oauth2AccessToken parseAccessToken(Bundle bundle) {
        if (bundle != null) {
            Oauth2AccessToken oauth2AccessToken = new Oauth2AccessToken();
            oauth2AccessToken.setUid(getString(bundle, "uid", ""));
            oauth2AccessToken.setToken(getString(bundle, "access_token", ""));
            oauth2AccessToken.setExpiresIn(getString(bundle, "expires_in", ""));
            oauth2AccessToken.setRefreshToken(getString(bundle, "refresh_token", ""));
            oauth2AccessToken.setPhoneNum(getString(bundle, "phone_num", ""));
            oauth2AccessToken.setBundle(bundle);
            return oauth2AccessToken;
        }
        return null;
    }

    public Oauth2AccessToken(String str) {
        this.mUid = "";
        this.mAccessToken = "";
        this.mRefreshToken = "";
        this.mPhoneNum = "";
        if (str != null && str.indexOf("{") >= 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                setUid(jSONObject.optString("uid"));
                setToken(jSONObject.optString("access_token"));
                setExpiresIn(jSONObject.optString("expires_in"));
                setRefreshToken(jSONObject.optString("refresh_token"));
                setPhoneNum(jSONObject.optString("phone_num"));
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static Oauth2AccessToken parseAccessToken(String str) {
        if (!TextUtils.isEmpty(str) && str.indexOf("{") >= 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Oauth2AccessToken oauth2AccessToken = new Oauth2AccessToken();
                oauth2AccessToken.setUid(jSONObject.optString("uid"));
                oauth2AccessToken.setToken(jSONObject.optString("access_token"));
                oauth2AccessToken.setExpiresIn(jSONObject.optString("expires_in"));
                oauth2AccessToken.setRefreshToken(jSONObject.optString("refresh_token"));
                oauth2AccessToken.setPhoneNum(jSONObject.optString("phone_num"));
                return oauth2AccessToken;
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public Oauth2AccessToken(String str, String str2) {
        this.mUid = "";
        this.mRefreshToken = "";
        this.mPhoneNum = "";
        this.mAccessToken = str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mExpiresTime = jCurrentTimeMillis;
        if (str2 != null) {
            this.mExpiresTime = jCurrentTimeMillis + (Long.parseLong(str2) * 1000);
        }
    }

    public static String getString(Bundle bundle, String str, String str2) {
        String string;
        if (bundle != null && (string = bundle.getString(str)) != null) {
            return string;
        }
        return str2;
    }
}
