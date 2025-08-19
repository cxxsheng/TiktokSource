package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar;

import X.C1721670unK;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.List;

/* loaded from: classes29.dex */
public interface ActionBarApi extends ExposeApi {
    void forceClose();

    void forceCloseBigCard();

    LiveData<List<C1721670unK>> getActionBarDataStatus();

    void showBigCard();
}
