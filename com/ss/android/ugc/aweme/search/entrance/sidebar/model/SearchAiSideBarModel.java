package com.ss.android.ugc.aweme.search.entrance.sidebar.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SearchAiSideBarModel implements QModel {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String a;

    @SerializedName("schema_url")
    public final String b;

    @SerializedName("schema_inputbox")
    public final String c;

    @SerializedName("schema_voice")
    public final String d;

    @SerializedName("schema_camera")
    public final String e;

    @SerializedName("animate_type")
    public final String f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchAiSideBarModel)) {
            return false;
        }
        SearchAiSideBarModel searchAiSideBarModel = (SearchAiSideBarModel) obj;
        return Intrinsics.areEqual(this.a, searchAiSideBarModel.a) && Intrinsics.areEqual(this.b, searchAiSideBarModel.b) && Intrinsics.areEqual(this.c, searchAiSideBarModel.c) && Intrinsics.areEqual(this.d, searchAiSideBarModel.d) && Intrinsics.areEqual(this.e, searchAiSideBarModel.e) && Intrinsics.areEqual(this.f, searchAiSideBarModel.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAiSideBarModel(title=");
        sb.append(this.a);
        sb.append(", schemaUrl=");
        sb.append(this.b);
        sb.append(", schemaInputbox=");
        sb.append(this.c);
        sb.append(", schemaVoice=");
        sb.append(this.d);
        sb.append(", schemaCamera=");
        sb.append(this.e);
        sb.append(", animateType=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.f;
    }

    public final String LIZIZ() {
        return this.e;
    }

    public final String LIZJ() {
        return this.c;
    }

    public final String LIZLLL() {
        return this.b;
    }

    public final String LJ() {
        return this.d;
    }

    public final String LJFF() {
        return this.a;
    }

    public SearchAiSideBarModel() {
        this(null, null, null, null, null, null);
    }

    public SearchAiSideBarModel(String str, String str2, String str3, String str4, String str5, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 661));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 662));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 663));
    }
}
