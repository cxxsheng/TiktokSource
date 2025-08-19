package io.github.alexzhirkevich.compottie.internal.assets;

import X.C0ETV;
import X.C368980ERx;
import io.github.alexzhirkevich.compottie.assets.LottieFontSpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FontList {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(C0ETV.LIZ)};
    public final List<LottieFontAsset> LIZ;
    public final Map<String, LottieFontSpec> LIZIZ;

    public static final class Companion {
        public final KSerializer<FontList> serializer() {
            return C368980ERx.LIZ;
        }
    }

    public FontList(List<LottieFontAsset> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
        ArrayList arrayList = new ArrayList();
        for (LottieFontAsset lottieFontAsset : list) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(lottieFontAsset.LIZIZ, lottieFontAsset.LJIIIZ.getValue()), TuplesKt.to(lottieFontAsset.LIZ, lottieFontAsset.LJIIIZ.getValue())}));
        }
        this.LIZIZ = MapsKt__MapsKt.toMap(arrayList);
    }

    public FontList(int i, List list) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, C368980ERx.LIZIZ);
        }
        this.LIZ = list;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LottieFontAsset lottieFontAsset = (LottieFontAsset) it.next();
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(lottieFontAsset.LIZIZ, lottieFontAsset.LJIIIZ.getValue()), TuplesKt.to(lottieFontAsset.LIZ, lottieFontAsset.LJIIIZ.getValue())}));
        }
        this.LIZIZ = MapsKt__MapsKt.toMap(arrayList);
    }
}
