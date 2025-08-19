package com.ss.android.ugc.aweme.deeplink.route;

import X.C1824680xTT;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.deeplink.IntentWriteProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class VoipCallDeeplinkRoute extends BaseDeeplinkRouter {
    public static final C1824680xTT Companion = new Object() { // from class: X.0xTT
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsKt.mapOf(TuplesKt.to("voip", "com.bytedance.android.xr.fusion.XrAvCallActivity"), TuplesKt.to("main", "com.ss.android.ugc.aweme.splash.SplashActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "VoipCallDeeplinkRoute";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        try {
            return new DeeplinkHandlerV2() { // from class: X.0xTR
                public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("cancel", "timeout", "otherdevice");

                @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
                public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(params, "params");
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
                public final String selectTag(Context context, Map<String, ? extends Object> params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (CollectionsKt___CollectionsKt.contains(LIZ, params.get("action_type"))) {
                        return "main";
                    }
                    return "voip";
                }

                @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
                public final Bundle buildExtra(Context context, Map<String, ? extends Object> params, String tag, IntentWriteProxy intentWriteProxy) {
                    long jLongValue;
                    int iIntValue;
                    long jLongValue2;
                    long jLongValue3;
                    int iIntValue2;
                    long jLongValue4;
                    boolean z;
                    boolean z2;
                    Long longOrNull;
                    Integer intOrNull;
                    Long longOrNull2;
                    Long longOrNull3;
                    Integer intOrNull2;
                    Long longOrNull4;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(intentWriteProxy, "intentWriteProxy");
                    Bundle bundle = new Bundle();
                    String strLIZ = DeeplinkUtilsKt.LIZ(params, "action_type");
                    String str = "";
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    String strLIZ2 = DeeplinkUtilsKt.LIZ(params, "room_id");
                    if (strLIZ2 != null && (longOrNull4 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ2)) != null) {
                        jLongValue = longOrNull4.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    String strLIZ3 = DeeplinkUtilsKt.LIZ(params, "is_voip_push");
                    if (strLIZ3 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(strLIZ3)) != null) {
                        iIntValue = intOrNull2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    String strLIZ4 = DeeplinkUtilsKt.LIZ(params, "to_user_id");
                    if (strLIZ4 != null && (longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ4)) != null) {
                        jLongValue2 = longOrNull3.longValue();
                    } else {
                        jLongValue2 = -1;
                    }
                    String strLIZ5 = DeeplinkUtilsKt.LIZ(params, "from_user_id");
                    if (strLIZ5 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ5)) != null) {
                        jLongValue3 = longOrNull2.longValue();
                    } else {
                        jLongValue3 = -1;
                    }
                    String strLIZ6 = DeeplinkUtilsKt.LIZ(params, "voip_type");
                    if (strLIZ6 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLIZ6)) != null) {
                        iIntValue2 = intOrNull.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    String strLIZ7 = DeeplinkUtilsKt.LIZ(params, "template_id");
                    if (strLIZ7 == null) {
                        strLIZ7 = "";
                    }
                    String strLIZ8 = DeeplinkUtilsKt.LIZ(params, "rule_id");
                    if (strLIZ8 == null) {
                        strLIZ8 = "";
                    }
                    String strLIZ9 = DeeplinkUtilsKt.LIZ(params, "group_id");
                    if (strLIZ9 == null) {
                        strLIZ9 = "";
                    }
                    String strLIZ10 = DeeplinkUtilsKt.LIZ(params, "create_time");
                    if (strLIZ10 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ10)) != null) {
                        jLongValue4 = longOrNull.longValue();
                    } else {
                        jLongValue4 = -1;
                    }
                    String strLIZ11 = DeeplinkUtilsKt.LIZ(params, "trace_id");
                    if (strLIZ11 == null) {
                        strLIZ11 = "";
                    }
                    String strLIZ12 = DeeplinkUtilsKt.LIZ(params, "trace_path");
                    if (strLIZ12 != null) {
                        str = strLIZ12;
                    }
                    if (Intrinsics.areEqual(tag, "main")) {
                        Intent intent = intentWriteProxy.LIZ;
                        if (intent != null) {
                            intent.setFlags(335544320);
                        }
                        DeeplinkUtilsKt.put(bundle, "key_is_start_main_activity", Boolean.TRUE);
                    } else if (Intrinsics.areEqual(tag, "voip")) {
                        if (iIntValue2 == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        boolean zAreEqual = Intrinsics.areEqual(strLIZ, "accept");
                        boolean zAreEqual2 = Intrinsics.areEqual(strLIZ, "refused");
                        if (!z) {
                            StringBuilder sb = new StringBuilder("0:1:");
                            if (jLongValue2 < jLongValue3) {
                                sb.append(jLongValue2);
                                sb.append(Constants.COLON_SEPARATOR);
                                sb.append(jLongValue3);
                            } else {
                                sb.append(jLongValue3);
                                sb.append(Constants.COLON_SEPARATOR);
                                sb.append(jLongValue2);
                            }
                            String string = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            DeeplinkUtilsKt.put(bundle, "con_id", string);
                        }
                        if (!zAreEqual && jLongValue4 != -1) {
                            DeeplinkUtilsKt.put(bundle, "click_push_duration", Long.valueOf(System.currentTimeMillis() - jLongValue4));
                        }
                        DeeplinkUtilsKt.put(bundle, "is_group_chat", Boolean.valueOf(z));
                        DeeplinkUtilsKt.put(bundle, "call_id", Long.valueOf(jLongValue));
                        DeeplinkUtilsKt.put(bundle, "av_call_is_auto_accept", Boolean.valueOf(zAreEqual));
                        DeeplinkUtilsKt.put(bundle, "av_call_is_auto_refused", Boolean.valueOf(zAreEqual2));
                        DeeplinkUtilsKt.put(bundle, "av_call_action_type", strLIZ);
                        DeeplinkUtilsKt.put(bundle, "push", Boolean.TRUE);
                        if (iIntValue == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        DeeplinkUtilsKt.put(bundle, "is_voip_push", Boolean.valueOf(z2));
                        DeeplinkUtilsKt.put(bundle, "template_id", strLIZ7);
                        DeeplinkUtilsKt.put(bundle, "av_call_rule_id", strLIZ8);
                        DeeplinkUtilsKt.put(bundle, "group_id", strLIZ9);
                        DeeplinkUtilsKt.put(bundle, "create_time", Long.valueOf(jLongValue4));
                        DeeplinkUtilsKt.put(bundle, "trace_id", strLIZ11);
                        DeeplinkUtilsKt.put(bundle, "trace_path", str);
                        return bundle;
                    }
                    return bundle;
                }
            };
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.voi10", "ghan", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        if (uri == null) {
            return super.parseParamsFromUri(uri);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        safelyPutValue(linkedHashMap, "is_voip_push", uri.getQueryParameter("is_voip_push"));
        safelyPutValue(linkedHashMap, "room_id", uri.getQueryParameter("room_id"));
        safelyPutValue(linkedHashMap, "from_user_id", uri.getQueryParameter("from_user_id"));
        safelyPutValue(linkedHashMap, "to_user_id", uri.getQueryParameter("to_user_id"));
        safelyPutValue(linkedHashMap, "voip_type", uri.getQueryParameter("voip_type"));
        safelyPutValue(linkedHashMap, "action_type", uri.getQueryParameter("action_type"));
        safelyPutValue(linkedHashMap, "template_id", uri.getQueryParameter("template_id"));
        safelyPutValue(linkedHashMap, "rule_id", uri.getQueryParameter("rule_id"));
        safelyPutValue(linkedHashMap, "group_id", uri.getQueryParameter("group_id"));
        safelyPutValue(linkedHashMap, "trace_id", uri.getQueryParameter("trace_id"));
        safelyPutValue(linkedHashMap, "trace_path", uri.getQueryParameter("trace_path"));
        safelyPutValue(linkedHashMap, "create_time", uri.getQueryParameter("create_time"));
        return linkedHashMap;
    }
}
