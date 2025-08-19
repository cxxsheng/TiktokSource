package com.ss.android.ugc.aweme.c2recommend.helper;

import X.C0G0D;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class StringIntMap {
    public final HashMap<String, Integer> LIZ;

    public final String toString() {
        System.currentTimeMillis();
        Set<Map.Entry<String, Integer>> setEntrySet = this.LIZ.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(setEntrySet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (StringIntMap$toString$useTime$1$1) new Function1<Map.Entry<String, Integer>, CharSequence>() { // from class: com.ss.android.ugc.aweme.c2recommend.helper.StringIntMap$toString$useTime$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<String, Integer> entry) {
                Map.Entry<String, Integer> it = entry;
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(it.getKey());
                sb.append(',');
                sb.append(it.getValue().intValue());
                return StringBuilderCache.release(sb);
            }
        }, 30, null);
        System.currentTimeMillis();
        return strJoinToString$default;
    }

    public final int LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C0G0D.LJI(this.LIZ.get(key));
    }

    public StringIntMap(String value) {
        List listSplit$default;
        List listChunked;
        Intrinsics.checkNotNullParameter(value, "value");
        HashMap<String, Integer> map = new HashMap<>();
        this.LIZ = map;
        System.currentTimeMillis();
        try {
            if ((!StringsKt__StringsKt.isBlank(value)) && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && listSplit$default.size() % 2 == 0 && (listChunked = CollectionsKt___CollectionsKt.chunked(listSplit$default, 2, (StringIntMap$useTime$1$3) new Function1<List<? extends String>, Pair<? extends String, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.c2recommend.helper.StringIntMap$useTime$1$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Pair<? extends String, ? extends Integer> invoke(List<? extends String> list) {
                    List<? extends String> list2 = list;
                    Intrinsics.checkNotNullParameter(list2, "<destruct>");
                    return TuplesKt.to(list2.get(0), Integer.valueOf(Integer.parseInt(list2.get(1))));
                }
            })) != null) {
                MapsKt.toMap(listChunked, map);
            }
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.h.str42", "<i", "java/lang/NumberFormatException", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e);
        }
        System.currentTimeMillis();
    }
}
