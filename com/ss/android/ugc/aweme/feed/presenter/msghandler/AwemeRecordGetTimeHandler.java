package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020440cYJ;
import X.C1020630cYc;
import X.C1020750cYo;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedCheckUidOpt;
import com.ss.android.ugc.aweme.handler.TetrisHandlerGroup;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;

/* loaded from: classes17.dex */
public final class AwemeRecordGetTimeHandler extends TetrisHandlerGroup<C1020750cYo<FeedItemList>, C1020630cYc> {
    public static final C1020440cYJ Companion = new Object() { // from class: X.0cYJ
    };

    public AwemeRecordGetTimeHandler() {
        super(true);
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup, X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        List<Aweme> items;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String curUserId = interfaceC1020340cY9.LIZIZ().getmUid();
        if (StringExtKt.isNotNullOrEmpty(curUserId)) {
            curUserId = AccountProxyService.userService().getCurUserId();
        }
        FeedItemList feedItemList = interfaceC1020340cY9.request().LIZ;
        if (feedItemList != null && (items = feedItemList.getItems()) != null) {
            for (Aweme aweme : items) {
                aweme.putOtherParams("data_get_time", Boxing.boxLong(jCurrentTimeMillis));
                if (StringExtKt.isNotNullOrEmpty(curUserId) && ((Boolean) FeedCheckUidOpt.LIZ.getValue()).booleanValue()) {
                    aweme.putOtherParams("data_get_uid", curUserId);
                }
            }
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
