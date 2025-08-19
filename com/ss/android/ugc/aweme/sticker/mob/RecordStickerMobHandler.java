package com.ss.android.ugc.aweme.sticker.mob;

import X.C700190RRu;
import X.InterfaceC700170RRs;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordStickerMobHandler implements InterfaceC700170RRs {
    public final ShortVideoContext a;
    public final Lazy b;

    @Override // X.InterfaceC700170RRs
    public final int getPriority() {
        return C700190RRu.LIZ();
    }

    public RecordStickerMobHandler(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.a = shortVideoContext;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 829));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0045  */
    @Override // X.InterfaceC700170RRs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse LJJIJLIJ(X.C0RFV r9, X.C0R8K r10) {
        /*
            r8 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse r7 = r9.LIZ(r10)
            boolean r0 = r10 instanceof X.C700330RSi
            r6 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            r1 = 0
            if (r0 == 0) goto Lb7
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r8.a
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r2 = r0.getEditReportModel()
            kotlin.Lazy r0 = r8.b
            java.lang.Object r0 = r0.getValue()
            X.0RHn r0 = (X.C697520RHn) r0
            X.0RSi r10 = (X.C700330RSi) r10
            java.lang.String r4 = r0.LJIJ(r10)
            r2.setPropSelectedFrom(r4)
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r10.LIZ
            java.lang.String r0 = r0.getEffectId()
            r2.setPropId(r0)
            android.os.Bundle r1 = r10.LJ
            r5 = 1
            if (r1 == 0) goto L45
            java.lang.String r0 = "impr_position"
            java.lang.String r1 = r1.getString(r0)
            if (r1 != 0) goto L60
        L45:
            int r0 = r10.LIZIZ
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto L52
            r6 = 1
        L52:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L60
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
        L60:
            java.lang.String r0 = r1.toString()
            r2.setPropImprPosition(r0)
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r10.LIZ
            java.lang.String r0 = r0.getRecId()
            if (r0 != 0) goto L71
            java.lang.String r0 = "0"
        L71:
            r2.setPropReqId(r0)
            com.ss.android.ugc.effectmanager.effect.model.Effect r1 = r10.LIZ
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r8.a
            java.lang.Boolean r1 = X.C0RXB.LIZJ(r0, r1)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L88
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
        L88:
            r2.setDefaultProp(r3)
            kotlin.Lazy r0 = r8.b
            java.lang.Object r0 = r0.getValue()
            X.0RHn r0 = (X.C697520RHn) r0
            kotlin.Pair r0 = r0.LJJIIJ(r10, r4)
            java.lang.Object r0 = r0.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            r2.setPropTabType(r0)
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r10.LIZ
            int r0 = r0.getProvider()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2.setProvider(r0)
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r10.LIZ
            java.lang.String r0 = X.C418540GMn.LJIIJ(r0)
            r2.setAigcType(r0)
            return r7
        Lb7:
            boolean r0 = r10 instanceof X.C700320RSh
            if (r0 == 0) goto Lda
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r8.a
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            r0.setPropSelectedFrom(r1)
            r0.setPropId(r1)
            r0.setPropImprPosition(r1)
            r0.setPropReqId(r1)
            r0.setDefaultProp(r3)
            r0.setPropTabType(r1)
            r0.setProvider(r1)
            r0.setAigcType(r1)
            return r7
        Lda:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.mob.RecordStickerMobHandler.LJJIJLIJ(X.0RFV, X.0R8K):com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse");
    }
}
