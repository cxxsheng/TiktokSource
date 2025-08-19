package com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.presenter;

import X.AbstractC870630Xys;
import X.C1219990hkA;
import X.C863140Xmn;
import X.C863150Xmo;
import X.InterfaceC864550Xp4;
import Y.AObjectS159S0100000_21;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.CardLifeCycle;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AvatarMobEventPresenter extends AbstractC870630Xys<SearchCardParams, C863150Xmo> {
    public final Lazy d;
    public final AObjectS159S0100000_21 e;
    public final AObjectS159S0100000_21 f;

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        super.onUnBind();
        CardLifeCycle cardLifeCycle = (CardLifeCycle) this.d.getValue();
        if (cardLifeCycle != null && (qArchLiveData = cardLifeCycle.a) != null) {
            qArchLiveData.removeObserver(this.e);
        }
        C863140Xmn c863140Xmn = (C863140Xmn) getQContext().vmOfManager(C863140Xmn.class);
        if (c863140Xmn != null) {
            c863140Xmn.a.removeObserver(this.f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarMobEventPresenter(InterfaceC864550Xp4<SearchCardParams, C863150Xmo> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 332));
        this.e = new AObjectS159S0100000_21(this, 155);
        this.f = new AObjectS159S0100000_21(this, 156);
    }

    @Override // X.AbstractC870630Xys
    public final void T(C863150Xmo moduleModel) {
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData2;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        if (C1219990hkA.LIZ) {
            CardLifeCycle cardLifeCycle = (CardLifeCycle) this.d.getValue();
            if (cardLifeCycle != null && (qArchLiveData2 = cardLifeCycle.a) != null) {
                qArchLiveData2.observe(getQContext().lifecycleOwner(), this.e, true);
            }
        } else {
            CardLifeCycle cardLifeCycle2 = (CardLifeCycle) this.d.getValue();
            if (cardLifeCycle2 != null && (qArchLiveData = cardLifeCycle2.a) != null) {
                qArchLiveData.observe(getQContext().lifecycleOwner(), this.e);
            }
        }
        C863140Xmn c863140Xmn = (C863140Xmn) getQContext().vmOfManager(C863140Xmn.class);
        if (c863140Xmn != null) {
            c863140Xmn.a.observe(getQContext().lifecycleOwner(), this.f);
        }
    }
}
