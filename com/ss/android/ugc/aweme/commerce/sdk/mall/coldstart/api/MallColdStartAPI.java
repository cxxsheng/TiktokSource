package com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api;

import X.C0DRU;
import X.C594500NDh;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes7.dex */
public interface MallColdStartAPI {
    public static final Companion LIZ = Companion.LIZ;

    @POST("aweme/v2/commerce/bff/cold_start")
    Observable<ColdStartRespBody> coldStartPost(@Query("fe_version") int i, @Body C0DRU c0dru, @Header("x-tt-request-tag") String str);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static C594500NDh LIZIZ;

        /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LIZ() {
            /*
                Method dump skipped, instructions count: 261
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.MallColdStartAPI.Companion.LIZ():void");
        }

        /* JADX WARN: Removed duplicated region for block: B:61:0x010d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LIZIZ() {
            /*
                Method dump skipped, instructions count: 272
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.MallColdStartAPI.Companion.LIZIZ():void");
        }
    }
}
