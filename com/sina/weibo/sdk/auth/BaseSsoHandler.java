package com.sina.weibo.sdk.auth;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.sina.weibo.sdk.WbSdk;
import com.sina.weibo.sdk.WeiboAppManager;
import com.sina.weibo.sdk.net.WeiboParameters;
import com.sina.weibo.sdk.sso.WeiboSsoManager;
import com.sina.weibo.sdk.utils.LogUtil;
import com.sina.weibo.sdk.utils.NetworkHelper;
import com.sina.weibo.sdk.utils.SecurityHelper;
import com.sina.weibo.sdk.utils.UIUtils;
import com.sina.weibo.sdk.utils.Utility;
import com.sina.weibo.sdk.web.WebRequestType;
import com.sina.weibo.sdk.web.WeiboCallbackManager;
import com.sina.weibo.sdk.web.WeiboSdkWebActivity;
import com.sina.weibo.sdk.web.param.AuthWebViewRequestParam;
import com.xiaomi.mipush.sdk.PushMessageHelper;

/* loaded from: classes3.dex */
public class BaseSsoHandler {
    public WbAuthListener authListener;
    public Context mAuthActivity;
    public final int SSO_TYPE_INVALID = 3;
    public int ssoRequestCode = -1;
    public int ssoRequestType = 3;

    public enum AuthType {
        ALL,
        SsoOnly,
        WebOnly
    }

    public void fillExtraIntent(Intent intent, int i) {
    }

    public boolean isWbAppInstalled() {
        return WbSdk.isWbInstall(this.mAuthActivity);
    }

    public void resetIntentFillData() {
        this.ssoRequestCode = 32973;
    }

