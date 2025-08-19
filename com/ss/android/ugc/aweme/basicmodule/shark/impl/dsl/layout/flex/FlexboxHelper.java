package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex;

import X.C2289631Ecw;
import X.C2289651Ecy;
import X.C2289661Ecz;
import X.C2289721Ed5;
import X.InterfaceC2289701Ed3;
import android.graphics.Rect;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MarginLayoutParamsCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FlexboxHelper {
    public final InterfaceC2289701Ed3 LIZ;
    public boolean[] LIZIZ;
    public int[] LIZJ;
    public long[] LIZLLL;
    public long[] LJ;
    public final Lazy LJFF;

    public FlexboxHelper(InterfaceC2289701Ed3 flexContainer) {
        Intrinsics.checkNotNullParameter(flexContainer, "flexContainer");
        this.LIZ = flexContainer;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 126));
    }

    public final List<C2289661Ecz> LIZJ(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            View flexItemAt = this.LIZ.getFlexItemAt(i2);
            if (flexItemAt != null) {
                Object layoutParams = flexItemAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem");
                C2289661Ecz c2289661Ecz = new C2289661Ecz();
                c2289661Ecz.b = ((FlexItem) layoutParams).getOrder();
                c2289661Ecz.a = i2;
                arrayList.add(c2289661Ecz);
            }
        }
        return arrayList;
    }

    public final void LJFF(int i) {
        int[] iArr = this.LIZJ;
        if (iArr == null) {
            this.LIZJ = new int[Math.max(i, 10)];
        } else if (iArr.length < i) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(iArr.length * 2, i));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.LIZJ = iArrCopyOf;
        }
    }

    public final void LJI(int i) {
        long[] jArr = this.LIZLLL;
        if (jArr == null) {
            this.LIZLLL = new long[Math.max(i, 10)];
            return;
        }
        Intrinsics.checkNotNull(jArr);
        if (jArr.length >= i) {
            return;
        }
        long[] jArr2 = this.LIZLLL;
        Intrinsics.checkNotNull(jArr2);
        int iMax = Math.max(jArr2.length * 2, i);
        long[] jArr3 = this.LIZLLL;
        Intrinsics.checkNotNull(jArr3);
        long[] jArrCopyOf = Arrays.copyOf(jArr3, iMax);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        this.LIZLLL = jArrCopyOf;
    }

    public final void LJII(int i) {
        long[] jArr = this.LJ;
        if (jArr == null) {
            this.LJ = new long[Math.max(i, 10)];
            return;
        }
        Intrinsics.checkNotNull(jArr);
        if (jArr.length >= i) {
            return;
        }
        long[] jArr2 = this.LJ;
        Intrinsics.checkNotNull(jArr2);
        int iMax = Math.max(jArr2.length * 2, i);
        long[] jArr3 = this.LJ;
        Intrinsics.checkNotNull(jArr3);
        long[] jArrCopyOf = Arrays.copyOf(jArr3, iMax);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        this.LJ = jArrCopyOf;
    }

    public final void LJIILIIL(int i) {
        int i2;
        int i3;
        View reorderedFlexItemAt;
        if (i >= this.LIZ.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.LIZ.getFlexDirection();
        int i4 = 8;
        if (this.LIZ.getAlignItems() == 4) {
            List<C2289631Ecw> flexLinesInternal = this.LIZ.getFlexLinesInternal();
            Intrinsics.checkNotNullExpressionValue(flexLinesInternal, "getFlexLinesInternal(...)");
            int[] iArr = this.LIZJ;
            if (iArr != null) {
                i2 = iArr[i];
            } else {
                i2 = 0;
            }
            int size = flexLinesInternal.size();
            while (i2 < size) {
                C2289631Ecw c2289631Ecw = flexLinesInternal.get(i2);
                int i5 = c2289631Ecw.LJII;
                int i6 = 0;
                while (i6 < i5) {
                    if (i6 < this.LIZ.getFlexItemCount() && (reorderedFlexItemAt = this.LIZ.getReorderedFlexItemAt((i3 = c2289631Ecw.LJIILJJIL + i6))) != null && reorderedFlexItemAt.getVisibility() != i4 && (reorderedFlexItemAt.getLayoutParams() instanceof FlexItem)) {
                        Object layoutParams = reorderedFlexItemAt.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem");
                        FlexItem flexItem = (FlexItem) layoutParams;
                        if (flexItem.LLFII() == -1 || flexItem.LLFII() == 4) {
                            if (flexDirection != 0 && flexDirection != 1) {
                                if (flexDirection != 2 && flexDirection != 3) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Invalid flex direction: ");
                                    sb.append(flexDirection);
                                    CrashlyticsWrapper.logException(new IllegalArgumentException(StringBuilderCache.release(sb)));
                                    return;
                                }
                                LJIIJJI(c2289631Ecw.LJI, i3, reorderedFlexItemAt);
                            } else {
                                LJIIL(c2289631Ecw.LJI, i3, reorderedFlexItemAt);
                            }
                        }
                    }
                    i6++;
                    i4 = 8;
                }
                i2++;
            }
            return;
        }
        for (C2289631Ecw c2289631Ecw2 : this.LIZ.getFlexLinesInternal()) {
            Iterator it = ((ArrayList) c2289631Ecw2.LJIILIIL).iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                InterfaceC2289701Ed3 interfaceC2289701Ed3 = this.LIZ;
                Intrinsics.checkNotNull(num);
                View reorderedFlexItemAt2 = interfaceC2289701Ed3.getReorderedFlexItemAt(num.intValue());
                if (reorderedFlexItemAt2 != null && reorderedFlexItemAt2.getVisibility() != 8) {
                    if (flexDirection != 0 && flexDirection != 1) {
                        if (flexDirection != 2 && flexDirection != 3) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Invalid flex direction: ");
                            sb2.append(flexDirection);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                        }
                        LJIIJJI(c2289631Ecw2.LJI, num.intValue(), reorderedFlexItemAt2);
                    } else {
                        LJIIL(c2289631Ecw2.LJI, num.intValue(), reorderedFlexItemAt2);
                    }
                }
            }
        }
    }

    public final void LIZIZ(int i, List list) {
        int i2 = 0;
        if (list != null && !list.isEmpty()) {
            int[] iArr = this.LIZJ;
            if (iArr != null) {
                long[] jArr = this.LIZLLL;
                if (jArr != null) {
                    int i3 = iArr[i];
                    if (i3 != -1) {
                        i2 = i3;
                    }
                    if (list.size() > i2) {
                        list.subList(i2, list.size()).clear();
                    }
                    int length = iArr.length - 1;
                    if (i > length) {
                        ArraysKt___ArraysJvmKt.fill$default(iArr, -1, 0, 0, 6, (Object) null);
                    } else {
                        ArraysKt___ArraysJvmKt.fill(iArr, -1, i, length);
                    }
                    int length2 = jArr.length - 1;
                    if (i > length2) {
                        ArraysKt___ArraysJvmKt.fill$default(jArr, 0L, 0, 0, 6, (Object) null);
                        return;
                    } else {
                        ArraysKt___ArraysJvmKt.fill(jArr, 0L, i, length2);
                        return;
                    }
                }
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
    }

    public static int[] LJIIJ(int i, List list, SparseIntArray sparseIntArray) {
        CollectionsKt__MutableCollectionsJVMKt.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C2289661Ecz c2289661Ecz = (C2289661Ecz) obj;
            int i4 = c2289661Ecz.a;
            iArr[i2] = i4;
            sparseIntArray.append(i4, c2289661Ecz.b);
            i2 = i3;
        }
        return iArr;
    }

    public final void LJIIJJI(int i, int i2, View view) {
        int measuredHeight;
        Object layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem");
        FlexItem flexItem = (FlexItem) layoutParams;
        int iMin = Math.min(Math.max(((i - flexItem.getMarginLeft()) - flexItem.getMarginRight()) - this.LIZ.getDecorationLengthCrossAxis(view), flexItem.getMinWidth()), flexItem.getMaxWidth());
        long[] jArr = this.LJ;
        if (jArr != null) {
            Intrinsics.checkNotNull(jArr);
            measuredHeight = (int) (jArr[i2] >> 32);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        LJIILJJIL(i2, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        this.LIZ.updateViewCache(i2, view);
    }

    public final void LJIIL(int i, int i2, View view) {
        int measuredWidth;
        Object layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem");
        FlexItem flexItem = (FlexItem) layoutParams;
        int iMin = Math.min(Math.max(((i - flexItem.getMarginTop()) - flexItem.getMarginBottom()) - this.LIZ.getDecorationLengthCrossAxis(view), flexItem.getMinHeight()), flexItem.LJJJJLI());
        long[] jArr = this.LJ;
        if (jArr != null) {
            Intrinsics.checkNotNull(jArr);
            measuredWidth = (int) jArr[i2];
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        LJIILJJIL(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        this.LIZ.updateViewCache(i2, view);
    }

    public final void LIZLLL(int i, int i2, int i3) {
        int mode;
        int size;
        int flexDirection = this.LIZ.getFlexDirection();
        if (flexDirection != 0 && flexDirection != 1) {
            if (flexDirection != 2 && flexDirection != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid flex direction: ");
                sb.append(flexDirection);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
        } else {
            mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
        }
        List<C2289631Ecw> flexLinesInternal = this.LIZ.getFlexLinesInternal();
        Intrinsics.checkNotNullExpressionValue(flexLinesInternal, "getFlexLinesInternal(...)");
        if (mode == 1073741824) {
            int sumOfCrossSize = this.LIZ.getSumOfCrossSize() + i3;
            int i4 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).LJI = size - i3;
                return;
            }
            if (flexLinesInternal.size() < 2) {
                return;
            }
            int alignContent = this.LIZ.getAlignContent();
            InterfaceC2289701Ed3 flexContainer = this.LIZ;
            Intrinsics.checkNotNullParameter(flexContainer, "flexContainer");
            if (alignContent != 1) {
                if (alignContent != 2) {
                    if (alignContent != 3) {
                        if (alignContent != 4) {
                            if (alignContent != 5 || sumOfCrossSize >= size) {
                                return;
                            }
                            float size2 = (size - sumOfCrossSize) / flexLinesInternal.size();
                            int size3 = flexLinesInternal.size();
                            float f = 0.0f;
                            while (i4 < size3) {
                                C2289631Ecw c2289631Ecw = flexLinesInternal.get(i4);
                                float f2 = c2289631Ecw.LJI + size2;
                                if (i4 == flexLinesInternal.size() - 1) {
                                    f2 += f;
                                    f = 0.0f;
                                }
                                int iRound = Math.round(f2);
                                f += f2 - iRound;
                                if (f > 1.0f) {
                                    iRound++;
                                    f -= 1.0f;
                                } else if (f < -1.0f) {
                                    iRound--;
                                    f += 1.0f;
                                }
                                c2289631Ecw.LJI = iRound;
                                i4++;
                            }
                            return;
                        }
                        if (sumOfCrossSize >= size) {
                            flexContainer.setFlexLines(C2289651Ecy.LIZ(size, sumOfCrossSize, flexLinesInternal));
                            return;
                        }
                        int size4 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                        ArrayList arrayList = new ArrayList();
                        C2289631Ecw c2289631Ecw2 = new C2289631Ecw();
                        c2289631Ecw2.LJI = size4;
                        for (C2289631Ecw c2289631Ecw3 : flexLinesInternal) {
                            arrayList.add(c2289631Ecw2);
                            arrayList.add(c2289631Ecw3);
                            arrayList.add(c2289631Ecw2);
                        }
                        flexContainer.setFlexLines(arrayList);
                        return;
                    }
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList2 = new ArrayList();
                    int size6 = flexLinesInternal.size();
                    float f3 = 0.0f;
                    while (i4 < size6) {
                        arrayList2.add(flexLinesInternal.get(i4));
                        if (i4 != flexLinesInternal.size() - 1) {
                            C2289631Ecw c2289631Ecw4 = new C2289631Ecw();
                            if (i4 == flexLinesInternal.size() - 2) {
                                c2289631Ecw4.LJI = Math.round(f3 + size5);
                                f3 = 0.0f;
                            } else {
                                c2289631Ecw4.LJI = Math.round(size5);
                            }
                            int i5 = c2289631Ecw4.LJI;
                            f3 += size5 - i5;
                            if (f3 > 1.0f) {
                                c2289631Ecw4.LJI = i5 + 1;
                                f3 -= 1.0f;
                            } else if (f3 < -1.0f) {
                                c2289631Ecw4.LJI = i5 - 1;
                                f3 += 1.0f;
                            }
                            arrayList2.add(c2289631Ecw4);
                        }
                        i4++;
                    }
                    flexContainer.setFlexLines(arrayList2);
                    return;
                }
                flexContainer.setFlexLines(C2289651Ecy.LIZ(size, sumOfCrossSize, flexLinesInternal));
                return;
            }
            C2289631Ecw c2289631Ecw5 = new C2289631Ecw();
            c2289631Ecw5.LJI = size - sumOfCrossSize;
            flexLinesInternal.add(0, c2289631Ecw5);
        }
    }

    public final void LJ(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i4;
        int flexItemCount = this.LIZ.getFlexItemCount();
        boolean[] zArr = this.LIZIZ;
        if (zArr == null) {
            this.LIZIZ = new boolean[Math.max(flexItemCount, 10)];
        } else {
            Intrinsics.checkNotNull(zArr);
            if (zArr.length < flexItemCount) {
                boolean[] zArr2 = this.LIZIZ;
                Intrinsics.checkNotNull(zArr2);
                this.LIZIZ = new boolean[Math.max(zArr2.length * 2, flexItemCount)];
            } else {
                boolean[] zArr3 = this.LIZIZ;
                if (zArr3 != null) {
                    ArraysKt___ArraysJvmKt.fill$default(zArr3, false, 0, 0, 6, (Object) null);
                }
            }
        }
        if (i3 >= this.LIZ.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.LIZ.getFlexDirection();
        int flexDirection2 = this.LIZ.getFlexDirection();
        if (flexDirection2 != 0 && flexDirection2 != 1) {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid flex direction: ");
                sb.append(flexDirection);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            int mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode != 1073741824) {
                size = this.LIZ.getLargestMainSize();
            }
            paddingLeft = this.LIZ.getPaddingTop();
            paddingRight = this.LIZ.getPaddingBottom();
        } else {
            int mode2 = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = this.LIZ.getLargestMainSize();
            if (mode2 != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.LIZ.getPaddingLeft();
            paddingRight = this.LIZ.getPaddingRight();
        }
        int i5 = paddingLeft + paddingRight;
        int[] iArr = this.LIZJ;
        if (iArr != null) {
            Intrinsics.checkNotNull(iArr);
            i4 = iArr[i3];
        } else {
            i4 = 0;
        }
        List<C2289631Ecw> flexLinesInternal = this.LIZ.getFlexLinesInternal();
        Intrinsics.checkNotNullExpressionValue(flexLinesInternal, "getFlexLinesInternal(...)");
        int size2 = flexLinesInternal.size();
        while (i4 < size2) {
            C2289631Ecw c2289631Ecw = flexLinesInternal.get(i4);
            int i6 = c2289631Ecw.LJ;
            if (i6 < size && c2289631Ecw.LJIILLIIL) {
                C2289721Ed5 c2289721Ed5 = (C2289721Ed5) this.LJFF.getValue();
                Intrinsics.checkNotNull(c2289631Ecw);
                c2289721Ed5.LIZIZ(i, i2, c2289631Ecw, size, i5, false);
            } else if (i6 > size && c2289631Ecw.LJIIZILJ) {
                C2289721Ed5 c2289721Ed52 = (C2289721Ed5) this.LJFF.getValue();
                Intrinsics.checkNotNull(c2289631Ecw);
                c2289721Ed52.LIZLLL(i, i2, c2289631Ecw, size, i5, false);
            }
            i4++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0418 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00c1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C2289611Ecu r33, X.C20303814Px r34, java.util.List<X.C2289631Ecw> r35) {
        /*
            Method dump skipped, instructions count: 1293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxHelper.LIZ(X.1Ecu, X.14Px, java.util.List):void");
    }

    public final void LJIILJJIL(int i, int i2, int i3, View view) {
        if (view == null) {
            return;
        }
        long[] jArr = this.LIZLLL;
        if (jArr != null) {
            jArr[i] = (i2 & 4294967295L) | (i3 << 32);
        }
        long[] jArr2 = this.LJ;
        if (jArr2 != null) {
            jArr2[i] = (view.getMeasuredWidth() & 4294967295L) | (view.getMeasuredHeight() << 32);
        }
    }

    public final void LJIIIIZZ(View view, C2289631Ecw flexLine, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(flexLine, "flexLine");
        Object layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem");
        FlexItem flexItem = (FlexItem) layoutParams;
        int alignItems = this.LIZ.getAlignItems();
        if (flexItem.LLFII() != -1) {
            alignItems = flexItem.LLFII();
        }
        Rect rect = new Rect(i, i2, i3, i4);
        int flexWrap = this.LIZ.getFlexWrap();
        int i5 = rect.left;
        int i6 = rect.top;
        int i7 = rect.right;
        int i8 = rect.bottom;
        Object layoutParams2 = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem");
        FlexItem flexItem2 = (FlexItem) layoutParams2;
        int i9 = flexLine.LJI;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems != 2) {
                    if (alignItems != 3) {
                        if (alignItems != 4) {
                            return;
                        }
                    } else if (flexWrap != 2) {
                        int iMax = Math.max(flexLine.LJIIJJI - view.getBaseline(), flexItem2.getMarginTop());
                        view.layout(i5, i6 + iMax, i7, i8 + iMax);
                        return;
                    } else {
                        int iMax2 = Math.max((flexLine.LJIIJJI - view.getMeasuredHeight()) + view.getBaseline(), flexItem2.getMarginBottom());
                        view.layout(i5, i6 - iMax2, i7, i8 - iMax2);
                        return;
                    }
                } else {
                    int measuredHeight = (((i9 - view.getMeasuredHeight()) + flexItem2.getMarginTop()) - flexItem2.getMarginBottom()) / 2;
                    if (flexWrap != 2) {
                        int i10 = i6 + measuredHeight;
                        view.layout(i5, i10, i7, view.getMeasuredHeight() + i10);
                        return;
                    } else {
                        int i11 = i6 - measuredHeight;
                        view.layout(i5, i11, i7, view.getMeasuredHeight() + i11);
                        return;
                    }
                }
            } else if (flexWrap != 2) {
                int i12 = i6 + i9;
                view.layout(i5, (i12 - view.getMeasuredHeight()) - flexItem2.getMarginBottom(), i7, i12 - flexItem2.getMarginBottom());
                return;
            } else {
                view.layout(i5, (i6 - i9) + view.getMeasuredHeight() + flexItem2.getMarginTop(), i7, (i8 - i9) + view.getMeasuredHeight() + flexItem2.getMarginTop());
                return;
            }
        }
        if (flexWrap != 2) {
            view.layout(i5, i6 + flexItem2.getMarginTop(), i7, i8 + flexItem2.getMarginTop());
        } else {
            view.layout(i5, i6 - flexItem2.getMarginBottom(), i7, i8 - flexItem2.getMarginBottom());
        }
    }

    public final void LJIIIZ(View view, C2289631Ecw flexLine, boolean z, int i, int i2, int i3, int i4) {
        int alignItems;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(flexLine, "flexLine");
        Object layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem");
        FlexItem flexItem = (FlexItem) layoutParams;
        if (flexItem.LLFII() != -1) {
            alignItems = flexItem.LLFII();
        } else {
            alignItems = this.LIZ.getAlignItems();
        }
        Rect rect = new Rect(i, i2, i3, i4);
        int i5 = rect.left;
        int i6 = rect.top;
        int i7 = rect.right;
        int i8 = rect.bottom;
        Object layoutParams2 = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem");
        FlexItem flexItem2 = (FlexItem) layoutParams2;
        int i9 = flexLine.LJI;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems != 2) {
                    if (alignItems != 3 && alignItems != 4) {
                        return;
                    }
                } else {
                    ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    int measuredWidth = (((i9 - view.getMeasuredWidth()) + MarginLayoutParamsCompat.getMarginStart(marginLayoutParams)) - MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams)) / 2;
                    if (!z) {
                        view.layout(i5 + measuredWidth, i6, i7 + measuredWidth, i8);
                        return;
                    } else {
                        view.layout(i5 - measuredWidth, i6, i7 - measuredWidth, i8);
                        return;
                    }
                }
            } else if (!z) {
                view.layout(((i5 + i9) - view.getMeasuredWidth()) - flexItem2.getMarginRight(), i6, ((i7 + i9) - view.getMeasuredWidth()) - flexItem2.getMarginRight(), i8);
                return;
            } else {
                view.layout((i5 - i9) + view.getMeasuredWidth() + flexItem2.getMarginLeft(), i6, (i7 - i9) + view.getMeasuredWidth() + flexItem2.getMarginLeft(), i8);
                return;
            }
        }
        if (!z) {
            view.layout(i5 + flexItem2.getMarginLeft(), i6, i7 + flexItem2.getMarginLeft(), i8);
        } else {
            view.layout(i5 - flexItem2.getMarginRight(), i6, i7 - flexItem2.getMarginRight(), i8);
        }
    }
}
