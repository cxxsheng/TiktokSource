package com.bytedance.android.livesdk.livecommerce.actionrecord.node;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NodeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NodeType[] $VALUES;
    public static final NodeType ERROR;
    public static final NodeType FAILURE;
    public static final NodeType INFO;
    public static final NodeType SINGLE_NODE;
    public static final NodeType START;
    public static final NodeType SUCCESS;

    public static EnumEntries<NodeType> getEntries() {
        return $ENTRIES;
    }

    public static NodeType[] values() {
        return (NodeType[]) $VALUES.clone();
    }

    static {
        NodeType nodeType = new NodeType("START", 0);
        START = nodeType;
        NodeType nodeType2 = new NodeType("INFO", 1);
        INFO = nodeType2;
        NodeType nodeType3 = new NodeType("SINGLE_NODE", 2);
        SINGLE_NODE = nodeType3;
        NodeType nodeType4 = new NodeType("ERROR", 3);
        ERROR = nodeType4;
        NodeType nodeType5 = new NodeType("FAILURE", 4);
        FAILURE = nodeType5;
        NodeType nodeType6 = new NodeType("SUCCESS", 5);
        SUCCESS = nodeType6;
        NodeType[] nodeTypeArr = {nodeType, nodeType2, nodeType3, nodeType4, nodeType5, nodeType6};
        $VALUES = nodeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nodeTypeArr);
    }

    public static NodeType valueOf(String str) {
        return (NodeType) Enum.valueOf(NodeType.class, str);
    }

    public NodeType(String str, int i) {
    }
}
