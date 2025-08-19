package com.ss.android.ugc.aweme.o.c2feed.core.callback;

import android.util.Range;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;

/* loaded from: classes42.dex */
public interface IC2DisplayListener extends OIDisplayListener {
    String getDisplayItemKey(C2Model c2Model);

    void onCardDisplay(CardContextState cardContextState, C2ItemViewHolder c2ItemViewHolder);

    void onCardDisplayRange(Range<Float> range, C2ItemViewHolder c2ItemViewHolder);

    void onCardGone(CardContextState cardContextState, C2ItemViewHolder c2ItemViewHolder);

    void onCardInvisiblePercent(float f, C2ItemViewHolder c2ItemViewHolder);

    void onCardVisiblePercent(float f, C2ItemViewHolder c2ItemViewHolder);
}
