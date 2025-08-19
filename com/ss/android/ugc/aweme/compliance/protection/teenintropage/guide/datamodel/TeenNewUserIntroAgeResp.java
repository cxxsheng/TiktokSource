package com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.datamodel;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TeenNewUserIntroAgeResp extends BaseResponse {

    @SerializedName("guide_page_conf_list")
    public final List<TeenGuidePageConfItem> confList;

    public final TeenNewUserIntroAgeResp copy(List<TeenGuidePageConfItem> list) {
        return new TeenNewUserIntroAgeResp(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TeenNewUserIntroAgeResp) && Intrinsics.areEqual(this.confList, ((TeenNewUserIntroAgeResp) obj).confList);
    }

    public int hashCode() {
        List<TeenGuidePageConfItem> list = this.confList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenNewUserIntroAgeResp(confList=");
        sb.append(this.confList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<TeenGuidePageConfItem> getConfList() {
        return this.confList;
    }

    public TeenNewUserIntroAgeResp() {
        this(null);
    }

    public TeenNewUserIntroAgeResp(List<TeenGuidePageConfItem> list) {
        this.confList = list;
    }
}
