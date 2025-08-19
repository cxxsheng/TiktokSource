package com.bytedance.sync;

import X.C14ZU;
import com.bytedance.sync.interfaze.OnDataUpdateListener;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes37.dex */
public class SyncBiz {
    public final long LIZ;
    public final ICommonParamProvider LIZIZ;
    public final List<OnDataUpdateListener> LIZJ;
    public final List<C14ZU> LIZLLL;

    public static class Builder {
        public final long LIZ;
        public ICommonParamProvider LIZIZ;
        public final List<OnDataUpdateListener> LIZJ = new ArrayList();
        public final List<C14ZU> LIZLLL = new ArrayList();

        public SyncBiz build() {
            if (this.LIZ >= 0) {
                return new SyncBiz(this);
            }
            throw new IllegalArgumentException("bizId < 0");
        }

        public Builder addOnUpdateListener(OnDataUpdateListener onDataUpdateListener) {
            ((ArrayList) this.LIZJ).add(onDataUpdateListener);
            return this;
        }

        public Builder(long j) {
            this.LIZ = j;
        }
    }

    public SyncBiz(Builder builder) {
        this.LIZ = builder.LIZ;
        this.LIZIZ = builder.LIZIZ;
        this.LIZJ = builder.LIZJ;
        this.LIZLLL = builder.LIZLLL;
    }
}
