package com.ss.ugc.effectplatform.model.algorithm;

import X.C1394630mHq;
import X.InterfaceC1394640mHr;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public class ModelInfo implements Serializable {
    public String _name;
    public ExtendedUrlModel file_url;
    public String name;
    public String name_sec;
    public int status;
    public long totalSize;
    public int type;
    public String version;

    public ExtendedUrlModel getFile_url() {
        return this.file_url;
    }

    public String getName_sec() {
        return this.name_sec;
    }

    public int getStatus() {
        return this.status;
    }

    public long getTotalSize() {
        return this.totalSize;
    }

    public int getType() {
        return this.type;
    }

    public String getVersion() {
        return this.version;
    }

    public ModelInfo() {
        this("", "", "", null, 0L, 0, 1);
    }

    public String getName() {
        String strLIZ;
        if (StringsKt__StringsKt.isBlank(this._name) && (!StringsKt__StringsKt.isBlank(getName_sec()))) {
            InterfaceC1394640mHr interfaceC1394640mHr = C1394630mHq.LIZ;
            String str = "";
            if (interfaceC1394640mHr != null && (strLIZ = interfaceC1394640mHr.LIZ(getName_sec())) != null) {
                str = strLIZ;
            }
            this._name = str;
        }
        if (StringsKt__StringsKt.isBlank(this._name)) {
            return this.name;
        }
        return this._name;
    }

    public void setFile_url(ExtendedUrlModel extendedUrlModel) {
        this.file_url = extendedUrlModel;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTotalSize(long j) {
        this.totalSize = j;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public void setName_sec(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name_sec = str;
    }

    public void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    public ModelInfo(String _name, String name_sec, String version, ExtendedUrlModel extendedUrlModel, long j, int i, int i2) {
        Intrinsics.checkNotNullParameter(_name, "_name");
        Intrinsics.checkNotNullParameter(name_sec, "name_sec");
        Intrinsics.checkNotNullParameter(version, "version");
        this._name = _name;
        this.name_sec = name_sec;
        this.version = version;
        this.file_url = extendedUrlModel;
        this.totalSize = j;
        this.type = i;
        this.status = i2;
        this.name = "";
    }
}
