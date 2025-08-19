package com.bytedance.android.window.shop.home;

import com.bytedance.android.window.shop.prefetch.HeaderPrefetchJobKey;
import com.bytedance.android.window.shop.prefetch.TabBffPrefetchJobKey;
import com.bytedance.android.window.shop.prefetch.TabPrefetchJobKey;
import com.bytedance.android.window.shop.prefetch.WindowComponentPrefetchJobKey;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECWindowJobKeys implements Serializable {
    public WindowComponentPrefetchJobKey componentJobKey;
    public HeaderPrefetchJobKey headJobKey;
    public TabBffPrefetchJobKey tabBffJobKey;
    public TabPrefetchJobKey tabJobKey;

    public final WindowComponentPrefetchJobKey getComponentJobKey() {
        return this.componentJobKey;
    }

    public final HeaderPrefetchJobKey getHeadJobKey() {
        return this.headJobKey;
    }

    public final TabBffPrefetchJobKey getTabBffJobKey() {
        return this.tabBffJobKey;
    }

    public final TabPrefetchJobKey getTabJobKey() {
        return this.tabJobKey;
    }

    public final void setComponentJobKey(WindowComponentPrefetchJobKey windowComponentPrefetchJobKey) {
        this.componentJobKey = windowComponentPrefetchJobKey;
    }

    public final void setHeadJobKey(HeaderPrefetchJobKey headerPrefetchJobKey) {
        this.headJobKey = headerPrefetchJobKey;
    }

    public final void setTabBffJobKey(TabBffPrefetchJobKey tabBffPrefetchJobKey) {
        this.tabBffJobKey = tabBffPrefetchJobKey;
    }

    public final void setTabJobKey(TabPrefetchJobKey tabPrefetchJobKey) {
        this.tabJobKey = tabPrefetchJobKey;
    }
}
