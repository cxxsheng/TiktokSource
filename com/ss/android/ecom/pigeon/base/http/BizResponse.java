package com.ss.android.ecom.pigeon.base.http;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class BizResponse {
    public static final /* synthetic */ int LJIIIZ = 0;
    public int LIZ;
    public int LIZIZ;
    public String LIZJ = "";
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 95));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 96));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 98));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 97));
    public String LJII = "";
    public JSONObject LJIIIIZZ;

    public final JSONObject LIZ() {
        return (JSONObject) this.LIZLLL.getValue();
    }

    public final JSONArray LIZIZ() {
        return (JSONArray) this.LJ.getValue();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BizResponse(st=");
        sb.append(this.LIZ);
        sb.append(", code=");
        sb.append(this.LIZIZ);
        sb.append(", msg='");
        sb.append(this.LIZJ);
        sb.append("', logId='");
        sb.append(this.LJII);
        sb.append("', rawJSON=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
