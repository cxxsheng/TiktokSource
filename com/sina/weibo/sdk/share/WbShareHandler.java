package com.sina.weibo.sdk.share;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.sina.weibo.sdk.WbSdk;
import com.sina.weibo.sdk.WeiboAppManager;
import com.sina.weibo.sdk.api.StoryMessage;
import com.sina.weibo.sdk.api.WeiboMultiMessage;
import com.sina.weibo.sdk.auth.AccessTokenKeeper;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.sina.weibo.sdk.auth.WbAppInfo;
import com.sina.weibo.sdk.utils.FileUtils;
import com.sina.weibo.sdk.utils.LogUtil;
import com.sina.weibo.sdk.utils.MD5;
import com.sina.weibo.sdk.utils.Utility;
import com.sina.weibo.sdk.web.WebRequestType;
import com.sina.weibo.sdk.web.param.ShareWebViewRequestParam;

/* loaded from: classes3.dex */
public class WbShareHandler {
    public Activity context;
    public boolean hasRegister;
    public int progressColor = -1;
    public int progressId = -1;

    public boolean supportMulti() {
        return false;
    }

    public boolean isWbAppInstalled() {
        return WbSdk.isWbInstall(this.context);
    }

    public boolean registerApp() {
        sendBroadcast(this.context, "com.sina.weibo.sdk.Intent.ACTION_WEIBO_REGISTER", WbSdk.getAuthInfo().getAppKey(), null, null);
        this.hasRegister = true;
        return true;
    }

    public void setProgressColor(int i) {
        this.progressColor = i;
    }

    public void setProgressId(int i) {
        this.progressId = i;
    }

    public WbShareHandler(Activity activity) {
        this.context = activity;
    }

    private void startClientShare(WeiboMultiMessage weiboMultiMessage) {
        Bundle bundle = new Bundle();
        bundle.putInt("_weibo_command_type", 1);
        bundle.putString("_weibo_transaction", String.valueOf(System.currentTimeMillis()));
        bundle.putLong("callbackId", 0L);
        weiboMultiMessage.toBundle(bundle);
        bundle.putAll(bundle);
        Intent intent = new Intent();
        intent.setClass(this.context, WbShareTransActivity.class);
        intent.putExtra("startFlag", 0);
        intent.putExtra("startActivity", this.context.getClass().getName());
        intent.putExtra("progressColor", this.progressColor);
        intent.putExtra("progressId", this.progressId);
        intent.putExtras(bundle);
        try {
            AppJumpProxy.startActivityForResult(this.context, intent, 1, TokenCert.with("bpea-auto_create_com_sina_weibo_sdk_share_WbShareHandler_startClientShare_android_app_Activity_startActivityForResult"));
        } catch (Exception e) {
            LogUtil.v("weibo sdk error ", e.toString());
        }
    }

    public void shareToStory(StoryMessage storyMessage) {
        Uri imageUri = storyMessage.getImageUri();
        Uri videoUri = storyMessage.getVideoUri();
        if ((imageUri != null && FileUtils.isImageFile(this.context, imageUri)) || (videoUri != null && FileUtils.isVideoFile(this.context, videoUri))) {
            Intent intent = new Intent();
            intent.putExtra("_weibo_message_stroy", storyMessage);
            intent.putExtra("startActivity", this.context.getClass().getName());
            intent.putExtra("startPackage", WeiboAppManager.getInstance(this.context).getWbAppInfo().getPackageName());
            intent.putExtra("progressColor", this.progressColor);
            intent.putExtra("progressId", this.progressId);
            intent.putExtra("startFlag", 0);
            intent.setClass(this.context, WbShareToStoryActivity.class);
            AppJumpProxy.startActivityForResult(this.context, intent, 1, TokenCert.with("bpea-auto_create_com_sina_weibo_sdk_share_WbShareHandler_shareToStory_android_app_Activity_startActivityForResult"));
            return;
        }
        throw new IllegalStateException("File only can be Image or Video. ");
    }

    private void startWebShare(WeiboMultiMessage weiboMultiMessage) {
        LogUtil.i("Share", "startWebShare");
        Intent intent = new Intent(this.context, (Class<?>) WbShareTransActivity.class);
        String packageName = this.context.getPackageName();
        ShareWebViewRequestParam shareWebViewRequestParam = new ShareWebViewRequestParam(WbSdk.getAuthInfo(), WebRequestType.SHARE, "", 1, "微博分享", null, this.context);
        shareWebViewRequestParam.setContext(this.context);
        shareWebViewRequestParam.setHashKey("");
        shareWebViewRequestParam.setPackageName(packageName);
        Oauth2AccessToken accessToken = AccessTokenKeeper.readAccessToken(this.context);
        if (accessToken != null && !TextUtils.isEmpty(accessToken.getToken())) {
            shareWebViewRequestParam.setToken(accessToken.getToken());
        }
        shareWebViewRequestParam.setMultiMessage(weiboMultiMessage);
        Bundle bundle = new Bundle();
        shareWebViewRequestParam.fillBundle(bundle);
        intent.putExtras(bundle);
        intent.putExtra("startFlag", 0);
        intent.putExtra("startActivity", this.context.getClass().getName());
        intent.putExtra("startAction", "com.sina.weibo.sdk.action.ACTION_WEIBO_ACTIVITY");
        intent.putExtra("gotoActivity", "com.sina.weibo.sdk.web.WeiboSdkWebActivity");
        AppJumpProxy.startActivityForResult(this.context, intent, 1, TokenCert.with("bpea-auto_create_com_sina_weibo_sdk_share_WbShareHandler_startWebShare_android_app_Activity_startActivityForResult"));
    }

    public void doResultIntent(Intent intent, WbShareCallback wbShareCallback) {
        Bundle extras;
        if (wbShareCallback == null || intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        int i = extras.getInt("_weibo_resp_errcode", -1);
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    wbShareCallback.onWbShareFail();
                    return;
                }
                return;
            }
            wbShareCallback.onWbShareCancel();
            return;
        }
        wbShareCallback.onWbShareSuccess();
    }

    public void shareMessage(WeiboMultiMessage weiboMultiMessage, boolean z) {
        if (this.hasRegister) {
            if (!WbSdk.isWbInstall(this.context)) {
                if (z) {
                    return;
                }
            } else if (z) {
                startClientShare(weiboMultiMessage);
                return;
            }
            WbAppInfo wbAppInfo = WeiboAppManager.getInstance(this.context).getWbAppInfo();
            if (WbSdk.isWbInstall(this.context) && wbAppInfo != null && wbAppInfo.getSupportVersion() > 10000) {
                startClientShare(weiboMultiMessage);
                return;
            } else {
                startWebShare(weiboMultiMessage);
                return;
            }
        }
        throw new RuntimeException("please call WbShareHandler.registerApp(),before use share function");
    }

    private void sendBroadcast(Context context, String str, String str2, String str3, Bundle bundle) {
        Intent intent = new Intent(str);
        String packageName = context.getPackageName();
        intent.putExtra("_weibo_sdkVersion", "0041005000");
        intent.putExtra("_weibo_appPackage", packageName);
        intent.putExtra("_weibo_appKey", str2);
        intent.putExtra("_weibo_flag", 538116905);
        intent.putExtra("_weibo_sign", MD5.hexdigest(Utility.getSign(context, packageName)));
        if (!TextUtils.isEmpty(str3)) {
            intent.setPackage(str3);
        }
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        context.sendBroadcast(intent, "com.sina.weibo.permission.WEIBO_SDK_PERMISSION");
    }
}
