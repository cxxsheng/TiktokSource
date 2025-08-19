package com.ss.android.ugc.aweme.poi.photopage.view;

import X.C1002310c54;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C160M;
import X.C166Q;
import X.C16H1;
import X.C16H2;
import X.C16HV;
import X.C1907070zcM;
import X.C20779116Cs;
import X.C20788216Gf;
import X.C20790116Gy;
import X.InterfaceC20790316Ha;
import android.content.res.Configuration;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.cube.CubeContainerView;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.poi.model.AlbumTabListModel;
import com.ss.android.ugc.aweme.poi.model.PhotoPageTabStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageStatus;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams;
import com.ss.android.ugc.aweme.poi.photopage.model.TabInfo;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumHorizontalTag;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumPageActivity;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumTagLayout;
import com.ss.android.ugc.aweme.poi.photopage.view.ScrollFlexViewPager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.views.RoundedRelativeLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiAlbumPageActivity extends AmeSSActivity {
    public static final /* synthetic */ int y = 0;
    public InterfaceC20790316Ha a;
    public boolean b;
    public C16H1 c;
    public final C1907070zcM d;
    public DuxPopover e;
    public C16H2 f;
    public List<TabInfo> g;
    public int h;
    public LinearLayout i;
    public AppCompatImageView j;
    public AppCompatImageView k;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public RoundedRelativeLayout f11736m;
    public AppCompatImageView n;
    public AppCompatImageView o;
    public View p;
    public DmtTabLayout q;
    public ScrollFlexViewPager r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f11737t;
    public TextView u;
    public CubeContainerView v;
    public CubeInternalSchemaModel w;
    public final Lazy x;

    public final List<AlbumTabListModel> c4() {
        PoiAlbumParams poiAlbumParams;
        C16H1 c16h1 = this.c;
        if (c16h1 != null && (poiAlbumParams = c16h1.j) != null) {
            return poiAlbumParams.getPhotoPageTabList();
        }
        return null;
    }

    public PoiAlbumPageActivity() {
        new LinkedHashMap();
        this.d = new C1907070zcM();
        this.h = 1;
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 478));
    }

    public final void o4() {
        List<AlbumTabListModel> listC4 = c4();
        if (listC4 != null && listC4.size() > 3) {
            AppCompatImageView appCompatImageView = this.j;
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(8);
                return;
            }
            return;
        }
        AppCompatImageView appCompatImageView2 = this.j;
        if (appCompatImageView2 == null) {
            return;
        }
        appCompatImageView2.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void n4() {
        List<PhotoData> list;
        C16H1 c16h1 = this.c;
        if (c16h1 != null && (list = c16h1.y) != null) {
            if (list.size() > 0) {
                TextView textView = this.f11737t;
                if (textView != null) {
                    textView.setTextColor(ResourcesCompat.getColor(getResources(), R.color.__res_0x7f060245, null));
                    return;
                }
                return;
            }
            TextView textView2 = this.f11737t;
            if (textView2 == null) {
                return;
            }
            textView2.setTextColor(ResourcesCompat.getColor(getResources(), R.color.__res_0x7f060247, null));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.d.LJI();
        ImmersionBar.with(this).destroy();
        C16H1 c16h1 = this.c;
        if (c16h1 != null) {
            String key = c16h1.a;
            Intrinsics.checkNotNullParameter(key, "key");
            C20790116Gy.LIZ.remove(key);
            C20790116Gy.LIZIZ.remove(key);
            C20790116Gy.LIZJ.remove(key);
            String strValueOf = String.valueOf(c16h1.hashCode());
            C166Q.LIZ.remove(strValueOf);
            C166Q.LIZJ.remove(strValueOf);
        }
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pho28.v.PoiAlbumPageActivity", "com_ss_android_ugc_aweme_poi_photopage_view_PoiAlbumPageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.pho28.v.PoiAlbumPageActivity", "com_ss_android_ugc_aweme_poi_photopage_view_PoiAlbumPageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C16H1 c16h1 = this.c;
        if (c16h1 != null) {
            String key = c16h1.a;
            Intrinsics.checkNotNullParameter(key, "key");
            ConcurrentHashMap<String, Boolean> concurrentHashMap = C20790116Gy.LIZJ;
            Boolean bool = concurrentHashMap.get(key);
            if (bool != null && bool.booleanValue()) {
                c16h1.A.setValue(Boolean.TRUE);
                c16h1.z.setValue(null);
                String key2 = c16h1.a;
                Intrinsics.checkNotNullParameter(key2, "key");
                concurrentHashMap.put(key2, Boolean.FALSE);
            }
        }
    }

    public final void X3() {
        PoiBundle poiBundle;
        String str;
        PoiAlbumParams poiAlbumParams;
        MutableLiveData<AlbumPageStatus> mutableLiveData;
        C16H1 c16h1 = this.c;
        if (c16h1 != null && (mutableLiveData = c16h1.i) != null) {
            mutableLiveData.setValue(AlbumPageStatus.ERROR_REPORT);
        }
        C16H1 c16h12 = this.c;
        if (c16h12 != null && (poiAlbumParams = c16h12.j) != null) {
            poiBundle = poiAlbumParams.getPoiBundle();
        } else {
            poiBundle = null;
        }
        if (poiBundle != null) {
            if (C160M.LIZJ(poiBundle.cityCode)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBundle.backendType);
            eventMapBuilderNewBuilder.appendParam("poi_id", poiBundle.poiId);
            eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str);
            eventMapBuilderNewBuilder.appendParam("poi_enter_id", poiBundle.enterId);
            eventMapBuilderNewBuilder.appendParam("enter_from", "album_page");
            eventMapBuilderNewBuilder.appendParam("previous_page", (String) null);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("click_image_error_icon", mapBuilder);
        }
        if (!Keva.getRepo("poi_repo").getBoolean("keva_key_poi_album_error_toast", false)) {
            RoundedRelativeLayout roundedRelativeLayout = this.f11736m;
            if (roundedRelativeLayout != null) {
                roundedRelativeLayout.setVisibility(0);
            }
            ((C16HV) this.x.getValue()).LIZIZ.start();
            Keva.getRepo("poi_repo").storeBoolean("keva_key_poi_album_error_toast", true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d4() {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumPageActivity.d4():void");
    }

    public final void h4() {
        String anchorPagerType;
        String anchorPagerType2;
        PoiAlbumParams poiAlbumParams;
        PoiBundle poiBundle;
        PoiAlbumParams poiAlbumParams2;
        PoiAlbumParams poiAlbumParams3;
        PoiBundle poiBundle2;
        PoiAlbumParams poiAlbumParams4;
        DmtTabLayout dmtTabLayout = this.q;
        if (dmtTabLayout != null) {
            dmtTabLayout.setVisibility(0);
        }
        TextView textView = this.s;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ScrollFlexViewPager scrollFlexViewPager = this.r;
        if (scrollFlexViewPager != null) {
            scrollFlexViewPager.setVisibility(0);
        }
        View view = this.p;
        if (view != null) {
            view.setBackgroundColor(0);
        }
        DmtTabLayout dmtTabLayout2 = this.q;
        if (dmtTabLayout2 != null) {
            dmtTabLayout2.setBackgroundColor(0);
        }
        ScrollFlexViewPager scrollFlexViewPager2 = this.r;
        if (scrollFlexViewPager2 != null) {
            scrollFlexViewPager2.setDisableScroll(false);
        }
        ScrollFlexViewPager scrollFlexViewPager3 = this.r;
        if (scrollFlexViewPager3 == null || scrollFlexViewPager3.getAdapter() == null) {
            int i = 1;
            List<TabInfo> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new TabInfo(getString(R.string.__res_0x7f116b1c), UGCMonitor.TYPE_VIDEO, "", "", Integer.valueOf(PhotoPageTabStruct.PHOTO.getValue()), false), new TabInfo(getString(R.string.__res_0x7f11687b), UGCMonitor.TYPE_PHOTO, "", "", Integer.valueOf(PhotoPageTabStruct.PHOTO.getValue()), false));
            Iterator<T> it = listMutableListOf.iterator();
            while (it.hasNext()) {
                String tabName = ((TabInfo) it.next()).getTabName();
                if (tabName != null) {
                    C16H1 c16h1 = this.c;
                    if (c16h1 != null && (poiAlbumParams4 = c16h1.j) != null) {
                        poiBundle2 = poiAlbumParams4.getPoiBundle();
                    } else {
                        poiBundle2 = null;
                    }
                    C20788216Gf.LJIIJ(poiBundle2, tabName);
                }
            }
            C16H1 c16h12 = this.c;
            if (c16h12 != null) {
                c16h12.f4272m = listMutableListOf;
            }
            C16H1 c16h13 = this.c;
            if (c16h13 != null && (poiAlbumParams3 = c16h13.j) != null) {
                anchorPagerType = poiAlbumParams3.getAnchorPagerType();
            } else {
                anchorPagerType = null;
            }
            if (Intrinsics.areEqual(anchorPagerType, UGCMonitor.TYPE_VIDEO)) {
                q4(null);
            } else {
                Y3(null);
            }
            this.g = listMutableListOf;
            ScrollFlexViewPager scrollFlexViewPager4 = this.r;
            if (scrollFlexViewPager4 != null) {
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                C16H1 c16h14 = this.c;
                if (c16h14 != null && (poiAlbumParams2 = c16h14.j) != null) {
                    poiBundle = poiAlbumParams2.getPoiBundle();
                } else {
                    poiBundle = null;
                }
                scrollFlexViewPager4.setAdapter(new C20779116Cs(listMutableListOf, supportFragmentManager, this, poiBundle));
            }
            DmtTabLayout dmtTabLayout3 = this.q;
            if (dmtTabLayout3 != null) {
                dmtTabLayout3.setupWithViewPager(this.r);
                dmtTabLayout3.setSelectedTabIndicatorRadius(100);
            }
            final ScrollFlexViewPager scrollFlexViewPager5 = this.r;
            if (scrollFlexViewPager5 != null) {
                scrollFlexViewPager5.setDisableScroll(false);
                List<TabInfo> list = this.g;
                if (list != null) {
                    Iterator<TabInfo> it2 = list.iterator();
                    int i2 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        String tabId = it2.next().getTabId();
                        C16H1 c16h15 = this.c;
                        if (c16h15 != null && (poiAlbumParams = c16h15.j) != null) {
                            anchorPagerType2 = poiAlbumParams.getAnchorPagerType();
                        } else {
                            anchorPagerType2 = null;
                        }
                        if (Intrinsics.areEqual(tabId, anchorPagerType2)) {
                            if (i2 != -1) {
                                i = i2;
                            }
                        } else {
                            i2++;
                        }
                    }
                }
                scrollFlexViewPager5.setCurrentItem(i, false);
                this.h = i;
                scrollFlexViewPager5.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.16H4
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i3, float f, int i4) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i3) {
                        PoiAlbumTagLayout poiAlbumTagLayout;
                        PoiAlbumHorizontalTag poiAlbumHorizontalTag;
                        if (i3 == 0) {
                            List<Fragment> fragments = this.a.getSupportFragmentManager().getFragments();
                            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
                            for (Fragment fragment : fragments) {
                                if ((fragment instanceof C16H2) && (poiAlbumTagLayout = ((C16H2) fragment).d) != null && (poiAlbumHorizontalTag = poiAlbumTagLayout.e) != null) {
                                    poiAlbumHorizontalTag.LIZ();
                                }
                            }
                        }
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i3) {
                        TabInfo tabInfo;
                        TabInfo tabInfo2;
                        String tabId2;
                        String tabId3;
                        String tabName2;
                        PoiAlbumParams poiAlbumParams5;
                        String tabName3;
                        MutableLiveData<String> mutableLiveData;
                        String tabId4;
                        String tabId5;
                        List<TabInfo> list2 = this.a.g;
                        PoiBundle poiBundle3 = null;
                        if (list2 != null) {
                            tabInfo = list2.get(i3);
                        } else {
                            tabInfo = null;
                        }
                        PoiAlbumPageActivity poiAlbumPageActivity = this.a;
                        List<TabInfo> list3 = poiAlbumPageActivity.g;
                        if (list3 != null) {
                            tabInfo2 = list3.get(poiAlbumPageActivity.h);
                        } else {
                            tabInfo2 = null;
                        }
                        PoiAlbumPageActivity poiAlbumPageActivity2 = this.a;
                        poiAlbumPageActivity2.h = i3;
                        C16H1 c16h16 = poiAlbumPageActivity2.c;
                        String str = "";
                        if (c16h16 != null) {
                            if (tabInfo == null || (tabId5 = tabInfo.getTabId()) == null) {
                                tabId5 = "";
                            }
                            c16h16.n = tabId5;
                        }
                        C16H1 c16h17 = this.a.c;
                        if (c16h17 != null && (mutableLiveData = c16h17.o) != null) {
                            if (tabInfo == null || (tabId4 = tabInfo.getTabId()) == null) {
                                tabId4 = "";
                            }
                            mutableLiveData.setValue(tabId4);
                        }
                        if (tabInfo != null) {
                            tabId2 = tabInfo.getTabId();
                        } else {
                            tabId2 = null;
                        }
                        if (!TextUtils.equals(tabId2, UGCMonitor.TYPE_PHOTO)) {
                            ScrollFlexViewPager scrollFlexViewPager6 = scrollFlexViewPager5;
                            final PoiAlbumPageActivity poiAlbumPageActivity3 = this.a;
                            TimonTransmit.android_view_View_postDelayed(scrollFlexViewPager6, new Runnable() { // from class: X.0lYO
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    DuxPopover duxPopover;
                                    DuxPopover duxPopover2 = poiAlbumPageActivity3.e;
                                    if (duxPopover2 != null && duxPopover2.isShowing() && (duxPopover = poiAlbumPageActivity3.e) != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                                    }
                                }
                            }, 200L);
                        }
                        if (tabInfo != null) {
                            tabId3 = tabInfo.getTabId();
                        } else {
                            tabId3 = null;
                        }
                        if (Intrinsics.areEqual(tabId3, UGCMonitor.TYPE_VIDEO)) {
                            this.a.q4(null);
                        } else if (Intrinsics.areEqual(tabId3, UGCMonitor.TYPE_PHOTO)) {
                            this.a.Y3(null);
                        }
                        if (tabInfo2 == null || (tabName2 = tabInfo2.getTabName()) == null) {
                            tabName2 = "";
                        }
                        if (tabInfo != null && (tabName3 = tabInfo.getTabName()) != null) {
                            str = tabName3;
                        }
                        C16H1 c16h18 = this.a.c;
                        if (c16h18 != null && (poiAlbumParams5 = c16h18.j) != null) {
                            poiBundle3 = poiAlbumParams5.getPoiBundle();
                        }
                        C20788216Gf.LJIIJJI(poiBundle3, tabName2, str);
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Intrinsics.checkNotNullParameter(ev, "ev");
            C1907070zcM c1907070zcM = this.d;
            Window window = getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            c1907070zcM.LIZ(window, ev);
            return super.dispatchTouchEvent(ev);
        }
        Intrinsics.checkNotNullParameter(ev, "ev");
        C1907070zcM c1907070zcM2 = this.d;
        Window window2 = getWindow();
        Intrinsics.checkNotNullExpressionValue(window2, "getWindow(...)");
        c1907070zcM2.LIZ(window2, ev);
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        OperateMonitor.LIZJ(ev);
        return zDispatchTouchEvent;
    }

    public final void Y3(String str) {
        PoiAlbumParams poiAlbumParams;
        Pair[] pairArr = new Pair[1];
        if (str == null) {
            str = getString(R.string.__res_0x7f11687b);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        pairArr[0] = TuplesKt.to("top_tab_name", str);
        HashMap map = MapsKt__MapsKt.hashMapOf(pairArr);
        Intrinsics.checkNotNullParameter(map, "map");
        C1907070zcM c1907070zcM = this.d;
        c1907070zcM.getClass();
        c1907070zcM.LJ.putAll(map);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060216);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060218);
        AppCompatImageView appCompatImageView = this.o;
        if (appCompatImageView != null) {
            appCompatImageView.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, PorterDuff.Mode.SRC_IN);
        }
        d4();
        AppCompatImageView appCompatImageView2 = this.k;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, PorterDuff.Mode.SRC_IN);
        }
        DmtTabLayout dmtTabLayout = this.q;
        if (dmtTabLayout != null) {
            dmtTabLayout.setSelectedTabIndicatorColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        DmtTabLayout dmtTabLayout2 = this.q;
        if (dmtTabLayout2 != null) {
            dmtTabLayout2.LJIJJLI(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        C16H1 c16h1 = this.c;
        if (c16h1 != null && (poiAlbumParams = c16h1.j) != null && poiAlbumParams.getUseNewStyle()) {
            LinearLayout linearLayout = this.i;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            AppCompatImageView appCompatImageView3 = this.k;
            if (appCompatImageView3 != null) {
                appCompatImageView3.setVisibility(0);
            }
            o4();
        }
    }

    public final void k4(String str) {
        TextView textView = this.s;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.s;
        if (textView2 != null) {
            if (str == null) {
                str = getString(R.string.__res_0x7f116876);
                Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
            }
            textView2.setText(str);
        }
        if (this.f == null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            C16H2 c16h2 = new C16H2();
            c16h2.setArguments(new Bundle());
            fragmentTransactionBeginTransaction.add(R.id.ahg, c16h2);
            fragmentTransactionBeginTransaction.commit();
            this.f = c16h2;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho28.v.PoiAlbumPageActivity", "INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photopage_view_PoiAlbumPageActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        int i = newConfig.orientation;
        if (i == 2) {
            if (!this.b) {
                this.b = true;
                InterfaceC20790316Ha interfaceC20790316Ha = this.a;
                if (interfaceC20790316Ha != null) {
                    interfaceC20790316Ha.onEnterFullScreen();
                    return;
                }
                return;
            }
            return;
        }
        if (i != 1 || !this.b) {
            return;
        }
        this.b = false;
        InterfaceC20790316Ha interfaceC20790316Ha2 = this.a;
        if (interfaceC20790316Ha2 == null) {
            return;
        }
        interfaceC20790316Ha2.LJJIJLIJ();
    }

    public final Map Z3(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        PoiAlbumParams poiAlbumParams;
        PoiAlbumParams poiAlbumParams2;
        PoiBundle poiBundle;
        PoiAlbumParams poiAlbumParams3;
        PoiBundle poiBundle2;
        PoiAlbumParams poiAlbumParams4;
        PoiBundle poiBundle3;
        PoiAlbumParams poiAlbumParams5;
        PoiBundle poiBundle4;
        PoiAlbumParams poiAlbumParams6;
        PoiBundle poiBundle5;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Comparable comparableValueOf = "";
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("raw_data", str);
        linkedHashMap.put("enter_from", "album_page");
        C16H1 c16h1 = this.c;
        if (c16h1 == null || (poiAlbumParams6 = c16h1.j) == null || (poiBundle5 = poiAlbumParams6.getPoiBundle()) == null || (str2 = poiBundle5.poiId) == null) {
            str2 = "";
        }
        linkedHashMap.put("poi_id", str2);
        C16H1 c16h12 = this.c;
        if (c16h12 == null || (poiAlbumParams5 = c16h12.j) == null || (poiBundle4 = poiAlbumParams5.getPoiBundle()) == null || (str3 = poiBundle4.backendType) == null) {
            str3 = "";
        }
        linkedHashMap.put("poi_backend_type", str3);
        C16H1 c16h13 = this.c;
        if (c16h13 == null || (poiAlbumParams4 = c16h13.j) == null || (poiBundle3 = poiAlbumParams4.getPoiBundle()) == null || (str4 = poiBundle3.enterId) == null) {
            str4 = "";
        }
        linkedHashMap.put("poi_enter_id", str4);
        C16H1 c16h14 = this.c;
        if (c16h14 == null || (poiAlbumParams3 = c16h14.j) == null || (poiBundle2 = poiAlbumParams3.getPoiBundle()) == null || (str5 = poiBundle2.from) == null) {
            str5 = "";
        }
        linkedHashMap.put("poi_enter_page", str5);
        C16H1 c16h15 = this.c;
        if (c16h15 == null || (poiAlbumParams2 = c16h15.j) == null || (poiBundle = poiAlbumParams2.getPoiBundle()) == null || (str6 = poiBundle.enterMethod) == null) {
            str6 = "";
        }
        linkedHashMap.put("poi_enter_method", str6);
        C16H1 c16h16 = this.c;
        if (c16h16 != null && (poiAlbumParams = c16h16.j) != null) {
            comparableValueOf = Integer.valueOf(poiAlbumParams.getPoiPicMode());
        }
        linkedHashMap.put("poi_pic_mode", comparableValueOf);
        linkedHashMap.put("tab_name", C20788216Gf.LIZIZ(this.c));
        return linkedHashMap;
    }

    public final void l4(String str) {
        AlbumPageStatus value;
        PoiAlbumParams poiAlbumParams;
        C16H1 c16h1;
        MutableLiveData<AlbumPageStatus> mutableLiveData;
        MutableLiveData<AlbumPageStatus> mutableLiveData2;
        C16H1 c16h12 = this.c;
        if (c16h12 != null && (mutableLiveData2 = c16h12.i) != null) {
            value = mutableLiveData2.getValue();
        } else {
            value = null;
        }
        AlbumPageStatus albumPageStatus = AlbumPageStatus.LOOK;
        if (value != albumPageStatus && (c16h1 = this.c) != null && (mutableLiveData = c16h1.i) != null) {
            mutableLiveData.setValue(albumPageStatus);
        }
        boolean z = true;
        Pair[] pairArr = new Pair[1];
        if (str == null) {
            str = getString(R.string.__res_0x7f11687b);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        pairArr[0] = TuplesKt.to("top_tab_name", str);
        HashMap map = MapsKt__MapsKt.hashMapOf(pairArr);
        Intrinsics.checkNotNullParameter(map, "map");
        C1907070zcM c1907070zcM = this.d;
        c1907070zcM.getClass();
        c1907070zcM.LJ.putAll(map);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060216);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060218);
        AppCompatImageView appCompatImageView = this.o;
        if (appCompatImageView != null) {
            appCompatImageView.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, PorterDuff.Mode.SRC_IN);
        }
        C16H1 c16h13 = this.c;
        if (c16h13 == null || (poiAlbumParams = c16h13.j) == null || !poiAlbumParams.getUseNewStyle()) {
            z = false;
        }
        if (z) {
            LinearLayout linearLayout = this.i;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            AppCompatImageView appCompatImageView2 = this.k;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setVisibility(0);
            }
            o4();
        } else {
            LinearLayout linearLayout2 = this.i;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            AppCompatImageView appCompatImageView3 = this.k;
            if (appCompatImageView3 != null) {
                appCompatImageView3.setVisibility(8);
            }
        }
        DmtTextView dmtTextView = this.l;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        DmtTabLayout dmtTabLayout = this.q;
        if (dmtTabLayout != null) {
            dmtTabLayout.setSelectedTabIndicatorColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        DmtTabLayout dmtTabLayout2 = this.q;
        if (dmtTabLayout2 != null) {
            dmtTabLayout2.LJIJJLI(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        C20788216Gf.LJFF(this.c);
    }

    public final void q4(String str) {
        AlbumPageStatus value;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        PoiAlbumParams poiAlbumParams;
        PoiAlbumParams poiAlbumParams2;
        PoiAlbumParams poiAlbumParams3;
        C16H1 c16h1;
        MutableLiveData<AlbumPageStatus> mutableLiveData;
        MutableLiveData<AlbumPageStatus> mutableLiveData2;
        C16H1 c16h12 = this.c;
        if (c16h12 != null && (mutableLiveData2 = c16h12.i) != null) {
            value = mutableLiveData2.getValue();
        } else {
            value = null;
        }
        AlbumPageStatus albumPageStatus = AlbumPageStatus.LOOK;
        if (value != albumPageStatus && (c16h1 = this.c) != null && (mutableLiveData = c16h1.i) != null) {
            mutableLiveData.setValue(albumPageStatus);
        }
        Pair[] pairArr = new Pair[1];
        if (str == null) {
            str = getString(R.string.__res_0x7f116b1c);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        pairArr[0] = TuplesKt.to("top_tab_name", str);
        HashMap map = MapsKt__MapsKt.hashMapOf(pairArr);
        Intrinsics.checkNotNullParameter(map, "map");
        C1907070zcM c1907070zcM = this.d;
        c1907070zcM.getClass();
        c1907070zcM.LJ.putAll(map);
        d4();
        C16H1 c16h13 = this.c;
        if (c16h13 != null && (poiAlbumParams3 = c16h13.j) != null && poiAlbumParams3.getVideoDarkMode()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060217);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060216);
        }
        C16H1 c16h14 = this.c;
        if (c16h14 != null && (poiAlbumParams2 = c16h14.j) != null && poiAlbumParams2.getVideoDarkMode()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060219);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060218);
        }
        AppCompatImageView appCompatImageView = this.o;
        if (appCompatImageView != null) {
            appCompatImageView.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, PorterDuff.Mode.SRC_IN);
        }
        DmtTabLayout dmtTabLayout = this.q;
        if (dmtTabLayout != null) {
            dmtTabLayout.setSelectedTabIndicatorColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        DmtTabLayout dmtTabLayout2 = this.q;
        if (dmtTabLayout2 != null) {
            dmtTabLayout2.LJIJJLI(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        C16H1 c16h15 = this.c;
        if (c16h15 != null && (poiAlbumParams = c16h15.j) != null && poiAlbumParams.getUseNewStyle()) {
            LinearLayout linearLayout = this.i;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            AppCompatImageView appCompatImageView2 = this.k;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setVisibility(0);
            }
            o4();
        }
        C20788216Gf.LJFF(this.c);
    }

    public final void j4(List<AlbumTabListModel> list) {
        String anchorPagerType;
        String anchorPagerType2;
        String anchorPagerType3;
        PoiAlbumParams poiAlbumParams;
        PoiAlbumParams poiAlbumParams2;
        PoiAlbumParams poiAlbumParams3;
        String anchorPagerType4;
        PoiAlbumParams poiAlbumParams4;
        PoiBundle poiBundle;
        PoiAlbumParams poiAlbumParams5;
        PoiBundle poiBundle2;
        PoiAlbumParams poiAlbumParams6;
        DmtTabLayout dmtTabLayout = this.q;
        int i = 1;
        if (dmtTabLayout != null) {
            dmtTabLayout.setVisibility(0);
            if (UIUtils.getScreenWidth(dmtTabLayout.getContext()) >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 375, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                float f = 12;
                dmtTabLayout.setTabPaddingStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                dmtTabLayout.setTabPaddingEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                float f2 = 10;
                dmtTabLayout.setTabPaddingStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                dmtTabLayout.setTabPaddingEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        TextView textView = this.s;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ScrollFlexViewPager scrollFlexViewPager = this.r;
        if (scrollFlexViewPager != null) {
            scrollFlexViewPager.setVisibility(0);
        }
        if (!list.isEmpty()) {
            View view = this.p;
            if (view != null) {
                view.setBackgroundColor(0);
            }
            DmtTabLayout dmtTabLayout2 = this.q;
            if (dmtTabLayout2 != null) {
                dmtTabLayout2.setBackgroundColor(0);
            }
        }
        ScrollFlexViewPager scrollFlexViewPager2 = this.r;
        if (scrollFlexViewPager2 != null) {
            scrollFlexViewPager2.setDisableScroll(false);
        }
        ScrollFlexViewPager scrollFlexViewPager3 = this.r;
        if (scrollFlexViewPager3 == null || scrollFlexViewPager3.getAdapter() == null) {
            ArrayList arrayList = new ArrayList();
            for (AlbumTabListModel albumTabListModel : list) {
                arrayList.add(new TabInfo(albumTabListModel.getTabName(), albumTabListModel.getTabPageSymbol(), "", albumTabListModel.getContentSchema(), albumTabListModel.getTabType(), false));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String tabName = ((TabInfo) it.next()).getTabName();
                if (tabName != null) {
                    C16H1 c16h1 = this.c;
                    if (c16h1 != null && (poiAlbumParams6 = c16h1.j) != null) {
                        poiBundle2 = poiAlbumParams6.getPoiBundle();
                    } else {
                        poiBundle2 = null;
                    }
                    C20788216Gf.LJIIJ(poiBundle2, tabName);
                }
            }
            C16H1 c16h12 = this.c;
            if (c16h12 != null) {
                c16h12.f4272m = arrayList;
            }
            if (list.size() == 1) {
                Integer tabType = list.get(0).getTabType();
                int value = PhotoPageTabStruct.VIDEO.getValue();
                if (tabType != null && tabType.intValue() == value) {
                    q4(list.get(0).getTabName());
                } else {
                    Integer tabType2 = list.get(0).getTabType();
                    int value2 = PhotoPageTabStruct.PHOTO.getValue();
                    if (tabType2 != null && tabType2.intValue() == value2) {
                        Y3(list.get(0).getTabName());
                    } else {
                        l4(list.get(0).getTabName());
                    }
                }
            } else {
                C16H1 c16h13 = this.c;
                if (c16h13 != null && (poiAlbumParams3 = c16h13.j) != null) {
                    anchorPagerType = poiAlbumParams3.getAnchorPagerType();
                } else {
                    anchorPagerType = null;
                }
                if (Intrinsics.areEqual(anchorPagerType, UGCMonitor.TYPE_VIDEO)) {
                    q4(a4(UGCMonitor.TYPE_VIDEO, list));
                } else {
                    C16H1 c16h14 = this.c;
                    if (c16h14 != null && (poiAlbumParams2 = c16h14.j) != null) {
                        anchorPagerType2 = poiAlbumParams2.getAnchorPagerType();
                    } else {
                        anchorPagerType2 = null;
                    }
                    if (Intrinsics.areEqual(anchorPagerType2, UGCMonitor.TYPE_PHOTO)) {
                        Y3(a4(UGCMonitor.TYPE_PHOTO, list));
                    } else {
                        C16H1 c16h15 = this.c;
                        if (c16h15 == null || (poiAlbumParams = c16h15.j) == null || (anchorPagerType3 = poiAlbumParams.getAnchorPagerType()) == null) {
                            anchorPagerType3 = "rec_food";
                        }
                        l4(a4(anchorPagerType3, list));
                    }
                }
            }
            this.g = arrayList;
            ScrollFlexViewPager scrollFlexViewPager4 = this.r;
            if (scrollFlexViewPager4 != null) {
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                C16H1 c16h16 = this.c;
                if (c16h16 != null && (poiAlbumParams5 = c16h16.j) != null) {
                    poiBundle = poiAlbumParams5.getPoiBundle();
                } else {
                    poiBundle = null;
                }
                scrollFlexViewPager4.setAdapter(new C20779116Cs(arrayList, supportFragmentManager, this, poiBundle));
            }
            DmtTabLayout dmtTabLayout3 = this.q;
            if (dmtTabLayout3 != null) {
                dmtTabLayout3.setupWithViewPager(this.r);
                dmtTabLayout3.setSelectedTabIndicatorRadius(100);
            }
            final ScrollFlexViewPager scrollFlexViewPager5 = this.r;
            if (scrollFlexViewPager5 != null) {
                scrollFlexViewPager5.setDisableScroll(false);
                List<TabInfo> list2 = this.g;
                if (list2 != null) {
                    Iterator<TabInfo> it2 = list2.iterator();
                    int i2 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        String tabId = it2.next().getTabId();
                        C16H1 c16h17 = this.c;
                        if (c16h17 != null && (poiAlbumParams4 = c16h17.j) != null) {
                            anchorPagerType4 = poiAlbumParams4.getAnchorPagerType();
                        } else {
                            anchorPagerType4 = null;
                        }
                        if (Intrinsics.areEqual(tabId, anchorPagerType4)) {
                            if (i2 != -1) {
                                i = i2;
                            }
                        } else {
                            i2++;
                        }
                    }
                }
                scrollFlexViewPager5.setCurrentItem(i, false);
                this.h = i;
                scrollFlexViewPager5.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.16H3
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i3, float f3, int i4) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i3) {
                        PoiAlbumTagLayout poiAlbumTagLayout;
                        PoiAlbumHorizontalTag poiAlbumHorizontalTag;
                        if (i3 == 0) {
                            List<Fragment> fragments = this.a.getSupportFragmentManager().getFragments();
                            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
                            for (Fragment fragment : fragments) {
                                if ((fragment instanceof C16H2) && (poiAlbumTagLayout = ((C16H2) fragment).d) != null && (poiAlbumHorizontalTag = poiAlbumTagLayout.e) != null) {
                                    poiAlbumHorizontalTag.LIZ();
                                }
                            }
                        }
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i3) {
                        TabInfo tabInfo;
                        TabInfo tabInfo2;
                        String tabId2;
                        String tabId3;
                        String tabName2;
                        String tabName3;
                        String tabName4;
                        PoiAlbumParams poiAlbumParams7;
                        String tabName5;
                        String tabName6;
                        MutableLiveData<String> mutableLiveData;
                        String tabId4;
                        String tabId5;
                        List<TabInfo> list3 = this.a.g;
                        PoiBundle poiBundle3 = null;
                        if (list3 != null) {
                            tabInfo = list3.get(i3);
                        } else {
                            tabInfo = null;
                        }
                        PoiAlbumPageActivity poiAlbumPageActivity = this.a;
                        List<TabInfo> list4 = poiAlbumPageActivity.g;
                        if (list4 != null) {
                            tabInfo2 = list4.get(poiAlbumPageActivity.h);
                        } else {
                            tabInfo2 = null;
                        }
                        PoiAlbumPageActivity poiAlbumPageActivity2 = this.a;
                        poiAlbumPageActivity2.h = i3;
                        C16H1 c16h18 = poiAlbumPageActivity2.c;
                        String str = "";
                        if (c16h18 != null) {
                            if (tabInfo == null || (tabId5 = tabInfo.getTabId()) == null) {
                                tabId5 = "";
                            }
                            c16h18.n = tabId5;
                        }
                        C16H1 c16h19 = this.a.c;
                        if (c16h19 != null && (mutableLiveData = c16h19.o) != null) {
                            if (tabInfo == null || (tabId4 = tabInfo.getTabId()) == null) {
                                tabId4 = "";
                            }
                            mutableLiveData.setValue(tabId4);
                        }
                        if (tabInfo != null) {
                            tabId2 = tabInfo.getTabId();
                        } else {
                            tabId2 = null;
                        }
                        if (!TextUtils.equals(tabId2, UGCMonitor.TYPE_PHOTO)) {
                            ScrollFlexViewPager scrollFlexViewPager6 = scrollFlexViewPager5;
                            final PoiAlbumPageActivity poiAlbumPageActivity3 = this.a;
                            TimonTransmit.android_view_View_postDelayed(scrollFlexViewPager6, new Runnable() { // from class: X.0lYP
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    DuxPopover duxPopover;
                                    DuxPopover duxPopover2 = poiAlbumPageActivity3.e;
                                    if (duxPopover2 != null && duxPopover2.isShowing() && (duxPopover = poiAlbumPageActivity3.e) != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                                    }
                                }
                            }, 200L);
                        }
                        if (tabInfo != null) {
                            tabId3 = tabInfo.getTabId();
                        } else {
                            tabId3 = null;
                        }
                        if (Intrinsics.areEqual(tabId3, UGCMonitor.TYPE_VIDEO)) {
                            PoiAlbumPageActivity poiAlbumPageActivity4 = this.a;
                            if (tabInfo != null) {
                                tabName6 = tabInfo.getTabName();
                            } else {
                                tabName6 = null;
                            }
                            poiAlbumPageActivity4.q4(tabName6);
                        } else if (Intrinsics.areEqual(tabId3, UGCMonitor.TYPE_PHOTO)) {
                            PoiAlbumPageActivity poiAlbumPageActivity5 = this.a;
                            if (tabInfo != null) {
                                tabName3 = tabInfo.getTabName();
                            } else {
                                tabName3 = null;
                            }
                            poiAlbumPageActivity5.Y3(tabName3);
                        } else {
                            PoiAlbumPageActivity poiAlbumPageActivity6 = this.a;
                            if (tabInfo != null) {
                                tabName2 = tabInfo.getTabName();
                            } else {
                                tabName2 = null;
                            }
                            poiAlbumPageActivity6.l4(tabName2);
                        }
                        if (tabInfo2 == null || (tabName4 = tabInfo2.getTabName()) == null) {
                            tabName4 = "";
                        }
                        if (tabInfo != null && (tabName5 = tabInfo.getTabName()) != null) {
                            str = tabName5;
                        }
                        C16H1 c16h110 = this.a.c;
                        if (c16h110 != null && (poiAlbumParams7 = c16h110.j) != null) {
                            poiBundle3 = poiAlbumParams7.getPoiBundle();
                        }
                        C20788216Gf.LJIIJJI(poiBundle3, tabName4, str);
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:307:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [com.ss.android.ugc.aweme.poi.model.PoiBundle] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r17v0, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r18v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r19v0, types: [X.0c33] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r24) {
        /*
            Method dump skipped, instructions count: 1422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumPageActivity.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        return "相册";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a4(java.lang.String r3, java.util.List r4) {
        /*
            java.util.Iterator r2 = r4.iterator()
        L4:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L20
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.poi.model.AlbumTabListModel r1 = (com.ss.android.ugc.aweme.poi.model.AlbumTabListModel) r1
            java.lang.String r0 = r1.getTabPageSymbol()
            boolean r0 = android.text.TextUtils.equals(r0, r3)
            if (r0 == 0) goto L4
            java.lang.String r0 = r1.getTabName()
            if (r0 != 0) goto L22
        L20:
            java.lang.String r0 = "相册"
        L22:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumPageActivity.a4(java.lang.String, java.util.List):java.lang.String");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PoiAlbumPageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
