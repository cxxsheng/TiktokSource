package com.ss.android.ugc.aweme.bullet.impl;

import X.C1302330jsy;
import X.C1534510pvS;
import android.net.Uri;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class DefaultAnnieXMonitorListener extends C1534510pvS {
    public static final Companion Companion = new Companion();
    public Map<String, ? extends Object> commonParams;
    public final Lazy deviceParams$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(140));

    public static final class Companion {
    }

    private final Map<String, Object> getDeviceParams() {
        return (Map) this.deviceParams$delegate.getValue();
    }

    private final JSONObject getCommonParams(IContainer iContainer) throws JSONException {
        boolean z;
        Map<String, ? extends Object> map;
        ISchemaData schemaData;
        String value;
        String value2;
        String value3;
        String strSubstringBefore$default;
        String value4;
        boolean zBooleanValue;
        Map<String, ? extends Object> map2 = this.commonParams;
        String str = "";
        if (map2 == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(getDeviceParams());
            ISchemaData schemaData2 = iContainer.getSchemaData();
            if (schemaData2 != null) {
                value = new StringParam(schemaData2, "web_domain_party", null).getValue();
                if (value == null) {
                    value = ProfileManager.VERSION;
                }
                String value5 = new StringParam(schemaData2, "url", null).getValue();
                if (value5 == null) {
                    strSubstringBefore$default = "";
                } else {
                    strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(value5, '?', (String) null, 2, (Object) null);
                }
                Boolean value6 = new BooleanParam(schemaData2, "enable_third_party_web_ui", null).getValue();
                if (value6 != null) {
                    zBooleanValue = value6.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                value4 = new StringParam(schemaData2, "entrance_form", null).getValue();
                if (value4 == null) {
                    value4 = "";
                }
                value2 = new StringParam(schemaData2, "enter_from_merge", null).getValue();
                if (value2 == null) {
                    value2 = "";
                }
                value3 = new StringParam(schemaData2, "enter_position", null).getValue();
                if (value3 == null) {
                    value3 = "";
                }
            } else {
                value = ProfileManager.VERSION;
                value2 = "";
                value3 = "";
                strSubstringBefore$default = "";
                value4 = "";
                zBooleanValue = false;
            }
            linkedHashMap.put("page_type", value);
            linkedHashMap.put("homepage_url", strSubstringBefore$default);
            linkedHashMap.put("container_id", iContainer.getContainerId());
            linkedHashMap.put("is_difference", Boolean.valueOf(zBooleanValue));
            Pair pair = TuplesKt.to("enter_from_merge", value2);
            z = true;
            linkedHashMap.put(MiPushMessage.KEY_EXTRA, MapsKt__MapsKt.mapOf(TuplesKt.to("entrance_form", value4), pair, TuplesKt.to("enter_position", value3)));
            this.commonParams = linkedHashMap;
            map = linkedHashMap;
        } else {
            z = true;
            map = map2;
        }
        JSONObject jSONObject = new JSONObject(map);
        try {
            String currentUrl = iContainer.getCurrentUrl();
            if (currentUrl.length() != 0) {
                z = false;
            }
            if (z && ((schemaData = iContainer.getSchemaData()) == null || (currentUrl = new StringParam(schemaData, "url", null).getValue()) == null)) {
                currentUrl = "about://blank";
            }
            jSONObject.put("url", currentUrl);
            String host = Uri.parse(currentUrl).getHost();
            if (host != null) {
                str = host;
            }
            jSONObject.put("domain_source", str);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.im.def23", "gcomp", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.C1534510pvS
    public void onEvent(IContainer container, Map<String, String> event, Map<String, String> map) throws JSONException, NumberFormatException {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        long j;
        String str8;
        long j2;
        String str9;
        JSONArray jSONArray;
        String str10;
        String str11;
        JSONArray jSONArray2;
        String str12;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject commonParams = getCommonParams(container);
        try {
            String str13 = event.get("event_type");
            if (str13 != null) {
                String str14 = "unknown_result";
                switch (str13.hashCode()) {
                    case -1282029055:
                        if (str13.equals("event_type_container") && (str6 = event.get("container_event")) != null) {
                            switch (str6.hashCode()) {
                                case -1863863368:
                                    if (str6.equals("container_event_navigate_success")) {
                                        if (map == null || (str12 = map.get("title_bar")) == null) {
                                            jSONArray2 = new JSONArray();
                                        } else {
                                            jSONArray2 = new JSONArray(str12);
                                        }
                                        commonParams.put("include_btn_type", jSONArray2);
                                        C1302330jsy.LIZ.onEvent("h5_page_load_finish", commonParams);
                                        break;
                                    }
                                    break;
                                case -1006631031:
                                    if (str6.equals("container_event_navigate_fail")) {
                                        if (map == null || (str11 = map.get("title_bar")) == null) {
                                            jSONArray = new JSONArray();
                                        } else {
                                            jSONArray = new JSONArray(str11);
                                        }
                                        commonParams.put("include_btn_type", jSONArray);
                                        if (map == null || (str10 = map.get("load_fail_reason")) == null) {
                                            str10 = "empty_reason";
                                        }
                                        commonParams.put("fail_reason", str10);
                                        C1302330jsy.LIZ.onEvent("h5_page_load_failed", commonParams);
                                        break;
                                    }
                                    break;
                                case -504551401:
                                    if (str6.equals("container_event_destroy")) {
                                        long j3 = 0;
                                        if (map == null || (str7 = map.get("enter_background_count")) == null) {
                                            j = 0;
                                        } else {
                                            j = Long.parseLong(str7);
                                        }
                                        commonParams.put("enter_background_count", j);
                                        if (map == null || (str8 = map.get("last_foreground_duration")) == null) {
                                            j2 = 0;
                                        } else {
                                            j2 = Long.parseLong(str8);
                                        }
                                        commonParams.put("last_foreground_duration", j2);
                                        if (map != null && (str9 = map.get("total_duration")) != null) {
                                            j3 = Long.parseLong(str9);
                                        }
                                        commonParams.put("duration", j3);
                                        C1302330jsy.LIZ.onEvent("h5_container_close", commonParams);
                                        break;
                                    }
                                    break;
                                case 1629233471:
                                    if (str6.equals("container_event_create")) {
                                        C1302330jsy.LIZ.onEvent("h5_container_open", commonParams);
                                        break;
                                    }
                                    break;
                            }
                        }
                        break;
                    case -468336364:
                        if (str13.equals("event_type_ui")) {
                            String str15 = event.get("event_source");
                            if (Intrinsics.areEqual(str15, "event_source_press_text_panel")) {
                                C1302330jsy.LIZ.onEvent("h5_press_panel_show", commonParams);
                                break;
                            } else if (Intrinsics.areEqual(str15, "event_source_press_picture_panel")) {
                                C1302330jsy.LIZ.onEvent("h5_press_picture_panel_show", commonParams);
                                break;
                            }
                        }
                        break;
                    case 1833319069:
                        if (str13.equals("event_type_result") && Intrinsics.areEqual(event.get("event_source"), "event_source_press_text_panel")) {
                            String str16 = event.get("action_result");
                            if (str16 != null) {
                                str14 = str16;
                            }
                            commonParams.put("result", str14);
                            C1302330jsy.LIZ.onEvent("h5_press_text_panel_copy_result", commonParams);
                            break;
                        }
                        break;
                    case 2123694856:
                        if (str13.equals("event_type_click") && (str = event.get("event_source")) != null) {
                            String str17 = "unknown_button";
                            switch (str.hashCode()) {
                                case -493522195:
                                    if (str.equals("event_source_press_text_panel")) {
                                        String str18 = event.get("button_name");
                                        if (str18 != null) {
                                            str17 = str18;
                                        }
                                        commonParams.put("click_type", str17);
                                        C1302330jsy.LIZ.onEvent("h5_press_text_panel_click", commonParams);
                                        break;
                                    }
                                    break;
                                case 730339653:
                                    if (str.equals("event_source_share_panel")) {
                                        String str19 = event.get("button_name");
                                        if (str19 != null) {
                                            str17 = str19;
                                        }
                                        commonParams.put("click_type", str17);
                                        String str20 = event.get("action_result");
                                        if (str20 != null) {
                                            str14 = str20;
                                        }
                                        commonParams.put("result", str14);
                                        C1302330jsy.LIZ.onEvent("h5_more_tool_result", commonParams);
                                        break;
                                    }
                                    break;
                                case 1069372813:
                                    if (str.equals("event_source_title_bar")) {
                                        String str21 = event.get("button_name");
                                        if (str21 != null) {
                                            str17 = str21;
                                        }
                                        commonParams.put("click_type", str17);
                                        C1302330jsy.LIZ.onEvent("h5_top_bar_click", commonParams);
                                        break;
                                    }
                                    break;
                                case 1136437032:
                                    if (str.equals("event_source_press_picture_panel")) {
                                        String str22 = event.get("button_name");
                                        if (str22 != null) {
                                            str17 = str22;
                                        }
                                        commonParams.put("click_type", str17);
                                        C1302330jsy.LIZ.onEvent("h5_press_picture_panel_click", commonParams);
                                        break;
                                    }
                                    break;
                                case 1493524228:
                                    if (str.equals("event_source_seclink_report_btn")) {
                                        commonParams.put("sec_event", "seclink_report");
                                        String str23 = "";
                                        if (map == null || (str2 = map.get("argus_container_trace_id")) == null) {
                                            str2 = "";
                                        }
                                        commonParams.put("container_trace_id", str2);
                                        if (map == null || (str3 = map.get("argus_view_trace_id")) == null) {
                                            str3 = "";
                                        }
                                        commonParams.put("view_trace_id", str3);
                                        if (map == null || (str4 = map.get("argus_seclink_scene")) == null) {
                                            str4 = "";
                                        }
                                        commonParams.put("sec_link_scene", str4);
                                        if (map != null && (str5 = map.get("argus_report_url")) != null) {
                                            str23 = str5;
                                        }
                                        commonParams.put("report_url", str23);
                                        C1302330jsy.LIZ.onEvent("argus_verify", commonParams);
                                        break;
                                    }
                                    break;
                            }
                        }
                        break;
                    case 2135876035:
                        if (str13.equals("event_type_press")) {
                            String str24 = event.get("event_source");
                            if (!Intrinsics.areEqual(str24, "event_source_press_text_panel")) {
                                if (Intrinsics.areEqual(str24, "event_source_press_picture_panel")) {
                                    commonParams.put("type", "picture");
                                }
                            } else {
                                commonParams.put("type", "text");
                            }
                            C1302330jsy.LIZ.onEvent("h5_press_action", commonParams);
                            break;
                        }
                        break;
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.im.def23", "oe", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
