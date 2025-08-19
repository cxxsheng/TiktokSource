package com.tt.miniapp.reader.model.custom_view.page;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes40.dex */
public abstract class Position {

    public static final class AtEnd extends Position {
        public static final AtEnd INSTANCE = new AtEnd();
    }

    public static final class AtPageEnd extends Position {
        public final int pageIndex;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.pageIndex)};
        }

        public final AtPageEnd copy(int i) {
            return new AtPageEnd(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AtPageEnd) {
                return CheckNpe.checkEqual(((AtPageEnd) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("Position$AtPageEnd:%s", getObjects());
        }

        public final int getPageIndex() {
            return this.pageIndex;
        }

        public AtPageEnd(int i) {
            this.pageIndex = i;
        }
    }
}
