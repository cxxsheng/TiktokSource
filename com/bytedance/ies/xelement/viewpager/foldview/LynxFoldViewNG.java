package com.bytedance.ies.xelement.viewpager.foldview;

import X.AbstractC2235581CVd;
import X.C1CV1;
import X.C2288431Eb0;
import X.C2288551EbC;
import Y.ARunnableS0S0200010_49;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.xelement.viewpager.CustomAppBarLayoutNG;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldHeader;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldSlot;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldToolbar;
import com.bytedance.ies.xelement.viewpager.foldview.LynxFoldViewNG;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.appbar.AppBarLayout;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.behavior.ui.scroll.UIScrollView;
import com.lynx.tasm.behavior.ui.utils.LynxUIHelper;
import com.lynx.tasm.featurecount.LynxFeatureCounter;
import com.lynx.tasm.gesture.GestureArenaMember;
import com.lynx.tasm.gesture.detector.GestureDetector;
import com.lynx.tasm.gesture.handler.BaseGestureHandler;
import com.lynx.tasm.utils.ContextUtils;
import com.lynx.tasm.utils.PixelUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.lynx.tasm.utils.UnitUtils;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes46.dex */
public final class LynxFoldViewNG extends BaseLynxFoldView<CustomAppBarLayoutNG, C2288431Eb0> implements GestureArenaMember {
    public static final C2288551EbC Companion = new Object() { // from class: X.1EbC
    };
    public int headerTapSlop;
    public boolean isHeaderFold;
    public boolean isHeaderOverSlot;
    public boolean isHeaderSupportScrollView;
    public boolean isOverflow;
    public boolean isToolBarInteractionEnable;

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public int getMemberScrollX() {
        return 0;
    }

    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView
    public boolean isOffsetSupportHeight() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isScrollContainer() {
        return true;
    }

    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView
    public void updateTabViewOnLynxUITree() {
    }

    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView
    public int getHeaderTapSlopNum() {
        return this.headerTapSlop;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.gesture.GestureArenaMember
    public Map<Integer, BaseGestureHandler> getGestureHandlers() {
        return super.getGestureHandlers();
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public int getMemberScrollY() {
        return ((CustomAppBarLayoutNG) ((AbstractC2235581CVd) this.mView).getAppBarLayout()).getTopAndBottomOffset();
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public void onInvalidate() {
        if (this.mView != 0 && isEnableNewGesture()) {
            ViewCompat.postInvalidateOnAnimation(this.mView);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        getMFoldViewLayout().getAppBarLayout().setScrollListener(null);
    }

    public final void trySetHeaderOverSlot() {
        if (isFoldViewLayoutInited() && this.isOverflow && this.isHeaderOverSlot) {
            C2288431Eb0 mFoldViewLayout = getMFoldViewLayout();
            mFoldViewLayout.bringChildToFront(mFoldViewLayout.getMAppBarLayout());
        }
    }

    @LynxProp(defaultInt = 0, name = "android-header-tap-slop")
    public final void setAndroidHeaderTapSlop(int i) {
        this.headerTapSlop = i;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setGestureDetectors(Map<Integer, GestureDetector> map) {
        super.setGestureDetectors(map);
    }

    @LynxProp(defaultBoolean = false, name = "header-scrollview-enable")
    public final void setHeaderScrollViewEnable(boolean z) {
        this.isHeaderSupportScrollView = z;
    }

    @LynxProp(defaultBoolean = true, name = "toolbar-interaction-enable")
    public final void setToolbarInteractionEnable(boolean z) {
        this.isToolBarInteractionEnable = z;
    }

    public LynxFoldViewNG(LynxContext lynxContext) {
        super(lynxContext);
        this.isToolBarInteractionEnable = true;
    }

    @LynxProp(name = "android-header-over-slot")
    public final void setAndroidHeaderOverSlot(boolean z) {
        this.isHeaderOverSlot = z;
        trySetHeaderOverSlot();
    }

    @LynxProp(name = "header-over-slot")
    public final void setUnifiedHeaderOverSlot(boolean z) {
        this.isHeaderOverSlot = z;
        trySetHeaderOverSlot();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void consumeGesture(boolean z) {
        C2288431Eb0 c2288431Eb0 = (C2288431Eb0) this.mView;
        c2288431Eb0.f4832m = Boolean.valueOf(z);
        if (z) {
            c2288431Eb0.l = false;
        }
    }

    public final void handleHeaderOverflow(boolean z) {
        getMFoldViewLayout().e.setClipChildren(!z);
    }

    public final void handleToolbarOverflow(boolean z) {
        getMFoldViewLayout().f.setClipChildren(!z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void interceptGesture(boolean z) {
        ((C2288431Eb0) this.mView).n = Boolean.valueOf(z);
    }

    @LynxProp(defaultBoolean = false, name = "android-nested-scroll-as-child")
    public final void setNestedScrollAsChild(boolean z) {
        getMFoldViewLayout().setNestedScrollAsChild(z);
    }

    @LynxProp(defaultBoolean = true, name = "tab-movable-enable")
    public final void setTabMovableEnable(boolean z) {
        getMFoldViewLayout().getAppBarLayout().setIsEnableTabbarDrag(z);
    }

    private final boolean isEventTargetInScrollView(EventTarget eventTarget) {
        if (eventTarget instanceof UIScrollView) {
            return true;
        }
        if (eventTarget != null && !(eventTarget instanceof LynxFoldViewNG)) {
            return isEventTargetInScrollView(eventTarget.parent());
        }
        return false;
    }

    private final boolean isToolbarInteractionNotEnable(EventTarget eventTarget) {
        if ((eventTarget instanceof LynxFoldToolbar) && !((LynxBaseUI) eventTarget).isUserInteractionEnabled()) {
            return true;
        }
        if (eventTarget != null && !(eventTarget instanceof LynxFoldViewNG)) {
            return isToolbarInteractionNotEnable(eventTarget.parent());
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        super.afterPropsUpdated(stylesDiffMap);
        if (isEnableScrollMonitor()) {
            getMFoldViewLayout().getAppBarLayout().setScrollListener(new C1CV1() { // from class: X.1Eao
                /* JADX WARN: Type inference failed for: r2v0, types: [android.view.View] */
                @Override // X.C1CV1
                public final void onFling() {
                    this.LIZ.getLynxContext().getLynxViewClient().onFling(new LynxViewClient.ScrollInfo(this.LIZ.getView(), this.LIZ.getTagName(), this.LIZ.getScrollMonitorTag()));
                }

                /* JADX WARN: Type inference failed for: r2v0, types: [android.view.View] */
                @Override // X.C1CV1
                public final void onScrollStart() {
                    this.LIZ.getLynxContext().getLynxViewClient().onScrollStart(new LynxViewClient.ScrollInfo(this.LIZ.getView(), this.LIZ.getTagName(), this.LIZ.getScrollMonitorTag()));
                }

                /* JADX WARN: Type inference failed for: r2v0, types: [android.view.View] */
                @Override // X.C1CV1
                public final void onScrollStop() {
                    this.LIZ.getLynxContext().getLynxViewClient().onScrollStop(new LynxViewClient.ScrollInfo(this.LIZ.getView(), this.LIZ.getTagName(), this.LIZ.getScrollMonitorTag()));
                }
            });
        }
    }

    public final void handleOverflow(boolean z) {
        this.isOverflow = z;
        ((ViewGroup) this.mView).setClipChildren(!z);
        getMFoldViewLayout().d.setClipChildren(!z);
        trySetHeaderOverSlot();
    }

    @LynxProp(defaultBoolean = true, name = "android-enable-touch-stop-fling")
    public final void setEnableTouchStopFling(boolean z) {
        ((CustomAppBarLayoutNG) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMFoldViewLayout(), R.id.a06)).setEnableTouchStopFling(z);
        if (!z) {
            LynxFeatureCounter.count(70, this.mContext.getInstanceId());
        }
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

    private final void changeScrollFlag(boolean z) {
        ViewGroup.LayoutParams layoutParams = getMFoldViewLayout().getCollapsingToolbarLayout().getLayoutParams();
        if (layoutParams != null) {
            AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
            if (z) {
                layoutParams2.setScrollFlags(layoutParams2.getScrollFlags() | 1);
            } else {
                layoutParams2.setScrollFlags((layoutParams2.getScrollFlags() >> 1) << 1);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMFoldViewLayout().getCollapsingToolbarLayout(), layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public boolean isAtBorder(boolean z) {
        if (((CustomAppBarLayoutNG) ((AbstractC2235581CVd) this.mView).getAppBarLayout()).getTopAndBottomOffset() != 0 && ((CustomAppBarLayoutNG) ((AbstractC2235581CVd) this.mView).getAppBarLayout()).getTopAndBottomOffset() != ((AbstractC2235581CVd) this.mView).getAppBarLayout().getTotalScrollRange()) {
            return false;
        }
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C2288431Eb0 createView(Context context) {
        Activity activity = ContextUtils.getActivity(getLynxContext());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createView start: ");
        sb.append(this);
        sb.append(' ');
        sb.append(context);
        sb.append(" realActivity is: ");
        sb.append(activity);
        LLog.i("LynxFoldViewNG", StringBuilderCache.release(sb));
        if (context == null) {
            return null;
        }
        setMFoldViewLayout(new C2288431Eb0(context, this));
        initDefaultValue(context);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("createView end: ");
        sb2.append(this);
        sb2.append(", ");
        sb2.append(getMFoldViewLayout());
        LLog.i("LynxFoldViewNG", StringBuilderCache.release(sb2));
        return getMFoldViewLayout();
    }

    @LynxUIMethod
    public final void getScrollInfo(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putInt("scrollX", 0);
        javaOnlyMap.putInt("scrollY", LynxUIHelper.px2dip(this.mContext, Math.abs(((CustomAppBarLayoutNG) ((AbstractC2235581CVd) this.mView).getAppBarLayout()).getTopAndBottomOffset())));
        javaOnlyMap.putInt("scrollRange", LynxUIHelper.px2dip(this.mContext, getMFoldViewLayout().getCollapsingToolbarLayout().getHeight() - getMFoldViewLayout().getFoldToolBar().getHeight()));
        callback.invoke(0, javaOnlyMap);
    }

    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView, com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI child) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child instanceof LynxUI) {
            this.mChildren.remove(child);
            child.setParent(null);
            if (child instanceof LynxFoldToolbar) {
                C2288431Eb0 mFoldViewLayout = getMFoldViewLayout();
                View view = ((LynxUI) child).getView();
                Intrinsics.checkNotNullExpressionValue(view, "child.view");
                mFoldViewLayout.getClass();
                mFoldViewLayout.getMFoldToolBar().setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(mFoldViewLayout.getMFoldToolBar(), view);
                return;
            }
            if (child instanceof LynxFoldHeader) {
                C2288431Eb0 mFoldViewLayout2 = getMFoldViewLayout();
                View view2 = ((LynxUI) child).getView();
                Intrinsics.checkNotNullExpressionValue(view2, "child.view");
                mFoldViewLayout2.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(mFoldViewLayout2.getMCollapsingToolbarLayout(), view2);
                return;
            }
            if (!(child instanceof LynxFoldSlot)) {
                return;
            }
            C2288431Eb0 mFoldViewLayout3 = getMFoldViewLayout();
            View view3 = ((LynxUI) child).getView();
            Intrinsics.checkNotNullExpressionValue(view3, "child.view");
            mFoldViewLayout3.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(mFoldViewLayout3, view3);
        }
    }

    /* renamed from: onGestureScrollBy$lambda-1, reason: not valid java name */
    public static final void m567onGestureScrollBy$lambda1(LynxFoldViewNG this$0, float f) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        T t2 = this$0.mView;
        if (t2 == 0) {
            return;
        }
        t2.scrollBy(0, (int) f);
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public void onGestureScrollBy(float f, final float f2) {
        if (!isEnableNewGesture()) {
            return;
        }
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: X.1Eb7
            @Override // java.lang.Runnable
            public final void run() {
                LynxFoldViewNG.m567onGestureScrollBy$lambda1(this.a, f2);
            }
        });
    }

    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView
    public void onAppBarOffsetChanged(AppBarLayout appBarLayout, int i) {
        boolean z;
        if (appBarLayout == null) {
            return;
        }
        if (Math.abs(i) >= appBarLayout.getTotalScrollRange()) {
            z = true;
        } else {
            z = false;
        }
        this.isHeaderFold = z;
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public boolean canConsumeGesture(float f, float f2) {
        if (!isEnableNewGesture() || this.mView == 0) {
            return false;
        }
        if (isAtBorder(true) && f2 < 0.0f) {
            return false;
        }
        if (isAtBorder(false) && f2 > 0.0f) {
            return false;
        }
        return true;
    }

    @LynxUIMethod
    public final void scrollBy(ReadableMap readableMap, Callback callback) {
        if (callback == null) {
            return;
        }
        if (readableMap != null && readableMap.hasKey("offset")) {
            UIThreadUtils.runOnUiThreadImmediately(new ARunnableS0S0200010_49(this, PixelUtils.dipToPx(readableMap.getDouble("offset", 0.0d)), callback, 0));
        } else {
            callback.invoke(4, "Invoke scrollBy failed due to param is null");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.gesture.LynxNewGestureDelegate
    public float[] scrollBy(float f, float f2) {
        float[] fArr = new float[4];
        BaseLynxFoldView.doOffsetToMethodWithoutAnim$default(this, 0.0d, (int) f2, 1, null);
        if (Math.abs(f) > Float.MIN_VALUE || Math.abs(f2) > Float.MIN_VALUE) {
            recognizeGesturere();
        }
        fArr[0] = 0.0f;
        float fAbs = Math.abs(((CustomAppBarLayoutNG) ((AbstractC2235581CVd) this.mView).getAppBarLayout()).getTopAndBottomOffset());
        fArr[1] = fAbs;
        fArr[2] = f;
        fArr[3] = f2 - fAbs;
        return fArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, java.lang.Object] */
    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView, com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI child, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child instanceof LynxUI) {
            this.mChildren.add(i, child);
            child.setParent(this);
            if (child instanceof LynxFoldToolbar) {
                C2288431Eb0 mFoldViewLayout = getMFoldViewLayout();
                ?? view = ((LynxFoldToolbar) child).getView();
                Intrinsics.checkNotNullExpressionValue(view, "child.view");
                mFoldViewLayout.getClass();
                mFoldViewLayout.f.setVisibility(0);
                ViewCompat.setPaddingRelative(mFoldViewLayout.f, 0, 0, 0, 0);
                mFoldViewLayout.f.addView(view);
                getMFoldViewLayout().f.setClipChildren(!r7.isOverflow());
                return;
            }
            if (child instanceof LynxFoldHeader) {
                C2288431Eb0 mFoldViewLayout2 = getMFoldViewLayout();
                ?? view2 = ((LynxFoldHeader) child).getView();
                Intrinsics.checkNotNullExpressionValue(view2, "child.view");
                mFoldViewLayout2.getClass();
                mFoldViewLayout2.e.addView((View) view2, 0);
                getMFoldViewLayout().e.setClipChildren(!r7.isOverflow());
                return;
            }
            if (!(child instanceof LynxFoldSlot)) {
                return;
            }
            C2288431Eb0 mFoldViewLayout3 = getMFoldViewLayout();
            View view3 = ((LynxUI) child).getView();
            Intrinsics.checkNotNullExpressionValue(view3, "child.view");
            mFoldViewLayout3.getClass();
            CoordinatorLayout.LayoutParams layoutParams = new CoordinatorLayout.LayoutParams(new ViewGroup.LayoutParams(-1, -1));
            layoutParams.setBehavior(new AppBarLayout.ScrollingViewBehavior());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
            mFoldViewLayout3.addView(view3);
            trySetHeaderOverSlot();
        }
    }

    @LynxUIMethod
    public final void setFoldExpanded(ReadableMap params, Callback callback) {
        int pxWithDisplayMetrics;
        Intrinsics.checkNotNullParameter(params, "params");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("success", Boolean.FALSE);
        if (params.hasKey("offset")) {
            String offsetValue = params.getString("offset", "");
            Intrinsics.checkNotNullExpressionValue(offsetValue, "offsetValue");
            if (!StringsKt__StringsJVMKt.endsWith$default(offsetValue, "px", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(offsetValue, "rpx", false, 2, null)) {
                pxWithDisplayMetrics = -1;
            } else {
                pxWithDisplayMetrics = (int) UnitUtils.toPxWithDisplayMetrics(offsetValue, 0.0f, -1.0f, this.mContext.getScreenMetrics());
            }
            if (params.hasKey("smooth") && !params.getBoolean("smooth")) {
                BaseLynxFoldView.doOffsetToMethodWithoutAnim$default(this, 0.0d, pxWithDisplayMetrics, 1, null);
            } else {
                BaseLynxFoldView.doAnimateOffsetToMethod$default(this, 0.0d, pxWithDisplayMetrics, 1, null);
            }
            javaOnlyMap.put("success", Boolean.TRUE);
        } else {
            javaOnlyMap.put("msg", "no index key");
        }
        if (callback != null) {
            callback.invoke(0, javaOnlyMap);
        }
    }

    private final EventTarget findTargetWithOutToolBar(float f, float f2, UIGroup<?> uIGroup) {
        HashMap map = new HashMap();
        for (int childCount = uIGroup.getChildCount() - 1; -1 < childCount; childCount--) {
            LynxBaseUI childAt = uIGroup.getChildAt(childCount);
            if (!(childAt instanceof LynxFoldToolbar)) {
                if (childAt instanceof UIShadowProxy) {
                    childAt = ((UIShadowProxy) childAt).getChild();
                }
                if (childAt instanceof LynxUI) {
                    View view = ((LynxUI) childAt).getView();
                    Intrinsics.checkNotNullExpressionValue(view, "child.view");
                    map.put(view, childAt);
                }
            }
        }
        return findUIWithCustomLayoutByChildren(f, f2, uIGroup, map);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public EventTarget findUIWithCustomLayout(float f, float f2, UIGroup<?> uIGroup) {
        EventTarget target = super.findUIWithCustomLayout(f, f2, uIGroup);
        if (!this.isToolBarInteractionEnable && isToolbarInteractionNotEnable(target)) {
            Iterator<LynxBaseUI> it = this.mChildren.iterator();
            while (it.hasNext()) {
                if ((it.next() instanceof LynxFoldHeader) && !this.isHeaderFold) {
                    target = findTargetWithOutToolBar(f, f2, this);
                }
            }
        } else if (this.isHeaderSupportScrollView) {
            changeScrollFlag(!isEventTargetInScrollView(target));
        }
        Intrinsics.checkNotNullExpressionValue(target, "target");
        return target;
    }

    /* renamed from: scrollBy$lambda-0, reason: not valid java name */
    public static final void m568scrollBy$lambda0(LynxFoldViewNG this$0, double d, Callback callback) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        float f = (float) d;
        float[] fArrScrollBy = this$0.scrollBy(f, f);
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putDouble("consumedX", (int) PixelUtils.pxToDip(fArrScrollBy[0]));
        javaOnlyMap.putDouble("consumedY", (int) PixelUtils.pxToDip(fArrScrollBy[1]));
        javaOnlyMap.putDouble("unconsumedX", (int) PixelUtils.pxToDip(fArrScrollBy[2]));
        javaOnlyMap.putDouble("unconsumedY", (int) PixelUtils.pxToDip(fArrScrollBy[3]));
        callback.invoke(0, javaOnlyMap);
    }
}
