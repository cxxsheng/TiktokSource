package com.lynx.tasm.behavior.ui.list;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.event.LynxListEvent;
import com.lynx.tasm.utils.PixelUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes46.dex */
public class ListEventManager extends RecyclerView.OnScrollListener {
    public final EventEmitter mEventEmitter;
    public int mEventEnableBitMask;
    public long mLastScrollEventTime;
    public int mLowerThresholdItemCount;
    public boolean mNeedsVisibleCells;
    public final RecyclerView mRecyclerView;
    public int mScrollTop;
    public final UIList mUIList;
    public int mUpperThresholdItemCount;
    public int mScrollEventThrottleMs = CameraPositionSearchWaitTime.DEFAULT;
    public int mUpperThresholdPx = 50;
    public int mLowerThresholdPx = 50;
    public boolean mHasBorderWhenDragging = true;
    public int mLastBorderStatus = 1;

    private boolean isLower(int i) {
        return (i & 2) != 0;
    }

    private boolean isReadyLower(int i) {
        return (i & 8) != 0;
    }

    private boolean isReadyUpper(int i) {
        return (i & 4) != 0;
    }

    private boolean isUpper(int i) {
        return (i & 1) != 0;
    }

    public void resetScrollBorderStatus() {
        this.mLastBorderStatus = 0;
    }

    public int getScrollOffset() {
        return this.mScrollTop;
    }

    public boolean isLayoutCompleteEnable() {
        if ((this.mEventEnableBitMask & 16) != 0) {
            return true;
        }
        return false;
    }

