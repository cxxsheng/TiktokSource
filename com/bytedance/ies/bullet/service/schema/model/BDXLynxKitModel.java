package com.bytedance.ies.bullet.service.schema.model;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UrlParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class BDXLynxKitModel implements ISchemaModel {
    public UrlParam LIZ;
    public StringParam LIZIZ;
    public StringParam LIZJ;
    public BooleanParam LIZLLL;
    public BooleanParam LJ;
    public BooleanParam LJFF;
    public UrlParam LJI;
    public BooleanParam LJII;
    public IntegerParam LJIIIIZZ;
    public BooleanParam LJIIIZ;
    public BooleanParam LJIIJ;
    public BooleanParam LJIIJJI;
    public BooleanParam LJIIL;
    public StringParam LJIILIIL;
    public BooleanParam LJIILJJIL;
    public StringParam LJIILL;
    public IntegerParam LJIILLIIL;
    public IntegerParam LJIIZILJ;
    public IntegerParam LJIJ;
    public IntegerParam LJIJI;
    public IntegerParam LJIJJ;
    public IntegerParam LJIJJLI;
    public StringParam LJIL;
    public BooleanParam LJJ;
    public BooleanParam LJJI;
    public BooleanParam LJJIFFI;
    public UrlParam LJJII;
    public BooleanParam LJJIII;
    public UrlParam LJJIIJ;
    public IntegerParam LJJIIJZLJL;
    public BooleanParam LJJIIZ;
    public BooleanParam LJJIIZI;
    public BooleanParam LJJIJ;
    public StringParam LJJIJIIJI;
    public BooleanParam LJJIJIIJIL = new BooleanParam(Boolean.FALSE);
    public BooleanParam LJJIJIL;

    public final StringParam getChannel() {
        StringParam stringParam = this.LIZJ;
        if (stringParam != null) {
            return stringParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("channel");
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaModel
    public void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        this.LIZ = new UrlParam(schemaData, "a_surl");
        this.LIZIZ = new StringParam(schemaData, "bundle", null);
        Boolean bool = Boolean.TRUE;
        new BooleanParam(schemaData, "cache_script", bool);
        this.LIZJ = new StringParam(schemaData, "channel", null);
        this.LIZLLL = new BooleanParam(schemaData, "close_by_back", bool);
        Boolean bool2 = Boolean.FALSE;
        this.LJ = new BooleanParam(schemaData, "create_view_async", bool2);
        this.LJFF = new BooleanParam(schemaData, "enable_sync_flush", bool2);
        this.LJI = new UrlParam(schemaData, "durl");
        new BooleanParam(schemaData, "decode_script_sync", bool);
        this.LJII = new BooleanParam(schemaData, "disable_auto_expose", bool2);
        new BooleanParam(schemaData, "disable_js_ctx_share", bool2);
        this.LJIIIIZZ = new IntegerParam(schemaData, "dynamic", 0);
        this.LJIIIZ = new BooleanParam(schemaData, "enable_canvas", bool2);
        this.LJIIJ = new BooleanParam(schemaData, "enable_animax", bool2);
        this.LJIIJJI = new BooleanParam(schemaData, "enable_dynamic_v8", bool2);
        this.LJIIL = new BooleanParam(schemaData, "enable_canvas_optimize", bool2);
        new BooleanParam(schemaData, "enable_radon_compatible", bool2);
        this.LJIILIIL = new StringParam(schemaData, "group", "default_lynx_group");
        this.LJIILJJIL = new BooleanParam(schemaData, "use_storage_group", bool2);
        this.LJIILL = new StringParam(schemaData, "initial_data", null);
        this.LJIILLIIL = new IntegerParam(schemaData, "lynx_preset_height", 0);
        this.LJIJJ = new IntegerParam(schemaData, "lynx_init_width", null);
        this.LJIIZILJ = new IntegerParam(schemaData, "lynx_init_height", null);
        this.LJIJ = new IntegerParam(schemaData, "lynx_preset_height_spec", 0);
        this.LJIJI = new IntegerParam(schemaData, "lynx_preset_width", 0);
        this.LJIJJLI = new IntegerParam(schemaData, "lynx_preset_width_spec", 0);
        new UrlParam(schemaData, "post_url");
        this.LJIL = new StringParam(schemaData, "preloadFonts", null);
        new IntegerParam(schemaData, "preset_height", 0);
        new IntegerParam(schemaData, "preset_width", 0);
        this.LJJ = new BooleanParam(schemaData, "preset_safe_point", bool2);
        this.LJJI = new BooleanParam(schemaData, "read_res_info_in_main", bool);
        this.LJJIFFI = new BooleanParam(schemaData, "render_temp_in_main", bool);
        this.LJJII = new UrlParam(schemaData, "res_url");
        this.LJJIII = new BooleanParam(schemaData, "share_group", bool);
        this.LJJIIJ = new UrlParam(schemaData, "surl");
        this.LJJIIJZLJL = new IntegerParam(schemaData, "thread_strategy", 0);
        new BooleanParam(schemaData, "ui_running_mode", bool);
        new BooleanParam(schemaData, "use_gecko_first", bool2);
        this.LJJIJIIJIL = new BooleanParam(schemaData, "enable_code_cache", bool2);
        this.LJJIIZ = new BooleanParam(schemaData, "enable_pending_js_task", bool2);
        new BooleanParam(schemaData, "use_piper_data", bool2);
        this.LJJIIZI = new BooleanParam(schemaData, "enable_vsync_aligned_message_loop", bool2);
        this.LJJIJ = new BooleanParam(schemaData, "air_strict_mode", bool2);
        this.LJJIJIIJI = new StringParam(schemaData, "predefine", "");
        this.LJJIJIL = new BooleanParam(schemaData, "enable_lynx_generic_fetcher", bool2);
    }
}
