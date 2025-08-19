package com.bytedance.ies.ezlist.paging;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class EzPagingEvent<T> {
    public Object LIZ;

    public static abstract class Success<T> extends EzPagingEvent<T> {
        public final List<T> LIZIZ;

        public Success() {
            throw null;
        }

        public final List<T> getData() {
            return this.LIZIZ;
        }

        public Success(List list) {
            this.LIZIZ = list;
        }

        public static final class Refresh<T> extends Success<T> {
            public final List<T> LIZJ;
            public final boolean LIZLLL;
            public final boolean LJ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Refresh(boolean z, List data, List oldData, boolean z2) {
                super(data);
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(oldData, "oldData");
                this.LIZJ = oldData;
                this.LIZLLL = z;
                this.LJ = z2;
            }
        }
    }
}
