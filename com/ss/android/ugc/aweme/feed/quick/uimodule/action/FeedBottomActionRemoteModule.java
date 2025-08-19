package com.ss.android.ugc.aweme.feed.quick.uimodule.action;

import com.ss.android.ugc.aweme.kiwi.model.QModel;

/* loaded from: classes13.dex */
public abstract class FeedBottomActionRemoteModule extends FeedBottomActionBaseModule {
    public abstract float LJJIJIIJI(QModel qModel);

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 0;
    }

    @Override // X.InterfaceC816630Vty
    public final float LIZLLL(QModel qModel) {
        return LJJIJIIJI(qModel);
    }
}
