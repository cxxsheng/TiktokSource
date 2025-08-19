package com.ss.bytenn;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytenn.API;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes36.dex */
public class ByteNNInterface {
    public static boolean sLibraryLoadSuccess;
    public API api;

    public boolean closeEngine() {
        if (!sLibraryLoadSuccess) {
            return false;
        }
        API api = this.api;
        if (api != null) {
            api.DestroyEngine();
            this.api = null;
            return true;
        }
        return true;
    }

    public static void setLibraryLoadStatus(boolean z) {
        sLibraryLoadSuccess = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean createEngine(java.util.Map<java.lang.String, java.lang.Object> r15) {
        /*
            r14 = this;
            boolean r0 = com.ss.bytenn.ByteNNInterface.sLibraryLoadSuccess
            r6 = 0
            if (r0 != 0) goto L6
            return r6
        L6:
            java.lang.String r0 = "forwardType"
            java.lang.Object r4 = r15.get(r0)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r0 = "modelBuffer"
            java.lang.Object r9 = r15.get(r0)
            java.nio.ByteBuffer r9 = (java.nio.ByteBuffer) r9
            java.lang.String r1 = "numThreads"
            boolean r0 = r15.containsKey(r1)
            r3 = 1
            if (r0 == 0) goto L62
            java.lang.Object r1 = r15.get(r1)
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L62
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r2 = r1.intValue()
        L2d:
            java.lang.String r0 = "inputNames"
            java.lang.Object r10 = r15.get(r0)
            java.lang.String[] r10 = (java.lang.String[]) r10
            java.lang.String r0 = "outputNames"
            java.lang.Object r11 = r15.get(r0)
            java.lang.String[] r11 = (java.lang.String[]) r11
            java.lang.String r1 = "oclKernelBinPath"
            boolean r0 = r15.containsKey(r1)
            java.lang.String r5 = ""
            if (r0 == 0) goto L60
            java.lang.Object r12 = r15.get(r1)
            java.lang.String r12 = (java.lang.String) r12
        L4d:
            java.lang.String r1 = "modelName"
            boolean r0 = r15.containsKey(r1)
            if (r0 == 0) goto L5e
            java.lang.Object r13 = r15.get(r1)
            java.lang.String r13 = (java.lang.String) r13
        L5b:
            if (r9 != 0) goto L64
            return r6
        L5e:
            r13 = r5
            goto L5b
        L60:
            r12 = r5
            goto L4d
        L62:
            r2 = 1
            goto L2d
        L64:
            com.ss.bytenn.API r0 = r14.api
            if (r0 != 0) goto L6f
            com.ss.bytenn.API r0 = new com.ss.bytenn.API
            r0.<init>()
            r14.api = r0
        L6f:
            com.ss.bytenn.API r0 = r14.api
            com.ss.bytenn.API$NNErrorCode r1 = r0.CreateEngine()
            com.ss.bytenn.API$NNErrorCode r0 = com.ss.bytenn.API.NNErrorCode.NO_ERROR
            if (r1 == r0) goto L7a
            return r6
        L7a:
            com.ss.bytenn.ByteNNConfig r7 = new com.ss.bytenn.ByteNNConfig
            r7.<init>()
            com.ss.bytenn.ByteNNConfig$ForwardType r8 = com.ss.bytenn.ByteNNConfig.ForwardType.CPU     // Catch: java.lang.Throwable -> Laf
            if (r4 == 0) goto L9b
            boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> Laf
            if (r0 != 0) goto L9b
            java.util.Locale r0 = java.util.Locale.getDefault()     // Catch: java.lang.Throwable -> Laf
            java.lang.String r1 = r4.toLowerCase(r0)     // Catch: java.lang.Throwable -> Laf
            java.lang.String r0 = "auto"
            boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: java.lang.Throwable -> Laf
            if (r0 == 0) goto L9b
            com.ss.bytenn.ByteNNConfig$ForwardType r8 = com.ss.bytenn.ByteNNConfig.ForwardType.Auto     // Catch: java.lang.Throwable -> Laf
        L9b:
            if (r12 != 0) goto L9e
            r12 = r5
        L9e:
            if (r13 != 0) goto La1
            r13 = r5
        La1:
            r7.init(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> Laf
            r0 = 2
            if (r2 != r0) goto Lab
            r7.setThreadNum(r2)     // Catch: java.lang.Throwable -> Laf
            goto Lbb
        Lab:
            r7.setThreadNum(r3)     // Catch: java.lang.Throwable -> Laf
            goto Lbb
        Laf:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.byt15.ByteNNInterface"
            java.lang.String r0 = "ceng"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lbb:
            com.ss.bytenn.API r0 = r14.api
            com.ss.bytenn.API$NNErrorCode r1 = r0.InitEngine(r7)
            com.ss.bytenn.API$NNErrorCode r0 = com.ss.bytenn.API.NNErrorCode.NO_ERROR
            if (r1 != r0) goto Lc6
            r6 = 1
        Lc6:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.bytenn.ByteNNInterface.createEngine(java.util.Map):boolean");
    }

    public boolean inference(List<ByteBuffer> list, ArrayList<ByteBuffer> arrayList) {
        if (!sLibraryLoadSuccess || this.api == null) {
            return false;
        }
        ArrayList<Tensor> arrayList2 = new ArrayList<>();
        if (this.api.GetEngineInputConfig(arrayList2) != API.NNErrorCode.NO_ERROR) {
            return false;
        }
        for (int i = 0; i < arrayList2.size(); i++) {
            try {
                arrayList2.get(i).setData(list.get(i));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.byt15.ByteNNInterface", "inf9", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        this.api.SetEngineInputs(arrayList2);
        this.api.Inference();
        ArrayList<Tensor> arrayList3 = new ArrayList<>();
        if (this.api.GetEngineOutputs(arrayList3) != API.NNErrorCode.NO_ERROR) {
            return false;
        }
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            ByteBuffer data = arrayList3.get(i2).getData();
            data.order(ByteOrder.nativeOrder());
            arrayList.add(data);
        }
        return true;
    }
}
