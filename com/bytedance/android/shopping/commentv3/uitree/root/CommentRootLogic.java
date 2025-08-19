package com.bytedance.android.shopping.commentv3.uitree.root;

import X.C0DMN;
import X.C0O2U;
import X.C15RP;
import X.C15S3;
import X.C15UM;
import X.C20558915Qa;
import X.C20559515Qg;
import X.C20562315Ri;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentLogParams;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EntranceType;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EventName;
import com.bytedance.android.shopping.commentv3.base.BaseCommentLogic;
import com.bytedance.android.shopping.commentv3.data.CommentDataCenter;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;

/* loaded from: classes38.dex */
public final class CommentRootLogic extends BaseCommentLogic<C20558915Qa> {
    public long LJFF;
    public boolean LJI;
    public boolean LJII;
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 61));

    @Override // X.C15QW
    public final void LIZIZ() {
        Map<String, String> map;
        C15UM c15um = C15UM.LIZ;
        long j = this.LJFF;
        Context context = (Context) this.LJ.getValue();
        C15RP c15rp = this.LIZLLL;
        C20562315Ri c20562315Ri = null;
        if (c15rp != null) {
            map = c15rp.LJ;
        } else {
            map = null;
        }
        c15um.getClass();
        C15UM.LIZJ(j, context, map);
        C20559515Qg c20559515Qg = this.LIZJ;
        if (c20559515Qg != null) {
            c20562315Ri = c20559515Qg.LIZLLL;
        }
        C15S3.LIZ(c20562315Ri, EventName.CLICK.getEvent(), EntranceType.COMMENT_PAGE.getType(), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(SystemClock.uptimeMillis() - this.LJFF))), null, null, ReportExperiment.MASK_REPORT);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00af A[PHI: r4
      0x00af: PHI (r4v1 com.bytedance.android.shopping.anchorv3.comment.model.CommentParams) = 
      (r4v0 com.bytedance.android.shopping.anchorv3.comment.model.CommentParams)
      (r4v3 com.bytedance.android.shopping.anchorv3.comment.model.CommentParams)
      (r4v3 com.bytedance.android.shopping.anchorv3.comment.model.CommentParams)
     binds: [B:21:0x0040, B:23:0x0044, B:25:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C15QW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r5 = this;
            X.15RP r1 = r5.LIZLLL
            if (r1 == 0) goto L9
            com.bytedance.android.shopping.commentv3.data.FetchFrom r0 = com.bytedance.android.shopping.commentv3.data.FetchFrom.INIT
            r1.LJ(r0)
        L9:
            boolean r0 = X.C15R1.LIZ()
            r4 = 0
            if (r0 == 0) goto L3e
            X.0Cyd r3 = X.C335400Cyd.LIZ
            X.15RP r0 = r5.LIZLLL
            if (r0 == 0) goto Lb4
            com.bytedance.android.shopping.anchorv3.comment.model.CommentParams r0 = r0.LIZ
            if (r0 == 0) goto Lb4
            java.lang.String r2 = r0.getSearchId()
        L1e:
            X.15RP r0 = r5.LIZLLL
            if (r0 == 0) goto Lb1
            com.bytedance.android.shopping.anchorv3.comment.model.CommentParams r0 = r0.LIZ
            if (r0 == 0) goto Lb1
            com.bytedance.android.shopping.anchorv3.comment.model.CommentLogParams r0 = r0.getLogParams()
            if (r0 == 0) goto Lb1
            com.bytedance.android.ec.model.ECAdLogExtra r1 = r0.getAdLogExtra()
        L30:
            kotlin.Lazy r0 = r5.LJ
            java.lang.Object r0 = r0.getValue()
            android.content.Context r0 = (android.content.Context) r0
            r3.getClass()
            X.C335400Cyd.LJII(r2, r1, r0)
        L3e:
            X.15RP r0 = r5.LIZLLL
            if (r0 == 0) goto Laf
            com.bytedance.android.shopping.anchorv3.comment.model.CommentParams r4 = r0.LIZ
            if (r4 == 0) goto Laf
            boolean r1 = r4.isFromProductDetail()
            r0 = 1
            if (r1 != r0) goto Laf
        L4d:
            java.lang.String r3 = "comment_entrance"
            java.lang.String r2 = ""
            if (r0 == 0) goto La0
            java.util.Map r0 = r4.getExtraParams()
            if (r0 == 0) goto L65
            java.lang.Object r0 = r0.get(r3)
            if (r0 == 0) goto L65
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L66
        L65:
            r1 = r2
        L66:
            X.15RP r0 = r5.LIZLLL
            if (r0 == 0) goto L7b
            com.bytedance.android.shopping.anchorv3.comment.model.CommentParams r0 = r0.LIZ
            if (r0 == 0) goto L7b
            com.bytedance.android.shopping.anchorv3.comment.model.CommentExtras r0 = r0.getCommentExtras()
            if (r0 == 0) goto L7b
            java.lang.String r0 = r0.getCommentMonitorName()
            if (r0 == 0) goto L7b
            r2 = r0
        L7b:
            X.0DOI r0 = X.C0DOI.LJFF(r2)
            r0.LJIIIIZZ(r3, r1)
            X.15Qg r0 = r5.LIZJ
            if (r0 == 0) goto L9f
            androidx.fragment.app.Fragment r3 = r0.LIZIZ
            if (r3 == 0) goto L9f
            X.15RP r2 = r5.LIZLLL
            if (r2 == 0) goto L9f
            Y.AObjectS179S0100000_42 r1 = new Y.AObjectS179S0100000_42
            r0 = 51
            r1.<init>(r5, r0)
            com.bytedance.android.shopping.commentv3.data.CommentDataCenter r0 = r2.LJFF
            r0.getClass()
            androidx.lifecycle.MutableLiveData<com.bytedance.android.shopping.commentv3.data.interfaces.ToastData> r0 = r0.LJIJI
            r0.observe(r3, r1)
        L9f:
            return
        La0:
            if (r4 == 0) goto L65
            com.bytedance.android.shopping.anchorv3.comment.model.CommentLogParams r0 = r4.getLogParams()
            if (r0 == 0) goto L65
            java.lang.String r1 = r0.getCommentEntrance()
            if (r1 != 0) goto L66
            goto L65
        Laf:
            r0 = 0
            goto L4d
        Lb1:
            r1 = r4
            goto L30
        Lb4:
            r2 = r4
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.commentv3.uitree.root.CommentRootLogic.LIZ():void");
    }

    @Override // X.C15QW
    public final void LIZJ() {
        String commentEntrance;
        C20562315Ri c20562315Ri;
        CommentParams commentParams;
        CommentLogParams logParams;
        Fragment fragment;
        C15RP c15rp;
        this.LJFF = SystemClock.uptimeMillis();
        C0DMN.LIZ.getClass();
        C20562315Ri c20562315Ri2 = null;
        if (C0DMN.LIZIZ()) {
            C20559515Qg c20559515Qg = this.LIZJ;
            if (c20559515Qg != null && (fragment = c20559515Qg.LIZIZ) != null && (c15rp = this.LIZLLL) != null) {
                AObjectS179S0100000_42 aObjectS179S0100000_42 = new AObjectS179S0100000_42(this, 52);
                CommentDataCenter commentDataCenter = c15rp.LJFF;
                commentDataCenter.getClass();
                commentDataCenter.LJIJ.observe(fragment, aObjectS179S0100000_42);
            }
        } else if (!this.LJII) {
            new C0O2U("ec_comment_verify_problem", new LinkedHashMap()).post(null, null);
            this.LJII = true;
        }
        if (!this.LJI) {
            C15RP c15rp2 = this.LIZLLL;
            if (c15rp2 != null && (commentParams = c15rp2.LIZ) != null && (logParams = commentParams.getLogParams()) != null) {
                commentEntrance = logParams.getCommentEntrance();
            } else {
                commentEntrance = null;
            }
            C20559515Qg c20559515Qg2 = this.LIZJ;
            if (c20559515Qg2 != null) {
                c20562315Ri = c20559515Qg2.LIZLLL;
            } else {
                c20562315Ri = null;
            }
            String event = EventName.SHOW.getEvent();
            EntranceType entranceType = EntranceType.COMMENT_PAGE;
            C15S3.LIZ(c20562315Ri, event, entranceType.getType(), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("comment_entrance", commentEntrance)), null, null, ReportExperiment.MASK_REPORT);
            C20559515Qg c20559515Qg3 = this.LIZJ;
            if (c20559515Qg3 != null) {
                c20562315Ri2 = c20559515Qg3.LIZLLL;
            }
            C15S3.LIZ(c20562315Ri2, "enter_product_comment_list", entranceType.getType(), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("comment_entrance", commentEntrance)), null, null, ReportExperiment.MASK_REPORT);
            this.LJI = true;
        }
    }
}
