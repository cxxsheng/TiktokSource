package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data;

import X.C0Z4V;
import X.C0ZHB;
import X.C0ZHL;
import X.C1197360h9f;
import X.C1205140hMD;
import X.InterfaceC1197140h9J;
import X.InterfaceC1203780hK1;
import Y.AObjectS159S0100000_21;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS151S1100000_26;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiDataHolderModule extends BaseModule implements InterfaceC1203780hK1 {
    public final C0ZHB d;
    public final Lazy e;
    public final Lazy f;
    public final Set<Integer> g;

    @Override // X.InterfaceC1203780hK1
    public final SearchAiQueryData D() {
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 != null) {
            return aiDataHolderViewModelI0.b;
        }
        return null;
    }

    public final AiDataHolderViewModel I0() {
        return (AiDataHolderViewModel) this.e.getValue();
    }

    @Override // X.InterfaceC1203780hK1
    public final AiCardClientDataHolder LJLJLJ() {
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 != null) {
            return aiDataHolderViewModelI0.c;
        }
        return null;
    }

    @Override // X.InterfaceC1203780hK1
    public final void LLFF() {
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 != null) {
            aiDataHolderViewModelI0.d = true;
        }
    }

    @Override // X.InterfaceC1203780hK1
    public final MutableLiveData LLJJL() {
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 != null) {
            return aiDataHolderViewModelI0.e;
        }
        return null;
    }

    @Override // X.InterfaceC1203780hK1
    public final void clear() {
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 != null) {
            aiDataHolderViewModelI0.clear();
        }
    }

    @Override // X.InterfaceC1203780hK1
    public final List<AiCardClientDataHolder> i() {
        List<AiCardClientDataHolder> listAl1;
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 == null || (listAl1 = aiDataHolderViewModelI0.al1()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listAl1;
    }

    @Override // X.InterfaceC1203780hK1
    public final List<AiCardClientDataHolder> LLIILII() {
        List<AiCardClientDataHolder> listAl1;
        if (this.d.LIZ) {
            AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
            if (aiDataHolderViewModelI0 != null) {
                Set<Integer> tokenList = this.g;
                Intrinsics.checkNotNullParameter(tokenList, "tokenList");
                aiDataHolderViewModelI0.Yk1();
                ArrayList arrayList = new ArrayList();
                Iterator<Integer> it = tokenList.iterator();
                while (it.hasNext()) {
                    AiCardClientDataHolder aiCardClientDataHolder = aiDataHolderViewModelI0.a.get(Integer.valueOf(it.next().intValue()));
                    if (aiCardClientDataHolder != null) {
                        arrayList.add(aiCardClientDataHolder);
                    }
                }
                return arrayList;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        AiDataHolderViewModel aiDataHolderViewModelI02 = I0();
        if (aiDataHolderViewModelI02 == null || (listAl1 = aiDataHolderViewModelI02.al1()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listAl1;
    }

    @Override // X.InterfaceC1203780hK1
    public final void LLLLIL(Function1<? super AiCardClientDataHolder, Boolean> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 != null) {
            aiDataHolderViewModelI0.Zk1(func);
        }
    }

    @Override // X.InterfaceC1203780hK1
    public final boolean s0(Integer num) {
        if (this.d.LIZ) {
            return CollectionsKt___CollectionsKt.contains(this.g, num);
        }
        return true;
    }

    @Override // X.InterfaceC1203780hK1
    public final void LLJLILLLLZIIL(AiCardClientDataHolder data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 != null) {
            aiDataHolderViewModelI0.c = data;
            aiDataHolderViewModelI0.d = false;
        }
    }

    @Override // X.InterfaceC1203780hK1
    public final int getToken(String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 != null) {
            return aiDataHolderViewModelI0.el1(searchId);
        }
        return -1;
    }

    @Override // X.InterfaceC1203780hK1
    public final void v0(SearchAiQueryData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 != null) {
            aiDataHolderViewModelI0.b = data;
            aiDataHolderViewModelI0.c = data.getLocalData();
            aiDataHolderViewModelI0.d = false;
        }
    }

    public SearchAiDataHolderModule(C0ZHB config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.d = config;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 681));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 853));
        this.g = new LinkedHashSet();
    }

    @Override // X.InterfaceC1203780hK1
    public final AiCardClientDataHolder LJLIL(int i) {
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 != null) {
            return aiDataHolderViewModelI0.bl1(i);
        }
        return new AiCardClientDataHolder(-1, new C1197360h9f("", "", null, null, null, null, null, null, false, null, false, null, 4092), false, 33554428);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        C0Z4V c0z4v;
        C1205140hMD c1205140hMD;
        InterfaceC1197140h9J interfaceC1197140h9JLJIILL;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        if (this.d.LIZ && (c0z4v = (C0Z4V) this.f.getValue()) != null && (c1205140hMD = c0z4v.b) != null && (interfaceC1197140h9JLJIILL = c1205140hMD.LJIILL()) != null) {
            interfaceC1197140h9JLJIILL.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 332));
        }
    }

    @Override // X.InterfaceC1203780hK1
    public final void LLILII(LinkedHashMap<Integer, AiCardClientDataHolder> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 != null) {
            LinkedHashMap<Integer, AiCardClientDataHolder> linkedHashMap = aiDataHolderViewModelI0.a;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<Integer, AiCardClientDataHolder> entry : linkedHashMap.entrySet()) {
                if (!map.containsKey(entry.getKey())) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            aiDataHolderViewModelI0.a.clear();
            aiDataHolderViewModelI0.a.putAll(map);
            aiDataHolderViewModelI0.a.putAll(linkedHashMap2);
        }
    }

    @Override // X.InterfaceC1203780hK1
    public final void remove(String searchId) {
        String str;
        Integer numValueOf;
        Object data;
        FeedStructModel feedStructModel;
        BusinessDataItem businessDataItem;
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 != null) {
            AiCardClientDataHolder aiCardClientDataHolder = aiDataHolderViewModelI0.c;
            SearchAiQueryData searchAiQueryData = null;
            if (aiCardClientDataHolder != null) {
                str = aiCardClientDataHolder.c;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, searchId)) {
                AiCardClientDataHolder aiCardClientDataHolder2 = aiDataHolderViewModelI0.c;
                if (aiCardClientDataHolder2 != null) {
                    numValueOf = Integer.valueOf(aiCardClientDataHolder2.a);
                } else {
                    numValueOf = null;
                }
                AiCardClientDataHolder aiCardClientDataHolderDl1 = aiDataHolderViewModelI0.dl1(numValueOf, false);
                aiDataHolderViewModelI0.c = aiCardClientDataHolderDl1;
                if (aiCardClientDataHolderDl1 != null && (feedStructModel = aiCardClientDataHolderDl1.f) != null && (businessDataItem = feedStructModel.getBusinessDataItem()) != null) {
                    data = businessDataItem.getData();
                } else {
                    data = null;
                }
                if (data instanceof SearchAiQueryData) {
                    searchAiQueryData = (SearchAiQueryData) data;
                }
                aiDataHolderViewModelI0.b = searchAiQueryData;
                aiDataHolderViewModelI0.d = true;
            }
            CollectionsKt__MutableCollectionsKt.removeAll(aiDataHolderViewModelI0.a.entrySet(), new ALambdaS151S1100000_26(searchId, aiDataHolderViewModelI0, 8));
        }
    }

    @Override // X.InterfaceC1203780hK1
    public final void remove(int i) {
        Integer numValueOf;
        Object data;
        FeedStructModel feedStructModel;
        BusinessDataItem businessDataItem;
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 != null) {
            aiDataHolderViewModelI0.e.setValue(aiDataHolderViewModelI0.a.remove(Integer.valueOf(i)));
            AiCardClientDataHolder aiCardClientDataHolder = aiDataHolderViewModelI0.c;
            if (aiCardClientDataHolder != null && aiCardClientDataHolder.a == i) {
                SearchAiQueryData searchAiQueryData = null;
                if (aiCardClientDataHolder != null) {
                    numValueOf = Integer.valueOf(aiCardClientDataHolder.a);
                } else {
                    numValueOf = null;
                }
                AiCardClientDataHolder aiCardClientDataHolderDl1 = aiDataHolderViewModelI0.dl1(numValueOf, false);
                aiDataHolderViewModelI0.c = aiCardClientDataHolderDl1;
                if (aiCardClientDataHolderDl1 != null && (feedStructModel = aiCardClientDataHolderDl1.f) != null && (businessDataItem = feedStructModel.getBusinessDataItem()) != null) {
                    data = businessDataItem.getData();
                } else {
                    data = null;
                }
                if (data instanceof SearchAiQueryData) {
                    searchAiQueryData = (SearchAiQueryData) data;
                }
                aiDataHolderViewModelI0.b = searchAiQueryData;
                aiDataHolderViewModelI0.d = true;
            }
        }
    }

    @Override // X.InterfaceC1203780hK1
    public final boolean LJIILJJIL(AiCardClientDataHolder aiCardClientDataHolder, boolean z) {
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 != null) {
            return aiDataHolderViewModelI0.fl1(aiCardClientDataHolder, z);
        }
        return false;
    }

    @Override // X.InterfaceC1203780hK1
    public final AiCardClientDataHolder LLLFFI(Integer num, boolean z) {
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 != null) {
            return aiDataHolderViewModelI0.dl1(num, z);
        }
        return null;
    }

    @Override // X.InterfaceC1203780hK1
    public final AiCardClientDataHolder LLLLLJIL(String searchId, boolean z) {
        AiCardClientDataHolder aiCardClientDataHolderCl1;
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 == null || (aiCardClientDataHolderCl1 = aiDataHolderViewModelI0.cl1(searchId, z)) == null) {
            return new AiCardClientDataHolder(-1, new C1197360h9f("", "", null, null, null, null, null, null, false, null, false, null, 4092), true, 32505852);
        }
        return aiCardClientDataHolderCl1;
    }

    @Override // X.InterfaceC1203780hK1
    public final AiCardClientDataHolder q0(C1197360h9f config, boolean z, int i) {
        Intrinsics.checkNotNullParameter(config, "config");
        AiDataHolderViewModel aiDataHolderViewModelI0 = I0();
        if (aiDataHolderViewModelI0 != null) {
            aiDataHolderViewModelI0.Yk1();
            AiCardClientDataHolder aiCardClientDataHolder = new AiCardClientDataHolder(i, config, false, 33554428);
            if (z) {
                aiDataHolderViewModelI0.a.put(Integer.valueOf(aiCardClientDataHolder.a), aiCardClientDataHolder);
            }
            return aiCardClientDataHolder;
        }
        return new AiCardClientDataHolder(i, config, false, 33554428);
    }
}
