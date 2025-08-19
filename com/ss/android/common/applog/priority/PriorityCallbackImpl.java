package com.ss.android.common.applog.priority;

import X.C12ZC;
import X.C20469114wQ;
import X.C21655719iK;
import X.C21657319ia;
import X.C21660019j1;
import X.C21668519kO;
import X.C466730IBw;
import X.InterfaceC21668419kN;
import android.content.Context;
import com.bytedance.applog.monitor.v3.EventStage;
import com.bytedance.applog.monitor.v3.StageEventType;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.applog.priority.PriorityCallback;
import com.bytedance.applog.priority.PriorityHttpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.frameworks.core.encrypt.TTEncryptUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes41.dex */
public class PriorityCallbackImpl implements PriorityCallback {
    public static final List<String> loggerTags = Collections.singletonList("PriorityCallbackImpl");
    public final Context context;
    public final InterfaceC21668419kN logger = C21668519kO.LJIJJ();

    @Override // com.bytedance.applog.priority.PriorityCallback
    public boolean isMonitorEnabled() {
        return C21657319ia.LIZ.a.LIZIZ;
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public boolean isNetworkAvailable() {
        return NetworkUtils.isNetworkAvailableFast(this.context);
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public boolean isStageEnabled() {
        return C21657319ia.LIZ.LJIIIIZZ();
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public String getHeaderJson() {
        this.logger.LJIIL(loggerTags, "****** priority callback get header json...", new Object[0]);
        return AppLog.getLogReaperHeaderCopyString();
    }

    public PriorityCallbackImpl(Context context) {
        this.context = context;
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public void monitorIncreaseStats(String str, int i) {
        C21657319ia.LIZ.LIZJ(i, str);
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public void monitorError(String str, String str2) {
        C21657319ia.LIZ.LJIIJJI(str, new Throwable(str2), true);
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public void printLog(int i, String str) {
        if (!C21655719iK.LJ()) {
            return;
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    this.logger.LJIIL(loggerTags, str, new Object[0]);
                    return;
                } else {
                    this.logger.LJIIJJI(loggerTags, str, new Object[0]);
                    return;
                }
            }
            this.logger.LIZJ(loggerTags, str, new Object[0]);
            return;
        }
        this.logger.LJIIIZ(loggerTags, str, new Object[0]);
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public PriorityHttpResponse doHttpPost(String str, byte[] bArr) {
        int i;
        PriorityHttpResponse priorityHttpResponse;
        byte[] bArrEncrypt = bArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.logger.LJIIIZ(loggerTags, "****** priority callback do http post, url: {}, buffer: {}", str, new String(bArrEncrypt));
        HashMap map = new HashMap();
        String strLJ = C466730IBw.LJ(NetUtil.addCommonParams(str, true), C466730IBw.LIZJ);
        if (AppLog.getLogEncryptSwitch()) {
            if (AppLog.getLogCompressor() != null) {
                try {
                    C21660019j1 c21660019j1LIZ = AppLog.getLogCompressor().LIZ(bArrEncrypt);
                    bArrEncrypt = c21660019j1LIZ.LIZ;
                    map.putAll(c21660019j1LIZ.LIZJ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.com.app1.pri7.PriorityCallbackImpl", "doHttpPost", "java/lang/Throwable", ProfileManager.VERSION);
                    C21668519kO.LJIJJ().LJIILLIIL(loggerTags, "****** log compress toBytes failed", th, new Object[0]);
                    C20469114wQ c20469114wQ = C21657319ia.LIZ;
                    c20469114wQ.LJ(StatsCountKeys.COMPRESS_ERROR_COUNT, 1);
                    c20469114wQ.LJIIJJI("priority compress error", th, true);
                }
            }
            try {
                bArrEncrypt = TTEncryptUtils.encrypt(bArrEncrypt, bArrEncrypt.length);
                map.remove("Content-Encoding");
                map.put("Content-Type", "application/octet-stream;tt-data=a");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLJ);
                sb.append("&");
                sb.append("tt_data");
                sb.append("=a");
                strLJ = StringBuilderCache.release(sb);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.com.app1.pri7.PriorityCallbackImpl", "doHttpPost", "java/lang/Throwable", ProfileManager.VERSION);
                C21668519kO.LJIJJ().LJIILLIIL(loggerTags, "****** log encrypt failed", th2, new Object[0]);
                C20469114wQ c20469114wQ2 = C21657319ia.LIZ;
                c20469114wQ2.LJ(StatsCountKeys.ENCRYPT_ERROR_COUNT, 1);
                c20469114wQ2.LJIIJJI("priority encrypt error", th2, true);
            }
        }
        if (bArrEncrypt != null && bArrEncrypt.length != 0) {
            PriorityHttpResponse priorityHttpResponse2 = new PriorityHttpResponse(0, "unknown error", null);
            try {
                String strPost = NetworkClient.getDefault().post(strLJ, bArrEncrypt, map, (NetworkClient.ReqContext) null);
                if (C12ZC.LJIIIIZZ(strPost)) {
                    priorityHttpResponse = new PriorityHttpResponse(CameraPositionSearchWaitTime.DEFAULT, "", strPost);
                } else {
                    priorityHttpResponse = new PriorityHttpResponse(0, "response empty", null);
                }
                i = 1;
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.com.app1.pri7.PriorityCallbackImpl", "doHttpPost", "java/lang/Throwable", ProfileManager.VERSION);
                if (th3 instanceof CommonHttpException) {
                    CommonHttpException commonHttpException = th3;
                    int responseCode = commonHttpException.getResponseCode();
                    String message = commonHttpException.getMessage();
                    InterfaceC21668419kN interfaceC21668419kN = this.logger;
                    List<String> list = loggerTags;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("****** send resultCode: ");
                    sb2.append(responseCode);
                    interfaceC21668419kN.LJIILLIIL(list, StringBuilderCache.release(sb2), th3, new Object[0]);
                    priorityHttpResponse2 = new PriorityHttpResponse(responseCode, message, null);
                }
                C20469114wQ c20469114wQ3 = C21657319ia.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("send priority log error, url: ");
                sb3.append(strLJ);
                i = 1;
                c20469114wQ3.LJIIJJI(StringBuilderCache.release(sb3), th3, true);
                priorityHttpResponse = priorityHttpResponse2;
            }
            InterfaceC21668419kN interfaceC21668419kN2 = this.logger;
            List<String> list2 = loggerTags;
            Object[] objArr = new Object[i];
            objArr[0] = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
            interfaceC21668419kN2.LJIIL(list2, "****** priority request cost {}ms", objArr);
            return priorityHttpResponse;
        }
        C21657319ia.LIZ.LJIIJJI("priority post with empty body", null, true);
        return new PriorityHttpResponse(0, "body empty", null);
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public void monitorLatency(int i, int i2, int i3) {
        C21657319ia.LIZ.LJIIIZ(i, StageEventType.fromLabel(i2), i3);
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public void monitorStage(String str, String str2, int i, int i2, String str3, String str4, long j) {
        C21657319ia.LIZ.LJIIZILJ(str2, i, EventStage.fromLabel(str), str3, str4, j, StageEventType.fromLabel(i2));
    }
}
