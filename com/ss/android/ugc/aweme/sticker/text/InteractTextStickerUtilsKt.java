package com.ss.android.ugc.aweme.sticker.text;

import java.math.BigDecimal;

/* loaded from: classes10.dex */
public final class InteractTextStickerUtilsKt {
    public static final float LIZ(float f) {
        return new BigDecimal(f).setScale(4, 1).floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r13) {
        /*
            java.lang.String r0 = "struct"
            r4 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.List r0 = r4.getTextInteraction()
            r9 = 0
            java.lang.String r2 = ""
            if (r0 == 0) goto L2d
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r3 = r0.iterator()
        L18:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2f
            java.lang.Object r1 = r3.next()
            r0 = r1
            com.ss.ugc.aweme.TextInteractionStickerStruct r0 = (com.ss.ugc.aweme.TextInteractionStickerStruct) r0
            com.ss.android.ugc.aweme.sticker.data.MentionStruct r0 = r0.mentionInfo
            if (r0 == 0) goto L18
            r5.add(r1)
            goto L18
        L2d:
            r3 = r2
            goto L45
        L2f:
            java.lang.String r6 = ","
            r7 = 0
            r0 = 76
            kotlin.jvm.internal.AFLambdaS373S0000000_17 r11 = kotlin.jvm.internal.AFLambdaS373S0000000_17.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS373S0000000_17 r11 = (kotlin.jvm.internal.AFLambdaS373S0000000_17) r11
            r12 = 30
            r8 = r7
            r10 = r7
            r13 = r7
            java.lang.String r3 = kotlin.collections.CollectionsKt.joinToString$default(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r3 == 0) goto L2d
        L45:
            java.util.List r0 = r4.getTextInteraction()
            if (r0 == 0) goto L81
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r0.iterator()
        L54:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r1 = r4.next()
            r0 = r1
            com.ss.ugc.aweme.TextInteractionStickerStruct r0 = (com.ss.ugc.aweme.TextInteractionStickerStruct) r0
            com.ss.android.ugc.aweme.sticker.data.HashtagStruct r0 = r0.hashtagInfo
            if (r0 == 0) goto L54
            r5.add(r1)
            goto L54
        L69:
            java.lang.String r6 = ","
            r7 = 0
            r0 = 75
            kotlin.jvm.internal.AFLambdaS373S0000000_17 r11 = kotlin.jvm.internal.AFLambdaS373S0000000_17.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS373S0000000_17 r11 = (kotlin.jvm.internal.AFLambdaS373S0000000_17) r11
            r12 = 30
            r8 = r7
            r9 = r9
            r10 = r7
            r13 = r7
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r0 == 0) goto L81
            r2 = r0
        L81:
            kotlin.jvm.internal.ALambdaS21S2000000_9 r1 = new kotlin.jvm.internal.ALambdaS21S2000000_9
            r0 = 8
            r1.<init>(r3, r2, r0)
            java.lang.String r0 = "black_market_text_sticker_mark"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.text.InteractTextStickerUtilsKt.LIZLLL(com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x027c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0297 A[PHI: r19
      0x0297: PHI (r19v2 float) = (r19v1 float), (r19v1 float), (r19v4 float) binds: [B:66:0x0221, B:87:0x0287, B:88:0x0289] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct LIZIZ(android.content.Context r24, com.ss.android.ugc.tools.sticker.text.TextStickerModel r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.text.InteractTextStickerUtilsKt.LIZIZ(android.content.Context, com.ss.android.ugc.tools.sticker.text.TextStickerModel, int, int):com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct");
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x02df A[Catch: JSONException -> 0x02ee, TryCatch #2 {JSONException -> 0x02ee, blocks: (B:86:0x02d9, B:89:0x02e2, B:88:0x02df), top: B:100:0x02d9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct> LIZJ(java.util.List<com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2> r32, java.util.List<? extends X.C733600SjL> r33, kotlin.jvm.functions.Function2<? super android.graphics.PointF, ? super X.C734710Sl8, ? extends android.graphics.PointF> r34, kotlin.jvm.functions.Function2<? super android.graphics.PointF, ? super X.C734710Sl8, ? extends android.graphics.PointF> r35) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.text.InteractTextStickerUtilsKt.LIZJ(java.util.List, java.util.List, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2):java.util.List");
    }
}
