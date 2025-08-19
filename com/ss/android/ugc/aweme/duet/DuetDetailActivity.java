package com.ss.android.ugc.aweme.duet;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1331260kdd;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.DuetMobEventConfig;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes5.dex */
public final class DuetDetailActivity extends AmeSSActivity {
    public String a;
    public String b;
    public String c;
    public String d;
    public Integer e = 0;
    public String f;
    public String g;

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
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.due.DuetDetailActivity", "com_ss_android_ugc_aweme_duet_DuetDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.due.DuetDetailActivity", "com_ss_android_ugc_aweme_duet_DuetDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        Integer numValueOf;
        String stringExtra5;
        String stringExtra6;
        String stringExtra7;
        String stringExtra8;
        String stringExtra9;
        String stringExtra10;
        Object objValueOf;
        Integer intOrNull;
        String name = DuetDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2178);
        Intent intent = getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("aweme_id");
        } else {
            stringExtra = null;
        }
        this.a = stringExtra;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            stringExtra2 = intent2.getStringExtra("origin_aweme_id");
        } else {
            stringExtra2 = null;
        }
        this.b = stringExtra2;
        Intent intent3 = getIntent();
        if (intent3 != null) {
            stringExtra3 = intent3.getStringExtra("previous_page");
        } else {
            stringExtra3 = null;
        }
        this.c = stringExtra3;
        Intent intent4 = getIntent();
        if (intent4 != null) {
            stringExtra4 = intent4.getStringExtra("enter_method");
        } else {
            stringExtra4 = null;
        }
        this.d = stringExtra4;
        Intent intent5 = getIntent();
        if (intent5 != null) {
            numValueOf = Integer.valueOf(intent5.getIntExtra("duration", 0));
        } else {
            numValueOf = null;
        }
        this.e = numValueOf;
        Intent intent6 = getIntent();
        if (intent6 != null) {
            stringExtra5 = intent6.getStringExtra("origin_duet_resource_uri");
        } else {
            stringExtra5 = null;
        }
        this.f = stringExtra5;
        Intent intent7 = getIntent();
        if (intent7 != null) {
            stringExtra6 = intent7.getStringExtra("duet_entr_type");
        } else {
            stringExtra6 = null;
        }
        this.g = stringExtra6;
        Intent intent8 = getIntent();
        if (intent8 != null) {
            stringExtra7 = intent8.getStringExtra("duet_group_id");
        } else {
            stringExtra7 = null;
        }
        Intent intent9 = getIntent();
        if (intent9 != null) {
            stringExtra8 = intent9.getStringExtra("duet_original_group_id");
        } else {
            stringExtra8 = null;
        }
        Intent intent10 = getIntent();
        if (intent10 != null) {
            stringExtra9 = intent10.getStringExtra("anchor_id_real");
        } else {
            stringExtra9 = null;
        }
        Intent intent11 = getIntent();
        if (intent11 != null) {
            stringExtra10 = intent11.getStringExtra("anchor_type_real");
        } else {
            stringExtra10 = null;
        }
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("tag_duet_fragment");
        if (fragmentFindFragmentByTag == null) {
            int i = C1331260kdd.j;
            String str = this.a;
            String str2 = this.b;
            Integer num = this.e;
            String str3 = this.c;
            String str4 = this.d;
            String str5 = this.f;
            String str6 = this.g;
            if (stringExtra10 != null) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(stringExtra10);
            } else {
                intOrNull = null;
            }
            DuetDetailArguments duetDetailArguments = new DuetDetailArguments(str, str2, stringExtra8, stringExtra7, num, str3, str4, str5, str6, intOrNull, stringExtra9);
            fragmentFindFragmentByTag = new C1331260kdd();
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable("argument_duet_page", duetDetailArguments);
            fragmentFindFragmentByTag.setArguments(bundle2);
        }
        if (!fragmentFindFragmentByTag.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.container, fragmentFindFragmentByTag, "tag_duet_fragment");
            fragmentTransactionBeginTransaction.commit();
        }
        String str7 = this.d;
        String str8 = this.c;
        String str9 = this.a;
        String str10 = this.b;
        String str11 = this.g;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_half_screen", "0");
        if (str11 == null) {
            objValueOf = null;
        } else {
            try {
                objValueOf = Integer.valueOf(Integer.parseInt(str11));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.due.due5", "menfuduepag", "java/lang/Throwable", ProfileManager.VERSION);
                objValueOf = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objValueOf);
            }
        }
        Result.m1866constructorimpl(objValueOf);
        if (Result.m1872isFailureimpl(objValueOf)) {
            objValueOf = null;
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).duetAndDuetSingService().mobEvent(new DuetMobEventConfig("enter_duet_detail", str10, str9, 0, str7, str8, null, null, null, null, "duet", linkedHashMap, (Integer) objValueOf));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DuetDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
