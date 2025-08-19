package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter;

import X.C1171804bR;
import X.InterfaceC1684230tow;
import X.InterfaceC2334408yZ;
import X.InterfaceC2363391HWs;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeVideoSizePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.ScrollMode;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class OLandscapeVideoSizePresenter extends LandscapeFragmentBasePresenter {
    public ViewPropertyAnimator u;
    public boolean v;
    public boolean w;
    public final Lazy x;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        ViewPropertyAnimator viewPropertyAnimator = this.u;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLandscapeVideoSizePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 370));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Aweme aweme;
        InterfaceC2334408yZ gesture;
        Intrinsics.checkNotNullParameter(view, "view");
        LandscapeFeedItem landscapeFeedItemLLFZ = LLFZ();
        if (landscapeFeedItemLLFZ != null) {
            aweme = landscapeFeedItemLLFZ.getAweme();
        } else {
            aweme = null;
        }
        if (!LongerVideoSizeUtils.isHorizontal(aweme)) {
            return;
        }
        LLJLLL().H.observe(getQContext().lifecycleOwner(), new C1171804bR(new ALambdaS888S0100000_4(this, 354)));
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (gesture = interfaceC1684230tow.getGesture()) != null) {
            gesture.LL(new InterfaceC2363391HWs() { // from class: X.09F5
                @Override // X.InterfaceC2363391HWs
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC2363391HWs
                public final void LIZJ() {
                }

                @Override // X.InterfaceC2363391HWs
                public final void LJJIJIIJI(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
                }

                @Override // X.InterfaceC2363391HWs
                public final void LJJL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
                }

                @Override // X.InterfaceC2363391HWs
                public final void LJJLJ(MotionEvent motionEvent) {
                }

                @Override // X.InterfaceC2363391HWs
                public final void LLIIZ(MotionEvent motionEvent) {
                }

                @Override // X.InterfaceC2363391HWs
                public final void LLILIL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
                }

                @Override // X.InterfaceC2363391HWs
                public void onTouchEvent(MotionEvent motionEvent) {
                    C2334508ya.onTouchEvent(this, motionEvent);
                }

                @Override // X.InterfaceC2363391HWs
                public final void LJJIZ(ScrollMode mode) {
                    Intrinsics.checkNotNullParameter(mode, "mode");
                }

                @Override // X.InterfaceC2363391HWs
                public final void LJLJJL(ScrollMode mode) {
                    Intrinsics.checkNotNullParameter(mode, "mode");
                }

                @Override // X.InterfaceC2363391HWs
                public final void onLongPress(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // X.InterfaceC2363391HWs
                public final void LLILLL(C09F6 scaleParams) {
                    InterfaceC1684120tol interfaceC1684120tolLIZJ;
                    ViewGroup view2;
                    Intrinsics.checkNotNullParameter(scaleParams, "scaleParams");
                    InterfaceC1684230tow interfaceC1684230tow2 = this.a.h;
                    if (interfaceC1684230tow2 != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow2.LIZJ()) != null && (view2 = interfaceC1684120tolLIZJ.getView()) != null) {
                        this.a.v = true;
                        view2.setScaleX(Math.max(Math.min(view2.getScaleX() * scaleParams.LIZJ, 2.0f), 0.5f));
                        view2.setScaleY(Math.max(Math.min(view2.getScaleY() * scaleParams.LIZJ, 2.0f), 0.5f));
                        view2.setPivotX(scaleParams.LIZ);
                        view2.setPivotY(scaleParams.LIZIZ);
                    }
                }

                @Override // X.InterfaceC2363391HWs
                public final void onUp(MotionEvent motionEvent) {
                    InterfaceC1684230tow interfaceC1684230tow2;
                    InterfaceC1684120tol interfaceC1684120tolLIZJ;
                    ViewGroup view2;
                    boolean z;
                    float f;
                    OLandscapeVideoSizePresenter oLandscapeVideoSizePresenter = this.a;
                    if ((oLandscapeVideoSizePresenter.v || oLandscapeVideoSizePresenter.w) && (interfaceC1684230tow2 = oLandscapeVideoSizePresenter.h) != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow2.LIZJ()) != null && (view2 = interfaceC1684120tolLIZJ.getView()) != null) {
                        C09C4 value = this.a.LLJLLL().H.getValue();
                        if (value != null && value.LIZ) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = 0.0f;
                        if (!z) {
                            if (view2.getScaleX() <= 1.0f && view2.getScaleY() <= 1.0f) {
                                this.a.LLLIILIL(view2, 0.0f, 0.0f, true);
                                return;
                            } else {
                                this.a.LLJLLL().H.setValue(new C09C4(true, true, true, true, "gesture"));
                                C2313008v7.LIZ.onShow();
                                return;
                            }
                        }
                        if (view2.getScaleX() >= 0.8f && view2.getScaleY() >= 0.8f) {
                            C09DT c09dt = (C09DT) this.a.x.getValue();
                            if (c09dt != null) {
                                f = c09dt.l;
                            } else {
                                f = 0.0f;
                            }
                            C09DT c09dt2 = (C09DT) this.a.x.getValue();
                            if (c09dt2 != null) {
                                f2 = c09dt2.f1319m;
                            }
                            this.a.LLLIILIL(view2, Math.min(f, Math.max(view2.getTranslationX(), -f)), Math.min(f2, Math.max(view2.getTranslationY(), -f2)), true);
                            return;
                        }
                        this.a.LLJLLL().H.setValue(new C09C4(false, true, true, true, "gesture"));
                    }
                }

                @Override // X.InterfaceC2363391HWs
                public final void LLJJIJIIJIL(MotionEvent motionEvent, TouchSide touchSide) {
                    Intrinsics.checkNotNullParameter(touchSide, "touchSide");
                    OLandscapeVideoSizePresenter oLandscapeVideoSizePresenter = this.a;
                    oLandscapeVideoSizePresenter.v = false;
                    oLandscapeVideoSizePresenter.w = false;
                }

                @Override // X.InterfaceC2363391HWs
                public final void LJJLL(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    InterfaceC1684120tol interfaceC1684120tolLIZJ;
                    ViewGroup view2;
                    InterfaceC1684230tow interfaceC1684230tow2 = this.a.h;
                    if (interfaceC1684230tow2 != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow2.LIZJ()) != null && (view2 = interfaceC1684120tolLIZJ.getView()) != null) {
                        this.a.w = true;
                        view2.setTranslationY(view2.getTranslationY() - (f2 * view2.getScaleY()));
                        view2.setTranslationX(view2.getTranslationX() - (f * view2.getScaleX()));
                    }
                }
            });
        }
    }

    public final void LLLIILIL(View view, float f, float f2, boolean z) {
        if (z) {
            ViewPropertyAnimator duration = view.animate().translationX(f).translationY(f2).scaleX(1.0f).scaleY(1.0f).setDuration(300L);
            this.u = duration;
            if (duration != null) {
                duration.start();
                return;
            }
            return;
        }
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }
}
