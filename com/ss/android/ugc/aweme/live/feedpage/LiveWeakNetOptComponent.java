package com.ss.android.ugc.aweme.live.feedpage;

import X.C908560Zdr;
import X.C908570Zds;
import X.C908580Zdt;
import X.InterfaceC1659530tB6;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextBaseComponent;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveWeakNetOptComponent extends AutoNextBaseComponent {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f11037m = 0;
    public int l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LiveWeakNetOptComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextBaseComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        super.onPageScrollStateChanged(i);
    }

    public final void LJJZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Map<String, Object> map = C908570Zds.LIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveWeakNetOptComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        LJJZ("onRefreshResult");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextBaseComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        Long lValueOf;
        int i2;
        Long lValueOf2;
        IRoom liveRoom;
        super.onPageSelected(i);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && currentAweme.isLive()) {
            this.l++;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected :");
        sb.append(i);
        sb.append("，currentIndex:");
        sb.append(LJJLIL());
        sb.append(" ,room_id :");
        Aweme currentAweme2 = getCurrentAweme();
        Long lValueOf3 = null;
        if (currentAweme2 != null && (liveRoom = currentAweme2.getLiveRoom()) != null) {
            lValueOf = Long.valueOf(liveRoom.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(",consumedQuantity:");
        sb.append(this.l);
        LJJZ(StringBuilderCache.release(sb));
        int i3 = this.l;
        C908560Zdr c908560Zdr = C908570Zds.LIZLLL;
        if (i3 < c908560Zdr.LJIIIIZZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkExtremelyWeakNet :not satisfy:limitConsumedQuantity ");
            sb2.append(c908560Zdr.LJIIIIZZ());
            LJJZ(StringBuilderCache.release(sb2));
            return;
        }
        if (!c908560Zdr.LIZIZ() && Intrinsics.areEqual(this.k, "UP")) {
            LJJZ("checkExtremelyWeakNet :not enableDeclineCheck");
            return;
        }
        List<Aweme> listV3 = this.a.feedDataContext().v3();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("checkExtremelyWeakNet :checkList size:");
        sb3.append(listV3.size());
        LJJZ(StringBuilderCache.release(sb3));
        int iLJIIJ = c908560Zdr.LJIIJ();
        if (!Intrinsics.areEqual(this.k, "DOWN") && i != 0) {
            i2 = i - iLJIIJ;
        } else {
            i2 = i + iLJIIJ;
        }
        if (i2 > listV3.size() - 1 || i2 < 0) {
            return;
        }
        Aweme aweme = listV3.get(i2);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("onPageSelected :next,");
        sb4.append(i2);
        sb4.append(",Aweme is Live:");
        sb4.append(aweme.isLive());
        LJJZ(StringBuilderCache.release(sb4));
        if (!aweme.isLive()) {
            return;
        }
        IRoom liveRoom2 = aweme.getLiveRoom();
        if (liveRoom2 != null) {
            lValueOf2 = Long.valueOf(liveRoom2.getId());
        } else {
            lValueOf2 = null;
        }
        if (!C908580Zdt.LIZ(lValueOf2)) {
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("onPageSelected :nextAweme is Live && isExtremelyWeakNet && delete ");
        IRoom liveRoom3 = aweme.getLiveRoom();
        if (liveRoom3 != null) {
            lValueOf3 = Long.valueOf(liveRoom3.getId());
        }
        sb5.append(lValueOf3);
        String msg = StringBuilderCache.release(sb5);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C908570Zds.LIZ(msg);
        C908570Zds.LIZIZ(aweme, getEventType(), "net");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        LJJZ("handleLoadMore");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextBaseComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) {
        super.onPageScrolled(i, f, i2);
    }
}
