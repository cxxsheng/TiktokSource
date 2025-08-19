package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr;

import X.AbstractC20844716ao;
import X.C20844916aq;
import X.C20845016ar;
import X.InterfaceC20739115ys;
import X.InterfaceC2326571FvQ;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.fragment.ECShoppingGuideFragmentParams;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ShoppingAIGuideAggrFragmentViewModel extends ViewModel {
    public static final /* synthetic */ int k = 0;
    public ECShoppingGuideFragmentParams a;
    public InterfaceC2326571FvQ b;
    public ShoppingAIGuideAggrFragment c;
    public InterfaceC20739115ys d;
    public final List<AbstractC20844716ao> e = CollectionsKt__CollectionsKt.mutableListOf(C20845016ar.LJIIIZ, C20844916aq.LJIIIZ);
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 134));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 136));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 135));
    public final MutableLiveData<Integer> i;
    public final MutableLiveData j;

    public final ShoppingAIGuideAggrFragment Yk1() {
        ShoppingAIGuideAggrFragment shoppingAIGuideAggrFragment = this.c;
        if (shoppingAIGuideAggrFragment != null) {
            return shoppingAIGuideAggrFragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("aggrFragment");
        return null;
    }

    public ShoppingAIGuideAggrFragmentViewModel() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.i = mutableLiveData;
        this.j = mutableLiveData;
    }
}
