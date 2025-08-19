package com.bytedance.ies.bullet.service.schema.model;

import X.C1512440pLr;
import X.C1527030pjO;
import X.C1533380ptd;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.DoubleParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.Param;
import com.bytedance.ies.bullet.service.sdk.param.PercentParam;
import com.bytedance.ies.bullet.service.sdk.param.SecStrategy;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class BDXContainerModel extends C1533380ptd {
    public UIColorParam LJII;
    public BooleanParam LJIIIIZZ;
    public BooleanParam LJIIIZ;
    public BooleanParam LJIIJ;
    public BooleanParam LJIIJJI;
    public C1527030pjO LJIIL;
    public UIColorParam LJIILIIL;
    public BooleanParam LJIILJJIL;
    public BooleanParam LJIILL;
    public C1527030pjO LJIILLIIL;
    public UIColorParam LJIIZILJ;
    public BooleanParam LJIJ;
    public StringParam LJIJI;
    public StringParam LJIJJ;
    public BooleanParam LJIJJLI;
    public StringParam LJIL;
    public BooleanParam LJJ;
    public StringParam LJJI;
    public IntegerParam LJJIFFI;
    public BooleanParam LJJII;
    public BooleanParam LJJIII;
    public BooleanParam LJJIIJ;
    public BooleanParam LJJIIJZLJL;
    public BooleanParam LJJIIZ;
    public BooleanParam LJJIIZI;
    public BooleanParam LJJIJ;

    public final UIColorParam LIZJ() {
        UIColorParam uIColorParam = this.LJII;
        if (uIColorParam != null) {
            return uIColorParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bgColor");
        return null;
    }

    public final BooleanParam LIZLLL() {
        BooleanParam booleanParam = this.LJIIIIZZ;
        if (booleanParam != null) {
            return booleanParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("blockBackPress");
        return null;
    }

    @Override // X.C1533380ptd, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(final ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        super.initWithData(schemaData);
        this.LJII = new UIColorParam(schemaData, "bg_color", null);
        Boolean bool = Boolean.FALSE;
        this.LJIIIIZZ = new BooleanParam(schemaData, "block_back_press", bool);
        new UIColorParam(schemaData, "container_bgcolor", null);
        this.LJIIIZ = new BooleanParam(schemaData, "enable_font_scale", bool);
        Boolean bool2 = Boolean.TRUE;
        this.LJIIJ = new BooleanParam(schemaData, "enable_trigger_showhide", bool2);
        new BooleanParam(schemaData, "enable_xschema_interceptor", bool);
        this.LJIIJJI = new BooleanParam(schemaData, "enable_view_zoom", bool);
        this.LJIIL = new C1527030pjO(schemaData, "font_scale", Float.valueOf(0.0f));
        new BooleanParam(schemaData, "force_h5", bool);
        new C1512440pLr(schemaData, "load_url_delay_time", 0L);
        this.LJIILIIL = new UIColorParam(schemaData, "loading_bgcolor", null);
        new IntegerParam(schemaData, "sandbox", 0);
        final SecStrategy secStrategy = SecStrategy.NORMAL;
        new Param<SecStrategy>(schemaData, secStrategy) { // from class: X.0pte
            @Override // com.bytedance.ies.bullet.service.schema.IParam
            public final String valueToString() {
                SecStrategy value = getValue();
                if (value != null) {
                    return value.getValue();
                }
                return null;
            }

            @Override // com.bytedance.ies.bullet.service.sdk.param.Param
            public final /* bridge */ /* synthetic */ SecStrategy stringToValue(String str) {
                return LIZ(str);
            }

            public static SecStrategy LIZ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                for (SecStrategy secStrategy2 : SecStrategy.values()) {
                    if (Intrinsics.areEqual(string, secStrategy2.getValue())) {
                        return secStrategy2;
                    }
                }
                return null;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.ies.bullet.service.sdk.param.SecStrategy, java.lang.Object] */
            @Override // com.bytedance.ies.bullet.service.sdk.param.Param
            public final SecStrategy objectToValue(Object value) {
                Integer num;
                SecStrategy secStrategyLIZ;
                Intrinsics.checkNotNullParameter(value, "value");
                if (!(value instanceof Integer) || (num = (Integer) value) == null || (secStrategyLIZ = LIZ(String.valueOf(num.intValue()))) == null) {
                    return super.objectToValue(value);
                }
                return secStrategyLIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
                Intrinsics.checkNotNullParameter(schemaData, "data");
                initWithData(schemaData, "sec_strategy", secStrategy);
            }
        };
        this.LJIILJJIL = new BooleanParam(schemaData, "show_error", bool2);
        this.LJIILL = new BooleanParam(schemaData, "show_loading", bool2);
        new BooleanParam(schemaData, "support_exchange_theme", bool);
        new BooleanParam(schemaData, "use_xbridge3", bool);
        this.LJIILLIIL = new C1527030pjO(schemaData, "view_zoom", null);
        this.LJIIZILJ = new UIColorParam(schemaData, "web_bg_color", null);
        new DoubleParam(schemaData, "pad_ratio", null);
        this.LJIJI = new StringParam(schemaData, "loader_name", "default");
        this.LJIJJ = new StringParam(schemaData, "enable_preload", "disable");
        this.LJIL = new StringParam(schemaData, "forest_download_engine", "ttnet");
        this.LJIJJLI = new BooleanParam(schemaData, "delay_preload", bool);
        this.LJJ = new BooleanParam(schemaData, "_close_after_open_success", bool);
        this.LJJI = new StringParam(schemaData, "_open_container_id", "");
        this.LJJIFFI = new IntegerParam(schemaData, "android_soft_input_mode", -1);
        this.LJJII = new BooleanParam(schemaData, "hide_status_bar", bool);
        this.LJJIII = new BooleanParam(schemaData, "trans_status_bar", bool);
        this.LJIJ = new BooleanParam(schemaData, "use_motion", bool);
        new PercentParam(schemaData, "height_percent", null);
        this.LJJIIJ = new BooleanParam(schemaData, "use_ktx2_transcoder", bool);
        this.LJJIIJZLJL = new BooleanParam(schemaData, "enable_lynx_predecode", bool);
        this.LJJIIZ = new BooleanParam(schemaData, "pull_down_close", bool);
        this.LJJIIZI = new BooleanParam(schemaData, "enable_engine_view_scroll", bool);
        this.LJJIJ = new BooleanParam(schemaData, "disable_input_scroll", bool);
    }
}
