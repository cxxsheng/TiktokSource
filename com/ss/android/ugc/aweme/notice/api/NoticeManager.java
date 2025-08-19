package com.ss.android.ugc.aweme.notice.api;

import X.C205105157k;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.notice.api.count.NoticeCountService;
import com.ss.android.ugc.aweme.notice.api.list.NoticeListService;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NoticeManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(515));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));

    public static NoticeCountService LIZJ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (NoticeCountService) value;
    }

    public static final NoticeListService LJ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (NoticeListService) value;
    }

    @JvmStatic
    public static final Set LJFF() {
        return LIZJ().getUnreadAwemeIds(53);
    }

    @JvmStatic
    public static final C205105157k LIZIZ(int i) {
        return LIZJ().getFamiliarTabInfoStruct(i);
    }

    @JvmStatic
    public static final String LIZLLL(int i) {
        return LIZJ().getNoticeCountSourceName(i);
    }

    @JvmStatic
    public static final int LJII(int... groups) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        return LJI(groups);
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(int... groups) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        if (LJI(groups) > 0) {
            return true;
        }
        return false;
    }

    public static int LJI(int[] iArr) {
        if (PlatformAbility.LIZIZ.getPerfOpt().LJJI()) {
            return LIZJ().getNoticeCountByGroupArray(iArr);
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(LIZJ().getNoticeCountByGroup(i)));
        }
        return CollectionsKt___CollectionsKt.sumOfInt(arrayList);
    }

    @JvmStatic
    public static final void LIZ(String from, int... groups) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(groups, "groups");
        LIZJ().clearUnreadCount(from, groups);
    }

    @JvmStatic
    public static final void LJIIJ(int i, int i2, boolean z) {
        LIZJ().setNoticeUnReadCount(i, i2, z);
    }

    @JvmStatic
    public static final void LJIIIZ(BDNetworkTagContextProviderAdapter provider, boolean z, int i) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        LIZJ().pullUnReadSocialCount(provider, z, i);
    }
}
