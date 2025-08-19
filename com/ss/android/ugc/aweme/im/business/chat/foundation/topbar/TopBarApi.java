package com.ss.android.ugc.aweme.im.business.chat.foundation.topbar;

import X.C1709270uTK;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface TopBarApi extends ExposeApi {
    CardView getCardView();

    LiveData<Integer> getExpandStatus();

    LiveData<Boolean> getShowStatus();

    void initCardView();

    void setCardViewParams(C1709270uTK c1709270uTK, int i);

    int topBarHeight();
}
