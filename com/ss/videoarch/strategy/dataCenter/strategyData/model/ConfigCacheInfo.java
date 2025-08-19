package com.ss.videoarch.strategy.dataCenter.strategyData.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class ConfigCacheInfo {
    public String mSettingsName = "";
    public String mSettingsValue = "";
    public String mExpandValue = "";
    public String mUpdate = "";
    public String mCreate = "";

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigCacheInfo{mSettingsName='");
        sb.append(this.mSettingsName);
        sb.append('\'');
        sb.append(", mSettingsValue='");
        sb.append(this.mSettingsValue);
        sb.append('\'');
        sb.append(", mExpand='");
        sb.append(this.mExpandValue);
        sb.append('\'');
        sb.append(", mUpdate='");
        sb.append(this.mUpdate);
        sb.append('\'');
        sb.append(", mCreate='");
        sb.append(this.mCreate);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
