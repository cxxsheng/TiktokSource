package com.bytedance.ies.bullet.service.base;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PreloadConfig {
    public final List<PreloadFontConfig> font;
    public final List<PreloadGeckoChannelConfig> geckoChannel;
    public final List<PreloadImageConfig> image;
    public final List<PreloadJsConfig> js;
    public final List<PreloadVideoConfig> video;

    public final PreloadConfig copy(List<PreloadGeckoChannelConfig> list, List<PreloadImageConfig> list2, List<PreloadFontConfig> list3, List<PreloadVideoConfig> list4, List<PreloadJsConfig> list5) {
        return new PreloadConfig(list, list2, list3, list4, list5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreloadConfig)) {
            return false;
        }
        PreloadConfig preloadConfig = (PreloadConfig) obj;
        return Intrinsics.areEqual(this.geckoChannel, preloadConfig.geckoChannel) && Intrinsics.areEqual(this.image, preloadConfig.image) && Intrinsics.areEqual(this.font, preloadConfig.font) && Intrinsics.areEqual(this.video, preloadConfig.video) && Intrinsics.areEqual(this.js, preloadConfig.js);
    }

    public int hashCode() {
        List<PreloadGeckoChannelConfig> list = this.geckoChannel;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<PreloadImageConfig> list2 = this.image;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<PreloadFontConfig> list3 = this.font;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<PreloadVideoConfig> list4 = this.video;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<PreloadJsConfig> list5 = this.js;
        return iHashCode4 + (list5 != null ? list5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadConfig(geckoChannel=");
        sb.append(this.geckoChannel);
        sb.append(", image=");
        sb.append(this.image);
        sb.append(", font=");
        sb.append(this.font);
        sb.append(", video=");
        sb.append(this.video);
        sb.append(", js=");
        sb.append(this.js);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<PreloadFontConfig> getFont() {
        return this.font;
    }

    public final List<PreloadGeckoChannelConfig> getGeckoChannel() {
        return this.geckoChannel;
    }

    public final List<PreloadImageConfig> getImage() {
        return this.image;
    }

    public final List<PreloadJsConfig> getJs() {
        return this.js;
    }

    public final List<PreloadVideoConfig> getVideo() {
        return this.video;
    }

    public PreloadConfig() {
        this(null, null, null, null, null);
    }

    public PreloadConfig(List<PreloadGeckoChannelConfig> list, List<PreloadImageConfig> list2, List<PreloadFontConfig> list3, List<PreloadVideoConfig> list4, List<PreloadJsConfig> list5) {
        this.geckoChannel = list;
        this.image = list2;
        this.font = list3;
        this.video = list4;
        this.js = list5;
    }
}
