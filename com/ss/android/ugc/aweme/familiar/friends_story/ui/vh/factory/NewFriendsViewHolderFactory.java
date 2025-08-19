package com.ss.android.ugc.aweme.familiar.friends_story.ui.vh.factory;

import X.AbstractC1677870teg;
import X.InterfaceC972203kL;
import com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory;
import com.ss.android.ugc.aweme.familiar.friends_story.ui.vh.NewFriendsViewHolder;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NewFriendsViewHolderFactory implements IStoryHolderFactory {
    public static final /* synthetic */ int LIZ = 0;

    public static NewFriendsViewHolderFactory LIZJ() {
        return new NewFriendsViewHolderFactory();
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final int getPriority() {
        return ReportExperiment.MASK_REPORT;
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final int getViewType() {
        return 65521;
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final AbstractC1677870teg LIZ(InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new NewFriendsViewHolder(context);
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final boolean LIZIZ(FamiliarFeed item) {
        String aid;
        Intrinsics.checkNotNullParameter(item, "item");
        Aweme aweme = item.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        return Intrinsics.areEqual(aid, "STORY_FLOW_NEW_FRIENDS_VIEW_HOLDER");
    }
}
