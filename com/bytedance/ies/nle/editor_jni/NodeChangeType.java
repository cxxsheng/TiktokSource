package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NodeChangeType {
    CHANGE_TYPE_DELETE(0),
    CHANGE_TYPE_UPDATE(1),
    CHANGE_TYPE_ADD(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NodeChangeType swigToEnum(int i) {
        NodeChangeType[] nodeChangeTypeArr = (NodeChangeType[]) NodeChangeType.class.getEnumConstants();
        if (i < nodeChangeTypeArr.length && i >= 0) {
            NodeChangeType nodeChangeType = nodeChangeTypeArr[i];
            if (nodeChangeType.swigValue == i) {
                return nodeChangeType;
            }
        }
        for (NodeChangeType nodeChangeType2 : nodeChangeTypeArr) {
            if (nodeChangeType2.swigValue == i) {
                return nodeChangeType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NodeChangeType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NodeChangeType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NodeChangeType(NodeChangeType nodeChangeType) {
        int i = nodeChangeType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NodeChangeType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
