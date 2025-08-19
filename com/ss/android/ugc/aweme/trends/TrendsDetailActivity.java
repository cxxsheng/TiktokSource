package com.ss.android.ugc.aweme.trends;

import X.C0XIN;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1272600j71;
import X.C1332420kfV;
import X.C2234501CQz;
import X.InterfaceC714370RtQ;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.component.activity.ChainLifecycleActivity;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.performance.IAVPerformance;
import com.ss.android.ugc.aweme.trends.ab.TrendsDetailAndInflaterSwitch;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.ui.TrendsDetailFragment;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.utils.DetailMobScene;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class TrendsDetailActivity extends ChainLifecycleActivity implements C0XIN {
    public TrendsDetailActivityPageData b;
    public final List<InterfaceC714370RtQ> c = new ArrayList();
    public final IAVPerformance d;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        C1272600j71.LIZ(this);
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.activity.ChainLifecycleActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        IAVPerformance iAVPerformance = this.d;
        if (iAVPerformance != null) {
            iAVPerformance.step("trends_detail_page", "onResume");
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.activity.ChainLifecycleActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    public TrendsDetailActivity() {
        IAVPerformance iAVPerformanceProvideAVPerformance;
        IAVMonitorService iAVMonitorServiceMonitorService;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null && (iAVMonitorServiceMonitorService = iExternalService.monitorService()) != null) {
            iAVPerformanceProvideAVPerformance = iAVMonitorServiceMonitorService.provideAVPerformance();
        } else {
            iAVPerformanceProvideAVPerformance = null;
        }
        this.d = iAVPerformanceProvideAVPerformance;
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.activity.ChainLifecycleActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tre.TrendsDetailActivity", "com_ss_android_ugc_aweme_trends_TrendsDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.tre.TrendsDetailActivity", "com_ss_android_ugc_aweme_trends_TrendsDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bd  */
    @Override // com.bytedance.ies.ugc.aweme.category.component.activity.ChainLifecycleActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            r7 = this;
            super.onDestroy()
            com.gyf.barlibrary.ImmersionBar r0 = com.gyf.barlibrary.ImmersionBar.with(r7)
            r0.destroy()
            com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData r6 = r7.b
            if (r6 == 0) goto La3
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils.LIZ
            java.util.List<java.util.List<java.lang.String>> r3 = com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils.LIZJ
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            boolean r0 = r3.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lbd
            java.util.List<java.lang.Integer> r2 = com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils.LIZIZ
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            boolean r0 = r2.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lbd
            int r0 = r3.size()
            int r0 = r0 + (-1)
            java.lang.Object r0 = r3.get(r0)
            java.util.List r0 = (java.util.List) r0
            int r0 = r0.size()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            int r0 = r3.size()
            int r0 = r0 + (-1)
            r3.remove(r0)
            int r0 = r2.size()
            int r0 = r0 + (-1)
            r2.remove(r0)
        L4e:
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r6.getAweme()
            com.ss.android.ugc.aweme.services.IAVMobService r3 = com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils.LIZIZ()
            if (r3 == 0) goto La3
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "num"
            r4.appendParam(r0, r1)
            com.ss.ugc.aweme.TrendsInfo r0 = r6.getTrendsInfo()
            java.lang.String r2 = "music_id"
            if (r0 == 0) goto Lbb
            java.lang.String r1 = com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils.LJI(r0)
        L6d:
            java.lang.String r0 = "trends_type"
            r4.appendParam(r0, r1)
            com.ss.ugc.aweme.TrendsInfo r0 = r6.getTrendsInfo()
            if (r0 == 0) goto L7c
            java.lang.String r2 = com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils.LJI(r0)
        L7c:
            java.lang.String r0 = "item_trends_type"
            r4.appendParam(r0, r2)
            java.lang.String r1 = "is_trends_page"
            java.lang.String r0 = "1"
            r4.appendParam(r1, r0)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "single_song"
            r4.appendParam(r1, r0)
            if (r5 == 0) goto L9a
            java.lang.String r1 = com.ss.android.ugc.aweme.feed.utils.AwemeMaterialUtil.LIZIZ(r5)
            java.lang.String r0 = "item_sucai_type"
            r4.appendParam(r0, r1)
        L9a:
            java.util.Map r1 = r4.builder()
            java.lang.String r0 = "detail_page_client_show_num"
            r3.onEventV3(r0, r1)
        La3:
            int r2 = r7.hashCode()
            java.util.HashMap<java.lang.Integer, X.0kjt> r1 = X.C1334690kjA.LJIIIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r0 = r1.containsKey(r0)
            if (r0 == 0) goto Lba
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.remove(r0)
        Lba:
            return
        Lbb:
            r1 = r2
            goto L6d
        Lbd:
            java.lang.String r1 = "0"
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.TrendsDetailActivity.onDestroy():void");
    }

    @Override // X.C0XIN
    public final void unRegisterActivityOnKeyDownListener(InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.c).remove(listener);
    }

    @Override // X.C0XIN
    public final void registerActivityOnKeyDownListener(InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.c).contains(listener)) {
            ((ArrayList) this.c).add(listener);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.activity.ChainLifecycleActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Long enterTimestamp;
        String str;
        String str2;
        TrendsInfo trendsInfo;
        Map<String, String> mobParam;
        Map<String, String> mobParam2;
        Bundle originBundle;
        String str3;
        String str4;
        String name = TrendsDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        IAVPerformance iAVPerformance = this.d;
        if (iAVPerformance != null) {
            iAVPerformance.start("trends_detail_page", "onCreate_start");
        }
        C1332420kfV.LIZ(hashCode(), DetailMobScene.TRENDS_DETAIL);
        super.onCreate(bundle);
        if (TrendsDetailAndInflaterSwitch.LIZ()) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, C2234501CQz.LIZ(this, R.layout.__res_0x7f0d2178));
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2178);
        }
        findViewById(R.id.container).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        Bundle extras = getIntent().getExtras();
        TrendsDetailActivityPageData trendsDetailActivityPageData = new TrendsDetailActivityPageData();
        trendsDetailActivityPageData.bindData(extras);
        this.b = trendsDetailActivityPageData;
        TrendsInfo trendsInfo2 = trendsDetailActivityPageData.getTrendsInfo();
        if (trendsInfo2 != null && trendsInfo2.id == 0 && (((str3 = trendsInfo2.flashMobId) == null || str3.length() == 0) && trendsInfo2.ugId == 0 && trendsInfo2.majorUgId == 0 && trendsInfo2.minorUgId == 0 && trendsInfo2.musicId == 0 && ((str4 = trendsInfo2.flashMobTitle) == null || str4.length() == 0))) {
            finish();
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("trends_detail_fragment_tag");
        if (fragmentFindFragmentByTag == null) {
            TrendsDetailActivityPageData trendsDetailActivityPageData2 = this.b;
            fragmentFindFragmentByTag = new TrendsDetailFragment();
            if (trendsDetailActivityPageData2 != null) {
                originBundle = trendsDetailActivityPageData2.getOriginBundle();
            } else {
                originBundle = null;
            }
            fragmentFindFragmentByTag.setArguments(originBundle);
        }
        fragmentTransactionBeginTransaction.replace(R.id.container, fragmentFindFragmentByTag, "trends_detail_fragment_tag");
        fragmentTransactionBeginTransaction.commit();
        TrendsDetailActivityPageData trendsDetailActivityPageData3 = this.b;
        if (trendsDetailActivityPageData3 != null && (enterTimestamp = trendsDetailActivityPageData3.getEnterTimestamp()) != null) {
            long jLongValue = enterTimestamp.longValue();
            Lazy lazy = TrendsDetailMobUtils.LIZ;
            TrendsDetailActivityPageData trendsDetailActivityPageData4 = this.b;
            long j = jCurrentTimeMillis - jLongValue;
            IAVMobService iAVMobServiceLIZIZ = TrendsDetailMobUtils.LIZIZ();
            if (iAVMobServiceLIZIZ != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Object objValueOf = "";
                if (trendsDetailActivityPageData4 == null || (mobParam2 = trendsDetailActivityPageData4.getMobParam()) == null || (str = mobParam2.get("enter_from")) == null) {
                    str = "";
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                if (trendsDetailActivityPageData4 == null || (mobParam = trendsDetailActivityPageData4.getMobParam()) == null || (str2 = mobParam.get("enter_method")) == null) {
                    str2 = "";
                }
                eventMapBuilderNewBuilder.appendParam("enter_method", str2);
                eventMapBuilderNewBuilder.appendParam("duration", j);
                if (trendsDetailActivityPageData4 != null && (trendsInfo = trendsDetailActivityPageData4.getTrendsInfo()) != null) {
                    objValueOf = Long.valueOf(trendsInfo.musicId);
                }
                eventMapBuilderNewBuilder.appendParam("music_id", objValueOf);
                iAVMobServiceLIZIZ.onEventV3("enter_trends_detail_duration", eventMapBuilderNewBuilder.builder());
            }
        }
        IAVPerformance iAVPerformance2 = this.d;
        if (iAVPerformance2 != null) {
            iAVPerformance2.step("trends_detail_page", "onCreate_end");
        }
        ((ArrayList) TrendsDetailMobUtils.LIZIZ).add(0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TrendsDetailActivity.class.getName(), null);
        }
        if (!isViewValid()) {
            return false;
        }
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            if (((InterfaceC714370RtQ) it.next()).onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }
}
