package com.ss.android.ugc.aweme.framework.services;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StickerTagChangeData {
    public final String panel;
    public final String tabId;
    public final String tabKey;
    public final String tabName;

    public final StickerTagChangeData copy(String panel, String tabName, String tabKey, String str) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(tabKey, "tabKey");
        return new StickerTagChangeData(panel, tabName, tabKey, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StickerTagChangeData)) {
            return false;
        }
        StickerTagChangeData stickerTagChangeData = (StickerTagChangeData) obj;
        return Intrinsics.areEqual(this.panel, stickerTagChangeData.panel) && Intrinsics.areEqual(this.tabName, stickerTagChangeData.tabName) && Intrinsics.areEqual(this.tabKey, stickerTagChangeData.tabKey) && Intrinsics.areEqual(this.tabId, stickerTagChangeData.tabId);
    }

    public int hashCode() {
        int iHashCode = ((((this.panel.hashCode() * 31) + this.tabName.hashCode()) * 31) + this.tabKey.hashCode()) * 31;
        String str = this.tabId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerTagChangeData(panel=");
        sb.append(this.panel);
        sb.append(", tabName=");
        sb.append(this.tabName);
        sb.append(", tabKey=");
        sb.append(this.tabKey);
        sb.append(", tabId=");
        sb.append(this.tabId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPanel() {
        return this.panel;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getTabKey() {
        return this.tabKey;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public StickerTagChangeData(String panel, String tabName, String tabKey, String str) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(tabKey, "tabKey");
        this.panel = panel;
        this.tabName = tabName;
        this.tabKey = tabKey;
        this.tabId = str;
    }
}
