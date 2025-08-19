package com.ss.android.ugc.aweme.face2face;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1377280lpr;
import X.C1378620ls1;
import X.C1381380lwT;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.face2face.bean.GroupTaskInfo;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes24.dex */
public class Face2FacePermissionActivity extends AmeActivity {
    public static final /* synthetic */ int e = 0;
    public GroupTaskInfo a;
    public String b;
    public boolean c;
    public HashMap<String, String> d;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void X3() {
        if (!this.b.equals("im_create_group") && !this.b.equals("im_create_group_callback") && !this.c) {
            C1378620ls1.LIZ(getIntent().getIntExtra("FACE_TO_FACE_ENTRANCE_INTENT_KEY", 65280), this, this.b);
            finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fac1.Face2FacePermissionActivity", "com_ss_android_ugc_aweme_face2face_Face2FacePermissionActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fac1.Face2FacePermissionActivity", "com_ss_android_ugc_aweme_face2face_Face2FacePermissionActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (!C1381380lwT.LIZ()) {
            finish();
        }
        super.onCreate(bundle);
        this.b = getIntent().getStringExtra("enter_from");
        getIntent().getStringExtra("face_to_face_enter_from_log");
        getIntent().getStringExtra("face_to_face_enter_method_log");
        this.c = getIntent().getBooleanExtra("force_group_create", false);
        this.d = (HashMap) getIntent().getSerializableExtra("ext_mob_params");
        getIntent().getSerializableExtra("ext_params");
        EnterF2fParams enterF2fParams = (EnterF2fParams) getIntent().getSerializableExtra("enter_f2f_params");
        if (enterF2fParams != null) {
            EnterF2fParams.Companion.getClass();
            enterF2fParams.setCallback(EnterF2fParams.enterF2fCallback);
            EnterF2fParams.enterF2fCallback = null;
        }
        Intent intent = getIntent();
        if (intent != null) {
            int intExtra = getIntent().getIntExtra("enter_type", -1);
            C1377280lpr c1377280lpr = GroupTaskInfo.Companion;
            Integer numValueOf = Integer.valueOf(intExtra);
            c1377280lpr.getClass();
            int i = GroupTaskInfo.GROUP_TASK_TYPE;
            if (numValueOf != null && numValueOf.intValue() == i) {
                this.b = "im_create_group";
                GroupTaskInfo groupTaskInfo = new GroupTaskInfo();
                this.a = groupTaskInfo;
                groupTaskInfo.setEnterType(Integer.valueOf(intExtra));
                this.a.setTaskId(intent.getStringExtra("task_id"));
                this.a.setActivityId(intent.getStringExtra("activity_id"));
                this.a.setEnterFrom(intent.getStringExtra("enter_from"));
                this.a.setTaskToken(intent.getStringExtra("task_token"));
                this.a.setExtMobParams(this.d);
            }
        }
        if (TextUtils.isEmpty(this.b)) {
            this.b = getIntent().getStringExtra("enterFrom");
        }
        if (this.b == null) {
            this.b = "";
        }
        if (!AccountProxyService.userService().isLogin()) {
            String stringExtra = getIntent().getStringExtra("login_method");
            String str = "face_to_face";
            if (TextUtils.isEmpty(stringExtra)) {
                stringExtra = "face_to_face";
            }
            AccountProxyService.OnLoginCallback onLoginCallback = new AccountProxyService.OnLoginCallback() { // from class: X.0lzF
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.X3();
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle2) {
                    this.a.finish();
                }
            };
            if (!TextUtils.isEmpty(this.b)) {
                str = this.b;
            }
            AccountProxyService.showLogin(this, str, stringExtra, null, onLoginCallback);
            return;
        }
        X3();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        AwemePermissionUtils.onRequestPermissionsResult(this, i, strArr, iArr);
        if (!HeliosOptimize.shouldSkip(102611, this)) {
            Object[] objArr = {Integer.valueOf(i), strArr, iArr};
            if (!HeliosOptimize.shouldSkip(102611, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
                extraInfo.setHashTokenValue(-1545722326);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102611, "com/ss/android/ugc/aweme/base/AmeActivity", "onRequestPermissionsResult", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }
}
