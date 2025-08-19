package com.tt.miniapp.event.ad;

/* loaded from: classes4.dex */
public final class AdEventHelper {
    public static final AdEventHelper INSTANCE = new AdEventHelper();

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017 A[PHI: r3
      0x0017: PHI (r3v5 java.lang.String) = (r3v0 java.lang.String), (r3v6 java.lang.String) binds: [B:32:0x0076, B:9:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002b A[PHI: r2 r3
      0x002b: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:35:0x007a, B:15:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x002b: PHI (r3v4 java.lang.String) = (r3v1 java.lang.String), (r3v5 java.lang.String) binds: [B:35:0x007a, B:15:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0079 A[PHI: r3
      0x0079: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String), (r3v5 java.lang.String), (r3v5 java.lang.String) binds: [B:32:0x0076, B:11:0x001b, B:13:0x0023, B:15:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void stayPageEvent(com.bytedance.bdp.bdpbase.schema.SchemaInfo r7, long r8) {
        /*
            r6 = this;
            r5 = 0
            if (r7 == 0) goto L71
            org.json.JSONObject r1 = r7.getAdParams()
            if (r1 == 0) goto L75
            java.lang.String r0 = "cid"
            java.lang.String r3 = r1.optString(r0)
            if (r3 == 0) goto L75
            int r0 = r3.length()
            if (r0 <= 0) goto L75
        L17:
            org.json.JSONObject r1 = r7.getAdParams()
            if (r1 == 0) goto L79
            java.lang.String r0 = "group_id"
            java.lang.String r2 = r1.optString(r0)
            if (r2 == 0) goto L79
            int r0 = r2.length()
            if (r0 <= 0) goto L79
        L2b:
            org.json.JSONObject r1 = r7.getAdParams()
            if (r1 == 0) goto L37
            java.lang.String r0 = "log_extra"
            org.json.JSONObject r5 = r1.optJSONObject(r0)
        L37:
            if (r3 == 0) goto L71
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 != 0) goto L71
            if (r5 == 0) goto L71
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.tt.miniapp.ad.service.BdpAdDependService> r0 = com.tt.miniapp.ad.service.BdpAdDependService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r4 = r1.getService(r0)
            com.tt.miniapp.ad.service.BdpAdDependService r4 = (com.tt.miniapp.ad.service.BdpAdDependService) r4
            long r0 = java.lang.Long.parseLong(r3)
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            if (r2 == 0) goto L72
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r2)
            if (r0 == 0) goto L72
            long r0 = r0.longValue()
        L61:
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r8
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.adSourceStayPage(r3, r2, r5, r0)
        L71:
            return
        L72:
            r0 = 0
            goto L61
        L75:
            r3 = r5
            if (r7 == 0) goto L79
            goto L17
        L79:
            r2 = r5
            if (r7 == 0) goto L37
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.event.ad.AdEventHelper.stayPageEvent(com.bytedance.bdp.bdpbase.schema.SchemaInfo, long):void");
    }
}
