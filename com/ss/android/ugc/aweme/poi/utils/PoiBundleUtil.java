package com.ss.android.ugc.aweme.poi.utils;

import X.C1002310c54;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PoiBundleUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(PoiBundle poiBundle) {
        if (poiBundle != null && !TextUtils.isEmpty(poiBundle.poiId)) {
            return;
        }
        String stackTraceString = Log.getStackTraceString(new Throwable());
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        C1002310c54.LIZJ("POI_EXCEPTION_MOB", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "POI_ID_NULL"), TuplesKt.to("message", stackTraceString)));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.poi.model.PoiBundle r5) {
        /*
            boolean r0 = X.C1490050olk.LIZ()
            if (r0 != 0) goto L7
            return
        L7:
            r1 = 0
            if (r5 == 0) goto L5a
            java.lang.String r0 = r5.bizCode
            if (r0 == 0) goto L14
            int r0 = r0.length()
            if (r0 != 0) goto L59
        L14:
            if (r5 == 0) goto L5a
            java.lang.String r0 = r5.poiId
        L18:
            boolean r0 = X.C041T.LIZ(r0)
            if (r0 == 0) goto L59
            if (r5 == 0) goto L22
            java.lang.String r1 = r5.poiId
        L22:
            com.ss.android.ugc.aweme.poi.api.PoiApi$PoiService r0 = com.ss.android.ugc.aweme.poi.api.PoiApi.LIZ
            io.reactivex.Observable r1 = r0.queryPoiSimpleInfo(r1)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r3 = r1.subscribeOn(r0)
            long r1 = X.C1490050olk.LIZIZ()
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            io.reactivex.Observable r4 = r3.timeout(r1, r0)
            kotlin.jvm.internal.ALambdaS915S0100000_31 r1 = new kotlin.jvm.internal.ALambdaS915S0100000_31
            r0 = 193(0xc1, float:2.7E-43)
            r1.<init>(r5, r0)
            Y.AConsumerS118S0100000_31 r3 = new Y.AConsumerS118S0100000_31
            r0 = 27
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS915S0100000_31 r2 = new kotlin.jvm.internal.ALambdaS915S0100000_31
            r0 = 194(0xc2, float:2.72E-43)
            r2.<init>(r5, r0)
            Y.AConsumerS118S0100000_31 r1 = new Y.AConsumerS118S0100000_31
            r0 = 27
            r1.<init>(r2, r0)
            r4.blockingSubscribe(r3, r1)
        L59:
            return
        L5a:
            r0 = r1
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.utils.PoiBundleUtil.LIZ(com.ss.android.ugc.aweme.poi.model.PoiBundle):void");
    }

    public static void LIZJ(String str, String str2, String str3, String str4) {
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, "poi");
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        pairArr[2] = TuplesKt.to("enter_method", str2);
        pairArr[3] = TuplesKt.to("status", str3);
        if (str4 == null) {
            str4 = "";
        }
        pairArr[4] = TuplesKt.to("biz_code", str4);
        C1002310c54.LIZJ("life_biz_code_missing", MapsKt__MapsKt.mutableMapOf(pairArr));
    }
}
