package com.bytedance.locallife.tempo2.yoga;

import com.facebook.yoga.YogaBaselineFunction;

/* loaded from: classes32.dex */
public final class TempoTextBaselineFunction implements YogaBaselineFunction {
    /* JADX WARN: Removed duplicated region for block: B:30:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
    @Override // com.facebook.yoga.YogaBaselineFunction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float baseline(final com.facebook.yoga.YogaNode r11, final float r12, final float r13) {
        /*
            r10 = this;
            r6 = 0
            r7 = r11
            if (r7 == 0) goto L99
            java.lang.Object r0 = r7.getData()
        L8:
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            if (r0 == 0) goto L96
            java.lang.Object r1 = r0.get()
        L10:
            boolean r0 = r1 instanceof com.bytedance.locallife.tempo2.view.holder.NodeViewHolder
            if (r0 == 0) goto L94
            com.bytedance.locallife.tempo2.view.holder.NodeHolder r1 = (com.bytedance.locallife.tempo2.view.holder.NodeHolder) r1
            if (r1 == 0) goto L94
            android.view.View r0 = r1.LJIILL()
            if (r0 == 0) goto L94
            int r0 = r0.getBaseline()
            float r0 = (float) r0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        L27:
            r3 = 0
            if (r0 == 0) goto L92
            float r5 = r0.floatValue()
        L2e:
            if (r7 == 0) goto L90
            java.lang.Object r0 = r7.getData()
        L34:
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            if (r0 == 0) goto L8e
            java.lang.Object r2 = r0.get()
        L3c:
            boolean r0 = r2 instanceof com.bytedance.locallife.tempo2.view.holder.NodeViewHolder
            if (r0 == 0) goto L8b
            com.bytedance.locallife.tempo2.view.holder.NodeHolder r2 = (com.bytedance.locallife.tempo2.view.holder.NodeHolder) r2
            if (r2 == 0) goto L8c
            android.view.View r1 = r2.LJIILL()
        L48:
            boolean r0 = r1 instanceof X.InterfaceC1871460ygv
            if (r0 == 0) goto L4f
            r6 = r1
            X.0ygv r6 = (X.InterfaceC1871460ygv) r6
        L4f:
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 >= 0) goto L79
            com.bytedance.locallife.tempo2.yoga.TempoTextBaselineFunction$baseline$1 r4 = new com.bytedance.locallife.tempo2.yoga.TempoTextBaselineFunction$baseline$1
            r9 = r13
            r8 = r12
            r4.<init>()
            java.lang.String r0 = "tempo-baseline-log"
            X.C1869390yda.LIZ(r0, r4)
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 > 0) goto L67
            int r0 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r0 <= 0) goto L78
        L67:
            if (r2 == 0) goto L78
            com.bytedance.locallife.tempo2.TempoView r0 = r2.LJIILIIL
            if (r0 == 0) goto L78
            com.bytedance.locallife.tempo2.helper.YogaErrorRecorder r1 = r0.getYogaErrorRecorder()
            if (r1 == 0) goto L78
            X.0ydT r0 = r2.LJFF
            r1.LIZ(r7, r0)
        L78:
            return r5
        L79:
            if (r7 == 0) goto L78
            if (r2 == 0) goto L78
            com.bytedance.locallife.tempo2.TempoView r0 = r2.LJIILIIL
            if (r0 == 0) goto L78
            com.bytedance.locallife.tempo2.helper.YogaErrorRecorder r0 = r0.getYogaErrorRecorder()
            if (r0 == 0) goto L78
            r0.LIZJ(r7)
            return r5
        L8b:
            r2 = r6
        L8c:
            r1 = r6
            goto L48
        L8e:
            r2 = r6
            goto L3c
        L90:
            r0 = r6
            goto L34
        L92:
            r5 = 0
            goto L2e
        L94:
            r0 = r6
            goto L27
        L96:
            r1 = r6
            goto L10
        L99:
            r0 = r6
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.yoga.TempoTextBaselineFunction.baseline(com.facebook.yoga.YogaNode, float, float):float");
    }
}