    private int updateBorderStatus() {
        int paddingLeft;
        int width;
        int paddingRight;
        int i;
        int decoratedLeft;
        int decoratedRight;
        boolean z;
        RecyclerView.LayoutManager layoutManager = this.mRecyclerView.getLayoutManager();
        int childCount = this.mRecyclerView.getChildCount();
        int itemCount = layoutManager.getItemCount();
        boolean zIsVertical = this.mUIList.isVertical();
        if (zIsVertical) {
            paddingLeft = layoutManager.getPaddingTop();
            width = layoutManager.getHeight();
            paddingRight = layoutManager.getPaddingBottom();
        } else {
            paddingLeft = layoutManager.getPaddingLeft();
            width = layoutManager.getWidth();
            paddingRight = layoutManager.getPaddingRight();
        }
        int i2 = width - paddingRight;
        int i3 = this.mUpperThresholdItemCount;
        if (i3 <= 0 && this.mLowerThresholdItemCount <= 0) {
            i = 0;
        } else {
            int i4 = (itemCount - this.mLowerThresholdItemCount) - 1;
            int iMin = UserPublishActiveness.INVALID_VALUE;
            int iMax = Integer.MIN_VALUE;
            for (int i5 = 0; i5 < childCount; i5++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mRecyclerView, i5);
                int childLayoutPosition = this.mRecyclerView.getChildLayoutPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                if (zIsVertical) {
                    decoratedLeft = layoutManager.getDecoratedTop(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    decoratedRight = layoutManager.getDecoratedBottom(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                } else {
                    decoratedLeft = layoutManager.getDecoratedLeft(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    decoratedRight = layoutManager.getDecoratedRight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
                if (decoratedRight > paddingLeft) {
                    iMin = Math.min(childLayoutPosition, iMin);
                }
                if (decoratedLeft < i2) {
                    iMax = Math.max(childLayoutPosition, iMax);
                }
            }
            if (iMin < i3) {
                i = 4;
            } else {
                i = 0;
            }
            if (iMax > i4) {
                i |= 8;
            }
        }
        if (this.mRecyclerView.findViewHolderForLayoutPosition(0) != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = true;
        if (this.mRecyclerView.findViewHolderForLayoutPosition(itemCount - 1) == null) {
            z2 = false;
        }
        if (z || z2) {
            int iMax2 = Integer.MIN_VALUE;
            int iMin2 = UserPublishActiveness.INVALID_VALUE;
            for (int i6 = 0; i6 < childCount; i6++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mRecyclerView, i6);
                if (zIsVertical) {
                    iMin2 = Math.min(layoutManager.getDecoratedTop(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2), iMin2);
                    iMax2 = Math.max(layoutManager.getDecoratedBottom(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2), iMax2);
                } else {
                    iMin2 = Math.min(layoutManager.getDecoratedLeft(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2), iMin2);
                    iMax2 = Math.max(layoutManager.getDecoratedRight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2), iMax2);
                }
            }
            if (z) {
                if (iMin2 == paddingLeft) {
                    this.mScrollTop = 0;
                }
                if (iMin2 > paddingLeft - this.mUpperThresholdPx) {
                    i |= 1;
                    if (this.mUpperThresholdItemCount > 0) {
                        i &= -5;
                    }
                }
            }
            if (z2 && iMax2 < i2 + this.mLowerThresholdPx) {
                int i7 = i | 2;
                if (this.mLowerThresholdItemCount > 0) {
                    return i7 & (-9);
                }
                return i7;
            }
            return i;
        }
        return i;
    }

    public JavaOnlyArray getVisibleCellsInfo() {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        ArrayList arrayList = new ArrayList();
        RecyclerView.LayoutManager layoutManager = this.mRecyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
            for (int iFindFirstVisibleItemPosition = r1.findFirstVisibleItemPosition(); iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition; iFindFirstVisibleItemPosition++) {
                arrayList.add(Integer.valueOf(iFindFirstVisibleItemPosition));
            }
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
            int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
            int iMax = Integer.MIN_VALUE;
            for (int i : iArrFindFirstVisibleItemPositions) {
                arrayList.add(Integer.valueOf(i));
                iMax = Math.max(iMax, i);
            }
            int iMin = UserPublishActiveness.INVALID_VALUE;
            for (int i2 : iArrFindLastVisibleItemPositions) {
                arrayList.add(Integer.valueOf(i2));
                iMin = Math.min(iMin, i2);
            }
            while (true) {
                iMax++;
                if (iMax >= iMin) {
                    break;
                }
                arrayList.add(Integer.valueOf(iMax));
            }
            Collections.sort(arrayList);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            ListViewHolder listViewHolder = (ListViewHolder) this.mRecyclerView.findViewHolderForLayoutPosition(iIntValue);
            if (listViewHolder != null && listViewHolder.getUIComponent() != null) {
                View view = listViewHolder.itemView;
                JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                javaOnlyMap.put("id", listViewHolder.getUIComponent().getIdSelector());
                javaOnlyMap.put("position", Integer.valueOf(iIntValue));
                javaOnlyMap.put("index", Integer.valueOf(iIntValue));
                javaOnlyMap.put("itemKey", listViewHolder.getUIComponent().getItemKey());
                javaOnlyMap.put("top", Float.valueOf(PixelUtils.pxToDip(view.getTop())));
                javaOnlyMap.put("bottom", Float.valueOf(PixelUtils.pxToDip(view.getBottom())));
                javaOnlyMap.put("left", Float.valueOf(PixelUtils.pxToDip(view.getLeft())));
                javaOnlyMap.put("right", Float.valueOf(PixelUtils.pxToDip(view.getRight())));
                javaOnlyArray.add(javaOnlyMap);
            }
        }
        return javaOnlyArray;
    }

    public void setLowerThreshold(Dynamic dynamic) {
        this.mLowerThresholdPx = dynamicToInt(dynamic, 50);
        this.mLowerThresholdItemCount = 0;
    }

    public void setLowerThresholdItemCount(Dynamic dynamic) {
        this.mLowerThresholdItemCount = dynamicToInt(dynamic, 0);
        this.mLowerThresholdPx = 0;
    }

    public void setScrollEventThrottle(Dynamic dynamic) {
        this.mScrollEventThrottleMs = dynamicToInt(dynamic, CameraPositionSearchWaitTime.DEFAULT);
    }

    public void setUpperThreshold(Dynamic dynamic) {
        this.mUpperThresholdPx = dynamicToInt(dynamic, 50);
        this.mUpperThresholdItemCount = 0;
    }

    public void setUpperThresholdItemCount(Dynamic dynamic) {
        this.mUpperThresholdItemCount = dynamicToInt(dynamic, 0);
        this.mUpperThresholdPx = 0;
    }

    public void sendLayoutCompleteEvent(JavaOnlyArray javaOnlyArray) {
        if (!isLayoutCompleteEnable()) {
            return;
        }
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.mUIList.getSign(), "layoutcomplete");
        lynxDetailEvent.addDetail("timestamp", Long.valueOf(new Date().getTime()));
        lynxDetailEvent.addDetail("cells", javaOnlyArray);
        this.mEventEmitter.sendCustomEvent(lynxDetailEvent);
    }

