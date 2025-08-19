package com.lynx.tasm.behavior.ui.list.container;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.ListNodeInfoFetcher;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.list.ListEventManager;
import com.lynx.tasm.behavior.ui.list.LynxSnapHelper;
import com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView;
import com.lynx.tasm.behavior.ui.utils.LynxUIHelper;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.behavior.ui.view.ComponentView;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.event.LynxScrollEvent;
import com.lynx.tasm.gesture.GestureArenaMember;
import com.lynx.tasm.gesture.detector.GestureDetector;
import com.lynx.tasm.gesture.handler.BaseGestureHandler;
import com.lynx.tasm.utils.PixelUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Map;

/* loaded from: classes46.dex */
public class UIListContainer extends UISimpleView<ListContainerView> implements NestedScrollContainerView.OnScrollStateChangeListener, GestureArenaMember, UIComponent.NodeReadyListener {
    public Map<String, HashSet<String>> initialFlushPropCache;
    public UIListAutoScroller mAutoScroller;
    public final NestedScrollContainerView.CustomScrollHook mCustomScrollHook;
    public boolean mEnableBatchRender;
    public boolean mEnableFadeInAnimation;
    public boolean mEnableListSticky;
    public boolean mEnableNeedVisibleItemInfo;
    public boolean mEnableRecycleStickyItem;
    public boolean mEnableScrollEndEvent;
    public boolean mEnableScrollStateChangeEvent;
    public boolean mIsVertical;
    public final HashMap<String, Integer> mItemKeyMap;
    public JavaOnlyArray mItemKeys;
    public UIComponent mPrevStickyBottomItem;
    public UIComponent mPrevStickyTopItem;
    public Callback mScrollToCallback;
    public int mScrollingEstimatedOffset;
    public JavaOnlyArray mStickyBottomIndexes;
    public final HashSet<String> mStickyBottomItemKeySet;
    public final HashMap<String, UIComponent> mStickyBottomItemMap;
    public final HashMap<Integer, UIComponent> mStickyBottomItems;
    public int mStickyOffset;
    public JavaOnlyArray mStickyTopIndexes;
    public final HashSet<String> mStickyTopItemKeySet;
    public final HashMap<String, UIComponent> mStickyTopItemMap;
    public final HashMap<Integer, UIComponent> mStickyTopItems;
    public int mUpdateAnimationFadeInDuration;
    public boolean mUpdateStickyForDiff;
    public Map<String, Object> nativeListStateCache;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isScrollContainer() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.gesture.GestureArenaMember
    public Map<Integer, BaseGestureHandler> getGestureHandlers() {
        return super.getGestureHandlers();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getScrollX() {
        return this.mView.getScrollX();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getScrollY() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView);
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public int getMemberScrollX() {
        if (this.mIsVertical) {
            return 0;
        }
        return this.mView.getScrollX();
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public int getMemberScrollY() {
        if (this.mIsVertical) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView);
        }
        return 0;
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public void onInvalidate() {
        T t2;
        if (isEnableNewGesture() && (t2 = this.mView) != 0) {
            ViewCompat.postInvalidateOnAnimation(t2);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public void invalidate() {
        if (((ListContainerView) this.mView).getLinearLayout() != null) {
            ((ListContainerView) this.mView).getLinearLayout().invalidate();
        }
        super.invalidate();
    }

    public boolean isAsyncThreadStrategy() {
        LynxContext lynxContext = this.mContext;
        if (lynxContext == null || lynxContext.getLynxView() == null) {
            return false;
        }
        ThreadStrategyForRendering threadStrategyForRendering = this.mContext.getLynxView().getThreadStrategyForRendering();
        if (threadStrategyForRendering != ThreadStrategyForRendering.MOST_ON_TASM && threadStrategyForRendering != ThreadStrategyForRendering.MULTI_THREADS) {
            return false;
        }
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        if (getOverflow() != 0) {
            ((ViewGroup) this.mView).setClipChildren(false);
        }
        super.layout();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReady() {
        super.onNodeReady();
        updateStickyTops(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView));
        updateStickyBottoms(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
        if (this.mEnableListSticky && this.mUpdateStickyForDiff) {
            generateStickyItemKeySet(this.mStickyTopItemKeySet, this.mStickyTopIndexes);
            generateStickyItemKeySet(this.mStickyBottomItemKeySet, this.mStickyBottomIndexes);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy: ");
        sb.append(this);
        sb.append(", listContainerView: ");
        sb.append(this.mView);
        LLog.i("UIListContainer", StringBuilderCache.release(sb));
        super.destroy();
        T t2 = this.mView;
        if (t2 != 0) {
            ((ListContainerView) t2).destroy();
        }
        UIListAutoScroller uIListAutoScroller = this.mAutoScroller;
        if (uIListAutoScroller != null) {
            uIListAutoScroller.removeFrameCallback();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        if (this.mIsVertical && ((ListContainerView) this.mView).mMeasuredWidth != getWidth()) {
            ((ListContainerView) this.mView).setMeasuredSize(getWidth(), ((ListContainerView) this.mView).mMeasuredHeight);
        } else {
            if (this.mIsVertical || ((ListContainerView) this.mView).mMeasuredHeight == getHeight()) {
                return;
            }
            T t2 = this.mView;
            ((ListContainerView) t2).setMeasuredSize(((ListContainerView) t2).mMeasuredWidth, getHeight());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.lynx.react.bridge.JavaOnlyArray visibleCellsInfo() {
        /*
            r10 = this;
            com.lynx.tasm.behavior.LynxContext r0 = r10.mContext
            if (r0 != 0) goto La
            com.lynx.react.bridge.JavaOnlyArray r0 = new com.lynx.react.bridge.JavaOnlyArray
            r0.<init>()
            return r0
        La:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.lynx.tasm.behavior.LynxContext r0 = r10.mContext
            android.util.DisplayMetrics r0 = r0.getScreenMetrics()
            float r4 = r0.density
            T extends android.view.View r0 = r10.mView
            int r9 = r0.getScrollX()
            T extends android.view.View r0 = r10.mView
            int r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r0)
            r2 = 0
        L24:
            T extends android.view.View r0 = r10.mView
            com.lynx.tasm.behavior.ui.list.container.ListContainerView r0 = (com.lynx.tasm.behavior.ui.list.container.ListContainerView) r0
            android.widget.LinearLayout r0 = r0.getLinearLayout()
            int r0 = r0.getChildCount()
            if (r2 >= r0) goto Le1
            T extends android.view.View r0 = r10.mView
            com.lynx.tasm.behavior.ui.list.container.ListContainerView r0 = (com.lynx.tasm.behavior.ui.list.container.ListContainerView) r0
            android.widget.LinearLayout r0 = r0.getLinearLayout()
            android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r0, r2)
            boolean r0 = r6 instanceof com.lynx.tasm.behavior.ui.view.ComponentView
            if (r0 == 0) goto Ld5
            r1 = r6
            com.lynx.tasm.behavior.ui.view.ComponentView r1 = (com.lynx.tasm.behavior.ui.view.ComponentView) r1
            boolean r0 = r10.mIsVertical
            if (r0 == 0) goto Ld9
            boolean r0 = r10.isVisibleCellVertical(r1)
            if (r0 == 0) goto Ld5
        L4f:
            com.lynx.tasm.behavior.ui.IDrawChildHook r7 = r1.getDrawChildHook()
            boolean r0 = r7 instanceof com.lynx.tasm.behavior.ui.view.UIComponent
            if (r0 == 0) goto Ld5
            com.lynx.tasm.behavior.ui.view.UIComponent r7 = (com.lynx.tasm.behavior.ui.view.UIComponent) r7
            com.lynx.react.bridge.JavaOnlyMap r5 = new com.lynx.react.bridge.JavaOnlyMap
            r5.<init>()
            java.lang.String r1 = r7.getIdSelector()
            java.lang.String r0 = "id"
            r5.put(r0, r1)
            java.lang.String r0 = r7.getItemKey()
            int r0 = r10.getIndexFromItemKey(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "position"
            r5.put(r0, r1)
            java.lang.String r0 = r7.getItemKey()
            int r0 = r10.getIndexFromItemKey(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "index"
            r5.put(r0, r1)
            java.lang.String r1 = "itemKey"
            java.lang.String r0 = r7.getItemKey()
            r5.put(r1, r0)
            int r0 = r6.getTop()
            int r0 = r0 - r8
            float r0 = (float) r0
            float r0 = r0 / r4
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            java.lang.String r0 = "top"
            r5.put(r0, r1)
            int r0 = r6.getBottom()
            int r0 = r0 - r8
            float r0 = (float) r0
            float r0 = r0 / r4
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            java.lang.String r0 = "bottom"
            r5.put(r0, r1)
            int r0 = r6.getLeft()
            int r0 = r0 - r9
            float r0 = (float) r0
            float r0 = r0 / r4
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            java.lang.String r0 = "left"
            r5.put(r0, r1)
            int r0 = r6.getRight()
            int r0 = r0 - r9
            float r0 = (float) r0
            float r0 = r0 / r4
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            java.lang.String r0 = "right"
            r5.put(r0, r1)
            r3.add(r5)
        Ld5:
            int r2 = r2 + 1
            goto L24
        Ld9:
            boolean r0 = r10.isVisibleCellHorizontal(r1)
            if (r0 == 0) goto Ld5
            goto L4f
        Le1:
            com.lynx.tasm.behavior.ui.list.container.UIListContainer$4 r0 = new com.lynx.tasm.behavior.ui.list.container.UIListContainer$4
            r0.<init>()
            java.util.Collections.sort(r3, r0)
            com.lynx.react.bridge.JavaOnlyArray r0 = com.lynx.react.bridge.JavaOnlyArray.from(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.list.container.UIListContainer.visibleCellsInfo():com.lynx.react.bridge.JavaOnlyArray");
    }

    @LynxProp(defaultBoolean = false, name = "enable-fade-in-animation")
    public void setEnableFadeInAnimation(boolean z) {
        this.mEnableFadeInAnimation = z;
    }

    @LynxProp(defaultBoolean = true, name = "sticky")
    public void setEnableListSticky(boolean z) {
        this.mEnableListSticky = z;
    }

    @LynxProp(defaultBoolean = true, name = "experimental-recycle-sticky-item")
    public void setEnableRecycleStickyItem(boolean z) {
        this.mEnableRecycleStickyItem = z;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setGestureDetectors(Map<Integer, GestureDetector> map) {
        super.setGestureDetectors(map);
    }

    @LynxProp(defaultBoolean = false, name = "need-visible-item-info")
    public void setNeedVisibleItemInfo(boolean z) {
        this.mEnableNeedVisibleItemInfo = z;
    }

    @LynxProp(defaultInt = 100, name = "update-animation-fade-in-duration")
    public void setUpdateAnimationFadeInDuration(int i) {
        this.mUpdateAnimationFadeInDuration = i;
    }

    @LynxProp(defaultBoolean = true, name = "experimental-update-sticky-for-diff")
    public void setUpdateStickyForDiff(boolean z) {
        this.mUpdateStickyForDiff = z;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void consumeGesture(boolean z) {
        ((ListContainerView) this.mView).consumeGesture(z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void interceptGesture(boolean z) {
        ((ListContainerView) this.mView).interceptGesture(z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeKeyFromNativeStorage(String str) {
        Map<String, Object> map = this.nativeListStateCache;
        if (map != null) {
            map.remove(str);
        }
    }

    @LynxProp(defaultInt = 0, name = "experimental-batch-render-strategy")
    public void setBatchRenderStrategy(int i) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        this.mEnableBatchRender = z;
    }

    @LynxProp(defaultBoolean = false, name = "enable-nested-scroll")
    public void setEnableNestedScroll(boolean z) {
        ((NestedScrollContainerView) this.mView).setNestedScrollingEnabled(z);
    }

    @LynxProp(defaultBoolean = true, name = "enable-scroll")
    public void setEnableScroll(boolean z) {
        ((NestedScrollContainerView) this.mView).setEnableScroll(z);
    }

    private void setChildTranslationZ(UIComponent uIComponent) {
        if (uIComponent != null) {
            setChildTranslationZ(uIComponent, uIComponent.getZIndex());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public Object getValueFromNativeStorage(String str) {
        Map<String, Object> map = this.nativeListStateCache;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    @LynxProp(defaultBoolean = false, name = "force-can-scroll")
    public void setForceCanScroll(boolean z) {
        T t2 = this.mView;
        if (t2 != 0) {
            ((ListContainerView) t2).setForceCanScroll(z);
        }
    }

    @LynxProp(defaultInt = 0, name = "sticky-offset")
    public void setStickyOffset(Dynamic dynamic) {
        this.mStickyOffset = (int) PixelUtils.dipToPx(ListEventManager.dynamicToInt(dynamic, 0));
    }

    @LynxProp(defaultBoolean = false, name = "vertical-orientation")
    public void setVerticalOrientation(boolean z) {
        this.mIsVertical = z;
        ((ListContainerView) this.mView).setOrientation(z ? 1 : 0);
    }

    private int getIndexFromItemKey(String str) {
        if (!TextUtils.isEmpty(str) && this.mItemKeyMap.containsKey(str)) {
            return this.mItemKeyMap.get(str).intValue();
        }
        return -1;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View] */
    private void resetStickyItem(UIComponent uIComponent) {
        if (uIComponent.getView() != 0) {
            uIComponent.getView().setTranslationY(0.0f);
            setChildTranslationZ(uIComponent);
        }
    }

    private void startFadeInAnimation(View view) {
        if (this.mEnableFadeInAnimation && view != null && isAsyncThreadStrategy()) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(this.mUpdateAnimationFadeInDuration);
            view.startAnimation(alphaAnimation);
        }
    }

    public void insertListItemNodeInternal(UIComponent uIComponent) {
        View view = uIComponent.getView();
        if (view != null && view.getParent() == null) {
            ((ListContainerView) this.mView).addView(view);
            startFadeInAnimation(view);
        }
        setChildTranslationZ(uIComponent);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map == null) {
            return;
        }
        this.mEnableScrollEndEvent = map.containsKey("scrollend");
        this.mEnableScrollStateChangeEvent = map.containsKey("scrollstatechange");
    }

    private boolean isVisibleCellHorizontal(ComponentView componentView) {
        int left = componentView.getLeft();
        int right = componentView.getRight();
        int scrollX = this.mView.getScrollX();
        int width = this.mView.getWidth() + scrollX;
        if (left > scrollX || right < scrollX) {
            if (left > width || right < width) {
                if (left >= scrollX && right <= width) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    private boolean isVisibleCellVertical(ComponentView componentView) {
        int top = componentView.getTop();
        int bottom = componentView.getBottom();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView);
        int height = this.mView.getHeight() + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        if (top > iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY || bottom < iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) {
            if (top > height || bottom < height) {
                if (top >= iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY && bottom <= height) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public ListContainerView createView(Context context) {
        ListContainerView listContainerView = new ListContainerView(context, this);
        listContainerView.setOnScrollStateChangeListener(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create UIListContainer: ");
        sb.append(this);
        sb.append(", ");
        sb.append(listContainerView);
        LLog.i("UIListContainer", StringBuilderCache.release(sb));
        return listContainerView;
    }

    @LynxUIMethod
    public void getScrollInfo(Callback callback) {
        int memberScrollX = getMemberScrollX();
        int memberScrollY = getMemberScrollY();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putInt("scrollX", LynxUIHelper.px2dip(this.mContext, memberScrollX));
        javaOnlyMap.putInt("scrollY", LynxUIHelper.px2dip(this.mContext, memberScrollY));
        callback.invoke(0, javaOnlyMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public boolean isAtBorder(boolean z) {
        if (!isEnableNewGesture()) {
            return false;
        }
        if (z) {
            return !((NestedScrollContainerView) getView()).canScrollBy(-1);
        }
        return !((NestedScrollContainerView) getView()).canScrollBy(1);
    }

    @Override // com.lynx.tasm.behavior.ui.view.UIComponent.NodeReadyListener
    public void onComponentNodeReady(UIComponent uIComponent) {
        if (this.mEnableListSticky && this.mUpdateStickyForDiff && uIComponent != null && uIComponent.getItemKey() != null) {
            String itemKey = uIComponent.getItemKey();
            if (this.mStickyTopItemKeySet.contains(itemKey)) {
                updateStickyItemMap(uIComponent, this.mStickyTopItemMap);
            } else if (this.mStickyBottomItemKeySet.contains(itemKey)) {
                updateStickyItemMap(uIComponent, this.mStickyBottomItemMap);
            } else {
                this.mStickyTopItemMap.remove(itemKey);
                this.mStickyBottomItemMap.remove(itemKey);
            }
        }
    }

    @LynxProp(name = "experimental-max-fling-distance-ratio")
    public void setMaxFlingDistanceRatio(Dynamic dynamic) {
        if (dynamic.getType() == ReadableType.String && dynamic.asString().equals("auto")) {
            ((NestedScrollContainerView) this.mView).setMaxFlingDistanceRatio(Float.MAX_VALUE);
        } else {
            if (dynamic.getType() != ReadableType.Number) {
                return;
            }
            ((NestedScrollContainerView) this.mView).setMaxFlingDistanceRatio((float) dynamic.asDouble());
        }
    }

    @LynxProp(customType = "vertical", name = "scroll-orientation")
    public void setScrollOrientation(String str) {
        if (!TextUtils.equals(str, "vertical") && TextUtils.equals(str, "horizontal")) {
            this.mIsVertical = false;
        } else {
            this.mIsVertical = true;
        }
        ((ListContainerView) this.mView).setOrientation(this.mIsVertical ? 1 : 0);
    }

    public void insertListItemNode(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI instanceof UIComponent) {
            UIComponent uIComponent = (UIComponent) lynxBaseUI;
            if (!this.mEnableBatchRender && uIComponent.getWidth() == 0 && uIComponent.getHeight() == 0) {
                if (uIComponent.getOnUpdateListener() == null) {
                    uIComponent.setOnUpdateListener(new UIComponent.OnUpdateListener() { // from class: com.lynx.tasm.behavior.ui.list.container.UIListContainer.2
                        @Override // com.lynx.tasm.behavior.ui.view.UIComponent.OnUpdateListener
                        public void onLayoutUpdated(UIComponent uIComponent2) {
                            if (uIComponent2 != null) {
                                UIListContainer.this.insertListItemNodeInternal(uIComponent2);
                            }
                        }
                    });
                }
            } else {
                insertListItemNodeInternal(uIComponent);
            }
            if (this.mEnableListSticky) {
                if (this.mUpdateStickyForDiff) {
                    String itemKey = uIComponent.getItemKey();
                    if (itemKey != null) {
                        if (this.mStickyTopItemKeySet.contains(itemKey)) {
                            this.mStickyTopItemMap.put(itemKey, uIComponent);
                            uIComponent.setNodeReadyListener(this);
                            return;
                        } else {
                            if (!this.mStickyBottomItemKeySet.contains(itemKey)) {
                                return;
                            }
                            this.mStickyBottomItemMap.put(itemKey, uIComponent);
                            uIComponent.setNodeReadyListener(this);
                            return;
                        }
                    }
                    return;
                }
                int indexFromItemKey = getIndexFromItemKey(uIComponent.getItemKey());
                updateStickyInfoForUpdatedChild(uIComponent, this.mStickyTopItems, this.mStickyTopIndexes, indexFromItemKey);
                updateStickyInfoForUpdatedChild(uIComponent, this.mStickyBottomItems, this.mStickyBottomIndexes, indexFromItemKey);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View] */
    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI lynxBaseUI) {
        ?? view;
        super.removeChild(lynxBaseUI);
        if (lynxBaseUI instanceof UIComponent) {
            UIComponent uIComponent = (UIComponent) lynxBaseUI;
            if (this.mEnableFadeInAnimation && isAsyncThreadStrategy() && (view = uIComponent.getView()) != 0 && view.getAnimation() != null) {
                view.getAnimation().cancel();
            }
            uIComponent.setOnUpdateListener(null);
            uIComponent.setNodeReadyListener(null);
        }
        if (this.mEnableListSticky && !this.mUpdateStickyForDiff) {
            updateStickyInfoForDeletedChild(lynxBaseUI, this.mStickyTopItems);
            updateStickyInfoForDeletedChild(lynxBaseUI, this.mStickyBottomItems);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void removeView(LynxBaseUI lynxBaseUI) {
        super.removeView(lynxBaseUI);
        if (lynxBaseUI instanceof UIComponent) {
            UIComponent uIComponent = (UIComponent) lynxBaseUI;
            if (this.mEnableListSticky) {
                if (this.mUpdateStickyForDiff) {
                    String itemKey = uIComponent.getItemKey();
                    if (itemKey != null) {
                        if (this.mStickyTopItemMap.get(itemKey) == uIComponent) {
                            this.mStickyTopItemMap.remove(itemKey);
                            uIComponent.setNodeReadyListener(null);
                            if (this.mEnableRecycleStickyItem) {
                                resetStickyItem(uIComponent);
                                return;
                            }
                            return;
                        }
                        if (this.mStickyBottomItemMap.get(itemKey) != uIComponent) {
                            return;
                        }
                        this.mStickyBottomItemMap.remove(itemKey);
                        uIComponent.setNodeReadyListener(null);
                        if (!this.mEnableRecycleStickyItem) {
                            return;
                        }
                        resetStickyItem(uIComponent);
                        return;
                    }
                    return;
                }
                updateStickyInfoForDeletedChild(uIComponent, this.mStickyTopItems);
                updateStickyInfoForDeletedChild(uIComponent, this.mStickyBottomItems);
            }
        }
    }

    @LynxProp(name = "list-container-info")
    public void setDiffInfo(ReadableMap readableMap) {
        if (readableMap instanceof JavaOnlyMap) {
            JavaOnlyMap javaOnlyMap = (JavaOnlyMap) readableMap;
            ReadableArray array = javaOnlyMap.getArray("stickyTop");
            if (array instanceof JavaOnlyArray) {
                this.mStickyTopIndexes = (JavaOnlyArray) array;
            }
            ReadableArray array2 = javaOnlyMap.getArray("stickyBottom");
            if (array2 instanceof JavaOnlyArray) {
                this.mStickyBottomIndexes = (JavaOnlyArray) array2;
            }
            ReadableArray array3 = javaOnlyMap.getArray("itemkeys");
            if (array3 instanceof JavaOnlyArray) {
                this.mItemKeys = (JavaOnlyArray) array3;
            }
            int size = this.mItemKeys.size();
            this.mItemKeyMap.clear();
            for (int i = 0; i < size; i++) {
                this.mItemKeyMap.put(this.mItemKeys.getString(i), Integer.valueOf(i));
            }
        }
    }

    @LynxProp(name = "item-snap")
    public void setPagingAlignment(ReadableMap readableMap) {
        if ((readableMap instanceof JavaOnlyMap) && ((JavaOnlyMap) readableMap).size() != 0) {
            double d = readableMap.getDouble("factor");
            if (d < 0.0d || d > 1.0d) {
                getLynxContext().handleLynxError(new LynxError(220205, "item-snap invalid!", "The factor should be constrained to the range of [0,1].", "warn"));
                d = 0.0d;
            }
            ((NestedScrollContainerView) this.mView).mSnapHelper = new LynxSnapHelper(d, readableMap.getInt("offset", 0), 50.0f / this.mContext.getScreenMetrics().densityDpi, new LynxSnapHelper.LynxSnapHooks() { // from class: com.lynx.tasm.behavior.ui.list.container.UIListContainer.3
                /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View] */
                @Override // com.lynx.tasm.behavior.ui.list.LynxSnapHelper.LynxSnapHooks
                public int getScrollHeight() {
                    return UIListContainer.this.getView().getHeight();
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View] */
                @Override // com.lynx.tasm.behavior.ui.list.LynxSnapHelper.LynxSnapHooks
                public int getScrollWidth() {
                    return UIListContainer.this.getView().getWidth();
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View] */
                @Override // com.lynx.tasm.behavior.ui.list.LynxSnapHelper.LynxSnapHooks
                public int getScrollX() {
                    return UIListContainer.this.getView().getScrollX();
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View] */
                @Override // com.lynx.tasm.behavior.ui.list.LynxSnapHelper.LynxSnapHooks
                public int getScrollY() {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(UIListContainer.this.getView());
                }

                @Override // com.lynx.tasm.behavior.ui.list.LynxSnapHelper.LynxSnapHooks
                public int getVirtualChildrenCount() {
                    return UIListContainer.this.mItemKeys.size();
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.lynx.tasm.behavior.ui.list.LynxSnapHelper.LynxSnapHooks
                public int getChildrenCount() {
                    return ((ListContainerView) UIListContainer.this.getView()).getLinearLayout().getChildCount();
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.lynx.tasm.behavior.ui.list.LynxSnapHelper.LynxSnapHooks
                public View getChildAtIndex(int i) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(((ListContainerView) UIListContainer.this.getView()).getLinearLayout(), i);
                }

                @Override // com.lynx.tasm.behavior.ui.list.LynxSnapHelper.LynxSnapHooks
                public int getIndexFromView(View view) {
                    if (view instanceof ComponentView) {
                        AndroidView androidView = (AndroidView) view;
                        if (androidView.getDrawChildHook() instanceof UIComponent) {
                            String itemKey = ((UIComponent) androidView.getDrawChildHook()).getItemKey();
                            if (UIListContainer.this.mItemKeys.contains(itemKey)) {
                                return UIListContainer.this.mItemKeys.indexOf(itemKey);
                            }
                            return -1;
                        }
                        return -1;
                    }
                    return -1;
                }

                @Override // com.lynx.tasm.behavior.ui.list.LynxSnapHelper.LynxSnapHooks
                public View getViewAtPosition(int i) {
                    String str = (String) UIListContainer.this.mItemKeys.get(i);
                    for (int i2 = 0; i2 < ((ListContainerView) UIListContainer.this.mView).getLinearLayout().getChildCount(); i2++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(((ListContainerView) UIListContainer.this.mView).getLinearLayout(), i2);
                        if (str.equals(((UIComponent) ((AndroidView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getDrawChildHook()).getItemKey())) {
                            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        }
                    }
                    return null;
                }

                @Override // com.lynx.tasm.behavior.ui.list.LynxSnapHelper.LynxSnapHooks
                public void willSnapTo(int i, int i2, int i3, int i4, int i5) {
                    UIListContainer.this.willSnapTo(i, i2, i3, i4, i5);
                }
            });
            return;
        }
        ((NestedScrollContainerView) this.mView).mSnapHelper = null;
    }

    public UIListContainer(LynxContext lynxContext) {
        super(lynxContext);
        this.mIsVertical = true;
        this.mItemKeys = new JavaOnlyArray();
        this.mItemKeyMap = new HashMap<>();
        this.mEnableListSticky = false;
        this.mStickyOffset = 0;
        this.nativeListStateCache = new HashMap();
        this.initialFlushPropCache = new HashMap();
        this.mStickyTopItems = new LinkedHashMap();
        this.mStickyBottomItems = new LinkedHashMap();
        this.mStickyTopIndexes = new JavaOnlyArray();
        this.mStickyBottomIndexes = new JavaOnlyArray();
        this.mPrevStickyTopItem = null;
        this.mPrevStickyBottomItem = null;
        this.mEnableFadeInAnimation = false;
        this.mUpdateAnimationFadeInDuration = 100;
        this.mEnableRecycleStickyItem = false;
        this.mEnableScrollEndEvent = false;
        this.mEnableScrollStateChangeEvent = false;
        this.mEnableBatchRender = false;
        this.mEnableNeedVisibleItemInfo = false;
        this.mUpdateStickyForDiff = false;
        this.mStickyTopItemKeySet = new HashSet<>();
        this.mStickyBottomItemKeySet = new HashSet<>();
        this.mStickyTopItemMap = new HashMap<>();
        this.mStickyBottomItemMap = new HashMap<>();
        this.mScrollToCallback = null;
        this.mScrollingEstimatedOffset = -1;
        this.mCustomScrollHook = new NestedScrollContainerView.CustomScrollHook() { // from class: com.lynx.tasm.behavior.ui.list.container.UIListContainer.1
            public int mInitialScrollingEstimatedOffset = -1;
            public boolean mScrollToLower;

            @Override // com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView.CustomScrollHook
            public void onSmoothScrollEnd() {
                LynxContext lynxContext2 = UIListContainer.this.getLynxContext();
                if (lynxContext2 != null && lynxContext2.getListNodeInfoFetcher() != null) {
                    UIListContainer.this.getLynxContext().getListNodeInfoFetcher().scrollStopped(UIListContainer.this.getSign());
                }
            }

            @Override // com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView.CustomScrollHook
            public void onSmoothScroll(int i, int i2, int[] iArr) {
                int i3;
                UIListContainer uIListContainer = UIListContainer.this;
                boolean z = uIListContainer.mIsVertical;
                if (!z) {
                    i3 = i;
                } else {
                    i3 = i2;
                }
                int i4 = this.mInitialScrollingEstimatedOffset;
                if (i4 != 0) {
                    i3 = (int) (i3 * ((uIListContainer.mScrollingEstimatedOffset * 1.0f) / i4));
                }
                int i5 = uIListContainer.mScrollingEstimatedOffset;
                if (i5 > 0 && (!this.mScrollToLower ? i3 < i5 : i3 > i5)) {
                    i3 = i5;
                }
                if (!z) {
                    i = i3;
                }
                iArr[0] = i;
                if (z) {
                    i2 = i3;
                }
                iArr[1] = i2;
            }

            @Override // com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView.CustomScrollHook
            public void onSmoothScrollStart(int i, int i2, int i3, int i4) {
                boolean z;
                boolean z2 = UIListContainer.this.mIsVertical;
                if (z2) {
                    i3 = i4;
                }
                this.mInitialScrollingEstimatedOffset = i3;
                if (z2) {
                    i = i2;
                }
                if (i3 > i) {
                    z = true;
                } else {
                    z = false;
                }
                this.mScrollToLower = z;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View] */
    public void updateStickyBottoms(int i) {
        if (!this.mEnableListSticky) {
            return;
        }
        int height = (i + getHeight()) - this.mStickyOffset;
        Iterator<Object> it = this.mStickyBottomIndexes.iterator();
        UIComponent uIComponent = null;
        UIComponent uIComponent2 = null;
        while (it.hasNext()) {
            UIComponent stickyItemWithIndex = getStickyItemWithIndex((Integer) it.next(), false);
            if (stickyItemWithIndex != null) {
                if (stickyItemWithIndex.getTop() + stickyItemWithIndex.getHeight() < height) {
                    resetStickyItem(stickyItemWithIndex);
                    uIComponent2 = stickyItemWithIndex;
                } else if (uIComponent != null) {
                    resetStickyItem(stickyItemWithIndex);
                } else {
                    uIComponent = stickyItemWithIndex;
                }
            }
        }
        if (uIComponent != null) {
            if (this.mPrevStickyBottomItem != uIComponent) {
                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "stickybottom");
                lynxDetailEvent.addDetail("bottom", uIComponent.getItemKey());
                this.mContext.getEventEmitter().sendCustomEvent(lynxDetailEvent);
                this.mPrevStickyBottomItem = uIComponent;
            }
            int height2 = height - uIComponent.getHeight();
            if (uIComponent2 != null) {
                int height3 = uIComponent.getHeight() - (height - (uIComponent2.getTop() + uIComponent2.getHeight()));
                if (height3 > 0) {
                    height2 += height3;
                }
            }
            if (uIComponent.getView() != 0) {
                uIComponent.getView().setTranslationY(height2 - uIComponent.getTop());
                uIComponent.getView().bringToFront();
                setChildTranslationZ(uIComponent, 2.14748365E9f);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View] */
    public void updateStickyTops(int i) {
        if (!this.mEnableListSticky) {
            return;
        }
        int i2 = i + this.mStickyOffset;
        JavaOnlyArray javaOnlyArray = this.mStickyTopIndexes;
        ListIterator<Object> listIterator = javaOnlyArray.listIterator(javaOnlyArray.size());
        UIComponent uIComponent = null;
        UIComponent uIComponent2 = null;
        while (listIterator.hasPrevious()) {
            UIComponent stickyItemWithIndex = getStickyItemWithIndex((Integer) listIterator.previous(), true);
            if (stickyItemWithIndex != null) {
                if (stickyItemWithIndex.getTop() > i2) {
                    resetStickyItem(stickyItemWithIndex);
                    uIComponent2 = stickyItemWithIndex;
                } else if (uIComponent != null) {
                    resetStickyItem(stickyItemWithIndex);
                } else {
                    uIComponent = stickyItemWithIndex;
                }
            }
        }
        if (uIComponent != null) {
            if (this.mPrevStickyTopItem != uIComponent) {
                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "stickytop");
                lynxDetailEvent.addDetail("top", uIComponent.getItemKey());
                this.mContext.getEventEmitter().sendCustomEvent(lynxDetailEvent);
                this.mPrevStickyTopItem = uIComponent;
            }
            if (uIComponent2 != null) {
                int height = uIComponent.getHeight() - (uIComponent2.getTop() - i2);
                if (height > 0) {
                    i2 -= height;
                }
            }
            if (uIComponent.getView() != 0) {
                uIComponent.getView().setTranslationY(i2 - uIComponent.getTop());
                uIComponent.getView().bringToFront();
                setChildTranslationZ(uIComponent, 2.14748365E9f);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void storeKeyToNativeStorage(String str, Object obj) {
        Map<String, Object> map = this.nativeListStateCache;
        if (map != null) {
            map.put(str, obj);
        }
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public void onGestureScrollBy(final float f, final float f2) {
        if (!isEnableNewGesture()) {
            return;
        }
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: X.1Eat
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onGestureScrollBy$1(f2, f);
            }
        });
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutFinish(long j, LynxBaseUI lynxBaseUI) {
        super.onLayoutFinish(j, lynxBaseUI);
        if (!this.mEnableBatchRender) {
            insertListItemNode(lynxBaseUI);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onGestureScrollBy$1(float f, float f2) {
        T t2 = this.mView;
        if (t2 == 0) {
            return;
        }
        if (this.mIsVertical) {
            t2.scrollBy(0, (int) f);
        } else {
            t2.scrollBy((int) f2, 0);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View] */
    private void setChildTranslationZ(UIComponent uIComponent, float f) {
        ?? view = uIComponent.getView();
        if (view != 0) {
            view.setOutlineProvider(null);
            ViewCompat.setTranslationZ(view, f);
        }
    }

    @LynxUIMethod
    public void getVisibleCells(ReadableMap readableMap, Callback callback) {
        callback.invoke(0, visibleCellsInfo());
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean initialPropsFlushed(String str, String str2) {
        HashSet<String> hashSet;
        Map<String, HashSet<String>> map = this.initialFlushPropCache;
        if (map == null || (hashSet = map.get(str2)) == null || !hashSet.contains(str)) {
            return false;
        }
        return true;
    }

    private void generateStickyItemKeySet(HashSet<String> hashSet, JavaOnlyArray javaOnlyArray) {
        hashSet.clear();
        int size = javaOnlyArray.size();
        for (int i = 0; i < size; i++) {
            int i2 = javaOnlyArray.getInt(i);
            if (i2 >= 0 && i2 < this.mItemKeys.size()) {
                hashSet.add(this.mItemKeys.getString(i2));
            }
        }
    }

    private UIComponent getStickyItemWithIndex(Integer num, boolean z) {
        HashMap<Integer, UIComponent> map;
        HashMap<String, UIComponent> map2;
        String string;
        if (this.mUpdateStickyForDiff) {
            if (z) {
                map2 = this.mStickyTopItemMap;
            } else {
                map2 = this.mStickyBottomItemMap;
            }
            int iIntValue = num.intValue();
            if (iIntValue >= 0 && iIntValue < this.mItemKeys.size() && (string = this.mItemKeys.getString(iIntValue)) != null) {
                return map2.get(string);
            }
            return null;
        }
        if (z) {
            map = this.mStickyTopItems;
        } else {
            map = this.mStickyBottomItems;
        }
        return map.get(num);
    }

    private void updateStickyInfoForDeletedChild(LynxBaseUI lynxBaseUI, HashMap<Integer, UIComponent> map) {
        if (this.mEnableListSticky && (lynxBaseUI instanceof UIComponent)) {
            Iterator<Map.Entry<Integer, UIComponent>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue() == lynxBaseUI) {
                    if (this.mEnableRecycleStickyItem) {
                        resetStickyItem((UIComponent) lynxBaseUI);
                    }
                    it.remove();
                    return;
                }
            }
        }
    }

    private void updateStickyItemMap(UIComponent uIComponent, HashMap<String, UIComponent> map) {
        if (uIComponent != null && uIComponent.getItemKey() != null) {
            String itemKey = uIComponent.getItemKey();
            if (map.get(itemKey) == uIComponent) {
                return;
            }
            Iterator<Map.Entry<String, UIComponent>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, UIComponent> next = it.next();
                if (next.getValue() == uIComponent && !TextUtils.equals(next.getKey(), itemKey)) {
                    it.remove();
                    map.put(itemKey, uIComponent);
                    return;
                }
            }
        }
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public boolean canConsumeGesture(float f, float f2) {
        if (!isEnableNewGesture()) {
            return false;
        }
        if (this.mIsVertical) {
            if (isAtBorder(true) && f2 < 0.0f) {
                return false;
            }
            if (isAtBorder(false) && f2 > 0.0f) {
                return false;
            }
            return true;
        }
        if (isAtBorder(true) && f < 0.0f) {
            return false;
        }
        if (isAtBorder(false) && f > 0.0f) {
            return false;
        }
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI lynxBaseUI, int i) {
        super.onInsertChild(lynxBaseUI, i);
        if (this.mEnableListSticky && !this.mUpdateStickyForDiff) {
            int indexFromItemKey = getIndexFromItemKey(((UIComponent) lynxBaseUI).getItemKey());
            updateStickyInfoForInsertedChild(lynxBaseUI, this.mStickyTopItems, this.mStickyTopIndexes, indexFromItemKey);
            updateStickyInfoForInsertedChild(lynxBaseUI, this.mStickyBottomItems, this.mStickyBottomIndexes, indexFromItemKey);
        }
    }

    @LynxUIMethod
    public void scrollBy(ReadableMap readableMap, final Callback callback) {
        if (callback == null) {
            return;
        }
        if (readableMap != null && readableMap.hasKey("offset")) {
            final double dDipToPx = PixelUtils.dipToPx(readableMap.getDouble("offset", 0.0d));
            UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: X.1Eas
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$scrollBy$0(dDipToPx, callback);
                }
            });
        } else {
            callback.invoke(4, "Invoke scrollBy failed due to index param is null");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setInitialPropsHasFlushed(String str, String str2) {
        HashSet<String> hashSet;
        Map<String, HashSet<String>> map = this.initialFlushPropCache;
        if (map != null) {
            if (map.get(str2) == null) {
                hashSet = new HashSet<>();
            } else {
                hashSet = this.initialFlushPropCache.get(str2);
            }
            hashSet.add(str);
            this.initialFlushPropCache.put(str2, hashSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scrollBy$0(double d, Callback callback) {
        float f = (float) d;
        float[] fArrScrollBy = scrollBy(f, f);
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putDouble("consumedX", (int) PixelUtils.pxToDip(fArrScrollBy[0]));
        javaOnlyMap.putDouble("consumedY", (int) PixelUtils.pxToDip(fArrScrollBy[1]));
        javaOnlyMap.putDouble("unconsumedX", (int) PixelUtils.pxToDip(fArrScrollBy[2]));
        javaOnlyMap.putDouble("unconsumedY", (int) PixelUtils.pxToDip(fArrScrollBy[3]));
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public void autoScroll(ReadableMap readableMap, final Callback callback) {
        if (this.mAutoScroller == null) {
            this.mAutoScroller = new UIListAutoScroller() { // from class: com.lynx.tasm.behavior.ui.list.container.UIListContainer.5
                @Override // com.lynx.tasm.behavior.ui.list.container.UIListAutoScroller
                public void onAutoScrollEnd() {
                    T t2 = UIListContainer.this.mView;
                    ((NestedScrollContainerView) t2).mIsDuringAutoScroll = false;
                    ((NestedScrollContainerView) t2).setScrollState(1);
                }

                @Override // com.lynx.tasm.behavior.ui.list.container.UIListAutoScroller
                public void onAutoScrollStart() {
                    UIListContainer uIListContainer = UIListContainer.this;
                    ((NestedScrollContainerView) uIListContainer.mView).mIsDuringAutoScroll = true;
                    Callback callback2 = uIListContainer.mScrollToCallback;
                    if (callback2 != null) {
                        uIListContainer.mScrollToCallback = null;
                        callback2.invoke(4, "the scroll has stopped, triggered by auto scroll");
                    }
                    callback.invoke(0);
                }

                @Override // com.lynx.tasm.behavior.ui.list.container.UIListAutoScroller
                public void onAutoScrollError(String str) {
                    callback.invoke(1, str);
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View] */
                /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View] */
                @Override // com.lynx.tasm.behavior.ui.list.container.UIListAutoScroller
                public void scrollBy(int i) {
                    UIListContainer uIListContainer = UIListContainer.this;
                    if (uIListContainer.mIsVertical) {
                        uIListContainer.getView().scrollBy(0, i);
                    } else {
                        uIListContainer.getView().scrollBy(i, 0);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.lynx.tasm.behavior.ui.list.container.UIListAutoScroller
                public boolean canScroll(int i) {
                    if (i > 0) {
                        if (((NestedScrollContainerView) UIListContainer.this.getView()).canScrollBy(1)) {
                            return true;
                        }
                    } else if (i < 0 && ((NestedScrollContainerView) UIListContainer.this.getView()).canScrollBy(-1)) {
                        return true;
                    }
                    return false;
                }
            };
        }
        this.mAutoScroller.setAutoScrollParams(readableMap.getBoolean("start", true), readableMap.getBoolean("autoStop", true));
        this.mAutoScroller.execute(readableMap.getString("rate", ""), getLynxContext());
        UIListAutoScroller uIListAutoScroller = this.mAutoScroller;
        if (uIListAutoScroller.canScroll(uIListAutoScroller.mAutoRatePerFrame)) {
            ((NestedScrollContainerView) this.mView).setScrollState(4);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.gesture.LynxNewGestureDelegate
    public float[] scrollBy(float f, float f2) {
        float[] fArr = new float[4];
        T t2 = this.mView;
        if (t2 == 0) {
            return fArr;
        }
        int scrollX = t2.getScrollX();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView);
        if (!this.mIsVertical) {
            this.mView.scrollBy((int) f, 0);
        } else {
            this.mView.scrollBy(0, (int) f2);
        }
        if (Math.abs(f) > Float.MIN_VALUE || Math.abs(f2) > Float.MIN_VALUE) {
            recognizeGesturere();
        }
        if (!this.mIsVertical) {
            float scrollX2 = this.mView.getScrollX() - scrollX;
            fArr[0] = scrollX2;
            fArr[1] = 0.0f;
            fArr[2] = f - scrollX2;
            fArr[3] = f2;
            return fArr;
        }
        fArr[0] = 0.0f;
        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView) - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        fArr[1] = fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        fArr[2] = f;
        fArr[3] = f2 - fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        return fArr;
    }

    @Override // com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView.OnScrollStateChangeListener
    public void onScrollStateChange(NestedScrollContainerView nestedScrollContainerView, int i) {
        recognizeGesturere();
        if (i == 1) {
            getLynxContext().getFluencyTraceHelper().stop(getSign());
            Callback callback = this.mScrollToCallback;
            if (callback != null) {
                this.mScrollToCallback = null;
                callback.invoke(0);
            }
            if (this.mEnableScrollEndEvent) {
                sendCustomEvent(this.mView.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView), this.mView.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView), "scrollend");
            }
        } else if (i == 2) {
            getLynxContext().getFluencyTraceHelper().start(getSign(), "scroll", getScrollMonitorTag());
            Callback callback2 = this.mScrollToCallback;
            if (callback2 != null) {
                this.mScrollToCallback = null;
                callback2.invoke(1, "the scroll has stopped, triggered by dragging events");
            }
        }
        if (this.mEnableScrollStateChangeEvent) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "scrollstatechange");
            if (this.mEnableNeedVisibleItemInfo) {
                lynxDetailEvent.addDetail("attachedCells", visibleCellsInfo());
            }
            lynxDetailEvent.addDetail("state", Integer.valueOf(i));
            this.mContext.getEventEmitter().sendCustomEvent(lynxDetailEvent);
        }
    }

    @LynxUIMethod
    public void scrollToPosition(ReadableMap readableMap, Callback callback) {
        int i;
        ListNodeInfoFetcher listNodeInfoFetcher;
        Callback callback2 = this.mScrollToCallback;
        if (callback2 != null) {
            this.mScrollToCallback = null;
            callback2.invoke(1, "the scroll has stopped, triggered by a new scrolling request");
        }
        int i2 = readableMap.getInt("index", readableMap.getInt("position", 0));
        float f = (float) readableMap.getDouble("offset", 0.0d);
        boolean z = readableMap.getBoolean("smooth", false);
        int iDipToPx = (int) PixelUtils.dipToPx(f);
        if (i2 >= 0 && i2 < this.mItemKeys.size()) {
            if (!z) {
                ((NestedScrollContainerView) this.mView).stopFling();
            }
            String string = readableMap.getString("alignTo");
            if (TextUtils.equals(string, "middle")) {
                i = 1;
            } else if (TextUtils.equals(string, "bottom")) {
                i = 2;
            } else {
                i = 0;
            }
            if (z) {
                this.mScrollToCallback = callback;
            }
            LynxContext lynxContext = getLynxContext();
            if (lynxContext != null && (listNodeInfoFetcher = lynxContext.getListNodeInfoFetcher()) != null) {
                listNodeInfoFetcher.scrollToPosition(getSign(), i2, iDipToPx, i, z);
                if (!z) {
                    sendCustomEvent(this.mView.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView), this.mView.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView), "scrollend");
                    callback.invoke(0);
                    return;
                }
                return;
            }
            callback.invoke(1, "List has been destroyed");
            return;
        }
        callback.invoke(1, "position < 0 or position >= data count");
    }

    public void updateContentSizeAndOffset(float f, float f2, float f3) {
        ((ListContainerView) this.mView).updateContentSizeAndOffset((int) f, (int) f2, (int) f3);
    }

    public void updateScrollInfo(boolean z, float f, boolean z2) {
        int i;
        int i2 = (int) f;
        this.mScrollingEstimatedOffset = i2;
        if (!z2) {
            NestedScrollContainerView.CustomScrollHook customScrollHook = ((NestedScrollContainerView) this.mView).getCustomScrollHook();
            NestedScrollContainerView.CustomScrollHook customScrollHook2 = this.mCustomScrollHook;
            if (customScrollHook != customScrollHook2) {
                ((NestedScrollContainerView) this.mView).setCustomScrollHook(customScrollHook2);
            }
            NestedScrollContainerView nestedScrollContainerView = (NestedScrollContainerView) this.mView;
            if (this.mIsVertical) {
                i = 0;
            } else {
                i = i2;
                i2 = 0;
            }
            nestedScrollContainerView.smoothScrollTo(i, i2);
        }
    }

    private void updateStickyInfoForInsertedChild(LynxBaseUI lynxBaseUI, HashMap<Integer, UIComponent> map, JavaOnlyArray javaOnlyArray, int i) {
        if (this.mEnableListSticky && (lynxBaseUI instanceof UIComponent)) {
            int size = javaOnlyArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (i == javaOnlyArray.getInt(i2)) {
                    map.put(Integer.valueOf(i), lynxBaseUI);
                    return;
                }
            }
        }
    }

    private void updateStickyInfoForUpdatedChild(LynxBaseUI lynxBaseUI, HashMap<Integer, UIComponent> map, JavaOnlyArray javaOnlyArray, int i) {
        if (this.mEnableListSticky && (lynxBaseUI instanceof UIComponent)) {
            int size = javaOnlyArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (i == javaOnlyArray.getInt(i2)) {
                    map.put(Integer.valueOf(i), lynxBaseUI);
                    return;
                }
            }
        }
    }

    public void sendCustomEvent(int i, int i2, int i3, int i4, String str) {
        LynxScrollEvent lynxScrollEventCreateScrollEvent = LynxScrollEvent.createScrollEvent(getSign(), str);
        lynxScrollEventCreateScrollEvent.setScrollParams(i, i2, this.mView.getMeasuredHeight(), this.mView.getMeasuredWidth(), i - i3, i2 - i4);
        if (getLynxContext() != null) {
            getLynxContext().getEventEmitter().sendCustomEvent(lynxScrollEventCreateScrollEvent);
        }
    }

    public void willSnapTo(int i, int i2, int i3, int i4, int i5) {
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "snap");
        lynxDetailEvent.addDetail("position", Integer.valueOf(i));
        lynxDetailEvent.addDetail("currentScrollLeft", Float.valueOf(PixelUtils.pxToDip(i2)));
        lynxDetailEvent.addDetail("currentScrollTop", Float.valueOf(PixelUtils.pxToDip(i3)));
        lynxDetailEvent.addDetail("targetScrollLeft", Float.valueOf(PixelUtils.pxToDip(i4)));
        lynxDetailEvent.addDetail("targetScrollTop", Float.valueOf(PixelUtils.pxToDip(i5)));
        this.mContext.getEventEmitter().sendCustomEvent(lynxDetailEvent);
    }
}
