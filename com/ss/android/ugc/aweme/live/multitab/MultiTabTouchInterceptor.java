package com.ss.android.ugc.aweme.live.multitab;

import X.C04ZS;
import X.C1621630sBy;
import X.C302960BnP;
import X.C926850a7M;
import X.InterfaceC926890a7Q;
import X.InterfaceC926900a7R;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes16.dex */
public final class MultiTabTouchInterceptor implements InterfaceC926890a7Q {
    public final FragmentActivity LIZ;
    public final MultiTabPageFragment LIZIZ;
    public final View LIZJ;
    public final int LIZLLL;
    public final float LJ;
    public final float LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;

    public final int LIZ() {
        return ((Number) this.LJIIJJI.getValue()).intValue();
    }

    @Override // X.InterfaceC926890a7Q
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) throws JSONException {
        boolean z;
        boolean z2;
        Integer numValueOf;
        float translationY;
        View view;
        MultiTabPageFragment multiTabPageFragment;
        InterfaceC926900a7R interfaceC926900a7R;
        MultiTabPageFragment multiTabPageFragment2;
        if (motionEvent != null && motionEvent.getAction() == 0 && (multiTabPageFragment2 = this.LIZIZ) != null) {
            multiTabPageFragment2.EV(false);
        }
        boolean zAreEqual = Intrinsics.areEqual(((C04ZS) this.LJIIL.getValue()).a.getValue(), Boolean.TRUE);
        MultiTabPageFragment multiTabPageFragment3 = this.LIZIZ;
        if (multiTabPageFragment3 != null && multiTabPageFragment3.uV()) {
            z = true;
        } else {
            z = false;
        }
        if (this.LIZLLL == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                this.LJIIIZ = false;
                this.LJIIJ = false;
                this.LJI = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                this.LJII = rawY;
                this.LJIIIIZZ = rawY;
            } else if (numValueOf.intValue() == 2) {
                float rawX = motionEvent.getRawX() - this.LJI;
                float rawY2 = motionEvent.getRawY() - this.LJII;
                float rawY3 = motionEvent.getRawY() - this.LJIIIIZZ;
                motionEvent.getRawX();
                this.LJIIIIZZ = motionEvent.getRawY();
                if (Math.abs(rawY2) > LIZ() && Math.abs(rawY2) * 0.5f > Math.abs(rawX)) {
                    if ((rawY2 > 0.0f && z) || (rawY2 < 0.0f && zAreEqual)) {
                        MultiTabPageFragment multiTabPageFragment4 = this.LIZIZ;
                        if (multiTabPageFragment4 != null) {
                            multiTabPageFragment4.requestDisallowInterceptTouchEvent(true);
                        }
                        if (!this.LJIIIZ && (multiTabPageFragment = this.LIZIZ) != null && (interfaceC926900a7R = (InterfaceC926900a7R) multiTabPageFragment.u.getValue()) != null) {
                            interfaceC926900a7R.LIZIZ();
                        }
                        this.LJIIIZ = true;
                        View view2 = this.LIZJ;
                        if (view2 != null) {
                            translationY = view2.getTranslationY();
                        } else {
                            translationY = 0.0f;
                        }
                        float f = translationY + rawY3;
                        if (0.0f <= f && f <= this.LJ && (view = this.LIZJ) != null) {
                            view.setTranslationY(f);
                        }
                        MultiTabPageFragment multiTabPageFragment5 = this.LIZIZ;
                        if (multiTabPageFragment5 != null) {
                            multiTabPageFragment5.AV(true);
                        }
                    }
                } else if (Math.abs(rawX) > LIZ() && Math.abs(rawX) * 0.5f > Math.abs(rawY2) && rawX > 0.0f && z2) {
                    LiveInnerMultiTabConfig.LJIIIIZZ.getClass();
                    if (!LiveInnerMultiTabConfig.Companion.LIZJ()) {
                        return false;
                    }
                    MultiTabPageFragment multiTabPageFragment6 = this.LIZIZ;
                    if (multiTabPageFragment6 != null) {
                        multiTabPageFragment6.requestDisallowInterceptTouchEvent(true);
                    }
                    this.LJIIJ = true;
                } else if (Math.abs(rawY2) < LIZ()) {
                    Math.abs(rawX);
                    LIZ();
                }
            }
        }
        if (this.LJIIIZ || this.LJIIJ || zAreEqual) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC926890a7Q
    public final boolean onTouchEvent(MotionEvent motionEvent) throws JSONException {
        boolean z;
        boolean z2;
        Integer numValueOf;
        float translationY;
        View view;
        InterfaceC926900a7R interfaceC926900a7R;
        Boolean value = ((C04ZS) this.LJIIL.getValue()).a.getValue();
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(value, bool);
        MultiTabPageFragment multiTabPageFragment = this.LIZIZ;
        if (multiTabPageFragment != null && multiTabPageFragment.uV()) {
            z = true;
        } else {
            z = false;
        }
        if (this.LIZLLL == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                this.LJIIIZ = false;
                this.LJIIJ = false;
                this.LJI = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                this.LJII = rawY;
                this.LJIIIIZZ = rawY;
            } else if (numValueOf != null) {
                if (numValueOf.intValue() == 2) {
                    float rawX = motionEvent.getRawX() - this.LJI;
                    float rawY2 = motionEvent.getRawY() - this.LJII;
                    motionEvent.getRawX();
                    float rawY3 = motionEvent.getRawY() - this.LJIIIIZZ;
                    motionEvent.getRawX();
                    this.LJIIIIZZ = motionEvent.getRawY();
                    if (Math.abs(rawY2) > LIZ() && Math.abs(rawY2) > Math.abs(rawX)) {
                        if (!this.LJIIIZ && ((rawY2 > 0.0f && z) || (rawY2 < 0.0f && zAreEqual))) {
                            MultiTabPageFragment multiTabPageFragment2 = this.LIZIZ;
                            if (multiTabPageFragment2 != null) {
                                multiTabPageFragment2.requestDisallowInterceptTouchEvent(true);
                            }
                            MultiTabPageFragment multiTabPageFragment3 = this.LIZIZ;
                            if (multiTabPageFragment3 != null && (interfaceC926900a7R = (InterfaceC926900a7R) multiTabPageFragment3.u.getValue()) != null) {
                                interfaceC926900a7R.LIZIZ();
                            }
                            this.LJIIIZ = true;
                        }
                        if (this.LJIIIZ) {
                            View view2 = this.LIZJ;
                            if (view2 != null) {
                                translationY = view2.getTranslationY();
                            } else {
                                translationY = 0.0f;
                            }
                            float f = translationY + rawY3;
                            if (0.0f <= f && f <= this.LJ && (view = this.LIZJ) != null) {
                                view.setTranslationY(f);
                            }
                            MultiTabPageFragment multiTabPageFragment4 = this.LIZIZ;
                            if (multiTabPageFragment4 != null) {
                                multiTabPageFragment4.AV(true);
                                return true;
                            }
                        }
                    } else if (Math.abs(rawX) > LIZ() && Math.abs(rawX) * 0.5f > Math.abs(rawY2) && rawX > 0.0f && z2) {
                        LiveInnerMultiTabConfig.LJIIIIZZ.getClass();
                        if (!LiveInnerMultiTabConfig.Companion.LIZJ()) {
                            return false;
                        }
                        if (!this.LJIIJ) {
                            MultiTabPageFragment multiTabPageFragment5 = this.LIZIZ;
                            if (multiTabPageFragment5 != null) {
                                multiTabPageFragment5.requestDisallowInterceptTouchEvent(true);
                            }
                            this.LJIIJ = true;
                            return true;
                        }
                    }
                } else {
                    if (numValueOf.intValue() == 1) {
                        float rawY4 = motionEvent.getRawY() - this.LJII;
                        float rawX2 = motionEvent.getRawX() - this.LJI;
                        if (this.LJIIIZ) {
                            if (rawY4 >= 0.0f && !Intrinsics.areEqual(((C04ZS) this.LJIIL.getValue()).a.getValue(), bool)) {
                                MultiTabPageFragment multiTabPageFragment6 = this.LIZIZ;
                                if (multiTabPageFragment6 != null) {
                                    MultiTabPageFragment.vV(multiTabPageFragment6, true, null, false, 14);
                                }
                            } else {
                                MultiTabPageFragment multiTabPageFragment7 = this.LIZIZ;
                                if (multiTabPageFragment7 != null) {
                                    MultiTabPageFragment.vV(multiTabPageFragment7, false, null, false, 14);
                                }
                            }
                        } else if (zAreEqual && rawY4 < LIZ() && rawX2 < LIZ()) {
                            MultiTabPageFragment multiTabPageFragment8 = this.LIZIZ;
                            if (multiTabPageFragment8 != null) {
                                MultiTabPageFragment.vV(multiTabPageFragment8, false, null, false, 14);
                            }
                        } else if (this.LJIIJ && rawX2 > rawY4 && rawX2 > this.LJFF && z2) {
                            ((C04ZS) this.LJIIL.getValue()).h.setValue(bool);
                        }
                        MultiTabPageFragment multiTabPageFragment9 = this.LIZIZ;
                        if (multiTabPageFragment9 != null) {
                            multiTabPageFragment9.requestDisallowInterceptTouchEvent(false);
                        }
                        this.LJIIIZ = false;
                        this.LJIIJ = false;
                        this.LJI = 0.0f;
                        this.LJII = 0.0f;
                        return true;
                    }
                    if (numValueOf.intValue() == 3) {
                        MultiTabPageFragment multiTabPageFragment10 = this.LIZIZ;
                        if (multiTabPageFragment10 != null) {
                            multiTabPageFragment10.requestDisallowInterceptTouchEvent(false);
                        }
                        this.LJIIIZ = false;
                        this.LJIIJ = false;
                        this.LJI = 0.0f;
                        this.LJII = 0.0f;
                        return true;
                    }
                }
            }
        }
        return true;
    }

    public MultiTabTouchInterceptor(FragmentActivity activity, MultiTabPageFragment multiTabPageFragment, View view, int i) {
        float fLIZJ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = multiTabPageFragment;
        this.LIZJ = view;
        this.LIZLLL = i;
        if (C302960BnP.LIZ() != null) {
            fLIZJ = C926850a7M.Zk1();
        } else {
            fLIZJ = C1621630sBy.LIZJ(60.0f);
        }
        this.LJ = fLIZJ;
        this.LJFF = ScreenUtils.getScreenWidth(activity) / 2;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 763));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 764));
    }
}
