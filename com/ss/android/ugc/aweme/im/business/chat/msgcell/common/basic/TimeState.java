package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TimeState extends C05I4 {
    public final String contentDescription;
    public final boolean hasWallpaper;
    public final int layoutMarginBottom;
    public final String text;
    public final boolean unreadTipsInfoVisible;
    public final boolean visible;

    private Object[] getObjects() {
        return new Object[]{this.text, this.contentDescription, Boolean.valueOf(this.unreadTipsInfoVisible), Boolean.valueOf(this.hasWallpaper), Boolean.valueOf(this.visible), Integer.valueOf(this.layoutMarginBottom)};
    }

    public final TimeState copy(String text, String contentDescription, boolean z, boolean z2, boolean z3, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        return new TimeState(text, contentDescription, z, z2, z3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TimeState) {
            return CheckNpe.checkEqual(((TimeState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TimeState:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final boolean getHasWallpaper() {
        return this.hasWallpaper;
    }

    public final int getLayoutMarginBottom() {
        return this.layoutMarginBottom;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean getUnreadTipsInfoVisible() {
        return this.unreadTipsInfoVisible;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public TimeState() {
        this("", "", false, false, false, 0);
    }

    public TimeState(String text, String contentDescription, boolean z, boolean z2, boolean z3, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.text = text;
        this.contentDescription = contentDescription;
        this.unreadTipsInfoVisible = z;
        this.hasWallpaper = z2;
        this.visible = z3;
        this.layoutMarginBottom = i;
    }
}
