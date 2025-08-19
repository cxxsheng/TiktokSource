package com.bytedance.squirtle.security.logbook.config;

import X.C026X;
import X.C5743025q;
import X.C5752025z;
import com.bytedance.squirtle.security.network.NormalizePolicy;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class RouterLogbookConfig {
    public final transient Lazy LIZ;

    @SerializedName("url_routers")
    public final Map<String, List<String>> LIZIZ;

    @SerializedName("url_expiry_policy")
    public final Map<String, Integer> LIZJ;

    @SerializedName("log_filters")
    public final List<C5752025z> LIZLLL;

    @SerializedName("tessa_report_filters")
    public final List<C5743025q> LJ;

    @SerializedName("log_generate_filter")
    public final List<C5743025q> LJFF;

    @SerializedName("router_normalize_policy")
    public final NormalizePolicy LJI;

    @SerializedName("protected_api")
    public final List<String> LJII;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RouterLogbookConfig) {
            return CheckNpe.checkEqual(((RouterLogbookConfig) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RouterLogbookConfig:%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final List<C5752025z> LIZ() {
        return this.LIZLLL;
    }

    public final List<C5743025q> LIZIZ() {
        return this.LJFF;
    }

    public final List<String> LIZLLL() {
        return this.LJII;
    }

    public final NormalizePolicy LJ() {
        return this.LJI;
    }

    public final List<C5743025q> LJFF() {
        return this.LJ;
    }

    public final Map<String, Integer> LJI() {
        return this.LIZJ;
    }

    public final Map<String, List<String>> LJII() {
        return this.LIZIZ;
    }

    public RouterLogbookConfig() {
        this(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), new NormalizePolicy(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap()), CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RouterLogbookConfig(Map<String, ? extends List<String>> map, Map<String, Integer> map2, List<C5752025z> list, List<C5743025q> list2, List<C5743025q> list3, NormalizePolicy normalizePolicy, List<String> list4) {
        this.LIZIZ = map;
        this.LIZJ = map2;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = list3;
        this.LJI = normalizePolicy;
        this.LJII = list4;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new Function0<C026X<Boolean>>() { // from class: com.bytedance.squirtle.security.logbook.config.RouterLogbookConfig$protectedApiTrie$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C026X<Boolean> invoke() {
                C026X<Boolean> c026x = new C026X<>();
                Iterator<T> it = this.this$0.LIZLLL().iterator();
                while (it.hasNext()) {
                    c026x.LIZ(Boolean.TRUE, (String) it.next());
                }
                return c026x;
            }
        });
    }
}
