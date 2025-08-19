package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class PriorityChatStickTopBarModel implements Comparable<PriorityChatStickTopBarModel> {
    public final GeneralFloatingBar originModel;

    public final GeneralFloatingBar getOriginModel() {
        return this.originModel;
    }

    public final boolean getDoubleLine() {
        return this.originModel.getDoubleLine();
    }

    public final String getId() {
        return this.originModel.getBarId();
    }

    public final String getSchema() {
        return this.originModel.getBtnAction();
    }

    public final int getSolidPriority() {
        return this.originModel.getPriority();
    }

    public final long getTimestamp() {
        return this.originModel.getSortTime();
    }

    public final int getType() {
        return this.originModel.getBarType();
    }

    public int hashCode() {
        return getId().hashCode();
    }

    public PriorityChatStickTopBarModel(GeneralFloatingBar originModel) {
        Intrinsics.checkNotNullParameter(originModel, "originModel");
        this.originModel = originModel;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PriorityChatStickTopBarModel) || ((PriorityChatStickTopBarModel) obj).hashCode() != hashCode()) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Comparable
    public int compareTo(PriorityChatStickTopBarModel other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other.getSolidPriority() != getSolidPriority()) {
            return getSolidPriority() - other.getSolidPriority();
        }
        return (int) (getTimestamp() - other.getTimestamp());
    }
}
