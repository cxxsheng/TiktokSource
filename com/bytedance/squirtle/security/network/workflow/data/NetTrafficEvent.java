package com.bytedance.squirtle.security.network.workflow.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes.dex */
public final class NetTrafficEvent {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.squirtle.security.network.workflow.data.NetTrafficEvent$url$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String string;
            StringBuilder sb = new StringBuilder();
            sb.append(this.this$0.LJI);
            sb.append("://");
            sb.append(this.this$0.LJII);
            sb.append(this.this$0.LJIIJ);
            if (this.this$0.LJIIIIZZ.isEmpty()) {
                string = "";
            } else {
                StringBuilder sb2 = new StringBuilder("?");
                Map<String, List<String>> map = this.this$0.LJIIIIZZ;
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                    List<String> value = entry.getValue();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
                    for (String str : value) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(entry.getKey());
                        sb3.append('=');
                        sb3.append(str);
                        arrayList2.add(StringBuilderCache.release(sb3));
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
                }
                sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, "&", null, null, 0, null, null, 62, null));
                string = sb2.toString();
            }
            sb.append(string);
            return sb.toString();
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.squirtle.security.network.workflow.data.NetTrafficEvent$purifiedUrl$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String str;
            Object next;
            int length;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.this$0.LJI);
            sb.append("://");
            String string = this.this$0.LJII;
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"."}, false, 2, 2, (Object) null);
            if (listSplit$default.size() >= 2 && (str = (String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(0), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 2, 2, (Object) null))) != null) {
                Iterator it = SequencesKt___SequencesKt.withIndex(StringsKt___StringsKt.asSequence(str)).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Character.isDigit(((Character) ((IndexedValue) next).getValue()).charValue())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                IndexedValue indexedValue = (IndexedValue) next;
                if (indexedValue != null) {
                    length = indexedValue.getIndex();
                } else {
                    length = str.length();
                }
                StringBuilder sb2 = new StringBuilder();
                String strSubstring = str.substring(0, length);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                sb2.append(strSubstring);
                sb2.append("*.");
                sb2.append((String) listSplit$default.get(1));
                string = sb2.toString();
            }
            sb.append(string);
            sb.append(this.this$0.LJIIJ);
            return StringBuilderCache.release(sb);
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.squirtle.security.network.workflow.data.NetTrafficEvent$hostAndPath$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            if (this.this$0.LJIIJ.length() == 0) {
                return this.this$0.LJII;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.this$0.LJII);
            sb.append(this.this$0.LJIIJ);
            return StringBuilderCache.release(sb);
        }
    });
    public final String LIZLLL;
    public final String LJ;
    public final Map<String, List<String>> LJFF;
    public final String LJI;
    public final String LJII;
    public final Map<String, List<String>> LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final int LJIIJJI;
    public final Map<String, List<String>> LJIIL;
    public final String LJIILIIL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, Integer.valueOf(this.LJIIJJI), this.LJIIL, this.LJIILIIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NetTrafficEvent) {
            return CheckNpe.checkEqual(((NetTrafficEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetTrafficEvent:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NetTrafficEvent(String str, String str2, Map<String, ? extends List<String>> map, String str3, String str4, Map<String, ? extends List<String>> map2, String str5, String str6, int i, Map<String, ? extends List<String>> map3, String str7) {
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = map;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = map2;
        this.LJIIIZ = str5;
        this.LJIIJ = str6;
        this.LJIIJJI = i;
        this.LJIIL = map3;
        this.LJIILIIL = str7;
    }
}
