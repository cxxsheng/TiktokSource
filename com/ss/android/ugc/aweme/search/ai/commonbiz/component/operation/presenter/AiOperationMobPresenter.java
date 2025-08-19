package com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.presenter;

import X.AbstractC1208900hSH;
import X.C1184790gpO;
import X.C1208590hRm;
import X.C1208690hRw;
import X.C1208840hSB;
import X.C1208870hSE;
import X.InterfaceC1208750hS2;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.presenter.AiOperationMobPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchFeedBackModuleShowEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchResultShowEvent;
import com.ss.android.ugc.aweme.search.component.framework.viewmodel.ComponentAttachState;
import com.ss.android.ugc.aweme.search.module.OperationType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiOperationMobPresenter<S> extends AbstractC1208900hSH<S, C1208870hSE, C1208690hRw> {
    public final Lazy f;
    public final C1208840hSB g;

    @Override // com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1184790gpO<ComponentAttachState> c1184790gpO;
        super.onUnBind();
        C1208590hRm c1208590hRm = (C1208590hRm) this.f.getValue();
        if (c1208590hRm != null && (c1184790gpO = c1208590hRm.a) != null) {
            c1184790gpO.removeObserver(this.g);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter
    public final void U(Object moduleModel) {
        C1184790gpO<ComponentAttachState> c1184790gpO;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        C1208590hRm c1208590hRm = (C1208590hRm) this.f.getValue();
        if (c1208590hRm != null && (c1184790gpO = c1208590hRm.a) != null) {
            c1184790gpO.observe(getQContext().lifecycleOwner(), this.g);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0hSB] */
    public AiOperationMobPresenter(InterfaceC1208750hS2<S, C1208870hSE> modelProvider, C1208690hRw config) {
        super(modelProvider, config);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiOperationMobPresenter) this, 496));
        this.g = new Observer(this) { // from class: X.0hSB
            public final /* synthetic */ AiOperationMobPresenter<S> a;

            {
                this.a = this;
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Map<String, Object> map;
                Map<String, Object> map2;
                Map<String, Object> map3;
                Map<String, Object> map4;
                Map<String, Object> map5;
                Map<String, Object> map6;
                Map<String, Object> map7;
                Set<OperationType> set;
                if (obj == ComponentAttachState.ATTACHED) {
                    AbstractC1208900hSH abstractC1208900hSH = this.a;
                    abstractC1208900hSH.getClass();
                    SearchResultShowEvent searchResultShowEvent = new SearchResultShowEvent();
                    C1208870hSE c1208870hSE = (C1208870hSE) abstractC1208900hSH.b;
                    Map<String, Object> map8 = null;
                    if (c1208870hSE != null) {
                        map = c1208870hSE.h;
                    } else {
                        map = null;
                    }
                    searchResultShowEvent.LJJ(map, false);
                    C1208870hSE c1208870hSE2 = (C1208870hSE) abstractC1208900hSH.b;
                    if (c1208870hSE2 != null) {
                        map2 = c1208870hSE2.i;
                    } else {
                        map2 = null;
                    }
                    searchResultShowEvent.LJJIIZ(map2);
                    searchResultShowEvent.post();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(((C1208690hRw) abstractC1208900hSH.e).b);
                    C1208870hSE c1208870hSE3 = (C1208870hSE) abstractC1208900hSH.b;
                    if (c1208870hSE3 != null && (set = c1208870hSE3.e) != null) {
                        arrayList.removeAll(set);
                    }
                    OperationType operationType = OperationType.SHARE;
                    if (arrayList.contains(operationType)) {
                        arrayList.remove(operationType);
                        SearchResultShowEvent searchResultShowEvent2 = new SearchResultShowEvent();
                        String type = C1208860hSD.LIZ(operationType);
                        Intrinsics.checkNotNullParameter(type, "type");
                        searchResultShowEvent2.LJJI("button_type", type);
                        C1208870hSE c1208870hSE4 = (C1208870hSE) abstractC1208900hSH.b;
                        if (c1208870hSE4 != null) {
                            map6 = c1208870hSE4.j;
                        } else {
                            map6 = null;
                        }
                        searchResultShowEvent2.LJJIIZ(map6);
                        C1208870hSE c1208870hSE5 = (C1208870hSE) abstractC1208900hSH.b;
                        if (c1208870hSE5 != null) {
                            map7 = c1208870hSE5.h;
                        } else {
                            map7 = null;
                        }
                        searchResultShowEvent2.LJJ(map7, false);
                        searchResultShowEvent2.post();
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        OperationType operationType2 = (OperationType) it.next();
                        SearchResultShowEvent searchResultShowEvent3 = new SearchResultShowEvent();
                        String type2 = C1208860hSD.LIZ(operationType2);
                        Intrinsics.checkNotNullParameter(type2, "type");
                        searchResultShowEvent3.LJJI("button_type", type2);
                        C1208870hSE c1208870hSE6 = (C1208870hSE) abstractC1208900hSH.b;
                        if (c1208870hSE6 != null) {
                            map4 = c1208870hSE6.i;
                        } else {
                            map4 = null;
                        }
                        searchResultShowEvent3.LJJIIZ(map4);
                        C1208870hSE c1208870hSE7 = (C1208870hSE) abstractC1208900hSH.b;
                        if (c1208870hSE7 != null) {
                            map5 = c1208870hSE7.h;
                        } else {
                            map5 = null;
                        }
                        searchResultShowEvent3.LJJ(map5, false);
                        searchResultShowEvent3.post();
                    }
                    SearchFeedBackModuleShowEvent searchFeedBackModuleShowEvent = new SearchFeedBackModuleShowEvent();
                    C1208870hSE c1208870hSE8 = (C1208870hSE) abstractC1208900hSH.b;
                    if (c1208870hSE8 != null) {
                        map3 = c1208870hSE8.i;
                    } else {
                        map3 = null;
                    }
                    searchFeedBackModuleShowEvent.LJJIIZ(map3);
                    C1208870hSE c1208870hSE9 = (C1208870hSE) abstractC1208900hSH.b;
                    if (c1208870hSE9 != null) {
                        map8 = c1208870hSE9.h;
                    }
                    searchFeedBackModuleShowEvent.LJJ(map8, false);
                    searchFeedBackModuleShowEvent.post();
                }
            }
        };
    }
}
