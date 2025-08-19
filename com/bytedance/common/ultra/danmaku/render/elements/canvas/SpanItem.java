package com.bytedance.common.ultra.danmaku.render.elements.canvas;

import android.text.style.CharacterStyle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SpanItem {
    public static final int $stable = 8;
    public int end;
    public final boolean needPlaceHolder;
    public final boolean needStroke;
    public final CharacterStyle span;
    public int start;

    private Object[] getObjects() {
        return new Object[]{this.span, Integer.valueOf(this.start), Integer.valueOf(this.end), Boolean.valueOf(this.needStroke), Boolean.valueOf(this.needPlaceHolder)};
    }

    public final SpanItem copy(CharacterStyle span, int i, int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(span, "span");
        return new SpanItem(span, i, i2, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SpanItem) {
            return CheckNpe.checkEqual(((SpanItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SpanItem:%s,%s,%s,%s,%s", getObjects());
    }

    public final int getEnd() {
        return this.end;
    }

    public final boolean getNeedPlaceHolder() {
        return this.needPlaceHolder;
    }

    public final boolean getNeedStroke() {
        return this.needStroke;
    }

    public final CharacterStyle getSpan() {
        return this.span;
    }

    public final int getStart() {
        return this.start;
    }

    public final void setEnd(int i) {
        this.end = i;
    }

    public final void setStart(int i) {
        this.start = i;
    }

    public SpanItem(CharacterStyle span, int i, int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(span, "span");
        this.span = span;
        this.start = i;
        this.end = i2;
        this.needStroke = z;
        this.needPlaceHolder = z2;
    }
}
