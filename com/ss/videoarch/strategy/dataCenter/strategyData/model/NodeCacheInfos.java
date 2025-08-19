package com.ss.videoarch.strategy.dataCenter.strategyData.model;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes3.dex */
public class NodeCacheInfos {
    public String mNodeDomain = "none";
    public String mNodeNetworkType = "none";
    public String mNodeIps = "none";
    public int mNodeTTL = 300000;
    public String mUpdateTime = "";
    public String mCreateTime = "";

    public String getIpFromIps() {
        String str = this.mNodeIps;
        if (str != null && !TextUtils.isEmpty(str) && !this.mNodeIps.equals("none")) {
            String[] strArrSplit = this.mNodeIps.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (strArrSplit.length > 0) {
                return strArrSplit[0];
            }
            return null;
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("domain: ");
        sb.append(this.mNodeDomain);
        sb.append(",network:");
        sb.append(this.mNodeNetworkType);
        sb.append(",ips:");
        sb.append(this.mNodeIps);
        sb.append(",ttl:");
        sb.append(this.mNodeTTL);
        sb.append(",update_time:");
        sb.append(this.mUpdateTime);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject queryIp(java.lang.String r14, java.lang.String r15) {
        /*
            r13 = this;
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            r2 = 2
            java.lang.String[] r7 = new java.lang.String[r2]
            java.lang.String r0 = com.ss.videoarch.strategy.dataCenter.strategyData.NodeTableOperate.NODE_IPS
            r3 = 0
            r7[r3] = r0
            java.lang.String r0 = "update_time"
            r4 = 1
            r7[r4] = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = com.ss.videoarch.strategy.dataCenter.strategyData.NodeTableOperate.NODE_DOMAIN
            r1.append(r0)
            java.lang.String r0 = " = ? and "
            r1.append(r0)
            java.lang.String r0 = com.ss.videoarch.strategy.dataCenter.strategyData.NodeTableOperate.NODE_NETWORK
            r1.append(r0)
            java.lang.String r0 = " = ? "
            r1.append(r0)
            java.lang.String r8 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String[] r9 = new java.lang.String[r2]
            r9[r3] = r14
            java.lang.String r0 = java.lang.String.valueOf(r15)
            r9[r4] = r0
            java.lang.String r6 = com.ss.videoarch.strategy.dataCenter.strategyData.NodeTableOperate.TABLE_NAME_NODE
            r10 = 0
            r11 = r10
            r12 = r10
            android.database.Cursor r6 = com.ss.videoarch.strategy.dataCenter.strategyData.BaseTableOperate.query(r6, r7, r8, r9, r10, r11, r12)
            java.lang.String r8 = "reason"
            java.lang.String r7 = "code"
            r9 = -1
            if (r6 == 0) goto L91
            int r0 = r6.getCount()     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            if (r0 == 0) goto L91
            r1 = -1
        L51:
            boolean r0 = r6.moveToNext()     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            if (r0 == 0) goto L92
            java.lang.String r0 = r6.getString(r3)     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            r13.mNodeIps = r0     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            java.lang.String r1 = r6.getString(r4)     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            r13.mUpdateTime = r1     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            java.lang.String r0 = com.ss.videoarch.strategy.dataCenter.strategyData.BaseTableOperate.getCurrentTimeFormat()     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            long r10 = com.ss.videoarch.strategy.dataCenter.strategyData.BaseTableOperate.calDiffOfTime(r1, r0)     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            com.ss.videoarch.strategy.dataCenter.config.LSSettings r0 = com.ss.videoarch.strategy.dataCenter.config.LSSettings.inst()     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            com.ss.videoarch.strategy.dataCenter.config.model.PersistenceConfigInfo r0 = r0.mPersistenceConfigInfo     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            int r0 = r0.mNodeCacheTime     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            long r1 = (long) r0     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 >= 0) goto L7e
            java.lang.String r2 = r13.getIpFromIps()     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            r1 = 0
            goto L80
        L7e:
            r2 = 0
            r1 = 1
        L80:
            if (r2 == 0) goto L51
            java.lang.String r0 = "Ip"
            r5.put(r0, r2)     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            r5.put(r7, r3)     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            r5.put(r8, r1)     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            r6.close()
            return r5
        L91:
            r1 = -1
        L92:
            r5.put(r7, r9)     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            r5.put(r8, r1)     // Catch: java.lang.Exception -> L9b java.lang.Throwable -> Lae
            if (r6 == 0) goto Lad
            goto Laa
        L9b:
            r4 = move-exception
            java.lang.String r3 = "c.s.vid8.str.dataCenter.strategyData.mo.NodeCacheInfos"
            java.lang.String r2 = "queryIp"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lae
            if (r6 == 0) goto Lad
        Laa:
            r6.close()
        Lad:
            return r5
        Lae:
            r0 = move-exception
            if (r6 == 0) goto Lb4
            r6.close()
        Lb4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.dataCenter.strategyData.model.NodeCacheInfos.queryIp(java.lang.String, java.lang.String):org.json.JSONObject");
    }
}
