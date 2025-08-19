package com.ss.android.ugc.aweme.discover.mixfeed.components.interaction.collect;

import X.C0Y5K;
import X.C864340Xoj;
import X.C864500Xoz;
import X.C864510Xp0;
import X.C864810XpU;
import X.InterfaceC864540Xp3;
import X.InterfaceC864550Xp4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class CollectComponentModule extends BaseSearchComponentModule<SearchCardParams, C864340Xoj> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CollectComponentModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule
    public final InterfaceC864550Xp4<SearchCardParams, C864340Xoj> LJJII() {
        final InterfaceC864540Xp3<S, T> interfaceC864540Xp3 = this.i;
        return new C864510Xp0<SearchCardParams, C864340Xoj>(interfaceC864540Xp3) { // from class: X.0Xoh
            public Aweme LIZLLL;
            public Long LJ;
            public Boolean LJFF;

            @Override // X.C864510Xp0
            public final void LIZLLL(SearchCardParams searchCardParams, C864340Xoj c864340Xoj) {
                Aweme aweme;
                Long lValueOf;
                Aweme aweme2;
                Aweme aweme3;
                AwemeStatistics statistics;
                SearchCardParams searchCardParams2 = searchCardParams;
                Boolean boolValueOf = null;
                if (searchCardParams2 != null) {
                    aweme = searchCardParams2.f8617m;
                } else {
                    aweme = null;
                }
                this.LIZLLL = aweme;
                if (searchCardParams2 != null && (aweme3 = searchCardParams2.f8617m) != null && (statistics = aweme3.getStatistics()) != null) {
                    lValueOf = Long.valueOf(statistics.getCollectCount());
                } else {
                    lValueOf = null;
                }
                this.LJ = lValueOf;
                if (searchCardParams2 != null && (aweme2 = searchCardParams2.f8617m) != null) {
                    boolValueOf = Boolean.valueOf(aweme2.isCollected());
                }
                this.LJFF = boolValueOf;
            }

            @Override // X.C864510Xp0
            public final boolean LIZJ(SearchCardParams searchCardParams, SearchCardParams searchCardParams2) {
                Long lValueOf;
                AwemeStatistics statistics;
                SearchCardParams newModel = searchCardParams2;
                Intrinsics.checkNotNullParameter(newModel, "newModel");
                Aweme aweme = newModel.f8617m;
                Boolean boolValueOf = null;
                if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                    lValueOf = Long.valueOf(statistics.getCollectCount());
                } else {
                    lValueOf = null;
                }
                Aweme aweme2 = newModel.f8617m;
                if (aweme2 != null) {
                    boolValueOf = Boolean.valueOf(aweme2.isCollected());
                }
                if (Intrinsics.areEqual(this.LIZLLL, newModel.f8617m) && Intrinsics.areEqual(this.LJ, lValueOf) && Intrinsics.areEqual(this.LJFF, boolValueOf)) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        InterfaceC864550Xp4<SearchCardParams, C864340Xoj> interfaceC864550Xp4LJJIII = LJJIII();
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C864810XpU(interfaceC864550Xp4LJJIII));
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectComponentModule(C864500Xoz bizProcessor) {
        super(bizProcessor, null, 0, null, 60);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d2f7c);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIL(Aweme data, Map dirtyFields) {
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJIL(data, dirtyFields);
        Set set = (Set) dirtyFields.get(data);
        if (set != null && set.contains("collect_stat")) {
            C0Y5K.LIZIZ(getUiManager(), this, this.b);
        }
    }
}
