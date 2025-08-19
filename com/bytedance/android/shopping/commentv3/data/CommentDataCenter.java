package com.bytedance.android.shopping.commentv3.data;

import X.C15PA;
import X.C15R8;
import X.C15RP;
import X.C15RQ;
import X.C15RT;
import X.C1AK5;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.shopping.commentv3.data.interfaces.CommentGroup;
import com.bytedance.android.shopping.commentv3.data.interfaces.ICommentComponent;
import com.bytedance.android.shopping.commentv3.data.interfaces.ToastData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommentDataCenter {
    public final C15RP LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public long LJIIIIZZ;
    public String LJIIIZ;
    public Map<String, String> LJIIJ;
    public Map<String, String> LJIIJJI;
    public final MutableLiveData<C15RT> LJIIL;
    public final List<CommentGroup> LJIILIIL;
    public final List<ICommentComponent> LJIILJJIL;
    public final List<ICommentComponent> LJIILL;
    public CommentCachePool LJIILLIIL;
    public final C1AK5<C15R8> LJIIZILJ;
    public final MutableLiveData<C15PA> LJIJ;
    public final MutableLiveData<ToastData> LJIJI;
    public String LJIJJ;

    public final boolean LIZLLL() {
        boolean z;
        boolean z2;
        C15RQ c15rq = this.LIZ.LIZJ.LIZIZ;
        if (c15rq.LIZIZ() && c15rq.LIZLLL() == StatIdEnum.ALL.getId()) {
            z = true;
        } else {
            z = false;
        }
        boolean zIsEmpty = this.LIZ.LIZLLL.isEmpty();
        if (this.LIZ.LIZJ.LIZJ.LIZ() == SortType.DEFAULT) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && zIsEmpty && z2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<?> LIZJ() {
        /*
            r5 = this;
            java.util.List<com.bytedance.android.shopping.commentv3.data.interfaces.CommentGroup> r0 = r5.LJIILIIL
            java.util.Iterator r3 = r0.iterator()
        L6:
            boolean r0 = r3.hasNext()
            r4 = 0
            if (r0 == 0) goto L6b
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.shopping.commentv3.data.interfaces.CommentGroup r0 = (com.bytedance.android.shopping.commentv3.data.interfaces.CommentGroup) r0
            java.lang.String r1 = r0.getSliceId()
            com.bytedance.android.shopping.commentv3.data.GroupType r0 = com.bytedance.android.shopping.commentv3.data.GroupType.TAB
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6
        L24:
            com.bytedance.android.shopping.commentv3.data.interfaces.CommentGroup r2 = (com.bytedance.android.shopping.commentv3.data.interfaces.CommentGroup) r2
            if (r2 == 0) goto L69
            java.util.List r0 = r2.getSlices()
            if (r0 == 0) goto L69
            java.util.Iterator r3 = r0.iterator()
        L32:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.shopping.commentv3.data.interfaces.ICommentComponent r0 = (com.bytedance.android.shopping.commentv3.data.interfaces.ICommentComponent) r0
            java.lang.String r1 = r0.getComponentType()
            com.bytedance.android.shopping.commentv3.data.ComponentType r0 = com.bytedance.android.shopping.commentv3.data.ComponentType.TAB_FILTER
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L32
        L4f:
            com.bytedance.android.shopping.commentv3.data.interfaces.CommentSliceComponent r2 = (com.bytedance.android.shopping.commentv3.data.interfaces.CommentSliceComponent) r2
            if (r2 == 0) goto L69
            java.util.Map r1 = r2.getData()
            if (r1 == 0) goto L69
            java.lang.String r0 = "tabs"
            java.lang.Object r1 = r1.get(r0)
        L5f:
            boolean r0 = r1 instanceof java.util.List
            if (r0 == 0) goto L66
            r4 = r1
            java.util.List r4 = (java.util.List) r4
        L66:
            return r4
        L67:
            r2 = r4
            goto L4f
        L69:
            r1 = r4
            goto L5f
        L6b:
            r2 = r4
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.commentv3.data.CommentDataCenter.LIZJ():java.util.List");
    }

    public CommentDataCenter(C15RP viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        this.LJ = true;
        this.LJFF = true;
        this.LJI = true;
        this.LJII = true;
        this.LJIIL = new MutableLiveData<>();
        this.LJIILIIL = new ArrayList();
        this.LJIILJJIL = new ArrayList();
        this.LJIILL = new ArrayList();
        this.LJIIZILJ = new C1AK5<>();
        this.LJIJ = new MutableLiveData<>();
        this.LJIJI = new MutableLiveData<>();
        this.LJIJJ = "";
    }

    public final void LJ(C15R8 c15r8) {
        List arrayList;
        List arrayList2;
        FetchFrom fetchFrom;
        if (c15r8 != null) {
            this.LJIIZILJ.LJFF(c15r8, true);
            return;
        }
        C15R8 c15r8LIZLLL = this.LJIIZILJ.LIZLLL();
        if (c15r8LIZLLL == null || (arrayList = c15r8LIZLLL.LIZ) == null) {
            arrayList = new ArrayList();
        }
        C15R8 c15r8LIZLLL2 = this.LJIIZILJ.LIZLLL();
        if (c15r8LIZLLL2 == null || (arrayList2 = c15r8LIZLLL2.LIZIZ) == null) {
            arrayList2 = new ArrayList();
        }
        C15R8 c15r8LIZLLL3 = this.LJIIZILJ.LIZLLL();
        if (c15r8LIZLLL3 == null || (fetchFrom = c15r8LIZLLL3.LIZLLL) == null) {
            fetchFrom = FetchFrom.OTHER;
        }
        this.LJIIZILJ.LJFF(new C15R8(arrayList, arrayList2, true, fetchFrom), true);
    }

    public final void LIZ(boolean z, long j, boolean z2, FetchFrom fetchFrom) {
        int iLIZ = this.LIZ.LIZ();
        if (iLIZ == DataType.PRODUCT.getType()) {
            if (this.LJ) {
                LIZIZ(z, j, z2, fetchFrom, false);
            }
        } else if (iLIZ == DataType.SIMILAR.getType()) {
            if (!this.LJFF) {
                return;
            }
            LIZIZ(z, j, z2, fetchFrom, true);
        } else {
            if (iLIZ != DataType.MIX.getType()) {
                return;
            }
            if (this.LJ) {
                LIZIZ(z, j, z2, fetchFrom, false);
            } else {
                if (!LIZLLL() || !this.LJFF) {
                    return;
                }
                LIZIZ(z, j, z2, fetchFrom, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01bf  */
    /* JADX WARN: Type inference failed for: r24v1, types: [int] */
    /* JADX WARN: Type inference failed for: r24v5 */
    /* JADX WARN: Type inference failed for: r24v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final boolean r44, long r45, boolean r47, final com.bytedance.android.shopping.commentv3.data.FetchFrom r48, final boolean r49) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.commentv3.data.CommentDataCenter.LIZIZ(boolean, long, boolean, com.bytedance.android.shopping.commentv3.data.FetchFrom, boolean):void");
    }
}
