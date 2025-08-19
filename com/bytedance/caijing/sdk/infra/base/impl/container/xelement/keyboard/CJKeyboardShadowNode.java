package com.bytedance.caijing.sdk.infra.base.impl.container.xelement.keyboard;

import android.os.Looper;
import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.android.ttcjpaysdk.base.ktextension.ICJTagKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.behavior.shadow.LayoutNode;
import com.lynx.tasm.behavior.shadow.MeasureFunc;
import com.lynx.tasm.behavior.shadow.MeasureMode;
import com.lynx.tasm.behavior.shadow.MeasureOutput;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.Style;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CJKeyboardShadowNode extends ShadowNode implements MeasureFunc, ICJTag {
    public Float a;
    public Float b;
    public TransmitHandler c;
    public Runnable d;
    public final Object e = new Object();

    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        return "CJKeyboardShadowNode";
    }

    public CJKeyboardShadowNode() {
        setMeasureFunc(this);
    }

    public final void LIZ(final int i) {
        synchronized (this.e) {
            TransmitHandler transmitHandler = this.c;
            if (transmitHandler == null) {
                this.d = new Runnable() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.xelement.keyboard.CJKeyboardShadowNode$justSizeIfNeeded$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CJKeyboardShadowNode cJKeyboardShadowNode = this.a;
                        int i2 = i;
                        if (i2 >= 0) {
                            float f = i2;
                            if (!Intrinsics.areEqual(cJKeyboardShadowNode.a, f)) {
                                cJKeyboardShadowNode.a = Float.valueOf(f);
                                cJKeyboardShadowNode.markDirty();
                                return;
                            }
                            return;
                        }
                        cJKeyboardShadowNode.getClass();
                    }
                };
            } else {
                Intrinsics.checkNotNull(transmitHandler);
                transmitHandler.post(new Runnable() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.xelement.keyboard.CJKeyboardShadowNode$justSizeIfNeeded$1$2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CJKeyboardShadowNode cJKeyboardShadowNode = this.a;
                        int i2 = i;
                        if (i2 >= 0) {
                            float f = i2;
                            if (!Intrinsics.areEqual(cJKeyboardShadowNode.a, f)) {
                                cJKeyboardShadowNode.a = Float.valueOf(f);
                                cJKeyboardShadowNode.markDirty();
                                return;
                            }
                            return;
                        }
                        cJKeyboardShadowNode.getClass();
                    }
                });
            }
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.MeasureFunc
    public final long measure(LayoutNode layoutNode, float f, MeasureMode measureMode, float f2, MeasureMode measureMode2) {
        Float fValueOf;
        Style style;
        synchronized (this.e) {
            fValueOf = null;
            if (this.c == null) {
                Looper looperMyLooper = Looper.myLooper();
                Intrinsics.checkNotNull(looperMyLooper);
                TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
                QmiHandler.setName2(transmitHandler, "CJKeyboardShadowNode_measure_layoutHandler");
                TransmitHandler transmitHandler2 = transmitHandler;
                this.c = transmitHandler2;
                if (this.d != null) {
                    Intrinsics.checkNotNull(transmitHandler2);
                    Runnable runnable = this.d;
                    Intrinsics.checkNotNull(runnable);
                    transmitHandler2.post(runnable);
                    this.d = null;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("width: ");
        sb.append(f);
        sb.append(", height: ");
        sb.append(this.a);
        sb.append(", height: ");
        sb.append(f2);
        ICJTagKt.i(this, StringBuilderCache.release(sb));
        if (layoutNode != null && (style = layoutNode.getStyle()) != null) {
            fValueOf = Float.valueOf(style.getHeight());
        }
        Float f3 = this.a;
        if (f3 == null) {
            if (measureMode2 == MeasureMode.EXACTLY && fValueOf != null && fValueOf.floatValue() > 0.0f) {
                this.a = Float.valueOf(f2);
                this.b = Float.valueOf(f2);
                return MeasureOutput.make(f, f2);
            }
            return MeasureOutput.make(f, 0.0f);
        }
        Intrinsics.checkNotNull(f3);
        return MeasureOutput.make(f, f3.floatValue());
    }
}
