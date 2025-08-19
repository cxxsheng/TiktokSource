package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container;

import X.C1527440pk3;
import X.C1535530px6;
import com.bytedance.caijing.sdk.infra.base.api.plugin.event.ICJReporter;
import com.bytedance.caijing.sdk.infra.base.api.plugin.settings.IPluginSettingsService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.util.CJPayChannelBundleParser;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.model.RLChannelBundleModel;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StatusFontMode;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJPayAnnieSchemaInterceptor extends SchemaInterceptor {
    public final String LIZ = "cjpay";

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public final String getName() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public final boolean convert(ISchemaMutableData schemaData) {
        Map<String, String> schemaAppendCommonParams;
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        CJServiceManager cJServiceManager = CJServiceManager.INSTANCE;
        ICJReporter iCJReporter = (ICJReporter) cJServiceManager.getService(ICJReporter.class);
        Boolean boolValueOf = null;
        if (iCJReporter != null) {
            iCJReporter.reportCJBizModuleStart("hybrid", null);
        }
        Boolean value = new BooleanParam(schemaData, "canvas_mode", null).getValue();
        if (value != null) {
            boolean zBooleanValue = value.booleanValue();
            schemaData.addParam("trans_status_bar", new BooleanParam(Boolean.valueOf(zBooleanValue)), false);
            schemaData.addParam("hide_nav_bar", new BooleanParam(Boolean.valueOf(zBooleanValue)), false);
        }
        String value2 = new StringParam(schemaData, "title_text_color", null).getValue();
        if (value2 != null) {
            schemaData.addParam("title_color", new StringParam(value2), false);
        }
        String value3 = new StringParam(schemaData, "title_bar_bg_color", null).getValue();
        if (value3 != null) {
            schemaData.addParam("nav_bar_color", new StringParam(value3), false);
        }
        Boolean value4 = new BooleanParam(schemaData, "hide_status_bar", null).getValue();
        if (value4 != null && value4.booleanValue()) {
            value4.booleanValue();
            schemaData.addParam("should_full_screen", new BooleanParam(Boolean.TRUE), true);
        }
        StatusFontMode value5 = new C1535530px6(schemaData, "status_bar_text_style", StatusFontMode.DEFAULT).getValue();
        if (value5 != null) {
            schemaData.addParam("status_font_mode", new C1535530px6(value5), false);
        }
        String value6 = new StringParam(schemaData, "background_color", null).getValue();
        if (value6 != null) {
            schemaData.addParam("container_bg_color", new StringParam(value6), false);
        }
        Boolean value7 = new BooleanParam(schemaData, "hide_title_bar", null).getValue();
        if (value7 != null) {
            schemaData.addParam("hide_nav_bar", new BooleanParam(Boolean.valueOf(value7.booleanValue())), false);
        }
        String value8 = new StringParam(schemaData, "status_bar_color", null).getValue();
        if (value8 != null) {
            schemaData.addParam("status_bar_bg_color", new StringParam(value8), false);
        }
        String value9 = new StringParam(schemaData, "show_loading", null).getValue();
        if (value9 != null) {
            schemaData.addParam("show_loading", new BooleanParam(Boolean.valueOf(Intrinsics.areEqual(ProfileManager.VERSION, value9))), true);
        }
        String value10 = new StringParam(schemaData, "fullpage", null).getValue();
        if (value10 != null && Intrinsics.areEqual("0", value10)) {
            Boolean bool = Boolean.TRUE;
            schemaData.addParam("hide_status_bar", new BooleanParam(bool), true);
            schemaData.addParam("should_full_screen", new BooleanParam(bool), true);
            schemaData.addParam("hide_nav_bar", new BooleanParam(bool), false);
            schemaData.addParam("container_bg_color", new StringParam("#00000000"), true);
        }
        String value11 = new StringParam(schemaData, "url", null).getValue();
        if (value11 != null) {
            IPluginSettingsService iPluginSettingsService = (IPluginSettingsService) cJServiceManager.getService(IPluginSettingsService.class);
            if (iPluginSettingsService != null && (schemaAppendCommonParams = iPluginSettingsService.getSchemaAppendCommonParams(value11)) != null) {
                for (Map.Entry<String, String> entry : schemaAppendCommonParams.entrySet()) {
                    schemaData.addParam(entry.getKey(), new StringParam(entry.getValue()), false);
                }
            }
            CJPayChannelBundleParser.LIZ.getClass();
            ResourceLoaderConfig resourceLoaderConfigLIZ = CJPayChannelBundleParser.LIZ();
            if (resourceLoaderConfigLIZ != null) {
                C1527440pk3 c1527440pk3 = C1527440pk3.LIZ;
                TaskConfig taskConfig = new TaskConfig("");
                c1527440pk3.getClass();
                RLChannelBundleModel rLChannelBundleModelLIZLLL = C1527440pk3.LIZLLL(value11, resourceLoaderConfigLIZ, "cjpay", true, taskConfig);
                if (rLChannelBundleModelLIZLLL != null) {
                    CJPayChannelBundleParser.ChannelBundleModel channelBundleModel = new CJPayChannelBundleParser.ChannelBundleModel(rLChannelBundleModelLIZLLL.getChannel(), rLChannelBundleModelLIZLLL.getBundlePath(), rLChannelBundleModelLIZLLL.getValid());
                    schemaData.addParam("gecko_channel", new StringParam(channelBundleModel.LIZ), false);
                    schemaData.addParam("gecko_bundle", new StringParam(channelBundleModel.LIZIZ), false);
                }
            }
        }
        Boolean value12 = new BooleanParam(schemaData, "canvas_mode", null).getValue();
        if (value12 != null && value12.booleanValue()) {
            value12.booleanValue();
            schemaData.removeParam("background_color");
            schemaData.removeParam("container_bg_color");
            schemaData.removeParam("status_bar_color");
            schemaData.removeParam("status_bar_bg_color");
        }
        String value13 = new StringParam(schemaData, "loader_name", null).getValue();
        if (value13 == null || !Intrinsics.areEqual(value13, "forest")) {
            IPluginSettingsService iPluginSettingsService2 = (IPluginSettingsService) CJServiceManager.INSTANCE.getService(IPluginSettingsService.class);
            if (iPluginSettingsService2 != null) {
                boolValueOf = Boolean.valueOf(iPluginSettingsService2.enableGeckoCache(true));
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                schemaData.addParam("cj_gecko_cache", new StringParam(ProfileManager.VERSION), true);
            } else if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                schemaData.addParam("cj_gecko_cache", new StringParam("0"), true);
                return true;
            }
        }
        return true;
    }
}
