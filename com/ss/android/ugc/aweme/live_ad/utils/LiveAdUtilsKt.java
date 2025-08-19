package com.ss.android.ugc.aweme.live_ad.utils;

import X.C19FN;
import X.C19FP;
import X.C19FQ;
import X.C928960aAl;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class LiveAdUtilsKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final C19FP LIZLLL(LiveAdItem liveAdItem) {
        if (liveAdItem == null) {
            return null;
        }
        C19FQ c19fq = new C19FQ();
        new ALambdaS928S0100000_44(liveAdItem, 161).invoke(c19fq.LIZ);
        return (C19FP) c19fq.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C19FP LJ(C19FN c19fn) {
        Intrinsics.checkNotNullParameter(c19fn, "<this>");
        C19FQ c19fq = new C19FQ();
        new ALambdaS928S0100000_44(c19fn, 162).invoke(c19fq.LIZ);
        return (C19FP) c19fq.LIZ;
    }

    public static final int LIZJ(Context context, float f) {
        if (context == null) {
            return 0;
        }
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final Uri LIZIZ(Uri uri, String key, String str) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (TextUtils.isEmpty(str) || uri.getQueryParameterNames().contains(key)) {
            return uri;
        }
        Uri uriBuild = uri.buildUpon().appendQueryParameter(key, str).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static final Uri LIZ(Uri uri, String key, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (TextUtils.isEmpty(str)) {
            return uri;
        }
        if (uri.getQueryParameterNames().contains(key)) {
            List<String> queryParameters = uri.getQueryParameters(key);
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObject2 = new JSONObject();
                Intrinsics.checkNotNull(queryParameters);
                Iterator<T> it = queryParameters.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObject3 = new JSONObject((String) it.next());
                    Iterator<String> itKeys = jSONObject3.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject2.put(next, jSONObject3.get(next));
                    }
                }
                Iterator<String> itKeys2 = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject2.put(next2, jSONObject.get(next2));
                }
                Uri uriLIZIZ = C928960aAl.LIZIZ(uri, key, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                Intrinsics.checkNotNullExpressionValue(uriLIZIZ, "replaceQueryParameter(...)");
                return uriLIZIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.ut.liv665", "apqpar1ifexi1k", "java/lang/Exception", ProfileManager.VERSION);
                return uri;
            }
        }
        Uri uriBuild = uri.buildUpon().appendQueryParameter(key, str).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
