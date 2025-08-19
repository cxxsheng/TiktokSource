package com.ss.android.ugc.aweme.shortvideo.aigc.model.ret;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class PicUrl {

    @SerializedName("backup_url")
    public final String backupUrl;

    @SerializedName("main_url")
    public final String mainUrl;

    @SerializedName("uri")
    public final String uri;

    private Object[] getObjects() {
        return new Object[]{this.backupUrl, this.mainUrl, this.uri};
    }

    public final PicUrl copy(String backupUrl, String mainUrl, String uri) {
        Intrinsics.checkNotNullParameter(backupUrl, "backupUrl");
        Intrinsics.checkNotNullParameter(mainUrl, "mainUrl");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new PicUrl(backupUrl, mainUrl, uri);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PicUrl) {
            return CheckNpe.checkEqual(((PicUrl) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PicUrl:%s,%s,%s", getObjects());
    }

    public final String getBackupUrl() {
        return this.backupUrl;
    }

    public final String getMainUrl() {
        return this.mainUrl;
    }

    public final String getUri() {
        return this.uri;
    }

    public PicUrl(String backupUrl, String mainUrl, String uri) {
        Intrinsics.checkNotNullParameter(backupUrl, "backupUrl");
        Intrinsics.checkNotNullParameter(mainUrl, "mainUrl");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.backupUrl = backupUrl;
        this.mainUrl = mainUrl;
        this.uri = uri;
    }
}
