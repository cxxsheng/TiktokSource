package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.C0ZF2;
import X.C0ZF3;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.TemporaryLinearLayoutManager;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.container.ContainerCore;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class TemporaryContainerCoreFactory implements ContainerCore.Factory {
    public static volatile TemporaryContainerCoreFactory LIZJ;
    public final String LIZ = "cachalot.business.common";
    public final String LIZIZ = "cachalot.container.live";

    public static TemporaryContainerCoreFactory LIZIZ() {
        if (LIZJ == null) {
            synchronized (TemporaryContainerCoreFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new TemporaryContainerCoreFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore.Factory
    public final String getBusinessName() {
        return this.LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore.Factory
    public final String getContainerName() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore.Factory
    public final ContainerCore LIZ(CachalotContext cachalotContext, Integer num) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        final Context context = cachalotContext.LIZJ;
        C0ZF3 c0zf3 = new C0ZF3(context) { // from class: X.0ZF6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore
            public final RecyclerView.LayoutManager LJJIJIL(Context context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return new TemporaryLinearLayoutManager(context2);
            }
        };
        c0zf3.LJJIJLIJ(cachalotContext);
        c0zf3.i = new C0ZF2(cachalotContext);
        return c0zf3;
    }
}
