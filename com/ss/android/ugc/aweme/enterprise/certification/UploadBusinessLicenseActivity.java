package com.ss.android.ugc.aweme.enterprise.certification;

import X.AbstractC817160Vup;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1DVC;
import X.C1DVO;
import X.ViewOnTouchListenerC2204408db;
import Y.ACListenerS567S0100000_48;
import Y.ACallableS109S0200000_12;
import Y.AConsumerS135S0100000_48;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.OrientationEventListener;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.camera.AVCameraFacing;
import com.ss.android.ugc.aweme.services.external.ability.camera.AVCameraModeType;
import com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraContext;
import com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraView;
import com.ss.android.ugc.aweme.services.external.ability.camera.IAVRecorderContext;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class UploadBusinessLicenseActivity extends AmeSSActivity {
    public static final int[] y = {1440, 2560};
    public View b;
    public boolean c;
    public C1DVC d;
    public int e;
    public int i;
    public boolean j;
    public int n;
    public CompositeDisposable o;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9711t;
    public boolean u;
    public SurfaceView v;
    public IAVCameraView w;
    public boolean x;
    public Map<Integer, View> a = new LinkedHashMap();
    public String f = "";
    public String g = "";
    public String h = "";
    public String k = "";
    public String l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f9710m = "";
    public boolean p = true;
    public boolean q = true;

    public final String X3() {
        if (this.j) {
            return this.f9710m;
        }
        return this.l;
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

    public final void d4() {
        this.n = 2;
        Disposable disposableSubscribe = Observable.just("").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 85), 18));
        CompositeDisposable compositeDisposable = this.o;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        DmtDialog.Builder builder = new DmtDialog.Builder(this);
        builder.setTitle(R.string.__res_0x7f112ba8);
        builder.setMessage(R.string.__res_0x7f112ba9);
        builder.setPositiveButton(R.string.__res_0x7f112b97, new ACListenerS567S0100000_48(this, 0));
        builder.setNegativeButton(R.string.__res_0x7f112b91, new ACListenerS567S0100000_48(this, 1));
        builder.create().showDmtDialog();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        CompositeDisposable compositeDisposable;
        C1DVC c1dvc = this.d;
        if (c1dvc != null && c1dvc.canDetectOrientation()) {
            C1DVC c1dvc2 = this.d;
            if (c1dvc2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("orientationListener");
                c1dvc2 = null;
            }
            c1dvc2.disable();
        }
        CompositeDisposable compositeDisposable2 = this.o;
        if (compositeDisposable2 != null && !compositeDisposable2.isDisposed() && (compositeDisposable = this.o) != null) {
            compositeDisposable.dispose();
        }
        super.onDestroy();
    }

    public final void k4() throws Resources.NotFoundException {
        String string;
        Bundle extras;
        this.j = false;
        this.f = "";
        ((ImageView) _$_findCachedViewById(R.id.no0)).setVisibility(0);
        ((ImageView) _$_findCachedViewById(R.id.mvu)).setVisibility(this.i);
        _$_findCachedViewById(R.id._2_1_res_0x7f0abe09).setVisibility(0);
        _$_findCachedViewById(R.id.j_t_res_0x7f0a4595).setVisibility(8);
        TextView textView = (TextView) _$_findCachedViewById(R.id.xhv);
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("tips_text")) == null) {
            string = getResources().getString(R.string.__res_0x7f112b82);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        textView.setText(string);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() throws Resources.NotFoundException {
        if (this.j) {
            k4();
            IAVCameraView iAVCameraView = this.w;
            IAVCameraView iAVCameraView2 = null;
            if (iAVCameraView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avCameraView");
                iAVCameraView = null;
            }
            iAVCameraView.startPreview();
            IAVCameraView iAVCameraView3 = this.w;
            if (iAVCameraView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avCameraView");
            } else {
                iAVCameraView2 = iAVCameraView3;
            }
            iAVCameraView2.preventTextureRender(false);
        }
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.cer11.upl39", "com_ss_android_ugc_aweme_enterprise_certification_UploadBusinessLicenseActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.en.cer11.upl39", "com_ss_android_ugc_aweme_enterprise_certification_UploadBusinessLicenseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3() {
        if (!this.s || this.e == 270) {
            return;
        }
        this.e = 270;
        if (this.i == 0) {
            int i = this.r;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        getClass();
                        h4(_$_findCachedViewById(R.id.mvu), 8388661, 0.0f, _$_findCachedViewById(R.id.mvu).getWidth() / 2.0f, _$_findCachedViewById(R.id.mvu).getHeight() / 2.0f, 0.0f, 0.0f);
                    }
                } else {
                    getClass();
                    h4(_$_findCachedViewById(R.id.mvu), 8388693, 0.0f, _$_findCachedViewById(R.id.mvu).getWidth() / 2.0f, _$_findCachedViewById(R.id.mvu).getHeight() / 2.0f, 0.0f, 0.0f);
                }
            } else {
                View view_$_findCachedViewById = _$_findCachedViewById(R.id.mvu);
                float f = -UIUtils.dip2Px(this, 16.0f);
                float pivotX = view_$_findCachedViewById.getPivotX();
                float pivotY = view_$_findCachedViewById.getPivotY();
                getClass();
                h4(view_$_findCachedViewById, 8388629, 90.0f, pivotX, pivotY, 0.0f, f);
            }
        }
        ((TextView) _$_findCachedViewById(R.id._2_1_res_0x7f0abe09)).setText(this.g);
        h4(_$_findCachedViewById(R.id._2_1_res_0x7f0abe09), 8388627, 90.0f, 0.0f, _$_findCachedViewById(R.id._2_1_res_0x7f0abe09).getHeight(), UIUtils.dip2Px(this, 16.0f), UIUtils.dip2Px(this, 8.0f) - (_$_findCachedViewById(R.id.mvu).getWidth() / 2));
        Z3("horizontal_screen");
    }

    public final void Z3(String str) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", X3());
        eventMapBuilder.appendParam("previous_page", this.k);
        eventMapBuilder.appendParam("direction", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("camera_rotation", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity", "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity", "mobCameraRotationEvent", "(Ljava/lang/String;)V", "0");
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void a4(String str) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", X3());
        eventMapBuilder.appendParam("previous_page", this.k);
        eventMapBuilder.appendParam("position", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_poi_store_claim", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity", "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity", "mobClick", "(Ljava/lang/String;)V", "0");
    }

    public final void c4(String str) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", X3());
        eventMapBuilder.appendParam("previous_page", this.k);
        eventMapBuilder.appendParam("position", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_poi_store_popups", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity", "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity", "mobClickExit", "(Ljava/lang/String;)V", "0");
    }

    public final void l4(String str) {
        int i = this.n & 15;
        if (i != 0) {
            if (i != 2) {
                if (i == 4) {
                    Intent intent = new Intent();
                    intent.putExtra("photo_path", this.f);
                    intent.putExtra("picture_from", str);
                    setResult(-1, intent);
                    finish();
                    return;
                }
                return;
            }
            DmtToast.makePositiveToast(this, R.string.__res_0x7f112ba6, LivePhotoEditExperiments.DEFAULT).show();
            return;
        }
        DmtToast.makePositiveToast(this, R.string.__res_0x7f112bd8, LivePhotoEditExperiments.DEFAULT).show();
    }

    /* JADX WARN: Type inference failed for: r3v19, types: [X.1DVC, android.view.OrientationEventListener] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle extras;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        String name = UploadBusinessLicenseActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        IExternalService.Companion companion = IExternalService.Companion;
        if (!companion.isInjected()) {
            super.onCreate(bundle);
            finish();
            return;
        }
        super.onCreate(bundle);
        C1DVC c1dvc = null;
        IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(companion, null, 1, null);
        orDefault$default.initService().init(6, null);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0fa5);
        IAVCameraView iAVCameraViewCreateAVCameraView = orDefault$default.abilityService().cameraService().createAVCameraView(this);
        this.w = iAVCameraViewCreateAVCameraView;
        ViewGroup viewGroupAsCameraView = iAVCameraViewCreateAVCameraView.asCameraView();
        int i2 = 0;
        if (viewGroupAsCameraView == null) {
            finish();
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupAsCameraView, new ViewGroup.LayoutParams(-1, -1));
            ((ViewGroup) _$_findCachedViewById(R.id.a5b)).addView(viewGroupAsCameraView);
            SurfaceView surfaceView = new SurfaceView(this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(surfaceView, new ViewGroup.LayoutParams(-1, -1));
            viewGroupAsCameraView.addView(surfaceView);
            this.v = surfaceView;
            iAVCameraViewCreateAVCameraView.attachLifecycleOwner(this);
            iAVCameraViewCreateAVCameraView.start(new IAVRecorderContext(this) { // from class: X.1DVH
                public final C0UJU LIZ = new IAVCameraContext() { // from class: X.0UJU
                    public final AVCameraFacing LIZ = AVCameraFacing.BACK;
                    public final boolean LIZIZ = true;
                    public final int[] LIZJ = UploadBusinessLicenseActivity.y;
                    public final AVCameraModeType LIZLLL = AVCameraModeType.IMAGE_MODE;
                    public final boolean LJ = true;

                    @Override // com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraContext
                    public final boolean getCameraAutoOpenOrCloseByLifecycle() {
                        return this.LIZIZ;
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraContext
                    public final AVCameraModeType getCameraModeType() {
                        return this.LIZLLL;
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraContext
                    public final int[] getCameraRenderSize() {
                        return this.LIZJ;
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraContext
                    public final AVCameraFacing getDefaultCameraFacing() {
                        return this.LIZ;
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.ability.camera.IAVCameraContext
                    public final boolean getDontUseVendorCameraType() {
                        return this.LJ;
                    }
                };
                public final boolean LIZIZ = true;
                public final SurfaceHolder LIZJ;

                @Override // com.ss.android.ugc.aweme.services.external.ability.camera.IAVRecorderContext
                public final boolean getEnableAudioRecord() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.services.external.ability.camera.IAVRecorderContext
                public final IAVCameraContext getCameraContext() {
                    return this.LIZ;
                }

                @Override // com.ss.android.ugc.aweme.services.external.ability.camera.IAVRecorderContext
                public final SurfaceHolder getSurfaceHolder() {
                    return this.LIZJ;
                }

                @Override // com.ss.android.ugc.aweme.services.external.ability.camera.IAVRecorderContext
                public final boolean isAutoPreview() {
                    return this.LIZIZ;
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [X.0UJU] */
                {
                    SurfaceView surfaceView2 = this.v;
                    if (surfaceView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
                        surfaceView2 = null;
                    }
                    this.LIZJ = surfaceView2.getHolder();
                }
            });
            iAVCameraViewCreateAVCameraView.enableDoubleClickChangeCamera(false);
            iAVCameraViewCreateAVCameraView.setPreviewSize(1440, 2560);
            Intent intent = getIntent();
            if (intent != null && (extras = intent.getExtras()) != null) {
                String string = extras.getString("enter_from");
                String str = "";
                if (string == null) {
                    string = "";
                }
                this.k = string;
                String string2 = extras.getString("camera_page_name");
                if (string2 == null) {
                    string2 = "";
                }
                this.l = string2;
                String string3 = extras.getString("upload_page_name");
                if (string3 != null) {
                    str = string3;
                }
                this.f9710m = str;
                ((TextView) _$_findCachedViewById(R.id.xhv)).setText(extras.getString("tips_text", getResources().getString(R.string.__res_0x7f112b82)));
                ((AbstractC817160Vup) _$_findCachedViewById(R.id.title_bar)).getTitleView().setText(extras.getString(MiPushMessage.KEY_TITLE, getResources().getString(R.string.__res_0x7f112bed)));
                String str2 = String.format("%s\n%s", Arrays.copyOf(new Object[]{getResources().getString(R.string.__res_0x7f112b7f), getResources().getString(R.string.__res_0x7f112b81)}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                String string4 = extras.getString("camera_tips_horizontal", str2);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                this.g = string4;
                String str3 = String.format("%s\n%s", Arrays.copyOf(new Object[]{getResources().getString(R.string.__res_0x7f112b7f), getResources().getString(R.string.__res_0x7f112b80)}, 2));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                String string5 = extras.getString("camera_tips_vertical", str3);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                this.h = string5;
                ((TextView) _$_findCachedViewById(R.id._2_1_res_0x7f0abe09)).setText(this.h);
                int i3 = extras.getInt("mask_type");
                this.r = i3;
                if (i3 != 0 && i3 != 1 && i3 != 2 && i3 != 3) {
                    z = false;
                } else {
                    z = true;
                }
                this.s = z;
                if (i3 != 0 && i3 != 1 && i3 != 2 && i3 != 3) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                this.f9711t = z2;
                if (i3 != 0 && i3 != 3) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                this.u = z3;
                this.i = extras.getInt("show_national_emblem", 0);
                ((ImageView) _$_findCachedViewById(R.id.mvu)).setVisibility(this.i);
                int i4 = this.r;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.mvu);
                            imageView.setImageResource(R.drawable.__res_0x7f081c7d);
                            ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.mvu).getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                            layoutParams2.width = (int) UIUtils.dip2Px(this, 80.0f);
                            layoutParams2.height = (int) UIUtils.dip2Px(this, 78.0f);
                            layoutParams2.gravity = 5;
                            layoutParams2.topMargin = (int) UIUtils.dip2Px(this, 40.0f);
                            layoutParams2.bottomMargin = (int) UIUtils.dip2Px(this, 40.0f);
                            layoutParams2.leftMargin = (int) UIUtils.dip2Px(this, 32.0f);
                            layoutParams2.rightMargin = (int) UIUtils.dip2Px(this, 32.0f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
                            TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.1DVJ
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.Y3();
                                }
                            });
                        }
                    } else {
                        ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.mvu);
                        imageView2.setImageResource(R.drawable.__res_0x7f081c7c);
                        ViewGroup.LayoutParams layoutParams3 = _$_findCachedViewById(R.id.mvu).getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                        layoutParams4.width = (int) UIUtils.dip2Px(this, 127.0f);
                        layoutParams4.height = (int) UIUtils.dip2Px(this, 120.0f);
                        layoutParams4.gravity = 85;
                        layoutParams4.topMargin = (int) UIUtils.dip2Px(this, 30.0f);
                        layoutParams4.bottomMargin = (int) UIUtils.dip2Px(this, 30.0f);
                        layoutParams4.leftMargin = (int) UIUtils.dip2Px(this, 28.0f);
                        layoutParams4.rightMargin = (int) UIUtils.dip2Px(this, 28.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams4);
                        TimonTransmit.android_view_View_post(imageView2, new Runnable() { // from class: X.1DVI
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.Y3();
                            }
                        });
                    }
                } else {
                    ImageView imageView3 = (ImageView) _$_findCachedViewById(R.id.mvu);
                    imageView3.setImageResource(R.drawable.__res_0x7f081c7f);
                    ViewGroup.LayoutParams layoutParams5 = _$_findCachedViewById(R.id.mvu).getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
                    layoutParams6.width = (int) UIUtils.dip2Px(this, 200.0f);
                    layoutParams6.height = (int) UIUtils.dip2Px(this, 200.0f);
                    layoutParams6.gravity = 1;
                    layoutParams6.topMargin = (int) UIUtils.dip2Px(this, 16.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams6);
                }
                ((TextView) _$_findCachedViewById(R.id._3j5_res_0x7f0abff3)).setText(extras.getString("tap_text", getResources().getString(R.string.__res_0x7f112c0d)));
                this.p = extras.getBoolean("need_show_gallery", true);
                this.q = extras.getBoolean("need_show_hint", true);
                this.x = extras.getBoolean("image_type_change", false);
            }
            ViewUtils.LJIIL(this);
            _$_findCachedViewById(R.id.status_bar).getLayoutParams().height = StatusBarUtils.getStatusBarHeight(this);
            TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.uix), new Runnable() { // from class: X.1DVG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    UploadBusinessLicenseActivity uploadBusinessLicenseActivity = this.a;
                    if (!uploadBusinessLicenseActivity.c) {
                        uploadBusinessLicenseActivity.b = QrCodeImpl.LJIIJJI().LJI(uploadBusinessLicenseActivity, uploadBusinessLicenseActivity._$_findCachedViewById(R.id.uix).getLeft(), uploadBusinessLicenseActivity._$_findCachedViewById(R.id.uix).getTop(), uploadBusinessLicenseActivity._$_findCachedViewById(R.id.uix).getRight(), uploadBusinessLicenseActivity._$_findCachedViewById(R.id.uix).getBottom());
                        ((ViewGroup) uploadBusinessLicenseActivity._$_findCachedViewById(R.id.root_view)).addView(uploadBusinessLicenseActivity.b, 2);
                        uploadBusinessLicenseActivity.c = true;
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((ButtonTitleBar) _$_findCachedViewById(R.id.title_bar)).getStartBtn(), new DebounceOnClickListener() { // from class: X.1DVK
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    this.a.onBackPressed();
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((ButtonTitleBar) _$_findCachedViewById(R.id.title_bar)).getEndBtn(), new DebounceOnClickListener() { // from class: X.1DVE
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    UploadBusinessLicenseActivity uploadBusinessLicenseActivity = this.a;
                    uploadBusinessLicenseActivity.getClass();
                    C531730KmW.LIZIZ(uploadBusinessLicenseActivity);
                    this.a.a4("album");
                    if (this.a.j) {
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        eventMapBuilder.appendParam("finished_action", "album");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("certification_finished_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity", "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity$setEventListener$2", "doClick", "(Landroid/view/View;)V", "0");
                    } else {
                        EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
                        eventMapBuilder2.appendParam("camera_shutter_image_source", "album");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("camera_shutter_click", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity", "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity$setEventListener$2", "doClick", "(Landroid/view/View;)V", "0");
                    }
                }
            });
            ?? r3 = new OrientationEventListener() { // from class: X.1DVC
                {
                    super(this.LIZ);
                }

                @Override // android.view.OrientationEventListener
                public final void onOrientationChanged(int i5) {
                    boolean z4;
                    UploadBusinessLicenseActivity uploadBusinessLicenseActivity = this.LIZ;
                    if (uploadBusinessLicenseActivity.j) {
                        return;
                    }
                    if (330 <= i5) {
                        if (i5 < 361) {
                            z4 = true;
                        } else {
                            return;
                        }
                    } else {
                        z4 = false;
                    }
                    if (!z4) {
                        if (i5 >= 0) {
                            if (i5 >= 31) {
                                if (60 <= i5) {
                                    if (i5 < 121) {
                                        if (uploadBusinessLicenseActivity.f9711t && uploadBusinessLicenseActivity.e != 90) {
                                            uploadBusinessLicenseActivity.e = 90;
                                            if (uploadBusinessLicenseActivity.i == 0) {
                                                int i6 = uploadBusinessLicenseActivity.r;
                                                if (i6 != 0) {
                                                    if (i6 != 1) {
                                                        if (i6 == 2) {
                                                            uploadBusinessLicenseActivity.getClass();
                                                            UploadBusinessLicenseActivity.h4(uploadBusinessLicenseActivity._$_findCachedViewById(R.id.mvu), 8388691, 180.0f, uploadBusinessLicenseActivity._$_findCachedViewById(R.id.mvu).getWidth() / 2.0f, uploadBusinessLicenseActivity._$_findCachedViewById(R.id.mvu).getHeight() / 2.0f, 0.0f, 0.0f);
                                                        }
                                                    } else {
                                                        uploadBusinessLicenseActivity.getClass();
                                                        UploadBusinessLicenseActivity.h4(uploadBusinessLicenseActivity._$_findCachedViewById(R.id.mvu), 8388659, 180.0f, uploadBusinessLicenseActivity._$_findCachedViewById(R.id.mvu).getWidth() / 2.0f, uploadBusinessLicenseActivity._$_findCachedViewById(R.id.mvu).getHeight() / 2.0f, 0.0f, 0.0f);
                                                    }
                                                } else {
                                                    View view_$_findCachedViewById = uploadBusinessLicenseActivity._$_findCachedViewById(R.id.mvu);
                                                    float f = -UIUtils.dip2Px(uploadBusinessLicenseActivity, 16.0f);
                                                    float pivotX = view_$_findCachedViewById.getPivotX();
                                                    float pivotY = view_$_findCachedViewById.getPivotY();
                                                    uploadBusinessLicenseActivity.getClass();
                                                    UploadBusinessLicenseActivity.h4(view_$_findCachedViewById, 8388627, 270.0f, pivotX, pivotY, 0.0f, f);
                                                }
                                            }
                                            ((TextView) uploadBusinessLicenseActivity._$_findCachedViewById(R.id._2_1_res_0x7f0abe09)).setText(uploadBusinessLicenseActivity.g);
                                            UploadBusinessLicenseActivity.h4(uploadBusinessLicenseActivity._$_findCachedViewById(R.id._2_1_res_0x7f0abe09), 8388629, 270.0f, uploadBusinessLicenseActivity._$_findCachedViewById(R.id._2_1_res_0x7f0abe09).getWidth(), uploadBusinessLicenseActivity._$_findCachedViewById(R.id._2_1_res_0x7f0abe09).getHeight(), -UIUtils.dip2Px(uploadBusinessLicenseActivity, 16.0f), UIUtils.dip2Px(uploadBusinessLicenseActivity, 8.0f) - (uploadBusinessLicenseActivity._$_findCachedViewById(R.id.mvu).getWidth() / 2));
                                            uploadBusinessLicenseActivity.Z3("horizontal_screen");
                                            return;
                                        }
                                        return;
                                    }
                                    if (240 > i5 || i5 >= 301) {
                                        return;
                                    }
                                    uploadBusinessLicenseActivity.Y3();
                                    return;
                                }
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    if (!uploadBusinessLicenseActivity.u || uploadBusinessLicenseActivity.e == 0) {
                        return;
                    }
                    uploadBusinessLicenseActivity.e = 0;
                    if (uploadBusinessLicenseActivity.i == 0 && uploadBusinessLicenseActivity.r == 0) {
                        View view_$_findCachedViewById2 = uploadBusinessLicenseActivity._$_findCachedViewById(R.id.mvu);
                        float pivotX2 = view_$_findCachedViewById2.getPivotX();
                        float pivotY2 = view_$_findCachedViewById2.getPivotY();
                        uploadBusinessLicenseActivity.getClass();
                        UploadBusinessLicenseActivity.h4(view_$_findCachedViewById2, 49, 0.0f, pivotX2, pivotY2, 0.0f, 0.0f);
                    }
                    ((TextView) uploadBusinessLicenseActivity._$_findCachedViewById(R.id._2_1_res_0x7f0abe09)).setText(uploadBusinessLicenseActivity.h);
                    View view_$_findCachedViewById3 = uploadBusinessLicenseActivity._$_findCachedViewById(R.id._2_1_res_0x7f0abe09);
                    float pivotX3 = view_$_findCachedViewById3.getPivotX();
                    float pivotY3 = view_$_findCachedViewById3.getPivotY();
                    uploadBusinessLicenseActivity.getClass();
                    UploadBusinessLicenseActivity.h4(view_$_findCachedViewById3, 81, 0.0f, pivotX3, pivotY3, 0.0f, 0.0f);
                    uploadBusinessLicenseActivity.Z3("vertical_screen");
                }
            };
            this.d = r3;
            if (r3.canDetectOrientation()) {
                C1DVC c1dvc2 = this.d;
                if (c1dvc2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("orientationListener");
                } else {
                    c1dvc = c1dvc2;
                }
                c1dvc.enable();
            } else {
                C1DVC c1dvc3 = this.d;
                if (c1dvc3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("orientationListener");
                } else {
                    c1dvc = c1dvc3;
                }
                c1dvc.disable();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.no0), new C1DVO() { // from class: X.1DVB
                @Override // X.C1DVO
                public final void LIZ(View v) {
                    String str4;
                    Intrinsics.checkNotNullParameter(v, "v");
                    UploadBusinessLicenseActivity uploadBusinessLicenseActivity = this.d;
                    uploadBusinessLicenseActivity.j = true;
                    uploadBusinessLicenseActivity._$_findCachedViewById(R.id.j_t_res_0x7f0a4595).setVisibility(0);
                    ((ImageView) uploadBusinessLicenseActivity._$_findCachedViewById(R.id.no0)).setVisibility(4);
                    ((ImageView) uploadBusinessLicenseActivity._$_findCachedViewById(R.id.mvu)).setVisibility(8);
                    uploadBusinessLicenseActivity._$_findCachedViewById(R.id._2_1_res_0x7f0abe09).setVisibility(8);
                    ((TextView) uploadBusinessLicenseActivity._$_findCachedViewById(R.id.xhv)).setText(uploadBusinessLicenseActivity.getResources().getString(R.string.__res_0x7f112b83));
                    DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(uploadBusinessLicenseActivity);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtLoadingDialog);
                    IAVCameraView iAVCameraView = uploadBusinessLicenseActivity.w;
                    if (iAVCameraView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("avCameraView");
                        iAVCameraView = null;
                    }
                    iAVCameraView.takePicture(2880, 5120, new ALambdaS520S0200000_48(uploadBusinessLicenseActivity, dmtLoadingDialog, 22), new ALambdaS520S0200000_48(dmtLoadingDialog, uploadBusinessLicenseActivity, 23));
                    if (uploadBusinessLicenseActivity.e == 0) {
                        str4 = "vertical_screen";
                    } else {
                        str4 = "horizontal_screen";
                    }
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("enter_from", uploadBusinessLicenseActivity.X3());
                    eventMapBuilder.appendParam("previous_page", uploadBusinessLicenseActivity.k);
                    eventMapBuilder.appendParam("direction", str4);
                    eventMapBuilder.appendParam("camera_shutter_image_source", "camera");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("camera_shutter_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity", "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity", "mobClickTakePhoto", "(Ljava/lang/String;)V", "0");
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3j5_res_0x7f0abff3), new DebounceOnClickListener() { // from class: X.1DVA
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) throws Resources.NotFoundException {
                    Bundle extras2;
                    String string6;
                    Intent intent2 = this.a.getIntent();
                    IAVCameraView iAVCameraView = null;
                    if (intent2 != null && (extras2 = intent2.getExtras()) != null && (string6 = extras2.getString("link_url")) != null && (!StringsKt__StringsKt.isBlank(string6))) {
                        UploadBusinessLicenseActivity uploadBusinessLicenseActivity = this.a;
                        if (uploadBusinessLicenseActivity.j) {
                            uploadBusinessLicenseActivity.k4();
                            IAVCameraView iAVCameraView2 = uploadBusinessLicenseActivity.w;
                            if (iAVCameraView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("avCameraView");
                                iAVCameraView2 = null;
                            }
                            iAVCameraView2.startPreview();
                            IAVCameraView iAVCameraView3 = uploadBusinessLicenseActivity.w;
                            if (iAVCameraView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("avCameraView");
                            } else {
                                iAVCameraView = iAVCameraView3;
                            }
                            iAVCameraView.preventTextureRender(false);
                        }
                        C029F c029fLIZ = C029G.LIZ(string6);
                        c029fLIZ.LIZ("enter_from", uploadBusinessLicenseActivity.X3());
                        String string7 = c029fLIZ.LIZIZ().toString();
                        Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
                        C2249061Cth.LIZLLL();
                        C2249061Cth.LJFF.LJIIIZ(string7);
                        uploadBusinessLicenseActivity.a4("example");
                    }
                }
            });
            ViewOnTouchListenerC2204408db viewOnTouchListenerC2204408db = new ViewOnTouchListenerC2204408db(0.5f, 1.0f);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.no0), viewOnTouchListenerC2204408db);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.cm__res_0x7f0a15a6), viewOnTouchListenerC2204408db);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.coy), viewOnTouchListenerC2204408db);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cm__res_0x7f0a15a6), new C1DVO() { // from class: X.1DVD
                @Override // X.C1DVO
                public final void LIZ(View v) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(v, "v");
                    UploadBusinessLicenseActivity uploadBusinessLicenseActivity = this.d;
                    IAVCameraView iAVCameraView = uploadBusinessLicenseActivity.w;
                    IAVCameraView iAVCameraView2 = null;
                    if (iAVCameraView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("avCameraView");
                        iAVCameraView = null;
                    }
                    iAVCameraView.startPreview();
                    IAVCameraView iAVCameraView3 = uploadBusinessLicenseActivity.w;
                    if (iAVCameraView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("avCameraView");
                    } else {
                        iAVCameraView2 = iAVCameraView3;
                    }
                    iAVCameraView2.preventTextureRender(false);
                    FileHelper.LJIJJ(uploadBusinessLicenseActivity.f);
                    uploadBusinessLicenseActivity.k4();
                    uploadBusinessLicenseActivity.n = 0;
                    uploadBusinessLicenseActivity.a4("retake");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("finished_action", "retake");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("certification_finished_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity", "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity$setEventListener$5", "doClick", "(Landroid/view/View;)V", "0");
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.coy), new C1DVO() { // from class: X.1DVF
                @Override // X.C1DVO
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.d.l4("camera");
                    this.d.a4("upload");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("finished_action", "upload");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("certification_finished_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity", "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity$setEventListener$6", "doClick", "(Landroid/view/View;)V", "0");
                }
            });
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", this.k);
            eventMapBuilder.appendParam("current_page", X3());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_poi_store_claim", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity", "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity", "mobEnterEvent", "()V", "0");
            TrackerAttributionWrapper.LIZLLL("camera_shutter_show", "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity", "com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity", "mobEnterEvent", "()V", "0");
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._3j5_res_0x7f0abff3);
        if (this.q) {
            i = 0;
        } else {
            i = 8;
        }
        view_$_findCachedViewById.setVisibility(i);
        DmtTextView endBtn = ((ButtonTitleBar) _$_findCachedViewById(R.id.title_bar)).getEndBtn();
        if (!this.p) {
            i2 = 8;
        }
        endBtn.setVisibility(i2);
        this.o = new CompositeDisposable();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), UploadBusinessLicenseActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("UploadBusinessLicenseActivity");
        }
        if (i == 2048) {
            if (i2 != 0 && intent != null && (data = intent.getData()) != null) {
                Task.callInBackground(new ACallableS109S0200000_12(data, this, 9));
                super.onActivityResult(i, i2, intent);
            }
        } else {
            super.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    public static void h4(View view, int i, float f, float f2, float f3, float f4, float f5) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        view.setTranslationX(f4);
        view.setTranslationY(f5);
        view.setPivotX(f2);
        view.setPivotY(f3);
        view.setRotation(f);
    }
}
