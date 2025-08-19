package com.bytedance.android.shopping.feed.fullproductinflow.viewmodel;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.fragment.VideoProductFeedFragment;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

/* loaded from: classes53.dex */
public final class ProductCardViewModel {
    public int LJIIIIZZ;
    public Fragment LJIIIZ;
    public Fragment LJIIJ;
    public View LJIIJJI;
    public String LJIIL;
    public boolean LJIILIIL;
    public SkuRestoreState LJIILJJIL;
    public String LJIILL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(382));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(77));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(76));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(74));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(380));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(75));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(78));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(381));
    public final Set<String> LJIILLIIL = new LinkedHashSet();

    public final AnchorV3Param LIZ() {
        VideoProductFeedFragment videoProductFeedFragment;
        Fragment fragment = this.LJIIIZ;
        if (!(fragment instanceof VideoProductFeedFragment) || (videoProductFeedFragment = (VideoProductFeedFragment) fragment) == null) {
            return null;
        }
        return videoProductFeedFragment.getAnchorV3Params();
    }
}
