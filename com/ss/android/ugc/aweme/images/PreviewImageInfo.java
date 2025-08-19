package com.ss.android.ugc.aweme.images;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PreviewImageInfo implements Serializable {
    public transient Bitmap a;
    public transient boolean b;
    public transient AsyncTask c;

    @SerializedName("isDirty")
    public boolean isDirty;

    @SerializedName("previewPath")
    public String previewPath;

    public final PreviewImageInfo copy(Bitmap bitmap, boolean z, String str, boolean z2, AsyncTask asyncTask) {
        return new PreviewImageInfo(bitmap, z, str, z2, asyncTask);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreviewImageInfo)) {
            return false;
        }
        PreviewImageInfo previewImageInfo = (PreviewImageInfo) obj;
        return Intrinsics.areEqual(this.a, previewImageInfo.a) && this.b == previewImageInfo.b && Intrinsics.areEqual(this.previewPath, previewImageInfo.previewPath) && this.isDirty == previewImageInfo.isDirty && this.c == previewImageInfo.c;
    }

    public int hashCode() {
        Bitmap bitmap = this.a;
        int iHashCode = (((bitmap == null ? 0 : bitmap.hashCode()) * 31) + (this.b ? 1231 : 1237)) * 31;
        String str = this.previewPath;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.isDirty ? 1231 : 1237)) * 31;
        AsyncTask asyncTask = this.c;
        return iHashCode2 + (asyncTask != null ? asyncTask.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewImageInfo(tempBmp=");
        sb.append(this.a);
        sb.append(", isTempBmpSaving=");
        sb.append(this.b);
        sb.append(", previewPath=");
        sb.append(this.previewPath);
        sb.append(", isDirty=");
        sb.append(this.isDirty);
        sb.append(", asyncTask=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AsyncTask getAsyncTask() {
        return this.c;
    }

    public final String getPreviewPath() {
        return this.previewPath;
    }

    public final Bitmap getTempBmp() {
        return this.a;
    }

    public final boolean isDirty() {
        return this.isDirty;
    }

    public final boolean isTempBmpSaving() {
        return this.b;
    }

    public PreviewImageInfo() {
        this(null, false, null, false, null);
    }

    public final void setAsyncTask(AsyncTask asyncTask) {
        this.c = asyncTask;
    }

    public final void setDirty(boolean z) {
        this.isDirty = z;
    }

    public final void setPreviewPath(String str) {
        this.previewPath = str;
    }

    public final void setTempBmp(Bitmap bitmap) {
        this.a = bitmap;
    }

    public final void setTempBmpSaving(boolean z) {
        this.b = z;
    }

    public PreviewImageInfo(Bitmap bitmap, boolean z, String str, boolean z2, AsyncTask asyncTask) {
        this.a = bitmap;
        this.b = z;
        this.previewPath = str;
        this.isDirty = z2;
        this.c = asyncTask;
    }
}
