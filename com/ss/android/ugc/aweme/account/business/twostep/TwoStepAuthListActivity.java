package com.ss.android.ugc.aweme.account.business.twostep;

import X.AbstractC800750VMo;
import X.C0VO4;
import X.C0VO8;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C793650Uy0;
import X.C800770VMq;
import X.C800840VMx;
import X.C800850VMy;
import X.C800860VMz;
import X.InterfaceC800920VNf;
import Y.ACallableS406S0100000_19;
import Y.AContinuationS668S0100000_19;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.twostep.bean.TwoStepAuthWayType;
import com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthFragment;
import com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthListFragment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class TwoStepAuthListActivity extends BaseAccountFlowActivity implements InterfaceC800920VNf {
    public boolean o;
    public Map<Integer, View> g = new LinkedHashMap();
    public final List<AbstractC800750VMo> h = new LinkedList();
    public final Map<String, AbstractC800750VMo> i = new HashMap();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 353));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 351));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 352));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8445m = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(262));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 350));
    public String p = "";

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void k4(Bundle bundle) {
    }

    public final String t4() {
        return (String) this.j.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.InterfaceC800920VNf
    public final void onTerminate() {
        Task.delay(200L).continueWith(new AContinuationS668S0100000_19(this, 13));
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        BaseAccountFlowFragment baseAccountFlowFragmentD4 = d4();
        if (baseAccountFlowFragmentD4 != null && baseAccountFlowFragmentD4.onBackPressed()) {
            return;
        }
        if (getSupportFragmentManager().getBackStackEntryCount() == 1) {
            this.o = true;
            finish();
        } else {
            o4(false, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (this.o) {
            C0VO8.LIZ().LIZIZ(new C0VO4((String) null, (String) null, (Integer) 0, "User left TwoStepAuthActivity before completing auth process", (String) null, 48));
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.tw.two2", "com_ss_android_ugc_aweme_account_business_twostep_TwoStepAuthListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.tw.two2", "com_ss_android_ugc_aweme_account_business_twostep_TwoStepAuthListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewFindViewById = this.g.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.g.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void j4(Bundle bundle) {
        String string;
        String string2;
        String str = "";
        if (bundle == null || (string = bundle.getString("auth_way_type")) == null) {
            string = "";
        }
        TwoStepAuthWayType.Companion.getClass();
        TwoStepAuthWayType twoStepAuthWayType = TwoStepAuthWayType.MAP.get(string);
        if (twoStepAuthWayType == null) {
            twoStepAuthWayType = TwoStepAuthWayType.NONE;
        }
        if (bundle != null && (string2 = bundle.getString("auth_way_raw_response")) != null) {
            str = string2;
        }
        v4(twoStepAuthWayType, str);
    }

    @Override // X.InterfaceC800920VNf
    public final void onSuccess(String str) throws JSONException {
        String stringExtra;
        TwoStepAuthWayType twoStepAuthWayType;
        String str2;
        AbstractC800750VMo value = ((C800850VMy) ViewModelProviders.of(this).get(C800850VMy.class)).a.getValue();
        if (value != null && (twoStepAuthWayType = value.LIZ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("二次验证成功 with ");
            sb.append(twoStepAuthWayType);
            AccountLog.LIZJ("TwoStepAuthListActivity", StringBuilderCache.release(sb));
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("result", "success");
            c793650Uy0.LJFF("verify_method", twoStepAuthWayType.getValue());
            c793650Uy0.LJFF(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, t4());
            c793650Uy0.LJFF("params_for_special", "uc_login");
            c793650Uy0.LJFF("platform", (String) this.l.getValue());
            if (((Boolean) this.k.getValue()).booleanValue()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            c793650Uy0.LJFF("is_optional_verify", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("verify_account_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthListActivity", "com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthListActivity", "onSuccess", "(Ljava/lang/String;)V", "0");
            C800840VMx.LIZ(0, t4(), twoStepAuthWayType.getValue(), "", true);
        }
        Intent intent = getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("profile_key");
        } else {
            stringExtra = null;
        }
        C0VO8.LIZ().LIZIZ(new C0VO4(str, stringExtra, (Integer) 0, (String) null, this.p, 32));
        finish();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        AbstractC800750VMo abstractC800750VMo;
        String stringExtra;
        Bundle bundle2;
        String stringExtra2;
        String name = TwoStepAuthListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        _$_findCachedViewById(R.id.root_view).setBackgroundColor(((Number) this.n.getValue()).intValue());
        getWindow().setStatusBarColor(((Number) this.n.getValue()).intValue());
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("auth_ways_data")) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            String stringExtra3 = getIntent().getStringExtra("auth_ways_data");
            try {
                JSONArray jSONArray = new JSONArray(stringExtra3);
                Intent intent2 = getIntent();
                if (intent2 == null || (stringExtra2 = intent2.getStringExtra("verify_ticket")) == null) {
                    stringExtra2 = "";
                }
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    C800860VMz c800860VMz = TwoStepAuthWayType.Companion;
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "verify_way");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    c800860VMz.getClass();
                    TwoStepAuthWayType twoStepAuthWayType = TwoStepAuthWayType.MAP.get(string);
                    if (twoStepAuthWayType == null) {
                        twoStepAuthWayType = TwoStepAuthWayType.NONE;
                    }
                    Intrinsics.checkNotNull(jSONObject);
                    AbstractC800750VMo abstractC800750VMoLIZ = C800770VMq.LIZ(twoStepAuthWayType, jSONObject, stringExtra2);
                    TwoStepAuthWayType twoStepAuthWayType2 = abstractC800750VMoLIZ.LIZ;
                    if (twoStepAuthWayType2 == TwoStepAuthWayType.UP_SMS_VERIFY || twoStepAuthWayType2 == TwoStepAuthWayType.DOWN_SMS_VERIFY) {
                        getIntent().putExtra("mobile", abstractC800750VMoLIZ.LIZLLL(this));
                    }
                    ((LinkedList) this.h).add(abstractC800750VMoLIZ);
                    ((HashMap) this.i).put(abstractC800750VMoLIZ.LIZ.getValue(), abstractC800750VMoLIZ);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("auth ways content(");
                sb.append(stringExtra3);
                sb.append(')');
                AccountLog.LIZJ("TwoStepAuthListActivity", StringBuilderCache.release(sb));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tw.two2", "com_ss_android_ugc_aweme_account_business_twostep_TwoStepAuthListActivity__onCreate$___twin___", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            }
        }
        Task.callInBackground(new ACallableS406S0100000_19(this, 6));
        Intent intent3 = getIntent();
        if (intent3 != null && intent3.getBooleanExtra("need_show_as_list", false)) {
            AccountLog.LIZJ("TwoStepAuthListActivity", "show in auth list");
            Intent intent4 = getIntent();
            if (intent4 == null || (bundle2 = intent4.getExtras()) == null) {
                bundle2 = new Bundle();
            }
            TwoStepAuthListFragment twoStepAuthListFragment = new TwoStepAuthListFragment();
            twoStepAuthListFragment.N = this;
            List<AbstractC800750VMo> list = this.h;
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            twoStepAuthListFragment.M = list;
            bundle2.putString("source_url_path", t4());
            bundle2.putString("platform", (String) this.l.getValue());
            W3(twoStepAuthListFragment, bundle2);
        } else if (((LinkedList) this.h).size() > 0 && (abstractC800750VMo = (AbstractC800750VMo) ((LinkedList) this.h).get(0)) != null) {
            v4(abstractC800750VMo.LIZ, abstractC800750VMo.LIZIZ());
        } else {
            AccountLog.LIZJ("TwoStepAuthListActivity", "auth way null");
            finish();
        }
        Intent intent5 = getIntent();
        if (intent5 != null && (stringExtra = intent5.getStringExtra("verify_ticket")) != null) {
            str = stringExtra;
        }
        this.p = str;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TwoStepAuthListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.InterfaceC800920VNf
    public final void onError(Integer num, String str) throws JSONException {
        TwoStepAuthWayType twoStepAuthWayType;
        String str2;
        int iIntValue;
        AbstractC800750VMo value = ((C800850VMy) ViewModelProviders.of(this).get(C800850VMy.class)).a.getValue();
        if (value != null && (twoStepAuthWayType = value.LIZ) != null) {
            AccountLog.LIZJ("TwoStepAuthListActivity", "二次验证失败 with " + twoStepAuthWayType);
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("result", "fail");
            c793650Uy0.LJFF("verify_method", twoStepAuthWayType.getValue());
            c793650Uy0.LJFF(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, t4());
            c793650Uy0.LJFF("params_for_special", "uc_login");
            c793650Uy0.LJFF("platform", (String) this.l.getValue());
            if (((Boolean) this.k.getValue()).booleanValue()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            c793650Uy0.LJFF("is_optional_verify", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("verify_account_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthListActivity", "com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthListActivity", "onError", "(Ljava/lang/Integer;Ljava/lang/String;)V", "0");
            String strT4 = t4();
            String value2 = twoStepAuthWayType.getValue();
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            if (str == null) {
                str = "";
            }
            C800840VMx.LIZ(iIntValue, strT4, value2, str, false);
        }
    }

    public final void v4(TwoStepAuthWayType twoStepAuthWayType, String str) {
        Bundle bundle;
        int iLJ;
        Intent intent = getIntent();
        if (intent == null || (bundle = intent.getExtras()) == null) {
            bundle = new Bundle();
        }
        AbstractC800750VMo abstractC800750VMo = (AbstractC800750VMo) ((HashMap) this.i).get(twoStepAuthWayType.getValue());
        ((C800850VMy) ViewModelProviders.of(this).get(C800850VMy.class)).a.postValue(abstractC800750VMo);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show in auth ");
        sb.append(twoStepAuthWayType);
        sb.append(" with data(");
        sb.append(str);
        sb.append(')');
        AccountLog.LIZJ("TwoStepAuthListActivity", StringBuilderCache.release(sb));
        TwoStepAuthFragment twoStepAuthFragment = new TwoStepAuthFragment();
        twoStepAuthFragment.P = this;
        if (abstractC800750VMo != null) {
            iLJ = abstractC800750VMo.LJ();
        } else {
            iLJ = -1;
        }
        bundle.putInt("auth_type", iLJ);
        bundle.putString("auth_data", str);
        bundle.putString("source_url_path", t4());
        bundle.putString("platform", (String) this.l.getValue());
        bundle.putString("auth_way", twoStepAuthWayType.getValue());
        W3(twoStepAuthFragment, bundle);
    }
}
