package com.ss.android.ugc.aweme.im.picker.data.repository;

import X.C0LU7;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes6.dex */
public final class PickerRepository extends C0LU7<Object, SegmentRepository<?>> {
    public final List<SegmentRepository<?>> LJIIIZ;
    public SegmentRepository<?> LJIIJ;
    public SegmentRepository<?> LJIIJJI;

    @Override // X.C0LU7
    public final void LIZJ() {
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJI = null;
        BuildersKt__BuildersKt.runBlocking$default(null, new PickerRepository$resetState$1(this, null), 1, null);
        this.LJ = true;
        this.LJFF = true;
    }

    @Override // X.C0LU7
    public final void LIZLLL() {
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJI = null;
        BuildersKt__BuildersKt.runBlocking$default(null, new PickerRepository$resetState$1(this, null), 1, null);
        this.LJ = false;
        this.LJFF = false;
        List<SegmentRepository<?>> list = this.LJIIIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((C0LU7) it.next()).LJ();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PickerRepository(List<? extends SegmentRepository<?>> list) {
        this.LJIIIZ = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(int r6, boolean r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$load$1
            if (r0 == 0) goto L3b
            r4 = r8
            com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$load$1 r4 = (com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$load$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3b
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L29
            if (r0 != r2) goto L41
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r0 = r1.m1875unboximpl()
        L28:
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$load$2 r1 = new com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$load$2
            r0 = 0
            r1.<init>(r5, r7, r6, r0)
            r4.label = r2
            java.lang.Object r0 = r5.LIZ(r4, r1)
            if (r0 != r3) goto L28
            return r3
        L3b:
            com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$load$1 r4 = new com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$load$1
            r4.<init>(r5, r8)
            goto L12
        L41:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository.LJFF(int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(int r12, boolean r13, java.lang.String r14, kotlin.coroutines.Continuation r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$search$1
            r6 = r11
            if (r0 == 0) goto L3f
            r4 = r15
            com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$search$1 r4 = (com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$search$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3f
            int r2 = r2 - r1
            r4.label = r2
        L13:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L2a
            if (r1 != r0) goto L45
            kotlin.ResultKt.throwOnFailure(r3)
            kotlin.Result r3 = (kotlin.Result) r3
            java.lang.Object r0 = r3.m1875unboximpl()
        L29:
            return r0
        L2a:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$search$2 r5 = new com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$search$2
            r10 = 0
            r8 = r14
            r7 = r13
            r9 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r4.label = r0
            java.lang.Object r0 = r6.LIZ(r4, r5)
            if (r0 != r2) goto L29
            return r2
        L3f:
            com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$search$1 r4 = new com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$search$1
            r4.<init>(r6, r15)
            goto L13
        L45:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository.LJII(int, boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ee A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0184 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0LU7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v4, types: [int] */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0128 -> B:40:0x0129). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(boolean r22, int r23, X.C0LU8<com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository<?>> r24, X.C0LU8<java.lang.Boolean> r25, kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository<?>, java.lang.Boolean> r26, kotlin.jvm.functions.Function5<? super com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository<?>, ? super java.lang.Boolean, ? super java.lang.Boolean, ? super java.lang.Integer, ? super kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<X.C1842120xvb>>>, ? extends java.lang.Object> r27, java.util.List<X.C1842120xvb> r28, kotlinx.coroutines.sync.Mutex r29, kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<X.C1842120xvb>>> r30) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository.LJI(boolean, int, X.0LU8, X.0LU8, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function5, java.util.List, kotlinx.coroutines.sync.Mutex, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
