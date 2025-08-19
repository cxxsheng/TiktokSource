package com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea;

import android.view.View;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface ChatBottomApi extends ExposeApi {
    void changeBgByRef(int i);

    void changeRefContainerVisibility(int i);

    View getRoot();

    void setDividerVisibility(int i);
}
