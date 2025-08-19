package com.bytedance.android.window.shop.innerflow;

import X.C0NZP;
import X.C357750Dta;
import X.C548130LUy;
import X.C608100NmP;
import X.C613100NuT;
import X.C613140NuX;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes7.dex */
public final class ECWindowInnerFlowViewModel extends BaseViewModel {
    public C0NZP a;
    public final C613140NuX b;
    public final QLiveData<C357750Dta> c;
    public final QLiveData<Boolean> d;
    public final C613100NuT e;
    public final Lazy f;
    public final List<Triple<Integer, Integer, String>> g;
    public final Lazy h;

    @Override // com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.e.LIZ();
    }

    public final void Zk1() {
        BuildersKt__Builders_commonKt.launch$default(C548130LUy.LIZ(this), Dispatchers.getMain(), null, new ECWindowInnerFlowViewModel$getShopCartInfo$1(this, null), 2, null);
    }

    public ECWindowInnerFlowViewModel() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.a = new C0NZP(-1, "", MapsKt__MapsKt.emptyMap());
        this.b = new C613140NuX();
        this.c = new QLiveData<>();
        QLiveData<Boolean> qLiveData = new QLiveData<>();
        qLiveData.setValue(Boolean.FALSE);
        this.d = qLiveData;
        this.e = new C613100NuT();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 15));
        this.g = CollectionsKt__CollectionsKt.listOf((Object[]) new Triple[]{new Triple(Integer.valueOf(R.layout.__res_0x7f0d0e6e), 2, "ec_shop_layout_inner_flow_video_card"), new Triple(Integer.valueOf(R.layout.__res_0x7f0d0e65), 2, "ec_shop_layout_inner_flow_element_hot_comment"), new Triple(Integer.valueOf(R.layout.__res_0x7f0d0e64), 2, "ec_shop_layout_inner_flow_element_barrage"), new Triple(Integer.valueOf(R.layout.__res_0x7f0d0e67), 2, "ec_shop_layout_inner_flow_element_item_comment_banner"), new Triple(Integer.valueOf(R.layout.__res_0x7f0d0e66), 2, "ec_shop_layout_inner_flow_element_item_barrage")});
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(487));
    }

    public final void al1(C608100NmP callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(C548130LUy.LIZ(this), Dispatchers.getMain().getImmediate(), null, new ECWindowInnerFlowViewModel$loadMore$1(this, callback, null), 2, null);
    }

    public final String Yk1(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(str, "default");
        C0NZP c0nzp = this.a;
        c0nzp.getClass();
        String str2 = c0nzp.LIZ.get(key);
        if (str2 != null) {
            return str2;
        }
        return str;
    }
}
