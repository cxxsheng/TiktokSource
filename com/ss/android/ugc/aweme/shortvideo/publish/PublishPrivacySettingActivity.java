package com.ss.android.ugc.aweme.shortvideo.publish;

import X.AbstractC817160Vup;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2317371Fga;
import X.C821650W4y;
import X.InterfaceC817150Vuo;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PublishPrivacySettingActivity extends AppCompatActivity {
    public Map<Integer, View> a = new LinkedHashMap();
    public boolean b;
    public HashMap<String, String> c;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putBoolean("comment_item_checked", ((CommonItemView) _$_findCachedViewById(R.id.eco)).LJIIIZ());
        bundle.putBoolean("react_duet_item_checked", ((CommonItemView) _$_findCachedViewById(R.id.vge)).LJIIIZ());
        intent.putExtras(bundle);
        setResult(-1, intent);
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.pu.PublishPrivacySettingActivity", "com_ss_android_ugc_aweme_shortvideo_publish_PublishPrivacySettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.pu.PublishPrivacySettingActivity", "com_ss_android_ugc_aweme_shortvideo_publish_PublishPrivacySettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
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
        String name = PublishPrivacySettingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0146);
        this.b = getIntent().getBooleanExtra("comment_item_checked", false);
        getIntent().getBooleanExtra("react_duet_item_checked", false);
        getIntent().getBooleanExtra("download_item_checked", true);
        getIntent().getBooleanExtra("can_react_duet", true);
        getIntent().getStringExtra("creation_id");
        Serializable serializableExtra = getIntent().getSerializableExtra("mob_data");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        this.c = (HashMap) serializableExtra;
        IPublishService iPublishService = C2317371Fga.LJIILLIIL;
        CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.eco);
        boolean z = this.b;
        HashMap<String, String> map = this.c;
        iPublishService.getClass();
        new C821650W4y(commonItemView, z, map);
        _$_findCachedViewById(R.id.vge).setVisibility(8);
        ((AbstractC817160Vup) _$_findCachedViewById(R.id.title_bar)).setTitle(R.string.__res_0x7f116c63);
        ((ButtonTitleBar) _$_findCachedViewById(R.id.title_bar)).setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0Gqx
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.onBackPressed();
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PublishPrivacySettingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
