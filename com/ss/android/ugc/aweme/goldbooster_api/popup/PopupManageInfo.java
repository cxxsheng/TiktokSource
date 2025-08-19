package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C777060UTl;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes13.dex */
public final class PopupManageInfo {
    public static final C777060UTl Companion = new Object() { // from class: X.0UTl
    };

    @SerializedName("block_page")
    public final List<String> blockPage;

    @SerializedName("delay_close")
    public final DelayCloseInfo delayClose;

    @SerializedName("pop_page")
    public final List<String> popPage;

    @SerializedName("priority")
    public final int priority;

    public final List<String> getBlockPage() {
        return this.blockPage;
    }

    public final DelayCloseInfo getDelayClose() {
        return this.delayClose;
    }

    public final List<String> getPopPage() {
        return this.popPage;
    }

    public final int getPriority() {
        return this.priority;
    }

    public PopupManageInfo() {
        this(0, null, null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupManageInfo(priority=");
        sb.append(this.priority);
        sb.append(", popPage=");
        sb.append(this.popPage);
        sb.append(", delayClose=");
        sb.append(this.delayClose);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PopupManageInfo(int i, List<String> list, DelayCloseInfo delayCloseInfo, List<String> list2) {
        this.priority = i;
        this.popPage = list;
        this.delayClose = delayCloseInfo;
        this.blockPage = list2;
    }
}
