package com.ss.android.ugc.aweme.video.bean;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class MockTestCondition {
    public /* synthetic */ MockTestCondition(int i) {
        this();
    }

    public static final class ImageFileBroke extends MockTestCondition {
        public final String LIZ;

        public final String getImageUri() {
            return this.LIZ;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageFileBroke(String imageUri) {
            super(0);
            Intrinsics.checkNotNullParameter(imageUri, "imageUri");
            this.LIZ = imageUri;
        }
    }

    public static final class ClearCache extends MockTestCondition {
        public static final ClearCache INSTANCE = new ClearCache();

        public ClearCache() {
            super(0);
        }
    }

    public MockTestCondition() {
    }

    public static final class VideoFileBroke extends MockTestCondition {
        public final String LIZ;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VideoFileBroke(String awemeId) {
            super(0);
            Intrinsics.checkNotNullParameter(awemeId, "awemeId");
            this.LIZ = awemeId;
        }
    }

    public static final class VideoUriNotMatch extends MockTestCondition {
        public final String LIZ;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VideoUriNotMatch(String awemeId) {
            super(0);
            Intrinsics.checkNotNullParameter(awemeId, "awemeId");
            this.LIZ = awemeId;
        }
    }
}
