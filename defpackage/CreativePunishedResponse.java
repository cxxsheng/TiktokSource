package defpackage;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CreativePunishedResponse extends BaseResponse {

    @SerializedName("is_punished")
    public final boolean a;

    @SerializedName("popup_schema")
    public final String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreativePunishedResponse)) {
            return false;
        }
        CreativePunishedResponse creativePunishedResponse = (CreativePunishedResponse) obj;
        return this.a == creativePunishedResponse.a && Intrinsics.areEqual(this.b, creativePunishedResponse.b);
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        String str = this.b;
        return i + (str == null ? 0 : str.hashCode());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreativePunishedResponse(isPunished=");
        sb.append(this.a);
        sb.append(", popupSchema=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LJJLIIIJLJLI() {
        return this.b;
    }

    public final boolean LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public CreativePunishedResponse() {
        this(false, null);
    }

    public CreativePunishedResponse(boolean z, String str) {
        this.a = z;
        this.b = str;
    }
}
