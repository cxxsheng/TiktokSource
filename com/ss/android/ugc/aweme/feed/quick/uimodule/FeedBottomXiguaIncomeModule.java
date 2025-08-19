package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C19270310Kk;
import X.C21577819Px;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiguaIncomePresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.ugc.aweme.XiGuaIncomeBarStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedBottomXiguaIncomeModule extends FeedBottomBaseModule {
    public final Lazy d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomXiguaIncomeModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.MASTER_STATE;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.MID_VIDEO_REWARD.getNameValue();
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJJIII;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return (QAsyncPresenter) this.d.getValue();
    }

    public FeedBottomXiguaIncomeModule() {
        super((Object) null);
        this.d = LazyKt__LazyJVMKt.lazy((FeedBottomXiguaIncomeModule$incomePresenter$2) new Function0<FeedBottomXiguaIncomePresenter>() { // from class: com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomXiguaIncomeModule$incomePresenter$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FeedBottomXiguaIncomePresenter invoke() {
                return new FeedBottomXiguaIncomePresenter();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        double dDoubleValue;
        long jLongValue;
        Long l;
        Double d;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!params.LJJJJIZL()) {
            return 8;
        }
        if (Intrinsics.areEqual(eventType, "personal_homepage") && C19270310Kk.LIZIZ.LJIILL().LIZ("xigua_income_bar_close")) {
            return 8;
        }
        XiGuaIncomeBarStruct xiGuaIncomeBarStruct = aweme.xiguaIncomeBar;
        if (xiGuaIncomeBarStruct != null && (d = xiGuaIncomeBarStruct.income) != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        XiGuaIncomeBarStruct xiGuaIncomeBarStruct2 = aweme.xiguaIncomeBar;
        if (xiGuaIncomeBarStruct2 != null && (l = xiGuaIncomeBarStruct2.incrementPlay) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (dDoubleValue <= 0.0d && jLongValue < 1000) {
            return 8;
        }
        return 0;
    }
}
