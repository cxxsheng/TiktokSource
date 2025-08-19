package com.ss.android.ugc.aweme.shortvideo.model;

/* loaded from: classes.dex */
public class Face {
    public long data_added;
    public int height;
    public String origin_path;
    public String path;
    public int width;

    public final int hashCode() {
        int iHashCode;
        String str = this.path;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.origin_path;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        int i2 = (((((i + iHashCode2) * 31) + this.width) * 31) + this.height) * 31;
        long j = this.data_added;
        return i2 + ((int) (j ^ (j >>> 32)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Face face = (Face) obj;
        if (this.width != face.width || this.height != face.height || this.data_added != face.data_added) {
            return false;
        }
        String str = this.path;
        if (str != null) {
            if (!str.equals(face.path)) {
                return false;
            }
        } else if (face.path != null) {
            return false;
        }
        String str2 = this.origin_path;
        String str3 = face.origin_path;
        if (str2 != null) {
            return str2.equals(str3);
        }
        if (str3 == null) {
            return true;
        }
        return false;
    }
}
