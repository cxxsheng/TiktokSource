package com.ss.bytertc.engine.live;

/* loaded from: classes8.dex */
public class MixedStreamTaskInfo {
    public String taskId = "";
    public MixedStreamPushTargetType targetType = MixedStreamPushTargetType.PUSH_TO_CDN;

    public MixedStreamPushTargetType getTargetType() {
        return this.targetType;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public MixedStreamTaskInfo setTargetType(MixedStreamPushTargetType mixedStreamPushTargetType) {
        this.targetType = mixedStreamPushTargetType;
        return this;
    }

    public MixedStreamTaskInfo setTaskId(String str) {
        this.taskId = str;
        return this;
    }

    public static MixedStreamTaskInfo from(String str, int i) {
        MixedStreamTaskInfo mixedStreamTaskInfo = new MixedStreamTaskInfo();
        if (i == 0 || i != 1) {
            mixedStreamTaskInfo.setTargetType(MixedStreamPushTargetType.PUSH_TO_CDN);
        } else {
            mixedStreamTaskInfo.setTargetType(MixedStreamPushTargetType.PUSH_TO_WTN);
        }
        mixedStreamTaskInfo.setTaskId(str);
        return mixedStreamTaskInfo;
    }
}
