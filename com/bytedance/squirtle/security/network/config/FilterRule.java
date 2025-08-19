package com.bytedance.squirtle.security.network.config;

import X.C026X;
import X.C1242340iKD;
import X.C1242350iKE;
import X.C470640IQx;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class FilterRule {
    public final transient Lazy LIZ;
    public final transient Lazy LIZIZ;

    @SerializedName("is_3rd")
    public final Boolean LIZJ;

    @SerializedName("host")
    public final List<String> LIZLLL;

    @SerializedName("scheme")
    public final List<String> LJ;

    @SerializedName("path_fixed")
    public final List<String> LJFF;

    @SerializedName("path_wildcards")
    public final List<String> LJI;

    @SerializedName("path_tag")
    public final List<String> LJII;

    @SerializedName("header_tag")
    public final List<String> LJIIIIZZ;

    @SerializedName("query_tag")
    public final List<String> LJIIIZ;

    @SerializedName("body_tag")
    public final List<String> LJIIJ;

    @SerializedName("rule")
    public final C470640IQx LJIIJJI;

    public final Object[] LJIIIZ() {
        return new Object[]{this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FilterRule) {
            return CheckNpe.checkEqual(((FilterRule) obj).LJIIIZ(), LJIIIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterRule:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIIZ());
    }

    public final List<String> LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final List<String> LJIIJ() {
        return this.LJI;
    }

    public final C470640IQx LJIIJJI() {
        return this.LJIIJJI;
    }

    public final Boolean LJIIL() {
        return this.LIZJ;
    }

    public FilterRule() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final boolean LIZ(Set<String> set) {
        List<String> list;
        Set setIntersect;
        if (set == null || (list = this.LJIIJ) == null || (setIntersect = CollectionsKt___CollectionsKt.intersect(list, set)) == null || setIntersect.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ(Set<String> set) {
        List<String> list;
        Set setIntersect;
        if (set == null || (list = this.LJIIIIZZ) == null || (setIntersect = CollectionsKt___CollectionsKt.intersect(list, set)) == null || setIntersect.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean LJ(Set<String> set) {
        List<String> list;
        Set setIntersect;
        if (set == null || (list = this.LJII) == null || (setIntersect = CollectionsKt___CollectionsKt.intersect(list, set)) == null || !(!setIntersect.isEmpty())) {
            return false;
        }
        return true;
    }

    public final boolean LJFF(String str) {
        return Intrinsics.areEqual(((C026X) this.LIZ.getValue()).LIZIZ(str), Boolean.TRUE);
    }

    public final boolean LJI(Set<String> set) {
        List<String> list;
        Set setIntersect;
        if (set == null || (list = this.LJIIIZ) == null || (setIntersect = CollectionsKt___CollectionsKt.intersect(list, set)) == null || setIntersect.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean LIZLLL(String str) {
        List<String> list = this.LJFF;
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(str, it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean LJII(String str) {
        List<String> list = this.LJ;
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(str, it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean LIZJ(String str) {
        C1242350iKE c1242350iKE = (C1242350iKE) this.LIZIZ.getValue();
        c1242350iKE.getClass();
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null);
        C1242340iKD c1242340iKD = c1242350iKE.LIZ;
        int size = listSplit$default.size() - 1;
        while (size >= 0) {
            C1242340iKD c1242340iKD2 = c1242340iKD.LIZ.get(listSplit$default.get(size));
            if (c1242340iKD2 != null) {
                size--;
                c1242340iKD = c1242340iKD2;
            } else {
                if (c1242340iKD.LIZ.get("**") != null) {
                    return true;
                }
                return false;
            }
        }
        return c1242340iKD.LIZIZ;
    }

    public FilterRule(Boolean bool, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6, List<String> list7, List<String> list8, C470640IQx c470640IQx) {
        this.LIZJ = bool;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = list3;
        this.LJI = list4;
        this.LJII = list5;
        this.LJIIIIZZ = list6;
        this.LJIIIZ = list7;
        this.LJIIJ = list8;
        this.LJIIJJI = c470640IQx;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new Function0<C026X<Boolean>>() { // from class: com.bytedance.squirtle.security.network.config.FilterRule$pathWildCardTrie$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C026X<Boolean> invoke() {
                C026X<Boolean> c026x = new C026X<>();
                List<String> listLJIIJ = this.this$0.LJIIJ();
                if (listLJIIJ != null) {
                    Iterator<T> it = listLJIIJ.iterator();
                    while (it.hasNext()) {
                        c026x.LIZ(Boolean.TRUE, (String) it.next());
                    }
                }
                return c026x;
            }
        });
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 67));
    }
}
