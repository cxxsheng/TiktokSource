package com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive;

import X.AbstractC1040350d4Q;
import X.C1037560czv;
import X.C1038060d0j;
import X.C1038270d14;
import X.C1038340d1B;
import X.C1038390d1G;
import X.C1040310d4M;
import X.C1041290d5w;
import X.C1048340dHJ;
import X.C1054590dRO;
import X.C819590Vyk;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.BuryComponent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.BuryView2;
import com.ss.android.ugc.aweme.experiment.CommentOptSettingsForRootComponent;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BuryAction extends BaseAction {
    @Override // X.InterfaceC1040320d4N
    public final void LIZJ(C1040310d4M params) {
        BuryComponent buryComponent;
        Intrinsics.checkNotNullParameter(params, "params");
        AbstractC1040350d4Q<?> abstractC1040350d4Q = this.LIZ;
        if (abstractC1040350d4Q != null && (buryComponent = (BuryComponent) abstractC1040350d4Q.LJIIIIZZ(BuryComponent.class)) != null) {
            int i = params.LIZLLL;
            BuryView2 buryView2 = buryComponent.LJI;
            if (buryView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
                buryView2 = null;
            }
            buryView2.LIZJ(0L, C1037560czv.LIZ(i), true);
        }
    }

    @Override // X.InterfaceC1040320d4N
    public final void LJ(C1040310d4M params) {
        String strYk1;
        Intrinsics.checkNotNullParameter(params, "params");
        int i = params.LIZLLL;
        if (3 == i || 4 == i) {
            C1048340dHJ c1048340dHJLIZ = C1041290d5w.LIZ();
            String eventType = null;
            if (c1048340dHJLIZ != null) {
                strYk1 = c1048340dHJLIZ.Yk1();
            } else {
                strYk1 = null;
            }
            boolean zLIZ = C1037560czv.LIZ(params.LIZLLL);
            VideoCommentPageParam videoCommentPageParam = this.LIZLLL;
            if (videoCommentPageParam != null) {
                eventType = videoCommentPageParam.getEventType();
            }
            C1054590dRO.LJIIIIZZ(zLIZ, eventType, this.LIZJ, this.LJFF, this.LIZLLL, strYk1);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive.BaseAction
    public final void LJFF(Comment target) {
        VHSharedDataComponent vHSharedDataComponentLIZIZ;
        AbstractC1040350d4Q abstractC1040350d4QLJIIIIZZ;
        Intrinsics.checkNotNullParameter(target, "target");
        if (((Boolean) CommentOptSettingsForRootComponent.LIZ.getValue()).booleanValue()) {
            AbstractC1040350d4Q<?> abstractC1040350d4Q = this.LIZ;
            if (abstractC1040350d4Q != null && (abstractC1040350d4QLJIIIIZZ = abstractC1040350d4Q.LJIIIIZZ(C1038340d1B.class)) != null) {
                abstractC1040350d4QLJIIIIZZ.LJIIZILJ(this.LJ, null);
                return;
            }
            return;
        }
        AbstractC1040350d4Q<?> abstractC1040350d4Q2 = this.LIZ;
        if (abstractC1040350d4Q2 == null || (vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(abstractC1040350d4Q2)) == null) {
            return;
        }
        vHSharedDataComponentLIZIZ.LJJIJL(new ALambdaS961S0100000_24(this, 10));
    }

    @Override // X.InterfaceC1040320d4N
    public final void LIZ(C1040310d4M params, Exception exc) {
        int i;
        Context contextLJIIIZ;
        C1038270d14 c1038270d14;
        C1038060d0j c1038060d0j;
        Intrinsics.checkNotNullParameter(params, "params");
        AbstractC1040350d4Q<?> abstractC1040350d4Q = this.LIZ;
        if (abstractC1040350d4Q != null && (c1038270d14 = (C1038270d14) abstractC1040350d4Q.LJIIIIZZ(C1038270d14.class)) != null && (c1038060d0j = (C1038060d0j) c1038270d14.LIZLLL) != null) {
            c1038270d14.LJIILL(c1038060d0j);
            c1038270d14.LJJI(c1038060d0j);
        }
        int i2 = params.LIZLLL;
        if (3 == i2 || 4 == i2) {
            if (C1037560czv.LIZ(i2)) {
                i = R.string.__res_0x7f110ea9;
            } else {
                i = R.string.__res_0x7f11b4dc;
            }
            AbstractC1040350d4Q<?> abstractC1040350d4Q2 = this.LIZ;
            if (abstractC1040350d4Q2 != null) {
                contextLJIIIZ = abstractC1040350d4Q2.LJIIIZ();
            } else {
                contextLJIIIZ = null;
            }
            C819590Vyk.LJFF(contextLJIIIZ, exc, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0123  */
    @Override // X.InterfaceC1040320d4N
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C1040310d4M r12, com.ss.android.ugc.aweme.comment.model.CommentDiggResponse r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive.BuryAction.LIZLLL(X.0d4M, com.ss.android.ugc.aweme.comment.model.CommentDiggResponse):void");
    }
}
