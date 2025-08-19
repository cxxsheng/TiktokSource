package com.ss.android.ugc.aweme.search.components.model;

import X.C0G0D;
import com.bytedance.ies.bullet.service.base.PreloadVideoConfig;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes17.dex */
public final class GeckoPreloadVideo implements Serializable {

    @SerializedName("h265")
    public boolean h265;

    @SerializedName("serial")
    public boolean serial;

    @SerializedName("id")
    public String id = "";

    @SerializedName("uri")
    public String uri = "";

    @SerializedName("url")
    public List<String> url = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("priority")
    public int priority = 1;

    @SerializedName("enableMemory")
    public boolean enableMemory = true;

    @SerializedName("expire")
    public long expire = 600000;

    public final boolean getEnableMemory() {
        return this.enableMemory;
    }

    public final long getExpire() {
        return this.expire;
    }

    public final boolean getH265() {
        return this.h265;
    }

    public final String getId() {
        return this.id;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final boolean getSerial() {
        return this.serial;
    }

    public final String getUri() {
        return this.uri;
    }

    public final List<String> getUrl() {
        return this.url;
    }

    public final PreloadVideoConfig toPreloadVideoConfig() {
        String str = this.id;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        boolean z = this.h265;
        String str3 = this.uri;
        if (str3 != null) {
            str2 = str3;
        }
        return new PreloadVideoConfig(str, z, str2, C0G0D.LIZ(this.url), this.priority, this.serial, this.enableMemory, this.expire);
    }

    public final void setEnableMemory(boolean z) {
        this.enableMemory = z;
    }

    public final void setExpire(long j) {
        this.expire = j;
    }

    public final void setH265(boolean z) {
        this.h265 = z;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setSerial(boolean z) {
        this.serial = z;
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    public final void setUrl(List<String> list) {
        this.url = list;
    }
}
