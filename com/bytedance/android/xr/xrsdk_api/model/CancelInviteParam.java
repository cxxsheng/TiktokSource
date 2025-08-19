package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CancelInviteParam {

    @SerializedName("im_user_ids")
    public List<Long> im_user_ids;

    public final List<Long> getIm_user_ids() {
        return this.im_user_ids;
    }

    public CancelInviteParam() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public final void setIm_user_ids(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.im_user_ids = list;
    }

    public CancelInviteParam(List<Long> im_user_ids) {
        Intrinsics.checkNotNullParameter(im_user_ids, "im_user_ids");
        this.im_user_ids = im_user_ids;
    }
}
