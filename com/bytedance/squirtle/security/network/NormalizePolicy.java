package com.bytedance.squirtle.security.network;

import X.C026X;
import X.C026Z;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class NormalizePolicy {
    public final transient Lazy LIZ;

    @SerializedName("policy")
    public final Map<String, C026Z> LIZIZ;

    @SerializedName("trie")
    public final Map<String, List<String>> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NormalizePolicy) {
            return CheckNpe.checkEqual(((NormalizePolicy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NormalizePolicy:%s,%s", LIZ());
    }

    public final Map<String, C026Z> LIZIZ() {
        return this.LIZIZ;
    }

    public final Map<String, List<String>> LIZJ() {
        return this.LIZJ;
    }

    public NormalizePolicy() {
        this(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NormalizePolicy(Map<String, C026Z> map, Map<String, ? extends List<String>> map2) {
        this.LIZIZ = map;
        this.LIZJ = map2;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new Function0<C026X<List<? extends String>>>() { // from class: com.bytedance.squirtle.security.network.NormalizePolicy$trie$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C026X<List<? extends String>> invoke() {
                C026X<List<? extends String>> c026x = new C026X<>();
                for (Map.Entry<String, List<String>> entry : this.this$0.LIZJ().entrySet()) {
                    c026x.LIZ(entry.getValue(), entry.getKey());
                }
                return c026x;
            }
        });
    }
}
