package com.sina.weibo.sdk.network.base;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes3.dex */
public class WbUserInfoHelper {
    public static WbUserInfoHelper userInfoHelper;
    public WbUserInfo userInfo;

    public void clearUserInfo() {
        this.userInfo = null;
    }

    public static WbUserInfoHelper getInstance() {
        if (userInfoHelper == null) {
            userInfoHelper = new WbUserInfoHelper();
        }
        return userInfoHelper;
    }

    public WbUserInfo getUserInfo(Context context) {
        if (context == null) {
            return null;
        }
        if (this.userInfo == null) {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "wb_sdk_user_key", 0);
            String string = sharedPreferences.getString("uid", null);
            String string2 = sharedPreferences.getString("gsid", null);
            String string3 = sharedPreferences.getString("token", null);
            if (!TextUtils.isEmpty(string2)) {
                this.userInfo = new WbUserInfo(string2, string, string3);
            }
        }
        return this.userInfo;
    }
}
