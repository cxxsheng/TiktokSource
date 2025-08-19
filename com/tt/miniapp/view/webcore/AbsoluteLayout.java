package com.tt.miniapp.view.webcore;

import X.C0XNL;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.map.Map;
import com.tt.miniapp.view.ScreenVisibilityDetector;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class AbsoluteLayout extends ViewGroup {
    public boolean canScroll;
    public final HashSet<String> enableAdLayoutFix;
    public boolean hasChild;
    public final MiniAppContext mAppContext;
    public final NestWebView mBindWebView;
    public final SparseArray<View> mChildren;
    public final ArrayList<Integer> mIndexArray;
    public final int mLayerType;
    public final ScreenVisibilityDetector mScreenVisibilityDetector;
    public int mScrollX;
    public int mScrollY;
    public int mWebScrollX;
    public int mWebScrollY;
    public final ArrayList<IndexNode> mZIndexList;

    public boolean com_tt_miniapp_view_webcore_AbsoluteLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_webcore_AbsoluteLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public int getWebScrollX() {
        return this.mWebScrollX;
    }

    public int getWebScrollY() {
        return this.mWebScrollY;
    }

    private boolean isUpLayer() {
        if (this.mLayerType == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2, 0, 0);
    }

    public boolean isRenderInBrowserEnabled() {
        return this.mBindWebView.isRenderInBrowserEnabled();
    }

    private boolean isTopLayer() {
        if (this.mLayerType == 2) {
            return true;
        }
        return false;
    }

    private void triggerFakeScroll() {
        this.mBindWebView.scrollBy(0, 1);
        this.mBindWebView.scrollBy(0, -1);
    }

    public static class IndexNode implements Comparable<IndexNode> {
        public final int index;
        public final int zIndex;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IndexNode: index=");
            sb.append(this.index);
            sb.append(", zIndex=");
            sb.append(this.zIndex);
            return StringBuilderCache.release(sb);
        }

        @Override // java.lang.Comparable
        public int compareTo(IndexNode indexNode) {
            return Integer.compare(this.zIndex, indexNode.zIndex);
        }

        public IndexNode(int i, int i2) {
            this.index = i;
            this.zIndex = i2;
        }
    }

    private void printIndex() {
        StringBuilder sb = new StringBuilder();
        if (this.mZIndexList != null) {
            for (int i = 0; i < this.mZIndexList.size(); i++) {
                sb.append("[");
                sb.append(this.mZIndexList.get(i).toString());
                sb.append("]");
            }
        }
        sb.append("\n");
        if (this.mIndexArray != null) {
            for (int i2 = 0; i2 < this.mIndexArray.size(); i2++) {
                sb.append("(key=");
                sb.append(i2);
                sb.append(", value=");
                sb.append(this.mIndexArray.get(i2));
                sb.append(")");
            }
        }
        BdpLogger.i("tma_AbsoluteLayout", sb.toString());
    }

    private void updateZIndexInLayout() {
        int childCount = getChildCount();
        if (childCount < 1) {
            return;
        }
        this.mZIndexList.clear();
        this.mIndexArray.clear();
        int i = 0;
        int i2 = 0;
        do {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams() instanceof LayoutParams) {
                this.mZIndexList.add(new IndexNode(i2, ((LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams()).zIndex));
            }
            i2++;
        } while (i2 < childCount);
        Collections.sort(this.mZIndexList);
        do {
            this.mIndexArray.add(Integer.valueOf(this.mZIndexList.get(i).index));
            i++;
        } while (i < childCount);
        if (DebugUtil.debug()) {
            printIndex();
        }
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {
        public boolean isFixed;
        public boolean isFullScreen;
        public Integer rawLeft;
        public Integer rawTop;
        public Integer scrollX;
        public Integer scrollY;
        public int x;
        public int y;
        public int zIndex;

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(int i, int i2, int i3, int i4) {
            super(i, i2);
            this.x = i3;
            this.y = i4;
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public void addAndRegisterPlatformView(View view) {
        addNativeView(view);
        this.mBindWebView.registerPlatformView(view);
    }

    public void addNativeView(View view) {
        this.mChildren.put(view.getId(), view);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        ScreenVisibilityDetector screenVisibilityDetector = this.mScreenVisibilityDetector;
        if (screenVisibilityDetector != null) {
            screenVisibilityDetector.onViewAdded(view);
        }
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ScreenVisibilityDetector screenVisibilityDetector = this.mScreenVisibilityDetector;
        if (screenVisibilityDetector != null) {
            screenVisibilityDetector.onViewRemoved(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        this.mChildren.delete(view.getId());
        INVOKESPECIAL_com_tt_miniapp_view_webcore_AbsoluteLayout_com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_AbsoluteLayout", "dispatchTouchEvent: consumed = ", Boolean.valueOf(zDispatchTouchEvent), "isUpLayer", Boolean.valueOf(isUpLayer()), " event action = ", Integer.valueOf(motionEvent.getAction()));
        }
        return zDispatchTouchEvent;
    }

    public static void INVOKESPECIAL_com_tt_miniapp_view_webcore_AbsoluteLayout_com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(ViewGroup viewGroup, View view) {
        RemoveViewLancet.addHookInfoIfEnabled(viewGroup, view);
        super.removeView(view);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        measureChildren(i, i2);
        setMeasuredDimension(this.mBindWebView.getMeasuredWidth(), UserPublishActiveness.INVALID_VALUE);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        Integer num;
        if (i == this.mIndexArray.size() && (num = this.mIndexArray.get(i2)) != null) {
            return num.intValue();
        }
        return super.getChildDrawingOrder(i, i2);
    }

    public static boolean com_tt_miniapp_view_webcore_AbsoluteLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AbsoluteLayout absoluteLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(absoluteLayout.com_tt_miniapp_view_webcore_AbsoluteLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, absoluteLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.AbsoluteLayout", "com_tt_miniapp_view_webcore_AbsoluteLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void offsetChild(int i, int i2, int i3) {
        View view = this.mChildren.get(i);
        if (view != null) {
            if (i2 != 0) {
                view.offsetLeftAndRight(i2);
            }
            if (i3 != 0) {
                view.offsetTopAndBottom(i3);
            }
        }
    }

    public AbsoluteLayout(MiniAppContext miniAppContext, NestWebView nestWebView, int i) {
        super(miniAppContext.getApplicationContext());
        this.mZIndexList = new ArrayList<>();
        this.mIndexArray = new ArrayList<>();
        this.mChildren = new SparseArray<>();
        this.canScroll = true;
        this.hasChild = false;
        this.mScrollX = 0;
        this.mScrollY = 0;
        this.enableAdLayoutFix = ComponentConfig.Companion.getEnableAdLayoutFix();
        this.mAppContext = miniAppContext;
        this.mBindWebView = nestWebView;
        this.mLayerType = i;
        setChildrenDrawingOrderEnabled(true);
        ScreenVisibilityDetector screenVisibilityDetector = new ScreenVisibilityDetector(this);
        this.mScreenVisibilityDetector = screenVisibilityDetector;
        screenVisibilityDetector.setOnVisibilityChangedListener(new ScreenVisibilityDetector.OnScreenVisibilityChangedListener() { // from class: com.tt.miniapp.view.webcore.AbsoluteLayout.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.tt.miniapp.view.ScreenVisibilityDetector.OnScreenVisibilityChangedListener
            public void onScreenVisibilityChanged(View view, boolean z) {
                if (view instanceof ScreenVisibilityDetector.OnScreenVisibilityChangedListener) {
                    ((ScreenVisibilityDetector.OnScreenVisibilityChangedListener) view).onScreenVisibilityChanged(view, z);
                }
            }
        });
    }

    public void onNativeViewScrolled(int i, int i2, int i3) {
        if (i == -1) {
            return;
        }
        View view = this.mChildren.get(i);
        ScreenVisibilityDetector screenVisibilityDetector = this.mScreenVisibilityDetector;
        if (screenVisibilityDetector != null) {
            screenVisibilityDetector.detect(view);
        }
        if (view != null && view.getVisibility() != 8 && (view.getLayoutParams() instanceof LayoutParams)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (layoutParams.isFullScreen) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBackScrollChanged: viewId=");
            sb.append(i);
            sb.append(", scrollY=");
            sb.append(i3);
            sb.append(" scrollX = ");
            sb.append(i2);
            BdpLogger.i("tma_AbsoluteLayout", StringBuilderCache.release(sb));
            int i4 = layoutParams.x;
            int i5 = layoutParams.y;
            if (layoutParams.rawTop != null && layoutParams.rawLeft != null) {
                if (!layoutParams.isFixed) {
                    layoutParams.scrollX = Integer.valueOf(i2);
                    layoutParams.scrollY = Integer.valueOf(i3);
                    layoutParams.x = layoutParams.rawLeft.intValue() - layoutParams.scrollX.intValue();
                    layoutParams.y = layoutParams.rawTop.intValue() - layoutParams.scrollY.intValue();
                } else {
                    layoutParams.scrollY = 0;
                    layoutParams.scrollX = 0;
                    layoutParams.x = layoutParams.rawLeft.intValue();
                    layoutParams.y = layoutParams.rawTop.intValue();
                }
                offsetChild(i, layoutParams.x - i4, layoutParams.y - i5);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("error: lp:");
                sb2.append(layoutParams.hashCode());
                sb2.append("lp.rawTop: ");
                sb2.append(layoutParams.rawTop);
                sb2.append(", lp.rawLeft: ");
                sb2.append(layoutParams.rawLeft);
                BdpLogger.e("tma_AbsoluteLayout", StringBuilderCache.release(sb2));
                return;
            }
        }
        this.mScrollX = i2;
        this.mScrollY = i3;
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        BdpLogger.i("tma_AbsoluteLayout", "onScrollChanged : ");
    }

    public void onWebScrollChanged(int i, int i2, int i3, int i4) {
        int childCount;
        if (isUpLayer()) {
            this.mWebScrollX = i;
            this.mWebScrollY = i2;
            int i5 = i - i3;
            int i6 = i2 - i4;
            if ((i5 == 0 && i6 == 0) || (childCount = getChildCount()) < 1) {
                return;
            }
            int i7 = 0;
            do {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i7);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams() instanceof LayoutParams)) {
                    LayoutParams layoutParams = (LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    if (!layoutParams.isFixed && !layoutParams.isFullScreen) {
                        int i8 = layoutParams.x - i5;
                        int i9 = layoutParams.y - i6;
                        layoutParams.x = i8;
                        layoutParams.y = i9;
                        if (DebugUtil.DEBUGLOG) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onWebScrollChanged, scrollX = ");
                            sb.append(i);
                            sb.append(" scrollY = ");
                            sb.append(i2);
                            sb.append(" offsetX = ");
                            sb.append(i5);
                            sb.append("  offsetY = ");
                            sb.append(i6);
                            sb.append(" curX = ");
                            sb.append(layoutParams.x);
                            sb.append(" curY = ");
                            sb.append(layoutParams.y);
                            BdpLogger.d("tma_AbsoluteLayout", StringBuilderCache.release(sb));
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.offsetLeftAndRight(-i5);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.offsetTopAndBottom(-i6);
                    }
                }
                i7++;
            } while (i7 < childCount);
            ScreenVisibilityDetector screenVisibilityDetector = this.mScreenVisibilityDetector;
            if (screenVisibilityDetector != null) {
                screenVisibilityDetector.detect();
                return;
            }
            return;
        }
        if (!isRenderInBrowserEnabled()) {
            return;
        }
        this.mWebScrollX = i;
        this.mWebScrollY = i2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_AbsoluteLayout", "onLayout");
        }
        updateZIndexInLayout();
        int childCount = getChildCount();
        if (childCount < 1) {
            return;
        }
        int i5 = 0;
        do {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                int i6 = layoutParams.x;
                int i7 = layoutParams.y;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLayout: viewId=");
                sb.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getId());
                sb.append(", top=");
                sb.append(i7);
                BdpLogger.i("tma_AbsoluteLayout", StringBuilderCache.release(sb));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(i6, i7, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + i6, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() + i7);
            }
            i5++;
        } while (i5 < childCount);
    }

    public void onBoundsChanged(final boolean z, final int i, final int i2, final int i3, final int i4, final int i5) {
        final View view = this.mChildren.get(i);
        if (view != null) {
            if (view.getLayoutParams() instanceof LayoutParams) {
                LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
                if (layoutParams != null) {
                    doOnBoundsChanged(z, view, layoutParams, i, i2, i3, i4, i5);
                    return;
                } else if (view == null) {
                    return;
                }
            }
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1CCB
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onBoundsChanged$0(view, z, i, i2, i3, i4, i5);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBoundsChanged$0(View view, boolean z, int i, int i2, int i3, int i4, int i5) {
        LayoutParams layoutParams;
        if ((view.getLayoutParams() instanceof LayoutParams) && (layoutParams = (LayoutParams) view.getLayoutParams()) != null) {
            doOnBoundsChanged(z, view, layoutParams, i, i2, i3, i4, i5);
        }
    }

    private void doOnBoundsChanged(boolean z, View view, LayoutParams layoutParams, int i, int i2, int i3, int i4, int i5) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        if (layoutParams.isFullScreen) {
            return;
        }
        layoutParams.rawLeft = Integer.valueOf(i2);
        layoutParams.rawTop = Integer.valueOf(i3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set lp: ");
        sb.append(layoutParams.hashCode());
        sb.append("rawLeft&rawTop, lp.rawLeft: ");
        sb.append(layoutParams.rawLeft);
        sb.append(", lp.rawTop: ");
        sb.append(layoutParams.rawTop);
        BdpLogger.i("tma_AbsoluteLayout", StringBuilderCache.release(sb));
        if (view instanceof Map) {
            ((ViewGroup.LayoutParams) layoutParams).width = Math.min(i4, UIUtils.getScreenWidthWithNavBar(this.mAppContext.getApplicationContext()));
            ((ViewGroup.LayoutParams) layoutParams).height = Math.min(i5, UIUtils.getScreenHeightWithNavBar(this.mAppContext.getApplicationContext()));
        } else {
            ((ViewGroup.LayoutParams) layoutParams).width = i4;
            ((ViewGroup.LayoutParams) layoutParams).height = i5;
        }
        if (layoutParams.isFixed) {
            layoutParams.scrollY = 0;
            layoutParams.scrollX = 0;
        }
        if (!this.enableAdLayoutFix.isEmpty() && this.enableAdLayoutFix.contains(view.getClass().getSimpleName())) {
            int iIntValue5 = layoutParams.rawLeft.intValue();
            Integer num = layoutParams.scrollX;
            if (num == null) {
                iIntValue3 = this.mScrollX;
            } else {
                iIntValue3 = num.intValue();
            }
            layoutParams.x = iIntValue5 - iIntValue3;
            int iIntValue6 = layoutParams.rawTop.intValue();
            Integer num2 = layoutParams.scrollY;
            if (num2 == null) {
                iIntValue4 = this.mScrollY;
            } else {
                iIntValue4 = num2.intValue();
            }
            layoutParams.y = iIntValue6 - iIntValue4;
        } else {
            int iIntValue7 = layoutParams.rawLeft.intValue();
            Integer num3 = layoutParams.scrollX;
            if (num3 == null) {
                iIntValue = 0;
            } else {
                iIntValue = num3.intValue();
            }
            layoutParams.x = iIntValue7 - iIntValue;
            int iIntValue8 = layoutParams.rawTop.intValue();
            Integer num4 = layoutParams.scrollY;
            if (num4 == null) {
                iIntValue2 = 0;
            } else {
                iIntValue2 = num4.intValue();
            }
            layoutParams.y = iIntValue8 - iIntValue2;
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onBoundsChanged: viewID=");
            sb2.append(i);
            sb2.append(", x=");
            sb2.append(i2);
            sb2.append(" y=");
            sb2.append(i3);
            sb2.append(" w=");
            sb2.append(i4);
            sb2.append(" h=");
            sb2.append(i5);
            BdpLogger.d("tma_AbsoluteLayout", StringBuilderCache.release(sb2), " scrollY=", layoutParams.scrollY, "scrollX = ", layoutParams.scrollX);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        if (!z) {
            triggerFakeScroll();
        }
    }
}
