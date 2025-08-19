package com.tt.miniapp.activity;

import X.C0JMZ;
import X.C1261510ip8;
import X.C1261570ipE;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.app.miniapp.core.MiniAppTTWebLoadStateManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.view.BaseActivity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class TTWebViewLoadingActivity extends BaseActivity {
    public static final Companion Companion = new Companion();
    public int currentPercent;
    public MiniAppTTWebLoadStateManager.State lastState;
    public int mCallbackId = -1;
    public int targetPercent;

    public static final class Companion {
    }

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.tt.miniapp.activity.TTWebViewLoadingActivity.com_tt_miniapp_activity_TTWebViewLoadingActivity__onCreate$___twin___()");
    }

    public static void android_widget_TextView_fork_by_sceneContext_setId(TextView textView, int i) {
        textView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(textView, "com.tt.miniapp.activity.TTWebViewLoadingActivity.com_tt_miniapp_activity_TTWebViewLoadingActivity__onCreate$___twin___()");
    }

    public boolean com_tt_miniapp_activity_TTWebViewLoadingActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapp_activity_TTWebViewLoadingActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_tt_miniapp_activity_TTWebViewLoadingActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_tt_miniapp_activity_TTWebViewLoadingActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_tt_miniapp_activity_TTWebViewLoadingActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapp_activity_TTWebViewLoadingActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_tt_miniapp_activity_TTWebViewLoadingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_tt_miniapp_activity_TTWebViewLoadingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_activity_TTWebViewLoadingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        BdpLogger.i("TTWebViewLoadingActivity", "onBackPressed");
        MiniAppTTWebLoadStateManager miniAppTTWebLoadStateManager = MiniAppTTWebLoadStateManager.LIZ;
        int i = this.mCallbackId;
        miniAppTTWebLoadStateManager.getClass();
        SparseArray<C0JMZ> sparseArray = MiniAppTTWebLoadStateManager.LIZIZ;
        C0JMZ c0jmz = sparseArray.get(i);
        if (c0jmz == null) {
            BdpLogger.e("TTWebLoadStateManager", "Load cancel but callback is null.");
        } else {
            c0jmz.onCancel();
            sparseArray.remove(i);
        }
        finish();
    }

    public static void com_tt_miniapp_activity_TTWebViewLoadingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(TTWebViewLoadingActivity tTWebViewLoadingActivity) {
        com_tt_miniapp_activity_TTWebViewLoadingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(tTWebViewLoadingActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(tTWebViewLoadingActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.act.TTWebViewLoadingActivity", "com_tt_miniapp_activity_TTWebViewLoadingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapp_activity_TTWebViewLoadingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(TTWebViewLoadingActivity tTWebViewLoadingActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(tTWebViewLoadingActivity);
        tTWebViewLoadingActivity.com_tt_miniapp_activity_TTWebViewLoadingActivity__onResume$___twin___();
    }

    public static void com_tt_miniapp_activity_TTWebViewLoadingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(TTWebViewLoadingActivity tTWebViewLoadingActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(tTWebViewLoadingActivity);
        tTWebViewLoadingActivity.com_tt_miniapp_activity_TTWebViewLoadingActivity__onStart$___twin___();
    }

    public static void com_tt_miniapp_activity_TTWebViewLoadingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(TTWebViewLoadingActivity tTWebViewLoadingActivity) {
        tTWebViewLoadingActivity.com_tt_miniapp_activity_TTWebViewLoadingActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(tTWebViewLoadingActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.act.TTWebViewLoadingActivity", "com_tt_miniapp_activity_TTWebViewLoadingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void com_tt_miniapp_activity_TTWebViewLoadingActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        this.mCallbackId = getIntent().getIntExtra("callback_id", -1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate, callbackId: ");
        sb.append(this.mCallbackId);
        BdpLogger.i("TTWebViewLoadingActivity", StringBuilderCache.release(sb));
        MiniAppTTWebLoadStateManager.LIZ.getClass();
        this.lastState = MiniAppTTWebLoadStateManager.LIZ();
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setBackgroundColor(-1);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, relativeLayout);
        View view = new View(this);
        android_view_View_fork_by_sceneContext_setId(view, View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(1, 1);
        layoutParams.addRule(13);
        relativeLayout.addView(view, layoutParams);
        final TextView textView = new TextView(this);
        android_widget_TextView_fork_by_sceneContext_setId(textView, View.generateViewId());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(2, view.getId());
        layoutParams2.addRule(14);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        textView.setTextColor(-14540254);
        textView.setTextSize(1, 17.0f);
        textView.setSingleLine();
        textView.setPaddingRelative(10, 0, 10, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText("");
        relativeLayout.addView(textView);
        RoundedImageView roundedImageView = new RoundedImageView(this);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 66.0f, getResources().getDisplayMetrics());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iApplyDimension, iApplyDimension);
        layoutParams3.addRule(2, textView.getId());
        layoutParams3.addRule(14);
        layoutParams3.bottomMargin = (int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundedImageView, layoutParams3);
        roundedImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        roundedImageView.setImageResource(R.drawable.__res_0x7f08469f);
        relativeLayout.addView(roundedImageView);
        final TextView textView2 = new TextView(this);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(3, view.getId());
        layoutParams4.addRule(14);
        layoutParams4.topMargin = (int) TypedValue.applyDimension(1, 9.0f, getResources().getDisplayMetrics());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams4);
        textView2.setGravity(17);
        textView2.setTextColor(-6710887);
        textView2.setTextSize(1, 16.0f);
        textView2.setText("0%");
        relativeLayout.addView(textView2);
        TimonTransmit.android_view_View_postDelayed(textView2, new Runnable() { // from class: com.tt.miniapp.activity.TTWebViewLoadingActivity.onCreate.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                MiniAppTTWebLoadStateManager.LIZ.getClass();
                final MiniAppTTWebLoadStateManager.State stateLIZ = MiniAppTTWebLoadStateManager.LIZ();
                TTWebViewLoadingActivity tTWebViewLoadingActivity = TTWebViewLoadingActivity.this;
                tTWebViewLoadingActivity.lastState = stateLIZ;
                int i = stateLIZ.a;
                if (i == 200) {
                    textView.setText(tTWebViewLoadingActivity.getString(R.string.__res_0x7f115a10));
                    textView2.setText("100%");
                    TextView textView3 = textView2;
                    final TTWebViewLoadingActivity tTWebViewLoadingActivity2 = TTWebViewLoadingActivity.this;
                    TimonTransmit.android_view_View_postDelayed(textView3, new Runnable() { // from class: com.tt.miniapp.activity.TTWebViewLoadingActivity$onCreate$5$run$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            BdpLogger.i("TTWebViewLoadingActivity", "onClickSuccess");
                            MiniAppTTWebLoadStateManager miniAppTTWebLoadStateManager = MiniAppTTWebLoadStateManager.LIZ;
                            int i2 = tTWebViewLoadingActivity2.mCallbackId;
                            miniAppTTWebLoadStateManager.getClass();
                            SparseArray<C0JMZ> sparseArray = MiniAppTTWebLoadStateManager.LIZIZ;
                            C0JMZ c0jmz = sparseArray.get(i2);
                            if (c0jmz == null) {
                                BdpLogger.e("TTWebLoadStateManager", "Load success but callback is null.");
                            } else {
                                c0jmz.onSuccess();
                                sparseArray.remove(i2);
                            }
                            tTWebViewLoadingActivity2.finish();
                        }
                    }, 100L);
                    return;
                }
                if (i < 0) {
                    textView.setText(tTWebViewLoadingActivity.getString(R.string.__res_0x7f115a12));
                    String string = TTWebViewLoadingActivity.this.getString(R.string.__res_0x7f115a9f);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.microapp_m_retry_later)");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("code: ");
                    sb2.append(stateLIZ.b);
                    sb2.append('\n');
                    sb2.append(string);
                    SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb2));
                    final TTWebViewLoadingActivity tTWebViewLoadingActivity3 = TTWebViewLoadingActivity.this;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: com.tt.miniapp.activity.TTWebViewLoadingActivity$onCreate$5$run$2
                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public void updateDrawState(TextPaint ds) {
                            Intrinsics.checkNotNullParameter(ds, "ds");
                            super.updateDrawState(ds);
                            ds.setColor(-13987625);
                            ds.setUnderlineText(false);
                        }

                        @Override // android.text.style.ClickableSpan
                        public void onClick(View widget) {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            BdpLogger.i("TTWebViewLoadingActivity", "onClickFail");
                            MiniAppTTWebLoadStateManager miniAppTTWebLoadStateManager = MiniAppTTWebLoadStateManager.LIZ;
                            int i2 = tTWebViewLoadingActivity3.mCallbackId;
                            MiniAppTTWebLoadStateManager.State state = stateLIZ;
                            miniAppTTWebLoadStateManager.getClass();
                            Intrinsics.checkNotNullParameter(state, "state");
                            SparseArray<C0JMZ> sparseArray = MiniAppTTWebLoadStateManager.LIZIZ;
                            C0JMZ c0jmz = sparseArray.get(i2);
                            if (c0jmz == null) {
                                BdpLogger.e("TTWebLoadStateManager", "Load fail but callback is null.");
                            } else {
                                c0jmz.onFailure();
                                sparseArray.remove(i2);
                            }
                            tTWebViewLoadingActivity3.finish();
                        }
                    }, spannableString.length() - string.length(), spannableString.length(), 17);
                    textView2.setText(spannableString);
                    textView2.setHighlightColor(0);
                    textView2.setMovementMethod(LinkMovementMethod.getInstance());
                    return;
                }
                if (i != 1) {
                    if (i != 101) {
                        if (i != 102) {
                            return;
                        }
                        tTWebViewLoadingActivity.targetPercent = 99;
                        int i2 = tTWebViewLoadingActivity.currentPercent;
                        if (i2 < 99) {
                            tTWebViewLoadingActivity.currentPercent = i2 + 1;
                        }
                        textView.setText(tTWebViewLoadingActivity.getString(R.string.__res_0x7f115a15));
                        TextView textView4 = textView2;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(TTWebViewLoadingActivity.this.currentPercent);
                        sb3.append('%');
                        textView4.setText(StringBuilderCache.release(sb3));
                        TimonTransmit.android_view_View_postDelayed(textView2, this, 20L);
                        return;
                    }
                    tTWebViewLoadingActivity.targetPercent = 90;
                    int i3 = tTWebViewLoadingActivity.currentPercent;
                    if (i3 < 90) {
                        tTWebViewLoadingActivity.currentPercent = i3 + 1;
                    }
                    textView.setText(tTWebViewLoadingActivity.getString(R.string.__res_0x7f115a15));
                    TextView textView5 = textView2;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(TTWebViewLoadingActivity.this.currentPercent);
                    sb4.append('%');
                    textView5.setText(StringBuilderCache.release(sb4));
                    TimonTransmit.android_view_View_postDelayed(textView2, this, 20L);
                    return;
                }
                int i4 = (int) (stateLIZ.b * 0.8d);
                tTWebViewLoadingActivity.targetPercent = i4;
                int i5 = tTWebViewLoadingActivity.currentPercent;
                if (i5 < i4) {
                    tTWebViewLoadingActivity.currentPercent = i5 + 1;
                }
                textView.setText(tTWebViewLoadingActivity.getString(R.string.__res_0x7f115a15));
                TextView textView6 = textView2;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(TTWebViewLoadingActivity.this.currentPercent);
                sb5.append('%');
                textView6.setText(StringBuilderCache.release(sb5));
                TimonTransmit.android_view_View_postDelayed(textView2, this, 20L);
            }
        }, 20L);
    }

    public static void com_tt_miniapp_activity_TTWebViewLoadingActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(TTWebViewLoadingActivity tTWebViewLoadingActivity, Bundle bundle) {
        String name = tTWebViewLoadingActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(tTWebViewLoadingActivity.getSupportFragmentManager());
        }
        tTWebViewLoadingActivity.com_tt_miniapp_activity_TTWebViewLoadingActivity__onCreate$___twin___(bundle);
    }

    public static boolean com_tt_miniapp_activity_TTWebViewLoadingActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(TTWebViewLoadingActivity tTWebViewLoadingActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), tTWebViewLoadingActivity.getClass().getName(), null);
        }
        return tTWebViewLoadingActivity.com_tt_miniapp_activity_TTWebViewLoadingActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
