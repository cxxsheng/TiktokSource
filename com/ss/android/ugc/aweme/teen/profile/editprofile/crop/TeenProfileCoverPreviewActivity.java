package com.ss.android.ugc.aweme.teen.profile.editprofile.crop;

import X.ActivityC1298470jmk;
import X.C05PQ;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1295300jhd;
import X.C536670KuU;
import X.C823730WCy;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS540S0100000_12;
import Y.ACallableS6S1100000_12;
import Y.AContinuationS663S0100000_12;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.teen.profile.editprofile.crop.TeenProfileCoverLibActivity;
import com.ss.android.ugc.aweme.teen.profile.editprofile.view.StatedButton;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.File;
import java.io.Serializable;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS114S0101000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS63S0201000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TeenProfileCoverPreviewActivity extends ActivityC1298470jmk {
    public static final /* synthetic */ int g = 0;
    public RemoteImageView a;
    public TextView b;
    public StatedButton c;
    public UrlModel d;
    public boolean e;
    public C536670KuU f;

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.__res_0x7f0102f2, R.anim.__res_0x7f0102f3);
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

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.pr.edi2.cro2.TeenProfileCoverPreviewActivity", "com_ss_android_ugc_aweme_teen_profile_editprofile_crop_TeenProfileCoverPreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.pr.edi2.cro2.TeenProfileCoverPreviewActivity", "com_ss_android_ugc_aweme_teen_profile_editprofile_crop_TeenProfileCoverPreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        String absolutePath;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        C536670KuU c536670KuU = this.f;
        if (c536670KuU != null) {
            Intrinsics.checkNotNull(c536670KuU);
            File file = c536670KuU.LJ;
            if (file == null || (absolutePath = file.getAbsolutePath()) == null) {
                absolutePath = "";
            }
            outState.putString("profile_cover_file", absolutePath);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.lang.Boolean] */
    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        String name = TeenProfileCoverPreviewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d36a3);
        this.a = (RemoteImageView) findViewById(R.id.b3);
        this.b = (TextView) findViewById(R.id._1v9_res_0x7f0ab540);
        this.c = (StatedButton) findViewById(R.id.nnd);
        RemoteImageView remoteImageView = this.a;
        if (remoteImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS40S0100000_2(this, 4172));
        }
        TextView textView = this.b;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 4173));
        }
        StatedButton statedButton = this.c;
        if (statedButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(statedButton, new ACListenerS40S0100000_2(this, 4174));
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        if (!C1295300jhd.LIZ() || !zBooleanValue) {
            overridePendingTransition(R.anim.__res_0x7f0102f2, R.anim.__res_0x7f0102f3);
        }
        Serializable serializableExtra = getIntent().getSerializableExtra("header_cover_url");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.model.UrlModel");
        this.d = (UrlModel) serializableExtra;
        int i = 0;
        this.e = getIntent().getBooleanExtra("is_self", false);
        TextView textView2 = this.b;
        Intrinsics.checkNotNull(textView2);
        if (!this.e) {
            i = 8;
        }
        textView2.setVisibility(i);
        FrescoHelper.LJIIJJI(this.d, this.a);
        C536670KuU c536670KuU = new C536670KuU(this, null, true);
        this.f = c536670KuU;
        Intrinsics.checkNotNull(c536670KuU);
        if (bundle == null || (string = bundle.getString("profile_cover_file")) == null) {
            string = "";
        }
        c536670KuU.LJ = new File(string);
    }

    public final void onViewClicked(View view) {
        AccessibilityManager accessibilityManager;
        AccessibilityEvent accessibilityEventObtain;
        int id = view.getId();
        if (id == R.id.b3) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                String string = getString(R.string.__res_0x7f1108d8);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                try {
                    Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("accessibility");
                    if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null && accessibilityManager.isTouchExplorationEnabled()) {
                        if (i < 30) {
                            accessibilityEventObtain = AccessibilityEvent.obtain(16384);
                        } else {
                            accessibilityEventObtain = new AccessibilityEvent();
                            accessibilityEventObtain.setEventType(16384);
                        }
                        accessibilityEventObtain.setEventType(16384);
                        accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
                        accessibilityEventObtain.setClassName(view.getClass().getName());
                        accessibilityEventObtain.setSource(view);
                        accessibilityEventObtain.getText().add(string);
                        view.getParent().requestSendAccessibilityEvent(view, accessibilityEventObtain);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.pr.edi2.cro2.TeenProfileCoverPreviewActivity", "requestViewAccessibilityEvent", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.d("TeenProfileCoverPreviewActivity", "requestViewAccessibilityEvent " + th);
                }
            } else {
                view.announceForAccessibility(getString(R.string.__res_0x7f1108d8));
            }
            finish();
            return;
        }
        if (id == R.id._1v9_res_0x7f0ab540) {
            final C536670KuU c536670KuU = this.f;
            Intrinsics.checkNotNull(c536670KuU);
            Activity activity = c536670KuU.LIZJ;
            if (activity != null) {
                final AlertDialog alertDialogCreate = new AlertDialog.Builder(activity).create();
                Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
                LinearLayout linearLayout = new LinearLayout(activity);
                ListView listView = new ListView(activity);
                listView.setDividerHeight(0);
                listView.setPadding(0, (int) UIUtils.dip2Px(activity, 8.0f), 0, (int) UIUtils.dip2Px(c536670KuU.LIZJ, 8.0f));
                listView.setAdapter((ListAdapter) new ArrayAdapter(activity, R.layout.__res_0x7f0d36b3, c536670KuU.LIZLLL));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(listView, new C823730WCy(new AdapterView.OnItemClickListener() { // from class: X.0KuS
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView<?> adapterView, View view2, int i2, long j) {
                        Activity activity2;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    alertDialogCreate.dismiss();
                                    return;
                                }
                                C536670KuU c536670KuU2 = c536670KuU;
                                c536670KuU2.getClass();
                                Intent intent = new Intent(c536670KuU2.LIZJ, (Class<?>) TeenProfileCoverLibActivity.class);
                                Activity activity3 = c536670KuU2.LIZJ;
                                Intrinsics.checkNotNull(activity3);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity3, intent);
                                alertDialogCreate.dismiss();
                                C536670KuU c536670KuU3 = c536670KuU;
                                if (!c536670KuU3.LIZIZ || (activity2 = c536670KuU3.LIZJ) == null) {
                                    return;
                                }
                                activity2.finish();
                                return;
                            }
                            C536670KuU c536670KuU4 = c536670KuU;
                            if (c536670KuU4.LIZJ != null) {
                                try {
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("enter_from", "teen_change_cover_upload");
                                    c536670KuU4.LJFF = UUID.randomUUID().toString();
                                    AlbumSelectState albumSelectState = AlbumSelectState.ONLY_SINGLE_PHOTO;
                                    if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
                                        Creation creation = CreationDslKt.creation(new ALambdaS114S0101000_9(c536670KuU4, 1, 15));
                                        eventMapBuilderNewBuilder.appendParam("type", "tools");
                                        eventMapBuilderNewBuilder.appendParam("creation_id", c536670KuU4.LJFF);
                                        eventMapBuilderNewBuilder.appendParam("select_state", albumSelectState.name());
                                        eventMapBuilderNewBuilder.appendParam("choose_num", 1);
                                        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                                        asyncServiceAsyncSpi.withDialog(c536670KuU4.LIZ());
                                        AsyncResult<R> asyncResultExecute = asyncServiceAsyncSpi.execute(new ALambdaS482S0200000_9(c536670KuU4, creation, 148));
                                        asyncResultExecute.onSuccess(new ALambdaS896S0100000_12(eventMapBuilderNewBuilder, 960));
                                        asyncResultExecute.onFailure(new ALambdaS896S0100000_12(eventMapBuilderNewBuilder, 961));
                                    } else {
                                        C681840Qi3 c681840Qi3 = new C681840Qi3(15);
                                        c681840Qi3.LIZIZ = c536670KuU4.LJFF;
                                        c681840Qi3.LIZLLL = "teen_change_cover_upload";
                                        c681840Qi3.LIZJ = "album_upload";
                                        c681840Qi3.LJJIIJ(albumSelectState);
                                        c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_TICK);
                                        c681840Qi3.LJFF(0, 1);
                                        c681840Qi3.LJIIL(c536670KuU4.LIZ().getString(R.string.__res_0x7f118980, 1));
                                        c681840Qi3.LJIJJ(250, 250, c536670KuU4.LIZ().getString(R.string.__res_0x7f1189bd));
                                        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
                                        bundleLIZLLL.putBoolean("key_photo_select_show_gif", true);
                                        eventMapBuilderNewBuilder.appendParam("type", "tools");
                                        eventMapBuilderNewBuilder.appendParam("creation_id", c536670KuU4.LJFF);
                                        eventMapBuilderNewBuilder.appendParam("select_state", albumSelectState.name());
                                        eventMapBuilderNewBuilder.appendParam("choose_num", 1);
                                        AsyncService<IExternalService> asyncServiceAsyncSpi2 = IExternalService.Companion.asyncSpi(null);
                                        asyncServiceAsyncSpi2.withDialog(c536670KuU4.LIZ());
                                        AsyncResult<R> asyncResultExecute2 = asyncServiceAsyncSpi2.execute(new ALambdaS63S0201000_9(c536670KuU4, bundleLIZLLL, 1, 10));
                                        asyncResultExecute2.onSuccess(new ALambdaS896S0100000_12(eventMapBuilderNewBuilder, 962));
                                        asyncResultExecute2.onFailure(new ALambdaS896S0100000_12(eventMapBuilderNewBuilder, 963));
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.pre.tee13", "stgalacrea1", "java/lang/Exception", ProfileManager.VERSION);
                                    CrashlyticsWrapper.catchException(e);
                                    Activity activity4 = c536670KuU4.LIZJ;
                                    Intrinsics.checkNotNull(activity4);
                                    C531730KmW.LIZ(activity4, c536670KuU4.LIZ, 1);
                                }
                            }
                            alertDialogCreate.dismiss();
                            return;
                        }
                        final C536670KuU c536670KuU5 = c536670KuU;
                        final Activity activity5 = c536670KuU5.LIZJ;
                        if (activity5 != null) {
                            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity5, TokenCert.Companion.with("bpea-teen_mine_change_cover_request_camera"));
                            ezPermissionRequestBuilderWith.permissions("android.permission.CAMERA");
                            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0KlW
                                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                                public final void onResult(boolean z, List<String> list, List<String> list2) {
                                    String parent;
                                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                                    Intrinsics.checkNotNullParameter(list2, "<unused var>");
                                    if (z) {
                                        c536670KuU5.LJ = new File(FileHelper.LJIIIZ("profileCover"), "profileCoverOrigin.data");
                                        C536670KuU c536670KuU6 = c536670KuU5;
                                        Activity activity6 = activity5;
                                        Fragment fragment = c536670KuU6.LIZ;
                                        File file = c536670KuU6.LJ;
                                        String name = null;
                                        if (file != null) {
                                            parent = file.getParent();
                                        } else {
                                            parent = null;
                                        }
                                        File file2 = c536670KuU5.LJ;
                                        if (file2 != null) {
                                            name = file2.getName();
                                        }
                                        c536670KuU6.getClass();
                                        if (!Intrinsics.areEqual("mounted", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
                                            UIUtils.displayToastWithIcon(activity6, R.drawable.__res_0x7f085e52, R.string.__res_0x7f1189bb);
                                            return;
                                        }
                                        Intent intent2 = new Intent("android.media.action.IMAGE_CAPTURE");
                                        File file3 = new File(parent);
                                        if (!file3.exists()) {
                                            file3.mkdirs();
                                        }
                                        File file4 = new File(file3, name);
                                        intent2.addFlags(1);
                                        intent2.putExtra("output", C0I88.LIZ(activity6, file4));
                                        try {
                                            if (fragment != null) {
                                                fragment.startActivityForResult(intent2, 2);
                                                return;
                                            } else {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity6, intent2, 2);
                                                return;
                                            }
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.te.pr.pre.tee13", "stcamac", "java/lang/Exception", ProfileManager.VERSION);
                                            UIUtils.displayToastWithIcon(activity6, R.drawable.__res_0x7f085e52, R.string.__res_0x7f1189b9);
                                            return;
                                        }
                                    }
                                    DmtToast.makeNeutralToast(activity5, R.string.__res_0x7f1189b6, 0).show();
                                }
                            });
                        }
                        alertDialogCreate.dismiss();
                    }
                }));
                linearLayout.addView(listView, -1, -2);
                alertDialogCreate.setView(linearLayout, 0, 0, 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
                C05PQ.LIZ(alertDialogCreate);
                return;
            }
            return;
        }
        if (id == R.id.nnd) {
            final String strLJIILL = FrescoHelper.LJIILL(this.d);
            if (!TextUtils.isEmpty(strLJIILL)) {
                Intrinsics.checkNotNull(strLJIILL);
                if (TargetSdkAdaptKt.needAdaptToTarget33()) {
                    StatedButton statedButton = this.c;
                    Intrinsics.checkNotNull(statedButton);
                    statedButton.setImageResource(statedButton.b);
                    statedButton.LIZJ();
                    Task.callInBackground(new ACallableS6S1100000_12(this, strLJIILL, 9)).continueWith(new AContinuationS663S0100000_12(this, 33), Task.UI_THREAD_EXECUTOR);
                    return;
                }
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(this, TokenCert.Companion.with("bpea-teen_mine_download_cover_request_storage"));
                ezPermissionRequestBuilderWith.permissions("android.permission.WRITE_EXTERNAL_STORAGE");
                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0L4n
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> list, List<String> list2) {
                        Intrinsics.checkNotNullParameter(list, "<unused var>");
                        Intrinsics.checkNotNullParameter(list2, "<unused var>");
                        if (z) {
                            StatedButton statedButton2 = this.a.c;
                            Intrinsics.checkNotNull(statedButton2);
                            statedButton2.setImageResource(statedButton2.b);
                            statedButton2.LIZJ();
                            Task.callInBackground(new ACallableS6S1100000_12(this.a, strLJIILL, 8)).continueWith(new AContinuationS663S0100000_12(this.a, 32), Task.UI_THREAD_EXECUTOR);
                            return;
                        }
                        DmtDialog.Builder builder = new DmtDialog.Builder(this.a);
                        builder.setPositiveButton(R.string.__res_0x7f118987, new ACListenerS540S0100000_12(this.a, 43));
                        builder.setNegativeButton(R.string.__res_0x7f110cca, new DialogInterface.OnClickListener() { // from class: X.0L4o
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i2) {
                                dialogInterface.dismiss();
                            }
                        });
                        builder.setMessage(R.string.__res_0x7f118968);
                        Dialog dialogShowDefaultDialog = builder.create().showDefaultDialog();
                        Intrinsics.checkNotNullExpressionValue(dialogShowDefaultDialog, "showDefaultDialog(...)");
                        C05PQ.LIZ(dialogShowDefaultDialog);
                    }
                });
                return;
            }
            DmtToast.makeNeutralToast(this, getString(R.string.__res_0x7f1189d3)).show();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenProfileCoverPreviewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("TeenProfileCoverPreviewActivity");
        }
        super.onActivityResult(i, i2, intent);
        C536670KuU c536670KuU = this.f;
        Intrinsics.checkNotNull(c536670KuU);
        c536670KuU.LIZIZ(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }
}
