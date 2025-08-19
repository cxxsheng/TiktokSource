package com.ss.android.ugc.aweme.feed.presenter.handler.refresh;

import X.AbstractC1020580cYX;
import X.C1020630cYc;
import X.InterfaceC1020340cY9;
import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchGroupHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes17.dex */
public final class RefreshFromFetchListHandler extends RecommendFeedFetchGroupHandler {
    public final int count;

    public RefreshFromFetchListHandler(int i) {
        super(false);
        this.count = i;
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup
    public Object handleSelf(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        Bundle bundle;
        AbstractC1020580cYX abstractC1020580cYXRequest = interfaceC1020340cY9.request();
        if (!TextUtils.isEmpty(abstractC1020580cYXRequest.LJ)) {
            bundle = new Bundle();
            bundle.putString("gd_label", abstractC1020580cYXRequest.LJ);
        } else {
            bundle = null;
        }
        abstractC1020580cYXRequest.LJII = bundle;
        abstractC1020580cYXRequest.LJIIL = this.count;
        abstractC1020580cYXRequest.LJFF = 0;
        return Unit.INSTANCE;
    }
}
