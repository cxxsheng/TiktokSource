package com.ss.android.ugc.aweme.search.dynamic.business.vh;

import X.C893560Yul;
import X.C938603ev;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.ui.SearchContainerConfigProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes15.dex */
public final class SearchHorizontalCard extends C893560Yul {
    public static final /* synthetic */ int q = 0;
    public final Lazy p;

    @Override // X.C893560Yul, X.InterfaceC887500Ykz
    public final void onViewRecycled() throws JSONException {
        this.i.onViewRecycled();
    }

    @Override // X.C893560Yul
    public final void s2() {
        SearchDynamicPatch dynamicPatch;
        Object value = this.p.getValue();
        DynamicCardData dynamicCardData = this.j;
        if (dynamicCardData != null) {
            dynamicPatch = dynamicCardData.getDynamicPatch();
        } else {
            dynamicPatch = null;
        }
        value.getClass();
        Pair pairYk1 = SearchContainerConfigProvider.Yk1(dynamicPatch);
        int iIntValue = ((Number) pairYk1.getFirst()).intValue();
        if (iIntValue > 0) {
            this.itemView.setMinimumWidth((int) C938603ev.LIZ(iIntValue));
        }
        int iIntValue2 = ((Number) pairYk1.getSecond()).intValue();
        if (iIntValue2 > 0) {
            this.itemView.setMinimumHeight((int) C938603ev.LIZ(iIntValue2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHorizontalCard(DynamicCardContext cardContext) {
        super(cardContext);
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 973));
    }
}
