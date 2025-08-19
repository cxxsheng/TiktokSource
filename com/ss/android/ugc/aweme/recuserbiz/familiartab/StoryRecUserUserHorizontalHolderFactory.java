package com.ss.android.ugc.aweme.recuserbiz.familiartab;

import X.AbstractC1677870teg;
import X.InterfaceC972203kL;
import com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StoryRecUserUserHorizontalHolderFactory implements IStoryHolderFactory {
    public static StoryRecUserUserHorizontalHolderFactory LIZJ() {
        return new StoryRecUserUserHorizontalHolderFactory();
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final int getPriority() {
        return ReportExperiment.MASK_REPORT;
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final int getViewType() {
        return 25;
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final AbstractC1677870teg LIZ(InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new StoryListRecUserHorizontalHolder(context);
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final boolean LIZIZ(FamiliarFeed item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Aweme aweme = item.getAweme();
        if (aweme != null && aweme.getAwemeType() == 3997) {
            return true;
        }
        return false;
    }
}
