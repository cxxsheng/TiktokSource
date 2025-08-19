package com.sina.weibo.sdk.share;

import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.sina.weibo.sdk.WbSdk;
import com.sina.weibo.sdk.WeiboAppManager;
import com.sina.weibo.sdk.api.StoryObject;
import com.sina.weibo.sdk.api.WeiboMultiMessage;
import com.sina.weibo.sdk.auth.WbAppInfo;
import com.sina.weibo.sdk.utils.LogUtil;
import com.sina.weibo.sdk.utils.MD5;
import com.sina.weibo.sdk.utils.Utility;
import com.sina.weibo.sdk.web.view.WbSdkProgressBar;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;

/* loaded from: classes3.dex */
public class WbShareTransActivity extends BaseActivity {
    public CopyResourceTask copyResourceTask;
    public boolean flag;
    public Handler handler;
    public FrameLayout rootLayout;

    public void com_sina_weibo_sdk_share_WbShareTransActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_sina_weibo_sdk_share_WbShareTransActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_sina_weibo_sdk_share_WbShareTransActivity__onStop$___twin___() {
        super.onStop();
    }

    public void com_sina_weibo_sdk_share_WbShareTransActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_sina_weibo_sdk_share_WbShareTransActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_sina_weibo_sdk_share_WbShareTransActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_sina_weibo_sdk_share_WbShareTransActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_sina_weibo_sdk_share_WbShareTransActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_sina_weibo_sdk_share_WbShareTransActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.sina.weibo.sdk.share.BaseActivity, android.app.Activity
    public void onStop() {
        com_sina_weibo_sdk_share_WbShareTransActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public WbShareTransActivity() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: com.sina.weibo.sdk.share.WbShareTransActivity.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_sina_weibo_sdk_share_WbShareTransActivity$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_sina_weibo_sdk_share_WbShareTransActivity$1_fork_by_async_handleMessage(Message message) {
                super.handleMessage(message);
                WbShareTransActivity.this.sendCallback(1);
            }
        };
        QmiHandler.setName2(transmitHandler, "WbShareTransActivity_<init>_handler");
        this.handler = transmitHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.view.View] */
    private void initView() {
        WbSdkProgressBar wbSdkProgressBar;
        int intExtra = getIntent().getIntExtra("progressColor", -1);
        int intExtra2 = getIntent().getIntExtra("progressId", -1);
        this.rootLayout = new FrameLayout(this);
        if (intExtra2 != -1) {
            try {
                wbSdkProgressBar = ((LayoutInflater) getSystemService("layout_inflater")).inflate(intExtra2, (ViewGroup) null);
            } catch (Exception unused) {
                wbSdkProgressBar = new WbSdkProgressBar(this);
            }
        } else {
            WbSdkProgressBar wbSdkProgressBar2 = new WbSdkProgressBar(this);
            wbSdkProgressBar = wbSdkProgressBar2;
            if (intExtra != -1) {
                wbSdkProgressBar2.setProgressColor(intExtra);
                wbSdkProgressBar = wbSdkProgressBar2;
            }
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.rootLayout.addView(wbSdkProgressBar, layoutParams);
        this.rootLayout.setBackgroundColor(855638016);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.remove("startFlag");
    }

    private void checkSource(Intent intent) {
        try {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                finish();
                return;
            }
            WeiboMultiMessage weiboMultiMessage = new WeiboMultiMessage();
            weiboMultiMessage.toObject(extras);
            transPicAndVideoResource(weiboMultiMessage);
        } catch (Exception unused) {
            finish();
        }
    }

    public static void com_sina_weibo_sdk_share_WbShareTransActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(WbShareTransActivity wbShareTransActivity) {
        wbShareTransActivity.com_sina_weibo_sdk_share_WbShareTransActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(wbShareTransActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
    }

    public static void com_sina_weibo_sdk_share_WbShareTransActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(WbShareTransActivity wbShareTransActivity) {
        com_sina_weibo_sdk_share_WbShareTransActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(wbShareTransActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(wbShareTransActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    public static void com_sina_weibo_sdk_share_WbShareTransActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(WbShareTransActivity wbShareTransActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(wbShareTransActivity);
        wbShareTransActivity.com_sina_weibo_sdk_share_WbShareTransActivity__onResume$___twin___();
    }

    public static void com_sina_weibo_sdk_share_WbShareTransActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(WbShareTransActivity wbShareTransActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(wbShareTransActivity);
        wbShareTransActivity.com_sina_weibo_sdk_share_WbShareTransActivity__onStart$___twin___();
    }

    @Override // com.sina.weibo.sdk.share.BaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchFieldException, SecurityException {
        super.onCreate(bundle);
        initView();
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        if (intent.getIntExtra("startFlag", -1) != 0) {
            finish();
        } else {
            checkSource(intent);
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        LogUtil.i("Share", "startTransActivity.onNewIntent()");
        Handler handler = this.handler;
        if (handler != null) {
            QmiHandler.removeMessages2(handler, 0);
            this.handler = null;
        }
        setResult(-1, intent);
        finish();
    }

    private void transPicAndVideoResource(WeiboMultiMessage weiboMultiMessage) {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, this.rootLayout);
        if (weiboMultiMessage.multiImageObject == null && weiboMultiMessage.videoSourceObject == null) {
            gotoWeiboComposer(weiboMultiMessage);
            return;
        }
        CopyResourceTask copyResourceTask = this.copyResourceTask;
        if (copyResourceTask != null) {
            copyResourceTask.cancel(true);
        }
        CopyResourceTask copyResourceTask2 = new CopyResourceTask(this, new TransResourceCallback() { // from class: com.sina.weibo.sdk.share.WbShareTransActivity.2
            @Override // com.sina.weibo.sdk.share.TransResourceCallback
            public void onTransFinish(StoryObject storyObject) {
            }

            @Override // com.sina.weibo.sdk.share.TransResourceCallback
            public void onTransFinish(TransResourceResult transResourceResult) {
                WbShareTransActivity.this.rootLayout.setVisibility(4);
                if (transResourceResult != null && transResourceResult.transDone) {
                    WbShareTransActivity.this.gotoWeiboComposer(transResourceResult.message);
                } else {
                    WbShareTransActivity.this.sendCallback(2);
                }
            }
        });
        this.copyResourceTask = copyResourceTask2;
        AsyncTaskHook.execute(copyResourceTask2, weiboMultiMessage);
    }

    public void sendCallback(int i) {
        FrameLayout frameLayout = this.rootLayout;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        try {
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putInt("_weibo_resp_errcode", i);
            intent.putExtras(bundle);
            setResult(-1, intent);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        Handler handler = this.handler;
        if (handler != null) {
            QmiHandler.removeMessages2(handler, 0);
            this.handler = null;
        }
        finish();
    }

    public void gotoWeiboComposer(WeiboMultiMessage weiboMultiMessage) {
        LogUtil.d("Share", "gotoWeiboComposer");
        Intent intent = getIntent();
        this.flag = true;
        try {
            intent.putExtra("startFlag", -1);
            Intent intent2 = new Intent("com.sina.weibo.sdk.action.ACTION_WEIBO_ACTIVITY");
            Bundle extras = intent.getExtras();
            weiboMultiMessage.toBundle(extras);
            intent2.putExtras(extras);
            String packageName = getPackageName();
            intent2.putExtra("_weibo_sdkVersion", "0041005000");
            intent2.putExtra("_weibo_appPackage", packageName);
            intent2.putExtra("_weibo_appKey", WbSdk.getAuthInfo().getAppKey());
            intent2.putExtra("_weibo_flag", 538116905);
            intent2.putExtra("_weibo_sign", MD5.hexdigest(Utility.getSign(this, packageName)));
            String stringExtra = intent.getStringExtra("gotoActivity");
            if (!TextUtils.isEmpty(stringExtra) && "com.sina.weibo.sdk.web.WeiboSdkWebActivity".equals(stringExtra)) {
                intent2.setClassName(this, "com.sina.weibo.sdk.web.WeiboSdkWebActivity");
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this, intent2, 765);
            } else {
                if (WbSdk.isWbInstall(this)) {
                    WbAppInfo wbAppInfo = WeiboAppManager.getInstance(this).getWbAppInfo();
                    if (wbAppInfo != null) {
                        intent2.setPackage(wbAppInfo.getPackageName());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this, intent2, 765);
                        return;
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this, intent2, 765);
                        return;
                    }
                }
                sendCallback(2);
            }
        } catch (Exception unused) {
            sendCallback(2);
        }
    }

    public boolean com_sina_weibo_sdk_share_WbShareTransActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        if (i == 4) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void com_sina_weibo_sdk_share_WbShareTransActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Handler handler = this.handler;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(0, 100L);
        }
    }

    public static boolean com_sina_weibo_sdk_share_WbShareTransActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(WbShareTransActivity wbShareTransActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), wbShareTransActivity.getClass().getName(), null);
        }
        return wbShareTransActivity.com_sina_weibo_sdk_share_WbShareTransActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public static void com_sina_weibo_sdk_share_WbShareTransActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(WbShareTransActivity wbShareTransActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(wbShareTransActivity.getClass().getSimpleName());
        }
        wbShareTransActivity.com_sina_weibo_sdk_share_WbShareTransActivity__onActivityResult$___twin___(i, i2, intent);
    }
}
