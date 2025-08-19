package com.ss.android.ugc.aweme.bullet.experiments;

import X.C1532320prv;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;

/* loaded from: classes26.dex */
public final class AppendSchemaConfig {

    @SerializedName("surl")
    public final String LIZ = "";

    @SerializedName("channel")
    public final String LIZIZ = "";

    @SerializedName("bundle")
    public final String LIZJ = "";

    @SerializedName("appended_query_items")
    public final C1532320prv[] LIZLLL;

    public final C1532320prv[] LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String toString() throws IOException {
        String strJoinToString$default;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[surl:");
        sb.append(this.LIZ);
        sb.append(", channel:");
        sb.append(this.LIZIZ);
        sb.append(", bundle:");
        sb.append(this.LIZJ);
        sb.append(", appendQueryItems:");
        C1532320prv[] c1532320prvArr = this.LIZLLL;
        if (c1532320prvArr != null) {
            strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(c1532320prvArr, Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, AFLambdaS389S0000000_31.get$arr$(59), 30, (Object) null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }
}
