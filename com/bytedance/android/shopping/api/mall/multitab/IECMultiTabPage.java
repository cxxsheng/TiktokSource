package com.bytedance.android.shopping.api.mall.multitab;

import java.util.Map;

/* loaded from: classes7.dex */
public interface IECMultiTabPage {
    void onRefresh(RefreshType refreshType);

    void onTabVisibilityChanged(boolean z, SourceType sourceType);

    void setMultiTabContext(Map<String, ? extends Object> map, boolean z, String str);

    void updateMainPanelLayout(int i);
}
