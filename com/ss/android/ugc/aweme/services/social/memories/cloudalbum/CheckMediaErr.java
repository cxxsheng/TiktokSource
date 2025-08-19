package com.ss.android.ugc.aweme.services.social.memories.cloudalbum;

/* loaded from: classes5.dex */
public abstract class CheckMediaErr implements UploadSubErr {

    public static final class FileNotExist extends CheckMediaErr {
    }

    public static final class MediaTooLarge extends CheckMediaErr {
        public final long limit;
        public final long realValue;

        public final long getLimit() {
            return this.limit;
        }

        public final long getRealValue() {
            return this.realValue;
        }

        public MediaTooLarge(long j, long j2) {
            this.realValue = j;
            this.limit = j2;
        }
    }

    public static final class OverStorage extends CheckMediaErr {
        public final long limit;

        public final long getLimit() {
            return this.limit;
        }

        public OverStorage(long j) {
            this.limit = j;
        }
    }

    public static final class OverUploadCountLimit extends CheckMediaErr {
        public final int limit;

        public final int getLimit() {
            return this.limit;
        }

        public OverUploadCountLimit(int i) {
            this.limit = i;
        }
    }

    public static final class VideoTooLong extends CheckMediaErr {
        public final long limit;
        public final long realValue;

        public final long getLimit() {
            return this.limit;
        }

        public final long getRealValue() {
            return this.realValue;
        }

        public VideoTooLong(long j, long j2) {
            this.realValue = j;
            this.limit = j2;
        }
    }
}
