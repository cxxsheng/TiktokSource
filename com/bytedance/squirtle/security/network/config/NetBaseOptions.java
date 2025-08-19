package com.bytedance.squirtle.security.network.config;

import X.C0B0Y;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes.dex */
public final class NetBaseOptions {
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    @SerializedName("reportable_req_headers")
    public final Set<String> LJFF;

    @SerializedName("reportable_resp_headers")
    public final Set<String> LJI;

    @SerializedName("mask_req_headers")
    public final Set<String> LJII;

    @SerializedName("mask_resp_headers")
    public final Set<String> LJIIIIZZ;

    @SerializedName("action")
    public final Map<String, C0B0Y> LJIIIZ;

    @SerializedName("cache_max_size")
    public final int LJIIJ;

    @SerializedName("cache_max_timeout")
    public final int LJIIJJI;

    public final Object[] LIZLLL() {
        return new Object[]{this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, Integer.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NetBaseOptions) {
            return CheckNpe.checkEqual(((NetBaseOptions) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetBaseOptions:%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final Map<String, C0B0Y> LIZ() {
        return this.LJIIIZ;
    }

    public final int LIZIZ() {
        return this.LJIIJ;
    }

    public final int LIZJ() {
        return this.LJIIJJI;
    }

    public final Set<String> LJ() {
        return this.LJII;
    }

    public final Set<String> LJFF() {
        return this.LJIIIIZZ;
    }

    public final Set<String> LJI() {
        return this.LJFF;
    }

    public final Set<String> LJII() {
        return this.LJI;
    }

    public NetBaseOptions() {
        this(SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet(), MapsKt__MapsKt.emptyMap(), 100000, 168);
    }

    public NetBaseOptions(Set<String> set, Set<String> set2, Set<String> set3, Set<String> set4, Map<String, C0B0Y> map, int i, int i2) {
        this.LJFF = set;
        this.LJI = set2;
        this.LJII = set3;
        this.LJIIIIZZ = set4;
        this.LJIIIZ = map;
        this.LJIIJ = i;
        this.LJIIJJI = i2;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new Function0<Long>() { // from class: com.bytedance.squirtle.security.network.config.NetBaseOptions$cacheMaxTimeoutSeconds$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                long j = 60;
                return Long.valueOf(this.this$0.LIZJ() * 1 * j * j);
            }
        });
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<Set<? extends String>>() { // from class: com.bytedance.squirtle.security.network.config.NetBaseOptions$reportableRequestHeaders$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
                return SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(this.this$0.LJI()), (AnonymousClass1) new Function1<String, String>() { // from class: com.bytedance.squirtle.security.network.config.NetBaseOptions$reportableRequestHeaders$2.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ String invoke(String str) {
                        Locale locale = Locale.ROOT;
                        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
                        String lowerCase = str.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                        return lowerCase;
                    }
                }));
            }
        });
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<Set<? extends String>>() { // from class: com.bytedance.squirtle.security.network.config.NetBaseOptions$reportableResponseHeaders$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
                return SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(this.this$0.LJII()), (AnonymousClass1) new Function1<String, String>() { // from class: com.bytedance.squirtle.security.network.config.NetBaseOptions$reportableResponseHeaders$2.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ String invoke(String str) {
                        Locale locale = Locale.ROOT;
                        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
                        String lowerCase = str.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                        return lowerCase;
                    }
                }));
            }
        });
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<Set<? extends String>>() { // from class: com.bytedance.squirtle.security.network.config.NetBaseOptions$maskRequestHeaders$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
                return SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(this.this$0.LJ()), (AnonymousClass1) new Function1<String, String>() { // from class: com.bytedance.squirtle.security.network.config.NetBaseOptions$maskRequestHeaders$2.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ String invoke(String str) {
                        Locale locale = Locale.ROOT;
                        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
                        String lowerCase = str.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                        return lowerCase;
                    }
                }));
            }
        });
        this.LJ = LazyKt__LazyJVMKt.lazy(new Function0<Set<? extends String>>() { // from class: com.bytedance.squirtle.security.network.config.NetBaseOptions$maskResponseHeaders$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
                return SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(this.this$0.LJFF()), (AnonymousClass1) new Function1<String, String>() { // from class: com.bytedance.squirtle.security.network.config.NetBaseOptions$maskResponseHeaders$2.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ String invoke(String str) {
                        Locale locale = Locale.ROOT;
                        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
                        String lowerCase = str.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                        return lowerCase;
                    }
                }));
            }
        });
    }
}
