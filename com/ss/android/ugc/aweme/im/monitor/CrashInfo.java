package com.ss.android.ugc.aweme.im.monitor;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes37.dex */
public final class CrashInfo implements Serializable {

    @SerializedName("type")
    public String type = "";

    @SerializedName("im_state")
    public String imActiveState = "";

    @SerializedName("page_scene")
    public String pageScene = "";

    @SerializedName("im_user_tag")
    public String imUserTag = "";

    public final String getImActiveState() {
        return this.imActiveState;
    }

    public final String getImUserTag() {
        return this.imUserTag;
    }

    public final String getPageScene() {
        return this.pageScene;
    }

    public final String getType() {
        return this.type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type:");
        sb.append(this.type);
        sb.append(", imActiveState:");
        sb.append(this.imActiveState);
        sb.append(", pageScene:");
        sb.append(this.pageScene);
        sb.append(", imUserTag:");
        sb.append(this.imUserTag);
        return StringBuilderCache.release(sb);
    }

    public final void setImActiveState(String str) {
        this.imActiveState = str;
    }

    public final void setImUserTag(String str) {
        this.imUserTag = str;
    }

    public final void setPageScene(String str) {
        this.pageScene = str;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
