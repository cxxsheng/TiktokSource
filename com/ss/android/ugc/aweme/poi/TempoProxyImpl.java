package com.ss.android.ugc.aweme.poi;

import X.C1278570jGe;
import X.C20786416Fn;
import android.content.Context;
import com.ss.android.ugc.aweme.tempo.ITempoProxy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class TempoProxyImpl implements ITempoProxy {
    public static volatile TempoProxyImpl LIZ;

    public static TempoProxyImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (TempoProxyImpl.class) {
                if (LIZ == null) {
                    LIZ = new TempoProxyImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tempo.ITempoProxy
    public final void LIZ(Context context, JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C20786416Fn.LJIIIIZZ(params, new C1278570jGe(context));
    }
}
