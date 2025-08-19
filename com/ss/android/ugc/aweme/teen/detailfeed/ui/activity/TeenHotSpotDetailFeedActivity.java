package com.ss.android.ugc.aweme.teen.detailfeed.ui.activity;

import X.C1218400hhb;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1295300jhd;
import X.C1304050jvk;
import X.C1306990k0U;
import X.InterfaceC1304000jvf;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.SparseArray;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParamsKt;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.profile.api.mob.TeenAuthorMobHelper;
import dmt.viewpager.DmtRtlViewPager;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenHotSpotDetailFeedActivity extends TeenBaseComponentActivity {
    public TeenHotSpot b;
    public String e;
    public boolean f;
    public DmtRtlViewPager g;
    public C1306990k0U h;
    public MobParams c = MobParamsKt.getEMPTY_MOB_PARAMS();
    public String d = "";
    public final ArrayList<TeenAmeBaseFragment> i = new ArrayList<>();
    public String j = "";

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity
    public final SparseArray<InterfaceC1304000jvf> Y3() {
        SparseArray<InterfaceC1304000jvf> sparseArray = new SparseArray<>();
        ModelExtKt.LIZ(sparseArray, new C1218400hhb());
        return sparseArray;
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void Z3() {
        Aweme aweme;
        Object awemeInfo = ScrollSwitchViewModel.Companion.get(this).getAwemeInfo();
        if (awemeInfo instanceof Aweme) {
            aweme = (Aweme) awemeInfo;
        } else {
            aweme = null;
        }
        TeenAuthorMobHelper teenAuthorMobHelper = TeenAuthorMobHelper.LIZ;
        HashMap<String, String> extraMob = this.c.getExtraMob();
        teenAuthorMobHelper.getClass();
        TeenAuthorMobHelper.LIZ(extraMob, aweme, "trending_page", "slide_left");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() throws Resources.NotFoundException {
        DmtRtlViewPager dmtRtlViewPager = this.g;
        if (dmtRtlViewPager != null && dmtRtlViewPager.getCurrentItem() == 1) {
            DmtRtlViewPager dmtRtlViewPager2 = this.g;
            if (dmtRtlViewPager2 != null) {
                dmtRtlViewPager2.LJJJ(0, true);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(this.c.getEnterFrom(), "others_homepage") && C1304050jvk.LIZ()) {
            Z3();
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.det2.ui.act.TeenHotSpotDetailFeedActivity", "com_ss_android_ugc_aweme_teen_detailfeed_ui_activity_TeenHotSpotDetailFeedActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.det2.ui.act.TeenHotSpotDetailFeedActivity", "com_ss_android_ugc_aweme_teen_detailfeed_ui_activity_TeenHotSpotDetailFeedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.det2.ui.act.TeenHotSpotDetailFeedActivity", "INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_ui_activity_TeenHotSpotDetailFeedActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        if (C1295300jhd.LIZ()) {
            ScrollSwitchViewModel.Companion.get(this).setScreenOrientation(newConfig.orientation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0225  */
    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r18) throws android.content.res.Resources.NotFoundException, java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.detailfeed.ui.activity.TeenHotSpotDetailFeedActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenHotSpotDetailFeedActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
