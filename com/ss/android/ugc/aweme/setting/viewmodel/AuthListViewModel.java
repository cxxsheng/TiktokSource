package com.ss.android.ugc.aweme.setting.viewmodel;

import X.C0DWW;
import X.C0DZA;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.jedi.arch.ext.list.LoadStrategyKt;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.ss.android.ugc.aweme.setting.model.AuthInfoModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS58S1000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes53.dex */
public final class AuthListViewModel extends JediViewModel<AuthInfoState> {
    public final C0DZA a = new C0DZA();
    public final ListMiddleware<AuthInfoState, AuthInfoModel, Payload> b = new ListMiddleware<>(new ALambdaS891S0100000_7(this, 548), (Function1) null, new ALambdaS939S0100000_2(this, 69), LoadStrategyKt.LIZ());

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new AuthInfoState(new ListState(new Payload(true, 0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
        ListMiddleware<AuthInfoState, AuthInfoModel, Payload> listMiddleware = this.b;
        listMiddleware.inject(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.setting.viewmodel.AuthListViewModel$bind$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AuthInfoState) obj).getListState();
            }
        }, AFLambdaS420S0000000_7.get$arr$(38));
        bindMiddleware(listMiddleware);
        this.b.refresh();
    }

    public final void Yk1(String clientKey) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        setState(new ALambdaS58S1000000_7(clientKey, 14));
    }
}
