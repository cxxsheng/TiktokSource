package com.ss.android.ugc.aweme.favorites.model;

import X.C05PK;
import X.C0DWW;
import X.C20799016Kj;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.jedi.arch.ext.list.LoadStrategyKt;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.ss.android.ugc.aweme.base.arch.JediBaseViewModel;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS457S0000000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes38.dex */
public final class PoiCollectListViewModel extends JediBaseViewModel<PoiCollectListState> {
    public final C20799016Kj a = new C20799016Kj();
    public boolean b;
    public boolean c;
    public final ListMiddleware<PoiCollectListState, C05PK, Payload> d;
    public final Function0<Unit> e;

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new PoiCollectListState(new ListState(new Payload(true, 0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
        this.d.inject(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.favorites.model.PoiCollectListViewModel$onStart$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((PoiCollectListState) obj).getListState();
            }
        }, AFLambdaS457S0000000_42.get$arr$(16));
        bindMiddleware(this.d);
    }

    public PoiCollectListViewModel() {
        ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(this, 216);
        this.d = new ListMiddleware<>(new ALambdaS926S0100000_42(this, 217), new ALambdaS926S0100000_42((Function1) aLambdaS926S0100000_42, 218), LoadStrategyKt.LIZIZ(), LoadStrategyKt.LIZ());
        this.e = new ALambdaS873S0100000_42(this, 193);
    }
}
