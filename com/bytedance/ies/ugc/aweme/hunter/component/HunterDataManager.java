package com.bytedance.ies.ugc.aweme.hunter.component;

import X.C13S7;
import X.C1682780tmb;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HunterDataManager {
    public static final HunterDataManager INSTANCE = new HunterDataManager();
    public static final C1682780tmb LIZ = new C1682780tmb();

    public static void LIZ(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        C1682780tmb c1682780tmb = LIZ;
        c1682780tmb.getClass();
        ((HashMap) c1682780tmb.LIZ).remove(cacheKey);
    }

    public static Aweme LIZJ(int i, String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        C1682780tmb c1682780tmb = LIZ;
        c1682780tmb.getClass();
        List list = (List) ((HashMap) c1682780tmb.LIZ).get(cacheKey);
        if (list != null) {
            return (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, i);
        }
        return null;
    }

    public static void LIZIZ(int i, String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        C1682780tmb c1682780tmb = LIZ;
        c1682780tmb.getClass();
        Map<String, ISimPlayer> map = c1682780tmb.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cacheKey);
        sb.append('_');
        sb.append(i);
        ((HashMap) map).remove(StringBuilderCache.release(sb));
    }

    public static ISimPlayer LIZLLL(int i, String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        C1682780tmb c1682780tmb = LIZ;
        c1682780tmb.getClass();
        Map<String, ISimPlayer> map = c1682780tmb.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cacheKey);
        sb.append('_');
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        HashMap map2 = (HashMap) map;
        Object objCreatePlayer = map2.get(strRelease);
        if (objCreatePlayer == null) {
            objCreatePlayer = ISimPlayerService.Companion.get().createPlayer();
            map2.put(strRelease, objCreatePlayer);
        }
        return (ISimPlayer) objCreatePlayer;
    }

    public final void relateAwemesForKey(List<? extends Aweme> awemeList, String cacheKey) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(awemeList, 0);
        if (aweme != null) {
            C13S7.LJIIJJI(aweme);
        }
        C1682780tmb c1682780tmb = LIZ;
        c1682780tmb.getClass();
        ((HashMap) c1682780tmb.LIZ).put(cacheKey, awemeList);
    }

    public static void LJ(String cacheKey, int i, ISimPlayer player) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(player, "player");
        C1682780tmb c1682780tmb = LIZ;
        c1682780tmb.getClass();
        Map<String, ISimPlayer> map = c1682780tmb.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cacheKey);
        sb.append('_');
        sb.append(i);
        ((HashMap) map).put(StringBuilderCache.release(sb), player);
    }
}
