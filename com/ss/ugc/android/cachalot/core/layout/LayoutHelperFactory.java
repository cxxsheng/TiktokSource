package com.ss.ugc.android.cachalot.core.layout;

import com.alibaba.android.vlayout.LayoutHelper;

/* loaded from: classes12.dex */
public interface LayoutHelperFactory {
    String LIZ();

    LayoutHelper create();

    String getBusinessName();

    public static final class Stub implements LayoutHelperFactory {
        public final String LIZ = "";
        public final String LIZIZ = "";

        @Override // com.ss.ugc.android.cachalot.core.layout.LayoutHelperFactory
        public final LayoutHelper create() {
            return null;
        }

        @Override // com.ss.ugc.android.cachalot.core.layout.LayoutHelperFactory
        public final String LIZ() {
            return this.LIZIZ;
        }

        @Override // com.ss.ugc.android.cachalot.core.layout.LayoutHelperFactory
        public final String getBusinessName() {
            return this.LIZ;
        }
    }
}
