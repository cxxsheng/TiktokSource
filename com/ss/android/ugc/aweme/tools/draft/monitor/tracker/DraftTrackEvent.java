package com.ss.android.ugc.aweme.tools.draft.monitor.tracker;

import com.ss.android.ugc.effectmanager.common.utils.TimeUtils;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes2.dex */
public class DraftTrackEvent {
    public final String LIZ = TimeUtils.INSTANCE.currentTime();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class NodeStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NodeStatus[] $VALUES;
        public static final NodeStatus END;
        public static final NodeStatus ERROR;
        public static final NodeStatus HANDLING;
        public static final NodeStatus START;
        public static final NodeStatus SUCCESS;
        public final String tag;

        public static EnumEntries<NodeStatus> getEntries() {
            return $ENTRIES;
        }

        public final String getTag() {
            return this.tag;
        }

        public static NodeStatus[] values() {
            return (NodeStatus[]) $VALUES.clone();
        }

        static {
            NodeStatus nodeStatus = new NodeStatus("START", 0, "start");
            START = nodeStatus;
            NodeStatus nodeStatus2 = new NodeStatus("HANDLING", 1, "handling");
            HANDLING = nodeStatus2;
            NodeStatus nodeStatus3 = new NodeStatus("END", 2, "end");
            END = nodeStatus3;
            NodeStatus nodeStatus4 = new NodeStatus("ERROR", 3, "error");
            ERROR = nodeStatus4;
            NodeStatus nodeStatus5 = new NodeStatus("SUCCESS", 4, "success");
            SUCCESS = nodeStatus5;
            NodeStatus[] nodeStatusArr = {nodeStatus, nodeStatus2, nodeStatus3, nodeStatus4, nodeStatus5};
            $VALUES = nodeStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(nodeStatusArr);
        }

        public static NodeStatus valueOf(String str) {
            return (NodeStatus) Enum.valueOf(NodeStatus.class, str);
        }

        public NodeStatus(String str, int i, String str2) {
            this.tag = str2;
        }
    }
}
