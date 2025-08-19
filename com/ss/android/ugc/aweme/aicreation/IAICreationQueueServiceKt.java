package com.ss.android.ugc.aweme.aicreation;

import com.bytedance.ugc.glue.monitor.UGCMonitor;

/* loaded from: classes2.dex */
public final class IAICreationQueueServiceKt {
    public static final int getAITypeScene(Integer num) {
        if (num != null) {
            if (num.intValue() == 2) {
                return 1;
            }
            if (num != null) {
                if (num.intValue() == 3) {
                    return 2;
                }
                if (num.intValue() == 4) {
                    return 3;
                }
                if (num.intValue() == 6) {
                    return 5;
                }
                return -1;
            }
            return -1;
        }
        return -1;
    }

    public static final String getTypeScene(Integer num) {
        int value = AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage.getValue();
        if (num != null && num.intValue() == value) {
            return UGCMonitor.TYPE_PHOTO;
        }
        int value2 = AiGenerationTaskMediaEnum.AiGenerationTaskMediaVideo.getValue();
        if (num != null && num.intValue() == value2) {
            return UGCMonitor.TYPE_VIDEO;
        }
        return "";
    }
}
