package io.github.alexzhirkevich.compottie.internal.animation;

import X.C0ES3;
import X.C0ESM;
import X.C0ET5;
import X.C0EV2;
import X.C0EX1;
import X.C368920ERr;
import X.C368930ERs;
import X.C370460EXp;
import com.amap.api.col.s.cj;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVectorN;
import io.github.alexzhirkevich.compottie.internal.animation.VectorKeyframe;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonContentPolymorphicSerializer;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.JsonTransformingSerializer;

@Serializable(with = C0ES3.class)
/* loaded from: classes54.dex */
public abstract class AnimatedVectorN extends C0ET5<List<? extends Float>> {
    public static final Companion Companion = new Companion();

    @Serializable
    public static final class Animated extends AnimatedVectorN implements C0EX1 {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LJFF = {new ArrayListSerializer(C0ESM.LIZ), null, null};
        public final List<VectorKeyframe> LIZIZ;
        public final String LIZJ;
        public final Integer LIZLLL;
        public final C370460EXp<List<Float>, List<Float>, VectorKeyframe> LJ;

        public static final class Companion {
            public final KSerializer<Animated> serializer() {
                return C368920ERr.LIZ;
            }
        }

        @Override // X.C0EX1
        public final List<VectorKeyframe> LIZLLL() {
            return this.LIZIZ;
        }

        @Override // X.C0ET4
        public final String LJFF() {
            return this.LIZJ;
        }

        @Override // X.C0ET8
        public final Integer getIndex() {
            return this.LIZLLL;
        }

        @Override // X.C0ET8
        public final Object LIZ(C0EV2 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return this.LJ.LIZ(state);
        }

        public Animated(int i, Integer num, String str, List list) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, C368920ERr.LIZIZ);
            }
            this.LIZIZ = list;
            if ((i & 2) == 0) {
                this.LIZJ = null;
            } else {
                this.LIZJ = str;
            }
            if ((i & 4) == 0) {
                this.LIZLLL = null;
            } else {
                this.LIZLLL = num;
            }
            LJI();
            this.LJ = new C370460EXp<>(this.LIZLLL, list, CollectionsKt__CollectionsKt.emptyList(), new Function4() { // from class: X.0EST
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    VectorKeyframe BaseKeyframeAnimation = (VectorKeyframe) obj;
                    List s = (List) obj2;
                    List e = (List) obj3;
                    float fFloatValue = ((Float) obj4).floatValue();
                    Intrinsics.checkNotNullParameter(BaseKeyframeAnimation, "$this$BaseKeyframeAnimation");
                    Intrinsics.checkNotNullParameter(s, "s");
                    Intrinsics.checkNotNullParameter(e, "e");
                    float fLIZ = BaseKeyframeAnimation.LIZ.LJ.LIZ(fFloatValue);
                    int iMin = Math.min(s.size(), e.size());
                    ArrayList arrayList = new ArrayList(iMin);
                    for (int i2 = 0; i2 < iMin; i2++) {
                        arrayList.add(Float.valueOf(C0ESY.LIZ(((Number) s.get(i2)).floatValue(), ((Number) e.get(i2)).floatValue(), fLIZ)));
                    }
                    return arrayList;
                }
            });
        }
    }

    @Serializable
    public static final class Default extends AnimatedVectorN {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LJ = {new JsonTransformingSerializer<List<? extends Float>>() { // from class: X.0ESH
            {
                BuiltinSerializersKt.ListSerializer(BuiltinSerializersKt.serializer(FloatCompanionObject.INSTANCE));
            }

            @Override // kotlinx.serialization.json.JsonTransformingSerializer
            public final JsonElement transformDeserialize(JsonElement element) {
                Intrinsics.checkNotNullParameter(element, "element");
                if (element instanceof JsonPrimitive) {
                    return new JsonArray(CollectionsKt__CollectionsJVMKt.listOf(element));
                }
                return element;
            }
        }, null, null};
        public final List<Float> LIZIZ;
        public final String LIZJ;
        public final Integer LIZLLL;

        public static final class Companion {
            public final KSerializer<Default> serializer() {
                return C368930ERs.LIZ;
            }
        }

        @Override // X.C0ET4
        public final String LJFF() {
            return this.LIZJ;
        }

        @Override // X.C0ET8
        public final Integer getIndex() {
            return this.LIZLLL;
        }

        @Override // X.C0ET8
        public final Object LIZ(C0EV2 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return this.LIZIZ;
        }

        public Default(int i, Integer num, String str, List list) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, C368930ERs.LIZIZ);
            }
            this.LIZIZ = list;
            if ((i & 2) == 0) {
                this.LIZJ = null;
            } else {
                this.LIZJ = str;
            }
            if ((i & 4) == 0) {
                this.LIZLLL = null;
            } else {
                this.LIZLLL = num;
            }
            LJI();
        }
    }

    public static final class Companion {
        public final KSerializer<AnimatedVectorN> serializer() {
            return new JsonContentPolymorphicSerializer<AnimatedVectorN>() { // from class: X.0ES3
                {
                    Reflection.getOrCreateKotlinClass(AnimatedVectorN.class);
                }

                @Override // kotlinx.serialization.json.JsonContentPolymorphicSerializer
                public final DeserializationStrategy<AnimatedVectorN> selectDeserializer(JsonElement element) {
                    JsonPrimitive jsonPrimitive;
                    Integer intOrNull;
                    Intrinsics.checkNotNullParameter(element, "element");
                    JsonElement jsonElement = (JsonElement) JsonElementKt.getJsonObject(element).get((Object) cj.k);
                    JsonElement jsonElement2 = (JsonElement) JsonElementKt.getJsonObject(element).get((Object) "a");
                    if ((jsonElement2 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) != null && intOrNull.intValue() == 1) || ((jsonElement instanceof JsonArray) && (((JsonArray) jsonElement).get(0) instanceof JsonObject))) {
                        return AnimatedVectorN.Animated.Companion.serializer();
                    }
                    return AnimatedVectorN.Default.Companion.serializer();
                }
            };
        }
    }

    @Override // X.C0ET4
    public final Object LJII(Object e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof List) {
            return e;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Failed to cast ");
        sb.append(e);
        sb.append(" to Vec2");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
