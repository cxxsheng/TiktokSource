package com.ss.android.ugc.aweme.sticker.channel.download;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FileUrlModel {

    @SerializedName("needUpzip")
    public int needUpZip;

    @SerializedName("url")
    public List<String> urlList;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.needUpZip), this.urlList};
    }

    public final FileUrlModel copy(int i, List<String> urlList) {
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        return new FileUrlModel(i, urlList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FileUrlModel) {
            return CheckNpe.checkEqual(((FileUrlModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FileUrlModel:%s,%s", getObjects());
    }

    public final int getNeedUpZip() {
        return this.needUpZip;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public final void setNeedUpZip(int i) {
        this.needUpZip = i;
    }

    public final void setUrlList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.urlList = list;
    }

    public FileUrlModel(int i, List<String> urlList) {
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        this.needUpZip = i;
        this.urlList = urlList;
    }
}
