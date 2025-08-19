package com.ss.avframework.livestreamv2.utils;

import X.C1767280vyt;
import android.text.TextUtils;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.bpea.entry.auth.CertAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.utils.AVLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class PrivacyCertManager {
    public static PrivacyCertManager instance;
    public ThreadLocal<CertUnit>[] certList = new ThreadLocal[2];
    public final Object certListFence = new Object();

    public static synchronized PrivacyCertManager getInstance() {
        if (instance == null) {
            instance = new PrivacyCertManager();
        }
        return instance;
    }

    public static class CertUnit {
        public Object cert;
        public int certType;
        public String methodName;

        private String getDataType(int i) {
            if (i == 0) {
                return UGCMonitor.TYPE_VIDEO;
            }
            if (i != 1) {
                return null;
            }
            return "audio";
        }

        public void check() throws Exception {
            String dataType = getDataType(this.certType);
            if (!TextUtils.isEmpty(dataType) && this.cert != null && !TextUtils.isEmpty(this.methodName)) {
                CheckResult checkResultCheckSDKCert = CertAuthEntry.checkSDKCert((Cert) this.cert, new String[]{dataType}, "LiveCore", this.methodName);
                if (checkResultCheckSDKCert != null) {
                    JSONObject translateResult = CertAuthEntry.getTranslateResult(checkResultCheckSDKCert);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CertAuthEntry.checkSDKCert result: ");
                    sb.append(translateResult);
                    AVLog.iow("PrivacyCertManager", StringBuilderCache.release(sb));
                    return;
                }
                throw new Exception("checkSDKCert returns null.");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CertUnit.check: certType ");
            sb2.append(this.certType);
            sb2.append(", cert ");
            sb2.append(this.cert);
            sb2.append(", methodName ");
            sb2.append(this.methodName);
            AVLog.iow("PrivacyCertManager", StringBuilderCache.release(sb2));
        }

        public CertUnit(int i, Object obj, String str) {
            this.certType = i;
            this.cert = obj;
            this.methodName = str;
        }
    }

    public static class RunnableWithCert implements Runnable {
        public CallbackRunnable _d_p;
        public HashMap<Integer, CertUnit> certMap = new HashMap<>();
        public Runnable runnable;

        @Override // java.lang.Runnable
        public void run() {
            for (Map.Entry<Integer, CertUnit> entry : this.certMap.entrySet()) {
                PrivacyCertManager.getInstance().saveCert(entry.getKey().intValue(), entry.getValue());
            }
            Runnable runnable = this.runnable;
            if (runnable != null) {
                runnable.run();
            }
            Iterator<Integer> it = this.certMap.keySet().iterator();
            while (it.hasNext()) {
                PrivacyCertManager.getInstance().popCert(it.next().intValue());
            }
        }

        public RunnableWithCert(Runnable runnable, int[] iArr) {
            this.runnable = runnable;
            for (int i : iArr) {
                if (i >= 0 && i < 2) {
                    this.certMap.put(Integer.valueOf(i), PrivacyCertManager.getInstance().popCert(i));
                }
            }
        }
    }

    public CertUnit popCert(int i) {
        CertUnit certUnit = null;
        if (i < 0 || i >= 2) {
            return null;
        }
        synchronized (this.certListFence) {
            ThreadLocal<CertUnit> threadLocal = this.certList[i];
            if (threadLocal != null) {
                CertUnit certUnit2 = threadLocal.get();
                this.certList[i].set(null);
                certUnit = certUnit2;
            }
        }
        return certUnit;
    }

    public static void cameraDisconnectWithCert(C1767280vyt c1767280vyt) {
        CertUnit certUnitPopCert = getInstance().popCert(0);
        if (certUnitPopCert != null) {
            try {
                Object obj = certUnitPopCert.cert;
                if (obj == null || (obj instanceof Cert)) {
                    AVLog.ioi("PrivacyCertManager", "TECameraCapture.disConnect with Cert");
                    Cert cert = (Cert) certUnitPopCert.cert;
                    c1767280vyt.getClass();
                    TECameraServer tECameraServer = TECameraServer.INSTANCE;
                    tECameraServer.registerFpsConfigListener(null);
                    tECameraServer.disConnect(c1767280vyt, cert);
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.pri10", "camdis19wcer", "java/lang/Exception", ProfileManager.VERSION);
                AVLog.logToIODevice(6, "PrivacyCertManager", "cameraDisconnectWithCert failed", e);
                AVLog.logKibana(6, "PrivacyCertManager", "cameraDisconnectWithCert failed", e);
            }
        }
        c1767280vyt.getClass();
        TECameraServer tECameraServer2 = TECameraServer.INSTANCE;
        tECameraServer2.registerFpsConfigListener(null);
        tECameraServer2.disConnect(c1767280vyt, null);
    }

    public void saveCert(int i, CertUnit certUnit) {
        if (i >= 0 && i < 2) {
            synchronized (this.certListFence) {
                ThreadLocal<CertUnit> threadLocal = this.certList[i];
                if (threadLocal != null && threadLocal.get() != null) {
                    AVLog.ioe("PrivacyCertManager", "save cert while it's not emptied before.");
                    AVLog.logKibana(6, "PrivacyCertManager", "save cert while it's not emptied before.", new Throwable());
                }
                ThreadLocal<CertUnit>[] threadLocalArr = this.certList;
                if (threadLocalArr[i] == null) {
                    threadLocalArr[i] = new ThreadLocal<>();
                }
                this.certList[i].set(certUnit);
            }
        }
    }

    public static int cameraConnectWithCert(C1767280vyt c1767280vyt, TECameraSettings tECameraSettings) {
        CertUnit certUnitPopCert = getInstance().popCert(0);
        if (certUnitPopCert != null) {
            try {
                Object obj = certUnitPopCert.cert;
                if (obj == null || (obj instanceof Cert)) {
                    AVLog.ioi("PrivacyCertManager", "TECameraCapture.connect with Cert");
                    return c1767280vyt.LIZJ(tECameraSettings, (Cert) certUnitPopCert.cert);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.pri10", "camcon9wcer", "java/lang/Exception", ProfileManager.VERSION);
                AVLog.logToIODevice(6, "PrivacyCertManager", "cameraConnectWithCert failed", e);
                AVLog.logKibana(6, "PrivacyCertManager", "cameraConnectWithCert failed", e);
                return -1128616532;
            }
        }
        return c1767280vyt.LIZJ(tECameraSettings, null);
    }

    public static void switchCameraWithCert(C1767280vyt c1767280vyt, int i) {
        CertUnit certUnitPopCert = getInstance().popCert(0);
        if (certUnitPopCert != null) {
            try {
                Object obj = certUnitPopCert.cert;
                if (obj == null || (obj instanceof Cert)) {
                    AVLog.ioi("PrivacyCertManager", "TECameraCapture.switchCamera with Cert");
                    Cert cert = (Cert) certUnitPopCert.cert;
                    c1767280vyt.getClass();
                    TECameraServer.INSTANCE.switchCamera(c1767280vyt, i, cert);
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.pri10", "swcamwcer", "java/lang/Exception", ProfileManager.VERSION);
                AVLog.logToIODevice(6, "PrivacyCertManager", "switchCameraWithCert failed", e);
                AVLog.logKibana(6, "PrivacyCertManager", "switchCameraWithCert failed", e);
                return;
            }
        }
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.switchCamera(c1767280vyt, i, (Cert) null);
    }

    public void saveCert(int i, Object obj, String str) {
        saveCert(i, new CertUnit(i, obj, str));
    }
}
