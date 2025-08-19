package com.bytedance.ies.ugc.aweme.evil.tree;

import com.bytedance.ies.ugc.aweme.evil.node.Content;
import com.bytedance.ies.ugc.aweme.evil.node.FontFace;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class Css {
    public final Map<String, FontFace> fontFaceMap;
    public final Map<String, List<Content>> keyframes;

    public final Map<String, FontFace> getFontFaceMap() {
        return this.fontFaceMap;
    }

    public final Map<String, List<Content>> getKeyframes() {
        return this.keyframes;
    }

    public Css() {
        this(null, null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Css) {
            return Intrinsics.areEqual(this.keyframes, ((Css) obj).keyframes);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Css(Map<String, ? extends List<Content>> map, Map<String, FontFace> map2) {
        this.keyframes = map;
        this.fontFaceMap = map2;
    }
}
