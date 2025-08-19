package com.bytedance.bdp.serviceapi.defaults.ui.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class AddressInfo implements WheelItem {
    public String code;
    public String name;
    public String type;

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.model.WheelItem
    public String getName() {
        return this.name;
    }

    public String toString() {
        return this.name;
    }

    public String getAddrHashCode() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.name);
        sb.append(this.code);
        sb.append(this.type);
        return StringBuilderCache.release(sb);
    }

    public AddressInfo(String str, String str2, String str3) {
        this.name = str;
        this.code = str2;
        this.type = str3;
    }
}
