package com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed;

import X.C1304530jwW;
import X.C1304540jwX;
import X.C1304650jwi;
import X.C1305620jyH;
import X.InterfaceC1304690jwm;
import Y.AConsumerS115S0100000_28;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeDotEvent;
import com.ss.android.ugc.aweme.teen.recommendfeed.RecommendFeedServiceImpl;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenSubscribeNew;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.settings.RecordSubscribeStatusSwitch;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.viewmodel.TeenSubscribeRecommendViewModel;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenSubscribeFeedFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenSubscribePresenter implements InterfaceC1304690jwm {
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public Disposable LJ;
    public boolean LJFF;
    public long LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    @Override // X.InterfaceC1304690jwm
    public final void LIZJ(boolean z) {
    }

    @Override // X.InterfaceC1304690jwm
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC1304690jwm
    public final void onDestroy() {
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final C1304650jwi LJ() {
        return (C1304650jwi) this.LIZ.getValue();
    }

    public static void LIZLLL() {
        TeenFeedApi.LIZ.getClass();
        TeenFeedApi.LIZJ().subscribeHasNew().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28(new Function1<TeenSubscribeNew, Unit>() { // from class: com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenSubscribePresenter$checkSubscribeHasNew$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TeenSubscribeNew teenSubscribeNew) {
                TeenSubscribeNew teenSubscribeNew2 = teenSubscribeNew;
                if (teenSubscribeNew2 != null && teenSubscribeNew2.status_code == 0) {
                    EventBusWrapper.post(new SubscribeDotEvent(teenSubscribeNew2.getCount()));
                }
                return Unit.INSTANCE;
            }
        }, 120), new AConsumerS115S0100000_28((Function1) AFLambdaS356S0000000_4.get$arr$(602), 120));
    }

    public TeenSubscribePresenter(TeenSubscribeFeedFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28((TeenAmeBaseFragment) fragment, 864));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28((TeenAmeBaseFragment) fragment, 863));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28((TeenAmeBaseFragment) fragment, 862));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28((TeenAmeBaseFragment) fragment, 861));
        this.LJFF = true;
    }

    public static void LJFF(String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        if (((Boolean) RecordSubscribeStatusSwitch.LIZ.getValue()).booleanValue()) {
            TeenFeedApi.LIZ.getClass();
            TeenFeedApi.LIZJ().recordStatus(itemId).subscribeOn(Schedulers.io()).subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS386S0000000_28.get$arr$(193), 120), new AConsumerS115S0100000_28((Function1) AFLambdaS356S0000000_4.get$arr$(603), 120));
        }
    }

    @Override // X.InterfaceC1304690jwm
    public final void loadMore(boolean z) {
        if (!this.LJIIIZ && !this.LJIIIIZZ) {
            if (!this.LJFF) {
                LJ().e.setValue(-1);
                return;
            }
            this.LJIIIZ = true;
            TeenFeedApi teenFeedApi = TeenFeedApi.LIZ;
            long j = this.LJI;
            teenFeedApi.getClass();
            this.LJ = TeenFeedApi.LIZJ().fetchSubscribeFeed(j, 12, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 547), 120), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 548), 120));
        }
    }

    @Override // X.InterfaceC1304690jwm
    public final void LIZ(boolean z, boolean z2) {
        String str;
        C1304530jwW c1304530jwW;
        if (this.LJIIIIZZ) {
            return;
        }
        this.LJIIIIZZ = true;
        RecommendFeedServiceImpl.LIZIZ = false;
        if (!C1305620jyH.LIZIZ.hasLogin()) {
            ((TeenSubscribeRecommendViewModel) this.LIZIZ.getValue()).refresh();
            this.LJIIIIZZ = false;
            return;
        }
        if (!this.LJIIJ) {
            this.LJI = 0L;
        }
        Disposable disposable = this.LJ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.LJIIIZ = false;
        LJ().e.setValue(0);
        this.LJIIJ = false;
        this.LJII = false;
        C1304540jwX c1304540jwX = (C1304540jwX) this.LIZJ.getValue();
        if (c1304540jwX != null && (c1304530jwW = c1304540jwX.c) != null) {
            str = c1304530jwW.LIZ;
        } else {
            str = null;
        }
        TeenFeedApi teenFeedApi = TeenFeedApi.LIZ;
        long j = this.LJI;
        teenFeedApi.getClass();
        this.LJ = TeenFeedApi.LIZJ().fetchSubscribeFeed(j, 12, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 549), 120), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 550), 120));
    }

    @Override // X.InterfaceC1304690jwm
    public final void LIZIZ(String uid, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (!z) {
            LIZLLL();
        }
        List<Aweme> value = LJ().a.getValue();
        if (z || value == null || value.isEmpty()) {
            this.LJII = true;
            if (value == null) {
                return;
            }
        }
        for (Aweme aweme : value) {
            if (Intrinsics.areEqual(aweme.getAuthorUid(), uid)) {
                this.LJII = true;
                if (z) {
                    User author = aweme.getAuthor();
                    if (author != null) {
                        author.setMinorSubscribeStatus(1);
                    }
                } else {
                    User author2 = aweme.getAuthor();
                    if (author2 != null) {
                        author2.setMinorSubscribeStatus(0);
                    }
                }
                if (z2) {
                    User author3 = aweme.getAuthor();
                    if (author3 != null) {
                        author3.setMinorBlockStatus(1);
                    }
                } else {
                    User author4 = aweme.getAuthor();
                    if (author4 != null) {
                        author4.setMinorBlockStatus(0);
                    }
                }
            }
        }
    }
}
