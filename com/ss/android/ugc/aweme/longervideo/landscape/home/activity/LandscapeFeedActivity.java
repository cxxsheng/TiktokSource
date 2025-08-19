package com.ss.android.ugc.aweme.longervideo.landscape.home.activity;

import X.AbstractC21647719h2;
import X.C094F;
import X.C09B0;
import X.C13J7;
import X.C1670630tT0;
import X.C2264931DeC;
import X.C2330508xw;
import X.C23690099x;
import X.C565630M0g;
import X.InterfaceC1828280xZH;
import X.InterfaceC1977607i7;
import X.InterfaceC207641166y;
import X.InterfaceC2382109Ey;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.BarHide;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity.LandscapeActivityRootModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeMixActivityVM;
import com.ss.android.ugc.aweme.o.oplayer.util.OVideoResolutionUtils;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* loaded from: classes45.dex */
public class LandscapeFeedActivity extends AmeSSActivity implements QViewModelOwner, InterfaceC1977607i7, InterfaceC207641166y, InterfaceC1828280xZH {
    public static ISimPlayer f;
    public QUIManager a;
    public LandscapeActivityVM b;
    public C2330508xw c;
    public InterfaceC2382109Ey d;
    public C23690099x e;

    public void onActivityCreate() {
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final boolean useImmerseMode() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.Factory() { // from class: X.09CY
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (modelClass.isAssignableFrom(LandscapeActivityVM.class)) {
                    return new LandscapeActivityVM();
                }
                if (modelClass.isAssignableFrom(C2330508xw.class)) {
                    return new C2330508xw();
                }
                if (modelClass.isAssignableFrom(C2312108uy.class)) {
                    return new C2312108uy();
                }
                if (modelClass.isAssignableFrom(LandscapeMixActivityVM.class)) {
                    return new LandscapeMixActivityVM();
                }
                if (modelClass.isAssignableFrom(C2302608tR.class)) {
                    return new C2302608tR();
                }
                throw new IllegalArgumentException("Unknown ViewModel class");
            }
        };
    }

    static {
        BtmSDK.INSTANCE.registerPageClass(LandscapeFeedActivity.class, "a1128.b35705", true);
    }

    @Override // X.InterfaceC207641166y
    public final Aweme LJJLIIIJJI() {
        LandscapeFeedItem landscapeFeedItem;
        LandscapeActivityVM landscapeActivityVM = this.b;
        if (landscapeActivityVM != null && (landscapeFeedItem = landscapeActivityVM.A) != null) {
            return landscapeFeedItem.getAweme();
        }
        return null;
    }

    @Override // X.InterfaceC207641166y
    public final boolean LLZZZIL() {
        AbstractC21647719h2.w.getClass();
        return C565630M0g.LIZ(this).isCurrentPager("page_feed");
    }

    @Override // X.InterfaceC1828280xZH
    public final ViewGroup getDecorView() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
    }

    @Override // X.InterfaceC207641166y
    public final String getEnterFrom() {
        String str;
        LandscapeActivityVM landscapeActivityVM = this.b;
        if (landscapeActivityVM == null || (str = landscapeActivityVM.g1) == null) {
            return "";
        }
        return str;
    }

    public boolean X3() {
        C2264931DeC c2264931DeCLJIJJ;
        C094F viewModel = ICastService.LIZ.getInstance().getViewModel();
        if (viewModel != null && (c2264931DeCLJIJJ = viewModel.LJIJJ()) != null && Intrinsics.areEqual(c2264931DeCLJIJJ.getValue(), Boolean.TRUE)) {
            return false;
        }
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        Configuration configuration = getResources().getConfiguration();
        c1670630tT0.getClass();
        if (C1670630tT0.LIZ(configuration)) {
            return false;
        }
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        C2330508xw c2330508xw = this.c;
        if (c2330508xw != null && (mutableLiveData3 = c2330508xw.x) != null) {
            mutableLiveData3.setValue(Boolean.TRUE);
        }
        C2330508xw c2330508xw2 = this.c;
        if (c2330508xw2 != null && (mutableLiveData = c2330508xw2.y) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            C2330508xw c2330508xw3 = this.c;
            if (c2330508xw3 != null && (mutableLiveData2 = c2330508xw3.y) != null) {
                mutableLiveData2.setValue(Boolean.FALSE);
                return;
            }
            return;
        }
        LandscapeActivityVM landscapeActivityVM = this.b;
        if (landscapeActivityVM != null) {
            landscapeActivityVM.H1 = "system_back";
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        C23690099x c23690099x = this.e;
        if (c23690099x != null) {
            C23690099x.LIZIZ("onActivityDestroy");
            c23690099x.LIZLLL.unbind(LandscapeActivityRootModule.class);
        }
        QUIManager qUIManager = this.a;
        if (qUIManager != null) {
            qUIManager.unbind(LandscapeActivityRootModule.class);
        }
        ImmersionBar.with(this).destroy();
        InterfaceC2382109Ey interfaceC2382109Ey = this.d;
        if (interfaceC2382109Ey != null) {
            interfaceC2382109Ey.onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        C09B0<Boolean> c09b0;
        MutableLiveData<Unit> mutableLiveData;
        C2330508xw c2330508xw = this.c;
        if (c2330508xw != null && (mutableLiveData = c2330508xw.g) != null) {
            mutableLiveData.setValue(Unit.INSTANCE);
        }
        super.onPause();
        C2330508xw c2330508xw2 = this.c;
        if (c2330508xw2 != null && (c09b0 = c2330508xw2.i) != null) {
            c09b0.setValue(Boolean.FALSE);
        }
        InterfaceC2382109Ey interfaceC2382109Ey = this.d;
        if (interfaceC2382109Ey != null) {
            interfaceC2382109Ey.onPause();
        }
        OVideoResolutionUtils.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        String str;
        C09B0<Boolean> c09b0;
        C09B0<Long> c09b02;
        MutableLiveData<Unit> mutableLiveData;
        C2330508xw c2330508xw = this.c;
        if (c2330508xw != null && (mutableLiveData = c2330508xw.h) != null) {
            mutableLiveData.setValue(Unit.INSTANCE);
        }
        super.onResume();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.hideBar(BarHide.FLAG_HIDE_BAR);
        immersionBarWith.init();
        StatusBarUtil.LIZIZ(this);
        C2330508xw c2330508xw2 = this.c;
        if (c2330508xw2 != null && (c09b02 = c2330508xw2.k) != null) {
            c09b02.setValue(Long.valueOf(SystemClock.elapsedRealtime()));
        }
        C2330508xw c2330508xw3 = this.c;
        if (c2330508xw3 != null && (c09b0 = c2330508xw3.i) != null) {
            c09b0.setValue(Boolean.TRUE);
        }
        InterfaceC2382109Ey interfaceC2382109Ey = this.d;
        if (interfaceC2382109Ey != null) {
            interfaceC2382109Ey.onResume();
        }
        Lazy lazy = OVideoResolutionUtils.LIZ;
        LandscapeActivityVM landscapeActivityVM = this.b;
        if (landscapeActivityVM != null) {
            str = landscapeActivityVM.g1;
        } else {
            str = null;
        }
        OVideoResolutionUtils.LJFF(str, true);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        C09B0<Boolean> c09b0;
        MutableLiveData<Boolean> mutableLiveData;
        C2330508xw c2330508xw;
        MutableLiveData<Boolean> mutableLiveData2;
        super.onStart();
        C2330508xw c2330508xw2 = this.c;
        if (c2330508xw2 != null && (mutableLiveData = c2330508xw2.f) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (c2330508xw = this.c) != null && (mutableLiveData2 = c2330508xw.f) != null) {
            mutableLiveData2.setValue(Boolean.FALSE);
        }
        if (PlayerSettingCenter.INSTANCE.getTransferLandscapeFeature()) {
            C13J7.LIZ().LIZJ(1007, 1);
        }
        C2330508xw c2330508xw3 = this.c;
        if (c2330508xw3 != null && (c09b0 = c2330508xw3.j) != null) {
            c09b0.setValue(Boolean.TRUE);
        }
        InterfaceC2382109Ey interfaceC2382109Ey = this.d;
        if (interfaceC2382109Ey != null) {
            interfaceC2382109Ey.onStart();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        C09B0<Boolean> c09b0;
        C2330508xw c2330508xw;
        MutableLiveData<Boolean> mutableLiveData;
        super.onStop();
        if (AppMonitor.INSTANCE.isAppBackground() && (c2330508xw = this.c) != null && (mutableLiveData = c2330508xw.f) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        if (PlayerSettingCenter.INSTANCE.getTransferLandscapeFeature()) {
            C13J7.LIZ().LIZJ(1007, 0);
        }
        C2330508xw c2330508xw2 = this.c;
        if (c2330508xw2 != null && (c09b0 = c2330508xw2.j) != null) {
            c09b0.setValue(Boolean.FALSE);
        }
        InterfaceC2382109Ey interfaceC2382109Ey = this.d;
        if (interfaceC2382109Ey != null) {
            interfaceC2382109Ey.onStop();
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.hom.act.LandscapeFeedActivity", "com_ss_android_ugc_aweme_longervideo_landscape_home_activity_LandscapeFeedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04ea  */
    /* JADX WARN: Type inference failed for: r0v173, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v176, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.app.Activity, androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void finish() {
        /*
            Method dump skipped, instructions count: 1262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity.finish():void");
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        MutableLiveData<MotionEvent> mutableLiveData;
        Intrinsics.checkNotNullParameter(ev, "ev");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchTouchEvent ev = ");
        sb.append(Integer.valueOf(ev.getAction()));
        sb.append(", point = ");
        sb.append(Integer.valueOf(ev.getPointerCount()));
        StringBuilderCache.release(sb);
        C2330508xw c2330508xw = this.c;
        if (c2330508xw != null && (mutableLiveData = c2330508xw.D) != null) {
            mutableLiveData.setValue(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        MutableLiveData<Configuration> mutableLiveData;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.act.LandscapeFeedActivity", "INVOKESPECIAL_com_ss_android_ugc_aweme_longervideo_landscape_home_activity_LandscapeFeedActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        C2330508xw c2330508xw = this.c;
        if (c2330508xw != null && (mutableLiveData = c2330508xw.w) != null) {
            mutableLiveData.setValue(newConfig);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r5) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r4.b
            r3 = 0
            if (r0 == 0) goto L71
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getCurrentAweme()
        L9:
            boolean r0 = X.C1695730u7U.LJJIIZ(r0)
            r2 = 1
            if (r0 == 0) goto L48
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r4.b
            if (r0 == 0) goto L73
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.q4
            if (r0 == 0) goto L73
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L73
        L24:
            if (r5 == 0) goto L73
            int r0 = r5.getAction()
            if (r0 != 0) goto L73
            int r1 = r5.getKeyCode()
            r0 = 25
            if (r1 == r0) goto L3c
            int r1 = r5.getKeyCode()
            r0 = 24
            if (r1 != r0) goto L73
        L3c:
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r4.b
            if (r0 == 0) goto L47
            androidx.lifecycle.MutableLiveData<android.view.KeyEvent> r0 = r0.p4
            if (r0 == 0) goto L47
            r0.setValue(r5)
        L47:
            return r2
        L48:
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r4.b
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getCurrentAweme()
            if (r0 == 0) goto L6f
            java.lang.String r1 = r0.getGroupId()
        L56:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L73
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r4.b
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData<java.lang.String> r0 = r0.m4
            if (r0 == 0) goto L68
            java.lang.Object r3 = r0.getValue()
        L68:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r0 == 0) goto L73
            goto L24
        L6f:
            r1 = r3
            goto L56
        L71:
            r0 = r3
            goto L9
        L73:
            boolean r0 = super.dispatchKeyEvent(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02fe A[PHI: r1
      0x02fe: PHI (r1v10 int) = (r1v9 int), (r1v37 int) binds: [B:134:0x02fa, B:58:0x0158] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01f5  */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        C09B0<Integer> c09b0;
        if (i == 24 || i == 25) {
            C2330508xw c2330508xw = this.c;
            if (c2330508xw != null && (c09b0 = c2330508xw.z) != null) {
                c09b0.setValue(Integer.valueOf(i));
            }
            C2330508xw c2330508xw2 = this.c;
            if (c2330508xw2 != null && (mutableLiveData = c2330508xw2.A) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                C2330508xw c2330508xw3 = this.c;
                if (c2330508xw3 != null && (mutableLiveData2 = c2330508xw3.A) != null) {
                    mutableLiveData2.setValue(Boolean.FALSE);
                    return true;
                }
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration newConfig) {
        C2330508xw c2330508xw;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onMultiWindowModeChanged(z, newConfig);
        C2330508xw c2330508xw2 = this.c;
        if ((c2330508xw2 == null || (mutableLiveData2 = c2330508xw2.v) == null || !Intrinsics.areEqual(Boolean.valueOf(z), mutableLiveData2.getValue())) && (c2330508xw = this.c) != null && (mutableLiveData = c2330508xw.v) != null) {
            mutableLiveData.postValue(Boolean.valueOf(z));
        }
    }
}
