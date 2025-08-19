package com.ss.android.ugc.aweme.poi.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public class PoiOwner implements Serializable {

    @SerializedName("avatar_url")
    public String avatar;

    @SerializedName("claim_url")
    public String claimUrl;

    @SerializedName("crypto_owner_id")
    public String cryptedId;

    @SerializedName("enterprise_verify_reason")
    public String enterpriseVerifyReason;

    @SerializedName("owner_id")
    public String id;

    @SerializedName("owner_name")
    public String name;

    @SerializedName("open_day")
    public String openDay;

    @SerializedName("open_time")
    public String openTime;

    @SerializedName("signature")
    public String signature;

    public String getUserSecId() {
        return this.cryptedId;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String appendBusinessTime(java.lang.String[] r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r0 = r8.openDay
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r0)
            if (r0 != 0) goto L85
            if (r9 == 0) goto L85
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r0 = r8.openDay
            java.lang.String r4 = ","
            java.lang.String[] r6 = r0.split(r4)
            int r1 = r6.length
            int r0 = r9.length
            if (r1 <= r0) goto L1e
            java.lang.String r0 = r8.openTime
            return r0
        L1e:
            r5 = 0
            r7 = -1
            r2 = -1
        L21:
            int r0 = r6.length
            if (r5 >= r0) goto L50
            r1 = r6[r5]
            java.lang.String r0 = "1"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L40
            if (r7 >= 0) goto L36
            r0 = r9[r5]
            r3.append(r0)
            r7 = r5
        L36:
            int r0 = r6.length
            int r0 = r0 + (-1)
            if (r5 >= r0) goto L3f
            r2 = r5
        L3c:
            int r5 = r5 + 1
            goto L21
        L3f:
            r2 = r5
        L40:
            if (r7 == r2) goto L4a
            r3.append(r10)
            r0 = r9[r2]
            r3.append(r0)
        L4a:
            r3.append(r4)
            r7 = -1
            r2 = -1
            goto L3c
        L50:
            int r0 = r3.length()
            if (r0 <= 0) goto L6f
            int r1 = r3.lastIndexOf(r4)
            int r0 = r3.length()
            int r0 = r0 + (-1)
            java.lang.String r2 = " "
            if (r1 != r0) goto L81
            int r1 = r3.lastIndexOf(r4)
            int r0 = r3.length()
            r3.replace(r1, r0, r2)
        L6f:
            java.lang.String r0 = r8.openTime
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r0)
            if (r0 != 0) goto L7c
            java.lang.String r0 = r8.openTime
            r3.append(r0)
        L7c:
            java.lang.String r0 = r3.toString()
            return r0
        L81:
            r3.append(r2)
            goto L6f
        L85:
            java.lang.String r0 = r8.openTime
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.model.PoiOwner.appendBusinessTime(java.lang.String[], java.lang.String):java.lang.String");
    }
}
