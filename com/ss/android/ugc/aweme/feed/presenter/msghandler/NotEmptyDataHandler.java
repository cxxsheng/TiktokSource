package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.handler.TetrisHandlerGroup;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NotEmptyDataHandler extends TetrisHandlerGroup<C1020750cYo<FeedItemList>, C1020630cYc> {
    public boolean mCouldClear;

    public NotEmptyDataHandler() {
        super(false);
    }

    public final void setMCouldClear(boolean z) {
        this.mCouldClear = z;
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup, X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return !chain.LIZIZ().isNewDataEmpty();
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup
    public Object handleSelf(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        List<Aweme> items;
        List<Aweme> items2;
        List<Aweme> items3;
        IAwemeService iAwemeServiceLJIJI;
        C1020630cYc c1020630cYcLIZIZ = interfaceC1020340cY9.LIZIZ();
        FeedItemList feedItemList = interfaceC1020340cY9.request().LIZ;
        if (this.mCouldClear && c1020630cYcLIZIZ.getListQueryType() == 2) {
            Intrinsics.checkNotNull(feedItemList);
            if (feedItemList.isRefreshClear() && (items = c1020630cYcLIZIZ.getItems()) != null && !items.isEmpty()) {
                FeedItemList data = c1020630cYcLIZIZ.getData();
                if (data != null && (items3 = data.getItems()) != null && (iAwemeServiceLJIJI = AwemeService.LJIJI()) != null) {
                    iAwemeServiceLJIJI.LIZ(new ArrayList(items3));
                }
                FeedItemList data2 = c1020630cYcLIZIZ.getData();
                if (data2 != null && (items2 = data2.getItems()) != null) {
                    items2.clear();
                }
            }
        }
        return Unit.INSTANCE;
    }
}
