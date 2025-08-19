package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import X.C1918950zvW;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class DynamicAreaInfoResponse extends BaseResponse {

    @SerializedName("show_text")
    public String a = "";

    @SerializedName("show_type")
    public int b = -1;

    @SerializedName("scheme")
    public String c = "";

    @SerializedName("dark_icon")
    public UrlModel d;

    @SerializedName("light_icon")
    public UrlModel e;

    @SerializedName("diff_dynamic_info")
    public C1918950zvW f;

    @SerializedName("dark_background")
    public UrlModel g;

    @SerializedName("light_background")
    public UrlModel h;

    @SerializedName("scheme_type")
    public Integer i;

    public final void LJJZZIII() {
        this.f = null;
    }

    public final UrlModel LJJLIIIJLLLLLLLZ() {
        return this.g;
    }

    public final UrlModel LJJLIIJ() {
        return this.d;
    }

    public final C1918950zvW LJJLJ() {
        return this.f;
    }

    public final UrlModel LJJLJLI() {
        return this.h;
    }

    public final UrlModel LJJLL() {
        return this.e;
    }

    public final Integer LJJZ() {
        return this.i;
    }

    public final String LJJZZI() {
        return this.a;
    }

    public final String getSchema() {
        return this.c;
    }

    public final int getType() {
        return this.b;
    }

    public final boolean isValid() {
        if (this.b != -1) {
            return true;
        }
        return false;
    }

    public final DynamicAreaInfoResponse LJJLIIIJLJLI() {
        C1918950zvW c1918950zvWLIZ;
        DynamicAreaInfoResponse dynamicAreaInfoResponse = new DynamicAreaInfoResponse();
        dynamicAreaInfoResponse.a = this.a;
        dynamicAreaInfoResponse.b = this.b;
        dynamicAreaInfoResponse.c = this.c;
        dynamicAreaInfoResponse.d = this.d;
        dynamicAreaInfoResponse.e = this.e;
        C1918950zvW c1918950zvW = this.f;
        if (c1918950zvW != null) {
            c1918950zvWLIZ = c1918950zvW.LIZ();
        } else {
            c1918950zvWLIZ = null;
        }
        dynamicAreaInfoResponse.f = c1918950zvWLIZ;
        dynamicAreaInfoResponse.g = this.g;
        dynamicAreaInfoResponse.h = this.h;
        return dynamicAreaInfoResponse;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the type is ");
        sb.append(this.b);
        sb.append("  ,the schema is ");
        sb.append(this.c);
        sb.append(", the showText is ");
        sb.append(this.a);
        sb.append(",diff_dynamic_info：");
        sb.append(this.f);
        sb.append('\n');
        return StringBuilderCache.release(sb);
    }

    public final void setSchema(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.c = str;
    }
}
