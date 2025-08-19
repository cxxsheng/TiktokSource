package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020740cYn;
import X.C1020750cYo;
import X.C1021250cZc;
import X.C1674180tYj;
import X.C1675600tb1;
import X.C938320aPr;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateViewModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTemplateDownGradeSetting;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardInsertType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.json.JSONException;

/* loaded from: classes17.dex */
public final class MonitorDataResponseAfterHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    private final void traverseAlienTemplateCard(FeedItemList feedItemList, C1020630cYc c1020630cYc) throws JSONException {
        List<Aweme> items;
        Integer numValueOf;
        FeedEventCardInfo feedEventCardInfo;
        if (feedItemList == null || (items = feedItemList.getItems()) == null || (r6 = items.iterator()) == null) {
            return;
        }
        for (Aweme aweme : items) {
            Set<String> set = C1675600tb1.LIZ;
            if (C1675600tb1.LIZLLL(aweme)) {
                C1674180tYj.LIZJ(aweme);
                Fragment fragment = c1020630cYc.b;
                List<Aweme> items2 = c1020630cYc.getItems();
                String str = null;
                if (items2 != null) {
                    numValueOf = Integer.valueOf(items2.indexOf(aweme));
                } else {
                    numValueOf = null;
                }
                AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
                alienCardTemplateManager.getClass();
                AlienCardTemplateManager.LJJIIJZLJL(aweme);
                if (C1021250cZc.LIZ(aweme)) {
                    if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null) {
                        str = feedEventCardInfo.businessId;
                    }
                    AlienCardTemplateManager.LJJIIJ(aweme, str, "FeedApi", fragment);
                }
                AlienCardTemplateManager.LJJIII(fragment, aweme, numValueOf, AlienCardInsertType.FEED);
                alienCardTemplateManager.getClass();
                AlienCardTemplateManager.LJJI(aweme, "onRefresh: after handle", "homepage_hot");
                C1674180tYj.LJ(aweme);
            }
        }
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) throws JSONException {
        final List<Aweme> items;
        FeedItemList feedItemList = interfaceC1020340cY9.request().LIZ;
        C1020630cYc c1020630cYcLIZIZ = interfaceC1020340cY9.LIZIZ();
        if (!AlienCardTemplateDownGradeSetting.LIZ()) {
            traverseAlienTemplateCard(feedItemList, c1020630cYcLIZIZ);
            AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
            Fragment fragment = c1020630cYcLIZIZ.b;
            if (feedItemList != null) {
                items = feedItemList.getItems();
            } else {
                items = null;
            }
            final Integer numBoxInt = Boxing.boxInt(c1020630cYcLIZIZ.getListQueryType());
            alienCardTemplateManager.getClass();
            final AlienCardTemplateViewModel alienCardTemplateViewModelLJIIL = AlienCardTemplateManager.LJIIL(fragment);
            if (alienCardTemplateViewModelLJIIL != null) {
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.0ccZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveData liveData = (LiveData) alienCardTemplateViewModelLJIIL.e.getValue();
                        C1023090cca c1023090cca = new C1023090cca();
                        List<Aweme> list = items;
                        Integer num = numBoxInt;
                        c1023090cca.LIZ = list;
                        c1023090cca.LIZIZ = num;
                        liveData.setValue(c1023090cca);
                    }
                });
            }
        }
        if (C1020740cYn.LIZJ(interfaceC1020340cY9.request())) {
            C938320aPr.LIZIZ.LIZIZ(feedItemList, 31);
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
