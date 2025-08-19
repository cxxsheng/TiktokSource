package com.taobao.accs.flowcontrol;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.taobao.accs.utl.ALog;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public class FlowControl {
    public FlowCtrlInfoHolder a;

    public static class FlowControlInfo implements Serializable {
        public static final long serialVersionUID = -2259991484877844919L;
        public String bizId;
        public long delayTime;
        public long expireTime;
        public String serviceId;
        public long startTime;
        public int status;

        public boolean isExpired() {
            if (System.currentTimeMillis() - (this.startTime + this.expireTime) > 0) {
                return true;
            }
            return false;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer("flow ctrl serviceId:");
            stringBuffer.append(this.serviceId);
            stringBuffer.append(" bizId:");
            stringBuffer.append(this.bizId);
            stringBuffer.append(" status:");
            stringBuffer.append(this.status);
            stringBuffer.append(" delayTime:");
            stringBuffer.append(this.delayTime);
            stringBuffer.append(" startTime:");
            stringBuffer.append(this.startTime);
            stringBuffer.append(" expireTime:");
            stringBuffer.append(this.expireTime);
            return stringBuffer.toString();
        }

        public FlowControlInfo(String str, String str2, int i, long j, long j2, long j3) {
            this.serviceId = str;
            this.bizId = str2;
            this.status = i;
            this.delayTime = j;
            this.expireTime = j2 <= 0 ? 0L : j2;
            this.startTime = j3 <= 0 ? 0L : j3;
        }
    }

    private void a() {
        FlowCtrlInfoHolder flowCtrlInfoHolder = this.a;
        if (flowCtrlInfoHolder != null && flowCtrlInfoHolder.flowCtrlMap != null) {
            synchronized (this) {
                Iterator<Map.Entry<String, FlowControlInfo>> it = this.a.flowCtrlMap.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().isExpired()) {
                        it.remove();
                    }
                }
            }
        }
    }

    private boolean a(long j, long j2) {
        if (j != 0 && j2 > 0) {
            return true;
        }
        ALog.e("FlowControl", "error flow ctrl info", new Object[0]);
        return false;
    }

    public static class FlowCtrlInfoHolder implements Serializable {
        public static final long serialVersionUID = 6307563052429742524L;
        public Map<String, FlowControlInfo> flowCtrlMap;

        public FlowControlInfo get(String str, String str2) {
            if (this.flowCtrlMap == null) {
                return null;
            }
            if (!TextUtils.isEmpty(str2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_");
                sb.append(str2);
                str = StringBuilderCache.release(sb);
            }
            return this.flowCtrlMap.get(str);
        }

        public void put(String str, String str2, FlowControlInfo flowControlInfo) {
            if (!TextUtils.isEmpty(str2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_");
                sb.append(str2);
                str = StringBuilderCache.release(sb);
            }
            if (this.flowCtrlMap == null) {
                this.flowCtrlMap = new HashMap();
            }
            this.flowCtrlMap.put(str, flowControlInfo);
        }
    }

    public long a(String str, String str2) {
        long j;
        long j2;
        long j3;
        long j4;
        FlowCtrlInfoHolder flowCtrlInfoHolder = this.a;
        long j5 = 0;
        if (flowCtrlInfoHolder == null || flowCtrlInfoHolder.flowCtrlMap == null || TextUtils.isEmpty(str)) {
            return 0L;
        }
        synchronized (this) {
            FlowControlInfo flowControlInfo = this.a.get("ALL", null);
            FlowControlInfo flowControlInfo2 = this.a.get("ALL_BRUSH", null);
            FlowControlInfo flowControlInfo3 = this.a.get(str, null);
            FlowControlInfo flowControlInfo4 = this.a.get(str, str2);
            if (flowControlInfo != null && !flowControlInfo.isExpired()) {
                j = flowControlInfo.delayTime;
            } else {
                j = 0;
            }
            if (flowControlInfo2 != null && !flowControlInfo2.isExpired()) {
                j2 = flowControlInfo2.delayTime;
            } else {
                j2 = 0;
            }
            if (flowControlInfo3 != null && !flowControlInfo3.isExpired()) {
                j3 = flowControlInfo3.delayTime;
            } else {
                j3 = 0;
            }
            if (flowControlInfo4 != null && !flowControlInfo4.isExpired()) {
                j5 = flowControlInfo4.delayTime;
            }
            j4 = -1;
            if (j != -1 && j5 != -1 && j3 != -1) {
                if (j2 == -1) {
                    j4 = -1000;
                } else {
                    if (j > j5) {
                        j4 = j;
                    } else {
                        j4 = j5;
                    }
                    if (j4 <= j3) {
                        j4 = j3;
                    }
                }
            }
            if ((flowControlInfo4 != null && flowControlInfo4.isExpired()) || (flowControlInfo != null && flowControlInfo.isExpired())) {
                a();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFlowCtrlDelay service ");
        sb.append(str);
        sb.append(" biz ");
        sb.append(str2);
        sb.append(" result:");
        sb.append(j4);
        sb.append(" global:");
        sb.append(j);
        sb.append(" serviceDelay:");
        sb.append(j3);
        sb.append(" bidDelay:");
        sb.append(j5);
        ALog.e("FlowControl", StringBuilderCache.release(sb), new Object[0]);
        return j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0125 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int a(java.util.Map<java.lang.Integer, java.lang.String> r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.accs.flowcontrol.FlowControl.a(java.util.Map, java.lang.String):int");
    }
}
