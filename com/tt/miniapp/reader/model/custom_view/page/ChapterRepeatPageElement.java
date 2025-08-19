package com.tt.miniapp.reader.model.custom_view.page;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.reader.model.custom_view.page.PageElement;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class ChapterRepeatPageElement implements PageElement {
    public final int conditionId;
    public final PageElement.Type contentType;
    public final String elementId;
    public final int paddingBottom;
    public final int paddingLeft;
    public final int paddingRight;
    public final int paddingTop;
    public final Position position;
    public final int priority;
    public final String raw;
    public final int repeatPeriod;
    public final int startContentIndex;
    public final JSONObject viewParam;

    private Object[] getObjects() {
        return new Object[]{this.elementId, Integer.valueOf(this.conditionId), this.contentType, Integer.valueOf(this.priority), Integer.valueOf(this.paddingTop), Integer.valueOf(this.paddingRight), Integer.valueOf(this.paddingBottom), Integer.valueOf(this.paddingLeft), this.viewParam, this.position, Integer.valueOf(this.repeatPeriod), Integer.valueOf(this.startContentIndex), this.raw};
    }

    public final ChapterRepeatPageElement copy(String elementId, int i, PageElement.Type contentType, int i2, int i3, int i4, int i5, int i6, JSONObject viewParam, Position position, int i7, int i8, String raw) {
        Intrinsics.checkNotNullParameter(elementId, "elementId");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(viewParam, "viewParam");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(raw, "raw");
        return new ChapterRepeatPageElement(elementId, i, contentType, i2, i3, i4, i5, i6, viewParam, position, i7, i8, raw);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChapterRepeatPageElement) {
            return CheckNpe.checkEqual(((ChapterRepeatPageElement) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ChapterRepeatPageElement:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // com.tt.miniapp.reader.model.custom_view.page.PageElement
    public int getConditionId() {
        return this.conditionId;
    }

    @Override // com.tt.miniapp.reader.model.custom_view.page.PageElement
    public PageElement.Type getContentType() {
        return this.contentType;
    }

    @Override // com.tt.miniapp.reader.model.custom_view.page.PageElement
    public String getElementId() {
        return this.elementId;
    }

    @Override // com.tt.miniapp.reader.model.custom_view.page.PageElement
    public int getPaddingBottom() {
        return this.paddingBottom;
    }

    @Override // com.tt.miniapp.reader.model.custom_view.page.PageElement
    public int getPaddingLeft() {
        return this.paddingLeft;
    }

    @Override // com.tt.miniapp.reader.model.custom_view.page.PageElement
    public int getPaddingRight() {
        return this.paddingRight;
    }

    @Override // com.tt.miniapp.reader.model.custom_view.page.PageElement
    public int getPaddingTop() {
        return this.paddingTop;
    }

    public final Position getPosition() {
        return this.position;
    }

    @Override // com.tt.miniapp.reader.model.custom_view.page.PageElement
    public int getPriority() {
        return this.priority;
    }

    @Override // com.tt.miniapp.reader.model.custom_view.page.PageElement
    public String getRaw() {
        return this.raw;
    }

    public final int getRepeatPeriod() {
        return this.repeatPeriod;
    }

    public final int getStartContentIndex() {
        return this.startContentIndex;
    }

    @Override // com.tt.miniapp.reader.model.custom_view.page.PageElement
    public JSONObject getViewParam() {
        return this.viewParam;
    }

    public ChapterRepeatPageElement(String elementId, int i, PageElement.Type contentType, int i2, int i3, int i4, int i5, int i6, JSONObject viewParam, Position position, int i7, int i8, String raw) {
        Intrinsics.checkNotNullParameter(elementId, "elementId");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(viewParam, "viewParam");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(raw, "raw");
        this.elementId = elementId;
        this.conditionId = i;
        this.contentType = contentType;
        this.priority = i2;
        this.paddingTop = i3;
        this.paddingRight = i4;
        this.paddingBottom = i5;
        this.paddingLeft = i6;
        this.viewParam = viewParam;
        this.position = position;
        this.repeatPeriod = i7;
        this.startContentIndex = i8;
        this.raw = raw;
    }
}
