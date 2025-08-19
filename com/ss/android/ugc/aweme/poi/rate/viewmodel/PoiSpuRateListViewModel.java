package com.ss.android.ugc.aweme.poi.rate.viewmodel;

import X.C0DWW;
import X.C20778616Cn;
import X.C20799216Kl;
import X.C20799516Ko;
import X.C411310Fxm;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.ss.android.ugc.aweme.poi.rate.api.PoiRateAwemeResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS457S0000000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes38.dex */
public final class PoiSpuRateListViewModel extends JediViewModel<PoiSpuRateListState> {
    public boolean a;
    public final List<C411310Fxm> b = new ArrayList();
    public final C20799216Kl c = new C20799216Kl();
    public final ListMiddleware<PoiSpuRateListState, C20778616Cn, C20799516Ko> d = new ListMiddleware<>(12, new ALambdaS926S0100000_42(this, 435), new ALambdaS926S0100000_42(this, 437), (Function2) null);

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.c.release();
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        ListMiddleware<PoiSpuRateListState, C20778616Cn, C20799516Ko> listMiddleware = this.d;
        listMiddleware.inject(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.poi.rate.viewmodel.PoiSpuRateListViewModel$onStart$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((PoiSpuRateListState) obj).getListState();
            }
        }, AFLambdaS457S0000000_42.get$arr$(23));
        bindMiddleware(listMiddleware);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new PoiSpuRateListState("", "", 1, new PoiRateAwemeResponse(new ArrayList(), "0.0", 0L, 1, 0, 1), new ListState(new C20799516Ko(0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)));
    }

    public final List<C20778616Cn> Yk1(PoiRateAwemeResponse poiRateAwemeResponse, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (z) {
            arrayList.clear();
        }
        if (!poiRateAwemeResponse.LJJLIIJ().isEmpty()) {
            for (C411310Fxm c411310Fxm : poiRateAwemeResponse.LJJLIIJ()) {
                C20778616Cn c20778616Cn = new C20778616Cn();
                c20778616Cn.LIZ = c411310Fxm;
                if (c411310Fxm.LIZ() != null) {
                    c20778616Cn.LIZJ = 0;
                    arrayList2.add(c20778616Cn);
                    ((ArrayList) this.b).add(c411310Fxm);
                } else {
                    c20778616Cn.LIZJ = 1;
                    arrayList3.add(c20778616Cn);
                }
            }
        }
        if (!this.a) {
            arrayList.addAll(arrayList2);
        }
        if (!arrayList3.isEmpty()) {
            if (!this.a) {
                C20778616Cn c20778616Cn2 = new C20778616Cn();
                c20778616Cn2.LIZJ = 2;
                c20778616Cn2.LIZIZ = poiRateAwemeResponse.LJJLIIIJLLLLLLLZ();
                arrayList.add(c20778616Cn2);
            }
            this.a = true;
            arrayList.addAll(arrayList3);
        }
        poiRateAwemeResponse.LJJLJ(this.b);
        setState(new ALambdaS926S0100000_42(poiRateAwemeResponse, 433));
        return arrayList;
    }
}
