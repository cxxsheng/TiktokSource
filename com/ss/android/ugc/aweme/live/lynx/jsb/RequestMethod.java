package com.ss.android.ugc.aweme.live.lynx.jsb;

import X.AbstractC1510540pIn;
import X.C1293920jfP;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.live.goodsshelves.api.LiveGoodsShelvesApi;
import com.ss.android.ugc.aweme.live.util.MapDeserializerDoubleAsIntFix;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RequestMethod extends AbstractC1510540pIn {
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    @Override // X.AbstractC1510540pIn
    public final String LIZ() {
        return "request";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZLLL = LazyKt__LazyJVMKt.lazy((RequestMethod$api$2) new Function0<LiveGoodsShelvesApi>() { // from class: com.ss.android.ugc.aweme.live.lynx.jsb.RequestMethod$api$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LiveGoodsShelvesApi invoke() {
                LiveGoodsShelvesApi.LIZ.getClass();
                return C1293920jfP.LIZ();
            }
        });
        this.LJ = LazyKt__LazyJVMKt.lazy((RequestMethod$typeToken$2) new Function0<Type>() { // from class: com.ss.android.ugc.aweme.live.lynx.jsb.RequestMethod$typeToken$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Type invoke() {
                return new TypeToken<Map<String, Object>>() { // from class: X.01o4
                }.getType();
            }
        });
        this.LJFF = LazyKt__LazyJVMKt.lazy(new Function0<Gson>() { // from class: com.ss.android.ugc.aweme.live.lynx.jsb.RequestMethod$gson$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Gson invoke() {
                GsonBuilder gsonBuilder = new GsonBuilder();
                gsonBuilder.registerTypeAdapter((Type) this.this$0.LJ.getValue(), new MapDeserializerDoubleAsIntFix());
                return gsonBuilder.create();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x012c A[Catch: Exception -> 0x013d, TryCatch #0 {Exception -> 0x013d, blocks: (B:32:0x008d, B:34:0x0093, B:35:0x00a0, B:37:0x00a6, B:39:0x00b8, B:52:0x0133, B:53:0x0139, B:40:0x00c0, B:42:0x00d4, B:43:0x00dd, B:45:0x00e3, B:47:0x00f7, B:48:0x0113, B:50:0x0125, B:51:0x012c), top: B:58:0x008d }] */
    @Override // X.AbstractC1510540pIn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.util.HashMap<java.lang.String, java.lang.Object> r15, kotlin.jvm.functions.Function1<? super java.util.Map<java.lang.String, ? extends java.lang.Object>, kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.lynx.jsb.RequestMethod.LIZLLL(java.util.HashMap, kotlin.jvm.functions.Function1):void");
    }
}
