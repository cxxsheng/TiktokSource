package com.ss.android.ugc.aweme.tools.cutsamemv.event;

import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TemplateScrollEvent {
    public final NewMvItem newMvItem;
    public final int pos;

    private Object[] getObjects() {
        return new Object[]{this.newMvItem, Integer.valueOf(this.pos)};
    }

    public final TemplateScrollEvent copy(NewMvItem newMvItem, int i) {
        Intrinsics.checkNotNullParameter(newMvItem, "newMvItem");
        return new TemplateScrollEvent(newMvItem, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TemplateScrollEvent) {
            return CheckNpe.checkEqual(((TemplateScrollEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TemplateScrollEvent:%s,%s", getObjects());
    }

    public final NewMvItem getNewMvItem() {
        return this.newMvItem;
    }

    public final int getPos() {
        return this.pos;
    }

    public TemplateScrollEvent(NewMvItem newMvItem, int i) {
        Intrinsics.checkNotNullParameter(newMvItem, "newMvItem");
        this.newMvItem = newMvItem;
        this.pos = i;
    }
}
