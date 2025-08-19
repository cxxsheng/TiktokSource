package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C1261510ip8;
import X.C1261570ipE;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes23.dex */
public final class LocalPublishFailedDialogActivity extends AppCompatActivity {
    public Map<Integer, View> a = new LinkedHashMap();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.LocalPublishFailedDialogActivity", "com_ss_android_ugc_aweme_shortvideo_ui_LocalPublishFailedDialogActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.ui.LocalPublishFailedDialogActivity", "com_ss_android_ugc_aweme_shortvideo_ui_LocalPublishFailedDialogActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = LocalPublishFailedDialogActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0115);
        if (getIntent() != null) {
            String stringExtra = getIntent().getStringExtra("errorStage");
            String stringExtra2 = getIntent().getStringExtra("errorCode");
            String stringExtra3 = getIntent().getStringExtra("extra_msg");
            ((TextView) _$_findCachedViewById(R.id.txt_title)).setText("发布失败");
            ((TextView) _$_findCachedViewById(R.id._3pd_res_0x7f0ac0c8)).setAutoLinkMask(1);
            ((TextView) _$_findCachedViewById(R.id._3pd_res_0x7f0ac0c8)).setText("仅线下测试时展示，错误阶段 错误码详见： zjsms.com/dBTD7fX");
            TextView textView = (TextView) _$_findCachedViewById(R.id._3on_res_0x7f0ac0aa);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("错误码：");
            sb.append(stringExtra2);
            textView.setText(StringBuilderCache.release(sb));
            W3(textView, 4, textView.getText().length());
            TextView textView2 = (TextView) _$_findCachedViewById(R.id._3oq_res_0x7f0ac0ad);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("错误阶段：");
            sb2.append(stringExtra);
            textView2.setText(StringBuilderCache.release(sb2));
            W3(textView2, 5, textView2.getText().length());
            ((TextView) _$_findCachedViewById(R.id._3pj_res_0x7f0ac0ce)).setText(stringExtra3);
            ((TextView) _$_findCachedViewById(R.id.e68)).setText("拷贝到剪贴板");
            ((TextView) _$_findCachedViewById(R.id.zjy)).setText("确定");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.zjy), new ACListenerS40S0100000_2(this, 3949));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LocalPublishFailedDialogActivity.class.getName(), null);
        }
        if (i == 4) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void W3(TextView textView, int i, int i2) {
        SpannableString spannableString = new SpannableString(textView.getText().toString());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), i, i2, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(-65536), i, i2, 33);
        textView.setText(spannableString);
    }
}
