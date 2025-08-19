package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import X.C807910Vfu;
import X.C807920Vfv;
import Y.ACallableS427S0100000_40;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParamKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppLandingPageCallBackInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppLandingPageCallBackRequest;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class MiniAppLandingPageUtil$reportLandingPageCallBack$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ int $enterFrom;
    public final /* synthetic */ String $userId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppLandingPageUtil$reportLandingPageCallBack$1(String str, int i) {
        super(0);
        this.$userId = str;
        this.$enterFrom = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("miniapp_landing_page_deep_relation_lynx_key_");
        sb.append(this.$userId);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("miniapp_landing_page_deep_relation_native_key_");
        sb2.append(this.$userId);
        String strRelease2 = StringBuilderCache.release(sb2);
        C807910Vfu c807910Vfu = C807920Vfv.LIZ;
        if (c807910Vfu.LIZ.contains(strRelease2) || c807910Vfu.LIZ.contains(strRelease)) {
            JSONObject jSONObject = AnchorV3PromotionRequestParamKt.toJSONObject(c807910Vfu.LIZ(strRelease2, ""));
            JSONObject jSONObject2 = AnchorV3PromotionRequestParamKt.toJSONObject(c807910Vfu.LIZ(strRelease, ""));
            ArrayList arrayList = new ArrayList();
            MiniAppLandingPageCallBackRequest miniAppLandingPageCallBackRequest = new MiniAppLandingPageCallBackRequest();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject3 != null) {
                    boolean zOptBoolean = jSONObjectOptJSONObject3.optBoolean("is_showed");
                    boolean zOptBoolean2 = jSONObjectOptJSONObject3.optBoolean("is_clicked");
                    if (jSONObject2.has(next)) {
                        if (zOptBoolean || ((jSONObjectOptJSONObject2 = jSONObject2.optJSONObject(next)) != null && jSONObjectOptJSONObject2.optBoolean("is_showed"))) {
                            zOptBoolean = true;
                        } else {
                            zOptBoolean = false;
                        }
                        if (zOptBoolean2 || ((jSONObjectOptJSONObject = jSONObject2.optJSONObject(next)) != null && jSONObjectOptJSONObject.optBoolean("is_clicked"))) {
                            zOptBoolean2 = true;
                        } else {
                            zOptBoolean2 = false;
                        }
                        jSONObject2.remove(next);
                    }
                    Intrinsics.checkNotNull(next);
                    boolean zOptBoolean3 = jSONObjectOptJSONObject3.optBoolean("undertake");
                    String strOptString = jSONObjectOptJSONObject3.optString(Constants.APP_ID);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String strOptString2 = jSONObjectOptJSONObject3.optString("card_type");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    String strOptString3 = jSONObjectOptJSONObject3.optString("extra_data");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    arrayList.add(new MiniAppLandingPageCallBackInfo(next, zOptBoolean3, strOptString, zOptBoolean, zOptBoolean2, strOptString2, strOptString3));
                }
            }
            Iterator<String> itKeys2 = jSONObject2.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                JSONObject jSONObjectOptJSONObject4 = jSONObject2.optJSONObject(next2);
                if (jSONObjectOptJSONObject4 != null) {
                    Intrinsics.checkNotNull(next2);
                    boolean zOptBoolean4 = jSONObjectOptJSONObject4.optBoolean("undertake");
                    String strOptString4 = jSONObjectOptJSONObject4.optString(Constants.APP_ID);
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    boolean zOptBoolean5 = jSONObjectOptJSONObject4.optBoolean("is_showed");
                    boolean zOptBoolean6 = jSONObjectOptJSONObject4.optBoolean("is_clicked");
                    String strOptString5 = jSONObjectOptJSONObject4.optString("card_type");
                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                    String strOptString6 = jSONObjectOptJSONObject4.optString("extra_data");
                    Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                    arrayList.add(new MiniAppLandingPageCallBackInfo(next2, zOptBoolean4, strOptString4, zOptBoolean5, zOptBoolean6, strOptString5, strOptString6));
                }
            }
            miniAppLandingPageCallBackRequest.setReportList(arrayList);
            JsonObject asJsonObject = GsonProtectorUtils.toJsonTree(GsonProvider.CC.get().getGson(), miniAppLandingPageCallBackRequest).getAsJsonObject();
            long jCurrentTimeMillis = System.currentTimeMillis();
            C807910Vfu c807910Vfu2 = C807920Vfv.LIZ;
            c807910Vfu2.LIZ.erase(strRelease);
            c807910Vfu2.LIZ.erase(strRelease2);
            Task.callInBackground(new ACallableS427S0100000_40(asJsonObject, 20)).continueWith(new b(jCurrentTimeMillis, this.$enterFrom), Task.UI_THREAD_EXECUTOR);
        }
        return Unit.INSTANCE;
    }

    public static final class b<TTaskResult, TContinuationResult> implements Continuation {
        public final /* synthetic */ long a;
        public final /* synthetic */ int b;

        public b(long j, int i) {
            this.a = j;
            this.b = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x002e A[PHI: r6
          0x002e: PHI (r6v1 java.lang.Integer) = (r6v0 java.lang.Integer), (r6v4 java.lang.Integer) binds: [B:14:0x002b, B:8:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // bolts.Continuation
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object then(bolts.Task r11) {
            /*
                r10 = this;
                long r2 = r10.a
                int r4 = r10.b
                java.lang.String r5 = "https://api.amemv.com/aweme/v2/microapp/landing_page/callback/"
                r1 = 0
                if (r11 == 0) goto L2a
                java.lang.Object r0 = r11.getResult()
                com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
                if (r0 == 0) goto L2a
                int r0 = r0.status_code
                java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            L17:
                java.lang.Object r0 = r11.getResult()
                com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
                if (r0 == 0) goto L2e
                java.lang.String r7 = r0.status_msg
            L21:
                java.lang.Exception r8 = r11.getError()
            L25:
                r9 = 2
                X.C20231413zB.LJJII(r2, r4, r5, r6, r7, r8, r9)
                return r1
            L2a:
                r6 = r1
                if (r11 == 0) goto L2e
                goto L17
            L2e:
                r7 = r1
                if (r11 != 0) goto L21
                r8 = r1
                goto L25
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageUtil$reportLandingPageCallBack$1.b.then(bolts.Task):java.lang.Object");
        }
    }
}
