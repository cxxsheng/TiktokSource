package com.ss.android.ugc.aweme.emoji.smallemoji.hades;

import X.C1720340ulB;
import X.C1739920vGl;
import X.C1742360vKh;
import X.InterfaceC1712440uYR;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.OnlineSmallEmojiResManager;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.model.OnlineSmallEmoji;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.model.OnlineSmallEmojiResInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS29S0010000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes29.dex */
public final class HadesEmojiResManager implements InterfaceC1712440uYR {
    public static final HadesEmojiResManager LIZ = new HadesEmojiResManager();
    public static final LinkedHashMap<String, String> LIZIZ = new LinkedHashMap<>(256);
    public static List<String> LIZJ = CollectionsKt__CollectionsKt.emptyList();
    public static String LIZLLL;
    public static boolean LJ;

    public final void LJIIIIZZ() {
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"[爱心]", "[赞]", "[大笑]", "[捂脸]", "[看]", "[屎]"});
        C1739920vGl.LIZ().LIZLLL(listListOf);
        LIZJ = listListOf;
    }

    public static List LJII() {
        List list;
        if (!LJ) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> list2 = LIZJ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (LJ(LIZIZ.get(obj)).length() != 0) {
                arrayList.add(obj);
            }
        }
        final List list3 = CollectionsKt___CollectionsKt.toList(arrayList);
        if (6 - list3.size() <= 0) {
            list = CollectionsKt__CollectionsKt.emptyList();
        } else {
            list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.take(SequencesKt___SequencesKt.filterNot(SequencesKt___SequencesKt.filterNot(MapsKt___MapsKt.asSequence(LIZIZ), new Function1<Map.Entry<? extends String, ? extends String>, Boolean>() { // from class: com.ss.android.ugc.aweme.emoji.smallemoji.hades.HadesEmojiResManager$loadRecentEmojiAndTrySetSP$supplementRecentKeys$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Map.Entry<? extends String, ? extends String> entry) {
                    Map.Entry<? extends String, ? extends String> it = entry;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(list3.contains(it.getKey()));
                }
            }), AFLambdaS377S0000000_19.get$arr$(311)), 6 - list3.size()), (HadesEmojiResManager$loadRecentEmojiAndTrySetSP$supplementRecentKeys$3) new Function1<Map.Entry<? extends String, ? extends String>, String>() { // from class: com.ss.android.ugc.aweme.emoji.smallemoji.hades.HadesEmojiResManager$loadRecentEmojiAndTrySetSP$supplementRecentKeys$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(Map.Entry<? extends String, ? extends String> entry) {
                    Map.Entry<? extends String, ? extends String> it = entry;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return it.getKey();
                }
            }));
        }
        List<String> listPlus = CollectionsKt___CollectionsKt.plus((Collection) list3, (Iterable) list);
        if (!list.isEmpty()) {
            C1739920vGl.LIZ().LIZLLL(listPlus);
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str : listPlus) {
            String strLJ = LJ(LIZIZ.get(str));
            if (strLJ.length() > 0) {
                C1720340ulB c1720340ulB = new C1720340ulB();
                c1720340ulB.LIZJ = str;
                c1720340ulB.LIZIZ = strLJ;
                arrayList2.add(c1720340ulB);
            }
        }
        return arrayList2;
    }

    public final Bitmap LJI(String str) {
        OnlineSmallEmojiResManager onlineSmallEmojiResManager = OnlineSmallEmojiResManager.LJIILIIL;
        return OnlineSmallEmojiResManager.LJIILIIL.LJIIIZ(str);
    }

    public static String LJ(String str) {
        String str2;
        if (str == null || (str2 = LIZLLL) == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(str2);
        sb.append(File.separator);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1712440uYR
    public final List<C1720340ulB> LIZ(boolean z) {
        if (!LJ) {
            return new ArrayList();
        }
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filterNot(MapsKt___MapsKt.asSequence(LIZIZ), new ALambdaS29S0010000_19(z, 11)), AFLambdaS392S0000000_34.get$arr$(9)));
    }

    public final C1720340ulB LIZLLL(String str) {
        String str2;
        if (str == null || (str2 = LIZIZ.get(str)) == null) {
            return null;
        }
        String strLJ = LJ(str2);
        if (strLJ.length() == 0) {
            return null;
        }
        C1720340ulB c1720340ulB = new C1720340ulB();
        c1720340ulB.LIZJ = str;
        c1720340ulB.LIZIZ = strLJ;
        return c1720340ulB;
    }

    @Override // X.InterfaceC1712440uYR
    public final void LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ArrayList arrayList = new ArrayList();
        arrayList.add(key);
        List<String> list = LIZJ;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(obj, key)) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        LIZJ = CollectionsKt___CollectionsKt.take(arrayList, 6);
        C1739920vGl.LIZ().LIZLLL(LIZJ);
    }

    public static void LJFF(OnlineSmallEmojiResInfo info) {
        List<String> listListOf;
        Intrinsics.checkNotNullParameter(info, "info");
        LIZLLL = info.getPicFileDirPath();
        List<OnlineSmallEmoji> stickers = info.getStickers();
        if (stickers != null && !stickers.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(256);
            for (OnlineSmallEmoji onlineSmallEmoji : SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(stickers), AFLambdaS392S0000000_34.get$arr$(8))) {
                linkedHashMap.put(onlineSmallEmoji.getDisplayName(), onlineSmallEmoji.getUri());
            }
            LIZIZ.putAll(linkedHashMap);
        }
        C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
        c1739920vGlLIZ.getClass();
        try {
            listListOf = C1742360vKh.LIZIZ(String[].class, c1739920vGlLIZ.LIZ.getString("recent_hades_emoji_list", ""));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.bus", "grec5hademkli", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (listListOf == null) {
            listListOf = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listListOf.size() < 6) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"[爱心]", "[赞]", "[大笑]", "[捂脸]", "[看]", "[屎]"});
        }
        LIZJ = listListOf;
        LJ = true;
    }

    public final void LIZJ(RemoteImageView view, C1720340ulB emoji) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        OnlineSmallEmojiResManager onlineSmallEmojiResManager = OnlineSmallEmojiResManager.LJIILIIL;
        OnlineSmallEmojiResManager.LJIILIIL.LIZIZ(view, emoji, null, null);
    }
}
