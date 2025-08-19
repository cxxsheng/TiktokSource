package com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C20229213yp;
import X.C20229713yu;
import X.C20230413z1;
import X.C20230613z3;
import X.C20230713z4;
import X.C20231413zB;
import X.C564290Lxw;
import X.InterfaceC20230013yx;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS77S0100000_40;
import Y.ARunnableS153S0200000_16;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.keva.KevaBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniapp_api.model.MpUser;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity.SearchPageActivity;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.UserService_extension;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public class SearchPageActivity extends AmeSSActivity {
    public static final /* synthetic */ int p = 0;
    public ImmersionBar a;
    public DmtTextView b;
    public EditText c;
    public ImageView d;
    public C20229213yp e;
    public C20230413z1 f;
    public View g;
    public LinearLayout h;
    public int i = 1;
    public int j = 1;
    public String k = "";
    public Boolean l = Boolean.FALSE;

    /* renamed from: m, reason: collision with root package name */
    public String f11249m = "";
    public HomePageLandingParam n = null;
    public String o = "";

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.__res_0x7f010015, R.anim.__res_0x7f010017);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar immersionBar = this.a;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        C20229713yu.LJI.LJ = null;
    }

    public final void Y3() {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.hide(this.f);
        fragmentTransactionBeginTransaction.show(this.e);
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        C20231413zB.LJIIL(this.j, "search_result");
    }

    public final void Z3() {
        if (getCurrentFocus() == null) {
            return;
        }
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.lan1.sec7.act.sea105", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_second_page_activity_SearchPageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.lan1.sec7.act.sea105", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_second_page_activity_SearchPageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        this.a = immersionBarWith;
        immersionBarWith.init();
    }

    public final void X3() {
        Editable text = this.c.getText();
        CharSequence hint = this.c.getHint();
        if (!TextUtils.isEmpty(text)) {
            Y3();
            C20229713yu c20229713yu = C20229713yu.LJI;
            c20229713yu.LIZ(text.toString());
            Z3();
            if (!text.toString().trim().isEmpty()) {
                c20229713yu.LIZIZ(text.toString());
                InterfaceC20230013yx interfaceC20230013yx = c20229713yu.LJFF;
                if (interfaceC20230013yx != null) {
                    ((C20230613z3) interfaceC20230013yx).LIZ.uV();
                    return;
                }
                return;
            }
            return;
        }
        if (!this.l.booleanValue() || TextUtils.isEmpty(hint)) {
            return;
        }
        this.c.setText(hint);
        this.c.setSelection(hint.length());
        Y3();
        C20229713yu c20229713yu2 = C20229713yu.LJI;
        c20229713yu2.LIZ(hint.toString());
        Z3();
        c20229713yu2.LIZIZ(hint.toString());
        InterfaceC20230013yx interfaceC20230013yx2 = c20229713yu2.LJFF;
        if (interfaceC20230013yx2 == null) {
            return;
        }
        ((C20230613z3) interfaceC20230013yx2).LIZ.uV();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        User curUser;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d015e);
        this.i = getIntent().getIntExtra("search_range", 1);
        this.j = getIntent().getIntExtra("enter_from", 1);
        String stringExtra = getIntent().getStringExtra("log_extra");
        if (stringExtra != null) {
            this.k = stringExtra;
        }
        try {
            this.n = (HomePageLandingParam) getIntent().getSerializableExtra("homepage_param_dict");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.sec7.act.sea105", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_second_page_activity_SearchPageActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject = new JSONObject(getIntent().getStringExtra("homepage_param_dict"));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.lan1.sec7.act.sea105", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_second_page_activity_SearchPageActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            }
            HomePageLandingParam homePageLandingParam = new HomePageLandingParam();
            this.n = homePageLandingParam;
            homePageLandingParam.setHomepageEnterFrom(jSONObject.optString("homepage_enter_from", ""));
            this.n.setHomepageEnterMethod(jSONObject.optString("homepage_enter_method", ""));
            this.n.setHomepageEntranceStatus(jSONObject.optString("homepage_entrance_status", ""));
            this.n.setHomepageGroupId(jSONObject.optString("homepage_group_id", ""));
            this.n.setHomepageBizId(jSONObject.optString("homepage_biz_id", ""));
            this.n.setHomepageComponentId(jSONObject.optString("homepage_component_id", ""));
            this.n.setHomepageRightRecommend(jSONObject.optString("sidebar_card_recommend", ""));
        }
        this.l = Boolean.valueOf(getIntent().getBooleanExtra("is_v2", false));
        String stringExtra2 = getIntent().getStringExtra("hint");
        if (stringExtra2 != null) {
            this.f11249m = stringExtra2;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2 = new JSONObject(getIntent().getStringExtra("landing_page_extra"));
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.min.lan1.sec7.act.sea105", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_second_page_activity_SearchPageActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
        }
        String strOptString = jSONObject2.optString("sub_source", "");
        this.o = strOptString;
        if (!strOptString.equals("")) {
            C20231413zB.LJIIIIZZ(this.o, null);
        }
        C20229713yu c20229713yu = C20229713yu.LJI;
        KevaBuilder.getInstance().setContext(getApplicationContext());
        c20229713yu.LIZ = Keva.getRepo("landing_page_miniapp_search_history");
        try {
            curUser = UserService_extension.getCurUser(AccountProxyService.userService(), new OfgAppIdToken(ClientKey.MicroApp, ""));
        } catch (OfgException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.min.lan1.sec7.mo.sea407", "inke", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UserService#getCurUser occurred ofg exception! err=");
            sb.append(e4);
            BdpLogger.i("SearchTextModel", StringBuilderCache.release(sb));
            curUser = null;
        }
        MpUser mpUser = new MpUser();
        mpUser.getMpUserFromUser(curUser);
        c20229713yu.LIZJ = mpUser.userId;
        this.h = (LinearLayout) findViewById(R.id.q_p_res_0x7f0a7294);
        if (this.l.booleanValue()) {
            this.h.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061384));
        }
        View viewFindViewById = findViewById(R.id.status_bar);
        this.g = viewFindViewById;
        viewFindViewById.getLayoutParams().height = StatusBarUtil.getStatusBarHeight();
        this.b = (DmtTextView) findViewById(R.id._1s__res_0x7f0ab4ca);
        if (this.l.booleanValue()) {
            this.b.setText("搜索");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS77S0100000_40(this, 10));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS77S0100000_40(this, 11));
        }
        DmtTextView dmtTextView = this.b;
        if (!Intrinsics.areEqual((Object) null, Boolean.FALSE) && dmtTextView != null) {
            ViewCompat.setAccessibilityDelegate(dmtTextView, new C564290Lxw(null, Button.class.getName()));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.bj8), new ACListenerS77S0100000_40(this, 12));
        this.c = (EditText) findViewById(R.id.w8e);
        if (this.l.booleanValue()) {
            this.c.setHint(this.f11249m);
        }
        this.c.setImeOptions(3);
        this.c.setInputType(1);
        this.c.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.13z6
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                SearchPageActivity searchPageActivity = this.a;
                searchPageActivity.getClass();
                if (i == 3 || i == 4) {
                    searchPageActivity.X3();
                    return false;
                }
                return false;
            }
        });
        this.c.addTextChangedListener(new TextWatcher() { // from class: X.13z5
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                if (editable.toString().isEmpty()) {
                    ImageView imageView = this.a.d;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    SearchPageActivity searchPageActivity = this.a;
                    FragmentTransaction fragmentTransactionBeginTransaction = searchPageActivity.getSupportFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.hide(searchPageActivity.e);
                    fragmentTransactionBeginTransaction.show(searchPageActivity.f);
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                    C20231413zB.LJIIL(searchPageActivity.j, "search_active");
                    return;
                }
                ImageView imageView2 = this.a.d;
                if (imageView2 == null) {
                    return;
                }
                imageView2.setVisibility(0);
            }
        });
        EditText editText = this.c;
        if (editText != null) {
            TimonTransmit.android_view_View_post(editText, new ARunnableS153S0200000_16(this, editText, 8));
        }
        C20229713yu.LJI.LJ = new C20230713z4(this);
        ImageView imageView = (ImageView) findViewById(R.id.w6s);
        this.d = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS53S0100000_16(this, 157));
        this.e = new C20229213yp();
        this.f = new C20230413z1();
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("search_range", this.i);
        bundle2.putInt("enter_from", this.j);
        bundle2.putString("log_extra", this.k);
        bundle2.putSerializable("homepage_param_dict", this.n);
        bundle2.putBoolean("is_v2", this.l.booleanValue());
        this.e.setArguments(bundle2);
        this.f.setArguments(bundle2);
        fragmentTransactionBeginTransaction.add(R.id.ocm, this.f);
        fragmentTransactionBeginTransaction.add(R.id.ocm, this.e);
        fragmentTransactionBeginTransaction.hide(this.e);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        C20231413zB.LJIIL(this.j, "search_active");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
