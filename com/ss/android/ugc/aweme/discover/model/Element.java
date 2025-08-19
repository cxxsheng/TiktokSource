package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class Element implements Serializable {

    @SerializedName("element_name")
    public final String elementName;

    @SerializedName("pic_config")
    public final PicConfig pic_config;

    @SerializedName("text_config")
    public final TextConfig textConfig;

    public final Element copy(String str, PicConfig picConfig, TextConfig textConfig) {
        return new Element(str, picConfig, textConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Element)) {
            return false;
        }
        Element element = (Element) obj;
        return Intrinsics.areEqual(this.elementName, element.elementName) && Intrinsics.areEqual(this.pic_config, element.pic_config) && Intrinsics.areEqual(this.textConfig, element.textConfig);
    }

    public int hashCode() {
        String str = this.elementName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PicConfig picConfig = this.pic_config;
        int iHashCode2 = (iHashCode + (picConfig == null ? 0 : picConfig.hashCode())) * 31;
        TextConfig textConfig = this.textConfig;
        return iHashCode2 + (textConfig != null ? textConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Element(elementName=");
        sb.append(this.elementName);
        sb.append(", pic_config=");
        sb.append(this.pic_config);
        sb.append(", textConfig=");
        sb.append(this.textConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getElementName() {
        return this.elementName;
    }

    public final PicConfig getPic_config() {
        return this.pic_config;
    }

    public final TextConfig getTextConfig() {
        return this.textConfig;
    }

    public Element() {
        this(null, null, null);
    }

    public Element(String str, PicConfig picConfig, TextConfig textConfig) {
        this.elementName = str;
        this.pic_config = picConfig;
        this.textConfig = textConfig;
    }
}
