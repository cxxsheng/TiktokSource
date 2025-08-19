package com.ss.android.ugc.aweme.bullet.impl;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.bullet.secure.HybridSecureUtil;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.OutAnimation;
import com.bytedance.ies.bullet.service.sdk.param.OutAnimationParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.ss.android.common.applog.AppLog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class BulletWebSchemaInterceptor extends SchemaInterceptor {
    public static final Companion Companion = new Companion();
    public final String name = "BulletWeb";

    public static final class Companion {
    }

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public String getName() {
        return this.name;
    }

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public boolean convert(ISchemaMutableData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        if (schemaData.isWeb()) {
            Boolean value = new BooleanParam(schemaData, "bundle_auto_play_audio", null).getValue();
            if (value != null) {
                schemaData.addParam("auto_play_bgm", new BooleanParam(Boolean.valueOf(value.booleanValue())), false);
            }
            if (new BooleanParam(schemaData, "bundle_enable_app_cache", null).getValue() != null) {
                schemaData.addParam("ignore_cache_policy", new BooleanParam(Boolean.valueOf(!r0.booleanValue())), false);
            }
            Boolean value2 = new BooleanParam(schemaData, "bundle_no_hw_acceleration", null).getValue();
            if (value2 != null) {
                schemaData.addParam("no_hw", new BooleanParam(Boolean.valueOf(value2.booleanValue())), false);
            }
            String value3 = new StringParam(schemaData, "bundle_web_title", null).getValue();
            if (value3 != null) {
                schemaData.addParam(MiPushMessage.KEY_TITLE, new StringParam(value3), false);
            }
            String value4 = new StringParam(schemaData, "bundle_webview_background", null).getValue();
            if (value4 != null) {
                schemaData.addParam("container_bg_color", new StringParam(value4), false);
            }
            Boolean value5 = new BooleanParam(schemaData, "add_common", null).getValue();
            if (value5 != null) {
                schemaData.addParam("append_common_params", new BooleanParam(Boolean.valueOf(value5.booleanValue())), false);
            }
            Boolean value6 = new BooleanParam(schemaData, "forbidden_anim", null).getValue();
            if (value6 != null && value6.booleanValue()) {
                value6.booleanValue();
                schemaData.addParam("need_out_animation", new OutAnimationParam(OutAnimation.NONE), false);
            }
            Boolean value7 = new BooleanParam(schemaData, "hide_bar", null).getValue();
            if (value7 != null) {
                schemaData.addParam("hide_nav_bar", new BooleanParam(Boolean.valueOf(value7.booleanValue())), false);
            }
            if (new BooleanParam(schemaData, "hide_more", null).getValue() != null) {
                schemaData.addParam("show_more_button", new BooleanParam(Boolean.valueOf(!r0.booleanValue())), false);
            }
            Boolean value8 = new BooleanParam(schemaData, "need_bottom_out", null).getValue();
            if (value8 != null && value8.booleanValue()) {
                value8.booleanValue();
                schemaData.addParam("need_out_animation", new OutAnimationParam(OutAnimation.BOTTOM), false);
            }
            Boolean value9 = new BooleanParam(schemaData, "show_closeall_and_back", null).getValue();
            if (value9 != null) {
                boolean zBooleanValue = value9.booleanValue();
                schemaData.addParam("show_closeall", new BooleanParam(Boolean.valueOf(zBooleanValue)), false);
                schemaData.addParam("hide_back", new BooleanParam(Boolean.valueOf(!zBooleanValue)), false);
            }
            Boolean value10 = new BooleanParam(schemaData, "show_load_dialog", null).getValue();
            if (value10 != null) {
                schemaData.addParam("show_loading", new BooleanParam(Boolean.valueOf(value10.booleanValue())), false);
            }
            Bundle bundle = schemaData.getBundle();
            if (bundle != null) {
                if (bundle.get("use_webview_title") == null) {
                    bundle.putBoolean("use_webview_title", true);
                }
            } else {
                schemaData.addParam("use_webview_title", new BooleanParam(Boolean.TRUE), false);
            }
            Bundle bundle2 = schemaData.getBundle();
            if (bundle2 != null && bundle2.getBoolean("crossplatform_to_bullet")) {
                if (Intrinsics.areEqual(schemaData.getQueryItems().get("should_full_screen"), "true")) {
                    schemaData.removeParam("should_full_screen");
                }
                if (!Intrinsics.areEqual(new BooleanParam(schemaData, "should_full_screen", null).getValue(), Boolean.TRUE)) {
                    schemaData.removeParam("trans_status_bar");
                }
                String value11 = new StringParam(schemaData, MiPushMessage.KEY_TITLE, null).getValue();
                if (value11 != null) {
                    schemaData.addParam(MiPushMessage.KEY_TITLE, new StringParam(StringsKt__StringsKt.trim((CharSequence) value11).toString()), true);
                }
                String value12 = new StringParam(schemaData, "loading_bgcolor", null).getValue();
                if (value12 != null) {
                    schemaData.addParam("container_bg_color", new StringParam(value12), false);
                }
            }
            if (Intrinsics.areEqual(new BooleanParam(schemaData, "crossplatform_disable_loading_bgcolor", null).getValue(), Boolean.TRUE)) {
                schemaData.removeParam("loading_bgcolor");
            }
            Boolean value13 = new BooleanParam(schemaData, "append_common_params", null).getValue();
            if (value13 != null && value13.booleanValue()) {
                value13.booleanValue();
                StringBuilder sb = new StringBuilder(schemaData.getOriginUrl().toString());
                Lazy lazy = HybridSecureUtil.LIZ;
                if (HybridSecureUtil.LIZ(schemaData.getOriginUrl())) {
                    AppLog.appendCommonParams(sb, false);
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Uri uri = Uri.parse(StringsKt__StringsKt.trim((CharSequence) string).toString());
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                schemaData.LIZIZ(uri);
            }
        }
        String value14 = new StringParam(schemaData, "enter_from", null).getValue();
        if (value14 != null && Intrinsics.areEqual(value14, "deeplink")) {
            schemaData.addParam("sec_link_scene", new StringParam(value14), false);
        }
        return true;
    }
}
