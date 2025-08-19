package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import java.util.ArrayList;

/* loaded from: classes32.dex */
public class NPEffectCamTemplateService {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public NPEffectCamTemplateService() {
        this(NLEPresetJNI.new_NPEffectCamTemplateService(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPEffectCamTemplateService(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(NPEffectCamTemplateService nPEffectCamTemplateService) {
        if (nPEffectCamTemplateService == null) {
            return 0L;
        }
        return nPEffectCamTemplateService.swigCPtr;
    }

    public static ArrayList<String> parseEffectJsons(String str) {
        return NLEPresetJNI.NPEffectCamTemplateService_parseEffectJsons(str);
    }

    public NPEffectCamTemplateService(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public ArrayList<String> addEffectSegment(NLETemplateModel nLETemplateModel, String str) {
        return NLEPresetJNI.NPEffectCamTemplateService_addEffectSegment(this.swigCPtr, this, NLETemplateModel.LJL(nLETemplateModel), nLETemplateModel, str);
    }

    public String makeTemplateZipPackage(TemplatePackInfo templatePackInfo, INPEffectCamZipProgressCallback iNPEffectCamZipProgressCallback) {
        return NLEPresetJNI.NPEffectCamTemplateService_makeTemplateZipPackage(this.swigCPtr, this, TemplatePackInfo.getCPtr(templatePackInfo), templatePackInfo, INPEffectCamZipProgressCallback.getCPtr(iNPEffectCamZipProgressCallback), iNPEffectCamZipProgressCallback);
    }
}
