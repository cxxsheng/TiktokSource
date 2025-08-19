package com.ss.android.ugc.aweme.im.picker.data.repository;

import X.C0LU6;
import X.C0LU7;
import X.C0LU9;
import X.C0LUB;
import X.C0LUE;
import X.C1842120xvb;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes6.dex */
public final class SegmentRepository<DataType> extends C0LU7<DataType, Long> {
    public final C0LU6<DataType> LJIIIZ;
    public final C0LU9<DataType> LJIIJ;
    public final C0LUE<DataType> LJIIJJI;
    public final C0LUB<DataType, C1842120xvb> LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final boolean LJIILL;
    public final int LJIILLIIL;
    public final List<DataType> LJIIZILJ;
    public final List<DataType> LJIJ;
    public long LJIJI;
    public long LJIJJ;

    @Override // X.C0LU7
    public final void LIZJ() {
        this.LJIJI = 0L;
        this.LJIJJ = 0L;
        this.LJI = null;
        BuildersKt__BuildersKt.runBlocking$default(null, new SegmentRepository$resetState$1(this, null), 1, null);
        this.LJ = true;
        this.LJFF = true;
        this.LJIIIZ.onInit();
    }

    @Override // X.C0LU7
    public final void LIZLLL() {
        this.LJIJI = 0L;
        this.LJIJJ = 0L;
        this.LJI = null;
        BuildersKt__BuildersKt.runBlocking$default(null, new SegmentRepository$resetState$1(this, null), 1, null);
        this.LJ = false;
        this.LJFF = false;
        this.LJIIIZ.onRelease();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(boolean r7, boolean r8, int r9, kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<X.C1842120xvb>>> r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$load$1
            if (r0 == 0) goto L3b
            r4 = r10
            com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$load$1 r4 = (com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$load$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3b
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L29
            if (r1 != r0) goto L41
            kotlin.ResultKt.throwOnFailure(r3)
            kotlin.Result r3 = (kotlin.Result) r3
            java.lang.Object r0 = r3.m1875unboximpl()
        L28:
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$load$2 r5 = new com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$load$2
            r10 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            r4.label = r0
            java.lang.Object r0 = r6.LIZ(r4, r5)
            if (r0 != r2) goto L28
            return r2
        L3b:
            com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$load$1 r4 = new com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$load$1
            r4.<init>(r6, r10)
            goto L12
        L41:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository.LJFF(boolean, boolean, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(java.lang.String r7, boolean r8, boolean r9, int r10, kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<X.C1842120xvb>>> r11) {
        /*
            r6 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$search$1
            if (r0 == 0) goto L3b
            r4 = r11
            com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$search$1 r4 = (com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$search$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3b
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L29
            if (r1 != r0) goto L41
            kotlin.ResultKt.throwOnFailure(r3)
            kotlin.Result r3 = (kotlin.Result) r3
            java.lang.Object r0 = r3.m1875unboximpl()
        L28:
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$search$2 r5 = new com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$search$2
            r11 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r4.label = r0
            java.lang.Object r0 = r6.LIZ(r4, r5)
            if (r0 != r2) goto L28
            return r2
        L3b:
            com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$search$1 r4 = new com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$search$1
            r4.<init>(r6, r11)
            goto L12
        L41:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository.LJII(java.lang.String, boolean, boolean, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SegmentRepository(C0LU6<DataType> dataSource, C0LU9<? super DataType> c0lu9, C0LUE<DataType> c0lue, C0LUB<? super DataType, C1842120xvb> converter, int i, int i2, boolean z, int i3) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.LJIIIZ = dataSource;
        this.LJIIJ = c0lu9;
        this.LJIIJJI = c0lue;
        this.LJIIL = converter;
        this.LJIILIIL = i;
        this.LJIILJJIL = i2;
        this.LJIILL = z;
        this.LJIILLIIL = i3;
        this.LJIIZILJ = new ArrayList();
        this.LJIJ = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x043a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x048b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x04e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0513 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x04bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x033c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x03d3  */
    /* JADX WARN: Type inference failed for: r0v105, types: [T, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x01ec -> B:51:0x01f1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x01ee -> B:51:0x01f1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(boolean r24, java.lang.String r25, boolean r26, boolean r27, int r28, int r29, X.C0LU8<java.lang.Long> r30, X.C0LU8<java.lang.Boolean> r31, kotlin.jvm.functions.Function3<? super java.lang.Long, ? super java.lang.Integer, ? super kotlin.coroutines.Continuation<? super X.C0LUA<DataType>>, ? extends java.lang.Object> r32, kotlin.jvm.functions.Function3<? super java.util.List<? extends DataType>, ? super java.util.List<? extends DataType>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r33, java.util.List<DataType> r34, java.util.List<X.C1842120xvb> r35, kotlinx.coroutines.sync.Mutex r36, kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<X.C1842120xvb>>> r37) {
        /*
            Method dump skipped, instructions count: 1344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository.LJI(boolean, java.lang.String, boolean, boolean, int, int, X.0LU8, X.0LU8, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, java.util.List, java.util.List, kotlinx.coroutines.sync.Mutex, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
