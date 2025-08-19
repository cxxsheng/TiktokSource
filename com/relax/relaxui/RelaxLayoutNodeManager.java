package com.relax.relaxui;

import com.lynx.tasm.behavior.LayoutNodeManager;
import com.lynx.tasm.behavior.ShadowNodeOwner;
import com.lynx.tasm.behavior.shadow.ShadowNode;

/* loaded from: classes46.dex */
public class RelaxLayoutNodeManager extends LayoutNodeManager {
    public long LIZ;
    public final ShadowNodeOwner LIZIZ;
    public boolean LIZJ;

    private native void nativeAlignNativeNode(long j, int i, float f, float f2);

    private native int nativeGetFlexDirection(long j, int i);

    private native float nativeGetHeight(long j, int i);

    private native int[] nativeGetMargin(long j, int i);

    private native int[] nativeGetPadding(long j, int i);

    private native float nativeGetWidth(long j, int i);

    private native boolean nativeIsDirty(long j, int i);

    private native void nativeMarkDirty(long j, int i);

    private native long nativeMeasureNativeNode(long j, int i, float f, int i2, float f2, int i3, boolean z);

    private native int[] nativeMeasureNativeNodeReturnWithBaseline(long j, int i, float f, int i2, float f2, int i3, boolean z);

    private native void nativeSetMeasureFunc(long j, int i, Object obj);

    @Override // com.lynx.tasm.behavior.LayoutNodeManager
    public final void attachNativePtr(long j) {
        this.LIZ = j;
    }

    public RelaxLayoutNodeManager(ShadowNodeOwner shadowNodeOwner) {
        this.LIZIZ = shadowNodeOwner;
    }

    public void align(int i) {
        ShadowNode shadowNode = this.LIZIZ.getShadowNode(i);
        if (shadowNode == null) {
            return;
        }
        shadowNode.align();
    }

    @Override // com.lynx.tasm.behavior.LayoutNodeManager
    public final int getFlexDirection(int i) {
        if (this.LIZJ) {
            return 0;
        }
        return nativeGetFlexDirection(this.LIZ, i);
    }

    @Override // com.lynx.tasm.behavior.LayoutNodeManager
    public final float getHeight(int i) {
        if (this.LIZJ) {
            return 0.0f;
        }
        return nativeGetHeight(this.LIZ, i);
    }

    @Override // com.lynx.tasm.behavior.LayoutNodeManager
    public final float getWidth(int i) {
        if (this.LIZJ) {
            return 0.0f;
        }
        return nativeGetWidth(this.LIZ, i);
    }

    @Override // com.lynx.tasm.behavior.LayoutNodeManager
    public final boolean isDirty(int i) {
        if (this.LIZJ) {
            return false;
        }
        return nativeIsDirty(this.LIZ, i);
    }

    @Override // com.lynx.tasm.behavior.LayoutNodeManager
    public final void markDirty(int i) {
        if (this.LIZJ) {
            return;
        }
        nativeMarkDirty(this.LIZ, i);
    }

    @Override // com.lynx.tasm.behavior.LayoutNodeManager
    public final int[] getMargin(int i) {
        if (this.LIZJ) {
            return new int[]{0, 0, 0, 0};
        }
        return nativeGetMargin(this.LIZ, i);
    }

    @Override // com.lynx.tasm.behavior.LayoutNodeManager
    public final int[] getPadding(int i) {
        if (this.LIZJ) {
            return new int[]{0, 0, 0, 0};
        }
        return nativeGetPadding(this.LIZ, i);
    }

    @Override // com.lynx.tasm.behavior.LayoutNodeManager
    public final void setMeasureFunc(int i, Object obj) {
        if (this.LIZJ) {
            return;
        }
        nativeSetMeasureFunc(this.LIZ, i, this);
    }

    @Override // com.lynx.tasm.behavior.LayoutNodeManager
    public final void alignNativeNode(int i, float f, float f2) {
        if (this.LIZJ) {
            return;
        }
        nativeAlignNativeNode(this.LIZ, i, f, f2);
    }

    @Override // com.lynx.tasm.behavior.LayoutNodeManager
    public final long measureNativeNode(int i, float f, int i2, float f2, int i3, boolean z) {
        if (this.LIZJ) {
            return 0L;
        }
        return nativeMeasureNativeNode(this.LIZ, i, f, i2, f2, i3, z);
    }

    public float[] measure(int i, float f, int i2, float f2, int i3, boolean z) {
        ShadowNode shadowNode = this.LIZIZ.getShadowNode(i);
        if (shadowNode == null) {
            return new float[]{0.0f, 0.0f, 0.0f};
        }
        return shadowNode.measure(f, i2, f2, i3, z);
    }

    @Override // com.lynx.tasm.behavior.LayoutNodeManager
    public final int[] measureNativeNodeReturnWithBaseline(int i, float f, int i2, float f2, int i3, boolean z) {
        if (this.LIZJ) {
            return new int[]{0, 0, 0};
        }
        return nativeMeasureNativeNodeReturnWithBaseline(this.LIZ, i, f, i2, f2, i3, z);
    }
}
