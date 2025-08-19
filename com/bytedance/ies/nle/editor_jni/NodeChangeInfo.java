package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes10.dex */
public class NodeChangeInfo {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public NodeChangeInfo() {
        this(NLEMediaPublicJniJNI.new_NodeChangeInfo(), true);
    }

    public final NodeChangeType LIZ() {
        return NodeChangeType.swigToEnum(NLEMediaPublicJniJNI.NodeChangeInfo_changeType_get(this.swigCPtr, this));
    }

    public final NLENode LIZIZ() {
        long jNodeChangeInfo_newNode_get = NLEMediaPublicJniJNI.NodeChangeInfo_newNode_get(this.swigCPtr, this);
        if (jNodeChangeInfo_newNode_get == 0) {
            return null;
        }
        return new NLENode(jNodeChangeInfo_newNode_get, true);
    }

    public final NLENode LIZJ() {
        long jNodeChangeInfo_oriNode_get = NLEMediaPublicJniJNI.NodeChangeInfo_oriNode_get(this.swigCPtr, this);
        if (jNodeChangeInfo_oriNode_get == 0) {
            return null;
        }
        return new NLENode(jNodeChangeInfo_oriNode_get, true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaPublicJniJNI.delete_NodeChangeInfo(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public NodeChangeInfo(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
