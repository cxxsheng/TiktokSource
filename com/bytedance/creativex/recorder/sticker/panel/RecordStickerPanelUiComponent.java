package com.bytedance.creativex.recorder.sticker.panel;

import X.AbstractC2274651Dts;
import X.C0RH0;
import X.C1415005Yz;
import X.C1826370xWC;
import X.C2314321Fbf;
import X.C680160QfL;
import X.C680170QfM;
import X.C697290RGq;
import X.C704130Rcu;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC697230RGk;
import Y.AObjectS286S0100000_16;
import Y.AUListenerS201S0100000_16;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public class RecordStickerPanelUiComponent extends UiComponent<RecordStickerPanelViewModel> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final boolean j;
    public Function1<? super List<View>, Unit> k;
    public final InterfaceC687550QrG l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f7493m;
    public final C680160QfL n;
    public final C697290RGq o;
    public final Lazy p;
    public final Function1<Lifecycle, RecordStickerPanelViewModel> q;
    public RecordStickerPanelMockScene r;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final boolean u0() {
        return this.j;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, RecordStickerPanelViewModel> x0() {
        return this.q;
    }

    public final InterfaceC697230RGk D0() {
        return (InterfaceC697230RGk) this.f7493m.getValue(this, s[0]);
    }

    public final C0RH0 E0() {
        return (C0RH0) this.p.getValue();
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        RecordStickerPanelMockScene recordStickerPanelMockScene;
        if (C2314321Fbf.LIZIZ.LIZIZ() && (recordStickerPanelMockScene = this.r) != null) {
            recordStickerPanelMockScene.hide();
        } else {
            E0().hide();
        }
    }

    public final void XH0() {
        Object objLJII = this.g.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        E0().LJJJ((InterfaceC697230RGk) ((InterfaceC419010GOi) objLJII).B41(InterfaceC697230RGk.class));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordStickerPanelUiComponent.class, "stickerApi", "getStickerApi()Lcom/bytedance/creativex/recorder/sticker/api/StickerCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordStickerPanelUiComponent.class, "stickerViewConfigure", "getStickerViewConfigure()Lcom/ss/android/ugc/aweme/sticker/panel/StickerViewConfigure;", 0);
        Reflection.property1(propertyReference1Impl2);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        final RecordStickerPanelMockScene recordStickerPanelMockScene;
        long j;
        int height;
        if (C2314321Fbf.LIZIZ.LIZIZ() && (recordStickerPanelMockScene = this.r) != null) {
            C1826370xWC c1826370xWC = (C1826370xWC) this.n.getValue(this, s[1]);
            if (c1826370xWC != null) {
                j = c1826370xWC.LJIIIZ;
            } else {
                j = 300;
            }
            final ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 70);
            recordStickerPanelMockScene.e = true;
            View viewRequireView = recordStickerPanelMockScene.requireView();
            if (viewRequireView.getHeight() <= 0) {
                height = recordStickerPanelMockScene.c;
            } else {
                height = viewRequireView.getHeight();
            }
            recordStickerPanelMockScene.h.gR(new C704130Rcu(false, false, false));
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(height, 0.0f);
            valueAnimatorOfFloat.setDuration(j);
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            C1415005Yz.LIZ(valueAnimatorOfFloat, "prop_panel_show", true);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS201S0100000_16(recordStickerPanelMockScene, 6));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0RH7
                public DelegateAnimatorListener _d_p;
                public boolean a;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    this.a = true;
                    View view = recordStickerPanelMockScene.getView();
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    recordStickerPanelMockScene.h.gR(new C704130Rcu(true, false, false));
                    C0GX3 c0gx3 = (C0GX3) recordStickerPanelMockScene.f.getValue();
                    if (c0gx3 != null) {
                        c0gx3.LJJIJIIJIL(recordStickerPanelMockScene.g);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (this.a) {
                        return;
                    }
                    C0GX3 c0gx3 = (C0GX3) recordStickerPanelMockScene.f.getValue();
                    if (c0gx3 != null) {
                        c0gx3.LJJIJIIJIL(recordStickerPanelMockScene.g);
                    }
                    DoubleColorBallAnimationView doubleColorBallAnimationView = recordStickerPanelMockScene.b;
                    if (doubleColorBallAnimationView != null) {
                        doubleColorBallAnimationView.e = false;
                    }
                    if (C2314321Fbf.LIZIZ.LJIIJ()) {
                        recordStickerPanelMockScene.requireView().setLayerType(0, null);
                    }
                    aLambdaS847S0100000_16.invoke();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a = false;
                    recordStickerPanelMockScene.requireView().setVisibility(0);
                    DoubleColorBallAnimationView doubleColorBallAnimationView = recordStickerPanelMockScene.b;
                    if (doubleColorBallAnimationView != null) {
                        doubleColorBallAnimationView.LIZIZ();
                    }
                    if (C2314321Fbf.LIZIZ.LJIIJ()) {
                        recordStickerPanelMockScene.requireView().setLayerType(2, null);
                    }
                    C0GX3 c0gx3 = (C0GX3) recordStickerPanelMockScene.f.getValue();
                    if (c0gx3 != null) {
                        c0gx3.LJJLIL(recordStickerPanelMockScene.g);
                    }
                }
            });
            valueAnimatorOfFloat.start();
            recordStickerPanelMockScene.d = valueAnimatorOfFloat;
            return;
        }
        E0().LJJJ(D0());
        E0().provideRotateViews(this.k);
        E0().show();
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        if (C2314321Fbf.LIZIZ.LIZIZ()) {
            RecordStickerPanelMockScene recordStickerPanelMockScene = new RecordStickerPanelMockScene(this.g);
            this.h.add(this.i, recordStickerPanelMockScene, "RecordStickerPanelMockScene");
            this.r = recordStickerPanelMockScene;
        }
        this.h.add(this.i, E0().getScene(), "RecordStickerPanelScene");
        C697290RGq c697290RGq = this.o;
        int i = c697290RGq.LJI;
        if (i == 1) {
            XH0();
            return;
        }
        if (i == 2) {
            SceneExtensionsKt.LIZJ(this.h, new Runnable() { // from class: X.0RH1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.XH0();
                }
            });
            return;
        }
        if (c697290RGq.LJFF) {
            this.l.CN().observe(this, new AObjectS286S0100000_16(this, 22));
        } else {
            if (!c697290RGq.LJ) {
                return;
            }
            if (c697290RGq.LIZLLL) {
                this.l.CN().observe(this, new AObjectS286S0100000_16(this, 23));
            } else {
                SceneExtensionsKt.LIZLLL(this.h, new Runnable() { // from class: X.0RH2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.XH0();
                    }
                }, 100L);
            }
        }
    }

    public RecordStickerPanelUiComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z, Function1 function1) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.voj;
        this.j = z;
        this.l = (InterfaceC687550QrG) diContainer.LJII(null, InterfaceC687550QrG.class);
        this.f7493m = C680170QfM.LIZIZ(diContainer, InterfaceC697230RGk.class);
        this.n = C680170QfM.LIZIZ(diContainer, C1826370xWC.class);
        C697290RGq c697290RGq = new C697290RGq(null);
        this.o = c697290RGq;
        if (function1 != null) {
            function1.invoke(c697290RGq);
        }
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 69));
        this.q = new ALambdaS900S0100000_16(this, 26);
    }
}
