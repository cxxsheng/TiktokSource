package com.ss.android.ugc.aweme.marketing.impl.service.icon;

import O.O;
import X.AbstractC1111790eve;
import X.C1111770evc;
import X.C619720OCh;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.marketing.impl.extension.Extensions;
import com.ss.android.ugc.aweme.marketing.impl.localfrequency.FrequencySP;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class ShoppingIconManager extends AbstractC1111790eve {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(368));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(369));

    public static void LIZIZ(DesktopRequestData desktopRequestData, boolean z, Function3 function3) {
        String strOptString;
        String strOptString2;
        Lazy lazy = Extensions.LIZ;
        JSONObject jSONObject = desktopRequestData.LJI;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("use_local_frequency");
        } else {
            strOptString = null;
        }
        if (Boolean.parseBoolean(strOptString) && z) {
            JSONObject jSONObject2 = desktopRequestData.LJI;
            if (jSONObject2 != null) {
                String tag = jSONObject2.optString("frequency_tag");
                boolean z2 = true;
                if (tag != null && tag.length() != 0) {
                    JSONObject jSONObject3 = desktopRequestData.LJI;
                    if (jSONObject3 != null) {
                        strOptString2 = jSONObject3.optString("frequency_rules");
                    } else {
                        strOptString2 = null;
                    }
                    List<C619720OCh> rules = GsonUtil.toList(strOptString2, C619720OCh[].class);
                    List<C619720OCh> list = C1111770evc.LIZ;
                    Intrinsics.checkNotNull(rules);
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(rules, "rules");
                    Lazy lazy2 = FrequencySP.LIZ;
                    Keva keva = (Keva) FrequencySP.LIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(keva, "<get-sp>(...)");
                    String strC = O.C("widget_show_rules_", tag);
                    try {
                        keva.storeString(strC, GsonUtil.toJson(rules));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mar.im.loc28.fre19", "sasrul1", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.w("CommonKevaUtils", O.C("can storeGsonObject ", List.class.getSimpleName(), ", key=", strC), e);
                    }
                    JSONObject jSONObjectLIZ = FrequencySP.LIZ(tag);
                    for (C619720OCh c619720OCh : rules) {
                        int iLIZ = c619720OCh.LIZ();
                        int iLIZIZ = c619720OCh.LIZIZ();
                        JSONObject jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject(String.valueOf(iLIZ));
                        if (jSONObjectOptJSONObject != null) {
                            List<C619720OCh> list2 = C1111770evc.LIZ;
                            int iCurrentTimeMillis = (int) (((System.currentTimeMillis() - jSONObjectOptJSONObject.optLong("start_time")) / 1000) / 86400);
                            int iOptInt = jSONObjectOptJSONObject.optInt("current_count");
                            if (iCurrentTimeMillis < iLIZ && iOptInt >= iLIZIZ) {
                                z2 = false;
                            }
                        }
                    }
                    if (z2) {
                        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
                        DesktopAppManager.LJIIZILJ(false, desktopRequestData);
                        return;
                    } else {
                        if (function3 == null) {
                            return;
                        }
                        function3.invoke(0, "local frequency block", null);
                        return;
                    }
                }
                return;
            }
            return;
        }
        DesktopAppManager desktopAppManager2 = DesktopAppManager.INSTANCE;
        DesktopAppManager.LJIIZILJ(z, desktopRequestData);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData LIZ(java.lang.String r12, java.lang.String r13, java.lang.String r14, android.os.Bundle r15) throws org.json.JSONException {
        /*
            java.lang.String r5 = "1"
            java.lang.String r4 = "gdes4red"
            java.lang.String r3 = "c.s.a.u.aw.mar.im.se.ic.sho37"
            org.json.JSONObject r11 = new org.json.JSONObject
            r11.<init>()
            java.lang.String r9 = "0"
            r2 = r15
            java.util.Set r0 = r2.keySet()     // Catch: org.json.JSONException -> L88
            java.util.Iterator r8 = r0.iterator()     // Catch: org.json.JSONException -> L88
        L16:
            boolean r0 = r8.hasNext()     // Catch: org.json.JSONException -> L88
            java.lang.String r7 = "java/lang/Throwable"
            if (r0 == 0) goto L40
            java.lang.Object r6 = r8.next()     // Catch: org.json.JSONException -> L88
            java.lang.String r6 = (java.lang.String) r6     // Catch: org.json.JSONException -> L88
            java.lang.Object r1 = r2.get(r6)     // Catch: org.json.JSONException -> L88
            boolean r0 = r1 instanceof java.lang.String     // Catch: org.json.JSONException -> L88
            if (r0 == 0) goto L16
            org.json.JSONObject r0 = r11.put(r6, r1)     // Catch: java.lang.Throwable -> L34
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L34
            goto L16
        L34:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r7, r5)     // Catch: org.json.JSONException -> L88
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)     // Catch: org.json.JSONException -> L88
            kotlin.Result.m1866constructorimpl(r0)     // Catch: org.json.JSONException -> L88
            goto L16
        L40:
            java.lang.String r0 = "need_loading"
            java.lang.String r6 = r11.optString(r0, r9)     // Catch: org.json.JSONException -> L88
            java.lang.String r0 = "optString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: org.json.JSONException -> L88
            java.lang.String r0 = "callback_id"
            r11.putOpt(r0, r13)     // Catch: org.json.JSONException -> L8a
            java.lang.String r8 = "request_btm"
            com.bytedance.android.btm.api.BtmSDK r1 = com.bytedance.android.btm.api.BtmSDK.INSTANCE     // Catch: org.json.JSONException -> L8a
            r0 = 0
            com.bytedance.android.btm.api.model.BtmPageInfo r0 = r1.getBtmPageInfo(r0)     // Catch: org.json.JSONException -> L8a
            if (r0 == 0) goto L61
            java.lang.String r0 = r0.getPageBtm()     // Catch: org.json.JSONException -> L8a
            if (r0 != 0) goto L63
        L61:
            java.lang.String r0 = "null"
        L63:
            r11.putOpt(r8, r0)     // Catch: org.json.JSONException -> L8a
            java.lang.String r1 = "activity_instance_hash"
            android.app.Activity r0 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()     // Catch: java.lang.Throwable -> L7c
            int r0 = r0.hashCode()     // Catch: java.lang.Throwable -> L7c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L7c
            org.json.JSONObject r0 = r11.putOpt(r1, r0)     // Catch: java.lang.Throwable -> L7c
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L7c
            goto L92
        L7c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r7, r5)     // Catch: org.json.JSONException -> L8a
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)     // Catch: org.json.JSONException -> L8a
            kotlin.Result.m1866constructorimpl(r0)     // Catch: org.json.JSONException -> L8a
            goto L92
        L88:
            r1 = move-exception
            goto L8c
        L8a:
            r1 = move-exception
            r9 = r6
        L8c:
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            goto L93
        L92:
            r9 = r6
        L93:
            java.lang.String r0 = "scene_name"
            java.lang.String r5 = r2.getString(r0)
            if (r5 != 0) goto L9d
            java.lang.String r5 = "ecom_desktop_icon"
        L9d:
            java.lang.String r0 = "shopping_app_widget"
            r1 = r14
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r6 = r12
            if (r0 != 0) goto Le7
            java.lang.String r0 = "mix_default"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto Le7
            java.lang.String r0 = "guide_style_type"
            java.lang.String r7 = r2.getString(r0)
            if (r7 != 0) goto Lb9
            java.lang.String r7 = "half_screen"
        Lb9:
            com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r4 = new com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData
            java.lang.String r8 = ""
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Default_"
            r2.append(r0)
            com.bytedance.ies.ugc.statisticlogger.DeviceidManager r0 = com.bytedance.ies.ugc.statisticlogger.DeviceidManager.INSTANCE
            java.lang.String r0 = r0.tryGetDeviceId()
            if (r0 != 0) goto Ld0
            java.lang.String r0 = "empty"
        Ld0:
            r2.append(r0)
            r0 = 95
            r2.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r2.append(r0)
            java.lang.String r10 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            return r4
        Le7:
            java.lang.String r7 = "none_guide"
            goto Lb9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.marketing.impl.service.icon.ShoppingIconManager.LIZ(java.lang.String, java.lang.String, java.lang.String, android.os.Bundle):com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData");
    }
}
