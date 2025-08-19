package com.ss.android.ugc.aweme.closefriends.storyfusion.component;

import X.C21629519e6;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StoryMomentLivePhotoComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "StoryMomentLivePhotoComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryMomentLivePhotoComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean rq(Aweme aweme) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        FeedPlayerContext feedPlayerContext2;
        FeedPlayerContext feedPlayerContext3;
        FeedPlayerContext feedPlayerContext4;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!C21629519e6.LJJIL(aweme) || (!C21629519e6.LJIJJ(aweme) && !C21629519e6.LJJLIIIJILLIZJL(aweme))) {
            return false;
        }
        InterfaceC1659530tB6 interfaceC1659530tB62 = this.a;
        if ((interfaceC1659530tB62 != null && (feedPlayerContext4 = interfaceC1659530tB62.feedPlayerContext()) != null && feedPlayerContext4.LJIJJLI(aweme)) || ((interfaceC1659530tB6 = this.a) != null && (feedPlayerContext2 = interfaceC1659530tB6.feedPlayerContext()) != null && feedPlayerContext2.LJIJ())) {
            InterfaceC1659530tB6 interfaceC1659530tB63 = this.a;
            if (interfaceC1659530tB63 != null && (feedPlayerContext3 = interfaceC1659530tB63.feedPlayerContext()) != null) {
                feedPlayerContext3.LJIILL(aweme, true);
            }
        } else {
            InterfaceC1659530tB6 interfaceC1659530tB64 = this.a;
            if (interfaceC1659530tB64 != null && (feedPlayerContext = interfaceC1659530tB64.feedPlayerContext()) != null) {
                feedPlayerContext.LJJIJL(aweme, false, this.a.getCurrentViewHolderP());
                return true;
            }
        }
        return true;
    }
}
