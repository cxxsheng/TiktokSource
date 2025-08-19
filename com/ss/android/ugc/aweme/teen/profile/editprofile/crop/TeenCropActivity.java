package com.ss.android.ugc.aweme.teen.profile.editprofile.crop;

import X.C08LP;
import X.C1261510ip8;
import X.C1261570ipE;
import Y.ACListenerS43S0100000_6;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.teen.profile.editprofile.crop.TeenCropActivity;
import com.ss.android.ugc.aweme.teen.profile.editprofile.view.PinchImageView;
import com.ss.android.ugc.aweme.teen.profile.editprofile.view.PreviewBoxView;
import com.ss.android.ugc.aweme.teen.profile.editprofile.view.SwitchModeFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public final class TeenCropActivity extends AmeSSActivity {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f12988m = 0;
    public Map<Integer, View> a = new LinkedHashMap();
    public SwitchModeFrameLayout b;
    public PinchImageView c;
    public PreviewBoxView d;
    public DmtTextView e;
    public DmtTextView f;
    public TextTitleBar g;
    public View h;
    public Bitmap i;
    public Rect j;
    public int k;
    public int l;

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.pr.edi2.cro2.tee3", "com_ss_android_ugc_aweme_teen_profile_editprofile_crop_TeenCropActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.pr.edi2.cro2.tee3", "com_ss_android_ugc_aweme_teen_profile_editprofile_crop_TeenCropActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = TeenCropActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d36a2);
        this.h = _$_findCachedViewById(R.id.root_layout);
        this.b = (SwitchModeFrameLayout) _$_findCachedViewById(R.id.ffm);
        this.c = (PinchImageView) _$_findCachedViewById(R.id.b3);
        this.d = (PreviewBoxView) _$_findCachedViewById(R.id.mtw);
        this.e = (DmtTextView) _$_findCachedViewById(R.id.tv_cancel);
        this.f = (DmtTextView) _$_findCachedViewById(R.id.tv_confirm);
        this.g = (TextTitleBar) _$_findCachedViewById(R.id.title_bar);
        _$_findCachedViewById(R.id.uje);
        boolean booleanExtra = getIntent().getBooleanExtra("is_oval", false);
        int intExtra = getIntent().getIntExtra("extra_min_width", 0);
        this.k = intExtra;
        if (intExtra == 0) {
            this.k = 250;
        }
        int intExtra2 = getIntent().getIntExtra("extra_min_height", 0);
        this.l = intExtra2;
        if (intExtra2 == 0) {
            this.l = 250;
        }
        PreviewBoxView previewBoxView = this.d;
        TextTitleBar textTitleBar = null;
        if (previewBoxView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCoverWindow");
            previewBoxView = null;
        }
        previewBoxView.e = booleanExtra ? 1 : 0;
        previewBoxView.f = getIntent().getFloatExtra("rect_ratio", 1.0f);
        previewBoxView.d = getIntent().getIntExtra("rect_margin", 0);
        DmtTextView dmtTextView = this.e;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCancel");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS43S0100000_6(this, 637));
        View view = this.h;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextReverse));
        DmtTextView dmtTextView2 = this.e;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCancel");
            dmtTextView2 = null;
        }
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstTextInverse));
        TextTitleBar textTitleBar2 = this.g;
        if (textTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleBar");
            textTitleBar2 = null;
        }
        textTitleBar2.setTitleColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstTextInverse));
        DmtTextView dmtTextView3 = this.f;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfirm");
            dmtTextView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView3, new ACListenerS43S0100000_6(this, 638));
        String stringExtra = getIntent().getStringExtra("original_url");
        if (TextUtils.isEmpty(stringExtra)) {
            finish();
            setResult(0);
        } else {
            int pictureDegree = BitmapUtils.readPictureDegree(stringExtra);
            Bitmap bitmapFromSD = BitmapUtils.getBitmapFromSD(stringExtra, 1080, 1080);
            if (bitmapFromSD == null) {
                finish();
                setResult(0);
            } else {
                Bitmap bitmapRotateBitmap = BitmapUtils.rotateBitmap(bitmapFromSD, pictureDegree);
                Intrinsics.checkNotNullExpressionValue(bitmapRotateBitmap, "rotateBitmap(...)");
                this.i = bitmapRotateBitmap;
                PinchImageView pinchImageView = this.c;
                if (pinchImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCoverImage");
                    pinchImageView = null;
                }
                Bitmap bitmap = this.i;
                if (bitmap == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("originalBitmap");
                    bitmap = null;
                }
                pinchImageView.setImageBitmap(bitmap);
                PreviewBoxView previewBoxView2 = this.d;
                if (previewBoxView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCoverWindow");
                    previewBoxView2 = null;
                }
                previewBoxView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Kyc
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        TeenCropActivity teenCropActivity = this.a;
                        if (teenCropActivity.j == null) {
                            PreviewBoxView previewBoxView3 = teenCropActivity.d;
                            PinchImageView pinchImageView2 = null;
                            if (previewBoxView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCoverWindow");
                                previewBoxView3 = null;
                            }
                            teenCropActivity.j = previewBoxView3.getVisibleRect();
                            PinchImageView pinchImageView3 = this.a.c;
                            if (pinchImageView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCoverImage");
                            } else {
                                pinchImageView2 = pinchImageView3;
                            }
                            pinchImageView2.setDisplayWindowRect(this.a.j);
                        }
                    }
                });
                SwitchModeFrameLayout switchModeFrameLayout = this.b;
                if (switchModeFrameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCropContainer");
                    switchModeFrameLayout = null;
                }
                switchModeFrameLayout.setIntercepter(new C08LP() { // from class: X.0Kyd
                    @Override // X.C08LP, X.C08LO
                    public void onInterceptTouchEvent(MotionEvent motionEvent) {
                        boolean z;
                        if (motionEvent != null && motionEvent.getAction() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        PreviewBoxView previewBoxView3 = null;
                        if (z) {
                            PreviewBoxView previewBoxView4 = this.LIZ.d;
                            if (previewBoxView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCoverWindow");
                            } else {
                                previewBoxView3 = previewBoxView4;
                            }
                            previewBoxView3.LIZ();
                            return;
                        }
                        if (motionEvent == null || motionEvent.getAction() != 1) {
                            return;
                        }
                        TeenCropActivity teenCropActivity = this.LIZ;
                        if (teenCropActivity.j == null) {
                            PreviewBoxView previewBoxView5 = teenCropActivity.d;
                            if (previewBoxView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCoverWindow");
                                previewBoxView5 = null;
                            }
                            teenCropActivity.j = previewBoxView5.getVisibleRect();
                        }
                        PreviewBoxView previewBoxView6 = this.LIZ.d;
                        if (previewBoxView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mCoverWindow");
                        } else {
                            previewBoxView3 = previewBoxView6;
                        }
                        previewBoxView3.LIZIZ();
                    }
                });
                PreviewBoxView previewBoxView3 = this.d;
                if (previewBoxView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCoverWindow");
                    previewBoxView3 = null;
                }
                TimonTransmit.android_view_View_postDelayed(previewBoxView3, new Runnable() { // from class: X.0Kye
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PreviewBoxView previewBoxView4 = this.a.d;
                        if (previewBoxView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mCoverWindow");
                            previewBoxView4 = null;
                        }
                        previewBoxView4.LIZIZ();
                    }
                }, 1000L);
            }
        }
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(this);
        TextTitleBar textTitleBar3 = this.g;
        if (textTitleBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleBar");
            textTitleBar3 = null;
        }
        ViewGroup.LayoutParams layoutParams = textTitleBar3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = statusBarHeight;
        TextTitleBar textTitleBar4 = this.g;
        if (textTitleBar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleBar");
        } else {
            textTitleBar = textTitleBar4;
        }
        textTitleBar.requestLayout();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenCropActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
