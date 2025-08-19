package com.ss.android.ugc.aweme.specact.mesentra.mf;

import X.C0B97;
import X.C1149970fvE;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C21293518Eo;
import X.C2184181ATl;
import X.C2184231ATq;
import X.C2184241ATr;
import X.InterfaceC851440XLn;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.motion.IMotionDetector;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MultiFestivalActivity extends AmeActivity implements DmtTabLayout.OnTabSelectedListener, ViewPager.OnPageChangeListener, C0B97, InterfaceC851440XLn {
    public static final /* synthetic */ int n = 0;
    public C21293518Eo b;
    public MFMob c;
    public List<C2184181ATl> d;
    public long f;
    public float g;
    public boolean i;
    public boolean j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public IMotionDetector f12745m;
    public Map<Integer, View> a = new LinkedHashMap();
    public final C2184241ATr e = new C2184241ATr();
    public int h = -1;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
    public final void onTabReselected(DmtTabLayout.Tab tab) {
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
    public final void onTabSelected(DmtTabLayout.Tab tab) {
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
    public final void onTabUnselected(DmtTabLayout.Tab tab) {
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        CampaignLogger.INSTANCE.d("MultiFestivalActivity", "onDestroy.");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        CampaignLogger.INSTANCE.d("MultiFestivalActivity", "onPause.");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        CampaignLogger.INSTANCE.d("MultiFestivalActivity", "onResume.");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.mes4.mf.mul82", "com_ss_android_ugc_aweme_specact_mesentra_mf_MultiFestivalActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.spe.mes4.mf.mul82", "com_ss_android_ugc_aweme_specact_mesentra_mf_MultiFestivalActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC851440XLn
    public final void LJLJJLL() {
        DmtTabLayout.Tab tabAt;
        if (!this.i || (tabAt = ((DmtTabLayout) _$_findCachedViewById(R.id.qtr)).getTabAt(this.h)) == null) {
            return;
        }
        float x = ((tabAt.LJII.getX() + (tabAt.LJII.getWidth() / 2.0f)) - _$_findCachedViewById(R.id.qtr).getScrollX()) - (_$_findCachedViewById(R.id.qtk).getWidth() / 2.0f);
        MFTabIndicator mFTabIndicator = (MFTabIndicator) _$_findCachedViewById(R.id.qtk);
        mFTabIndicator.getClass();
        C1149970fvE.LJIIIIZZ(mFTabIndicator);
        if (mFTabIndicator.a != x) {
            mFTabIndicator.animate().translationX(x).setDuration(100L).start();
            mFTabIndicator.a = x;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) throws Resources.NotFoundException {
        super.onNewIntent(intent);
        CampaignLogger.INSTANCE.d("MultiFestivalActivity", "onNewIntent: ");
        Y3(intent);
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

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.mes4.mf.mul82", "INVOKESPECIAL_com_ss_android_ugc_aweme_specact_mesentra_mf_MultiFestivalActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
        }
    }

    public final void X3(int i) {
        int tabCount = ((DmtTabLayout) _$_findCachedViewById(R.id.qtr)).getTabCount();
        for (int i2 = 0; i2 < tabCount; i2++) {
            MFTabTextView mFTabTextViewLIZ = C2184231ATq.LIZ(((DmtTabLayout) _$_findCachedViewById(R.id.qtr)).getTabAt(i2));
            if (mFTabTextViewLIZ != null) {
                ViewGroup.LayoutParams layoutParams = mFTabTextViewLIZ.getLayoutParams();
                if (layoutParams.height == -2 || layoutParams.width == -2) {
                    layoutParams.width = mFTabTextViewLIZ.getWidth();
                    layoutParams.height = mFTabTextViewLIZ.getHeight();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mFTabTextViewLIZ, layoutParams);
                    mFTabTextViewLIZ.setTextSize(15.0f);
                }
                if (i2 == i) {
                    mFTabTextViewLIZ.LJIL(1.0f);
                } else if (mFTabTextViewLIZ.getVisibility() == 0) {
                    mFTabTextViewLIZ.LJIL(0.0f);
                }
            }
        }
    }

    public final void Y3(Intent intent) throws Resources.NotFoundException {
        String stringExtra;
        int iIndexOf;
        if (intent != null && (stringExtra = intent.getStringExtra("activity_id")) != null) {
            List<C2184181ATl> list = this.d;
            List<C2184181ATl> list2 = null;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiSettings");
                list = null;
            }
            Iterator<C2184181ATl> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    C2184181ATl next = it.next();
                    if (Intrinsics.areEqual(next.LIZ(), stringExtra)) {
                        List<C2184181ATl> list3 = this.d;
                        if (list3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("multiSettings");
                        } else {
                            list2 = list3;
                        }
                        iIndexOf = list2.indexOf(next);
                    }
                } else {
                    iIndexOf = 0;
                    break;
                }
            }
            ((ViewPager) _$_findCachedViewById(R.id.qts)).setCurrentItem(iIndexOf);
            CampaignLogger.INSTANCE.d("MultiFestivalActivity", "switchToTab: pageSwitched");
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        DmtTabLayout.Tab tabAt;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.i = true;
                    X3(this.h);
                    return;
                }
                return;
            }
            ((MFViewPager) _$_findCachedViewById(R.id.qts)).setDispatchEnable(true);
            this.j = true;
            return;
        }
        ((MFViewPager) _$_findCachedViewById(R.id.qts)).setDispatchEnable(false);
        this.i = false;
        this.j = false;
        if (this.h == -1 || (tabAt = ((DmtTabLayout) _$_findCachedViewById(R.id.qtr)).getTabAt(this.h)) == null) {
            return;
        }
        DmtTabLayout.Tab tabAt2 = ((DmtTabLayout) _$_findCachedViewById(R.id.qtr)).getTabAt(((DmtTabLayout) _$_findCachedViewById(R.id.qtr)).getTabCount() - 1);
        if (tabAt2 != null) {
            this.g = tabAt2.LJII.getX() + tabAt2.LJII.getWidth();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultiFestivalActivity SCROLL_STATE_IDLE: ");
            sb.append(this.g);
            StringBuilderCache.release(sb);
        }
        if (_$_findCachedViewById(R.id.qtr).getScrollX() > 0) {
            C1149970fvE.LJIIIIZZ(_$_findCachedViewById(R.id.qtm));
        } else {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.qtm);
            Keva keva = C1149970fvE.LIZ;
            Intrinsics.checkNotNullParameter(view_$_findCachedViewById, "<this>");
            view_$_findCachedViewById.setVisibility(4);
        }
        if (_$_findCachedViewById(R.id.qtr).getScrollX() + tabAt.LJII.getX() < this.g) {
            C1149970fvE.LJIIIIZZ(_$_findCachedViewById(R.id.qtn));
            return;
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.qtn);
        Intrinsics.checkNotNullParameter(view_$_findCachedViewById2, "<this>");
        view_$_findCachedViewById2.setVisibility(4);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x016a  */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r23) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.mesentra.mf.MultiFestivalActivity.onPageSelected(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x038a  */
    /* JADX WARN: Type inference failed for: r8v1, types: [X.18Eo] */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r16) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 919
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.mesentra.mf.MultiFestivalActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MultiFestivalActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.InterfaceC851440XLn
    public final void L(boolean z, boolean z2) {
        int i;
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.qtm);
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        imageView.setVisibility(i);
        ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.qtn);
        if (!z2) {
            i2 = 4;
        }
        imageView2.setVisibility(i2);
        DmtTabLayout.Tab tabAt = ((DmtTabLayout) _$_findCachedViewById(R.id.qtr)).getTabAt(this.h);
        if (tabAt == null) {
            return;
        }
        float x = ((tabAt.LJII.getX() + (tabAt.LJII.getWidth() / 2.0f)) - _$_findCachedViewById(R.id.qtr).getScrollX()) - (_$_findCachedViewById(R.id.qtk).getWidth() / 2.0f);
        if (x >= (-_$_findCachedViewById(R.id.qtk).getWidth()) && x < _$_findCachedViewById(R.id.qtr).getWidth()) {
            MFTabIndicator mFTabIndicator = (MFTabIndicator) _$_findCachedViewById(R.id.qtk);
            mFTabIndicator.getClass();
            C1149970fvE.LJIIIIZZ(mFTabIndicator);
            mFTabIndicator.setTranslationX(x);
            mFTabIndicator.a = x;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        AwemePermissionUtils.onRequestPermissionsResult(this, i, permissions, grantResults);
        if (!HeliosOptimize.shouldSkip(102611, this)) {
            Object[] objArr = {Integer.valueOf(i), permissions, grantResults};
            if (!HeliosOptimize.shouldSkip(102611, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
                extraInfo.setHashTokenValue(1303953738);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102611, "com/ss/android/ugc/aweme/base/AmeActivity", "onRequestPermissionsResult", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.onRequestPermissionsResult(i, permissions, grantResults);
    }

    @Override // X.C0B97
    public final void e1(float f, float f2, int i) {
        float f3 = 1.0f - f2;
        DmtTabLayout.Tab tabAt = ((DmtTabLayout) _$_findCachedViewById(R.id.qtr)).getTabAt(i);
        MFTabTextView mFTabTextViewLIZ = C2184231ATq.LIZ(tabAt);
        if (mFTabTextViewLIZ != null) {
            mFTabTextViewLIZ.LJJ(f3, true);
        }
        DmtTabLayout.Tab tabAt2 = ((DmtTabLayout) _$_findCachedViewById(R.id.qtr)).getTabAt(i + 1);
        MFTabTextView mFTabTextViewLIZ2 = C2184231ATq.LIZ(tabAt2);
        if (mFTabTextViewLIZ2 != null) {
            mFTabTextViewLIZ2.LJJ(f2, true);
        }
        if (tabAt == null || tabAt2 == null) {
            return;
        }
        if (f < 0.0f) {
            tabAt = tabAt2;
        }
        float x = ((tabAt.LJII.getX() + (tabAt.LJII.getWidth() / 2.0f)) - _$_findCachedViewById(R.id.qtr).getScrollX()) - (_$_findCachedViewById(R.id.qtk).getWidth() / 2.0f);
        MFTabIndicator mFTabIndicator = (MFTabIndicator) _$_findCachedViewById(R.id.qtk);
        float width = x + ((f / _$_findCachedViewById(R.id.qts).getWidth()) * tabAt.LJII.getWidth());
        mFTabIndicator.getClass();
        C1149970fvE.LJIIIIZZ(mFTabIndicator);
        mFTabIndicator.setTranslationX(width);
        mFTabIndicator.a = width;
    }
}
