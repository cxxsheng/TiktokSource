package kotlinx.datetime.internal.format;

import X.AnonymousClass1880;
import X.C11IG;
import X.C1F42;
import X.C1F46;
import X.C1F47;
import X.C1F48;
import X.C1F4G;
import X.C1F4H;
import X.C1F4I;
import X.C1F4J;
import X.C1F4M;
import X.C1F4O;
import X.C1F4S;
import X.InterfaceC212763187y;
import X.InterfaceC2304871F3q;
import Y.AObjectS337S0100000_50;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class OptionalFormatStructure<T> implements C1F4J<T> {
    public final String LIZ;
    public final C1F4H<T> LIZIZ;
    public final List<C1F4I<T, ? extends Object>> LIZJ;

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Optional(");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1F4H
    public final C1F42<T> parser() {
        List listListOf;
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        C1F42[] c1f42Arr = new C1F42[2];
        c1f42Arr[0] = this.LIZIZ.parser();
        C1F42[] c1f42Arr2 = new C1F42[2];
        c1f42Arr2[0] = new C1F46(this.LIZ).parser();
        if (((ArrayList) this.LIZJ).isEmpty()) {
            listListOf = CollectionsKt__CollectionsKt.emptyList();
        } else {
            final AObjectS337S0100000_50 aObjectS337S0100000_50 = new AObjectS337S0100000_50(this, 3);
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC2304871F3q<Output>(aObjectS337S0100000_50) { // from class: X.1F3w
                public final Function1<Output, Unit> LIZ;

                {
                    Intrinsics.checkNotNullParameter(aObjectS337S0100000_50, "operation");
                    this.LIZ = aObjectS337S0100000_50;
                }

                @Override // X.InterfaceC2304871F3q
                public final Object LIZ(CharSequence input, C1F45 c1f45, int i) {
                    Intrinsics.checkNotNullParameter(input, "input");
                    this.LIZ.invoke(c1f45);
                    return Integer.valueOf(i);
                }
            });
        }
        c1f42Arr2[1] = new C1F42(listListOf, CollectionsKt__CollectionsKt.emptyList());
        c1f42Arr[1] = C1F48.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) c1f42Arr2));
        return new C1F42<>(listEmptyList, CollectionsKt__CollectionsKt.listOf((Object[]) c1f42Arr));
    }

    @Override // X.C1F4H
    public final C11IG<T> LIZ() {
        Object objSingle;
        C11IG<T> c11igLIZ = this.LIZIZ.LIZ();
        List<C1F4I<T, ? extends Object>> list = this.LIZJ;
        final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C1F4I c1f4i = (C1F4I) it.next();
            final E e = c1f4i.LIZIZ;
            final OptionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1 optionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1 = new OptionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1(c1f4i.LIZ);
            arrayList.add(new InterfaceC212763187y<T>(e, optionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1) { // from class: X.187z
                public final E LIZ;
                public final Function1<T, E> LIZIZ;

                @Override // X.InterfaceC212763187y
                public final boolean test(T t2) {
                    return Intrinsics.areEqual(this.LIZIZ.invoke(t2), this.LIZ);
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(optionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1, "getter");
                    this.LIZ = e;
                    this.LIZIZ = optionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1;
                }
            });
        }
        if (arrayList.isEmpty()) {
            objSingle = AnonymousClass1880.LIZ;
        } else if (arrayList.size() == 1) {
            objSingle = CollectionsKt___CollectionsKt.single((List<? extends Object>) arrayList);
        } else {
            objSingle = new InterfaceC212763187y<T>(arrayList) { // from class: X.187x
                public final List<InterfaceC212763187y<T>> LIZ;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(arrayList, "predicates");
                    this.LIZ = arrayList;
                }

                @Override // X.InterfaceC212763187y
                public final boolean test(T t2) {
                    List<InterfaceC212763187y<T>> list2 = this.LIZ;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (!((InterfaceC212763187y) it2.next()).test(t2)) {
                                return false;
                            }
                        }
                    }
                    return true;
                }
            };
        }
        if (objSingle instanceof AnonymousClass1880) {
            return new C1F47(this.LIZ);
        }
        final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(new OptionalFormatStructure$formatter$1(objSingle), new C1F47(this.LIZ)), TuplesKt.to(new OptionalFormatStructure$formatter$2(AnonymousClass1880.LIZ), c11igLIZ)});
        return new C11IG<T>(listListOf) { // from class: X.1F4K
            public final List<Pair<Function1<T, Boolean>, C11IG<T>>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(listListOf, "formatters");
                this.LIZ = listListOf;
            }
        };
    }

    public final boolean equals(Object obj) {
        if (obj instanceof OptionalFormatStructure) {
            OptionalFormatStructure optionalFormatStructure = (OptionalFormatStructure) obj;
            if (Intrinsics.areEqual(this.LIZ, optionalFormatStructure.LIZ) && Intrinsics.areEqual(this.LIZIZ, optionalFormatStructure.LIZIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public OptionalFormatStructure(String onZero, C1F4M format) {
        Intrinsics.checkNotNullParameter(onZero, "onZero");
        Intrinsics.checkNotNullParameter(format, "format");
        this.LIZ = onZero;
        this.LIZIZ = format;
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        C1F4O.LIZ(listCreateListBuilder, format);
        List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listBuild, 10));
        Iterator<T> it = listBuild.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1F4G) it.next()).LIZIZ());
        }
        List<C1F4S> listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listDistinct, 10));
        for (C1F4S field : listDistinct) {
            Intrinsics.checkNotNullParameter(field, "field");
            Object defaultValue = field.getDefaultValue();
            if (defaultValue != null) {
                arrayList2.add(new C1F4I(field.LIZ(), defaultValue));
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("The field '");
                sb.append(field.getName());
                sb.append("' does not define a default value");
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
        }
        this.LIZJ = arrayList2;
    }
}
