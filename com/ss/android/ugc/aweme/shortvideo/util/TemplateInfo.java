package com.ss.android.ugc.aweme.shortvideo.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TemplateInfo implements Serializable {

    @SerializedName("id")
    public String id;

    @SerializedName("is_image")
    public Boolean isImageTemplate;

    @SerializedName("name")
    public String name;

    @SerializedName("type")
    public int type;

    public final TemplateInfo copy(String str, int i, String str2, Boolean bool) {
        return new TemplateInfo(str, i, str2, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TemplateInfo)) {
            return false;
        }
        TemplateInfo templateInfo = (TemplateInfo) obj;
        return Intrinsics.areEqual(this.id, templateInfo.id) && this.type == templateInfo.type && Intrinsics.areEqual(this.name, templateInfo.name) && Intrinsics.areEqual(this.isImageTemplate, templateInfo.isImageTemplate);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.type) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isImageTemplate;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateInfo(id=");
        sb.append(this.id);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", isImageTemplate=");
        sb.append(this.isImageTemplate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getType() {
        return this.type;
    }

    public final Boolean isImageTemplate() {
        return this.isImageTemplate;
    }

    public TemplateInfo() {
        this(null, 0, null, null);
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setImageTemplate(Boolean bool) {
        this.isImageTemplate = bool;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public TemplateInfo(String str, int i, String str2, Boolean bool) {
        this.id = str;
        this.type = i;
        this.name = str2;
        this.isImageTemplate = bool;
    }
}
