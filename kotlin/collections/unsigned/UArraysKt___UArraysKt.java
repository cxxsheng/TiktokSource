package kotlin.collections.unsigned;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.Unit;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IndexingIterable;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.UArraySortingKt;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes49.dex */
public class UArraysKt___UArraysKt extends UArraysKt___UArraysJvmKt {
    /* renamed from: asByteArray-GBYM_sE, reason: not valid java name */
    public static final byte[] m2407asByteArrayGBYM_sE(byte[] asByteArray) {
        Intrinsics.checkNotNullParameter(asByteArray, "$this$asByteArray");
        return asByteArray;
    }

    /* renamed from: asIntArray--ajY-9A, reason: not valid java name */
    public static final int[] m2408asIntArrayajY9A(int[] asIntArray) {
        Intrinsics.checkNotNullParameter(asIntArray, "$this$asIntArray");
        return asIntArray;
    }

    /* renamed from: asLongArray-QwZRm1k, reason: not valid java name */
    public static final long[] m2409asLongArrayQwZRm1k(long[] asLongArray) {
        Intrinsics.checkNotNullParameter(asLongArray, "$this$asLongArray");
        return asLongArray;
    }

    /* renamed from: asShortArray-rL5Bavg, reason: not valid java name */
    public static final short[] m2410asShortArrayrL5Bavg(short[] asShortArray) {
        Intrinsics.checkNotNullParameter(asShortArray, "$this$asShortArray");
        return asShortArray;
    }

    /* renamed from: getIndices--ajY-9A$annotations, reason: not valid java name */
    public static /* synthetic */ void m2596getIndicesajY9A$annotations(int[] iArr) {
    }

    /* renamed from: getIndices-GBYM_sE$annotations, reason: not valid java name */
    public static /* synthetic */ void m2598getIndicesGBYM_sE$annotations(byte[] bArr) {
    }

    /* renamed from: getIndices-QwZRm1k$annotations, reason: not valid java name */
    public static /* synthetic */ void m2600getIndicesQwZRm1k$annotations(long[] jArr) {
    }

    /* renamed from: getIndices-rL5Bavg$annotations, reason: not valid java name */
    public static /* synthetic */ void m2602getIndicesrL5Bavg$annotations(short[] sArr) {
    }

    /* renamed from: getLastIndex--ajY-9A$annotations, reason: not valid java name */
    public static /* synthetic */ void m2604getLastIndexajY9A$annotations(int[] iArr) {
    }

    /* renamed from: getLastIndex-GBYM_sE$annotations, reason: not valid java name */
    public static /* synthetic */ void m2606getLastIndexGBYM_sE$annotations(byte[] bArr) {
    }

    /* renamed from: getLastIndex-QwZRm1k$annotations, reason: not valid java name */
    public static /* synthetic */ void m2608getLastIndexQwZRm1k$annotations(long[] jArr) {
    }

    /* renamed from: getLastIndex-rL5Bavg$annotations, reason: not valid java name */
    public static /* synthetic */ void m2610getLastIndexrL5Bavg$annotations(short[] sArr) {
    }

    /* renamed from: contentHashCode-2csIQuQ, reason: not valid java name */
    public static final int m2443contentHashCode2csIQuQ(byte[] bArr) {
        if (bArr == null) {
            bArr = null;
        }
        return Arrays.hashCode(bArr);
    }

    /* renamed from: contentHashCode-XUkPCBk, reason: not valid java name */
    public static final int m2444contentHashCodeXUkPCBk(int[] iArr) {
        if (iArr == null) {
            iArr = null;
        }
        return Arrays.hashCode(iArr);
    }

    /* renamed from: contentHashCode-d-6D3K8, reason: not valid java name */
    public static final int m2445contentHashCoded6D3K8(short[] sArr) {
        if (sArr == null) {
            sArr = null;
        }
        return Arrays.hashCode(sArr);
    }

    /* renamed from: contentHashCode-uLth9ew, reason: not valid java name */
    public static final int m2446contentHashCodeuLth9ew(long[] jArr) {
        if (jArr == null) {
            jArr = null;
        }
        return Arrays.hashCode(jArr);
    }

    /* renamed from: any--ajY-9A, reason: not valid java name */
    public static final boolean m2399anyajY9A(int[] any) {
        Intrinsics.checkNotNullParameter(any, "$this$any");
        return ArraysKt___ArraysKt.any(any);
    }

    /* renamed from: any-GBYM_sE, reason: not valid java name */
    public static final boolean m2400anyGBYM_sE(byte[] any) {
        Intrinsics.checkNotNullParameter(any, "$this$any");
        return ArraysKt___ArraysKt.any(any);
    }

    /* renamed from: any-QwZRm1k, reason: not valid java name */
    public static final boolean m2403anyQwZRm1k(long[] any) {
        Intrinsics.checkNotNullParameter(any, "$this$any");
        return ArraysKt___ArraysKt.any(any);
    }

    /* renamed from: any-rL5Bavg, reason: not valid java name */
    public static final boolean m2405anyrL5Bavg(short[] any) {
        Intrinsics.checkNotNullParameter(any, "$this$any");
        return ArraysKt___ArraysKt.any(any);
    }

    public static final byte[] asUByteArray(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        UByteArray.m1937constructorimpl(bArr);
        return bArr;
    }

    public static final int[] asUIntArray(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        UIntArray.m2016constructorimpl(iArr);
        return iArr;
    }

    public static final long[] asULongArray(long[] jArr) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        ULongArray.m2095constructorimpl(jArr);
        return jArr;
    }

    public static final short[] asUShortArray(short[] sArr) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        UShortArray.m2200constructorimpl(sArr);
        return sArr;
    }

    /* renamed from: component1--ajY-9A, reason: not valid java name */
    public static final int m2419component1ajY9A(int[] component1) {
        Intrinsics.checkNotNullParameter(component1, "$this$component1");
        return UIntArray.m2021getpVg5ArA(component1, 0);
    }

    /* renamed from: component1-GBYM_sE, reason: not valid java name */
    public static final byte m2420component1GBYM_sE(byte[] component1) {
        Intrinsics.checkNotNullParameter(component1, "$this$component1");
        return UByteArray.m1942getw2LRezQ(component1, 0);
    }

    /* renamed from: component1-QwZRm1k, reason: not valid java name */
    public static final long m2421component1QwZRm1k(long[] component1) {
        Intrinsics.checkNotNullParameter(component1, "$this$component1");
        return ULongArray.m2100getsVKNKU(component1, 0);
    }

    /* renamed from: component1-rL5Bavg, reason: not valid java name */
    public static final short m2422component1rL5Bavg(short[] component1) {
        Intrinsics.checkNotNullParameter(component1, "$this$component1");
        return UShortArray.m2205getMh2AYeg(component1, 0);
    }

    /* renamed from: component2--ajY-9A, reason: not valid java name */
    public static final int m2423component2ajY9A(int[] component2) {
        Intrinsics.checkNotNullParameter(component2, "$this$component2");
        return UIntArray.m2021getpVg5ArA(component2, 1);
    }

    /* renamed from: component2-GBYM_sE, reason: not valid java name */
    public static final byte m2424component2GBYM_sE(byte[] component2) {
        Intrinsics.checkNotNullParameter(component2, "$this$component2");
        return UByteArray.m1942getw2LRezQ(component2, 1);
    }

    /* renamed from: component2-QwZRm1k, reason: not valid java name */
    public static final long m2425component2QwZRm1k(long[] component2) {
        Intrinsics.checkNotNullParameter(component2, "$this$component2");
        return ULongArray.m2100getsVKNKU(component2, 1);
    }

    /* renamed from: component2-rL5Bavg, reason: not valid java name */
    public static final short m2426component2rL5Bavg(short[] component2) {
        Intrinsics.checkNotNullParameter(component2, "$this$component2");
        return UShortArray.m2205getMh2AYeg(component2, 1);
    }

    /* renamed from: component3--ajY-9A, reason: not valid java name */
    public static final int m2427component3ajY9A(int[] component3) {
        Intrinsics.checkNotNullParameter(component3, "$this$component3");
        return UIntArray.m2021getpVg5ArA(component3, 2);
    }

    /* renamed from: component3-GBYM_sE, reason: not valid java name */
    public static final byte m2428component3GBYM_sE(byte[] component3) {
        Intrinsics.checkNotNullParameter(component3, "$this$component3");
        return UByteArray.m1942getw2LRezQ(component3, 2);
    }

    /* renamed from: component3-QwZRm1k, reason: not valid java name */
    public static final long m2429component3QwZRm1k(long[] component3) {
        Intrinsics.checkNotNullParameter(component3, "$this$component3");
        return ULongArray.m2100getsVKNKU(component3, 2);
    }

    /* renamed from: component3-rL5Bavg, reason: not valid java name */
    public static final short m2430component3rL5Bavg(short[] component3) {
        Intrinsics.checkNotNullParameter(component3, "$this$component3");
        return UShortArray.m2205getMh2AYeg(component3, 2);
    }

    /* renamed from: component4--ajY-9A, reason: not valid java name */
    public static final int m2431component4ajY9A(int[] component4) {
        Intrinsics.checkNotNullParameter(component4, "$this$component4");
        return UIntArray.m2021getpVg5ArA(component4, 3);
    }

    /* renamed from: component4-GBYM_sE, reason: not valid java name */
    public static final byte m2432component4GBYM_sE(byte[] component4) {
        Intrinsics.checkNotNullParameter(component4, "$this$component4");
        return UByteArray.m1942getw2LRezQ(component4, 3);
    }

    /* renamed from: component4-QwZRm1k, reason: not valid java name */
    public static final long m2433component4QwZRm1k(long[] component4) {
        Intrinsics.checkNotNullParameter(component4, "$this$component4");
        return ULongArray.m2100getsVKNKU(component4, 3);
    }

    /* renamed from: component4-rL5Bavg, reason: not valid java name */
    public static final short m2434component4rL5Bavg(short[] component4) {
        Intrinsics.checkNotNullParameter(component4, "$this$component4");
        return UShortArray.m2205getMh2AYeg(component4, 3);
    }

    /* renamed from: component5--ajY-9A, reason: not valid java name */
    public static final int m2435component5ajY9A(int[] component5) {
        Intrinsics.checkNotNullParameter(component5, "$this$component5");
        return UIntArray.m2021getpVg5ArA(component5, 4);
    }

    /* renamed from: component5-GBYM_sE, reason: not valid java name */
    public static final byte m2436component5GBYM_sE(byte[] component5) {
        Intrinsics.checkNotNullParameter(component5, "$this$component5");
        return UByteArray.m1942getw2LRezQ(component5, 4);
    }

    /* renamed from: component5-QwZRm1k, reason: not valid java name */
    public static final long m2437component5QwZRm1k(long[] component5) {
        Intrinsics.checkNotNullParameter(component5, "$this$component5");
        return ULongArray.m2100getsVKNKU(component5, 4);
    }

    /* renamed from: component5-rL5Bavg, reason: not valid java name */
    public static final short m2438component5rL5Bavg(short[] component5) {
        Intrinsics.checkNotNullParameter(component5, "$this$component5");
        return UShortArray.m2205getMh2AYeg(component5, 4);
    }

    /* renamed from: first--ajY-9A, reason: not valid java name */
    public static final int m2539firstajY9A(int[] first) {
        Intrinsics.checkNotNullParameter(first, "$this$first");
        int iFirst = ArraysKt___ArraysKt.first(first);
        UInt.m1961constructorimpl(iFirst);
        return iFirst;
    }

    /* renamed from: first-GBYM_sE, reason: not valid java name */
    public static final byte m2540firstGBYM_sE(byte[] first) {
        Intrinsics.checkNotNullParameter(first, "$this$first");
        byte bFirst = ArraysKt___ArraysKt.first(first);
        UByte.m1884constructorimpl(bFirst);
        return bFirst;
    }

    /* renamed from: first-QwZRm1k, reason: not valid java name */
    public static final long m2543firstQwZRm1k(long[] first) {
        Intrinsics.checkNotNullParameter(first, "$this$first");
        long jFirst = ArraysKt___ArraysKt.first(first);
        ULong.m2040constructorimpl(jFirst);
        return jFirst;
    }

    /* renamed from: first-rL5Bavg, reason: not valid java name */
    public static final short m2545firstrL5Bavg(short[] first) {
        Intrinsics.checkNotNullParameter(first, "$this$first");
        short sFirst = ArraysKt___ArraysKt.first(first);
        UShort.m2147constructorimpl(sFirst);
        return sFirst;
    }

    /* renamed from: getIndices--ajY-9A, reason: not valid java name */
    public static final IntRange m2595getIndicesajY9A(int[] indices) {
        Intrinsics.checkNotNullParameter(indices, "$this$indices");
        return ArraysKt___ArraysKt.getIndices(indices);
    }

    /* renamed from: getIndices-GBYM_sE, reason: not valid java name */
    public static final IntRange m2597getIndicesGBYM_sE(byte[] indices) {
        Intrinsics.checkNotNullParameter(indices, "$this$indices");
        return ArraysKt___ArraysKt.getIndices(indices);
    }

    /* renamed from: getIndices-QwZRm1k, reason: not valid java name */
    public static final IntRange m2599getIndicesQwZRm1k(long[] indices) {
        Intrinsics.checkNotNullParameter(indices, "$this$indices");
        return ArraysKt___ArraysKt.getIndices(indices);
    }

    /* renamed from: getIndices-rL5Bavg, reason: not valid java name */
    public static final IntRange m2601getIndicesrL5Bavg(short[] indices) {
        Intrinsics.checkNotNullParameter(indices, "$this$indices");
        return ArraysKt___ArraysKt.getIndices(indices);
    }

    /* renamed from: getLastIndex--ajY-9A, reason: not valid java name */
    public static final int m2603getLastIndexajY9A(int[] lastIndex) {
        Intrinsics.checkNotNullParameter(lastIndex, "$this$lastIndex");
        return ArraysKt___ArraysKt.getLastIndex(lastIndex);
    }

    /* renamed from: getLastIndex-GBYM_sE, reason: not valid java name */
    public static final int m2605getLastIndexGBYM_sE(byte[] lastIndex) {
        Intrinsics.checkNotNullParameter(lastIndex, "$this$lastIndex");
        return ArraysKt___ArraysKt.getLastIndex(lastIndex);
    }

    /* renamed from: getLastIndex-QwZRm1k, reason: not valid java name */
    public static final int m2607getLastIndexQwZRm1k(long[] lastIndex) {
        Intrinsics.checkNotNullParameter(lastIndex, "$this$lastIndex");
        return ArraysKt___ArraysKt.getLastIndex(lastIndex);
    }

    /* renamed from: getLastIndex-rL5Bavg, reason: not valid java name */
    public static final int m2609getLastIndexrL5Bavg(short[] lastIndex) {
        Intrinsics.checkNotNullParameter(lastIndex, "$this$lastIndex");
        return ArraysKt___ArraysKt.getLastIndex(lastIndex);
    }

    /* renamed from: last--ajY-9A, reason: not valid java name */
    public static final int m2647lastajY9A(int[] last) {
        Intrinsics.checkNotNullParameter(last, "$this$last");
        int iLast = ArraysKt___ArraysKt.last(last);
        UInt.m1961constructorimpl(iLast);
        return iLast;
    }

    /* renamed from: last-GBYM_sE, reason: not valid java name */
    public static final byte m2648lastGBYM_sE(byte[] last) {
        Intrinsics.checkNotNullParameter(last, "$this$last");
        byte bLast = ArraysKt___ArraysKt.last(last);
        UByte.m1884constructorimpl(bLast);
        return bLast;
    }

    /* renamed from: last-QwZRm1k, reason: not valid java name */
    public static final long m2651lastQwZRm1k(long[] last) {
        Intrinsics.checkNotNullParameter(last, "$this$last");
        long jLast = ArraysKt___ArraysKt.last(last);
        ULong.m2040constructorimpl(jLast);
        return jLast;
    }

    /* renamed from: last-rL5Bavg, reason: not valid java name */
    public static final short m2653lastrL5Bavg(short[] last) {
        Intrinsics.checkNotNullParameter(last, "$this$last");
        short sLast = ArraysKt___ArraysKt.last(last);
        UShort.m2147constructorimpl(sLast);
        return sLast;
    }

    /* renamed from: none--ajY-9A, reason: not valid java name */
    public static final boolean m2795noneajY9A(int[] none) {
        Intrinsics.checkNotNullParameter(none, "$this$none");
        return UIntArray.m2024isEmptyimpl(none);
    }

    /* renamed from: none-GBYM_sE, reason: not valid java name */
    public static final boolean m2796noneGBYM_sE(byte[] none) {
        Intrinsics.checkNotNullParameter(none, "$this$none");
        return UByteArray.m1945isEmptyimpl(none);
    }

    /* renamed from: none-QwZRm1k, reason: not valid java name */
    public static final boolean m2799noneQwZRm1k(long[] none) {
        Intrinsics.checkNotNullParameter(none, "$this$none");
        return ULongArray.m2103isEmptyimpl(none);
    }

    /* renamed from: none-rL5Bavg, reason: not valid java name */
    public static final boolean m2801nonerL5Bavg(short[] none) {
        Intrinsics.checkNotNullParameter(none, "$this$none");
        return UShortArray.m2208isEmptyimpl(none);
    }

    /* renamed from: random--ajY-9A, reason: not valid java name */
    public static final int m2823randomajY9A(int[] random) {
        Intrinsics.checkNotNullParameter(random, "$this$random");
        return m2824random2D5oskM(random, Random.Default);
    }

    /* renamed from: random-GBYM_sE, reason: not valid java name */
    public static final byte m2825randomGBYM_sE(byte[] random) {
        Intrinsics.checkNotNullParameter(random, "$this$random");
        return m2828randomoSF2wD8(random, Random.Default);
    }

    /* renamed from: random-QwZRm1k, reason: not valid java name */
    public static final long m2827randomQwZRm1k(long[] random) {
        Intrinsics.checkNotNullParameter(random, "$this$random");
        return m2826randomJzugnMA(random, Random.Default);
    }

    /* renamed from: random-rL5Bavg, reason: not valid java name */
    public static final short m2829randomrL5Bavg(short[] random) {
        Intrinsics.checkNotNullParameter(random, "$this$random");
        return m2830randoms5X_as8(random, Random.Default);
    }

    /* renamed from: randomOrNull--ajY-9A, reason: not valid java name */
    public static final UInt m2831randomOrNullajY9A(int[] randomOrNull) {
        Intrinsics.checkNotNullParameter(randomOrNull, "$this$randomOrNull");
        return m2832randomOrNull2D5oskM(randomOrNull, Random.Default);
    }

    /* renamed from: randomOrNull-GBYM_sE, reason: not valid java name */
    public static final UByte m2833randomOrNullGBYM_sE(byte[] randomOrNull) {
        Intrinsics.checkNotNullParameter(randomOrNull, "$this$randomOrNull");
        return m2836randomOrNulloSF2wD8(randomOrNull, Random.Default);
    }

    /* renamed from: randomOrNull-QwZRm1k, reason: not valid java name */
    public static final ULong m2835randomOrNullQwZRm1k(long[] randomOrNull) {
        Intrinsics.checkNotNullParameter(randomOrNull, "$this$randomOrNull");
        return m2834randomOrNullJzugnMA(randomOrNull, Random.Default);
    }

    /* renamed from: randomOrNull-rL5Bavg, reason: not valid java name */
    public static final UShort m2837randomOrNullrL5Bavg(short[] randomOrNull) {
        Intrinsics.checkNotNullParameter(randomOrNull, "$this$randomOrNull");
        return m2838randomOrNulls5X_as8(randomOrNull, Random.Default);
    }

    /* renamed from: reverse--ajY-9A, reason: not valid java name */
    public static final void m2871reverseajY9A(int[] reverse) {
        Intrinsics.checkNotNullParameter(reverse, "$this$reverse");
        ArraysKt___ArraysKt.reverse(reverse);
    }

    /* renamed from: reverse-GBYM_sE, reason: not valid java name */
    public static final void m2875reverseGBYM_sE(byte[] reverse) {
        Intrinsics.checkNotNullParameter(reverse, "$this$reverse");
        ArraysKt___ArraysKt.reverse(reverse);
    }

    /* renamed from: reverse-QwZRm1k, reason: not valid java name */
    public static final void m2876reverseQwZRm1k(long[] reverse) {
        Intrinsics.checkNotNullParameter(reverse, "$this$reverse");
        ArraysKt___ArraysKt.reverse(reverse);
    }

    /* renamed from: reverse-rL5Bavg, reason: not valid java name */
    public static final void m2878reverserL5Bavg(short[] reverse) {
        Intrinsics.checkNotNullParameter(reverse, "$this$reverse");
        ArraysKt___ArraysKt.reverse(reverse);
    }

    /* renamed from: reversedArray--ajY-9A, reason: not valid java name */
    public static final int[] m2883reversedArrayajY9A(int[] reversedArray) {
        Intrinsics.checkNotNullParameter(reversedArray, "$this$reversedArray");
        int[] iArrReversedArray = ArraysKt___ArraysKt.reversedArray(reversedArray);
        UIntArray.m2016constructorimpl(iArrReversedArray);
        return iArrReversedArray;
    }

    /* renamed from: reversedArray-GBYM_sE, reason: not valid java name */
    public static final byte[] m2884reversedArrayGBYM_sE(byte[] reversedArray) {
        Intrinsics.checkNotNullParameter(reversedArray, "$this$reversedArray");
        byte[] bArrReversedArray = ArraysKt___ArraysKt.reversedArray(reversedArray);
        UByteArray.m1937constructorimpl(bArrReversedArray);
        return bArrReversedArray;
    }

    /* renamed from: reversedArray-QwZRm1k, reason: not valid java name */
    public static final long[] m2885reversedArrayQwZRm1k(long[] reversedArray) {
        Intrinsics.checkNotNullParameter(reversedArray, "$this$reversedArray");
        long[] jArrReversedArray = ArraysKt___ArraysKt.reversedArray(reversedArray);
        ULongArray.m2095constructorimpl(jArrReversedArray);
        return jArrReversedArray;
    }

    /* renamed from: reversedArray-rL5Bavg, reason: not valid java name */
    public static final short[] m2886reversedArrayrL5Bavg(short[] reversedArray) {
        Intrinsics.checkNotNullParameter(reversedArray, "$this$reversedArray");
        short[] sArrReversedArray = ArraysKt___ArraysKt.reversedArray(reversedArray);
        UShortArray.m2200constructorimpl(sArrReversedArray);
        return sArrReversedArray;
    }

    /* renamed from: shuffle--ajY-9A, reason: not valid java name */
    public static final void m2911shuffleajY9A(int[] shuffle) {
        Intrinsics.checkNotNullParameter(shuffle, "$this$shuffle");
        m2912shuffle2D5oskM(shuffle, Random.Default);
    }

    /* renamed from: shuffle-GBYM_sE, reason: not valid java name */
    public static final void m2913shuffleGBYM_sE(byte[] shuffle) {
        Intrinsics.checkNotNullParameter(shuffle, "$this$shuffle");
        m2916shuffleoSF2wD8(shuffle, Random.Default);
    }

    /* renamed from: shuffle-QwZRm1k, reason: not valid java name */
    public static final void m2915shuffleQwZRm1k(long[] shuffle) {
        Intrinsics.checkNotNullParameter(shuffle, "$this$shuffle");
        m2914shuffleJzugnMA(shuffle, Random.Default);
    }

    /* renamed from: shuffle-rL5Bavg, reason: not valid java name */
    public static final void m2917shufflerL5Bavg(short[] shuffle) {
        Intrinsics.checkNotNullParameter(shuffle, "$this$shuffle");
        m2918shuffles5X_as8(shuffle, Random.Default);
    }

    /* renamed from: single--ajY-9A, reason: not valid java name */
    public static final int m2919singleajY9A(int[] single) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        int iSingle = ArraysKt___ArraysKt.single(single);
        UInt.m1961constructorimpl(iSingle);
        return iSingle;
    }

    /* renamed from: single-GBYM_sE, reason: not valid java name */
    public static final byte m2920singleGBYM_sE(byte[] single) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        byte bSingle = ArraysKt___ArraysKt.single(single);
        UByte.m1884constructorimpl(bSingle);
        return bSingle;
    }

    /* renamed from: single-QwZRm1k, reason: not valid java name */
    public static final long m2923singleQwZRm1k(long[] single) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        long jSingle = ArraysKt___ArraysKt.single(single);
        ULong.m2040constructorimpl(jSingle);
        return jSingle;
    }

    /* renamed from: single-rL5Bavg, reason: not valid java name */
    public static final short m2925singlerL5Bavg(short[] single) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        short sSingle = ArraysKt___ArraysKt.single(single);
        UShort.m2147constructorimpl(sSingle);
        return sSingle;
    }

    /* renamed from: sum--ajY-9A, reason: not valid java name */
    public static final int m2987sumajY9A(int[] sum) {
        Intrinsics.checkNotNullParameter(sum, "$this$sum");
        int iSum = ArraysKt___ArraysKt.sum(sum);
        UInt.m1961constructorimpl(iSum);
        return iSum;
    }

    /* renamed from: sum-QwZRm1k, reason: not valid java name */
    public static final long m2989sumQwZRm1k(long[] sum) {
        Intrinsics.checkNotNullParameter(sum, "$this$sum");
        long jSum = ArraysKt___ArraysKt.sum(sum);
        ULong.m2040constructorimpl(jSum);
        return jSum;
    }

    /* renamed from: toByteArray-GBYM_sE, reason: not valid java name */
    public static final byte[] m3015toByteArrayGBYM_sE(byte[] toByteArray) {
        Intrinsics.checkNotNullParameter(toByteArray, "$this$toByteArray");
        byte[] bArrCopyOf = Arrays.copyOf(toByteArray, toByteArray.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    /* renamed from: toIntArray--ajY-9A, reason: not valid java name */
    public static final int[] m3016toIntArrayajY9A(int[] toIntArray) {
        Intrinsics.checkNotNullParameter(toIntArray, "$this$toIntArray");
        int[] iArrCopyOf = Arrays.copyOf(toIntArray, toIntArray.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }

    /* renamed from: toLongArray-QwZRm1k, reason: not valid java name */
    public static final long[] m3017toLongArrayQwZRm1k(long[] toLongArray) {
        Intrinsics.checkNotNullParameter(toLongArray, "$this$toLongArray");
        long[] jArrCopyOf = Arrays.copyOf(toLongArray, toLongArray.length);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }

    /* renamed from: toShortArray-rL5Bavg, reason: not valid java name */
    public static final short[] m3018toShortArrayrL5Bavg(short[] toShortArray) {
        Intrinsics.checkNotNullParameter(toShortArray, "$this$toShortArray");
        short[] sArrCopyOf = Arrays.copyOf(toShortArray, toShortArray.length);
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }

    /* renamed from: contentToString-2csIQuQ, reason: not valid java name */
    public static String m2447contentToString2csIQuQ(byte[] bArr) {
        String strJoinToString$default;
        if (bArr == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(UByteArray.m1935boximpl(bArr), ", ", "[", "]", 0, null, null, 56, null)) == null) {
            return "null";
        }
        return strJoinToString$default;
    }

    /* renamed from: contentToString-XUkPCBk, reason: not valid java name */
    public static String m2448contentToStringXUkPCBk(int[] iArr) {
        String strJoinToString$default;
        if (iArr == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(UIntArray.m2014boximpl(iArr), ", ", "[", "]", 0, null, null, 56, null)) == null) {
            return "null";
        }
        return strJoinToString$default;
    }

    /* renamed from: contentToString-d-6D3K8, reason: not valid java name */
    public static String m2449contentToStringd6D3K8(short[] sArr) {
        String strJoinToString$default;
        if (sArr == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(UShortArray.m2198boximpl(sArr), ", ", "[", "]", 0, null, null, 56, null)) == null) {
            return "null";
        }
        return strJoinToString$default;
    }

    /* renamed from: contentToString-uLth9ew, reason: not valid java name */
    public static String m2450contentToStringuLth9ew(long[] jArr) {
        String strJoinToString$default;
        if (jArr == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(ULongArray.m2093boximpl(jArr), ", ", "[", "]", 0, null, null, 56, null)) == null) {
            return "null";
        }
        return strJoinToString$default;
    }

    /* renamed from: copyOf--ajY-9A, reason: not valid java name */
    public static final int[] m2459copyOfajY9A(int[] copyOf) {
        Intrinsics.checkNotNullParameter(copyOf, "$this$copyOf");
        int[] iArrCopyOf = Arrays.copyOf(copyOf, copyOf.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        UIntArray.m2016constructorimpl(iArrCopyOf);
        return iArrCopyOf;
    }

    /* renamed from: copyOf-GBYM_sE, reason: not valid java name */
    public static final byte[] m2460copyOfGBYM_sE(byte[] copyOf) {
        Intrinsics.checkNotNullParameter(copyOf, "$this$copyOf");
        byte[] bArrCopyOf = Arrays.copyOf(copyOf, copyOf.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        UByteArray.m1937constructorimpl(bArrCopyOf);
        return bArrCopyOf;
    }

    /* renamed from: copyOf-QwZRm1k, reason: not valid java name */
    public static final long[] m2462copyOfQwZRm1k(long[] copyOf) {
        Intrinsics.checkNotNullParameter(copyOf, "$this$copyOf");
        long[] jArrCopyOf = Arrays.copyOf(copyOf, copyOf.length);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        ULongArray.m2095constructorimpl(jArrCopyOf);
        return jArrCopyOf;
    }

    /* renamed from: copyOf-rL5Bavg, reason: not valid java name */
    public static final short[] m2466copyOfrL5Bavg(short[] copyOf) {
        Intrinsics.checkNotNullParameter(copyOf, "$this$copyOf");
        short[] sArrCopyOf = Arrays.copyOf(copyOf, copyOf.length);
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        UShortArray.m2200constructorimpl(sArrCopyOf);
        return sArrCopyOf;
    }

    /* renamed from: firstOrNull--ajY-9A, reason: not valid java name */
    public static final UInt m2547firstOrNullajY9A(int[] firstOrNull) {
        Intrinsics.checkNotNullParameter(firstOrNull, "$this$firstOrNull");
        if (UIntArray.m2024isEmptyimpl(firstOrNull)) {
            return null;
        }
        return UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(firstOrNull, 0));
    }

    /* renamed from: firstOrNull-GBYM_sE, reason: not valid java name */
    public static final UByte m2548firstOrNullGBYM_sE(byte[] firstOrNull) {
        Intrinsics.checkNotNullParameter(firstOrNull, "$this$firstOrNull");
        if (UByteArray.m1945isEmptyimpl(firstOrNull)) {
            return null;
        }
        return UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(firstOrNull, 0));
    }

    /* renamed from: firstOrNull-QwZRm1k, reason: not valid java name */
    public static final ULong m2551firstOrNullQwZRm1k(long[] firstOrNull) {
        Intrinsics.checkNotNullParameter(firstOrNull, "$this$firstOrNull");
        if (ULongArray.m2103isEmptyimpl(firstOrNull)) {
            return null;
        }
        return ULong.m2034boximpl(ULongArray.m2100getsVKNKU(firstOrNull, 0));
    }

    /* renamed from: firstOrNull-rL5Bavg, reason: not valid java name */
    public static final UShort m2553firstOrNullrL5Bavg(short[] firstOrNull) {
        Intrinsics.checkNotNullParameter(firstOrNull, "$this$firstOrNull");
        if (UShortArray.m2208isEmptyimpl(firstOrNull)) {
            return null;
        }
        return UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(firstOrNull, 0));
    }

    /* renamed from: lastOrNull--ajY-9A, reason: not valid java name */
    public static final UInt m2659lastOrNullajY9A(int[] lastOrNull) {
        Intrinsics.checkNotNullParameter(lastOrNull, "$this$lastOrNull");
        if (UIntArray.m2024isEmptyimpl(lastOrNull)) {
            return null;
        }
        return UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(lastOrNull, UIntArray.m2022getSizeimpl(lastOrNull) - 1));
    }

    /* renamed from: lastOrNull-GBYM_sE, reason: not valid java name */
    public static final UByte m2660lastOrNullGBYM_sE(byte[] lastOrNull) {
        Intrinsics.checkNotNullParameter(lastOrNull, "$this$lastOrNull");
        if (UByteArray.m1945isEmptyimpl(lastOrNull)) {
            return null;
        }
        return UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(lastOrNull, UByteArray.m1943getSizeimpl(lastOrNull) - 1));
    }

    /* renamed from: lastOrNull-QwZRm1k, reason: not valid java name */
    public static final ULong m2663lastOrNullQwZRm1k(long[] lastOrNull) {
        Intrinsics.checkNotNullParameter(lastOrNull, "$this$lastOrNull");
        if (ULongArray.m2103isEmptyimpl(lastOrNull)) {
            return null;
        }
        return ULong.m2034boximpl(ULongArray.m2100getsVKNKU(lastOrNull, ULongArray.m2101getSizeimpl(lastOrNull) - 1));
    }

    /* renamed from: lastOrNull-rL5Bavg, reason: not valid java name */
    public static final UShort m2665lastOrNullrL5Bavg(short[] lastOrNull) {
        Intrinsics.checkNotNullParameter(lastOrNull, "$this$lastOrNull");
        if (UShortArray.m2208isEmptyimpl(lastOrNull)) {
            return null;
        }
        return UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(lastOrNull, UShortArray.m2206getSizeimpl(lastOrNull) - 1));
    }

    /* renamed from: reversed--ajY-9A, reason: not valid java name */
    public static final List<UInt> m2879reversedajY9A(int[] reversed) {
        Intrinsics.checkNotNullParameter(reversed, "$this$reversed");
        if (UIntArray.m2024isEmptyimpl(reversed)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<UInt> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) UIntArray.m2014boximpl(reversed));
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        return mutableList;
    }

    /* renamed from: reversed-GBYM_sE, reason: not valid java name */
    public static final List<UByte> m2880reversedGBYM_sE(byte[] reversed) {
        Intrinsics.checkNotNullParameter(reversed, "$this$reversed");
        if (UByteArray.m1945isEmptyimpl(reversed)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<UByte> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) UByteArray.m1935boximpl(reversed));
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        return mutableList;
    }

    /* renamed from: reversed-QwZRm1k, reason: not valid java name */
    public static final List<ULong> m2881reversedQwZRm1k(long[] reversed) {
        Intrinsics.checkNotNullParameter(reversed, "$this$reversed");
        if (ULongArray.m2103isEmptyimpl(reversed)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<ULong> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ULongArray.m2093boximpl(reversed));
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        return mutableList;
    }

    /* renamed from: reversed-rL5Bavg, reason: not valid java name */
    public static final List<UShort> m2882reversedrL5Bavg(short[] reversed) {
        Intrinsics.checkNotNullParameter(reversed, "$this$reversed");
        if (UShortArray.m2208isEmptyimpl(reversed)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<UShort> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) UShortArray.m2198boximpl(reversed));
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        return mutableList;
    }

    /* renamed from: singleOrNull--ajY-9A, reason: not valid java name */
    public static final UInt m2927singleOrNullajY9A(int[] singleOrNull) {
        Intrinsics.checkNotNullParameter(singleOrNull, "$this$singleOrNull");
        if (UIntArray.m2022getSizeimpl(singleOrNull) == 1) {
            return UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(singleOrNull, 0));
        }
        return null;
    }

    /* renamed from: singleOrNull-GBYM_sE, reason: not valid java name */
    public static final UByte m2928singleOrNullGBYM_sE(byte[] singleOrNull) {
        Intrinsics.checkNotNullParameter(singleOrNull, "$this$singleOrNull");
        if (UByteArray.m1943getSizeimpl(singleOrNull) == 1) {
            return UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(singleOrNull, 0));
        }
        return null;
    }

    /* renamed from: singleOrNull-QwZRm1k, reason: not valid java name */
    public static final ULong m2931singleOrNullQwZRm1k(long[] singleOrNull) {
        Intrinsics.checkNotNullParameter(singleOrNull, "$this$singleOrNull");
        if (ULongArray.m2101getSizeimpl(singleOrNull) == 1) {
            return ULong.m2034boximpl(ULongArray.m2100getsVKNKU(singleOrNull, 0));
        }
        return null;
    }

    /* renamed from: singleOrNull-rL5Bavg, reason: not valid java name */
    public static final UShort m2933singleOrNullrL5Bavg(short[] singleOrNull) {
        Intrinsics.checkNotNullParameter(singleOrNull, "$this$singleOrNull");
        if (UShortArray.m2206getSizeimpl(singleOrNull) == 1) {
            return UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(singleOrNull, 0));
        }
        return null;
    }

    /* renamed from: sort--ajY-9A, reason: not valid java name */
    public static final void m2951sortajY9A(int[] sort) {
        Intrinsics.checkNotNullParameter(sort, "$this$sort");
        if (UIntArray.m2022getSizeimpl(sort) > 1) {
            UArraySortingKt.m2337sortArrayoBK06Vg(sort, 0, UIntArray.m2022getSizeimpl(sort));
        }
    }

    /* renamed from: sort-GBYM_sE, reason: not valid java name */
    public static final void m2958sortGBYM_sE(byte[] sort) {
        Intrinsics.checkNotNullParameter(sort, "$this$sort");
        if (UByteArray.m1943getSizeimpl(sort) > 1) {
            UArraySortingKt.m2335sortArray4UcCI2c(sort, 0, UByteArray.m1943getSizeimpl(sort));
        }
    }

    /* renamed from: sort-QwZRm1k, reason: not valid java name */
    public static final void m2959sortQwZRm1k(long[] sort) {
        Intrinsics.checkNotNullParameter(sort, "$this$sort");
        if (ULongArray.m2101getSizeimpl(sort) > 1) {
            UArraySortingKt.m2334sortArraynroSd4(sort, 0, ULongArray.m2101getSizeimpl(sort));
        }
    }

    /* renamed from: sort-rL5Bavg, reason: not valid java name */
    public static final void m2962sortrL5Bavg(short[] sort) {
        Intrinsics.checkNotNullParameter(sort, "$this$sort");
        if (UShortArray.m2206getSizeimpl(sort) > 1) {
            UArraySortingKt.m2336sortArrayAa5vz7o(sort, 0, UShortArray.m2206getSizeimpl(sort));
        }
    }

    /* renamed from: sortDescending--ajY-9A, reason: not valid java name */
    public static final void m2963sortDescendingajY9A(int[] sortDescending) {
        Intrinsics.checkNotNullParameter(sortDescending, "$this$sortDescending");
        if (UIntArray.m2022getSizeimpl(sortDescending) > 1) {
            m2951sortajY9A(sortDescending);
            ArraysKt___ArraysKt.reverse(sortDescending);
        }
    }

    /* renamed from: sortDescending-GBYM_sE, reason: not valid java name */
    public static final void m2967sortDescendingGBYM_sE(byte[] sortDescending) {
        Intrinsics.checkNotNullParameter(sortDescending, "$this$sortDescending");
        if (UByteArray.m1943getSizeimpl(sortDescending) > 1) {
            m2958sortGBYM_sE(sortDescending);
            ArraysKt___ArraysKt.reverse(sortDescending);
        }
    }

    /* renamed from: sortDescending-QwZRm1k, reason: not valid java name */
    public static final void m2968sortDescendingQwZRm1k(long[] sortDescending) {
        Intrinsics.checkNotNullParameter(sortDescending, "$this$sortDescending");
        if (ULongArray.m2101getSizeimpl(sortDescending) > 1) {
            m2959sortQwZRm1k(sortDescending);
            ArraysKt___ArraysKt.reverse(sortDescending);
        }
    }

    /* renamed from: sortDescending-rL5Bavg, reason: not valid java name */
    public static final void m2970sortDescendingrL5Bavg(short[] sortDescending) {
        Intrinsics.checkNotNullParameter(sortDescending, "$this$sortDescending");
        if (UShortArray.m2206getSizeimpl(sortDescending) > 1) {
            m2962sortrL5Bavg(sortDescending);
            ArraysKt___ArraysKt.reverse(sortDescending);
        }
    }

    /* renamed from: sorted--ajY-9A, reason: not valid java name */
    public static final List<UInt> m2971sortedajY9A(int[] sorted) {
        Intrinsics.checkNotNullParameter(sorted, "$this$sorted");
        int[] iArrCopyOf = Arrays.copyOf(sorted, sorted.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        UIntArray.m2016constructorimpl(iArrCopyOf);
        m2951sortajY9A(iArrCopyOf);
        return UArraysKt___UArraysJvmKt.m2339asListajY9A(iArrCopyOf);
    }

    /* renamed from: sorted-GBYM_sE, reason: not valid java name */
    public static final List<UByte> m2972sortedGBYM_sE(byte[] sorted) {
        Intrinsics.checkNotNullParameter(sorted, "$this$sorted");
        byte[] bArrCopyOf = Arrays.copyOf(sorted, sorted.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        UByteArray.m1937constructorimpl(bArrCopyOf);
        m2958sortGBYM_sE(bArrCopyOf);
        return UArraysKt___UArraysJvmKt.m2340asListGBYM_sE(bArrCopyOf);
    }

    /* renamed from: sorted-QwZRm1k, reason: not valid java name */
    public static final List<ULong> m2973sortedQwZRm1k(long[] sorted) {
        Intrinsics.checkNotNullParameter(sorted, "$this$sorted");
        long[] jArrCopyOf = Arrays.copyOf(sorted, sorted.length);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        ULongArray.m2095constructorimpl(jArrCopyOf);
        m2959sortQwZRm1k(jArrCopyOf);
        return UArraysKt___UArraysJvmKt.m2341asListQwZRm1k(jArrCopyOf);
    }

    /* renamed from: sorted-rL5Bavg, reason: not valid java name */
    public static final List<UShort> m2974sortedrL5Bavg(short[] sorted) {
        Intrinsics.checkNotNullParameter(sorted, "$this$sorted");
        short[] sArrCopyOf = Arrays.copyOf(sorted, sorted.length);
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        UShortArray.m2200constructorimpl(sArrCopyOf);
        m2962sortrL5Bavg(sArrCopyOf);
        return UArraysKt___UArraysJvmKt.m2342asListrL5Bavg(sArrCopyOf);
    }

    /* renamed from: sortedArray--ajY-9A, reason: not valid java name */
    public static final int[] m2975sortedArrayajY9A(int[] sortedArray) {
        Intrinsics.checkNotNullParameter(sortedArray, "$this$sortedArray");
        if (UIntArray.m2024isEmptyimpl(sortedArray)) {
            return sortedArray;
        }
        int[] iArrCopyOf = Arrays.copyOf(sortedArray, sortedArray.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        UIntArray.m2016constructorimpl(iArrCopyOf);
        m2951sortajY9A(iArrCopyOf);
        return iArrCopyOf;
    }

    /* renamed from: sortedArray-GBYM_sE, reason: not valid java name */
    public static final byte[] m2976sortedArrayGBYM_sE(byte[] sortedArray) {
        Intrinsics.checkNotNullParameter(sortedArray, "$this$sortedArray");
        if (UByteArray.m1945isEmptyimpl(sortedArray)) {
            return sortedArray;
        }
        byte[] bArrCopyOf = Arrays.copyOf(sortedArray, sortedArray.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        UByteArray.m1937constructorimpl(bArrCopyOf);
        m2958sortGBYM_sE(bArrCopyOf);
        return bArrCopyOf;
    }

    /* renamed from: sortedArray-QwZRm1k, reason: not valid java name */
    public static final long[] m2977sortedArrayQwZRm1k(long[] sortedArray) {
        Intrinsics.checkNotNullParameter(sortedArray, "$this$sortedArray");
        if (ULongArray.m2103isEmptyimpl(sortedArray)) {
            return sortedArray;
        }
        long[] jArrCopyOf = Arrays.copyOf(sortedArray, sortedArray.length);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        ULongArray.m2095constructorimpl(jArrCopyOf);
        m2959sortQwZRm1k(jArrCopyOf);
        return jArrCopyOf;
    }

    /* renamed from: sortedArray-rL5Bavg, reason: not valid java name */
    public static final short[] m2978sortedArrayrL5Bavg(short[] sortedArray) {
        Intrinsics.checkNotNullParameter(sortedArray, "$this$sortedArray");
        if (UShortArray.m2208isEmptyimpl(sortedArray)) {
            return sortedArray;
        }
        short[] sArrCopyOf = Arrays.copyOf(sortedArray, sortedArray.length);
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        UShortArray.m2200constructorimpl(sArrCopyOf);
        m2962sortrL5Bavg(sArrCopyOf);
        return sArrCopyOf;
    }

    /* renamed from: sortedArrayDescending--ajY-9A, reason: not valid java name */
    public static final int[] m2979sortedArrayDescendingajY9A(int[] sortedArrayDescending) {
        Intrinsics.checkNotNullParameter(sortedArrayDescending, "$this$sortedArrayDescending");
        if (UIntArray.m2024isEmptyimpl(sortedArrayDescending)) {
            return sortedArrayDescending;
        }
        int[] iArrCopyOf = Arrays.copyOf(sortedArrayDescending, sortedArrayDescending.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        UIntArray.m2016constructorimpl(iArrCopyOf);
        m2963sortDescendingajY9A(iArrCopyOf);
        return iArrCopyOf;
    }

    /* renamed from: sortedArrayDescending-GBYM_sE, reason: not valid java name */
    public static final byte[] m2980sortedArrayDescendingGBYM_sE(byte[] sortedArrayDescending) {
        Intrinsics.checkNotNullParameter(sortedArrayDescending, "$this$sortedArrayDescending");
        if (UByteArray.m1945isEmptyimpl(sortedArrayDescending)) {
            return sortedArrayDescending;
        }
        byte[] bArrCopyOf = Arrays.copyOf(sortedArrayDescending, sortedArrayDescending.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        UByteArray.m1937constructorimpl(bArrCopyOf);
        m2967sortDescendingGBYM_sE(bArrCopyOf);
        return bArrCopyOf;
    }

    /* renamed from: sortedArrayDescending-QwZRm1k, reason: not valid java name */
    public static final long[] m2981sortedArrayDescendingQwZRm1k(long[] sortedArrayDescending) {
        Intrinsics.checkNotNullParameter(sortedArrayDescending, "$this$sortedArrayDescending");
        if (ULongArray.m2103isEmptyimpl(sortedArrayDescending)) {
            return sortedArrayDescending;
        }
        long[] jArrCopyOf = Arrays.copyOf(sortedArrayDescending, sortedArrayDescending.length);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        ULongArray.m2095constructorimpl(jArrCopyOf);
        m2968sortDescendingQwZRm1k(jArrCopyOf);
        return jArrCopyOf;
    }

    /* renamed from: sortedArrayDescending-rL5Bavg, reason: not valid java name */
    public static final short[] m2982sortedArrayDescendingrL5Bavg(short[] sortedArrayDescending) {
        Intrinsics.checkNotNullParameter(sortedArrayDescending, "$this$sortedArrayDescending");
        if (UShortArray.m2208isEmptyimpl(sortedArrayDescending)) {
            return sortedArrayDescending;
        }
        short[] sArrCopyOf = Arrays.copyOf(sortedArrayDescending, sortedArrayDescending.length);
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        UShortArray.m2200constructorimpl(sArrCopyOf);
        m2970sortDescendingrL5Bavg(sArrCopyOf);
        return sArrCopyOf;
    }

    /* renamed from: sortedDescending--ajY-9A, reason: not valid java name */
    public static final List<UInt> m2983sortedDescendingajY9A(int[] sortedDescending) {
        Intrinsics.checkNotNullParameter(sortedDescending, "$this$sortedDescending");
        int[] iArrCopyOf = Arrays.copyOf(sortedDescending, sortedDescending.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        UIntArray.m2016constructorimpl(iArrCopyOf);
        m2951sortajY9A(iArrCopyOf);
        return m2879reversedajY9A(iArrCopyOf);
    }

    /* renamed from: sortedDescending-GBYM_sE, reason: not valid java name */
    public static final List<UByte> m2984sortedDescendingGBYM_sE(byte[] sortedDescending) {
        Intrinsics.checkNotNullParameter(sortedDescending, "$this$sortedDescending");
        byte[] bArrCopyOf = Arrays.copyOf(sortedDescending, sortedDescending.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        UByteArray.m1937constructorimpl(bArrCopyOf);
        m2958sortGBYM_sE(bArrCopyOf);
        return m2880reversedGBYM_sE(bArrCopyOf);
    }

    /* renamed from: sortedDescending-QwZRm1k, reason: not valid java name */
    public static final List<ULong> m2985sortedDescendingQwZRm1k(long[] sortedDescending) {
        Intrinsics.checkNotNullParameter(sortedDescending, "$this$sortedDescending");
        long[] jArrCopyOf = Arrays.copyOf(sortedDescending, sortedDescending.length);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        ULongArray.m2095constructorimpl(jArrCopyOf);
        m2959sortQwZRm1k(jArrCopyOf);
        return m2881reversedQwZRm1k(jArrCopyOf);
    }

    /* renamed from: sortedDescending-rL5Bavg, reason: not valid java name */
    public static final List<UShort> m2986sortedDescendingrL5Bavg(short[] sortedDescending) {
        Intrinsics.checkNotNullParameter(sortedDescending, "$this$sortedDescending");
        short[] sArrCopyOf = Arrays.copyOf(sortedDescending, sortedDescending.length);
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        UShortArray.m2200constructorimpl(sArrCopyOf);
        m2962sortrL5Bavg(sArrCopyOf);
        return m2882reversedrL5Bavg(sArrCopyOf);
    }

    public static final int sumOfUByte(UByte[] uByteArr) {
        Intrinsics.checkNotNullParameter(uByteArr, "<this>");
        int i = 0;
        for (UByte uByte : uByteArr) {
            int iM1934unboximpl = uByte.m1934unboximpl() & 255;
            UInt.m1961constructorimpl(iM1934unboximpl);
            i += iM1934unboximpl;
            UInt.m1961constructorimpl(i);
        }
        return i;
    }

    public static final int sumOfUInt(UInt[] uIntArr) {
        Intrinsics.checkNotNullParameter(uIntArr, "<this>");
        int iM2013unboximpl = 0;
        for (UInt uInt : uIntArr) {
            iM2013unboximpl += uInt.m2013unboximpl();
            UInt.m1961constructorimpl(iM2013unboximpl);
        }
        return iM2013unboximpl;
    }

    public static final long sumOfULong(ULong[] uLongArr) {
        Intrinsics.checkNotNullParameter(uLongArr, "<this>");
        long jM2092unboximpl = 0;
        for (ULong uLong : uLongArr) {
            jM2092unboximpl += uLong.m2092unboximpl();
            ULong.m2040constructorimpl(jM2092unboximpl);
        }
        return jM2092unboximpl;
    }

    public static final int sumOfUShort(UShort[] uShortArr) {
        Intrinsics.checkNotNullParameter(uShortArr, "<this>");
        int i = 0;
        for (UShort uShort : uShortArr) {
            int iM2197unboximpl = uShort.m2197unboximpl() & 65535;
            UInt.m1961constructorimpl(iM2197unboximpl);
            i += iM2197unboximpl;
            UInt.m1961constructorimpl(i);
        }
        return i;
    }

    /* renamed from: toTypedArray--ajY-9A, reason: not valid java name */
    public static final UInt[] m3019toTypedArrayajY9A(int[] toTypedArray) {
        Intrinsics.checkNotNullParameter(toTypedArray, "$this$toTypedArray");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(toTypedArray);
        UInt[] uIntArr = new UInt[iM2022getSizeimpl];
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            uIntArr[i] = UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(toTypedArray, i));
        }
        return uIntArr;
    }

    /* renamed from: toTypedArray-GBYM_sE, reason: not valid java name */
    public static final UByte[] m3020toTypedArrayGBYM_sE(byte[] toTypedArray) {
        Intrinsics.checkNotNullParameter(toTypedArray, "$this$toTypedArray");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(toTypedArray);
        UByte[] uByteArr = new UByte[iM1943getSizeimpl];
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            uByteArr[i] = UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(toTypedArray, i));
        }
        return uByteArr;
    }

    /* renamed from: toTypedArray-QwZRm1k, reason: not valid java name */
    public static final ULong[] m3021toTypedArrayQwZRm1k(long[] toTypedArray) {
        Intrinsics.checkNotNullParameter(toTypedArray, "$this$toTypedArray");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(toTypedArray);
        ULong[] uLongArr = new ULong[iM2101getSizeimpl];
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            uLongArr[i] = ULong.m2034boximpl(ULongArray.m2100getsVKNKU(toTypedArray, i));
        }
        return uLongArr;
    }

    /* renamed from: toTypedArray-rL5Bavg, reason: not valid java name */
    public static final UShort[] m3022toTypedArrayrL5Bavg(short[] toTypedArray) {
        Intrinsics.checkNotNullParameter(toTypedArray, "$this$toTypedArray");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(toTypedArray);
        UShort[] uShortArr = new UShort[iM2206getSizeimpl];
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            uShortArr[i] = UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(toTypedArray, i));
        }
        return uShortArr;
    }

    public static final byte[] toUByteArray(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        UByteArray.m1937constructorimpl(bArrCopyOf);
        return bArrCopyOf;
    }

    public static final int[] toUIntArray(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        UIntArray.m2016constructorimpl(iArrCopyOf);
        return iArrCopyOf;
    }

    public static final long[] toULongArray(ULong[] uLongArr) {
        Intrinsics.checkNotNullParameter(uLongArr, "<this>");
        int length = uLongArr.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            jArr[i] = uLongArr[i].m2092unboximpl();
        }
        ULongArray.m2095constructorimpl(jArr);
        return jArr;
    }

    public static final short[] toUShortArray(short[] sArr) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        UShortArray.m2200constructorimpl(sArrCopyOf);
        return sArrCopyOf;
    }

    /* renamed from: withIndex--ajY-9A, reason: not valid java name */
    public static final Iterable<IndexedValue<UInt>> m3023withIndexajY9A(int[] withIndex) {
        Intrinsics.checkNotNullParameter(withIndex, "$this$withIndex");
        return new IndexingIterable(new ALambdaS854S0100000_23(withIndex, 439));
    }

    /* renamed from: withIndex-GBYM_sE, reason: not valid java name */
    public static final Iterable<IndexedValue<UByte>> m3024withIndexGBYM_sE(byte[] withIndex) {
        Intrinsics.checkNotNullParameter(withIndex, "$this$withIndex");
        return new IndexingIterable(new ALambdaS854S0100000_23(withIndex, 441));
    }

    /* renamed from: withIndex-QwZRm1k, reason: not valid java name */
    public static final Iterable<IndexedValue<ULong>> m3025withIndexQwZRm1k(long[] withIndex) {
        Intrinsics.checkNotNullParameter(withIndex, "$this$withIndex");
        return new IndexingIterable(new ALambdaS854S0100000_23(withIndex, 440));
    }

    /* renamed from: withIndex-rL5Bavg, reason: not valid java name */
    public static final Iterable<IndexedValue<UShort>> m3026withIndexrL5Bavg(short[] withIndex) {
        Intrinsics.checkNotNullParameter(withIndex, "$this$withIndex");
        return new IndexingIterable(new ALambdaS854S0100000_23(withIndex, 442));
    }

    /* renamed from: maxOrNull--ajY-9A, reason: not valid java name */
    public static final UInt m2723maxOrNullajY9A(int[] maxOrNull) {
        Intrinsics.checkNotNullParameter(maxOrNull, "$this$maxOrNull");
        if (UIntArray.m2024isEmptyimpl(maxOrNull)) {
            return null;
        }
        int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(maxOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM2021getpVg5ArA2 = UIntArray.m2021getpVg5ArA(maxOrNull, i);
                if (Integer.compare(iM2021getpVg5ArA ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ iM2021getpVg5ArA2) < 0) {
                    iM2021getpVg5ArA = iM2021getpVg5ArA2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UInt.m1955boximpl(iM2021getpVg5ArA);
    }

    /* renamed from: maxOrNull-GBYM_sE, reason: not valid java name */
    public static final UByte m2724maxOrNullGBYM_sE(byte[] maxOrNull) {
        Intrinsics.checkNotNullParameter(maxOrNull, "$this$maxOrNull");
        if (UByteArray.m1945isEmptyimpl(maxOrNull)) {
            return null;
        }
        byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(maxOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte bM1942getw2LRezQ2 = UByteArray.m1942getw2LRezQ(maxOrNull, i);
                if (Intrinsics.compare(bM1942getw2LRezQ & 255, bM1942getw2LRezQ2 & 255) < 0) {
                    bM1942getw2LRezQ = bM1942getw2LRezQ2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UByte.m1878boximpl(bM1942getw2LRezQ);
    }

    /* renamed from: maxOrNull-QwZRm1k, reason: not valid java name */
    public static final ULong m2725maxOrNullQwZRm1k(long[] maxOrNull) {
        Intrinsics.checkNotNullParameter(maxOrNull, "$this$maxOrNull");
        if (ULongArray.m2103isEmptyimpl(maxOrNull)) {
            return null;
        }
        long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(maxOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long jM2100getsVKNKU2 = ULongArray.m2100getsVKNKU(maxOrNull, i);
                if (Long.compare(jM2100getsVKNKU ^ Long.MIN_VALUE, Long.MIN_VALUE ^ jM2100getsVKNKU2) < 0) {
                    jM2100getsVKNKU = jM2100getsVKNKU2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return ULong.m2034boximpl(jM2100getsVKNKU);
    }

    /* renamed from: maxOrNull-rL5Bavg, reason: not valid java name */
    public static final UShort m2726maxOrNullrL5Bavg(short[] maxOrNull) {
        Intrinsics.checkNotNullParameter(maxOrNull, "$this$maxOrNull");
        if (UShortArray.m2208isEmptyimpl(maxOrNull)) {
            return null;
        }
        short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(maxOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short sM2205getMh2AYeg2 = UShortArray.m2205getMh2AYeg(maxOrNull, i);
                if (Intrinsics.compare(sM2205getMh2AYeg & 65535, 65535 & sM2205getMh2AYeg2) < 0) {
                    sM2205getMh2AYeg = sM2205getMh2AYeg2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UShort.m2141boximpl(sM2205getMh2AYeg);
    }

    /* renamed from: maxOrThrow-U, reason: not valid java name */
    public static final long m2729maxOrThrowU(long[] max) {
        Intrinsics.checkNotNullParameter(max, "$this$max");
        if (!ULongArray.m2103isEmptyimpl(max)) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(max, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(max);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM2100getsVKNKU2 = ULongArray.m2100getsVKNKU(max, i);
                    if (Long.compare(jM2100getsVKNKU ^ Long.MIN_VALUE, Long.MIN_VALUE ^ jM2100getsVKNKU2) < 0) {
                        jM2100getsVKNKU = jM2100getsVKNKU2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return jM2100getsVKNKU;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOrNull--ajY-9A, reason: not valid java name */
    public static final UInt m2779minOrNullajY9A(int[] minOrNull) {
        Intrinsics.checkNotNullParameter(minOrNull, "$this$minOrNull");
        if (UIntArray.m2024isEmptyimpl(minOrNull)) {
            return null;
        }
        int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(minOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM2021getpVg5ArA2 = UIntArray.m2021getpVg5ArA(minOrNull, i);
                if (Integer.compare(iM2021getpVg5ArA ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ iM2021getpVg5ArA2) > 0) {
                    iM2021getpVg5ArA = iM2021getpVg5ArA2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UInt.m1955boximpl(iM2021getpVg5ArA);
    }

    /* renamed from: minOrNull-GBYM_sE, reason: not valid java name */
    public static final UByte m2780minOrNullGBYM_sE(byte[] minOrNull) {
        Intrinsics.checkNotNullParameter(minOrNull, "$this$minOrNull");
        if (UByteArray.m1945isEmptyimpl(minOrNull)) {
            return null;
        }
        byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(minOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte bM1942getw2LRezQ2 = UByteArray.m1942getw2LRezQ(minOrNull, i);
                if (Intrinsics.compare(bM1942getw2LRezQ & 255, bM1942getw2LRezQ2 & 255) > 0) {
                    bM1942getw2LRezQ = bM1942getw2LRezQ2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UByte.m1878boximpl(bM1942getw2LRezQ);
    }

    /* renamed from: minOrNull-QwZRm1k, reason: not valid java name */
    public static final ULong m2781minOrNullQwZRm1k(long[] minOrNull) {
        Intrinsics.checkNotNullParameter(minOrNull, "$this$minOrNull");
        if (ULongArray.m2103isEmptyimpl(minOrNull)) {
            return null;
        }
        long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(minOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long jM2100getsVKNKU2 = ULongArray.m2100getsVKNKU(minOrNull, i);
                if (Long.compare(jM2100getsVKNKU ^ Long.MIN_VALUE, Long.MIN_VALUE ^ jM2100getsVKNKU2) > 0) {
                    jM2100getsVKNKU = jM2100getsVKNKU2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return ULong.m2034boximpl(jM2100getsVKNKU);
    }

    /* renamed from: minOrNull-rL5Bavg, reason: not valid java name */
    public static final UShort m2782minOrNullrL5Bavg(short[] minOrNull) {
        Intrinsics.checkNotNullParameter(minOrNull, "$this$minOrNull");
        if (UShortArray.m2208isEmptyimpl(minOrNull)) {
            return null;
        }
        short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(minOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short sM2205getMh2AYeg2 = UShortArray.m2205getMh2AYeg(minOrNull, i);
                if (Intrinsics.compare(sM2205getMh2AYeg & 65535, 65535 & sM2205getMh2AYeg2) > 0) {
                    sM2205getMh2AYeg = sM2205getMh2AYeg2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UShort.m2141boximpl(sM2205getMh2AYeg);
    }

    /* renamed from: minOrThrow-U, reason: not valid java name */
    public static final long m2785minOrThrowU(long[] min) {
        Intrinsics.checkNotNullParameter(min, "$this$min");
        if (!ULongArray.m2103isEmptyimpl(min)) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(min, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(min);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM2100getsVKNKU2 = ULongArray.m2100getsVKNKU(min, i);
                    if (Long.compare(jM2100getsVKNKU ^ Long.MIN_VALUE, Long.MIN_VALUE ^ jM2100getsVKNKU2) > 0) {
                        jM2100getsVKNKU = jM2100getsVKNKU2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return jM2100getsVKNKU;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: sum-GBYM_sE, reason: not valid java name */
    public static final int m2988sumGBYM_sE(byte[] sum) {
        Intrinsics.checkNotNullParameter(sum, "$this$sum");
        UInt.m1961constructorimpl(0);
        int i = 0;
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(sum);
        for (int i2 = 0; i2 < iM1943getSizeimpl; i2++) {
            int iM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(sum, i2) & 255;
            UInt.m1961constructorimpl(iM1942getw2LRezQ);
            i += iM1942getw2LRezQ;
            UInt.m1961constructorimpl(i);
        }
        return i;
    }

    /* renamed from: sum-rL5Bavg, reason: not valid java name */
    public static final int m2990sumrL5Bavg(short[] sum) {
        Intrinsics.checkNotNullParameter(sum, "$this$sum");
        UInt.m1961constructorimpl(0);
        int i = 0;
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(sum);
        for (int i2 = 0; i2 < iM2206getSizeimpl; i2++) {
            int iM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(sum, i2) & 65535;
            UInt.m1961constructorimpl(iM2205getMh2AYeg);
            i += iM2205getMh2AYeg;
            UInt.m1961constructorimpl(i);
        }
        return i;
    }

    public static final byte[] toUByteArray(UByte[] uByteArr) {
        Intrinsics.checkNotNullParameter(uByteArr, "<this>");
        int length = uByteArr.length;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = uByteArr[i].m1934unboximpl();
        }
        UByteArray.m1937constructorimpl(bArr);
        return bArr;
    }

    public static final int[] toUIntArray(UInt[] uIntArr) {
        Intrinsics.checkNotNullParameter(uIntArr, "<this>");
        int length = uIntArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = uIntArr[i].m2013unboximpl();
        }
        UIntArray.m2016constructorimpl(iArr);
        return iArr;
    }

    public static final long[] toULongArray(long[] jArr) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        ULongArray.m2095constructorimpl(jArrCopyOf);
        return jArrCopyOf;
    }

    public static final short[] toUShortArray(UShort[] uShortArr) {
        Intrinsics.checkNotNullParameter(uShortArr, "<this>");
        int length = uShortArr.length;
        short[] sArr = new short[length];
        for (int i = 0; i < length; i++) {
            sArr[i] = uShortArr[i].m2197unboximpl();
        }
        UShortArray.m2200constructorimpl(sArr);
        return sArr;
    }

    /* renamed from: maxOrThrow-U, reason: not valid java name */
    public static final short m2730maxOrThrowU(short[] max) {
        Intrinsics.checkNotNullParameter(max, "$this$max");
        if (!UShortArray.m2208isEmptyimpl(max)) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(max, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(max);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM2205getMh2AYeg2 = UShortArray.m2205getMh2AYeg(max, i);
                    if (Intrinsics.compare(sM2205getMh2AYeg & 65535, 65535 & sM2205getMh2AYeg2) < 0) {
                        sM2205getMh2AYeg = sM2205getMh2AYeg2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return sM2205getMh2AYeg;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOrThrow-U, reason: not valid java name */
    public static final short m2786minOrThrowU(short[] min) {
        Intrinsics.checkNotNullParameter(min, "$this$min");
        if (!UShortArray.m2208isEmptyimpl(min)) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(min, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(min);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM2205getMh2AYeg2 = UShortArray.m2205getMh2AYeg(min, i);
                    if (Intrinsics.compare(sM2205getMh2AYeg & 65535, 65535 & sM2205getMh2AYeg2) > 0) {
                        sM2205getMh2AYeg = sM2205getMh2AYeg2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return sM2205getMh2AYeg;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: maxOrThrow-U, reason: not valid java name */
    public static final byte m2727maxOrThrowU(byte[] max) {
        Intrinsics.checkNotNullParameter(max, "$this$max");
        if (!UByteArray.m1945isEmptyimpl(max)) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(max, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(max);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM1942getw2LRezQ2 = UByteArray.m1942getw2LRezQ(max, i);
                    if (Intrinsics.compare(bM1942getw2LRezQ & 255, bM1942getw2LRezQ2 & 255) < 0) {
                        bM1942getw2LRezQ = bM1942getw2LRezQ2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return bM1942getw2LRezQ;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOrThrow-U, reason: not valid java name */
    public static final byte m2783minOrThrowU(byte[] min) {
        Intrinsics.checkNotNullParameter(min, "$this$min");
        if (!UByteArray.m1945isEmptyimpl(min)) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(min, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(min);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM1942getw2LRezQ2 = UByteArray.m1942getw2LRezQ(min, i);
                    if (Intrinsics.compare(bM1942getw2LRezQ & 255, bM1942getw2LRezQ2 & 255) > 0) {
                        bM1942getw2LRezQ = bM1942getw2LRezQ2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return bM1942getw2LRezQ;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: maxOrThrow-U, reason: not valid java name */
    public static final int m2728maxOrThrowU(int[] max) {
        Intrinsics.checkNotNullParameter(max, "$this$max");
        if (!UIntArray.m2024isEmptyimpl(max)) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(max, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(max);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int iM2021getpVg5ArA2 = UIntArray.m2021getpVg5ArA(max, i);
                    if (Integer.compare(iM2021getpVg5ArA ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ iM2021getpVg5ArA2) < 0) {
                        iM2021getpVg5ArA = iM2021getpVg5ArA2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return iM2021getpVg5ArA;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOrThrow-U, reason: not valid java name */
    public static final int m2784minOrThrowU(int[] min) {
        Intrinsics.checkNotNullParameter(min, "$this$min");
        if (!UIntArray.m2024isEmptyimpl(min)) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(min, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(min);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int iM2021getpVg5ArA2 = UIntArray.m2021getpVg5ArA(min, i);
                    if (Integer.compare(iM2021getpVg5ArA ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ iM2021getpVg5ArA2) > 0) {
                        iM2021getpVg5ArA = iM2021getpVg5ArA2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return iM2021getpVg5ArA;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: contentEquals-FGO6Aew, reason: not valid java name */
    public static boolean m2439contentEqualsFGO6Aew(short[] sArr, short[] sArr2) {
        if (sArr == null) {
            sArr = null;
        }
        if (sArr2 == null) {
            sArr2 = null;
        }
        return Arrays.equals(sArr, sArr2);
    }

    /* renamed from: contentEquals-KJPZfPQ, reason: not valid java name */
    public static boolean m2440contentEqualsKJPZfPQ(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            iArr = null;
        }
        if (iArr2 == null) {
            iArr2 = null;
        }
        return Arrays.equals(iArr, iArr2);
    }

    /* renamed from: contentEquals-kV0jMPg, reason: not valid java name */
    public static boolean m2441contentEqualskV0jMPg(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            bArr = null;
        }
        if (bArr2 == null) {
            bArr2 = null;
        }
        return Arrays.equals(bArr, bArr2);
    }

    /* renamed from: contentEquals-lec5QzE, reason: not valid java name */
    public static boolean m2442contentEqualslec5QzE(long[] jArr, long[] jArr2) {
        if (jArr == null) {
            jArr = null;
        }
        if (jArr2 == null) {
            jArr2 = null;
        }
        return Arrays.equals(jArr, jArr2);
    }

    /* renamed from: elementAtOrNull-PpDY95g, reason: not valid java name */
    public static final UByte m2495elementAtOrNullPpDY95g(byte[] elementAtOrNull, int i) {
        Intrinsics.checkNotNullParameter(elementAtOrNull, "$this$elementAtOrNull");
        return m2615getOrNullPpDY95g(elementAtOrNull, i);
    }

    /* renamed from: elementAtOrNull-nggk6HY, reason: not valid java name */
    public static final UShort m2496elementAtOrNullnggk6HY(short[] elementAtOrNull, int i) {
        Intrinsics.checkNotNullParameter(elementAtOrNull, "$this$elementAtOrNull");
        return m2616getOrNullnggk6HY(elementAtOrNull, i);
    }

    /* renamed from: elementAtOrNull-qFRl0hI, reason: not valid java name */
    public static final UInt m2497elementAtOrNullqFRl0hI(int[] elementAtOrNull, int i) {
        Intrinsics.checkNotNullParameter(elementAtOrNull, "$this$elementAtOrNull");
        return m2617getOrNullqFRl0hI(elementAtOrNull, i);
    }

    /* renamed from: elementAtOrNull-r7IrZao, reason: not valid java name */
    public static final ULong m2498elementAtOrNullr7IrZao(long[] elementAtOrNull, int i) {
        Intrinsics.checkNotNullParameter(elementAtOrNull, "$this$elementAtOrNull");
        return m2618getOrNullr7IrZao(elementAtOrNull, i);
    }

    /* renamed from: indexOf-3uqUaXg, reason: not valid java name */
    public static final int m2635indexOf3uqUaXg(long[] indexOf, long j) {
        Intrinsics.checkNotNullParameter(indexOf, "$this$indexOf");
        return ArraysKt___ArraysKt.indexOf(indexOf, j);
    }

    /* renamed from: indexOf-XzdR7RA, reason: not valid java name */
    public static final int m2636indexOfXzdR7RA(short[] indexOf, short s) {
        Intrinsics.checkNotNullParameter(indexOf, "$this$indexOf");
        return ArraysKt___ArraysKt.indexOf(indexOf, s);
    }

    /* renamed from: indexOf-gMuBH34, reason: not valid java name */
    public static final int m2637indexOfgMuBH34(byte[] indexOf, byte b) {
        Intrinsics.checkNotNullParameter(indexOf, "$this$indexOf");
        return ArraysKt___ArraysKt.indexOf(indexOf, b);
    }

    /* renamed from: indexOf-uWY9BYg, reason: not valid java name */
    public static final int m2638indexOfuWY9BYg(int[] indexOf, int i) {
        Intrinsics.checkNotNullParameter(indexOf, "$this$indexOf");
        return ArraysKt___ArraysKt.indexOf(indexOf, i);
    }

    /* renamed from: lastIndexOf-3uqUaXg, reason: not valid java name */
    public static final int m2655lastIndexOf3uqUaXg(long[] lastIndexOf, long j) {
        Intrinsics.checkNotNullParameter(lastIndexOf, "$this$lastIndexOf");
        return ArraysKt___ArraysKt.lastIndexOf(lastIndexOf, j);
    }

    /* renamed from: lastIndexOf-XzdR7RA, reason: not valid java name */
    public static final int m2656lastIndexOfXzdR7RA(short[] lastIndexOf, short s) {
        Intrinsics.checkNotNullParameter(lastIndexOf, "$this$lastIndexOf");
        return ArraysKt___ArraysKt.lastIndexOf(lastIndexOf, s);
    }

    /* renamed from: lastIndexOf-gMuBH34, reason: not valid java name */
    public static final int m2657lastIndexOfgMuBH34(byte[] lastIndexOf, byte b) {
        Intrinsics.checkNotNullParameter(lastIndexOf, "$this$lastIndexOf");
        return ArraysKt___ArraysKt.lastIndexOf(lastIndexOf, b);
    }

    /* renamed from: lastIndexOf-uWY9BYg, reason: not valid java name */
    public static final int m2658lastIndexOfuWY9BYg(int[] lastIndexOf, int i) {
        Intrinsics.checkNotNullParameter(lastIndexOf, "$this$lastIndexOf");
        return ArraysKt___ArraysKt.lastIndexOf(lastIndexOf, i);
    }

    /* renamed from: plus-3uqUaXg, reason: not valid java name */
    public static final long[] m2811plus3uqUaXg(long[] plus, long j) {
        Intrinsics.checkNotNullParameter(plus, "$this$plus");
        long[] jArrPlus = ArraysKt___ArraysJvmKt.plus(plus, j);
        ULongArray.m2095constructorimpl(jArrPlus);
        return jArrPlus;
    }

    /* renamed from: plus-XzdR7RA, reason: not valid java name */
    public static final short[] m2813plusXzdR7RA(short[] plus, short s) {
        Intrinsics.checkNotNullParameter(plus, "$this$plus");
        short[] sArrPlus = ArraysKt___ArraysJvmKt.plus(plus, s);
        UShortArray.m2200constructorimpl(sArrPlus);
        return sArrPlus;
    }

    /* renamed from: plus-gMuBH34, reason: not valid java name */
    public static final byte[] m2815plusgMuBH34(byte[] plus, byte b) {
        Intrinsics.checkNotNullParameter(plus, "$this$plus");
        byte[] bArrPlus = ArraysKt___ArraysJvmKt.plus(plus, b);
        UByteArray.m1937constructorimpl(bArrPlus);
        return bArrPlus;
    }

    /* renamed from: plus-uWY9BYg, reason: not valid java name */
    public static final int[] m2820plusuWY9BYg(int[] plus, int i) {
        Intrinsics.checkNotNullParameter(plus, "$this$plus");
        int[] iArrPlus = ArraysKt___ArraysJvmKt.plus(plus, i);
        UIntArray.m2016constructorimpl(iArrPlus);
        return iArrPlus;
    }

    /* renamed from: copyOf-PpDY95g, reason: not valid java name */
    public static final byte[] m2461copyOfPpDY95g(byte[] copyOf, int i) {
        Intrinsics.checkNotNullParameter(copyOf, "$this$copyOf");
        byte[] bArrCopyOf = Arrays.copyOf(copyOf, i);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        UByteArray.m1937constructorimpl(bArrCopyOf);
        return bArrCopyOf;
    }

    /* renamed from: copyOf-nggk6HY, reason: not valid java name */
    public static final short[] m2463copyOfnggk6HY(short[] copyOf, int i) {
        Intrinsics.checkNotNullParameter(copyOf, "$this$copyOf");
        short[] sArrCopyOf = Arrays.copyOf(copyOf, i);
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        UShortArray.m2200constructorimpl(sArrCopyOf);
        return sArrCopyOf;
    }

    /* renamed from: copyOf-qFRl0hI, reason: not valid java name */
    public static final int[] m2464copyOfqFRl0hI(int[] copyOf, int i) {
        Intrinsics.checkNotNullParameter(copyOf, "$this$copyOf");
        int[] iArrCopyOf = Arrays.copyOf(copyOf, i);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        UIntArray.m2016constructorimpl(iArrCopyOf);
        return iArrCopyOf;
    }

    /* renamed from: copyOf-r7IrZao, reason: not valid java name */
    public static final long[] m2465copyOfr7IrZao(long[] copyOf, int i) {
        Intrinsics.checkNotNullParameter(copyOf, "$this$copyOf");
        long[] jArrCopyOf = Arrays.copyOf(copyOf, i);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        ULongArray.m2095constructorimpl(jArrCopyOf);
        return jArrCopyOf;
    }

    /* renamed from: forEach-JOV_ifY, reason: not valid java name */
    public static final void m2587forEachJOV_ifY(byte[] forEach, Function1<? super UByte, Unit> action) {
        Intrinsics.checkNotNullParameter(forEach, "$this$forEach");
        Intrinsics.checkNotNullParameter(action, "action");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(forEach);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            action.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(forEach, i)));
        }
    }

    /* renamed from: forEach-MShoTSo, reason: not valid java name */
    public static final void m2588forEachMShoTSo(long[] forEach, Function1<? super ULong, Unit> action) {
        Intrinsics.checkNotNullParameter(forEach, "$this$forEach");
        Intrinsics.checkNotNullParameter(action, "action");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(forEach);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            action.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(forEach, i)));
        }
    }

    /* renamed from: forEach-jgv0xPQ, reason: not valid java name */
    public static final void m2589forEachjgv0xPQ(int[] forEach, Function1<? super UInt, Unit> action) {
        Intrinsics.checkNotNullParameter(forEach, "$this$forEach");
        Intrinsics.checkNotNullParameter(action, "action");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(forEach);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            action.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(forEach, i)));
        }
    }

    /* renamed from: forEach-xTcfx_M, reason: not valid java name */
    public static final void m2590forEachxTcfx_M(short[] forEach, Function1<? super UShort, Unit> action) {
        Intrinsics.checkNotNullParameter(forEach, "$this$forEach");
        Intrinsics.checkNotNullParameter(action, "action");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(forEach);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            action.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(forEach, i)));
        }
    }

    /* renamed from: getOrNull-PpDY95g, reason: not valid java name */
    public static final UByte m2615getOrNullPpDY95g(byte[] getOrNull, int i) {
        Intrinsics.checkNotNullParameter(getOrNull, "$this$getOrNull");
        if (i >= 0 && i < UByteArray.m1943getSizeimpl(getOrNull)) {
            return UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(getOrNull, i));
        }
        return null;
    }

    /* renamed from: getOrNull-nggk6HY, reason: not valid java name */
    public static final UShort m2616getOrNullnggk6HY(short[] getOrNull, int i) {
        Intrinsics.checkNotNullParameter(getOrNull, "$this$getOrNull");
        if (i >= 0 && i < UShortArray.m2206getSizeimpl(getOrNull)) {
            return UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(getOrNull, i));
        }
        return null;
    }

    /* renamed from: getOrNull-qFRl0hI, reason: not valid java name */
    public static final UInt m2617getOrNullqFRl0hI(int[] getOrNull, int i) {
        Intrinsics.checkNotNullParameter(getOrNull, "$this$getOrNull");
        if (i >= 0 && i < UIntArray.m2022getSizeimpl(getOrNull)) {
            return UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(getOrNull, i));
        }
        return null;
    }

    /* renamed from: getOrNull-r7IrZao, reason: not valid java name */
    public static final ULong m2618getOrNullr7IrZao(long[] getOrNull, int i) {
        Intrinsics.checkNotNullParameter(getOrNull, "$this$getOrNull");
        if (i >= 0 && i < ULongArray.m2101getSizeimpl(getOrNull)) {
            return ULong.m2034boximpl(ULongArray.m2100getsVKNKU(getOrNull, i));
        }
        return null;
    }

    /* renamed from: onEach-JOV_ifY, reason: not valid java name */
    public static final byte[] m2803onEachJOV_ifY(byte[] onEach, Function1<? super UByte, Unit> action) {
        Intrinsics.checkNotNullParameter(onEach, "$this$onEach");
        Intrinsics.checkNotNullParameter(action, "action");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(onEach);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            action.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(onEach, i)));
        }
        return onEach;
    }

    /* renamed from: onEach-MShoTSo, reason: not valid java name */
    public static final long[] m2804onEachMShoTSo(long[] onEach, Function1<? super ULong, Unit> action) {
        Intrinsics.checkNotNullParameter(onEach, "$this$onEach");
        Intrinsics.checkNotNullParameter(action, "action");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(onEach);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            action.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(onEach, i)));
        }
        return onEach;
    }

    /* renamed from: onEach-jgv0xPQ, reason: not valid java name */
    public static final int[] m2805onEachjgv0xPQ(int[] onEach, Function1<? super UInt, Unit> action) {
        Intrinsics.checkNotNullParameter(onEach, "$this$onEach");
        Intrinsics.checkNotNullParameter(action, "action");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(onEach);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            action.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(onEach, i)));
        }
        return onEach;
    }

    /* renamed from: onEach-xTcfx_M, reason: not valid java name */
    public static final short[] m2806onEachxTcfx_M(short[] onEach, Function1<? super UShort, Unit> action) {
        Intrinsics.checkNotNullParameter(onEach, "$this$onEach");
        Intrinsics.checkNotNullParameter(action, "action");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(onEach);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            action.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(onEach, i)));
        }
        return onEach;
    }

    /* renamed from: plus-ctEhBpI, reason: not valid java name */
    public static final int[] m2814plusctEhBpI(int[] plus, int[] elements) {
        Intrinsics.checkNotNullParameter(plus, "$this$plus");
        Intrinsics.checkNotNullParameter(elements, "elements");
        int[] iArrPlus = ArraysKt___ArraysJvmKt.plus(plus, elements);
        UIntArray.m2016constructorimpl(iArrPlus);
        return iArrPlus;
    }

    /* renamed from: plus-kdPth3s, reason: not valid java name */
    public static final byte[] m2816pluskdPth3s(byte[] plus, byte[] elements) {
        Intrinsics.checkNotNullParameter(plus, "$this$plus");
        Intrinsics.checkNotNullParameter(elements, "elements");
        byte[] bArrPlus = ArraysKt___ArraysJvmKt.plus(plus, elements);
        UByteArray.m1937constructorimpl(bArrPlus);
        return bArrPlus;
    }

    /* renamed from: plus-mazbYpA, reason: not valid java name */
    public static final short[] m2818plusmazbYpA(short[] plus, short[] elements) {
        Intrinsics.checkNotNullParameter(plus, "$this$plus");
        Intrinsics.checkNotNullParameter(elements, "elements");
        short[] sArrPlus = ArraysKt___ArraysJvmKt.plus(plus, elements);
        UShortArray.m2200constructorimpl(sArrPlus);
        return sArrPlus;
    }

    /* renamed from: plus-us8wMrg, reason: not valid java name */
    public static final long[] m2821plusus8wMrg(long[] plus, long[] elements) {
        Intrinsics.checkNotNullParameter(plus, "$this$plus");
        Intrinsics.checkNotNullParameter(elements, "elements");
        long[] jArrPlus = ArraysKt___ArraysJvmKt.plus(plus, elements);
        ULongArray.m2095constructorimpl(jArrPlus);
        return jArrPlus;
    }

    /* renamed from: sliceArray-CFIt9YE, reason: not valid java name */
    public static final int[] m2943sliceArrayCFIt9YE(int[] sliceArray, Collection<Integer> indices) {
        Intrinsics.checkNotNullParameter(sliceArray, "$this$sliceArray");
        Intrinsics.checkNotNullParameter(indices, "indices");
        int[] iArrSliceArray = ArraysKt___ArraysKt.sliceArray(sliceArray, (Collection<Integer>) indices);
        UIntArray.m2016constructorimpl(iArrSliceArray);
        return iArrSliceArray;
    }

    /* renamed from: sliceArray-Q6IL4kU, reason: not valid java name */
    public static final short[] m2944sliceArrayQ6IL4kU(short[] sliceArray, IntRange indices) {
        Intrinsics.checkNotNullParameter(sliceArray, "$this$sliceArray");
        Intrinsics.checkNotNullParameter(indices, "indices");
        short[] sArrSliceArray = ArraysKt___ArraysKt.sliceArray(sliceArray, indices);
        UShortArray.m2200constructorimpl(sArrSliceArray);
        return sArrSliceArray;
    }

    /* renamed from: sliceArray-ZRhS8yI, reason: not valid java name */
    public static final long[] m2945sliceArrayZRhS8yI(long[] sliceArray, IntRange indices) {
        Intrinsics.checkNotNullParameter(sliceArray, "$this$sliceArray");
        Intrinsics.checkNotNullParameter(indices, "indices");
        long[] jArrSliceArray = ArraysKt___ArraysKt.sliceArray(sliceArray, indices);
        ULongArray.m2095constructorimpl(jArrSliceArray);
        return jArrSliceArray;
    }

    /* renamed from: sliceArray-c0bezYM, reason: not valid java name */
    public static final byte[] m2946sliceArrayc0bezYM(byte[] sliceArray, IntRange indices) {
        Intrinsics.checkNotNullParameter(sliceArray, "$this$sliceArray");
        Intrinsics.checkNotNullParameter(indices, "indices");
        byte[] bArrSliceArray = ArraysKt___ArraysKt.sliceArray(sliceArray, indices);
        UByteArray.m1937constructorimpl(bArrSliceArray);
        return bArrSliceArray;
    }

    /* renamed from: sliceArray-kzHmqpY, reason: not valid java name */
    public static final long[] m2947sliceArraykzHmqpY(long[] sliceArray, Collection<Integer> indices) {
        Intrinsics.checkNotNullParameter(sliceArray, "$this$sliceArray");
        Intrinsics.checkNotNullParameter(indices, "indices");
        long[] jArrSliceArray = ArraysKt___ArraysKt.sliceArray(sliceArray, (Collection<Integer>) indices);
        ULongArray.m2095constructorimpl(jArrSliceArray);
        return jArrSliceArray;
    }

    /* renamed from: sliceArray-ojwP5H8, reason: not valid java name */
    public static final short[] m2948sliceArrayojwP5H8(short[] sliceArray, Collection<Integer> indices) {
        Intrinsics.checkNotNullParameter(sliceArray, "$this$sliceArray");
        Intrinsics.checkNotNullParameter(indices, "indices");
        short[] sArrSliceArray = ArraysKt___ArraysKt.sliceArray(sliceArray, (Collection<Integer>) indices);
        UShortArray.m2200constructorimpl(sArrSliceArray);
        return sArrSliceArray;
    }

    /* renamed from: sliceArray-tAntMlw, reason: not valid java name */
    public static final int[] m2949sliceArraytAntMlw(int[] sliceArray, IntRange indices) {
        Intrinsics.checkNotNullParameter(sliceArray, "$this$sliceArray");
        Intrinsics.checkNotNullParameter(indices, "indices");
        int[] iArrSliceArray = ArraysKt___ArraysKt.sliceArray(sliceArray, indices);
        UIntArray.m2016constructorimpl(iArrSliceArray);
        return iArrSliceArray;
    }

    /* renamed from: sliceArray-xo_DsdI, reason: not valid java name */
    public static final byte[] m2950sliceArrayxo_DsdI(byte[] sliceArray, Collection<Integer> indices) {
        Intrinsics.checkNotNullParameter(sliceArray, "$this$sliceArray");
        Intrinsics.checkNotNullParameter(indices, "indices");
        byte[] bArrSliceArray = ArraysKt___ArraysKt.sliceArray(sliceArray, (Collection<Integer>) indices);
        UByteArray.m1937constructorimpl(bArrSliceArray);
        return bArrSliceArray;
    }

    /* renamed from: all-JOV_ifY, reason: not valid java name */
    public static final boolean m2395allJOV_ifY(byte[] all, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(all, "$this$all");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(all);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            if (!predicate.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(all, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: all-MShoTSo, reason: not valid java name */
    public static final boolean m2396allMShoTSo(long[] all, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(all, "$this$all");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(all);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            if (!predicate.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(all, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: all-jgv0xPQ, reason: not valid java name */
    public static final boolean m2397alljgv0xPQ(int[] all, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(all, "$this$all");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(all);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            if (!predicate.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(all, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: all-xTcfx_M, reason: not valid java name */
    public static final boolean m2398allxTcfx_M(short[] all, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(all, "$this$all");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(all);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            if (!predicate.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(all, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: any-JOV_ifY, reason: not valid java name */
    public static final boolean m2401anyJOV_ifY(byte[] any, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(any, "$this$any");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(any);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            if (predicate.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(any, i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: any-MShoTSo, reason: not valid java name */
    public static final boolean m2402anyMShoTSo(long[] any, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(any, "$this$any");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(any);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            if (predicate.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(any, i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: any-jgv0xPQ, reason: not valid java name */
    public static final boolean m2404anyjgv0xPQ(int[] any, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(any, "$this$any");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(any);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            if (predicate.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(any, i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: any-xTcfx_M, reason: not valid java name */
    public static final boolean m2406anyxTcfx_M(short[] any, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(any, "$this$any");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(any);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            if (predicate.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(any, i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: associateWith-JOV_ifY, reason: not valid java name */
    public static final <V> Map<UByte, V> m2411associateWithJOV_ifY(byte[] associateWith, Function1<? super UByte, ? extends V> valueSelector) {
        Intrinsics.checkNotNullParameter(associateWith, "$this$associateWith");
        Intrinsics.checkNotNullParameter(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(UByteArray.m1943getSizeimpl(associateWith)), 16));
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(associateWith);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(associateWith, i);
            linkedHashMap.put(UByte.m1878boximpl(bM1942getw2LRezQ), valueSelector.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)));
        }
        return linkedHashMap;
    }

    /* renamed from: associateWith-MShoTSo, reason: not valid java name */
    public static final <V> Map<ULong, V> m2412associateWithMShoTSo(long[] associateWith, Function1<? super ULong, ? extends V> valueSelector) {
        Intrinsics.checkNotNullParameter(associateWith, "$this$associateWith");
        Intrinsics.checkNotNullParameter(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(ULongArray.m2101getSizeimpl(associateWith)), 16));
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(associateWith);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(associateWith, i);
            linkedHashMap.put(ULong.m2034boximpl(jM2100getsVKNKU), valueSelector.invoke(ULong.m2034boximpl(jM2100getsVKNKU)));
        }
        return linkedHashMap;
    }

    /* renamed from: associateWith-jgv0xPQ, reason: not valid java name */
    public static final <V> Map<UInt, V> m2413associateWithjgv0xPQ(int[] associateWith, Function1<? super UInt, ? extends V> valueSelector) {
        Intrinsics.checkNotNullParameter(associateWith, "$this$associateWith");
        Intrinsics.checkNotNullParameter(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(UIntArray.m2022getSizeimpl(associateWith)), 16));
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(associateWith);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(associateWith, i);
            linkedHashMap.put(UInt.m1955boximpl(iM2021getpVg5ArA), valueSelector.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)));
        }
        return linkedHashMap;
    }

    /* renamed from: associateWith-xTcfx_M, reason: not valid java name */
    public static final <V> Map<UShort, V> m2414associateWithxTcfx_M(short[] associateWith, Function1<? super UShort, ? extends V> valueSelector) {
        Intrinsics.checkNotNullParameter(associateWith, "$this$associateWith");
        Intrinsics.checkNotNullParameter(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(UShortArray.m2206getSizeimpl(associateWith)), 16));
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(associateWith);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(associateWith, i);
            linkedHashMap.put(UShort.m2141boximpl(sM2205getMh2AYeg), valueSelector.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)));
        }
        return linkedHashMap;
    }

    /* renamed from: count-JOV_ifY, reason: not valid java name */
    public static final int m2471countJOV_ifY(byte[] count, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(count, "$this$count");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(count);
        int i = 0;
        for (int i2 = 0; i2 < iM1943getSizeimpl; i2++) {
            if (predicate.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(count, i2))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: count-MShoTSo, reason: not valid java name */
    public static final int m2472countMShoTSo(long[] count, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(count, "$this$count");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(count);
        int i = 0;
        for (int i2 = 0; i2 < iM2101getSizeimpl; i2++) {
            if (predicate.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(count, i2))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: count-jgv0xPQ, reason: not valid java name */
    public static final int m2473countjgv0xPQ(int[] count, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(count, "$this$count");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(count);
        int i = 0;
        for (int i2 = 0; i2 < iM2022getSizeimpl; i2++) {
            if (predicate.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(count, i2))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: count-xTcfx_M, reason: not valid java name */
    public static final int m2474countxTcfx_M(short[] count, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(count, "$this$count");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(count);
        int i = 0;
        for (int i2 = 0; i2 < iM2206getSizeimpl; i2++) {
            if (predicate.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(count, i2))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: drop-PpDY95g, reason: not valid java name */
    public static final List<UByte> m2475dropPpDY95g(byte[] drop, int i) {
        Intrinsics.checkNotNullParameter(drop, "$this$drop");
        if (i >= 0) {
            return m3003takeLastPpDY95g(drop, RangesKt___RangesKt.coerceAtLeast(UByteArray.m1943getSizeimpl(drop) - i, 0));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested element count ");
        sb.append(i);
        sb.append(" is less than zero.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* renamed from: drop-nggk6HY, reason: not valid java name */
    public static final List<UShort> m2476dropnggk6HY(short[] drop, int i) {
        Intrinsics.checkNotNullParameter(drop, "$this$drop");
        if (i >= 0) {
            return m3004takeLastnggk6HY(drop, RangesKt___RangesKt.coerceAtLeast(UShortArray.m2206getSizeimpl(drop) - i, 0));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested element count ");
        sb.append(i);
        sb.append(" is less than zero.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* renamed from: drop-qFRl0hI, reason: not valid java name */
    public static final List<UInt> m2477dropqFRl0hI(int[] drop, int i) {
        Intrinsics.checkNotNullParameter(drop, "$this$drop");
        if (i >= 0) {
            return m3005takeLastqFRl0hI(drop, RangesKt___RangesKt.coerceAtLeast(UIntArray.m2022getSizeimpl(drop) - i, 0));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested element count ");
        sb.append(i);
        sb.append(" is less than zero.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* renamed from: drop-r7IrZao, reason: not valid java name */
    public static final List<ULong> m2478dropr7IrZao(long[] drop, int i) {
        Intrinsics.checkNotNullParameter(drop, "$this$drop");
        if (i >= 0) {
            return m3006takeLastr7IrZao(drop, RangesKt___RangesKt.coerceAtLeast(ULongArray.m2101getSizeimpl(drop) - i, 0));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested element count ");
        sb.append(i);
        sb.append(" is less than zero.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* renamed from: dropLast-PpDY95g, reason: not valid java name */
    public static final List<UByte> m2479dropLastPpDY95g(byte[] dropLast, int i) {
        Intrinsics.checkNotNullParameter(dropLast, "$this$dropLast");
        if (i >= 0) {
            return m2999takePpDY95g(dropLast, RangesKt___RangesKt.coerceAtLeast(UByteArray.m1943getSizeimpl(dropLast) - i, 0));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested element count ");
        sb.append(i);
        sb.append(" is less than zero.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* renamed from: dropLast-nggk6HY, reason: not valid java name */
    public static final List<UShort> m2480dropLastnggk6HY(short[] dropLast, int i) {
        Intrinsics.checkNotNullParameter(dropLast, "$this$dropLast");
        if (i >= 0) {
            return m3000takenggk6HY(dropLast, RangesKt___RangesKt.coerceAtLeast(UShortArray.m2206getSizeimpl(dropLast) - i, 0));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested element count ");
        sb.append(i);
        sb.append(" is less than zero.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* renamed from: dropLast-qFRl0hI, reason: not valid java name */
    public static final List<UInt> m2481dropLastqFRl0hI(int[] dropLast, int i) {
        Intrinsics.checkNotNullParameter(dropLast, "$this$dropLast");
        if (i >= 0) {
            return m3001takeqFRl0hI(dropLast, RangesKt___RangesKt.coerceAtLeast(UIntArray.m2022getSizeimpl(dropLast) - i, 0));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested element count ");
        sb.append(i);
        sb.append(" is less than zero.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* renamed from: dropLast-r7IrZao, reason: not valid java name */
    public static final List<ULong> m2482dropLastr7IrZao(long[] dropLast, int i) {
        Intrinsics.checkNotNullParameter(dropLast, "$this$dropLast");
        if (i >= 0) {
            return m3002taker7IrZao(dropLast, RangesKt___RangesKt.coerceAtLeast(ULongArray.m2101getSizeimpl(dropLast) - i, 0));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested element count ");
        sb.append(i);
        sb.append(" is less than zero.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* renamed from: dropLastWhile-JOV_ifY, reason: not valid java name */
    public static final List<UByte> m2483dropLastWhileJOV_ifY(byte[] dropLastWhile, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(dropLastWhile, "$this$dropLastWhile");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(dropLastWhile); -1 < lastIndex; lastIndex--) {
            if (!predicate.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(dropLastWhile, lastIndex))).booleanValue()) {
                return m2999takePpDY95g(dropLastWhile, lastIndex + 1);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* renamed from: dropLastWhile-MShoTSo, reason: not valid java name */
    public static final List<ULong> m2484dropLastWhileMShoTSo(long[] dropLastWhile, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(dropLastWhile, "$this$dropLastWhile");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(dropLastWhile); -1 < lastIndex; lastIndex--) {
            if (!predicate.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(dropLastWhile, lastIndex))).booleanValue()) {
                return m3002taker7IrZao(dropLastWhile, lastIndex + 1);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* renamed from: dropLastWhile-jgv0xPQ, reason: not valid java name */
    public static final List<UInt> m2485dropLastWhilejgv0xPQ(int[] dropLastWhile, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(dropLastWhile, "$this$dropLastWhile");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(dropLastWhile); -1 < lastIndex; lastIndex--) {
            if (!predicate.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(dropLastWhile, lastIndex))).booleanValue()) {
                return m3001takeqFRl0hI(dropLastWhile, lastIndex + 1);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* renamed from: dropLastWhile-xTcfx_M, reason: not valid java name */
    public static final List<UShort> m2486dropLastWhilexTcfx_M(short[] dropLastWhile, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(dropLastWhile, "$this$dropLastWhile");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(dropLastWhile); -1 < lastIndex; lastIndex--) {
            if (!predicate.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(dropLastWhile, lastIndex))).booleanValue()) {
                return m3000takenggk6HY(dropLastWhile, lastIndex + 1);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* renamed from: filter-JOV_ifY, reason: not valid java name */
    public static final List<UByte> m2507filterJOV_ifY(byte[] filter, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(filter);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(filter, i);
            if (predicate.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)).booleanValue()) {
                arrayList.add(UByte.m1878boximpl(bM1942getw2LRezQ));
            }
        }
        return arrayList;
    }

    /* renamed from: filter-MShoTSo, reason: not valid java name */
    public static final List<ULong> m2508filterMShoTSo(long[] filter, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(filter);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(filter, i);
            if (predicate.invoke(ULong.m2034boximpl(jM2100getsVKNKU)).booleanValue()) {
                arrayList.add(ULong.m2034boximpl(jM2100getsVKNKU));
            }
        }
        return arrayList;
    }

    /* renamed from: filter-jgv0xPQ, reason: not valid java name */
    public static final List<UInt> m2509filterjgv0xPQ(int[] filter, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(filter);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(filter, i);
            if (predicate.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)).booleanValue()) {
                arrayList.add(UInt.m1955boximpl(iM2021getpVg5ArA));
            }
        }
        return arrayList;
    }

    /* renamed from: filter-xTcfx_M, reason: not valid java name */
    public static final List<UShort> m2510filterxTcfx_M(short[] filter, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(filter);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(filter, i);
            if (predicate.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)).booleanValue()) {
                arrayList.add(UShort.m2141boximpl(sM2205getMh2AYeg));
            }
        }
        return arrayList;
    }

    /* renamed from: filterIndexed-ELGow60, reason: not valid java name */
    public static final List<UByte> m2511filterIndexedELGow60(byte[] filterIndexed, Function2<? super Integer, ? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterIndexed, "$this$filterIndexed");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(filterIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM1943getSizeimpl) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(filterIndexed, i);
            int i3 = i2 + 1;
            if (predicate.invoke(Integer.valueOf(i2), UByte.m1878boximpl(bM1942getw2LRezQ)).booleanValue()) {
                arrayList.add(UByte.m1878boximpl(bM1942getw2LRezQ));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    /* renamed from: filterIndexed-WyvcNBI, reason: not valid java name */
    public static final List<UInt> m2512filterIndexedWyvcNBI(int[] filterIndexed, Function2<? super Integer, ? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterIndexed, "$this$filterIndexed");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(filterIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2022getSizeimpl) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(filterIndexed, i);
            int i3 = i2 + 1;
            if (predicate.invoke(Integer.valueOf(i2), UInt.m1955boximpl(iM2021getpVg5ArA)).booleanValue()) {
                arrayList.add(UInt.m1955boximpl(iM2021getpVg5ArA));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    /* renamed from: filterIndexed-s8dVfGU, reason: not valid java name */
    public static final List<ULong> m2513filterIndexeds8dVfGU(long[] filterIndexed, Function2<? super Integer, ? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterIndexed, "$this$filterIndexed");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(filterIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2101getSizeimpl) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(filterIndexed, i);
            int i3 = i2 + 1;
            if (predicate.invoke(Integer.valueOf(i2), ULong.m2034boximpl(jM2100getsVKNKU)).booleanValue()) {
                arrayList.add(ULong.m2034boximpl(jM2100getsVKNKU));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    /* renamed from: filterIndexed-xzaTVY8, reason: not valid java name */
    public static final List<UShort> m2514filterIndexedxzaTVY8(short[] filterIndexed, Function2<? super Integer, ? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterIndexed, "$this$filterIndexed");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(filterIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2206getSizeimpl) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(filterIndexed, i);
            int i3 = i2 + 1;
            if (predicate.invoke(Integer.valueOf(i2), UShort.m2141boximpl(sM2205getMh2AYeg)).booleanValue()) {
                arrayList.add(UShort.m2141boximpl(sM2205getMh2AYeg));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    /* renamed from: filterNot-JOV_ifY, reason: not valid java name */
    public static final List<UByte> m2519filterNotJOV_ifY(byte[] filterNot, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterNot, "$this$filterNot");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(filterNot);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(filterNot, i);
            if (!predicate.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)).booleanValue()) {
                arrayList.add(UByte.m1878boximpl(bM1942getw2LRezQ));
            }
        }
        return arrayList;
    }

    /* renamed from: filterNot-MShoTSo, reason: not valid java name */
    public static final List<ULong> m2520filterNotMShoTSo(long[] filterNot, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterNot, "$this$filterNot");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(filterNot);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(filterNot, i);
            if (!predicate.invoke(ULong.m2034boximpl(jM2100getsVKNKU)).booleanValue()) {
                arrayList.add(ULong.m2034boximpl(jM2100getsVKNKU));
            }
        }
        return arrayList;
    }

    /* renamed from: filterNot-jgv0xPQ, reason: not valid java name */
    public static final List<UInt> m2521filterNotjgv0xPQ(int[] filterNot, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterNot, "$this$filterNot");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(filterNot);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(filterNot, i);
            if (!predicate.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)).booleanValue()) {
                arrayList.add(UInt.m1955boximpl(iM2021getpVg5ArA));
            }
        }
        return arrayList;
    }

    /* renamed from: filterNot-xTcfx_M, reason: not valid java name */
    public static final List<UShort> m2522filterNotxTcfx_M(short[] filterNot, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterNot, "$this$filterNot");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(filterNot);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(filterNot, i);
            if (!predicate.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)).booleanValue()) {
                arrayList.add(UShort.m2141boximpl(sM2205getMh2AYeg));
            }
        }
        return arrayList;
    }

    /* renamed from: find-JOV_ifY, reason: not valid java name */
    public static final UByte m2531findJOV_ifY(byte[] find, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(find, "$this$find");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(find);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(find, i);
            if (predicate.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)).booleanValue()) {
                return UByte.m1878boximpl(bM1942getw2LRezQ);
            }
        }
        return null;
    }

    /* renamed from: find-MShoTSo, reason: not valid java name */
    public static final ULong m2532findMShoTSo(long[] find, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(find, "$this$find");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(find);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(find, i);
            if (predicate.invoke(ULong.m2034boximpl(jM2100getsVKNKU)).booleanValue()) {
                return ULong.m2034boximpl(jM2100getsVKNKU);
            }
        }
        return null;
    }

    /* renamed from: find-jgv0xPQ, reason: not valid java name */
    public static final UInt m2533findjgv0xPQ(int[] find, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(find, "$this$find");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(find);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(find, i);
            if (predicate.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)).booleanValue()) {
                return UInt.m1955boximpl(iM2021getpVg5ArA);
            }
        }
        return null;
    }

    /* renamed from: find-xTcfx_M, reason: not valid java name */
    public static final UShort m2534findxTcfx_M(short[] find, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(find, "$this$find");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(find);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(find, i);
            if (predicate.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)).booleanValue()) {
                return UShort.m2141boximpl(sM2205getMh2AYeg);
            }
        }
        return null;
    }

    /* renamed from: findLast-JOV_ifY, reason: not valid java name */
    public static final UByte m2535findLastJOV_ifY(byte[] findLast, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(findLast, "$this$findLast");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(findLast) - 1;
        if (iM1943getSizeimpl < 0) {
            return null;
        }
        while (true) {
            int i = iM1943getSizeimpl - 1;
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(findLast, iM1943getSizeimpl);
            if (predicate.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)).booleanValue()) {
                return UByte.m1878boximpl(bM1942getw2LRezQ);
            }
            if (i >= 0) {
                iM1943getSizeimpl = i;
            } else {
                return null;
            }
        }
    }

    /* renamed from: findLast-MShoTSo, reason: not valid java name */
    public static final ULong m2536findLastMShoTSo(long[] findLast, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(findLast, "$this$findLast");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(findLast) - 1;
        if (iM2101getSizeimpl < 0) {
            return null;
        }
        while (true) {
            int i = iM2101getSizeimpl - 1;
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(findLast, iM2101getSizeimpl);
            if (predicate.invoke(ULong.m2034boximpl(jM2100getsVKNKU)).booleanValue()) {
                return ULong.m2034boximpl(jM2100getsVKNKU);
            }
            if (i >= 0) {
                iM2101getSizeimpl = i;
            } else {
                return null;
            }
        }
    }

    /* renamed from: findLast-jgv0xPQ, reason: not valid java name */
    public static final UInt m2537findLastjgv0xPQ(int[] findLast, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(findLast, "$this$findLast");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(findLast) - 1;
        if (iM2022getSizeimpl < 0) {
            return null;
        }
        while (true) {
            int i = iM2022getSizeimpl - 1;
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(findLast, iM2022getSizeimpl);
            if (predicate.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)).booleanValue()) {
                return UInt.m1955boximpl(iM2021getpVg5ArA);
            }
            if (i >= 0) {
                iM2022getSizeimpl = i;
            } else {
                return null;
            }
        }
    }

    /* renamed from: findLast-xTcfx_M, reason: not valid java name */
    public static final UShort m2538findLastxTcfx_M(short[] findLast, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(findLast, "$this$findLast");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(findLast) - 1;
        if (iM2206getSizeimpl < 0) {
            return null;
        }
        while (true) {
            int i = iM2206getSizeimpl - 1;
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(findLast, iM2206getSizeimpl);
            if (predicate.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)).booleanValue()) {
                return UShort.m2141boximpl(sM2205getMh2AYeg);
            }
            if (i >= 0) {
                iM2206getSizeimpl = i;
            } else {
                return null;
            }
        }
    }

    /* renamed from: first-JOV_ifY, reason: not valid java name */
    public static final byte m2541firstJOV_ifY(byte[] first, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(first, "$this$first");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(first);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(first, i);
            if (predicate.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)).booleanValue()) {
                return bM1942getw2LRezQ;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    /* renamed from: first-MShoTSo, reason: not valid java name */
    public static final long m2542firstMShoTSo(long[] first, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(first, "$this$first");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(first);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(first, i);
            if (predicate.invoke(ULong.m2034boximpl(jM2100getsVKNKU)).booleanValue()) {
                return jM2100getsVKNKU;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    /* renamed from: first-jgv0xPQ, reason: not valid java name */
    public static final int m2544firstjgv0xPQ(int[] first, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(first, "$this$first");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(first);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(first, i);
            if (predicate.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)).booleanValue()) {
                return iM2021getpVg5ArA;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    /* renamed from: first-xTcfx_M, reason: not valid java name */
    public static final short m2546firstxTcfx_M(short[] first, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(first, "$this$first");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(first);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(first, i);
            if (predicate.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)).booleanValue()) {
                return sM2205getMh2AYeg;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    /* renamed from: firstOrNull-JOV_ifY, reason: not valid java name */
    public static final UByte m2549firstOrNullJOV_ifY(byte[] firstOrNull, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(firstOrNull, "$this$firstOrNull");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(firstOrNull);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(firstOrNull, i);
            if (predicate.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)).booleanValue()) {
                return UByte.m1878boximpl(bM1942getw2LRezQ);
            }
        }
        return null;
    }

    /* renamed from: firstOrNull-MShoTSo, reason: not valid java name */
    public static final ULong m2550firstOrNullMShoTSo(long[] firstOrNull, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(firstOrNull, "$this$firstOrNull");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(firstOrNull);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(firstOrNull, i);
            if (predicate.invoke(ULong.m2034boximpl(jM2100getsVKNKU)).booleanValue()) {
                return ULong.m2034boximpl(jM2100getsVKNKU);
            }
        }
        return null;
    }

    /* renamed from: firstOrNull-jgv0xPQ, reason: not valid java name */
    public static final UInt m2552firstOrNulljgv0xPQ(int[] firstOrNull, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(firstOrNull, "$this$firstOrNull");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(firstOrNull);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(firstOrNull, i);
            if (predicate.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)).booleanValue()) {
                return UInt.m1955boximpl(iM2021getpVg5ArA);
            }
        }
        return null;
    }

    /* renamed from: firstOrNull-xTcfx_M, reason: not valid java name */
    public static final UShort m2554firstOrNullxTcfx_M(short[] firstOrNull, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(firstOrNull, "$this$firstOrNull");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(firstOrNull);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(firstOrNull, i);
            if (predicate.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)).booleanValue()) {
                return UShort.m2141boximpl(sM2205getMh2AYeg);
            }
        }
        return null;
    }

    /* renamed from: flatMap-JOV_ifY, reason: not valid java name */
    public static final <R> List<R> m2555flatMapJOV_ifY(byte[] flatMap, Function1<? super UByte, ? extends Iterable<? extends R>> transform) {
        Intrinsics.checkNotNullParameter(flatMap, "$this$flatMap");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(flatMap);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, transform.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(flatMap, i))));
        }
        return arrayList;
    }

    /* renamed from: flatMap-MShoTSo, reason: not valid java name */
    public static final <R> List<R> m2556flatMapMShoTSo(long[] flatMap, Function1<? super ULong, ? extends Iterable<? extends R>> transform) {
        Intrinsics.checkNotNullParameter(flatMap, "$this$flatMap");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(flatMap);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, transform.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(flatMap, i))));
        }
        return arrayList;
    }

    /* renamed from: flatMap-jgv0xPQ, reason: not valid java name */
    public static final <R> List<R> m2557flatMapjgv0xPQ(int[] flatMap, Function1<? super UInt, ? extends Iterable<? extends R>> transform) {
        Intrinsics.checkNotNullParameter(flatMap, "$this$flatMap");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(flatMap);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, transform.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(flatMap, i))));
        }
        return arrayList;
    }

    /* renamed from: flatMap-xTcfx_M, reason: not valid java name */
    public static final <R> List<R> m2558flatMapxTcfx_M(short[] flatMap, Function1<? super UShort, ? extends Iterable<? extends R>> transform) {
        Intrinsics.checkNotNullParameter(flatMap, "$this$flatMap");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(flatMap);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, transform.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(flatMap, i))));
        }
        return arrayList;
    }

    /* renamed from: flatMapIndexed-ELGow60, reason: not valid java name */
    public static final <R> List<R> m2559flatMapIndexedELGow60(byte[] flatMapIndexed, Function2<? super Integer, ? super UByte, ? extends Iterable<? extends R>> transform) {
        Intrinsics.checkNotNullParameter(flatMapIndexed, "$this$flatMapIndexed");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(flatMapIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM1943getSizeimpl) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, transform.invoke(Integer.valueOf(i2), UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(flatMapIndexed, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    /* renamed from: flatMapIndexed-WyvcNBI, reason: not valid java name */
    public static final <R> List<R> m2560flatMapIndexedWyvcNBI(int[] flatMapIndexed, Function2<? super Integer, ? super UInt, ? extends Iterable<? extends R>> transform) {
        Intrinsics.checkNotNullParameter(flatMapIndexed, "$this$flatMapIndexed");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(flatMapIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2022getSizeimpl) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, transform.invoke(Integer.valueOf(i2), UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(flatMapIndexed, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    /* renamed from: flatMapIndexed-s8dVfGU, reason: not valid java name */
    public static final <R> List<R> m2561flatMapIndexeds8dVfGU(long[] flatMapIndexed, Function2<? super Integer, ? super ULong, ? extends Iterable<? extends R>> transform) {
        Intrinsics.checkNotNullParameter(flatMapIndexed, "$this$flatMapIndexed");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(flatMapIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2101getSizeimpl) {
            int i3 = i2 + 1;
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, transform.invoke(Integer.valueOf(i2), ULong.m2034boximpl(ULongArray.m2100getsVKNKU(flatMapIndexed, i))));
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    /* renamed from: flatMapIndexed-xzaTVY8, reason: not valid java name */
    public static final <R> List<R> m2562flatMapIndexedxzaTVY8(short[] flatMapIndexed, Function2<? super Integer, ? super UShort, ? extends Iterable<? extends R>> transform) {
        Intrinsics.checkNotNullParameter(flatMapIndexed, "$this$flatMapIndexed");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(flatMapIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2206getSizeimpl) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, transform.invoke(Integer.valueOf(i2), UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(flatMapIndexed, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    /* renamed from: forEachIndexed-ELGow60, reason: not valid java name */
    public static final void m2591forEachIndexedELGow60(byte[] forEachIndexed, Function2<? super Integer, ? super UByte, Unit> action) {
        Intrinsics.checkNotNullParameter(forEachIndexed, "$this$forEachIndexed");
        Intrinsics.checkNotNullParameter(action, "action");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(forEachIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM1943getSizeimpl) {
            action.invoke(Integer.valueOf(i2), UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(forEachIndexed, i)));
            i++;
            i2++;
        }
    }

    /* renamed from: forEachIndexed-WyvcNBI, reason: not valid java name */
    public static final void m2592forEachIndexedWyvcNBI(int[] forEachIndexed, Function2<? super Integer, ? super UInt, Unit> action) {
        Intrinsics.checkNotNullParameter(forEachIndexed, "$this$forEachIndexed");
        Intrinsics.checkNotNullParameter(action, "action");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(forEachIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2022getSizeimpl) {
            action.invoke(Integer.valueOf(i2), UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(forEachIndexed, i)));
            i++;
            i2++;
        }
    }

    /* renamed from: forEachIndexed-s8dVfGU, reason: not valid java name */
    public static final void m2593forEachIndexeds8dVfGU(long[] forEachIndexed, Function2<? super Integer, ? super ULong, Unit> action) {
        Intrinsics.checkNotNullParameter(forEachIndexed, "$this$forEachIndexed");
        Intrinsics.checkNotNullParameter(action, "action");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(forEachIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2101getSizeimpl) {
            action.invoke(Integer.valueOf(i2), ULong.m2034boximpl(ULongArray.m2100getsVKNKU(forEachIndexed, i)));
            i++;
            i2++;
        }
    }

    /* renamed from: forEachIndexed-xzaTVY8, reason: not valid java name */
    public static final void m2594forEachIndexedxzaTVY8(short[] forEachIndexed, Function2<? super Integer, ? super UShort, Unit> action) {
        Intrinsics.checkNotNullParameter(forEachIndexed, "$this$forEachIndexed");
        Intrinsics.checkNotNullParameter(action, "action");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(forEachIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2206getSizeimpl) {
            action.invoke(Integer.valueOf(i2), UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(forEachIndexed, i)));
            i++;
            i2++;
        }
    }

    /* renamed from: groupBy-JOV_ifY, reason: not valid java name */
    public static final <K> Map<K, List<UByte>> m2621groupByJOV_ifY(byte[] groupBy, Function1<? super UByte, ? extends K> keySelector) {
        Intrinsics.checkNotNullParameter(groupBy, "$this$groupBy");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(groupBy);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(groupBy, i);
            K kInvoke = keySelector.invoke(UByte.m1878boximpl(bM1942getw2LRezQ));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(UByte.m1878boximpl(bM1942getw2LRezQ));
        }
        return linkedHashMap;
    }

    /* renamed from: groupBy-MShoTSo, reason: not valid java name */
    public static final <K> Map<K, List<ULong>> m2623groupByMShoTSo(long[] groupBy, Function1<? super ULong, ? extends K> keySelector) {
        Intrinsics.checkNotNullParameter(groupBy, "$this$groupBy");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(groupBy);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(groupBy, i);
            K kInvoke = keySelector.invoke(ULong.m2034boximpl(jM2100getsVKNKU));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(ULong.m2034boximpl(jM2100getsVKNKU));
        }
        return linkedHashMap;
    }

    /* renamed from: groupBy-jgv0xPQ, reason: not valid java name */
    public static final <K> Map<K, List<UInt>> m2625groupByjgv0xPQ(int[] groupBy, Function1<? super UInt, ? extends K> keySelector) {
        Intrinsics.checkNotNullParameter(groupBy, "$this$groupBy");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(groupBy);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(groupBy, i);
            K kInvoke = keySelector.invoke(UInt.m1955boximpl(iM2021getpVg5ArA));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(UInt.m1955boximpl(iM2021getpVg5ArA));
        }
        return linkedHashMap;
    }

    /* renamed from: groupBy-xTcfx_M, reason: not valid java name */
    public static final <K> Map<K, List<UShort>> m2626groupByxTcfx_M(short[] groupBy, Function1<? super UShort, ? extends K> keySelector) {
        Intrinsics.checkNotNullParameter(groupBy, "$this$groupBy");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(groupBy);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(groupBy, i);
            K kInvoke = keySelector.invoke(UShort.m2141boximpl(sM2205getMh2AYeg));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(UShort.m2141boximpl(sM2205getMh2AYeg));
        }
        return linkedHashMap;
    }

    /* renamed from: indexOfFirst-JOV_ifY, reason: not valid java name */
    public static final int m2639indexOfFirstJOV_ifY(byte[] indexOfFirst, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(indexOfFirst, "$this$indexOfFirst");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int length = indexOfFirst.length;
        for (int i = 0; i < length; i++) {
            byte b = indexOfFirst[i];
            UByte.m1884constructorimpl(b);
            if (predicate.invoke(UByte.m1878boximpl(b)).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: indexOfFirst-MShoTSo, reason: not valid java name */
    public static final int m2640indexOfFirstMShoTSo(long[] indexOfFirst, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(indexOfFirst, "$this$indexOfFirst");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int length = indexOfFirst.length;
        for (int i = 0; i < length; i++) {
            long j = indexOfFirst[i];
            ULong.m2040constructorimpl(j);
            if (predicate.invoke(ULong.m2034boximpl(j)).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: indexOfFirst-jgv0xPQ, reason: not valid java name */
    public static final int m2641indexOfFirstjgv0xPQ(int[] indexOfFirst, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(indexOfFirst, "$this$indexOfFirst");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int length = indexOfFirst.length;
        for (int i = 0; i < length; i++) {
            int i2 = indexOfFirst[i];
            UInt.m1961constructorimpl(i2);
            if (predicate.invoke(UInt.m1955boximpl(i2)).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: indexOfFirst-xTcfx_M, reason: not valid java name */
    public static final int m2642indexOfFirstxTcfx_M(short[] indexOfFirst, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(indexOfFirst, "$this$indexOfFirst");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int length = indexOfFirst.length;
        for (int i = 0; i < length; i++) {
            short s = indexOfFirst[i];
            UShort.m2147constructorimpl(s);
            if (predicate.invoke(UShort.m2141boximpl(s)).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: indexOfLast-JOV_ifY, reason: not valid java name */
    public static final int m2643indexOfLastJOV_ifY(byte[] indexOfLast, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(indexOfLast, "$this$indexOfLast");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int length = indexOfLast.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                byte b = indexOfLast[length];
                UByte.m1884constructorimpl(b);
                if (predicate.invoke(UByte.m1878boximpl(b)).booleanValue()) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    /* renamed from: indexOfLast-MShoTSo, reason: not valid java name */
    public static final int m2644indexOfLastMShoTSo(long[] indexOfLast, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(indexOfLast, "$this$indexOfLast");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int length = indexOfLast.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                long j = indexOfLast[length];
                ULong.m2040constructorimpl(j);
                if (predicate.invoke(ULong.m2034boximpl(j)).booleanValue()) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    /* renamed from: indexOfLast-jgv0xPQ, reason: not valid java name */
    public static final int m2645indexOfLastjgv0xPQ(int[] indexOfLast, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(indexOfLast, "$this$indexOfLast");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int length = indexOfLast.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                int i2 = indexOfLast[length];
                UInt.m1961constructorimpl(i2);
                if (predicate.invoke(UInt.m1955boximpl(i2)).booleanValue()) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    /* renamed from: indexOfLast-xTcfx_M, reason: not valid java name */
    public static final int m2646indexOfLastxTcfx_M(short[] indexOfLast, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(indexOfLast, "$this$indexOfLast");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int length = indexOfLast.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                short s = indexOfLast[length];
                UShort.m2147constructorimpl(s);
                if (predicate.invoke(UShort.m2141boximpl(s)).booleanValue()) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    /* renamed from: last-JOV_ifY, reason: not valid java name */
    public static final byte m2649lastJOV_ifY(byte[] last, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(last, "$this$last");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(last) - 1;
        if (iM1943getSizeimpl >= 0) {
            while (true) {
                int i = iM1943getSizeimpl - 1;
                byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(last, iM1943getSizeimpl);
                if (predicate.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)).booleanValue()) {
                    return bM1942getw2LRezQ;
                }
                if (i < 0) {
                    break;
                }
                iM1943getSizeimpl = i;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    /* renamed from: last-MShoTSo, reason: not valid java name */
    public static final long m2650lastMShoTSo(long[] last, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(last, "$this$last");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(last) - 1;
        if (iM2101getSizeimpl >= 0) {
            while (true) {
                int i = iM2101getSizeimpl - 1;
                long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(last, iM2101getSizeimpl);
                if (predicate.invoke(ULong.m2034boximpl(jM2100getsVKNKU)).booleanValue()) {
                    return jM2100getsVKNKU;
                }
                if (i < 0) {
                    break;
                }
                iM2101getSizeimpl = i;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    /* renamed from: last-jgv0xPQ, reason: not valid java name */
    public static final int m2652lastjgv0xPQ(int[] last, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(last, "$this$last");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(last) - 1;
        if (iM2022getSizeimpl >= 0) {
            while (true) {
                int i = iM2022getSizeimpl - 1;
                int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(last, iM2022getSizeimpl);
                if (predicate.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)).booleanValue()) {
                    return iM2021getpVg5ArA;
                }
                if (i < 0) {
                    break;
                }
                iM2022getSizeimpl = i;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    /* renamed from: last-xTcfx_M, reason: not valid java name */
    public static final short m2654lastxTcfx_M(short[] last, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(last, "$this$last");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(last) - 1;
        if (iM2206getSizeimpl >= 0) {
            while (true) {
                int i = iM2206getSizeimpl - 1;
                short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(last, iM2206getSizeimpl);
                if (predicate.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)).booleanValue()) {
                    return sM2205getMh2AYeg;
                }
                if (i < 0) {
                    break;
                }
                iM2206getSizeimpl = i;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    /* renamed from: lastOrNull-JOV_ifY, reason: not valid java name */
    public static final UByte m2661lastOrNullJOV_ifY(byte[] lastOrNull, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(lastOrNull, "$this$lastOrNull");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(lastOrNull) - 1;
        if (iM1943getSizeimpl < 0) {
            return null;
        }
        while (true) {
            int i = iM1943getSizeimpl - 1;
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(lastOrNull, iM1943getSizeimpl);
            if (predicate.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)).booleanValue()) {
                return UByte.m1878boximpl(bM1942getw2LRezQ);
            }
            if (i >= 0) {
                iM1943getSizeimpl = i;
            } else {
                return null;
            }
        }
    }

    /* renamed from: lastOrNull-MShoTSo, reason: not valid java name */
    public static final ULong m2662lastOrNullMShoTSo(long[] lastOrNull, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(lastOrNull, "$this$lastOrNull");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(lastOrNull) - 1;
        if (iM2101getSizeimpl < 0) {
            return null;
        }
        while (true) {
            int i = iM2101getSizeimpl - 1;
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(lastOrNull, iM2101getSizeimpl);
            if (predicate.invoke(ULong.m2034boximpl(jM2100getsVKNKU)).booleanValue()) {
                return ULong.m2034boximpl(jM2100getsVKNKU);
            }
            if (i >= 0) {
                iM2101getSizeimpl = i;
            } else {
                return null;
            }
        }
    }

    /* renamed from: lastOrNull-jgv0xPQ, reason: not valid java name */
    public static final UInt m2664lastOrNulljgv0xPQ(int[] lastOrNull, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(lastOrNull, "$this$lastOrNull");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(lastOrNull) - 1;
        if (iM2022getSizeimpl < 0) {
            return null;
        }
        while (true) {
            int i = iM2022getSizeimpl - 1;
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(lastOrNull, iM2022getSizeimpl);
            if (predicate.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)).booleanValue()) {
                return UInt.m1955boximpl(iM2021getpVg5ArA);
            }
            if (i >= 0) {
                iM2022getSizeimpl = i;
            } else {
                return null;
            }
        }
    }

    /* renamed from: lastOrNull-xTcfx_M, reason: not valid java name */
    public static final UShort m2666lastOrNullxTcfx_M(short[] lastOrNull, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(lastOrNull, "$this$lastOrNull");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(lastOrNull) - 1;
        if (iM2206getSizeimpl < 0) {
            return null;
        }
        while (true) {
            int i = iM2206getSizeimpl - 1;
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(lastOrNull, iM2206getSizeimpl);
            if (predicate.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)).booleanValue()) {
                return UShort.m2141boximpl(sM2205getMh2AYeg);
            }
            if (i >= 0) {
                iM2206getSizeimpl = i;
            } else {
                return null;
            }
        }
    }

    /* renamed from: map-JOV_ifY, reason: not valid java name */
    public static final <R> List<R> m2667mapJOV_ifY(byte[] map, Function1<? super UByte, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList(UByteArray.m1943getSizeimpl(map));
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(map);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            arrayList.add(transform.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(map, i))));
        }
        return arrayList;
    }

    /* renamed from: map-MShoTSo, reason: not valid java name */
    public static final <R> List<R> m2668mapMShoTSo(long[] map, Function1<? super ULong, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList(ULongArray.m2101getSizeimpl(map));
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(map);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            arrayList.add(transform.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(map, i))));
        }
        return arrayList;
    }

    /* renamed from: map-jgv0xPQ, reason: not valid java name */
    public static final <R> List<R> m2669mapjgv0xPQ(int[] map, Function1<? super UInt, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList(UIntArray.m2022getSizeimpl(map));
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(map);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            arrayList.add(transform.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(map, i))));
        }
        return arrayList;
    }

    /* renamed from: map-xTcfx_M, reason: not valid java name */
    public static final <R> List<R> m2670mapxTcfx_M(short[] map, Function1<? super UShort, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList(UShortArray.m2206getSizeimpl(map));
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(map);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            arrayList.add(transform.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(map, i))));
        }
        return arrayList;
    }

    /* renamed from: mapIndexed-ELGow60, reason: not valid java name */
    public static final <R> List<R> m2671mapIndexedELGow60(byte[] mapIndexed, Function2<? super Integer, ? super UByte, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(mapIndexed, "$this$mapIndexed");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList(UByteArray.m1943getSizeimpl(mapIndexed));
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(mapIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM1943getSizeimpl) {
            arrayList.add(transform.invoke(Integer.valueOf(i2), UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(mapIndexed, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    /* renamed from: mapIndexed-WyvcNBI, reason: not valid java name */
    public static final <R> List<R> m2672mapIndexedWyvcNBI(int[] mapIndexed, Function2<? super Integer, ? super UInt, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(mapIndexed, "$this$mapIndexed");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList(UIntArray.m2022getSizeimpl(mapIndexed));
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(mapIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2022getSizeimpl) {
            arrayList.add(transform.invoke(Integer.valueOf(i2), UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(mapIndexed, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    /* renamed from: mapIndexed-s8dVfGU, reason: not valid java name */
    public static final <R> List<R> m2673mapIndexeds8dVfGU(long[] mapIndexed, Function2<? super Integer, ? super ULong, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(mapIndexed, "$this$mapIndexed");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList(ULongArray.m2101getSizeimpl(mapIndexed));
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(mapIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2101getSizeimpl) {
            arrayList.add(transform.invoke(Integer.valueOf(i2), ULong.m2034boximpl(ULongArray.m2100getsVKNKU(mapIndexed, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    /* renamed from: mapIndexed-xzaTVY8, reason: not valid java name */
    public static final <R> List<R> m2674mapIndexedxzaTVY8(short[] mapIndexed, Function2<? super Integer, ? super UShort, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(mapIndexed, "$this$mapIndexed");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList(UShortArray.m2206getSizeimpl(mapIndexed));
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(mapIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2206getSizeimpl) {
            arrayList.add(transform.invoke(Integer.valueOf(i2), UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(mapIndexed, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    /* renamed from: maxWithOrNull-XMRcp5o, reason: not valid java name */
    public static final UByte m2731maxWithOrNullXMRcp5o(byte[] maxWithOrNull, Comparator<? super UByte> comparator) {
        Intrinsics.checkNotNullParameter(maxWithOrNull, "$this$maxWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (UByteArray.m1945isEmptyimpl(maxWithOrNull)) {
            return null;
        }
        byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(maxWithOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxWithOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte bM1942getw2LRezQ2 = UByteArray.m1942getw2LRezQ(maxWithOrNull, i);
                if (comparator.compare(UByte.m1878boximpl(bM1942getw2LRezQ), UByte.m1878boximpl(bM1942getw2LRezQ2)) < 0) {
                    bM1942getw2LRezQ = bM1942getw2LRezQ2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UByte.m1878boximpl(bM1942getw2LRezQ);
    }

    /* renamed from: maxWithOrNull-YmdZ_VM, reason: not valid java name */
    public static final UInt m2732maxWithOrNullYmdZ_VM(int[] maxWithOrNull, Comparator<? super UInt> comparator) {
        Intrinsics.checkNotNullParameter(maxWithOrNull, "$this$maxWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (UIntArray.m2024isEmptyimpl(maxWithOrNull)) {
            return null;
        }
        int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(maxWithOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxWithOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM2021getpVg5ArA2 = UIntArray.m2021getpVg5ArA(maxWithOrNull, i);
                if (comparator.compare(UInt.m1955boximpl(iM2021getpVg5ArA), UInt.m1955boximpl(iM2021getpVg5ArA2)) < 0) {
                    iM2021getpVg5ArA = iM2021getpVg5ArA2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UInt.m1955boximpl(iM2021getpVg5ArA);
    }

    /* renamed from: maxWithOrNull-eOHTfZs, reason: not valid java name */
    public static final UShort m2733maxWithOrNulleOHTfZs(short[] maxWithOrNull, Comparator<? super UShort> comparator) {
        Intrinsics.checkNotNullParameter(maxWithOrNull, "$this$maxWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (UShortArray.m2208isEmptyimpl(maxWithOrNull)) {
            return null;
        }
        short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(maxWithOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxWithOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short sM2205getMh2AYeg2 = UShortArray.m2205getMh2AYeg(maxWithOrNull, i);
                if (comparator.compare(UShort.m2141boximpl(sM2205getMh2AYeg), UShort.m2141boximpl(sM2205getMh2AYeg2)) < 0) {
                    sM2205getMh2AYeg = sM2205getMh2AYeg2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UShort.m2141boximpl(sM2205getMh2AYeg);
    }

    /* renamed from: maxWithOrNull-zrEWJaI, reason: not valid java name */
    public static final ULong m2734maxWithOrNullzrEWJaI(long[] maxWithOrNull, Comparator<? super ULong> comparator) {
        Intrinsics.checkNotNullParameter(maxWithOrNull, "$this$maxWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (ULongArray.m2103isEmptyimpl(maxWithOrNull)) {
            return null;
        }
        long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(maxWithOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxWithOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long jM2100getsVKNKU2 = ULongArray.m2100getsVKNKU(maxWithOrNull, i);
                if (comparator.compare(ULong.m2034boximpl(jM2100getsVKNKU), ULong.m2034boximpl(jM2100getsVKNKU2)) < 0) {
                    jM2100getsVKNKU = jM2100getsVKNKU2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return ULong.m2034boximpl(jM2100getsVKNKU);
    }

    /* renamed from: maxWithOrThrow-U, reason: not valid java name */
    public static final byte m2735maxWithOrThrowU(byte[] maxWith, Comparator<? super UByte> comparator) {
        Intrinsics.checkNotNullParameter(maxWith, "$this$maxWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (!UByteArray.m1945isEmptyimpl(maxWith)) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(maxWith, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxWith);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM1942getw2LRezQ2 = UByteArray.m1942getw2LRezQ(maxWith, i);
                    if (comparator.compare(UByte.m1878boximpl(bM1942getw2LRezQ), UByte.m1878boximpl(bM1942getw2LRezQ2)) < 0) {
                        bM1942getw2LRezQ = bM1942getw2LRezQ2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return bM1942getw2LRezQ;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minWithOrNull-XMRcp5o, reason: not valid java name */
    public static final UByte m2787minWithOrNullXMRcp5o(byte[] minWithOrNull, Comparator<? super UByte> comparator) {
        Intrinsics.checkNotNullParameter(minWithOrNull, "$this$minWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (UByteArray.m1945isEmptyimpl(minWithOrNull)) {
            return null;
        }
        byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(minWithOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minWithOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte bM1942getw2LRezQ2 = UByteArray.m1942getw2LRezQ(minWithOrNull, i);
                if (comparator.compare(UByte.m1878boximpl(bM1942getw2LRezQ), UByte.m1878boximpl(bM1942getw2LRezQ2)) > 0) {
                    bM1942getw2LRezQ = bM1942getw2LRezQ2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UByte.m1878boximpl(bM1942getw2LRezQ);
    }

    /* renamed from: minWithOrNull-YmdZ_VM, reason: not valid java name */
    public static final UInt m2788minWithOrNullYmdZ_VM(int[] minWithOrNull, Comparator<? super UInt> comparator) {
        Intrinsics.checkNotNullParameter(minWithOrNull, "$this$minWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (UIntArray.m2024isEmptyimpl(minWithOrNull)) {
            return null;
        }
        int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(minWithOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minWithOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM2021getpVg5ArA2 = UIntArray.m2021getpVg5ArA(minWithOrNull, i);
                if (comparator.compare(UInt.m1955boximpl(iM2021getpVg5ArA), UInt.m1955boximpl(iM2021getpVg5ArA2)) > 0) {
                    iM2021getpVg5ArA = iM2021getpVg5ArA2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UInt.m1955boximpl(iM2021getpVg5ArA);
    }

    /* renamed from: minWithOrNull-eOHTfZs, reason: not valid java name */
    public static final UShort m2789minWithOrNulleOHTfZs(short[] minWithOrNull, Comparator<? super UShort> comparator) {
        Intrinsics.checkNotNullParameter(minWithOrNull, "$this$minWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (UShortArray.m2208isEmptyimpl(minWithOrNull)) {
            return null;
        }
        short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(minWithOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minWithOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short sM2205getMh2AYeg2 = UShortArray.m2205getMh2AYeg(minWithOrNull, i);
                if (comparator.compare(UShort.m2141boximpl(sM2205getMh2AYeg), UShort.m2141boximpl(sM2205getMh2AYeg2)) > 0) {
                    sM2205getMh2AYeg = sM2205getMh2AYeg2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UShort.m2141boximpl(sM2205getMh2AYeg);
    }

    /* renamed from: minWithOrNull-zrEWJaI, reason: not valid java name */
    public static final ULong m2790minWithOrNullzrEWJaI(long[] minWithOrNull, Comparator<? super ULong> comparator) {
        Intrinsics.checkNotNullParameter(minWithOrNull, "$this$minWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (ULongArray.m2103isEmptyimpl(minWithOrNull)) {
            return null;
        }
        long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(minWithOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minWithOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long jM2100getsVKNKU2 = ULongArray.m2100getsVKNKU(minWithOrNull, i);
                if (comparator.compare(ULong.m2034boximpl(jM2100getsVKNKU), ULong.m2034boximpl(jM2100getsVKNKU2)) > 0) {
                    jM2100getsVKNKU = jM2100getsVKNKU2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return ULong.m2034boximpl(jM2100getsVKNKU);
    }

    /* renamed from: minWithOrThrow-U, reason: not valid java name */
    public static final byte m2791minWithOrThrowU(byte[] minWith, Comparator<? super UByte> comparator) {
        Intrinsics.checkNotNullParameter(minWith, "$this$minWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (!UByteArray.m1945isEmptyimpl(minWith)) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(minWith, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minWith);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM1942getw2LRezQ2 = UByteArray.m1942getw2LRezQ(minWith, i);
                    if (comparator.compare(UByte.m1878boximpl(bM1942getw2LRezQ), UByte.m1878boximpl(bM1942getw2LRezQ2)) > 0) {
                        bM1942getw2LRezQ = bM1942getw2LRezQ2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return bM1942getw2LRezQ;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: none-JOV_ifY, reason: not valid java name */
    public static final boolean m2797noneJOV_ifY(byte[] none, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(none, "$this$none");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(none);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            if (predicate.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(none, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: none-MShoTSo, reason: not valid java name */
    public static final boolean m2798noneMShoTSo(long[] none, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(none, "$this$none");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(none);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            if (predicate.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(none, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: none-jgv0xPQ, reason: not valid java name */
    public static final boolean m2800nonejgv0xPQ(int[] none, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(none, "$this$none");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(none);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            if (predicate.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(none, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: none-xTcfx_M, reason: not valid java name */
    public static final boolean m2802nonexTcfx_M(short[] none, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(none, "$this$none");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(none);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            if (predicate.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(none, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: onEachIndexed-ELGow60, reason: not valid java name */
    public static final byte[] m2807onEachIndexedELGow60(byte[] onEachIndexed, Function2<? super Integer, ? super UByte, Unit> action) {
        Intrinsics.checkNotNullParameter(onEachIndexed, "$this$onEachIndexed");
        Intrinsics.checkNotNullParameter(action, "action");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(onEachIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM1943getSizeimpl) {
            action.invoke(Integer.valueOf(i2), UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(onEachIndexed, i)));
            i++;
            i2++;
        }
        return onEachIndexed;
    }

    /* renamed from: onEachIndexed-WyvcNBI, reason: not valid java name */
    public static final int[] m2808onEachIndexedWyvcNBI(int[] onEachIndexed, Function2<? super Integer, ? super UInt, Unit> action) {
        Intrinsics.checkNotNullParameter(onEachIndexed, "$this$onEachIndexed");
        Intrinsics.checkNotNullParameter(action, "action");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(onEachIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2022getSizeimpl) {
            action.invoke(Integer.valueOf(i2), UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(onEachIndexed, i)));
            i++;
            i2++;
        }
        return onEachIndexed;
    }

    /* renamed from: onEachIndexed-s8dVfGU, reason: not valid java name */
    public static final long[] m2809onEachIndexeds8dVfGU(long[] onEachIndexed, Function2<? super Integer, ? super ULong, Unit> action) {
        Intrinsics.checkNotNullParameter(onEachIndexed, "$this$onEachIndexed");
        Intrinsics.checkNotNullParameter(action, "action");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(onEachIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2101getSizeimpl) {
            action.invoke(Integer.valueOf(i2), ULong.m2034boximpl(ULongArray.m2100getsVKNKU(onEachIndexed, i)));
            i++;
            i2++;
        }
        return onEachIndexed;
    }

    /* renamed from: onEachIndexed-xzaTVY8, reason: not valid java name */
    public static final short[] m2810onEachIndexedxzaTVY8(short[] onEachIndexed, Function2<? super Integer, ? super UShort, Unit> action) {
        Intrinsics.checkNotNullParameter(onEachIndexed, "$this$onEachIndexed");
        Intrinsics.checkNotNullParameter(action, "action");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(onEachIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2206getSizeimpl) {
            action.invoke(Integer.valueOf(i2), UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(onEachIndexed, i)));
            i++;
            i2++;
        }
        return onEachIndexed;
    }

    /* renamed from: plus-CFIt9YE, reason: not valid java name */
    public static final int[] m2812plusCFIt9YE(int[] plus, Collection<UInt> elements) {
        Intrinsics.checkNotNullParameter(plus, "$this$plus");
        Intrinsics.checkNotNullParameter(elements, "elements");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(plus);
        int[] iArrCopyOf = Arrays.copyOf(plus, UIntArray.m2022getSizeimpl(plus) + elements.size());
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        Iterator<UInt> it = elements.iterator();
        while (it.hasNext()) {
            iArrCopyOf[iM2022getSizeimpl] = it.next().m2013unboximpl();
            iM2022getSizeimpl++;
        }
        UIntArray.m2016constructorimpl(iArrCopyOf);
        return iArrCopyOf;
    }

    /* renamed from: plus-kzHmqpY, reason: not valid java name */
    public static final long[] m2817pluskzHmqpY(long[] plus, Collection<ULong> elements) {
        Intrinsics.checkNotNullParameter(plus, "$this$plus");
        Intrinsics.checkNotNullParameter(elements, "elements");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(plus);
        long[] jArrCopyOf = Arrays.copyOf(plus, ULongArray.m2101getSizeimpl(plus) + elements.size());
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        Iterator<ULong> it = elements.iterator();
        while (it.hasNext()) {
            jArrCopyOf[iM2101getSizeimpl] = it.next().m2092unboximpl();
            iM2101getSizeimpl++;
        }
        ULongArray.m2095constructorimpl(jArrCopyOf);
        return jArrCopyOf;
    }

    /* renamed from: plus-ojwP5H8, reason: not valid java name */
    public static final short[] m2819plusojwP5H8(short[] plus, Collection<UShort> elements) {
        Intrinsics.checkNotNullParameter(plus, "$this$plus");
        Intrinsics.checkNotNullParameter(elements, "elements");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(plus);
        short[] sArrCopyOf = Arrays.copyOf(plus, UShortArray.m2206getSizeimpl(plus) + elements.size());
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        Iterator<UShort> it = elements.iterator();
        while (it.hasNext()) {
            sArrCopyOf[iM2206getSizeimpl] = it.next().m2197unboximpl();
            iM2206getSizeimpl++;
        }
        UShortArray.m2200constructorimpl(sArrCopyOf);
        return sArrCopyOf;
    }

    /* renamed from: plus-xo_DsdI, reason: not valid java name */
    public static final byte[] m2822plusxo_DsdI(byte[] plus, Collection<UByte> elements) {
        Intrinsics.checkNotNullParameter(plus, "$this$plus");
        Intrinsics.checkNotNullParameter(elements, "elements");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(plus);
        byte[] bArrCopyOf = Arrays.copyOf(plus, UByteArray.m1943getSizeimpl(plus) + elements.size());
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        Iterator<UByte> it = elements.iterator();
        while (it.hasNext()) {
            bArrCopyOf[iM1943getSizeimpl] = it.next().m1934unboximpl();
            iM1943getSizeimpl++;
        }
        UByteArray.m1937constructorimpl(bArrCopyOf);
        return bArrCopyOf;
    }

    /* renamed from: random-2D5oskM, reason: not valid java name */
    public static final int m2824random2D5oskM(int[] random, Random random2) {
        Intrinsics.checkNotNullParameter(random, "$this$random");
        Intrinsics.checkNotNullParameter(random2, "random");
        if (!UIntArray.m2024isEmptyimpl(random)) {
            return UIntArray.m2021getpVg5ArA(random, random2.nextInt(UIntArray.m2022getSizeimpl(random)));
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* renamed from: random-JzugnMA, reason: not valid java name */
    public static final long m2826randomJzugnMA(long[] random, Random random2) {
        Intrinsics.checkNotNullParameter(random, "$this$random");
        Intrinsics.checkNotNullParameter(random2, "random");
        if (!ULongArray.m2103isEmptyimpl(random)) {
            return ULongArray.m2100getsVKNKU(random, random2.nextInt(ULongArray.m2101getSizeimpl(random)));
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* renamed from: random-oSF2wD8, reason: not valid java name */
    public static final byte m2828randomoSF2wD8(byte[] random, Random random2) {
        Intrinsics.checkNotNullParameter(random, "$this$random");
        Intrinsics.checkNotNullParameter(random2, "random");
        if (!UByteArray.m1945isEmptyimpl(random)) {
            return UByteArray.m1942getw2LRezQ(random, random2.nextInt(UByteArray.m1943getSizeimpl(random)));
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* renamed from: random-s5X_as8, reason: not valid java name */
    public static final short m2830randoms5X_as8(short[] random, Random random2) {
        Intrinsics.checkNotNullParameter(random, "$this$random");
        Intrinsics.checkNotNullParameter(random2, "random");
        if (!UShortArray.m2208isEmptyimpl(random)) {
            return UShortArray.m2205getMh2AYeg(random, random2.nextInt(UShortArray.m2206getSizeimpl(random)));
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* renamed from: randomOrNull-2D5oskM, reason: not valid java name */
    public static final UInt m2832randomOrNull2D5oskM(int[] randomOrNull, Random random) {
        Intrinsics.checkNotNullParameter(randomOrNull, "$this$randomOrNull");
        Intrinsics.checkNotNullParameter(random, "random");
        if (UIntArray.m2024isEmptyimpl(randomOrNull)) {
            return null;
        }
        return UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(randomOrNull, random.nextInt(UIntArray.m2022getSizeimpl(randomOrNull))));
    }

    /* renamed from: randomOrNull-JzugnMA, reason: not valid java name */
    public static final ULong m2834randomOrNullJzugnMA(long[] randomOrNull, Random random) {
        Intrinsics.checkNotNullParameter(randomOrNull, "$this$randomOrNull");
        Intrinsics.checkNotNullParameter(random, "random");
        if (ULongArray.m2103isEmptyimpl(randomOrNull)) {
            return null;
        }
        return ULong.m2034boximpl(ULongArray.m2100getsVKNKU(randomOrNull, random.nextInt(ULongArray.m2101getSizeimpl(randomOrNull))));
    }

    /* renamed from: randomOrNull-oSF2wD8, reason: not valid java name */
    public static final UByte m2836randomOrNulloSF2wD8(byte[] randomOrNull, Random random) {
        Intrinsics.checkNotNullParameter(randomOrNull, "$this$randomOrNull");
        Intrinsics.checkNotNullParameter(random, "random");
        if (UByteArray.m1945isEmptyimpl(randomOrNull)) {
            return null;
        }
        return UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(randomOrNull, random.nextInt(UByteArray.m1943getSizeimpl(randomOrNull))));
    }

    /* renamed from: randomOrNull-s5X_as8, reason: not valid java name */
    public static final UShort m2838randomOrNulls5X_as8(short[] randomOrNull, Random random) {
        Intrinsics.checkNotNullParameter(randomOrNull, "$this$randomOrNull");
        Intrinsics.checkNotNullParameter(random, "random");
        if (UShortArray.m2208isEmptyimpl(randomOrNull)) {
            return null;
        }
        return UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(randomOrNull, random.nextInt(UShortArray.m2206getSizeimpl(randomOrNull))));
    }

    /* renamed from: reduce-ELGow60, reason: not valid java name */
    public static final byte m2839reduceELGow60(byte[] reduce, Function2<? super UByte, ? super UByte, UByte> operation) {
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (!UByteArray.m1945isEmptyimpl(reduce)) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(reduce, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduce);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    bM1942getw2LRezQ = operation.invoke(UByte.m1878boximpl(bM1942getw2LRezQ), UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(reduce, i))).m1934unboximpl();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return bM1942getw2LRezQ;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    /* renamed from: reduce-WyvcNBI, reason: not valid java name */
    public static final int m2840reduceWyvcNBI(int[] reduce, Function2<? super UInt, ? super UInt, UInt> operation) {
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (!UIntArray.m2024isEmptyimpl(reduce)) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(reduce, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduce);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    iM2021getpVg5ArA = operation.invoke(UInt.m1955boximpl(iM2021getpVg5ArA), UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(reduce, i))).m2013unboximpl();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return iM2021getpVg5ArA;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    /* renamed from: reduce-s8dVfGU, reason: not valid java name */
    public static final long m2841reduces8dVfGU(long[] reduce, Function2<? super ULong, ? super ULong, ULong> operation) {
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (!ULongArray.m2103isEmptyimpl(reduce)) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(reduce, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduce);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    jM2100getsVKNKU = operation.invoke(ULong.m2034boximpl(jM2100getsVKNKU), ULong.m2034boximpl(ULongArray.m2100getsVKNKU(reduce, i))).m2092unboximpl();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return jM2100getsVKNKU;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    /* renamed from: reduce-xzaTVY8, reason: not valid java name */
    public static final short m2842reducexzaTVY8(short[] reduce, Function2<? super UShort, ? super UShort, UShort> operation) {
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (!UShortArray.m2208isEmptyimpl(reduce)) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(reduce, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduce);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    sM2205getMh2AYeg = operation.invoke(UShort.m2141boximpl(sM2205getMh2AYeg), UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(reduce, i))).m2197unboximpl();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return sM2205getMh2AYeg;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    /* renamed from: reduceOrNull-ELGow60, reason: not valid java name */
    public static final UByte m2851reduceOrNullELGow60(byte[] reduceOrNull, Function2<? super UByte, ? super UByte, UByte> operation) {
        Intrinsics.checkNotNullParameter(reduceOrNull, "$this$reduceOrNull");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UByteArray.m1945isEmptyimpl(reduceOrNull)) {
            return null;
        }
        byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(reduceOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                bM1942getw2LRezQ = operation.invoke(UByte.m1878boximpl(bM1942getw2LRezQ), UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(reduceOrNull, i))).m1934unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UByte.m1878boximpl(bM1942getw2LRezQ);
    }

    /* renamed from: reduceOrNull-WyvcNBI, reason: not valid java name */
    public static final UInt m2852reduceOrNullWyvcNBI(int[] reduceOrNull, Function2<? super UInt, ? super UInt, UInt> operation) {
        Intrinsics.checkNotNullParameter(reduceOrNull, "$this$reduceOrNull");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UIntArray.m2024isEmptyimpl(reduceOrNull)) {
            return null;
        }
        int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(reduceOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                iM2021getpVg5ArA = operation.invoke(UInt.m1955boximpl(iM2021getpVg5ArA), UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(reduceOrNull, i))).m2013unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UInt.m1955boximpl(iM2021getpVg5ArA);
    }

    /* renamed from: reduceOrNull-s8dVfGU, reason: not valid java name */
    public static final ULong m2853reduceOrNulls8dVfGU(long[] reduceOrNull, Function2<? super ULong, ? super ULong, ULong> operation) {
        Intrinsics.checkNotNullParameter(reduceOrNull, "$this$reduceOrNull");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (ULongArray.m2103isEmptyimpl(reduceOrNull)) {
            return null;
        }
        long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(reduceOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                jM2100getsVKNKU = operation.invoke(ULong.m2034boximpl(jM2100getsVKNKU), ULong.m2034boximpl(ULongArray.m2100getsVKNKU(reduceOrNull, i))).m2092unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return ULong.m2034boximpl(jM2100getsVKNKU);
    }

    /* renamed from: reduceOrNull-xzaTVY8, reason: not valid java name */
    public static final UShort m2854reduceOrNullxzaTVY8(short[] reduceOrNull, Function2<? super UShort, ? super UShort, UShort> operation) {
        Intrinsics.checkNotNullParameter(reduceOrNull, "$this$reduceOrNull");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UShortArray.m2208isEmptyimpl(reduceOrNull)) {
            return null;
        }
        short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(reduceOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                sM2205getMh2AYeg = operation.invoke(UShort.m2141boximpl(sM2205getMh2AYeg), UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(reduceOrNull, i))).m2197unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UShort.m2141boximpl(sM2205getMh2AYeg);
    }

    /* renamed from: reduceRight-ELGow60, reason: not valid java name */
    public static final byte m2855reduceRightELGow60(byte[] reduceRight, Function2<? super UByte, ? super UByte, UByte> operation) {
        Intrinsics.checkNotNullParameter(reduceRight, "$this$reduceRight");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceRight);
        if (lastIndex >= 0) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(reduceRight, lastIndex);
            for (int i = lastIndex - 1; i >= 0; i--) {
                bM1942getw2LRezQ = operation.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(reduceRight, i)), UByte.m1878boximpl(bM1942getw2LRezQ)).m1934unboximpl();
            }
            return bM1942getw2LRezQ;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    /* renamed from: reduceRight-WyvcNBI, reason: not valid java name */
    public static final int m2856reduceRightWyvcNBI(int[] reduceRight, Function2<? super UInt, ? super UInt, UInt> operation) {
        Intrinsics.checkNotNullParameter(reduceRight, "$this$reduceRight");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceRight);
        if (lastIndex >= 0) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(reduceRight, lastIndex);
            for (int i = lastIndex - 1; i >= 0; i--) {
                iM2021getpVg5ArA = operation.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(reduceRight, i)), UInt.m1955boximpl(iM2021getpVg5ArA)).m2013unboximpl();
            }
            return iM2021getpVg5ArA;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    /* renamed from: reduceRight-s8dVfGU, reason: not valid java name */
    public static final long m2857reduceRights8dVfGU(long[] reduceRight, Function2<? super ULong, ? super ULong, ULong> operation) {
        Intrinsics.checkNotNullParameter(reduceRight, "$this$reduceRight");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceRight);
        if (lastIndex >= 0) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(reduceRight, lastIndex);
            for (int i = lastIndex - 1; i >= 0; i--) {
                jM2100getsVKNKU = operation.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(reduceRight, i)), ULong.m2034boximpl(jM2100getsVKNKU)).m2092unboximpl();
            }
            return jM2100getsVKNKU;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    /* renamed from: reduceRight-xzaTVY8, reason: not valid java name */
    public static final short m2858reduceRightxzaTVY8(short[] reduceRight, Function2<? super UShort, ? super UShort, UShort> operation) {
        Intrinsics.checkNotNullParameter(reduceRight, "$this$reduceRight");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceRight);
        if (lastIndex >= 0) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(reduceRight, lastIndex);
            for (int i = lastIndex - 1; i >= 0; i--) {
                sM2205getMh2AYeg = operation.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(reduceRight, i)), UShort.m2141boximpl(sM2205getMh2AYeg)).m2197unboximpl();
            }
            return sM2205getMh2AYeg;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    /* renamed from: reduceRightIndexed-D40WMg8, reason: not valid java name */
    public static final int m2859reduceRightIndexedD40WMg8(int[] reduceRightIndexed, Function3<? super Integer, ? super UInt, ? super UInt, UInt> operation) {
        Intrinsics.checkNotNullParameter(reduceRightIndexed, "$this$reduceRightIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceRightIndexed);
        if (lastIndex >= 0) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(reduceRightIndexed, lastIndex);
            for (int i = lastIndex - 1; i >= 0; i--) {
                iM2021getpVg5ArA = operation.invoke(Integer.valueOf(i), UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(reduceRightIndexed, i)), UInt.m1955boximpl(iM2021getpVg5ArA)).m2013unboximpl();
            }
            return iM2021getpVg5ArA;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    /* renamed from: reduceRightIndexed-EOyYB1Y, reason: not valid java name */
    public static final byte m2860reduceRightIndexedEOyYB1Y(byte[] reduceRightIndexed, Function3<? super Integer, ? super UByte, ? super UByte, UByte> operation) {
        Intrinsics.checkNotNullParameter(reduceRightIndexed, "$this$reduceRightIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceRightIndexed);
        if (lastIndex >= 0) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(reduceRightIndexed, lastIndex);
            for (int i = lastIndex - 1; i >= 0; i--) {
                bM1942getw2LRezQ = operation.invoke(Integer.valueOf(i), UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(reduceRightIndexed, i)), UByte.m1878boximpl(bM1942getw2LRezQ)).m1934unboximpl();
            }
            return bM1942getw2LRezQ;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    /* renamed from: reduceRightIndexed-aLgx1Fo, reason: not valid java name */
    public static final short m2861reduceRightIndexedaLgx1Fo(short[] reduceRightIndexed, Function3<? super Integer, ? super UShort, ? super UShort, UShort> operation) {
        Intrinsics.checkNotNullParameter(reduceRightIndexed, "$this$reduceRightIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceRightIndexed);
        if (lastIndex >= 0) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(reduceRightIndexed, lastIndex);
            for (int i = lastIndex - 1; i >= 0; i--) {
                sM2205getMh2AYeg = operation.invoke(Integer.valueOf(i), UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(reduceRightIndexed, i)), UShort.m2141boximpl(sM2205getMh2AYeg)).m2197unboximpl();
            }
            return sM2205getMh2AYeg;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    /* renamed from: reduceRightIndexed-z1zDJgo, reason: not valid java name */
    public static final long m2862reduceRightIndexedz1zDJgo(long[] reduceRightIndexed, Function3<? super Integer, ? super ULong, ? super ULong, ULong> operation) {
        Intrinsics.checkNotNullParameter(reduceRightIndexed, "$this$reduceRightIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceRightIndexed);
        if (lastIndex >= 0) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(reduceRightIndexed, lastIndex);
            for (int i = lastIndex - 1; i >= 0; i--) {
                jM2100getsVKNKU = operation.invoke(Integer.valueOf(i), ULong.m2034boximpl(ULongArray.m2100getsVKNKU(reduceRightIndexed, i)), ULong.m2034boximpl(jM2100getsVKNKU)).m2092unboximpl();
            }
            return jM2100getsVKNKU;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    /* renamed from: reduceRightIndexedOrNull-D40WMg8, reason: not valid java name */
    public static final UInt m2863reduceRightIndexedOrNullD40WMg8(int[] reduceRightIndexedOrNull, Function3<? super Integer, ? super UInt, ? super UInt, UInt> operation) {
        Intrinsics.checkNotNullParameter(reduceRightIndexedOrNull, "$this$reduceRightIndexedOrNull");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceRightIndexedOrNull);
        if (lastIndex < 0) {
            return null;
        }
        int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(reduceRightIndexedOrNull, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            iM2021getpVg5ArA = operation.invoke(Integer.valueOf(i), UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(reduceRightIndexedOrNull, i)), UInt.m1955boximpl(iM2021getpVg5ArA)).m2013unboximpl();
        }
        return UInt.m1955boximpl(iM2021getpVg5ArA);
    }

    /* renamed from: reduceRightIndexedOrNull-EOyYB1Y, reason: not valid java name */
    public static final UByte m2864reduceRightIndexedOrNullEOyYB1Y(byte[] reduceRightIndexedOrNull, Function3<? super Integer, ? super UByte, ? super UByte, UByte> operation) {
        Intrinsics.checkNotNullParameter(reduceRightIndexedOrNull, "$this$reduceRightIndexedOrNull");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceRightIndexedOrNull);
        if (lastIndex < 0) {
            return null;
        }
        byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(reduceRightIndexedOrNull, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            bM1942getw2LRezQ = operation.invoke(Integer.valueOf(i), UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(reduceRightIndexedOrNull, i)), UByte.m1878boximpl(bM1942getw2LRezQ)).m1934unboximpl();
        }
        return UByte.m1878boximpl(bM1942getw2LRezQ);
    }

    /* renamed from: reduceRightIndexedOrNull-aLgx1Fo, reason: not valid java name */
    public static final UShort m2865reduceRightIndexedOrNullaLgx1Fo(short[] reduceRightIndexedOrNull, Function3<? super Integer, ? super UShort, ? super UShort, UShort> operation) {
        Intrinsics.checkNotNullParameter(reduceRightIndexedOrNull, "$this$reduceRightIndexedOrNull");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceRightIndexedOrNull);
        if (lastIndex < 0) {
            return null;
        }
        short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(reduceRightIndexedOrNull, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            sM2205getMh2AYeg = operation.invoke(Integer.valueOf(i), UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(reduceRightIndexedOrNull, i)), UShort.m2141boximpl(sM2205getMh2AYeg)).m2197unboximpl();
        }
        return UShort.m2141boximpl(sM2205getMh2AYeg);
    }

    /* renamed from: reduceRightIndexedOrNull-z1zDJgo, reason: not valid java name */
    public static final ULong m2866reduceRightIndexedOrNullz1zDJgo(long[] reduceRightIndexedOrNull, Function3<? super Integer, ? super ULong, ? super ULong, ULong> operation) {
        Intrinsics.checkNotNullParameter(reduceRightIndexedOrNull, "$this$reduceRightIndexedOrNull");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceRightIndexedOrNull);
        if (lastIndex < 0) {
            return null;
        }
        long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(reduceRightIndexedOrNull, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            jM2100getsVKNKU = operation.invoke(Integer.valueOf(i), ULong.m2034boximpl(ULongArray.m2100getsVKNKU(reduceRightIndexedOrNull, i)), ULong.m2034boximpl(jM2100getsVKNKU)).m2092unboximpl();
        }
        return ULong.m2034boximpl(jM2100getsVKNKU);
    }

    /* renamed from: reduceRightOrNull-ELGow60, reason: not valid java name */
    public static final UByte m2867reduceRightOrNullELGow60(byte[] reduceRightOrNull, Function2<? super UByte, ? super UByte, UByte> operation) {
        Intrinsics.checkNotNullParameter(reduceRightOrNull, "$this$reduceRightOrNull");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceRightOrNull);
        if (lastIndex < 0) {
            return null;
        }
        byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(reduceRightOrNull, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            bM1942getw2LRezQ = operation.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(reduceRightOrNull, i)), UByte.m1878boximpl(bM1942getw2LRezQ)).m1934unboximpl();
        }
        return UByte.m1878boximpl(bM1942getw2LRezQ);
    }

    /* renamed from: reduceRightOrNull-WyvcNBI, reason: not valid java name */
    public static final UInt m2868reduceRightOrNullWyvcNBI(int[] reduceRightOrNull, Function2<? super UInt, ? super UInt, UInt> operation) {
        Intrinsics.checkNotNullParameter(reduceRightOrNull, "$this$reduceRightOrNull");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceRightOrNull);
        if (lastIndex < 0) {
            return null;
        }
        int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(reduceRightOrNull, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            iM2021getpVg5ArA = operation.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(reduceRightOrNull, i)), UInt.m1955boximpl(iM2021getpVg5ArA)).m2013unboximpl();
        }
        return UInt.m1955boximpl(iM2021getpVg5ArA);
    }

    /* renamed from: reduceRightOrNull-s8dVfGU, reason: not valid java name */
    public static final ULong m2869reduceRightOrNulls8dVfGU(long[] reduceRightOrNull, Function2<? super ULong, ? super ULong, ULong> operation) {
        Intrinsics.checkNotNullParameter(reduceRightOrNull, "$this$reduceRightOrNull");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceRightOrNull);
        if (lastIndex < 0) {
            return null;
        }
        long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(reduceRightOrNull, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            jM2100getsVKNKU = operation.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(reduceRightOrNull, i)), ULong.m2034boximpl(jM2100getsVKNKU)).m2092unboximpl();
        }
        return ULong.m2034boximpl(jM2100getsVKNKU);
    }

    /* renamed from: reduceRightOrNull-xzaTVY8, reason: not valid java name */
    public static final UShort m2870reduceRightOrNullxzaTVY8(short[] reduceRightOrNull, Function2<? super UShort, ? super UShort, UShort> operation) {
        Intrinsics.checkNotNullParameter(reduceRightOrNull, "$this$reduceRightOrNull");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceRightOrNull);
        if (lastIndex < 0) {
            return null;
        }
        short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(reduceRightOrNull, lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            sM2205getMh2AYeg = operation.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(reduceRightOrNull, i)), UShort.m2141boximpl(sM2205getMh2AYeg)).m2197unboximpl();
        }
        return UShort.m2141boximpl(sM2205getMh2AYeg);
    }

    /* renamed from: shuffle-2D5oskM, reason: not valid java name */
    public static final void m2912shuffle2D5oskM(int[] shuffle, Random random) {
        Intrinsics.checkNotNullParameter(shuffle, "$this$shuffle");
        Intrinsics.checkNotNullParameter(random, "random");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(shuffle); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(shuffle, lastIndex);
            UIntArray.m2026setVXSXFK8(shuffle, lastIndex, UIntArray.m2021getpVg5ArA(shuffle, iNextInt));
            UIntArray.m2026setVXSXFK8(shuffle, iNextInt, iM2021getpVg5ArA);
        }
    }

    /* renamed from: shuffle-JzugnMA, reason: not valid java name */
    public static final void m2914shuffleJzugnMA(long[] shuffle, Random random) {
        Intrinsics.checkNotNullParameter(shuffle, "$this$shuffle");
        Intrinsics.checkNotNullParameter(random, "random");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(shuffle); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(shuffle, lastIndex);
            ULongArray.m2105setk8EXiF4(shuffle, lastIndex, ULongArray.m2100getsVKNKU(shuffle, iNextInt));
            ULongArray.m2105setk8EXiF4(shuffle, iNextInt, jM2100getsVKNKU);
        }
    }

    /* renamed from: shuffle-oSF2wD8, reason: not valid java name */
    public static final void m2916shuffleoSF2wD8(byte[] shuffle, Random random) {
        Intrinsics.checkNotNullParameter(shuffle, "$this$shuffle");
        Intrinsics.checkNotNullParameter(random, "random");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(shuffle); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(shuffle, lastIndex);
            UByteArray.m1947setVurrAj0(shuffle, lastIndex, UByteArray.m1942getw2LRezQ(shuffle, iNextInt));
            UByteArray.m1947setVurrAj0(shuffle, iNextInt, bM1942getw2LRezQ);
        }
    }

    /* renamed from: shuffle-s5X_as8, reason: not valid java name */
    public static final void m2918shuffles5X_as8(short[] shuffle, Random random) {
        Intrinsics.checkNotNullParameter(shuffle, "$this$shuffle");
        Intrinsics.checkNotNullParameter(random, "random");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(shuffle); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(shuffle, lastIndex);
            UShortArray.m2210set01HTLdE(shuffle, lastIndex, UShortArray.m2205getMh2AYeg(shuffle, iNextInt));
            UShortArray.m2210set01HTLdE(shuffle, iNextInt, sM2205getMh2AYeg);
        }
    }

    /* renamed from: singleOrNull-JOV_ifY, reason: not valid java name */
    public static final UByte m2929singleOrNullJOV_ifY(byte[] singleOrNull, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(singleOrNull, "$this$singleOrNull");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(singleOrNull);
        UByte uByteM1878boximpl = null;
        boolean z = false;
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(singleOrNull, i);
            if (predicate.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)).booleanValue()) {
                if (z) {
                    return null;
                }
                uByteM1878boximpl = UByte.m1878boximpl(bM1942getw2LRezQ);
                z = true;
            }
        }
        if (!z) {
            return null;
        }
        return uByteM1878boximpl;
    }

    /* renamed from: singleOrNull-MShoTSo, reason: not valid java name */
    public static final ULong m2930singleOrNullMShoTSo(long[] singleOrNull, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(singleOrNull, "$this$singleOrNull");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(singleOrNull);
        ULong uLongM2034boximpl = null;
        boolean z = false;
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(singleOrNull, i);
            if (predicate.invoke(ULong.m2034boximpl(jM2100getsVKNKU)).booleanValue()) {
                if (z) {
                    return null;
                }
                uLongM2034boximpl = ULong.m2034boximpl(jM2100getsVKNKU);
                z = true;
            }
        }
        if (!z) {
            return null;
        }
        return uLongM2034boximpl;
    }

    /* renamed from: singleOrNull-jgv0xPQ, reason: not valid java name */
    public static final UInt m2932singleOrNulljgv0xPQ(int[] singleOrNull, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(singleOrNull, "$this$singleOrNull");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(singleOrNull);
        UInt uIntM1955boximpl = null;
        boolean z = false;
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(singleOrNull, i);
            if (predicate.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)).booleanValue()) {
                if (z) {
                    return null;
                }
                uIntM1955boximpl = UInt.m1955boximpl(iM2021getpVg5ArA);
                z = true;
            }
        }
        if (!z) {
            return null;
        }
        return uIntM1955boximpl;
    }

    /* renamed from: singleOrNull-xTcfx_M, reason: not valid java name */
    public static final UShort m2934singleOrNullxTcfx_M(short[] singleOrNull, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(singleOrNull, "$this$singleOrNull");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(singleOrNull);
        UShort uShortM2141boximpl = null;
        boolean z = false;
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(singleOrNull, i);
            if (predicate.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)).booleanValue()) {
                if (z) {
                    return null;
                }
                uShortM2141boximpl = UShort.m2141boximpl(sM2205getMh2AYeg);
                z = true;
            }
        }
        if (!z) {
            return null;
        }
        return uShortM2141boximpl;
    }

    /* renamed from: slice-F7u83W8, reason: not valid java name */
    public static final List<ULong> m2935sliceF7u83W8(long[] slice, Iterable<Integer> indices) {
        Intrinsics.checkNotNullParameter(slice, "$this$slice");
        Intrinsics.checkNotNullParameter(indices, "indices");
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(indices, 10);
        if (iCollectionSizeOrDefault == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(slice, it.next().intValue())));
        }
        return arrayList;
    }

    /* renamed from: slice-HwE9HBo, reason: not valid java name */
    public static final List<UInt> m2936sliceHwE9HBo(int[] slice, Iterable<Integer> indices) {
        Intrinsics.checkNotNullParameter(slice, "$this$slice");
        Intrinsics.checkNotNullParameter(indices, "indices");
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(indices, 10);
        if (iCollectionSizeOrDefault == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(slice, it.next().intValue())));
        }
        return arrayList;
    }

    /* renamed from: slice-JGPC0-M, reason: not valid java name */
    public static final List<UShort> m2937sliceJGPC0M(short[] slice, Iterable<Integer> indices) {
        Intrinsics.checkNotNullParameter(slice, "$this$slice");
        Intrinsics.checkNotNullParameter(indices, "indices");
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(indices, 10);
        if (iCollectionSizeOrDefault == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(slice, it.next().intValue())));
        }
        return arrayList;
    }

    /* renamed from: slice-JQknh5Q, reason: not valid java name */
    public static final List<UByte> m2938sliceJQknh5Q(byte[] slice, Iterable<Integer> indices) {
        Intrinsics.checkNotNullParameter(slice, "$this$slice");
        Intrinsics.checkNotNullParameter(indices, "indices");
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(indices, 10);
        if (iCollectionSizeOrDefault == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(slice, it.next().intValue())));
        }
        return arrayList;
    }

    /* renamed from: slice-Q6IL4kU, reason: not valid java name */
    public static final List<UShort> m2939sliceQ6IL4kU(short[] slice, IntRange indices) {
        Intrinsics.checkNotNullParameter(slice, "$this$slice");
        Intrinsics.checkNotNullParameter(indices, "indices");
        if (indices.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        short[] sArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(slice, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1);
        UShortArray.m2200constructorimpl(sArrCopyOfRange);
        return UArraysKt___UArraysJvmKt.m2342asListrL5Bavg(sArrCopyOfRange);
    }

    /* renamed from: slice-ZRhS8yI, reason: not valid java name */
    public static final List<ULong> m2940sliceZRhS8yI(long[] slice, IntRange indices) {
        Intrinsics.checkNotNullParameter(slice, "$this$slice");
        Intrinsics.checkNotNullParameter(indices, "indices");
        if (indices.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        long[] jArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(slice, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1);
        ULongArray.m2095constructorimpl(jArrCopyOfRange);
        return UArraysKt___UArraysJvmKt.m2341asListQwZRm1k(jArrCopyOfRange);
    }

    /* renamed from: slice-c0bezYM, reason: not valid java name */
    public static final List<UByte> m2941slicec0bezYM(byte[] slice, IntRange indices) {
        Intrinsics.checkNotNullParameter(slice, "$this$slice");
        Intrinsics.checkNotNullParameter(indices, "indices");
        if (indices.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        byte[] bArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(slice, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1);
        UByteArray.m1937constructorimpl(bArrCopyOfRange);
        return UArraysKt___UArraysJvmKt.m2340asListGBYM_sE(bArrCopyOfRange);
    }

    /* renamed from: slice-tAntMlw, reason: not valid java name */
    public static final List<UInt> m2942slicetAntMlw(int[] slice, IntRange indices) {
        Intrinsics.checkNotNullParameter(slice, "$this$slice");
        Intrinsics.checkNotNullParameter(indices, "indices");
        if (indices.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int[] iArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(slice, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1);
        UIntArray.m2016constructorimpl(iArrCopyOfRange);
        return UArraysKt___UArraysJvmKt.m2339asListajY9A(iArrCopyOfRange);
    }

    @Deprecated(message = "Use sumOf instead.", replaceWith = @ReplaceWith(expression = "this.sumOf(selector)", imports = {}))
    /* renamed from: sumBy-JOV_ifY, reason: not valid java name */
    public static final int m2991sumByJOV_ifY(byte[] sumBy, Function1<? super UByte, UInt> selector) {
        Intrinsics.checkNotNullParameter(sumBy, "$this$sumBy");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(sumBy);
        int iM2013unboximpl = 0;
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            iM2013unboximpl += selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(sumBy, i))).m2013unboximpl();
            UInt.m1961constructorimpl(iM2013unboximpl);
        }
        return iM2013unboximpl;
    }

    @Deprecated(message = "Use sumOf instead.", replaceWith = @ReplaceWith(expression = "this.sumOf(selector)", imports = {}))
    /* renamed from: sumBy-MShoTSo, reason: not valid java name */
    public static final int m2992sumByMShoTSo(long[] sumBy, Function1<? super ULong, UInt> selector) {
        Intrinsics.checkNotNullParameter(sumBy, "$this$sumBy");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(sumBy);
        int iM2013unboximpl = 0;
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            iM2013unboximpl += selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(sumBy, i))).m2013unboximpl();
            UInt.m1961constructorimpl(iM2013unboximpl);
        }
        return iM2013unboximpl;
    }

    @Deprecated(message = "Use sumOf instead.", replaceWith = @ReplaceWith(expression = "this.sumOf(selector)", imports = {}))
    /* renamed from: sumBy-jgv0xPQ, reason: not valid java name */
    public static final int m2993sumByjgv0xPQ(int[] sumBy, Function1<? super UInt, UInt> selector) {
        Intrinsics.checkNotNullParameter(sumBy, "$this$sumBy");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(sumBy);
        int iM2013unboximpl = 0;
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            iM2013unboximpl += selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(sumBy, i))).m2013unboximpl();
            UInt.m1961constructorimpl(iM2013unboximpl);
        }
        return iM2013unboximpl;
    }

    @Deprecated(message = "Use sumOf instead.", replaceWith = @ReplaceWith(expression = "this.sumOf(selector)", imports = {}))
    /* renamed from: sumBy-xTcfx_M, reason: not valid java name */
    public static final int m2994sumByxTcfx_M(short[] sumBy, Function1<? super UShort, UInt> selector) {
        Intrinsics.checkNotNullParameter(sumBy, "$this$sumBy");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(sumBy);
        int iM2013unboximpl = 0;
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            iM2013unboximpl += selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(sumBy, i))).m2013unboximpl();
            UInt.m1961constructorimpl(iM2013unboximpl);
        }
        return iM2013unboximpl;
    }

    @Deprecated(message = "Use sumOf instead.", replaceWith = @ReplaceWith(expression = "this.sumOf(selector)", imports = {}))
    /* renamed from: sumByDouble-JOV_ifY, reason: not valid java name */
    public static final double m2995sumByDoubleJOV_ifY(byte[] sumByDouble, Function1<? super UByte, Double> selector) {
        Intrinsics.checkNotNullParameter(sumByDouble, "$this$sumByDouble");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(sumByDouble);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            dDoubleValue += selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(sumByDouble, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @Deprecated(message = "Use sumOf instead.", replaceWith = @ReplaceWith(expression = "this.sumOf(selector)", imports = {}))
    /* renamed from: sumByDouble-MShoTSo, reason: not valid java name */
    public static final double m2996sumByDoubleMShoTSo(long[] sumByDouble, Function1<? super ULong, Double> selector) {
        Intrinsics.checkNotNullParameter(sumByDouble, "$this$sumByDouble");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(sumByDouble);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            dDoubleValue += selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(sumByDouble, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @Deprecated(message = "Use sumOf instead.", replaceWith = @ReplaceWith(expression = "this.sumOf(selector)", imports = {}))
    /* renamed from: sumByDouble-jgv0xPQ, reason: not valid java name */
    public static final double m2997sumByDoublejgv0xPQ(int[] sumByDouble, Function1<? super UInt, Double> selector) {
        Intrinsics.checkNotNullParameter(sumByDouble, "$this$sumByDouble");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(sumByDouble);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            dDoubleValue += selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(sumByDouble, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @Deprecated(message = "Use sumOf instead.", replaceWith = @ReplaceWith(expression = "this.sumOf(selector)", imports = {}))
    /* renamed from: sumByDouble-xTcfx_M, reason: not valid java name */
    public static final double m2998sumByDoublexTcfx_M(short[] sumByDouble, Function1<? super UShort, Double> selector) {
        Intrinsics.checkNotNullParameter(sumByDouble, "$this$sumByDouble");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(sumByDouble);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            dDoubleValue += selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(sumByDouble, i))).doubleValue();
        }
        return dDoubleValue;
    }

    public static final double sumOfDouble(short[] sumOf, Function1<? super UShort, Double> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(sumOf);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            dDoubleValue += selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(sumOf, i))).doubleValue();
        }
        return dDoubleValue;
    }

    public static final int sumOfInt(byte[] sumOf, Function1<? super UByte, Integer> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(sumOf);
        int iIntValue = 0;
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            iIntValue += selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(sumOf, i))).intValue();
        }
        return iIntValue;
    }

    public static final long sumOfLong(short[] sumOf, Function1<? super UShort, Long> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(sumOf);
        long jLongValue = 0;
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            jLongValue += selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(sumOf, i))).longValue();
        }
        return jLongValue;
    }

    public static final int sumOfUInt(int[] sumOf, Function1<? super UInt, UInt> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        UInt.m1961constructorimpl(0);
        int iM2013unboximpl = 0;
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(sumOf);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            iM2013unboximpl += selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(sumOf, i))).m2013unboximpl();
            UInt.m1961constructorimpl(iM2013unboximpl);
        }
        return iM2013unboximpl;
    }

    public static final long sumOfULong(byte[] sumOf, Function1<? super UByte, ULong> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        long jM2092unboximpl = 0;
        ULong.m2040constructorimpl(0L);
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(sumOf);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            jM2092unboximpl += selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(sumOf, i))).m2092unboximpl();
            ULong.m2040constructorimpl(jM2092unboximpl);
        }
        return jM2092unboximpl;
    }

    /* renamed from: takeLastWhile-JOV_ifY, reason: not valid java name */
    public static final List<UByte> m3007takeLastWhileJOV_ifY(byte[] takeLastWhile, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(takeLastWhile, "$this$takeLastWhile");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(takeLastWhile); -1 < lastIndex; lastIndex--) {
            if (!predicate.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(takeLastWhile, lastIndex))).booleanValue()) {
                return m2475dropPpDY95g(takeLastWhile, lastIndex + 1);
            }
        }
        return CollectionsKt___CollectionsKt.toList(UByteArray.m1935boximpl(takeLastWhile));
    }

    /* renamed from: takeLastWhile-MShoTSo, reason: not valid java name */
    public static final List<ULong> m3008takeLastWhileMShoTSo(long[] takeLastWhile, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(takeLastWhile, "$this$takeLastWhile");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(takeLastWhile); -1 < lastIndex; lastIndex--) {
            if (!predicate.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(takeLastWhile, lastIndex))).booleanValue()) {
                return m2478dropr7IrZao(takeLastWhile, lastIndex + 1);
            }
        }
        return CollectionsKt___CollectionsKt.toList(ULongArray.m2093boximpl(takeLastWhile));
    }

    /* renamed from: takeLastWhile-jgv0xPQ, reason: not valid java name */
    public static final List<UInt> m3009takeLastWhilejgv0xPQ(int[] takeLastWhile, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(takeLastWhile, "$this$takeLastWhile");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(takeLastWhile); -1 < lastIndex; lastIndex--) {
            if (!predicate.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(takeLastWhile, lastIndex))).booleanValue()) {
                return m2477dropqFRl0hI(takeLastWhile, lastIndex + 1);
            }
        }
        return CollectionsKt___CollectionsKt.toList(UIntArray.m2014boximpl(takeLastWhile));
    }

    /* renamed from: takeLastWhile-xTcfx_M, reason: not valid java name */
    public static final List<UShort> m3010takeLastWhilexTcfx_M(short[] takeLastWhile, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(takeLastWhile, "$this$takeLastWhile");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(takeLastWhile); -1 < lastIndex; lastIndex--) {
            if (!predicate.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(takeLastWhile, lastIndex))).booleanValue()) {
                return m2476dropnggk6HY(takeLastWhile, lastIndex + 1);
            }
        }
        return CollectionsKt___CollectionsKt.toList(UShortArray.m2198boximpl(takeLastWhile));
    }

    /* renamed from: takeWhile-JOV_ifY, reason: not valid java name */
    public static final List<UByte> m3011takeWhileJOV_ifY(byte[] takeWhile, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(takeWhile, "$this$takeWhile");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(takeWhile);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(takeWhile, i);
            if (!predicate.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)).booleanValue()) {
                break;
            }
            arrayList.add(UByte.m1878boximpl(bM1942getw2LRezQ));
        }
        return arrayList;
    }

    /* renamed from: takeWhile-MShoTSo, reason: not valid java name */
    public static final List<ULong> m3012takeWhileMShoTSo(long[] takeWhile, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(takeWhile, "$this$takeWhile");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(takeWhile);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(takeWhile, i);
            if (!predicate.invoke(ULong.m2034boximpl(jM2100getsVKNKU)).booleanValue()) {
                break;
            }
            arrayList.add(ULong.m2034boximpl(jM2100getsVKNKU));
        }
        return arrayList;
    }

    /* renamed from: takeWhile-jgv0xPQ, reason: not valid java name */
    public static final List<UInt> m3013takeWhilejgv0xPQ(int[] takeWhile, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(takeWhile, "$this$takeWhile");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(takeWhile);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(takeWhile, i);
            if (!predicate.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)).booleanValue()) {
                break;
            }
            arrayList.add(UInt.m1955boximpl(iM2021getpVg5ArA));
        }
        return arrayList;
    }

    /* renamed from: takeWhile-xTcfx_M, reason: not valid java name */
    public static final List<UShort> m3014takeWhilexTcfx_M(short[] takeWhile, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(takeWhile, "$this$takeWhile");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(takeWhile);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(takeWhile, i);
            if (!predicate.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)).booleanValue()) {
                break;
            }
            arrayList.add(UShort.m2141boximpl(sM2205getMh2AYeg));
        }
        return arrayList;
    }

    /* renamed from: zip-C-E_24M, reason: not valid java name */
    public static final <R> List<Pair<UInt, R>> m3029zipCE_24M(int[] zip, R[] other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(UIntArray.m2022getSizeimpl(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(zip, i);
            arrayList.add(TuplesKt.to(UInt.m1955boximpl(iM2021getpVg5ArA), other[i]));
        }
        return arrayList;
    }

    /* renamed from: zip-ctEhBpI, reason: not valid java name */
    public static final List<Pair<UInt, UInt>> m3041zipctEhBpI(int[] zip, int[] other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(UIntArray.m2022getSizeimpl(zip), UIntArray.m2022getSizeimpl(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(zip, i)), UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(other, i))));
        }
        return arrayList;
    }

    /* renamed from: zip-f7H3mmw, reason: not valid java name */
    public static final <R> List<Pair<ULong, R>> m3043zipf7H3mmw(long[] zip, R[] other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(ULongArray.m2101getSizeimpl(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(zip, i);
            arrayList.add(TuplesKt.to(ULong.m2034boximpl(jM2100getsVKNKU), other[i]));
        }
        return arrayList;
    }

    /* renamed from: zip-kdPth3s, reason: not valid java name */
    public static final List<Pair<UByte, UByte>> m3046zipkdPth3s(byte[] zip, byte[] other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(UByteArray.m1943getSizeimpl(zip), UByteArray.m1943getSizeimpl(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(zip, i)), UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(other, i))));
        }
        return arrayList;
    }

    /* renamed from: zip-mazbYpA, reason: not valid java name */
    public static final List<Pair<UShort, UShort>> m3047zipmazbYpA(short[] zip, short[] other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(UShortArray.m2206getSizeimpl(zip), UShortArray.m2206getSizeimpl(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(zip, i)), UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(other, i))));
        }
        return arrayList;
    }

    /* renamed from: zip-nl983wc, reason: not valid java name */
    public static final <R> List<Pair<UByte, R>> m3048zipnl983wc(byte[] zip, R[] other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(UByteArray.m1943getSizeimpl(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(zip, i);
            arrayList.add(TuplesKt.to(UByte.m1878boximpl(bM1942getw2LRezQ), other[i]));
        }
        return arrayList;
    }

    /* renamed from: zip-uaTIQ5s, reason: not valid java name */
    public static final <R> List<Pair<UShort, R>> m3049zipuaTIQ5s(short[] zip, R[] other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(UShortArray.m2206getSizeimpl(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(zip, i);
            arrayList.add(TuplesKt.to(UShort.m2141boximpl(sM2205getMh2AYeg), other[i]));
        }
        return arrayList;
    }

    /* renamed from: zip-us8wMrg, reason: not valid java name */
    public static final List<Pair<ULong, ULong>> m3050zipus8wMrg(long[] zip, long[] other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(ULongArray.m2101getSizeimpl(zip), ULongArray.m2101getSizeimpl(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(zip, i)), ULong.m2034boximpl(ULongArray.m2100getsVKNKU(other, i))));
        }
        return arrayList;
    }

    /* renamed from: dropWhile-JOV_ifY, reason: not valid java name */
    public static final List<UByte> m2487dropWhileJOV_ifY(byte[] dropWhile, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(dropWhile, "$this$dropWhile");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(dropWhile);
        boolean z = false;
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(dropWhile, i);
            if (z) {
                arrayList.add(UByte.m1878boximpl(bM1942getw2LRezQ));
            } else if (!predicate.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)).booleanValue()) {
                arrayList.add(UByte.m1878boximpl(bM1942getw2LRezQ));
                z = true;
            }
        }
        return arrayList;
    }

    /* renamed from: dropWhile-MShoTSo, reason: not valid java name */
    public static final List<ULong> m2488dropWhileMShoTSo(long[] dropWhile, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(dropWhile, "$this$dropWhile");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(dropWhile);
        boolean z = false;
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(dropWhile, i);
            if (z) {
                arrayList.add(ULong.m2034boximpl(jM2100getsVKNKU));
            } else if (!predicate.invoke(ULong.m2034boximpl(jM2100getsVKNKU)).booleanValue()) {
                arrayList.add(ULong.m2034boximpl(jM2100getsVKNKU));
                z = true;
            }
        }
        return arrayList;
    }

    /* renamed from: dropWhile-jgv0xPQ, reason: not valid java name */
    public static final List<UInt> m2489dropWhilejgv0xPQ(int[] dropWhile, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(dropWhile, "$this$dropWhile");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(dropWhile);
        boolean z = false;
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(dropWhile, i);
            if (z) {
                arrayList.add(UInt.m1955boximpl(iM2021getpVg5ArA));
            } else if (!predicate.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)).booleanValue()) {
                arrayList.add(UInt.m1955boximpl(iM2021getpVg5ArA));
                z = true;
            }
        }
        return arrayList;
    }

    /* renamed from: dropWhile-xTcfx_M, reason: not valid java name */
    public static final List<UShort> m2490dropWhilexTcfx_M(short[] dropWhile, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(dropWhile, "$this$dropWhile");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(dropWhile);
        boolean z = false;
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(dropWhile, i);
            if (z) {
                arrayList.add(UShort.m2141boximpl(sM2205getMh2AYeg));
            } else if (!predicate.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)).booleanValue()) {
                arrayList.add(UShort.m2141boximpl(sM2205getMh2AYeg));
                z = true;
            }
        }
        return arrayList;
    }

    /* renamed from: maxByOrNull-JOV_ifY, reason: not valid java name */
    public static final <R extends Comparable<? super R>> UByte m2683maxByOrNullJOV_ifY(byte[] maxByOrNull, Function1<? super UByte, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxByOrNull, "$this$maxByOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UByteArray.m1945isEmptyimpl(maxByOrNull)) {
            return null;
        }
        byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(maxByOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxByOrNull);
        if (lastIndex == 0) {
            return UByte.m1878boximpl(bM1942getw2LRezQ);
        }
        R rInvoke = selector.invoke(UByte.m1878boximpl(bM1942getw2LRezQ));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte bM1942getw2LRezQ2 = UByteArray.m1942getw2LRezQ(maxByOrNull, i);
                R rInvoke2 = selector.invoke(UByte.m1878boximpl(bM1942getw2LRezQ2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    bM1942getw2LRezQ = bM1942getw2LRezQ2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UByte.m1878boximpl(bM1942getw2LRezQ);
    }

    /* renamed from: maxByOrNull-MShoTSo, reason: not valid java name */
    public static final <R extends Comparable<? super R>> ULong m2684maxByOrNullMShoTSo(long[] maxByOrNull, Function1<? super ULong, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxByOrNull, "$this$maxByOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (ULongArray.m2103isEmptyimpl(maxByOrNull)) {
            return null;
        }
        long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(maxByOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxByOrNull);
        if (lastIndex == 0) {
            return ULong.m2034boximpl(jM2100getsVKNKU);
        }
        R rInvoke = selector.invoke(ULong.m2034boximpl(jM2100getsVKNKU));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long jM2100getsVKNKU2 = ULongArray.m2100getsVKNKU(maxByOrNull, i);
                R rInvoke2 = selector.invoke(ULong.m2034boximpl(jM2100getsVKNKU2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    jM2100getsVKNKU = jM2100getsVKNKU2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return ULong.m2034boximpl(jM2100getsVKNKU);
    }

    /* renamed from: maxByOrNull-jgv0xPQ, reason: not valid java name */
    public static final <R extends Comparable<? super R>> UInt m2685maxByOrNulljgv0xPQ(int[] maxByOrNull, Function1<? super UInt, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxByOrNull, "$this$maxByOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UIntArray.m2024isEmptyimpl(maxByOrNull)) {
            return null;
        }
        int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(maxByOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxByOrNull);
        if (lastIndex == 0) {
            return UInt.m1955boximpl(iM2021getpVg5ArA);
        }
        R rInvoke = selector.invoke(UInt.m1955boximpl(iM2021getpVg5ArA));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM2021getpVg5ArA2 = UIntArray.m2021getpVg5ArA(maxByOrNull, i);
                R rInvoke2 = selector.invoke(UInt.m1955boximpl(iM2021getpVg5ArA2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    iM2021getpVg5ArA = iM2021getpVg5ArA2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UInt.m1955boximpl(iM2021getpVg5ArA);
    }

    /* renamed from: maxByOrNull-xTcfx_M, reason: not valid java name */
    public static final <R extends Comparable<? super R>> UShort m2686maxByOrNullxTcfx_M(short[] maxByOrNull, Function1<? super UShort, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxByOrNull, "$this$maxByOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UShortArray.m2208isEmptyimpl(maxByOrNull)) {
            return null;
        }
        short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(maxByOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxByOrNull);
        if (lastIndex == 0) {
            return UShort.m2141boximpl(sM2205getMh2AYeg);
        }
        R rInvoke = selector.invoke(UShort.m2141boximpl(sM2205getMh2AYeg));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short sM2205getMh2AYeg2 = UShortArray.m2205getMh2AYeg(maxByOrNull, i);
                R rInvoke2 = selector.invoke(UShort.m2141boximpl(sM2205getMh2AYeg2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    sM2205getMh2AYeg = sM2205getMh2AYeg2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UShort.m2141boximpl(sM2205getMh2AYeg);
    }

    /* renamed from: maxByOrThrow-U, reason: not valid java name */
    public static final <R extends Comparable<? super R>> long m2689maxByOrThrowU(long[] maxBy, Function1<? super ULong, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxBy, "$this$maxBy");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!ULongArray.m2103isEmptyimpl(maxBy)) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(maxBy, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxBy);
            if (lastIndex == 0) {
                return jM2100getsVKNKU;
            }
            R rInvoke = selector.invoke(ULong.m2034boximpl(jM2100getsVKNKU));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM2100getsVKNKU2 = ULongArray.m2100getsVKNKU(maxBy, i);
                    R rInvoke2 = selector.invoke(ULong.m2034boximpl(jM2100getsVKNKU2));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        jM2100getsVKNKU = jM2100getsVKNKU2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return jM2100getsVKNKU;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: maxOf-JOV_ifY, reason: not valid java name */
    public static final float m2692maxOfJOV_ifY(byte[] maxOf, Function1<? super UByte, Float> selector) {
        Intrinsics.checkNotNullParameter(maxOf, "$this$maxOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UByteArray.m1945isEmptyimpl(maxOf)) {
            float fFloatValue = selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(maxOf, 0))).floatValue();
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(maxOf, i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: maxOf-MShoTSo, reason: not valid java name */
    public static final <R extends Comparable<? super R>> R m2696maxOfMShoTSo(long[] maxOf, Function1<? super ULong, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxOf, "$this$maxOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!ULongArray.m2103isEmptyimpl(maxOf)) {
            R rInvoke = selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(maxOf, 0)));
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(maxOf, i)));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: maxOf-jgv0xPQ, reason: not valid java name */
    public static final float m2698maxOfjgv0xPQ(int[] maxOf, Function1<? super UInt, Float> selector) {
        Intrinsics.checkNotNullParameter(maxOf, "$this$maxOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UIntArray.m2024isEmptyimpl(maxOf)) {
            float fFloatValue = selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(maxOf, 0))).floatValue();
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(maxOf, i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: maxOf-xTcfx_M, reason: not valid java name */
    public static final float m2701maxOfxTcfx_M(short[] maxOf, Function1<? super UShort, Float> selector) {
        Intrinsics.checkNotNullParameter(maxOf, "$this$maxOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UShortArray.m2208isEmptyimpl(maxOf)) {
            float fFloatValue = selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(maxOf, 0))).floatValue();
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(maxOf, i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: maxOfOrNull-JOV_ifY, reason: not valid java name */
    public static final Float m2705maxOfOrNullJOV_ifY(byte[] maxOfOrNull, Function1<? super UByte, Float> selector) {
        Intrinsics.checkNotNullParameter(maxOfOrNull, "$this$maxOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UByteArray.m1945isEmptyimpl(maxOfOrNull)) {
            return null;
        }
        float fFloatValue = selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(maxOfOrNull, 0))).floatValue();
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(maxOfOrNull, i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    /* renamed from: maxOfOrNull-MShoTSo, reason: not valid java name */
    public static final <R extends Comparable<? super R>> R m2706maxOfOrNullMShoTSo(long[] maxOfOrNull, Function1<? super ULong, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxOfOrNull, "$this$maxOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (ULongArray.m2103isEmptyimpl(maxOfOrNull)) {
            return null;
        }
        R rInvoke = selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(maxOfOrNull, 0)));
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(maxOfOrNull, i)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    /* renamed from: maxOfOrNull-jgv0xPQ, reason: not valid java name */
    public static final Float m2711maxOfOrNulljgv0xPQ(int[] maxOfOrNull, Function1<? super UInt, Float> selector) {
        Intrinsics.checkNotNullParameter(maxOfOrNull, "$this$maxOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UIntArray.m2024isEmptyimpl(maxOfOrNull)) {
            return null;
        }
        float fFloatValue = selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(maxOfOrNull, 0))).floatValue();
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(maxOfOrNull, i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    /* renamed from: maxOfOrNull-xTcfx_M, reason: not valid java name */
    public static final Float m2714maxOfOrNullxTcfx_M(short[] maxOfOrNull, Function1<? super UShort, Float> selector) {
        Intrinsics.checkNotNullParameter(maxOfOrNull, "$this$maxOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UShortArray.m2208isEmptyimpl(maxOfOrNull)) {
            return null;
        }
        float fFloatValue = selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(maxOfOrNull, 0))).floatValue();
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(maxOfOrNull, i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    /* renamed from: maxWithOrThrow-U, reason: not valid java name */
    public static final short m2738maxWithOrThrowU(short[] maxWith, Comparator<? super UShort> comparator) {
        Intrinsics.checkNotNullParameter(maxWith, "$this$maxWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (!UShortArray.m2208isEmptyimpl(maxWith)) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(maxWith, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxWith);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM2205getMh2AYeg2 = UShortArray.m2205getMh2AYeg(maxWith, i);
                    if (comparator.compare(UShort.m2141boximpl(sM2205getMh2AYeg), UShort.m2141boximpl(sM2205getMh2AYeg2)) < 0) {
                        sM2205getMh2AYeg = sM2205getMh2AYeg2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return sM2205getMh2AYeg;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minByOrNull-JOV_ifY, reason: not valid java name */
    public static final <R extends Comparable<? super R>> UByte m2739minByOrNullJOV_ifY(byte[] minByOrNull, Function1<? super UByte, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minByOrNull, "$this$minByOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UByteArray.m1945isEmptyimpl(minByOrNull)) {
            return null;
        }
        byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(minByOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minByOrNull);
        if (lastIndex == 0) {
            return UByte.m1878boximpl(bM1942getw2LRezQ);
        }
        R rInvoke = selector.invoke(UByte.m1878boximpl(bM1942getw2LRezQ));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte bM1942getw2LRezQ2 = UByteArray.m1942getw2LRezQ(minByOrNull, i);
                R rInvoke2 = selector.invoke(UByte.m1878boximpl(bM1942getw2LRezQ2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    bM1942getw2LRezQ = bM1942getw2LRezQ2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UByte.m1878boximpl(bM1942getw2LRezQ);
    }

    /* renamed from: minByOrNull-MShoTSo, reason: not valid java name */
    public static final <R extends Comparable<? super R>> ULong m2740minByOrNullMShoTSo(long[] minByOrNull, Function1<? super ULong, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minByOrNull, "$this$minByOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (ULongArray.m2103isEmptyimpl(minByOrNull)) {
            return null;
        }
        long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(minByOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minByOrNull);
        if (lastIndex == 0) {
            return ULong.m2034boximpl(jM2100getsVKNKU);
        }
        R rInvoke = selector.invoke(ULong.m2034boximpl(jM2100getsVKNKU));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long jM2100getsVKNKU2 = ULongArray.m2100getsVKNKU(minByOrNull, i);
                R rInvoke2 = selector.invoke(ULong.m2034boximpl(jM2100getsVKNKU2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    jM2100getsVKNKU = jM2100getsVKNKU2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return ULong.m2034boximpl(jM2100getsVKNKU);
    }

    /* renamed from: minByOrNull-jgv0xPQ, reason: not valid java name */
    public static final <R extends Comparable<? super R>> UInt m2741minByOrNulljgv0xPQ(int[] minByOrNull, Function1<? super UInt, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minByOrNull, "$this$minByOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UIntArray.m2024isEmptyimpl(minByOrNull)) {
            return null;
        }
        int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(minByOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minByOrNull);
        if (lastIndex == 0) {
            return UInt.m1955boximpl(iM2021getpVg5ArA);
        }
        R rInvoke = selector.invoke(UInt.m1955boximpl(iM2021getpVg5ArA));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM2021getpVg5ArA2 = UIntArray.m2021getpVg5ArA(minByOrNull, i);
                R rInvoke2 = selector.invoke(UInt.m1955boximpl(iM2021getpVg5ArA2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    iM2021getpVg5ArA = iM2021getpVg5ArA2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UInt.m1955boximpl(iM2021getpVg5ArA);
    }

    /* renamed from: minByOrNull-xTcfx_M, reason: not valid java name */
    public static final <R extends Comparable<? super R>> UShort m2742minByOrNullxTcfx_M(short[] minByOrNull, Function1<? super UShort, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minByOrNull, "$this$minByOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UShortArray.m2208isEmptyimpl(minByOrNull)) {
            return null;
        }
        short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(minByOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minByOrNull);
        if (lastIndex == 0) {
            return UShort.m2141boximpl(sM2205getMh2AYeg);
        }
        R rInvoke = selector.invoke(UShort.m2141boximpl(sM2205getMh2AYeg));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short sM2205getMh2AYeg2 = UShortArray.m2205getMh2AYeg(minByOrNull, i);
                R rInvoke2 = selector.invoke(UShort.m2141boximpl(sM2205getMh2AYeg2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    sM2205getMh2AYeg = sM2205getMh2AYeg2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UShort.m2141boximpl(sM2205getMh2AYeg);
    }

    /* renamed from: minByOrThrow-U, reason: not valid java name */
    public static final <R extends Comparable<? super R>> long m2745minByOrThrowU(long[] minBy, Function1<? super ULong, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minBy, "$this$minBy");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!ULongArray.m2103isEmptyimpl(minBy)) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(minBy, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minBy);
            if (lastIndex == 0) {
                return jM2100getsVKNKU;
            }
            R rInvoke = selector.invoke(ULong.m2034boximpl(jM2100getsVKNKU));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM2100getsVKNKU2 = ULongArray.m2100getsVKNKU(minBy, i);
                    R rInvoke2 = selector.invoke(ULong.m2034boximpl(jM2100getsVKNKU2));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        jM2100getsVKNKU = jM2100getsVKNKU2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return jM2100getsVKNKU;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOf-JOV_ifY, reason: not valid java name */
    public static final float m2748minOfJOV_ifY(byte[] minOf, Function1<? super UByte, Float> selector) {
        Intrinsics.checkNotNullParameter(minOf, "$this$minOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UByteArray.m1945isEmptyimpl(minOf)) {
            float fFloatValue = selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(minOf, 0))).floatValue();
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(minOf, i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOf-MShoTSo, reason: not valid java name */
    public static final <R extends Comparable<? super R>> R m2752minOfMShoTSo(long[] minOf, Function1<? super ULong, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minOf, "$this$minOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!ULongArray.m2103isEmptyimpl(minOf)) {
            R rInvoke = selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(minOf, 0)));
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(minOf, i)));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOf-jgv0xPQ, reason: not valid java name */
    public static final float m2754minOfjgv0xPQ(int[] minOf, Function1<? super UInt, Float> selector) {
        Intrinsics.checkNotNullParameter(minOf, "$this$minOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UIntArray.m2024isEmptyimpl(minOf)) {
            float fFloatValue = selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(minOf, 0))).floatValue();
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(minOf, i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOf-xTcfx_M, reason: not valid java name */
    public static final float m2757minOfxTcfx_M(short[] minOf, Function1<? super UShort, Float> selector) {
        Intrinsics.checkNotNullParameter(minOf, "$this$minOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UShortArray.m2208isEmptyimpl(minOf)) {
            float fFloatValue = selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(minOf, 0))).floatValue();
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(minOf, i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOfOrNull-JOV_ifY, reason: not valid java name */
    public static final Float m2761minOfOrNullJOV_ifY(byte[] minOfOrNull, Function1<? super UByte, Float> selector) {
        Intrinsics.checkNotNullParameter(minOfOrNull, "$this$minOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UByteArray.m1945isEmptyimpl(minOfOrNull)) {
            return null;
        }
        float fFloatValue = selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(minOfOrNull, 0))).floatValue();
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(minOfOrNull, i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    /* renamed from: minOfOrNull-MShoTSo, reason: not valid java name */
    public static final <R extends Comparable<? super R>> R m2762minOfOrNullMShoTSo(long[] minOfOrNull, Function1<? super ULong, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minOfOrNull, "$this$minOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (ULongArray.m2103isEmptyimpl(minOfOrNull)) {
            return null;
        }
        R rInvoke = selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(minOfOrNull, 0)));
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(minOfOrNull, i)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    /* renamed from: minOfOrNull-jgv0xPQ, reason: not valid java name */
    public static final Float m2767minOfOrNulljgv0xPQ(int[] minOfOrNull, Function1<? super UInt, Float> selector) {
        Intrinsics.checkNotNullParameter(minOfOrNull, "$this$minOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UIntArray.m2024isEmptyimpl(minOfOrNull)) {
            return null;
        }
        float fFloatValue = selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(minOfOrNull, 0))).floatValue();
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(minOfOrNull, i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    /* renamed from: minOfOrNull-xTcfx_M, reason: not valid java name */
    public static final Float m2770minOfOrNullxTcfx_M(short[] minOfOrNull, Function1<? super UShort, Float> selector) {
        Intrinsics.checkNotNullParameter(minOfOrNull, "$this$minOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UShortArray.m2208isEmptyimpl(minOfOrNull)) {
            return null;
        }
        float fFloatValue = selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(minOfOrNull, 0))).floatValue();
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(minOfOrNull, i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    /* renamed from: minWithOrThrow-U, reason: not valid java name */
    public static final short m2794minWithOrThrowU(short[] minWith, Comparator<? super UShort> comparator) {
        Intrinsics.checkNotNullParameter(minWith, "$this$minWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (!UShortArray.m2208isEmptyimpl(minWith)) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(minWith, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minWith);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM2205getMh2AYeg2 = UShortArray.m2205getMh2AYeg(minWith, i);
                    if (comparator.compare(UShort.m2141boximpl(sM2205getMh2AYeg), UShort.m2141boximpl(sM2205getMh2AYeg2)) > 0) {
                        sM2205getMh2AYeg = sM2205getMh2AYeg2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return sM2205getMh2AYeg;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: reduceIndexed-D40WMg8, reason: not valid java name */
    public static final int m2843reduceIndexedD40WMg8(int[] reduceIndexed, Function3<? super Integer, ? super UInt, ? super UInt, UInt> operation) {
        Intrinsics.checkNotNullParameter(reduceIndexed, "$this$reduceIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (!UIntArray.m2024isEmptyimpl(reduceIndexed)) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(reduceIndexed, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceIndexed);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    iM2021getpVg5ArA = operation.invoke(Integer.valueOf(i), UInt.m1955boximpl(iM2021getpVg5ArA), UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(reduceIndexed, i))).m2013unboximpl();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return iM2021getpVg5ArA;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    /* renamed from: reduceIndexed-EOyYB1Y, reason: not valid java name */
    public static final byte m2844reduceIndexedEOyYB1Y(byte[] reduceIndexed, Function3<? super Integer, ? super UByte, ? super UByte, UByte> operation) {
        Intrinsics.checkNotNullParameter(reduceIndexed, "$this$reduceIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (!UByteArray.m1945isEmptyimpl(reduceIndexed)) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(reduceIndexed, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceIndexed);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    bM1942getw2LRezQ = operation.invoke(Integer.valueOf(i), UByte.m1878boximpl(bM1942getw2LRezQ), UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(reduceIndexed, i))).m1934unboximpl();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return bM1942getw2LRezQ;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    /* renamed from: reduceIndexed-aLgx1Fo, reason: not valid java name */
    public static final short m2845reduceIndexedaLgx1Fo(short[] reduceIndexed, Function3<? super Integer, ? super UShort, ? super UShort, UShort> operation) {
        Intrinsics.checkNotNullParameter(reduceIndexed, "$this$reduceIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (!UShortArray.m2208isEmptyimpl(reduceIndexed)) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(reduceIndexed, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceIndexed);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    sM2205getMh2AYeg = operation.invoke(Integer.valueOf(i), UShort.m2141boximpl(sM2205getMh2AYeg), UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(reduceIndexed, i))).m2197unboximpl();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return sM2205getMh2AYeg;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    /* renamed from: reduceIndexed-z1zDJgo, reason: not valid java name */
    public static final long m2846reduceIndexedz1zDJgo(long[] reduceIndexed, Function3<? super Integer, ? super ULong, ? super ULong, ULong> operation) {
        Intrinsics.checkNotNullParameter(reduceIndexed, "$this$reduceIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (!ULongArray.m2103isEmptyimpl(reduceIndexed)) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(reduceIndexed, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceIndexed);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    jM2100getsVKNKU = operation.invoke(Integer.valueOf(i), ULong.m2034boximpl(jM2100getsVKNKU), ULong.m2034boximpl(ULongArray.m2100getsVKNKU(reduceIndexed, i))).m2092unboximpl();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return jM2100getsVKNKU;
        }
        throw new UnsupportedOperationException("Empty array can't be reduced.");
    }

    /* renamed from: reduceIndexedOrNull-D40WMg8, reason: not valid java name */
    public static final UInt m2847reduceIndexedOrNullD40WMg8(int[] reduceIndexedOrNull, Function3<? super Integer, ? super UInt, ? super UInt, UInt> operation) {
        Intrinsics.checkNotNullParameter(reduceIndexedOrNull, "$this$reduceIndexedOrNull");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UIntArray.m2024isEmptyimpl(reduceIndexedOrNull)) {
            return null;
        }
        int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(reduceIndexedOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceIndexedOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                iM2021getpVg5ArA = operation.invoke(Integer.valueOf(i), UInt.m1955boximpl(iM2021getpVg5ArA), UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(reduceIndexedOrNull, i))).m2013unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UInt.m1955boximpl(iM2021getpVg5ArA);
    }

    /* renamed from: reduceIndexedOrNull-EOyYB1Y, reason: not valid java name */
    public static final UByte m2848reduceIndexedOrNullEOyYB1Y(byte[] reduceIndexedOrNull, Function3<? super Integer, ? super UByte, ? super UByte, UByte> operation) {
        Intrinsics.checkNotNullParameter(reduceIndexedOrNull, "$this$reduceIndexedOrNull");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UByteArray.m1945isEmptyimpl(reduceIndexedOrNull)) {
            return null;
        }
        byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(reduceIndexedOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceIndexedOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                bM1942getw2LRezQ = operation.invoke(Integer.valueOf(i), UByte.m1878boximpl(bM1942getw2LRezQ), UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(reduceIndexedOrNull, i))).m1934unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UByte.m1878boximpl(bM1942getw2LRezQ);
    }

    /* renamed from: reduceIndexedOrNull-aLgx1Fo, reason: not valid java name */
    public static final UShort m2849reduceIndexedOrNullaLgx1Fo(short[] reduceIndexedOrNull, Function3<? super Integer, ? super UShort, ? super UShort, UShort> operation) {
        Intrinsics.checkNotNullParameter(reduceIndexedOrNull, "$this$reduceIndexedOrNull");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UShortArray.m2208isEmptyimpl(reduceIndexedOrNull)) {
            return null;
        }
        short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(reduceIndexedOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceIndexedOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                sM2205getMh2AYeg = operation.invoke(Integer.valueOf(i), UShort.m2141boximpl(sM2205getMh2AYeg), UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(reduceIndexedOrNull, i))).m2197unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UShort.m2141boximpl(sM2205getMh2AYeg);
    }

    /* renamed from: reduceIndexedOrNull-z1zDJgo, reason: not valid java name */
    public static final ULong m2850reduceIndexedOrNullz1zDJgo(long[] reduceIndexedOrNull, Function3<? super Integer, ? super ULong, ? super ULong, ULong> operation) {
        Intrinsics.checkNotNullParameter(reduceIndexedOrNull, "$this$reduceIndexedOrNull");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (ULongArray.m2103isEmptyimpl(reduceIndexedOrNull)) {
            return null;
        }
        long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(reduceIndexedOrNull, 0);
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(reduceIndexedOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                jM2100getsVKNKU = operation.invoke(Integer.valueOf(i), ULong.m2034boximpl(jM2100getsVKNKU), ULong.m2034boximpl(ULongArray.m2100getsVKNKU(reduceIndexedOrNull, i))).m2092unboximpl();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return ULong.m2034boximpl(jM2100getsVKNKU);
    }

    /* renamed from: runningReduce-ELGow60, reason: not valid java name */
    public static final List<UByte> m2895runningReduceELGow60(byte[] runningReduce, Function2<? super UByte, ? super UByte, UByte> operation) {
        Intrinsics.checkNotNullParameter(runningReduce, "$this$runningReduce");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UByteArray.m1945isEmptyimpl(runningReduce)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(runningReduce, 0);
        ArrayList arrayList = new ArrayList(UByteArray.m1943getSizeimpl(runningReduce));
        arrayList.add(UByte.m1878boximpl(bM1942getw2LRezQ));
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(runningReduce);
        for (int i = 1; i < iM1943getSizeimpl; i++) {
            bM1942getw2LRezQ = operation.invoke(UByte.m1878boximpl(bM1942getw2LRezQ), UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(runningReduce, i))).m1934unboximpl();
            arrayList.add(UByte.m1878boximpl(bM1942getw2LRezQ));
        }
        return arrayList;
    }

    /* renamed from: runningReduce-WyvcNBI, reason: not valid java name */
    public static final List<UInt> m2896runningReduceWyvcNBI(int[] runningReduce, Function2<? super UInt, ? super UInt, UInt> operation) {
        Intrinsics.checkNotNullParameter(runningReduce, "$this$runningReduce");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UIntArray.m2024isEmptyimpl(runningReduce)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(runningReduce, 0);
        ArrayList arrayList = new ArrayList(UIntArray.m2022getSizeimpl(runningReduce));
        arrayList.add(UInt.m1955boximpl(iM2021getpVg5ArA));
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(runningReduce);
        for (int i = 1; i < iM2022getSizeimpl; i++) {
            iM2021getpVg5ArA = operation.invoke(UInt.m1955boximpl(iM2021getpVg5ArA), UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(runningReduce, i))).m2013unboximpl();
            arrayList.add(UInt.m1955boximpl(iM2021getpVg5ArA));
        }
        return arrayList;
    }

    /* renamed from: runningReduce-s8dVfGU, reason: not valid java name */
    public static final List<ULong> m2897runningReduces8dVfGU(long[] runningReduce, Function2<? super ULong, ? super ULong, ULong> operation) {
        Intrinsics.checkNotNullParameter(runningReduce, "$this$runningReduce");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (ULongArray.m2103isEmptyimpl(runningReduce)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(runningReduce, 0);
        ArrayList arrayList = new ArrayList(ULongArray.m2101getSizeimpl(runningReduce));
        arrayList.add(ULong.m2034boximpl(jM2100getsVKNKU));
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(runningReduce);
        for (int i = 1; i < iM2101getSizeimpl; i++) {
            jM2100getsVKNKU = operation.invoke(ULong.m2034boximpl(jM2100getsVKNKU), ULong.m2034boximpl(ULongArray.m2100getsVKNKU(runningReduce, i))).m2092unboximpl();
            arrayList.add(ULong.m2034boximpl(jM2100getsVKNKU));
        }
        return arrayList;
    }

    /* renamed from: runningReduce-xzaTVY8, reason: not valid java name */
    public static final List<UShort> m2898runningReducexzaTVY8(short[] runningReduce, Function2<? super UShort, ? super UShort, UShort> operation) {
        Intrinsics.checkNotNullParameter(runningReduce, "$this$runningReduce");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UShortArray.m2208isEmptyimpl(runningReduce)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(runningReduce, 0);
        ArrayList arrayList = new ArrayList(UShortArray.m2206getSizeimpl(runningReduce));
        arrayList.add(UShort.m2141boximpl(sM2205getMh2AYeg));
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(runningReduce);
        for (int i = 1; i < iM2206getSizeimpl; i++) {
            sM2205getMh2AYeg = operation.invoke(UShort.m2141boximpl(sM2205getMh2AYeg), UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(runningReduce, i))).m2197unboximpl();
            arrayList.add(UShort.m2141boximpl(sM2205getMh2AYeg));
        }
        return arrayList;
    }

    /* renamed from: runningReduceIndexed-D40WMg8, reason: not valid java name */
    public static final List<UInt> m2899runningReduceIndexedD40WMg8(int[] runningReduceIndexed, Function3<? super Integer, ? super UInt, ? super UInt, UInt> operation) {
        Intrinsics.checkNotNullParameter(runningReduceIndexed, "$this$runningReduceIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UIntArray.m2024isEmptyimpl(runningReduceIndexed)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(runningReduceIndexed, 0);
        ArrayList arrayList = new ArrayList(UIntArray.m2022getSizeimpl(runningReduceIndexed));
        arrayList.add(UInt.m1955boximpl(iM2021getpVg5ArA));
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(runningReduceIndexed);
        for (int i = 1; i < iM2022getSizeimpl; i++) {
            iM2021getpVg5ArA = operation.invoke(Integer.valueOf(i), UInt.m1955boximpl(iM2021getpVg5ArA), UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(runningReduceIndexed, i))).m2013unboximpl();
            arrayList.add(UInt.m1955boximpl(iM2021getpVg5ArA));
        }
        return arrayList;
    }

    /* renamed from: runningReduceIndexed-EOyYB1Y, reason: not valid java name */
    public static final List<UByte> m2900runningReduceIndexedEOyYB1Y(byte[] runningReduceIndexed, Function3<? super Integer, ? super UByte, ? super UByte, UByte> operation) {
        Intrinsics.checkNotNullParameter(runningReduceIndexed, "$this$runningReduceIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UByteArray.m1945isEmptyimpl(runningReduceIndexed)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(runningReduceIndexed, 0);
        ArrayList arrayList = new ArrayList(UByteArray.m1943getSizeimpl(runningReduceIndexed));
        arrayList.add(UByte.m1878boximpl(bM1942getw2LRezQ));
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(runningReduceIndexed);
        for (int i = 1; i < iM1943getSizeimpl; i++) {
            bM1942getw2LRezQ = operation.invoke(Integer.valueOf(i), UByte.m1878boximpl(bM1942getw2LRezQ), UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(runningReduceIndexed, i))).m1934unboximpl();
            arrayList.add(UByte.m1878boximpl(bM1942getw2LRezQ));
        }
        return arrayList;
    }

    /* renamed from: runningReduceIndexed-aLgx1Fo, reason: not valid java name */
    public static final List<UShort> m2901runningReduceIndexedaLgx1Fo(short[] runningReduceIndexed, Function3<? super Integer, ? super UShort, ? super UShort, UShort> operation) {
        Intrinsics.checkNotNullParameter(runningReduceIndexed, "$this$runningReduceIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UShortArray.m2208isEmptyimpl(runningReduceIndexed)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(runningReduceIndexed, 0);
        ArrayList arrayList = new ArrayList(UShortArray.m2206getSizeimpl(runningReduceIndexed));
        arrayList.add(UShort.m2141boximpl(sM2205getMh2AYeg));
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(runningReduceIndexed);
        for (int i = 1; i < iM2206getSizeimpl; i++) {
            sM2205getMh2AYeg = operation.invoke(Integer.valueOf(i), UShort.m2141boximpl(sM2205getMh2AYeg), UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(runningReduceIndexed, i))).m2197unboximpl();
            arrayList.add(UShort.m2141boximpl(sM2205getMh2AYeg));
        }
        return arrayList;
    }

    /* renamed from: runningReduceIndexed-z1zDJgo, reason: not valid java name */
    public static final List<ULong> m2902runningReduceIndexedz1zDJgo(long[] runningReduceIndexed, Function3<? super Integer, ? super ULong, ? super ULong, ULong> operation) {
        Intrinsics.checkNotNullParameter(runningReduceIndexed, "$this$runningReduceIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (ULongArray.m2103isEmptyimpl(runningReduceIndexed)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(runningReduceIndexed, 0);
        ArrayList arrayList = new ArrayList(ULongArray.m2101getSizeimpl(runningReduceIndexed));
        arrayList.add(ULong.m2034boximpl(jM2100getsVKNKU));
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(runningReduceIndexed);
        for (int i = 1; i < iM2101getSizeimpl; i++) {
            jM2100getsVKNKU = operation.invoke(Integer.valueOf(i), ULong.m2034boximpl(jM2100getsVKNKU), ULong.m2034boximpl(ULongArray.m2100getsVKNKU(runningReduceIndexed, i))).m2092unboximpl();
            arrayList.add(ULong.m2034boximpl(jM2100getsVKNKU));
        }
        return arrayList;
    }

    /* renamed from: single-JOV_ifY, reason: not valid java name */
    public static final byte m2921singleJOV_ifY(byte[] single, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(single);
        UByte uByteM1878boximpl = null;
        boolean z = false;
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(single, i);
            if (predicate.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)).booleanValue()) {
                if (!z) {
                    uByteM1878boximpl = UByte.m1878boximpl(bM1942getw2LRezQ);
                    z = true;
                } else {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
            }
        }
        if (z) {
            return uByteM1878boximpl.m1934unboximpl();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    /* renamed from: single-MShoTSo, reason: not valid java name */
    public static final long m2922singleMShoTSo(long[] single, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(single);
        ULong uLongM2034boximpl = null;
        boolean z = false;
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(single, i);
            if (predicate.invoke(ULong.m2034boximpl(jM2100getsVKNKU)).booleanValue()) {
                if (!z) {
                    uLongM2034boximpl = ULong.m2034boximpl(jM2100getsVKNKU);
                    z = true;
                } else {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
            }
        }
        if (z) {
            return uLongM2034boximpl.m2092unboximpl();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    /* renamed from: single-jgv0xPQ, reason: not valid java name */
    public static final int m2924singlejgv0xPQ(int[] single, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(single);
        UInt uIntM1955boximpl = null;
        boolean z = false;
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(single, i);
            if (predicate.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)).booleanValue()) {
                if (!z) {
                    uIntM1955boximpl = UInt.m1955boximpl(iM2021getpVg5ArA);
                    z = true;
                } else {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
            }
        }
        if (z) {
            return uIntM1955boximpl.m2013unboximpl();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    /* renamed from: single-xTcfx_M, reason: not valid java name */
    public static final short m2926singlexTcfx_M(short[] single, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(single);
        UShort uShortM2141boximpl = null;
        boolean z = false;
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(single, i);
            if (predicate.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)).booleanValue()) {
                if (!z) {
                    uShortM2141boximpl = UShort.m2141boximpl(sM2205getMh2AYeg);
                    z = true;
                } else {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
            }
        }
        if (z) {
            return uShortM2141boximpl.m2197unboximpl();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final double sumOfDouble(long[] sumOf, Function1<? super ULong, Double> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(sumOf);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            dDoubleValue += selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(sumOf, i))).doubleValue();
        }
        return dDoubleValue;
    }

    public static final int sumOfInt(int[] sumOf, Function1<? super UInt, Integer> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(sumOf);
        int iIntValue = 0;
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            iIntValue += selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(sumOf, i))).intValue();
        }
        return iIntValue;
    }

    public static final long sumOfLong(long[] sumOf, Function1<? super ULong, Long> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(sumOf);
        long jLongValue = 0;
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            jLongValue += selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(sumOf, i))).longValue();
        }
        return jLongValue;
    }

    public static final int sumOfUInt(byte[] sumOf, Function1<? super UByte, UInt> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        UInt.m1961constructorimpl(0);
        int iM2013unboximpl = 0;
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(sumOf);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            iM2013unboximpl += selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(sumOf, i))).m2013unboximpl();
            UInt.m1961constructorimpl(iM2013unboximpl);
        }
        return iM2013unboximpl;
    }

    public static final long sumOfULong(short[] sumOf, Function1<? super UShort, ULong> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        long jM2092unboximpl = 0;
        ULong.m2040constructorimpl(0L);
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(sumOf);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            jM2092unboximpl += selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(sumOf, i))).m2092unboximpl();
            ULong.m2040constructorimpl(jM2092unboximpl);
        }
        return jM2092unboximpl;
    }

    /* renamed from: take-PpDY95g, reason: not valid java name */
    public static final List<UByte> m2999takePpDY95g(byte[] take, int i) {
        Intrinsics.checkNotNullParameter(take, "$this$take");
        if (i >= 0) {
            if (i == 0) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            if (i >= UByteArray.m1943getSizeimpl(take)) {
                return CollectionsKt___CollectionsKt.toList(UByteArray.m1935boximpl(take));
            }
            if (i == 1) {
                return CollectionsKt__CollectionsJVMKt.listOf(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(take, 0)));
            }
            ArrayList arrayList = new ArrayList(i);
            int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(take);
            int i2 = 0;
            for (int i3 = 0; i3 < iM1943getSizeimpl; i3++) {
                arrayList.add(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(take, i3)));
                i2++;
                if (i2 == i) {
                    break;
                }
            }
            return arrayList;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested element count ");
        sb.append(i);
        sb.append(" is less than zero.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* renamed from: take-nggk6HY, reason: not valid java name */
    public static final List<UShort> m3000takenggk6HY(short[] take, int i) {
        Intrinsics.checkNotNullParameter(take, "$this$take");
        if (i >= 0) {
            if (i == 0) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            if (i >= UShortArray.m2206getSizeimpl(take)) {
                return CollectionsKt___CollectionsKt.toList(UShortArray.m2198boximpl(take));
            }
            if (i == 1) {
                return CollectionsKt__CollectionsJVMKt.listOf(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(take, 0)));
            }
            ArrayList arrayList = new ArrayList(i);
            int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(take);
            int i2 = 0;
            for (int i3 = 0; i3 < iM2206getSizeimpl; i3++) {
                arrayList.add(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(take, i3)));
                i2++;
                if (i2 == i) {
                    break;
                }
            }
            return arrayList;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested element count ");
        sb.append(i);
        sb.append(" is less than zero.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* renamed from: take-qFRl0hI, reason: not valid java name */
    public static final List<UInt> m3001takeqFRl0hI(int[] take, int i) {
        Intrinsics.checkNotNullParameter(take, "$this$take");
        if (i >= 0) {
            if (i == 0) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            if (i >= UIntArray.m2022getSizeimpl(take)) {
                return CollectionsKt___CollectionsKt.toList(UIntArray.m2014boximpl(take));
            }
            if (i == 1) {
                return CollectionsKt__CollectionsJVMKt.listOf(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(take, 0)));
            }
            ArrayList arrayList = new ArrayList(i);
            int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(take);
            int i2 = 0;
            for (int i3 = 0; i3 < iM2022getSizeimpl; i3++) {
                arrayList.add(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(take, i3)));
                i2++;
                if (i2 == i) {
                    break;
                }
            }
            return arrayList;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested element count ");
        sb.append(i);
        sb.append(" is less than zero.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* renamed from: take-r7IrZao, reason: not valid java name */
    public static final List<ULong> m3002taker7IrZao(long[] take, int i) {
        Intrinsics.checkNotNullParameter(take, "$this$take");
        if (i >= 0) {
            if (i == 0) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            if (i >= ULongArray.m2101getSizeimpl(take)) {
                return CollectionsKt___CollectionsKt.toList(ULongArray.m2093boximpl(take));
            }
            if (i == 1) {
                return CollectionsKt__CollectionsJVMKt.listOf(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(take, 0)));
            }
            ArrayList arrayList = new ArrayList(i);
            int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(take);
            int i2 = 0;
            for (int i3 = 0; i3 < iM2101getSizeimpl; i3++) {
                arrayList.add(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(take, i3)));
                i2++;
                if (i2 == i) {
                    break;
                }
            }
            return arrayList;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested element count ");
        sb.append(i);
        sb.append(" is less than zero.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* renamed from: takeLast-PpDY95g, reason: not valid java name */
    public static final List<UByte> m3003takeLastPpDY95g(byte[] takeLast, int i) {
        Intrinsics.checkNotNullParameter(takeLast, "$this$takeLast");
        if (i >= 0) {
            if (i == 0) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(takeLast);
            if (i >= iM1943getSizeimpl) {
                return CollectionsKt___CollectionsKt.toList(UByteArray.m1935boximpl(takeLast));
            }
            if (i == 1) {
                return CollectionsKt__CollectionsJVMKt.listOf(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(takeLast, iM1943getSizeimpl - 1)));
            }
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = iM1943getSizeimpl - i; i2 < iM1943getSizeimpl; i2++) {
                arrayList.add(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(takeLast, i2)));
            }
            return arrayList;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested element count ");
        sb.append(i);
        sb.append(" is less than zero.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* renamed from: takeLast-nggk6HY, reason: not valid java name */
    public static final List<UShort> m3004takeLastnggk6HY(short[] takeLast, int i) {
        Intrinsics.checkNotNullParameter(takeLast, "$this$takeLast");
        if (i >= 0) {
            if (i == 0) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(takeLast);
            if (i >= iM2206getSizeimpl) {
                return CollectionsKt___CollectionsKt.toList(UShortArray.m2198boximpl(takeLast));
            }
            if (i == 1) {
                return CollectionsKt__CollectionsJVMKt.listOf(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(takeLast, iM2206getSizeimpl - 1)));
            }
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = iM2206getSizeimpl - i; i2 < iM2206getSizeimpl; i2++) {
                arrayList.add(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(takeLast, i2)));
            }
            return arrayList;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested element count ");
        sb.append(i);
        sb.append(" is less than zero.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* renamed from: takeLast-qFRl0hI, reason: not valid java name */
    public static final List<UInt> m3005takeLastqFRl0hI(int[] takeLast, int i) {
        Intrinsics.checkNotNullParameter(takeLast, "$this$takeLast");
        if (i >= 0) {
            if (i == 0) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(takeLast);
            if (i >= iM2022getSizeimpl) {
                return CollectionsKt___CollectionsKt.toList(UIntArray.m2014boximpl(takeLast));
            }
            if (i == 1) {
                return CollectionsKt__CollectionsJVMKt.listOf(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(takeLast, iM2022getSizeimpl - 1)));
            }
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = iM2022getSizeimpl - i; i2 < iM2022getSizeimpl; i2++) {
                arrayList.add(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(takeLast, i2)));
            }
            return arrayList;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested element count ");
        sb.append(i);
        sb.append(" is less than zero.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* renamed from: takeLast-r7IrZao, reason: not valid java name */
    public static final List<ULong> m3006takeLastr7IrZao(long[] takeLast, int i) {
        Intrinsics.checkNotNullParameter(takeLast, "$this$takeLast");
        if (i >= 0) {
            if (i == 0) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(takeLast);
            if (i >= iM2101getSizeimpl) {
                return CollectionsKt___CollectionsKt.toList(ULongArray.m2093boximpl(takeLast));
            }
            if (i == 1) {
                return CollectionsKt__CollectionsJVMKt.listOf(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(takeLast, iM2101getSizeimpl - 1)));
            }
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = iM2101getSizeimpl - i; i2 < iM2101getSizeimpl; i2++) {
                arrayList.add(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(takeLast, i2)));
            }
            return arrayList;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested element count ");
        sb.append(i);
        sb.append(" is less than zero.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* renamed from: zip-F7u83W8, reason: not valid java name */
    public static final <R> List<Pair<ULong, R>> m3030zipF7u83W8(long[] zip, Iterable<? extends R> other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(zip);
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(other, 10), iM2101getSizeimpl));
        int i = 0;
        for (R r : other) {
            if (i >= iM2101getSizeimpl) {
                break;
            }
            arrayList.add(TuplesKt.to(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(zip, i)), r));
            i++;
        }
        return arrayList;
    }

    /* renamed from: zip-HwE9HBo, reason: not valid java name */
    public static final <R> List<Pair<UInt, R>> m3031zipHwE9HBo(int[] zip, Iterable<? extends R> other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(zip);
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(other, 10), iM2022getSizeimpl));
        int i = 0;
        for (R r : other) {
            if (i >= iM2022getSizeimpl) {
                break;
            }
            arrayList.add(TuplesKt.to(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(zip, i)), r));
            i++;
        }
        return arrayList;
    }

    /* renamed from: zip-JGPC0-M, reason: not valid java name */
    public static final <R> List<Pair<UShort, R>> m3033zipJGPC0M(short[] zip, Iterable<? extends R> other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(zip);
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(other, 10), iM2206getSizeimpl));
        int i = 0;
        for (R r : other) {
            if (i >= iM2206getSizeimpl) {
                break;
            }
            arrayList.add(TuplesKt.to(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(zip, i)), r));
            i++;
        }
        return arrayList;
    }

    /* renamed from: zip-JQknh5Q, reason: not valid java name */
    public static final <R> List<Pair<UByte, R>> m3034zipJQknh5Q(byte[] zip, Iterable<? extends R> other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(zip);
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(other, 10), iM1943getSizeimpl));
        int i = 0;
        for (R r : other) {
            if (i >= iM1943getSizeimpl) {
                break;
            }
            arrayList.add(TuplesKt.to(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(zip, i)), r));
            i++;
        }
        return arrayList;
    }

    /* renamed from: maxByOrThrow-U, reason: not valid java name */
    public static final <R extends Comparable<? super R>> short m2690maxByOrThrowU(short[] maxBy, Function1<? super UShort, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxBy, "$this$maxBy");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UShortArray.m2208isEmptyimpl(maxBy)) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(maxBy, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxBy);
            if (lastIndex == 0) {
                return sM2205getMh2AYeg;
            }
            R rInvoke = selector.invoke(UShort.m2141boximpl(sM2205getMh2AYeg));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM2205getMh2AYeg2 = UShortArray.m2205getMh2AYeg(maxBy, i);
                    R rInvoke2 = selector.invoke(UShort.m2141boximpl(sM2205getMh2AYeg2));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        sM2205getMh2AYeg = sM2205getMh2AYeg2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return sM2205getMh2AYeg;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: maxOf-JOV_ifY, reason: not valid java name */
    public static final <R extends Comparable<? super R>> R m2693maxOfJOV_ifY(byte[] maxOf, Function1<? super UByte, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxOf, "$this$maxOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UByteArray.m1945isEmptyimpl(maxOf)) {
            R rInvoke = selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(maxOf, 0)));
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(maxOf, i)));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: maxOf-MShoTSo, reason: not valid java name */
    public static final float m2695maxOfMShoTSo(long[] maxOf, Function1<? super ULong, Float> selector) {
        Intrinsics.checkNotNullParameter(maxOf, "$this$maxOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!ULongArray.m2103isEmptyimpl(maxOf)) {
            float fFloatValue = selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(maxOf, 0))).floatValue();
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(maxOf, i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: maxOf-jgv0xPQ, reason: not valid java name */
    public static final <R extends Comparable<? super R>> R m2699maxOfjgv0xPQ(int[] maxOf, Function1<? super UInt, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxOf, "$this$maxOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UIntArray.m2024isEmptyimpl(maxOf)) {
            R rInvoke = selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(maxOf, 0)));
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(maxOf, i)));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: maxOf-xTcfx_M, reason: not valid java name */
    public static final <R extends Comparable<? super R>> R m2702maxOfxTcfx_M(short[] maxOf, Function1<? super UShort, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxOf, "$this$maxOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UShortArray.m2208isEmptyimpl(maxOf)) {
            R rInvoke = selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(maxOf, 0)));
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(maxOf, i)));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: maxOfOrNull-JOV_ifY, reason: not valid java name */
    public static final <R extends Comparable<? super R>> R m2703maxOfOrNullJOV_ifY(byte[] maxOfOrNull, Function1<? super UByte, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxOfOrNull, "$this$maxOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UByteArray.m1945isEmptyimpl(maxOfOrNull)) {
            return null;
        }
        R rInvoke = selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(maxOfOrNull, 0)));
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(maxOfOrNull, i)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    /* renamed from: maxOfOrNull-MShoTSo, reason: not valid java name */
    public static final Float m2708maxOfOrNullMShoTSo(long[] maxOfOrNull, Function1<? super ULong, Float> selector) {
        Intrinsics.checkNotNullParameter(maxOfOrNull, "$this$maxOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (ULongArray.m2103isEmptyimpl(maxOfOrNull)) {
            return null;
        }
        float fFloatValue = selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(maxOfOrNull, 0))).floatValue();
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(maxOfOrNull, i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    /* renamed from: maxOfOrNull-jgv0xPQ, reason: not valid java name */
    public static final <R extends Comparable<? super R>> R m2709maxOfOrNulljgv0xPQ(int[] maxOfOrNull, Function1<? super UInt, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxOfOrNull, "$this$maxOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UIntArray.m2024isEmptyimpl(maxOfOrNull)) {
            return null;
        }
        R rInvoke = selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(maxOfOrNull, 0)));
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(maxOfOrNull, i)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    /* renamed from: maxOfOrNull-xTcfx_M, reason: not valid java name */
    public static final <R extends Comparable<? super R>> R m2712maxOfOrNullxTcfx_M(short[] maxOfOrNull, Function1<? super UShort, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxOfOrNull, "$this$maxOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UShortArray.m2208isEmptyimpl(maxOfOrNull)) {
            return null;
        }
        R rInvoke = selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(maxOfOrNull, 0)));
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(maxOfOrNull, i)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    /* renamed from: maxWithOrThrow-U, reason: not valid java name */
    public static final int m2736maxWithOrThrowU(int[] maxWith, Comparator<? super UInt> comparator) {
        Intrinsics.checkNotNullParameter(maxWith, "$this$maxWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (!UIntArray.m2024isEmptyimpl(maxWith)) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(maxWith, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxWith);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int iM2021getpVg5ArA2 = UIntArray.m2021getpVg5ArA(maxWith, i);
                    if (comparator.compare(UInt.m1955boximpl(iM2021getpVg5ArA), UInt.m1955boximpl(iM2021getpVg5ArA2)) < 0) {
                        iM2021getpVg5ArA = iM2021getpVg5ArA2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return iM2021getpVg5ArA;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minByOrThrow-U, reason: not valid java name */
    public static final <R extends Comparable<? super R>> short m2746minByOrThrowU(short[] minBy, Function1<? super UShort, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minBy, "$this$minBy");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UShortArray.m2208isEmptyimpl(minBy)) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(minBy, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minBy);
            if (lastIndex == 0) {
                return sM2205getMh2AYeg;
            }
            R rInvoke = selector.invoke(UShort.m2141boximpl(sM2205getMh2AYeg));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM2205getMh2AYeg2 = UShortArray.m2205getMh2AYeg(minBy, i);
                    R rInvoke2 = selector.invoke(UShort.m2141boximpl(sM2205getMh2AYeg2));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        sM2205getMh2AYeg = sM2205getMh2AYeg2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return sM2205getMh2AYeg;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOf-JOV_ifY, reason: not valid java name */
    public static final <R extends Comparable<? super R>> R m2749minOfJOV_ifY(byte[] minOf, Function1<? super UByte, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minOf, "$this$minOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UByteArray.m1945isEmptyimpl(minOf)) {
            R rInvoke = selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(minOf, 0)));
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(minOf, i)));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOf-MShoTSo, reason: not valid java name */
    public static final float m2751minOfMShoTSo(long[] minOf, Function1<? super ULong, Float> selector) {
        Intrinsics.checkNotNullParameter(minOf, "$this$minOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!ULongArray.m2103isEmptyimpl(minOf)) {
            float fFloatValue = selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(minOf, 0))).floatValue();
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(minOf, i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOf-jgv0xPQ, reason: not valid java name */
    public static final <R extends Comparable<? super R>> R m2755minOfjgv0xPQ(int[] minOf, Function1<? super UInt, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minOf, "$this$minOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UIntArray.m2024isEmptyimpl(minOf)) {
            R rInvoke = selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(minOf, 0)));
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(minOf, i)));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOf-xTcfx_M, reason: not valid java name */
    public static final <R extends Comparable<? super R>> R m2758minOfxTcfx_M(short[] minOf, Function1<? super UShort, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minOf, "$this$minOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UShortArray.m2208isEmptyimpl(minOf)) {
            R rInvoke = selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(minOf, 0)));
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(minOf, i)));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOfOrNull-JOV_ifY, reason: not valid java name */
    public static final <R extends Comparable<? super R>> R m2759minOfOrNullJOV_ifY(byte[] minOfOrNull, Function1<? super UByte, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minOfOrNull, "$this$minOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UByteArray.m1945isEmptyimpl(minOfOrNull)) {
            return null;
        }
        R rInvoke = selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(minOfOrNull, 0)));
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(minOfOrNull, i)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    /* renamed from: minOfOrNull-MShoTSo, reason: not valid java name */
    public static final Float m2764minOfOrNullMShoTSo(long[] minOfOrNull, Function1<? super ULong, Float> selector) {
        Intrinsics.checkNotNullParameter(minOfOrNull, "$this$minOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (ULongArray.m2103isEmptyimpl(minOfOrNull)) {
            return null;
        }
        float fFloatValue = selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(minOfOrNull, 0))).floatValue();
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(minOfOrNull, i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    /* renamed from: minOfOrNull-jgv0xPQ, reason: not valid java name */
    public static final <R extends Comparable<? super R>> R m2765minOfOrNulljgv0xPQ(int[] minOfOrNull, Function1<? super UInt, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minOfOrNull, "$this$minOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UIntArray.m2024isEmptyimpl(minOfOrNull)) {
            return null;
        }
        R rInvoke = selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(minOfOrNull, 0)));
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(minOfOrNull, i)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    /* renamed from: minOfOrNull-xTcfx_M, reason: not valid java name */
    public static final <R extends Comparable<? super R>> R m2768minOfOrNullxTcfx_M(short[] minOfOrNull, Function1<? super UShort, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minOfOrNull, "$this$minOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UShortArray.m2208isEmptyimpl(minOfOrNull)) {
            return null;
        }
        R rInvoke = selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(minOfOrNull, 0)));
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(minOfOrNull, i)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    /* renamed from: minWithOrThrow-U, reason: not valid java name */
    public static final int m2792minWithOrThrowU(int[] minWith, Comparator<? super UInt> comparator) {
        Intrinsics.checkNotNullParameter(minWith, "$this$minWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (!UIntArray.m2024isEmptyimpl(minWith)) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(minWith, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minWith);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int iM2021getpVg5ArA2 = UIntArray.m2021getpVg5ArA(minWith, i);
                    if (comparator.compare(UInt.m1955boximpl(iM2021getpVg5ArA), UInt.m1955boximpl(iM2021getpVg5ArA2)) > 0) {
                        iM2021getpVg5ArA = iM2021getpVg5ArA2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return iM2021getpVg5ArA;
        }
        throw new NoSuchElementException();
    }

    public static final double sumOfDouble(byte[] sumOf, Function1<? super UByte, Double> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(sumOf);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            dDoubleValue += selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(sumOf, i))).doubleValue();
        }
        return dDoubleValue;
    }

    public static final int sumOfInt(short[] sumOf, Function1<? super UShort, Integer> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(sumOf);
        int iIntValue = 0;
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            iIntValue += selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(sumOf, i))).intValue();
        }
        return iIntValue;
    }

    public static final long sumOfLong(byte[] sumOf, Function1<? super UByte, Long> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(sumOf);
        long jLongValue = 0;
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            jLongValue += selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(sumOf, i))).longValue();
        }
        return jLongValue;
    }

    public static final int sumOfUInt(short[] sumOf, Function1<? super UShort, UInt> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        UInt.m1961constructorimpl(0);
        int iM2013unboximpl = 0;
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(sumOf);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            iM2013unboximpl += selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(sumOf, i))).m2013unboximpl();
            UInt.m1961constructorimpl(iM2013unboximpl);
        }
        return iM2013unboximpl;
    }

    public static final long sumOfULong(int[] sumOf, Function1<? super UInt, ULong> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        long jM2092unboximpl = 0;
        ULong.m2040constructorimpl(0L);
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(sumOf);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            jM2092unboximpl += selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(sumOf, i))).m2092unboximpl();
            ULong.m2040constructorimpl(jM2092unboximpl);
        }
        return jM2092unboximpl;
    }

    /* renamed from: maxByOrThrow-U, reason: not valid java name */
    public static final <R extends Comparable<? super R>> byte m2687maxByOrThrowU(byte[] maxBy, Function1<? super UByte, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxBy, "$this$maxBy");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UByteArray.m1945isEmptyimpl(maxBy)) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(maxBy, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxBy);
            if (lastIndex == 0) {
                return bM1942getw2LRezQ;
            }
            R rInvoke = selector.invoke(UByte.m1878boximpl(bM1942getw2LRezQ));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM1942getw2LRezQ2 = UByteArray.m1942getw2LRezQ(maxBy, i);
                    R rInvoke2 = selector.invoke(UByte.m1878boximpl(bM1942getw2LRezQ2));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        bM1942getw2LRezQ = bM1942getw2LRezQ2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return bM1942getw2LRezQ;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: maxOf-JOV_ifY, reason: not valid java name */
    public static final double m2691maxOfJOV_ifY(byte[] maxOf, Function1<? super UByte, Double> selector) {
        Intrinsics.checkNotNullParameter(maxOf, "$this$maxOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UByteArray.m1945isEmptyimpl(maxOf)) {
            double dDoubleValue = selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(maxOf, 0))).doubleValue();
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.max(dDoubleValue, selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(maxOf, i))).doubleValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: maxOf-MShoTSo, reason: not valid java name */
    public static final double m2694maxOfMShoTSo(long[] maxOf, Function1<? super ULong, Double> selector) {
        Intrinsics.checkNotNullParameter(maxOf, "$this$maxOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!ULongArray.m2103isEmptyimpl(maxOf)) {
            double dDoubleValue = selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(maxOf, 0))).doubleValue();
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.max(dDoubleValue, selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(maxOf, i))).doubleValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: maxOf-jgv0xPQ, reason: not valid java name */
    public static final double m2697maxOfjgv0xPQ(int[] maxOf, Function1<? super UInt, Double> selector) {
        Intrinsics.checkNotNullParameter(maxOf, "$this$maxOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UIntArray.m2024isEmptyimpl(maxOf)) {
            double dDoubleValue = selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(maxOf, 0))).doubleValue();
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.max(dDoubleValue, selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(maxOf, i))).doubleValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: maxOf-xTcfx_M, reason: not valid java name */
    public static final double m2700maxOfxTcfx_M(short[] maxOf, Function1<? super UShort, Double> selector) {
        Intrinsics.checkNotNullParameter(maxOf, "$this$maxOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UShortArray.m2208isEmptyimpl(maxOf)) {
            double dDoubleValue = selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(maxOf, 0))).doubleValue();
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.max(dDoubleValue, selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(maxOf, i))).doubleValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: maxOfOrNull-JOV_ifY, reason: not valid java name */
    public static final Double m2704maxOfOrNullJOV_ifY(byte[] maxOfOrNull, Function1<? super UByte, Double> selector) {
        Intrinsics.checkNotNullParameter(maxOfOrNull, "$this$maxOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UByteArray.m1945isEmptyimpl(maxOfOrNull)) {
            return null;
        }
        double dDoubleValue = selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(maxOfOrNull, 0))).doubleValue();
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(maxOfOrNull, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    /* renamed from: maxOfOrNull-MShoTSo, reason: not valid java name */
    public static final Double m2707maxOfOrNullMShoTSo(long[] maxOfOrNull, Function1<? super ULong, Double> selector) {
        Intrinsics.checkNotNullParameter(maxOfOrNull, "$this$maxOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (ULongArray.m2103isEmptyimpl(maxOfOrNull)) {
            return null;
        }
        double dDoubleValue = selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(maxOfOrNull, 0))).doubleValue();
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(maxOfOrNull, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    /* renamed from: maxOfOrNull-jgv0xPQ, reason: not valid java name */
    public static final Double m2710maxOfOrNulljgv0xPQ(int[] maxOfOrNull, Function1<? super UInt, Double> selector) {
        Intrinsics.checkNotNullParameter(maxOfOrNull, "$this$maxOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UIntArray.m2024isEmptyimpl(maxOfOrNull)) {
            return null;
        }
        double dDoubleValue = selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(maxOfOrNull, 0))).doubleValue();
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(maxOfOrNull, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    /* renamed from: maxOfOrNull-xTcfx_M, reason: not valid java name */
    public static final Double m2713maxOfOrNullxTcfx_M(short[] maxOfOrNull, Function1<? super UShort, Double> selector) {
        Intrinsics.checkNotNullParameter(maxOfOrNull, "$this$maxOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UShortArray.m2208isEmptyimpl(maxOfOrNull)) {
            return null;
        }
        double dDoubleValue = selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(maxOfOrNull, 0))).doubleValue();
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(maxOfOrNull, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    /* renamed from: maxWithOrThrow-U, reason: not valid java name */
    public static final long m2737maxWithOrThrowU(long[] maxWith, Comparator<? super ULong> comparator) {
        Intrinsics.checkNotNullParameter(maxWith, "$this$maxWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (!ULongArray.m2103isEmptyimpl(maxWith)) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(maxWith, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxWith);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM2100getsVKNKU2 = ULongArray.m2100getsVKNKU(maxWith, i);
                    if (comparator.compare(ULong.m2034boximpl(jM2100getsVKNKU), ULong.m2034boximpl(jM2100getsVKNKU2)) < 0) {
                        jM2100getsVKNKU = jM2100getsVKNKU2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return jM2100getsVKNKU;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minByOrThrow-U, reason: not valid java name */
    public static final <R extends Comparable<? super R>> byte m2743minByOrThrowU(byte[] minBy, Function1<? super UByte, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minBy, "$this$minBy");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UByteArray.m1945isEmptyimpl(minBy)) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(minBy, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minBy);
            if (lastIndex == 0) {
                return bM1942getw2LRezQ;
            }
            R rInvoke = selector.invoke(UByte.m1878boximpl(bM1942getw2LRezQ));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM1942getw2LRezQ2 = UByteArray.m1942getw2LRezQ(minBy, i);
                    R rInvoke2 = selector.invoke(UByte.m1878boximpl(bM1942getw2LRezQ2));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        bM1942getw2LRezQ = bM1942getw2LRezQ2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return bM1942getw2LRezQ;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOf-JOV_ifY, reason: not valid java name */
    public static final double m2747minOfJOV_ifY(byte[] minOf, Function1<? super UByte, Double> selector) {
        Intrinsics.checkNotNullParameter(minOf, "$this$minOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UByteArray.m1945isEmptyimpl(minOf)) {
            double dDoubleValue = selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(minOf, 0))).doubleValue();
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.min(dDoubleValue, selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(minOf, i))).doubleValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOf-MShoTSo, reason: not valid java name */
    public static final double m2750minOfMShoTSo(long[] minOf, Function1<? super ULong, Double> selector) {
        Intrinsics.checkNotNullParameter(minOf, "$this$minOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!ULongArray.m2103isEmptyimpl(minOf)) {
            double dDoubleValue = selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(minOf, 0))).doubleValue();
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.min(dDoubleValue, selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(minOf, i))).doubleValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOf-jgv0xPQ, reason: not valid java name */
    public static final double m2753minOfjgv0xPQ(int[] minOf, Function1<? super UInt, Double> selector) {
        Intrinsics.checkNotNullParameter(minOf, "$this$minOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UIntArray.m2024isEmptyimpl(minOf)) {
            double dDoubleValue = selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(minOf, 0))).doubleValue();
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.min(dDoubleValue, selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(minOf, i))).doubleValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOf-xTcfx_M, reason: not valid java name */
    public static final double m2756minOfxTcfx_M(short[] minOf, Function1<? super UShort, Double> selector) {
        Intrinsics.checkNotNullParameter(minOf, "$this$minOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UShortArray.m2208isEmptyimpl(minOf)) {
            double dDoubleValue = selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(minOf, 0))).doubleValue();
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOf);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = Math.min(dDoubleValue, selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(minOf, i))).doubleValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return dDoubleValue;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minOfOrNull-JOV_ifY, reason: not valid java name */
    public static final Double m2760minOfOrNullJOV_ifY(byte[] minOfOrNull, Function1<? super UByte, Double> selector) {
        Intrinsics.checkNotNullParameter(minOfOrNull, "$this$minOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UByteArray.m1945isEmptyimpl(minOfOrNull)) {
            return null;
        }
        double dDoubleValue = selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(minOfOrNull, 0))).doubleValue();
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(minOfOrNull, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    /* renamed from: minOfOrNull-MShoTSo, reason: not valid java name */
    public static final Double m2763minOfOrNullMShoTSo(long[] minOfOrNull, Function1<? super ULong, Double> selector) {
        Intrinsics.checkNotNullParameter(minOfOrNull, "$this$minOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (ULongArray.m2103isEmptyimpl(minOfOrNull)) {
            return null;
        }
        double dDoubleValue = selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(minOfOrNull, 0))).doubleValue();
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(minOfOrNull, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    /* renamed from: minOfOrNull-jgv0xPQ, reason: not valid java name */
    public static final Double m2766minOfOrNulljgv0xPQ(int[] minOfOrNull, Function1<? super UInt, Double> selector) {
        Intrinsics.checkNotNullParameter(minOfOrNull, "$this$minOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UIntArray.m2024isEmptyimpl(minOfOrNull)) {
            return null;
        }
        double dDoubleValue = selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(minOfOrNull, 0))).doubleValue();
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(minOfOrNull, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    /* renamed from: minOfOrNull-xTcfx_M, reason: not valid java name */
    public static final Double m2769minOfOrNullxTcfx_M(short[] minOfOrNull, Function1<? super UShort, Double> selector) {
        Intrinsics.checkNotNullParameter(minOfOrNull, "$this$minOfOrNull");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UShortArray.m2208isEmptyimpl(minOfOrNull)) {
            return null;
        }
        double dDoubleValue = selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(minOfOrNull, 0))).doubleValue();
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(minOfOrNull, i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    /* renamed from: minWithOrThrow-U, reason: not valid java name */
    public static final long m2793minWithOrThrowU(long[] minWith, Comparator<? super ULong> comparator) {
        Intrinsics.checkNotNullParameter(minWith, "$this$minWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (!ULongArray.m2103isEmptyimpl(minWith)) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(minWith, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minWith);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM2100getsVKNKU2 = ULongArray.m2100getsVKNKU(minWith, i);
                    if (comparator.compare(ULong.m2034boximpl(jM2100getsVKNKU), ULong.m2034boximpl(jM2100getsVKNKU2)) > 0) {
                        jM2100getsVKNKU = jM2100getsVKNKU2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return jM2100getsVKNKU;
        }
        throw new NoSuchElementException();
    }

    public static final double sumOfDouble(int[] sumOf, Function1<? super UInt, Double> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(sumOf);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            dDoubleValue += selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(sumOf, i))).doubleValue();
        }
        return dDoubleValue;
    }

    public static final int sumOfInt(long[] sumOf, Function1<? super ULong, Integer> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(sumOf);
        int iIntValue = 0;
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            iIntValue += selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(sumOf, i))).intValue();
        }
        return iIntValue;
    }

    public static final long sumOfLong(int[] sumOf, Function1<? super UInt, Long> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(sumOf);
        long jLongValue = 0;
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            jLongValue += selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(sumOf, i))).longValue();
        }
        return jLongValue;
    }

    public static final int sumOfUInt(long[] sumOf, Function1<? super ULong, UInt> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        UInt.m1961constructorimpl(0);
        int iM2013unboximpl = 0;
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(sumOf);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            iM2013unboximpl += selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(sumOf, i))).m2013unboximpl();
            UInt.m1961constructorimpl(iM2013unboximpl);
        }
        return iM2013unboximpl;
    }

    public static final long sumOfULong(long[] sumOf, Function1<? super ULong, ULong> selector) {
        Intrinsics.checkNotNullParameter(sumOf, "$this$sumOf");
        Intrinsics.checkNotNullParameter(selector, "selector");
        long jM2092unboximpl = 0;
        ULong.m2040constructorimpl(0L);
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(sumOf);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            jM2092unboximpl += selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(sumOf, i))).m2092unboximpl();
            ULong.m2040constructorimpl(jM2092unboximpl);
        }
        return jM2092unboximpl;
    }

    /* renamed from: maxByOrThrow-U, reason: not valid java name */
    public static final <R extends Comparable<? super R>> int m2688maxByOrThrowU(int[] maxBy, Function1<? super UInt, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxBy, "$this$maxBy");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UIntArray.m2024isEmptyimpl(maxBy)) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(maxBy, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxBy);
            if (lastIndex == 0) {
                return iM2021getpVg5ArA;
            }
            R rInvoke = selector.invoke(UInt.m1955boximpl(iM2021getpVg5ArA));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int iM2021getpVg5ArA2 = UIntArray.m2021getpVg5ArA(maxBy, i);
                    R rInvoke2 = selector.invoke(UInt.m1955boximpl(iM2021getpVg5ArA2));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        iM2021getpVg5ArA = iM2021getpVg5ArA2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return iM2021getpVg5ArA;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: minByOrThrow-U, reason: not valid java name */
    public static final <R extends Comparable<? super R>> int m2744minByOrThrowU(int[] minBy, Function1<? super UInt, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minBy, "$this$minBy");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UIntArray.m2024isEmptyimpl(minBy)) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(minBy, 0);
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minBy);
            if (lastIndex == 0) {
                return iM2021getpVg5ArA;
            }
            R rInvoke = selector.invoke(UInt.m1955boximpl(iM2021getpVg5ArA));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int iM2021getpVg5ArA2 = UIntArray.m2021getpVg5ArA(minBy, i);
                    R rInvoke2 = selector.invoke(UInt.m1955boximpl(iM2021getpVg5ArA2));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        iM2021getpVg5ArA = iM2021getpVg5ArA2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return iM2021getpVg5ArA;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: reverse--nroSd4, reason: not valid java name */
    public static final void m2872reversenroSd4(long[] reverse, int i, int i2) {
        Intrinsics.checkNotNullParameter(reverse, "$this$reverse");
        ArraysKt___ArraysKt.reverse(reverse, i, i2);
    }

    /* renamed from: reverse-4UcCI2c, reason: not valid java name */
    public static final void m2873reverse4UcCI2c(byte[] reverse, int i, int i2) {
        Intrinsics.checkNotNullParameter(reverse, "$this$reverse");
        ArraysKt___ArraysKt.reverse(reverse, i, i2);
    }

    /* renamed from: reverse-Aa5vz7o, reason: not valid java name */
    public static final void m2874reverseAa5vz7o(short[] reverse, int i, int i2) {
        Intrinsics.checkNotNullParameter(reverse, "$this$reverse");
        ArraysKt___ArraysKt.reverse(reverse, i, i2);
    }

    /* renamed from: reverse-oBK06Vg, reason: not valid java name */
    public static final void m2877reverseoBK06Vg(int[] reverse, int i, int i2) {
        Intrinsics.checkNotNullParameter(reverse, "$this$reverse");
        ArraysKt___ArraysKt.reverse(reverse, i, i2);
    }

    /* renamed from: sortDescending--nroSd4, reason: not valid java name */
    public static final void m2964sortDescendingnroSd4(long[] sortDescending, int i, int i2) {
        Intrinsics.checkNotNullParameter(sortDescending, "$this$sortDescending");
        m2952sortnroSd4(sortDescending, i, i2);
        ArraysKt___ArraysKt.reverse(sortDescending, i, i2);
    }

    /* renamed from: sortDescending-4UcCI2c, reason: not valid java name */
    public static final void m2965sortDescending4UcCI2c(byte[] sortDescending, int i, int i2) {
        Intrinsics.checkNotNullParameter(sortDescending, "$this$sortDescending");
        m2954sort4UcCI2c(sortDescending, i, i2);
        ArraysKt___ArraysKt.reverse(sortDescending, i, i2);
    }

    /* renamed from: sortDescending-Aa5vz7o, reason: not valid java name */
    public static final void m2966sortDescendingAa5vz7o(short[] sortDescending, int i, int i2) {
        Intrinsics.checkNotNullParameter(sortDescending, "$this$sortDescending");
        m2956sortAa5vz7o(sortDescending, i, i2);
        ArraysKt___ArraysKt.reverse(sortDescending, i, i2);
    }

    /* renamed from: sortDescending-oBK06Vg, reason: not valid java name */
    public static final void m2969sortDescendingoBK06Vg(int[] sortDescending, int i, int i2) {
        Intrinsics.checkNotNullParameter(sortDescending, "$this$sortDescending");
        m2960sortoBK06Vg(sortDescending, i, i2);
        ArraysKt___ArraysKt.reverse(sortDescending, i, i2);
    }

    /* renamed from: sort--nroSd4, reason: not valid java name */
    public static final void m2952sortnroSd4(long[] sort, int i, int i2) {
        Intrinsics.checkNotNullParameter(sort, "$this$sort");
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, ULongArray.m2101getSizeimpl(sort));
        UArraySortingKt.m2334sortArraynroSd4(sort, i, i2);
    }

    /* renamed from: sort-4UcCI2c, reason: not valid java name */
    public static final void m2954sort4UcCI2c(byte[] sort, int i, int i2) {
        Intrinsics.checkNotNullParameter(sort, "$this$sort");
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, UByteArray.m1943getSizeimpl(sort));
        UArraySortingKt.m2335sortArray4UcCI2c(sort, i, i2);
    }

    /* renamed from: sort-Aa5vz7o, reason: not valid java name */
    public static final void m2956sortAa5vz7o(short[] sort, int i, int i2) {
        Intrinsics.checkNotNullParameter(sort, "$this$sort");
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, UShortArray.m2206getSizeimpl(sort));
        UArraySortingKt.m2336sortArrayAa5vz7o(sort, i, i2);
    }

    /* renamed from: sort-oBK06Vg, reason: not valid java name */
    public static final void m2960sortoBK06Vg(int[] sort, int i, int i2) {
        Intrinsics.checkNotNullParameter(sort, "$this$sort");
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, UIntArray.m2022getSizeimpl(sort));
        UArraySortingKt.m2337sortArrayoBK06Vg(sort, i, i2);
    }

    /* renamed from: associateWithTo-4D70W2E, reason: not valid java name */
    public static final <V, M extends Map<? super UInt, ? super V>> M m2415associateWithTo4D70W2E(int[] associateWithTo, M destination, Function1<? super UInt, ? extends V> valueSelector) {
        Intrinsics.checkNotNullParameter(associateWithTo, "$this$associateWithTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(valueSelector, "valueSelector");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(associateWithTo);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(associateWithTo, i);
            destination.put(UInt.m1955boximpl(iM2021getpVg5ArA), valueSelector.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)));
        }
        return destination;
    }

    /* renamed from: associateWithTo-H21X9dk, reason: not valid java name */
    public static final <V, M extends Map<? super UByte, ? super V>> M m2416associateWithToH21X9dk(byte[] associateWithTo, M destination, Function1<? super UByte, ? extends V> valueSelector) {
        Intrinsics.checkNotNullParameter(associateWithTo, "$this$associateWithTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(valueSelector, "valueSelector");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(associateWithTo);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(associateWithTo, i);
            destination.put(UByte.m1878boximpl(bM1942getw2LRezQ), valueSelector.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)));
        }
        return destination;
    }

    /* renamed from: associateWithTo-X6OPwNk, reason: not valid java name */
    public static final <V, M extends Map<? super ULong, ? super V>> M m2417associateWithToX6OPwNk(long[] associateWithTo, M destination, Function1<? super ULong, ? extends V> valueSelector) {
        Intrinsics.checkNotNullParameter(associateWithTo, "$this$associateWithTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(valueSelector, "valueSelector");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(associateWithTo);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(associateWithTo, i);
            destination.put(ULong.m2034boximpl(jM2100getsVKNKU), valueSelector.invoke(ULong.m2034boximpl(jM2100getsVKNKU)));
        }
        return destination;
    }

    /* renamed from: associateWithTo-ciTST-8, reason: not valid java name */
    public static final <V, M extends Map<? super UShort, ? super V>> M m2418associateWithTociTST8(short[] associateWithTo, M destination, Function1<? super UShort, ? extends V> valueSelector) {
        Intrinsics.checkNotNullParameter(associateWithTo, "$this$associateWithTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(valueSelector, "valueSelector");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(associateWithTo);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(associateWithTo, i);
            destination.put(UShort.m2141boximpl(sM2205getMh2AYeg), valueSelector.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)));
        }
        return destination;
    }

    /* renamed from: copyOfRange--nroSd4, reason: not valid java name */
    public static final long[] m2467copyOfRangenroSd4(long[] copyOfRange, int i, int i2) {
        long[] jArrCopyOfRange;
        Intrinsics.checkNotNullParameter(copyOfRange, "$this$copyOfRange");
        if (PlatformImplementationsKt.apiVersionIsAtLeast(1, 3, 0)) {
            jArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(copyOfRange, i, i2);
        } else if (i2 <= copyOfRange.length) {
            jArrCopyOfRange = Arrays.copyOfRange(copyOfRange, i, i2);
            Intrinsics.checkNotNull(jArrCopyOfRange);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("toIndex: ");
            sb.append(i2);
            sb.append(", size: ");
            sb.append(copyOfRange.length);
            throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
        }
        ULongArray.m2095constructorimpl(jArrCopyOfRange);
        return jArrCopyOfRange;
    }

    /* renamed from: copyOfRange-4UcCI2c, reason: not valid java name */
    public static final byte[] m2468copyOfRange4UcCI2c(byte[] copyOfRange, int i, int i2) {
        byte[] bArrCopyOfRange;
        Intrinsics.checkNotNullParameter(copyOfRange, "$this$copyOfRange");
        if (PlatformImplementationsKt.apiVersionIsAtLeast(1, 3, 0)) {
            bArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(copyOfRange, i, i2);
        } else if (i2 <= copyOfRange.length) {
            bArrCopyOfRange = Arrays.copyOfRange(copyOfRange, i, i2);
            Intrinsics.checkNotNull(bArrCopyOfRange);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("toIndex: ");
            sb.append(i2);
            sb.append(", size: ");
            sb.append(copyOfRange.length);
            throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
        }
        UByteArray.m1937constructorimpl(bArrCopyOfRange);
        return bArrCopyOfRange;
    }

    /* renamed from: copyOfRange-Aa5vz7o, reason: not valid java name */
    public static final short[] m2469copyOfRangeAa5vz7o(short[] copyOfRange, int i, int i2) {
        short[] sArrCopyOfRange;
        Intrinsics.checkNotNullParameter(copyOfRange, "$this$copyOfRange");
        if (PlatformImplementationsKt.apiVersionIsAtLeast(1, 3, 0)) {
            sArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(copyOfRange, i, i2);
        } else if (i2 <= copyOfRange.length) {
            sArrCopyOfRange = Arrays.copyOfRange(copyOfRange, i, i2);
            Intrinsics.checkNotNull(sArrCopyOfRange);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("toIndex: ");
            sb.append(i2);
            sb.append(", size: ");
            sb.append(copyOfRange.length);
            throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
        }
        UShortArray.m2200constructorimpl(sArrCopyOfRange);
        return sArrCopyOfRange;
    }

    /* renamed from: copyOfRange-oBK06Vg, reason: not valid java name */
    public static final int[] m2470copyOfRangeoBK06Vg(int[] copyOfRange, int i, int i2) {
        int[] iArrCopyOfRange;
        Intrinsics.checkNotNullParameter(copyOfRange, "$this$copyOfRange");
        if (PlatformImplementationsKt.apiVersionIsAtLeast(1, 3, 0)) {
            iArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(copyOfRange, i, i2);
        } else if (i2 <= copyOfRange.length) {
            iArrCopyOfRange = Arrays.copyOfRange(copyOfRange, i, i2);
            Intrinsics.checkNotNull(iArrCopyOfRange);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("toIndex: ");
            sb.append(i2);
            sb.append(", size: ");
            sb.append(copyOfRange.length);
            throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
        }
        UIntArray.m2016constructorimpl(iArrCopyOfRange);
        return iArrCopyOfRange;
    }

    /* renamed from: elementAtOrElse-CVVdw08, reason: not valid java name */
    public static final short m2491elementAtOrElseCVVdw08(short[] elementAtOrElse, int i, Function1<? super Integer, UShort> defaultValue) {
        Intrinsics.checkNotNullParameter(elementAtOrElse, "$this$elementAtOrElse");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (i >= 0 && i < UShortArray.m2206getSizeimpl(elementAtOrElse)) {
            return UShortArray.m2205getMh2AYeg(elementAtOrElse, i);
        }
        return defaultValue.invoke(Integer.valueOf(i)).m2197unboximpl();
    }

    /* renamed from: elementAtOrElse-QxvSvLU, reason: not valid java name */
    public static final int m2492elementAtOrElseQxvSvLU(int[] elementAtOrElse, int i, Function1<? super Integer, UInt> defaultValue) {
        Intrinsics.checkNotNullParameter(elementAtOrElse, "$this$elementAtOrElse");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (i >= 0 && i < UIntArray.m2022getSizeimpl(elementAtOrElse)) {
            return UIntArray.m2021getpVg5ArA(elementAtOrElse, i);
        }
        return defaultValue.invoke(Integer.valueOf(i)).m2013unboximpl();
    }

    /* renamed from: elementAtOrElse-Xw8i6dc, reason: not valid java name */
    public static final long m2493elementAtOrElseXw8i6dc(long[] elementAtOrElse, int i, Function1<? super Integer, ULong> defaultValue) {
        Intrinsics.checkNotNullParameter(elementAtOrElse, "$this$elementAtOrElse");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (i >= 0 && i < ULongArray.m2101getSizeimpl(elementAtOrElse)) {
            return ULongArray.m2100getsVKNKU(elementAtOrElse, i);
        }
        return defaultValue.invoke(Integer.valueOf(i)).m2092unboximpl();
    }

    /* renamed from: elementAtOrElse-cO-VybQ, reason: not valid java name */
    public static final byte m2494elementAtOrElsecOVybQ(byte[] elementAtOrElse, int i, Function1<? super Integer, UByte> defaultValue) {
        Intrinsics.checkNotNullParameter(elementAtOrElse, "$this$elementAtOrElse");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (i >= 0 && i < UByteArray.m1943getSizeimpl(elementAtOrElse)) {
            return UByteArray.m1942getw2LRezQ(elementAtOrElse, i);
        }
        return defaultValue.invoke(Integer.valueOf(i)).m1934unboximpl();
    }

    /* renamed from: filterIndexedTo--6EtJGI, reason: not valid java name */
    public static final <C extends Collection<? super UInt>> C m2515filterIndexedTo6EtJGI(int[] filterIndexedTo, C destination, Function2<? super Integer, ? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterIndexedTo, "$this$filterIndexedTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(filterIndexedTo);
        int i = 0;
        int i2 = 0;
        while (i < iM2022getSizeimpl) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(filterIndexedTo, i);
            int i3 = i2 + 1;
            if (predicate.invoke(Integer.valueOf(i2), UInt.m1955boximpl(iM2021getpVg5ArA)).booleanValue()) {
                destination.add(UInt.m1955boximpl(iM2021getpVg5ArA));
            }
            i++;
            i2 = i3;
        }
        return destination;
    }

    /* renamed from: filterIndexedTo-QqktQ3k, reason: not valid java name */
    public static final <C extends Collection<? super UShort>> C m2516filterIndexedToQqktQ3k(short[] filterIndexedTo, C destination, Function2<? super Integer, ? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterIndexedTo, "$this$filterIndexedTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(filterIndexedTo);
        int i = 0;
        int i2 = 0;
        while (i < iM2206getSizeimpl) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(filterIndexedTo, i);
            int i3 = i2 + 1;
            if (predicate.invoke(Integer.valueOf(i2), UShort.m2141boximpl(sM2205getMh2AYeg)).booleanValue()) {
                destination.add(UShort.m2141boximpl(sM2205getMh2AYeg));
            }
            i++;
            i2 = i3;
        }
        return destination;
    }

    /* renamed from: filterIndexedTo-eNpIKz8, reason: not valid java name */
    public static final <C extends Collection<? super UByte>> C m2517filterIndexedToeNpIKz8(byte[] filterIndexedTo, C destination, Function2<? super Integer, ? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterIndexedTo, "$this$filterIndexedTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(filterIndexedTo);
        int i = 0;
        int i2 = 0;
        while (i < iM1943getSizeimpl) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(filterIndexedTo, i);
            int i3 = i2 + 1;
            if (predicate.invoke(Integer.valueOf(i2), UByte.m1878boximpl(bM1942getw2LRezQ)).booleanValue()) {
                destination.add(UByte.m1878boximpl(bM1942getw2LRezQ));
            }
            i++;
            i2 = i3;
        }
        return destination;
    }

    /* renamed from: filterIndexedTo-pe2Q0Dw, reason: not valid java name */
    public static final <C extends Collection<? super ULong>> C m2518filterIndexedTope2Q0Dw(long[] filterIndexedTo, C destination, Function2<? super Integer, ? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterIndexedTo, "$this$filterIndexedTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(filterIndexedTo);
        int i = 0;
        int i2 = 0;
        while (i < iM2101getSizeimpl) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(filterIndexedTo, i);
            int i3 = i2 + 1;
            if (predicate.invoke(Integer.valueOf(i2), ULong.m2034boximpl(jM2100getsVKNKU)).booleanValue()) {
                destination.add(ULong.m2034boximpl(jM2100getsVKNKU));
            }
            i++;
            i2 = i3;
        }
        return destination;
    }

    /* renamed from: filterNotTo-HqK1JgA, reason: not valid java name */
    public static final <C extends Collection<? super ULong>> C m2523filterNotToHqK1JgA(long[] filterNotTo, C destination, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterNotTo, "$this$filterNotTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(filterNotTo);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(filterNotTo, i);
            if (!predicate.invoke(ULong.m2034boximpl(jM2100getsVKNKU)).booleanValue()) {
                destination.add(ULong.m2034boximpl(jM2100getsVKNKU));
            }
        }
        return destination;
    }

    /* renamed from: filterNotTo-oEOeDjA, reason: not valid java name */
    public static final <C extends Collection<? super UShort>> C m2524filterNotTooEOeDjA(short[] filterNotTo, C destination, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterNotTo, "$this$filterNotTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(filterNotTo);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(filterNotTo, i);
            if (!predicate.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)).booleanValue()) {
                destination.add(UShort.m2141boximpl(sM2205getMh2AYeg));
            }
        }
        return destination;
    }

    /* renamed from: filterNotTo-wU5IKMo, reason: not valid java name */
    public static final <C extends Collection<? super UInt>> C m2525filterNotTowU5IKMo(int[] filterNotTo, C destination, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterNotTo, "$this$filterNotTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(filterNotTo);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(filterNotTo, i);
            if (!predicate.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)).booleanValue()) {
                destination.add(UInt.m1955boximpl(iM2021getpVg5ArA));
            }
        }
        return destination;
    }

    /* renamed from: filterNotTo-wzUQCXU, reason: not valid java name */
    public static final <C extends Collection<? super UByte>> C m2526filterNotTowzUQCXU(byte[] filterNotTo, C destination, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterNotTo, "$this$filterNotTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(filterNotTo);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(filterNotTo, i);
            if (!predicate.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)).booleanValue()) {
                destination.add(UByte.m1878boximpl(bM1942getw2LRezQ));
            }
        }
        return destination;
    }

    /* renamed from: filterTo-HqK1JgA, reason: not valid java name */
    public static final <C extends Collection<? super ULong>> C m2527filterToHqK1JgA(long[] filterTo, C destination, Function1<? super ULong, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterTo, "$this$filterTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(filterTo);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(filterTo, i);
            if (predicate.invoke(ULong.m2034boximpl(jM2100getsVKNKU)).booleanValue()) {
                destination.add(ULong.m2034boximpl(jM2100getsVKNKU));
            }
        }
        return destination;
    }

    /* renamed from: filterTo-oEOeDjA, reason: not valid java name */
    public static final <C extends Collection<? super UShort>> C m2528filterTooEOeDjA(short[] filterTo, C destination, Function1<? super UShort, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterTo, "$this$filterTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(filterTo);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(filterTo, i);
            if (predicate.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)).booleanValue()) {
                destination.add(UShort.m2141boximpl(sM2205getMh2AYeg));
            }
        }
        return destination;
    }

    /* renamed from: filterTo-wU5IKMo, reason: not valid java name */
    public static final <C extends Collection<? super UInt>> C m2529filterTowU5IKMo(int[] filterTo, C destination, Function1<? super UInt, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterTo, "$this$filterTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(filterTo);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(filterTo, i);
            if (predicate.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)).booleanValue()) {
                destination.add(UInt.m1955boximpl(iM2021getpVg5ArA));
            }
        }
        return destination;
    }

    /* renamed from: filterTo-wzUQCXU, reason: not valid java name */
    public static final <C extends Collection<? super UByte>> C m2530filterTowzUQCXU(byte[] filterTo, C destination, Function1<? super UByte, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(filterTo, "$this$filterTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(filterTo);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(filterTo, i);
            if (predicate.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)).booleanValue()) {
                destination.add(UByte.m1878boximpl(bM1942getw2LRezQ));
            }
        }
        return destination;
    }

    /* renamed from: flatMapIndexedTo--6EtJGI, reason: not valid java name */
    public static final <R, C extends Collection<? super R>> C m2563flatMapIndexedTo6EtJGI(int[] flatMapIndexedTo, C destination, Function2<? super Integer, ? super UInt, ? extends Iterable<? extends R>> transform) {
        Intrinsics.checkNotNullParameter(flatMapIndexedTo, "$this$flatMapIndexedTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(flatMapIndexedTo);
        int i = 0;
        int i2 = 0;
        while (i < iM2022getSizeimpl) {
            CollectionsKt__MutableCollectionsKt.addAll(destination, transform.invoke(Integer.valueOf(i2), UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(flatMapIndexedTo, i))));
            i++;
            i2++;
        }
        return destination;
    }

    /* renamed from: flatMapIndexedTo-QqktQ3k, reason: not valid java name */
    public static final <R, C extends Collection<? super R>> C m2564flatMapIndexedToQqktQ3k(short[] flatMapIndexedTo, C destination, Function2<? super Integer, ? super UShort, ? extends Iterable<? extends R>> transform) {
        Intrinsics.checkNotNullParameter(flatMapIndexedTo, "$this$flatMapIndexedTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(flatMapIndexedTo);
        int i = 0;
        int i2 = 0;
        while (i < iM2206getSizeimpl) {
            CollectionsKt__MutableCollectionsKt.addAll(destination, transform.invoke(Integer.valueOf(i2), UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(flatMapIndexedTo, i))));
            i++;
            i2++;
        }
        return destination;
    }

    /* renamed from: flatMapIndexedTo-eNpIKz8, reason: not valid java name */
    public static final <R, C extends Collection<? super R>> C m2565flatMapIndexedToeNpIKz8(byte[] flatMapIndexedTo, C destination, Function2<? super Integer, ? super UByte, ? extends Iterable<? extends R>> transform) {
        Intrinsics.checkNotNullParameter(flatMapIndexedTo, "$this$flatMapIndexedTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(flatMapIndexedTo);
        int i = 0;
        int i2 = 0;
        while (i < iM1943getSizeimpl) {
            CollectionsKt__MutableCollectionsKt.addAll(destination, transform.invoke(Integer.valueOf(i2), UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(flatMapIndexedTo, i))));
            i++;
            i2++;
        }
        return destination;
    }

    /* renamed from: flatMapIndexedTo-pe2Q0Dw, reason: not valid java name */
    public static final <R, C extends Collection<? super R>> C m2566flatMapIndexedTope2Q0Dw(long[] flatMapIndexedTo, C destination, Function2<? super Integer, ? super ULong, ? extends Iterable<? extends R>> transform) {
        Intrinsics.checkNotNullParameter(flatMapIndexedTo, "$this$flatMapIndexedTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(flatMapIndexedTo);
        int i = 0;
        int i2 = 0;
        while (i < iM2101getSizeimpl) {
            int i3 = i2 + 1;
            CollectionsKt__MutableCollectionsKt.addAll(destination, transform.invoke(Integer.valueOf(i2), ULong.m2034boximpl(ULongArray.m2100getsVKNKU(flatMapIndexedTo, i))));
            i++;
            i2 = i3;
        }
        return destination;
    }

    /* renamed from: flatMapTo-HqK1JgA, reason: not valid java name */
    public static final <R, C extends Collection<? super R>> C m2567flatMapToHqK1JgA(long[] flatMapTo, C destination, Function1<? super ULong, ? extends Iterable<? extends R>> transform) {
        Intrinsics.checkNotNullParameter(flatMapTo, "$this$flatMapTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(flatMapTo);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            CollectionsKt__MutableCollectionsKt.addAll(destination, transform.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(flatMapTo, i))));
        }
        return destination;
    }

    /* renamed from: flatMapTo-oEOeDjA, reason: not valid java name */
    public static final <R, C extends Collection<? super R>> C m2568flatMapTooEOeDjA(short[] flatMapTo, C destination, Function1<? super UShort, ? extends Iterable<? extends R>> transform) {
        Intrinsics.checkNotNullParameter(flatMapTo, "$this$flatMapTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(flatMapTo);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            CollectionsKt__MutableCollectionsKt.addAll(destination, transform.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(flatMapTo, i))));
        }
        return destination;
    }

    /* renamed from: flatMapTo-wU5IKMo, reason: not valid java name */
    public static final <R, C extends Collection<? super R>> C m2569flatMapTowU5IKMo(int[] flatMapTo, C destination, Function1<? super UInt, ? extends Iterable<? extends R>> transform) {
        Intrinsics.checkNotNullParameter(flatMapTo, "$this$flatMapTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(flatMapTo);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            CollectionsKt__MutableCollectionsKt.addAll(destination, transform.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(flatMapTo, i))));
        }
        return destination;
    }

    /* renamed from: flatMapTo-wzUQCXU, reason: not valid java name */
    public static final <R, C extends Collection<? super R>> C m2570flatMapTowzUQCXU(byte[] flatMapTo, C destination, Function1<? super UByte, ? extends Iterable<? extends R>> transform) {
        Intrinsics.checkNotNullParameter(flatMapTo, "$this$flatMapTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(flatMapTo);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            CollectionsKt__MutableCollectionsKt.addAll(destination, transform.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(flatMapTo, i))));
        }
        return destination;
    }

    /* renamed from: fold-A8wKCXQ, reason: not valid java name */
    public static final <R> R m2571foldA8wKCXQ(long[] fold, R r, Function2<? super R, ? super ULong, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(fold, "$this$fold");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(fold);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            r = operation.invoke(r, ULong.m2034boximpl(ULongArray.m2100getsVKNKU(fold, i)));
        }
        return r;
    }

    /* renamed from: fold-yXmHNn8, reason: not valid java name */
    public static final <R> R m2572foldyXmHNn8(byte[] fold, R r, Function2<? super R, ? super UByte, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(fold, "$this$fold");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(fold);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            r = operation.invoke(r, UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(fold, i)));
        }
        return r;
    }

    /* renamed from: fold-zi1B2BA, reason: not valid java name */
    public static final <R> R m2573foldzi1B2BA(int[] fold, R r, Function2<? super R, ? super UInt, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(fold, "$this$fold");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(fold);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            r = operation.invoke(r, UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(fold, i)));
        }
        return r;
    }

    /* renamed from: fold-zww5nb8, reason: not valid java name */
    public static final <R> R m2574foldzww5nb8(short[] fold, R r, Function2<? super R, ? super UShort, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(fold, "$this$fold");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(fold);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            r = operation.invoke(r, UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(fold, i)));
        }
        return r;
    }

    /* renamed from: foldIndexed-3iWJZGE, reason: not valid java name */
    public static final <R> R m2575foldIndexed3iWJZGE(byte[] foldIndexed, R r, Function3<? super Integer, ? super R, ? super UByte, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(foldIndexed, "$this$foldIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(foldIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM1943getSizeimpl) {
            R r2 = r;
            r = operation.invoke(Integer.valueOf(i2), r2, UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(foldIndexed, i)));
            i++;
            i2++;
        }
        return r;
    }

    /* renamed from: foldIndexed-bzxtMww, reason: not valid java name */
    public static final <R> R m2576foldIndexedbzxtMww(short[] foldIndexed, R r, Function3<? super Integer, ? super R, ? super UShort, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(foldIndexed, "$this$foldIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(foldIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2206getSizeimpl) {
            R r2 = r;
            r = operation.invoke(Integer.valueOf(i2), r2, UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(foldIndexed, i)));
            i++;
            i2++;
        }
        return r;
    }

    /* renamed from: foldIndexed-mwnnOCs, reason: not valid java name */
    public static final <R> R m2577foldIndexedmwnnOCs(long[] foldIndexed, R r, Function3<? super Integer, ? super R, ? super ULong, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(foldIndexed, "$this$foldIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(foldIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2101getSizeimpl) {
            R r2 = r;
            r = operation.invoke(Integer.valueOf(i2), r2, ULong.m2034boximpl(ULongArray.m2100getsVKNKU(foldIndexed, i)));
            i++;
            i2++;
        }
        return r;
    }

    /* renamed from: foldIndexed-yVwIW0Q, reason: not valid java name */
    public static final <R> R m2578foldIndexedyVwIW0Q(int[] foldIndexed, R r, Function3<? super Integer, ? super R, ? super UInt, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(foldIndexed, "$this$foldIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(foldIndexed);
        int i = 0;
        int i2 = 0;
        while (i < iM2022getSizeimpl) {
            R r2 = r;
            r = operation.invoke(Integer.valueOf(i2), r2, UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(foldIndexed, i)));
            i++;
            i2++;
        }
        return r;
    }

    /* renamed from: foldRight-A8wKCXQ, reason: not valid java name */
    public static final <R> R m2579foldRightA8wKCXQ(long[] foldRight, R r, Function2<? super ULong, ? super R, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(foldRight, "$this$foldRight");
        Intrinsics.checkNotNullParameter(operation, "operation");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(foldRight); lastIndex >= 0; lastIndex--) {
            r = operation.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(foldRight, lastIndex)), r);
        }
        return r;
    }

    /* renamed from: foldRight-yXmHNn8, reason: not valid java name */
    public static final <R> R m2580foldRightyXmHNn8(byte[] foldRight, R r, Function2<? super UByte, ? super R, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(foldRight, "$this$foldRight");
        Intrinsics.checkNotNullParameter(operation, "operation");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(foldRight); lastIndex >= 0; lastIndex--) {
            r = operation.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(foldRight, lastIndex)), r);
        }
        return r;
    }

    /* renamed from: foldRight-zi1B2BA, reason: not valid java name */
    public static final <R> R m2581foldRightzi1B2BA(int[] foldRight, R r, Function2<? super UInt, ? super R, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(foldRight, "$this$foldRight");
        Intrinsics.checkNotNullParameter(operation, "operation");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(foldRight); lastIndex >= 0; lastIndex--) {
            r = operation.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(foldRight, lastIndex)), r);
        }
        return r;
    }

    /* renamed from: foldRight-zww5nb8, reason: not valid java name */
    public static final <R> R m2582foldRightzww5nb8(short[] foldRight, R r, Function2<? super UShort, ? super R, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(foldRight, "$this$foldRight");
        Intrinsics.checkNotNullParameter(operation, "operation");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(foldRight); lastIndex >= 0; lastIndex--) {
            r = operation.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(foldRight, lastIndex)), r);
        }
        return r;
    }

    /* renamed from: foldRightIndexed-3iWJZGE, reason: not valid java name */
    public static final <R> R m2583foldRightIndexed3iWJZGE(byte[] foldRightIndexed, R r, Function3<? super Integer, ? super UByte, ? super R, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(foldRightIndexed, "$this$foldRightIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(foldRightIndexed); lastIndex >= 0; lastIndex--) {
            r = operation.invoke(Integer.valueOf(lastIndex), UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(foldRightIndexed, lastIndex)), r);
        }
        return r;
    }

    /* renamed from: foldRightIndexed-bzxtMww, reason: not valid java name */
    public static final <R> R m2584foldRightIndexedbzxtMww(short[] foldRightIndexed, R r, Function3<? super Integer, ? super UShort, ? super R, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(foldRightIndexed, "$this$foldRightIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(foldRightIndexed); lastIndex >= 0; lastIndex--) {
            r = operation.invoke(Integer.valueOf(lastIndex), UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(foldRightIndexed, lastIndex)), r);
        }
        return r;
    }

    /* renamed from: foldRightIndexed-mwnnOCs, reason: not valid java name */
    public static final <R> R m2585foldRightIndexedmwnnOCs(long[] foldRightIndexed, R r, Function3<? super Integer, ? super ULong, ? super R, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(foldRightIndexed, "$this$foldRightIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(foldRightIndexed); lastIndex >= 0; lastIndex--) {
            r = operation.invoke(Integer.valueOf(lastIndex), ULong.m2034boximpl(ULongArray.m2100getsVKNKU(foldRightIndexed, lastIndex)), r);
        }
        return r;
    }

    /* renamed from: foldRightIndexed-yVwIW0Q, reason: not valid java name */
    public static final <R> R m2586foldRightIndexedyVwIW0Q(int[] foldRightIndexed, R r, Function3<? super Integer, ? super UInt, ? super R, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(foldRightIndexed, "$this$foldRightIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(foldRightIndexed); lastIndex >= 0; lastIndex--) {
            r = operation.invoke(Integer.valueOf(lastIndex), UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(foldRightIndexed, lastIndex)), r);
        }
        return r;
    }

    /* renamed from: getOrElse-CVVdw08, reason: not valid java name */
    public static final short m2611getOrElseCVVdw08(short[] getOrElse, int i, Function1<? super Integer, UShort> defaultValue) {
        Intrinsics.checkNotNullParameter(getOrElse, "$this$getOrElse");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (i >= 0 && i < UShortArray.m2206getSizeimpl(getOrElse)) {
            return UShortArray.m2205getMh2AYeg(getOrElse, i);
        }
        return defaultValue.invoke(Integer.valueOf(i)).m2197unboximpl();
    }

    /* renamed from: getOrElse-QxvSvLU, reason: not valid java name */
    public static final int m2612getOrElseQxvSvLU(int[] getOrElse, int i, Function1<? super Integer, UInt> defaultValue) {
        Intrinsics.checkNotNullParameter(getOrElse, "$this$getOrElse");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (i >= 0 && i < UIntArray.m2022getSizeimpl(getOrElse)) {
            return UIntArray.m2021getpVg5ArA(getOrElse, i);
        }
        return defaultValue.invoke(Integer.valueOf(i)).m2013unboximpl();
    }

    /* renamed from: getOrElse-Xw8i6dc, reason: not valid java name */
    public static final long m2613getOrElseXw8i6dc(long[] getOrElse, int i, Function1<? super Integer, ULong> defaultValue) {
        Intrinsics.checkNotNullParameter(getOrElse, "$this$getOrElse");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (i >= 0 && i < ULongArray.m2101getSizeimpl(getOrElse)) {
            return ULongArray.m2100getsVKNKU(getOrElse, i);
        }
        return defaultValue.invoke(Integer.valueOf(i)).m2092unboximpl();
    }

    /* renamed from: getOrElse-cO-VybQ, reason: not valid java name */
    public static final byte m2614getOrElsecOVybQ(byte[] getOrElse, int i, Function1<? super Integer, UByte> defaultValue) {
        Intrinsics.checkNotNullParameter(getOrElse, "$this$getOrElse");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (i >= 0 && i < UByteArray.m1943getSizeimpl(getOrElse)) {
            return UByteArray.m1942getw2LRezQ(getOrElse, i);
        }
        return defaultValue.invoke(Integer.valueOf(i)).m1934unboximpl();
    }

    /* renamed from: groupByTo-4D70W2E, reason: not valid java name */
    public static final <K, M extends Map<? super K, List<UInt>>> M m2627groupByTo4D70W2E(int[] groupByTo, M destination, Function1<? super UInt, ? extends K> keySelector) {
        Intrinsics.checkNotNullParameter(groupByTo, "$this$groupByTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(groupByTo);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(groupByTo, i);
            K kInvoke = keySelector.invoke(UInt.m1955boximpl(iM2021getpVg5ArA));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(UInt.m1955boximpl(iM2021getpVg5ArA));
        }
        return destination;
    }

    /* renamed from: groupByTo-H21X9dk, reason: not valid java name */
    public static final <K, M extends Map<? super K, List<UByte>>> M m2628groupByToH21X9dk(byte[] groupByTo, M destination, Function1<? super UByte, ? extends K> keySelector) {
        Intrinsics.checkNotNullParameter(groupByTo, "$this$groupByTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(groupByTo);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(groupByTo, i);
            K kInvoke = keySelector.invoke(UByte.m1878boximpl(bM1942getw2LRezQ));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(UByte.m1878boximpl(bM1942getw2LRezQ));
        }
        return destination;
    }

    /* renamed from: groupByTo-X6OPwNk, reason: not valid java name */
    public static final <K, M extends Map<? super K, List<ULong>>> M m2631groupByToX6OPwNk(long[] groupByTo, M destination, Function1<? super ULong, ? extends K> keySelector) {
        Intrinsics.checkNotNullParameter(groupByTo, "$this$groupByTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(groupByTo);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(groupByTo, i);
            K kInvoke = keySelector.invoke(ULong.m2034boximpl(jM2100getsVKNKU));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(ULong.m2034boximpl(jM2100getsVKNKU));
        }
        return destination;
    }

    /* renamed from: groupByTo-ciTST-8, reason: not valid java name */
    public static final <K, M extends Map<? super K, List<UShort>>> M m2632groupByTociTST8(short[] groupByTo, M destination, Function1<? super UShort, ? extends K> keySelector) {
        Intrinsics.checkNotNullParameter(groupByTo, "$this$groupByTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(groupByTo);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(groupByTo, i);
            K kInvoke = keySelector.invoke(UShort.m2141boximpl(sM2205getMh2AYeg));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(UShort.m2141boximpl(sM2205getMh2AYeg));
        }
        return destination;
    }

    /* renamed from: mapIndexedTo--6EtJGI, reason: not valid java name */
    public static final <R, C extends Collection<? super R>> C m2675mapIndexedTo6EtJGI(int[] mapIndexedTo, C destination, Function2<? super Integer, ? super UInt, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(mapIndexedTo, "$this$mapIndexedTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(mapIndexedTo);
        int i = 0;
        int i2 = 0;
        while (i < iM2022getSizeimpl) {
            destination.add(transform.invoke(Integer.valueOf(i2), UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(mapIndexedTo, i))));
            i++;
            i2++;
        }
        return destination;
    }

    /* renamed from: mapIndexedTo-QqktQ3k, reason: not valid java name */
    public static final <R, C extends Collection<? super R>> C m2676mapIndexedToQqktQ3k(short[] mapIndexedTo, C destination, Function2<? super Integer, ? super UShort, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(mapIndexedTo, "$this$mapIndexedTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(mapIndexedTo);
        int i = 0;
        int i2 = 0;
        while (i < iM2206getSizeimpl) {
            destination.add(transform.invoke(Integer.valueOf(i2), UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(mapIndexedTo, i))));
            i++;
            i2++;
        }
        return destination;
    }

    /* renamed from: mapIndexedTo-eNpIKz8, reason: not valid java name */
    public static final <R, C extends Collection<? super R>> C m2677mapIndexedToeNpIKz8(byte[] mapIndexedTo, C destination, Function2<? super Integer, ? super UByte, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(mapIndexedTo, "$this$mapIndexedTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(mapIndexedTo);
        int i = 0;
        int i2 = 0;
        while (i < iM1943getSizeimpl) {
            destination.add(transform.invoke(Integer.valueOf(i2), UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(mapIndexedTo, i))));
            i++;
            i2++;
        }
        return destination;
    }

    /* renamed from: mapIndexedTo-pe2Q0Dw, reason: not valid java name */
    public static final <R, C extends Collection<? super R>> C m2678mapIndexedTope2Q0Dw(long[] mapIndexedTo, C destination, Function2<? super Integer, ? super ULong, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(mapIndexedTo, "$this$mapIndexedTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(mapIndexedTo);
        int i = 0;
        int i2 = 0;
        while (i < iM2101getSizeimpl) {
            destination.add(transform.invoke(Integer.valueOf(i2), ULong.m2034boximpl(ULongArray.m2100getsVKNKU(mapIndexedTo, i))));
            i++;
            i2++;
        }
        return destination;
    }

    /* renamed from: mapTo-HqK1JgA, reason: not valid java name */
    public static final <R, C extends Collection<? super R>> C m2679mapToHqK1JgA(long[] mapTo, C destination, Function1<? super ULong, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(mapTo, "$this$mapTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(mapTo);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            destination.add(transform.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(mapTo, i))));
        }
        return destination;
    }

    /* renamed from: mapTo-oEOeDjA, reason: not valid java name */
    public static final <R, C extends Collection<? super R>> C m2680mapTooEOeDjA(short[] mapTo, C destination, Function1<? super UShort, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(mapTo, "$this$mapTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(mapTo);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            destination.add(transform.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(mapTo, i))));
        }
        return destination;
    }

    /* renamed from: mapTo-wU5IKMo, reason: not valid java name */
    public static final <R, C extends Collection<? super R>> C m2681mapTowU5IKMo(int[] mapTo, C destination, Function1<? super UInt, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(mapTo, "$this$mapTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(mapTo);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            destination.add(transform.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(mapTo, i))));
        }
        return destination;
    }

    /* renamed from: mapTo-wzUQCXU, reason: not valid java name */
    public static final <R, C extends Collection<? super R>> C m2682mapTowzUQCXU(byte[] mapTo, C destination, Function1<? super UByte, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(mapTo, "$this$mapTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(mapTo);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            destination.add(transform.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(mapTo, i))));
        }
        return destination;
    }

    /* renamed from: runningFold-A8wKCXQ, reason: not valid java name */
    public static final <R> List<R> m2887runningFoldA8wKCXQ(long[] runningFold, R r, Function2<? super R, ? super ULong, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(runningFold, "$this$runningFold");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (ULongArray.m2103isEmptyimpl(runningFold)) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(ULongArray.m2101getSizeimpl(runningFold) + 1);
        arrayList.add(r);
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(runningFold);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            r = operation.invoke(r, ULong.m2034boximpl(ULongArray.m2100getsVKNKU(runningFold, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    /* renamed from: runningFold-yXmHNn8, reason: not valid java name */
    public static final <R> List<R> m2888runningFoldyXmHNn8(byte[] runningFold, R r, Function2<? super R, ? super UByte, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(runningFold, "$this$runningFold");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UByteArray.m1945isEmptyimpl(runningFold)) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(UByteArray.m1943getSizeimpl(runningFold) + 1);
        arrayList.add(r);
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(runningFold);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            r = operation.invoke(r, UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(runningFold, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    /* renamed from: runningFold-zi1B2BA, reason: not valid java name */
    public static final <R> List<R> m2889runningFoldzi1B2BA(int[] runningFold, R r, Function2<? super R, ? super UInt, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(runningFold, "$this$runningFold");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UIntArray.m2024isEmptyimpl(runningFold)) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(UIntArray.m2022getSizeimpl(runningFold) + 1);
        arrayList.add(r);
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(runningFold);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            r = operation.invoke(r, UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(runningFold, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    /* renamed from: runningFold-zww5nb8, reason: not valid java name */
    public static final <R> List<R> m2890runningFoldzww5nb8(short[] runningFold, R r, Function2<? super R, ? super UShort, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(runningFold, "$this$runningFold");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UShortArray.m2208isEmptyimpl(runningFold)) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(UShortArray.m2206getSizeimpl(runningFold) + 1);
        arrayList.add(r);
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(runningFold);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            r = operation.invoke(r, UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(runningFold, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    /* renamed from: scan-A8wKCXQ, reason: not valid java name */
    public static final <R> List<R> m2903scanA8wKCXQ(long[] scan, R r, Function2<? super R, ? super ULong, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(scan, "$this$scan");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (ULongArray.m2103isEmptyimpl(scan)) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(ULongArray.m2101getSizeimpl(scan) + 1);
        arrayList.add(r);
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(scan);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            r = operation.invoke(r, ULong.m2034boximpl(ULongArray.m2100getsVKNKU(scan, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    /* renamed from: scan-yXmHNn8, reason: not valid java name */
    public static final <R> List<R> m2904scanyXmHNn8(byte[] scan, R r, Function2<? super R, ? super UByte, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(scan, "$this$scan");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UByteArray.m1945isEmptyimpl(scan)) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(UByteArray.m1943getSizeimpl(scan) + 1);
        arrayList.add(r);
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(scan);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            r = operation.invoke(r, UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(scan, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    /* renamed from: scan-zi1B2BA, reason: not valid java name */
    public static final <R> List<R> m2905scanzi1B2BA(int[] scan, R r, Function2<? super R, ? super UInt, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(scan, "$this$scan");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UIntArray.m2024isEmptyimpl(scan)) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(UIntArray.m2022getSizeimpl(scan) + 1);
        arrayList.add(r);
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(scan);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            r = operation.invoke(r, UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(scan, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    /* renamed from: scan-zww5nb8, reason: not valid java name */
    public static final <R> List<R> m2906scanzww5nb8(short[] scan, R r, Function2<? super R, ? super UShort, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(scan, "$this$scan");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UShortArray.m2208isEmptyimpl(scan)) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(UShortArray.m2206getSizeimpl(scan) + 1);
        arrayList.add(r);
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(scan);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            r = operation.invoke(r, UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(scan, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    /* renamed from: scanIndexed-3iWJZGE, reason: not valid java name */
    public static final <R> List<R> m2907scanIndexed3iWJZGE(byte[] scanIndexed, R r, Function3<? super Integer, ? super R, ? super UByte, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(scanIndexed, "$this$scanIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UByteArray.m1945isEmptyimpl(scanIndexed)) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(UByteArray.m1943getSizeimpl(scanIndexed) + 1);
        arrayList.add(r);
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(scanIndexed);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            r = operation.invoke(Integer.valueOf(i), r, UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(scanIndexed, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    /* renamed from: scanIndexed-bzxtMww, reason: not valid java name */
    public static final <R> List<R> m2908scanIndexedbzxtMww(short[] scanIndexed, R r, Function3<? super Integer, ? super R, ? super UShort, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(scanIndexed, "$this$scanIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UShortArray.m2208isEmptyimpl(scanIndexed)) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(UShortArray.m2206getSizeimpl(scanIndexed) + 1);
        arrayList.add(r);
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(scanIndexed);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            r = operation.invoke(Integer.valueOf(i), r, UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(scanIndexed, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    /* renamed from: scanIndexed-mwnnOCs, reason: not valid java name */
    public static final <R> List<R> m2909scanIndexedmwnnOCs(long[] scanIndexed, R r, Function3<? super Integer, ? super R, ? super ULong, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(scanIndexed, "$this$scanIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (ULongArray.m2103isEmptyimpl(scanIndexed)) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(ULongArray.m2101getSizeimpl(scanIndexed) + 1);
        arrayList.add(r);
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(scanIndexed);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            r = operation.invoke(Integer.valueOf(i), r, ULong.m2034boximpl(ULongArray.m2100getsVKNKU(scanIndexed, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    /* renamed from: scanIndexed-yVwIW0Q, reason: not valid java name */
    public static final <R> List<R> m2910scanIndexedyVwIW0Q(int[] scanIndexed, R r, Function3<? super Integer, ? super R, ? super UInt, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(scanIndexed, "$this$scanIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UIntArray.m2024isEmptyimpl(scanIndexed)) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(UIntArray.m2022getSizeimpl(scanIndexed) + 1);
        arrayList.add(r);
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(scanIndexed);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            r = operation.invoke(Integer.valueOf(i), r, UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(scanIndexed, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    /* renamed from: zip-8LME4QE, reason: not valid java name */
    public static final <R, V> List<V> m3028zip8LME4QE(long[] zip, R[] other, Function2<? super ULong, ? super R, ? extends V> transform) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iMin = Math.min(ULongArray.m2101getSizeimpl(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(transform.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(zip, i)), other[i]));
        }
        return arrayList;
    }

    /* renamed from: zip-JAKpvQM, reason: not valid java name */
    public static final <V> List<V> m3032zipJAKpvQM(byte[] zip, byte[] other, Function2<? super UByte, ? super UByte, ? extends V> transform) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iMin = Math.min(UByteArray.m1943getSizeimpl(zip), UByteArray.m1943getSizeimpl(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(transform.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(zip, i)), UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(other, i))));
        }
        return arrayList;
    }

    /* renamed from: zip-L83TJbI, reason: not valid java name */
    public static final <V> List<V> m3035zipL83TJbI(int[] zip, int[] other, Function2<? super UInt, ? super UInt, ? extends V> transform) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iMin = Math.min(UIntArray.m2022getSizeimpl(zip), UIntArray.m2022getSizeimpl(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(transform.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(zip, i)), UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(other, i))));
        }
        return arrayList;
    }

    /* renamed from: zip-LuipOMY, reason: not valid java name */
    public static final <R, V> List<V> m3036zipLuipOMY(byte[] zip, R[] other, Function2<? super UByte, ? super R, ? extends V> transform) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iMin = Math.min(UByteArray.m1943getSizeimpl(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(transform.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(zip, i)), other[i]));
        }
        return arrayList;
    }

    /* renamed from: zip-PabeH-Q, reason: not valid java name */
    public static final <V> List<V> m3037zipPabeHQ(long[] zip, long[] other, Function2<? super ULong, ? super ULong, ? extends V> transform) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iMin = Math.min(ULongArray.m2101getSizeimpl(zip), ULongArray.m2101getSizeimpl(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(transform.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(zip, i)), ULong.m2034boximpl(ULongArray.m2100getsVKNKU(other, i))));
        }
        return arrayList;
    }

    /* renamed from: zip-ZjwqOic, reason: not valid java name */
    public static final <R, V> List<V> m3040zipZjwqOic(int[] zip, R[] other, Function2<? super UInt, ? super R, ? extends V> transform) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iMin = Math.min(UIntArray.m2022getSizeimpl(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(transform.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(zip, i)), other[i]));
        }
        return arrayList;
    }

    /* renamed from: zip-ePBmRWY, reason: not valid java name */
    public static final <R, V> List<V> m3042zipePBmRWY(short[] zip, R[] other, Function2<? super UShort, ? super R, ? extends V> transform) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iMin = Math.min(UShortArray.m2206getSizeimpl(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(transform.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(zip, i)), other[i]));
        }
        return arrayList;
    }

    /* renamed from: zip-gVVukQo, reason: not valid java name */
    public static final <V> List<V> m3044zipgVVukQo(short[] zip, short[] other, Function2<? super UShort, ? super UShort, ? extends V> transform) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iMin = Math.min(UShortArray.m2206getSizeimpl(zip), UShortArray.m2206getSizeimpl(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(transform.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(zip, i)), UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(other, i))));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: groupBy--_j2Y-Q, reason: not valid java name */
    public static final <K, V> Map<K, List<V>> m2619groupBy_j2YQ(long[] groupBy, Function1<? super ULong, ? extends K> keySelector, Function1<? super ULong, ? extends V> valueTransform) {
        Intrinsics.checkNotNullParameter(groupBy, "$this$groupBy");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        Intrinsics.checkNotNullParameter(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(groupBy);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(groupBy, i);
            K kInvoke = keySelector.invoke(ULong.m2034boximpl(jM2100getsVKNKU));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(ULong.m2034boximpl(jM2100getsVKNKU)));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: groupBy-3bBvP4M, reason: not valid java name */
    public static final <K, V> Map<K, List<V>> m2620groupBy3bBvP4M(short[] groupBy, Function1<? super UShort, ? extends K> keySelector, Function1<? super UShort, ? extends V> valueTransform) {
        Intrinsics.checkNotNullParameter(groupBy, "$this$groupBy");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        Intrinsics.checkNotNullParameter(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(groupBy);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(groupBy, i);
            K kInvoke = keySelector.invoke(UShort.m2141boximpl(sM2205getMh2AYeg));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: groupBy-L4rlFek, reason: not valid java name */
    public static final <K, V> Map<K, List<V>> m2622groupByL4rlFek(int[] groupBy, Function1<? super UInt, ? extends K> keySelector, Function1<? super UInt, ? extends V> valueTransform) {
        Intrinsics.checkNotNullParameter(groupBy, "$this$groupBy");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        Intrinsics.checkNotNullParameter(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(groupBy);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(groupBy, i);
            K kInvoke = keySelector.invoke(UInt.m1955boximpl(iM2021getpVg5ArA));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: groupBy-bBsjw1Y, reason: not valid java name */
    public static final <K, V> Map<K, List<V>> m2624groupBybBsjw1Y(byte[] groupBy, Function1<? super UByte, ? extends K> keySelector, Function1<? super UByte, ? extends V> valueTransform) {
        Intrinsics.checkNotNullParameter(groupBy, "$this$groupBy");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        Intrinsics.checkNotNullParameter(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(groupBy);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(groupBy, i);
            K kInvoke = keySelector.invoke(UByte.m1878boximpl(bM1942getw2LRezQ));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: maxOfWith-5NtCtWE, reason: not valid java name */
    public static final <R> R m2715maxOfWith5NtCtWE(long[] maxOfWith, Comparator<? super R> comparator, Function1<? super ULong, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxOfWith, "$this$maxOfWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!ULongArray.m2103isEmptyimpl(maxOfWith)) {
            Object obj = (R) selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(maxOfWith, 0)));
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfWith);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Object obj2 = (R) selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(maxOfWith, i)));
                    if (comparator.compare(obj, obj2) < 0) {
                        obj = (R) obj2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return (R) obj;
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: maxOfWith-LTi4i_s, reason: not valid java name */
    public static final <R> R m2716maxOfWithLTi4i_s(byte[] maxOfWith, Comparator<? super R> comparator, Function1<? super UByte, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxOfWith, "$this$maxOfWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UByteArray.m1945isEmptyimpl(maxOfWith)) {
            Object obj = (R) selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(maxOfWith, 0)));
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfWith);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Object obj2 = (R) selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(maxOfWith, i)));
                    if (comparator.compare(obj, obj2) < 0) {
                        obj = (R) obj2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return (R) obj;
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: maxOfWith-l8EHGbQ, reason: not valid java name */
    public static final <R> R m2717maxOfWithl8EHGbQ(short[] maxOfWith, Comparator<? super R> comparator, Function1<? super UShort, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxOfWith, "$this$maxOfWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UShortArray.m2208isEmptyimpl(maxOfWith)) {
            Object obj = (R) selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(maxOfWith, 0)));
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfWith);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Object obj2 = (R) selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(maxOfWith, i)));
                    if (comparator.compare(obj, obj2) < 0) {
                        obj = (R) obj2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return (R) obj;
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: maxOfWith-myNOsp4, reason: not valid java name */
    public static final <R> R m2718maxOfWithmyNOsp4(int[] maxOfWith, Comparator<? super R> comparator, Function1<? super UInt, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxOfWith, "$this$maxOfWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UIntArray.m2024isEmptyimpl(maxOfWith)) {
            Object obj = (R) selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(maxOfWith, 0)));
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfWith);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Object obj2 = (R) selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(maxOfWith, i)));
                    if (comparator.compare(obj, obj2) < 0) {
                        obj = (R) obj2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return (R) obj;
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: maxOfWithOrNull-5NtCtWE, reason: not valid java name */
    public static final <R> R m2719maxOfWithOrNull5NtCtWE(long[] maxOfWithOrNull, Comparator<? super R> comparator, Function1<? super ULong, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxOfWithOrNull, "$this$maxOfWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (ULongArray.m2103isEmptyimpl(maxOfWithOrNull)) {
            return null;
        }
        Object obj = (R) selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(maxOfWithOrNull, 0)));
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfWithOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                Object obj2 = (R) selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(maxOfWithOrNull, i)));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return (R) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: maxOfWithOrNull-LTi4i_s, reason: not valid java name */
    public static final <R> R m2720maxOfWithOrNullLTi4i_s(byte[] maxOfWithOrNull, Comparator<? super R> comparator, Function1<? super UByte, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxOfWithOrNull, "$this$maxOfWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UByteArray.m1945isEmptyimpl(maxOfWithOrNull)) {
            return null;
        }
        Object obj = (R) selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(maxOfWithOrNull, 0)));
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfWithOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                Object obj2 = (R) selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(maxOfWithOrNull, i)));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return (R) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: maxOfWithOrNull-l8EHGbQ, reason: not valid java name */
    public static final <R> R m2721maxOfWithOrNulll8EHGbQ(short[] maxOfWithOrNull, Comparator<? super R> comparator, Function1<? super UShort, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxOfWithOrNull, "$this$maxOfWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UShortArray.m2208isEmptyimpl(maxOfWithOrNull)) {
            return null;
        }
        Object obj = (R) selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(maxOfWithOrNull, 0)));
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfWithOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                Object obj2 = (R) selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(maxOfWithOrNull, i)));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return (R) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: maxOfWithOrNull-myNOsp4, reason: not valid java name */
    public static final <R> R m2722maxOfWithOrNullmyNOsp4(int[] maxOfWithOrNull, Comparator<? super R> comparator, Function1<? super UInt, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(maxOfWithOrNull, "$this$maxOfWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UIntArray.m2024isEmptyimpl(maxOfWithOrNull)) {
            return null;
        }
        Object obj = (R) selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(maxOfWithOrNull, 0)));
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(maxOfWithOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                Object obj2 = (R) selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(maxOfWithOrNull, i)));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return (R) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: minOfWith-5NtCtWE, reason: not valid java name */
    public static final <R> R m2771minOfWith5NtCtWE(long[] minOfWith, Comparator<? super R> comparator, Function1<? super ULong, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minOfWith, "$this$minOfWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!ULongArray.m2103isEmptyimpl(minOfWith)) {
            Object obj = (R) selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(minOfWith, 0)));
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfWith);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Object obj2 = (R) selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(minOfWith, i)));
                    if (comparator.compare(obj, obj2) > 0) {
                        obj = (R) obj2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return (R) obj;
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: minOfWith-LTi4i_s, reason: not valid java name */
    public static final <R> R m2772minOfWithLTi4i_s(byte[] minOfWith, Comparator<? super R> comparator, Function1<? super UByte, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minOfWith, "$this$minOfWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UByteArray.m1945isEmptyimpl(minOfWith)) {
            Object obj = (R) selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(minOfWith, 0)));
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfWith);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Object obj2 = (R) selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(minOfWith, i)));
                    if (comparator.compare(obj, obj2) > 0) {
                        obj = (R) obj2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return (R) obj;
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: minOfWith-l8EHGbQ, reason: not valid java name */
    public static final <R> R m2773minOfWithl8EHGbQ(short[] minOfWith, Comparator<? super R> comparator, Function1<? super UShort, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minOfWith, "$this$minOfWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UShortArray.m2208isEmptyimpl(minOfWith)) {
            Object obj = (R) selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(minOfWith, 0)));
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfWith);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Object obj2 = (R) selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(minOfWith, i)));
                    if (comparator.compare(obj, obj2) > 0) {
                        obj = (R) obj2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return (R) obj;
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: minOfWith-myNOsp4, reason: not valid java name */
    public static final <R> R m2774minOfWithmyNOsp4(int[] minOfWith, Comparator<? super R> comparator, Function1<? super UInt, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minOfWith, "$this$minOfWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (!UIntArray.m2024isEmptyimpl(minOfWith)) {
            Object obj = (R) selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(minOfWith, 0)));
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfWith);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Object obj2 = (R) selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(minOfWith, i)));
                    if (comparator.compare(obj, obj2) > 0) {
                        obj = (R) obj2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return (R) obj;
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: minOfWithOrNull-5NtCtWE, reason: not valid java name */
    public static final <R> R m2775minOfWithOrNull5NtCtWE(long[] minOfWithOrNull, Comparator<? super R> comparator, Function1<? super ULong, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minOfWithOrNull, "$this$minOfWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (ULongArray.m2103isEmptyimpl(minOfWithOrNull)) {
            return null;
        }
        Object obj = (R) selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(minOfWithOrNull, 0)));
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfWithOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                Object obj2 = (R) selector.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(minOfWithOrNull, i)));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return (R) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: minOfWithOrNull-LTi4i_s, reason: not valid java name */
    public static final <R> R m2776minOfWithOrNullLTi4i_s(byte[] minOfWithOrNull, Comparator<? super R> comparator, Function1<? super UByte, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minOfWithOrNull, "$this$minOfWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UByteArray.m1945isEmptyimpl(minOfWithOrNull)) {
            return null;
        }
        Object obj = (R) selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(minOfWithOrNull, 0)));
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfWithOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                Object obj2 = (R) selector.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(minOfWithOrNull, i)));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return (R) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: minOfWithOrNull-l8EHGbQ, reason: not valid java name */
    public static final <R> R m2777minOfWithOrNulll8EHGbQ(short[] minOfWithOrNull, Comparator<? super R> comparator, Function1<? super UShort, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minOfWithOrNull, "$this$minOfWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UShortArray.m2208isEmptyimpl(minOfWithOrNull)) {
            return null;
        }
        Object obj = (R) selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(minOfWithOrNull, 0)));
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfWithOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                Object obj2 = (R) selector.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(minOfWithOrNull, i)));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return (R) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: minOfWithOrNull-myNOsp4, reason: not valid java name */
    public static final <R> R m2778minOfWithOrNullmyNOsp4(int[] minOfWithOrNull, Comparator<? super R> comparator, Function1<? super UInt, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(minOfWithOrNull, "$this$minOfWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (UIntArray.m2024isEmptyimpl(minOfWithOrNull)) {
            return null;
        }
        Object obj = (R) selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(minOfWithOrNull, 0)));
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(minOfWithOrNull);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                Object obj2 = (R) selector.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(minOfWithOrNull, i)));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return (R) obj;
    }

    /* renamed from: runningFoldIndexed-3iWJZGE, reason: not valid java name */
    public static final <R> List<R> m2891runningFoldIndexed3iWJZGE(byte[] runningFoldIndexed, R r, Function3<? super Integer, ? super R, ? super UByte, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(runningFoldIndexed, "$this$runningFoldIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UByteArray.m1945isEmptyimpl(runningFoldIndexed)) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(UByteArray.m1943getSizeimpl(runningFoldIndexed) + 1);
        arrayList.add(r);
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(runningFoldIndexed);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            r = operation.invoke(Integer.valueOf(i), r, UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(runningFoldIndexed, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    /* renamed from: runningFoldIndexed-bzxtMww, reason: not valid java name */
    public static final <R> List<R> m2892runningFoldIndexedbzxtMww(short[] runningFoldIndexed, R r, Function3<? super Integer, ? super R, ? super UShort, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(runningFoldIndexed, "$this$runningFoldIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UShortArray.m2208isEmptyimpl(runningFoldIndexed)) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(UShortArray.m2206getSizeimpl(runningFoldIndexed) + 1);
        arrayList.add(r);
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(runningFoldIndexed);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            r = operation.invoke(Integer.valueOf(i), r, UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(runningFoldIndexed, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    /* renamed from: runningFoldIndexed-mwnnOCs, reason: not valid java name */
    public static final <R> List<R> m2893runningFoldIndexedmwnnOCs(long[] runningFoldIndexed, R r, Function3<? super Integer, ? super R, ? super ULong, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(runningFoldIndexed, "$this$runningFoldIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (ULongArray.m2103isEmptyimpl(runningFoldIndexed)) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(ULongArray.m2101getSizeimpl(runningFoldIndexed) + 1);
        arrayList.add(r);
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(runningFoldIndexed);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            r = operation.invoke(Integer.valueOf(i), r, ULong.m2034boximpl(ULongArray.m2100getsVKNKU(runningFoldIndexed, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    /* renamed from: runningFoldIndexed-yVwIW0Q, reason: not valid java name */
    public static final <R> List<R> m2894runningFoldIndexedyVwIW0Q(int[] runningFoldIndexed, R r, Function3<? super Integer, ? super R, ? super UInt, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(runningFoldIndexed, "$this$runningFoldIndexed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (UIntArray.m2024isEmptyimpl(runningFoldIndexed)) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(UIntArray.m2022getSizeimpl(runningFoldIndexed) + 1);
        arrayList.add(r);
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(runningFoldIndexed);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            r = operation.invoke(Integer.valueOf(i), r, UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(runningFoldIndexed, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    /* renamed from: zip-7znnbtw, reason: not valid java name */
    public static final <R, V> List<V> m3027zip7znnbtw(int[] zip, Iterable<? extends R> other, Function2<? super UInt, ? super R, ? extends V> transform) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(zip);
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(other, 10), iM2022getSizeimpl));
        int i = 0;
        for (R r : other) {
            if (i >= iM2022getSizeimpl) {
                break;
            }
            arrayList.add(transform.invoke(UInt.m1955boximpl(UIntArray.m2021getpVg5ArA(zip, i)), r));
            i++;
        }
        return arrayList;
    }

    /* renamed from: zip-TUPTUsU, reason: not valid java name */
    public static final <R, V> List<V> m3038zipTUPTUsU(long[] zip, Iterable<? extends R> other, Function2<? super ULong, ? super R, ? extends V> transform) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(zip);
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(other, 10), iM2101getSizeimpl));
        int i = 0;
        for (R r : other) {
            if (i >= iM2101getSizeimpl) {
                break;
            }
            arrayList.add(transform.invoke(ULong.m2034boximpl(ULongArray.m2100getsVKNKU(zip, i)), r));
            i++;
        }
        return arrayList;
    }

    /* renamed from: zip-UCnP4_w, reason: not valid java name */
    public static final <R, V> List<V> m3039zipUCnP4_w(byte[] zip, Iterable<? extends R> other, Function2<? super UByte, ? super R, ? extends V> transform) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(zip);
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(other, 10), iM1943getSizeimpl));
        int i = 0;
        for (R r : other) {
            if (i >= iM1943getSizeimpl) {
                break;
            }
            arrayList.add(transform.invoke(UByte.m1878boximpl(UByteArray.m1942getw2LRezQ(zip, i)), r));
            i++;
        }
        return arrayList;
    }

    /* renamed from: zip-kBb4a-s, reason: not valid java name */
    public static final <R, V> List<V> m3045zipkBb4as(short[] zip, Iterable<? extends R> other, Function2<? super UShort, ? super R, ? extends V> transform) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(zip);
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(other, 10), iM2206getSizeimpl));
        int i = 0;
        for (R r : other) {
            if (i >= iM2206getSizeimpl) {
                break;
            }
            arrayList.add(transform.invoke(UShort.m2141boximpl(UShortArray.m2205getMh2AYeg(zip, i)), r));
            i++;
        }
        return arrayList;
    }

    /* renamed from: fill-2fe2U9s, reason: not valid java name */
    public static final void m2499fill2fe2U9s(int[] fill, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        ArraysKt___ArraysJvmKt.fill(fill, i, i2, i3);
    }

    /* renamed from: fill-EtDCXyQ, reason: not valid java name */
    public static final void m2501fillEtDCXyQ(short[] fill, short s, int i, int i2) {
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        ArraysKt___ArraysJvmKt.fill(fill, s, i, i2);
    }

    /* renamed from: fill-K6DWlUc, reason: not valid java name */
    public static final void m2503fillK6DWlUc(long[] fill, long j, int i, int i2) {
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        ArraysKt___ArraysJvmKt.fill(fill, j, i, i2);
    }

    /* renamed from: fill-WpHrYlw, reason: not valid java name */
    public static final void m2505fillWpHrYlw(byte[] fill, byte b, int i, int i2) {
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        ArraysKt___ArraysJvmKt.fill(fill, b, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: groupByTo-JM6gNCM, reason: not valid java name */
    public static final <K, V, M extends Map<? super K, List<V>>> M m2629groupByToJM6gNCM(int[] groupByTo, M destination, Function1<? super UInt, ? extends K> keySelector, Function1<? super UInt, ? extends V> valueTransform) {
        Intrinsics.checkNotNullParameter(groupByTo, "$this$groupByTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        Intrinsics.checkNotNullParameter(valueTransform, "valueTransform");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(groupByTo);
        for (int i = 0; i < iM2022getSizeimpl; i++) {
            int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(groupByTo, i);
            K kInvoke = keySelector.invoke(UInt.m1955boximpl(iM2021getpVg5ArA));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(UInt.m1955boximpl(iM2021getpVg5ArA)));
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: groupByTo-QxgOkWg, reason: not valid java name */
    public static final <K, V, M extends Map<? super K, List<V>>> M m2630groupByToQxgOkWg(long[] groupByTo, M destination, Function1<? super ULong, ? extends K> keySelector, Function1<? super ULong, ? extends V> valueTransform) {
        Intrinsics.checkNotNullParameter(groupByTo, "$this$groupByTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        Intrinsics.checkNotNullParameter(valueTransform, "valueTransform");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(groupByTo);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(groupByTo, i);
            K kInvoke = keySelector.invoke(ULong.m2034boximpl(jM2100getsVKNKU));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(ULong.m2034boximpl(jM2100getsVKNKU)));
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: groupByTo-q8RuPII, reason: not valid java name */
    public static final <K, V, M extends Map<? super K, List<V>>> M m2633groupByToq8RuPII(short[] groupByTo, M destination, Function1<? super UShort, ? extends K> keySelector, Function1<? super UShort, ? extends V> valueTransform) {
        Intrinsics.checkNotNullParameter(groupByTo, "$this$groupByTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        Intrinsics.checkNotNullParameter(valueTransform, "valueTransform");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(groupByTo);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(groupByTo, i);
            K kInvoke = keySelector.invoke(UShort.m2141boximpl(sM2205getMh2AYeg));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(UShort.m2141boximpl(sM2205getMh2AYeg)));
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: groupByTo-qOZmbk8, reason: not valid java name */
    public static final <K, V, M extends Map<? super K, List<V>>> M m2634groupByToqOZmbk8(byte[] groupByTo, M destination, Function1<? super UByte, ? extends K> keySelector, Function1<? super UByte, ? extends V> valueTransform) {
        Intrinsics.checkNotNullParameter(groupByTo, "$this$groupByTo");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        Intrinsics.checkNotNullParameter(valueTransform, "valueTransform");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(groupByTo);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(groupByTo, i);
            K kInvoke = keySelector.invoke(UByte.m1878boximpl(bM1942getw2LRezQ));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(UByte.m1878boximpl(bM1942getw2LRezQ)));
        }
        return destination;
    }

    /* renamed from: copyInto--B0-L2c, reason: not valid java name */
    public static final long[] m2451copyIntoB0L2c(long[] copyInto, long[] destination, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(copyInto, "$this$copyInto");
        Intrinsics.checkNotNullParameter(destination, "destination");
        ArraysKt.copyInto(copyInto, destination, i, i2, i3);
        return destination;
    }

    /* renamed from: copyInto-9-ak10g, reason: not valid java name */
    public static final short[] m2453copyInto9ak10g(short[] copyInto, short[] destination, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(copyInto, "$this$copyInto");
        Intrinsics.checkNotNullParameter(destination, "destination");
        ArraysKt.copyInto(copyInto, destination, i, i2, i3);
        return destination;
    }

    /* renamed from: copyInto-FUQE5sA, reason: not valid java name */
    public static final byte[] m2455copyIntoFUQE5sA(byte[] copyInto, byte[] destination, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(copyInto, "$this$copyInto");
        Intrinsics.checkNotNullParameter(destination, "destination");
        ArraysKt.copyInto(copyInto, destination, i, i2, i3);
        return destination;
    }

    /* renamed from: copyInto-sIZ3KeM, reason: not valid java name */
    public static final int[] m2457copyIntosIZ3KeM(int[] copyInto, int[] destination, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(copyInto, "$this$copyInto");
        Intrinsics.checkNotNullParameter(destination, "destination");
        ArraysKt.copyInto(copyInto, destination, i, i2, i3);
        return destination;
    }

    /* renamed from: sort--nroSd4$default, reason: not valid java name */
    public static /* synthetic */ void m2953sortnroSd4$default(long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = ULongArray.m2101getSizeimpl(jArr);
        }
        m2952sortnroSd4(jArr, i, i2);
    }

    /* renamed from: sort-4UcCI2c$default, reason: not valid java name */
    public static /* synthetic */ void m2955sort4UcCI2c$default(byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = UByteArray.m1943getSizeimpl(bArr);
        }
        m2954sort4UcCI2c(bArr, i, i2);
    }

    /* renamed from: sort-Aa5vz7o$default, reason: not valid java name */
    public static /* synthetic */ void m2957sortAa5vz7o$default(short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = UShortArray.m2206getSizeimpl(sArr);
        }
        m2956sortAa5vz7o(sArr, i, i2);
    }

    /* renamed from: sort-oBK06Vg$default, reason: not valid java name */
    public static /* synthetic */ void m2961sortoBK06Vg$default(int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = UIntArray.m2022getSizeimpl(iArr);
        }
        m2960sortoBK06Vg(iArr, i, i2);
    }

    /* renamed from: fill-2fe2U9s$default, reason: not valid java name */
    public static /* synthetic */ void m2500fill2fe2U9s$default(int[] iArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = UIntArray.m2022getSizeimpl(iArr);
        }
        m2499fill2fe2U9s(iArr, i, i2, i3);
    }

    /* renamed from: fill-EtDCXyQ$default, reason: not valid java name */
    public static /* synthetic */ void m2502fillEtDCXyQ$default(short[] sArr, short s, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UShortArray.m2206getSizeimpl(sArr);
        }
        m2501fillEtDCXyQ(sArr, s, i, i2);
    }

    /* renamed from: fill-K6DWlUc$default, reason: not valid java name */
    public static /* synthetic */ void m2504fillK6DWlUc$default(long[] jArr, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = ULongArray.m2101getSizeimpl(jArr);
        }
        m2503fillK6DWlUc(jArr, j, i, i2);
    }

    /* renamed from: fill-WpHrYlw$default, reason: not valid java name */
    public static /* synthetic */ void m2506fillWpHrYlw$default(byte[] bArr, byte b, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UByteArray.m1943getSizeimpl(bArr);
        }
        m2505fillWpHrYlw(bArr, b, i, i2);
    }

    /* renamed from: copyInto--B0-L2c$default, reason: not valid java name */
    public static /* synthetic */ long[] m2452copyIntoB0L2c$default(long[] copyInto, long[] destination, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = ULongArray.m2101getSizeimpl(copyInto);
        }
        Intrinsics.checkNotNullParameter(copyInto, "$this$copyInto");
        Intrinsics.checkNotNullParameter(destination, "destination");
        ArraysKt.copyInto(copyInto, destination, i, i2, i3);
        return destination;
    }

    /* renamed from: copyInto-9-ak10g$default, reason: not valid java name */
    public static /* synthetic */ short[] m2454copyInto9ak10g$default(short[] copyInto, short[] destination, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = UShortArray.m2206getSizeimpl(copyInto);
        }
        Intrinsics.checkNotNullParameter(copyInto, "$this$copyInto");
        Intrinsics.checkNotNullParameter(destination, "destination");
        ArraysKt.copyInto(copyInto, destination, i, i2, i3);
        return destination;
    }

    /* renamed from: copyInto-FUQE5sA$default, reason: not valid java name */
    public static /* synthetic */ byte[] m2456copyIntoFUQE5sA$default(byte[] copyInto, byte[] destination, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = UByteArray.m1943getSizeimpl(copyInto);
        }
        Intrinsics.checkNotNullParameter(copyInto, "$this$copyInto");
        Intrinsics.checkNotNullParameter(destination, "destination");
        ArraysKt.copyInto(copyInto, destination, i, i2, i3);
        return destination;
    }

    /* renamed from: copyInto-sIZ3KeM$default, reason: not valid java name */
    public static /* synthetic */ int[] m2458copyIntosIZ3KeM$default(int[] copyInto, int[] destination, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = UIntArray.m2022getSizeimpl(copyInto);
        }
        Intrinsics.checkNotNullParameter(copyInto, "$this$copyInto");
        Intrinsics.checkNotNullParameter(destination, "destination");
        ArraysKt.copyInto(copyInto, destination, i, i2, i3);
        return destination;
    }
}
