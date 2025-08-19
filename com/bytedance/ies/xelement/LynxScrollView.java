package com.bytedance.ies.xelement;

import X.C1360130lOC;
import X.C1EUE;
import X.C1EUF;
import X.C2288131EaW;
import X.C943610aYO;
import Y.AComparatorS98S0000000_49;
import Y.ARunnableS162S0200000_29;
import Y.ARunnableS369S0100000_33;
import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.core.os.TraceCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.BounceLayout;
import com.bytedance.ies.xelement.LynxImpressionView;
import com.bytedance.ies.xelement.LynxScrollView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.PatchFinishListener;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxCustomEvent;
import com.lynx.tasm.event.LynxScrollEvent;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class LynxScrollView extends AbsLynxUIScroll<BounceLayout> implements PatchFinishListener {
    public static final C2288131EaW Companion = new Object() { // from class: X.1EaW
    };
    public final String TAG;
    public HashSet<Integer> insertChildrenIndexSet;
    public int mBorderStatus;
    public int mContentHeight;
    public int mContentWidth;
    public boolean mEnableCustomHittest;
    public boolean mEnableDragEndEvent;
    public boolean mEnableLoadMore;
    public boolean mEnableScrollBouncesEvent;
    public boolean mEnableScrollEvent;
    public boolean mEnableScrollTopLowerEvent;
    public boolean mEnableScrollTopUpperEvent;
    public boolean mLayoutRequested;
    public int mLowerThreshold;
    public LynxBounceView mLynxBounceView;
    public boolean mPageEnable;
    public int mPendingScrollOffset;
    public int mPendingScrollPosition;
    public RecyclerView mRecyclerView;
    public int mRecyclerViewScrollState;
    public int mScrollOffset;
    public int mUpperThreshold;
    public ArrayList<LynxBaseUI> prevChildren;
    public HashSet<Integer> removeChildrenIndexSet;
    public C1360130lOC statusHelper;
    public boolean unifiedNotifyItemChanged;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean canHaveFlattenChild() {
        return false;
    }

    public final boolean isLower(int i) {
        return (i & 2) != 0;
    }

    public final boolean isUpper(int i) {
        return (i & 1) != 0;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public boolean needCustomLayout() {
        return true;
    }

    @LynxProp(name = "overflow-text")
    public final void overflowText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollTap(boolean z) {
    }

    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isCustomHittest() {
        return this.mEnableCustomHittest;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReload() {
        super.onNodeReload();
        scrollToOffsetInner(0);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        if (this.unifiedNotifyItemChanged) {
            this.prevChildren.clear();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getScrollX() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        return recyclerView.computeHorizontalScrollOffset();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getScrollY() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        return recyclerView.computeVerticalScrollOffset();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        int i = this.mPaddingLeft + this.mBorderLeftWidth;
        int i2 = this.mPaddingRight + this.mBorderRightWidth;
        int i3 = this.mPaddingTop + this.mBorderTopWidth;
        int i4 = this.mPaddingBottom + this.mBorderBottomWidth;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        recyclerView.setPadding(i, i3, i2, i4);
    }

    @Override // com.lynx.tasm.behavior.PatchFinishListener
    public void onPatchFinish() {
        if (!this.unifiedNotifyItemChanged) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.removeChildrenIndexSet);
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS98S0000000_49(7));
        Iterator it = arrayList.iterator();
        while (true) {
            RecyclerView recyclerView = null;
            if (!it.hasNext()) {
                break;
            }
            Integer index = (Integer) it.next();
            Intrinsics.checkNotNullExpressionValue(index, "index");
            if (index.intValue() >= 0) {
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPatchFinish: notifyItemRemoved = ");
                sb.append(index.intValue());
                LLog.d(str, StringBuilderCache.release(sb));
                RecyclerView recyclerView2 = this.mRecyclerView;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                } else {
                    recyclerView = recyclerView2;
                }
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    adapter.notifyItemRemoved(index.intValue());
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(this.insertChildrenIndexSet);
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new AComparatorS98S0000000_49(8));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Integer index2 = (Integer) it2.next();
            Intrinsics.checkNotNullExpressionValue(index2, "index");
            if (index2.intValue() >= 0) {
                String str2 = this.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onPatchFinish: notifyItemInserted = ");
                sb2.append(index2.intValue());
                LLog.d(str2, StringBuilderCache.release(sb2));
                RecyclerView recyclerView3 = this.mRecyclerView;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                    recyclerView3 = null;
                }
                RecyclerView.Adapter adapter2 = recyclerView3.getAdapter();
                if (adapter2 != null) {
                    adapter2.notifyItemInserted(index2.intValue());
                }
            }
        }
        this.prevChildren.clear();
        this.prevChildren.addAll(this.mChildren);
        this.insertChildrenIndexSet.clear();
        this.removeChildrenIndexSet.clear();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void measureChildren() {
        ViewGroup.LayoutParams layoutParams;
        Integer numValueOf;
        ViewGroup.LayoutParams layoutParams2;
        Integer numValueOf2;
        super.measureChildren();
        LynxBounceView lynxBounceView = this.mLynxBounceView;
        if (lynxBounceView != null) {
            lynxBounceView.measure();
        }
        View mBounceView = ((BounceLayout) this.mView).getMBounceView();
        RecyclerView.LayoutManager layoutManager = null;
        if (mBounceView != null && (layoutParams2 = mBounceView.getLayoutParams()) != null) {
            LynxBounceView lynxBounceView2 = this.mLynxBounceView;
            if (lynxBounceView2 != null) {
                numValueOf2 = Integer.valueOf(lynxBounceView2.getWidth());
            } else {
                numValueOf2 = null;
            }
            layoutParams2.width = numValueOf2.intValue();
        }
        View mBounceView2 = ((BounceLayout) this.mView).getMBounceView();
        if (mBounceView2 != null && (layoutParams = mBounceView2.getLayoutParams()) != null) {
            LynxBounceView lynxBounceView3 = this.mLynxBounceView;
            if (lynxBounceView3 != null) {
                numValueOf = Integer.valueOf(lynxBounceView3.getHeight());
            } else {
                numValueOf = null;
            }
            layoutParams.height = numValueOf.intValue();
        }
        LynxBounceView lynxBounceView4 = this.mLynxBounceView;
        if (lynxBounceView4 != null) {
            lynxBounceView4.layout();
        }
        this.mContentWidth = getWidth();
        this.mContentHeight = getHeight();
        if (!this.mChildren.isEmpty()) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView = null;
            }
            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
            if (layoutManager2 instanceof LinearLayoutManager) {
                layoutManager = layoutManager2;
            }
            Intrinsics.checkNotNull(layoutManager);
            if (layoutManager.canScrollHorizontally()) {
                if (this.mLynxDirection == 2) {
                    this.mContentWidth = (getWidth() - this.mChildren.get(r1.size() - 1).getLeft()) + this.mChildren.get(r1.size() - 1).getMarginLeft() + this.mPaddingLeft;
                    return;
                }
                this.mContentWidth = this.mChildren.get(r1.size() - 1).getLeft() + this.mChildren.get(r1.size() - 1).getWidth() + this.mChildren.get(r1.size() - 1).getMarginRight() + this.mPaddingLeft;
                return;
            }
            if (!layoutManager.canScrollVertically()) {
                return;
            }
            this.mContentHeight = this.mChildren.get(r1.size() - 1).getTop() + this.mChildren.get(r1.size() - 1).getHeight() + this.mChildren.get(r1.size() - 1).getMarginBottom() + this.mPaddingBottom;
        }
    }

    public final int updateBorderStatus() {
        int top;
        int left;
        int width;
        RecyclerView recyclerView = this.mRecyclerView;
        LinearLayoutManager linearLayoutManager = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        }
        int i = 0;
        if (linearLayoutManager == null || this.mChildren.size() == 0) {
            return 0;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        if (iFindFirstVisibleItemPosition >= 0 && iFindFirstVisibleItemPosition < this.mChildren.size()) {
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
            if (linearLayoutManager.canScrollHorizontally()) {
                if (this.mLynxDirection == 2) {
                    int width2 = getWidth();
                    List<LynxBaseUI> list = this.mChildren;
                    int left2 = width2 - list.get(list.size() - 1).getLeft();
                    List<LynxBaseUI> list2 = this.mChildren;
                    int marginLeft = left2 + list2.get(list2.size() - 1).getMarginLeft() + this.mPaddingLeft;
                    int left3 = (this.mChildren.get(0).getLeft() - this.mChildren.get(iFindFirstVisibleItemPosition).getLeft()) + this.mChildren.get(0).getWidth() + this.mChildren.get(0).getMarginRight() + this.mPaddingRight;
                    if (viewFindViewByPosition != null) {
                        width = getWidth() - viewFindViewByPosition.getLeft();
                    } else {
                        width = 0;
                    }
                    int i2 = left3 - width;
                    if ((marginLeft - getWidth()) - i2 <= this.mLowerThreshold) {
                        i = 2;
                    }
                    if (i2 <= this.mUpperThreshold) {
                        i |= 1;
                    }
                    this.mScrollOffset = i2;
                } else {
                    List<LynxBaseUI> list3 = this.mChildren;
                    int left4 = list3.get(list3.size() - 1).getLeft();
                    List<LynxBaseUI> list4 = this.mChildren;
                    int width3 = left4 + list4.get(list4.size() - 1).getWidth();
                    List<LynxBaseUI> list5 = this.mChildren;
                    int marginRight = width3 + list5.get(list5.size() - 1).getMarginRight() + this.mPaddingLeft;
                    int left5 = this.mChildren.get(iFindFirstVisibleItemPosition).getLeft();
                    if (viewFindViewByPosition != null) {
                        left = viewFindViewByPosition.getLeft();
                    } else {
                        left = 0;
                    }
                    int i3 = left5 - left;
                    int width4 = (marginRight - i3) - getWidth();
                    if (i3 <= this.mUpperThreshold) {
                        i = 1;
                    }
                    if (width4 <= this.mLowerThreshold) {
                        i |= 2;
                    }
                    this.mScrollOffset = i3;
                    return i;
                }
            } else if (linearLayoutManager.canScrollVertically()) {
                List<LynxBaseUI> list6 = this.mChildren;
                int top2 = list6.get(list6.size() - 1).getTop();
                List<LynxBaseUI> list7 = this.mChildren;
                int height = top2 + list7.get(list7.size() - 1).getHeight();
                List<LynxBaseUI> list8 = this.mChildren;
                int marginBottom = height + list8.get(list8.size() - 1).getMarginBottom() + this.mPaddingBottom;
                int top3 = this.mChildren.get(iFindFirstVisibleItemPosition).getTop();
                if (viewFindViewByPosition != null) {
                    top = viewFindViewByPosition.getTop();
                } else {
                    top = 0;
                }
                int i4 = top3 - top;
                int height2 = (marginBottom - getHeight()) - i4;
                if (i4 <= this.mUpperThreshold) {
                    i = 1;
                }
                if (height2 <= this.mLowerThreshold) {
                    i |= 2;
                }
                this.mScrollOffset = i4;
                return i;
            }
        }
        return i;
    }

    @LynxProp(defaultBoolean = true, name = "enable-load-more")
    public final void enableLoadMore(boolean z) {
        this.mEnableLoadMore = z;
    }

    @LynxProp(name = "enable-custom-hittest")
    public final void setEnableCustomHittest(boolean z) {
        this.mEnableCustomHittest = z;
    }

    @LynxProp(defaultBoolean = false, name = "page-enable")
    public final void setPageEnable(boolean z) {
        this.mPageEnable = z;
    }

    @LynxProp(defaultBoolean = false, name = "bounce")
    public final void setBounces(boolean z) {
        ((BounceLayout) this.mView).setMEnableBounce(z);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setLowerThreshole(int i) {
        if (i < 0) {
            i = 0;
        }
        this.mLowerThreshold = i;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setUpperThreshole(int i) {
        if (i < 0) {
            i = 0;
        }
        this.mUpperThreshold = i;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void flingX(double d) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        recyclerView.fling((int) d, 0);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void flingY(double d) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        recyclerView.fling(0, (int) d);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void scrollByX(double d) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        recyclerView.scrollBy((int) d, 0);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void scrollByY(double d) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        recyclerView.scrollBy(0, (int) d);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void scrollToIndex(int i) {
        if (!scrollToIndexInner(i, false)) {
            this.mPendingScrollPosition = i;
        } else {
            this.mPendingScrollPosition = 0;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollLeft(int i) {
        this.mPendingScrollOffset = 0;
        if (!scrollToOffsetInner(i)) {
            this.mPendingScrollOffset = i;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollTop(int i) {
        this.mPendingScrollOffset = 0;
        if (!scrollToOffsetInner(i)) {
            this.mPendingScrollOffset = i;
        }
    }

    @LynxProp(defaultBoolean = false, name = "android-unified-notify-item-changed")
    public final void setUnifiedNotifyItemChanged(boolean z) {
        this.unifiedNotifyItemChanged = z;
        if (z) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView = null;
            }
            recyclerView.setItemAnimator(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxScrollView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "LynxScrollView";
        this.mBorderStatus = 1;
        this.mEnableLoadMore = true;
        this.prevChildren = new ArrayList<>();
        this.insertChildrenIndexSet = new HashSet<>();
        this.removeChildrenIndexSet = new HashSet<>();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0lOE] */
    private final void setItemScrollStatus(final RecyclerView recyclerView) {
        final C1360130lOC c1360130lOC = new C1360130lOC();
        this.statusHelper = c1360130lOC;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.addOnScrollListener(c1360130lOC.LIZLLL);
        c1360130lOC.LIZJ = new ViewTreeObserver.OnScrollChangedListener(recyclerView, c1360130lOC) { // from class: X.0lOE
            public final RecyclerView a;
            public final C1360130lOC b;

            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                LinearLayoutManager linearLayoutManager;
                RecyclerView recyclerView2 = this.a;
                if (recyclerView2 != null && recyclerView2.getVisibility() == 0 && recyclerView2.getGlobalVisibleRect(new Rect())) {
                    RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition >= 0) {
                            this.b.LIZ(iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition);
                        }
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(c1360130lOC, "helper");
                this.a = recyclerView;
                this.b = c1360130lOC;
            }
        };
        ViewTreeObserver viewTreeObserver = recyclerView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver, c1360130lOC.LIZJ);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, ? extends EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            this.mEnableScrollTopLowerEvent = map.containsKey("scrolltolower");
            this.mEnableScrollTopUpperEvent = map.containsKey("scrolltoupper");
            this.mEnableScrollEvent = map.containsKey("scroll");
            this.mEnableScrollBouncesEvent = map.containsKey("scrolltobounce");
            this.mEnableDragEndEvent = map.containsKey("dragend");
        }
    }

    @LynxProp(name = "layout-direction")
    public final void setLayoutDirection(String direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        RecyclerView recyclerView = null;
        if (Intrinsics.areEqual(direction, "ltr")) {
            RecyclerView recyclerView2 = this.mRecyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.setLayoutDirection(0);
            return;
        }
        if (!Intrinsics.areEqual(direction, "rtl")) {
            return;
        }
        RecyclerView recyclerView3 = this.mRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            recyclerView = recyclerView3;
        }
        recyclerView.setLayoutDirection(1);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setLynxDirection(int i) {
        this.mLynxDirection = i;
        RecyclerView recyclerView = null;
        if (i == 2) {
            RecyclerView recyclerView2 = this.mRecyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.setLayoutDirection(1);
            return;
        }
        RecyclerView recyclerView3 = this.mRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            recyclerView = recyclerView3;
        }
        recyclerView.setLayoutDirection(0);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public boolean canScroll(int i) {
        if (this.mRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        }
        RecyclerView recyclerView = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return false;
                    }
                    RecyclerView recyclerView2 = this.mRecyclerView;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                    } else {
                        recyclerView = recyclerView2;
                    }
                    return recyclerView.canScrollHorizontally(1);
                }
                RecyclerView recyclerView3 = this.mRecyclerView;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                } else {
                    recyclerView = recyclerView3;
                }
                return recyclerView.canScrollHorizontally(-1);
            }
            RecyclerView recyclerView4 = this.mRecyclerView;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            } else {
                recyclerView = recyclerView4;
            }
            return recyclerView.canScrollVertically(1);
        }
        RecyclerView recyclerView5 = this.mRecyclerView;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            recyclerView = recyclerView5;
        }
        return recyclerView.canScrollVertically(-1);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public BounceLayout createView(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BounceLayout bounceLayout = new BounceLayout(context);
        bounceLayout.setOnScrollToEndListener(new C1EUF() { // from class: X.1Ea8
            @Override // X.C1EUF
            public final void LJII() {
                LynxContext lynxContext;
                EventEmitter eventEmitter;
                LynxScrollView lynxScrollView = this.LIZ;
                if (lynxScrollView.mEnableScrollBouncesEvent && (lynxContext = lynxScrollView.getLynxContext()) != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
                    eventEmitter.sendCustomEvent(new LynxCustomEvent(this.LIZ.getSign(), "scrolltobounce"));
                }
            }
        });
        bounceLayout.setOnBounceScrollListener(new C1EUE() { // from class: X.1EUI
            @Override // X.C1EUE
            public final void LIZ(int i, int i2, int i3, int i4) {
                if (!((BounceLayout) this.LIZ.mView).getMEnableBounce()) {
                    return;
                }
                if (((BounceLayout) this.LIZ.mView).getMScrollDirection() != BounceLayout.ScrollDirection.HORIZONTAL_LEFT && ((BounceLayout) this.LIZ.mView).getMScrollDirection() != BounceLayout.ScrollDirection.HORIZONTAL_RIGHT) {
                    LynxScrollView lynxScrollView = this.LIZ;
                    int i5 = lynxScrollView.mScrollOffset;
                    lynxScrollView.sendCustomEvent(0, i5 + i2, 0, i5 + i4, "scroll");
                } else {
                    LynxScrollView lynxScrollView2 = this.LIZ;
                    int i6 = lynxScrollView2.mScrollOffset;
                    lynxScrollView2.sendCustomEvent(i6 + i, 0, i6 + i3, 0, "scroll");
                }
            }
        });
        bounceLayout.setMScrollDirection(BounceLayout.ScrollDirection.VERTICAL_BOTTOM);
        RecyclerView recyclerView = new RecyclerView(context) { // from class: X.1EI5
            @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
            public final void onAttachedToWindow() {
                super.onAttachedToWindow();
                RecyclerView.ItemAnimator itemAnimator = getItemAnimator();
                if (itemAnimator != null) {
                    itemAnimator.runPendingAnimations();
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
            public final void onDetachedFromWindow() {
                LynxScrollView lynxScrollView = this;
                C1360130lOC c1360130lOC = lynxScrollView.statusHelper;
                if (c1360130lOC != null) {
                    RecyclerView recyclerView2 = lynxScrollView.mRecyclerView;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                        recyclerView2 = null;
                    }
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    ViewTreeObserver viewTreeObserver = recyclerView2.getViewTreeObserver();
                    if (viewTreeObserver != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver, c1360130lOC.LIZJ);
                    }
                    c1360130lOC.LIZJ = null;
                }
                super.onDetachedFromWindow();
                this.statusHelper = null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
            public final void requestLayout() {
                Boolean boolValueOf;
                RecyclerView.Adapter adapter;
                if (isLayoutRequested()) {
                    return;
                }
                TraceCompat.beginSection("LynxScrollView recyclerview requestLayout");
                LynxScrollView lynxScrollView = this;
                if (lynxScrollView.mLayoutRequested) {
                    return;
                }
                lynxScrollView.mLayoutRequested = true;
                super.requestLayout();
                if (!isLayoutRequested()) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = this;
                    TimonTransmit.android_view_View_post(this, new ARunnableS369S0100000_33(objectRef, 0));
                }
                LynxScrollView lynxScrollView2 = this;
                if (lynxScrollView2.mEnableLoadMore) {
                    Iterator<LynxBaseUI> it = lynxScrollView2.mChildren.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        LynxBaseUI next = it.next();
                        if (next instanceof LynxUI) {
                            View view = ((LynxUI) next).getView();
                            if (view != null) {
                                boolValueOf = Boolean.valueOf(view.isLayoutRequested());
                            } else {
                                boolValueOf = null;
                            }
                            Intrinsics.checkNotNull(boolValueOf);
                            if (boolValueOf.booleanValue()) {
                                if (!isComputingLayout() && (adapter = getAdapter()) != null) {
                                    adapter.notifyDataSetChanged();
                                }
                            }
                        }
                    }
                }
                this.mLayoutRequested = false;
                TraceCompat.endSection();
            }

            @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.LynxScrollView$createView$1$3", "com_bytedance_ies_xelement_LynxScrollView$createView$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            {
                new LinkedHashMap();
                new LinkedHashMap();
            }

            @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
            public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
                try {
                    super.onLayout(z, i, i2, i3, i4);
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.xe.LynxScrollView$createView$1$3", "olay", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    String tag = this.getTAG();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("scrollView onLayout. the error message:");
                    sb.append(e.getMessage());
                    LLog.e(tag, StringBuilderCache.release(sb));
                }
            }
        };
        recyclerView.setAdapter(new RecyclerView.Adapter<C943610aYO>() { // from class: X.0aYN
            public final HashSet<Integer> a = new HashSet<>();

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.b.mChildren.size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i) {
                return this.b.mChildren.get(i).hashCode();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                int adapterPosition = holder.getAdapterPosition();
                if (adapterPosition >= 0 && adapterPosition < this.b.mChildren.size() && !this.a.contains(Integer.valueOf(adapterPosition))) {
                    LynxBaseUI lynxBaseUI = this.b.mChildren.get(adapterPosition);
                    if (lynxBaseUI != null && (lynxBaseUI instanceof LynxImpressionView)) {
                        ((LynxImpressionView) lynxBaseUI).onImpressionEvent();
                    }
                    this.a.add(Integer.valueOf(adapterPosition));
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                int adapterPosition = holder.getAdapterPosition();
                if (adapterPosition >= 0 && adapterPosition < this.b.mChildren.size() && this.a.contains(Integer.valueOf(adapterPosition))) {
                    LynxBaseUI lynxBaseUI = this.b.mChildren.get(adapterPosition);
                    if (lynxBaseUI != null && (lynxBaseUI instanceof LynxImpressionView)) {
                        ((LynxImpressionView) lynxBaseUI).onExitEvent();
                    }
                    this.a.remove(Integer.valueOf(adapterPosition));
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                ViewGroup viewGroup;
                ViewGroup viewGroup2;
                LynxUI lynxUI;
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                LynxScrollView lynxScrollView = this.b;
                View view = viewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(view, "viewHolder.itemView");
                lynxScrollView.layoutChildAt(view, i);
                LynxScrollView lynxScrollView2 = this.b;
                if (lynxScrollView2.unifiedNotifyItemChanged && i >= 0 && i < lynxScrollView2.mChildren.size()) {
                    View view2 = viewHolder.itemView;
                    View view3 = null;
                    if (view2 instanceof ViewGroup) {
                        viewGroup = (ViewGroup) view2;
                    } else {
                        viewGroup = null;
                    }
                    LynxBaseUI lynxBaseUI = this.b.mChildren.get(i);
                    if ((lynxBaseUI instanceof LynxUI) && (lynxUI = (LynxUI) lynxBaseUI) != null) {
                        view3 = lynxUI.getView();
                    }
                    if (viewGroup != null && view3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                        ViewParent parent = view3.getParent();
                        if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                        }
                        viewGroup.addView(view3);
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
                ViewGroup viewGroup2;
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                for (LynxBaseUI lynxBaseUI : this.b.mChildren) {
                    if (lynxBaseUI.hashCode() == i) {
                        final View view = ((LynxUI) lynxBaseUI).getView();
                        if (this.b.unifiedNotifyItemChanged) {
                            ViewParent parent = view.getParent();
                            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
                            }
                            final FrameLayout frameLayout = new FrameLayout(this.b.getLynxContext());
                            frameLayout.addView(view, new FrameLayout.LayoutParams(-2, -2));
                            return new RecyclerView.ViewHolder(frameLayout) { // from class: X.0aYO
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(frameLayout);
                                    Intrinsics.checkNotNullParameter(frameLayout, "itemView");
                                }
                            };
                        }
                        Intrinsics.checkNotNullExpressionValue(view, "view");
                        return new RecyclerView.ViewHolder(view) { // from class: X.0aYO
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(view);
                                Intrinsics.checkNotNullParameter(view, "itemView");
                            }
                        };
                    }
                }
                final FrameLayout frameLayout2 = new FrameLayout(this.b.getLynxContext().getContext());
                return new RecyclerView.ViewHolder(frameLayout2) { // from class: X.0aYO
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(frameLayout2);
                        Intrinsics.checkNotNullParameter(frameLayout2, "itemView");
                    }
                };
            }
        });
        recyclerView.setLayoutDirection(0);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, this) { // from class: X.0lic
            public final /* synthetic */ LynxScrollView a;

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutCompleted(RecyclerView.State state) {
                super.onLayoutCompleted(state);
                LynxScrollView lynxScrollView = this.a;
                int i = lynxScrollView.mPendingScrollPosition;
                if (i > 0 && lynxScrollView.scrollToIndexInner(i, false)) {
                    this.a.mPendingScrollPosition = 0;
                }
                if (this.a.mPendingScrollOffset > 0) {
                    Ref.IntRef intRef = new Ref.IntRef();
                    LynxScrollView lynxScrollView2 = this.a;
                    intRef.element = lynxScrollView2.mPendingScrollOffset;
                    lynxScrollView2.mPendingScrollOffset = 0;
                    RecyclerView recyclerView2 = lynxScrollView2.mRecyclerView;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                        recyclerView2 = null;
                    }
                    TimonTransmit.android_view_View_post(recyclerView2, new ARunnableS162S0200000_29(this.a, intRef, 0));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = this;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void smoothScrollToPosition(RecyclerView recyclerView2, RecyclerView.State state, int i) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                Intrinsics.checkNotNullParameter(state, "state");
                Context context2 = recyclerView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "recyclerView.context");
                LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context2) { // from class: X.0lQr
                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                    public final int getHorizontalSnapPreference() {
                        return -1;
                    }

                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                    public final int getVerticalSnapPreference() {
                        return -1;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context2);
                        Intrinsics.checkNotNullParameter(context2, "context");
                    }

                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                    public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                        if (displayMetrics != null) {
                            return 50.0f / displayMetrics.densityDpi;
                        }
                        return super.calculateSpeedPerPixel(displayMetrics);
                    }
                };
                linearSmoothScroller.setTargetPosition(i);
                startSmoothScroll(linearSmoothScroller);
            }
        };
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.1EaV
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                if (1 == i) {
                    this.a.getLynxContext().getFluencyTraceHelper().start(this.a.getSign(), "scroll", this.a.getScrollMonitorTag());
                }
                this.a.recognizeGesturere();
                LynxScrollView lynxScrollView = this.a;
                if (lynxScrollView.mEnableDragEndEvent && lynxScrollView.mRecyclerViewScrollState == 1 && (i == 2 || i == 0)) {
                    if (((BounceLayout) lynxScrollView.mView).getMScrollDirection() == BounceLayout.ScrollDirection.HORIZONTAL_LEFT || ((BounceLayout) this.a.mView).getMScrollDirection() == BounceLayout.ScrollDirection.HORIZONTAL_RIGHT) {
                        int iComputeHorizontalScrollOffset = recyclerView2.computeHorizontalScrollOffset();
                        this.a.sendCustomEvent(iComputeHorizontalScrollOffset, 0, iComputeHorizontalScrollOffset, 0, "dragend");
                    }
                    if (((BounceLayout) this.a.mView).getMScrollDirection() == BounceLayout.ScrollDirection.VERTICAL_BOTTOM || ((BounceLayout) this.a.mView).getMScrollDirection() == BounceLayout.ScrollDirection.VERTICAL_TOP) {
                        int iComputeVerticalScrollOffset = recyclerView2.computeVerticalScrollOffset();
                        this.a.sendCustomEvent(0, iComputeVerticalScrollOffset, 0, iComputeVerticalScrollOffset, "dragend");
                    }
                }
                LynxScrollView lynxScrollView2 = this.a;
                lynxScrollView2.mRecyclerViewScrollState = i;
                if (i == 0) {
                    lynxScrollView2.getLynxContext().getFluencyTraceHelper().stop(this.a.getSign());
                    LynxScrollView lynxScrollView3 = this.a;
                    if (!lynxScrollView3.mPageEnable) {
                        return;
                    }
                    if (((BounceLayout) lynxScrollView3.mView).getMScrollDirection() != BounceLayout.ScrollDirection.HORIZONTAL_LEFT && ((BounceLayout) this.a.mView).getMScrollDirection() != BounceLayout.ScrollDirection.HORIZONTAL_RIGHT) {
                        if (((BounceLayout) this.a.mView).getMScrollDirection() == BounceLayout.ScrollDirection.VERTICAL_BOTTOM || ((BounceLayout) this.a.mView).getMScrollDirection() == BounceLayout.ScrollDirection.VERTICAL_TOP) {
                            int measuredHeight = recyclerView2.getMeasuredHeight();
                            int iComputeVerticalScrollOffset2 = recyclerView2.computeVerticalScrollOffset() % measuredHeight;
                            if (iComputeVerticalScrollOffset2 * 2 > measuredHeight) {
                                recyclerView2.smoothScrollBy(0, measuredHeight - iComputeVerticalScrollOffset2);
                                return;
                            } else {
                                recyclerView2.smoothScrollBy(0, -iComputeVerticalScrollOffset2);
                                return;
                            }
                        }
                        return;
                    }
                    int measuredWidth = recyclerView2.getMeasuredWidth();
                    int iComputeHorizontalScrollOffset2 = recyclerView2.computeHorizontalScrollOffset() % measuredWidth;
                    if (iComputeHorizontalScrollOffset2 * 2 > measuredWidth) {
                        recyclerView2.smoothScrollBy(measuredWidth - iComputeHorizontalScrollOffset2, 0);
                    } else {
                        recyclerView2.smoothScrollBy(-iComputeHorizontalScrollOffset2, 0);
                    }
                }
            }

            /* JADX WARN: Code restructure failed: missing block: B:12:0x001c, code lost:
            
                if (r2.mEnableScrollTopUpperEvent != false) goto L13;
             */
            /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
            /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onScrolled(androidx.recyclerview.widget.RecyclerView r8, int r9, int r10) {
                /*
                    r7 = this;
                    java.lang.String r0 = "recyclerView"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    com.bytedance.ies.xelement.LynxScrollView r1 = r7.a
                    boolean r0 = r1.mEnableScrollEvent
                    if (r0 != 0) goto Lab
                    boolean r0 = r1.mEnableScrollTopLowerEvent
                    if (r0 != 0) goto Lab
                    boolean r0 = r1.mEnableScrollTopUpperEvent
                    if (r0 != 0) goto Lab
                    r0 = 0
                L14:
                    com.bytedance.ies.xelement.LynxScrollView r2 = r7.a
                    boolean r1 = r2.mEnableScrollTopLowerEvent
                    if (r1 != 0) goto L7a
                    boolean r1 = r2.mEnableScrollTopUpperEvent
                    if (r1 == 0) goto L48
                L1e:
                    com.bytedance.ies.xelement.LynxScrollView r2 = r7.a
                    boolean r1 = r2.mEnableScrollTopUpperEvent
                    if (r1 == 0) goto L44
                    boolean r3 = r2.isUpper(r0)
                    com.bytedance.ies.xelement.LynxScrollView r2 = r7.a
                    int r1 = r2.mBorderStatus
                    boolean r1 = r2.isUpper(r1)
                    r1 = r1 ^ 1
                    r3 = r3 & r1
                    if (r3 == 0) goto L44
                    if (r9 == 0) goto L6a
                    com.bytedance.ies.xelement.LynxScrollView r1 = r7.a
                    int r2 = r1.mScrollOffset
                    r3 = 0
                    int r4 = r2 - r9
                    java.lang.String r6 = "scrolltoupper"
                    r5 = r3
                    r1.sendCustomEvent(r2, r3, r4, r5, r6)
                L44:
                    com.bytedance.ies.xelement.LynxScrollView r1 = r7.a
                    r1.mBorderStatus = r0
                L48:
                    com.bytedance.ies.xelement.LynxScrollView r1 = r7.a
                    boolean r0 = r1.mEnableScrollEvent
                    if (r0 == 0) goto L5b
                    if (r9 == 0) goto L5c
                    int r2 = r1.mScrollOffset
                    r3 = 0
                    int r4 = r2 - r9
                    java.lang.String r6 = "scroll"
                    r5 = r3
                    r1.sendCustomEvent(r2, r3, r4, r5, r6)
                L5b:
                    return
                L5c:
                    if (r10 == 0) goto L5b
                    r2 = 0
                    int r3 = r1.mScrollOffset
                    int r5 = r3 - r10
                    java.lang.String r6 = "scroll"
                    r4 = r2
                    r1.sendCustomEvent(r2, r3, r4, r5, r6)
                    return
                L6a:
                    if (r10 == 0) goto L44
                    com.bytedance.ies.xelement.LynxScrollView r1 = r7.a
                    r2 = 0
                    int r3 = r1.mScrollOffset
                    int r5 = r3 - r10
                    java.lang.String r6 = "scrolltoupper"
                    r4 = r2
                    r1.sendCustomEvent(r2, r3, r4, r5, r6)
                    goto L44
                L7a:
                    boolean r3 = r2.isLower(r0)
                    com.bytedance.ies.xelement.LynxScrollView r2 = r7.a
                    int r1 = r2.mBorderStatus
                    boolean r1 = r2.isLower(r1)
                    r1 = r1 ^ 1
                    r3 = r3 & r1
                    if (r3 == 0) goto L1e
                    if (r9 == 0) goto L9b
                    com.bytedance.ies.xelement.LynxScrollView r1 = r7.a
                    int r2 = r1.mScrollOffset
                    r3 = 0
                    int r4 = r2 - r9
                    java.lang.String r6 = "scrolltolower"
                    r5 = r3
                    r1.sendCustomEvent(r2, r3, r4, r5, r6)
                    goto L44
                L9b:
                    if (r10 == 0) goto L44
                    com.bytedance.ies.xelement.LynxScrollView r1 = r7.a
                    r2 = 0
                    int r3 = r1.mScrollOffset
                    int r5 = r3 - r10
                    java.lang.String r6 = "scrolltolower"
                    r4 = r2
                    r1.sendCustomEvent(r2, r3, r4, r5, r6)
                    goto L44
                Lab:
                    int r0 = r1.updateBorderStatus()
                    goto L14
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2288121EaV.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
            }
        });
        recyclerView.setClipToPadding(false);
        this.mRecyclerView = recyclerView;
        bounceLayout.setMContentView(recyclerView);
        RecyclerView recyclerView2 = this.mRecyclerView;
        RecyclerView recyclerView3 = null;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setClipChildren(false);
        RecyclerView recyclerView4 = this.mRecyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            recyclerView3 = recyclerView4;
        }
        setItemScrollStatus(recyclerView3);
        bounceLayout.setClipChildren(false);
        return bounceLayout;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI child) {
        Intrinsics.checkNotNullParameter(child, "child");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeChild ");
        sb.append(child);
        sb.append(" with unifiedNotifyItemChanged = ");
        sb.append(this.unifiedNotifyItemChanged);
        LLog.d(str, StringBuilderCache.release(sb));
        if (this.unifiedNotifyItemChanged) {
            int iIndexOf = this.prevChildren.indexOf(child);
            if (iIndexOf >= 0) {
                this.removeChildrenIndexSet.add(Integer.valueOf(iIndexOf));
            }
            this.mChildren.remove(child);
            return;
        }
        int iIndexOf2 = this.mChildren.indexOf(child);
        if (!this.mChildren.remove(child)) {
            return;
        }
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter == null) {
            return;
        }
        adapter.notifyItemRemoved(iIndexOf2);
    }

    @LynxProp(name = "scroll-to-id")
    public final void scrollToId(String id) {
        RecyclerView recyclerView;
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        List<LynxBaseUI> mChildren = this.mChildren;
        Intrinsics.checkNotNullExpressionValue(mChildren, "mChildren");
        Iterator<T> it = mChildren.iterator();
        do {
            recyclerView = null;
            if (it.hasNext()) {
                next = it.next();
            } else {
                return;
            }
        } while (!Intrinsics.areEqual(((LynxBaseUI) next).getName(), id));
        if (next != null) {
            int iIndexOf = this.mChildren.indexOf(next);
            RecyclerView recyclerView2 = this.mRecyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView2 = null;
            }
            if (recyclerView2.getAdapter() == null) {
                return;
            }
            RecyclerView recyclerView3 = this.mRecyclerView;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView3 = null;
            }
            RecyclerView.Adapter adapter = recyclerView3.getAdapter();
            Intrinsics.checkNotNull(adapter);
            if (adapter.getItemCount() <= iIndexOf) {
                return;
            }
            RecyclerView recyclerView4 = this.mRecyclerView;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            } else {
                recyclerView = recyclerView4;
            }
            recyclerView.smoothScrollToPosition(iIndexOf);
        }
    }

    public final boolean scrollToOffsetInner(int i) {
        RecyclerView recyclerView = this.mRecyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        int iComputeHorizontalScrollRange = recyclerView.computeHorizontalScrollRange();
        RecyclerView recyclerView3 = this.mRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView3 = null;
        }
        int iComputeVerticalScrollRange = recyclerView3.computeVerticalScrollRange();
        if (iComputeHorizontalScrollRange > 0) {
            RecyclerView recyclerView4 = this.mRecyclerView;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView4 = null;
            }
            int iComputeHorizontalScrollOffset = i - recyclerView4.computeHorizontalScrollOffset();
            RecyclerView recyclerView5 = this.mRecyclerView;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            } else {
                recyclerView2 = recyclerView5;
            }
            recyclerView2.scrollBy(iComputeHorizontalScrollOffset, 0);
            return true;
        }
        if (iComputeVerticalScrollRange <= 0) {
            return false;
        }
        RecyclerView recyclerView6 = this.mRecyclerView;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView6 = null;
        }
        int iComputeVerticalScrollOffset = i - recyclerView6.computeVerticalScrollOffset();
        RecyclerView recyclerView7 = this.mRecyclerView;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            recyclerView2 = recyclerView7;
        }
        recyclerView2.scrollBy(0, iComputeVerticalScrollOffset);
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollBarEnable(boolean z) {
        RecyclerView recyclerView = null;
        if (((BounceLayout) this.mView).getMScrollDirection() != BounceLayout.ScrollDirection.VERTICAL_BOTTOM && ((BounceLayout) this.mView).getMScrollDirection() != BounceLayout.ScrollDirection.VERTICAL_TOP) {
            if (((BounceLayout) this.mView).getMScrollDirection() == BounceLayout.ScrollDirection.HORIZONTAL_LEFT || ((BounceLayout) this.mView).getMScrollDirection() == BounceLayout.ScrollDirection.HORIZONTAL_RIGHT) {
                RecyclerView recyclerView2 = this.mRecyclerView;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                } else {
                    recyclerView = recyclerView2;
                }
                recyclerView.setHorizontalScrollBarEnabled(z);
                return;
            }
            return;
        }
        RecyclerView recyclerView3 = this.mRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            recyclerView = recyclerView3;
        }
        recyclerView.setVerticalScrollBarEnabled(z);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollX(boolean z) {
        LinearLayoutManager linearLayoutManager;
        LinearLayoutManager linearLayoutManager2;
        if (z) {
            ((BounceLayout) this.mView).setMScrollDirection(BounceLayout.ScrollDirection.HORIZONTAL_RIGHT);
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView = null;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager) != null) {
                linearLayoutManager2.setOrientation(0);
                return;
            }
            return;
        }
        ((BounceLayout) this.mView).setMScrollDirection(BounceLayout.ScrollDirection.VERTICAL_BOTTOM);
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView2 = null;
        }
        RecyclerView.LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
        if (!(layoutManager2 instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager2) == null) {
            return;
        }
        linearLayoutManager.setOrientation(1);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void setScrollY(boolean z) {
        LinearLayoutManager linearLayoutManager;
        LinearLayoutManager linearLayoutManager2;
        if (!z) {
            ((BounceLayout) this.mView).setMScrollDirection(BounceLayout.ScrollDirection.HORIZONTAL_RIGHT);
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView = null;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager) != null) {
                linearLayoutManager2.setOrientation(0);
                return;
            }
            return;
        }
        ((BounceLayout) this.mView).setMScrollDirection(BounceLayout.ScrollDirection.VERTICAL_BOTTOM);
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView2 = null;
        }
        RecyclerView.LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
        if (!(layoutManager2 instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager2) == null) {
            return;
        }
        linearLayoutManager.setOrientation(1);
    }

    /* renamed from: onPatchFinish$lambda-3, reason: not valid java name */
    public static final int m451onPatchFinish$lambda3(Integer value1, Integer num) {
        int iIntValue = num.intValue();
        Intrinsics.checkNotNullExpressionValue(value1, "value1");
        return iIntValue - value1.intValue();
    }

    /* renamed from: onPatchFinish$lambda-4, reason: not valid java name */
    public static final int m452onPatchFinish$lambda4(Integer num, Integer value2) {
        int iIntValue = num.intValue();
        Intrinsics.checkNotNullExpressionValue(value2, "value2");
        return iIntValue - value2.intValue();
    }

    public final void layoutChildAt(View view, int i) {
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(this.mChildren.get(i).getWidth(), this.mChildren.get(i).getHeight());
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = this.mChildren.get(i).getMarginLeft();
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = this.mChildren.get(i).getMarginRight();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.mChildren.get(i).getMarginTop();
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.mChildren.get(i).getMarginBottom();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    @LynxUIMethod
    public final void scrollToIndex(ReadableMap param, Callback callback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        try {
            if (scrollToIndexInner(param.getInt("index", 0), param.getBoolean("smooth", false))) {
                callback.invoke(0, javaOnlyMap);
            } else {
                callback.invoke(1, javaOnlyMap);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.lyn92", "scr1tind", "java/lang/Throwable", ProfileManager.VERSION);
            javaOnlyMap.put("error", th.getMessage());
            callback.invoke(4, javaOnlyMap);
        }
    }

    public final boolean scrollToIndexInner(int i, boolean z) {
        LinearLayoutManager linearLayoutManager;
        if (i < 0) {
            return false;
        }
        RecyclerView recyclerView = this.mRecyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        if (recyclerView.getAdapter() == null) {
            return false;
        }
        RecyclerView recyclerView3 = this.mRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView3 = null;
        }
        RecyclerView.Adapter adapter = recyclerView3.getAdapter();
        Intrinsics.checkNotNull(adapter);
        if (adapter.getItemCount() <= i) {
            return false;
        }
        if (z) {
            RecyclerView recyclerView4 = this.mRecyclerView;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            } else {
                recyclerView2 = recyclerView4;
            }
            recyclerView2.smoothScrollToPosition(i);
            return true;
        }
        RecyclerView recyclerView5 = this.mRecyclerView;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView5 = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView5.getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null) {
            return true;
        }
        linearLayoutManager.scrollToPositionWithOffset(i, 0);
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [android.view.View] */
    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI child, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertChild ");
        sb.append(child);
        sb.append(" at index = ");
        sb.append(i);
        sb.append(" withunifiedNotifyItemChanged = ");
        sb.append(this.unifiedNotifyItemChanged);
        LLog.d(str, StringBuilderCache.release(sb));
        if (child instanceof LynxBounceView) {
            LynxBounceView lynxBounceView = (LynxBounceView) child;
            String mDirection = lynxBounceView.getMDirection();
            switch (mDirection.hashCode()) {
                case -1383228885:
                    if (mDirection.equals("bottom")) {
                        ((BounceLayout) this.mView).setMScrollDirection(BounceLayout.ScrollDirection.VERTICAL_BOTTOM);
                        break;
                    }
                    break;
                case 115029:
                    if (mDirection.equals("top")) {
                        ((BounceLayout) this.mView).setMScrollDirection(BounceLayout.ScrollDirection.VERTICAL_TOP);
                        break;
                    }
                    break;
                case 3317767:
                    if (mDirection.equals("left")) {
                        ((BounceLayout) this.mView).setMScrollDirection(BounceLayout.ScrollDirection.HORIZONTAL_LEFT);
                        break;
                    }
                    break;
                case 108511772:
                    if (mDirection.equals("right")) {
                        ((BounceLayout) this.mView).setMScrollDirection(BounceLayout.ScrollDirection.HORIZONTAL_RIGHT);
                        break;
                    }
                    break;
            }
            this.mLynxBounceView = lynxBounceView;
            ((BounceLayout) this.mView).setMBounceView(lynxBounceView.getView());
        } else if (child instanceof LynxUI) {
            this.mChildren.add(i, child);
            if (this.unifiedNotifyItemChanged) {
                this.insertChildrenIndexSet.add(Integer.valueOf(i));
            } else {
                RecyclerView recyclerView = this.mRecyclerView;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                    recyclerView = null;
                }
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    adapter.notifyItemInserted(i);
                }
            }
        }
        child.setParent(this);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void scrollInto(LynxBaseUI target, boolean z, String block, String inline) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(inline, "inline");
        scrollInto(target, z, block, inline, 0);
    }

    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    public void sendCustomEvent(int i, int i2, int i3, int i4, String type) {
        EventEmitter eventEmitter;
        Intrinsics.checkNotNullParameter(type, "type");
        LynxScrollEvent lynxScrollEventCreateScrollEvent = LynxScrollEvent.createScrollEvent(getSign(), type);
        lynxScrollEventCreateScrollEvent.setScrollParams(i, i2, this.mContentHeight, this.mContentWidth, i - i3, i2 - i4);
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            eventEmitter.sendCustomEvent(lynxScrollEventCreateScrollEvent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    /* JADX WARN: Type inference failed for: r0v10, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v14, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v20, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v24, types: [android.view.View] */
    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void scrollInto(com.lynx.tasm.behavior.ui.LynxBaseUI r10, boolean r11, java.lang.String r12, java.lang.String r13, int r14) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.LynxScrollView.scrollInto(com.lynx.tasm.behavior.ui.LynxBaseUI, boolean, java.lang.String, java.lang.String, int):void");
    }
}
