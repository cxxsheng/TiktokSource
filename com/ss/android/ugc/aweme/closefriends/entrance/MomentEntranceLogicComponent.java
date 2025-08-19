package com.ss.android.ugc.aweme.closefriends.entrance;

import X.AbstractC694000R3z;
import X.AbstractC707570RiS;
import X.C0QR0;
import X.C0R03;
import X.C0R40;
import X.C1121080fAd;
import X.C1496380ovx;
import X.C1FYK;
import X.C1FYM;
import X.C2274291DtI;
import X.C428370GkC;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C689280Qu3;
import X.C707740Rij;
import X.InterfaceC383470Ety;
import X.InterfaceC429750GmQ;
import X.InterfaceC680210QfQ;
import X.InterfaceC686350QpK;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688480Qsl;
import X.InterfaceC688550Qss;
import X.InterfaceC689590QuY;
import X.InterfaceC692890Qzs;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.ActivityOptions;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.entrance.MomentEntranceLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class MomentEntranceLogicComponent extends LogicComponent<InterfaceC686350QpK> implements InterfaceC686350QpK, InterfaceC680210QfQ, InterfaceC429750GmQ {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final ObjectContainer a;
    public final MomentEntranceLogicComponent b;
    public final C680160QfL c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C689280Qu3 i;
    public final C680150QfK j;
    public final Lazy k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f8914m;
    public ValueAnimator n;
    public boolean o;
    public float p;
    public boolean q;
    public boolean r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f8915t;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C428370GkC.LIZJ(this);
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.f.getValue(this, u[4]);
    }

    public final C0R03 t0() {
        return (C0R03) this.i.getValue(this, u[7]);
    }

    public final void finish() {
        if (!C2274291DtI.LJ(this).isFinishing() && !C2274291DtI.LJ(this).isDestroyed()) {
            C2274291DtI.LJ(this).finish();
            C2274291DtI.LJ(this).overridePendingTransition(0, 0);
        }
    }

    @Override // X.InterfaceC429750GmQ
    public final void onFinish() {
        InterfaceC687510QrC interfaceC687510QrC;
        if (((Boolean) this.k.getValue()).booleanValue()) {
            C680160QfL c680160QfL = this.g;
            KProperty<?>[] kPropertyArr = u;
            InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[5]);
            if ((interfaceC689590QuY == null || !interfaceC689590QuY.gy()) && ((interfaceC687510QrC = (InterfaceC687510QrC) this.h.getValue(this, kPropertyArr[6])) == null || !interfaceC687510QrC.pX0())) {
                getCameraApiComponent().Kf1(C1496380ovx.LIZ("bpea-camera_tools_listen_ondestroy_release"), true, false);
            }
            C707740Rij.LIZIZ.LIZ(C2274291DtI.LJ(this));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MomentEntranceLogicComponent.class, "closeFriendsInviteApiComponent", "getCloseFriendsInviteApiComponent()Lcom/ss/android/ugc/aweme/closefriends/entrance/CloseFriendsInviteApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MomentEntranceLogicComponent.class, "callbackRegisterApi", "getCallbackRegisterApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/ActivityCallbackRegisterApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MomentEntranceLogicComponent.class, "recordLogic", "getRecordLogic()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(MomentEntranceLogicComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(MomentEntranceLogicComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(MomentEntranceLogicComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(MomentEntranceLogicComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(MomentEntranceLogicComponent.class, "gestureApiComponent", "getGestureApiComponent()Lcom/bytedance/creativex/recorder/gesture/api/GestureApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(MomentEntranceLogicComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl9);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        super.onCreate();
        C680150QfK c680150QfK = this.d;
        KProperty<?>[] kPropertyArr = u;
        ((InterfaceC688480Qsl) c680150QfK.getValue(this, kPropertyArr[1])).O4().LIZIZ(this);
        C428370GkC.LIZIZ(this);
        this.f8915t = ((InterfaceC688550Qss) this.e.getValue(this, kPropertyArr[2])).sJ();
        if (!((Boolean) this.k.getValue()).booleanValue()) {
            new C1FYK(C2274291DtI.LJFF(this), new C1FYM() { // from class: X.0Ric
                @Override // X.C1FYM
                public final void onMoveBegin(C1FYK detector, float f, float f2) {
                    Intrinsics.checkNotNullParameter(detector, "detector");
                }

                @Override // X.C1FYM
                public final void onMoveEnd(C1FYK detector) {
                    Intrinsics.checkNotNullParameter(detector, "detector");
                }

                @Override // X.C1FYM
                public final boolean onMove(C1FYK detector) {
                    float rawX;
                    Intrinsics.checkNotNullParameter(detector, "detector");
                    this.LIZ.u0(detector);
                    MomentEntranceLogicComponent momentEntranceLogicComponent = this.LIZ;
                    MotionEvent motionEvent = detector.LIZJ;
                    float rawY = -1.0f;
                    if (motionEvent != null) {
                        rawX = motionEvent.getRawX();
                    } else {
                        rawX = -1.0f;
                    }
                    MotionEvent motionEvent2 = detector.LIZJ;
                    if (motionEvent2 != null) {
                        rawY = motionEvent2.getRawY();
                    }
                    return momentEntranceLogicComponent.x0(rawX, rawY);
                }
            });
            whenReady(this, C0R03.class, new ALambdaS900S0100000_16(this, 229));
            Activity activity = C2274291DtI.LJ(this);
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (Build.VERSION.SDK_INT >= 30) {
                activity.setTranslucent(true);
            } else {
                try {
                    Method declaredMethod = Activity.class.getDeclaredMethod("getActivityOptions", new Class[0]);
                    if (declaredMethod != null) {
                        declaredMethod.setAccessible(true);
                    }
                    if (declaredMethod == null) {
                        objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
                    } else {
                        objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, activity, new Object[0]);
                    }
                    Class<?>[] declaredClasses = Activity.class.getDeclaredClasses();
                    Intrinsics.checkNotNullExpressionValue(declaredClasses, "getDeclaredClasses(...)");
                    Class<?> cls = null;
                    for (Class<?> cls2 : declaredClasses) {
                        String simpleName = cls2.getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                        if (StringsKt__StringsKt.contains$default((CharSequence) simpleName, (CharSequence) "TranslucentConversionListener", false, 2, (Object) null)) {
                            cls = cls2;
                        }
                    }
                    Method declaredMethod2 = Activity.class.getDeclaredMethod("convertToTranslucent", cls, ActivityOptions.class);
                    if (declaredMethod2 != null) {
                        declaredMethod2.setAccessible(true);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, activity, new Object[]{null, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke});
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.uti2.act21", "con1acttra10afl", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            activity.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        C0QR0 c0qr0 = (C0QR0) this.c.getValue(this, u[0]);
        if (c0qr0 != null) {
            c0qr0.show();
        }
    }

    public MomentEntranceLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZIZ(diContainer, C0QR0.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC688480Qsl.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC688550Qss.class);
        C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.i = new C689280Qu3(diContainer);
        this.j = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 247));
        this.l = -1.0f;
        this.f8914m = -1.0f;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handleCloseFriendsDialogEvent(C1121080fAd event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            C680160QfL c680160QfL = this.g;
            KProperty<?>[] kPropertyArr = u;
            InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[5]);
            if (interfaceC689590QuY != null && interfaceC689590QuY.gy()) {
                return;
            }
            InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.h.getValue(this, kPropertyArr[6]);
            if (interfaceC687510QrC != null && interfaceC687510QrC.pX0()) {
                return;
            }
            getCameraApiComponent().Kf1(C1496380ovx.LIZ("bpea-camera_tools_close_friends_dialog_release"), true, false);
            return;
        }
        if (!getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            return;
        }
        C680160QfL c680160QfL2 = this.g;
        KProperty<?>[] kPropertyArr2 = u;
        InterfaceC689590QuY interfaceC689590QuY2 = (InterfaceC689590QuY) c680160QfL2.getValue(this, kPropertyArr2[5]);
        if (interfaceC689590QuY2 != null && interfaceC689590QuY2.gy()) {
            return;
        }
        InterfaceC687510QrC interfaceC687510QrC2 = (InterfaceC687510QrC) this.h.getValue(this, kPropertyArr2[6]);
        if (interfaceC687510QrC2 != null && interfaceC687510QrC2.pX0()) {
            return;
        }
        getCameraApiComponent().CO0(C1496380ovx.LIZ("bpea-camera_tools_close_friends_dialog_open"), true);
    }

    public final boolean u0(C1FYK c1fyk) {
        float rawX;
        AbstractC707570RiS abstractC707570RiSFS0;
        AbstractC707570RiS abstractC707570RiSFS02;
        AbstractC707570RiS abstractC707570RiSFS03;
        AbstractC707570RiS abstractC707570RiSFS04;
        AbstractC707570RiS abstractC707570RiSFS05;
        AbstractC707570RiS abstractC707570RiSFS06;
        C0R03 c0r03T0 = t0();
        boolean z = false;
        if (c0r03T0 != null && (abstractC707570RiSFS06 = c0r03T0.FS0(1)) != null && abstractC707570RiSFS06.onMove(c1fyk)) {
            return true;
        }
        C0R03 c0r03T02 = t0();
        if (c0r03T02 != null && (abstractC707570RiSFS05 = c0r03T02.FS0(6)) != null && abstractC707570RiSFS05.onMove(c1fyk)) {
            return true;
        }
        C0R03 c0r03T03 = t0();
        if (c0r03T03 != null && (abstractC707570RiSFS04 = c0r03T03.FS0(16)) != null && abstractC707570RiSFS04.onMove(c1fyk)) {
            return true;
        }
        C0R03 c0r03T04 = t0();
        if (c0r03T04 != null && (abstractC707570RiSFS03 = c0r03T04.FS0(12)) != null && abstractC707570RiSFS03.onMove(c1fyk)) {
            return true;
        }
        C0R03 c0r03T05 = t0();
        if (c0r03T05 != null && (abstractC707570RiSFS02 = c0r03T05.FS0(9)) != null && abstractC707570RiSFS02.onMove(c1fyk)) {
            return true;
        }
        C0R03 c0r03T06 = t0();
        if (c0r03T06 != null && (abstractC707570RiSFS0 = c0r03T06.FS0(2)) != null && abstractC707570RiSFS0.onMove(c1fyk)) {
            return true;
        }
        MotionEvent motionEvent = c1fyk.LIZJ;
        float rawY = -1.0f;
        if (motionEvent != null) {
            rawX = motionEvent.getRawX();
        } else {
            rawX = -1.0f;
        }
        MotionEvent motionEvent2 = c1fyk.LIZJ;
        if (motionEvent2 != null) {
            rawY = motionEvent2.getRawY();
        }
        if (!this.q) {
            float f = this.f8914m;
            if (f >= 0.0f) {
                float f2 = this.l;
                if (f2 >= 0.0f) {
                    float f3 = rawX - f2;
                    float f4 = rawY - f;
                    if (f4 < 0.0f && this.p <= 0.0f) {
                        this.r = false;
                        return false;
                    }
                    if (Math.abs(f3) < Math.abs(f4)) {
                        z = true;
                    }
                    this.r = z;
                    return z;
                }
            }
        }
        this.r = false;
        return false;
    }

    public static boolean z0(float f, View view) {
        if (f > view.getHeight() * 0.15d) {
            return true;
        }
        return false;
    }

    public final void A0(View view, final Function0<Unit> function0) {
        ValueAnimator valueAnimatorS0 = s0(view.getHeight(), view);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorS0, new Animator.AnimatorListener() { // from class: X.0Rif
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.a.o = true;
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorS0, new Animator.AnimatorListener() { // from class: X.0Rie
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.a.o = false;
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorS0, new Animator.AnimatorListener() { // from class: X.0Rid
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.a.o = false;
                function0.invoke();
            }
        });
        this.n = valueAnimatorS0;
        valueAnimatorS0.start();
    }

    public final ValueAnimator s0(final float f, final View view) {
        long jAbs = (long) (Math.abs(f - this.p) / 8);
        final float f2 = this.p;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.08G2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                View view2 = view;
                float animatedFraction = it.getAnimatedFraction();
                float f3 = f;
                float f4 = f2;
                view2.setTranslationY((animatedFraction * (f3 - f4)) + f4);
            }
        });
        valueAnimatorOfFloat.setDuration(jAbs);
        valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        return valueAnimatorOfFloat;
    }

    public final boolean x0(float f, float f2) {
        if (this.r) {
            float f3 = f2 - this.f8914m;
            this.l = f;
            this.f8914m = f2;
            float f4 = this.p;
            float f5 = f3 + f4;
            this.p = f5;
            if (f5 < 0.0f) {
                this.p = 0.0f;
            }
            ViewGroup viewGroup = this.f8915t;
            if (viewGroup != null) {
                viewGroup.setTranslationY(this.p);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (z0(this.p, viewGroup) && !z0(f4, viewGroup) && jElapsedRealtime - this.s > 100) {
                    this.s = jElapsedRealtime;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(C2274291DtI.LJ(this).getWindow()).setHapticFeedbackEnabled(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(C2274291DtI.LJ(this).getWindow()).performHapticFeedback(3);
                }
            }
        }
        return this.r;
    }
}
