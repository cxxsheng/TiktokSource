package com.ss.android.ugc.aweme.interaction.mention.feed.ui;

import X.C1072910duw;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.interaction.mention.feed.viewmodel.MentionFeedEmojiVM;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MentionFeedEmojiComponent extends AbsFeedComponent {
    public final IDetailFeedContext<FeedParam> j;
    public final C1072910duw k;
    public MentionFeedEmojiVM l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MentionFeedEmojiComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        Aweme awemeLIZ;
        String aid;
        FragmentActivity fragmentActivity;
        super.onPageSelected(i);
        int i2 = i + 1;
        if (this.k.c.size() > 0 && i2 < this.k.c.size() && (awemeLIZ = this.k.c.get(i2).LIZ()) != null && (aid = awemeLIZ.getAid()) != null) {
            if (this.l == null) {
                Activity activityP = this.a.getActivityP();
                if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
                    this.l = (MentionFeedEmojiVM) ViewModelProviders.of(fragmentActivity).get(MentionFeedEmojiVM.class);
                }
            }
            MentionFeedEmojiVM mentionFeedEmojiVM = this.l;
            if (mentionFeedEmojiVM != null) {
                List<String> list = MentionFeedEmojiVM.c;
                mentionFeedEmojiVM.Yk1(aid, null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionFeedEmojiComponent(InterfaceC1659530tB6 feedContext, IDetailFeedContext<FeedParam> detailFeedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.j = detailFeedContext;
        Activity activityP = feedContext.getActivityP();
        Intrinsics.checkNotNull(activityP, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.k = (C1072910duw) ViewModelProviders.of((FragmentActivity) activityP).get(C1072910duw.class);
    }
}
