package com.tt.miniapp.reader.model.custom_view.general;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class GeneralElement {
    public final String elementId;
    public final int height;
    public final int paddingLeft;
    public final int paddingRight;
    public final Position position;
    public final String raw;
    public final int repeatChapter;
    public final int repeatCount;
    public final int startContentIndex;
    public final Type type;
    public final JSONObject viewParam;
    public final int width;

    private Object[] getObjects() {
        return new Object[]{this.elementId, Integer.valueOf(this.width), Integer.valueOf(this.height), Integer.valueOf(this.paddingLeft), Integer.valueOf(this.paddingRight), this.type, this.position, Integer.valueOf(this.repeatCount), Integer.valueOf(this.repeatChapter), this.viewParam, Integer.valueOf(this.startContentIndex), this.raw};
    }

    public final GeneralElement copy(String elementId, int i, int i2, int i3, int i4, Type type, Position position, int i5, int i6, JSONObject viewParam, int i7, String raw) {
        Intrinsics.checkNotNullParameter(elementId, "elementId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(viewParam, "viewParam");
        Intrinsics.checkNotNullParameter(raw, "raw");
        return new GeneralElement(elementId, i, i2, i3, i4, type, position, i5, i6, viewParam, i7, raw);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GeneralElement) {
            return CheckNpe.checkEqual(((GeneralElement) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GeneralElement:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public enum Type {
        LYNX_VIEW("lynxView"),
        DIAGNOSIS("diagnosis");

        public final String key;

        public final String getKey() {
            return this.key;
        }

        Type(String str) {
            this.key = str;
        }
    }

    public final String getElementId() {
        return this.elementId;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getPaddingLeft() {
        return this.paddingLeft;
    }

    public final int getPaddingRight() {
        return this.paddingRight;
    }

    public final Position getPosition() {
        return this.position;
    }

    public final String getRaw() {
        return this.raw;
    }

    public final int getRepeatChapter() {
        return this.repeatChapter;
    }

    public final int getRepeatCount() {
        return this.repeatCount;
    }

    public final int getStartContentIndex() {
        return this.startContentIndex;
    }

    public final Type getType() {
        return this.type;
    }

    public final JSONObject getViewParam() {
        return this.viewParam;
    }

    public final int getWidth() {
        return this.width;
    }

    public GeneralElement(String elementId, int i, int i2, int i3, int i4, Type type, Position position, int i5, int i6, JSONObject viewParam, int i7, String raw) {
        Intrinsics.checkNotNullParameter(elementId, "elementId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(viewParam, "viewParam");
        Intrinsics.checkNotNullParameter(raw, "raw");
        this.elementId = elementId;
        this.width = i;
        this.height = i2;
        this.paddingLeft = i3;
        this.paddingRight = i4;
        this.type = type;
        this.position = position;
        this.repeatCount = i5;
        this.repeatChapter = i6;
        this.viewParam = viewParam;
        this.startContentIndex = i7;
        this.raw = raw;
    }
}
