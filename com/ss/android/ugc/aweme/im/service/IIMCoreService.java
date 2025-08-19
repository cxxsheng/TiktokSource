package com.ss.android.ugc.aweme.im.service;

import android.content.Context;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;

/* loaded from: classes42.dex */
public interface IIMCoreService {
    Class<? extends CommonPageFragment> getMessageFragmentClz();

    float getScale();

    boolean isIMAirplaneEnable();

    boolean isImNewTitleBarEnablePlus();

    boolean isInMessageList();

    Context wrapZoomContext(Context context);
}
