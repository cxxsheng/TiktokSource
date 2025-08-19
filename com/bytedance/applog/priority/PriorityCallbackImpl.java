package com.bytedance.applog.priority;

import X.C12ZC;
import X.C20468714wM;
import X.C20469114wQ;
import X.C21659319iu;
import X.C21660019j1;
import X.C21664919jo;
import X.C21667419kD;
import X.C21668519kO;
import X.InterfaceC21418218l7;
import com.GlobalProxyLancet;
import com.bytedance.applog.monitor.v3.EventStage;
import com.bytedance.applog.monitor.v3.StageEventType;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.bdinstall.RangersHttpException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class PriorityCallbackImpl implements PriorityCallback {
    public static final List<String> loggerTags = Collections.singletonList("PriorityCallbackImpl");
    public final C21664919jo appLogInstance;

    @Override // com.bytedance.applog.priority.PriorityCallback
    public boolean isMonitorEnabled() {
        return this.appLogInstance.LJJJJL.a.LIZIZ;
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public boolean isNetworkAvailable() {
        return NetworkUtils.isNetworkAvailableFast(this.appLogInstance.LJIIIZ);
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public boolean isStageEnabled() {
        return this.appLogInstance.LJJJJL.LJIIIIZZ();
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public String getHeaderJson() {
        this.appLogInstance.LJJLIL.LIZLLL(0, loggerTags, "****** priority callback get header json...", new Object[0]);
        JSONObject header = this.appLogInstance.getHeader();
        if (header == null) {
            return null;
        }
        InterfaceC21418218l7 interfaceC21418218l7 = this.appLogInstance.LJIILL;
        if (interfaceC21418218l7 != null) {
            ((C21659319iu) interfaceC21418218l7).LIZ(header);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(header);
    }

    public PriorityCallbackImpl(C21664919jo c21664919jo) {
        this.appLogInstance = c21664919jo;
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public void monitorIncreaseStats(String str, int i) {
        this.appLogInstance.LJJJJL.LIZJ(i, str);
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public void monitorError(String str, String str2) {
        if (!isMonitorEnabled()) {
            return;
        }
        this.appLogInstance.LJJJJL.LJIIJJI(str, new Throwable(str2), true);
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public void printLog(int i, String str) {
        if (!this.appLogInstance.LLJJ()) {
            return;
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    this.appLogInstance.LJJLIL.LJFF(0, loggerTags, str, new Object[0]);
                    return;
                } else {
                    this.appLogInstance.LJJLIL.LJIILLIIL(loggerTags, str, null, new Object[0]);
                    return;
                }
            }
            this.appLogInstance.LJJLIL.LJIIJ(0, loggerTags, str, new Object[0]);
            return;
        }
        this.appLogInstance.LJJLIL.LIZLLL(0, loggerTags, str, new Object[0]);
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public PriorityHttpResponse doHttpPost(String str, byte[] bArr) {
        Object objValueOf;
        PriorityHttpResponse priorityHttpResponse;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C21664919jo c21664919jo = this.appLogInstance;
        C21668519kO c21668519kO = c21664919jo.LJJLIL;
        List<String> list = loggerTags;
        Object[] objArr = new Object[2];
        objArr[0] = str;
        if (c21664919jo.LLJJ()) {
            objValueOf = new String(bArr);
        } else {
            objValueOf = Integer.valueOf(bArr.length);
        }
        objArr[1] = objValueOf;
        c21668519kO.LIZLLL(0, list, "****** priority callback do http post, url: {}, buffer: {}", objArr);
        HashMap map = new HashMap();
        if (this.appLogInstance.LJJJJZ != null) {
            try {
                C21660019j1 c21660019j1LIZ = this.appLogInstance.LJJJJZ.LIZ(bArr);
                bArr = c21660019j1LIZ.LIZ;
                map.putAll(c21660019j1LIZ.LIZJ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.pri7.PriorityCallbackImpl", "doHttpPost", "java/lang/Throwable", ProfileManager.VERSION);
                this.appLogInstance.LJJLIL.LJIILLIIL(loggerTags, "****** log compress toBytes failed", th, new Object[0]);
                this.appLogInstance.LJJJJL.LJ(StatsCountKeys.COMPRESS_ERROR_COUNT, 1);
            }
        }
        if (this.appLogInstance.LJIJJ) {
            bArr = this.appLogInstance.LJ.LIZJ.LIZJ(bArr);
            map.remove("Content-Encoding");
            map.put("Content-Type", "application/octet-stream;tt-data=a");
        }
        C21664919jo c21664919jo2 = this.appLogInstance;
        try {
            String strPost = this.appLogInstance.getNetClient().post(c21664919jo2.LIZLLL.LIZ(c21664919jo2.LJIIIZ, str), map, bArr);
            if (C12ZC.LJIIIIZZ(strPost)) {
                priorityHttpResponse = new PriorityHttpResponse(CameraPositionSearchWaitTime.DEFAULT, "", strPost);
            } else {
                priorityHttpResponse = new PriorityHttpResponse(0, "response empty", null);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.app1.pri7.PriorityCallbackImpl", "doHttpPost", "java/lang/Throwable", ProfileManager.VERSION);
            if (th2 instanceof RangersHttpException) {
                RangersHttpException rangersHttpException = th2;
                int responseCode = rangersHttpException.getResponseCode();
                String message = rangersHttpException.getMessage();
                C21668519kO c21668519kO2 = this.appLogInstance.LJJLIL;
                List<String> list2 = loggerTags;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("****** send resultCode: ");
                sb.append(responseCode);
                c21668519kO2.LJIILLIIL(list2, StringBuilderCache.release(sb), th2, new Object[0]);
                priorityHttpResponse = new PriorityHttpResponse(responseCode, message, null);
            } else {
                priorityHttpResponse = new PriorityHttpResponse(0, th2.toString(), null);
            }
            C20469114wQ c20469114wQ = this.appLogInstance.LJJJJL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("send priority log error, url: ");
            sb2.append(str);
            c20469114wQ.LJIIJJI(StringBuilderCache.release(sb2), new Throwable(priorityHttpResponse.toString()), true);
        }
        this.appLogInstance.LJJLIL.LJFF(0, loggerTags, "****** priority request cost {}ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return priorityHttpResponse;
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public void monitorLatency(int i, int i2, int i3) {
        if (!isMonitorEnabled()) {
            return;
        }
        this.appLogInstance.LJJJJL.LJIIIZ(i, StageEventType.fromLabel(i2), i3);
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public void monitorStage(String str, String str2, int i, int i2, String str3, String str4, long j) {
        if (!isStageEnabled()) {
            return;
        }
        C21667419kD.LIZJ(this.appLogInstance.LJJJJL, EventStage.fromLabel(str), new C20468714wM(str2, i, str3, str4, j, StageEventType.fromLabel(i2)));
    }
}
