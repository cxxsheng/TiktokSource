package com.bytedance.iesgurd.meta;

import X.C1560870qby;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes26.dex */
public final class ChannelMeta {
    public static final C1560870qby Companion = new Object() { // from class: X.0qby
    };
    public boolean forbidden;
    public Long id;
    public Long updateTime;

    public final boolean getForbidden() {
        return this.forbidden;
    }

    public final Long getId() {
        return this.id;
    }

    public final Long getUpdateTime() {
        return this.updateTime;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id,");
        sb.append(this.id);
        sb.append(",updateTime,");
        sb.append(this.updateTime);
        String strRelease = StringBuilderCache.release(sb);
        if (this.forbidden) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(",forbidden,true");
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    public final void setForbidden(boolean z) {
        this.forbidden = z;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final void setUpdateTime(Long l) {
        this.updateTime = l;
    }
}
