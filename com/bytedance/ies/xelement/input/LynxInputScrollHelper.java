package com.bytedance.ies.xelement.input;

import X.C2293351Eiw;
import X.ViewTreeObserverOnGlobalLayoutListenerC2293211Eii;
import Y.ARunnableS385S0100000_49;
import Y.ARunnableS48S0101000_49;
import android.app.Activity;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.ies.xelement.input.LynxInputScrollHelper;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.KeyboardEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll;
import com.lynx.tasm.behavior.ui.scroll.AndroidScrollView;
import com.lynx.tasm.utils.ContextUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class LynxInputScrollHelper {
    public final LynxBaseInputView LIZ;
    public boolean LIZIZ;
    public final LynxContext LIZJ;
    public ViewTreeObserverOnGlobalLayoutListenerC2293211Eii LIZLLL;
    public C2293351Eiw LJ;
    public final KeyboardEvent LJFF;
    public Rect LJI;
    public int LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;

    public static final class Companion {

        public enum SCROLL_ALGORITHM {
            NONE,
            IMMERSIVE,
            NORMAL,
            NOTHING
        }
    }

    public final void LJFF() {
        this.LJII = this.LJFF.getEventViewHeight();
        Rect displayFrame = this.LJFF.getDisplayFrame();
        Intrinsics.checkNotNullExpressionValue(displayFrame, "mKeyboardEvent.displayFrame");
        this.LJI = displayFrame;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1Eii, android.view.ViewTreeObserver$OnGlobalLayoutListener] */
    public final void LIZJ() {
        if (this.LIZIZ) {
            LLog.d("LynxInputScrollHelper", "inputScrollerHelper has already initialized");
            return;
        }
        if (this.LJFF.getKeyboardMonitor() == null) {
            LLog.d("LynxInputScrollHelper", "keyboardMonitor has not been created");
            return;
        }
        this.LJ = this.LIZ.getEditText();
        if (LIZIZ() != Companion.SCROLL_ALGORITHM.NONE) {
            ?? r2 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1Eii
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    boolean z;
                    LynxInputScrollHelper this$0 = this.a;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    this$0.LJFF();
                    if (this$0.LIZLLL()) {
                        int height = this$0.LJFF.getKeyboardMonitor().getDecorView().getHeight();
                        int i = this$0.LJII;
                        if (height / i < 0.8d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int i2 = i - height;
                        if (this$0.LJIIL != i2) {
                            this$0.LJIILJJIL = true;
                            this$0.LJIIL = i2;
                        } else {
                            this$0.LJIILJJIL = false;
                        }
                        if (this$0.LJIILJJIL) {
                            if (z) {
                                C2293351Eiw c2293351Eiw = this$0.LJ;
                                if (c2293351Eiw != null && c2293351Eiw.isFocused()) {
                                    LynxBaseUI parentBaseUI = this$0.LIZ.getParentBaseUI();
                                    while (true) {
                                        if (parentBaseUI == null) {
                                            break;
                                        }
                                        if (parentBaseUI instanceof AbsLynxUIScroll) {
                                            height -= ((LynxUI) parentBaseUI).getView().getTop();
                                            break;
                                        }
                                        parentBaseUI = parentBaseUI.getParentBaseUI();
                                    }
                                    this$0.LJIILIIL = height;
                                    this$0.LJ();
                                }
                            } else if (this$0.LJIIIZ) {
                                LynxBaseUI parentBaseUI2 = this$0.LIZ.getParentBaseUI();
                                while (true) {
                                    if (parentBaseUI2 == null) {
                                        break;
                                    }
                                    if (parentBaseUI2 instanceof AbsLynxUIScroll) {
                                        LynxUI lynxUI = (LynxUI) parentBaseUI2;
                                        if (((ViewGroup) lynxUI.getView()).getChildAt(0).getPaddingBottom() != 0) {
                                            ((ViewGroup) lynxUI.getView()).getChildAt(0).setPadding(0, 0, 0, 0);
                                        }
                                    } else {
                                        parentBaseUI2 = parentBaseUI2.getParentBaseUI();
                                    }
                                }
                            }
                        }
                    }
                    this$0.LIZ.onKeyboardGlobalLayout();
                }
            };
            this.LIZLLL = r2;
            this.LJFF.addOnGlobalLayoutListener(this.LJ, r2);
        }
        this.LIZIZ = true;
    }

    public final boolean LIZLLL() {
        if (ContextUtils.getActivity(this.LIZJ) == null || !this.LJIIJJI || TextUtils.equals(this.LJIIIIZZ, "none") || LIZIZ() == Companion.SCROLL_ALGORITHM.NONE || this.LJFF.getKeyboardMonitor() == null) {
            return false;
        }
        return true;
    }

    public final Companion.SCROLL_ALGORITHM LIZIZ() {
        Activity activity = ContextUtils.getActivity(this.LIZJ);
        if (activity != null) {
            int i = activity.getWindow().getAttributes().softInputMode & ReportExperiment.MASK_REPORT & ReportExperiment.MASK_REPORT;
            if (i != 16) {
                if (i != 32) {
                    if (i != 48) {
                        return Companion.SCROLL_ALGORITHM.NONE;
                    }
                    return Companion.SCROLL_ALGORITHM.NOTHING;
                }
                return Companion.SCROLL_ALGORITHM.NONE;
            }
            Activity activity2 = ContextUtils.getActivity(this.LIZJ);
            if (activity2 != null && (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity2.getWindow())) & 1024) != 0) {
                return Companion.SCROLL_ALGORITHM.IMMERSIVE;
            }
            return Companion.SCROLL_ALGORITHM.NORMAL;
        }
        return Companion.SCROLL_ALGORITHM.NONE;
    }

    public final void LJ() {
        int iHeight;
        int iHeight2;
        int iHeight3;
        if (ContextUtils.getActivity(this.LIZJ) == null) {
            return;
        }
        if (!this.LIZIZ) {
            this.LJFF.start();
            LIZJ();
        }
        if (this.LJ == null && this.LJFF.getKeyboardMonitor() == null) {
            return;
        }
        if (this.LJII == 0) {
            LJFF();
            if (this.LJII == 0) {
                return;
            }
        }
        Rect rect = new Rect();
        C2293351Eiw c2293351Eiw = this.LJ;
        Intrinsics.checkNotNull(c2293351Eiw);
        c2293351Eiw.getDrawingRect(rect);
        for (LynxBaseUI parentBaseUI = this.LIZ.getParentBaseUI(); parentBaseUI != null; parentBaseUI = parentBaseUI.getParentBaseUI()) {
            if (parentBaseUI instanceof AbsLynxUIScroll) {
                C2293351Eiw c2293351Eiw2 = this.LJ;
                if (c2293351Eiw2 != null && c2293351Eiw2.isFocused()) {
                    LynxUI lynxUI = (LynxUI) parentBaseUI;
                    if (!(lynxUI.getView() instanceof AndroidScrollView)) {
                        return;
                    }
                    Companion.SCROLL_ALGORITHM scroll_algorithmLIZIZ = LIZIZ();
                    LJFF();
                    if (scroll_algorithmLIZIZ == Companion.SCROLL_ALGORITHM.NORMAL) {
                        if (this.LJIIIZ) {
                            ((ViewGroup) lynxUI.getView()).offsetDescendantRectToMyCoords(this.LJ, rect);
                            int bottom = ((ViewGroup) lynxUI.getView()).getChildAt(0).getBottom() - rect.bottom;
                            if (TextUtils.equals(this.LJIIIIZZ, "center")) {
                                iHeight3 = bottom - ((this.LJIILIIL - rect.height()) / 2);
                            } else {
                                iHeight3 = bottom - this.LJIIJ;
                            }
                            if (iHeight3 >= 0) {
                                return;
                            }
                            View view = lynxUI.getView();
                            if (view != null) {
                                AndroidScrollView androidScrollView = (AndroidScrollView) view;
                                View childAt = androidScrollView.getChildAt(0);
                                if (childAt.getPaddingBottom() != 0) {
                                    androidScrollView.setFillViewport(true);
                                    childAt.setPadding(0, 0, 0, childAt.getPaddingBottom() - iHeight3);
                                    LIZ(androidScrollView, iHeight3);
                                    return;
                                } else {
                                    if (childAt.getPaddingBottom() == 0) {
                                        childAt.setPadding(0, 0, 0, -iHeight3);
                                        LIZ(androidScrollView, iHeight3);
                                        return;
                                    }
                                    return;
                                }
                            }
                            throw new NullPointerException("null cannot be cast to non-null type com.lynx.tasm.behavior.ui.scroll.AndroidScrollView");
                        }
                        ((ViewGroup) lynxUI.getView()).getChildAt(0).setPadding(0, 0, 0, 0);
                        return;
                    }
                    if (scroll_algorithmLIZIZ == Companion.SCROLL_ALGORITHM.IMMERSIVE || scroll_algorithmLIZIZ == Companion.SCROLL_ALGORITHM.NOTHING) {
                        View view2 = lynxUI.getView();
                        if (view2 != null) {
                            AndroidScrollView androidScrollView2 = (AndroidScrollView) view2;
                            View childAt2 = androidScrollView2.getChildAt(0);
                            int[] iArr = {-1, -1};
                            C2293351Eiw c2293351Eiw3 = this.LJ;
                            Intrinsics.checkNotNull(c2293351Eiw3);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c2293351Eiw3, iArr);
                            int i = iArr[0];
                            int i2 = iArr[1];
                            C2293351Eiw c2293351Eiw4 = this.LJ;
                            Intrinsics.checkNotNull(c2293351Eiw4);
                            int width = c2293351Eiw4.getWidth() + i;
                            int i3 = iArr[1];
                            C2293351Eiw c2293351Eiw5 = this.LJ;
                            Intrinsics.checkNotNull(c2293351Eiw5);
                            Rect rect2 = new Rect(i, i2, width, i3 + c2293351Eiw5.getHeight());
                            int height = (this.LJFF.getKeyboardMonitor().getDecorView().getHeight() + this.LJI.top) - rect2.bottom;
                            if (TextUtils.equals(this.LJIIIIZZ, "center")) {
                                iHeight2 = height - ((this.LJIILIIL - rect2.height()) / 2);
                                iHeight = (this.LJIILIIL - rect2.height()) / 2;
                            } else {
                                iHeight = this.LJIIJ;
                                iHeight2 = height - iHeight;
                            }
                            if (iHeight2 >= 0) {
                                return;
                            }
                            androidScrollView2.offsetDescendantRectToMyCoords(this.LJ, rect2);
                            if (androidScrollView2.getContentHeight() - rect2.bottom >= iHeight) {
                                iHeight = 0;
                            }
                            if (this.LJIIIZ) {
                                int paddingBottom = childAt2.getPaddingBottom();
                                int i4 = this.LJIIL;
                                if (paddingBottom != i4 + iHeight) {
                                    androidScrollView2.setFillViewport(true);
                                    childAt2.setPadding(0, 0, 0, this.LJIIL + iHeight);
                                    LIZ(androidScrollView2, iHeight2);
                                    return;
                                } else {
                                    if (paddingBottom == i4 + iHeight) {
                                        LIZ(androidScrollView2, iHeight2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            ((ViewGroup) lynxUI.getView()).getChildAt(0).setPadding(0, 0, 0, 0);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.lynx.tasm.behavior.ui.scroll.AndroidScrollView");
                    }
                    return;
                }
                return;
            }
        }
    }

    public LynxInputScrollHelper(LynxBaseInputView inputView) {
        Intrinsics.checkNotNullParameter(inputView, "inputView");
        this.LIZ = inputView;
        LynxContext lynxContext = inputView.getLynxContext();
        Intrinsics.checkNotNullExpressionValue(lynxContext, "inputView.lynxContext");
        this.LIZJ = lynxContext;
        KeyboardEvent keyboardEvent = lynxContext.getLynxView().getKeyboardEvent();
        Intrinsics.checkNotNullExpressionValue(keyboardEvent, "lynxContext.lynxView.keyboardEvent");
        this.LJFF = keyboardEvent;
        this.LJI = new Rect();
        this.LJIIIIZZ = "end";
        this.LJIIIZ = true;
        this.LJIIJJI = true;
        this.LJIILIIL = -1;
        if (ContextUtils.getActivity(lynxContext) != null) {
            if (!keyboardEvent.isStart()) {
                if (!UIThreadUtils.isOnUiThread()) {
                    UIThreadUtils.runOnUiThread(new ARunnableS385S0100000_49(this, 25));
                    return;
                } else {
                    keyboardEvent.start();
                    LIZJ();
                    return;
                }
            }
            LIZJ();
            return;
        }
        LLog.e("LynxInputScrollHelper", "input's smart-scroll doesn't work properly since the context is not an activity");
    }

    public final void LIZ(AndroidScrollView androidScrollView, int i) {
        TimonTransmit.android_view_View_post(this.LIZ.getView(), new ARunnableS48S0101000_49(androidScrollView, i, 2));
    }
}
