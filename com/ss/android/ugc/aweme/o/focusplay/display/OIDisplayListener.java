package com.ss.android.ugc.aweme.o.focusplay.display;

import X.C09HB;
import android.util.Range;
import android.view.View;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;

/* loaded from: classes42.dex */
public interface OIDisplayListener {
    float displayOffsetPercentB();

    float displayOffsetPercentL();

    float displayOffsetPercentR();

    float displayOffsetPercentT();

    String getDisplayItemKey();

    View getDisplaySensitiveView();

    float getInvisiblePercentThrottle();

    float getVisiblePercentThrottle();

    /* synthetic */ void onCardDisplay(CardContextState cardContextState, C09HB c09hb);

    void onCardDisplayRange(CardContextState cardContextState, Range<Float> range);

    /* synthetic */ void onCardGone(CardContextState cardContextState);

    void onCardInvisiblePercent(CardContextState cardContextState, float f);

    void onCardVisiblePercent(CardContextState cardContextState, float f);
}
