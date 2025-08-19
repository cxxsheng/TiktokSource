package com.ss.android.ugc.aweme.familiar.friends_story.card.factory;

import X.AbstractC1677870teg;
import X.AnonymousClass0340;
import X.C03CO;
import X.InterfaceC972203kL;
import com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2FeedLynxViewHolderFactory implements IStoryHolderFactory {
    public static Story2FeedLynxViewHolderFactory LIZJ() {
        return new Story2FeedLynxViewHolderFactory();
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final int getPriority() {
        return 128;
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final int getViewType() {
        return 9;
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final AbstractC1677870teg LIZ(InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C03CO(context);
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory
    public final boolean LIZIZ(FamiliarFeed item) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.LJJLIIJ() != null) {
            AnonymousClass0340 anonymousClass0340LJJLIIJ = item.LJJLIIJ();
            if (anonymousClass0340LJJLIIJ != null) {
                strLIZIZ = anonymousClass0340LJJLIIJ.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (StringExtKt.isNotNullOrEmpty(strLIZIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
