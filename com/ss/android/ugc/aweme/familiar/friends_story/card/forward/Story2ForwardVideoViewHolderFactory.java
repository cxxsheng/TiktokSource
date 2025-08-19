package com.ss.android.ugc.aweme.familiar.friends_story.card.forward;

import X.AbstractC1677700teP;
import X.AbstractC1677870teg;
import X.C1093580eSH;
import X.InterfaceC972203kL;
import android.view.View;
import com.ss.android.ugc.aweme.familiar.friends_story.card.holder.Story2VideoRootModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2ContentRootModule;
import com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2ForwardVideoViewHolderFactory implements IStoryHolderFactory {
    public static Story2ForwardVideoViewHolderFactory LIZJ() {
        return new Story2ForwardVideoViewHolderFactory();
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final int getPriority() {
        return ReportExperiment.MASK_REPORT;
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final int getViewType() {
        return 3;
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final AbstractC1677870teg LIZ(final InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1677700teP(context) { // from class: X.03CN
            @Override // com.ss.android.ugc.aweme.familiar.friends_story.card.holder.Story2FeedBaseHolder
            public final String getLogTag() {
                return "Story2ForwardVideoVH";
            }

            @Override // X.AbstractC1677700teP
            public final Class<? extends QUIModule> l2() {
                return Story2VideoRootModule.class;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.AbstractC1677700teP
            public final Story2ContentRootModule k2(View view, LegacyParams legacyParams) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
                return new Story2VideoRootModule(view, legacyParams);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final boolean LIZIZ(FamiliarFeed item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return C1093580eSH.LIZIZ.LIZIZ().LIZLLL(item.getAweme(), "homepage_familiar");
    }
}
