package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component;

import X.C098S;
import X.C0MFC;
import X.C1227850hwq;
import X.C1B8J;
import X.C1BJW;
import X.C1BTA;
import X.C1I11;
import X.C507920JpD;
import X.C569070MDm;
import X.C569170MDw;
import X.C569230MEc;
import X.C788130Up6;
import X.InterfaceC1231840i3H;
import X.InterfaceC1297170jke;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class OtherEntranceComponent extends C1B8J implements C1BJW, InterfaceC1231840i3H {
    public static final /* synthetic */ int K = 0;
    public Float A;
    public ConstraintLayout.LayoutParams B;
    public Integer C;
    public C569230MEc D;
    public String E;
    public Observer<C1I11> F;
    public boolean G;
    public final TransmitHandler H;
    public AnimatorSet I;

    /* renamed from: J, reason: collision with root package name */
    public AnimatorSet f8837J;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 130));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 118));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 126));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, NitaOptAB.OPEN_ALL));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 117));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 128));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS844S0100000_13(this, 131));
    public final int[] i;
    public final int[] j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8838m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f8839t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public boolean x;
    public Bitmap y;
    public ViewGroup.LayoutParams z;

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
    }

    public final FrameLayout LJJIIZI() {
        return (FrameLayout) this.k.getValue();
    }

    public final FrameLayout LJJIJ() {
        return (FrameLayout) this.f8838m.getValue();
    }

    public final C2AcViewModel LJJIJIIJI() {
        return (C2AcViewModel) this.c.getValue();
    }

    public final DuxImageView LJJIJIIJIL() {
        return (DuxImageView) this.o.getValue();
    }

    public final FrameLayout LJJIJIL() {
        return (FrameLayout) this.f8839t.getValue();
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        FragmentActivity activity = LJIILIIL().getFragment().getActivity();
        if (activity != null && (!activity.isDestroyed())) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZ(C1BJW.class, this, activity);
        }
    }

    @Override // X.C1B8J
    public final void LJIL() {
        NextLiveData<C0MFC> nextLiveData;
        C569170MDw c569170MDw = (C569170MDw) this.g.getValue();
        if (c569170MDw != null && (nextLiveData = c569170MDw.a) != null) {
            nextLiveData.removeObservers(LJIILIIL().getFragment().getViewLifecycleOwner());
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<C1I11> observer = this.F;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJJ(observer);
        this.F = null;
    }

    @Override // X.C1BJW
    public final boolean No() {
        Boolean boolValueOf;
        AnimatorSet animatorSet = this.f8837J;
        Boolean boolValueOf2 = null;
        if (animatorSet != null) {
            boolValueOf = Boolean.valueOf(animatorSet.isRunning());
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZIZ(boolValueOf)) {
            AnimatorSet animatorSet2 = this.I;
            if (animatorSet2 != null) {
                boolValueOf2 = Boolean.valueOf(animatorSet2.isRunning());
            }
            if (!C098S.LIZIZ(boolValueOf2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void LJJIZ() {
        View view;
        ViewGroup.LayoutParams layoutParams = this.z;
        if (!(layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams instanceof ConstraintLayout.LayoutParams)) {
            view = (View) this.v.getValue();
        } else {
            view = (View) this.u.getValue();
        }
        if (view != null) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            float f = 2;
            view.setPivotX(view.getWidth() / f);
            view.setPivotY(view.getHeight() / f);
            ViewExtensionsKt.makeGone(view);
        }
    }

    public OtherEntranceComponent() {
        int[] iArr = new int[4];
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            iArr[i2] = -1;
        }
        this.i = iArr;
        int[] iArr2 = new int[4];
        do {
            iArr2[i] = -1;
            i++;
        } while (i < 4);
        this.j = iArr2;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 115));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 132));
        this.f8838m = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 116));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 119));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 120));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 129));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, BuildConfig.VERSION_CODE));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 122));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 135));
        this.f8839t = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 133));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 123));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 125));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 124));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OtherEntranceComponent_<init>_mainHandler");
        this.H = transmitHandler;
    }

    public final boolean LJJJIL(Aweme aweme) {
        Aweme value = ((C569070MDm) this.h.getValue()).a.getValue();
        if (value == null || !TextUtils.equals(aweme.getAid(), value.getAid())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    @Override // X.InterfaceC1231840i3H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handlePageResume(boolean r5) {
        /*
            r4 = this;
            kotlin.Lazy r0 = r4.b
            java.lang.Object r0 = r0.getValue()
            X.0tmW r0 = (X.InterfaceC1682730tmW) r0
            r3 = 0
            if (r0 == 0) goto L31
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.getCurrentItem()
        Lf:
            r1 = 1
            if (r2 == 0) goto L4e
            boolean r0 = X.C1BCM.LIZIZ(r2)
            if (r0 == 0) goto L33
            boolean r0 = r4.No()
            if (r0 != 0) goto L33
            boolean r0 = r4.LJJJIL(r2)
            if (r0 != 0) goto L33
            java.lang.String r0 = r2.getAid()
            r4.E = r0
            r0 = 3
            LJJIJLIJ(r4, r0)
            r4.x = r1
            return
        L31:
            r2 = r3
            goto Lf
        L33:
            boolean r0 = r4.No()
            if (r0 != 0) goto L4e
            boolean r0 = X.C1BCM.LIZIZ(r2)
            if (r0 == 0) goto L4e
            boolean r0 = r4.LJJJIL(r2)
            if (r0 == 0) goto L4e
            r0 = 2
            LJJIJLIJ(r4, r0)
            r0 = 0
            r4.LJJIL(r0)
            goto L60
        L4e:
            android.widget.FrameLayout r0 = r4.LJJIJ()
            if (r0 == 0) goto L57
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r0)
        L57:
            android.widget.FrameLayout r0 = r4.LJJIJIL()
            if (r0 == 0) goto L60
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r0)
        L60:
            r4.x = r1
            r4.E = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.OtherEntranceComponent.handlePageResume(boolean):void");
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
        QLiveData<Boolean> qLiveData;
        this.z = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.y = null;
        this.D = null;
        C2AcViewModel c2AcViewModelLJJIJIIJI = LJJIJIIJI();
        if (c2AcViewModelLJJIJIIJI != null && (qLiveData = c2AcViewModelLJJIJIIJI.f8790m) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
        FrameLayout frameLayoutLJJIIZI = LJJIIZI();
        if (frameLayoutLJJIIZI != null) {
            ViewExtensionsKt.makeGone(frameLayoutLJJIIZI);
        }
        FrameLayout frameLayoutLJJIJ = LJJIJ();
        if (frameLayoutLJJIJ != null) {
            ViewExtensionsKt.makeGone(frameLayoutLJJIJ);
        }
        FrameLayout frameLayoutLJJIJIL = LJJIJIL();
        if (frameLayoutLJJIJIL != null) {
            ViewExtensionsKt.makeGone(frameLayoutLJJIJIL);
        }
        View view = (View) this.s.getValue();
        if (view != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
        }
        this.x = false;
    }

    public final void LJJIL(boolean z) {
        int screenWidth;
        int[] iArrLJJIJL = LJJIJL(z);
        int screenHeight = 0;
        int i = iArrLJJIJL[0];
        int i2 = iArrLJJIJL[1];
        int i3 = iArrLJJIJL[2];
        int i4 = iArrLJJIJL[3];
        FrameLayout frameLayoutLJJIJ = LJJIJ();
        if (frameLayoutLJJIJ != null && frameLayoutLJJIJ.getWidth() > 0) {
            FrameLayout frameLayoutLJJIJ2 = LJJIJ();
            if (frameLayoutLJJIJ2 != null) {
                screenWidth = frameLayoutLJJIJ2.getWidth();
            } else {
                screenWidth = 0;
            }
        } else {
            C2ViewHelper.LIZ.getClass();
            screenWidth = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
        }
        FrameLayout frameLayoutLJJIJ3 = LJJIJ();
        if (frameLayoutLJJIJ3 != null && frameLayoutLJJIJ3.getHeight() > 0) {
            FrameLayout frameLayoutLJJIJ4 = LJJIJ();
            if (frameLayoutLJJIJ4 != null) {
                screenHeight = frameLayoutLJJIJ4.getHeight();
            }
        } else {
            C2ViewHelper.LIZ.getClass();
            screenHeight = UIUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext());
        }
        if (screenWidth != 0 && screenHeight != 0) {
            float f = i / screenWidth;
            float f2 = i2 / screenHeight;
            if (!Float.isNaN(f) && !Float.isNaN(f2)) {
                float f3 = i3 - ((screenWidth - i) / 2.0f);
                C2ViewHelper.LIZ.getClass();
                float fLIZLLL = (i4 - ((screenHeight - i2) / 2.0f)) - C2ViewHelper.LIZLLL();
                FrameLayout frameLayoutLJJIJ5 = LJJIJ();
                if (frameLayoutLJJIJ5 != null) {
                    frameLayoutLJJIJ5.setScaleX(f);
                    frameLayoutLJJIJ5.setScaleY(f2);
                    frameLayoutLJJIJ5.setTranslationX(f3);
                    frameLayoutLJJIJ5.setTranslationY(fLIZLLL);
                    ViewExtensionsKt.makeGone(frameLayoutLJJIJ5);
                    return;
                }
                return;
            }
            FrameLayout frameLayoutLJJIJ6 = LJJIJ();
            if (frameLayoutLJJIJ6 != null) {
                ViewExtensionsKt.makeGone(frameLayoutLJJIJ6);
            }
            FrameLayout frameLayoutLJJIIZI = LJJIIZI();
            if (frameLayoutLJJIIZI != null) {
                ViewExtensionsKt.makeGone(frameLayoutLJJIIZI);
                return;
            }
            return;
        }
        FrameLayout frameLayoutLJJIJ7 = LJJIJ();
        if (frameLayoutLJJIJ7 != null) {
            ViewExtensionsKt.makeGone(frameLayoutLJJIJ7);
        }
        FrameLayout frameLayoutLJJIIZI2 = LJJIIZI();
        if (frameLayoutLJJIIZI2 != null) {
            ViewExtensionsKt.makeGone(frameLayoutLJJIIZI2);
        }
    }

    @Override // X.C1BJW
    public final void BA(Function0<Unit> callback) {
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        QLiveData<Boolean> qLiveData;
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.x) {
            callback.invoke();
            return;
        }
        if (No()) {
            return;
        }
        Bitmap bitmap = this.y;
        if (bitmap != null && !C098S.LIZIZ(Boolean.valueOf(bitmap.isRecycled()))) {
            C569230MEc c569230MEc = this.D;
            if (c569230MEc != null && c569230MEc.LJI) {
                LJJIZ();
            }
            if (this.G) {
                this.G = false;
                LJJIL(true);
            }
            FrameLayout frameLayoutLJJIIZI = LJJIIZI();
            if (frameLayoutLJJIIZI != null) {
                ViewExtensionsKt.LJIIIIZZ(frameLayoutLJJIIZI);
            }
            FrameLayout frameLayoutLJJIJ = LJJIJ();
            if (frameLayoutLJJIJ != null) {
                int[] iArrLJJIJL = LJJIJL(false);
                int width = frameLayoutLJJIJ.getWidth();
                int height = frameLayoutLJJIJ.getHeight();
                if (width == 0) {
                    C2ViewHelper.LIZ.getClass();
                    width = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
                }
                if (height == 0) {
                    C2ViewHelper.LIZ.getClass();
                    height = UIUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext());
                }
                int i = iArrLJJIJL[0];
                int i2 = iArrLJJIJL[1];
                frameLayoutLJJIJ.setX(iArrLJJIJL[2] - ((width - i) / 2.0f));
                frameLayoutLJJIJ.setY(iArrLJJIJL[3] - ((height - i2) / 2.0f));
                ViewExtensionsKt.LJIIIIZZ(frameLayoutLJJIJ);
            }
            final ALambdaS844S0100000_13 aLambdaS844S0100000_13 = new ALambdaS844S0100000_13(callback, (Function0<Unit>) 134);
            this.I = new AnimatorSet();
            FrameLayout frameLayoutLJJIJ2 = LJJIJ();
            float[] fArr = new float[2];
            FrameLayout frameLayoutLJJIJ3 = LJJIJ();
            Float fValueOf4 = null;
            if (frameLayoutLJJIJ3 != null) {
                fValueOf4 = Float.valueOf(frameLayoutLJJIJ3.getScaleX());
            }
            if (fValueOf4 == null) {
                fFloatValue = 0.0f;
            } else {
                fFloatValue = fValueOf4.floatValue();
            }
            fArr[0] = fFloatValue;
            fArr[1] = 1.0f;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayoutLJJIJ2, "scaleX", fArr);
            FrameLayout frameLayoutLJJIJ4 = LJJIJ();
            float[] fArr2 = new float[2];
            FrameLayout frameLayoutLJJIJ5 = LJJIJ();
            if (frameLayoutLJJIJ5 != null && (fValueOf3 = Float.valueOf(frameLayoutLJJIJ5.getScaleY())) != null) {
                fFloatValue2 = fValueOf3.floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            fArr2[0] = fFloatValue2;
            fArr2[1] = 1.0f;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(frameLayoutLJJIJ4, "scaleY", fArr2);
            FrameLayout frameLayoutLJJIJ6 = LJJIJ();
            float[] fArr3 = new float[2];
            FrameLayout frameLayoutLJJIJ7 = LJJIJ();
            if (frameLayoutLJJIJ7 != null && (fValueOf2 = Float.valueOf(frameLayoutLJJIJ7.getTranslationX())) != null) {
                fFloatValue3 = fValueOf2.floatValue();
            } else {
                fFloatValue3 = 0.0f;
            }
            fArr3[0] = fFloatValue3;
            fArr3[1] = 0.0f;
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(frameLayoutLJJIJ6, "translationX", fArr3);
            FrameLayout frameLayoutLJJIJ8 = LJJIJ();
            float[] fArr4 = new float[2];
            FrameLayout frameLayoutLJJIJ9 = LJJIJ();
            if (frameLayoutLJJIJ9 != null && (fValueOf = Float.valueOf(frameLayoutLJJIJ9.getTranslationY())) != null) {
                fFloatValue4 = fValueOf.floatValue();
            } else {
                fFloatValue4 = 0.0f;
            }
            fArr4[0] = fFloatValue4;
            fArr4[1] = 0.0f;
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(frameLayoutLJJIJ8, "translationY", fArr4);
            ObjectAnimator.ofFloat(LJJIJ(), "alpha", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(LJJIIZI(), "alpha", 0.0f, 1.0f);
            AnimatorSet animatorSet = this.I;
            if (animatorSet != null) {
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
            }
            AnimatorSet animatorSet2 = this.I;
            if (animatorSet2 != null) {
                animatorSet2.setDuration(299L);
            }
            AnimatorSet animatorSet3 = this.I;
            if (animatorSet3 != null) {
                animatorSet3.setInterpolator(new PathInterpolator(0.46f, 0.0f, 0.16f, 1.0f));
            }
            AnimatorSet animatorSet4 = this.I;
            if (animatorSet4 != null) {
                TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.0MEb
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        QLiveData<Boolean> qLiveData2;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationCancel(animation);
                        C2AcViewModel c2AcViewModelLJJIJIIJI = this.a.LJJIJIIJI();
                        if (c2AcViewModelLJJIJIIJI != null && (qLiveData2 = c2AcViewModelLJJIJIIJI.f8790m) != null) {
                            qLiveData2.setValue(Boolean.FALSE);
                        }
                        FrameLayout frameLayoutLJJIJ10 = this.a.LJJIJ();
                        if (frameLayoutLJJIJ10 != null) {
                            frameLayoutLJJIJ10.setVisibility(8);
                        }
                        View view = (View) this.a.s.getValue();
                        if (view != null) {
                            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        QLiveData<Boolean> qLiveData2;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        C2AcViewModel c2AcViewModelLJJIJIIJI = this.a.LJJIJIIJI();
                        if (c2AcViewModelLJJIJIIJI != null && (qLiveData2 = c2AcViewModelLJJIJIIJI.f8790m) != null) {
                            qLiveData2.setValue(Boolean.FALSE);
                        }
                        FrameLayout frameLayoutLJJIJ10 = this.a.LJJIJ();
                        if (frameLayoutLJJIJ10 != null) {
                            frameLayoutLJJIJ10.setVisibility(8);
                        }
                        View view = (View) this.a.s.getValue();
                        if (view != null) {
                            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
                        }
                        aLambdaS844S0100000_13.invoke();
                    }
                });
            }
            AnimatorSet animatorSet5 = this.I;
            if (animatorSet5 != null) {
                animatorSet5.start();
            }
            C2AcViewModel c2AcViewModelLJJIJIIJI = LJJIJIIJI();
            if (c2AcViewModelLJJIJIIJI != null && (qLiveData = c2AcViewModelLJJIJIIJI.f8790m) != null) {
                qLiveData.setValue(Boolean.TRUE);
            }
            C1BTA.LIZIZ.LJIILL(Boolean.FALSE, "homepage_hot_container");
            View view = (View) this.s.getValue();
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF000000"));
                return;
            }
            return;
        }
        callback.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int[] LJJIJL(boolean r12) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.OtherEntranceComponent.LJJIJL(boolean):int[]");
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        NextLiveData<C0MFC> nextLiveData;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(view, "view");
        ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b0g)).inflate();
        ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tdy)).inflate();
        ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.czy)).inflate();
        C2ViewHelper.LIZ.getClass();
        int iLIZJ = C2ViewHelper.LIZJ();
        int iLIZLLL = C2ViewHelper.LIZLLL();
        FrameLayout frameLayoutLJJIIZI = LJJIIZI();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (frameLayoutLJJIIZI != null) {
            layoutParams = frameLayoutLJJIIZI.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams2.topMargin = iLIZLLL;
            marginLayoutParams2.bottomMargin = iLIZJ;
            FrameLayout frameLayoutLJJIIZI2 = LJJIIZI();
            if (frameLayoutLJJIIZI2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayoutLJJIIZI2, marginLayoutParams2);
            }
        }
        int iLIZJ2 = C2ViewHelper.LIZJ();
        int iLIZLLL2 = C2ViewHelper.LIZLLL();
        FrameLayout frameLayoutLJJIJIL = LJJIJIL();
        if (frameLayoutLJJIJIL != null) {
            layoutParams2 = frameLayoutLJJIJIL.getLayoutParams();
        }
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.topMargin = iLIZLLL2;
            marginLayoutParams.bottomMargin = iLIZJ2;
            FrameLayout frameLayoutLJJIJIL2 = LJJIJIL();
            if (frameLayoutLJJIJIL2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayoutLJJIJIL2, marginLayoutParams);
            }
        }
        View view2 = (View) this.s.getValue();
        if (view2 != null) {
            view2.setVisibility(0);
            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
            layoutParams3.height = C2ViewHelper.LIZLLL();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams3);
        }
        C569170MDw c569170MDw = (C569170MDw) this.g.getValue();
        if (c569170MDw != null && (nextLiveData = c569170MDw.a) != null) {
            nextLiveData.observe(LJIILIIL().getFragment().getViewLifecycleOwner(), new C507920JpD(new ALambdaS897S0100000_13(this, 102)));
        }
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            C1227850hwq c1227850hwq = new C1227850hwq(LJIILIIL().getFragment());
            InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.0MEe
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) {
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    this.LIZ.G = true;
                }
            };
            duxWindowAdaptManager.getClass();
            this.F = DuxWindowAdaptManager.LJ(c1227850hwq, false, interfaceC1297170jke);
        }
    }

    public static void LJJIJLIJ(final OtherEntranceComponent otherEntranceComponent, int i) {
        boolean z;
        boolean z2;
        Bitmap value;
        ViewGroup.LayoutParams value2;
        Float value3;
        ConstraintLayout.LayoutParams value4;
        Integer value5;
        C569230MEc value6;
        FrameLayout.LayoutParams layoutParams;
        View view;
        FrameLayout.LayoutParams layoutParams2;
        View view2;
        View view3;
        QLiveData<ConstraintLayout.LayoutParams> qLiveData;
        QLiveData<Integer> qLiveData2;
        QLiveData<Float> qLiveData3;
        QLiveData<ViewGroup.LayoutParams> qLiveData4;
        QLiveData<Bitmap> qLiveData5;
        QLiveData<C569230MEc> qLiveData6;
        QLiveData<C569230MEc> qLiveData7;
        QLiveData<Integer> qLiveData8;
        QLiveData<ConstraintLayout.LayoutParams> qLiveData9;
        QLiveData<Float> qLiveData10;
        QLiveData<ViewGroup.LayoutParams> qLiveData11;
        QLiveData<Bitmap> qLiveData12;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        C2AcViewModel c2AcViewModelLJJIJIIJI = otherEntranceComponent.LJJIJIIJI();
        ViewGroup.LayoutParams layoutParams3 = null;
        if (c2AcViewModelLJJIJIIJI != null && (qLiveData12 = c2AcViewModelLJJIJIIJI.h) != null) {
            value = qLiveData12.getValue();
        } else {
            value = null;
        }
        otherEntranceComponent.y = value;
        C2AcViewModel c2AcViewModelLJJIJIIJI2 = otherEntranceComponent.LJJIJIIJI();
        if (c2AcViewModelLJJIJIIJI2 != null && (qLiveData11 = c2AcViewModelLJJIJIIJI2.i) != null) {
            value2 = qLiveData11.getValue();
        } else {
            value2 = null;
        }
        otherEntranceComponent.z = value2;
        C2AcViewModel c2AcViewModelLJJIJIIJI3 = otherEntranceComponent.LJJIJIIJI();
        if (c2AcViewModelLJJIJIIJI3 != null && (qLiveData10 = c2AcViewModelLJJIJIIJI3.j) != null) {
            value3 = qLiveData10.getValue();
        } else {
            value3 = null;
        }
        otherEntranceComponent.A = value3;
        C2AcViewModel c2AcViewModelLJJIJIIJI4 = otherEntranceComponent.LJJIJIIJI();
        if (c2AcViewModelLJJIJIIJI4 != null && (qLiveData9 = c2AcViewModelLJJIJIIJI4.k) != null) {
            value4 = qLiveData9.getValue();
        } else {
            value4 = null;
        }
        otherEntranceComponent.B = value4;
        C2AcViewModel c2AcViewModelLJJIJIIJI5 = otherEntranceComponent.LJJIJIIJI();
        if (c2AcViewModelLJJIJIIJI5 != null && (qLiveData8 = c2AcViewModelLJJIJIIJI5.l) != null) {
            value5 = qLiveData8.getValue();
        } else {
            value5 = null;
        }
        otherEntranceComponent.C = value5;
        C2AcViewModel c2AcViewModelLJJIJIIJI6 = otherEntranceComponent.LJJIJIIJI();
        if (c2AcViewModelLJJIJIIJI6 != null && (qLiveData7 = c2AcViewModelLJJIJIIJI6.o) != null) {
            value6 = qLiveData7.getValue();
        } else {
            value6 = null;
        }
        otherEntranceComponent.D = value6;
        C2AcViewModel c2AcViewModelLJJIJIIJI7 = otherEntranceComponent.LJJIJIIJI();
        if (c2AcViewModelLJJIJIIJI7 != null && (qLiveData6 = c2AcViewModelLJJIJIIJI7.o) != null) {
            qLiveData6.setValue(null);
        }
        C2AcViewModel c2AcViewModelLJJIJIIJI8 = otherEntranceComponent.LJJIJIIJI();
        if (c2AcViewModelLJJIJIIJI8 != null && (qLiveData5 = c2AcViewModelLJJIJIIJI8.h) != null) {
            qLiveData5.setValue(null);
        }
        C2AcViewModel c2AcViewModelLJJIJIIJI9 = otherEntranceComponent.LJJIJIIJI();
        if (c2AcViewModelLJJIJIIJI9 != null && (qLiveData4 = c2AcViewModelLJJIJIIJI9.i) != null) {
            qLiveData4.setValue(null);
        }
        C2AcViewModel c2AcViewModelLJJIJIIJI10 = otherEntranceComponent.LJJIJIIJI();
        if (c2AcViewModelLJJIJIIJI10 != null && (qLiveData3 = c2AcViewModelLJJIJIIJI10.j) != null) {
            qLiveData3.setValue(null);
        }
        C2AcViewModel c2AcViewModelLJJIJIIJI11 = otherEntranceComponent.LJJIJIIJI();
        if (c2AcViewModelLJJIJIIJI11 != null && (qLiveData2 = c2AcViewModelLJJIJIIJI11.l) != null) {
            qLiveData2.setValue(null);
        }
        C2AcViewModel c2AcViewModelLJJIJIIJI12 = otherEntranceComponent.LJJIJIIJI();
        if (c2AcViewModelLJJIJIIJI12 != null && (qLiveData = c2AcViewModelLJJIJIIJI12.k) != null) {
            qLiveData.setValue(null);
        }
        Bitmap bitmap = otherEntranceComponent.y;
        if (bitmap != null && (!bitmap.isRecycled())) {
            FrameLayout frameLayoutLJJIIZI = otherEntranceComponent.LJJIIZI();
            if (frameLayoutLJJIIZI != null) {
                frameLayoutLJJIIZI.setAlpha(1.0f);
                C569230MEc c569230MEc = otherEntranceComponent.D;
                if ((c569230MEc == null || !c569230MEc.LJI) && z) {
                    ViewExtensionsKt.LJIIIIZZ(frameLayoutLJJIIZI);
                } else {
                    ViewExtensionsKt.LJII(frameLayoutLJJIIZI);
                }
            }
            C569230MEc c569230MEc2 = otherEntranceComponent.D;
            if (c569230MEc2 != null && c569230MEc2.LJI && (view3 = (View) otherEntranceComponent.l.getValue()) != null) {
                view3.setAlpha(1.0f);
                if (z) {
                    ViewExtensionsKt.LJIIIIZZ(view3);
                }
            }
            ImageView imageView = (ImageView) otherEntranceComponent.n.getValue();
            if (imageView != null) {
                imageView.setVisibility(0);
                if (imageView.getBackground() instanceof ColorDrawable) {
                    Drawable background = imageView.getBackground();
                    Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                    if (((ColorDrawable) background).getColor() != 0) {
                        imageView.setBackgroundColor(0);
                    }
                }
                Integer num = otherEntranceComponent.C;
                if (num != null) {
                    imageView.setBackgroundColor(num.intValue());
                }
            }
            FrameLayout frameLayoutLJJIJ = otherEntranceComponent.LJJIJ();
            if (frameLayoutLJJIJ != null) {
                frameLayoutLJJIJ.setScaleX(1.0f);
                frameLayoutLJJIJ.setScaleY(1.0f);
                frameLayoutLJJIJ.setTranslationY(0.0f);
                frameLayoutLJJIJ.setTranslationX(0.0f);
                C569230MEc c569230MEc3 = otherEntranceComponent.D;
                if ((c569230MEc3 == null || !c569230MEc3.LJI) && z) {
                    ViewExtensionsKt.LJIIIIZZ(frameLayoutLJJIJ);
                } else {
                    ViewExtensionsKt.LJII(frameLayoutLJJIJ);
                }
            }
            FrameLayout frameLayoutLJJIJIL = otherEntranceComponent.LJJIJIL();
            if (frameLayoutLJJIJIL != null) {
                C569230MEc c569230MEc4 = otherEntranceComponent.D;
                if (c569230MEc4 != null && c569230MEc4.LJI) {
                    ViewExtensionsKt.LJIIIIZZ(frameLayoutLJJIJIL);
                } else {
                    ViewExtensionsKt.makeGone(frameLayoutLJJIJIL);
                }
            }
            Float f = otherEntranceComponent.A;
            if (f != null && f.floatValue() != 0.0f) {
                float fFloatValue = f.floatValue();
                DuxImageView duxImageViewLJJIJIIJIL = otherEntranceComponent.LJJIJIIJIL();
                if (duxImageViewLJJIJIIJIL != null) {
                    duxImageViewLJJIJIIJIL.setTranslationY(fFloatValue);
                }
            }
            ViewGroup.LayoutParams layoutParams4 = otherEntranceComponent.z;
            if (layoutParams4 instanceof FrameLayout.LayoutParams) {
                DuxImageView duxImageViewLJJIJIIJIL2 = otherEntranceComponent.LJJIJIIJIL();
                if (duxImageViewLJJIJIIJIL2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageViewLJJIJIIJIL2, otherEntranceComponent.z);
                    duxImageViewLJJIJIIJIL2.setImageBitmap(bitmap);
                    ViewExtensionsKt.LJIIIIZZ(duxImageViewLJJIJIIJIL2);
                }
                View view4 = (View) otherEntranceComponent.r.getValue();
                if (view4 != null) {
                    ViewExtensionsKt.makeGone(view4);
                }
            } else if (layoutParams4 instanceof ConstraintLayout.LayoutParams) {
                View view5 = (View) otherEntranceComponent.q.getValue();
                if (view5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, otherEntranceComponent.z);
                }
                if (otherEntranceComponent.B != null && (view = (View) otherEntranceComponent.p.getValue()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, otherEntranceComponent.B);
                }
                View view6 = (View) otherEntranceComponent.r.getValue();
                if (view6 != null) {
                    view6.setVisibility(0);
                }
                DuxImageView duxImageViewLJJIJIIJIL3 = otherEntranceComponent.LJJIJIIJIL();
                if (duxImageViewLJJIJIIJIL3 != null) {
                    duxImageViewLJJIJIIJIL3.setVisibility(8);
                }
                AppCompatImageView appCompatImageView = (AppCompatImageView) otherEntranceComponent.q.getValue();
                if (appCompatImageView != null) {
                    appCompatImageView.setImageBitmap(bitmap);
                }
            } else {
                ImageView imageView2 = (ImageView) otherEntranceComponent.q.getValue();
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
                DuxImageView duxImageViewLJJIJIIJIL4 = otherEntranceComponent.LJJIJIIJIL();
                if (duxImageViewLJJIJIIJIL4 != null) {
                    duxImageViewLJJIJIIJIL4.setImageBitmap(bitmap);
                }
                DuxImageView duxImageViewLJJIJIIJIL5 = otherEntranceComponent.LJJIJIIJIL();
                if (duxImageViewLJJIJIIJIL5 != null) {
                    duxImageViewLJJIJIIJIL5.setVisibility(0);
                }
                DuxImageView duxImageViewLJJIJIIJIL6 = otherEntranceComponent.LJJIJIIJIL();
                if (duxImageViewLJJIJIIJIL6 != null) {
                    layoutParams3 = duxImageViewLJJIJIIJIL6.getLayoutParams();
                }
                if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                    layoutParams.gravity = 16;
                    DuxImageView duxImageViewLJJIJIIJIL7 = otherEntranceComponent.LJJIJIIJIL();
                    if (duxImageViewLJJIJIIJIL7 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageViewLJJIJIIJIL7, layoutParams);
                    }
                }
            }
            C569230MEc c569230MEc5 = otherEntranceComponent.D;
            if (c569230MEc5 != null && c569230MEc5.LJI) {
                otherEntranceComponent.LJJIZ();
                ViewGroup.LayoutParams layoutParams5 = otherEntranceComponent.z;
                if (layoutParams5 instanceof FrameLayout.LayoutParams) {
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) otherEntranceComponent.u.getValue();
                    if (appCompatImageView2 != null) {
                        C569230MEc c569230MEc6 = otherEntranceComponent.D;
                        if (c569230MEc6 != null) {
                            Float f2 = c569230MEc6.LIZ;
                            if (f2 != null) {
                                appCompatImageView2.setScaleX(f2.floatValue());
                            }
                            Float f3 = c569230MEc6.LIZIZ;
                            if (f3 != null) {
                                appCompatImageView2.setScaleY(f3.floatValue());
                            }
                            Float f4 = c569230MEc6.LIZJ;
                            if (f4 != null) {
                                appCompatImageView2.setTranslationX(f4.floatValue());
                            }
                            Float f5 = c569230MEc6.LIZLLL;
                            if (f5 != null) {
                                appCompatImageView2.setTranslationY(f5.floatValue());
                            }
                            Float f6 = c569230MEc6.LJ;
                            if (f6 != null) {
                                appCompatImageView2.setPivotX(f6.floatValue());
                            }
                            Float f7 = c569230MEc6.LJFF;
                            if (f7 != null) {
                                appCompatImageView2.setPivotY(f7.floatValue());
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView2, otherEntranceComponent.z);
                        appCompatImageView2.setImageBitmap(bitmap);
                        ViewExtensionsKt.LJIIIIZZ(appCompatImageView2);
                    }
                    View view7 = (View) otherEntranceComponent.v.getValue();
                    if (view7 != null) {
                        ViewExtensionsKt.makeGone(view7);
                    }
                } else if (layoutParams5 instanceof ConstraintLayout.LayoutParams) {
                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) otherEntranceComponent.w.getValue();
                    if (appCompatImageView3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView3, otherEntranceComponent.z);
                        appCompatImageView3.setImageBitmap(bitmap);
                        ViewExtensionsKt.LJIIIIZZ(appCompatImageView3);
                    }
                    ConstraintLayout.LayoutParams layoutParams6 = otherEntranceComponent.B;
                    if (layoutParams6 != null && (view2 = (View) otherEntranceComponent.p.getValue()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams6);
                    }
                    View view8 = (View) otherEntranceComponent.u.getValue();
                    if (view8 != null) {
                        ViewExtensionsKt.makeGone(view8);
                    }
                    View view9 = (View) otherEntranceComponent.v.getValue();
                    if (view9 != null) {
                        C569230MEc c569230MEc7 = otherEntranceComponent.D;
                        if (c569230MEc7 != null) {
                            Float f8 = c569230MEc7.LIZ;
                            if (f8 != null) {
                                view9.setScaleX(f8.floatValue());
                            }
                            Float f9 = c569230MEc7.LIZIZ;
                            if (f9 != null) {
                                view9.setScaleY(f9.floatValue());
                            }
                            Float f10 = c569230MEc7.LIZJ;
                            if (f10 != null) {
                                view9.setTranslationX(f10.floatValue());
                            }
                            Float f11 = c569230MEc7.LIZLLL;
                            if (f11 != null) {
                                view9.setTranslationY(f11.floatValue());
                            }
                            Float f12 = c569230MEc7.LJ;
                            if (f12 != null) {
                                view9.setPivotX(f12.floatValue());
                            }
                            Float f13 = c569230MEc7.LJFF;
                            if (f13 != null) {
                                view9.setPivotY(f13.floatValue());
                            }
                        }
                        ViewExtensionsKt.LJIIIIZZ(view9);
                    }
                } else {
                    View view10 = (View) otherEntranceComponent.v.getValue();
                    if (view10 != null) {
                        ViewExtensionsKt.makeGone(view10);
                    }
                    AppCompatImageView appCompatImageView4 = (AppCompatImageView) otherEntranceComponent.u.getValue();
                    if (appCompatImageView4 != null) {
                        ViewGroup.LayoutParams layoutParams7 = appCompatImageView4.getLayoutParams();
                        if ((layoutParams7 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams7) != null) {
                            layoutParams2.gravity = 16;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView4, layoutParams2);
                        }
                        appCompatImageView4.setImageBitmap(bitmap);
                        ViewExtensionsKt.LJIIIIZZ(appCompatImageView4);
                    }
                }
            }
        }
        if (z2) {
            otherEntranceComponent.H.postDelayed(new Runnable() { // from class: X.0MEd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FrameLayout frameLayoutLJJIIZI2 = this.a.LJJIIZI();
                    if (frameLayoutLJJIIZI2 != null) {
                        ViewExtensionsKt.makeGone(frameLayoutLJJIIZI2);
                    }
                    FrameLayout frameLayoutLJJIJ2 = this.a.LJJIJ();
                    if (frameLayoutLJJIJ2 != null) {
                        ViewExtensionsKt.makeGone(frameLayoutLJJIJ2);
                    }
                    View view11 = (View) this.a.l.getValue();
                    if (view11 != null) {
                        ViewExtensionsKt.makeGone(view11);
                    }
                    FrameLayout frameLayoutLJJIJIL2 = this.a.LJJIJIL();
                    if (frameLayoutLJJIJIL2 != null) {
                        ViewExtensionsKt.makeGone(frameLayoutLJJIJIL2);
                    }
                }
            }, 1500L);
        }
    }

    public final void LJJIIJZLJL(View view, View view2, View view3, float f, float f2, Float f3, Float f4, float f5, float f6, final Function0<Unit> function0) {
        NextLiveData<C0MFC> nextLiveData;
        C0MFC value;
        int[] iArr;
        int width;
        int height;
        float fFloatValue;
        float fFloatValue2;
        System.currentTimeMillis();
        if (this.y != null && (!r0.isRecycled()) && view != null) {
            Bitmap bitmap = this.y;
            if (bitmap != null && !C098S.LIZIZ(Boolean.valueOf(bitmap.isRecycled()))) {
                int width2 = view.getWidth();
                int height2 = view.getHeight();
                if (width2 != 0 && height2 != 0) {
                    C569170MDw c569170MDw = (C569170MDw) this.g.getValue();
                    if (c569170MDw != null && (nextLiveData = c569170MDw.a) != null && (value = nextLiveData.getValue()) != null && TextUtils.equals(value.LIZ, this.E) && (iArr = value.LIZIZ) != null) {
                        int i = iArr[0];
                        int i2 = iArr[1];
                        int i3 = iArr[2];
                        int i4 = iArr[3];
                        if (view2 != null) {
                            width = view2.getWidth();
                            height = view2.getHeight();
                        } else {
                            width = width2;
                            height = height2;
                        }
                        float f7 = width2;
                        float f8 = i / f7;
                        float f9 = height2;
                        float f10 = i2 / f9;
                        if (!Float.isNaN(f8) && !Float.isNaN(f10)) {
                            this.f8837J = new AnimatorSet();
                            float f11 = (i3 - ((width2 - i) / 2.0f)) - ((width - width2) / 2.0f);
                            C2ViewHelper.LIZ.getClass();
                            float fLIZLLL = ((i4 - ((height2 - i2) / 2.0f)) - ((height - height2) / 2.0f)) - C2ViewHelper.LIZLLL();
                            float f12 = 2;
                            float f13 = f7 / f12;
                            float f14 = f9 / f12;
                            float[] fArr = new float[2];
                            if (f3 != null) {
                                fFloatValue = f3.floatValue();
                            } else {
                                fFloatValue = f13;
                            }
                            fArr[0] = fFloatValue;
                            fArr[1] = f13;
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "pivotX", fArr);
                            float[] fArr2 = new float[2];
                            if (f4 != null) {
                                fFloatValue2 = f4.floatValue();
                            } else {
                                fFloatValue2 = f14;
                            }
                            fArr2[0] = fFloatValue2;
                            fArr2[1] = f14;
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "pivotY", fArr2);
                            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleX", f, f8);
                            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "scaleY", f2, f10);
                            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, "translationX", f5, f11);
                            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view, "translationY", f6, fLIZLLL);
                            ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
                            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view3, "alpha", 1.0f, 0.0f);
                            AnimatorSet animatorSet = this.f8837J;
                            if (animatorSet != null) {
                                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6, objectAnimatorOfFloat7);
                            }
                            AnimatorSet animatorSet2 = this.f8837J;
                            if (animatorSet2 != null) {
                                animatorSet2.setDuration(199L);
                            }
                            AnimatorSet animatorSet3 = this.f8837J;
                            if (animatorSet3 != null) {
                                animatorSet3.setInterpolator(new PathInterpolator(0.46f, 0.0f, 0.16f, 1.0f));
                            }
                            AnimatorSet animatorSet4 = this.f8837J;
                            if (animatorSet4 != null) {
                                TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.03kl
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        super.onAnimationCancel(animation);
                                        Function0<Unit> function02 = function0;
                                        if (function02 != null) {
                                            function02.invoke();
                                        }
                                    }

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        super.onAnimationEnd(animation);
                                        Function0<Unit> function02 = function0;
                                        if (function02 != null) {
                                            function02.invoke();
                                        }
                                    }
                                });
                            }
                            AnimatorSet animatorSet5 = this.f8837J;
                            if (animatorSet5 != null) {
                                animatorSet5.start();
                            }
                            C2VariableStore.INSTANCE.getClass();
                            C2VariableStore.LJIIIZ("homepage_square");
                            return;
                        }
                        this.y = null;
                        if (function0 == null) {
                            return;
                        }
                        function0.invoke();
                        return;
                    }
                    return;
                }
                this.y = null;
                if (function0 == null) {
                    return;
                }
                function0.invoke();
                return;
            }
            if (function0 == null) {
                return;
            }
            function0.invoke();
        }
    }
}
