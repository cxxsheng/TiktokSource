package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C114G;
import X.C19270310Kk;
import X.C21577819Px;
import X.InterfaceC21593319Vw;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomPushGuidePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedBottomPushGuideModule extends FeedBottomBaseModule {
    public final FeedBottomPushGuidePresenter d;
    public final Lazy e;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomPushGuideModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.d;
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJJJ;
    }

    public FeedBottomPushGuideModule() {
        super((Object) null);
        this.d = new FeedBottomPushGuidePresenter();
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(114));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return super.handleVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule, com.ss.android.ugc.aweme.feed.quick.uimodule.FeedPriorityModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        QUIAction qUIActionHandleConflict = super.handleConflict(conflictModule, qModel);
        if (qUIActionHandleConflict == QUIAction.HIDE) {
            FeedBottomPushGuidePresenter feedBottomPushGuidePresenter = this.d;
            feedBottomPushGuidePresenter.LJJJJLL();
            feedBottomPushGuidePresenter.s = true;
        }
        return qUIActionHandleConflict;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d08e7, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        if ((Intrinsics.areEqual(eventType, "personal_homepage") && C19270310Kk.LIZIZ.LJIILL().LIZ("push_notice_bar_close")) || !((InterfaceC21593319Vw) this.e.getValue()).LIZ(aweme)) {
            return 8;
        }
        FeedBottomBaseModule.c.getClass();
        if (!C114G.LIZIZ.LJI(params.getAweme(), Integer.valueOf(params.LJI()), params.getEventType())) {
            return 8;
        }
        return 0;
    }
}
