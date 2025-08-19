package io.noties.markwon.image;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes14.dex */
public class ImageSize {
    public final Dimension height;
    public final Dimension width;

    /* loaded from: classes46.dex */
    public static class Dimension {
        public final String unit;
        public final float value;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Dimension{value=");
            sb.append(this.value);
            sb.append(", unit='");
            sb.append(this.unit);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public Dimension(float f, String str) {
            this.value = f;
            this.unit = str;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageSize{width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public ImageSize(Dimension dimension, Dimension dimension2) {
        this.width = dimension;
        this.height = dimension2;
    }
}
