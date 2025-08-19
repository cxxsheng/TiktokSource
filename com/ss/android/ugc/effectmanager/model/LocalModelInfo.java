package com.ss.android.ugc.effectmanager.model;

import X.C2314831FcU;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* loaded from: classes30.dex */
public class LocalModelInfo {
    public boolean mIsBuilt;
    public final Uri mUri;
    public String md5;
    public String name;
    public int size = -1;
    public String version;

    public Uri getUri() {
        return this.mUri;
    }

    public boolean isBuilt() {
        return this.mIsBuilt;
    }

    public LocalModelInfo() {
    }

    public int getSize() {
        Uri uri;
        if (this.size == -1 && (uri = this.mUri) != null) {
            this.size = C2314831FcU.LJ(new File(uri.getPath()).getName());
        }
        return this.size;
    }

    public String getVersion() {
        Uri uri;
        String str = this.version;
        if ((str == null || str.isEmpty()) && (uri = this.mUri) != null) {
            this.version = getVersionOfModel(uri.getPath());
        }
        return this.version;
    }

    public String getMD5() {
        Uri uri;
        String str = this.md5;
        if ((str == null || str.isEmpty()) && (uri = this.mUri) != null) {
            this.md5 = C2314831FcU.LIZIZ(new File(uri.getPath()).getName());
        }
        return this.md5;
    }

    public String getName() {
        Uri uri;
        String str = this.name;
        if ((str == null || str.isEmpty()) && (uri = this.mUri) != null) {
            this.name = C2314831FcU.LIZLLL(new File(uri.getPath()).getName());
        }
        return this.name;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalModelInfo{name=");
        sb.append(getName());
        sb.append('\'');
        sb.append(",version=");
        sb.append(getVersion());
        sb.append('\'');
        sb.append(",size=");
        sb.append(getSize());
        sb.append('\'');
        sb.append(",md5=");
        sb.append(getMD5());
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setBuilt(boolean z) {
        this.mIsBuilt = z;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSize(int i) {
        this.size = i;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public LocalModelInfo(Uri uri) {
        this.mUri = uri;
    }

    public static LocalModelInfo fromFile(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(str);
        return new LocalModelInfo(Uri.parse(StringBuilderCache.release(sb)));
    }

    public static String getVersionOfModel(String str) {
        int iLastIndexOf;
        if (str == null) {
            return "1.0";
        }
        str.lastIndexOf("/");
        int iLastIndexOf2 = str.lastIndexOf("_v");
        if (str.contains("size")) {
            iLastIndexOf = str.lastIndexOf("_size");
        } else {
            iLastIndexOf = str.lastIndexOf("_model");
        }
        if (iLastIndexOf2 <= 0) {
            return "1.0";
        }
        return str.substring(iLastIndexOf2 + 2, iLastIndexOf).replace('_', '.');
    }
}
