package com.sina.weibo.sdk.network.intercept;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.sina.weibo.sdk.net.HttpManager;
import com.sina.weibo.sdk.network.IRequestIntercept;
import com.sina.weibo.sdk.network.IRequestParam;
import com.sina.weibo.sdk.network.exception.InterceptException;
import com.sina.weibo.sdk.sso.WeiboSsoManager;
import com.sina.weibo.sdk.utils.LogUtil;

/* loaded from: classes3.dex */
public class CommonParamInterception implements IRequestIntercept {
    public static String aidInfo;
    public static String appKey;

    @Override // com.sina.weibo.sdk.network.IRequestIntercept
    public boolean needIntercept(IRequestParam iRequestParam, Bundle bundle) {
        return true;
    }

    public static String getTimestamp() {
        return String.valueOf(System.currentTimeMillis() / 1000);
    }

    public static void setAppKey(String str) {
        appKey = str;
    }

    @Override // com.sina.weibo.sdk.network.IRequestIntercept
    public boolean doIntercept(IRequestParam iRequestParam, Bundle bundle) throws InterceptException {
        Bundle postBundle;
        String str;
        if (TextUtils.isEmpty(aidInfo)) {
            aidInfo = WeiboSsoManager.getInstance().getAid(iRequestParam.getContext(), appKey);
        }
        if (!TextUtils.isEmpty(aidInfo)) {
            if (!TextUtils.isEmpty(aidInfo)) {
                bundle.putString("aid", aidInfo);
            }
            if (iRequestParam.getMethod() == IRequestParam.RequestType.GET) {
                postBundle = iRequestParam.getGetBundle();
            } else {
                postBundle = iRequestParam.getPostBundle();
            }
            Object obj = postBundle.get("access_token");
            Object obj2 = postBundle.get("refresh_token");
            Object obj3 = postBundle.get("phone");
            if (obj != null && (obj instanceof String)) {
                str = (String) obj;
            } else if (obj2 != null && (obj2 instanceof String)) {
                str = (String) obj2;
            } else if (obj3 != null && (obj3 instanceof String)) {
                str = (String) obj3;
            } else {
                str = "";
            }
            String timestamp = getTimestamp();
            bundle.putString("oauth_timestamp", timestamp);
            bundle.putString("oauth_sign", HttpManager.getOauthSign(iRequestParam.getContext(), aidInfo, str, appKey, timestamp));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aidInfo);
            sb.append("  ");
            sb.append(timestamp);
            sb.append("  ");
            sb.append(appKey);
            sb.append("   ");
            sb.append(str);
            LogUtil.e("weiboSdk param", StringBuilderCache.release(sb));
            return false;
        }
        throw new InterceptException("aid get error");
    }
}
