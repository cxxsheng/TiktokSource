package com.ss.android.downloadlib.addownload.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;

/* loaded from: classes35.dex */
public class OrderDownloadItem {
    public String bizType;
    public AdDownloadModel downloadModel;
    public boolean enableDownload;
    public AdDownloadEventConfig eventConfig;
    public long nextRequestInterval;
    public String orderId;
    public int orderStatus;

    public OrderItem generateOrderItem() {
        OrderItem orderItem = new OrderItem();
        orderItem.bizType = this.bizType;
        orderItem.orderId = this.orderId;
        orderItem.nextRequestInterval = this.nextRequestInterval;
        orderItem.lastRequestTime = System.currentTimeMillis();
        return orderItem;
    }

    public String getKey() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.bizType);
        sb.append(this.orderId);
        return StringBuilderCache.release(sb);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderDownloadItem{bizType='");
        sb.append(this.bizType);
        sb.append('\'');
        sb.append(", orderId='");
        sb.append(this.orderId);
        sb.append('\'');
        sb.append(", orderStatus=");
        sb.append(this.orderStatus);
        sb.append(", nextRequestInterval=");
        sb.append(this.nextRequestInterval);
        sb.append(", downloadModel=");
        sb.append(this.downloadModel);
        sb.append(", eventConfig=");
        sb.append(this.eventConfig);
        sb.append(", enableDownload=");
        sb.append(this.enableDownload);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(1:26)(15:109|21|(1:23)|107|28|(3:95|30|(4:32|(2:35|33)|111|36))|37|(1:39)(1:40)|41|99|42|93|43|46|(6:48|103|49|105|50|(2:52|(4:54|(1:60)|56|(1:62))(4:57|(1:59)(0)|56|(0))))(1:67))|99|42|93|43|46|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x018d, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x018e, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r12, "c.s.a.dow1.add1.mo.OrderDownloadItem", "fj", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.ss.android.downloadlib.addownload.GlobalInfo.getTTMonitor().monitorException(r12, "notificatonSetting set error");
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01a6 A[Catch: Exception -> 0x01fb, TRY_LEAVE, TryCatch #4 {Exception -> 0x01fb, blocks: (B:42:0x014c, B:46:0x019c, B:48:0x01a6, B:45:0x018e, B:43:0x0178), top: B:99:0x014c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e9 A[Catch: Exception -> 0x01f5, TRY_LEAVE, TryCatch #7 {Exception -> 0x01f5, blocks: (B:50:0x01bc, B:52:0x01c4, B:54:0x01ca, B:56:0x01d1, B:62:0x01e9, B:57:0x01d7), top: B:105:0x01bc }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.downloadlib.addownload.model.OrderDownloadItem fromJson(java.lang.String r17, org.json.JSONObject r18) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.addownload.model.OrderDownloadItem.fromJson(java.lang.String, org.json.JSONObject):com.ss.android.downloadlib.addownload.model.OrderDownloadItem");
    }
}
