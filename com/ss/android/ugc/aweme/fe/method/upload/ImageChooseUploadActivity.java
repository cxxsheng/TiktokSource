package com.ss.android.ugc.aweme.fe.method.upload;

import X.C0BM7;
import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC539370Kyq;
import Y.ACListenerS49S0100000_12;
import Y.ASListenerS5S0100000_12;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.widget.GridSpacingItemDecoration;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public final class ImageChooseUploadActivity extends AmeActivity {

    /* renamed from: t, reason: collision with root package name */
    public static InterfaceC539370Kyq f9766t;
    public DmtLoadingDialog a;
    public RecyclerView b;
    public DmtTextView c;
    public RelativeLayout d;
    public DmtTextView e;
    public DmtTextView f;
    public C0BM7 g;
    public List<String> h;
    public int l;
    public volatile boolean p;
    public volatile boolean q;
    public int i = 1;
    public final int j = 4;
    public final int k = CameraPositionSearchWaitTime.DEFAULT;

    /* renamed from: m, reason: collision with root package name */
    public final double f9767m = 0.2d;
    public String n = "";
    public final ArrayList<MediaModel> o = new ArrayList<>();
    public final Function2<View, String, Unit> r = new ALambdaS949S0100000_12(this, 17);
    public final Function1<List<String>, Unit> s = new ALambdaS896S0100000_12(this, 340);

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        Y3("cancel_image_choose");
        InterfaceC539370Kyq interfaceC539370Kyq = f9766t;
        if (interfaceC539370Kyq != null) {
            interfaceC539370Kyq.cancelMultiUpload();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC539370Kyq interfaceC539370Kyq = f9766t;
        if (interfaceC539370Kyq != null) {
            interfaceC539370Kyq.releaseListener();
        }
        f9766t = null;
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

    public final void X3() {
        DmtLoadingDialog dmtLoadingDialog = this.a;
        if (dmtLoadingDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtLoadingDialog);
        }
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS896S0100000_12(this, 338)).onFailure(new ALambdaS896S0100000_12(this, 339));
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fe.met.up.ImageChooseUploadActivity", "com_ss_android_ugc_aweme_fe_method_upload_ImageChooseUploadActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fe.met.up.ImageChooseUploadActivity", "com_ss_android_ugc_aweme_fe_method_upload_ImageChooseUploadActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3(String str) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", this.n);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.fe.method.upload.ImageChooseUploadActivity", "com.ss.android.ugc.aweme.fe.method.upload.ImageChooseUploadActivity", "sendUploadImageData", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ImageChooseUploadActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0abd);
        this.a = new DmtLoadingDialog(this);
        this.b = (RecyclerView) findViewById(R.id.woa);
        this.d = (RelativeLayout) findViewById(R.id.v3w);
        this.e = (DmtTextView) findViewById(R.id.v3v);
        if (Build.VERSION.SDK_INT >= 34 && !EzPermission.isGranted(this, "android.permission.READ_MEDIA_IMAGES") && EzPermission.isGranted(this, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
            RelativeLayout relativeLayout = this.d;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            DmtTextView dmtTextView = this.e;
            if (dmtTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS49S0100000_12(this, 23));
            }
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new WrapGridLayoutManager(null, this.j));
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new GridSpacingItemDecoration(this.j, (int) UIUtils.dip2Px(this, 1.0f), false));
        }
        RecyclerView recyclerView3 = this.b;
        if (recyclerView3 != null) {
            recyclerView3.addOnScrollListener(new ASListenerS5S0100000_12(this, 1));
        }
        this.f = (DmtTextView) findViewById(R.id._2sl_res_0x7f0abaf9);
        this.c = (DmtTextView) findViewById(R.id._3cr_res_0x7f0abec7);
        View viewFindViewById = findViewById(R.id.tv_cancel);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS49S0100000_12(this, 24));
        }
        DmtTextView dmtTextView2 = this.c;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS49S0100000_12(this, 25));
        }
        if (getIntent().hasExtra("shouldWithCamera")) {
            getIntent().getBooleanExtra("shouldWithCamera", true);
        }
        if (getIntent().hasExtra("maxSelectNum")) {
            this.i = getIntent().getIntExtra("maxSelectNum", 9);
        }
        String stringExtra = getIntent().getStringExtra("enter_from");
        if (stringExtra != null) {
            this.n = stringExtra;
        }
        this.g = new C0BM7(this, this.j, this.i, false);
        X3();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ImageChooseUploadActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
