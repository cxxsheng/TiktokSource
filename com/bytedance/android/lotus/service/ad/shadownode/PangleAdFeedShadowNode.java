package com.bytedance.android.lotus.service.ad.shadownode;

import X.RunnableC2220411Boa;
import android.os.Looper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.behavior.shadow.LayoutNode;
import com.lynx.tasm.behavior.shadow.MeasureFunc;
import com.lynx.tasm.behavior.shadow.MeasureMode;
import com.lynx.tasm.behavior.shadow.MeasureOutput;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class PangleAdFeedShadowNode extends ShadowNode implements MeasureFunc {
    public Integer a;
    public Integer b;
    public TransmitHandler c;
    public RunnableC2220411Boa d;
    public final Object e = new Object();

    public PangleAdFeedShadowNode() {
        setMeasureFunc(this);
    }

    public final void LIZ(int i, int i2) {
        Integer num;
        if (i >= 0 && i2 >= 0) {
            Integer num2 = this.a;
            if (num2 == null || i != num2.intValue() || (num = this.b) == null || i2 != num.intValue()) {
                this.a = Integer.valueOf(i);
                this.b = Integer.valueOf(i2);
                markDirty();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.MeasureFunc
    public final long measure(LayoutNode layoutNode, float f, MeasureMode measureMode, float f2, MeasureMode measureMode2) {
        synchronized (this.e) {
            if (this.c == null) {
                Looper looperMyLooper = Looper.myLooper();
                Intrinsics.checkNotNull(looperMyLooper);
                TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
                QmiHandler.setName2(transmitHandler, "PangleAdFeedShadowNode_measure_layoutHandler");
                TransmitHandler transmitHandler2 = transmitHandler;
                this.c = transmitHandler2;
                if (this.d != null) {
                    Intrinsics.checkNotNull(transmitHandler2);
                    RunnableC2220411Boa runnableC2220411Boa = this.d;
                    Intrinsics.checkNotNull(runnableC2220411Boa);
                    transmitHandler2.post(runnableC2220411Boa);
                    this.d = null;
                }
            }
        }
        Integer num = this.a;
        if (num != null && this.b != null) {
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            Integer num2 = this.b;
            Intrinsics.checkNotNull(num2);
            return MeasureOutput.make(iIntValue, num2.intValue());
        }
        return MeasureOutput.make(f, f2);
    }
}
