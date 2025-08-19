package io.github.alexzhirkevich.compottie.internal.assets;

import X.C0EUM;
import X.C368990ERy;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.json.JsonClassDiscriminator;

@Serializable
/* loaded from: classes54.dex */
public final class PrecompositionAsset implements LottieAsset {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL;
    public final String LIZ;
    public final String LIZIZ;
    public final List<C0EUM> LIZJ;

    @Override // io.github.alexzhirkevich.compottie.internal.assets.LottieAsset
    public final LottieAsset copy() {
        return this;
    }

    public static final class Companion {
        public final KSerializer<PrecompositionAsset> serializer() {
            return C368990ERy.LIZ;
        }
    }

    @Override // io.github.alexzhirkevich.compottie.internal.assets.LottieAsset
    public final String getId() {
        return this.LIZ;
    }

    static {
        final String str = "ty";
        LIZLLL = new KSerializer[]{null, null, new ArrayListSerializer(new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(C0EUM.class), new Annotation[]{new JsonClassDiscriminator(str) { // from class: io.github.alexzhirkevich.compottie.internal.assets.PrecompositionAsset$Companion$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0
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
        }}))};
    }

    public PrecompositionAsset(int i, String str, String str2, List list) {
        if (5 != (i & 5)) {
            PluginExceptionsKt.throwMissingFieldException(i, 5, C368990ERy.LIZIZ);
        }
        this.LIZ = str;
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        this.LIZJ = list;
    }
}
