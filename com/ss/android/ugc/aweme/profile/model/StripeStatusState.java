package com.ss.android.ugc.aweme.profile.model;

import X.C11ET;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class StripeStatusState implements State {
    public final boolean cardServiceReady;
    public final Boolean isPostEmpty;
    public final Boolean publishTipsMoveUp;
    public final C11ET tipsData;

    public final StripeStatusState copy(Boolean bool, boolean z, C11ET c11et, Boolean bool2) {
        return new StripeStatusState(bool, z, c11et, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StripeStatusState)) {
            return false;
        }
        StripeStatusState stripeStatusState = (StripeStatusState) obj;
        return Intrinsics.areEqual(this.publishTipsMoveUp, stripeStatusState.publishTipsMoveUp) && this.cardServiceReady == stripeStatusState.cardServiceReady && Intrinsics.areEqual(this.tipsData, stripeStatusState.tipsData) && Intrinsics.areEqual(this.isPostEmpty, stripeStatusState.isPostEmpty);
    }

    public int hashCode() {
        Boolean bool = this.publishTipsMoveUp;
        int iHashCode = (((bool == null ? 0 : bool.hashCode()) * 31) + (this.cardServiceReady ? 1231 : 1237)) * 31;
        C11ET c11et = this.tipsData;
        int iHashCode2 = (iHashCode + (c11et == null ? 0 : c11et.hashCode())) * 31;
        Boolean bool2 = this.isPostEmpty;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StripeStatusState(publishTipsMoveUp=");
        sb.append(this.publishTipsMoveUp);
        sb.append(", cardServiceReady=");
        sb.append(this.cardServiceReady);
        sb.append(", tipsData=");
        sb.append(this.tipsData);
        sb.append(", isPostEmpty=");
        sb.append(this.isPostEmpty);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCardServiceReady() {
        return this.cardServiceReady;
    }

    public final Boolean getPublishTipsMoveUp() {
        return this.publishTipsMoveUp;
    }

    public final C11ET getTipsData() {
        return this.tipsData;
    }

    public final Boolean isPostEmpty() {
        return this.isPostEmpty;
    }

    public StripeStatusState() {
        this(null, false, null, null);
    }

    public final boolean isStatusReady() {
        if (this.publishTipsMoveUp != null && this.cardServiceReady && this.tipsData != null && this.isPostEmpty != null) {
            return true;
        }
        return false;
    }

    public StripeStatusState(Boolean bool, boolean z, C11ET c11et, Boolean bool2) {
        this.publishTipsMoveUp = bool;
        this.cardServiceReady = z;
        this.tipsData = c11et;
        this.isPostEmpty = bool2;
    }
}
