package com.bytedance.bdp.app.miniapp.pkg.config;

/* loaded from: classes43.dex */
public final class NetworkTimeout {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public final long getDownloadFile() {
        return this.LIZJ;
    }

    public final long getRequest() {
        return this.LIZ;
    }

    public final long getUploadFile() {
        return this.LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NetworkTimeout(org.json.JSONObject r9) {
        /*
            r8 = this;
            r8.<init>()
            r6 = 1
            r3 = 60000(0xea60, double:2.9644E-319)
            if (r9 == 0) goto L89
            java.lang.String r0 = "request"
            long r0 = r9.optLong(r0)
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            long r1 = r5.longValue()
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 > 0) goto L89
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L89
            long r0 = r5.longValue()
        L24:
            r8.LIZ = r0
            if (r9 == 0) goto L85
            java.lang.String r0 = "uploadFile"
            long r0 = r9.optLong(r0)
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            long r1 = r5.longValue()
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 > 0) goto L85
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L85
            long r0 = r5.longValue()
        L42:
            r8.LIZIZ = r0
            if (r9 == 0) goto L81
            java.lang.String r0 = "downloadFile"
            long r0 = r9.optLong(r0)
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            long r1 = r5.longValue()
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 > 0) goto L81
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L81
            long r0 = r5.longValue()
        L60:
            r8.LIZJ = r0
            if (r9 == 0) goto L7e
            java.lang.String r0 = "connectSocket"
            long r0 = r9.optLong(r0)
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            long r1 = r5.longValue()
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 > 0) goto L7e
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L7e
            long r3 = r5.longValue()
        L7e:
            r8.LIZLLL = r3
            return
        L81:
            r0 = 60000(0xea60, double:2.9644E-319)
            goto L60
        L85:
            r0 = 60000(0xea60, double:2.9644E-319)
            goto L42
        L89:
            r0 = 60000(0xea60, double:2.9644E-319)
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.pkg.config.NetworkTimeout.<init>(org.json.JSONObject):void");
    }
}
