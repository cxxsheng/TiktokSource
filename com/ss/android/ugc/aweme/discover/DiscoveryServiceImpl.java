package com.ss.android.ugc.aweme.discover;

import X.C1918470zuk;
import X.InterfaceC1351310l9y;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.discover.hitrank.HitRankServiceImpl;
import com.ss.android.ugc.aweme.discover.hitrank.IHitRankService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class DiscoveryServiceImpl implements IDiscoveryService {
    public static volatile DiscoveryServiceImpl LIZ;

    public static DiscoveryServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (DiscoveryServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DiscoveryServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.IDiscoveryService
    public final InterfaceC1351310l9y getItemListChangeViewRefHolder() {
        InterfaceC1351310l9y itemListChangeViewRefHolder = ISearchService.Companion.LIZ(ISearchService.LIZ).legacyService().getItemListChangeViewRefHolder();
        Intrinsics.checkNotNullExpressionValue(itemListChangeViewRefHolder, "getItemListChangeViewRefHolder(...)");
        return itemListChangeViewRefHolder;
    }

    @Override // com.ss.android.ugc.aweme.discover.IDiscoveryService
    public final boolean LIZ(int i, Aweme aweme) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        String desc = null;
        if (aweme != null) {
            desc = aweme.getDesc();
        }
        sb.append(desc);
        sb.append(" : ");
        sb.append(i);
        StringBuilderCache.release(sb);
        if (i == 0 || aweme == null || aweme.getAuthor() == null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.IDiscoveryService
    public final boolean LIZIZ(int i, User user) {
        String nickname;
        IHitRankService iHitRankServiceLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        if (user != null) {
            nickname = user.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(" : ");
        sb.append(i);
        StringBuilderCache.release(sb);
        if (user == null) {
            return false;
        }
        IHitRankService.LIZ.getClass();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHitRankService.class, false);
        if (serviceFromMap != null) {
            iHitRankServiceLIZJ = (IHitRankService) serviceFromMap;
        } else {
            iHitRankServiceLIZJ = HitRankServiceImpl.LIZJ();
        }
        Intrinsics.checkNotNullExpressionValue(iHitRankServiceLIZJ, "getService(...)");
        iHitRankServiceLIZJ.LIZIZ();
        if (!C1918470zuk.LIZ.LIZ(user)) {
            return false;
        }
        return true;
    }
}
