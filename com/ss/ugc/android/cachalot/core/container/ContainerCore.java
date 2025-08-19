package com.ss.ugc.android.cachalot.core.container;

import android.view.View;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public interface ContainerCore {

    /* loaded from: classes12.dex */
    public interface Factory {
        ContainerCore LIZ(CachalotContext cachalotContext, Integer num);

        String getBusinessName();

        String getContainerName();
    }

    void LJIILIIL(boolean z);

    CachalotContext LJIILL();

    CachalotContext LJIJJ();

    FeedModel LJIJJLI();

    View getView();

    public static final class Stub implements Factory {
        public final String LIZ = "stub";
        public final String LIZIZ = "stub";

        @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore.Factory
        public final ContainerCore LIZ(CachalotContext cachalotContext, Integer num) {
            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            return null;
        }

        @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore.Factory
        public final String getBusinessName() {
            return this.LIZ;
        }

        @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore.Factory
        public final String getContainerName() {
            return this.LIZIZ;
        }
    }
}
