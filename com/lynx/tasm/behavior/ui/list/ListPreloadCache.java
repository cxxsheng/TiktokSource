package com.lynx.tasm.behavior.ui.list;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.list.ListViewHolder;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes46.dex */
public class ListPreloadCache {
    public int mCacheCount;
    public UIList mUIList;
    public ArrayList<UIComponent> upperCache = new ArrayList<>();
    public ArrayList<UIComponent> lowerCache = new ArrayList<>();
    public RecyclerView.OnScrollListener onScrollListener = new RecyclerView.OnScrollListener() { // from class: com.lynx.tasm.behavior.ui.list.ListPreloadCache.1
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            UIList uIList;
            super.onScrollStateChanged(recyclerView, i);
            if (recyclerView != null && (uIList = ListPreloadCache.this.mUIList) != null && uIList.getAdapter() != null && i == 0) {
                for (int i2 = 0; i2 < recyclerView.getChildCount(); i2++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i2);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ListViewHolder.WrapView) {
                        ListViewHolder.WrapView wrapView = (ListViewHolder.WrapView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        if (wrapView.getUIComponent() == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("the scroll state of recyclerView is idle, the component is null. position is :");
                            sb.append(wrapView.mAdapterPosition);
                            LLog.i("UIList", StringBuilderCache.release(sb));
                            ListPreloadCache.this.mUIList.getAdapter().notifyItemChanged(wrapView.mAdapterPosition);
                        }
                    }
                }
            }
        }
    };

    public boolean isValidRange(int i, int i2, int i3) {
        return i >= i2 && i <= i3;
    }

    public void clear() {
        this.upperCache.clear();
        this.lowerCache.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initScrollListener() {
        UIList uIList = this.mUIList;
        if (uIList != null && uIList.getView() != 0) {
            ((RecyclerView) this.mUIList.getView()).addOnScrollListener(this.onScrollListener);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void destroy() {
        clear();
        UIList uIList = this.mUIList;
        if (uIList != null && uIList.getView() != 0) {
            ((RecyclerView) this.mUIList.getView()).removeOnScrollListener(this.onScrollListener);
        }
    }

    public void initCache() {
        int i;
        int i2;
        UIList uIList = this.mUIList;
        if (uIList != null && uIList.getAdapter() != null) {
            JavaOnlyArray javaOnlyArray = this.mUIList.getAdapter().mItemKeys;
            HashMap<String, Integer> map = this.mUIList.getAdapter().itemKeyMap;
            if (javaOnlyArray != null && map != null) {
                int iFindFirstListItem = this.mUIList.findFirstListItem();
                int iFindLastListItem = this.mUIList.findLastListItem();
                this.lowerCache.clear();
                this.upperCache.clear();
                for (int i3 = 1; i3 <= this.mCacheCount; i3++) {
                    if (iFindFirstListItem != -1 && (i2 = iFindFirstListItem - i3) >= 0 && i2 < javaOnlyArray.size() && !contains(javaOnlyArray.getString(i2))) {
                        long jGenerateOperationId = this.mUIList.getAdapter().generateOperationId();
                        if (isValidIndex(i2)) {
                            this.mUIList.obtainChildAsync(i2, jGenerateOperationId);
                        }
                    }
                    if (iFindLastListItem != -1 && (i = iFindLastListItem + i3) < javaOnlyArray.size() && i >= 0 && !contains(javaOnlyArray.getString(i))) {
                        long jGenerateOperationId2 = this.mUIList.getAdapter().generateOperationId();
                        if (isValidIndex(i)) {
                            this.mUIList.obtainChildAsync(i, jGenerateOperationId2);
                        }
                    }
                }
            }
        }
    }

    public void setCacheCount(int i) {
        this.mCacheCount = i;
    }

    public void preloadComponent(int i) {
        UIList uIList = this.mUIList;
        if (uIList != null && uIList.getAdapter() != null && isValidIndex(i)) {
            this.mUIList.obtainChildAsync(i, this.mUIList.getAdapter().generateOperationId());
        }
    }

    public boolean isValidIndex(int i) {
        UIList uIList = this.mUIList;
        if (uIList == null || uIList.getAdapter() == null || this.mUIList.getAdapter().mItemKeys == null || !isValidRange(i, 0, this.mUIList.getAdapter().mItemKeys.size() - 1)) {
            return false;
        }
        return true;
    }

    public boolean contains(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (int i = 0; i < this.upperCache.size(); i++) {
            UIComponent uIComponent = this.upperCache.get(i);
            if (uIComponent != null && str.equals(uIComponent.getItemKey())) {
                return true;
            }
        }
        for (int i2 = 0; i2 < this.lowerCache.size(); i2++) {
            UIComponent uIComponent2 = this.lowerCache.get(i2);
            if (uIComponent2 != null && str.equals(uIComponent2.getItemKey())) {
                return true;
            }
        }
        return false;
    }

    public UIComponent removeComponent(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (int i = 0; i < this.upperCache.size(); i++) {
            UIComponent uIComponent = this.upperCache.get(i);
            if (uIComponent != null && str.equals(uIComponent.getItemKey())) {
                this.upperCache.remove(uIComponent);
                return uIComponent;
            }
        }
        for (int i2 = 0; i2 < this.lowerCache.size(); i2++) {
            UIComponent uIComponent2 = this.lowerCache.get(i2);
            if (uIComponent2 != null && str.equals(uIComponent2.getItemKey())) {
                this.lowerCache.remove(uIComponent2);
                return uIComponent2;
            }
        }
        return null;
    }

    public void enqueueComponentFromRecyclerPool(ListViewHolder listViewHolder) {
        UIList uIList = this.mUIList;
        if (uIList != null && uIList.getAdapter() != null && this.mUIList.getAdapter().itemKeyMap != null && listViewHolder != null) {
            UIListAdapter adapter = this.mUIList.getAdapter();
            if (adapter.itemKeyMap != null && this.mCacheCount > 0) {
                int iFindFirstListItem = this.mUIList.findFirstListItem();
                int iFindLastListItem = this.mUIList.findLastListItem();
                if (listViewHolder.getUIComponent() != null) {
                    if (adapter.itemKeyMap.containsKey(listViewHolder.getUIComponent().getItemKey())) {
                        int iIntValue = adapter.itemKeyMap.get(listViewHolder.getUIComponent().getItemKey()).intValue();
                        int i = this.mCacheCount;
                        if (isValidRange(iIntValue, iFindFirstListItem - i, i + iFindLastListItem)) {
                            if (iFindFirstListItem != -1 && listViewHolder.getLayoutPosition() <= iFindFirstListItem) {
                                if (!contains(listViewHolder.getUIComponent().getItemKey())) {
                                    addComponent(listViewHolder.getUIComponent(), true);
                                    return;
                                }
                                return;
                            } else {
                                if (iFindLastListItem != -1 && listViewHolder.getLayoutPosition() >= iFindLastListItem && !contains(listViewHolder.getUIComponent().getItemKey())) {
                                    addComponent(listViewHolder.getUIComponent(), false);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    this.mUIList.getAdapter().recycleHolderComponent(listViewHolder.getUIComponent());
                }
            }
        }
    }

    public void preloadNextComponent(ListViewHolder listViewHolder) {
        boolean z;
        JavaOnlyArray javaOnlyArray;
        UIList uIList = this.mUIList;
        if (uIList != null && uIList.getAdapter() != null && this.mUIList.getAdapter().mItemKeys != null && listViewHolder != null) {
            UIListAdapter adapter = this.mUIList.getAdapter();
            int iFindFirstListItem = this.mUIList.findFirstListItem();
            int iFindLastListItem = this.mUIList.findLastListItem();
            if (listViewHolder.getUIComponent() != null) {
                if (iFindFirstListItem != -1 && listViewHolder.getAdapterPosition() < iFindFirstListItem) {
                    if (isValidIndex(iFindFirstListItem - this.mCacheCount) && (javaOnlyArray = adapter.mItemKeys) != null && !contains(javaOnlyArray.getString(iFindFirstListItem - this.mCacheCount))) {
                        preloadComponent(iFindFirstListItem - this.mCacheCount);
                        return;
                    }
                    return;
                }
                if (iFindLastListItem == -1 || listViewHolder.getAdapterPosition() < iFindLastListItem || !isValidIndex(this.mCacheCount + iFindLastListItem)) {
                    return;
                }
                if (adapter.mItemKeys != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!((!contains(r2.getString(this.mCacheCount + iFindLastListItem))) & z)) {
                    return;
                }
                preloadComponent(iFindLastListItem + this.mCacheCount);
            }
        }
    }

    public ListPreloadCache(UIList uIList, int i) {
        this.mUIList = uIList;
        this.mCacheCount = i;
        initScrollListener();
    }

    public void addComponent(UIComponent uIComponent, boolean z) {
        UIComponent uIComponentRemove;
        UIComponent uIComponentRemove2;
        if (this.mCacheCount > 0 && uIComponent != null) {
            if (z) {
                if (this.upperCache.size() > this.mCacheCount && (uIComponentRemove2 = this.upperCache.remove(0)) != null) {
                    this.mUIList.getAdapter().recycleHolderComponent(uIComponentRemove2);
                }
                this.upperCache.add(uIComponent);
                return;
            }
            if (this.lowerCache.size() > this.mCacheCount && (uIComponentRemove = this.lowerCache.remove(0)) != null) {
                this.mUIList.getAdapter().recycleHolderComponent(uIComponentRemove);
            }
            this.lowerCache.add(uIComponent);
        }
    }
}
