package com.bytedance.ies.nle.editor_jni;

import X.C1389630m9m;
import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;

/* loaded from: classes11.dex */
public class CutSameConsumer {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public CutSameConsumer() {
        this(CutSameJNI.new_CutSameConsumer(), true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    CutSameJNI.delete_CutSameConsumer(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public CutSameConsumer(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }

    public static void LIZ(NLEModel nLEModel, TemplateModel templateModel) {
        CutSameJNI.CutSameConsumer_addCutSame(NLEModel.LJJJJL(nLEModel), nLEModel, C1389630m9m.LIZ(templateModel));
    }
}
