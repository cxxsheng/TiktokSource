package com.ss.android.ugc.aweme.familiar.card;

import X.AbstractC1676830td0;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager;
import com.ss.android.ugc.aweme.familiar.performance.gson.FamiliarFeedCollectionTypeAdapterFactory;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.im.service.experiment.IMGreetCardMigrateNewExperiment;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FamiliarFeedCardComponentFactory implements IAlienCardComponentFactory {
    public static FamiliarFeedCardComponentFactory LIZJ() {
        return new FamiliarFeedCardComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.FAMILIAR_CARD;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final AbstractC1676830td0 LIZIZ(final InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1676830td0(context) { // from class: X.0tdH
            public final InterfaceC1659530tB6 b;
            public final String c;
            public boolean d;

            public final String getTAG() {
                return this.c;
            }

            {
                Intrinsics.checkNotNullParameter(context, "feedContext");
                this.b = context;
                this.c = "FamiliarFeedCard";
            }

            @Override // X.AbstractC1676830td0
            public void onRefreshResult(List<? extends Aweme> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                super.onRefreshResult(list);
                FamiliarFeedCardInsertManager familiarFeedCardInsertManager = FamiliarFeedCardInsertManager.LIZ;
                ((LinkedHashMap) FamiliarFeedCardInsertManager.LIZJ).clear();
            }

            @Override // X.AbstractC1676830td0
            public void handleLoadMore(List<? extends Aweme> list, boolean z) {
                Intrinsics.checkNotNullParameter(list, "list");
                super.handleLoadMore(list, z);
                if (list.size() <= 1 && z) {
                    return;
                }
                if (this.d) {
                    FamiliarFeedCardInsertManager familiarFeedCardInsertManager = FamiliarFeedCardInsertManager.LIZ;
                    FamiliarFeedCardInsertManager.LIZJ(list, z, this.b);
                    this.d = false;
                } else {
                    FamiliarFeedCardInsertManager familiarFeedCardInsertManager2 = FamiliarFeedCardInsertManager.LIZ;
                    FamiliarFeedCardInsertManager.LIZJ(list, z, this.b);
                }
            }

            @Override // X.AbstractC1676830td0
            public void handleRefreshResult(List<? extends Aweme> list, boolean z) {
                Aweme aweme;
                Intrinsics.checkNotNullParameter(list, "list");
                super.handleRefreshResult(list, z);
                if (FamiliarFeedCollectionTypeAdapterFactory.b) {
                    this.d = true;
                } else if (!list.isEmpty() && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && aweme.isFromFamiliarCache() == 0) {
                    FamiliarFeedCardInsertManager familiarFeedCardInsertManager = FamiliarFeedCardInsertManager.LIZ;
                    FamiliarFeedCardInsertManager.LIZJ(list, z, this.b);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (Intrinsics.areEqual(feedParam.getEventType(), "homepage_familiar") && IMGreetCardMigrateNewExperiment.LIZ()) {
            return true;
        }
        return false;
    }
}
