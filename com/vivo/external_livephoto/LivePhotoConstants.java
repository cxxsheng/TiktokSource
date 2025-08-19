package com.vivo.external_livephoto;

/* loaded from: classes41.dex */
public class LivePhotoConstants {

    public enum Mime {
        MP4("video/mp4"),
        MOV("video/quicktime"),
        JPEG("image/jpeg"),
        HEIC("image/heic");

        public String value;

        public String value() {
            return this.value;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return compareTo((Mime) obj);
        }

        Mime(String str) {
            this.value = str;
        }
    }

    public enum Suffix {
        JPEG(".jpg"),
        MP4(".mp4");

        public String value;

        public String value() {
            return this.value;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return compareTo((Suffix) obj);
        }

        Suffix(String str) {
            this.value = str;
        }
    }
}
