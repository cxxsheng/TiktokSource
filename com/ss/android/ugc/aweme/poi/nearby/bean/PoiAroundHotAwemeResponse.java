package com.ss.android.ugc.aweme.poi.nearby.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiAroundHotAwemeResponse extends BaseResponse {

    @SerializedName("aweme_list")
    public List<? extends Aweme> a;

    @SerializedName("has_more")
    public int b;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String c;

    @SerializedName("sub_title")
    public String d;

    @SerializedName("total_view_count")
    public int e;

    @SerializedName("cur_page")
    public int f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiAroundHotAwemeResponse) {
            return CheckNpe.checkEqual(((PoiAroundHotAwemeResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final Object[] getObjects() {
        return new Object[]{this.a, Integer.valueOf(this.b), this.c, this.d, Integer.valueOf(this.e), Integer.valueOf(this.f)};
    }

    public final int hashCode() {
        return Objects.hash(getObjects());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        return CheckNpe.toStringFormat("PoiAroundHotAwemeResponse:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int LJJLIIIJLJLI() {
        return this.f;
    }

    public final List<Aweme> getAwemeList() {
        return this.a;
    }

    public final int getHasMore() {
        return this.b;
    }

    public final void LJJLIIIJLLLLLLLZ(int i) {
        this.f = i;
    }

    public final void setHasMore(int i) {
        this.b = i;
    }

    public final void setAwemeList(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.a = list;
    }

    public PoiAroundHotAwemeResponse(List<? extends Aweme> awemeList, int i, String title, String subTitle, int i2, int i3) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        this.a = awemeList;
        this.b = i;
        this.c = title;
        this.d = subTitle;
        this.e = i2;
        this.f = i3;
    }

    public /* synthetic */ PoiAroundHotAwemeResponse(List list, int i, String str, String str2, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? new ArrayList() : list, i, (i4 & 4) != 0 ? "" : str, (i4 & 8) == 0 ? str2 : "", (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? 1 : i3);
    }
}
