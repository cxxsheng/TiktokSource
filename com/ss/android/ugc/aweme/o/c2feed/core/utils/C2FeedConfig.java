package com.ss.android.ugc.aweme.o.c2feed.core.utils;

import X.AbstractC20207713vM;
import X.C1B7U;
import X.C1B91;
import X.C1B94;
import X.C20207613vL;
import X.C2203901B7h;
import X.InterfaceC564930Lyy;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.vivo.push.BuildConfig;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.AFLambdaS436S0000000_23;
import kotlin.jvm.internal.AFLambdaS460S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* loaded from: classes42.dex */
public final class C2FeedConfig {
    public boolean LIZ;
    public Float LIZJ;
    public boolean LJFF;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public int LJJII;
    public Function1<? super C2Feed, ? extends View> LJJIIZ;
    public Function1<? super C2Feed, ? extends View> LJJIIZI;
    public boolean LJJIJIIJIL;
    public int LJJIJL;
    public RecyclerView.LayoutManager LJJIL;
    public LifecycleOwner LJJJI;
    public boolean LJJJJIZL;
    public boolean LJJJJJ;
    public boolean LJJJJJL;
    public boolean LJJJJL;
    public boolean LJJJJLI;
    public boolean LJJJJLL;
    public boolean LJJJJZ;
    public boolean LJJJJZI;
    public C20207613vL LJJJLIIL;
    public Integer LJJJZ;
    public Integer LJJL;
    public boolean LJJLIIIIJ;
    public boolean LJJLIIIJJI;
    public AbstractC20207713vM LJJLIIIJJIZ;
    public Boolean LJJLIIIJL;
    public float LIZIZ = 60.0f;
    public boolean LIZLLL = true;
    public boolean LJ = true;
    public int LJI = 7;
    public int LJII = -1;
    public int LJIIIIZZ = R.string.__res_0x7f11631a;
    public float LJIIIZ = 15.0f;
    public boolean LJIIJ = true;
    public final Function0<Boolean> LJIILIIL = AFLambdaS344S0000000_46.get$arr$(BuildConfig.VERSION_CODE);
    public int LJIILJJIL = 7;
    public List<? extends C2Model> LJIILL = CollectionsKt__CollectionsKt.emptyList();
    public KFunction<Float> LJIILLIIL = new C2FeedConfig$skeletonStrategy$1(C1B7U.LIZ);
    public boolean LJIIZILJ = true;
    public boolean LJIJI = true;
    public int LJIJJ = -1;
    public boolean LJIJJLI = true;
    public boolean LJIL = true;
    public boolean LJJ = true;
    public Function1<? super View, Unit> LJJIII = AFLambdaS398S0000000_40.get$arr$(91);
    public int LJJIIJ = R.string.__res_0x7f110f20;
    public final int LJJIIJZLJL = R.string.__res_0x7f110f24;
    public boolean LJJIJ = true;
    public int LJJIJIIJI = 4;
    public boolean LJJIJIL = true;
    public int LJJIJLIJ = 2;
    public Function1<? super Context, ? extends RecyclerView.LayoutManager> LJJIZ = AFLambdaS405S0000000_46.get$arr$(245);
    public String LJJJ = "";
    public boolean LJJJIL = true;
    public C1B94 LJJJJ = new C1B91();
    public boolean LJJJJI = true;
    public final boolean LJJJLL = true;
    public final Function2<? super Context, ? super C2FeedConfig, ? extends InterfaceC564930Lyy> LJJJLZIJ = AFLambdaS460S0000000_46.get$arr$(10);
    public final C2FeedExtraConfig LJJLI = new C2FeedExtraConfig();
    public final int LJJLIIIJ = 2;
    public List<? extends AbsCard> LJJLIIIJILLIZJL = CollectionsKt__CollectionsKt.emptyList();
    public Function2<? super C2FeedConfig, ? super C2203901B7h, ? extends C2Adapter> LJJLIIIJLJLI = AFLambdaS436S0000000_23.get$arr$(37);
    public boolean LJJLIIIJLLLLLLLZ = true;

    public final C2FeedExtraConfig getExtraConfig() {
        return this.LJJLI;
    }

    public final boolean LIZ() {
        if (!this.LJIJJLI && !this.LJIL && !this.LJJI) {
            return false;
        }
        return true;
    }

    public final void setEnableDmtEmptyView(boolean z) {
        this.LJJI = z;
    }

    public final void setEnableDmtErrorView(boolean z) {
        this.LJJIFFI = z;
    }

    public final void setEnableEmptyView(boolean z) {
        this.LJIL = z;
    }

    public final void setEnableErrorView(boolean z) {
        this.LJJ = z;
    }

    public final void setEnableLoadMore(boolean z) {
        this.LIZLLL = z;
    }

    public final void setEnableLoadingView(boolean z) {
        this.LJIJJLI = z;
    }

    public final void setEnablePreloadMore(boolean z) {
        this.LJ = z;
    }

    public final void setEnablePullToRefresh(boolean z) {
        this.LIZ = z;
    }

    public final void setLayoutManagerType(int i) {
        this.LJJIJL = i;
    }

    public final void setNoMoreTvColor(int i) {
        this.LJII = i;
    }

    public final void setNoMoreTvText(int i) {
        this.LJIIIIZZ = i;
    }

    public final void setNoMoreTvTextSize(float f) {
        this.LJIIIZ = f;
    }

    public final void setPadding(int i) {
        this.LJJIJIIJI = i;
    }

    public final void setPaddingOnTop(boolean z) {
        this.LJJIJIIJIL = z;
    }

    public final void setDmtRefreshClickListener(Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.LJJIII = function1;
    }
}
