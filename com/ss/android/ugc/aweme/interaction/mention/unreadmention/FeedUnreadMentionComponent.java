package com.ss.android.ugc.aweme.interaction.mention.unreadmention;

import X.C14F4;
import X.C21629519e6;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.ugc.aweme.CFGroupStruct;
import com.ss.ugc.aweme.CFStruct;
import com.ss.ugc.aweme.FastReplyData;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedUnreadMentionComponent extends AbsFeedComponent {
    public final Lazy j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedUnreadMentionComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        AccountProxyService.userService().removeUserChangeListener((IAccountUserService.IAccountUserChangeListener) this.j.getValue());
    }

    public final void LJJZ() {
        List<StoryStruct> storyList;
        CFGroupStruct cFGroupStruct;
        CFGroupStruct cFGroupStruct2;
        List<CFStruct> list;
        Iterator<Aweme> it = this.a.feedDataContext().v3().iterator();
        while (it.hasNext()) {
            Aweme awemeById = AwemeService.LJIJI().getAwemeById(it.next().getAid());
            LJL(awemeById);
            if (C21629519e6.LJJLIIIJLJLI(awemeById)) {
                if (awemeById != null) {
                    StoryGroupStruct storyGroup = awemeById.getStoryGroup();
                    if (storyGroup != null && (storyList = storyGroup.getStoryList()) != null) {
                        Iterator<StoryStruct> it2 = storyList.iterator();
                        while (it2.hasNext()) {
                            LJL(it2.next().getStory());
                        }
                    }
                    cFGroupStruct = awemeById.cfGroup;
                    if (cFGroupStruct == null && cFGroupStruct.cfList != null && (cFGroupStruct2 = awemeById.cfGroup) != null && (list = cFGroupStruct2.cfList) != null) {
                        Iterator<CFStruct> it3 = list.iterator();
                        while (it3.hasNext()) {
                            LJL(it3.next().cf);
                        }
                    }
                }
            } else if (awemeById != null) {
                cFGroupStruct = awemeById.cfGroup;
                if (cFGroupStruct == null) {
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedUnreadMentionComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 477));
    }

    public static void LJL(Aweme aweme) {
        boolean z;
        if (aweme != null) {
            RelationDynamicLabel relationLabel = aweme.getRelationLabel();
            if (relationLabel != null && relationLabel.getType() == 102) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme ");
                sb.append(aweme.getAid());
                sb.append(" , title: ");
                sb.append(aweme.getTitle());
                CrashlyticsWrapper.log(6, "remove_cache_label", StringBuilderCache.release(sb));
                aweme.setRelationLabel(null);
            }
            FastReplyData fastReplyData = aweme.fastReplyData;
            if (fastReplyData != null && fastReplyData.businessType == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("aweme ");
                sb2.append(aweme.getAid());
                sb2.append(" , title: ");
                sb2.append(aweme.getTitle());
                CrashlyticsWrapper.log(6, "remove_cache_fast_reply", StringBuilderCache.release(sb2));
                aweme.fastReplyData = null;
            }
            C14F4.LJII(aweme, "unread_mention");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        AccountProxyService.userService().addUserChangeListener((IAccountUserService.IAccountUserChangeListener) this.j.getValue());
    }
}
