package com.ss.bytertc.engine;

/* loaded from: classes8.dex */
public class InternalVideoSourceConfig {
    public int source_category;
    public int source_type;

    public enum VideoContentCategory {
        VIDEO_CONTENT_CATEGORY_CAMERA(0),
        VIDEO_CONTENT_CATEGRORY_SCREEN(1);

        public int value;

        public int getValue() {
            return this.value;
        }

        VideoContentCategory(int i) {
            this.value = i;
        }
    }

    public enum VideoSourceType {
        VIDEO_SOURCE_TYPE_EXTERNAL(0),
        VIDEO_SOURCE_TYPE_INTERNAL(1),
        VIDEO_SOURCE_TYPE_ENCODER_WITH_AUTO_SIMULCAST(2),
        VIDEO_SOURCE_TYPE_ENCODER_WITHOUT_AUTO_SIMULCAST(3);

        public int value;

        public int getValue() {
            return this.value;
        }

        VideoSourceType(int i) {
            this.value = i;
        }
    }

    public int getVideoSourceCategory() {
        return this.source_category;
    }

    public int getVideoSourceType() {
        return this.source_type;
    }

    public InternalVideoSourceConfig(VideoSourceType videoSourceType, VideoContentCategory videoContentCategory) {
        this.source_type = videoSourceType.getValue();
        this.source_category = videoContentCategory.getValue();
    }
}
