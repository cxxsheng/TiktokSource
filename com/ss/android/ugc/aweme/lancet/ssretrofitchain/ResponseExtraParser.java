package com.ss.android.ugc.aweme.lancet.ssretrofitchain;

import X.C1281160jKp;
import X.C385001Uv;
import X.C802800VUl;
import X.C802810VUm;
import X.InterfaceC1292640jdL;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import java.util.Locale;

/* loaded from: classes21.dex */
public class ResponseExtraParser {

    public static class OldErrorModel {
        public Data data;

        @SerializedName("verify_captcha_data")
        public Data verifyCaptchaData;

        public static class Data {
            public String description;
            public int error_code;
            public String verify_center_decision_conf;
        }
    }

    public static C802800VUl from(ApiServerException apiServerException) {
        if (apiServerException == null) {
            return null;
        }
        return new C802800VUl(fromException(apiServerException), -1L);
    }

    public static C802800VUl from(String str) {
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("response_extra_opt", "com/ss/android/ugc/aweme/ab/ResponseExtraOptV1", "default", false)) {
            return fromOpt(str);
        }
        return fromOld(str);
    }

    public static C802800VUl from(InterfaceC1292640jdL interfaceC1292640jdL) {
        long jLIZJ;
        if (interfaceC1292640jdL == null) {
            return null;
        }
        C802810VUm c802810VUm = new C802810VUm();
        int statusCode = interfaceC1292640jdL.getStatusCode();
        if (statusCode == 0) {
            statusCode = interfaceC1292640jdL.getErrorCode();
        }
        c802810VUm.LIZ = statusCode;
        c802810VUm.LIZIZ = interfaceC1292640jdL.getStatusMsg();
        if (interfaceC1292640jdL.getExtra() != null) {
            jLIZJ = interfaceC1292640jdL.getExtra().LIZJ();
        } else {
            jLIZJ = -1;
        }
        return new C802800VUl(c802810VUm, jLIZJ);
    }

    public static C802810VUm fromException(ApiServerException apiServerException) {
        C802810VUm c802810VUm = new C802810VUm();
        c802810VUm.LIZ = apiServerException.getErrorCode();
        c802810VUm.LIZIZ = apiServerException.getErrorMsg();
        apiServerException.getPrompt();
        Object rawResponse = apiServerException.getRawResponse();
        if (rawResponse instanceof BaseResponse) {
            BaseResponse baseResponse = (BaseResponse) rawResponse;
            if (baseResponse.status_code == 3008017 && "needverify".equalsIgnoreCase(baseResponse.status_msg)) {
                c802810VUm.LIZJ = baseResponse.verify_data.verify_center_decision_conf;
            }
        }
        return c802810VUm;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00c9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C802800VUl fromOld(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lancet.ssretrofitchain.ResponseExtraParser.fromOld(java.lang.String):X.0VUl");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:96|6|88|7|(4:(11:11|12|45|(1:47)|48|92|49|104|52|56|8)|104|52|56)|109|45|(0)|48|92|49) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d6, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d7, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.aw.la.ssr.res10", "fromOpt", "java/io/IOException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0041. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ca A[Catch: all -> 0x00e4, TryCatch #1 {all -> 0x00e4, blocks: (B:7:0x0022, B:8:0x0031, B:11:0x0039, B:12:0x0041, B:13:0x0044, B:14:0x0048, B:37:0x00ac, B:39:0x00b0, B:41:0x00bb, B:44:0x00c0, B:17:0x0051, B:19:0x0059, B:20:0x0064, B:34:0x009d, B:23:0x006d, B:25:0x0075, B:26:0x0078, B:28:0x007e, B:30:0x008a, B:31:0x0091, B:40:0x00b7, B:32:0x0095, B:35:0x00a4, B:45:0x00c5, B:47:0x00ca, B:48:0x00cd), top: B:88:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C802800VUl fromOpt(java.lang.String r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lancet.ssretrofitchain.ResponseExtraParser.fromOpt(java.lang.String):X.0VUl");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void backwardOldErrorMsg(java.lang.String r3, X.C802810VUm r4) {
        /*
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            java.lang.Class<com.ss.android.ugc.aweme.lancet.ssretrofitchain.ResponseExtraParser$OldErrorModel> r0 = com.ss.android.ugc.aweme.lancet.ssretrofitchain.ResponseExtraParser.OldErrorModel.class
            java.lang.Object r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r3, r0)
            com.ss.android.ugc.aweme.lancet.ssretrofitchain.ResponseExtraParser$OldErrorModel r0 = (com.ss.android.ugc.aweme.lancet.ssretrofitchain.ResponseExtraParser.OldErrorModel) r0
            com.ss.android.ugc.aweme.lancet.ssretrofitchain.ResponseExtraParser$OldErrorModel$Data r3 = r0.data
            if (r3 != 0) goto L28
            com.ss.android.ugc.aweme.lancet.ssretrofitchain.ResponseExtraParser$OldErrorModel$Data r2 = r0.verifyCaptchaData
            if (r2 != 0) goto L29
            r0 = 0
        L16:
            r4.LIZ = r0
            r1 = 0
            if (r2 != 0) goto L25
            r0 = r1
        L1c:
            r4.LIZIZ = r0
            if (r2 == 0) goto L22
            java.lang.String r1 = r3.verify_center_decision_conf
        L22:
            r4.LIZJ = r1
            return
        L25:
            java.lang.String r0 = r3.description
            goto L1c
        L28:
            r2 = r3
        L29:
            int r0 = r3.error_code
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lancet.ssretrofitchain.ResponseExtraParser.backwardOldErrorMsg(java.lang.String, X.0VUm):void");
    }

    public static C802800VUl from(ApiServerException apiServerException, SsResponse ssResponse) {
        if (apiServerException != null && ssResponse != null) {
            if (apiServerException.getErrorCode() == 3008017 && TextUtils.equals(apiServerException.getErrorMsg().toLowerCase(Locale.getDefault()), "needverify")) {
                try {
                    return from(C1281160jKp.LIZ(ssResponse.raw()));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ssr.res10", "f", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            return from(apiServerException);
        }
        return null;
    }

    public static C802800VUl from(String str, SsResponse ssResponse) {
        C802800VUl c802800VUlFrom = null;
        if (ssResponse == null) {
            return null;
        }
        Object objBody = ssResponse.body();
        if (objBody != null) {
            if (objBody instanceof BaseResponse) {
                return from(str, (BaseResponse) objBody, ssResponse);
            }
            if (objBody instanceof String) {
                return from(objBody.toString());
            }
            if (objBody instanceof InterfaceC1292640jdL) {
                return from((InterfaceC1292640jdL) objBody);
            }
            C802800VUl c802800VUlFrom2 = CustomResponseExtraParser.INSTANCE.from(str, ssResponse);
            if (c802800VUlFrom2 != null) {
                return c802800VUlFrom2;
            }
        }
        if (ssResponse.raw() != null && ssResponse.raw().getBody() != null) {
            Header firstHeader = ssResponse.raw().getFirstHeader("Transfer-Encoding");
            if (firstHeader != null && "chunked".equalsIgnoreCase(firstHeader.getValue())) {
                return null;
            }
            try {
                System.currentTimeMillis();
                c802800VUlFrom = from(C1281160jKp.LIZ(ssResponse.raw()));
                return c802800VUlFrom;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.ssr.res10", "f", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return c802800VUlFrom;
    }

    public static C802800VUl from(String str, BaseResponse baseResponse, SsResponse ssResponse) {
        long j;
        if (baseResponse == null) {
            return null;
        }
        C802810VUm c802810VUm = new C802810VUm();
        c802810VUm.LIZ = baseResponse.status_code;
        c802810VUm.LIZIZ = baseResponse.status_msg;
        if (SecApiImpl.LIZ().isCaptchaUrl(str)) {
            try {
                return from(C1281160jKp.LIZ(ssResponse.raw()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ssr.res10", "f", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        BaseResponse.ServerTimeExtra serverTimeExtra = baseResponse.extra;
        if (serverTimeExtra != null) {
            j = serverTimeExtra.now;
        } else {
            j = -1;
        }
        return new C802800VUl(c802810VUm, j);
    }
}
