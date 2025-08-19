package com.ss.android.ugc.aweme.commerce.sdk.collection;

import X.C0DWW;
import X.C19284410Pv;
import X.C20799716Kq;
import X.C20799916Ks;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.ListState;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS419S0000000_6;
import kotlin.jvm.internal.AFLambdaS457S0000000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes38.dex */
public final class GoodListViewModel extends JediViewModel<GoodListState> {
    public boolean c;
    public String e;
    public int g;
    public final C20799916Ks a = new C20799916Ks();
    public boolean b = true;
    public boolean d = true;
    public final MutableLiveData<C19284410Pv> f = new MutableLiveData<>();
    public final ListMiddleware<GoodListState, CollectionGood, C20799716Kq> h = new ListMiddleware<>(new ALambdaS926S0100000_42(this, 173), new ALambdaS926S0100000_42(this, 174), new ALambdaS979S0100000_42(this, 28), AFLambdaS419S0000000_6.get$arr$(9));

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new GoodListState(new ListState(new C20799716Kq(false, 0, 0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
        ListMiddleware<GoodListState, CollectionGood, C20799716Kq> listMiddleware = this.h;
        listMiddleware.inject(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.collection.GoodListViewModel$bind$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((GoodListState) obj).getListState();
            }
        }, AFLambdaS457S0000000_42.get$arr$(13));
        bindMiddleware(listMiddleware);
    }
}
