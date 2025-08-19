package com.bytedance.ttcjpaysdk.code.common.api.ui;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DyDialogInfo {
    public final String content;
    public final Function0<Unit> leftListener;
    public final String leftText;
    public final Function0<Unit> rightListener;
    public final String rightText;
    public final String title;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DyDialogInfo)) {
            return false;
        }
        DyDialogInfo dyDialogInfo = (DyDialogInfo) obj;
        return Intrinsics.areEqual(this.title, dyDialogInfo.title) && Intrinsics.areEqual(this.leftText, dyDialogInfo.leftText) && Intrinsics.areEqual(this.rightText, dyDialogInfo.rightText) && Intrinsics.areEqual(this.content, dyDialogInfo.content) && Intrinsics.areEqual(this.leftListener, dyDialogInfo.leftListener) && Intrinsics.areEqual(this.rightListener, dyDialogInfo.rightListener);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.title.hashCode() * 31) + this.leftText.hashCode()) * 31) + this.rightText.hashCode()) * 31) + this.content.hashCode()) * 31;
        Function0<Unit> function0 = this.leftListener;
        int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0<Unit> function02 = this.rightListener;
        return iHashCode2 + (function02 != null ? function02.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DyDialogInfo(title=");
        sb.append(this.title);
        sb.append(", leftText=");
        sb.append(this.leftText);
        sb.append(", rightText=");
        sb.append(this.rightText);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", leftListener=");
        sb.append(this.leftListener);
        sb.append(", rightListener=");
        sb.append(this.rightListener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.content;
    }

    public final Function0<Unit> getLeftListener() {
        return this.leftListener;
    }

    public final String getLeftText() {
        return this.leftText;
    }

    public final Function0<Unit> getRightListener() {
        return this.rightListener;
    }

    public final String getRightText() {
        return this.rightText;
    }

    public final String getTitle() {
        return this.title;
    }

    public DyDialogInfo(String title, String leftText, String rightText, String content, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(leftText, "leftText");
        Intrinsics.checkNotNullParameter(rightText, "rightText");
        Intrinsics.checkNotNullParameter(content, "content");
        this.title = title;
        this.leftText = leftText;
        this.rightText = rightText;
        this.content = content;
        this.leftListener = function0;
        this.rightListener = function02;
    }
}
