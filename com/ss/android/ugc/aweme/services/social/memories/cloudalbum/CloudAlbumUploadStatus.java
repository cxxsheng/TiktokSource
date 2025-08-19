package com.ss.android.ugc.aweme.services.social.memories.cloudalbum;

/* loaded from: classes5.dex */
public abstract class CloudAlbumUploadStatus {
    public final int value;

    public final int getValue() {
        return this.value;
    }

    public static final class Always extends CloudAlbumUploadStatus {
        public static final Always INSTANCE = new Always();

        public Always() {
            super(1);
        }
    }

    public static final class Just extends CloudAlbumUploadStatus {
        public static final Just INSTANCE = new Just();

        public Just() {
            super(2);
        }
    }

    public static final class Never extends CloudAlbumUploadStatus {
        public static final Never INSTANCE = new Never();

        public Never() {
            super(0);
        }
    }

    public CloudAlbumUploadStatus(int i) {
        this.value = i;
    }
}
