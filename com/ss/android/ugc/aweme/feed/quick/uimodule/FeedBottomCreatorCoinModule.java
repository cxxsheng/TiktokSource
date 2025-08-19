package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1102690egy;
import X.C21577819Px;
import X.C21621719cq;
import Y.ACallableS13S0210000_25;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomCreatorCoinPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.campaign.coin.task.digg.CoinFriendDiggTaskServiceImpl;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS150S1100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FeedBottomCreatorCoinModule extends FeedBottomBaseModule {
    public FeedBottomCreatorCoinPresenter d;
    public final HashMap<String, Boolean> e;
    public Function2<? super C1102690egy, ? super Boolean, Unit> f;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomCreatorCoinModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        FeedBottomCreatorCoinPresenter feedBottomCreatorCoinPresenter = new FeedBottomCreatorCoinPresenter();
        this.d = feedBottomCreatorCoinPresenter;
        return feedBottomCreatorCoinPresenter;
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJJIZ;
    }

    public FeedBottomCreatorCoinModule() {
        super((Object) null);
        this.e = new HashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final int LJJ(QModel qModel) {
        return super.LJJ(qModel);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        String uid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        if (C21621719cq.LJIILLIIL(aweme)) {
            return 8;
        }
        User author = aweme.getAuthor();
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId())) {
            ALog.d("CreatorFCoin", "uid is the same, can visible");
            final String aid = aweme.getAid();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AccountProxyService.userService().getCurUserId());
            sb.append(aid);
            final String strRelease = StringBuilderCache.release(sb);
            if (strRelease == null) {
                strRelease = "";
            }
            this.f = new Function2<C1102690egy, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomCreatorCoinModule$determineShouldShowBar$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C1102690egy c1102690egy, Boolean bool) {
                    C1102690egy it = c1102690egy;
                    boolean zBooleanValue = bool.booleanValue();
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (it.LIZLLL().contains(aid)) {
                        FeedBottomCreatorCoinModule feedBottomCreatorCoinModule = this;
                        feedBottomCreatorCoinModule.getClass();
                        Task.call(new ACallableS13S0210000_25(it, feedBottomCreatorCoinModule, zBooleanValue, 0), Task.UI_THREAD_EXECUTOR);
                        this.e.put(strRelease, Boolean.TRUE);
                    }
                    return Unit.INSTANCE;
                }
            };
            CoinFriendDiggTaskServiceImpl.LJI().LJ(aid, new ALambdaS150S1100000_25(this, strRelease, 2), this.f);
        }
        return 8;
    }
}
