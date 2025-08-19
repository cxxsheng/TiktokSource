package com.ss.android.ugc.aweme.im.face2face.group;

import X.AnonymousClass1164;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1376750lp0;
import X.C1376790lp4;
import X.C1377280lpr;
import Y.ACListenerS553S0100000_29;
import android.content.DialogInterface;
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
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.face2face.bean.GroupTaskInfo;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import com.ss.android.ugc.aweme.im.face2face.group.setting.ABHlgF2fConfigExperiment2;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class Face2FacePermissionActivity extends AmeActivity {
    public static final /* synthetic */ int i = 0;
    public GroupTaskInfo a;
    public String b = "";
    public String c = "";
    public String d = "";
    public boolean e;
    public HashMap<String, String> f;
    public HashMap<String, String> g;
    public EnterF2fParams h;

    public final boolean Z3() {
        if (!Intrinsics.areEqual(this.b, "im_create_group") && !Intrinsics.areEqual(this.b, "im_create_group_callback") && !this.e) {
            return false;
        }
        return true;
    }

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

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.fac1.gr.Face2FacePermissionActivity", "com_ss_android_ugc_aweme_im_face2face_group_Face2FacePermissionActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.fac1.gr.Face2FacePermissionActivity", "com_ss_android_ugc_aweme_im_face2face_group_Face2FacePermissionActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3() {
        if (SimpleLocationHelper.Companion.isLocationPermissionsGranted()) {
            Y3(this.b);
            return;
        }
        int profilePopupLocationDrawable = ProfileServiceImpl.LIZ().getProfilePopupLocationDrawable();
        DmtDialog.Builder builder = new DmtDialog.Builder(this);
        builder.setIcon(profilePopupLocationDrawable);
        builder.setTitle(R.string.__res_0x7f112cad);
        builder.setMessage(R.string.__res_0x7f112cac);
        builder.setPositiveButton(R.string.__res_0x7f112ca9, new ACListenerS553S0100000_29(this, 1));
        builder.setNegativeButton(R.string.__res_0x7f112cab, new ACListenerS553S0100000_29(this, 2));
        builder.create().showDmtDialog().setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0lzH
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.finish();
            }
        });
        if (Z3()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("in_douyidou", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("location_auth_notification_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.face2face.group.tools.F2fLocationMob", "com.ss.android.ugc.aweme.im.face2face.group.tools.F2fLocationMob", "mobDouyinLocationDialogShow", "(ZLjava/lang/String;)V", "0");
    }

    public final void Y3(String str) {
        Object objCreateFailure;
        String str2;
        int intExtra = getIntent().getIntExtra("enter_type", -1);
        if (this.h == null) {
            this.h = new EnterF2fParams();
        }
        if (str != null) {
            EnterF2fParams enterF2fParams = this.h;
            Intrinsics.checkNotNull(enterF2fParams);
            enterF2fParams.setEnterFrom(str);
        }
        EnterF2fParams enterF2fParams2 = this.h;
        Intrinsics.checkNotNull(enterF2fParams2);
        enterF2fParams2.setEnterType(intExtra);
        EnterF2fParams enterF2fParams3 = this.h;
        Intrinsics.checkNotNull(enterF2fParams3);
        enterF2fParams3.setGroupTaskInfo(this.a);
        EnterF2fParams enterF2fParams4 = this.h;
        Intrinsics.checkNotNull(enterF2fParams4);
        enterF2fParams4.setExtMobParams(this.f);
        EnterF2fParams enterF2fParams5 = this.h;
        Intrinsics.checkNotNull(enterF2fParams5);
        enterF2fParams5.setExtParams(this.g);
        EnterF2fParams enterF2fParams6 = this.h;
        Intrinsics.checkNotNull(enterF2fParams6);
        Object obj = null;
        try {
            HashMap<String, String> map = this.g;
            if (map != null) {
                str2 = map.get("mango_2025_task_info");
            } else {
                str2 = null;
            }
            objCreateFailure = (PitayaTaskInfo) GsonUtil.fromJson(str2, PitayaTaskInfo.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.fac1.gr.Face2FacePermissionActivity", "goFace2FaceGroupCreateActivity", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        enterF2fParams6.setMango2025TaskInfo((PitayaTaskInfo) obj);
        if (this.c != null) {
            EnterF2fParams enterF2fParams7 = this.h;
            Intrinsics.checkNotNull(enterF2fParams7);
            enterF2fParams7.setEnterFromLog(this.c);
        }
        if (this.d != null) {
            EnterF2fParams enterF2fParams8 = this.h;
            Intrinsics.checkNotNull(enterF2fParams8);
            enterF2fParams8.setEnterMethodLog(this.d);
        }
        String stringExtra = getIntent().getStringExtra("f2f_type");
        if (!AccountProxyService.userService().isAccountAssistRegister(AccountProxyService.userService().getCurUserId()) && !TextUtils.isEmpty(stringExtra)) {
            RelationService.INSTANCE.f2fService().f2fService();
            if (C1376750lp0.LIZ.LIZJ()) {
                String stringExtra2 = getIntent().getStringExtra("task_id");
                getIntent().getStringExtra("source");
                EnterF2fParams.HlgParamsFor2023 hlgParamsFor2023 = new EnterF2fParams.HlgParamsFor2023();
                hlgParamsFor2023.setTaskId(stringExtra2);
                if (Intrinsics.areEqual(stringExtra, "text")) {
                    hlgParamsFor2023.setWordUiForHLG(true);
                } else if (Intrinsics.areEqual(stringExtra, "num")) {
                    hlgParamsFor2023.setNumberUiForHLG(true);
                }
                ABHlgF2fConfigExperiment2.LIZ(hlgParamsFor2023);
                EnterF2fParams enterF2fParams9 = this.h;
                Intrinsics.checkNotNull(enterF2fParams9);
                enterF2fParams9.setHlgParamsFor2023(hlgParamsFor2023);
            }
        }
        EnterF2fParams enterF2fParams10 = this.h;
        Intrinsics.checkNotNull(enterF2fParams10);
        C1376790lp4.LIZ(this, enterF2fParams10);
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = Face2FacePermissionActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (!AnonymousClass1164.LIZIZ.LJIILIIL()) {
            IMLog iMLog = IMLog.LIZ;
            finish();
        }
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("enter_from");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.b = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("face_to_face_enter_from_log");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.c = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("face_to_face_enter_method_log");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.d = stringExtra3;
        this.e = getIntent().getBooleanExtra("force_group_create", false);
        this.f = (HashMap) getIntent().getSerializableExtra("ext_mob_params");
        this.g = (HashMap) getIntent().getSerializableExtra("ext_params");
        EnterF2fParams enterF2fParams = (EnterF2fParams) getIntent().getSerializableExtra("enter_f2f_params");
        this.h = enterF2fParams;
        if (enterF2fParams != null) {
            Intrinsics.checkNotNull(enterF2fParams);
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
            int i2 = GroupTaskInfo.GROUP_TASK_TYPE;
            if (numValueOf != null && numValueOf.intValue() == i2) {
                this.b = "im_create_group";
                GroupTaskInfo groupTaskInfo = new GroupTaskInfo();
                this.a = groupTaskInfo;
                Intrinsics.checkNotNull(groupTaskInfo);
                groupTaskInfo.setEnterType(Integer.valueOf(intExtra));
                GroupTaskInfo groupTaskInfo2 = this.a;
                Intrinsics.checkNotNull(groupTaskInfo2);
                groupTaskInfo2.setTaskId(intent.getStringExtra("task_id"));
                GroupTaskInfo groupTaskInfo3 = this.a;
                Intrinsics.checkNotNull(groupTaskInfo3);
                groupTaskInfo3.setActivityId(intent.getStringExtra("activity_id"));
                GroupTaskInfo groupTaskInfo4 = this.a;
                Intrinsics.checkNotNull(groupTaskInfo4);
                groupTaskInfo4.setEnterFrom(intent.getStringExtra("enter_from"));
                GroupTaskInfo groupTaskInfo5 = this.a;
                Intrinsics.checkNotNull(groupTaskInfo5);
                groupTaskInfo5.setTaskToken(intent.getStringExtra("task_token"));
                GroupTaskInfo groupTaskInfo6 = this.a;
                Intrinsics.checkNotNull(groupTaskInfo6);
                groupTaskInfo6.setExtMobParams(this.f);
            }
        }
        if (TextUtils.isEmpty(this.b)) {
            String stringExtra4 = getIntent().getStringExtra("enterFrom");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            this.b = stringExtra4;
        }
        if (this.b == null) {
            this.b = "";
        }
        if (!AccountProxyService.userService().isLogin()) {
            String stringExtra5 = getIntent().getStringExtra("login_method");
            String str2 = "face_to_face";
            if (TextUtils.isEmpty(stringExtra5)) {
                stringExtra5 = "face_to_face";
            }
            AccountProxyService.OnLoginCallback onLoginCallback = new AccountProxyService.OnLoginCallback() { // from class: X.0lzG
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
                str2 = this.b;
            }
            if (stringExtra5 != null) {
                str = stringExtra5;
            }
            AccountProxyService.showLogin(this, str2, str, null, onLoginCallback);
            return;
        }
        X3();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), Face2FacePermissionActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public final void onRequestPermissionsResult(int i2, String[] permissions, int[] grantResults) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        AwemePermissionUtils.onRequestPermissionsResult(this, i2, permissions, grantResults);
        if (!HeliosOptimize.shouldSkip(102611, this)) {
            Object[] objArr = {Integer.valueOf(i2), permissions, grantResults};
            if (!HeliosOptimize.shouldSkip(102611, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
                extraInfo.setHashTokenValue(1946692618);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102611, "com/ss/android/ugc/aweme/base/AmeActivity", "onRequestPermissionsResult", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.onRequestPermissionsResult(i2, permissions, grantResults);
    }
}
