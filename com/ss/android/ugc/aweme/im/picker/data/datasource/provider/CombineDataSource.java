package com.ss.android.ugc.aweme.im.picker.data.datasource.provider;

import X.C0LU6;
import X.C0LUF;
import X.C0LUG;
import X.C1842120xvb;
import com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CombineDataSource implements C0LU6<C1842120xvb> {
    public final List<C0LUG<?>> LIZ;
    public final Lazy LIZIZ;

    @Override // X.C0LU6
    public final Unit LIZIZ() {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU6
    public final Unit LIZJ() {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU6
    public final void onInit() {
        LJI().LIZIZ();
    }

    @Override // X.C0LU6
    public final void onRelease() {
        LJI().LJ();
    }

    public final PickerRepository LJI() {
        return (PickerRepository) this.LIZIZ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CombineDataSource(List<? extends C0LUG<?>> dataSourceList) {
        Intrinsics.checkNotNullParameter(dataSourceList, "dataSourceList");
        this.LIZ = dataSourceList;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 517));
    }

    @Override // X.C0LU6
    public final Object LIZLLL(List list, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU6
    public final Object LJ(String str, List<? extends C1842120xvb> list, Continuation<? super C0LUF<C1842120xvb>> continuation) {
        return LIZ(UserPublishActiveness.INVALID_VALUE, str, 0L, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    @Override // X.C0LU6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(int r10, long r11, kotlin.coroutines.Continuation r13) {
        /*
            r9 = this;
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource$onLoad$1
            if (r0 == 0) goto L7c
            r5 = r13
            com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource$onLoad$1 r5 = (com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource$onLoad$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7c
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r6 = 0
            r2 = 1
            if (r0 == 0) goto L61
            if (r0 != r2) goto L82
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource r1 = (com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource) r1
            kotlin.ResultKt.throwOnFailure(r4)
            kotlin.Result r4 = (kotlin.Result) r4
            java.lang.Object r2 = r4.m1875unboximpl()
        L2e:
            X.0LUA r3 = new X.0LUA
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L5f
            r4 = 0
        L37:
            java.util.List r4 = (java.util.List) r4
            if (r4 != 0) goto L3f
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
        L3f:
            com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository r0 = r1.LJI()
            boolean r5 = r0.LJ
            com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository r0 = r1.LJI()
            com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository<?> r0 = r0.LJIIJ
            if (r0 == 0) goto L57
            long r0 = r0.LJIJI
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            long r6 = r0.longValue()
        L57:
            java.lang.Throwable r8 = kotlin.Result.m1869exceptionOrNullimpl(r2)
            r3.<init>(r4, r5, r6, r8)
            return r3
        L5f:
            r4 = r2
            goto L37
        L61:
            kotlin.ResultKt.throwOnFailure(r4)
            com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository r1 = r9.LJI()
            int r0 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r0 == 0) goto L78
            r0 = 1
        L6d:
            r5.L$0 = r9
            r5.label = r2
            java.lang.Object r2 = r1.LJFF(r10, r0, r5)
            if (r2 != r3) goto L7a
            return r3
        L78:
            r0 = 0
            goto L6d
        L7a:
            r1 = r9
            goto L2e
        L7c:
            com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource$onLoad$1 r5 = new com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource$onLoad$1
            r5.<init>(r9, r13)
            goto L12
        L82:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource.LJFF(int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    @Override // X.C0LU6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(int r13, java.lang.String r14, long r15, kotlin.coroutines.Continuation r17) {
        /*
            r12 = this;
            r3 = r17
            r6 = r14
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource$onSearch$1
            if (r0 == 0) goto L85
            r5 = r3
            com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource$onSearch$1 r5 = (com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource$onSearch$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L85
            int r2 = r2 - r1
            r5.label = r2
        L15:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r9 = 0
            r2 = 1
            if (r0 == 0) goto L68
            if (r0 != r2) goto L8b
            java.lang.Object r6 = r5.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource r1 = (com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource) r1
            kotlin.ResultKt.throwOnFailure(r4)
            kotlin.Result r4 = (kotlin.Result) r4
            java.lang.Object r2 = r4.m1875unboximpl()
        L35:
            X.0LUF r5 = new X.0LUF
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L66
            r7 = 0
        L3e:
            java.util.List r7 = (java.util.List) r7
            if (r7 != 0) goto L46
            java.util.List r7 = kotlin.collections.CollectionsKt.emptyList()
        L46:
            com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository r0 = r1.LJI()
            boolean r8 = r0.LJFF
            com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository r0 = r1.LJI()
            com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository<?> r0 = r0.LJIIJJI
            if (r0 == 0) goto L5e
            long r0 = r0.LJIJJ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            long r9 = r0.longValue()
        L5e:
            java.lang.Throwable r11 = kotlin.Result.m1869exceptionOrNullimpl(r2)
            r5.<init>(r6, r7, r8, r9, r11)
            return r5
        L66:
            r7 = r2
            goto L3e
        L68:
            kotlin.ResultKt.throwOnFailure(r4)
            com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository r1 = r12.LJI()
            int r0 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r0 == 0) goto L81
            r0 = 1
        L74:
            r5.L$0 = r12
            r5.L$1 = r6
            r5.label = r2
            java.lang.Object r2 = r1.LJII(r13, r0, r6, r5)
            if (r2 != r3) goto L83
            return r3
        L81:
            r0 = 0
            goto L74
        L83:
            r1 = r12
            goto L35
        L85:
            com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource$onSearch$1 r5 = new com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource$onSearch$1
            r5.<init>(r12, r3)
            goto L15
        L8b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource.LIZ(int, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
