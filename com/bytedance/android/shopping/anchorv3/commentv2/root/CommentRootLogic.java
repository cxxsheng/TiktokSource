package com.bytedance.android.shopping.anchorv3.commentv2.root;

import X.C0D3C;
import X.C0DMN;
import X.C0O2U;
import X.C15PA;
import X.C15R1;
import X.C15TZ;
import X.C15UM;
import X.C20560615Qr;
import X.C20565715Sq;
import X.C20567015Td;
import X.C20568915Tw;
import X.C335400Cyd;
import X.InterfaceC20558415Pv;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentLogParams;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentLogic;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;

/* loaded from: classes38.dex */
public final class CommentRootLogic extends BaseCommentLogic<C20560615Qr> {
    public long LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 30));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 31));

    @Override // X.C15PP
    public final void LIZIZ() {
        boolean z = C20565715Sq.o;
        C20565715Sq.o = false;
        ((ArrayList) C15TZ.y).clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    @Override // X.C15PP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r21 = this;
            r0 = r21
            com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2 r3 = r0.LJI()
            if (r3 == 0) goto L11
            kotlin.jvm.internal.ALambdaS873S0100000_42 r2 = new kotlin.jvm.internal.ALambdaS873S0100000_42
            r1 = 32
            r2.<init>(r0, r1)
            r3.A = r2
        L11:
            com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2 r1 = r0.LJI()
            if (r1 == 0) goto L5d
            com.bytedance.android.shopping.anchorv3.comment.model.CommentParams r3 = r1.u
            if (r3 == 0) goto L5d
            java.lang.String r1 = X.C20568915Tw.p
            com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r1 = r3.getEnterClickTagItem()
            java.lang.String r2 = r1.getTagName()
            java.lang.String r1 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            X.C20568915Tw.p = r2
            com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2 r15 = r0.LJI()
            if (r15 == 0) goto L5d
            r20 = 0
            com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r1 = r3.getEnterClickTagItem()
            long r2 = r3.getPassedTagVersion()
            r1.setTagVersion(r2)
            com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom r19 = com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom.FROM_INIT
            com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r2 = new com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem
            r13 = 0
            java.lang.String r8 = "全部"
            r5 = -1
            r3 = 1
            java.lang.String r7 = ""
            r9 = -2
            r11 = 1
            r12 = r7
            r2.<init>(r3, r5, r7, r8, r9, r11, r12, r13)
            r18 = 1
            r16 = r2
            r17 = r1
            r15.LJJIIZI(r16, r17, r18, r19, r20)
        L5d:
            X.15PQ r1 = r0.LIZJ
            if (r1 == 0) goto L77
            androidx.fragment.app.Fragment r4 = r1.LIZIZ
            if (r4 == 0) goto L77
            com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2 r3 = r0.LJI()
            if (r3 == 0) goto L77
            Y.AObjectS179S0100000_42 r2 = new Y.AObjectS179S0100000_42
            r1 = 32
            r2.<init>(r0, r1)
            androidx.lifecycle.MutableLiveData<com.bytedance.android.shopping.anchorv3.commentv2.api.ToastData> r1 = r3.x
            r1.observe(r4, r2)
        L77:
            com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2 r1 = r0.LJI()
            r4 = 0
            if (r1 == 0) goto Lc2
            com.bytedance.android.shopping.anchorv3.comment.model.CommentParams r3 = r1.u
            if (r3 == 0) goto Lc3
            boolean r2 = r3.isFromProductDetail()
            r1 = 1
            if (r2 != r1) goto Lc3
        L89:
            java.lang.String r2 = "comment_entrance"
            if (r1 == 0) goto Lb3
            java.util.Map r1 = r3.getExtraParams()
            if (r1 == 0) goto L9f
            java.lang.Object r1 = r1.get(r2)
            if (r1 == 0) goto L9f
            java.lang.String r1 = r1.toString()
            if (r1 != 0) goto La1
        L9f:
            java.lang.String r1 = ""
        La1:
            com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2 r0 = r0.LJI()
            if (r0 == 0) goto Lab
            java.lang.String r4 = r0.LIZJ()
        Lab:
            X.0DOI r0 = X.C0DOI.LJFF(r4)
            r0.LJIIIIZZ(r2, r1)
            return
        Lb3:
            if (r3 == 0) goto L9f
            com.bytedance.android.shopping.anchorv3.comment.model.CommentLogParams r1 = r3.getLogParams()
            if (r1 == 0) goto L9f
            java.lang.String r1 = r1.getCommentEntrance()
            if (r1 != 0) goto La1
            goto L9f
        Lc2:
            r3 = r4
        Lc3:
            r1 = 0
            goto L89
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.commentv2.root.CommentRootLogic.LIZ():void");
    }

    @Override // X.C15PP
    public final void LIZJ() {
        String productId;
        boolean zLJIIJ;
        String commentEntrance;
        String businessType;
        int i;
        CommentParams commentParams;
        CommentParams commentParams2;
        CommentLogParams logParams;
        C15PA c15paLJJIII;
        if (!this.LJII) {
            CommentViewModelV2 commentViewModelV2LJI = LJI();
            if (commentViewModelV2LJI != null) {
                productId = commentViewModelV2LJI.getProductId();
            } else {
                productId = null;
            }
            InterfaceC20558415Pv interfaceC20558415Pv = (InterfaceC20558415Pv) this.LJIIJ.getValue();
            if (interfaceC20558415Pv != null) {
                CommentViewModelV2 commentViewModelV2LJI2 = LJI();
                if (commentViewModelV2LJI2 != null) {
                    c15paLJJIII = commentViewModelV2LJI2.LJJIII();
                } else {
                    c15paLJJIII = null;
                }
                zLJIIJ = interfaceC20558415Pv.LJIIJ(c15paLJJIII);
            } else {
                zLJIIJ = false;
            }
            CommentViewModelV2 commentViewModelV2LJI3 = LJI();
            if (commentViewModelV2LJI3 != null && (commentParams2 = commentViewModelV2LJI3.u) != null && (logParams = commentParams2.getLogParams()) != null) {
                commentEntrance = logParams.getCommentEntrance();
            } else {
                commentEntrance = null;
            }
            C15UM c15um = C15UM.LIZ;
            CommentViewModelV2 commentViewModelV2LJI4 = LJI();
            if (commentViewModelV2LJI4 != null && (commentParams = commentViewModelV2LJI4.u) != null) {
                businessType = commentParams.getBusinessType();
            } else {
                businessType = null;
            }
            c15um.getClass();
            C20567015Td c20567015Td = new C20567015Td();
            c20567015Td.c = productId;
            if (zLJIIJ) {
                i = 1;
            } else {
                i = 0;
            }
            c20567015Td.e = i;
            C0DMN.LIZ.getClass();
            c20567015Td.b = C0DMN.LIZIZ;
            if (commentEntrance == null) {
                commentEntrance = "";
            }
            c20567015Td.a = commentEntrance;
            c20567015Td.d = businessType;
            c20567015Td.h = false;
            c20567015Td.post(null, null);
            this.LJII = true;
        }
        if (!this.LJIIIIZZ) {
            new C0O2U("ec_comment_verify_problem", new LinkedHashMap()).post(null, null);
            this.LJIIIIZZ = true;
        }
    }

    public final void LJII(boolean z, boolean z2) {
        ECAdLogExtra adLogExtra;
        CommentParams commentParams;
        CommentParams commentParams2;
        CommentLogParams logParams;
        CommentParams commentParams3;
        Map<?, ?> map;
        String searchId;
        CommentParams commentParams4;
        CommentLogParams logParams2;
        CommentParams commentParams5;
        boolean z3 = true;
        String productId = null;
        adLogExtra = null;
        adLogExtra = null;
        ECAdLogExtra adLogExtra2 = null;
        productId = null;
        if (z) {
            this.LJFF = SystemClock.uptimeMillis();
            if (!this.LJI && C15R1.LIZ()) {
                C335400Cyd c335400Cyd = C335400Cyd.LIZ;
                CommentViewModelV2 commentViewModelV2LJI = LJI();
                if (commentViewModelV2LJI != null && (commentParams5 = commentViewModelV2LJI.u) != null) {
                    searchId = commentParams5.getSearchId();
                } else {
                    searchId = null;
                }
                CommentViewModelV2 commentViewModelV2LJI2 = LJI();
                if (commentViewModelV2LJI2 != null && (commentParams4 = commentViewModelV2LJI2.u) != null && (logParams2 = commentParams4.getLogParams()) != null) {
                    adLogExtra2 = logParams2.getAdLogExtra();
                }
                Context contextLJFF = LJFF();
                c335400Cyd.getClass();
                C335400Cyd.LJII(searchId, adLogExtra2, contextLJFF);
                this.LJI = true;
                return;
            }
            return;
        }
        if (!z2) {
            C15UM c15um = C15UM.LIZ;
            long j = this.LJFF;
            Context contextLJFF2 = LJFF();
            CommentViewModelV2 commentViewModelV2LJI3 = LJI();
            if (commentViewModelV2LJI3 != null) {
                map = commentViewModelV2LJI3.f;
            } else {
                map = null;
            }
            c15um.getClass();
            C15UM.LIZJ(j, contextLJFF2, map);
        }
        C0D3C c0d3c = C0D3C.LIZ;
        CommentViewModelV2 commentViewModelV2LJI4 = LJI();
        if (commentViewModelV2LJI4 == null || (commentParams3 = commentViewModelV2LJI4.u) == null || !commentParams3.isLuban()) {
            z3 = false;
        }
        CommentViewModelV2 commentViewModelV2LJI5 = LJI();
        if (commentViewModelV2LJI5 != null && (commentParams2 = commentViewModelV2LJI5.u) != null && (logParams = commentParams2.getLogParams()) != null) {
            adLogExtra = logParams.getAdLogExtra();
        } else {
            adLogExtra = null;
        }
        CommentViewModelV2 commentViewModelV2LJI6 = LJI();
        if (commentViewModelV2LJI6 != null && (commentParams = commentViewModelV2LJI6.u) != null) {
            productId = commentParams.getProductId();
        }
        String strValueOf = String.valueOf(SystemClock.uptimeMillis() - this.LJFF);
        String str = C20568915Tw.r;
        String str2 = C20568915Tw.p;
        c0d3c.getClass();
        C0D3C.LIZIZ(z3, adLogExtra, productId, strValueOf, str, str2);
    }
}
