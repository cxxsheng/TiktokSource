package com.ss.android.ugc.aweme.tools.cutsamemv.event;

import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TemplateCollectEvent {
    public final boolean isCollect;
    public final NewMvItem newMvItem;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isCollect), this.newMvItem};
    }

    public final TemplateCollectEvent copy(boolean z, NewMvItem newMvItem) {
        Intrinsics.checkNotNullParameter(newMvItem, "newMvItem");
        return new TemplateCollectEvent(z, newMvItem);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TemplateCollectEvent) {
            return CheckNpe.checkEqual(((TemplateCollectEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TemplateCollectEvent:%s,%s", getObjects());
    }

    public final NewMvItem getNewMvItem() {
        return this.newMvItem;
    }

    public final boolean isCollect() {
        return this.isCollect;
    }

    public TemplateCollectEvent(boolean z, NewMvItem newMvItem) {
        Intrinsics.checkNotNullParameter(newMvItem, "newMvItem");
        this.isCollect = z;
        this.newMvItem = newMvItem;
    }
}
