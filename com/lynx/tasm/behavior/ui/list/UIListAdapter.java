package com.lynx.tasm.behavior.ui.list;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.list.ListLayoutManager;
import com.lynx.tasm.behavior.ui.list.ListViewHolder;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.lynx.tasm.utils.PixelUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes46.dex */
public class UIListAdapter extends RecyclerView.Adapter<ListViewHolder> {
    public boolean isAsync;
    public HashMap<String, Integer> itemKeyMap;
    public boolean mAppearNotificationEnable;
    public int mBaseOperationId;
    public JavaOnlyArray mComponentEstimatedHeight;
    public JavaOnlyArray mComponentEstimatedHeightPx;
    public boolean mComponentInitMeasure;
    public final AppearEventCourier mCourier;
    public boolean mDiffResultConsumed;
    public boolean mDisAppearNotificationEnable;
    public JavaOnlyArray mFiberFullSpans;
    public JavaOnlyArray mFiberStickyBottomItems;
    public JavaOnlyArray mFiberStickyTopItems;
    public JavaOnlyArray mFullSpans;
    public JavaOnlyArray mItemKeys;
    public final UIList mList;
    public boolean mNewArch;
    public boolean mReuseNotificationEnable;
    public JavaOnlyArray mStickyBottomItems;
    public JavaOnlyArray mStickyTopItems;
    public JavaOnlyArray mViewNames;
    public boolean shouldInitCache;
    public final Runnable mDispatchOpRunnable = new Runnable() { // from class: com.lynx.tasm.behavior.ui.list.UIListAdapter.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            try {
                UIListAdapter.this.mOperationDispatcher.dispatch();
            } catch (IllegalStateException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("operationDispatcher.dispatch() leads to the IllegalStateException : ");
                sb.append(e.getMessage());
                LLog.e("UIList", StringBuilderCache.release(sb));
            }
        }
    };
    public final Runnable mNotifyDataSetChangedRunnable = new Runnable() { // from class: com.lynx.tasm.behavior.ui.list.UIListAdapter.2
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            try {
                UIListAdapter.this.notifyDataSetChanged();
            } catch (IllegalStateException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyDataSetChanged leads to the IllegalStateException : ");
                sb.append(e.getMessage());
                LLog.e("UIList", StringBuilderCache.release(sb));
            }
        }
    };
    public ArrayList<HashMap<Integer, Integer>> mItemHeightInfo = new ArrayList<>();
    public HashMap<String, Integer> mAsyncItemSizeCache = new HashMap<>();
    public final HashMap<String, Integer> mTypesToInt = new HashMap<>();
    public final HashMap<Long, ListViewHolder> mLayoutMap = new HashMap<>();
    public final OperationDispatcher mOperationDispatcher = new OperationDispatcher();

    public final JavaOnlyArray getFullSpans() {
        return this.mFullSpans;
    }

    public final boolean getNewArch() {
        return this.mNewArch;
    }

    public boolean getReuseNotificationEnabled() {
        return this.mReuseNotificationEnable;
    }

    public final JavaOnlyArray getStickyBottomItems() {
        return this.mStickyBottomItems;
    }

    public final JavaOnlyArray getStickyTopItems() {
        return this.mStickyTopItems;
    }

    private void cleanAsyncItemSizeCache() {
        this.mAsyncItemSizeCache.clear();
    }

    public final class OperationDispatcher {
        public ReadableArray mInsertions;
        public ReadableArray mMoveFrom;
        public ReadableArray mMoveTo;
        public ReadableArray mRemovals;
        public ReadableArray mUpdateFrom;
        public ReadableArray mUpdateTo;

        public void transformExtraData() {
            transformFullSpans();
            transformStickTopItems();
            transformStickBottomItems();
        }

        private void transformFullSpans() {
            UIListAdapter.this.mFullSpans.clear();
            for (int i = 0; i < UIListAdapter.this.mFiberFullSpans.size(); i++) {
                if (UIListAdapter.this.mFiberFullSpans.getBoolean(i)) {
                    UIListAdapter.this.mFullSpans.add(Integer.valueOf(i));
                }
            }
        }

        private void transformStickBottomItems() {
            UIListAdapter.this.mStickyBottomItems.clear();
            for (int i = 0; i < UIListAdapter.this.mFiberStickyBottomItems.size(); i++) {
                if (UIListAdapter.this.mFiberStickyBottomItems.getBoolean(i)) {
                    UIListAdapter.this.mStickyBottomItems.add(Integer.valueOf(i));
                }
            }
        }

        private void transformStickTopItems() {
            UIListAdapter.this.mStickyTopItems.clear();
            for (int i = 0; i < UIListAdapter.this.mFiberStickyTopItems.size(); i++) {
                if (UIListAdapter.this.mFiberStickyTopItems.getBoolean(i)) {
                    UIListAdapter.this.mStickyTopItems.add(Integer.valueOf(i));
                }
            }
        }

        public void dispatch() {
            if (this.mUpdateFrom != null) {
                for (int i = 0; i < this.mUpdateFrom.size(); i++) {
                    UIListAdapter.this.notifyItemChanged(this.mUpdateFrom.getInt(i), Integer.valueOf(this.mUpdateTo.getInt(i)));
                }
            }
            if (this.mMoveFrom != null) {
                for (int i2 = 0; i2 < this.mMoveFrom.size(); i2++) {
                    UIListAdapter.this.notifyItemMoved(this.mMoveFrom.getInt(i2), this.mMoveTo.getInt(i2));
                }
            }
            ReadableArray readableArray = this.mRemovals;
            if (readableArray != null) {
                for (int size = readableArray.size() - 1; size >= 0; size--) {
                    UIListAdapter.this.notifyItemRemoved(this.mRemovals.getInt(size));
                }
            }
            if (this.mInsertions != null) {
                for (int i3 = 0; i3 < this.mInsertions.size(); i3++) {
                    UIListAdapter.this.notifyItemInserted(this.mInsertions.getInt(i3));
                }
            }
        }

        public OperationDispatcher() {
        }

        private boolean isNotEmpty(ReadableArray readableArray) {
            if (readableArray != null && readableArray.size() > 0) {
                return true;
            }
            return false;
        }

        public void update(ReadableMap readableMap) {
            this.mInsertions = readableMap.getArray("insertions");
            this.mRemovals = readableMap.getArray("removals");
            this.mUpdateFrom = readableMap.getArray("updateFrom");
            this.mUpdateTo = readableMap.getArray("updateTo");
            this.mMoveFrom = readableMap.getArray("moveFrom");
            this.mMoveTo = readableMap.getArray("moveTo");
            if (isNotEmpty(this.mInsertions) || isNotEmpty(this.mRemovals) || isNotEmpty(this.mUpdateFrom) || isNotEmpty(this.mUpdateTo) || isNotEmpty(this.mMoveFrom) || isNotEmpty(this.mMoveTo)) {
                UIListAdapter.this.mDiffResultConsumed = false;
            }
        }

        public void flushNODiffActions(ReadableArray readableArray, ReadableArray readableArray2, ReadableArray readableArray3) {
            if (readableArray != null) {
                for (int size = readableArray.size() - 1; size >= 0; size--) {
                    int i = readableArray.getInt(size);
                    if (i >= 0) {
                        UIListAdapter.this.notifyItemRemoved(i);
                    }
                }
            }
            if (readableArray2 != null) {
                for (int i2 = 0; i2 < readableArray2.size(); i2++) {
                    ReadableMap map = readableArray2.getMap(i2);
                    if (map != null) {
                        UIListAdapter.this.notifyItemInserted(map.getInt("position"));
                    }
                }
            }
            if (readableArray3 != null) {
                for (int i3 = 0; i3 < readableArray3.size(); i3++) {
                    ReadableMap map2 = readableArray3.getMap(i3);
                    if (map2 != null) {
                        int i4 = map2.getInt("from");
                        int i5 = map2.getInt("to");
                        if (map2.getBoolean("flush", false)) {
                            UIListAdapter.this.notifyItemChanged(i4, Integer.valueOf(i5));
                        }
                    }
                }
            }
        }

        public void dispatchUpdateActions(ReadableArray readableArray, ReadableArray readableArray2, ReadableArray readableArray3) {
            if (readableArray != null) {
                for (int size = readableArray.size() - 1; size >= 0; size--) {
                    int i = readableArray.getInt(size);
                    if (i >= 0) {
                        UIListAdapter.this.mItemKeys.remove(i);
                        UIListAdapter.this.mViewNames.remove(i);
                        UIListAdapter.this.mComponentEstimatedHeightPx.remove(i);
                        UIListAdapter.this.mFiberFullSpans.remove(i);
                        UIListAdapter.this.mFiberStickyTopItems.remove(i);
                        UIListAdapter.this.mFiberStickyBottomItems.remove(i);
                    }
                }
            }
            int i2 = -1;
            boolean z = false;
            if (readableArray2 != null) {
                int i3 = 0;
                while (i3 < readableArray2.size()) {
                    ReadableMap map = readableArray2.getMap(i3);
                    if (map != null) {
                        int i4 = map.getInt("position");
                        String string = map.getString("item-key");
                        String string2 = map.getString("type");
                        boolean z2 = map.getBoolean("full-span", false);
                        boolean z3 = map.getBoolean("sticky-top", false);
                        boolean z4 = map.getBoolean("sticky-bottom", false);
                        int i5 = map.getInt("estimated-height-px", i2);
                        UIListAdapter.this.mItemKeys.add(i4, string);
                        UIListAdapter.this.mViewNames.add(i4, string2);
                        if (!UIListAdapter.this.mTypesToInt.containsKey(string2)) {
                            HashMap<String, Integer> map2 = UIListAdapter.this.mTypesToInt;
                            map2.put(string2, Integer.valueOf(map2.size()));
                        }
                        UIListAdapter.this.mFiberFullSpans.add(i4, Boolean.valueOf(z2));
                        UIListAdapter.this.mFiberStickyTopItems.add(i4, Boolean.valueOf(z3));
                        UIListAdapter.this.mFiberStickyBottomItems.add(i4, Boolean.valueOf(z4));
                        UIListAdapter.this.mComponentEstimatedHeightPx.add(i4, Integer.valueOf(i5));
                    }
                    i3++;
                    i2 = -1;
                }
            }
            if (readableArray3 != null) {
                int i6 = 0;
                while (i6 < readableArray3.size()) {
                    ReadableMap map3 = readableArray3.getMap(i6);
                    if (map3 != null) {
                        int i7 = map3.getInt("from");
                        map3.getInt("to");
                        String string3 = map3.getString("item-key");
                        String string4 = map3.getString("type");
                        boolean z5 = map3.getBoolean("full-span", z);
                        boolean z6 = map3.getBoolean("sticky-top", z);
                        boolean z7 = map3.getBoolean("sticky-bottom", z);
                        int i8 = map3.getInt("estimated-height-px", -1);
                        UIListAdapter.this.mItemKeys.set(i7, string3);
                        UIListAdapter.this.mViewNames.set(i7, string4);
                        if (!UIListAdapter.this.mTypesToInt.containsKey(string4)) {
                            HashMap<String, Integer> map4 = UIListAdapter.this.mTypesToInt;
                            map4.put(string4, Integer.valueOf(map4.size()));
                        }
                        UIListAdapter.this.mFiberFullSpans.set(i7, Boolean.valueOf(z5));
                        UIListAdapter.this.mFiberStickyTopItems.set(i7, Boolean.valueOf(z6));
                        UIListAdapter.this.mFiberStickyBottomItems.set(i7, Boolean.valueOf(z7));
                        UIListAdapter.this.mComponentEstimatedHeightPx.set(i7, Integer.valueOf(i8));
                    }
                    i6++;
                    z = false;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        JavaOnlyArray javaOnlyArray = this.mViewNames;
        if (javaOnlyArray != null) {
            return javaOnlyArray.size();
        }
        return 0;
    }

    private void dispatchOperationSafely() {
        if (shouldPostWhenComputingLayout()) {
            UIThreadUtils.runOnUiThread(this.mDispatchOpRunnable);
        } else {
            this.mDispatchOpRunnable.run();
        }
    }

    private void notifyDataSetChangeSafely() {
        if (shouldPostWhenComputingLayout()) {
            UIThreadUtils.runOnUiThread(this.mNotifyDataSetChangedRunnable);
        } else {
            this.mNotifyDataSetChangedRunnable.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean shouldPostWhenComputingLayout() {
        UIList uIList;
        if (this.mNewArch && (uIList = this.mList) != null && uIList.getView() != 0 && ((RecyclerView) this.mList.getView()).isComputingLayout()) {
            return true;
        }
        return false;
    }

    public long generateOperationId() {
        long sign = this.mList.getSign() << 32;
        int i = this.mBaseOperationId;
        this.mBaseOperationId = i + 1;
        return sign + i;
    }

    public void initItemHeightData() {
        this.mItemHeightInfo.clear();
        for (int i = 0; i < this.mList.mColumnCount; i++) {
            this.mItemHeightInfo.add(new HashMap<>());
        }
    }

    private void generateTypesToIntMap() {
        for (int i = 0; i < this.mViewNames.size(); i++) {
            String string = this.mViewNames.getString(i);
            if (!this.mTypesToInt.containsKey(string)) {
                HashMap<String, Integer> map = this.mTypesToInt;
                map.put(string, Integer.valueOf(map.size()));
            }
        }
    }

    private void initPlatformData() {
        if (this.mItemKeys == null) {
            this.mItemKeys = new JavaOnlyArray();
        }
        if (this.mViewNames == null) {
            this.mViewNames = new JavaOnlyArray();
        }
        if (this.mFullSpans == null) {
            this.mFullSpans = new JavaOnlyArray();
        }
        if (this.mFiberFullSpans == null) {
            this.mFiberFullSpans = new JavaOnlyArray();
        }
        if (this.mFiberStickyTopItems == null) {
            this.mFiberStickyTopItems = new JavaOnlyArray();
        }
        if (this.mStickyTopItems == null) {
            this.mStickyTopItems = new JavaOnlyArray();
        }
        if (this.mFiberStickyBottomItems == null) {
            this.mFiberStickyBottomItems = new JavaOnlyArray();
        }
        if (this.mStickyBottomItems == null) {
            this.mStickyBottomItems = new JavaOnlyArray();
        }
        if (this.mComponentEstimatedHeightPx == null) {
            this.mComponentEstimatedHeightPx = new JavaOnlyArray();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getScrollY() {
        int iIntValue;
        int iIntValue2;
        RecyclerView.ViewHolder childViewHolder;
        int i;
        int iIntValue3;
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) this.mList.getView()).getLayoutManager();
        if (this.mItemHeightInfo.isEmpty()) {
            return 0;
        }
        if (layoutManager instanceof ListLayoutManager.ListLinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition != null) {
                i = -((int) viewFindViewByPosition.getY());
            } else {
                i = 0;
            }
            HashMap<Integer, Integer> map = this.mItemHeightInfo.get(0);
            for (int i2 = 0; i2 < iFindFirstVisibleItemPosition; i2++) {
                if (map.get(Integer.valueOf(i2)) == null) {
                    iIntValue3 = 0;
                } else {
                    iIntValue3 = map.get(Integer.valueOf(i2)).intValue();
                }
                i += iIntValue3;
            }
            return i;
        }
        if (layoutManager instanceof ListLayoutManager.ListGridLayoutManager) {
            try {
                ListLayoutManager.ListGridLayoutManager listGridLayoutManager = (ListLayoutManager.ListGridLayoutManager) layoutManager;
                int iMax = 0;
                for (int i3 = 0; i3 < this.mItemHeightInfo.size(); i3++) {
                    View childAt = listGridLayoutManager.getChildAt(i3);
                    if (childAt != null) {
                        int position = listGridLayoutManager.getPosition(childAt);
                        int i4 = -((int) childAt.getY());
                        HashMap<Integer, Integer> map2 = this.mItemHeightInfo.get(i3);
                        for (int i5 = 0; i5 < position; i5++) {
                            if (map2.get(Integer.valueOf(i5)) != null) {
                                iIntValue = map2.get(Integer.valueOf(i5)).intValue();
                            } else {
                                iIntValue = 0;
                            }
                            i4 += iIntValue;
                        }
                        iMax = Math.max(iMax, i4);
                    }
                }
                return iMax;
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return 0;
            }
        }
        int i6 = this.mList.mColumnCount;
        int[] iArr = new int[i6];
        View[] viewArr = new View[i6];
        ((StaggeredGridLayoutManager) layoutManager).findFirstVisibleItemPositions(iArr);
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = 0;
            while (true) {
                if (i8 >= ((ViewGroup) this.mList.getView()).getChildCount()) {
                    break;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) this.mList.getView(), i8);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (childViewHolder = ((RecyclerView) this.mList.getView()).getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && iArr[i7] == childViewHolder.getAdapterPosition()) {
                    viewArr[i7] = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    break;
                }
                i8++;
            }
        }
        int iMax2 = 0;
        for (int i9 = 0; i9 < i6 && i9 < this.mItemHeightInfo.size(); i9++) {
            View view = viewArr[i9];
            if (view != null) {
                int i10 = -((int) view.getY());
                HashMap<Integer, Integer> map3 = this.mItemHeightInfo.get(i9);
                for (int i11 = 0; i11 < iArr[i9]; i11++) {
                    if (map3.get(Integer.valueOf(i11)) == null) {
                        iIntValue2 = 0;
                    } else {
                        iIntValue2 = map3.get(Integer.valueOf(i11)).intValue();
                    }
                    i10 += iIntValue2;
                }
                iMax2 = Math.max(iMax2, i10);
            }
        }
        return iMax2;
    }

    public void setInternalCellAppearNotification(boolean z) {
        this.mAppearNotificationEnable = z;
    }

    public void setInternalCellDisappearNotification(boolean z) {
        this.mDisAppearNotificationEnable = z;
    }

    public void setInternalCellPrepareForReuseNotification(boolean z) {
        this.mReuseNotificationEnable = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        if (hasStableIds()) {
            return i;
        }
        return -1L;
    }

    public boolean isFullSpan(int i) {
        return this.mFullSpans.contains(Integer.valueOf(i));
    }

    public boolean isStickyBottomItem(int i) {
        return this.mStickyBottomItems.contains(Integer.valueOf(i));
    }

    public boolean isStickyTopItem(int i) {
        return this.mStickyTopItems.contains(Integer.valueOf(i));
    }

    private void bindMeasureListener(ListViewHolder listViewHolder) {
        ListViewHolder.WrapView wrapView;
        if (listViewHolder != null && (wrapView = listViewHolder.mRootView) != null && wrapView.getMeasureListener() == null) {
            listViewHolder.mRootView.setMeasureListener(new ListViewHolder.MeasureListener() { // from class: com.lynx.tasm.behavior.ui.list.UIListAdapter.3
                @Override // com.lynx.tasm.behavior.ui.list.ListViewHolder.MeasureListener
                public void onMeasureCompleted(String str, int i, int i2) {
                    HashMap<String, Integer> map;
                    if (!TextUtils.isEmpty(str) && (map = UIListAdapter.this.itemKeyMap) != null && map.containsKey(str)) {
                        for (int i3 = 0; i3 < UIListAdapter.this.mItemHeightInfo.size(); i3++) {
                            int iIntValue = UIListAdapter.this.itemKeyMap.get(str).intValue();
                            if (UIListAdapter.this.mItemHeightInfo.get(i3) != null && UIListAdapter.this.mItemHeightInfo.get(i3).containsKey(Integer.valueOf(iIntValue))) {
                                UIListAdapter.this.mItemHeightInfo.get(i3).put(Integer.valueOf(iIntValue), Integer.valueOf(i2));
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        Integer num = this.mTypesToInt.get(this.mViewNames.getString(i));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public int getNextStickySectionHeaderForPosition(int i) {
        if (this.mStickyTopItems != null) {
            for (int i2 = 0; i2 < this.mStickyTopItems.size(); i2++) {
                int i3 = this.mStickyTopItems.getInt(i2);
                if (i3 >= i) {
                    return i3;
                }
            }
            return -1;
        }
        return -1;
    }

    public boolean isComponentUsedByBuffer(UIComponent uIComponent) {
        ListPreloadCache listPreloadCache = this.mList.mPreloadCache;
        if (listPreloadCache != null && listPreloadCache.contains(uIComponent.getItemKey())) {
            return true;
        }
        return false;
    }

    public int getSectionFooterForPosition(int i) {
        for (int i2 = 0; i2 < this.mFullSpans.size(); i2++) {
            Integer num = (Integer) this.mFullSpans.get(i2);
            if (num.intValue() >= i) {
                return num.intValue();
            }
        }
        return -1;
    }

    public int getSectionHeaderForPosition(int i) {
        for (int size = this.mFullSpans.size() - 1; size >= 0; size--) {
            Integer num = (Integer) this.mFullSpans.get(size);
            if (num.intValue() <= i) {
                return num.intValue();
            }
        }
        return -1;
    }

    public int getStickySectionFooterForPosition(int i) {
        for (int i2 = 0; i2 < this.mFullSpans.size(); i2++) {
            Integer num = (Integer) this.mFullSpans.get(i2);
            if (num.intValue() >= i && isStickyBottomItem(num.intValue())) {
                return num.intValue();
            }
        }
        return -1;
    }

    public int getStickySectionHeaderForPosition(int i) {
        for (int size = this.mFullSpans.size() - 1; size >= 0; size--) {
            Integer num = (Integer) this.mFullSpans.get(size);
            if (num.intValue() <= i && isStickyTopItem(num.intValue())) {
                return num.intValue();
            }
        }
        return -1;
    }

    public boolean isComponentUsedByViewHolder(UIComponent uIComponent) {
        RecyclerView recyclerView;
        UIComponent uIComponent2;
        UIList uIList = this.mList;
        if (uIList != null && (recyclerView = uIList.getRecyclerView()) != null) {
            for (int i = 0; i < recyclerView.getChildCount(); i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ListViewHolder.WrapView) && (uIComponent2 = ((ListViewHolder.WrapView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getUIComponent()) != null && uIComponent2.getItemKey() != null && uIComponent2.getItemKey().equals(uIComponent.getItemKey())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(ListViewHolder listViewHolder) {
        boolean zContains;
        this.mCourier.onListNodeDetached(listViewHolder);
        if (this.mNewArch) {
            if (listViewHolder.getUIComponent() != null && this.mDisAppearNotificationEnable) {
                JavaOnlyArray javaOnlyArray = this.mItemKeys;
                if (javaOnlyArray == null) {
                    zContains = false;
                } else {
                    zContains = javaOnlyArray.contains(listViewHolder.getUIComponent().getItemKey());
                }
                listViewHolder.getUIComponent().onListCellDisAppear(listViewHolder.getUIComponent().getItemKey(), this.mList, zContains);
            }
            if (!this.isAsync) {
                recycleHolderComponent(listViewHolder);
            }
        }
    }

    public void recycleHolderComponent(UIComponent uIComponent) {
        if (uIComponent != null) {
            if (this.mList.mPreloadCache != null && (isComponentUsedByViewHolder(uIComponent) || isComponentUsedByBuffer(uIComponent))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recycleHolderComponent the component is used. itemKey :");
                sb.append(uIComponent.getItemKey());
                LLog.i("UIList", StringBuilderCache.release(sb));
                return;
            }
            if (this.isAsync) {
                this.mList.recycleChildAsync(uIComponent);
            } else {
                this.mList.recycleChild(uIComponent);
            }
        }
    }

    public void updateListActionInfo(ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        this.mNewArch = true;
        ReadableArray array = readableMap.getArray("updateAction");
        ReadableArray array2 = readableMap.getArray("insertAction");
        ReadableArray array3 = readableMap.getArray("removeAction");
        if (array == null && array2 == null && array3 == null) {
            return;
        }
        initPlatformData();
        this.mOperationDispatcher.dispatchUpdateActions(array3, array2, array);
        this.mOperationDispatcher.transformExtraData();
        if (readableMap.getBoolean("reloadAll", false)) {
            notifyDataSetChangeSafely();
        } else {
            this.mOperationDispatcher.flushNODiffActions(array3, array2, array);
        }
    }

    public void recycleHolderComponent(ListViewHolder listViewHolder) {
        UIComponent uIComponent = listViewHolder.getUIComponent();
        if (uIComponent != null) {
            listViewHolder.removeUIComponent();
            if (this.mList.mPreloadCache != null && (isComponentUsedByViewHolder(uIComponent) || isComponentUsedByBuffer(uIComponent))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("when recycling the child asynchronously,if the view of the component is used, you cannot recycle the component. the itemKey is :");
                sb.append(uIComponent.getItemKey());
                sb.append(" position:");
                sb.append(listViewHolder.getAdapterPosition());
                LLog.i("UIList", StringBuilderCache.release(sb));
                return;
            }
            if (this.isAsync) {
                this.mList.recycleChildAsync(uIComponent);
                listViewHolder.mRootView.mLayoutStatus = 0;
            } else {
                this.mList.recycleChild(uIComponent);
            }
        }
    }

    public void updateItemSizeCacheIfNeeded(UIComponent uIComponent) {
        int width;
        if (this.mList.mEnableSizeCache && uIComponent != null) {
            String itemKey = uIComponent.getItemKey();
            if (!TextUtils.isEmpty(itemKey)) {
                if (this.mList.isVertical()) {
                    width = uIComponent.getHeight();
                } else {
                    width = uIComponent.getWidth();
                }
                if (UIList.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateItemSizeCacheIfNeeded: itemKey = ");
                    sb.append(itemKey);
                    sb.append(", itemSize = ");
                    sb.append(width);
                    LLog.i("UIList", StringBuilderCache.release(sb));
                }
                this.mAsyncItemSizeCache.put(uIComponent.getItemKey(), Integer.valueOf(width));
            }
        }
    }

    public void onLayoutFinish(long j) {
        ListViewHolder listViewHolderRemove;
        boolean z;
        boolean z2;
        if (UIList.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Adapter onLayoutFinish ");
            sb.append(EnvExperiment.INTERVAL_MASK & j);
            LLog.i("UIList", StringBuilderCache.release(sb));
        }
        if (this.isAsync || (listViewHolderRemove = this.mLayoutMap.remove(Long.valueOf(j))) == null) {
            return;
        }
        UIComponent uIComponent = listViewHolderRemove.getUIComponent();
        if (uIComponent != null) {
            uIComponent.setTop(0);
            uIComponent.setLeft(0);
            uIComponent.requestLayout();
            if (uIComponent.getWidth() != listViewHolderRemove.itemView.getWidth()) {
                z = true;
            } else {
                z = false;
            }
            if (uIComponent.getHeight() != listViewHolderRemove.itemView.getHeight()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z || z2) {
                listViewHolderRemove.itemView.requestLayout();
            }
            if (UIList.DEBUG) {
                LLog.i("UIList", String.format("UIComponent layout finish, position %d (w %d, h %d)", Integer.valueOf(listViewHolderRemove.getAdapterPosition()), Integer.valueOf(uIComponent.getWidth()), Integer.valueOf(uIComponent.getHeight())));
            }
            UIList uIList = this.mList;
            if (uIList.mEnableSizeCache && uIList.isPartOnLayoutThreadStrategy()) {
                updateItemSizeCacheIfNeeded(uIComponent);
            }
        }
        listViewHolderRemove.mRootView.mLayoutStatus = 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(ListViewHolder listViewHolder) {
        if (listViewHolder.getUIComponent() == null && (!this.isAsync || !this.mLayoutMap.containsValue(listViewHolder))) {
            if (this.mNewArch) {
                bindViewHolderOnNewArch(listViewHolder, listViewHolder.getAdapterPosition());
            } else {
                onBindViewHolder(listViewHolder, listViewHolder.getAdapterPosition());
            }
        }
        if (!this.isAsync) {
            this.mCourier.onListNodeAttached(listViewHolder);
        }
        if (this.mNewArch && listViewHolder.getUIComponent() != null && this.mAppearNotificationEnable) {
            listViewHolder.getUIComponent().onListCellAppear(listViewHolder.getUIComponent().getItemKey(), this.mList);
        }
        int adapterPosition = listViewHolder.getAdapterPosition();
        int itemCount = (getItemCount() - listViewHolder.getAdapterPosition()) - 1;
        if (itemCount == 0 || (itemCount < this.mList.mColumnCount && getSectionFooterForPosition(adapterPosition) == -1)) {
            listViewHolder.mRootView.mMainAxisGap = 0;
        } else {
            listViewHolder.mRootView.mMainAxisGap = this.mList.getMainAxisGap();
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) listViewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(isFullSpan(adapterPosition));
        }
        saveItemHeightInfo(listViewHolder, adapterPosition);
    }

    public void updateChildrenInfo(JavaOnlyMap javaOnlyMap) {
        boolean z;
        JavaOnlyArray javaOnlyArray = this.mViewNames;
        if (javaOnlyArray != null && this.mFullSpans != null && javaOnlyArray.size() == this.mFullSpans.size()) {
            z = true;
        } else {
            z = false;
        }
        if (javaOnlyMap != null && !javaOnlyMap.isEmpty()) {
            ReadableArray array = javaOnlyMap.getArray("itemkeys");
            if (array instanceof JavaOnlyArray) {
                this.mItemKeys = (JavaOnlyArray) array;
            }
            this.itemKeyMap = new HashMap<>();
            for (int i = 0; i < this.mItemKeys.size(); i++) {
                this.itemKeyMap.put(this.mItemKeys.getString(i), Integer.valueOf(i));
            }
            ReadableArray array2 = javaOnlyMap.getArray("fullspan");
            if (array2 instanceof JavaOnlyArray) {
                this.mFullSpans = (JavaOnlyArray) array2;
            }
            ReadableArray array3 = javaOnlyMap.getArray("viewTypes");
            if (array3 instanceof JavaOnlyArray) {
                this.mViewNames = (JavaOnlyArray) array3;
            }
            ReadableArray array4 = javaOnlyMap.getArray("stickyTop");
            if (array4 instanceof JavaOnlyArray) {
                this.mStickyTopItems = (JavaOnlyArray) array4;
            }
            ReadableArray array5 = javaOnlyMap.getArray("stickyBottom");
            if (array5 instanceof JavaOnlyArray) {
                this.mStickyBottomItems = (JavaOnlyArray) array5;
            }
            ReadableArray array6 = javaOnlyMap.getArray("estimatedHeight");
            if (array6 instanceof JavaOnlyArray) {
                this.mComponentEstimatedHeight = (JavaOnlyArray) array6;
            }
            ReadableArray array7 = javaOnlyMap.getArray("estimatedHeightPx");
            if (array7 instanceof JavaOnlyArray) {
                this.mComponentEstimatedHeightPx = (JavaOnlyArray) array7;
            }
            boolean z2 = javaOnlyMap.getBoolean("diffable");
            this.mNewArch = javaOnlyMap.getBoolean("newarch");
            generateTypesToIntMap();
            if (!z && z2 && this.mDiffResultConsumed) {
                ReadableMap map = javaOnlyMap.getMap("diffResult");
                if (map != null && map.size() > 0) {
                    this.shouldInitCache = true;
                }
                this.mOperationDispatcher.update(map);
                dispatchOperationSafely();
                return;
            }
            this.shouldInitCache = true;
            cleanAsyncItemSizeCache();
            notifyDataSetChangeSafely();
        }
    }

    private void setEstimatedSizeInternal(ListViewHolder listViewHolder, int i) {
        if (listViewHolder == null) {
            return;
        }
        if (this.mList.isVertical()) {
            listViewHolder.setEstimatedHeight(i);
        } else {
            listViewHolder.setEstimatedWidth(i);
        }
    }

    public UIListAdapter(UIList uIList, AppearEventCourier appearEventCourier) {
        this.mList = uIList;
        this.mCourier = appearEventCourier;
    }

    private void setComponentEstimatedSizeFromDataSource(ListViewHolder listViewHolder, int i) {
        JavaOnlyArray javaOnlyArray = this.mComponentEstimatedHeightPx;
        if (javaOnlyArray != null && javaOnlyArray.size() > i) {
            setEstimatedSizeInternal(listViewHolder, (int) PixelUtils.dipToPx(this.mComponentEstimatedHeightPx.getInt(i)));
        }
        JavaOnlyArray javaOnlyArray2 = this.mComponentEstimatedHeight;
        if (javaOnlyArray2 != null && javaOnlyArray2.size() > i) {
            setEstimatedSizeInternal(listViewHolder, this.mComponentEstimatedHeight.getInt(i));
        }
    }

    private void bindViewHolderOnNewArchWithExtraInfo(ListViewHolder listViewHolder, int i) {
        UIComponent uIComponent;
        ViewGroup.LayoutParams layoutParams = listViewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(isFullSpan(i));
        }
        UIList uIList = this.mList;
        if (uIList.mEnableSizeCache && uIList.isPartOnLayoutThreadStrategy() && (uIComponent = listViewHolder.getUIComponent()) != null && this.mAsyncItemSizeCache.containsKey(uIComponent.getItemKey())) {
            int iIntValue = this.mAsyncItemSizeCache.get(uIComponent.getItemKey()).intValue();
            if (this.mList.isVertical() && iIntValue != uIComponent.getHeight()) {
                uIComponent.setHeight(iIntValue);
            } else if (!this.mList.isVertical() && iIntValue != uIComponent.getWidth()) {
                uIComponent.setWidth(iIntValue);
            }
        }
        setComponentEstimatedSizeFromDataSource(listViewHolder, i);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ListViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (UIList.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Adapter onCreateViewHolder ");
            sb.append(i);
            LLog.i("UIList", StringBuilderCache.release(sb));
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        ListViewHolder.WrapView wrapView = new ListViewHolder.WrapView(viewGroup.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(wrapView, layoutParams);
        wrapView.setComponentInitMeasure(this.mComponentInitMeasure);
        wrapView.setLayoutDirection(this.mList.getView().getLayoutDirection());
        return new ListViewHolder(wrapView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ListViewHolder listViewHolder, int i) {
        bindMeasureListener(listViewHolder);
        if (UIList.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Adapter onBindViewHolder ");
            sb.append(i);
            LLog.i("UIList", StringBuilderCache.release(sb));
        }
        if (this.mNewArch) {
            bindViewHolderOnNewArch(listViewHolder, i);
            return;
        }
        long jGenerateOperationId = generateOperationId();
        this.mLayoutMap.put(Long.valueOf(jGenerateOperationId), listViewHolder);
        if (listViewHolder.getUIComponent() == null) {
            UIComponent uIComponent = (UIComponent) this.mList.renderChild(i, jGenerateOperationId);
            if (uIComponent != null) {
                listViewHolder.setUIComponent(uIComponent);
                this.mCourier.holderAttached(listViewHolder);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Adapter onBindViewHolder ");
                sb2.append(i);
                sb2.append("child null");
                LLog.i("UIList", StringBuilderCache.release(sb2));
            }
        } else {
            listViewHolder.mRootView.mLayoutStatus = 1;
            this.mList.updateChild(listViewHolder.getUIComponent(), i, jGenerateOperationId);
        }
        JavaOnlyArray javaOnlyArray = this.mComponentEstimatedHeightPx;
        if (javaOnlyArray != null && javaOnlyArray.size() > i) {
            listViewHolder.setEstimatedHeight((int) PixelUtils.dipToPx(this.mComponentEstimatedHeightPx.getInt(i)));
        }
        JavaOnlyArray javaOnlyArray2 = this.mComponentEstimatedHeight;
        if (javaOnlyArray2 != null && javaOnlyArray2.size() > i) {
            listViewHolder.setEstimatedHeight(this.mComponentEstimatedHeight.getInt(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void saveItemHeightInfo(ListViewHolder listViewHolder, int i) {
        int height;
        if (this.mItemHeightInfo.isEmpty()) {
            return;
        }
        int i2 = 0;
        if (listViewHolder.getUIComponent() == null) {
            height = 0;
        } else {
            height = listViewHolder.getUIComponent().getHeight();
        }
        if (((RecyclerView) this.mList.getView()).getLayoutManager() instanceof ListLayoutManager.ListLinearLayoutManager) {
            this.mItemHeightInfo.get(0).put(Integer.valueOf(i), Integer.valueOf(height));
            return;
        }
        if (((RecyclerView) this.mList.getView()).getLayoutManager() instanceof ListLayoutManager.ListStaggeredGridLayoutManager) {
            StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) listViewHolder.itemView.getLayoutParams();
            if (isFullSpan(i)) {
                while (i2 < this.mItemHeightInfo.size()) {
                    this.mItemHeightInfo.get(i2).put(Integer.valueOf(i), Integer.valueOf(height));
                    i2++;
                }
                return;
            } else {
                while (i2 < this.mItemHeightInfo.size()) {
                    if (layoutParams.getSpanIndex() == i2) {
                        this.mItemHeightInfo.get(i2).put(Integer.valueOf(i), Integer.valueOf(height));
                    } else {
                        this.mItemHeightInfo.get(i2).remove(Integer.valueOf(i));
                    }
                    i2++;
                }
                return;
            }
        }
        if (!(((RecyclerView) this.mList.getView()).getLayoutManager() instanceof GridLayoutManager)) {
            return;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) ((RecyclerView) this.mList.getView()).getLayoutManager();
        int spanIndex = gridLayoutManager.getSpanSizeLookup().getSpanIndex(i, gridLayoutManager.getSpanCount());
        if (isFullSpan(i)) {
            while (i2 < this.mItemHeightInfo.size()) {
                this.mItemHeightInfo.get(i2).put(Integer.valueOf(i), Integer.valueOf(height));
                i2++;
            }
        } else {
            while (i2 < this.mItemHeightInfo.size()) {
                if (spanIndex == i2) {
                    this.mItemHeightInfo.get(i2).put(Integer.valueOf(i), Integer.valueOf(height));
                } else {
                    this.mItemHeightInfo.get(i2).remove(Integer.valueOf(i));
                }
                i2++;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v39, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v41, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v42, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.view.View] */
    public void bindViewHolderOnNewArch(ListViewHolder listViewHolder, int i) {
        UIComponent uIComponentRemoveComponent;
        if (UIList.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bindViewHolderOnNewArch position=");
            sb.append(i);
            sb.append(", itemKey=");
            sb.append(this.mItemKeys.get(i));
            sb.append(", viewHolder=");
            sb.append(listViewHolder.hashCode());
            LLog.i("UIList", StringBuilderCache.release(sb));
        }
        ListPreloadCache listPreloadCache = this.mList.mPreloadCache;
        if (listPreloadCache != null && (uIComponentRemoveComponent = listPreloadCache.removeComponent(this.mItemKeys.getString(i))) != null) {
            if (UIList.DEBUG) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" the child is cached. bindViewHolder ");
                sb2.append(i);
                sb2.append(" itemKey:");
                sb2.append(uIComponentRemoveComponent.getItemKey());
                LLog.i("UIList", StringBuilderCache.release(sb2));
            }
            listViewHolder.mRootView.mLayoutStatus = 2;
            if (uIComponentRemoveComponent != listViewHolder.getUIComponent()) {
                if (uIComponentRemoveComponent.getView() != 0 && uIComponentRemoveComponent.getView().getParent() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) uIComponentRemoveComponent.getView().getParent(), uIComponentRemoveComponent.getView());
                }
                recycleHolderComponent(listViewHolder);
                listViewHolder.mRootView.mLayoutStatus = 2;
                listViewHolder.setUIComponent(uIComponentRemoveComponent);
                uIComponentRemoveComponent.requestLayout();
                listViewHolder.itemView.forceLayout();
                this.mCourier.holderAttached(listViewHolder);
            } else {
                listViewHolder.itemView.requestLayout();
            }
            ListPreloadCache listPreloadCache2 = this.mList.mPreloadCache;
            if (listPreloadCache2 != null) {
                listPreloadCache2.preloadNextComponent(listViewHolder);
            }
        } else {
            long jGenerateOperationId = generateOperationId();
            if (UIList.DEBUG) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("bindViewHolderOnNewArch  pos:");
                sb3.append(i);
                sb3.append(" itemKey: ");
                sb3.append(this.mItemKeys.get(i));
                sb3.append(" id:");
                sb3.append(jGenerateOperationId);
                LLog.i("UIList", StringBuilderCache.release(sb3));
            }
            this.mLayoutMap.put(Long.valueOf(jGenerateOperationId), listViewHolder);
            if (this.isAsync) {
                int i2 = this.mList.mItemHolderType;
                if (i2 == UIList.ITEM_HOLDER_TYPE_CLEAR || (i2 == UIList.ITEM_HOLDER_TYPE_DEFAULT && listViewHolder.getUIComponent() != null && !TextUtils.isEmpty(listViewHolder.getUIComponent().getItemKey()) && !listViewHolder.getUIComponent().getItemKey().equals(this.mItemKeys.getString(i)))) {
                    listViewHolder.removeUIComponent();
                }
                listViewHolder.operationID = jGenerateOperationId;
                this.mList.obtainChildAsync(i, jGenerateOperationId);
                ViewGroup.LayoutParams layoutParams = listViewHolder.itemView.getLayoutParams();
                if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                    ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(isFullSpan(i));
                }
                Object obj = this.mItemKeys.get(i);
                listViewHolder.mRootView.mLayoutStatus = 0;
                if (this.mList.mEnableSizeCache && this.mAsyncItemSizeCache.containsKey(obj)) {
                    setEstimatedSizeInternal(listViewHolder, this.mAsyncItemSizeCache.get(obj).intValue());
                    return;
                } else {
                    setComponentEstimatedSizeFromDataSource(listViewHolder, i);
                    return;
                }
            }
            uIComponentRemoveComponent = (UIComponent) this.mList.obtainChild(i, jGenerateOperationId, this.mReuseNotificationEnable);
            if (uIComponentRemoveComponent == null) {
                this.mLayoutMap.remove(Long.valueOf(jGenerateOperationId));
                return;
            }
            if (!this.mList.mIgnoreAttachForBinding && ViewCompat.isAttachedToWindow(uIComponentRemoveComponent.getView())) {
                this.mLayoutMap.remove(Long.valueOf(jGenerateOperationId));
                return;
            } else if (uIComponentRemoveComponent != listViewHolder.getUIComponent()) {
                if (uIComponentRemoveComponent.getView().getParent() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) uIComponentRemoveComponent.getView().getParent(), uIComponentRemoveComponent.getView());
                }
                recycleHolderComponent(listViewHolder);
                listViewHolder.setUIComponent(uIComponentRemoveComponent);
                this.mCourier.holderAttached(listViewHolder);
            }
        }
        UIList uIList = this.mList;
        if (uIList.mEnableSizeCache && uIList.isPartOnLayoutThreadStrategy()) {
            uIComponentRemoveComponent.setOnUpdateListener(new UIComponent.OnUpdateListener() { // from class: com.lynx.tasm.behavior.ui.list.UIListAdapter.4
                @Override // com.lynx.tasm.behavior.ui.view.UIComponent.OnUpdateListener
                public void onLayoutUpdated(UIComponent uIComponent) {
                    if (uIComponent != null && uIComponent.getItemKey() != null) {
                        UIListAdapter.this.updateItemSizeCacheIfNeeded(uIComponent);
                    }
                }
            });
        }
        bindViewHolderOnNewArchWithExtraInfo(listViewHolder, i);
    }

    /* JADX WARN: Type inference failed for: r0v46, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v48, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v49, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v52, types: [android.view.View] */
    public void onLayoutFinishAsync(UIComponent uIComponent, long j) {
        boolean z;
        boolean z2;
        int i;
        ListViewHolder listViewHolder = this.mLayoutMap.get(Long.valueOf(j));
        updateItemSizeCacheIfNeeded(uIComponent);
        if (listViewHolder != null && listViewHolder.operationID == j) {
            this.mLayoutMap.remove(Long.valueOf(j));
            if (this.mList.mPreloadCache != null) {
                if (listViewHolder.getUIComponent() == uIComponent && uIComponent.getView() != 0 && listViewHolder.itemView == uIComponent.getView().getParent()) {
                    if (UIList.DEBUG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("the component is the same. itemKey:");
                        sb.append(uIComponent.getItemKey());
                        sb.append(" hashCode:");
                        sb.append(uIComponent.hashCode());
                        sb.append(" operationId:");
                        sb.append(j);
                        LLog.i("UIList", StringBuilderCache.release(sb));
                    }
                    this.mCourier.onListNodeAttached(listViewHolder);
                    listViewHolder.mRootView.mLayoutStatus = 2;
                    listViewHolder.itemView.requestLayout();
                    return;
                }
            } else if (listViewHolder.getUIComponent() == uIComponent) {
                if (UIList.DEBUG) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("the component is the same. itemKey:");
                    sb2.append(uIComponent.getItemKey());
                    sb2.append(" hashCode:");
                    sb2.append(uIComponent.hashCode());
                    sb2.append(" operationId:");
                    sb2.append(j);
                    LLog.i("UIList", StringBuilderCache.release(sb2));
                }
                this.mCourier.onListNodeAttached(listViewHolder);
                listViewHolder.mRootView.mLayoutStatus = 2;
                listViewHolder.itemView.requestLayout();
                return;
            }
            if (listViewHolder.getUIComponent() != null) {
                recycleHolderComponent(listViewHolder);
            }
            if (uIComponent != null && uIComponent.getView().getParent() != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) uIComponent.getView().getParent(), uIComponent.getView());
            }
            if (UIList.DEBUG) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onLayoutFinishAsync: setUIComponent:");
                sb3.append(uIComponent.getItemKey());
                sb3.append("_");
                sb3.append(uIComponent.hashCode());
                sb3.append("_");
                sb3.append(j);
                sb3.append("_");
                sb3.append(listViewHolder.hashCode());
                sb3.append("_");
                sb3.append(listViewHolder.getLayoutPosition());
                LLog.i("UIList", StringBuilderCache.release(sb3));
            }
            listViewHolder.mRootView.mLayoutStatus = 2;
            listViewHolder.setUIComponent(uIComponent);
            this.mCourier.onListNodeAttached(listViewHolder);
            if (uIComponent != null) {
                uIComponent.setTop(0);
                uIComponent.setLeft(0);
                uIComponent.requestLayout();
                updateItemSizeCacheIfNeeded(uIComponent);
                listViewHolder.itemView.requestLayout();
                return;
            }
            return;
        }
        if (UIList.DEBUG) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("the component is not valid. itemKey:");
            sb4.append(uIComponent.getItemKey());
            sb4.append(" hashCode:");
            sb4.append(uIComponent.hashCode());
            sb4.append(" operationId:");
            sb4.append(j);
            LLog.i("UIList", StringBuilderCache.release(sb4));
        }
        UIList uIList = this.mList;
        if (uIList.mPreloadCache != null) {
            int iFindFirstListItem = uIList.findFirstListItem();
            int iFindLastListItem = this.mList.findLastListItem();
            HashMap<String, Integer> map = this.itemKeyMap;
            if (map != null && map.containsKey(uIComponent.getItemKey())) {
                int iIntValue = this.itemKeyMap.get(uIComponent.getItemKey()).intValue();
                if (iFindFirstListItem != -1 && iIntValue <= iFindFirstListItem) {
                    z = true;
                } else {
                    z = false;
                    if (iFindLastListItem != -1 && iIntValue >= iFindLastListItem) {
                        z2 = true;
                    }
                    UIList uIList2 = this.mList;
                    i = uIList2.mPreloadBufferCount;
                    if (iIntValue < iFindFirstListItem - i && iIntValue <= iFindLastListItem + i) {
                        if (z) {
                            if (!uIList2.mPreloadCache.contains(uIComponent.getItemKey())) {
                                this.mList.mPreloadCache.addComponent(uIComponent, true);
                                return;
                            }
                            return;
                        } else {
                            if (!z2 || uIList2.mPreloadCache.contains(uIComponent.getItemKey())) {
                                return;
                            }
                            this.mList.mPreloadCache.addComponent(uIComponent, false);
                            return;
                        }
                    }
                    return;
                }
                z2 = false;
                UIList uIList22 = this.mList;
                i = uIList22.mPreloadBufferCount;
                if (iIntValue < iFindFirstListItem - i) {
                    return;
                } else {
                    return;
                }
            }
            recycleHolderComponent(uIComponent);
            return;
        }
        recycleHolderComponent(uIComponent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((ListViewHolder) viewHolder, i, (List<Object>) list);
    }

    public void onBindViewHolder(ListViewHolder listViewHolder, int i, List<Object> list) {
        bindMeasureListener(listViewHolder);
        if (this.mNewArch) {
            if (!list.isEmpty()) {
                i = ((Integer) list.get(list.size() - 1)).intValue();
            }
            bindViewHolderOnNewArch(listViewHolder, Integer.valueOf(i).intValue());
        } else {
            if (list.isEmpty()) {
                onBindViewHolder(listViewHolder, i);
                return;
            }
            if (listViewHolder.getUIComponent() == null) {
                return;
            }
            long jGenerateOperationId = generateOperationId();
            Integer num = (Integer) list.get(list.size() - 1);
            this.mLayoutMap.put(Long.valueOf(jGenerateOperationId), listViewHolder);
            this.mCourier.onListNodeDetached(listViewHolder);
            listViewHolder.mRootView.mLayoutStatus = 1;
            this.mList.updateChild(listViewHolder.getUIComponent(), num.intValue(), jGenerateOperationId);
            this.mCourier.onListNodeAttached(listViewHolder);
            setComponentEstimatedSizeFromDataSource(listViewHolder, i);
        }
    }
}
