package com.ss.android.ugc.aweme.favorites.ui;

import X.C1027220cjF;
import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.widget.MyCollectionWidgetAction;
import com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class UserFavoritesNewActivity extends AmeSSActivity {
    public static final /* synthetic */ int e = 0;
    public NormalTitleBar a;
    public String b = "personal_homepage";
    public String c;
    public String d;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ImageView startBtn;
        ImageView startBtn2;
        NormalTitleBar normalTitleBar = this.a;
        if (normalTitleBar != null && (startBtn = normalTitleBar.getStartBtn()) != null && startBtn.hasOnClickListeners()) {
            NormalTitleBar normalTitleBar2 = this.a;
            if (normalTitleBar2 != null && (startBtn2 = normalTitleBar2.getStartBtn()) != null) {
                startBtn2.performClick();
                return;
            }
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fav1.ui.use100", "com_ss_android_ugc_aweme_favorites_ui_UserFavoritesNewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fav1.ui.use100", "com_ss_android_ugc_aweme_favorites_ui_UserFavoritesNewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        int iX3 = X3(getIntent());
        if (C1027220cjF.LIZIZ().enableCollectYataReconsitution() && (iX3 == 3 || iX3 == 103)) {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.statusBarColor(R.color.white);
            immersionBarWith.statusBarDarkFont(true);
            immersionBarWith.navigationBarColor(R.color.white);
            immersionBarWith.init();
            return;
        }
        ImmersionBar immersionBarWith2 = ImmersionBar.with(this);
        immersionBarWith2.statusBarColor(R.color.BGPrimary);
        immersionBarWith2.autoStatusBarDarkModeEnable(true);
        immersionBarWith2.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        ViewGroup.LayoutParams layoutParams;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        int iX3 = X3(getIntent());
        if ((iX3 != 3 && iX3 != 103) || !C1027220cjF.LIZIZ().enableCollectYataReconsitution()) {
            return;
        }
        NormalTitleBar normalTitleBar = this.a;
        if (normalTitleBar != null && (layoutParams = normalTitleBar.getLayoutParams()) != null) {
            layoutParams.height = 0;
        }
        NormalTitleBar normalTitleBar2 = this.a;
        if (normalTitleBar2 != null) {
            normalTitleBar2.setVisibility(4);
        }
        View viewFindViewById = findViewById(R.id._0n__res_0x7f0aada2);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01fe  */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, androidx.fragment.app.Fragment] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init() {
        /*
            Method dump skipped, instructions count: 1012
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.favorites.ui.UserFavoritesNewActivity.init():void");
    }

    public static int X3(Intent intent) {
        Object obj;
        Object obj2;
        String string;
        Bundle extras;
        Object obj3;
        String string2;
        Bundle extras2;
        Integer numValueOf = null;
        if (intent != null && (extras2 = intent.getExtras()) != null) {
            obj = extras2.get("enter_from");
        } else {
            obj = null;
        }
        int i = -1;
        if (Intrinsics.areEqual(obj, "message")) {
            if (intent == null || (extras = intent.getExtras()) == null || (obj3 = extras.get("user_favorites_type_key")) == null || (string2 = obj3.toString()) == null) {
                return -1;
            }
            return Integer.parseInt(string2);
        }
        if (intent != null) {
            try {
                Bundle extras3 = intent.getExtras();
                if (extras3 != null && (obj2 = extras3.get("user_favorites_type_key")) != null && (string = obj2.toString()) != null) {
                    i = Integer.parseInt(string);
                    return i;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fav1.ui.use100", "gkfint2", "java/lang/Throwable", ProfileManager.VERSION);
                Bundle extras4 = intent.getExtras();
                if (extras4 != null) {
                    numValueOf = Integer.valueOf(extras4.getInt("user_favorites_type_key", i));
                }
                Intrinsics.checkNotNull(numValueOf);
                return numValueOf.intValue();
            }
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        String name = UserFavoritesNewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        requestDisableOptimizeViewHierarchy();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3284);
        Intent intent = getIntent();
        if (intent != null) {
            if (intent.hasExtra("enter_from")) {
                stringExtra = intent.getStringExtra("enter_from");
                Intrinsics.checkNotNull(stringExtra);
            } else {
                stringExtra = "h5";
            }
            this.b = stringExtra;
            if (intent.hasExtra("enter_method")) {
                stringExtra2 = intent.getStringExtra("enter_method");
            } else {
                stringExtra2 = "click_h5";
            }
            this.c = stringExtra2;
            if (intent.hasExtra("tab_name")) {
                this.d = intent.getStringExtra("tab_name");
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (!TextUtils.isEmpty(this.b)) {
                eventMapBuilderNewBuilder.appendParam("enter_from", this.b);
            }
            if (intent.hasExtra("scene_id")) {
                eventMapBuilderNewBuilder.appendParam("scene_id", intent.getIntExtra("scene_id", 0));
            }
            if (!TextUtils.isEmpty(this.c)) {
                eventMapBuilderNewBuilder.appendParam("enter_method", this.c);
            }
            if (!TextUtils.isEmpty(this.d)) {
                eventMapBuilderNewBuilder.appendParam("tab_name", this.d);
            }
            int intExtra = intent.getIntExtra("group_source", -1);
            if (intExtra != -1) {
                eventMapBuilderNewBuilder.appendParam("group_source", intExtra);
            }
            String stringExtra3 = intent.getStringExtra("episode_type");
            if (!TextUtils.isEmpty(stringExtra3)) {
                eventMapBuilderNewBuilder.appendParam("episode_type", stringExtra3);
            }
            String stringExtra4 = intent.getStringExtra("album_id");
            if (!TextUtils.isEmpty(stringExtra4)) {
                eventMapBuilderNewBuilder.appendParam("album_id", stringExtra4);
            }
            String stringExtra5 = intent.getStringExtra("episode_id");
            if (!TextUtils.isEmpty(stringExtra5)) {
                eventMapBuilderNewBuilder.appendParam("episode_id", stringExtra5);
            }
            String stringExtra6 = intent.getStringExtra("group_id");
            if (!TextUtils.isEmpty(stringExtra6)) {
                eventMapBuilderNewBuilder.appendParam("group_id", stringExtra6);
            }
            if (!TextUtils.isEmpty(this.d)) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_favourite", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.ui.UserFavoritesNewActivity", "com.ss.android.ugc.aweme.favorites.ui.UserFavoritesNewActivity", "initParams", "()V", "0");
            }
            String str = this.b;
            MyCollectionWidgetAction.f.getClass();
            if (Intrinsics.areEqual(str, MyCollectionWidgetAction.g.getValue())) {
                ProfileCollectWidgetManager profileCollectWidgetManager = ProfileCollectWidgetManager.LIZ;
                ProfileCollectWidgetManager.LIZJ();
            }
        }
        init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), UserFavoritesNewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
