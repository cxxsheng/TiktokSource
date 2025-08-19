package com.ss.android.ugc.aweme.familiar.friends_story.card.factory;

import X.AbstractC1677700teP;
import X.AbstractC1677870teg;
import X.AnonymousClass0340;
import X.InterfaceC972203kL;
import android.view.View;
import com.ss.android.ugc.aweme.familiar.friends_story.card.holder.Story2VideoRootModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2ContentRootModule;
import com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2VideoViewHolderFactory implements IStoryHolderFactory {
    public static Story2VideoViewHolderFactory LIZJ() {
        return new Story2VideoViewHolderFactory();
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final int getPriority() {
        return 128;
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final int getViewType() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final AbstractC1677870teg LIZ(final InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1677700teP(context) { // from class: X.03CM
            @Override // com.ss.android.ugc.aweme.familiar.friends_story.card.holder.Story2FeedBaseHolder
            public final String getLogTag() {
                return "Story2VideoVH";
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
        AnonymousClass0340 anonymousClass0340LJJLIIJ;
        Aweme aweme;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(item, "item");
        Aweme aweme2 = item.getAweme();
        if (aweme2 != null && aweme2.mediaType == 4 && (((anonymousClass0340LJJLIIJ = item.LJJLIIJ()) == null || (strLIZIZ = anonymousClass0340LJJLIIJ.LIZIZ()) == null || strLIZIZ.length() == 0) && ((aweme = item.getAweme()) == null || aweme.cfItemType != 9))) {
            return true;
        }
        return false;
    }
}
