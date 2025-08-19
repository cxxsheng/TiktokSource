package com.bytedance.ies.security.network;

import X.C039B;
import X.C1242280iK7;
import com.bytedance.ies.security.settings.TTNetAlertReportSettings;
import com.bytedance.squirtle.security.network.workflow.data.NetTrafficEvent;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes21.dex */
public final class TransformTrafficContentKt {
    public static final Map<String, List<String>> LIZ = MapsKt__MapsKt.emptyMap();

    public static final NetTrafficEvent LIZ(C1242280iK7 content) {
        Map<String, List<String>> map;
        Map<String, List<String>> map2;
        String strInvoke;
        Map<String, List<String>> map3;
        String strInvoke2;
        Map<String, List<String>> mapInvoke;
        Sequence sequenceAsSequence;
        Sequence map4;
        Function0<String> function0;
        Map<String, List<String>> mapInvoke2;
        Sequence sequenceAsSequence2;
        Sequence map5;
        Map<String, List<String>> mapInvoke3;
        Sequence sequenceAsSequence3;
        Sequence map6;
        Intrinsics.checkNotNullParameter(content, "content");
        String str = content.LIZ;
        if (str == null) {
            str = "unknown_from_timon";
        }
        String str2 = content.LJ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        Function0<Map<String, List<String>>> function02 = content.LJI;
        if (function02 == null || (mapInvoke3 = function02.invoke()) == null || (sequenceAsSequence3 = MapsKt___MapsKt.asSequence(mapInvoke3)) == null || (map6 = SequencesKt___SequencesKt.map(sequenceAsSequence3, (TransformTrafficContentKt$transformTrafficContent$1) new Function1<Map.Entry<? extends String, ? extends List<? extends String>>, Pair<? extends String, ? extends List<? extends String>>>() { // from class: com.bytedance.ies.security.network.TransformTrafficContentKt$transformTrafficContent$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Pair<? extends String, ? extends List<? extends String>> invoke(Map.Entry<? extends String, ? extends List<? extends String>> entry) {
                Map.Entry<? extends String, ? extends List<? extends String>> it = entry;
                Intrinsics.checkNotNullParameter(it, "it");
                String key = it.getKey();
                List<? extends String> value = it.getValue();
                if (value == null) {
                    value = CollectionsKt__CollectionsKt.emptyList();
                }
                return TuplesKt.to(key, value);
            }
        })) == null || (map = MapsKt__MapsKt.toMap(map6)) == null) {
            map = LIZ;
        }
        String str4 = content.LIZIZ;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = content.LIZJ;
        Function0<Map<String, List<String>>> function03 = content.LJFF;
        if (function03 == null || (mapInvoke2 = function03.invoke()) == null || (sequenceAsSequence2 = MapsKt___MapsKt.asSequence(mapInvoke2)) == null || (map5 = SequencesKt___SequencesKt.map(sequenceAsSequence2, (TransformTrafficContentKt$transformTrafficContent$2) new Function1<Map.Entry<? extends String, ? extends List<? extends String>>, Pair<? extends String, ? extends List<? extends String>>>() { // from class: com.bytedance.ies.security.network.TransformTrafficContentKt$transformTrafficContent$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Pair<? extends String, ? extends List<? extends String>> invoke(Map.Entry<? extends String, ? extends List<? extends String>> entry) {
                Map.Entry<? extends String, ? extends List<? extends String>> it = entry;
                Intrinsics.checkNotNullParameter(it, "it");
                String key = it.getKey();
                List<? extends String> value = it.getValue();
                if (value == null) {
                    value = CollectionsKt__CollectionsKt.emptyList();
                }
                return TuplesKt.to(key, value);
            }
        })) == null || (map2 = MapsKt__MapsKt.toMap(map5)) == null) {
            map2 = LIZ;
        }
        String str6 = content.LIZLLL;
        if (!((C039B) TTNetAlertReportSettings.LIZIZ.getValue()).LIZIZ() || (function0 = content.LJII) == null || (strInvoke = function0.invoke()) == null) {
            strInvoke = "{}";
        }
        int i = content.LJIIIIZZ;
        Function0<Map<String, List<String>>> function04 = content.LJIIL;
        if (function04 == null || (mapInvoke = function04.invoke()) == null || (sequenceAsSequence = MapsKt___MapsKt.asSequence(mapInvoke)) == null || (map4 = SequencesKt___SequencesKt.map(sequenceAsSequence, (TransformTrafficContentKt$transformTrafficContent$3) new Function1<Map.Entry<? extends String, ? extends List<? extends String>>, Pair<? extends String, ? extends List<? extends String>>>() { // from class: com.bytedance.ies.security.network.TransformTrafficContentKt$transformTrafficContent$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Pair<? extends String, ? extends List<? extends String>> invoke(Map.Entry<? extends String, ? extends List<? extends String>> entry) {
                Map.Entry<? extends String, ? extends List<? extends String>> it = entry;
                Intrinsics.checkNotNullParameter(it, "it");
                String key = it.getKey();
                List<? extends String> value = it.getValue();
                if (value == null) {
                    value = CollectionsKt__CollectionsKt.emptyList();
                }
                return TuplesKt.to(key, value);
            }
        })) == null || (map3 = MapsKt__MapsKt.toMap(map4)) == null) {
            map3 = LIZ;
        }
        Function0<String> function05 = content.LJIILIIL;
        if (function05 != null && (strInvoke2 = function05.invoke()) != null) {
            str3 = strInvoke2;
        }
        return new NetTrafficEvent(str, str2, map, str4, str5, map2, strInvoke, str6, i, map3, str3);
    }
}
