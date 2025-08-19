package com.ss.android.ugc.aweme.feed.ui.comps;

import X.InterfaceC1659530tB6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.notice.utils.FamiliarUnreadAvatarRequestHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FamiliarCompSocialCountRequest extends FamiliarAbsComp {
    public boolean o;
    public int p;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompSocialCountRequest";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompSocialCountRequest(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        boolean z = true;
        if (this.p != 1 || i != 2) {
            z = false;
        }
        this.o = z;
        this.p = i;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected: isTriggerPageSelectedByDrag: ");
        sb.append(this.o);
        sb.append(", position: ");
        sb.append(i);
        sb.append(", lastPosition: ");
        sb.append(this.j);
        String strRelease = StringBuilderCache.release(sb);
        FamiliarUnreadAvatarRequestHelper.LIZ.getClass();
        FamiliarUnreadAvatarRequestHelper.LJFF(strRelease);
        if (i == this.j + 1 && this.o) {
            FamiliarUnreadAvatarRequestHelper.LJFF("hasScrolled");
            FamiliarUnreadAvatarRequestHelper.LIZJ = true;
        }
        super.onPageSelected(i);
    }
}
