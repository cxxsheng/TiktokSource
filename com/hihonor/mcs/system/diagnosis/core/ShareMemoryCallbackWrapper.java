package com.hihonor.mcs.system.diagnosis.core;

import android.os.Process;
import com.hihonor.mcs.system.diagnosis.core.ICallbackPayload;
import com.hihonor.mcs.system.diagnosis.core.performance.PerformanceCallback;
import com.hihonor.mcs.system.diagnosis.core.performance.PerformancePayload;
import com.hihonor.mcs.system.diagnosis.core.powerthermal.PowerThermalCallback;
import com.hihonor.mcs.system.diagnosis.core.powerthermal.PowerThermalMetric;
import com.hihonor.mcs.system.diagnosis.core.powerthermal.PowerThermalPayload;
import com.hihonor.mcs.system.diagnosis.core.stability.StabilityCallback;
import com.hihonor.mcs.system.diagnosis.core.stability.StabilityPayload;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes36.dex */
public class ShareMemoryCallbackWrapper extends ICallbackPayload.Stub implements Runnable {
    public CallbackRunnable _d_p;
    public IDoPlayloadComplete mCompletion;
    public Executor mExecutor;
    public PerformanceCallback performanceCallback;
    public PerformancePayload performancePayload;
    public PowerThermalCallback powerThermalCallback;
    public PowerThermalPayload powerThermalPayload;
    public StabilityCallback stabilityCallback;
    public StabilityPayload stabilityPayload;
    public ClassType type;

