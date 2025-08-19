package com.ss.android.ugc.closefriends.camera.ui.imcamera;

import X.AnonymousClass0430;
import X.C0HHW;
import X.C0XNL;
import X.C1404370mXY;
import X.C1473905j4;
import X.C1771210w5E;
import X.C1771280w5L;
import X.C1771320w5P;
import X.C1771330w5Q;
import X.C1771650w5w;
import X.C1771850w6G;
import X.C1772870w7u;
import X.C1773040w8B;
import X.C1773110w8I;
import X.C1773990w9i;
import X.C1795780wir;
import X.C706770RhA;
import X.InterfaceC1771180w5B;
import Y.AConsumerS122S0100000_35;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS191S0100000_3;
import Y.AUListenerS219S0100000_35;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.runtime.ab.abtest.IMChangePicCameraPermissionSplitSetting;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.RoundedFrameLayout;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.TouchDelegateFrameLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.camera.IMomentCamera;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraCaptureController;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback;
import com.ss.android.ugc.aweme.services.camera.MomentCameraFacing;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.aweme.services.camera.PublishMediaType;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel;
import com.ss.android.ugc.closefriends.camera.shoot.CameraPrecondition;
import com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraController;
import com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraLifeManager;
import com.ss.android.ugc.closefriends.camera.shoot.MomentShootViewModel;
import com.ss.android.ugc.closefriends.camera.shoot.album.MomentAlbumWidget;
import com.ss.android.ugc.closefriends.camera.shoot.beauty.MomentBeautyWidget;
import com.ss.android.ugc.closefriends.camera.shoot.effect.MomentFilterWidget;
import com.ss.android.ugc.closefriends.camera.shoot.gesture.MomentCameraGestureLayout;
import com.ss.android.ugc.closefriends.camera.ui.MomentCameraOpenFrameWidget;
import com.ss.android.ugc.closefriends.camera.ui.MomentShootButtonView;
import com.ss.android.ugc.closefriends.camera.ui.ShootBottomActionLayout;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImShootView;
import com.ss.android.ugc.closefriends.camera.utils.CloseUtils;
import com.ss.android.ugc.closefriends.camera.viewmodel.MomentCameraStageViewModel;
import com.ss.android.ugc.closefriends.recorder.MomentCamera;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class ImShootView extends FrameLayout implements LifecycleOwner, InterfaceC1771180w5B {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public MomentFilterWidget D;
    public MomentBeautyWidget E;
    public MomentAlbumWidget F;
    public final Integer G;
    public final boolean H;
    public final ImShootView$recordCallback$1 I;
    public final IMomentCameraImCallback a;
    public Map<Integer, View> b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final RandomAnimViewModel i;
    public boolean j;
    public MomentShootViewModel k;
    public C1771280w5L l;

    /* renamed from: m, reason: collision with root package name */
    public MomentCameraStageViewModel f13787m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public Fragment q;
    public C1771210w5E r;
    public final CameraPrecondition s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13788t;
    public final C1771320w5P u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.InterfaceC1770920w4l
    public View getRootContainerView() {
        return this;
    }

    @Override // X.InterfaceC1771180w5B
    public void setViewBackgroundColor(int i) {
    }

    public View getBottomActionView() {
        return this.u.LIZ;
    }

    public final ImageView getBtnAlbum() {
        return LIZ();
    }

    private final FrameLayout getBottomContainer() {
        return (FrameLayout) this.C.getValue();
    }

    private final ImageView getIvFrameHolder() {
        return (ImageView) this.A.getValue();
    }

    private final View getPermissionGuideLayout() {
        return (View) this.z.getValue();
    }

    private final View getPreviewActionLayout() {
        return (View) this.y.getValue();
    }

    private final MomentPublishViewModel getPublishViewModel() {
        return (MomentPublishViewModel) this.p.getValue();
    }

    private final C1771650w5w getTopNavigationBarViewModel() {
        return (C1771650w5w) this.o.getValue();
    }

    public final C1404370mXY getCameraActivityViewModel() {
        return (C1404370mXY) this.n.getValue();
    }

    public final TouchDelegateFrameLayout getCameraContainer() {
        Object value = this.f13788t.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TouchDelegateFrameLayout) value;
    }

    public final CloseFriendsCameraController getCameraController() {
        MomentShootViewModel momentShootViewModel = this.k;
        if (momentShootViewModel != null) {
            return momentShootViewModel.l;
        }
        return null;
    }

    public final MomentCameraGestureLayout getGestureView() {
        return (MomentCameraGestureLayout) this.B.getValue();
    }

    public final TextView getTvPrefix() {
        return (TextView) this.x.getValue();
    }

    public final TextView getTvProgress() {
        return (TextView) this.w.getValue();
    }

    public final TextView getTvZoom() {
        return (TextView) this.v.getValue();
    }

    public final int getCameraContainerTop() {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(LJIIJJI(R.id.iwu), iArr);
        return iArr[1];
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        Lifecycle lifecycle;
        Fragment fragment = this.q;
        if (fragment == null || (lifecycle = fragment.getLifecycle()) == null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Lifecycle lifecycle2 = ((ComponentActivity) context).getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
            return lifecycle2;
        }
        return lifecycle;
    }

    public final String LJIIL() {
        MomentCameraFacing value;
        boolean z;
        int i;
        MutableLiveData<MomentCameraFacing> mutableLiveData;
        MomentShootViewModel momentShootViewModel = this.k;
        if (momentShootViewModel != null && (mutableLiveData = momentShootViewModel.h) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (value == MomentCameraFacing.FRONT) {
            z = true;
        } else {
            z = false;
        }
        Context context = getContext();
        if (z) {
            i = R.string.__res_0x7f1123a3;
        } else {
            i = R.string.__res_0x7f1123a4;
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final boolean LJIILIIL() {
        Application applicationLIZ = CukaieManifest.LIZ();
        if (this.f && !IMChangePicCameraPermissionSplitSetting.LIZ()) {
            if (CloseUtils.LIZLLL(applicationLIZ) && CloseUtils.LIZJ(applicationLIZ)) {
                return true;
            }
            return false;
        }
        return CloseUtils.LIZLLL(applicationLIZ);
    }

    public final ImageView getBtnBeauty() {
        Integer num;
        Activity activity;
        C1771650w5w topNavigationBarViewModel = getTopNavigationBarViewModel();
        if (topNavigationBarViewModel == null || (num = topNavigationBarViewModel.b) == null) {
            return null;
        }
        int iIntValue = num.intValue();
        Context context = getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return null;
        }
        return (ImageView) activity.findViewById(iIntValue);
    }

    public final ImageView getBtnFlashLight() {
        Integer num;
        Activity activity;
        C1771650w5w topNavigationBarViewModel = getTopNavigationBarViewModel();
        if (topNavigationBarViewModel == null || (num = topNavigationBarViewModel.a) == null) {
            return null;
        }
        int iIntValue = num.intValue();
        Context context = getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return null;
        }
        return (ImageView) activity.findViewById(iIntValue);
    }

    public final ImageView getTopSwitchBtn() {
        Integer num;
        Activity activity;
        C1771650w5w topNavigationBarViewModel = getTopNavigationBarViewModel();
        if (topNavigationBarViewModel == null || (num = topNavigationBarViewModel.c) == null) {
            return null;
        }
        int iIntValue = num.intValue();
        Context context = getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return null;
        }
        return (ImageView) activity.findViewById(iIntValue);
    }

    public final void LJIILLIIL() {
        float f;
        boolean zLJIILIIL = LJIILIIL();
        boolean z = !zLJIILIIL;
        this.j = z;
        View previewActionLayout = getPreviewActionLayout();
        if (previewActionLayout != null) {
            C1772870w7u.LJIILIIL(previewActionLayout, zLJIILIIL);
        }
        View permissionGuideLayout = getPermissionGuideLayout();
        if (permissionGuideLayout != null) {
            C1772870w7u.LJIILIIL(permissionGuideLayout, z);
        }
        for (View view : LJ()) {
            if (view != null) {
                if (zLJIILIIL) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                view.setAlpha(f);
                view.setEnabled(zLJIILIIL);
            }
        }
    }

    @Override // X.InterfaceC1771180w5B
    public final void LJIIIIZZ() {
        MomentPageStage momentPageStage;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MomentPageStage momentPageStage2 = null;
        if (CloseUtils.LIZLLL(context) && (getContext() instanceof FragmentActivity)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._35__res_0x7f0ac371);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.style.StyleTextView");
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.TextReverse));
            textView.setClickable(false);
            MomentCameraStageViewModel momentCameraStageViewModel = this.f13787m;
            if (momentCameraStageViewModel != null) {
                momentPageStage = momentCameraStageViewModel.b;
            } else {
                momentPageStage = null;
            }
            if (momentPageStage == MomentPageStage.SHOOT && LJIILIIL()) {
                LJIILLIIL();
                LJIILL("permission grant");
            }
        }
        if (this.f) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            if (CloseUtils.LIZJ(context2) && (getContext() instanceof FragmentActivity)) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._359_res_0x7f0ac36f);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.style.StyleTextView");
                TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.TextReverse));
                textView2.setClickable(false);
                MomentCameraStageViewModel momentCameraStageViewModel2 = this.f13787m;
                if (momentCameraStageViewModel2 != null) {
                    momentPageStage2 = momentCameraStageViewModel2.b;
                }
                if (momentPageStage2 == MomentPageStage.SHOOT && LJIILIIL()) {
                    LJIILLIIL();
                    LJIILL("permission grant");
                }
            }
        }
    }

    @Override // X.InterfaceC1771180w5B
    public final void LJIIIZ() throws Resources.NotFoundException {
        View bottomView;
        MomentPageStage momentPageStage;
        ImageView btnAlbum;
        PublishMediaType sourceType;
        MomentPublishViewModel publishViewModel;
        MomentAlbumWidget momentAlbumWidget;
        MomentShootInfo momentShootInfo;
        if (this.d) {
            MomentCameraStageViewModel momentCameraStageViewModel = this.f13787m;
            Fragment fragment = null;
            if (momentCameraStageViewModel != null) {
                momentPageStage = momentCameraStageViewModel.b;
            } else {
                momentPageStage = null;
            }
            if (momentPageStage == MomentPageStage.SHOOT && (btnAlbum = getBtnAlbum()) != null && C1772870w7u.LJFF(btnAlbum)) {
                MomentAlbumWidget momentAlbumWidget2 = this.F;
                if (momentAlbumWidget2 != null) {
                    momentAlbumWidget2.LIZLLL();
                }
                MomentPublishViewModel publishViewModel2 = getPublishViewModel();
                if (publishViewModel2 != null && (momentShootInfo = publishViewModel2.d) != null) {
                    sourceType = momentShootInfo.getSourceType();
                } else {
                    sourceType = null;
                }
                if (sourceType == PublishMediaType.CONTENT_TYPE_UPLOAD_SINGLE_PICTURE && (publishViewModel = getPublishViewModel()) != null && !publishViewModel.g && (momentAlbumWidget = this.F) != null) {
                    Context context = getContext();
                    Fragment fragment2 = this.q;
                    if (fragment2 instanceof Fragment) {
                        fragment = fragment2;
                    }
                    momentAlbumWidget.LIZIZ(context, fragment, false);
                }
            }
        }
        if (getBottomContainer().getChildCount() <= 0) {
            IMomentCameraImCallback iMomentCameraImCallback = this.a;
            if (iMomentCameraImCallback != null && (bottomView = iMomentCameraImCallback.getBottomView(1)) != null) {
                getBottomContainer().addView(bottomView);
            }
            IMomentCameraImCallback iMomentCameraImCallback2 = this.a;
            if (iMomentCameraImCallback2 != null && Intrinsics.areEqual(iMomentCameraImCallback2.getValue("im_support_choose_send_more"), Boolean.TRUE)) {
                this.u.LIZ.setVisibility(4);
                TimonTransmit.android_view_View_post(this.u.LIZ, new Runnable() { // from class: X.0w5O
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int bottomViewBlockedHeight;
                        Integer num;
                        ImShootView imShootView = this.a;
                        IMomentCameraImCallback iMomentCameraImCallback3 = imShootView.a;
                        if (iMomentCameraImCallback3 != null) {
                            bottomViewBlockedHeight = iMomentCameraImCallback3.getBottomViewBlockedHeight();
                        } else {
                            bottomViewBlockedHeight = 0;
                        }
                        imShootView.u.LIZ.setVisibility(0);
                        if (bottomViewBlockedHeight != 0 && (num = imShootView.G) != null) {
                            C1772870w7u.LJIIJ(imShootView.u.LIZ, num.intValue() - bottomViewBlockedHeight);
                            imShootView.u.LIZ.requestLayout();
                        }
                    }
                });
            }
        }
    }

    public final void LJIILJJIL() {
        MomentShootButtonView momentShootButtonView;
        View viewLIZJ;
        MomentPageStage momentPageStage;
        View permissionGuideLayout = getPermissionGuideLayout();
        if (permissionGuideLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(permissionGuideLayout, new View.OnClickListener() { // from class: X.04iP
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1215004iP.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1215004iP viewOnClickListenerC1215004iP, View view) {
                    String simpleName;
                    viewOnClickListenerC1215004iP.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1215004iP.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.clo.cam1.ui.imc24.ImShootView$initAction$1", "com_ss_android_ugc_closefriends_camera_ui_imcamera_ImShootView$initAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MomentPageStage momentPageStage2 = null;
        if (CloseUtils.LIZLLL(context) && (getContext() instanceof FragmentActivity)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._35__res_0x7f0ac371);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.style.StyleTextView");
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.TextReverse));
            textView.setClickable(false);
            MomentCameraStageViewModel momentCameraStageViewModel = this.f13787m;
            if (momentCameraStageViewModel != null) {
                momentPageStage = momentCameraStageViewModel.b;
            } else {
                momentPageStage = null;
            }
            if (momentPageStage == MomentPageStage.SHOOT && LJIILIIL()) {
                LJIILLIIL();
                LJIILL("permission grant");
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._35__res_0x7f0ac371);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                C1772870w7u.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS919S0100000_35(this, 197));
            }
        }
        if (this.f && !IMChangePicCameraPermissionSplitSetting.LIZ()) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            if (CloseUtils.LIZJ(context2) && (getContext() instanceof FragmentActivity)) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._359_res_0x7f0ac36f);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.style.StyleTextView");
                TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.TextReverse));
                textView2.setClickable(false);
                MomentCameraStageViewModel momentCameraStageViewModel2 = this.f13787m;
                if (momentCameraStageViewModel2 != null) {
                    momentPageStage2 = momentCameraStageViewModel2.b;
                }
                if (momentPageStage2 == MomentPageStage.SHOOT && LJIILIIL()) {
                    LJIILLIIL();
                    LJIILL("permission grant");
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._359_res_0x7f0ac36f);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    C1772870w7u.LJIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._359_res_0x7f0ac36f);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                    C1772870w7u.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ALambdaS919S0100000_35(this, 198));
                }
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._359_res_0x7f0ac36f);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                C1772870w7u.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
            }
        }
        if (!this.f && (viewLIZJ = LIZJ()) != null) {
            viewLIZJ.setContentDescription(getContext().getString(R.string.__res_0x7f11239e));
            C1772870w7u.LJI(viewLIZJ, new ALambdaS919S0100000_35(this, 199));
        }
        C1795780wir.LIZ().LJIIIIZZ().LJIILIIL();
        View viewLIZJ2 = LIZJ();
        if ((viewLIZJ2 instanceof MomentShootButtonView) && (momentShootButtonView = (MomentShootButtonView) viewLIZJ2) != null) {
            momentShootButtonView.e = momentShootButtonView.c * momentShootButtonView.f;
            momentShootButtonView.invalidate();
        }
        ImageView btnFlashLight = getBtnFlashLight();
        if (btnFlashLight != null) {
            C1772870w7u.LJI(btnFlashLight, new ALambdaS508S0200000_35(this, btnFlashLight, 39));
        }
        if (this.e) {
            ImageView imageViewLIZIZ = LIZIZ();
            if (imageViewLIZIZ != null) {
                C1772870w7u.LJI(imageViewLIZIZ, new ALambdaS919S0100000_35(this, CameraPositionSearchWaitTime.DEFAULT));
            }
            ImageView topSwitchBtn = getTopSwitchBtn();
            if (topSwitchBtn != null) {
                topSwitchBtn.setContentDescription(LJIIL());
                C1772870w7u.LJI(topSwitchBtn, new ALambdaS919S0100000_35(this, 201));
            }
        } else {
            ImageView imageViewLIZLLL = LIZLLL();
            if (imageViewLIZLLL != null) {
                imageViewLIZLLL.setContentDescription(LJIIL());
                C1772870w7u.LJI(imageViewLIZLLL, new ALambdaS919S0100000_35(this, 202));
            }
        }
        TextView tvZoom = getTvZoom();
        if (tvZoom != null) {
            C1772870w7u.LIZ(tvZoom);
            C1772870w7u.LJI(tvZoom, new ALambdaS919S0100000_35(this, 203));
            ViewCompat.setAccessibilityDelegate(tvZoom, new AccessibilityDelegateCompat() { // from class: X.0wNE
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    String strReplace$default;
                    CharSequence text;
                    String string;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                    TextView tvZoom2 = this.a.getTvZoom();
                    if (tvZoom2 != null && (text = tvZoom2.getText()) != null && (string = text.toString()) != null) {
                        strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "×", "倍", false, 4, (Object) null);
                    } else {
                        strReplace$default = null;
                    }
                    info.setText(strReplace$default);
                }
            });
        }
    }

    public final View LJIIJJI(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.clo.cam1.ui.imc24.ImShootView", "com_ss_android_ugc_closefriends_camera_ui_imcamera_ImShootView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIZILJ(View view) {
        FragmentActivity fragmentActivity;
        String string;
        Disposable disposableSubscribe;
        MomentShootViewModel momentShootViewModel;
        CompositeDisposable compositeDisposable;
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.style.StyleTextView");
            StyleTextView styleTextView = (StyleTextView) view;
            CameraPrecondition cameraPrecondition = this.s;
            if (IMChangePicCameraPermissionSplitSetting.LIZ()) {
                string = getContext().getString(R.string.__res_0x7f1114bd);
            } else {
                string = getContext().getString(R.string.__res_0x7f1114bc);
            }
            Intrinsics.checkNotNull(string);
            cameraPrecondition.getClass();
            Observable observableObserveOn = CameraPrecondition.LIZ(fragmentActivity, "android.permission.RECORD_AUDIO", string).observeOn(AndroidSchedulers.mainThread());
            if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS122S0100000_35(new ALambdaS508S0200000_35(this, styleTextView, 40), 31), new AConsumerS122S0100000_35(AFLambdaS393S0000000_35.get$arr$(77), 31))) != null && (momentShootViewModel = this.k) != null && (compositeDisposable = momentShootViewModel.n) != null) {
                compositeDisposable.add(disposableSubscribe);
            }
        }
    }

    @Override // X.InterfaceC1771180w5B
    public final void LIZ(boolean z) {
        Pair pair;
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        Float fValueOf4;
        C1771320w5P shootActionLayout = this.u;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pem);
        Intrinsics.checkNotNullParameter(shootActionLayout, "shootActionLayout");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showShootTranslateAnim, enter:");
        sb.append(z);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        View viewLIZJ = shootActionLayout.LIZJ();
        if (viewLIZJ != null) {
            if (z) {
                pair = TuplesKt.to(Float.valueOf(0.6f), Float.valueOf(1.0f));
            } else {
                pair = TuplesKt.to(Float.valueOf(1.0f), Float.valueOf(0.6f));
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(viewLIZJ, 329));
            valueAnimatorOfFloat.setInterpolator(new C1773990w9i());
            valueAnimatorOfFloat.setDuration(250L);
            if (z) {
                fValueOf = Float.valueOf(0.0f);
                fValueOf2 = Float.valueOf(1.0f);
            } else {
                fValueOf = Float.valueOf(1.0f);
                fValueOf2 = Float.valueOf(0.0f);
            }
            Pair pair2 = TuplesKt.to(fValueOf, fValueOf2);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(((Number) pair2.getFirst()).floatValue(), ((Number) pair2.getSecond()).floatValue());
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS219S0100000_35(shootActionLayout, 6));
            valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat2.setDuration(250L);
            if (z) {
                fValueOf3 = Float.valueOf(0.0f);
                fValueOf4 = Float.valueOf(1.0f);
            } else {
                fValueOf3 = Float.valueOf(1.0f);
                fValueOf4 = Float.valueOf(0.0f);
            }
            Pair pair3 = TuplesKt.to(fValueOf3, fValueOf4);
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(((Number) pair3.getFirst()).floatValue(), ((Number) pair3.getSecond()).floatValue());
            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS189S0100000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 328));
            valueAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat3.setDuration(250L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
            animatorSet.start();
        }
    }

    public final void LJIILL(String str) {
        int i;
        int i2;
        MomentCamera momentCamera;
        View cameraView;
        CloseFriendsCameraController closeFriendsCameraController;
        MomentShootViewModel momentShootViewModel = this.k;
        if (momentShootViewModel != null && momentShootViewModel.l != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("camera already init, skip, ");
            sb.append(str);
            C1771850w6G.LJII(StringBuilderCache.release(sb));
            return;
        }
        C1404370mXY cameraActivityViewModel = getCameraActivityViewModel();
        if (cameraActivityViewModel != null && cameraActivityViewModel.Yk1()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("camera already disable, skip init, ");
            sb2.append(str);
            C1771850w6G.LJII(StringBuilderCache.release(sb2));
            return;
        }
        C1771850w6G.LJIIIZ("shoot page, init camera");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("init camera, ");
        sb3.append(str);
        C1771850w6G.LJII(StringBuilderCache.release(sb3));
        MomentShootViewModel momentShootViewModel2 = this.k;
        if (momentShootViewModel2 != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            momentShootViewModel2.dl1(context, this, this.I);
        }
        MomentShootViewModel momentShootViewModel3 = this.k;
        if (momentShootViewModel3 != null) {
            momentShootViewModel3.f13780m = this.r;
        }
        C1771210w5E c1771210w5E = this.r;
        if (c1771210w5E != null) {
            c1771210w5E.c = getCameraController();
        }
        C1771210w5E c1771210w5E2 = this.r;
        if (c1771210w5E2 != null && this.D == null) {
            FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iwz);
            MomentFilterWidget momentFilterWidget = new MomentFilterWidget(this, c1771210w5E2);
            this.D = momentFilterWidget;
            Intrinsics.checkNotNull(frameLayout);
            momentFilterWidget.LIZIZ(frameLayout);
        }
        C1771210w5E c1771210w5E3 = this.r;
        if (c1771210w5E3 != null) {
            ImageView btnBeauty = getBtnBeauty();
            if (this.E == null && this.c && btnBeauty != null) {
                MomentBeautyWidget momentBeautyWidget = new MomentBeautyWidget(this, c1771210w5E3);
                this.E = momentBeautyWidget;
                momentBeautyWidget.LIZ(btnBeauty);
            }
        }
        MomentCameraGestureLayout gestureView = getGestureView();
        Intrinsics.checkNotNullExpressionValue(gestureView, "<get-gestureView>(...)");
        final C1773110w8I c1773110w8I = new C1773110w8I(gestureView);
        C1771210w5E c1771210w5E4 = this.r;
        MomentCamera momentCamera2 = null;
        if (c1771210w5E4 != null && (closeFriendsCameraController = c1771210w5E4.c) != null) {
            momentCamera2 = closeFriendsCameraController.a;
        }
        c1773110w8I.LJ = momentCamera2;
        getGestureView().setGestureListener(new AnonymousClass0430() { // from class: X.0w8J
            @Override // X.AnonymousClass0430
            public final void onSingleTap(float f, float f2) {
                FrameLayout.LayoutParams layoutParams;
                IMomentCameraCaptureController iMomentCameraCaptureControllerCaptureController;
                final C1773110w8I c1773110w8I2 = c1773110w8I;
                int i3 = (int) f;
                int i4 = (int) f2;
                c1773110w8I2.getClass();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onTap ");
                sb4.append(i3);
                sb4.append(", ");
                sb4.append(i4);
                C1771850w6G.LJII(StringBuilderCache.release(sb4));
                IMomentCamera iMomentCamera = c1773110w8I2.LJ;
                if (iMomentCamera != null && (iMomentCameraCaptureControllerCaptureController = iMomentCamera.captureController()) != null) {
                    iMomentCameraCaptureControllerCaptureController.focusAtPoint(c1773110w8I2.LIZ.getWidth(), c1773110w8I2.LIZ.getHeight(), c1773110w8I2.LIZIZ, i3, i4);
                }
                AnimatorSet animatorSet = c1773110w8I2.LJFF;
                if (animatorSet != null) {
                    animatorSet.end();
                }
                ViewGroup.LayoutParams layoutParams2 = c1773110w8I2.LIZJ.getLayoutParams();
                if (!(layoutParams2 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams2) == null) {
                    int i5 = C1773110w8I.LJI;
                    layoutParams = new FrameLayout.LayoutParams(i5, i5);
                }
                int i6 = C1773110w8I.LJI / 2;
                layoutParams.setMarginStart(i3 - i6);
                layoutParams.topMargin = i4 - i6;
                if (!c1773110w8I2.LIZLLL) {
                    c1773110w8I2.LIZJ.setImageResource(R.drawable.__res_0x7f081e48);
                    c1773110w8I2.LIZJ.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    c1773110w8I2.LIZ.addView(c1773110w8I2.LIZJ, layoutParams);
                    c1773110w8I2.LIZLLL = true;
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1773110w8I2.LIZJ, layoutParams);
                }
                C1772870w7u.LJIIL(c1773110w8I2.LIZJ);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1773110w8I2.LIZJ, (Property<ImageView, Float>) View.SCALE_X, 1.2f, 1.0f);
                objectAnimatorOfFloat.setDuration(400L);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c1773110w8I2.LIZJ, (Property<ImageView, Float>) View.SCALE_Y, 1.2f, 1.0f);
                objectAnimatorOfFloat2.setDuration(400L);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(c1773110w8I2.LIZJ, (Property<ImageView, Float>) View.ALPHA, 1.0f, 1.0f);
                objectAnimatorOfFloat3.setStartDelay(400L);
                objectAnimatorOfFloat3.setDuration(500L);
                objectAnimatorOfFloat.setInterpolator(new C1773140w8L());
                objectAnimatorOfFloat2.setInterpolator(new C1773140w8L());
                AnimatorSet animatorSet2 = new AnimatorSet();
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0w8K
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        C1772870w7u.LIZJ(c1773110w8I2.LIZJ);
                    }
                });
                animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                c1773110w8I2.LJFF = animatorSet2;
                animatorSet2.start();
            }
        });
        CloseFriendsCameraController cameraController = getCameraController();
        if (cameraController == null) {
            return;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        new CloseFriendsCameraLifeManager(context2, this, this.r, cameraController, getPublishViewModel(), LJIILIIL(), this.f, new ALambdaS866S0100000_35(this, 368)).LIZ(this.f13787m);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getCameraContainer());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        CloseFriendsCameraController cameraController2 = getCameraController();
        if (cameraController2 != null && (momentCamera = cameraController2.a) != null && (cameraView = momentCamera.getCameraView()) != null) {
            C1771850w6G.LJII("real add surface view");
            getCameraContainer().addView(cameraView, layoutParams);
        }
        CloseFriendsCameraController cameraController3 = getCameraController();
        if (cameraController3 != null) {
            cameraController3.b = getIvFrameHolder();
        }
        CloseFriendsCameraController cameraController4 = getCameraController();
        if (cameraController4 != null) {
            cameraController4.LJ(true, true, null);
        }
        if (this.f) {
            View viewLIZJ = LIZJ();
            if (viewLIZJ != null) {
                C1772870w7u.LIZJ(viewLIZJ);
            }
            setClipChildren(false);
            CloseFriendsCameraController cameraController5 = getCameraController();
            if (cameraController5 != null) {
                View bottomActionView = getBottomActionView();
                Intrinsics.checkNotNull(bottomActionView, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup container = (ViewGroup) bottomActionView;
                Intrinsics.checkNotNullParameter(container, "container");
                MomentCamera momentCamera3 = cameraController5.a;
                if (momentCamera3 != null) {
                    momentCamera3.addRecordProgressView(container);
                }
            }
        }
        ImageView btnFlashLight = getBtnFlashLight();
        if (btnFlashLight != null) {
            Context context3 = getContext();
            CloseFriendsCameraController cameraController6 = getCameraController();
            if (cameraController6 != null && cameraController6.f == 0) {
                i2 = R.string.__res_0x7f112370;
            } else {
                i2 = R.string.__res_0x7f112375;
            }
            btnFlashLight.setContentDescription(context3.getString(i2));
        }
        if (this.e) {
            ImageView imageViewLIZIZ = LIZIZ();
            if (imageViewLIZIZ != null) {
                imageViewLIZIZ.setContentDescription(getContext().getString(R.string.__res_0x7f11239d));
                return;
            }
            return;
        }
        ImageView imageViewLIZLLL = LIZLLL();
        if (imageViewLIZLLL == null) {
            return;
        }
        Context context4 = getContext();
        CloseFriendsCameraController cameraController7 = getCameraController();
        if (cameraController7 != null && cameraController7.LIZLLL()) {
            i = R.string.__res_0x7f1123a4;
        } else {
            i = R.string.__res_0x7f1123a3;
        }
        imageViewLIZLLL.setContentDescription(context4.getString(i));
    }

    public final void LJIJ(View view) {
        Boolean boolValueOf;
        boolean zLIZLLL;
        int i;
        AccessibilityManager accessibilityManager;
        int i2;
        Pair pair;
        CloseFriendsCameraController cameraController = getCameraController();
        Object systemService = null;
        if (cameraController != null) {
            boolValueOf = Boolean.valueOf(cameraController.LIZLLL());
        } else {
            boolValueOf = null;
        }
        C1773040w8B.LIZIZ();
        final TextView tvZoom = getTvZoom();
        CloseFriendsCameraController cameraController2 = getCameraController();
        if (cameraController2 != null) {
            zLIZLLL = cameraController2.LIZLLL();
        } else {
            zLIZLLL = true;
        }
        boolean z = !zLIZLLL;
        if (view != null) {
            view.animate().rotationBy(-180.0f).setDuration(300L);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -180.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS191S0100000_3(view, 49));
            valueAnimatorOfFloat.setInterpolator(new C1773990w9i());
            valueAnimatorOfFloat.setDuration(300L);
            if (z) {
                pair = TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(1.0f));
                if (tvZoom != null) {
                    C1772870w7u.LJIIL(tvZoom);
                }
            } else {
                pair = TuplesKt.to(Float.valueOf(1.0f), Float.valueOf(0.0f));
            }
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1((View) tvZoom, 330));
            if (!z) {
                Intrinsics.checkNotNull(valueAnimatorOfFloat2);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0w5R
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        View view2 = tvZoom;
                        if (view2 != null) {
                            C1772870w7u.LIZJ(view2);
                        }
                    }
                });
            }
            valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat2.setDuration(250L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            animatorSet.start();
        }
        MomentShootViewModel momentShootViewModel = this.k;
        if (momentShootViewModel != null) {
            momentShootViewModel.fl1();
        }
        Context context = getContext();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolValueOf, bool)) {
            i = R.string.__res_0x7f1123a3;
        } else {
            i = R.string.__res_0x7f1123a4;
        }
        view.setContentDescription(context.getString(i));
        setImportantForAccessibility(2);
        Context context2 = getContext();
        if (context2 != null) {
            systemService = context2.getSystemService("accessibility");
        }
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null && C0HHW.LIZ(accessibilityManager)) {
            Context context3 = getContext();
            if (Intrinsics.areEqual(boolValueOf, bool)) {
                i2 = R.string.__res_0x7f11237d;
            } else {
                i2 = R.string.__res_0x7f11237b;
            }
            C1473905j4.LIZ(this, context3.getString(i2));
            ThreadExtensionKt.LIZLLL(100L, new ALambdaS866S0100000_35(this, 375));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0206  */
    @Override // X.InterfaceC1771180w5B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(androidx.fragment.app.Fragment r10) {
        /*
            Method dump skipped, instructions count: 645
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.closefriends.camera.ui.imcamera.ImShootView.LIZIZ(androidx.fragment.app.Fragment):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0w5P, com.ss.android.ugc.closefriends.camera.ui.ShootBottomActionLayout] */
    public ImShootView(Context context, IMomentCameraImCallback iMomentCameraImCallback) {
        boolean zIsShowAlbum;
        boolean zEnableSendLocation;
        boolean zEnableVideo;
        Object value;
        boolean zBooleanValue;
        Object value2;
        boolean zBooleanValue2;
        boolean z;
        int i;
        String shootTitle;
        Activity activity;
        Intent intent;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Boolean bool;
        Boolean bool2;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = iMomentCameraImCallback;
        this.b = new LinkedHashMap();
        this.c = true;
        if (iMomentCameraImCallback != null) {
            zIsShowAlbum = iMomentCameraImCallback.isShowAlbum();
        } else {
            zIsShowAlbum = false;
        }
        this.d = zIsShowAlbum;
        if (iMomentCameraImCallback != null) {
            zEnableSendLocation = iMomentCameraImCallback.enableSendLocation();
        } else {
            zEnableSendLocation = false;
        }
        this.e = zEnableSendLocation;
        if (iMomentCameraImCallback != null) {
            zEnableVideo = iMomentCameraImCallback.enableVideo();
        } else {
            zEnableVideo = false;
        }
        this.f = zEnableVideo;
        if (iMomentCameraImCallback != null) {
            value = iMomentCameraImCallback.getValue("random_experiment_value");
        } else {
            value = null;
        }
        if ((value instanceof Boolean) && (bool2 = (Boolean) value) != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.g = zBooleanValue;
        if (iMomentCameraImCallback != null) {
            value2 = iMomentCameraImCallback.getValue("im_exchange_image_full");
        } else {
            value2 = null;
        }
        if ((value2 instanceof Boolean) && (bool = (Boolean) value2) != null) {
            zBooleanValue2 = bool.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        this.h = zBooleanValue2;
        this.i = C1771330w5Q.LIZ(context instanceof FragmentActivity ? (FragmentActivity) context : null);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(context, 365));
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(context, 376));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(context, 372));
        this.s = new CameraPrecondition();
        this.f13788t = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 366));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 379));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 378));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 377));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 371));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 370));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 369));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 367));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 364));
        if (C706770RhA.LJI(context) / C706770RhA.LJIIIZ(context) <= 1.8f) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        C1771850w6G.LJII("ImShootView init");
        View.inflate(context, R.layout.__res_0x7f0d1045, this);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y_x_res_0x7f0aa4ea);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        ?? r7 = new ShootBottomActionLayout(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) { // from class: X.0w5P
            @Override // com.ss.android.ugc.closefriends.camera.ui.ShootBottomActionLayout
            public final List<View> LJ() {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LIZJ(), LIZLLL()});
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view");
            }
        };
        this.u = r7;
        View view = r7.LIZ;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i = marginLayoutParams.topMargin;
        } else {
            i = 0;
        }
        this.G = Integer.valueOf(i);
        LJIILLIIL();
        CloseUtils.LJIIIIZZ((RoundedFrameLayout) LJIIJJI(R.id.iww));
        CloseUtils.LJIIIIZZ((RoundedFrameLayout) LJIIJJI(R.id.iwu));
        getCameraContainer().setOnInterceptTouchDelegate(AFLambdaS356S0000000_4.get$arr$(646));
        LJIILJJIL();
        Context context2 = getContext();
        if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && (intent = activity.getIntent()) != null) {
            boolean booleanExtra = intent.getBooleanExtra("need_frame_holder", false);
            FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iwx);
            if (booleanExtra && C1795780wir.LIZ().LJIIIIZZ().LJIIL() && CloseUtils.LIZLLL(CukaieManifest.LIZ())) {
                Intrinsics.checkNotNull(frameLayout);
                new MomentCameraOpenFrameWidget(frameLayout, this).LIZ();
            } else {
                Intrinsics.checkNotNull(frameLayout);
                C1772870w7u.LJIIIIZZ(frameLayout);
            }
        }
        if (z) {
            getTvPrefix().setVisibility(4);
        }
        getTvPrefix().setText((iMomentCameraImCallback == null || (shootTitle = iMomentCameraImCallback.getShootTitle()) == null) ? "" : shootTitle);
        ImageView btnAlbum = getBtnAlbum();
        if (btnAlbum != null) {
            btnAlbum.setVisibility(zIsShowAlbum ? 0 : 8);
        }
        if (z) {
            getTvPrefix().setVisibility(8);
        }
        if (zEnableSendLocation) {
            ImageView imageViewLIZIZ = r7.LIZIZ();
            if (imageViewLIZIZ != null) {
                C1772870w7u.LJIIL(imageViewLIZIZ);
            }
            ImageView imageViewLIZLLL = r7.LIZLLL();
            if (imageViewLIZLLL != null) {
                C1772870w7u.LIZJ(imageViewLIZLLL);
            }
            ImageView topSwitchBtn = getTopSwitchBtn();
            if (topSwitchBtn != null) {
                C1772870w7u.LJIIL(topSwitchBtn);
            }
        } else {
            ImageView imageViewLIZIZ2 = r7.LIZIZ();
            if (imageViewLIZIZ2 != null) {
                C1772870w7u.LIZJ(imageViewLIZIZ2);
            }
            ImageView imageViewLIZLLL2 = r7.LIZLLL();
            if (imageViewLIZLLL2 != null) {
                C1772870w7u.LJIIL(imageViewLIZLLL2);
            }
            ImageView topSwitchBtn2 = getTopSwitchBtn();
            if (topSwitchBtn2 != null) {
                C1772870w7u.LIZJ(topSwitchBtn2);
            }
        }
        this.I = new ImShootView$recordCallback$1(this);
    }
}
