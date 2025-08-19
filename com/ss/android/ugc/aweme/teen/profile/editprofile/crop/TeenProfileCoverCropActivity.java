package com.ss.android.ugc.aweme.teen.profile.editprofile.crop;

import X.ActivityC1298470jmk;
import X.C08LP;
import X.C0L2Q;
import X.C0L5O;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1305620jyH;
import X.C537200KvL;
import X.C819590Vyk;
import X.InterfaceC537210KvM;
import X.RunnableC539290Kyi;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS399S0100000_12;
import Y.AContinuationS663S0100000_12;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.profile.editprofile.crop.TeenProfileCoverCropActivity;
import com.ss.android.ugc.aweme.teen.profile.editprofile.view.PinchImageView;
import com.ss.android.ugc.aweme.teen.profile.editprofile.view.PreviewBoxView;
import com.ss.android.ugc.aweme.teen.profile.editprofile.view.SwitchModeFrameLayout;
import com.ss.android.ugc.aweme.teen.profile.presenter.TeenUserPresenter;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public final class TeenProfileCoverCropActivity extends ActivityC1298470jmk implements C0L5O, InterfaceC537210KvM, WeakHandler.IHandler {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f12989t = 0;
    public View a;
    public SwitchModeFrameLayout b;
    public PinchImageView c;
    public PreviewBoxView d;
    public ImageView e;
    public View f;
    public DmtTextView g;
    public DmtTextView h;
    public DmtStatusView i;
    public Bitmap j;
    public Rect k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC539290Kyi f12990m = new Runnable() { // from class: X.0Kyi
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            PreviewBoxView previewBoxView = this.a.d;
            if (previewBoxView != null) {
                previewBoxView.LIZIZ();
            }
        }
    };
    public boolean n = true;
    public C537200KvL o;
    public TeenUserPresenter p;
    public int q;
    public int r;
    public float s;

    @Override // X.C0L5O
    public final void onAllUpdateFinish(boolean z) {
    }

    @Override // X.ActivityC1298470jmk, com.bytedance.ies.uikit.base.AbsActivity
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

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.pr.edi2.cro2.TeenProfileCoverCropActivity", "com_ss_android_ugc_aweme_teen_profile_editprofile_crop_TeenProfileCoverCropActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.pr.edi2.cro2.TeenProfileCoverCropActivity", "com_ss_android_ugc_aweme_teen_profile_editprofile_crop_TeenProfileCoverCropActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC537210KvM
    public final void LJJIJLIJ(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        DmtStatusView dmtStatusView = this.i;
        Intrinsics.checkNotNull(dmtStatusView);
        dmtStatusView.setVisibility(8);
        C819590Vyk.LJFF(this, exc, R.string.__res_0x7f1189e1);
        CrashlyticsWrapper.logException(exc);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj = msg.obj;
        if (obj instanceof Exception) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
            C819590Vyk.LJFF(this, (Throwable) obj, R.string.__res_0x7f11891f);
        } else {
            if (!(obj instanceof TeenUserSelf)) {
                return;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf");
            C1305620jyH.LIZIZ.updateCurrentUser((TeenUserSelf) obj);
            finish();
        }
    }

    public final void onViewClicked(View view) {
        PinchImageView pinchImageView = this.c;
        if (pinchImageView != null && pinchImageView.getPinchMode() == 0) {
            int id = view.getId();
            if (id == R.id.tv_cancel) {
                finish();
            } else {
                if (id != R.id.tv_confirm) {
                    return;
                }
                DmtStatusView dmtStatusView = this.i;
                Intrinsics.checkNotNull(dmtStatusView);
                dmtStatusView.showLoading();
                Task.callInBackground(new ACallableS399S0100000_12(this, 38)).continueWith(new AContinuationS663S0100000_12(this, 27), Task.UI_THREAD_EXECUTOR);
            }
        }
    }

    @Override // X.InterfaceC537210KvM
    public final void LJJIIZI(AvatarUri avatarUri) {
        if (this.p != null && avatarUri != null) {
            HashMap map = new HashMap();
            map.put("cover_uri", avatarUri.getUri());
            map.put("cover_source", String.valueOf(this.r));
            TeenUserPresenter teenUserPresenter = this.p;
            if (teenUserPresenter != null) {
                teenUserPresenter.LIZ(10, map);
                return;
            }
            return;
        }
        DmtStatusView dmtStatusView = this.i;
        Intrinsics.checkNotNull(dmtStatusView);
        dmtStatusView.setVisibility(8);
        DmtToast.makeNeutralToast(this, getString(R.string.__res_0x7f1189e1)).show();
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = TeenProfileCoverCropActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d36a2);
        this.a = findViewById(R.id.title_bar);
        this.b = (SwitchModeFrameLayout) findViewById(R.id.ffm);
        this.c = (PinchImageView) findViewById(R.id.b3);
        this.d = (PreviewBoxView) findViewById(R.id.mtw);
        this.g = (DmtTextView) findViewById(R.id.tv_cancel);
        this.h = (DmtTextView) findViewById(R.id.tv_confirm);
        this.i = (DmtStatusView) findViewById(R.id.uje);
        this.e = (ImageView) findViewById(R.id.my2);
        this.f = findViewById(R.id.my3);
        DmtTextView dmtTextView = this.g;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 4565));
        }
        DmtTextView dmtTextView2 = this.h;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS40S0100000_2(this, 4566));
        }
        String stringExtra = getIntent().getStringExtra("cover_url");
        this.r = getIntent().getIntExtra("cover_source", 0);
        if (TextUtils.isEmpty(stringExtra)) {
            finish();
        } else {
            this.q = (int) (UIUtils.getScreenHeight(this) * 0.3f);
            Bitmap bitmapRotateBitmap = BitmapUtils.rotateBitmap(BitmapUtils.getBitmapFromSD(stringExtra, 1080, 1080), BitmapUtils.readPictureDegree(stringExtra));
            this.j = bitmapRotateBitmap;
            PinchImageView pinchImageView = this.c;
            if (pinchImageView != null) {
                pinchImageView.setImageBitmap(bitmapRotateBitmap);
            }
            ImageView imageView = this.e;
            Intrinsics.checkNotNull(imageView);
            imageView.setImageResource(R.drawable.__res_0x7f085e65);
            View fakeShelterTop = this.f;
            Intrinsics.checkNotNull(fakeShelterTop);
            Intrinsics.checkNotNullParameter(fakeShelterTop, "fakeShelterTop");
            fakeShelterTop.setVisibility(0);
            PreviewBoxView previewBoxView = this.d;
            if (previewBoxView != null) {
                previewBoxView.setTopOffset(this.q);
            }
            PreviewBoxView previewBoxView2 = this.d;
            if (previewBoxView2 != null) {
                previewBoxView2.k = new C0L2Q() { // from class: X.0Kyj
                    @Override // X.C0L2Q
                    public final void LIZ() {
                        ImageView imageView2 = this.LIZ.e;
                        Intrinsics.checkNotNull(imageView2);
                        imageView2.setAlpha(0.0f);
                        View view = this.LIZ.f;
                        Intrinsics.checkNotNull(view);
                        view.setAlpha(0.0f);
                    }

                    @Override // X.C0L2Q
                    public final void LIZIZ(float f) {
                        boolean z;
                        Context context;
                        int iLJIILIIL;
                        TeenProfileCoverCropActivity teenProfileCoverCropActivity = this.LIZ;
                        if (teenProfileCoverCropActivity.s == 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            int screenWidth = UIUtils.getScreenWidth(teenProfileCoverCropActivity.getApplicationContext());
                            if (screenWidth * 2 <= UIUtils.getScreenHeight(teenProfileCoverCropActivity.getApplicationContext())) {
                                iLJIILIIL = C14HE.LJIILIIL(teenProfileCoverCropActivity.getApplicationContext());
                            } else {
                                iLJIILIIL = 0;
                            }
                            teenProfileCoverCropActivity.s = ((UIUtils.getScreenWidth(teenProfileCoverCropActivity.getApplicationContext()) / 3.0f) + (iLJIILIIL / 2.0f)) / screenWidth;
                        }
                        Context context2 = null;
                        if (!teenProfileCoverCropActivity.l && teenProfileCoverCropActivity.k != null) {
                            ImageView imageView2 = teenProfileCoverCropActivity.e;
                            Intrinsics.checkNotNull(imageView2);
                            ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            PreviewBoxView previewBoxView3 = teenProfileCoverCropActivity.d;
                            if (previewBoxView3 != null) {
                                context = previewBoxView3.getContext();
                            } else {
                                context = null;
                            }
                            int iDip2Px = (int) UIUtils.dip2Px(context, 16.0f);
                            float f2 = teenProfileCoverCropActivity.q;
                            Intrinsics.checkNotNull(teenProfileCoverCropActivity.k);
                            float fWidth = (f2 + (r0.width() * teenProfileCoverCropActivity.s)) - UIUtils.dip2Px(teenProfileCoverCropActivity, 16.0f);
                            Rect windowRect = teenProfileCoverCropActivity.k;
                            Intrinsics.checkNotNull(windowRect);
                            float f3 = teenProfileCoverCropActivity.s;
                            Intrinsics.checkNotNullParameter(windowRect, "windowRect");
                            marginLayoutParams.setMargins(iDip2Px, (int) (fWidth + ((windowRect.height() - (windowRect.width() * f3)) / 2.0f)), iDip2Px, 0);
                            ImageView imageView3 = teenProfileCoverCropActivity.e;
                            Intrinsics.checkNotNull(imageView3);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, marginLayoutParams);
                            ImageView imageView4 = teenProfileCoverCropActivity.e;
                            Intrinsics.checkNotNull(imageView4);
                            imageView4.requestLayout();
                            teenProfileCoverCropActivity.l = true;
                        }
                        if (teenProfileCoverCropActivity.k != null) {
                            View view = teenProfileCoverCropActivity.f;
                            Intrinsics.checkNotNull(view);
                            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                            PreviewBoxView previewBoxView4 = teenProfileCoverCropActivity.d;
                            if (previewBoxView4 != null) {
                                context2 = previewBoxView4.getContext();
                            }
                            int iDip2Px2 = (int) UIUtils.dip2Px(context2, 16.0f);
                            Rect rect = teenProfileCoverCropActivity.k;
                            Intrinsics.checkNotNull(rect);
                            float fHeight = rect.height();
                            Intrinsics.checkNotNull(teenProfileCoverCropActivity.k);
                            marginLayoutParams2.height = (int) ((fHeight - (r0.width() * teenProfileCoverCropActivity.s)) / 2.0f);
                            marginLayoutParams2.setMargins(iDip2Px2, teenProfileCoverCropActivity.q, iDip2Px2, 0);
                            View view2 = teenProfileCoverCropActivity.f;
                            Intrinsics.checkNotNull(view2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams2);
                            View view3 = teenProfileCoverCropActivity.f;
                            Intrinsics.checkNotNull(view3);
                            view3.requestLayout();
                            teenProfileCoverCropActivity.l = true;
                        }
                        ImageView imageView5 = this.LIZ.e;
                        Intrinsics.checkNotNull(imageView5);
                        imageView5.setAlpha(f);
                        View view4 = this.LIZ.f;
                        Intrinsics.checkNotNull(view4);
                        view4.setAlpha(f / 2.0f);
                    }
                };
            }
            SwitchModeFrameLayout switchModeFrameLayout = this.b;
            if (switchModeFrameLayout != null) {
                switchModeFrameLayout.setIntercepter(new C08LP() { // from class: X.0Kyh
                    @Override // X.C08LP, X.C08LO
                    public void onInterceptTouchEvent(MotionEvent motionEvent) {
                        Rect visibleRect;
                        if (motionEvent != null) {
                            if (motionEvent.getAction() == 0) {
                                PreviewBoxView previewBoxView3 = this.LIZ.d;
                                if (previewBoxView3 != null) {
                                    previewBoxView3.LIZ();
                                }
                                TeenProfileCoverCropActivity teenProfileCoverCropActivity = this.LIZ;
                                if (teenProfileCoverCropActivity.n) {
                                    PreviewBoxView previewBoxView4 = teenProfileCoverCropActivity.d;
                                    if (previewBoxView4 != null) {
                                        TimonTransmit.android_view_View_removeCallbacks(previewBoxView4, teenProfileCoverCropActivity.f12990m);
                                    }
                                    this.LIZ.n = false;
                                    return;
                                }
                                return;
                            }
                            if (motionEvent.getAction() != 1) {
                                return;
                            }
                            TeenProfileCoverCropActivity teenProfileCoverCropActivity2 = this.LIZ;
                            if (teenProfileCoverCropActivity2.k == null) {
                                PreviewBoxView previewBoxView5 = teenProfileCoverCropActivity2.d;
                                if (previewBoxView5 != null) {
                                    visibleRect = previewBoxView5.getVisibleRect();
                                } else {
                                    visibleRect = null;
                                }
                                teenProfileCoverCropActivity2.k = visibleRect;
                            }
                            PreviewBoxView previewBoxView6 = this.LIZ.d;
                            if (previewBoxView6 == null) {
                                return;
                            }
                            previewBoxView6.LIZIZ();
                        }
                    }
                });
            }
            PreviewBoxView previewBoxView3 = this.d;
            if (previewBoxView3 != null) {
                previewBoxView3.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Kyg
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        Rect visibleRect;
                        TeenProfileCoverCropActivity teenProfileCoverCropActivity = this.a;
                        if (teenProfileCoverCropActivity.k == null) {
                            PreviewBoxView previewBoxView4 = teenProfileCoverCropActivity.d;
                            if (previewBoxView4 != null) {
                                visibleRect = previewBoxView4.getVisibleRect();
                            } else {
                                visibleRect = null;
                            }
                            teenProfileCoverCropActivity.k = visibleRect;
                            TeenProfileCoverCropActivity teenProfileCoverCropActivity2 = this.a;
                            PinchImageView pinchImageView2 = teenProfileCoverCropActivity2.c;
                            if (pinchImageView2 != null) {
                                pinchImageView2.setDisplayWindowRect(teenProfileCoverCropActivity2.k);
                            }
                        }
                    }
                });
            }
            DmtStatusView dmtStatusView = this.i;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(this));
            }
            PreviewBoxView previewBoxView4 = this.d;
            if (previewBoxView4 != null) {
                TimonTransmit.android_view_View_postDelayed(previewBoxView4, this.f12990m, 1000L);
            }
        }
        C537200KvL c537200KvL = new C537200KvL();
        this.o = c537200KvL;
        c537200KvL.b = this;
        TeenUserPresenter teenUserPresenter = new TeenUserPresenter(0);
        this.p = teenUserPresenter;
        teenUserPresenter.LIZ = this;
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(this);
        View view = this.a;
        Intrinsics.checkNotNull(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = statusBarHeight;
        View view2 = this.a;
        Intrinsics.checkNotNull(view2);
        view2.requestLayout();
    }

    @Override // X.C0L5O
    public final void onUserUpdateFailed(Exception exc, int i) {
        if (isViewValid() && this.p != null) {
            C819590Vyk.LJFF(this, exc, R.string.__res_0x7f11891f);
            DmtStatusView dmtStatusView = this.i;
            Intrinsics.checkNotNull(dmtStatusView);
            dmtStatusView.setVisibility(8);
        }
    }

    @Override // X.C0L5O
    public final void onHitIllegalMsg(String str, boolean z) {
        if (!isViewValid()) {
            return;
        }
        DmtStatusView dmtStatusView = this.i;
        if (dmtStatusView != null) {
            Intrinsics.checkNotNull(dmtStatusView);
            dmtStatusView.reset();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        DmtToast.makeNeutralToast(getApplicationContext(), str).show();
        if (z) {
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenProfileCoverCropActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.C0L5O
    public final void onUserUpdateSuccess(User data, int i, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!isViewValid()) {
            return;
        }
        if (!StringUtilsKt.isNonNullOrEmpty(str)) {
            str = getString(R.string.__res_0x7f1189d8);
        }
        DmtToast.makeNeutralToast(getApplicationContext(), str).show();
        DmtStatusView dmtStatusView = this.i;
        Intrinsics.checkNotNull(dmtStatusView);
        dmtStatusView.setVisibility(8);
        C1305620jyH.LIZIZ.queryUser(null, null);
        finish();
    }
}