    /* renamed from: com.hihonor.mcs.system.diagnosis.core.ShareMemoryCallbackWrapper$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$hihonor$mcs$system$diagnosis$core$ShareMemoryCallbackWrapper$ClassType;

        static {
            int[] iArr = new int[ClassType.values().length];
            $SwitchMap$com$hihonor$mcs$system$diagnosis$core$ShareMemoryCallbackWrapper$ClassType = iArr;
            try {
                iArr[ClassType.STABILITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hihonor$mcs$system$diagnosis$core$ShareMemoryCallbackWrapper$ClassType[ClassType.PERFORMANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$hihonor$mcs$system$diagnosis$core$ShareMemoryCallbackWrapper$ClassType[ClassType.POWERTHERMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum ClassType {
        STABILITY,
        PERFORMANCE,
        POWERTHERMAL
    }

    public ShareMemoryCallbackWrapper(PerformanceCallback performanceCallback) {
        this.stabilityCallback = null;
        this.performanceCallback = null;
        this.powerThermalCallback = null;
        this.stabilityPayload = new StabilityPayload();
        this.performancePayload = new PerformancePayload();
        this.powerThermalPayload = new PowerThermalPayload();
        this.performanceCallback = performanceCallback;
        this.type = ClassType.PERFORMANCE;
    }

    public ShareMemoryCallbackWrapper(PowerThermalCallback powerThermalCallback) {
        this.stabilityCallback = null;
        this.performanceCallback = null;
        this.powerThermalCallback = null;
        this.stabilityPayload = new StabilityPayload();
        this.performancePayload = new PerformancePayload();
        this.powerThermalPayload = new PowerThermalPayload();
        this.powerThermalCallback = powerThermalCallback;
        this.type = ClassType.POWERTHERMAL;
    }

    public ShareMemoryCallbackWrapper(StabilityCallback stabilityCallback) {
        this.stabilityCallback = null;
        this.performanceCallback = null;
        this.powerThermalCallback = null;
        this.stabilityPayload = new StabilityPayload();
        this.performancePayload = new PerformancePayload();
        this.powerThermalPayload = new PowerThermalPayload();
        this.stabilityCallback = stabilityCallback;
        this.type = ClassType.STABILITY;
    }

    public void setExecutor(Executor executor) {
        this.mExecutor = executor;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            int i = AnonymousClass1.$SwitchMap$com$hihonor$mcs$system$diagnosis$core$ShareMemoryCallbackWrapper$ClassType[this.type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.powerThermalCallback.onPowerThermalReported(this.powerThermalPayload);
                    }
                } else {
                    this.performanceCallback.onPerformanceReported(this.performancePayload);
                }
            } else {
                this.stabilityCallback.onStabilityReported(this.stabilityPayload);
            }
        } finally {
            try {
                IDoPlayloadComplete iDoPlayloadComplete = this.mCompletion;
                if (iDoPlayloadComplete != null) {
                    iDoPlayloadComplete.doPayloadComplete(this);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.hihonor.mcs.system.diagnosis.core.ICallbackPayload
    public void receivePayloadData(CallbackPayload callbackPayload, IDoPlayloadComplete iDoPlayloadComplete) {
        try {
            int i = AnonymousClass1.$SwitchMap$com$hihonor$mcs$system$diagnosis$core$ShareMemoryCallbackWrapper$ClassType[this.type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && callbackPayload != null) {
                        this.powerThermalPayload = (PowerThermalPayload) getPayloadObjectFromRemote(PowerThermalPayload.class, callbackPayload);
                        int iMyPid = Process.myPid();
                        List<PowerThermalMetric> powerThermalMetrics = this.powerThermalPayload.getPowerThermalMetrics();
                        if (powerThermalMetrics != null && !powerThermalMetrics.isEmpty()) {
                            for (PowerThermalMetric powerThermalMetric : powerThermalMetrics) {
                                if (powerThermalMetric.getPid() == 0) {
                                    powerThermalMetric.setPid(iMyPid);
                                }
                            }
                        }
                    }
                } else if (callbackPayload != null) {
                    this.performancePayload = (PerformancePayload) getPayloadObjectFromRemote(PerformancePayload.class, callbackPayload);
                }
            } else if (callbackPayload != null) {
                this.stabilityPayload = (StabilityPayload) getPayloadObjectFromRemote(StabilityPayload.class, callbackPayload);
            }
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
        }
        this.mCompletion = iDoPlayloadComplete;
        this.mExecutor.execute(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008f A[Catch: IOException -> 0x00a1, TryCatch #12 {IOException -> 0x00a1, blocks: (B:11:0x0044, B:40:0x008a, B:42:0x008f, B:44:0x0094, B:46:0x0099, B:48:0x009e), top: B:67:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0094 A[Catch: IOException -> 0x00a1, TryCatch #12 {IOException -> 0x00a1, blocks: (B:11:0x0044, B:40:0x008a, B:42:0x008f, B:44:0x0094, B:46:0x0099, B:48:0x009e), top: B:67:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0099 A[Catch: IOException -> 0x00a1, TryCatch #12 {IOException -> 0x00a1, blocks: (B:11:0x0044, B:40:0x008a, B:42:0x008f, B:44:0x0094, B:46:0x0099, B:48:0x009e), top: B:67:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009e A[Catch: IOException -> 0x00a1, TRY_LEAVE, TryCatch #12 {IOException -> 0x00a1, blocks: (B:11:0x0044, B:40:0x008a, B:42:0x008f, B:44:0x0094, B:46:0x0099, B:48:0x009e), top: B:67:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a8 A[Catch: IOException -> 0x00ba, TryCatch #1 {IOException -> 0x00ba, blocks: (B:51:0x00a3, B:53:0x00a8, B:55:0x00ad, B:57:0x00b2, B:59:0x00b7), top: B:63:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ad A[Catch: IOException -> 0x00ba, TryCatch #1 {IOException -> 0x00ba, blocks: (B:51:0x00a3, B:53:0x00a8, B:55:0x00ad, B:57:0x00b2, B:59:0x00b7), top: B:63:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2 A[Catch: IOException -> 0x00ba, TryCatch #1 {IOException -> 0x00ba, blocks: (B:51:0x00a3, B:53:0x00a8, B:55:0x00ad, B:57:0x00b2, B:59:0x00b7), top: B:63:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b7 A[Catch: IOException -> 0x00ba, TRY_LEAVE, TryCatch #1 {IOException -> 0x00ba, blocks: (B:51:0x00a3, B:53:0x00a8, B:55:0x00ad, B:57:0x00b2, B:59:0x00b7), top: B:63:0x00a3 }] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.ByteArrayInputStream] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.ByteArrayInputStream] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.io.ByteArrayInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <T> T getPayloadObjectFromRemote(java.lang.Class<T> r11, com.hihonor.mcs.system.diagnosis.core.CallbackPayload r12) throws java.lang.Throwable {
        /*
            r10 = this;
            r3 = 0
            java.lang.Class[] r0 = new java.lang.Class[r3]
            java.lang.reflect.Constructor r1 = r11.getConstructor(r0)
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.Object r9 = r1.newInstance(r0)
            android.os.ParcelFileDescriptor r8 = r12.getParcelFileDescriptor()
            java.io.ByteArrayOutputStream r7 = new java.io.ByteArrayOutputStream
            r7.<init>()
            r6 = 0
            java.io.FileDescriptor r0 = r8.getFileDescriptor()     // Catch: java.lang.Throwable -> L6a java.lang.ClassNotFoundException -> L6e java.io.IOException -> L70
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L6a java.lang.ClassNotFoundException -> L6e java.io.IOException -> L70
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L6a java.lang.ClassNotFoundException -> L6e java.io.IOException -> L70
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r0]     // Catch: java.lang.Throwable -> L60 java.lang.ClassNotFoundException -> L68 java.io.IOException -> L73
        L24:
            int r1 = r5.read(r2)     // Catch: java.lang.Throwable -> L60 java.lang.ClassNotFoundException -> L68 java.io.IOException -> L73
            r0 = -1
            if (r1 == r0) goto L2f
            r7.write(r2, r3, r1)     // Catch: java.lang.Throwable -> L60 java.lang.ClassNotFoundException -> L68 java.io.IOException -> L73
            goto L24
        L2f:
            r7.flush()     // Catch: java.lang.Throwable -> L60 java.lang.ClassNotFoundException -> L68 java.io.IOException -> L73
            byte[] r0 = r7.toByteArray()     // Catch: java.lang.Throwable -> L60 java.lang.ClassNotFoundException -> L68 java.io.IOException -> L73
            java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L60 java.lang.ClassNotFoundException -> L68 java.io.IOException -> L73
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L60 java.lang.ClassNotFoundException -> L68 java.io.IOException -> L73
            java.io.ObjectInputStream r3 = new java.io.ObjectInputStream     // Catch: java.lang.ClassNotFoundException -> L58 java.io.IOException -> L5a java.lang.Throwable -> L64
            r3.<init>(r4)     // Catch: java.lang.ClassNotFoundException -> L58 java.io.IOException -> L5a java.lang.Throwable -> L64
            java.lang.Object r9 = r3.readObject()     // Catch: java.lang.Throwable -> L54 java.lang.ClassNotFoundException -> L56 java.io.IOException -> L5d
            r7.close()     // Catch: java.io.IOException -> La1
            r5.close()     // Catch: java.io.IOException -> La1
            r8.close()     // Catch: java.io.IOException -> La1
            r3.close()     // Catch: java.io.IOException -> La1
            r4.close()     // Catch: java.io.IOException -> La1
            return r9
        L54:
            r0 = move-exception
            goto L66
        L56:
            r2 = move-exception
            goto L5e
        L58:
            r2 = move-exception
            goto L5b
        L5a:
            r2 = move-exception
        L5b:
            r3 = r6
            goto L5e
        L5d:
            r2 = move-exception
        L5e:
            r6 = r5
            goto L77
        L60:
            r0 = move-exception
            r3 = r6
            r4 = r6
            goto L66
        L64:
            r0 = move-exception
            r3 = r6
        L66:
            r6 = r5
            goto La3
        L68:
            r2 = move-exception
            goto L74
        L6a:
            r0 = move-exception
            r3 = r6
            r4 = r6
            goto La3
        L6e:
            r2 = move-exception
            goto L71
        L70:
            r2 = move-exception
        L71:
            r4 = r6
            goto L76
        L73:
            r2 = move-exception
        L74:
            r4 = r6
            r6 = r5
        L76:
            r3 = r4
        L77:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> La2
            java.lang.String r0 = "getPayloadObjectFromRemote exception:"
            r1.append(r0)     // Catch: java.lang.Throwable -> La2
            java.lang.String r0 = r2.getMessage()     // Catch: java.lang.Throwable -> La2
            r1.append(r0)     // Catch: java.lang.Throwable -> La2
            com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> La2
            r7.close()     // Catch: java.io.IOException -> La1
            if (r6 == 0) goto L92
            r6.close()     // Catch: java.io.IOException -> La1
        L92:
            if (r8 == 0) goto L97
            r8.close()     // Catch: java.io.IOException -> La1
        L97:
            if (r3 == 0) goto L9c
            r3.close()     // Catch: java.io.IOException -> La1
        L9c:
            if (r4 == 0) goto La1
            r4.close()     // Catch: java.io.IOException -> La1
        La1:
            return r9
        La2:
            r0 = move-exception
        La3:
            r7.close()     // Catch: java.io.IOException -> Lba
            if (r6 == 0) goto Lab
            r6.close()     // Catch: java.io.IOException -> Lba
        Lab:
            if (r8 == 0) goto Lb0
            r8.close()     // Catch: java.io.IOException -> Lba
        Lb0:
            if (r3 == 0) goto Lb5
            r3.close()     // Catch: java.io.IOException -> Lba
        Lb5:
            if (r4 == 0) goto Lba
            r4.close()     // Catch: java.io.IOException -> Lba
        Lba:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.mcs.system.diagnosis.core.ShareMemoryCallbackWrapper.getPayloadObjectFromRemote(java.lang.Class, com.hihonor.mcs.system.diagnosis.core.CallbackPayload):java.lang.Object");
    }
}
