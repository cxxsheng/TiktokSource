package com.tt.miniapp.manager;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public class UserInfoManagerFlavor {

    public static class UserInfo {
        public static final UserInfo EMPTY = new UserInfo();
        public String authInfo;
        public String avatarUrl;
        public String country;
        public String gender;
        public boolean isLogin;
        public boolean isVerified;
        public String language;
        public String nickName;
        public String secUID;
        public String sessionId;
        public String userId;

        public UserInfo() {
        }

        public boolean noSessionOnWhenLogin() {
            if (this.isLogin && TextUtils.isEmpty(this.sessionId)) {
                return true;
            }
            return false;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UserInfo{avatarUrl='");
            sb.append(this.avatarUrl);
            sb.append('\'');
            sb.append(", nickName='");
            sb.append(this.nickName);
            sb.append('\'');
            sb.append(", gender='");
            sb.append(this.gender);
            sb.append('\'');
            sb.append(", language='");
            sb.append(this.language);
            sb.append('\'');
            sb.append(", country='");
            sb.append(this.country);
            sb.append('\'');
            sb.append(", isLogin=");
            sb.append(this.isLogin);
            sb.append(", userId='");
            sb.append(this.userId);
            sb.append('\'');
            sb.append(", sec_uid='");
            sb.append(this.secUID);
            sb.append('\'');
            sb.append(", sessionId='");
            sb.append(this.sessionId);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public UserInfo(Bundle bundle) {
            if (bundle == null) {
                return;
            }
            this.avatarUrl = bundle.getString("avatarUrl");
            this.nickName = bundle.getString("nickName");
            this.gender = bundle.getString("gender");
            this.country = bundle.getString("country");
            this.isLogin = bundle.getBoolean("isLogin");
            this.language = bundle.getString("language");
            this.sessionId = bundle.getString("sessionId");
            this.userId = bundle.getString("userId");
            this.secUID = bundle.getString("sec_uid");
            this.isVerified = bundle.getBoolean("isVerified");
            this.authInfo = bundle.getString("authInfo");
        }
    }
}
