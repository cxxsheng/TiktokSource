package com.ss.android.ugc.aweme.tools.infini.effect.panel;

import X.C03HF;
import X.C0RGC;
import X.C1826230xVy;
import X.InterfaceC1826030xVe;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.sticker.generic.search.view.SearchGenericEffectTabView;
import com.ss.android.ugc.aweme.sticker.generic.search.view.SearchGenericEffectViewContainer;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericCategoryView;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericEffectCategoryViewProvider;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class InfiniGenericEffectPanelComponent$_sceneActions$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniGenericEffectPanelComponent$_sceneActions$2$1(Object obj) {
        super(0, obj, C1826230xVy.class, "onPanelShow", "onPanelShow()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        SearchGenericEffectTabView searchGenericEffectTabView;
        SearchGenericEffectViewContainer searchStickerViewContainer;
        LiveData<SearchPropMobEvent> liveDataObserverSearchMobEvent;
        LiveData<SearchPropMobEvent> liveDataObserverSearchMobEvent2;
        C1826230xVy c1826230xVy = (C1826230xVy) this.receiver;
        c1826230xVy.A0().setShowStartTime(System.currentTimeMillis());
        C0RGC stickerSearchView = c1826230xVy.N0().LLJJIJIL().getStickerSearchView();
        if (stickerSearchView != null && (liveDataObserverSearchMobEvent2 = stickerSearchView.observerSearchMobEvent()) != null) {
            liveDataObserverSearchMobEvent2.observe(c1826230xVy, new C03HF(new ALambdaS920S0100000_36(c1826230xVy, 541)));
        }
        InterfaceC1826030xVe interfaceC1826030xVe = (InterfaceC1826030xVe) c1826230xVy.f3781O.getValue();
        if (interfaceC1826030xVe != null) {
            interfaceC1826030xVe.LIZIZ(c1826230xVy.N0().LLJJIJIL().ye());
        }
        IGenericCategoryView iGenericCategoryView = ((IGenericEffectCategoryViewProvider) c1826230xVy.P.getValue()).get("Search");
        if ((iGenericCategoryView instanceof SearchGenericEffectTabView) && (searchGenericEffectTabView = (SearchGenericEffectTabView) iGenericCategoryView) != null && (searchStickerViewContainer = searchGenericEffectTabView.getSearchStickerViewContainer()) != null && (liveDataObserverSearchMobEvent = searchStickerViewContainer.observerSearchMobEvent()) != null) {
            liveDataObserverSearchMobEvent.observe(c1826230xVy, new C03HF(new ALambdaS920S0100000_36(c1826230xVy, 542)));
        }
    }
}
