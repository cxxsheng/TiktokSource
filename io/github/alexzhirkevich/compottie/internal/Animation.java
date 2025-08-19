package io.github.alexzhirkevich.compottie.internal;

import X.C0ESC;
import X.C0EUM;
import X.C369170ESq;
import X.C369550EUc;
import X.C369640EUl;
import X.C369680EUp;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.assets.CharacterData;
import io.github.alexzhirkevich.compottie.internal.assets.FontList;
import io.github.alexzhirkevich.compottie.internal.assets.LottieAsset;
import io.github.alexzhirkevich.compottie.internal.helpers.Marker;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonClassDiscriminator;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonElementSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class Animation {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIILIIL;
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final String LJFF;
    public final List<C0EUM> LJI;
    public final List<LottieAsset> LJII;
    public final FontList LJIIIIZZ;
    public final List<CharacterData> LJIIIZ;
    public final List<Marker> LJIIJ;
    public final Map<String, JsonElement> LJIIJJI;
    public final C369550EUc LJIIL;

    public static final class Companion {
        public final KSerializer<Animation> serializer() {
            return C369640EUl.LIZ;
        }
    }

    static {
        final String str = "ty";
        LJIILIIL = new KSerializer[]{null, null, null, null, null, null, new ArrayListSerializer(new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(C0EUM.class), new Annotation[]{new JsonClassDiscriminator(str) { // from class: io.github.alexzhirkevich.compottie.internal.Animation$Companion$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0
            public final /* synthetic */ String discriminator;

            {
                Intrinsics.checkNotNullParameter(str, "discriminator");
                this.discriminator = str;
            }

            @Override // java.lang.annotation.Annotation
            public final /* synthetic */ Class annotationType() {
                return JsonClassDiscriminator.class;
            }

            @Override // kotlinx.serialization.json.JsonClassDiscriminator
            public final /* synthetic */ String discriminator() {
                return this.discriminator;
            }

            @Override // java.lang.annotation.Annotation
            public final boolean equals(Object obj) {
                return (obj instanceof JsonClassDiscriminator) && Intrinsics.areEqual(discriminator(), ((JsonClassDiscriminator) obj).discriminator());
            }

            @Override // java.lang.annotation.Annotation
            public final int hashCode() {
                return this.discriminator.hashCode() ^ 707790692;
            }

            @Override // java.lang.annotation.Annotation
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@kotlinx.serialization.json.JsonClassDiscriminator(discriminator=");
                sb.append(this.discriminator);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }
        }})), new ArrayListSerializer(new C0ESC()), null, new ArrayListSerializer(C369680EUp.LIZ), new ArrayListSerializer(C369170ESq.LIZ), new LinkedHashMapSerializer(StringSerializer.INSTANCE, JsonElementSerializer.INSTANCE)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, java.util.List<? extends X.0EUM>, java.util.List<X.0EUM>] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, java.util.List<? extends io.github.alexzhirkevich.compottie.internal.assets.LottieAsset>, java.util.List<io.github.alexzhirkevich.compottie.internal.assets.LottieAsset>] */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.util.Map, java.util.Map<java.lang.String, ? extends kotlinx.serialization.json.JsonElement>, java.util.Map<java.lang.String, kotlinx.serialization.json.JsonElement>] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public Animation(float f, float f2, float f3, float f4, float f5, String str, List<? extends C0EUM> layers, List<? extends LottieAsset> assets, FontList fontList, List<CharacterData> chars, List<Marker> markers, Map<String, ? extends JsonElement> map) {
        ?? EmptyMap;
        Intrinsics.checkNotNullParameter(layers, "layers");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(chars, "chars");
        Intrinsics.checkNotNullParameter(markers, "markers");
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
        this.LJFF = str;
        this.LJI = layers;
        this.LJII = assets;
        this.LJIIIIZZ = fontList;
        this.LJIIIZ = chars;
        this.LJIIJ = markers;
        this.LJIIJJI = map;
        if (map != 0) {
            EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Object obj = JsonElementKt.getJsonObject((JsonElement) entry.getValue()).get((Object) "p");
                if (obj != null) {
                    EmptyMap.put(key, obj);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid slottable property: ");
                    sb.append(entry.getValue());
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
            }
        } else {
            EmptyMap = MapsKt__MapsKt.emptyMap();
        }
        this.LJIIL = new C369550EUc(EmptyMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public Animation(int i, float f, float f2, float f3, float f4, float f5, String str, List list, List list2, FontList fontList, List list3, List list4, Map map) {
        ?? EmptyMap;
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, C369640EUl.LIZIZ);
        }
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str;
        }
        if ((i & 64) == 0) {
            this.LJI = CollectionsKt__CollectionsKt.emptyList();
        } else {
            this.LJI = list;
        }
        if ((i & 128) == 0) {
            this.LJII = CollectionsKt__CollectionsKt.emptyList();
        } else {
            this.LJII = list2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = fontList;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = CollectionsKt__CollectionsKt.emptyList();
        } else {
            this.LJIIIZ = list3;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = CollectionsKt__CollectionsKt.emptyList();
        } else {
            this.LJIIJ = list4;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = map;
        }
        Map<String, JsonElement> map2 = this.LJIIJJI;
        if (map2 != null) {
            EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Object obj = JsonElementKt.getJsonObject((JsonElement) entry.getValue()).get((Object) "p");
                if (obj != null) {
                    EmptyMap.put(key, obj);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid slottable property: ");
                    sb.append(entry.getValue());
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
            }
        } else {
            EmptyMap = MapsKt__MapsKt.emptyMap();
        }
        this.LJIIL = new C369550EUc(EmptyMap);
    }
}
