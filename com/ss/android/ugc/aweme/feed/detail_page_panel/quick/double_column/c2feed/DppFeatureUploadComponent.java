package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.c2feed;

import X.C0ME3;
import X.C1B63;
import X.C1B8J;
import X.C1B9R;
import X.C1B9S;
import X.C21629519e6;
import X.C569080MDn;
import X.InterfaceC1231840i3H;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.C2FeedBaseViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import java.util.List;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class DppFeatureUploadComponent extends C1B8J implements InterfaceC1231840i3H {
    public final boolean b;
    public final Aweme c;

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        SearchEntranceService.INSTANCE.getSearchC2VariableCollector().LJI(getEventType());
    }

    @Override // X.C1B8J
    public final void onResume() {
        SearchEntranceService.INSTANCE.getSearchC2VariableCollector().LIZJ(getEventType());
    }

    public final String getEventType() {
        String aid;
        if (this.b) {
            C1B9S searchC2VariableCollector = SearchEntranceService.INSTANCE.getSearchC2VariableCollector();
            String strLIZ = C569080MDn.LIZ(LJIILIIL());
            Aweme aweme = this.c;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            return searchC2VariableCollector.LIZ(strLIZ, aid);
        }
        return C569080MDn.LIZ(LJIILIIL());
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
        List<C2ItemViewHolder> listLJI;
        C2FeedBaseViewHolder c2FeedBaseViewHolder;
        Aweme aweme;
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (listLJI = c1b63.LJI()) != null) {
            for (C2ItemViewHolder c2ItemViewHolder : listLJI) {
                if ((c2ItemViewHolder instanceof C2FeedBaseViewHolder) && (c2FeedBaseViewHolder = (C2FeedBaseViewHolder) c2ItemViewHolder) != null && (aweme = c2FeedBaseViewHolder.h.b) != null && (C21629519e6.LJJJIL(aweme) || C21629519e6.LJJLIIJ(aweme))) {
                    String aid = aweme.getAid();
                    if (aid != null) {
                        SearchEntranceService.INSTANCE.getSearchC2VariableCollector().LIZIZ(getEventType(), aid);
                    }
                }
            }
        }
    }

    public DppFeatureUploadComponent(Aweme aweme, boolean z) {
        this.b = z;
        this.c = aweme;
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1B9R.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 413));
    }
}
