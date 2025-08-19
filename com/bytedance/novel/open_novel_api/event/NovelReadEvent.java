package com.bytedance.novel.open_novel_api.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class NovelReadEvent {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NovelReadEvent) {
            return CheckNpe.checkEqual(((NovelReadEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NovelReadEvent:%s,%s", LIZ());
    }

    public NovelReadEvent() {
        this("", "");
    }

    public NovelReadEvent(String bookID, String itemID) {
        Intrinsics.checkNotNullParameter(bookID, "bookID");
        Intrinsics.checkNotNullParameter(itemID, "itemID");
        this.LIZ = bookID;
        this.LIZIZ = itemID;
    }
}
