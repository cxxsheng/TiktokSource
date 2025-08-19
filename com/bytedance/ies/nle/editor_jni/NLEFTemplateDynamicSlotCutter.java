package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLEFTemplateDynamicSlotCutter {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NLEFTemplateDynamicSlotCutter() {
        this(NLETemplateJNI.new_NLEFTemplateDynamicSlotCutter(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLETemplateJNI.delete_NLEFTemplateDynamicSlotCutter(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NLEFTemplateDynamicSlotCutter(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public static void LIZ(ArrayList arrayList, ArrayList arrayList2, NLETemplateModel nLETemplateModel) {
        long jNLEFTemplateDynamicSlotCutter_cutTemplateWithDynamicSlots = NLETemplateJNI.NLEFTemplateDynamicSlotCutter_cutTemplateWithDynamicSlots(arrayList, arrayList2, NLETemplateModel.LJL(nLETemplateModel), nLETemplateModel);
        if (jNLEFTemplateDynamicSlotCutter_cutTemplateWithDynamicSlots != 0) {
            new NLETemplateModel(jNLEFTemplateDynamicSlotCutter_cutTemplateWithDynamicSlots, true);
        }
    }
}
