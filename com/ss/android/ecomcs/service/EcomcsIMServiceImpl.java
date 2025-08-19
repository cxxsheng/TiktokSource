package com.ss.android.ecomcs.service;

import X.C524400Kah;
import X.C595070NFm;
import X.C595120NFr;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecomcs.service.api.IEcomcsIMServiceApi;
import com.vivo.push.BuildConfig;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class EcomcsIMServiceImpl implements IEcomcsIMServiceApi {
    public static volatile EcomcsIMServiceImpl LIZ;

    public static EcomcsIMServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (EcomcsIMServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new EcomcsIMServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ecomcs.service.api.IEcomcsIMServiceApi
    public final EcomCsInitAfterBootFinishTask LIZ() {
        return new EcomCsInitAfterBootFinishTask();
    }

    @Override // com.ss.android.ecomcs.service.api.IEcomcsIMServiceApi
    public final void LIZJ(C595070NFm listener) throws JSONException {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C524400Kah c524400Kah = C524400Kah.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeFractionListener,listener=");
        sb.append(listener.hashCode());
        C524400Kah.LIZJ(StringBuilderCache.release(sb));
        c524400Kah.LJFF(new ALambdaS898S0100000_14(listener, BuildConfig.VERSION_CODE), false);
    }

    @Override // com.ss.android.ecomcs.service.api.IEcomcsIMServiceApi
    public final void LIZIZ(C595120NFr c595120NFr, C595070NFm listener) throws JSONException {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C524400Kah c524400Kah = C524400Kah.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addFractionListener#start,listener=");
        sb.append(listener.hashCode());
        C524400Kah.LIZJ(StringBuilderCache.release(sb));
        c524400Kah.LJFF(new ALambdaS487S0200000_14(c595120NFr, listener, 93), true);
    }
}
