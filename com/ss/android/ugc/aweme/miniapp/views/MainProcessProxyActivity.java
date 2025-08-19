package com.ss.android.ugc.aweme.miniapp.views;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1838710xq6;
import Y.ADListenerS717S0100000_35;
import Y.AObjectS325S0100000_35;
import Y.AObjectS514S0100000_35;
import Y.ARunnableS371S0100000_35;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.ICJPayXBridgeCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback;
import com.bytedance.bdp.serviceapi.hostimpl.im.BdpDouYinOpenAuthRequest;
import com.bytedance.bdp.serviceapi.hostimpl.im.ShowDouYinOpenAuthListener;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.caijing.sdk.biz.pay.api.PayCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.im.service.event.CloseHalfChatEvent;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp.bdp.service.share.MiniAppShareProxy;
import com.ss.android.ugc.aweme.miniapp.bdp.service.share.MiniAppShareResultHandler;
import com.ss.android.ugc.aweme.miniapp.bdp.service.share.MiniAppShareState;
import com.ss.android.ugc.aweme.miniapp.bdp.service.share.MiniAppShareTask;
import com.ss.android.ugc.aweme.miniapp.bdp.service.share.ShareToDailyHelper;
import com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoPublishHelper;
import com.ss.android.ugc.aweme.miniapp.hostmethod.open.OpenPlatformMethodManager;
import com.ss.android.ugc.aweme.miniapp.im.BdpAuthPrivateMsgImpl;
import com.ss.android.ugc.aweme.miniapp.social.AwemeGroupPermissionCallbackProcessor;
import com.ss.android.ugc.aweme.miniapp.social.FollowAwemeUserCallbackProcessor;
import com.ss.android.ugc.aweme.miniapp.social.InvitePanelCallbackProcessor;
import com.ss.android.ugc.aweme.miniapp.social.ProfileCardCallbackProcessor;
import com.ss.android.ugc.aweme.miniapp.utils.MiniAppUtils;
import com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IGardenTaskDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.ISocialInviteDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.IncentiveCardResultListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.OpenPlatformMethodListener;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.miniapp_impl.aweme_camera.AwemeCameraHelper;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.ContactShareHelper;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameEProjectDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.listener.IMiniGameDialogFailCallback;
import com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameFollowAwemeUserHostCallback;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.appbrandimpl.MiniAppRedundantServiceImpl;
import com.tt.miniapp.container.ImmersedStatusBarHelper;
import com.tt.miniapp.manager.HostActivityManager;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.util.ActivityUtil;
import com.tt.miniapp.util.BaseNavBarUtils;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import com.tt.miniapphost.util.ProcessIpcUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class MainProcessProxyActivity extends AbsActivity {
    public static final /* synthetic */ int n = 0;
    public boolean a;
    public int b;
    public AsyncIpcHandler c;
    public Dialog e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public boolean d = true;
    public final Object k = new Object();
    public volatile boolean l = false;

    /* renamed from: m, reason: collision with root package name */
    public final OnMicroShareEventListener f11242m = new OnMicroShareEventListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity.14
        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final /* synthetic */ void onDialogClick(String str, String str2) {
            OnMicroShareEventListener.CC.$default$onDialogClick(this, str, str2);
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final /* synthetic */ void onDialogHide(String str) {
            OnMicroShareEventListener.CC.$default$onDialogHide(this, str);
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final /* synthetic */ void onDialogShow(String str) {
            OnMicroShareEventListener.CC.$default$onDialogShow(this, str);
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final /* synthetic */ void onFail(String str, List list) {
            onFail(str);
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final void onCancel(String str) {
            BdpLogger.i("MainProcessProxyActivity", "onCancel", str);
            if (MainProcessProxyActivity.this.c != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("proxy_result", false);
                bundle.putBoolean("proxy_cancel", true);
                bundle.putString("proxy_final_result", str);
                MainProcessProxyActivity.this.c.callback(bundle);
            }
            MainProcessProxyActivity.this.finish();
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final void onFail(String str) {
            BdpLogger.i("MainProcessProxyActivity", "onFail", str);
            if (MainProcessProxyActivity.this.c != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("proxy_result", false);
                bundle.putString("proxy_final_result", str);
                MainProcessProxyActivity.this.c.callback(bundle);
            }
            MainProcessProxyActivity.this.finish();
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final void onSuccess(String str) {
            BdpLogger.i("MainProcessProxyActivity", "onSuccess", str);
            if (MainProcessProxyActivity.this.c != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("proxy_result", true);
                bundle.putString("proxy_final_result", str);
                MainProcessProxyActivity.this.c.callback(bundle);
            }
            BdpPool.postMain(100L, new ARunnableS371S0100000_35(MainProcessProxyActivity.this, 22));
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final void onItemClick(String str, boolean z) {
            BdpLogger.i("MainProcessProxyActivity", "onItemClick", str, Boolean.valueOf(z));
            if (MainProcessProxyActivity.this.c != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("proxy_result", true);
                bundle.putBoolean("isItemClick", true);
                bundle.putString("proxy_final_result", str);
                bundle.putBoolean("canCallback", z);
                MainProcessProxyActivity.this.c.callback(bundle);
            }
            if (!Objects.equals(str, "chat_mergeIM")) {
                MainProcessProxyActivity.this.finish();
            }
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
        public final void onSuccess(String str, List<Object> list) {
            BdpLogger.i("MainProcessProxyActivity", "onSuccess", str, list);
            if (MainProcessProxyActivity.this.c != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("proxy_result", true);
                JSONObject jSONObjectSafeToJsonObj = JsonUtils.safeToJsonObj(str);
                JSONObject jSONObjectMapAnyToShareResult = ContactShareHelper.INSTANCE.mapAnyToShareResult(list);
                if (jSONObjectMapAnyToShareResult.length() > 0) {
                    Iterator<String> itKeys = jSONObjectMapAnyToShareResult.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JsonUtils.safePutObj(jSONObjectSafeToJsonObj, next, jSONObjectMapAnyToShareResult.opt(next));
                    }
                }
                bundle.putString("proxy_final_result", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectSafeToJsonObj));
                if (list != null) {
                    bundle.putInt("proxy_event_extra", list.size());
                    for (int i = 0; i < list.size(); i++) {
                        IMContact iMContact = (IMContact) list.get(i);
                        iMContact.getDisplayAvatar();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("proxy_event_extra");
                        sb.append(i);
                        bundle.putSerializable(StringBuilderCache.release(sb), iMContact);
                    }
                }
                MainProcessProxyActivity.this.c.callback(bundle);
            }
            BdpPool.postMain(100L, new ARunnableS371S0100000_35(MainProcessProxyActivity.this, 22));
        }
    };

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        BdpLogger.i("MainProcessProxyActivity", "onBackPressed", Log.getStackTraceString(new Throwable()));
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.vie3.mai3", "com_ss_android_ugc_aweme_miniapp_views_MainProcessProxyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.m.vie3.mai3", "com_ss_android_ugc_aweme_miniapp_views_MainProcessProxyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        BdpLogger.i("MainProcessProxyActivity", "finish, fromAppId", this.f, Log.getStackTraceString(new Throwable()));
        if (this.b == 22 && !TextUtils.isEmpty(this.j)) {
            VideoPublishHelper.INSTANCE.onProxyActivityFinished(this.j);
        } else if (!TextUtils.isEmpty(this.j)) {
            MiniAppShareProxy.INSTANCE.onProxyActivityFinishCall(this.j);
        }
        if (!TextUtils.isEmpty(this.f)) {
            HostActivityManager.tryMoveMiniAppActivityTaskToFront(this.f);
            this.f = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x004f, code lost:
    
        if (r1 != 22) goto L13;
     */
    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            r6 = this;
            super.onDestroy()
            com.ss.android.ugc.aweme.utils.EventBusWrapper.unregister(r6)
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService> r0 = com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService r0 = (com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService) r0
            r4 = 1
            r0.setIsCanShowShareFlow(r4)
            r0 = 3
            java.lang.Object[] r5 = new java.lang.Object[r0]
            java.lang.String r0 = "onDestroy, fromAppId = "
            r3 = 0
            r5[r3] = r0
            java.lang.String r0 = r6.f
            r5[r4] = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "creationId = "
            r1.append(r0)
            java.lang.String r0 = r6.j
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 2
            r5[r0] = r1
            java.lang.String r2 = "MainProcessProxyActivity"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r2, r5)
            int r1 = r6.b
            if (r1 == r4) goto L66
            if (r1 == r0) goto L66
            r0 = 5
            if (r1 == r0) goto L66
            r0 = 15
            if (r1 == r0) goto L66
            r0 = 20
            if (r1 == r0) goto L62
            r0 = 22
            if (r1 == r0) goto L66
        L51:
            java.lang.String r0 = r6.f
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L61
            java.lang.String r0 = r6.f
            com.tt.miniapp.manager.HostActivityManager.tryMoveMiniAppActivityTaskToFront(r0)
            r0 = 0
            r6.f = r0
        L61:
            return
        L62:
            com.ss.android.ugc.aweme.utils.EventBusWrapper.unregister(r6)
            goto L51
        L66:
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r0 = "onDestroy,video proxy not need to move to front"
            r1[r3] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity.onDestroy():void");
    }

    public final void configWindow() {
        final String stringExtra = getIntent().getStringExtra("snapshot_file_path");
        requestWindowFeature(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(getWindow(), 1024, 1024);
        getWindow().setSoftInputMode(16);
        if (DevicesUtil.hasNotchInScreen(this)) {
            DevicesUtil.setFullScreenWindowLayoutInDisplayCutout(getWindow());
        }
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
        BaseNavBarUtils.hideNavigation(this);
        ActivityUtil.setFullScreen(this);
        if (stringExtra != null) {
            ImmersedStatusBarHelper immersedStatusBarHelper = new ImmersedStatusBarHelper(this, new ImmersedStatusBarHelper.ImmersedStatusBarConfig());
            immersedStatusBarHelper.setup(true);
            immersedStatusBarHelper.setUseLightStatusBarInternal(true);
            setTheme(R.style.__res_0x7f120233);
            FrameLayout frameLayout = new FrameLayout(this);
            final View view = new View(this);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, frameLayout);
            frameLayout.addView(view);
            BdpLogger.i("MainProcessProxyActivity", "use snapshotFilePath from intent");
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MainProcessProxyActivity mainProcessProxyActivity = MainProcessProxyActivity.this;
                    final View view2 = view;
                    String str = stringExtra;
                    mainProcessProxyActivity.getClass();
                    try {
                        BdpLogger.i("MainProcessProxyActivity", "generateSnapShotView");
                        final Bitmap bitmapFromFile = SnapshotManager.getBitmapFromFile(str, true);
                        if (bitmapFromFile != null) {
                            final BitmapDrawable bitmapDrawable = new BitmapDrawable(mainProcessProxyActivity.getResources(), bitmapFromFile);
                            BdpLogger.i("MainProcessProxyActivity", "generate snapshot");
                            ThreadUtil.runOnUIThreadAtFront(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity.4
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    BdpLogger.i("MainProcessProxyActivity", "set snapshot view");
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new FrameLayout.LayoutParams(bitmapFromFile.getWidth(), bitmapFromFile.getHeight()));
                                    view2.setBackground(bitmapDrawable);
                                }
                            });
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.vie3.mai3", "gesnasho6v", "java/lang/Throwable", ProfileManager.VERSION);
                        BdpLogger.e("MainProcessProxyActivity", "generateSnapShotView", th);
                    }
                    synchronized (mainProcessProxyActivity.k) {
                        mainProcessProxyActivity.l = true;
                        mainProcessProxyActivity.k.notifyAll();
                    }
                }
            });
            BdpLogger.i("MainProcessProxyActivity", "waitForSnapshot");
            synchronized (this.k) {
                if (!this.l) {
                    BdpLogger.i("MainProcessProxyActivity", "waitForSnapshot begin wait");
                    try {
                        this.k.wait(1000L);
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.vie3.mai3", "wafosn", "java/lang/InterruptedException", ProfileManager.VERSION);
                        BdpLogger.e("MainProcessProxyActivity", "waitForSnapshot", e);
                    }
                    BdpLogger.i("MainProcessProxyActivity", "waitForSnapshot end wait");
                }
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.d) {
            this.d = false;
            return;
        }
        this.d = true;
        if (isFinishing()) {
            return;
        }
        int i = this.b;
        if (i != 12) {
            if (i != 13) {
                if (i != 15) {
                    if (i != 26) {
                        if (i != 27) {
                            switch (i) {
                                case 1:
                                    BdpLogger.i("MainProcessProxyActivity", "onResume_videoRecord_finish");
                                    finish();
                                    break;
                                case 2:
                                case 7:
                                    BdpLogger.i("MainProcessProxyActivity", "onResume_videoCut_finish");
                                    finish();
                                    break;
                                case 3:
                                    BdpLogger.i("MainProcessProxyActivity", "onResume_im_finish");
                                    finish();
                                    break;
                                case 4:
                                    BdpLogger.i("MainProcessProxyActivity", "onResume_screen_shot_share_proxy");
                                    break;
                                case 5:
                                    BdpLogger.i("MainProcessProxyActivity", "onResume_video_image_edit_proxy");
                                    finish();
                                    break;
                                case 6:
                                    W3(this.e, false);
                                    finish();
                                    break;
                                default:
                                    switch (i) {
                                        case 20:
                                            if (!this.a) {
                                                finish();
                                            }
                                            BdpLogger.i("MainProcessProxyActivity", "onResume_join_group_proxy");
                                            break;
                                        case 21:
                                            BdpLogger.i("MainProcessProxyActivity", "onResume_aweme camera");
                                            finish();
                                            break;
                                        case MotionEventCompat.AXIS_GAS /* 22 */:
                                            BdpLogger.i("MainProcessProxyActivity", "onResume_upload_douyin_video_finish");
                                            finish();
                                            break;
                                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                            BdpLogger.i("MainProcessProxyActivity", "onResume_cj_pay");
                                            finish();
                                            break;
                                    }
                            }
                            return;
                        }
                        BdpLogger.i("MainProcessProxyActivity", "onResume_share_to_daily");
                        finish();
                        return;
                    }
                    BdpLogger.i("MainProcessProxyActivity", "onResume_cj_pay_auth");
                    finish();
                    return;
                }
                BdpLogger.i("MainProcessProxyActivity", "onResume_videoCut_composer_finish");
                finish();
                return;
            }
            BdpLogger.i("MainProcessProxyActivity", "onResume_recommend_finish");
            finish();
            return;
        }
        BdpLogger.i("MainProcessProxyActivity", "onResume_live__finish");
        finish();
    }

    @Subscribe
    public void onEvent(CloseHalfChatEvent closeHalfChatEvent) {
        String enterFrom = closeHalfChatEvent.getEnterFrom();
        String sessionId = closeHalfChatEvent.getSessionId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent, enterFrom:");
        sb.append(enterFrom);
        sb.append(", sessionId:");
        sb.append(sessionId);
        BdpLogger.d("MainProcessProxyActivity", StringBuilderCache.release(sb));
        if (sessionId != null && sessionId.equals(this.i) && enterFrom != null && enterFrom.equals(this.h)) {
            finish();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSaveInstanceState, save fromAppId = ");
        sb.append(this.f);
        sb.append(" creationId = ");
        sb.append(this.j);
        BdpLogger.i("MainProcessProxyActivity", StringBuilderCache.release(sb));
        bundle.putInt("proxy_type", this.b);
        if (!TextUtils.isEmpty(this.f)) {
            bundle.putString("from_app_id", this.f);
        }
        if (!TextUtils.isEmpty(this.j)) {
            bundle.putString("creationId", this.j);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Map<String, String> mapEmptyMap;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(false);
        this.b = getIntent().getIntExtra("proxy_type", 0);
        this.f = getIntent().getStringExtra("micro_app_id");
        this.g = getIntent().getStringExtra("client_key");
        this.j = getIntent().getStringExtra("creation_id");
        this.a = getIntent().getBooleanExtra("isHalfPage", false);
        long longExtra = getIntent().getLongExtra("call_time", System.currentTimeMillis());
        if (bundle != null) {
            int i = bundle.getInt("proxy_type");
            String string = bundle.getString("from_app_id");
            String string2 = bundle.getString("creationId");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSaveInstanceState not null,maybe recreate, savedProxyType = ");
            sb.append(i);
            sb.append(" savedFromAppId = ");
            sb.append(string);
            sb.append(" savedCreationId = ");
            sb.append(string2);
            BdpLogger.i("MainProcessProxyActivity", StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(string) && System.currentTimeMillis() - longExtra > 1000) {
                this.f = string;
                this.j = string2;
                this.b = i;
                BdpLogger.i("MainProcessProxyActivity", "mostly recreate from publish page,try finish it ");
                finish();
                return;
            }
        }
        try {
            configWindow();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.vie3.mai3", "com_ss_android_ugc_aweme_miniapp_views_MainProcessProxyActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("MainProcessProxyActivity", th);
        }
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend == null) {
            return;
        }
        int i2 = this.b;
        if (i2 == 1) {
            if (MiniAppShareProxy.INSTANCE.shareWithVideoRecord(this, getIntent(), this.f, baseLibDepend)) {
                return;
            }
            BdpLogger.i("MainProcessProxyActivity", "shareWithVideoRecord return false ,finish");
            finish();
            return;
        }
        if (i2 == 2) {
            if (MiniAppShareProxy.INSTANCE.shareWithVideoCut(this, getIntent(), this.f, baseLibDepend)) {
                return;
            }
            BdpLogger.i("MainProcessProxyActivity", "shareWithVideoCut return false ,finish");
            finish();
            return;
        }
        if (i2 == 5) {
            MiniAppShareProxy miniAppShareProxy = MiniAppShareProxy.INSTANCE;
            Intent intent = getIntent();
            String fromAppId = this.f;
            miniAppShareProxy.getClass();
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(fromAppId, "fromAppId");
            MiniAppShareProxy.LIZIZ = baseLibDepend;
            String stringExtra = intent.getStringExtra("creation_id");
            if (TextUtils.isEmpty(stringExtra)) {
                stringExtra = UUID.randomUUID().toString();
                intent.putExtra("creation_id", stringExtra);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("shareWithImageEidt: creationId = ");
            sb2.append(stringExtra);
            BdpLogger.d("MiniAppShareProxy", StringBuilderCache.release(sb2));
            AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(intent);
            if (baseLibDepend.isRecording()) {
                String string3 = getString(R.string.__res_0x7f1142c8);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                baseLibDepend.miniAppToast(this, string3);
                BdpLogger.i("MainProcessProxyActivity", "shareWithImageEdit return false ,finish");
                finish();
                return;
            }
            MiniAppShareProxy.LIZ();
            intent.getStringExtra("sticker_id");
            ArrayMap<String, MiniAppShareTask> arrayMap = MiniAppShareProxy.LIZ;
            Intrinsics.checkNotNull(stringExtra);
            long jCurrentTimeMillis = System.currentTimeMillis();
            MiniAppShareState miniAppShareState = MiniAppShareState.START;
            Intrinsics.checkNotNull(asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent);
            arrayMap.put(stringExtra, new MiniAppShareTask(fromAppId, stringExtra, jCurrentTimeMillis, miniAppShareState, new MiniAppShareResultHandler(stringExtra, asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent)));
            baseLibDepend.imageEditComposer(this, intent, "");
            return;
        }
        if (i2 == 3) {
            final String stringExtra2 = getIntent().getStringExtra("micro_app_schema");
            final String stringExtra3 = getIntent().getStringExtra("enter_from");
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("share_package", getIntent().getParcelableExtra("share_package"));
            bundle2.putString("enter_from", stringExtra3);
            this.c = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
            IBaseLibDepend baseLibDepend2 = MiniAppService.inst().getBaseLibDepend();
            if (baseLibDepend2 == null) {
                return;
            }
            baseLibDepend2.enterChooseContact(this, bundle2, new MpResultCallback() { // from class: com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity.6
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback
                public final void onCallBack(MpCommonEvent mpCommonEvent) {
                    if ("doLogin".equals(mpCommonEvent.getType())) {
                        MiniAppUtils.mobLoginStatus(stringExtra2, stringExtra3, "mp_login_success");
                        if (MiniAppUtils.isMinAppAvailable(MainProcessProxyActivity.this, stringExtra2)) {
                            ActivityUtil.moveMiniAppActivityToFront(MainProcessProxyActivity.this, BdpApiUtils.getAppId(stringExtra2));
                            MiniAppUtils.updateMicroRecord(stringExtra2);
                        }
                    }
                    if (MainProcessProxyActivity.this.c != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putBoolean("proxy_result", mpCommonEvent.isSuccess());
                        bundle3.putString("proxy_final_result", mpCommonEvent.getMessage());
                        MainProcessProxyActivity.this.c.callback(bundle3);
                    }
                    MainProcessProxyActivity.this.finish();
                }
            }, this.f);
            return;
        }
        if (i2 == 4) {
            final Parcelable parcelableExtra = getIntent().getParcelableExtra("share_package");
            this.c = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
            BdpPool.postMain(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend().screenShotQrShare(MainProcessProxyActivity.this, parcelableExtra, new OnMicroShareEventListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity.5.1
                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final /* synthetic */ void onFail(String str, List list) {
                            onFail(str);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onItemClick(String str, boolean z) {
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final /* synthetic */ void onSuccess(String str, List list) {
                            onSuccess(str);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onCancel(String str) {
                            if (MainProcessProxyActivity.this.c != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putBoolean("proxy_result", false);
                                MainProcessProxyActivity.this.c.callback(bundle3);
                            }
                            MainProcessProxyActivity.this.finish();
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onDialogHide(String str) {
                            if (TextUtils.equals(str, "screenshot_qrcode") && MainProcessProxyActivity.this.c != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putString("proxy_event", "screenshot_qrcode_share_dialog_hide");
                                bundle3.putString("proxy_event_extra", "{}");
                                MainProcessProxyActivity.this.c.callback(bundle3);
                                MainProcessProxyActivity.this.finish();
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onDialogShow(String str) {
                            if (TextUtils.equals(str, "screenshot_qrcode") && MainProcessProxyActivity.this.c != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putString("proxy_event", "screenshot_qrcode_share_dialog_show");
                                bundle3.putString("proxy_event_extra", "{}");
                                MainProcessProxyActivity.this.c.callback(bundle3);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onFail(String str) {
                            if (MainProcessProxyActivity.this.c != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putBoolean("proxy_result", false);
                                MainProcessProxyActivity.this.c.callback(bundle3);
                            }
                            MainProcessProxyActivity.this.finish();
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onSuccess(String str) {
                            if (MainProcessProxyActivity.this.c != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putBoolean("proxy_result", true);
                                MainProcessProxyActivity.this.c.callback(bundle3);
                            }
                            MainProcessProxyActivity.this.finish();
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                        public final void onDialogClick(String str, String str2) throws JSONException {
                            if (TextUtils.equals(str, "screenshot_qrcode") && MainProcessProxyActivity.this.c != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putString("proxy_event", "screenshot_qrcode_share_dialog_click");
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("click_area", str2);
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.vie3.MainProcessProxyActivity$5$1", "onDialogClick", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                                bundle3.putString("proxy_event_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                MainProcessProxyActivity.this.c.callback(bundle3);
                            }
                        }
                    });
                }
            });
            return;
        }
        if (i2 == 6) {
            if (ContextCompat.checkSelfPermission(this, "android.permission.READ_CONTACTS") == 0) {
                W3(null, true);
                return;
            }
            Dialog douyinContactDialog = baseLibDepend.getDouyinContactDialog(this, new AObjectS514S0100000_35(this, 6), new AObjectS514S0100000_35(this, 7));
            this.e = douyinContactDialog;
            if (douyinContactDialog != null) {
                douyinContactDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity.7
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        MainProcessProxyActivity.this.W3(dialogInterface, false);
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.e);
                return;
            } else {
                W3(null, false);
                return;
            }
        }
        if (i2 == 7) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("videoCutSameProxy() called with: baseLibDepend = [");
            sb3.append(baseLibDepend);
            sb3.append("]");
            BdpLogger.d("MainProcessProxyActivity", StringBuilderCache.release(sb3));
            if (TextUtils.isEmpty(this.j)) {
                this.j = UUID.randomUUID().toString();
                getIntent().putExtra("creation_id", this.j);
            }
            if (MiniAppShareProxy.INSTANCE.shareWithVideoCutSame(this, getIntent(), this.f, baseLibDepend)) {
                return;
            }
            BdpLogger.i("MainProcessProxyActivity", "shareWithVideoCutSame return false ,finish");
            finish();
            return;
        }
        if (i2 == 10) {
            try {
                this.c = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                int intExtra = getIntent().getIntExtra("card", -1);
                IRouterDepend routerDepend = MiniAppService.inst().getRouterDepend();
                if (routerDepend == null) {
                    return;
                }
                routerDepend.showIncentiveCard(this, intExtra, new IncentiveCardResultListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity.1
                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.IncentiveCardResultListener
                    public final void onResult(int i3, int i4) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putInt("followState", i3);
                        bundle3.putInt("followCount", i4);
                        MainProcessProxyActivity.this.c.callback(bundle3);
                        MainProcessProxyActivity.this.onActivityResult(14, 1, null);
                        MainProcessProxyActivity.this.finish();
                    }
                });
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.vie3.mai3", "sinccar", "java/lang/Exception", ProfileManager.VERSION);
                onActivityResult(14, 1, null);
                finish();
                return;
            }
        }
        if (i2 == 11) {
            try {
                HashMap map = (HashMap) getIntent().getSerializableExtra("social_game_info");
                HashMap map2 = (HashMap) getIntent().getSerializableExtra("social_panel_config_info");
                IMiniAppDependService iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false);
                this.c = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                if (iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin == null) {
                    return;
                }
                ISocialInviteDepend socialInviteDepend = iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin.getSocialInviteDepend();
                if (socialInviteDepend != null) {
                    socialInviteDepend.showInvitePanel(this, map, map2, new OnInvitePanelCallback() { // from class: com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity.2
                        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                        public final void onInviteClick() {
                        }

                        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                        public final void onShow() {
                            InvitePanelCallbackProcessor.INSTANCE.onShow(MainProcessProxyActivity.this.c);
                        }

                        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                        public final void onClose(int i3) {
                            InvitePanelCallbackProcessor.INSTANCE.onClose(MainProcessProxyActivity.this.c, i3);
                            MainProcessProxyActivity.this.finish();
                        }

                        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                        public final void onError(String str) {
                            InvitePanelCallbackProcessor.INSTANCE.onError(MainProcessProxyActivity.this.c, str);
                            MainProcessProxyActivity.this.finish();
                        }

                        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                        public final void onInviteFail(String str) {
                            InvitePanelCallbackProcessor.INSTANCE.onInviteFail(MainProcessProxyActivity.this.c, str);
                        }

                        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                        public final void onInviteSuccess(JSONObject jSONObject) {
                            InvitePanelCallbackProcessor.INSTANCE.onInviteSuccess(MainProcessProxyActivity.this.c, jSONObject);
                        }
                    });
                    return;
                } else {
                    InvitePanelCallbackProcessor.INSTANCE.onError(this.c, "host impl error");
                    finish();
                    return;
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.m.vie3.mai3", "sinv3pan", "java/lang/Throwable", ProfileManager.VERSION);
                InvitePanelCallbackProcessor.INSTANCE.onError(this.c, th2.getMessage());
                finish();
                return;
            }
        }
        if (i2 == 12) {
            this.c = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
            Bundle bundle3 = new Bundle();
            if (baseLibDepend.isRecording()) {
                bundle3.putBoolean("proxy_result", false);
                baseLibDepend.miniAppToast(this, getString(R.string.__res_0x7f1142c8));
                finish();
            } else if (MiniAppRedundantServiceImpl.createIMiniAppRedundantServicebyMonsterPlugin(false).openAdOpenUrl((Context) this, getIntent().getStringExtra("schema"), false)) {
                bundle3.putBoolean("proxy_result", true);
            } else {
                bundle3.putBoolean("proxy_result", false);
                finish();
            }
            this.c.callback(bundle3);
            return;
        }
        if (i2 == 13) {
            IGardenTaskDepend gardenTaskDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getGardenTaskDepend();
            if (gardenTaskDepend == null) {
                return;
            }
            gardenTaskDepend.openRecommendFriends(this, new IGardenTaskDepend.OnGardenDialogDismissListener() { // from class: X.0x1f
                @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IGardenTaskDepend.OnGardenDialogDismissListener
                public final void onDismiss(boolean z, String str) {
                    MainProcessProxyActivity mainProcessProxyActivity = this.LIZ;
                    if (mainProcessProxyActivity.c == null) {
                        mainProcessProxyActivity.c = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(mainProcessProxyActivity.getIntent());
                    }
                    if (mainProcessProxyActivity.c != null) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putBoolean("proxy_result", z);
                        bundle4.putString("proxy_result_detail", str);
                        mainProcessProxyActivity.c.callback(bundle4);
                    }
                    mainProcessProxyActivity.finish();
                }
            });
            return;
        }
        if (i2 == 14) {
            this.c = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
            try {
                BdpDouYinOpenAuthRequest bdpDouYinOpenAuthRequest = (BdpDouYinOpenAuthRequest) new Gson().fromJson(getIntent().getStringExtra("open_auth_request"), BdpDouYinOpenAuthRequest.class);
                if (bdpDouYinOpenAuthRequest == null) {
                    BdpAuthPrivateMsgImpl.Companion.onFail(this.c, -1, "param error");
                    finish();
                    return;
                } else {
                    MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend().showDouYinOpenAuthHalf(this, bdpDouYinOpenAuthRequest, new ShowDouYinOpenAuthListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity.8
                        @Override // com.bytedance.bdp.serviceapi.hostimpl.im.ShowDouYinOpenAuthListener
                        public final void onFail(int i3, String str) {
                            BdpAuthPrivateMsgImpl.Companion.onFail(MainProcessProxyActivity.this.c, i3, str);
                            MainProcessProxyActivity.this.finish();
                        }

                        @Override // com.bytedance.bdp.serviceapi.hostimpl.im.ShowDouYinOpenAuthListener
                        public final void onSuccess(String str, String str2, boolean z) {
                            BdpAuthPrivateMsgImpl.Companion.onSuccess(MainProcessProxyActivity.this.c, str, str2, z);
                            MainProcessProxyActivity.this.finish();
                        }
                    });
                    return;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.m.vie3.mai3", "sdouyinopaut1hal", "java/lang/Exception", ProfileManager.VERSION);
                BdpAuthPrivateMsgImpl.Companion.onFail(this.c, -1, "internal error");
                finish();
                return;
            }
        }
        if (i2 == 15) {
            if (MiniAppShareProxy.INSTANCE.uploadVideoComposer(this, getIntent(), this.f, baseLibDepend)) {
                return;
            }
            BdpLogger.i("MainProcessProxyActivity", "videoCutComposerProxy return false ,finish");
            finish();
            return;
        }
        if (i2 == 16) {
            this.c = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
            try {
                IMiniAppDependService iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin2 = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false);
                if (iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin2 != null && iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin2.getRouterDepend() != null) {
                    String stringExtra4 = getIntent().getStringExtra("open_extra");
                    String stringExtra5 = getIntent().getStringExtra("open_platform_method");
                    if (getIntent().getBooleanExtra("need_host_callback", true)) {
                        iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin2.getRouterDepend().callOpenPlatformMethod(this, stringExtra5, stringExtra4, new OpenPlatformMethodListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity.9
                            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OpenPlatformMethodListener
                            public final void onResult(boolean z, int i3, String str, JSONObject jSONObject) {
                                OpenPlatformMethodManager.INSTANCE.onResponse(MainProcessProxyActivity.this.c, z, i3, str, jSONObject);
                                MainProcessProxyActivity.this.finish();
                            }
                        });
                        return;
                    }
                    iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin2.getRouterDepend().callOpenPlatformMethod(this, stringExtra5, stringExtra4, null);
                    OpenPlatformMethodManager.INSTANCE.onResponse(this.c, true, 20000, "Success", null);
                    finish();
                    return;
                }
                BdpLogger.e("MainProcessProxyActivity", "miniAppDependService or getRouterDepend  is null");
                OpenPlatformMethodManager.INSTANCE.onResponse(this.c, false, 20001, "Unknown", null);
                finish();
                return;
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.m.vie3.mai3", "caloppla1met", "java/lang/Exception", ProfileManager.VERSION);
                OpenPlatformMethodManager.INSTANCE.onResponse(this.c, false, 20001, "Unknown", null);
                finish();
                return;
            }
        }
        if (i2 != 17) {
            if (i2 != 18) {
                if (i2 == 19) {
                    String str = this.g;
                    if (this.c == null) {
                        this.c = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                    }
                    ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).showAuth(this, str, new BdpAwemeService.AuthResultCallBack() { // from class: com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity.11
                        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.AuthResultCallBack
                        public final void onUserAuthorized(String code) {
                            AsyncIpcHandler asyncIpcHandler = MainProcessProxyActivity.this.c;
                            if (asyncIpcHandler != null) {
                                AwemeGroupPermissionCallbackProcessor.LIZ.getClass();
                                Intrinsics.checkNotNullParameter(code, "code");
                                Bundle bundle4 = new Bundle();
                                bundle4.putString("result", "success");
                                bundle4.putString("code", code);
                                asyncIpcHandler.callback(bundle4);
                            }
                            MainProcessProxyActivity.this.finish();
                        }

                        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.AuthResultCallBack
                        public final void onUserDenied(boolean z) {
                            AsyncIpcHandler asyncIpcHandler = MainProcessProxyActivity.this.c;
                            if (asyncIpcHandler != null) {
                                AwemeGroupPermissionCallbackProcessor.LIZ.getClass();
                                Bundle bundle4 = new Bundle();
                                bundle4.putString("result", "denied");
                                bundle4.putBoolean("is_cancel", z);
                                asyncIpcHandler.callback(bundle4);
                            }
                            MainProcessProxyActivity.this.finish();
                        }
                    });
                    return;
                }
                if (i2 == 20) {
                    if (this.a) {
                        EventBusWrapper.register(this);
                    }
                    String stringExtra6 = getIntent().getStringExtra("schema");
                    if (stringExtra6 != null) {
                        try {
                            this.h = Uri.parse(stringExtra6).getQueryParameter("enter_from");
                            this.i = Uri.parse(stringExtra6).getQueryParameter("cid");
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.m.vie3.mai3", "jogr", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("enterFrom:");
                    sb4.append(this.h);
                    sb4.append(", cid:");
                    sb4.append(this.i);
                    BdpLogger.d("MainProcessProxyActivity", StringBuilderCache.release(sb4));
                    ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(this, stringExtra6);
                    return;
                }
                if (i2 == 21) {
                    this.c = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                    BdpLogger.i("MainProcessProxyActivity", "openAwemeCamera");
                    BdpAwemeService.AwemeCameraRequest awemeCameraRequest = (BdpAwemeService.AwemeCameraRequest) getIntent().getParcelableExtra("request");
                    AwemeCameraHelper awemeCameraHelper = AwemeCameraHelper.INSTANCE;
                    AObjectS325S0100000_35 aObjectS325S0100000_35 = new AObjectS325S0100000_35(this, 4);
                    Serializable serializableExtra = getIntent().getSerializableExtra("commonParams");
                    if (serializableExtra instanceof HashMap) {
                        mapEmptyMap = (Map) serializableExtra;
                    } else {
                        mapEmptyMap = Collections.emptyMap();
                    }
                    awemeCameraHelper.openAwemeCamera(this, awemeCameraRequest, aObjectS325S0100000_35, mapEmptyMap);
                    return;
                }
                if (i2 == 22) {
                    if (VideoPublishHelper.INSTANCE.videoPublish(this.j, this, getIntent())) {
                        return;
                    }
                    BdpLogger.i("MainProcessProxyActivity", "videoPublish return false, finish");
                    finish();
                    return;
                }
                if (i2 == 23) {
                    this.c = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                    String stringExtra7 = getIntent().getStringExtra("method");
                    JSONObject jSONObjectSafeToJsonObj = JsonUtils.safeToJsonObj(getIntent().getStringExtra("extra_data"));
                    TTCJPayUtils tTCJPayUtils = TTCJPayUtils.getInstance();
                    final Bundle bundle4 = new Bundle();
                    if ("openPayScore".equals(stringExtra7)) {
                        BdpLogger.d("MainProcessProxyActivity", "openPayScore start");
                        tTCJPayUtils.openPayScoreWithParams(this, jSONObjectSafeToJsonObj, new ICJPayXBridgeCallback() { // from class: com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity.12
                            @Override // com.android.ttcjpaysdk.ttcjpayapi.ICJPayXBridgeCallback
                            public final void fail(Map<String, Object> map3) {
                                BdpLogger.d("MainProcessProxyActivity", "openPayScore, failRet:", map3);
                                bundle4.putBoolean("proxy_result", false);
                                if (map3.containsKey("msg")) {
                                    Bundle bundle5 = bundle4;
                                    Object obj = map3.get("msg");
                                    Objects.requireNonNull(obj);
                                    bundle5.putString("proxy_result_detail", obj.toString());
                                }
                                if (map3.containsKey("dydeposit_code")) {
                                    Bundle bundle6 = bundle4;
                                    Object obj2 = map3.get("dydeposit_code");
                                    Objects.requireNonNull(obj2);
                                    bundle6.putString("proxy_result_code", obj2.toString());
                                }
                                AsyncIpcHandler asyncIpcHandler = MainProcessProxyActivity.this.c;
                                if (asyncIpcHandler != null) {
                                    asyncIpcHandler.callback(bundle4);
                                }
                            }

                            @Override // com.android.ttcjpaysdk.ttcjpayapi.ICJPayXBridgeCallback
                            public final void success(Map<String, Object> map3) {
                                BdpLogger.d("MainProcessProxyActivity", "openPayScore, successRet:", map3);
                                if (map3.containsKey("dydeposit_code") && Objects.equals(map3.get("dydeposit_code"), 1)) {
                                    bundle4.putBoolean("proxy_result", true);
                                } else {
                                    bundle4.putBoolean("proxy_result", false);
                                    if (map3.containsKey("msg")) {
                                        Bundle bundle5 = bundle4;
                                        Object obj = map3.get("msg");
                                        Objects.requireNonNull(obj);
                                        bundle5.putString("proxy_result_detail", obj.toString());
                                    }
                                    if (map3.containsKey("dydeposit_code")) {
                                        Bundle bundle6 = bundle4;
                                        Object obj2 = map3.get("dydeposit_code");
                                        Objects.requireNonNull(obj2);
                                        bundle6.putString("proxy_result_code", obj2.toString());
                                    }
                                }
                                AsyncIpcHandler asyncIpcHandler = MainProcessProxyActivity.this.c;
                                if (asyncIpcHandler != null) {
                                    asyncIpcHandler.callback(bundle4);
                                }
                            }
                        });
                        return;
                    }
                    BdpLogger.d("MainProcessProxyActivity", "cjpay, not such method:", stringExtra7);
                    bundle4.putBoolean("proxy_result", false);
                    bundle4.putString("proxy_result_detail", "not such method");
                    bundle4.putString("proxy_result_code", String.valueOf(10301));
                    AsyncIpcHandler asyncIpcHandler = this.c;
                    if (asyncIpcHandler != null) {
                        asyncIpcHandler.callback(bundle4);
                    }
                    finish();
                    return;
                }
                if (i2 == 24) {
                    this.c = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                    IRouterDepend routerDepend2 = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend();
                    if (routerDepend2 == null) {
                        AsyncIpcHandler asyncIpcHandler2 = this.c;
                        if (asyncIpcHandler2 != null) {
                            asyncIpcHandler2.callback(null);
                        }
                        finish();
                        return;
                    }
                    EventBusWrapper.register(this);
                    routerDepend2.openShareDialog(this, this.f11242m, getIntent().getStringArrayListExtra("blockChannels"));
                    return;
                }
                if (i2 == 25) {
                    IIMDepend iMDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getIMDepend();
                    AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent2 = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                    this.c = asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent2;
                    if (iMDepend == null) {
                        if (asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent2 != null) {
                            asyncIpcHandlerGenerateAsyncIpcHandlerFromIntent2.callback(null);
                        }
                        finish();
                        return;
                    }
                    Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "contactList");
                    ArrayList arrayList = new ArrayList();
                    int intExtra2 = getIntent().getIntExtra("contactListSize", 0);
                    for (int i3 = 0; i3 < intExtra2; i3++) {
                        arrayList.add(bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getSerializable(String.valueOf(i3)));
                    }
                    iMDepend.sendImMessage(this, getIntent().getStringExtra("message"), getIntent().getStringExtra("enter_from"), arrayList, (GlobalMicroAppParams.MicroShareInfo) getIntent().getParcelableExtra("extra_data"), new C1838710xq6(0), this.f11242m);
                    return;
                }
                if (i2 == 26) {
                    this.c = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                    String stringExtra8 = getIntent().getStringExtra("extra_data");
                    TTCJPayUtils tTCJPayUtils2 = TTCJPayUtils.getInstance();
                    final Bundle bundle5 = new Bundle();
                    BdpLogger.d("MainProcessProxyActivity", "openPayScore start");
                    tTCJPayUtils2.outerBDPay(this, stringExtra8, new PayCallback() { // from class: com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity.15
                        @Override // com.bytedance.caijing.sdk.biz.pay.api.PayCallback
                        public final void onResult(int i4, String str2, JSONObject jSONObject) {
                            bundle5.putInt("proxy_result", i4);
                            bundle5.putString("proxy_result_detail", str2);
                            AsyncIpcHandler asyncIpcHandler3 = MainProcessProxyActivity.this.c;
                            if (asyncIpcHandler3 != null) {
                                asyncIpcHandler3.callback(bundle5);
                            }
                            MainProcessProxyActivity.this.finish();
                        }
                    });
                    return;
                }
                if (i2 != 27) {
                    return;
                }
                BdpLogger.i("MainProcessProxyActivity", "shareToDaily");
                ShareToDailyHelper shareToDailyHelper = ShareToDailyHelper.LIZ;
                String stringExtra9 = getIntent().getStringExtra("react_id");
                String stringExtra10 = getIntent().getStringExtra("enter_from_merge");
                GlobalMicroAppParams.MicroShareInfo microShareInfo = (GlobalMicroAppParams.MicroShareInfo) getIntent().getParcelableExtra("extra_data");
                OnMicroShareEventListener onMicroShareEventListener = new OnMicroShareEventListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity.13
                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final /* synthetic */ void onDialogClick(String str2, String str3) {
                        OnMicroShareEventListener.CC.$default$onDialogClick(this, str2, str3);
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final /* synthetic */ void onDialogHide(String str2) {
                        OnMicroShareEventListener.CC.$default$onDialogHide(this, str2);
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final /* synthetic */ void onDialogShow(String str2) {
                        OnMicroShareEventListener.CC.$default$onDialogShow(this, str2);
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final void onFail(String str2) {
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final /* synthetic */ void onFail(String str2, List list) {
                        onFail(str2);
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final void onItemClick(String str2, boolean z) {
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final void onSuccess(String str2) {
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final /* synthetic */ void onSuccess(String str2, List list) {
                        onSuccess(str2);
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                    public final void onCancel(String str2) {
                        MainProcessProxyActivity mainProcessProxyActivity = MainProcessProxyActivity.this;
                        mainProcessProxyActivity.c = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(mainProcessProxyActivity.getIntent());
                        Bundle bundle6 = new Bundle();
                        bundle6.putString("proxy_final_result", "cancel");
                        MainProcessProxyActivity.this.finish();
                        MainProcessProxyActivity.this.c.callback(bundle6);
                        BdpLogger.i("MainProcessProxyActivity", "shareToDaily:onCancel");
                    }
                };
                shareToDailyHelper.getClass();
                ShareToDailyHelper.LIZ(this, stringExtra9, stringExtra10, microShareInfo, onMicroShareEventListener);
                return;
            }
            try {
                String stringExtra11 = getIntent().getStringExtra("sec_uid");
                IMergeMiniGameDependService iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false);
                this.c = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
                if (iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin != null) {
                    IMiniGameEProjectDepend eProjectDepend = iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin.getEProjectDepend();
                    if (eProjectDepend != null) {
                        eProjectDepend.showMiniGameUserInfoDialog(stringExtra11, this, new IMiniGameDialogFailCallback() { // from class: X.0x6A
                            @Override // com.ss.android.ugc.aweme.minigame_api.merge.listener.IMiniGameDialogFailCallback
                            public final void onOpenFail() {
                                this.LIZ.finish();
                            }
                        }, new DialogInterface.OnShowListener() { // from class: X.0x5y
                            @Override // android.content.DialogInterface.OnShowListener
                            public final void onShow(DialogInterface dialogInterface) {
                                MainProcessProxyActivity mainProcessProxyActivity = this.a;
                                mainProcessProxyActivity.getClass();
                                ProfileCardCallbackProcessor profileCardCallbackProcessor = ProfileCardCallbackProcessor.LIZ;
                                AsyncIpcHandler asyncIpcHandler3 = mainProcessProxyActivity.c;
                                profileCardCallbackProcessor.getClass();
                                Bundle bundle6 = new Bundle();
                                bundle6.putString("result", "show");
                                if (asyncIpcHandler3 != null) {
                                    asyncIpcHandler3.callback(bundle6);
                                }
                            }
                        }, new ADListenerS717S0100000_35(this, 4));
                        return;
                    } else {
                        finish();
                        return;
                    }
                }
                finish();
                return;
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.m.vie3.mai3", "sprocar", "java/lang/Throwable", ProfileManager.VERSION);
                finish();
                return;
            }
        }
        try {
            String stringExtra12 = getIntent().getStringExtra("sec_uid");
            IMergeMiniGameDependService iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin2 = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false);
            this.c = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
            if (iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin2 != null) {
                IMiniGameEProjectDepend eProjectDepend2 = iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin2.getEProjectDepend();
                if (eProjectDepend2 != null) {
                    eProjectDepend2.followAwemeUser(stringExtra12, new MiniGameFollowAwemeUserHostCallback() { // from class: com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity.10
                        @Override // com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameFollowAwemeUserHostCallback
                        public final void onFollowFail() {
                            FollowAwemeUserCallbackProcessor followAwemeUserCallbackProcessor = FollowAwemeUserCallbackProcessor.LIZ;
                            AsyncIpcHandler asyncIpcHandler3 = MainProcessProxyActivity.this.c;
                            followAwemeUserCallbackProcessor.getClass();
                            FollowAwemeUserCallbackProcessor.LIZ(asyncIpcHandler3, 3);
                            MainProcessProxyActivity.this.finish();
                        }

                        @Override // com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameFollowAwemeUserHostCallback
                        public final void onInvlidUid() {
                            FollowAwemeUserCallbackProcessor followAwemeUserCallbackProcessor = FollowAwemeUserCallbackProcessor.LIZ;
                            AsyncIpcHandler asyncIpcHandler3 = MainProcessProxyActivity.this.c;
                            followAwemeUserCallbackProcessor.getClass();
                            FollowAwemeUserCallbackProcessor.LIZ(asyncIpcHandler3, 1);
                            MainProcessProxyActivity.this.finish();
                        }

                        @Override // com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameFollowAwemeUserHostCallback
                        public final void onSuccess() {
                            FollowAwemeUserCallbackProcessor followAwemeUserCallbackProcessor = FollowAwemeUserCallbackProcessor.LIZ;
                            AsyncIpcHandler asyncIpcHandler3 = MainProcessProxyActivity.this.c;
                            followAwemeUserCallbackProcessor.getClass();
                            Bundle bundle6 = new Bundle();
                            bundle6.putString("result", "success");
                            if (asyncIpcHandler3 != null) {
                                asyncIpcHandler3.callback(bundle6);
                            }
                            MainProcessProxyActivity.this.finish();
                        }

                        @Override // com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameFollowAwemeUserHostCallback
                        public final void onUserQueryFail() {
                            FollowAwemeUserCallbackProcessor followAwemeUserCallbackProcessor = FollowAwemeUserCallbackProcessor.LIZ;
                            AsyncIpcHandler asyncIpcHandler3 = MainProcessProxyActivity.this.c;
                            followAwemeUserCallbackProcessor.getClass();
                            FollowAwemeUserCallbackProcessor.LIZ(asyncIpcHandler3, 2);
                            MainProcessProxyActivity.this.finish();
                        }
                    });
                    return;
                } else {
                    finish();
                    return;
                }
            }
            finish();
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.m.vie3.mai3", "folawus", "java/lang/Throwable", ProfileManager.VERSION);
            finish();
        }
    }

    public final void W3(DialogInterface dialogInterface, boolean z) {
        if (this.c == null) {
            this.c = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
        }
        if (this.c != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("proxy_result", z);
            this.c.callback(bundle);
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        boolean z = false;
        if (1 == i && strArr.length > 0 && TextUtils.equals("android.permission.READ_CONTACTS", strArr[0])) {
            if (iArr[0] == 0) {
                z = true;
            }
            W3(null, z);
            return;
        }
        if (!HeliosOptimize.shouldSkip(102611, this)) {
            Object[] objArr = {Integer.valueOf(i), strArr, iArr};
            if (!HeliosOptimize.shouldSkip(102611, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
                extraInfo.setHashTokenValue(-1083664006);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102611, "com/bytedance/ies/uikit/base/AbsActivity", "onRequestPermissionsResult", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }
}
