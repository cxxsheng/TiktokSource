package com.bytedance.android.livesdk.player.layout;

/* loaded from: classes16.dex */
public final class RevenuePlayerLayoutManagerKt {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C0ZP0 LIZ(com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext r20) {
        /*
            r1 = r20
            kotlin.jvm.functions.Function0 r2 = r1.getExtraPreviewLayoutDataFunc()
            r0 = 0
            if (r2 == 0) goto La1
            java.lang.Object r2 = r2.invoke()
            com.bytedance.android.live.platformplayer.layout.ExtraLayoutData r2 = (com.bytedance.android.live.platformplayer.layout.ExtraLayoutData) r2
            if (r2 == 0) goto La1
            com.bytedance.android.live.platformplayer.layout.RevenueLayoutdata r2 = r2.getRevenueLayoutData()
            if (r2 == 0) goto La1
            X.0ZOt r6 = new X.0ZOt
            boolean r5 = r2.getHasPkBar()
            int r4 = r2.getPkBarHeightInPx()
            boolean r3 = r2.getTransForTop()
            int r2 = r2.getTopReserveHeight()
            r6.<init>(r5, r4, r3, r2)
        L2c:
            boolean r8 = r1.isPad()
            boolean r9 = r1.isFoldScreenFullType()
            boolean r10 = r1.isPortrait()
            X.0OpC r2 = new com.bytedance.android.livesdk.config.SSettingKey<java.lang.Boolean>() { // from class: X.0OpC
                static {
                    /*
                        X.0OpC r0 = new X.0OpC
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0OpC) X.0OpC.LIZ X.0OpC
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C635310OpC.<clinit>():void");
                }

                {
                    /*
                        r6 = this;
                        java.lang.String r1 = "live_fix_in_live_room_condition"
                        java.lang.String r2 = "修改直播间内场景判断"
                        java.lang.Boolean r3 = java.lang.Boolean.TRUE
                        r5 = 1
                        r0 = r6
                        r4 = r3
                        r0.<init>(r1, r2, r3, r4, r5)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C635310OpC.<init>():void");
                }
            }
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L92
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene r2 = com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene.LIZ
            r2.getClass()
            java.util.List<X.0ZP4> r3 = com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene.LJIJJLI
            X.0ZP4 r2 = r1.getUseScene()
            boolean r2 = r3.contains(r2)
            if (r2 != 0) goto L9f
        L57:
            r12 = 1
        L58:
            int r13 = r1.getContainerWidth()
            int r14 = r1.getContainerHeight()
            int r15 = r1.getVideoWidth()
            int r16 = r1.getVideoHeight()
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r17 = r1.getStreamType()
            android.content.Context r18 = r1.getActivityContext()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r11 = r1.LJIIJJI
            X.0ZOr r2 = r1.LJIL
            if (r2 == 0) goto L81
            X.0ZOs r0 = new X.0ZOs
            int r4 = r2.LIZ
            int r3 = r2.LIZIZ
            int r2 = r2.LIZJ
            r0.<init>(r4, r3, r2)
        L81:
            X.0ZP0 r5 = new X.0ZP0
            kotlin.jvm.internal.ALambdaS927S0100000_43 r7 = new kotlin.jvm.internal.ALambdaS927S0100000_43
            r2 = 395(0x18b, float:5.54E-43)
            r7.<init>(r1, r2)
            r20 = 8192(0x2000, float:1.14794E-41)
            r19 = r0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return r5
        L92:
            X.0ZP4 r3 = r1.getUseScene()
            X.0ZP5 r2 = X.C0ZP4.LIZIZ
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
            if (r2 != 0) goto L9f
            goto L57
        L9f:
            r12 = 0
            goto L58
        La1:
            r6 = r0
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.layout.RevenuePlayerLayoutManagerKt.LIZ(com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext):X.0ZP0");
    }
}
