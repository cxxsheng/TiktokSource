package com.ss.android.ugc.aweme.miniapp_api.model.params;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CutSameParam implements Serializable {
    public String id = "";
    public List<String> materialFilePathList = new ArrayList();
    public boolean wantToCancel;

    public final String getId() {
        return this.id;
    }

    public final List<String> getMaterialFilePathList() {
        return this.materialFilePathList;
    }

    public final boolean getWantToCancel() {
        return this.wantToCancel;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutSameParam(wantToCancel=");
        sb.append(this.wantToCancel);
        sb.append(", id='");
        sb.append(this.id);
        sb.append("', materialFilePathList=");
        sb.append(this.materialFilePathList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setMaterialFilePathList(List<String> list) {
        this.materialFilePathList = list;
    }

    public final void setWantToCancel(boolean z) {
        this.wantToCancel = z;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }
}
