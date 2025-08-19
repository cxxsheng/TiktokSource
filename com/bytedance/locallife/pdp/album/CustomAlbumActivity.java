package com.bytedance.locallife.pdp.album;

import X.C1007210cCy;
import X.C1015650cQa;
import X.C1022990ccQ;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C16HT;
import X.C207612165v;
import X.C20789016Gn;
import X.C433140Grt;
import Y.ACListenerS42S0100000_4;
import Y.AObserverS271S0100000_42;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.locallife.biz.widget.SimpleLynxView;
import com.bytedance.locallife.cube.api.model.PublishEvent;
import com.bytedance.locallife.model.album.PoiAlbumParams;
import com.bytedance.locallife.model.album.TabInfo;
import com.bytedance.locallife.pdp.album.model.CustomAlbumViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes38.dex */
public final class CustomAlbumActivity extends AppCompatActivity {
    public static final /* synthetic */ int o = 0;
    public int a;
    public boolean b;
    public boolean c;
    public PoiAlbumParams e;
    public View f;
    public SimpleLynxView g;
    public SimpleLynxView h;
    public DmtStatusView i;
    public DmtTabLayout j;
    public ViewPager k;
    public CustomAlbumViewModel l;
    public int d = 1;

    /* renamed from: m, reason: collision with root package name */
    public final Set<Integer> f8022m = new LinkedHashSet();
    public final C16HT n = new ViewPager.OnPageChangeListener() { // from class: X.16HT
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            this.a.a = i;
        }
    };

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C207612165v.LIZIZ(this);
        ImmersionBar.with(this).destroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void W3() {
        MutableLiveData<CustomAlbumViewModel.RequestStatus> mutableLiveData;
        MutableLiveData<CustomAlbumViewModel.RequestStatus> mutableLiveData2;
        if (C433140Grt.LIZ(this)) {
            CustomAlbumViewModel customAlbumViewModel = this.l;
            if (customAlbumViewModel != null && (mutableLiveData2 = customAlbumViewModel.f) != null) {
                mutableLiveData2.setValue(CustomAlbumViewModel.RequestStatus.LOADING);
            }
            CustomAlbumViewModel customAlbumViewModel2 = this.l;
            if (customAlbumViewModel2 != null) {
                customAlbumViewModel2.Zk1();
                return;
            }
            return;
        }
        CustomAlbumViewModel customAlbumViewModel3 = this.l;
        if (customAlbumViewModel3 == null || (mutableLiveData = customAlbumViewModel3.f) == null) {
            return;
        }
        mutableLiveData.setValue(CustomAlbumViewModel.RequestStatus.FAIL);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.Transparent);
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.pd.al.CustomAlbumActivity", "com_bytedance_locallife_pdp_album_CustomAlbumActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.lo.pd.al.CustomAlbumActivity", "com_bytedance_locallife_pdp_album_CustomAlbumActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPublishEvent(PublishEvent event) throws Resources.NotFoundException {
        String strLIZ;
        String traceSessionId;
        String poiId;
        String strLIZ2;
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        Map<String, Object> mapParams = event.params();
        if (mapParams != null) {
            strLIZ = C1022990ccQ.LIZ(mapParams, "trace_session_id");
        } else {
            strLIZ = null;
        }
        PoiAlbumParams poiAlbumParams = this.e;
        if (poiAlbumParams != null) {
            traceSessionId = poiAlbumParams.getTraceSessionId();
        } else {
            traceSessionId = null;
        }
        if (!TextUtils.equals(strLIZ, traceSessionId)) {
            return;
        }
        String strName = event.name();
        if (Intrinsics.areEqual(strName, "close_custom_album_page")) {
            finish();
            return;
        }
        if (!Intrinsics.areEqual(strName, "select_poi_changed")) {
            return;
        }
        this.b = true;
        Map<String, Object> mapParams2 = event.params();
        if (mapParams2 != null) {
            poiId = C1022990ccQ.LIZ(mapParams2, "poi_id");
        } else {
            poiId = null;
        }
        Map<String, Object> mapParams3 = event.params();
        if (mapParams3 != null) {
            strLIZ2 = C1022990ccQ.LIZ(mapParams3, "poi_name");
        } else {
            strLIZ2 = null;
        }
        if (TextUtils.isEmpty(poiId)) {
            return;
        }
        CustomAlbumViewModel customAlbumViewModel = this.l;
        if (customAlbumViewModel != null) {
            str = customAlbumViewModel.b;
        } else {
            str = null;
        }
        if (TextUtils.equals(poiId, str) || this.c) {
            return;
        }
        this.c = true;
        CustomAlbumViewModel customAlbumViewModel2 = this.l;
        if (customAlbumViewModel2 != null) {
            Intrinsics.checkNotNull(poiId);
            Intrinsics.checkNotNullParameter(poiId, "poiId");
            customAlbumViewModel2.f.setValue(CustomAlbumViewModel.RequestStatus.LOADING);
            if (strLIZ2 == null) {
                strLIZ2 = "";
            }
            customAlbumViewModel2.a = strLIZ2;
            customAlbumViewModel2.b = poiId;
            customAlbumViewModel2.g.setValue(new ArrayList());
            customAlbumViewModel2.h.clear();
        }
        ViewPager viewPager = this.k;
        if (viewPager != null) {
            viewPager.setAdapter(null);
        }
        W3();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        MutableLiveData<C20789016Gn> mutableLiveData;
        MutableLiveData<C20789016Gn> mutableLiveData2;
        MutableLiveData<List<TabInfo>> mutableLiveData3;
        MutableLiveData<CustomAlbumViewModel.RequestStatus> mutableLiveData4;
        String productId;
        String poiBackendType;
        String poiId;
        String poiName;
        String name = CustomAlbumActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2cf9);
        this.f = findViewById(R.id.fhf);
        this.i = (DmtStatusView) findViewById(R.id.fhg);
        this.g = (SimpleLynxView) findViewById(R.id.fhi);
        this.h = (SimpleLynxView) findViewById(R.id.fhe);
        this.j = (DmtTabLayout) findViewById(R.id.fhh);
        this.k = (ViewPager) findViewById(R.id.fhj);
        Intent intent = getIntent();
        PoiAlbumParams poiAlbumParams = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("source_btm_token");
        } else {
            stringExtra = null;
        }
        C1015650cQa.LJIIIIZZ("a2552.b149253", stringExtra, this, null);
        this.l = (CustomAlbumViewModel) ViewModelProviders.of(this).get(CustomAlbumViewModel.class);
        Serializable serializableExtra = getIntent().getSerializableExtra("custom_album_params");
        if (serializableExtra instanceof PoiAlbumParams) {
            poiAlbumParams = (PoiAlbumParams) serializableExtra;
        }
        this.e = poiAlbumParams;
        CustomAlbumViewModel customAlbumViewModel = this.l;
        String str = "";
        if (customAlbumViewModel != null) {
            if (poiAlbumParams == null || (poiName = poiAlbumParams.getPoiName()) == null) {
                poiName = "";
            }
            customAlbumViewModel.a = poiName;
        }
        CustomAlbumViewModel customAlbumViewModel2 = this.l;
        if (customAlbumViewModel2 != null) {
            PoiAlbumParams poiAlbumParams2 = this.e;
            if (poiAlbumParams2 == null || (poiId = poiAlbumParams2.getPoiId()) == null) {
                poiId = "";
            }
            customAlbumViewModel2.b = poiId;
        }
        CustomAlbumViewModel customAlbumViewModel3 = this.l;
        if (customAlbumViewModel3 != null) {
            PoiAlbumParams poiAlbumParams3 = this.e;
            if (poiAlbumParams3 == null || (poiBackendType = poiAlbumParams3.getPoiBackendType()) == null) {
                poiBackendType = "";
            }
            customAlbumViewModel3.d = poiBackendType;
        }
        CustomAlbumViewModel customAlbumViewModel4 = this.l;
        if (customAlbumViewModel4 != null) {
            PoiAlbumParams poiAlbumParams4 = this.e;
            if (poiAlbumParams4 != null && (productId = poiAlbumParams4.getProductId()) != null) {
                str = productId;
            }
            customAlbumViewModel4.c = str;
        }
        CustomAlbumViewModel customAlbumViewModel5 = this.l;
        if (customAlbumViewModel5 != null) {
            customAlbumViewModel5.f8023m = this.e;
        }
        DmtStatusView dmtStatusView = this.i;
        if (dmtStatusView != null) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
            builder.LIZLLL(R.drawable.__res_0x7f0840bf);
            builder.title(R.string.__res_0x7f11b48d);
            builder.desc(R.string.__res_0x7f11b489);
            ButtonStyle buttonStyle = ButtonStyle.BORDER;
            builder.button(buttonStyle, R.string.__res_0x7f11b495, new ACListenerS42S0100000_4(this, 100));
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(this);
            builder2.title(R.string.__res_0x7f118d24);
            builder2.desc(R.string.__res_0x7f118d25);
            builder2.button(buttonStyle, R.string.__res_0x7f11b495, new ACListenerS42S0100000_4(this, 99));
            DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild2);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            dmtStatusView.setForceLightTheme(Boolean.TRUE);
        }
        CustomAlbumViewModel customAlbumViewModel6 = this.l;
        if (customAlbumViewModel6 != null && (mutableLiveData4 = customAlbumViewModel6.f) != null) {
            mutableLiveData4.observe(this, new AObserverS271S0100000_42(this, 7));
        }
        C1007210cCy.LIZIZ(this.f);
        CustomAlbumViewModel customAlbumViewModel7 = this.l;
        if (customAlbumViewModel7 != null && (mutableLiveData3 = customAlbumViewModel7.g) != null) {
            mutableLiveData3.observe(this, new AObserverS271S0100000_42(this, 4));
        }
        CustomAlbumViewModel customAlbumViewModel8 = this.l;
        if (customAlbumViewModel8 != null && (mutableLiveData2 = customAlbumViewModel8.n) != null) {
            mutableLiveData2.observe(this, new AObserverS271S0100000_42(this, 5));
        }
        CustomAlbumViewModel customAlbumViewModel9 = this.l;
        if (customAlbumViewModel9 != null && (mutableLiveData = customAlbumViewModel9.o) != null) {
            mutableLiveData.observe(this, new AObserverS271S0100000_42(this, 6));
        }
        W3();
        C207612165v.LIZ(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CustomAlbumActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
