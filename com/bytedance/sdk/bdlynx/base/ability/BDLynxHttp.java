package com.bytedance.sdk.bdlynx.base.ability;

import X.InterfaceC19832412bv;
import android.content.Context;
import com.bytedance.bdp.commonbase.serv.network.http.HttpX;
import com.bytedance.bdp.commonbase.serv.network.http.Request;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class BDLynxHttp {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final Lazy LIZJ;

    static {
        HttpX httpX = HttpX.INSTANCE;
        LIZ = httpX.getMETHOD_GET();
        LIZIZ = httpX.getMETHOD_POST();
        httpX.getMETHOD_PUT();
        httpX.getMETHOD_DELETE();
        httpX.getMETHOD_OPTIONS();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(292));
    }

    public static void LIZ(Context context, String url, Map map, Function1 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        new Request(HttpX.INSTANCE.getMETHOD_GET(), url).getHeaders().putAll(map);
        InterfaceC19832412bv interfaceC19832412bv = (InterfaceC19832412bv) LIZJ.getValue();
        new ALambdaS923S0100000_39(listener, (Function1<? super String, Unit>) 448);
        interfaceC19832412bv.LIZLLL();
    }

    public static void LIZIZ(Context context, Request request, Map map, byte[] bArr, Function1 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        request.getHeaders().putAll(map);
        request.setData(bArr);
        InterfaceC19832412bv interfaceC19832412bv = (InterfaceC19832412bv) LIZJ.getValue();
        new ALambdaS923S0100000_39(listener, (Function1<? super String, Unit>) 449);
        interfaceC19832412bv.LIZLLL();
    }
}
