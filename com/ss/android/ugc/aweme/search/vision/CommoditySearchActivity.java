package com.ss.android.ugc.aweme.search.vision;

import X.C0YNI;
import X.C1178580gfN;
import X.C1189180gwT;
import X.C1197870hAU;
import X.C1198360hBH;
import X.C1198370hBI;
import X.C1198530hBY;
import X.C1198640hBj;
import X.C1198830hC2;
import X.C1200190hEE;
import X.C1214260hav;
import X.C1IUN;
import X.C2249061Cth;
import X.C877210YMq;
import X.C877770YOu;
import X.C888640Ymp;
import Y.AContinuationS674S0100000_26;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.gson.BusinessTypeAdapterFactoryDelegate;
import com.ss.android.ugc.aweme.search.mob.ECSearchPageActionEvent;
import com.ss.android.ugc.aweme.search.mob.SearchMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchV1Fragment;
import com.ss.android.ugc.aweme.search.vision.settings.HeaderLynxPreloadConfig;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchConfig;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchHeaderLynxPreloadExperiment;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchShowToastConfig;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class CommoditySearchActivity extends PhotoSearchWithAssignUiModeActivity {
    public C1189180gwT b;
    public long c;
    public boolean d = true;
    public boolean e = true;
    public boolean f;

    public CommoditySearchActivity() {
        BusinessTypeAdapterFactoryDelegate.INSTANCE.addFactory("CachalotBusiness", AFLambdaS324S0000000_26.get$arr$(836));
    }

    public final void d4() {
        Fragment fragment = getFragment();
        String strX3 = X3();
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.container, fragment, strX3);
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        Z3("onResume");
        super.onResume();
        this.c = System.currentTimeMillis();
        C1IUN.LIZJ.LLIIZ(new WeakReference<>(this));
    }

    @Override // com.ss.android.ugc.aweme.search.vision.PhotoSearchWithAssignUiModeActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.CommoditySearchActivity", "com_ss_android_ugc_aweme_search_vision_CommoditySearchActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public String X3() {
        String searchType;
        PhotoEnterModel photoEnterModel;
        C1189180gwT c1189180gwT = this.b;
        if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
            searchType = photoEnterModel.getSearchType();
        } else {
            searchType = null;
        }
        if (Intrinsics.areEqual(searchType, "goods_video_search")) {
            return FunctoolsKt.LIZIZ(VideoSearchFragment.e);
        }
        return FunctoolsKt.LIZIZ(PhotoSearchFragment.y);
    }

    public void a4() {
        String searchType;
        PhotoEnterModel photoEnterModel;
        C1189180gwT c1189180gwT = this.b;
        if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
            searchType = photoEnterModel.getSearchType();
        } else {
            searchType = null;
        }
        if (Intrinsics.areEqual(searchType, "goods_video_search")) {
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        } else {
            overridePendingTransition(0, 0);
        }
    }

    public void c4() {
        String searchType;
        PhotoEnterModel photoEnterModel;
        C1189180gwT c1189180gwT = this.b;
        if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
            searchType = photoEnterModel.getSearchType();
        } else {
            searchType = null;
        }
        if (Intrinsics.areEqual(searchType, "goods_video_search")) {
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        } else {
            overridePendingTransition(0, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        String searchEntrance;
        PhotoEnterModel photoEnterModel;
        super.finish();
        C1189180gwT c1189180gwT = this.b;
        if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
            searchEntrance = photoEnterModel.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        if (Intrinsics.areEqual(searchEntrance, "push_find_same_style")) {
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJIIIZ("sslocal://mall/xtab?force_mall_downgrade=1");
        }
        c4();
        setResult(10007);
    }

    public Fragment getFragment() {
        C1189180gwT c1189180gwT;
        String enterFromSecond;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        C1189180gwT c1189180gwT2 = this.b;
        String searchType = null;
        if (c1189180gwT2 != null && (photoEnterModel3 = c1189180gwT2.a) != null) {
            searchType = photoEnterModel3.getSearchType();
        }
        if (Intrinsics.areEqual(searchType, "goods_video_search")) {
            return new VideoSearchFragment();
        }
        C1189180gwT c1189180gwT3 = this.b;
        if ((c1189180gwT3 == null || (photoEnterModel2 = c1189180gwT3.a) == null || (enterFromSecond = photoEnterModel2.getSearchEntrance()) == null) && ((c1189180gwT = this.b) == null || (photoEnterModel = c1189180gwT.a) == null || (enterFromSecond = photoEnterModel.getEnterFromSecond()) == null)) {
            enterFromSecond = "";
        }
        if (C1200190hEE.LIZ(enterFromSecond)) {
            return new PhotoSearchV1Fragment();
        }
        return new PhotoSearchFragment();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int iHashCode;
        PhotoEnterModel photoEnterModel;
        super.onDestroy();
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            iSearchBusinessServiceLIZIZ.LJJI();
            C1178580gfN.LIZ.LIZJ(hashCode());
        }
        ImmersionBar.with(this).destroy();
        ((ConcurrentHashMap) C1198360hBH.LIZ).clear();
        ((ConcurrentHashMap) C1198360hBH.LIZIZ).clear();
        C1198360hBH.LIZJ = null;
        ((ConcurrentHashMap) C1198370hBI.LIZ).clear();
        ((ConcurrentHashMap) C1198370hBI.LIZIZ).clear();
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        if (iCommodityBusinessServiceLIZ != null) {
            iCommodityBusinessServiceLIZ.LJJIFFI();
        }
        C1189180gwT c1189180gwT = this.b;
        if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
            iHashCode = photoEnterModel.hashCode();
        } else {
            iHashCode = -1;
        }
        ECSearchPageActionEvent eCSearchPageActionEventLIZ = C1198830hC2.LIZ(iHashCode);
        if (eCSearchPageActionEventLIZ != null) {
            eCSearchPageActionEventLIZ.LJLJLJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        String enterFrom;
        String enterMethod;
        String enterFromSecond;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        super.onPause();
        SearchMobEvent searchMobEvent = new SearchMobEvent("page_view");
        searchMobEvent.LJJJLIIL(System.currentTimeMillis() - this.c);
        C1189180gwT c1189180gwT = this.b;
        if (c1189180gwT != null && (photoEnterModel3 = c1189180gwT.a) != null) {
            enterFrom = photoEnterModel3.getEnterFrom();
        } else {
            enterFrom = null;
        }
        searchMobEvent.LJJIJIIJI(enterFrom);
        C1189180gwT c1189180gwT2 = this.b;
        if (c1189180gwT2 != null && (photoEnterModel2 = c1189180gwT2.a) != null) {
            enterMethod = photoEnterModel2.getEnterMethod();
        } else {
            enterMethod = null;
        }
        searchMobEvent.LJJJLZIJ(enterMethod);
        C1189180gwT c1189180gwT3 = this.b;
        if (c1189180gwT3 != null && (photoEnterModel = c1189180gwT3.a) != null) {
            enterFromSecond = photoEnterModel.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        searchMobEvent.LJJJLL(enterFromSecond);
        searchMobEvent.LJJI("search_scene", "photo_search");
        searchMobEvent.post();
        C1IUN.LIZJ.LLIIZ(null);
        Z3("onPause");
    }

    private final void Y3() {
        Serializable serializableExtra;
        Serializable serializableExtra2;
        List<String> tabNameList;
        String searchEntrance;
        String enterFrom;
        String enterFromSecond;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        PhotoEnterModel photoEnterModel4;
        PhotoEnterModel photoEnterModel5;
        PhotoEnterModel photoEnterModel6;
        Intent intent = getIntent();
        String extraTrackParams = null;
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("photo_enter_model");
        } else {
            serializableExtra = null;
        }
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel");
        PhotoEnterModel photoEnterModel7 = (PhotoEnterModel) serializableExtra;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            serializableExtra2 = intent2.getSerializableExtra("photo_search_ui_config");
        } else {
            serializableExtra2 = null;
        }
        Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig");
        PhotoSearchUIConfig photoSearchUIConfig = (PhotoSearchUIConfig) serializableExtra2;
        C1189180gwT c1189180gwTLIZIZ = C0YNI.LIZIZ(this);
        this.b = c1189180gwTLIZIZ;
        if (c1189180gwTLIZIZ != null) {
            c1189180gwTLIZIZ.a = photoEnterModel7;
            c1189180gwTLIZIZ.b = photoSearchUIConfig;
        }
        if (c1189180gwTLIZIZ != null && (photoEnterModel6 = c1189180gwTLIZIZ.a) != null) {
            photoEnterModel6.getSearchType();
        }
        C1189180gwT c1189180gwT = this.b;
        if (c1189180gwT != null && (photoEnterModel5 = c1189180gwT.a) != null) {
            tabNameList = photoEnterModel5.getTabNameList();
        } else {
            tabNameList = null;
        }
        C1198640hBj.LIZIZ = tabNameList;
        C1189180gwT c1189180gwT2 = this.b;
        if (c1189180gwT2 != null && (photoEnterModel4 = c1189180gwT2.a) != null) {
            searchEntrance = photoEnterModel4.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        C1198640hBj.LIZ = searchEntrance;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            C1189180gwT c1189180gwT3 = this.b;
            if (c1189180gwT3 != null && (photoEnterModel3 = c1189180gwT3.a) != null) {
                enterFrom = photoEnterModel3.getEnterFrom();
            } else {
                enterFrom = null;
            }
            C1189180gwT c1189180gwT4 = this.b;
            if (c1189180gwT4 != null && (photoEnterModel2 = c1189180gwT4.a) != null) {
                enterFromSecond = photoEnterModel2.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            C1189180gwT c1189180gwT5 = this.b;
            if (c1189180gwT5 != null && (photoEnterModel = c1189180gwT5.a) != null) {
                extraTrackParams = photoEnterModel.getExtraTrackParams();
            }
            iSearchBusinessServiceLIZIZ.LJJIIJZLJL(this, new SearchEnterParam(null, enterFrom, "", enterFromSecond, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, false, false, null, false, false, false, null, null, null, null, 0L, 0L, null, null, null, "", null, 1, "general", null, -1, null, null, null, null, null, null, null, null, null, -1, -1, -1, false, new ChannelLogData(null, null, null), false, null, -1, false, null, null, null, extraTrackParams, "", "", null, null, null, null, null, "", null, 0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, 1, 0.7f, 0, 0, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null));
        }
        C888640Ymp.LIZ(this).c = "";
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getPointerCount() > 1) {
            return false;
        }
        return super.onTouchEvent(event);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        int iHashCode;
        PhotoEnterModel photoEnterModel;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            C1189180gwT c1189180gwT = this.b;
            if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
                iHashCode = photoEnterModel.hashCode();
            } else {
                iHashCode = -1;
            }
            ECSearchPageActionEvent eCSearchPageActionEventLIZ = C1198830hC2.LIZ(iHashCode);
            if (eCSearchPageActionEventLIZ != null) {
                eCSearchPageActionEventLIZ.LJLJL();
            }
        }
        if (ev.getPointerCount() > 1) {
            return false;
        }
        return super.dispatchTouchEvent(ev);
    }

    public final void Z3(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1340212393) {
            if (iHashCode != 1046116283) {
                if (iHashCode == 1463983852 && str.equals("onResume") && !this.f) {
                    C1214260hav.LIZ(this, "photo_search", true);
                    return;
                }
                return;
            }
            if (!str.equals("onCreate")) {
                return;
            }
            C1214260hav.LIZ(this, "photo_search", true);
            this.f = true;
            return;
        }
        if (!str.equals("onPause")) {
            return;
        }
        this.f = false;
        C1214260hav.LIZ(this, "photo_search", false);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        String searchType;
        PhotoEnterModel photoEnterModel;
        super.onNewIntent(intent);
        setIntent(intent);
        Y3();
        C1189180gwT c1189180gwT = this.b;
        if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
            searchType = photoEnterModel.getSearchType();
        } else {
            searchType = null;
        }
        if (!Intrinsics.areEqual(searchType, "goods_video_search")) {
            List<Fragment> fragments = getSupportFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            if (fragments.size() > 0) {
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                Iterator<T> it = fragments.iterator();
                while (it.hasNext()) {
                    fragmentTransactionBeginTransaction.remove((Fragment) it.next());
                }
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
        }
        d4();
    }

    @Override // com.ss.android.ugc.aweme.search.vision.PhotoSearchWithAssignUiModeActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int iHashCode;
        String searchEntrance;
        boolean forbidBackgroundAnim;
        String searchEntrance2;
        PhotoEnterModel photoEnterModel;
        String showToastEntrance;
        long jLongValue;
        Long delayTime;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        PhotoEnterModel photoEnterModel4;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        Z3("onCreate");
        PhotoEnterModel photoEnterModel5 = null;
        super.onCreate(null);
        Y3();
        C1189180gwT c1189180gwT = this.b;
        if (c1189180gwT != null && (photoEnterModel4 = c1189180gwT.a) != null) {
            iHashCode = photoEnterModel4.hashCode();
        } else {
            iHashCode = -1;
        }
        C1198830hC2.LIZIZ(iHashCode);
        Utils.LJIJI(this.b);
        a4();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d013a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), OpenOptimizeTakePhotoMaxH.OPTION_H);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(false);
        immersionBarWith.init();
        PhotoSearchConfig photoSearchConfig = C1198530hBY.LIZ;
        C1189180gwT c1189180gwT2 = this.b;
        if (c1189180gwT2 != null && (photoEnterModel3 = c1189180gwT2.a) != null) {
            searchEntrance = photoEnterModel3.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        C1189180gwT c1189180gwT3 = this.b;
        if (c1189180gwT3 != null && (photoEnterModel2 = c1189180gwT3.a) != null) {
            forbidBackgroundAnim = photoEnterModel2.getForbidBackgroundAnim();
        } else {
            forbidBackgroundAnim = false;
        }
        if (searchEntrance != null && forbidBackgroundAnim) {
            List<PhotoSearchShowToastConfig> showToastConfigList = C1198530hBY.LIZ.getShowToastConfigList();
            if (showToastConfigList == null) {
                showToastConfigList = C1198530hBY.LIZIZ;
            }
            Iterator<PhotoSearchShowToastConfig> it = showToastConfigList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                PhotoSearchShowToastConfig next = it.next();
                if (next != null) {
                    showToastEntrance = next.getShowToastEntrance();
                } else {
                    showToastEntrance = null;
                }
                if (Intrinsics.areEqual(showToastEntrance, searchEntrance)) {
                    if (next != null && (delayTime = next.getDelayTime()) != null) {
                        jLongValue = delayTime.longValue();
                        if (jLongValue > 0) {
                        }
                    } else {
                        jLongValue = 300;
                    }
                    Task.delay(jLongValue).continueWith(new AContinuationS674S0100000_26(this, 10), Task.UI_THREAD_EXECUTOR);
                }
            }
            d4();
        } else {
            d4();
        }
        HeaderLynxPreloadConfig headerLynxPreloadConfig = PhotoSearchHeaderLynxPreloadExperiment.LIZ;
        C1189180gwT c1189180gwT4 = this.b;
        if (c1189180gwT4 != null && (photoEnterModel = c1189180gwT4.a) != null) {
            searchEntrance2 = photoEnterModel.getSearchEntrance();
        } else {
            searchEntrance2 = null;
        }
        if (PhotoSearchHeaderLynxPreloadExperiment.LIZ(searchEntrance2)) {
            ICommodityBusinessService.LIZ.getClass();
            ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
            if (iCommodityBusinessServiceLIZ != null) {
                iCommodityBusinessServiceLIZ.LJJJJI(175, this, this.e);
            }
            this.e = false;
        }
        if (C1197870hAU.LIZ()) {
            ICommodityBusinessService.LIZ.getClass();
            ICommodityBusinessService iCommodityBusinessServiceLIZ2 = C877770YOu.LIZ();
            if (iCommodityBusinessServiceLIZ2 != null) {
                C1189180gwT c1189180gwT5 = this.b;
                if (c1189180gwT5 != null) {
                    photoEnterModel5 = c1189180gwT5.a;
                }
                iCommodityBusinessServiceLIZ2.LJJJJI(Utils.LIZLLL(photoEnterModel5), this, this.d);
            }
            this.d = false;
        }
    }
}
