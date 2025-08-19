package com.bytedance.ies.xelement.viewpager.childitem;

import X.C2183851ASe;
import X.C2288011EaK;
import X.C2288031EaM;
import Y.ATListenerS12S0010000_49;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.xelement.viewpager.LynxTabBarView;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LynxFoldSlotDrag extends AbsLynxUIScroll<C2288031EaM> {
    public LynxTabBarView mTabbarView;
    public WeakReference<C2183851ASe> mViewPager;

    /* renamed from: setEnableScroll$lambda-0, reason: not valid java name */
    public static final boolean m564setEnableScroll$lambda0(boolean z, View view, MotionEvent motionEvent) {
        return !z;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public Rect getBoundRectForOverflow() {
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void scrollToIndex(int i) {
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void sendCustomEvent(int i, int i2, int i3, int i4, String str) {
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setLowerThreshole(int i) {
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollBarEnable(boolean z) {
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollLeft(int i) {
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollTap(boolean z) {
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollTop(int i) {
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollX(boolean z) {
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollY(boolean z) {
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setUpperThreshole(int i) {
    }

    public final LynxTabBarView getTabBarView() {
        return this.mTabbarView;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getScrollX() {
        return this.mView.getScrollX();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getScrollY() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public void invalidate() {
        super.invalidate();
        LinearLayout linearLayout = ((C2288031EaM) this.mView).getLinearLayout();
        if (linearLayout != null) {
            linearLayout.invalidate();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        int i = this.mPaddingLeft + this.mBorderLeftWidth;
        int i2 = this.mPaddingRight + this.mBorderRightWidth;
        ((C2288031EaM) this.mView).setPadding(i, this.mPaddingTop + this.mBorderTopWidth, i2, this.mPaddingBottom + this.mBorderBottomWidth);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        boolean z;
        if (((C2288031EaM) this.mView).getOrientation() == 0) {
            z = true;
        } else {
            z = false;
        }
        int width = getWidth();
        int height = getHeight();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            LynxBaseUI childAt = getChildAt(i);
            if (z) {
                width = Math.max(width, childAt.getWidth() + childAt.getLeft());
            } else {
                height = Math.max(height, childAt.getHeight() + childAt.getTop());
            }
        }
        C2288031EaM c2288031EaM = (C2288031EaM) this.mView;
        c2288031EaM.h = height;
        c2288031EaM.g = width;
        C2288011EaK c2288011EaK = c2288031EaM.a;
        if (c2288011EaK != null) {
            c2288011EaK.requestLayout();
        }
        super.measure();
    }

    @LynxProp(defaultBoolean = true, name = "enable-drag")
    public final void setEnableDrag(boolean z) {
        setEnableScroll(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxFoldSlotDrag(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C2288031EaM createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C2288031EaM(context);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [android.view.View] */
    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setEnableScroll(boolean z) {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getView(), new ATListenerS12S0010000_49(z, 1));
    }

    public final void setViewPager(C2183851ASe viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.mViewPager = new WeakReference<>(viewPager);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setOverflow(Integer num) {
        super.setOverflow(num);
        Comparable comparable = num;
        if (num == null) {
            comparable = Boolean.FALSE;
        }
        handleOverflow(!Intrinsics.areEqual((Object) comparable, (Object) 1));
    }

    private final void addTabBarView(LynxTabBarView lynxTabBarView) throws Throwable {
        C2183851ASe c2183851ASe;
        C2183851ASe c2183851ASe2;
        this.mTabbarView = lynxTabBarView;
        WeakReference<C2183851ASe> weakReference = this.mViewPager;
        if (weakReference != null && (c2183851ASe2 = weakReference.get()) != null) {
            c2183851ASe2.setTabLayout(lynxTabBarView);
        }
        WeakReference<C2183851ASe> weakReference2 = this.mViewPager;
        if (weakReference2 != null && (c2183851ASe = weakReference2.get()) != null) {
            c2183851ASe.setTabBarElementAdded(false);
        }
    }

    private final void handleOverflow(boolean z) {
        ((ViewGroup) this.mView).setClipChildren(!z);
        ((C2288031EaM) this.mView).getLinearLayout().setClipChildren(!z);
        ((C2288031EaM) this.mView).getHScrollView().setClipChildren(!z);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI lynxBaseUI, int i) throws Throwable {
        super.insertChild(lynxBaseUI, i);
        if (lynxBaseUI instanceof LynxUI) {
            lynxBaseUI.setParent(this);
            if (lynxBaseUI instanceof LynxTabBarView) {
                addTabBarView((LynxTabBarView) lynxBaseUI);
            }
        }
    }
}
