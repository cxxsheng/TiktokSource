package com.ss.android.ugc.aweme.im;

import android.content.Context;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.im.service.IIMCoreService;

/* loaded from: classes43.dex */
public class DefaultIMCoreService implements IIMCoreService {
    @Override // com.ss.android.ugc.aweme.im.service.IIMCoreService
    public final Class<? extends CommonPageFragment> getMessageFragmentClz() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMCoreService
    public final float getScale() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMCoreService
    public final boolean isIMAirplaneEnable() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMCoreService
    public final boolean isImNewTitleBarEnablePlus() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMCoreService
    public final boolean isInMessageList() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMCoreService
    public final Context wrapZoomContext(Context context) {
        return context;
    }
}
