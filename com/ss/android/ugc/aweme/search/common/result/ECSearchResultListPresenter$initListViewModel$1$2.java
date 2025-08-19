package com.ss.android.ugc.aweme.search.common.result;

import X.C890440Ypj;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.list.utils.ECSearchCardMobHelper;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final /* synthetic */ class ECSearchResultListPresenter$initListViewModel$1$2 extends FunctionReferenceImpl implements Function3<C890440Ypj, SearchAggregateCommodity, Integer, ItemMobParam> {
    public ECSearchResultListPresenter$initListViewModel$1$2(Object obj) {
        super(3, obj, ECSearchCardMobHelper.class, "newItemMobParam", "newItemMobParam(Lcom/ss/android/ugc/aweme/search/common/list/viewmodel/ESCommonListViewModel;Lcom/ss/android/ugc/aweme/discover/model/SearchAggregateCommodity;I)Lcom/ss/android/ugc/aweme/search/mob/ItemMobParam;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ ItemMobParam invoke(C890440Ypj c890440Ypj, SearchAggregateCommodity searchAggregateCommodity, Integer num) {
        return invoke(c890440Ypj, searchAggregateCommodity, num.intValue());
    }

    public final ItemMobParam invoke(C890440Ypj c890440Ypj, SearchAggregateCommodity p1, int i) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return ECSearchCardMobHelper.LIZ(c890440Ypj, p1, i);
    }
}
