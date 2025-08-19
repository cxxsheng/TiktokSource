package com.ss.android.ugc.aweme.aigc;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public abstract class LoraPortraitChangeEvent {
    public /* synthetic */ LoraPortraitChangeEvent(int i) {
        this();
    }

    public static final class PortraitReCreateEvent extends LoraPortraitChangeEvent {
        public final String LIZ;

        public final String getWaitingTimeTip() {
            return this.LIZ;
        }

        public final int hashCode() {
            return Objects.hash(this.LIZ);
        }

        public final String toString() {
            return CheckNpe.toStringFormat("LoraPortraitChangeEvent$PortraitReCreateEvent:%s", this.LIZ);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PortraitReCreateEvent(String waitingTimeTip) {
            super(0);
            Intrinsics.checkNotNullParameter(waitingTimeTip, "waitingTimeTip");
            this.LIZ = waitingTimeTip;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PortraitReCreateEvent)) {
                return false;
            }
            return CheckNpe.checkEqual(new Object[]{((PortraitReCreateEvent) obj).LIZ}, new Object[]{this.LIZ});
        }
    }

    public static final class PortraitResetEvent extends LoraPortraitChangeEvent {
        public final String LIZ;

        public final String getWaitingTimeTip() {
            return this.LIZ;
        }

        public final int hashCode() {
            return Objects.hash(this.LIZ);
        }

        public final String toString() {
            return CheckNpe.toStringFormat("LoraPortraitChangeEvent$PortraitResetEvent:%s", this.LIZ);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PortraitResetEvent(String waitingTimeTip) {
            super(0);
            Intrinsics.checkNotNullParameter(waitingTimeTip, "waitingTimeTip");
            this.LIZ = waitingTimeTip;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PortraitResetEvent)) {
                return false;
            }
            return CheckNpe.checkEqual(new Object[]{((PortraitResetEvent) obj).LIZ}, new Object[]{this.LIZ});
        }
    }

    public LoraPortraitChangeEvent() {
    }

    public static final class PortraitDeleteEvent extends LoraPortraitChangeEvent {
        public final String LIZ;

        public final int hashCode() {
            return Objects.hash(this.LIZ);
        }

        public final String toString() {
            return CheckNpe.toStringFormat("LoraPortraitChangeEvent$PortraitDeleteEvent:%s", this.LIZ);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PortraitDeleteEvent(String from) {
            super(0);
            Intrinsics.checkNotNullParameter(from, "from");
            this.LIZ = from;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PortraitDeleteEvent)) {
                return false;
            }
            return CheckNpe.checkEqual(new Object[]{((PortraitDeleteEvent) obj).LIZ}, new Object[]{this.LIZ});
        }
    }
}
