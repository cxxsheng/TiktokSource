package com.ss.android.ugc.aweme.services.share_story.layout;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ImageViewExtraExtKt {
    public static final String getOriginalAuthorName(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Map<String, String> extra = imageView.getExtra();
        if (extra != null) {
            return extra.get("extra_original_author_name");
        }
        return null;
    }

    public static final String getPostscript(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Map<String, String> extra = imageView.getExtra();
        if (extra != null) {
            return extra.get("extra_postscript");
        }
        return null;
    }

    public static final String getURI(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Map<String, String> extra = imageView.getExtra();
        if (extra != null) {
            return extra.get("extra_uri");
        }
        return null;
    }

    public static final String getUniqueId(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Map<String, String> extra = imageView.getExtra();
        if (extra != null) {
            return extra.get("extra_unique_id");
        }
        return null;
    }

    public static final void setOriginalAuthorName(ImageView imageView, String value) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        setKV(imageView, "extra_original_author_name", value);
    }

    public static final void setPostscript(ImageView imageView, String value) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        setKV(imageView, "extra_postscript", value);
    }

    public static final void setURI(ImageView imageView, String value) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        setKV(imageView, "extra_uri", value);
    }

    public static final void setUniqueId(ImageView imageView, String value) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        setKV(imageView, "extra_unique_id", value);
    }

    public static final void setKV(ImageView imageView, String str, String str2) {
        Map<String, String> extra = imageView.getExtra();
        if (extra == null) {
            extra = new LinkedHashMap<>();
        }
        extra.put(str, str2);
        imageView.setExtra(extra);
    }
}
