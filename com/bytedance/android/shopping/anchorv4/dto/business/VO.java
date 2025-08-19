package com.bytedance.android.shopping.anchorv4.dto.business;

import com.bytedance.android.shopping.anchorv4.dto.ConfigModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class VO implements Serializable {

    @SerializedName("config")
    public final ConfigModel config;

    @SerializedName("display")
    public final JsonObject display;

    @SerializedName("display_md5")
    public final String displayMd5;

    @SerializedName(MetaBox.TYPE)
    public final JsonObject meta;

    public final VO copy(JsonObject jsonObject, JsonObject jsonObject2, String str, ConfigModel configModel) {
        return new VO(jsonObject, jsonObject2, str, configModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VO)) {
            return false;
        }
        VO vo = (VO) obj;
        return Intrinsics.areEqual(this.display, vo.display) && Intrinsics.areEqual(this.meta, vo.meta) && Intrinsics.areEqual(this.displayMd5, vo.displayMd5) && Intrinsics.areEqual(this.config, vo.config);
    }

    public int hashCode() {
        JsonObject jsonObject = this.display;
        int iHashCode = (jsonObject == null ? 0 : jsonObject.hashCode()) * 31;
        JsonObject jsonObject2 = this.meta;
        int iHashCode2 = (iHashCode + (jsonObject2 == null ? 0 : jsonObject2.hashCode())) * 31;
        String str = this.displayMd5;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        ConfigModel configModel = this.config;
        return iHashCode3 + (configModel != null ? configModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VO(display=");
        sb.append(this.display);
        sb.append(", meta=");
        sb.append(this.meta);
        sb.append(", displayMd5=");
        sb.append(this.displayMd5);
        sb.append(", config=");
        sb.append(this.config);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ConfigModel getConfig() {
        return this.config;
    }

    public final JsonObject getDisplay() {
        return this.display;
    }

    public final String getDisplayMd5() {
        return this.displayMd5;
    }

    public final JsonObject getMeta() {
        return this.meta;
    }

    public VO() {
        this(null, null, null, null);
    }

    public VO(JsonObject jsonObject, JsonObject jsonObject2, String str, ConfigModel configModel) {
        this.display = jsonObject;
        this.meta = jsonObject2;
        this.displayMd5 = str;
        this.config = configModel;
    }
}
