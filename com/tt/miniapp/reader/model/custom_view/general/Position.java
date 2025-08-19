package com.tt.miniapp.reader.model.custom_view.general;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes43.dex */
public abstract class Position {
    public final int offset;

    public static final class Offset extends Position {
        public final int offset;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.offset)};
        }

        public final Offset copy(int i) {
            return new Offset(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Offset) {
                return CheckNpe.checkEqual(((Offset) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("Position$Offset:%s", getObjects());
        }

        @Override // com.tt.miniapp.reader.model.custom_view.general.Position
        public int getOffset() {
            return this.offset;
        }

        public Offset(int i) {
            super(i);
            this.offset = i;
        }
    }

    public int getOffset() {
        return this.offset;
    }

    public static final class AtEnd extends Position {
        public static final AtEnd INSTANCE = new AtEnd();

        public AtEnd() {
            super(UserPublishActiveness.INVALID_VALUE);
        }
    }

    public static final class AtStart extends Position {
        public static final AtStart INSTANCE = new AtStart();

        public AtStart() {
            super(Integer.MIN_VALUE);
        }
    }

    public Position(int i) {
        this.offset = i;
    }
}
