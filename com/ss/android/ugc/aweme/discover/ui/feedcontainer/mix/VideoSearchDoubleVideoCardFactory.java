package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC870180Xy9;
import X.C867130XtE;
import X.C867660Xu5;
import X.InterfaceC866970Xsy;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ug.Log;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoSearchDoubleVideoCardFactory extends AbstractC870180Xy9 {
    public static volatile VideoSearchDoubleVideoCardFactory LJ;
    public final boolean LIZLLL;

    public static VideoSearchDoubleVideoCardFactory LIZIZ() {
        if (LJ == null) {
            synchronized (VideoSearchDoubleVideoCardFactory.class) {
                if (LJ == null) {
                    LJ = new VideoSearchDoubleVideoCardFactory();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC870180Xy9
    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public VideoSearchDoubleVideoCardFactory() {
        super("2333334", C867130XtE.f2478X);
        this.LIZLLL = true;
    }

    @Override // X.AbstractC870180Xy9, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Log.d("VideoSearchDoubleVideoCard", "VideoSearchDoubleVideoCardFactory.createRenderableCard: 20 ");
        final InterfaceC866970Xsy interfaceC866970Xsy = this.LIZJ;
        final boolean z = this.LIZLLL;
        return new C867660Xu5(parent, cachalotContext, interfaceC866970Xsy, z) { // from class: X.0XtG
            public final /* synthetic */ ViewGroup P;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(parent, cachalotContext, interfaceC866970Xsy, z, 16);
                this.P = parent;
            }

            @Override // X.C867660Xu5, com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final RecyclerView.ViewHolder LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 positionProvider) {
                Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
                C0ZHL c0zhlLJJLJ = LJJLJ();
                int i = C866900Xsr.A;
                Fragment fragment = c0zhlLJJLJ.LIZIZ;
                Lazy lazy = SearchPerformanceHelper.LIZ;
                View viewLIZJ = SearchPerformanceHelper.LIZJ(C867160XtH.LIZ(C897930Z4i.LJIIJ(c0zhlLJJLJ), true), this.P);
                InterfaceC872300Y3t interfaceC872300Y3t2 = this.i;
                C0Y11 c0y11 = this.k;
                String strLJI = C897930Z4i.LJI(c0zhl);
                if (strLJI == null) {
                    strLJI = "general_search";
                }
                return C866920Xst.LIZ(viewLIZJ, fragment, searchRecomWordModel, c0zhl, c1074360dxH, interfaceC872300Y3t2, c0y11, a0Var, strLJI);
            }
        };
    }
}
