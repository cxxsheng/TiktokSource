package com.ss.android.ugc.aweme.hotspot;

import X.C0YWG;
import X.C0YWH;
import X.C1070910dri;
import X.C1077980e37;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1319610kKq;
import X.C1320450kMC;
import X.C2002107m4;
import X.C775840UOt;
import X.C819710Vyw;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.discover.model.IHotSpotDetailActivity;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotPushGuideExperiment;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotWidgetCombineGuideExperiment;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotPageState;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.DownGradeSearchService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class HotSpotDetailActivity extends DetailActivity implements IHotSpotDetailActivity {
    public static final /* synthetic */ int P1 = 0;
    public final Lazy H1 = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 301));
    public final Lazy L1 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 296));

    static {
        new C1320450kMC();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final int v4() {
        return R.layout.__res_0x7f0d15df;
    }

    public final HotSpotMainViewModel d5() {
        return (HotSpotMainViewModel) this.H1.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public HotSpotDetailActivity() {
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            iLiveOuterServiceLLLLLLIL.LJJIJLIJ();
            C819710Vyw.LIZ.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.HotSpotDetailActivity", "com_ss_android_ugc_aweme_hotspot_HotSpotDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.hot.HotSpotDetailActivity", "com_ss_android_ugc_aweme_hotspot_HotSpotDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        String stringExtra;
        C775840UOt c775840UOt;
        super.finish();
        Intent intent = getIntent();
        String stringExtra2 = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("enter_from");
        } else {
            stringExtra = null;
        }
        Intent intent2 = getIntent();
        if (intent2 != null) {
            stringExtra2 = intent2.getStringExtra("react_id");
        }
        if (stringExtra2 != null && stringExtra2.length() != 0 && stringExtra != null && stringExtra.length() != 0) {
            ((ISearchService) ServiceManagerExt.getOrDefault((Class<DownGradeSearchService>) ISearchService.class, new DownGradeSearchService())).LLILZ().LIZ(C2002107m4.al1(this), stringExtra, stringExtra2);
        }
        if ((HotspotWidgetCombineGuideExperiment.LIZ() || ((c775840UOt = (C775840UOt) HotspotPushGuideExperiment.LIZIZ.getValue()) != null && c775840UOt.LIZIZ())) && d5().i != null && Intrinsics.areEqual(d5().bl1().getPreviousPage(), "general_search")) {
            EventBusWrapper.post(new Object() { // from class: X.0YfW
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final void B4(Bundle bundle) {
        super.B4(bundle);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity
    public final DetailFragment h4(FeedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        param.setEventTrackSourceList(CollectionsKt__CollectionsKt.arrayListOf("HOT_SPOT_SOURCE_KEY"));
        param.setYszCid(getIntent().getStringExtra("ysz_cid"));
        Bundle bundle = new Bundle();
        bundle.putSerializable("feed_param", param);
        HotSpotDetailFragment hotSpotDetailFragment = new HotSpotDetailFragment();
        hotSpotDetailFragment.setArguments(bundle);
        return hotSpotDetailFragment;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        boolean z;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.HotSpotDetailActivity", "INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_HotSpotDetailActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        C1319610kKq c1319610kKq = (C1319610kKq) this.L1.getValue();
        if (newConfig.orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        c1319610kKq.g.setValue(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        d5();
        super.onCreate(bundle);
        if (getIntent().getBooleanExtra("hot_spot_default_anim", false)) {
            overridePendingTransition(R.anim.__res_0x7f0101d9, 0);
        }
        HotSpotParam hotSpotParam = C1070910dri.b;
        C1070910dri.b = null;
        if (hotSpotParam == null) {
            hotSpotParam = new HotSpotParam();
        }
        Activity activity = ViewUtils.getActivity(this);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ((C1070910dri) ViewModelProviders.of((FragmentActivity) activity).get(C1070910dri.class)).a = hotSpotParam;
        C0YWH c0ywhLIZ = C0YWG.LIZ(this);
        String entryName = hotSpotParam.getEntryName();
        Intrinsics.checkNotNullExpressionValue(entryName, "getEntryName(...)");
        c0ywhLIZ.Yk1("trending_page_source", entryName);
        if (hotSpotParam.getOutAwemeId() != null) {
            C0YWH c0ywhLIZ2 = C0YWG.LIZ(this);
            String outAwemeId = hotSpotParam.getOutAwemeId();
            Intrinsics.checkNotNullExpressionValue(outAwemeId, "getOutAwemeId(...)");
            c0ywhLIZ2.Yk1("outer_group_id", outAwemeId);
        }
        String str = hotSpotParam.extra.get("relativity");
        if (str != null) {
            C0YWG.LIZ(this).Yk1("outer_group_id_relativity", str);
        }
        d5().s = getIntent().getIntExtra("extra_key_word_type", 0);
        HotSpotMainViewModel hotSpotMainViewModelD5 = d5();
        ALambdaS912S0100000_28 aLambdaS912S0100000_28 = new ALambdaS912S0100000_28(this, 149);
        hotSpotMainViewModelD5.getClass();
        hotSpotMainViewModelD5.b = aLambdaS912S0100000_28;
        C1077980e37.LIZ(HotSpotPageState.ACTIVITY_CREATE, false);
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
