package com.ss.android.ugc.aweme.ad.model;

import X.C1512440pLr;
import android.os.Bundle;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.ss.android.ugc.aweme.ad.ab.LandPageCreativeIdFixAb;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdExtraParamsBundle implements ISchemaModel {
    public C1512440pLr LIZ;
    public StringParam LIZIZ;
    public IntegerParam LIZJ;
    public StringParam LIZLLL;
    public StringParam LJ;
    public StringParam LJFF;
    public StringParam LJI;
    public StringParam LJII;
    public StringParam LJIIIIZZ;
    public StringParam LJIIIZ;
    public StringParam LJIIJ;
    public StringParam LJIIJJI;
    public IntegerParam LJIIL;
    public StringParam LJIILIIL;
    public BooleanParam LJIILJJIL;
    public IntegerParam LJIILL;
    public IntegerParam LJIILLIIL;
    public IntegerParam LJIIZILJ;
    public BooleanParam LJIJ;
    public BooleanParam LJIJI;
    public IntegerParam LJIJJ;
    public BooleanParam LJIJJLI;
    public StringParam LJIL;
    public StringParam LJJ;
    public BooleanParam LJJI;
    public StringParam LJJIFFI;
    public StringParam LJJII;
    public StringParam LJJIII;
    public StringParam LJJIIJ;
    public BooleanParam LJJIIJZLJL;
    public BooleanParam LJJIIZ;
    public StringParam LJJIIZI;
    public BooleanParam LJJIJ;
    public BooleanParam LJJIJIIJI;

    public final StringParam LIZLLL() {
        StringParam stringParam = this.LJIIJ;
        if (stringParam != null) {
            return stringParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("creativeId");
        return null;
    }

    public final StringParam LJII() {
        StringParam stringParam = this.LJJIIZI;
        if (stringParam != null) {
            return stringParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lynxChannelName");
        return null;
    }

    public final BooleanParam LJIIIIZZ() {
        BooleanParam booleanParam = this.LJJIIZ;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("isLynxLandingPage");
        return null;
    }

    public final long LIZ() {
        C1512440pLr c1512440pLr = this.LIZ;
        if (c1512440pLr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adId");
            c1512440pLr = null;
        }
        Long value = c1512440pLr.getValue();
        if (value != null) {
            return value.longValue();
        }
        return 0L;
    }

    public final String LIZIZ() {
        String string;
        C1512440pLr c1512440pLr = this.LIZ;
        if (c1512440pLr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adId");
            c1512440pLr = null;
        }
        Long value = c1512440pLr.getValue();
        if (value == null || (string = value.toString()) == null) {
            return "";
        }
        return string;
    }

    public final String LIZJ() {
        StringParam stringParam = this.LJJIIJ;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("awemeId");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJ() {
        StringParam stringParam = this.LJI;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadAppName");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJFF() {
        StringParam stringParam = this.LIZIZ;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJI() {
        StringParam stringParam = this.LIZLLL;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logExtra");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData schemaData) {
        StringParam stringParam;
        String string;
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        Bundle bundle = schemaData.getBundle();
        long j = 0;
        if (bundle != null) {
            j = bundle.getLong("ad_id");
        }
        this.LIZ = new C1512440pLr(Long.valueOf(j));
        this.LIZIZ = new StringParam(schemaData, "aweme_group_id", null);
        this.LIZJ = new IntegerParam(schemaData, "ad_system_origin", 0);
        this.LIZLLL = new StringParam(schemaData, "bundle_download_app_log_extra", null);
        this.LJ = new StringParam(schemaData, "bundle_download_url", null);
        this.LJFF = new StringParam(schemaData, "aweme_package_name", null);
        this.LJI = new StringParam(schemaData, "bundle_download_app_name", null);
        new StringParam(schemaData, "bundle_download_app_icon", null);
        new StringParam(schemaData, "bundle_download_app_extra", null);
        this.LJII = new StringParam(schemaData, "bundle_open_url", null);
        this.LJIIIIZZ = new StringParam(schemaData, "bundle_web_url", null);
        this.LJIIIZ = new StringParam(schemaData, "bundle_ad_quick_app_url", null);
        if (((Boolean) LandPageCreativeIdFixAb.LIZ.getValue()).booleanValue()) {
            Bundle bundle2 = schemaData.getBundle();
            if (bundle2 != null) {
                string = bundle2.getString("aweme_creative_id");
            } else {
                string = null;
            }
            stringParam = new StringParam(string);
        } else {
            stringParam = new StringParam(schemaData, "aweme_creative_id", null);
        }
        this.LJIIJ = stringParam;
        this.LJIIJJI = new StringParam(schemaData, "ad_type", null);
        Boolean bool = Boolean.FALSE;
        new BooleanParam(schemaData, "bundle_is_from_app_ad", bool);
        this.LJIIL = new IntegerParam(schemaData, "bundle_app_ad_from", 0);
        this.LJIILIIL = new StringParam(schemaData, "bundle_web_title", null);
        this.LJIILJJIL = new BooleanParam(schemaData, "show_report", bool);
        this.LJIILL = new IntegerParam(schemaData, "web_type", 0);
        this.LJIILLIIL = new IntegerParam(schemaData, "bundle_download_mode", 0);
        this.LJIIZILJ = new IntegerParam(schemaData, "bundle_link_mode", 0);
        this.LJIJ = new BooleanParam(schemaData, "bundle_support_multiple_download", bool);
        Boolean bool2 = Boolean.TRUE;
        this.LJIJI = new BooleanParam(schemaData, "bundle_disable_download_dialog", bool2);
        this.LJIJJ = new IntegerParam(schemaData, "bundle_webview_background", null);
        this.LJIJJLI = new BooleanParam(schemaData, "bundle_nav_bar_status_padding", bool);
        this.LJIL = new StringParam(schemaData, "track_url_list", null);
        this.LJJ = new StringParam(schemaData, "second_page_preload_channel_prefix", null);
        this.LJJI = new BooleanParam(schemaData, "bundle_show_lynx_bottom_label", bool);
        this.LJJIFFI = new StringParam(schemaData, "bundle_lynx_bottom_label_template_url", null);
        this.LJJII = new StringParam(schemaData, "bundle_lynx_bottom_label_data", null);
        this.LJJIII = new StringParam(schemaData, "raw_ad_data", null);
        this.LJJIIJ = new StringParam(schemaData, "aweme_id", null);
        this.LJJIIJZLJL = new BooleanParam(schemaData, "disable_geo_prompt", bool);
        new StringParam(schemaData, "aweme_json_extra", null);
        new StringParam(schemaData, "bundle_open_url", null);
        new StringParam(schemaData, "bundle_web_url", null);
        new BooleanParam(schemaData, "bundle_show_download_status_bar", bool2);
        new BooleanParam(schemaData, "bundle_is_from_comment_app_ad", bool);
        new BooleanParam(schemaData, "hide_web_button", bool);
        this.LJJIIZ = new BooleanParam(schemaData, "is_lynx_landing_page", bool);
        this.LJJIIZI = new StringParam(schemaData, "lynx_channel_name", null);
        new BooleanParam(schemaData, "force_downloader", bool);
        new IntegerParam(schemaData, "call_scene", -1);
        new C1512440pLr(schemaData, "adv_id", 0L);
        new C1512440pLr(schemaData, "devide_id", 0L);
        this.LJJIJ = new BooleanParam(schemaData, "use_ordinary_web", bool2);
        this.LJJIJIIJI = new BooleanParam(schemaData, "forbidden_show_open_hint", bool);
    }
}
