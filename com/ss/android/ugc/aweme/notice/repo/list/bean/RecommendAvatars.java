package com.ss.android.ugc.aweme.notice.repo.list.bean;

import X.InterfaceC1331780keT;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* loaded from: classes.dex */
public final class RecommendAvatars extends BaseResponse implements InterfaceC1331780keT {

    @SerializedName("avatar_list")
    public final List<UrlModel> a;

    @SerializedName("enable")
    public final boolean b;
    public String c;

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.c;
    }

    public RecommendAvatars() {
        this(null, false);
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendAvatars(List<? extends UrlModel> list, boolean z) {
        this.a = list;
        this.b = z;
    }
}