    public void setEvents(Map<String, EventsListener> map) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        this.mEventEnableBitMask = 0;
        if (map == null) {
            return;
        }
        if (map.containsKey("scroll")) {
            i = this.mEventEnableBitMask | 1;
        } else {
            i = this.mEventEnableBitMask;
        }
        this.mEventEnableBitMask = i;
        if (map.containsKey("scrolltoupper")) {
            i2 = this.mEventEnableBitMask | 2;
        } else {
            i2 = this.mEventEnableBitMask;
        }
        this.mEventEnableBitMask = i2;
        if (map.containsKey("scrolltolower")) {
            i3 = this.mEventEnableBitMask | 4;
        } else {
            i3 = this.mEventEnableBitMask;
        }
        this.mEventEnableBitMask = i3;
        if (map.containsKey("scrollstatechange")) {
            i4 = this.mEventEnableBitMask | 8;
        } else {
            i4 = this.mEventEnableBitMask;
        }
        this.mEventEnableBitMask = i4;
        if (map.containsKey("layoutcomplete")) {
            i5 = this.mEventEnableBitMask | 16;
        } else {
            i5 = this.mEventEnableBitMask;
        }
        this.mEventEnableBitMask = i5;
    }

    public static boolean dynamicToBoolean(Dynamic dynamic, boolean z) {
        if (dynamic == null) {
            return z;
        }
        ReadableType type = dynamic.getType();
        if (type == ReadableType.String) {
            return Boolean.parseBoolean(dynamic.asString());
        }
        if (type != ReadableType.Int && type != ReadableType.Number && type != ReadableType.Long) {
            if (type != ReadableType.Boolean) {
                return z;
            }
            return dynamic.asBoolean();
        }
        if (dynamic.asInt() != 0) {
            return true;
        }
        return false;
    }

    public static int dynamicToInt(Dynamic dynamic, int i) throws NumberFormatException {
        ReadableType type = dynamic.getType();
        if (type == ReadableType.String) {
            try {
                i = Integer.parseInt(dynamic.asString());
                return i;
            } catch (NumberFormatException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else if (type == ReadableType.Int || type == ReadableType.Number || type == ReadableType.Long) {
            return dynamic.asInt();
        }
        return i;
    }

    public static String dynamicToString(Dynamic dynamic, String str) {
        if (dynamic == null) {
            return str;
        }
        ReadableType type = dynamic.getType();
        if (type == ReadableType.String) {
            return dynamic.asString();
        }
        if (type != ReadableType.Int && type != ReadableType.Number && type != ReadableType.Long) {
            return str;
        }
        return String.valueOf(dynamic.asLong());
    }

    private void sendScrollStateChangeEvent(int i, String str) {
        JavaOnlyArray visibleCellsInfo;
        if ((this.mEventEnableBitMask & 8) == 0) {
            return;
        }
        LynxListEvent lynxListEventCreateListEvent = LynxListEvent.createListEvent(this.mUIList.getSign(), str);
        if (this.mNeedsVisibleCells) {
            visibleCellsInfo = getVisibleCellsInfo();
        } else {
            visibleCellsInfo = null;
        }
        lynxListEventCreateListEvent.setListScrollStateChangeParams(i, visibleCellsInfo);
        this.mEventEmitter.sendCustomEvent(lynxListEventCreateListEvent);
    }

    public void onScrollBy(int i, int i2) {
        if (!this.mHasBorderWhenDragging && i2 == 0) {
            if (i > 0) {
                if (this.mUIList.getUpperLowerSwitch() && (this.mLowerThresholdItemCount != 0 || this.mLowerThresholdPx != 0)) {
                    return;
                }
                int i3 = this.mScrollTop;
                sendScrollEvent("scrolltolower", 4, i3, i3, 0, 0);
                this.mHasBorderWhenDragging = true;
                return;
            }
            if (i < 0) {
                this.mScrollTop = 0;
                if (this.mUIList.getUpperLowerSwitch() && (this.mUpperThresholdItemCount != 0 || this.mUpperThresholdPx != 0)) {
                    return;
                }
                int i4 = this.mScrollTop;
                sendScrollEvent("scrolltoupper", 2, i4, i4, 0, 0);
                this.mHasBorderWhenDragging = true;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        this.mUIList.recognizeGesturere();
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    sendScrollStateChangeEvent(3, "scrollstatechange");
                    if (this.mUIList.isEnableScrollMonitor()) {
                        this.mUIList.getLynxContext().getLynxViewClient().onFling(new LynxViewClient.ScrollInfo(recyclerView, this.mUIList.getTagName(), this.mUIList.getScrollMonitorTag()));
                    }
                    this.mUIList.notifyScrollStateChanged(2);
                    return;
                }
                return;
            }
            this.mUIList.getLynxContext().getFluencyTraceHelper().start(this.mUIList.getSign(), "scroll", this.mUIList.getScrollMonitorTag());
            this.mHasBorderWhenDragging = false;
            sendScrollStateChangeEvent(2, "scrollstatechange");
            if (this.mUIList.isEnableScrollMonitor()) {
                this.mUIList.getLynxContext().getLynxViewClient().onScrollStart(new LynxViewClient.ScrollInfo(recyclerView, this.mUIList.getTagName(), this.mUIList.getScrollMonitorTag()));
            }
            this.mUIList.notifyScrollStateChanged(1);
            return;
        }
        this.mUIList.getLynxContext().getFluencyTraceHelper().stop(this.mUIList.getSign());
        sendScrollStateChangeEvent(1, "scrollstatechange");
        if (this.mUIList.isEnableScrollMonitor()) {
            this.mUIList.getLynxContext().getLynxViewClient().onScrollStop(new LynxViewClient.ScrollInfo(recyclerView, this.mUIList.getTagName(), this.mUIList.getScrollMonitorTag()));
        }
        if (this.mUIList.mEnableGapItemDecoration) {
            recyclerView.invalidateItemDecorations();
        }
        this.mUIList.notifyScrollStateChanged(0);
    }

    public ListEventManager(EventEmitter eventEmitter, RecyclerView recyclerView, UIList uIList) {
        this.mEventEmitter = eventEmitter;
        this.mRecyclerView = recyclerView;
        recyclerView.addOnScrollListener(this);
        this.mUIList = uIList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        if (i == 0 && i2 == 0) {
            return;
        }
        if (this.mUIList.isVertical()) {
            i3 = i2;
        } else {
            i3 = i;
        }
        boolean z4 = true;
        if (1 == this.mRecyclerView.getLayoutDirection()) {
            i3 = -i3;
        }
        this.mScrollTop += i3;
        if (System.currentTimeMillis() - this.mLastScrollEventTime > this.mScrollEventThrottleMs) {
            int i4 = this.mScrollTop;
            sendScrollEvent("scroll", 1, i4, i4, i, i2);
            this.mLastScrollEventTime = System.currentTimeMillis();
        }
        int iUpdateBorderStatus = updateBorderStatus();
        if (isUpper(iUpdateBorderStatus) && !isUpper(this.mLastBorderStatus)) {
            z = true;
        } else {
            z = false;
        }
        if (isReadyUpper(iUpdateBorderStatus) && !isReadyUpper(this.mLastBorderStatus)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (isLower(iUpdateBorderStatus) && !isLower(this.mLastBorderStatus)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!isReadyLower(iUpdateBorderStatus) || isReadyLower(this.mLastBorderStatus)) {
            z4 = false;
        }
        if (i3 < 0) {
            if (z || z2) {
                int i5 = this.mScrollTop;
                sendScrollEvent("scrolltoupper", 2, i5, i5, 0, 0);
            }
        } else if (i3 > 0 && (z3 || z4)) {
            int i6 = this.mScrollTop;
            sendScrollEvent("scrolltolower", 4, i6, i6, 0, 0);
        }
        this.mLastBorderStatus = iUpdateBorderStatus;
    }

    public void sendScrollEvent(String str, int i, int i2, int i3, int i4, int i5) {
        JavaOnlyArray visibleCellsInfo;
        if ((i & this.mEventEnableBitMask) != 0) {
            LynxListEvent lynxListEventCreateListEvent = LynxListEvent.createListEvent(this.mUIList.getSign(), str);
            if (this.mNeedsVisibleCells) {
                visibleCellsInfo = getVisibleCellsInfo();
            } else {
                visibleCellsInfo = null;
            }
            lynxListEventCreateListEvent.setScrollParams(i2, i3, i4, i5, visibleCellsInfo);
            this.mEventEmitter.sendCustomEvent(lynxListEventCreateListEvent);
        }
    }
}
