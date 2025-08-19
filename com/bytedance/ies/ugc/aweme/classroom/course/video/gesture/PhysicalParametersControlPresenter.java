package com.bytedance.ies.ugc.aweme.classroom.course.video.gesture;

import X.AbstractC374180Eez;
import X.C842180Wu5;
import X.C842560Wuh;
import X.C842630Wuo;
import X.C842760Wv1;
import X.C845610Wzc;
import Y.AObserverS250S0100000_20;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ProgressBar;
import androidx.lifecycle.LifecycleOwnerKt;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.Job;

/* loaded from: classes14.dex */
public final class PhysicalParametersControlPresenter extends AbsVolumePresenter {
    public Job y;
    public boolean z;
    public final C845610Wzc p = new C845610Wzc(Reflection.getOrCreateKotlinClass(C842760Wv1.class), null, new ALambdaS851S0100000_20((QPresenter) this, 205), AFLambdaS318S0000000_20.get$arr$(86));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 95));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 96));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 97));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7614t = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 98));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 93));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 99));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 100));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 94));
    public Pair<? extends TrackType, Float> A = new Pair<>(null, Float.valueOf(-1.0f));

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    public final LottieAnimationView B0() {
        return (LottieAnimationView) this.q.getValue();
    }

    public final C842760Wv1 z0() {
        return (C842760Wv1) this.p.getValue();
    }

    public final void E0(boolean z) {
        float f;
        Pair<? extends TrackType, Float> pair;
        WindowManager.LayoutParams attributes;
        this.z = true;
        if (z) {
            pair = TuplesKt.to(TrackType.VOLUME, Float.valueOf(v0() / w0()));
        } else {
            TrackType trackType = TrackType.BRIGHTNESS;
            Window window = QPresenterKt.getActivity(this).getWindow();
            if (window != null && (attributes = window.getAttributes()) != null) {
                f = attributes.screenBrightness;
            } else {
                f = 0.0f;
            }
            pair = TuplesKt.to(trackType, Float.valueOf(f));
        }
        this.A = pair;
    }

    public final void G0(PhysicalParametersType physicalParametersType) {
        Job job = this.y;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.y = null;
        if (physicalParametersType != PhysicalParametersType.VOLUME_BY_KEY_EVENT && physicalParametersType != PhysicalParametersType.VOLUME_BY_TOUCH) {
            if (physicalParametersType == PhysicalParametersType.BRIGHTNESS) {
                F0(physicalParametersType);
                return;
            }
            return;
        }
        H0(physicalParametersType, v0(), w0(), true, false);
    }

    public final void D0(boolean z) {
        String animationName = B0().getAnimationName();
        if (z) {
            B0().setPadding(0, 0, 0, 0);
            if (!Intrinsics.areEqual(animationName, "player_anim/classroom_volume_icon_anim.json")) {
                B0().setAnimation("player_anim/classroom_volume_icon_anim.json");
            }
        } else {
            B0().setPadding(DuxUnitExtensionKt.dp2px(6), DuxUnitExtensionKt.dp2px(3), 0, DuxUnitExtensionKt.dp2px(3));
            if (!Intrinsics.areEqual(animationName, "player_anim/classroom_brightness_icon_anim.json")) {
                B0().setAnimation("player_anim/classroom_brightness_icon_anim.json");
            }
        }
        B0().cancelAnimation();
    }

    public final void F0(PhysicalParametersType physicalParametersType) {
        WindowManager.LayoutParams attributes;
        ViewExtensionsKt.LJIIIIZZ((View) this.s.getValue());
        if (!ViewExtensionsKt.isVisibile((View) this.u.getValue()) && C842180Wu5.LIZJ(this)) {
            ViewExtensionsKt.LJIIIIZZ((View) this.u.getValue());
        }
        Window window = QPresenterKt.getActivity(this).getWindow();
        float fMin = 1.0f;
        if (window != null && (attributes = window.getAttributes()) != null) {
            fMin = Math.min(1.0f, Math.max(attributes.screenBrightness, 0.0f));
        }
        D0(false);
        y0(physicalParametersType, (int) (fMin * 100.0f), 100);
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        D0(true);
        B0().setProgress(v0() / w0());
        a0().a.observe(c0(), new AObserverS250S0100000_20(this, 2));
        AbstractC374180Eez.bl1(x0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.PhysicalParametersControlPresenter$observer$2$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Float.valueOf(((C842630Wuo) obj).LIZ);
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.PhysicalParametersControlPresenter$observer$2$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Float.valueOf(((C842630Wuo) obj).LIZIZ);
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.PhysicalParametersControlPresenter$observer$2$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C842630Wuo) obj).LIZJ;
            }
        }, null, new PhysicalParametersControlPresenter$observer$2$4(this, null), 224);
    }

    public final CharSequence C0(PhysicalParametersType physicalParametersType, float f) {
        boolean z = false;
        if (0.0f <= f && f <= 1.0f) {
            z = true;
        }
        if (!z) {
            return null;
        }
        int i = C842560Wuh.LIZ[physicalParametersType.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                if (f <= 0.8f) {
                    return null;
                }
                return (String) this.x.getValue();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (f < 0.1f) {
            return (String) this.w.getValue();
        }
        if (f <= 0.8f) {
            return null;
        }
        return (String) this.v.getValue();
    }

    public final void y0(PhysicalParametersType physicalParametersType, int i, int i2) {
        CharSequence charSequenceC0;
        if (i >= 0 && i2 >= 0 && i <= i2) {
            if (((ProgressBar) this.r.getValue()).getMax() != i2 || ((ProgressBar) this.r.getValue()).getProgress() != i) {
                ((ProgressBar) this.r.getValue()).setMax(i2);
                ((ProgressBar) this.r.getValue()).setProgress(i);
            }
            float f = i / i2;
            if (B0().getProgress() != f) {
                B0().setProgress(f);
            }
            if (0.0f <= f && f <= 1.0f) {
                int i3 = C842560Wuh.LIZ[physicalParametersType.ordinal()];
                if (i3 != 1 && i3 != 2) {
                    if (i3 == 3) {
                        if (f > 0.8f) {
                            if (z0().b <= 0) {
                                z0().b = 1;
                                charSequenceC0 = C0(physicalParametersType, f);
                            } else {
                                return;
                            }
                        } else {
                            z0().b = 0;
                            return;
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    if (0.1f <= f && f <= 0.8f) {
                        z0().a = 0;
                        return;
                    }
                    if (f < 0.1f) {
                        if (z0().a < 0) {
                            return;
                        }
                        z0().a = -1;
                        charSequenceC0 = C0(physicalParametersType, f);
                    } else {
                        if (f <= 0.8f || z0().a > 0) {
                            return;
                        }
                        z0().a = 1;
                        charSequenceC0 = C0(physicalParametersType, f);
                    }
                }
                if (charSequenceC0 != null && !StringsKt__StringsKt.isBlank(charSequenceC0)) {
                    DuxToast.showText(QPresenterKt.getActivity(this), charSequenceC0);
                }
            }
        }
    }

    public final void H0(PhysicalParametersType physicalParametersType, float f, float f2, boolean z, boolean z2) {
        ViewExtensionsKt.LJIIIIZZ((View) this.s.getValue());
        if (z && !ViewExtensionsKt.isVisibile((View) this.f7614t.getValue()) && C842180Wu5.LIZJ(this)) {
            ViewExtensionsKt.LJIIIIZZ((View) this.f7614t.getValue());
            View view = (View) this.f7614t.getValue();
            view.setRotation(0.0f);
            view.setPivotX(view.getMeasuredWidth() / 2.0f);
            view.setPivotY(view.getMeasuredHeight() / 2.0f);
            view.setRotation(180.0f);
        }
        D0(true);
        y0(physicalParametersType, (int) (f + 0.5f), (int) f2);
        if (z2) {
            Job job = this.y;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.y = null;
            this.y = LifecycleOwnerKt.getLifecycleScope(c0()).launchWhenResumed(new PhysicalParametersControlPresenter$autoInvisibleTask$1(this, null));
        }
    }
}
