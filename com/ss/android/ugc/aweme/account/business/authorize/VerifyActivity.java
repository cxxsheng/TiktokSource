package com.ss.android.ugc.aweme.account.business.authorize;

import X.C0VG3;
import X.C0VG7;
import X.C0VGB;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C800460VLl;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes13.dex */
public final class VerifyActivity extends BaseAccountFlowActivity {
    public Map<Integer, View> g = new LinkedHashMap();
    public Integer h = -1;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void k4(Bundle bundle) {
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

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.aut7.VerifyActivity", "com_ss_android_ugc_aweme_account_business_authorize_VerifyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.aut7.VerifyActivity", "com_ss_android_ugc_aweme_account_business_authorize_VerifyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.g).get(Integer.valueOf(R.id.hkp));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.hkp);
            if (viewFindViewById != null) {
                this.g.put(Integer.valueOf(R.id.hkp), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = VerifyActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.h = Integer.valueOf(getIntent().getIntExtra("req_code", -1));
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        j4(extras);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void j4(Bundle bundle) {
        String string;
        String bindPhone;
        _$_findCachedViewById(R.id.hkp).setVisibility(0);
        int intExtra = getIntent().getIntExtra("verify_type", 1024);
        if (bundle != null) {
            string = bundle.getString("AUTHORIZE_OK_OPEN_ID");
        } else {
            string = null;
        }
        if (intExtra != 1024) {
            if (intExtra != 2048) {
                if (intExtra != 3072) {
                    if (intExtra == 4096) {
                        C0VG3 c0vg3LIZ = C0VGB.LIZ(7, string, getIntent().getStringExtra("phone"), getIntent().getStringExtra("shark_ticket"));
                        Bundle arguments = c0vg3LIZ.getArguments();
                        if (arguments == null) {
                            arguments = new Bundle();
                        }
                        q4(c0vg3LIZ, arguments);
                        return;
                    }
                    return;
                }
                String stringExtra = getIntent().getStringExtra("shark_ticket");
                Bundle bundle2 = new Bundle();
                bundle2.putString("shark_ticket", stringExtra);
                bundle2.putString("uid", string);
                C0VG7 c0vg7 = new C0VG7();
                c0vg7.setArguments(bundle2);
                Bundle arguments2 = c0vg7.getArguments();
                if (arguments2 == null) {
                    arguments2 = new Bundle();
                }
                q4(c0vg7, arguments2);
                return;
            }
            User userLIZJ = C800460VLl.LIZJ();
            if (userLIZJ == null) {
                bindPhone = "";
            } else {
                bindPhone = userLIZJ.getBindPhone();
            }
            C0VG3 c0vg3LIZ2 = C0VGB.LIZ(6, string, bindPhone, "");
            Bundle arguments3 = c0vg3LIZ2.getArguments();
            if (arguments3 == null) {
                arguments3 = new Bundle();
            }
            q4(c0vg3LIZ2, arguments3);
            return;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putString("shark_ticket", "");
        bundle3.putString("uid", string);
        C0VG7 c0vg72 = new C0VG7();
        c0vg72.setArguments(bundle3);
        Bundle arguments4 = c0vg72.getArguments();
        if (arguments4 == null) {
            arguments4 = new Bundle();
        }
        q4(c0vg72, arguments4);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), VerifyActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
