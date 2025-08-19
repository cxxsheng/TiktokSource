package com.ss.android.ugc.aweme.search.component;

import X.C1164630gIs;
import X.C895310Yxa;
import X.InterfaceC1163280gGh;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchKeyboardViewModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class SearchComponentContext {
    public final FragmentActivity LIZ;
    public final Fragment LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    public final InterfaceC1163280gGh LIZ() {
        ActivityResultCaller activityResultCaller = this.LIZIZ;
        Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.component.ISearchComponentFragment");
        return (InterfaceC1163280gGh) activityResultCaller;
    }

    public final C1164630gIs LIZIZ() {
        return (C1164630gIs) this.LIZLLL.getValue();
    }

    public final SearchIntermediateViewModel LIZJ() {
        return (SearchIntermediateViewModel) this.LIZJ.getValue();
    }

    public final SearchKeyboardViewModel LIZLLL() {
        return (SearchKeyboardViewModel) this.LJI.getValue();
    }

    public final String LJ() {
        String searchStyle;
        SearchEnterParam searchEnterParam = LIZIZ().a;
        if (searchEnterParam != null) {
            searchStyle = searchEnterParam.getSearchStyle();
        } else {
            searchStyle = null;
        }
        if (searchStyle != null && !StringsKt__StringsKt.isBlank(searchStyle)) {
            SearchEnterParam searchEnterParam2 = LIZIZ().a;
            if (searchEnterParam2 == null) {
                return null;
            }
            return searchEnterParam2.getSearchStyle();
        }
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null && ecommerceServiceLIZIZ.LJJIIZ(this.LIZ)) {
            return "commodity_center";
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    public SearchComponentContext(FragmentActivity activity, Fragment fragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = activity;
        this.LIZIZ = fragment;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 836));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 835));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 839));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 840));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 837));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 838));
    }
}
