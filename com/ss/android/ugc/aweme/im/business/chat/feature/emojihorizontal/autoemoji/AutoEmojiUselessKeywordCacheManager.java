package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji;

import X.C0KPY;
import X.C1789570wYq;
import X.C521110KPa;
import X.C559630LqQ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.hotcache.AutoEmojiDatabase;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes5.dex */
public final class AutoEmojiUselessKeywordCacheManager {
    public static final IMModuleTag LIZ = IMModuleTag.AUTO_EMOJI_USELESS_KEYWORD;
    public static final int LIZIZ = 7;
    public static final int LIZJ = 1000;
    public static final int LIZLLL = 1500;
    public static final int LJ = 7200000;
    public static final int LJFF = -1;
    public static final Map<String, C521110KPa> LJI = new HashMap();
    public static final NavigableMap<Long, String> LJII = new TreeMap();
    public static boolean LJIIIIZZ;
    public static int LJIIIZ;
    public static long LJIIJ;

    public static C0KPY LIZ() {
        AutoEmojiDatabase autoEmojiDatabaseLIZIZ = C1789570wYq.LIZ.LIZIZ();
        if (autoEmojiDatabaseLIZIZ == null) {
            C559630LqQ.LJI(new IllegalStateException("db null"), false, false, 14);
            return null;
        }
        return autoEmojiDatabaseLIZIZ.LJ();
    }

    @JvmStatic
    public static final long LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = LJFF;
        if (i >= 0) {
            Calendar calendar = Calendar.getInstance(Locale.CHINA);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            long timeInMillis = calendar.getTimeInMillis() + i;
            if (jCurrentTimeMillis < timeInMillis) {
                return timeInMillis - 86400000;
            }
            return timeInMillis;
        }
        return jCurrentTimeMillis - LJ;
    }

    @JvmStatic
    public static final void LIZJ() {
        IMModuleTag iMModuleTag = LIZ;
        IMLog2.LIZ(iMModuleTag, "onChatCreate", null);
        LJIIIZ++;
        if (LJIIIIZZ) {
            IMLog2.LJIIJ(iMModuleTag, "already available", null);
            return;
        }
        C0KPY c0kpyLIZ = LIZ();
        if (c0kpyLIZ == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(ImThreadManager.LJ()), null, null, new AutoEmojiUselessKeywordCacheManager$onChatCreate$1(c0kpyLIZ, null), 3, null);
    }

    @JvmStatic
    public static final void LIZLLL(String keyword, boolean z) {
        Map.Entry entryPollFirstEntry;
        Object value;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        IMModuleTag iMModuleTag = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPutCache: keyword=");
        sb.append(keyword);
        sb.append(", length=");
        sb.append(keyword.length());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!LJIIIIZZ) {
            IMLog2.LJIIJ(iMModuleTag, "tryPutCache: not active", null);
            return;
        }
        if (keyword.length() > LIZIZ) {
            return;
        }
        C521110KPa c521110KPa = new C521110KPa(keyword, System.currentTimeMillis());
        HashMap map = (HashMap) LJI;
        map.put(keyword, c521110KPa);
        NavigableMap<Long, String> navigableMap = LJII;
        long j = LJIIJ;
        LJIIJ = 1 + j;
        TreeMap treeMap = (TreeMap) navigableMap;
        treeMap.put(Long.valueOf(j), keyword);
        if (map.size() > LIZJ && (entryPollFirstEntry = treeMap.pollFirstEntry()) != null && (value = entryPollFirstEntry.getValue()) != null) {
            map.remove(value);
        }
        if (!z) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(ImThreadManager.LJ()), null, null, new AutoEmojiUselessKeywordCacheManager$tryPutCache$2(c521110KPa, null), 3, null);
    }
}
