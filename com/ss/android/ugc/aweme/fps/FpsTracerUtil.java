package com.ss.android.ugc.aweme.fps;

import X.C0H2B;
import X.C1289540jYL;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class FpsTracerUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(919));

    public static void LIZ(final String scene, final double d, final long j, final long j2, final long j3, final JSONObject jSONObject, HashMap extra, HashMap virtualProperties, long j4, final WeakReference weakReference) {
        C1289540jYL c1289540jYL;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(virtualProperties, "virtualProperties");
        final Object objRemove = extra.remove("scene_info");
        final C1289540jYL c1289540jYL2 = new C1289540jYL();
        if (!extra.isEmpty()) {
            for (Map.Entry entry : extra.entrySet()) {
                c1289540jYL2.LIZ(entry.getValue(), (String) entry.getKey());
            }
        }
        if (!virtualProperties.isEmpty()) {
            c1289540jYL = new C1289540jYL();
        } else {
            c1289540jYL = null;
        }
        if (!virtualProperties.isEmpty()) {
            for (Map.Entry entry2 : virtualProperties.entrySet()) {
                if (c1289540jYL != null) {
                    c1289540jYL.LIZ(entry2.getValue(), (String) entry2.getKey());
                }
            }
        }
        final C1289540jYL c1289540jYL3 = c1289540jYL;
        C0H2B.LJI().LJII().postDelayed(new Runnable() { // from class: X.0jYH
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:54:0x014d  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException, java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 916
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1289500jYH.run():void");
            }
        }, j4);
    }
}
