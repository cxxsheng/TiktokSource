package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NLETemplateModel;

/* loaded from: classes32.dex */
public class NPQingyanTemplateService {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public NPQingyanTemplateService() {
        this(NLEPresetJNI.new_NPQingyanTemplateService(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPQingyanTemplateService(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(NPQingyanTemplateService nPQingyanTemplateService) {
        if (nPQingyanTemplateService == null) {
            return 0L;
        }
        return nPQingyanTemplateService.swigCPtr;
    }

    public NPQingyanTemplateService(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static void makeTemplateZipPackage(NLETemplateModel nLETemplateModel, String str, String str2, INPQingyanZipCallback iNPQingyanZipCallback) {
        NLEPresetJNI.NPQingyanTemplateService_makeTemplateZipPackage(NLETemplateModel.LJL(nLETemplateModel), nLETemplateModel, str, str2, INPQingyanZipCallback.getCPtr(iNPQingyanZipCallback), iNPQingyanZipCallback);
    }
}
