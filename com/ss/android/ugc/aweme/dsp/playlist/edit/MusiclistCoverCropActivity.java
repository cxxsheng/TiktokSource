package com.ss.android.ugc.aweme.dsp.playlist.edit;

import X.AbstractActivityC2192071Ajy;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2142008Kp;
import Y.ACListenerS43S0100000_6;
import Y.ACallableS399S0100000_12;
import Y.AContinuationS663S0100000_12;
import android.content.Intent;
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
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusiclistCoverCropActivity;
import com.ss.android.ugc.aweme.dsp.playlist.edit.PinchImageView;
import com.ss.android.ugc.aweme.dsp.playlist.edit.PreviewBoxView;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public final class MusiclistCoverCropActivity extends AbstractActivityC2192071Ajy {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f9623t = 0;
    public View g;
    public TextTitleBar h;
    public DmtTextView i;
    public DmtTextView j;
    public SwitchModeFrameLayout k;
    public PinchImageView l;

    /* renamed from: m, reason: collision with root package name */
    public PreviewBoxView f9624m;
    public Bitmap n;
    public Rect o;
    public int p;
    public int q;
    public boolean r;
    public String s = "";

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractActivityC2192071Ajy
    public final PageContext X3() {
        return (PageContext) getIntent().getParcelableExtra("EXTRA_KEY_PAGE_CONTEXT");
    }

    public final void c4() {
        if (!this.r) {
            Intent intent = new Intent();
            intent.putExtra("extra_restart_gallery", true);
            setResult(0, intent);
        } else {
            setResult(0);
        }
        finish();
    }

    @Override // X.AbstractActivityC2192071Ajy, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (!this.r) {
            Intent intent = new Intent();
            intent.putExtra("extra_restart_gallery", true);
            setResult(0, intent);
        }
        super.onBackPressed();
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla6.edi.mus31", "com_ss_android_ugc_aweme_dsp_playlist_edit_MusiclistCoverCropActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.pla6.edi.mus31", "com_ss_android_ugc_aweme_dsp_playlist_edit_MusiclistCoverCropActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = MusiclistCoverCropActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23cd);
        View viewFindViewById = findViewById(R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.g = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.h = (TextTitleBar) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.i = (DmtTextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.tv_confirm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.j = (DmtTextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.ffm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.k = (SwitchModeFrameLayout) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.b3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.l = (PinchImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.mtw);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.f9624m = (PreviewBoxView) viewFindViewById7;
        Intrinsics.checkNotNullExpressionValue(findViewById(R.id.uje), "findViewById(...)");
        getIntent().getStringExtra("enter_from");
        this.r = getIntent().getBooleanExtra("extra_is_from_camera", false);
        this.p = getIntent().getIntExtra("extra_min_width", 0);
        this.q = getIntent().getIntExtra("extra_min_height", 0);
        String stringExtra = getIntent().getStringExtra("extra_playlist_code");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.s = stringExtra;
        if (this.p == 0) {
            this.p = 250;
        }
        if (this.q == 0) {
            this.q = 250;
        }
        PreviewBoxView previewBoxView = this.f9624m;
        TextTitleBar textTitleBar = null;
        if (previewBoxView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCoverWindow");
            previewBoxView = null;
        }
        previewBoxView.e = 0;
        previewBoxView.f = getIntent().getFloatExtra("rect_ratio", 1.0f);
        previewBoxView.d = getIntent().getIntExtra("rect_margin", 0);
        DmtTextView dmtTextView = this.i;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCancel");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS43S0100000_6(this, 451));
        View view = this.g;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0612d5));
        DmtTextView dmtTextView2 = this.j;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfirm");
            dmtTextView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new DebounceOnClickListener() { // from class: X.0KvW
            {
                super(2000L);
            }

            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view2) {
                PinchImageView pinchImageView = this.a.l;
                if (pinchImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCoverImage");
                    pinchImageView = null;
                }
                if (pinchImageView.getPinchMode() == 0) {
                    Task.callInBackground(new ACallableS399S0100000_12(this.a, 10)).continueWith(new AContinuationS663S0100000_12(this.a, 3), Task.UI_THREAD_EXECUTOR);
                }
            }
        });
        String stringExtra2 = getIntent().getStringExtra("original_url");
        if (TextUtils.isEmpty(stringExtra2)) {
            c4();
        } else {
            int pictureDegree = BitmapUtils.readPictureDegree(stringExtra2);
            Bitmap bitmapFromSD = BitmapUtils.getBitmapFromSD(stringExtra2, 1080, 1080);
            if (bitmapFromSD != null && !bitmapFromSD.isRecycled()) {
                Bitmap bitmapRotateBitmap = BitmapUtils.rotateBitmap(bitmapFromSD, pictureDegree);
                Intrinsics.checkNotNullExpressionValue(bitmapRotateBitmap, "rotateBitmap(...)");
                this.n = bitmapRotateBitmap;
                PinchImageView pinchImageView = this.l;
                if (pinchImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCoverImage");
                    pinchImageView = null;
                }
                Bitmap bitmap = this.n;
                if (bitmap == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("originalBitmap");
                    bitmap = null;
                }
                pinchImageView.setImageBitmap(bitmap);
                PinchImageView pinchImageView2 = this.l;
                if (pinchImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCoverImage");
                    pinchImageView2 = null;
                }
                pinchImageView2.setNeedScaleToMin(true);
                PreviewBoxView previewBoxView2 = this.f9624m;
                if (previewBoxView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCoverWindow");
                    previewBoxView2 = null;
                }
                previewBoxView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0KyV
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        MusiclistCoverCropActivity musiclistCoverCropActivity = this.a;
                        Rect rect = musiclistCoverCropActivity.o;
                        PreviewBoxView previewBoxView3 = musiclistCoverCropActivity.f9624m;
                        PinchImageView pinchImageView3 = null;
                        if (previewBoxView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mCoverWindow");
                            previewBoxView3 = null;
                        }
                        if (!Intrinsics.areEqual(rect, previewBoxView3.getVisibleRect())) {
                            MusiclistCoverCropActivity musiclistCoverCropActivity2 = this.a;
                            PreviewBoxView previewBoxView4 = musiclistCoverCropActivity2.f9624m;
                            if (previewBoxView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCoverWindow");
                                previewBoxView4 = null;
                            }
                            musiclistCoverCropActivity2.o = previewBoxView4.getVisibleRect();
                            PinchImageView pinchImageView4 = this.a.l;
                            if (pinchImageView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCoverImage");
                                pinchImageView4 = null;
                            }
                            pinchImageView4.setDisplayWindowRect(this.a.o);
                            PinchImageView pinchImageView5 = this.a.l;
                            if (pinchImageView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCoverImage");
                                pinchImageView5 = null;
                            }
                            pinchImageView5.LJIILIIL();
                            PinchImageView pinchImageView6 = this.a.l;
                            if (pinchImageView6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCoverImage");
                            } else {
                                pinchImageView3 = pinchImageView6;
                            }
                            pinchImageView3.LJIIZILJ();
                        }
                    }
                });
                SwitchModeFrameLayout switchModeFrameLayout = this.k;
                if (switchModeFrameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCropContainer");
                    switchModeFrameLayout = null;
                }
                switchModeFrameLayout.setIntercepter(new C2142008Kp() { // from class: X.0KyX
                    @Override // X.C2142008Kp, X.InterfaceC2141908Ko
                    public void onInterceptTouchEvent(MotionEvent motionEvent) {
                        boolean z;
                        if (motionEvent != null && motionEvent.getAction() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        PreviewBoxView previewBoxView3 = null;
                        if (z) {
                            PreviewBoxView previewBoxView4 = this.LIZ.f9624m;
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
                        MusiclistCoverCropActivity musiclistCoverCropActivity = this.LIZ;
                        if (musiclistCoverCropActivity.o == null) {
                            PreviewBoxView previewBoxView5 = musiclistCoverCropActivity.f9624m;
                            if (previewBoxView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mCoverWindow");
                                previewBoxView5 = null;
                            }
                            musiclistCoverCropActivity.o = previewBoxView5.getVisibleRect();
                        }
                        PreviewBoxView previewBoxView6 = this.LIZ.f9624m;
                        if (previewBoxView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mCoverWindow");
                        } else {
                            previewBoxView3 = previewBoxView6;
                        }
                        previewBoxView3.LIZIZ();
                    }
                });
                PreviewBoxView previewBoxView3 = this.f9624m;
                if (previewBoxView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCoverWindow");
                    previewBoxView3 = null;
                }
                TimonTransmit.android_view_View_postDelayed(previewBoxView3, new Runnable() { // from class: X.0KyZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PreviewBoxView previewBoxView4 = this.a.f9624m;
                        if (previewBoxView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mCoverWindow");
                            previewBoxView4 = null;
                        }
                        previewBoxView4.LIZIZ();
                    }
                }, 1000L);
            } else {
                c4();
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 1024);
        try {
            StatusBarUtils.setTransparentSystemUI(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla6.edi.mus31", "con31stabar", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("ConfigureStatusBar for playlistCoverCropActivity crash");
        }
        if (ToolUtils.isFlyme()) {
            StatusBarUtils.setTranslucent(this);
        }
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(this);
        TextTitleBar textTitleBar2 = this.h;
        if (textTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleBar");
            textTitleBar2 = null;
        }
        ViewGroup.LayoutParams layoutParams = textTitleBar2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = statusBarHeight;
        TextTitleBar textTitleBar3 = this.h;
        if (textTitleBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleBar");
        } else {
            textTitleBar = textTitleBar3;
        }
        textTitleBar.requestLayout();
        EventBusWrapper.register(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MusiclistCoverCropActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
