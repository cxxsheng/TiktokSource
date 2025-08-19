package com.ss.android.ugc.aweme.im.sdk.feed;

import X.C21629519e6;
import X.InterfaceC1659530tB6;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class IMFsSelectedComponent extends AbsFeedComponent {
    public Boolean j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "IMFsSelectedComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMFsSelectedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        if (this.j == null) {
            this.j = Boolean.valueOf(FeedLiveShareServiceImpl.LJIIL().LJII().LLLIIL(getFragment()));
        }
        boolean zEquals = TextUtils.equals(getEventType(), "homepage_hot");
        Boolean bool = this.j;
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue() && zEquals) {
            IManageRoomService iManageRoomServiceLJIIJJI = FeedLiveShareServiceImpl.LJIIL().LJIIJJI();
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme == null) {
                IMLog.e("IMFsSelectedComponent", "not found aweme!!!");
            } else if (C21629519e6.LJIJI(currentAweme)) {
                MomentService.INSTANCE.LJJJI().LIZIZ();
                iManageRoomServiceLJIIJJI.LIZ(null, null);
            } else {
                iManageRoomServiceLJIIJJI.LIZ(currentAweme, currentAweme.getAid());
            }
        }
    }
}
