package com.bytedance.ies.ugc.aweme.classroom.outline;

import X.InterfaceC373960Eed;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class OutlineOperationState implements InterfaceC373960Eed, Serializable {
    public final LogRecommendCardsShowEvent logRecommendCardsShowEvent;
    public final RefreshServiceEntrance refreshServiceEntrance;

    public final OutlineOperationState copy(LogRecommendCardsShowEvent logRecommendCardsShowEvent, RefreshServiceEntrance refreshServiceEntrance) {
        return new OutlineOperationState(logRecommendCardsShowEvent, refreshServiceEntrance);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OutlineOperationState)) {
            return false;
        }
        OutlineOperationState outlineOperationState = (OutlineOperationState) obj;
        return Intrinsics.areEqual(this.logRecommendCardsShowEvent, outlineOperationState.logRecommendCardsShowEvent) && Intrinsics.areEqual(this.refreshServiceEntrance, outlineOperationState.refreshServiceEntrance);
    }

    public int hashCode() {
        LogRecommendCardsShowEvent logRecommendCardsShowEvent = this.logRecommendCardsShowEvent;
        int iHashCode = (logRecommendCardsShowEvent == null ? 0 : logRecommendCardsShowEvent.hashCode()) * 31;
        RefreshServiceEntrance refreshServiceEntrance = this.refreshServiceEntrance;
        return iHashCode + (refreshServiceEntrance != null ? refreshServiceEntrance.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OutlineOperationState(logRecommendCardsShowEvent=");
        sb.append(this.logRecommendCardsShowEvent);
        sb.append(", refreshServiceEntrance=");
        sb.append(this.refreshServiceEntrance);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LogRecommendCardsShowEvent getLogRecommendCardsShowEvent() {
        return this.logRecommendCardsShowEvent;
    }

    public final RefreshServiceEntrance getRefreshServiceEntrance() {
        return this.refreshServiceEntrance;
    }

    public OutlineOperationState() {
        this(null, null);
    }

    public OutlineOperationState(LogRecommendCardsShowEvent logRecommendCardsShowEvent, RefreshServiceEntrance refreshServiceEntrance) {
        this.logRecommendCardsShowEvent = logRecommendCardsShowEvent;
        this.refreshServiceEntrance = refreshServiceEntrance;
    }
}
