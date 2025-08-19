package com.bytedance.bdp.serviceapi.hostimpl.account;

import android.os.Bundle;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;

/* loaded from: classes4.dex */
public class UserInfoFlavor {
    public static BdpUserInfo fromBundle(Bundle bundle) {
        BdpUserInfo bdpUserInfo = new BdpUserInfo();
        if (bundle != null) {
            bdpUserInfo.avatarUrl = bundle.getString("avatarUrl", "");
            bdpUserInfo.nickName = bundle.getString("nickName", "");
            bdpUserInfo.gender = bundle.getString("gender", "");
            bdpUserInfo.language = bundle.getString("language", "");
            bdpUserInfo.country = bundle.getString("country", "");
            bdpUserInfo.isLogin = bundle.getBoolean("isLogin", false);
            bdpUserInfo.userId = bundle.getString("userId", "");
            bdpUserInfo.secUID = bundle.getString("sec_uid", "");
            bdpUserInfo.sessionId = bundle.getString("sessionId", "");
            bdpUserInfo.phoneNum = bundle.getString("phone_num", "");
        }
        return bdpUserInfo;
    }

    public static Bundle toBundle(BdpUserInfo bdpUserInfo) {
        Bundle bundle = new Bundle();
        if (bdpUserInfo != null) {
            bundle.putString("avatarUrl", bdpUserInfo.avatarUrl);
            bundle.putString("nickName", bdpUserInfo.nickName);
            bundle.putString("gender", bdpUserInfo.gender);
            bundle.putString("language", bdpUserInfo.language);
            bundle.putString("country", bdpUserInfo.country);
            bundle.putBoolean("isLogin", bdpUserInfo.isLogin);
            bundle.putString("userId", bdpUserInfo.userId);
            bundle.putString("sec_uid", bdpUserInfo.secUID);
            bundle.putString("sessionId", bdpUserInfo.sessionId);
            bundle.putString("phone_num", bdpUserInfo.phoneNum);
        }
        return bundle;
    }
}
