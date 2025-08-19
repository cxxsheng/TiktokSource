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
import com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity;
import com.ss.android.ugc.aweme.teen.base.ui.NoScrollDmtRtlViewPager;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParamsKt;
import com.ss.android.ugc.aweme.teen.detailfeed.model.GrootParams;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.profile.api.mob.TeenAuthorMobHelper;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenDetailFeedActivity extends TeenBaseComponentActivity {
    public boolean e;
    public String f;
    public NoScrollDmtRtlViewPager h;
    public C1306990k0U i;
    public String b = "";
    public int c = 1;
    public GrootParams d = new GrootParams("", -1, "");
    public MobParams g = MobParamsKt.getEMPTY_MOB_PARAMS();
    public final ArrayList<TeenAmeBaseFragment> j = new ArrayList<>();

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity
    public final SparseArray<InterfaceC1304000jvf> Y3() {
        SparseArray<InterfaceC1304000jvf> sparseArray = new SparseArray<>();
        ModelExtKt.LIZ(sparseArray, new C1218400hhb());
        return sparseArray;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (interceptBack()) {
            return;
        }
        super.onBackPressed();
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
        String enterFrom = this.g.getEnterFrom();
        HashMap<String, String> extraMob = this.g.getExtraMob();
        teenAuthorMobHelper.getClass();
        TeenAuthorMobHelper.LIZ(extraMob, aweme, enterFrom, "slide_left");
    }

    public final boolean interceptBack() throws Resources.NotFoundException {
        NoScrollDmtRtlViewPager noScrollDmtRtlViewPager = this.h;
        if (noScrollDmtRtlViewPager != null && noScrollDmtRtlViewPager.getCurrentItem() == 1) {
            NoScrollDmtRtlViewPager noScrollDmtRtlViewPager2 = this.h;
            if (noScrollDmtRtlViewPager2 != null) {
                noScrollDmtRtlViewPager2.LJJJ(0, true);
            }
            return true;
        }
        if (Intrinsics.areEqual(this.g.getEnterFrom(), "others_homepage") && C1304050jvk.LIZ()) {
            Z3();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.det2.ui.act.TeenDetailFeedActivity", "com_ss_android_ugc_aweme_teen_detailfeed_ui_activity_TeenDetailFeedActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.det2.ui.act.TeenDetailFeedActivity", "com_ss_android_ugc_aweme_teen_detailfeed_ui_activity_TeenDetailFeedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.det2.ui.act.TeenDetailFeedActivity", "INVOKESPECIAL_com_ss_android_ugc_aweme_teen_detailfeed_ui_activity_TeenDetailFeedActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        if (C1295300jhd.LIZ()) {
            ScrollSwitchViewModel.Companion.get(this).setScreenOrientation(newConfig.orientation);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x02ea  */
    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r20) throws android.content.res.Resources.NotFoundException, java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.detailfeed.ui.activity.TeenDetailFeedActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenDetailFeedActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
