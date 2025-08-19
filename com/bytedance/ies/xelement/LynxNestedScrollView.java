package com.bytedance.ies.xelement;

import X.C2288001EaJ;
import X.C2288071EaQ;
import X.InterfaceC2288101EaT;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.LynxNestedScrollView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxScrollEvent;
import java.util.Map;

/* loaded from: classes46.dex */
public class LynxNestedScrollView extends AbsLynxUIScroll<C2288071EaQ> implements InterfaceC2288101EaT {
    public boolean mEnableScrollEvent;
    public boolean mEnableScrollTap;
    public boolean mEnableScrollTopLowerEvent;
    public boolean mEnableScrollTopUpperEvent;
    public boolean mEnableScrollY;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public Rect getBoundRectForOverflow() {
        return null;
    }

    @Override // X.InterfaceC2288101EaT
    public void onScrollCancel() {
    }

    @Override // X.InterfaceC2288101EaT
    public void onScrollStart() {
    }

    @Override // X.InterfaceC2288101EaT
    public void onScrollStateChanged(int i) {
    }

    @Override // X.InterfaceC2288101EaT
    public void onScrollStop() {
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void scrollInto(LynxBaseUI lynxBaseUI, boolean z, String str, String str2, int i) {
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void scrollToIndex(int i) {
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setLowerThreshole(int i) {
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollLeft(int i) {
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollTop(int i) {
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setUpperThreshole(int i) {
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getScrollY() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getScrollX() {
        return ((C2288071EaQ) this.mView).getHScrollView().getScrollX();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public void invalidate() {
        ((C2288071EaQ) this.mView).getLinearLayout().invalidate();
    }

    private void handleScrollDirection() {
        if (this.mEnableScrollY) {
            ((C2288071EaQ) this.mView).setOrientation(1);
        } else {
            ((C2288071EaQ) this.mView).setOrientation(0);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        int i = this.mPaddingLeft + this.mBorderLeftWidth;
        int i2 = this.mPaddingRight + this.mBorderRightWidth;
        ((C2288071EaQ) this.mView).setPadding(i, this.mPaddingTop + this.mBorderTopWidth, i2, this.mPaddingBottom + this.mBorderBottomWidth);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        boolean z;
        if (((C2288071EaQ) this.mView).getOrientation() == 0) {
            z = true;
        } else {
            z = false;
        }
        int width = getWidth();
        int height = getHeight();
        for (int i = 0; i < getChildCount(); i++) {
            LynxBaseUI childAt = getChildAt(i);
            if (z) {
                width = Math.max(width, childAt.getWidth() + childAt.getLeft());
            } else {
                height = Math.max(height, childAt.getHeight() + childAt.getTop());
            }
        }
        C2288071EaQ c2288071EaQ = (C2288071EaQ) this.mView;
        c2288071EaQ.h = height;
        c2288071EaQ.g = width;
        C2288001EaJ c2288001EaJ = c2288071EaQ.a;
        if (c2288001EaJ != null) {
            c2288001EaJ.requestLayout();
        }
        super.measure();
    }

    public LynxNestedScrollView(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollTap(boolean z) {
        this.mEnableScrollTap = z;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollX(boolean z) {
        this.mEnableScrollY = !z;
        handleScrollDirection();
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollY(boolean z) {
        this.mEnableScrollY = z;
        handleScrollDirection();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C2288071EaQ createView(Context context) {
        C2288071EaQ c2288071EaQ = new C2288071EaQ(context);
        c2288071EaQ.setOnScrollListener(new InterfaceC2288101EaT() { // from class: X.1EaU
            @Override // X.InterfaceC2288101EaT
            public final void onScrollCancel() {
            }

            @Override // X.InterfaceC2288101EaT
            public final void onScrollChanged(int i, int i2, int i3, int i4) {
            }

            @Override // X.InterfaceC2288101EaT
            public final void onScrollStart() {
            }

            @Override // X.InterfaceC2288101EaT
            public final void onScrollStop() {
            }

            @Override // X.InterfaceC2288101EaT
            public final void onScrollStateChanged(int i) {
                LynxNestedScrollView lynxNestedScrollView = this.a;
                if (!lynxNestedScrollView.mEnableScrollTap) {
                    if (i != 0) {
                        lynxNestedScrollView.recognizeGesturere();
                    }
                } else {
                    if (i != 1) {
                        return;
                    }
                    lynxNestedScrollView.recognizeGesturere();
                }
            }
        });
        return c2288071EaQ;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map == null) {
            return;
        }
        this.mEnableScrollTopUpperEvent = false;
        this.mEnableScrollTopLowerEvent = false;
        this.mEnableScrollEvent = false;
        if (map.containsKey("scrolltolower")) {
            this.mEnableScrollTopLowerEvent = true;
        }
        if (map.containsKey("scrolltoupper")) {
            this.mEnableScrollTopUpperEvent = true;
        }
        if (map.containsKey("scroll")) {
            this.mEnableScrollEvent = true;
        }
        if (this.mEnableScrollTopLowerEvent || this.mEnableScrollTopUpperEvent || this.mEnableScrollEvent) {
            ((C2288071EaQ) this.mView).setOnScrollListener(this);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollBarEnable(boolean z) {
        try {
            ((C2288071EaQ) this.mView).setScrollBarEnable(Boolean.valueOf(z).booleanValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.LynxNestedScrollView", "setScrollBarEnable", "java/lang/Exception", ProfileManager.VERSION);
            LLog.e("UIScrollView", e.getMessage());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void drawChild(LynxFlattenUI lynxFlattenUI, Canvas canvas) {
        lynxFlattenUI.draw(canvas);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void scrollInto(LynxBaseUI lynxBaseUI, boolean z, String str, String str2) {
        scrollInto(lynxBaseUI, z, str, str2, 0);
    }

    @Override // X.InterfaceC2288101EaT
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        View childAt;
        if (this.mEnableScrollEvent) {
            sendCustomEvent(i, i2, i3, i4, "scroll");
        }
        if (i == i3 && i == 0) {
            if (i2 == 0) {
                if (this.mEnableScrollTopUpperEvent) {
                    sendCustomEvent(i, i2, i3, i4, "scrolltoupper");
                    return;
                }
                return;
            } else {
                View childAt2 = ((ViewGroup) this.mView).getChildAt(0);
                if (childAt2 != null && childAt2.getMeasuredHeight() == getScrollY() + this.mView.getMeasuredHeight() && this.mEnableScrollTopLowerEvent) {
                    sendCustomEvent(i, i2, i3, i4, "scrolltolower");
                    return;
                }
                return;
            }
        }
        if (i2 == i4 && i2 == 0) {
            if (i == 0 || (i > 0 && i3 == 0)) {
                if (this.mEnableScrollTopUpperEvent) {
                    sendCustomEvent(i, i2, i3, i4, "scrolltoupper");
                }
            } else {
                if (((C2288071EaQ) this.mView).getHScrollView() == null || (childAt = ((C2288071EaQ) this.mView).getHScrollView().getChildAt(0)) == null || i != childAt.getMeasuredWidth() - this.mView.getMeasuredWidth() || !this.mEnableScrollTopLowerEvent) {
                    return;
                }
                sendCustomEvent(i, i2, i3, i4, "scrolltolower");
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void sendCustomEvent(int i, int i2, int i3, int i4, String str) {
        LynxScrollEvent lynxScrollEventCreateScrollEvent = LynxScrollEvent.createScrollEvent(getSign(), str);
        lynxScrollEventCreateScrollEvent.setScrollParams(i, i2, ((C2288071EaQ) this.mView).getContentHeight(), ((C2288071EaQ) this.mView).getContentWidth(), i3 - i, i4 - i2);
        if (getLynxContext() != null) {
            getLynxContext().getEventEmitter().sendCustomEvent(lynxScrollEventCreateScrollEvent);
        }
    }
}
