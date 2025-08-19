package com.ss.android.ugc.aweme.social.feed.component;

import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes12.dex */
public final class SocialCameraFollowShootFeedComponent extends AbsFeedComponent {
    public static final List<Aweme> k = new ArrayList();
    public Aweme j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "SocialCameraFollowShootFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        List<Aweme> list = k;
        TypeIntrinsics.asMutableCollection(list).remove(this.j);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialCameraFollowShootFeedComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        Aweme aweme = this.j;
        if (aweme == null) {
            return;
        }
        List<Aweme> list = k;
        ((ArrayList) list).remove(aweme);
        ((ArrayList) list).add(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        Aweme item = this.a.feedDataContext().getItem(i);
        if (item == null) {
            return;
        }
        List<Aweme> list = k;
        TypeIntrinsics.asMutableCollection(list).remove(this.j);
        if (this.h) {
            ((ArrayList) list).add(item);
        }
        this.j = item;
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected followShoot cur: ");
        sb.append(item.getAid());
        socialLog.LIZLLL("SocialCameraFollowShootFeedComponent", StringBuilderCache.release(sb));
    }
}