    public void startWebAuth() {
        String strGenCallbackKey;
        AuthInfo authInfo = WbSdk.getAuthInfo();
        WeiboParameters weiboParameters = new WeiboParameters(authInfo.getAppKey());
        weiboParameters.put("client_id", authInfo.getAppKey());
        weiboParameters.put("redirect_uri", authInfo.getRedirectUrl());
        weiboParameters.put("scope", authInfo.getScope());
        weiboParameters.put("response_type", "code");
        weiboParameters.put("version", "0041005000");
        weiboParameters.put("luicode", "10000360");
        Oauth2AccessToken accessToken = AccessTokenKeeper.readAccessToken(this.mAuthActivity);
        if (accessToken != null && !TextUtils.isEmpty(accessToken.getToken())) {
            weiboParameters.put("trans_token", accessToken.getToken());
            weiboParameters.put("trans_access_token", accessToken.getToken());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OP_");
        sb.append(authInfo.getAppKey());
        weiboParameters.put("lfid", StringBuilderCache.release(sb));
        String aid = Utility.getAid(this.mAuthActivity, authInfo.getAppKey());
        if (!TextUtils.isEmpty(aid)) {
            weiboParameters.put("aid", aid);
        }
        weiboParameters.put("packagename", authInfo.getPackageName());
        weiboParameters.put("key_hash", authInfo.getKeyHash());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://open.weibo.cn/oauth2/authorize?");
        sb2.append(weiboParameters.encodeUrl());
        String strRelease = StringBuilderCache.release(sb2);
        if (!NetworkHelper.hasInternetPermission(this.mAuthActivity)) {
            UIUtils.showAlert(this.mAuthActivity, "Error", "Application requires permission to access the Internet");
            return;
        }
        if (this.authListener != null) {
            WeiboCallbackManager weiboCallbackManager = WeiboCallbackManager.getInstance();
            strGenCallbackKey = weiboCallbackManager.genCallbackKey();
            weiboCallbackManager.setWeiboAuthListener(strGenCallbackKey, this.authListener);
        } else {
            strGenCallbackKey = null;
        }
        AuthWebViewRequestParam authWebViewRequestParam = new AuthWebViewRequestParam(authInfo, WebRequestType.AUTH, strGenCallbackKey, "微博登录", strRelease, this.mAuthActivity);
        Intent intent = new Intent(this.mAuthActivity, (Class<?>) WeiboSdkWebActivity.class);
        Bundle bundle = new Bundle();
        authWebViewRequestParam.fillBundle(bundle);
        intent.putExtras(bundle);
        AppJumpProxy.startActivity(this.mAuthActivity, intent, TokenCert.with("bpea-auto_create_com_sina_weibo_sdk_auth_BaseSsoHandler_startWebAuth_android_content_Context_startActivity"));
    }

    public void authorize(WbAuthListener wbAuthListener) {
        authorize(32973, wbAuthListener, AuthType.ALL);
    }

    public void authorizeClientSso(WbAuthListener wbAuthListener) {
        authorize(32973, wbAuthListener, AuthType.SsoOnly);
    }

    public void authorizeWeb(WbAuthListener wbAuthListener) {
        authorize(32973, wbAuthListener, AuthType.WebOnly);
    }

    public BaseSsoHandler(Activity activity) {
        this.mAuthActivity = activity;
        WeiboSsoManager.getInstance().init(activity, WbSdk.getAuthInfo().getAppKey());
    }

    public BaseSsoHandler(Context context) {
        this.mAuthActivity = context;
        WeiboSsoManager.getInstance().init(context, WbSdk.getAuthInfo().getAppKey());
    }

    public void startClientAuth(int i) {
        try {
            WbAppInfo wbAppInfo = WeiboAppManager.getInstance(this.mAuthActivity).getWbAppInfo();
            Intent intent = new Intent();
            intent.setClassName(wbAppInfo.getPackageName(), wbAppInfo.getAuthActivityName());
            intent.putExtras(WbSdk.getAuthInfo().getAuthBundle());
            intent.putExtra("_weibo_command_type", 3);
            intent.putExtra("_weibo_transaction", String.valueOf(System.currentTimeMillis()));
            intent.putExtra("aid", Utility.getAid(this.mAuthActivity, WbSdk.getAuthInfo().getAppKey()));
            if (!SecurityHelper.validateAppSignatureForIntent(this.mAuthActivity, intent)) {
                this.authListener.onFailure(new WbConnectErrorMessage("your install weibo app is counterfeit", "8001"));
                return;
            }
            fillExtraIntent(intent, i);
            try {
                AppJumpProxy.startActivityForResult((Activity) this.mAuthActivity, intent, this.ssoRequestCode, TokenCert.with("bpea-auto_create_com_sina_weibo_sdk_auth_BaseSsoHandler_startClientAuth_android_app_Activity_startActivityForResult"));
            } catch (Exception unused) {
                WbAuthListener wbAuthListener = this.authListener;
                if (wbAuthListener != null) {
                    wbAuthListener.onFailure(new WbConnectErrorMessage());
                }
            }
        } catch (Exception unused2) {
        }
    }

    private void authorize(int i, WbAuthListener wbAuthListener, AuthType authType) {
        boolean z;
        resetIntentFillData();
        if (wbAuthListener != null) {
            this.authListener = wbAuthListener;
            if (authType == AuthType.WebOnly) {
                startWebAuth();
                return;
            }
            if (authType == AuthType.SsoOnly) {
                z = true;
            } else {
                z = false;
            }
            WbAppInfo wbAppInfo = WeiboAppManager.getInstance(this.mAuthActivity).getWbAppInfo();
            if (isWbAppInstalled() && wbAppInfo != null) {
                startClientAuth(i);
                return;
            } else if (z) {
                this.authListener.onFailure(new WbConnectErrorMessage());
                return;
            } else {
                startWebAuth();
                return;
            }
        }
        throw new RuntimeException("please set auth listener");
    }

    public void authorizeCallBack(int i, int i2, Intent intent) {
        if (32973 == i) {
            if (i2 == -1) {
                Context context = this.mAuthActivity;
                if (!SecurityHelper.checkResponseAppLegal(context, WeiboAppManager.getInstance(context).getWbAppInfo(), intent)) {
                    this.authListener.onFailure(new WbConnectErrorMessage("your install weibo app is counterfeit", "8001"));
                    return;
                }
                String strSafeString = Utility.safeString(intent.getStringExtra("error"));
                String strSafeString2 = Utility.safeString(intent.getStringExtra(PushMessageHelper.ERROR_TYPE));
                String strSafeString3 = Utility.safeString(intent.getStringExtra("error_description"));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error: ");
                sb.append(strSafeString);
                sb.append(", error_type: ");
                sb.append(strSafeString2);
                sb.append(", error_description: ");
                sb.append(strSafeString3);
                LogUtil.d("BaseSsoHandler", StringBuilderCache.release(sb));
                if (TextUtils.isEmpty(strSafeString) && TextUtils.isEmpty(strSafeString2) && TextUtils.isEmpty(strSafeString3)) {
                    Oauth2AccessToken accessToken = Oauth2AccessToken.parseAccessToken(intent.getExtras());
                    if (accessToken != null && accessToken.isSessionValid()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Login Success! ");
                        sb2.append(accessToken.toString());
                        LogUtil.d("BaseSsoHandler", StringBuilderCache.release(sb2));
                        AccessTokenKeeper.writeAccessToken(this.mAuthActivity, accessToken);
                        this.authListener.onSuccess(accessToken);
                        return;
                    }
                    return;
                }
                if (!"access_denied".equals(strSafeString) && !"OAuthAccessDeniedException".equals(strSafeString)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Login failed: ");
                    sb3.append(strSafeString);
                    LogUtil.d("BaseSsoHandler", StringBuilderCache.release(sb3));
                    this.authListener.onFailure(new WbConnectErrorMessage(strSafeString2, strSafeString3));
                    return;
                }
                LogUtil.d("BaseSsoHandler", "Login canceled by user.");
                this.authListener.cancel();
                return;
            }
            if (i2 == 0) {
                this.authListener.cancel();
            }
        }
    }
}
