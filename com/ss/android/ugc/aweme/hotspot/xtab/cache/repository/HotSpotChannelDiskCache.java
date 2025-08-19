package com.ss.android.ugc.aweme.hotspot.xtab.cache.repository;

import X.AbstractC1013290cMm;
import X.C01W0;
import X.C1013270cMk;
import X.C1013280cMl;
import X.C1022490cbc;
import X.C705602iR;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.BottomBarTitle;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelOptReverse;
import com.ss.android.ugc.aweme.hotspot.ab.channel.HotSpotChannelCacheDisposeAB;
import com.ss.android.ugc.aweme.hotspot.ab.channel.HotSpotChannelCacheSourceAB;
import com.ss.android.ugc.aweme.hotspot.settings.HotSpotChannelBarPriority;
import com.ss.android.ugc.aweme.hotspot.settings.HotSpotChannelBarPrioritySwitch;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS37S0001000_23;
import kotlin.jvm.internal.ALambdaS70S0001000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HotSpotChannelDiskCache {
    public static final HotSpotChannelDiskCache LIZ = new HotSpotChannelDiskCache();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(643));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(644));

    public static Keva LIZIZ() {
        return (Keva) LIZIZ.getValue();
    }

    public final synchronized AbstractC1013290cMm LIZ() {
        Integer num;
        Integer num2;
        long j = LIZIZ().getLong("hot_spot_channel_time_cache", 0L);
        int i = LIZIZ().getInt("hot_spot_channel_from_cache", UserPublishActiveness.INVALID_VALUE);
        if (j <= 0) {
            return new C1013270cMk();
        }
        Lazy lazy = LIZJ;
        Aweme awemeLIZIZ = C705602iR.LIZIZ((C705602iR) lazy.getValue(), new ALambdaS70S0001000_23(i, 10), new ALambdaS37S0001000_23(i, 3));
        if (awemeLIZIZ == null) {
            return new C1013270cMk();
        }
        Lazy lazy2 = HotSpotChannelCacheDisposeAB.LIZ;
        int iIntValue = 0;
        if (HotSpotChannelOptReverse.LIZ() || (HotSpotChannelCacheDisposeAB.LIZ() != 1 && HotSpotChannelCacheDisposeAB.LIZ() != 3)) {
            LIZIZ().erase("hot_spot_channel_time_cache");
            LIZIZ().erase("hot_spot_channel_aid_cache");
            ((C705602iR) lazy.getValue()).LIZ();
        }
        C1022490cbc.LIZ.getClass();
        if (!C1022490cbc.LIZ(j)) {
            return new C1013270cMk(4, i, awemeLIZIZ.getAid());
        }
        C01W0 c01w0LIZIZ = C1022490cbc.LIZIZ(awemeLIZIZ);
        Pair pair = null;
        String str = null;
        if (c01w0LIZIZ != null) {
            Map<String, Integer> mapLIZIZ = c01w0LIZIZ.LIZIZ();
            if (mapLIZIZ != null) {
                num2 = mapLIZIZ.get(awemeLIZIZ.getAid());
            } else {
                num2 = null;
            }
            Map<String, String> mapLIZ = c01w0LIZIZ.LIZ();
            if (mapLIZ != null) {
                str = mapLIZ.get(awemeLIZIZ.getAid());
            }
            pair = new Pair(num2, str);
            Integer num3 = (Integer) pair.getFirst();
            if (num3 != null && num3.intValue() == 0) {
                String str2 = (String) pair.getSecond();
                if (str2 != null) {
                    LJFF(awemeLIZIZ, str2);
                }
                return new C1013280cMl(awemeLIZIZ, i);
            }
        }
        if (pair != null && (num = (Integer) pair.getFirst()) != null) {
            iIntValue = num.intValue();
        }
        return new C1013270cMk(iIntValue + 5, i, awemeLIZIZ.getAid());
    }

    public static String LJ(Aweme aweme) {
        String nickname;
        BottomBarInfo bottomBarInfo;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme_id: ");
        sb.append(aweme.getAid());
        sb.append(", nick_name: ");
        User author = aweme.getAuthor();
        String strRelease = null;
        if (author != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(", yellow_bar = ");
        List<BottomBarInfo> list = aweme.commonBarInfo;
        if (list != null && (bottomBarInfo = (BottomBarInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            BottomBarTitle bottomBarTitle = bottomBarInfo.title;
            if (bottomBarTitle != null) {
                str = bottomBarTitle.text;
            } else {
                str = null;
            }
            sb2.append(str);
            sb2.append(" - ");
            BottomBarContent bottomBarContent = bottomBarInfo.mainContent;
            if (bottomBarContent != null) {
                strRelease = bottomBarContent.text;
            }
            sb2.append(strRelease);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        sb.append(", desc: ");
        sb.append(aweme.getDesc());
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZJ(int i, Aweme aweme) {
        HotSpotChannelCacheSourceAB.LIZ.getClass();
        if (!HotSpotChannelCacheSourceAB.LIZ()) {
            return true;
        }
        C1022490cbc c1022490cbc = C1022490cbc.LIZ;
        long j = LIZIZ().getLong("hot_spot_channel_time_cache", 0L);
        c1022490cbc.getClass();
        if (!C1022490cbc.LIZ(j)) {
            return true;
        }
        String string = LIZIZ().getString("hot_spot_channel_aid_cache", "");
        Intrinsics.checkNotNull(string);
        if (string.length() == 0) {
            return true;
        }
        if (!Intrinsics.areEqual(string, aweme.getAid()) && LIZIZ().getInt("hot_spot_channel_from_cache", UserPublishActiveness.INVALID_VALUE) >= i) {
            return true;
        }
        return false;
    }

    public static void LJFF(Aweme aweme, String str) {
        Object objCreateFailure;
        String str2;
        try {
            objCreateFailure = (List) GsonProvider.CC.get().getGson().fromJson(str, new TypeToken<List<? extends BottomBarInfo>>() { // from class: X.0Fg6
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.xt.ca.rep.HotSpotChannelDiskCache", "toBottomBarInfo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        List<BottomBarInfo> list = null;
        Object obj = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        List<BottomBarInfo> list2 = (List) objCreateFailure;
        if (list2 != null) {
            if (((Boolean) HotSpotChannelBarPrioritySwitch.LIZ.getValue()).booleanValue()) {
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    BottomBarInfo bottomBarInfo = (BottomBarInfo) next;
                    if (bottomBarInfo != null) {
                        str2 = bottomBarInfo.id;
                    } else {
                        str2 = null;
                    }
                    if (Intrinsics.areEqual(str2, "trending_page")) {
                        obj = next;
                        break;
                    }
                }
                BottomBarInfo bottomBarInfo2 = (BottomBarInfo) obj;
                if (bottomBarInfo2 != null) {
                    bottomBarInfo2.priority = ((Number) HotSpotChannelBarPriority.LIZ.getValue()).intValue();
                }
            }
            list = list2;
        }
        aweme.commonBarInfo = list;
    }

    public final synchronized void LIZLLL(int i, List awemeList) {
        String strLJ;
        Object next;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Iterator it = awemeList.iterator();
        while (true) {
            strLJ = null;
            if (it.hasNext()) {
                next = it.next();
                Aweme aweme = (Aweme) next;
                if (!aweme.isLive() && !aweme.isAd()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Aweme aweme2 = (Aweme) next;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveToDisk: ");
        if (aweme2 != null) {
            strLJ = LJ(aweme2);
        }
        sb.append(strLJ);
        sb.append(", from: ");
        sb.append(i);
        StringBuilderCache.release(sb);
        Aweme aweme3 = (Aweme) next;
        if (aweme3 == null) {
            return;
        }
        if (LIZJ(i, aweme3)) {
            LIZIZ().storeLong("hot_spot_channel_time_cache", System.currentTimeMillis());
            LIZIZ().storeString("hot_spot_channel_aid_cache", aweme3.getAid());
            LIZIZ().storeInt("hot_spot_channel_from_cache", i);
            C705602iR.LIZLLL((C705602iR) LIZJ.getValue(), aweme3, new ALambdaS70S0001000_23(i, 11), new ALambdaS37S0001000_23(i, 4));
        }
    }
}
