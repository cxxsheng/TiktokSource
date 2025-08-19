package com.ss.android.ugc.aweme.mix.flow;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RecCompilationFlowSet extends FlowAwemeSet {
    public final String LJ;

    public RecCompilationFlowSet() {
        this(null);
    }

    public RecCompilationFlowSet(String str) {
        super((AnonymousClass1) new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.mix.flow.RecCompilationFlowSet.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Aweme aweme) {
                Aweme it = aweme;
                Intrinsics.checkNotNullParameter(it, "it");
                String aid = it.getAid();
                if (aid == null) {
                    return "";
                }
                return aid;
            }
        });
        this.LJ = str;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet, X.C554370Lhw
    public final void LIZLLL(List<Aweme> list) {
        String str;
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Aweme aweme = (Aweme) obj;
            List<Aweme> list2 = aweme.recommendCompilationList;
            if (list2 != null && !list2.isEmpty()) {
                MixStruct mixInfo = aweme.getMixInfo();
                if (mixInfo != null) {
                    str = mixInfo.mixId;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, this.LJ)) {
                    arrayList.add(obj);
                }
            }
        }
    }
}
