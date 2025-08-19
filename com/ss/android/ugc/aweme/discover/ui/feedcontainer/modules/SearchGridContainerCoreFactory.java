package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules;

import X.C0ZF2;
import X.C0ZF3;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.TemporaryStaggerGridLayoutManager;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.container.ContainerCore;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchGridContainerCoreFactory implements ContainerCore.Factory {
    public static volatile SearchGridContainerCoreFactory LIZJ;
    public final String LIZ = "cachalot.business.common";
    public final String LIZIZ = "cachalot.container.system.staggered.grid";

    public static SearchGridContainerCoreFactory LIZIZ() {
        if (LIZJ == null) {
            synchronized (SearchGridContainerCoreFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchGridContainerCoreFactory();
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
        C0ZF3 c0zf3 = new C0ZF3(context) { // from class: X.0ZF4
            @Override // com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore
            public final RecyclerView.LayoutManager LJJIJIL(Context context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return new TemporaryStaggerGridLayoutManager();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                LJJIIZI().addItemDecoration(new RecyclerView.ItemDecoration((int) C850710XIs.LIZIZ(8), (int) C850710XIs.LIZIZ(12)) { // from class: X.0BLd
                    public final int a = 0;
                    public final int b;
                    public final int c;

                    {
                        this.b = i;
                        this.c = i;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        StaggeredGridLayoutManager.LayoutParams layoutParams;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
                            if (layoutParams.isFullSpan()) {
                                outRect.bottom = this.c;
                                return;
                            }
                            if (layoutParams.getSpanIndex() % 2 == 0) {
                                outRect.left = this.a;
                                outRect.right = this.b / 2;
                            } else {
                                outRect.left = this.b / 2;
                                outRect.right = this.a;
                            }
                            outRect.bottom = this.b;
                        }
                    }
                });
            }
        };
        c0zf3.LJJIJLIJ(cachalotContext);
        c0zf3.i = new C0ZF2(cachalotContext);
        return c0zf3;
    }
}
