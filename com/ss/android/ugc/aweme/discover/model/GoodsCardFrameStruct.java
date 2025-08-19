package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GoodsCardFrameStruct implements Serializable {

    @SerializedName("long_press_panel")
    public final LongPressPanel longPressPanel;

    public final GoodsCardFrameStruct copy(LongPressPanel longPressPanel) {
        return new GoodsCardFrameStruct(longPressPanel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GoodsCardFrameStruct) && Intrinsics.areEqual(this.longPressPanel, ((GoodsCardFrameStruct) obj).longPressPanel);
    }

    public int hashCode() {
        LongPressPanel longPressPanel = this.longPressPanel;
        if (longPressPanel == null) {
            return 0;
        }
        return longPressPanel.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoodsCardFrameStruct(longPressPanel=");
        sb.append(this.longPressPanel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LongPressPanel getLongPressPanel() {
        return this.longPressPanel;
    }

    public GoodsCardFrameStruct() {
        this(null);
    }

    public GoodsCardFrameStruct(LongPressPanel longPressPanel) {
        this.longPressPanel = longPressPanel;
    }
}
