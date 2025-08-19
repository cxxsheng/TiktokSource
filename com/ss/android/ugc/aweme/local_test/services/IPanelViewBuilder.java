package com.ss.android.ugc.aweme.local_test.services;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.local_test.services.PanelItemInfo;

/* loaded from: classes20.dex */
public interface IPanelViewBuilder<INFO extends PanelItemInfo> {
    View buildView(Context context);

    INFO initPanelInfo();
}
