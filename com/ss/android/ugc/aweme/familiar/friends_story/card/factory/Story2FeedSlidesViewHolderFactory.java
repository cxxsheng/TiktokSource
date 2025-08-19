package com.ss.android.ugc.aweme.familiar.friends_story.card.factory;

import X.AbstractC1677700teP;
import X.AbstractC1677870teg;
import X.AnonymousClass0340;
import X.C21629519e6;
import X.InterfaceC972203kL;
import android.view.View;
import com.ss.android.ugc.aweme.familiar.friends_story.card.holder.Story2FeedSlidesRootModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2ContentRootModule;
import com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2FeedSlidesViewHolderFactory implements IStoryHolderFactory {
    public static Story2FeedSlidesViewHolderFactory LIZJ() {
        return new Story2FeedSlidesViewHolderFactory();
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final int getPriority() {
        return 128;
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final int getViewType() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final AbstractC1677870teg LIZ(final InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1677700teP(context) { // from class: X.03CL
            @Override // com.ss.android.ugc.aweme.familiar.friends_story.card.holder.Story2FeedBaseHolder
            public final String getLogTag() {
                return "Story2FeedSlidesVH";
            }

            @Override // X.AbstractC1677700teP
            public final Class<? extends QUIModule> l2() {
                return Story2FeedSlidesRootModule.class;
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
                return new Story2FeedSlidesRootModule(view, legacyParams);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final boolean LIZIZ(FamiliarFeed item) {
        String strLIZIZ;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(item, "item");
        AnonymousClass0340 anonymousClass0340LJJLIIJ = item.LJJLIIJ();
        if (anonymousClass0340LJJLIIJ != null) {
            strLIZIZ = anonymousClass0340LJJLIIJ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if ((strLIZIZ == null || strLIZIZ.length() == 0) && (((aweme = item.getAweme()) == null || aweme.cfItemType != 9) && (C21629519e6.LJJJIL(item.getAweme()) || C21629519e6.LJIL(item.getAweme())))) {
            return true;
        }
        return false;
    }
}
