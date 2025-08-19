package com.ss.android.ugc.aweme.basicmodule.selectcity;

import X.C0CXQ;
import X.C0G0L;
import X.C0X2J;
import X.C0XMI;
import X.C0XMK;
import X.C0XMN;
import X.C0XMO;
import X.C0XMT;
import X.C1000890c2m;
import X.C1001400c3b;
import X.C1002310c54;
import X.C1006060cB7;
import X.C1006140cBF;
import X.C1008500cF3;
import X.C1008860cFd;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C16EO;
import X.C2208721BPv;
import X.C2244551CmQ;
import X.C851320XLb;
import X.C851370XLg;
import X.C851460XLp;
import X.C851470XLq;
import X.C851480XLr;
import X.C851490XLs;
import X.C972830bJW;
import X.C979700bUb;
import X.C979750bUg;
import X.C981520bXX;
import X.C985020bdB;
import X.C985030bdC;
import X.C987290bgq;
import X.C994330bsC;
import X.C994340bsD;
import X.C995380btt;
import X.C995390btu;
import X.C998650bzA;
import X.InterfaceC851510XLu;
import X.InterfaceC998660bzB;
import Y.ACListenerS60S0100000_23;
import Y.ACallableS410S0100000_23;
import Y.AObjectS500S0100000_20;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.collection.RenamedLongSparseArray;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.basic.experiment.NearbyTabNameSetting;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basicmodule.selectcity.SelectCityMob;
import com.ss.android.ugc.aweme.basicmodule.selectcity.SelectNearbyActivity;
import com.ss.android.ugc.aweme.basicmodule.selectcity.backup.CityListCache;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.ui.NearbyCityPageSideBar;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.poi.event.BusinessChangeCityEvent;
import com.ss.android.ugc.aweme.poi.event.CityFilterBoardCloseEvent;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class SelectNearbyActivity extends AmeSSActivity implements InterfaceC851510XLu, InterfaceC998660bzB, C0X2J {
    public static final /* synthetic */ int F = 0;
    public List<NearbyCities.CityBean> A;
    public boolean B;
    public Integer C;
    public int D;
    public SelectCityMob E;
    public RecyclerView a;
    public View b;
    public DmtStatusView c;
    public RecyclerView d;
    public SearchBar e;
    public DmtStatusView f;
    public View g;
    public NearbyCityPageSideBar h;
    public TextView i;
    public C1008500cF3 j;
    public NearbyCities k;

    /* renamed from: m, reason: collision with root package name */
    public C998650bzA f8683m;
    public C851490XLs n;
    public String o;
    public NearbyPageType p;
    public String q;
    public volatile boolean r;

    /* renamed from: t, reason: collision with root package name */
    public C1000890c2m f8684t;
    public Boolean u;
    public Boolean v;
    public Boolean w;
    public String x;
    public Boolean y;
    public Boolean z;
    public final C851470XLq l = new C851470XLq();
    public List<NearbyCities.CityBean> s = null;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        a4(this);
        super.finish();
        overridePendingTransition(0, R.anim.bottom_out);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        if (C1006060cB7.LIZ()) {
            C1006060cB7.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    public SelectNearbyActivity() {
        Boolean bool = Boolean.FALSE;
        this.u = bool;
        this.v = bool;
        this.w = bool;
        this.x = "";
        this.y = bool;
        this.z = Boolean.TRUE;
        this.A = null;
        this.B = false;
        this.C = 0;
        this.D = 0;
        this.E = null;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        h4("2", false);
        EventBusWrapper.post(new CityFilterBoardCloseEvent(this.C.intValue()));
        C998650bzA c998650bzA = this.f8683m;
        if (c998650bzA != null) {
            c998650bzA.unBindModel();
            unBindView();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas2.sel1.sel10", "com_ss_android_ugc_aweme_basicmodule_selectcity_SelectNearbyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bas2.sel1.sel10", "com_ss_android_ugc_aweme_basicmodule_selectcity_SelectNearbyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final List<NearbyCities.CityBean> Z3() {
        List<NearbyCities.CityBean> listSubList;
        if (this.u.booleanValue() && this.v.booleanValue()) {
            return null;
        }
        try {
            listSubList = (List) new Gson().fromJson(C981520bXX.LIZIZ(this.p, null), new TypeToken<List<NearbyCities.CityBean>>() { // from class: X.0bKx
            }.getType());
        } catch (Exception e) {
            e = e;
            listSubList = null;
        }
        try {
            int size = listSubList.size();
            int i = C981520bXX.LIZ;
            if (size > i) {
                listSubList = listSubList.subList(0, i);
                return listSubList;
            }
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sel1.sel10", "golcit", "java/lang/Exception", ProfileManager.VERSION);
            return listSubList;
        }
        return listSubList;
    }

    public final void a4(Context context) {
        InputMethodManager inputMethodManager;
        View currentFocus = getCurrentFocus();
        if (currentFocus != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return X3(motionEvent);
        }
        boolean zX3 = X3(motionEvent);
        OperateMonitor.LIZJ(motionEvent);
        return zX3;
    }

    @Override // X.InterfaceC998660bzB
    public final void onFailed(Exception exc) {
        if (this.r) {
            return;
        }
        this.c.showError();
        h4("0", false);
    }

    public final boolean X3(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        SearchBar searchBar = this.e;
        if (searchBar != null && searchBar.getMEditText() != null && this.e.hasFocus() && !c4(motionEvent, this.e.getMEditText()) && !c4(motionEvent, this.e.getMClearButton())) {
            a4(this);
        }
        return zDispatchTouchEvent;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, configuration);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sel1.sel10", "INVOKESPECIAL_com_ss_android_ugc_aweme_basicmodule_selectcity_SelectNearbyActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        PadCommonServiceImpl.LIZJ().executeOperationInPadMode(new AObjectS500S0100000_20(this, 7));
    }

    @Override // X.InterfaceC998660bzB
    public final void Kk1(NearbyCities nearbyCities) {
        if (nearbyCities != null && nearbyCities.getAll() != null) {
            this.k = nearbyCities;
            Collections.sort(nearbyCities.getAll());
            if (this.D == 0) {
                if (this.s == null) {
                    this.s = Z3();
                }
                this.k.setOld(this.s);
            } else if (this.u.booleanValue() && this.v.booleanValue()) {
                this.k.setOld(null);
            } else {
                NearbyCities nearbyCities2 = this.k;
                nearbyCities2.setOld(nearbyCities2.getHistory());
            }
            this.k.setQuickAccessList(this.A);
            C1008500cF3 c1008500cF3 = this.j;
            NearbyCities nearbyCities3 = this.k;
            NearbyCities nearbyCities4 = c1008500cF3.a;
            if (nearbyCities4 == null) {
                c1008500cF3.a = nearbyCities3;
                c1008500cF3.notifyDataSetChanged();
            } else {
                final NearbyCities.CityBean current = nearbyCities4.getCurrent();
                final NearbyCities.CityBean current2 = nearbyCities3.getCurrent();
                final List<NearbyCities.CityBean> all = c1008500cF3.a.getAll();
                final List<NearbyCities.CityBean> all2 = nearbyCities3.getAll();
                DiffUtil.calculateDiff(new DiffUtil.Callback(current, current2, all, all2) { // from class: X.0c2h
                    public final NearbyCities.CityBean a;
                    public final NearbyCities.CityBean b;
                    public final List<NearbyCities.CityBean> c;
                    public final List<NearbyCities.CityBean> d;

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areItemsTheSame(int i, int i2) {
                        return true;
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getNewListSize() {
                        return this.d.size();
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getOldListSize() {
                        return this.c.size();
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areContentsTheSame(int i, int i2) {
                        if (i2 == 0) {
                            NearbyCities.CityBean cityBean = this.a;
                            if (cityBean == null || this.b == null) {
                                return false;
                            }
                            String name = cityBean.getName();
                            if (TextUtils.isEmpty(name)) {
                                name = cityBean.currentPositionName;
                            }
                            NearbyCities.CityBean cityBean2 = this.b;
                            String name2 = cityBean2.getName();
                            if (TextUtils.isEmpty(name2)) {
                                name2 = cityBean2.currentPositionName;
                            }
                            return TextUtils.equals(name, name2);
                        }
                        NearbyCities.CityBean cityBean3 = this.c.get(i);
                        NearbyCities.CityBean cityBean4 = this.c.get(i);
                        if (cityBean3 == null || cityBean4 == null) {
                            return false;
                        }
                        return TextUtils.equals(cityBean3.getName(), cityBean4.getName());
                    }

                    {
                        this.a = current;
                        this.b = current2;
                        this.c = all;
                        this.d = all2;
                    }
                }).dispatchUpdatesTo(c1008500cF3);
                c1008500cF3.a = nearbyCities3;
            }
            CityListCache.saveCacheNode(this.k, this.p);
            Y3(this.k);
            this.c.setVisibility(8);
            h4(ProfileManager.VERSION, false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [K, java.util.List] */
    public final void Y3(NearbyCities nearbyCities) {
        if (nearbyCities != null && nearbyCities.getAll() != null) {
            List<NearbyCities.CityBean> all = nearbyCities.getAll();
            ArrayList arrayList = new ArrayList();
            for (NearbyCities.CityBean cityBean : all) {
                if (cityBean != null) {
                    arrayList.add(cityBean);
                    List<NearbyCities.CityBean> list = cityBean.districts;
                    if (list != null && !list.isEmpty() && !"leaderboard".equals(this.o) && (!this.u.booleanValue() || !this.y.booleanValue() || !this.z.booleanValue())) {
                        for (NearbyCities.CityBean cityBean2 : cityBean.districts) {
                            cityBean2.isL3 = true;
                            cityBean2.l2Name = cityBean.getName();
                        }
                        arrayList.addAll(cityBean.districts);
                    }
                }
            }
            Collections.sort(arrayList);
            C851470XLq c851470XLq = this.l;
            c851470XLq.LIZ = arrayList;
            C851480XLr<Character, List<Integer>> c851480XLr = c851470XLq.LIZIZ;
            ArrayList<C851480XLr<Character, List<Integer>>> arrayList2 = c851480XLr.LIZJ;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            c851480XLr.LIZJ = null;
            c851480XLr.LIZLLL = null;
            c851470XLq.LIZIZ.LIZIZ = CollectionsKt___CollectionsKt.toList(CollectionsKt__CollectionsKt.getIndices(arrayList));
            C851490XLs c851490XLs = this.n;
            c851490XLs.getClass();
            c851490XLs.c = arrayList;
        }
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [X.0bzA, X.1CmQ] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        boolean z2;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2668);
        new SelectNearbyActivity_ViewBinding(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
        Keva.getRepo("nearby").storeBoolean("nearby_tc_red_package_video_guided", false);
        overridePendingTransition(R.anim.bottom_in, R.anim.__res_0x7f01024e);
        Intent intent = getIntent();
        if (intent != null) {
            this.o = intent.getStringExtra("enter_from");
            this.p = (NearbyPageType) intent.getParcelableExtra("select_city_launch_params");
            this.q = intent.getStringExtra("source_btm_token");
            this.u = Boolean.valueOf(intent.getBooleanExtra("custom_style", false));
            this.v = Boolean.valueOf(intent.getBooleanExtra("hide_history", false));
            this.w = Boolean.valueOf(intent.getBooleanExtra("hide_hot_city", false));
            this.x = intent.getStringExtra("custom_hint");
            this.y = Boolean.valueOf(intent.getBooleanExtra("only_show_l2", false));
            this.z = Boolean.valueOf(intent.getBooleanExtra("only_show_l2_include_search", true));
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("quick_access_list");
            if (stringArrayListExtra != null) {
                this.A = new ArrayList();
                Iterator<String> it = stringArrayListExtra.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    ((ArrayList) this.A).add(GsonUtil.fromJson(next, NearbyCities.CityBean.class));
                }
            }
            this.B = intent.getBooleanExtra("enable_affect_title_by_tab_name", false);
            this.C = Integer.valueOf(intent.getIntExtra("business_type", 0));
            this.D = intent.getIntExtra("channel_type", 0);
        }
        String strLJ = null;
        C1008860cFd.LJIILJJIL("a2552.b5878", this.q, this, null);
        String str = this.o;
        if (str == null || TextUtils.isEmpty(str)) {
            this.o = "homepage_fresh";
        }
        if (this.p == null) {
            this.p = NearbyPageType.TAB_NEARBY;
        }
        this.E = new SelectCityMob(this.p, this.o);
        C1000890c2m c1000890c2m = new C1000890c2m("nearby_select_city_monitor");
        this.f8684t = c1000890c2m;
        String str2 = this.o;
        NearbyMonitorParameterType nearbyMonitorParameterType = NearbyMonitorParameterType.CATEGORY;
        c1000890c2m.LIZJ("enter_from", str2, nearbyMonitorParameterType);
        this.f8684t.LIZJ("page_type", C979750bUg.LIZLLL(this.p), nearbyMonitorParameterType);
        ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
        layoutParams.height = StatusBarUtils.getStatusBarHeight(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams);
        this.b.setContentDescription(getApplicationContext().getString(R.string.__res_0x7f116177));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS60S0100000_23(this, 9));
        if (this.B) {
            C0CXQ c0cxq = NearbyTabNameSetting.LIZ;
            if (C995380btt.LIZ(C1001400c3b.LIZ)) {
                strLJ = ((C0CXQ) NearbyTabNameSetting.LIZIZ.getValue()).LJ();
            }
            if (!TextUtils.isEmpty(strLJ)) {
                this.i.setText(strLJ);
            }
        }
        C1008500cF3 c1008500cF3 = new C1008500cF3(this);
        this.j = c1008500cF3;
        if (this.u.booleanValue() && this.w.booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        c1008500cF3.c = Boolean.valueOf(z);
        C1008500cF3 c1008500cF32 = this.j;
        if (this.u.booleanValue() && this.y.booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        c1008500cF32.d = Boolean.valueOf(z2);
        C1008500cF3 c1008500cF33 = this.j;
        c1008500cF33.e = this.B;
        this.a.setAdapter(c1008500cF33);
        this.a.setLayoutManager(new WrapLinearLayoutManager(this));
        final C0XMT c0xmt = new C0XMT();
        C1008500cF3 c1008500cF34 = this.j;
        C851320XLb c851320XLb = new C851320XLb();
        C851370XLg c851370XLg = new C851370XLg(c0xmt);
        final C1008500cF3 c1008500cF35 = this.j;
        final C0XMI c0xmi = new C0XMI(c1008500cF34, c0xmt, c851320XLb, c851370XLg, new C0XMK(c1008500cF35, c0xmt) { // from class: X.0XMR
            public final C0XMP LIZ;
            public final RenamedLongSparseArray<View> LIZIZ = new RenamedLongSparseArray<>();
            public final C0XML LIZJ;

            @Override // X.C0XMK
            public final void invalidate() {
                this.LIZIZ.clear();
            }

            {
                this.LIZ = c1008500cF35;
                this.LIZJ = c0xmt;
            }

            @Override // X.C0XMK
            public final View LIZ(RecyclerView recyclerView, int i) {
                int iMakeMeasureSpec;
                int iMakeMeasureSpec2;
                long jLJIIJJI = this.LIZ.LJIIJJI(i);
                View view = this.LIZIZ.get(jLJIIJJI);
                if (view == null) {
                    RecyclerView.ViewHolder viewHolderLLJLLL = this.LIZ.LLJLLL(recyclerView);
                    this.LIZ.LJIJJ(i, viewHolderLLJLLL);
                    view = viewHolderLLJLLL.itemView;
                    if (TextUtils.isEmpty(null)) {
                        viewHolderLLJLLL.itemView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(recyclerView.getContext(), R.color.BGPrimary));
                    } else {
                        viewHolderLLJLLL.itemView.setBackgroundColor(C997880bxv.LIZJ(null));
                    }
                    if (view.getLayoutParams() == null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-2, -2));
                    }
                    if (this.LIZJ.LIZIZ(recyclerView) == 1) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824);
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 0);
                    } else {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 0);
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824);
                    }
                    view.measure(ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, recyclerView.getPaddingLeft() + recyclerView.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(iMakeMeasureSpec2, recyclerView.getPaddingTop() + recyclerView.getPaddingBottom(), view.getLayoutParams().height));
                    view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    this.LIZIZ.put(jLJIIJJI, view);
                }
                return view;
            }
        });
        this.a.addItemDecoration(c0xmi);
        C0XMN c0xmn = new C0XMN(this.a, c0xmi);
        c0xmn.d = new C0XMO() { // from class: X.0cFC
        };
        this.a.addOnItemTouchListener(c0xmn);
        this.j.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0XMJ
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                C0XMI c0xmi2 = c0xmi;
                c0xmi2.c.invalidate();
                c0xmi2.b.clear();
            }
        });
        this.h.setOnSelectListener(this);
        DmtStatusView dmtStatusView = this.c;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS60S0100000_23(this, 10));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
        builder.LIZLLL(R.drawable.__res_0x7f0840c0);
        builder.title(R.string.__res_0x7f11b499);
        builder.desc(R.string.__res_0x7f11b49a);
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView dmtStatusView2 = this.f;
        DmtStatusView.Builder builderCreateDefaultBuilder2 = DmtStatusView.Builder.createDefaultBuilder(this);
        builderCreateDefaultBuilder2.setEmptyViewStatus(dmtDefaultStatusBuild);
        dmtStatusView2.setBuilder(builderCreateDefaultBuilder2);
        C851490XLs c851490XLs = new C851490XLs(this);
        this.n = c851490XLs;
        this.d.setAdapter(c851490XLs);
        this.d.setLayoutManager(new WrapLinearLayoutManager(this));
        if (this.u.booleanValue() && !TextUtils.isEmpty(this.x)) {
            this.e.setHintString(this.x);
        } else {
            this.e.setHintString(getString(R.string.__res_0x7f113941));
        }
        this.e.setMob(this.E);
        this.e.setSearchBarListener(new C851460XLp(this));
        final NearbyPageType nearbyPageType = this.p;
        ?? r8 = new C2244551CmQ<C0G0L, InterfaceC998660bzB>(nearbyPageType) { // from class: X.0bzA
            public C976500bPR a;
            public final NearbyPageType b;

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                String imprId;
                super.onSuccess();
                if (this.a != null) {
                    NearbyCities nearbyCities = (NearbyCities) this.mModel.getData();
                    String str3 = "2";
                    String str4 = "";
                    if (nearbyCities == null) {
                        imprId = "";
                    } else {
                        if (nearbyCities.getLogPb() == null) {
                            imprId = "";
                        } else {
                            imprId = nearbyCities.getLogPb().getImprId();
                        }
                        List<NearbyCities.CityBean> all = nearbyCities.getAll();
                        if (all != null && !all.isEmpty()) {
                            str3 = ProfileManager.VERSION;
                        }
                    }
                    C976500bPR c976500bPR = this.a;
                    if (imprId != null) {
                        str4 = imprId;
                    }
                    c976500bPR.getClass();
                    c976500bPR.LJ(str4, str3, null, false, null);
                }
                ((InterfaceC998660bzB) this.mView).Kk1((NearbyCities) this.mModel.getData());
            }

            {
                this.b = nearbyPageType;
            }

            @Override // X.C2244551CmQ
            public final boolean sendRequest(Object... objArr) {
                boolean zSendRequest = super.sendRequest(objArr);
                if (zSendRequest) {
                    C976500bPR c976500bPR = new C976500bPR("nearby_select_city_request_monitor");
                    this.a = c976500bPR;
                    C994330bsC.LIZIZ(c976500bPR, this.b);
                }
                return zSendRequest;
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                C993780brJ c993780brJLIZIZ;
                super.onFailed(exc);
                C976500bPR c976500bPR = this.a;
                if (c976500bPR != null) {
                    if (exc == null) {
                        c993780brJLIZIZ = new C993780brJ("unknown_error", "");
                    } else {
                        c993780brJLIZIZ = C997770bxk.LIZIZ(exc);
                    }
                    c976500bPR.LJ("", "0", c993780brJLIZIZ, false, null);
                }
                ((InterfaceC998660bzB) this.mView).onFailed(exc);
            }
        };
        this.f8683m = r8;
        r8.bindModel(new C0G0L(this.D, this.p, this.o));
        LJJ(this);
        this.c.setVisibility(0);
        this.c.showLoading();
        sendRequest(new Object[0]);
        if (this.D == 0) {
            final C1008500cF3 c1008500cF36 = this.j;
            final DmtStatusView dmtStatusView3 = this.c;
            this.r = true;
            Task.callInBackground(new ACallableS410S0100000_23(this, 24)).continueWith(new Continuation() { // from class: X.0cF5
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    SelectNearbyActivity selectNearbyActivity = this.a;
                    C1008500cF3 c1008500cF37 = c1008500cF36;
                    DmtStatusView dmtStatusView4 = dmtStatusView3;
                    selectNearbyActivity.getClass();
                    if (task.isCompleted() && selectNearbyActivity.isViewValid()) {
                        NearbyCities nearbyCities = (NearbyCities) task.getResult();
                        if (nearbyCities != null && !CollectionUtils.isEmpty(nearbyCities.getAll())) {
                            if (selectNearbyActivity.k == null) {
                                selectNearbyActivity.k = nearbyCities;
                            }
                            if (selectNearbyActivity.s == null) {
                                selectNearbyActivity.s = selectNearbyActivity.Z3();
                            }
                            nearbyCities.setOld(selectNearbyActivity.s);
                            nearbyCities.setQuickAccessList(selectNearbyActivity.A);
                            selectNearbyActivity.Y3(selectNearbyActivity.k);
                            c1008500cF37.a = nearbyCities;
                            c1008500cF37.notifyDataSetChanged();
                            dmtStatusView4.reset();
                            dmtStatusView4.setVisibility(8);
                            selectNearbyActivity.h4(ProfileManager.VERSION, true);
                            return null;
                        }
                        selectNearbyActivity.r = false;
                        return null;
                    }
                    return null;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
        SelectCityMob selectCityMob = this.E;
        selectCityMob.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", selectCityMob.LIZ);
        if (Intrinsics.areEqual(selectCityMob.LIZ, "homepage_fresh")) {
            C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
            NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(selectCityMob.LIZIZ);
            if (nearbyMobCommonManagerLIZ != null) {
                eventMapBuilderNewBuilder.appendParam(nearbyMobCommonManagerLIZ.LIZJ());
            }
        }
        NearbyPageType nearbyPageType2 = selectCityMob.LIZIZ;
        if (nearbyPageType2 == NearbyPageType.TAB_GROUP_BUY) {
            eventMapBuilderNewBuilder.appendParam("life_extra_info", C987290bgq.LIZIZ(nearbyPageType2));
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("enter_homepage_fresh_city_change", mapBuilder);
    }

    public final void h4(String str, boolean z) {
        String str2;
        C1000890c2m c1000890c2m = this.f8684t;
        if (c1000890c2m != null) {
            NearbyMonitorParameterType nearbyMonitorParameterType = NearbyMonitorParameterType.CATEGORY;
            c1000890c2m.LIZJ("result", str, nearbyMonitorParameterType);
            C1000890c2m c1000890c2m2 = this.f8684t;
            String str3 = ProfileManager.VERSION;
            if (!z) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            c1000890c2m2.LIZJ("use_cache", str2, nearbyMonitorParameterType);
            C1000890c2m c1000890c2m3 = this.f8684t;
            if (CollectionUtils.isEmpty(this.s)) {
                str3 = "0";
            }
            c1000890c2m3.LIZJ("has_select_history", str3, nearbyMonitorParameterType);
            this.f8684t.report();
            this.f8684t = null;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static boolean c4(MotionEvent motionEvent, View view) {
        if (view == null) {
            return false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
        if (motionEvent.getRawX() <= r4[0] || motionEvent.getRawY() <= r4[1] || motionEvent.getRawX() >= r4[0] + view.getWidth() || motionEvent.getRawY() >= r4[1] + view.getHeight()) {
            return false;
        }
        return true;
    }

    public final void d4(NearbyCities.CityBean cityBean, boolean z, SelectCityMob.ClickPosition clickPosition) {
        BusinessChangeCityEvent businessChangeCityEvent;
        String name;
        BusinessChangeCityEvent businessChangeCityEvent2;
        String code;
        String name2;
        boolean z2;
        SelectCityMob selectCityMob = this.E;
        if (selectCityMob != null) {
            selectCityMob.LIZ(clickPosition);
        }
        if (!"leaderboard".equals(this.o) && !"open_city_panel_bridge".equals(this.o) && this.C.intValue() < 100) {
            C981520bXX.LIZLLL(cityBean, this.p);
            if (this.k.getCurrent() == null) {
                code = "";
            } else {
                code = this.k.getCurrent().getCode();
            }
            if (this.k.getCurrent() == null) {
                name2 = "";
            } else {
                name2 = this.k.getCurrent().getName();
            }
            NewNearbyUndertakeManager newNearbyUndertakeManager = NewNearbyUndertakeManager.getInstance(this.p);
            if (newNearbyUndertakeManager != null && newNearbyUndertakeManager.getUndertakeCityHandler() != null) {
                C979700bUb undertakeCityHandler = newNearbyUndertakeManager.getUndertakeCityHandler();
                undertakeCityHandler.getClass();
                undertakeCityHandler.LIZLLL = new JSONObject();
            }
            if (TextUtils.equals(cityBean.getCode(), code) && TextUtils.equals(cityBean.getName(), name2)) {
                z2 = true;
            } else {
                z2 = false;
            }
            NearbyPageType nearbyPageType = this.p;
            C995390btu c995390btu = new C995390btu(cityBean, z2, nearbyPageType, true);
            String strLJIIL = C1006140cBF.LJIIL(nearbyPageType);
            if (TextUtils.isEmpty(strLJIIL)) {
                strLJIIL = C1006140cBF.LIZLLL(this.p);
            }
            try {
                NearbyPageType nearbyPageType2 = this.p;
                C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
                C985030bdC.LIZ(nearbyPageType2).LJIIJJI();
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sel1.sel10", "oselci", "java/lang/NullPointerException", ProfileManager.VERSION);
            }
            if (TextUtils.equals(cityBean.getCode(), strLJIIL) && this.p != NearbyPageType.TAB_NEARBY) {
                c995390btu.LIZLLL = false;
            } else {
                c995390btu.LIZLLL = true;
            }
            c995390btu.LJ = z;
            EventBusWrapper.post(c995390btu);
            C2208721BPv.LJII(null, "nearby_change_city", "homepage_nearby", "change");
            HashMap map = new HashMap();
            if (cityBean.getName() != null && !cityBean.getName().equals("")) {
                map.put("tab_city", cityBean.getName());
                map.put("city_name", cityBean.getName());
            }
            if (cityBean.getCode() != null && !cityBean.getCode().equals("")) {
                map.put("nearby_city_code", cityBean.getCode());
            }
            C994330bsC.LJIIJ(this.p, "click_top_icon_city", map);
            String strLIZ = C994340bsD.LIZ();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("city_info", C16EO.LJI());
            eventMapBuilderNewBuilder.appendParam("click_method", "change");
            eventMapBuilderNewBuilder.appendParam("is_reshape", Boolean.FALSE);
            eventMapBuilderNewBuilder.appendParam("display", strLIZ);
            C1002310c54.LIZJ("homepage_fresh_click", eventMapBuilderNewBuilder.builder());
            finish();
            return;
        }
        if (this.D == 0) {
            Intent intent = new Intent();
            intent.putExtra("city_code", cityBean.getCode());
            if (this.u.booleanValue() && this.y.booleanValue() && z) {
                intent.putExtra("city_name", cityBean.getCityName());
                businessChangeCityEvent2 = new BusinessChangeCityEvent(cityBean.getCityName(), cityBean.getCode(), null, null, cityBean.districtType);
            } else {
                intent.putExtra("city_name", cityBean.getName());
                if (z) {
                    name = cityBean.getCityName();
                } else if (this.y.booleanValue()) {
                    name = cityBean.getName();
                } else {
                    name = cityBean.l2Name;
                }
                businessChangeCityEvent2 = new BusinessChangeCityEvent(name, cityBean.getCode(), cityBean.getName(), cityBean.getDistrictCode(), cityBean.districtType);
            }
            EventBusWrapper.post(businessChangeCityEvent2);
            setResult(-1, intent);
            finish();
            return;
        }
        Intent intent2 = new Intent();
        if (z) {
            intent2.putExtra("city_code", cityBean.getCode());
            intent2.putExtra("city_name", cityBean.getCityName());
            intent2.putExtra("l3_city_code", cityBean.getDistrictCode());
            intent2.putExtra("l3_city_name", cityBean.getName());
            intent2.putExtra("l3_city_type", cityBean.districtType);
            businessChangeCityEvent = new BusinessChangeCityEvent(cityBean.getCityName(), cityBean.getCode(), cityBean.getName(), cityBean.getDistrictCode(), cityBean.districtType);
        } else if (cityBean.isL3) {
            intent2.putExtra("city_code", cityBean.getCode());
            intent2.putExtra("city_name", cityBean.l2Name);
            intent2.putExtra("l3_city_code", cityBean.getDistrictCode());
            intent2.putExtra("l3_city_name", cityBean.getName());
            intent2.putExtra("l3_city_type", cityBean.districtType);
            businessChangeCityEvent = new BusinessChangeCityEvent(cityBean.l2Name, cityBean.getCode(), cityBean.getName(), cityBean.getDistrictCode(), cityBean.districtType);
        } else {
            intent2.putExtra("city_code", cityBean.getCode());
            intent2.putExtra("city_name", cityBean.getName());
            intent2.putExtra("l3_city_type", cityBean.districtType);
            businessChangeCityEvent = new BusinessChangeCityEvent(cityBean.getName(), cityBean.getCode(), null, null, cityBean.districtType);
        }
        EventBusWrapper.post(businessChangeCityEvent);
        setResult(-1, intent2);
        finish();
    }
}
