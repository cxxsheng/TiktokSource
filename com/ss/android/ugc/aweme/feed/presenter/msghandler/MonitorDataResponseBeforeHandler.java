package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.C140Z;
import X.C1674180tYj;
import X.C1675600tb1;
import X.C1B2O;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardLinkType;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardStatus;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.json.JSONException;

/* loaded from: classes17.dex */
public final class MonitorDataResponseBeforeHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) throws JSONException {
        traverseResponseData(interfaceC1020340cY9.request().LIZ, interfaceC1020340cY9.LIZIZ());
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    private final void traverseResponseData(FeedItemList feedItemList, C1020630cYc c1020630cYc) throws JSONException {
        List<Aweme> items;
        String eventType;
        C1B2O c1b2o;
        if (feedItemList != null && (items = feedItemList.getItems()) != null && (r5 = items.iterator()) != null) {
            Fragment fragment = c1020630cYc.b;
            if ((fragment instanceof C140Z) && (c1b2o = (C1B2O) fragment) != null) {
                eventType = c1b2o.getEventType();
            } else {
                eventType = null;
            }
            AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
            int i = c1020630cYc.e;
            alienCardTemplateManager.getClass();
            Set<String> set = C1675600tb1.LIZ;
            if (i == 0 || i == 1 || i == 21) {
                AlienCardTemplateManager.LJIILIIL = 1;
            } else {
                AlienCardTemplateManager.LJIILIIL++;
            }
            if (i == 0) {
                AlienCardTemplateManager.LJIILJJIL++;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleOnGetBatch: pullType: ");
            sb.append(i);
            sb.append(", globalFeedBatchTimes: ");
            sb.append(AlienCardTemplateManager.LJIILJJIL);
            sb.append(", feedBatchTimes: ");
            sb.append(AlienCardTemplateManager.LJIILIIL);
            String strRelease = StringBuilderCache.release(sb);
            alienCardTemplateManager.getClass();
            AlienCardTemplateManager.LJJI(null, strRelease, "homepage_hot");
            int i2 = -1;
            for (Aweme aweme : items) {
                i2++;
                C1674180tYj.LIZIZ(aweme, FetchV3Method.METHOD_GET);
                AlienCardTemplateManager alienCardTemplateManager2 = AlienCardTemplateManager.LIZ;
                LogPbBean logPb = feedItemList.getLogPb();
                Fragment fragment2 = c1020630cYc.b;
                Integer numValueOf = Integer.valueOf(i2);
                alienCardTemplateManager2.getClass();
                AlienCardTemplateManager.LJIILLIIL(aweme, eventType, logPb, "feed", fragment2, numValueOf);
                C1674180tYj.LIZLLL(aweme, FetchV3Method.METHOD_GET);
                if (aweme.getAwemeType() == 140) {
                    DCardServiceImpl.LJIJ().LJII(LifeServiceCardStatus.RECEIVE_CARD, aweme, eventType, LifeServiceCardLinkType.FROM_FEED, null);
                }
            }
        }
    }
}
