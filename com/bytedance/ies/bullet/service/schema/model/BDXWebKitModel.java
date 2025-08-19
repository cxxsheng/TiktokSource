package com.bytedance.ies.bullet.service.schema.model;

import X.C1512050pLE;
import X.C1525740phJ;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class BDXWebKitModel extends C1525740phJ {
    public BooleanParam LIZ;
    public BooleanParam LIZIZ;
    public BooleanParam LIZJ;
    public BooleanParam LIZLLL;
    public BooleanParam LJ;
    public BooleanParam LJFF;
    public BooleanParam LJI;
    public BooleanParam LJII;
    public BooleanParam LJIIIIZZ;
    public BooleanParam LJIIIZ;
    public BooleanParam LJIIJ;
    public BooleanParam LJIIJJI;
    public StringParam LJIIL;
    public BooleanParam LJIILIIL;
    public BooleanParam LJIILJJIL;
    public BooleanParam LJIILL;
    public BooleanParam LJIILLIIL;
    public StringParam LJIIZILJ;
    public C1512050pLE LJIJ;
    public BooleanParam LJIJI;
    public BooleanParam LJIJJ;
    public IntegerParam LJIJJLI;
    public BooleanParam LJIL;

    public final BooleanParam getAdBlock() {
        BooleanParam booleanParam = this.LIZ;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adBlock");
        return null;
    }

    public final BooleanParam getAutoPlayBgm() {
        BooleanParam booleanParam = this.LIZIZ;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("autoPlayBgm");
        return null;
    }

    public final BooleanParam getDisableAllLocations() {
        BooleanParam booleanParam = this.LIZJ;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("disableAllLocations");
        return null;
    }

    public final BooleanParam getDisableHardwareAccelerate() {
        BooleanParam booleanParam = this.LIZLLL;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("disableHardwareAccelerate");
        return null;
    }

    public final BooleanParam getDisableSaveImage() {
        BooleanParam booleanParam = this.LJ;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("disableSaveImage");
        return null;
    }

    public final BooleanParam getEnableVideoLandscape() {
        BooleanParam booleanParam = this.LJFF;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("enableVideoLandscape");
        return null;
    }

    public final BooleanParam getEnableWebviewSelectSearch() {
        BooleanParam booleanParam = this.LJI;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("enableWebviewSelectSearch");
        return null;
    }

    public final BooleanParam getHideSystemVideoPoster() {
        BooleanParam booleanParam = this.LJIIIIZZ;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hideSystemVideoPoster");
        return null;
    }

    public final BooleanParam getIgnoreCachePolicy() {
        BooleanParam booleanParam = this.LJIIIZ;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ignoreCachePolicy");
        return null;
    }

    public final BooleanParam getInterceptRequest() {
        BooleanParam booleanParam = this.LJIIJ;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("interceptRequest");
        return null;
    }

    public final BooleanParam getNeedContainerId() {
        BooleanParam booleanParam = this.LJIIJJI;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("needContainerId");
        return null;
    }

    public final StringParam getSecureLinkScene() {
        StringParam stringParam = this.LJIIL;
        if (stringParam != null) {
            return stringParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secureLinkScene");
        return null;
    }

    public final BooleanParam getStatusBar() {
        BooleanParam booleanParam = this.LJIILIIL;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("statusBar");
        return null;
    }

    public final BooleanParam getUseWebviewTitle() {
        BooleanParam booleanParam = this.LJIILJJIL;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("useWebviewTitle");
        return null;
    }

    @Override // X.C1525740phJ, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        super.initWithData(schemaData);
        Boolean bool = Boolean.FALSE;
        this.LIZ = new BooleanParam(schemaData, "ad_block", bool);
        this.LIZIZ = new BooleanParam(schemaData, "auto_play_bgm", bool);
        this.LIZJ = new BooleanParam(schemaData, "disable_all_locations", bool);
        this.LIZLLL = new BooleanParam(schemaData, "no_hw", bool);
        this.LJ = new BooleanParam(schemaData, "disable_save_image", bool);
        this.LJFF = new BooleanParam(schemaData, "enable_video_landscape", bool);
        this.LJI = new BooleanParam(schemaData, "enable_webview_select_search", bool);
        this.LJII = new BooleanParam(schemaData, "disable_webview_select_menus", bool);
        this.LJIIIIZZ = new BooleanParam(schemaData, "hide_system_video_poster", bool);
        this.LJIIIZ = new BooleanParam(schemaData, "ignore_cache_policy", bool);
        this.LJIIJ = new BooleanParam(schemaData, "intercept_request", bool);
        this.LJIIJJI = new BooleanParam(schemaData, "_need_container_id", bool);
        this.LJIIL = new StringParam(schemaData, "sec_link_scene", null);
        this.LJIILIIL = new BooleanParam(schemaData, "__status_bar", bool);
        Boolean bool2 = Boolean.TRUE;
        this.LJIILJJIL = new BooleanParam(schemaData, "use_webview_title", bool2);
        this.LJIILL = new BooleanParam(schemaData, "bundle_enable_app_cache", bool);
        this.LJIILLIIL = new BooleanParam(schemaData, "bundle_load_no_cache", bool);
        new StringParam(schemaData, "head_str", null);
        this.LJIIZILJ = new StringParam(schemaData, "web_bg_color", null);
        this.LJIJ = new C1512050pLE(schemaData, "append_global_props", null);
        this.LJIJI = new BooleanParam(schemaData, "append_common_params", bool);
        this.LJIJJ = new BooleanParam(schemaData, "compact_mode", bool2);
        this.LJIJJLI = new IntegerParam(schemaData, "web_over_scroll_mode", 0);
        this.LJIL = new BooleanParam(schemaData, "skip_intercept", bool);
    }
}
