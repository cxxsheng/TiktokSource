package com.sina.weibo.sdk.share;

import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.sina.weibo.sdk.WbSdk;
import com.sina.weibo.sdk.api.StoryMessage;
import com.sina.weibo.sdk.api.StoryObject;
import com.sina.weibo.sdk.utils.LogUtil;
import com.sina.weibo.sdk.web.view.WbSdkProgressBar;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;

/* loaded from: classes3.dex */
public class WbShareToStoryActivity extends BaseActivity {
    public String callbackActivity;
    public View progressBar;
    public int progressColor = -1;
    public int progressId = -1;
    public FrameLayout rootLayout;
    public SaveFileTask saveFileTask;

    public boolean com_sina_weibo_sdk_share_WbShareToStoryActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_sina_weibo_sdk_share_WbShareToStoryActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_sina_weibo_sdk_share_WbShareToStoryActivity__onStop$___twin___() {
        super.onStop();
    }

    public void com_sina_weibo_sdk_share_WbShareToStoryActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_sina_weibo_sdk_share_WbShareToStoryActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_sina_weibo_sdk_share_WbShareToStoryActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_sina_weibo_sdk_share_WbShareToStoryActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_sina_weibo_sdk_share_WbShareToStoryActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_sina_weibo_sdk_share_WbShareToStoryActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.sina.weibo.sdk.share.BaseActivity, android.app.Activity
    public void onStop() {
        com_sina_weibo_sdk_share_WbShareToStoryActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public void com_sina_weibo_sdk_share_WbShareToStoryActivity__onResume$___twin___() {
        super.onResume();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    private void initView() {
        try {
            this.progressColor = getIntent().getIntExtra("progressColor", -1);
            this.progressId = getIntent().getIntExtra("progressId", -1);
        } catch (Exception unused) {
        }
        this.rootLayout = new FrameLayout(this);
        if (this.progressId != -1) {
            try {
                this.progressBar = ((LayoutInflater) getSystemService("layout_inflater")).inflate(this.progressId, (ViewGroup) null);
            } catch (Exception unused2) {
                this.progressBar = new WbSdkProgressBar(this);
            }
        } else {
            WbSdkProgressBar wbSdkProgressBar = new WbSdkProgressBar(this);
            this.progressBar = wbSdkProgressBar;
            int i = this.progressColor;
            if (i != -1) {
                wbSdkProgressBar.setProgressColor(i);
            }
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.rootLayout.addView(this.progressBar, layoutParams);
        this.rootLayout.setBackgroundColor(855638016);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, this.rootLayout);
    }

    private boolean checkInfo(StoryMessage storyMessage) {
        if (storyMessage.checkSource() && WbSdk.supportMultiImage(this)) {
            return true;
        }
        return false;
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("startActivity", this.callbackActivity);
    }

    public static void com_sina_weibo_sdk_share_WbShareToStoryActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(WbShareToStoryActivity wbShareToStoryActivity) {
        wbShareToStoryActivity.com_sina_weibo_sdk_share_WbShareToStoryActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(wbShareToStoryActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
    }

    public static void com_sina_weibo_sdk_share_WbShareToStoryActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(WbShareToStoryActivity wbShareToStoryActivity) {
        com_sina_weibo_sdk_share_WbShareToStoryActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(wbShareToStoryActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(wbShareToStoryActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    public static void com_sina_weibo_sdk_share_WbShareToStoryActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(WbShareToStoryActivity wbShareToStoryActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(wbShareToStoryActivity);
        wbShareToStoryActivity.com_sina_weibo_sdk_share_WbShareToStoryActivity__onResume$___twin___();
    }

    public static void com_sina_weibo_sdk_share_WbShareToStoryActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(WbShareToStoryActivity wbShareToStoryActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(wbShareToStoryActivity);
        wbShareToStoryActivity.com_sina_weibo_sdk_share_WbShareToStoryActivity__onStart$___twin___();
    }

    private void gotoSave(StoryMessage storyMessage) {
        SaveFileTask saveFileTask = this.saveFileTask;
        if (saveFileTask != null) {
            saveFileTask.cancel(true);
        }
        SaveFileTask saveFileTask2 = new SaveFileTask(this, new TransResourceCallback() { // from class: com.sina.weibo.sdk.share.WbShareToStoryActivity.1
            @Override // com.sina.weibo.sdk.share.TransResourceCallback
            public void onTransFinish(TransResourceResult transResourceResult) {
            }

            @Override // com.sina.weibo.sdk.share.TransResourceCallback
            public void onTransFinish(StoryObject storyObject) {
                if (storyObject != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("sinaweibo://story/publish?forceedit=1&finish=true"));
                        intent.setPackage(intent.getStringExtra("startPackage"));
                        intent.putExtra("storyData", storyObject);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(WbShareToStoryActivity.this, intent);
                        return;
                    } catch (Exception unused) {
                        WbShareToStoryActivity.this.setCallbackActivity(2);
                        return;
                    }
                }
                WbShareToStoryActivity.this.setCallbackActivity(2);
            }
        });
        this.saveFileTask = saveFileTask2;
        AsyncTaskHook.execute(saveFileTask2, storyMessage);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        try {
            if (intent.getIntExtra("backType", 0) != 0) {
                setCallbackActivity(0);
                return;
            }
        } catch (Exception unused) {
        }
        setCallbackActivity(1);
    }

    public void setCallbackActivity(int i) {
        FrameLayout frameLayout = this.rootLayout;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        try {
            Intent intent = new Intent();
            intent.putExtra("_weibo_resp_errcode", i);
            setResult(-1, intent);
        } catch (Exception e) {
            LogUtil.v("weibo sdk", e.toString());
        }
        finish();
    }

    @Override // com.sina.weibo.sdk.share.BaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchFieldException, SecurityException {
        StoryMessage storyMessage;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        try {
            if (bundle != null) {
                this.callbackActivity = bundle.getString("startActivity");
            } else {
                this.callbackActivity = intent.getStringExtra("startActivity");
            }
        } catch (Exception unused) {
        }
        if (intent.getIntExtra("startFlag", -1) != 0) {
            finish();
            return;
        }
        if (TextUtils.isEmpty(this.callbackActivity)) {
            finish();
            return;
        }
        try {
            storyMessage = (StoryMessage) getIntent().getParcelableExtra("_weibo_message_stroy");
        } catch (Exception unused2) {
            storyMessage = null;
        }
        if (storyMessage == null) {
            setCallbackActivity(2);
        } else if (checkInfo(storyMessage)) {
            initView();
            gotoSave(storyMessage);
        } else {
            setCallbackActivity(2);
        }
    }

    public void com_sina_weibo_sdk_share_WbShareToStoryActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    public static boolean com_sina_weibo_sdk_share_WbShareToStoryActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(WbShareToStoryActivity wbShareToStoryActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), wbShareToStoryActivity.getClass().getName(), null);
        }
        return wbShareToStoryActivity.com_sina_weibo_sdk_share_WbShareToStoryActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public static void com_sina_weibo_sdk_share_WbShareToStoryActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(WbShareToStoryActivity wbShareToStoryActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(wbShareToStoryActivity.getClass().getSimpleName());
        }
        wbShareToStoryActivity.com_sina_weibo_sdk_share_WbShareToStoryActivity__onActivityResult$___twin___(i, i2, intent);
    }
}
