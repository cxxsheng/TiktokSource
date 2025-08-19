package com.ss.android.ugc.aweme.poi.settings;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.locallife.model.exception.NullValueException;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.bean.AutoScrollConfig;
import com.ss.android.ugc.aweme.poi.bean.BackToPoiParam;
import com.ss.android.ugc.aweme.poi.bean.PoiCdnFontConfig;
import com.ss.android.ugc.aweme.poi.bean.PoiParamsVerify;
import com.ss.android.ugc.aweme.poi.bean.PoiUploadImgConfig;
import com.ss.android.ugc.aweme.poi.mob.PoiDynamicParamsConfig;
import com.ss.android.ugc.aweme.poi.perf.PoiLynxPreloadRule;
import com.ss.android.ugc.aweme.poi.perf.PoiRenderTaskConfig;
import com.ss.android.ugc.aweme.poi.rate.PoiPopupConfig;
import com.ss.android.ugc.aweme.poi.share.LocalLifeShareReflow;
import java.util.List;
import java.util.Map;

/* loaded from: classes38.dex */
public class PoiSetting implements Parcelable {
    public static final Parcelable.Creator<PoiSetting> CREATOR = new C445510HSg(PoiSetting.class);

    @SerializedName("poi_thirdparty_map_order")
    public List<String> A;

    @SerializedName("smart_prefetch_cache_key_white_list")
    public List<String> B;

    @SerializedName("poi_upload_img_protocol_url")
    public String C;

    @SerializedName("poi_refresh_after_location_allowed")
    public boolean C1;

    @SerializedName("poi_prefetch_lynx_schemas")
    public List<String> D;

    @SerializedName("poi_cache_lynx_bundle")
    public List<String> E;

    @SerializedName("allow_exif_permission_button_name")
    public String F;

    @SerializedName("allow_exif_permission_description")
    public String G;

    @SerializedName("allow_scan_permission_button_name")
    public String H;

    @SerializedName("request_params_in_router")
    public List<String> H0;

    @SerializedName("poi_share_schema_encode_life_share_ext")
    public boolean H1;

    @SerializedName("allow_scan_permission_description")
    public String I;

    /* renamed from: J, reason: collision with root package name */
    @SerializedName("is_mute_ugc_video_displayed_in_poi")
    public Boolean f11746J;

    @SerializedName("lynx_optimizations")
    public int K;

    @SerializedName("speed_optimizations")
    public int L;

    @SerializedName("poi_detail_popup_config")
    public List<PoiPopupConfig> L0;

    @SerializedName("poi_share_schema_encode_request_params")
    public boolean L1;

    @SerializedName("poi_collect_guide_view")
    public String M;

    @SerializedName("poi_0vv_settings")
    public PoiRenderTaskConfig N;

    /* renamed from: O, reason: collision with root package name */
    @SerializedName("poi_lynx_new_preload_rule")
    public Map<String, List<PoiLynxPreloadRule>> f11747O;

    @SerializedName("life_share_aes_sec_token")
    public String P;

    @SerializedName("replace_ad_mob_group_id")
    public boolean P0;

    @SerializedName("poi_stop_real_request_when_disaster")
    public boolean P1;

    @SerializedName("life_share_aes_sec_iv")
    public String Q;

    @SerializedName("poi_screenshot_memory_check")
    public int R;

    @SerializedName("poi_font_list")
    public List<String> S;

    @SerializedName("poi_cdn_font_list")
    public List<PoiCdnFontConfig> T;

    @SerializedName("prefetch_request_sampling_rate")
    public float U;

    @SerializedName("life_service_rate_list_lynx_url")
    public String V;

    @SerializedName("back_to_poi_params")
    public List<BackToPoiParam> V0;

    @SerializedName("life_service_rate_video_tab_list_lynx_url")
    public String W;

    /* renamed from: X, reason: collision with root package name */
    @SerializedName("local_life_share_reflow")
    public LocalLifeShareReflow f11748X;

    /* renamed from: Y, reason: collision with root package name */
    @SerializedName("poi_upload_img_config")
    public PoiUploadImgConfig f11749Y;

    @SerializedName("poi_card_fmp_sampling_rate")
    public float Z;

    @SerializedName("in_activity_area")
    public Boolean a;

    @SerializedName("need_upgrade_location_task")
    public Boolean b;

    @SerializedName("poi_params_verify")
    public PoiParamsVerify b1;

    @SerializedName("poi_map_move_camera_switch")
    public Boolean c;

    @SerializedName("poi_shelf_modal_view")
    public String d;

    @SerializedName("merchant_settle_url")
    public String e;

    @SerializedName("life_service_assistant_url")
    public String f;

    @SerializedName("merchant_description")
    public String g;

    @SerializedName("back_to_poi_switch")
    public Boolean g1;

    @SerializedName("merchant_management_url")
    public String h;

    @SerializedName("nearby_location_prompt_interval")
    public Integer i;

    @SerializedName("max_pic_size")
    public Integer j;

    @SerializedName("collect_hint_action_interval")
    public Integer k;

    @SerializedName("collect_hint_display_interval")
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("poi_qa_list_url")
    public String f11750m;

    @SerializedName("poi_prefetch_path")
    public String n;

    @SerializedName("poi_region_list")
    public String o;

    @SerializedName("poi_open_regeo")
    public Integer p;

    @SerializedName("poi_dynamic_params_config")
    public PoiDynamicParamsConfig p1;

    @SerializedName("poi_location_cache_duration")
    public Integer q;

    @SerializedName("poi_api_host")
    public String r;

    @SerializedName("poi_secret_key")
    public String s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("poi_hot_rank")
    public String f11751t;

    @SerializedName("collect_request_count")
    public Integer u;

    @SerializedName("poi_chunk_origin_load_fix")
    public Boolean u1;

    @SerializedName("cancel_poi_detail_feed_update_aweme")
    public Boolean v;

    @SerializedName("enable_flip_phone_adapt")
    public Boolean v1;

    @SerializedName("trade_dou_discount_inner_preload_count")
    public int w;

    @SerializedName("collect_video_cover_play_interval")
    public Integer x;

    @SerializedName("use_life_service_gecko_app")
    public int x1;

    @SerializedName("head_lynx_cache_size")
    public int y;

    @SerializedName("auto_scroll_config")
    public AutoScrollConfig y1;

    @SerializedName("location_feedback_url")
    public String z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.a == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.a.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.b == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.b.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.c == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.c.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        if (this.i == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.i.intValue());
        }
        if (this.j == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.j.intValue());
        }
        if (this.k == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.k.intValue());
        }
        if (this.l == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.l.intValue());
        }
        parcel.writeString(this.f11750m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        if (this.p == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.p.intValue());
        }
        if (this.q == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.q.intValue());
        }
        parcel.writeString(this.r);
        parcel.writeString(this.s);
        parcel.writeString(this.f11751t);
        if (this.u == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.u.intValue());
        }
        if (this.v == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.v.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeInt(this.w);
        if (this.x == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.x.intValue());
        }
        parcel.writeInt(this.y);
        parcel.writeString(this.z);
        parcel.writeStringList(this.A);
        parcel.writeStringList(this.B);
        parcel.writeString(this.C);
        parcel.writeStringList(this.D);
        parcel.writeStringList(this.E);
        parcel.writeString(this.F);
        parcel.writeString(this.G);
        parcel.writeString(this.H);
        parcel.writeString(this.I);
        if (this.f11746J == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.f11746J.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeInt(this.K);
        parcel.writeInt(this.L);
        parcel.writeString(this.M);
        parcel.writeParcelable(this.N, i);
        parcel.writeMap(this.f11747O);
        parcel.writeString(this.P);
        parcel.writeString(this.Q);
        parcel.writeInt(this.R);
        parcel.writeStringList(this.S);
        parcel.writeTypedList(this.T);
        parcel.writeFloat(this.U);
        parcel.writeString(this.V);
        parcel.writeString(this.W);
        parcel.writeParcelable(this.f11748X, i);
        parcel.writeParcelable(this.f11749Y, i);
        parcel.writeFloat(this.Z);
        parcel.writeStringList(this.H0);
        parcel.writeTypedList(this.L0);
        parcel.writeByte(this.P0 ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.V0);
        parcel.writeParcelable(this.b1, i);
        if (this.g1 == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.g1.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.p1, i);
        if (this.u1 == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.u1.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.v1 == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.v1.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeInt(this.x1);
        parcel.writeParcelable(this.y1, i);
        parcel.writeByte(this.C1 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.H1 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.L1 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.P1 ? (byte) 1 : (byte) 0);
    }

    public final AutoScrollConfig LIZ() {
        return this.y1;
    }

    public final List<BackToPoiParam> LIZIZ() {
        return this.V0;
    }

    public final Boolean LIZJ() {
        return this.g1;
    }

    public final List<PoiCdnFontConfig> LJ() {
        return this.T;
    }

    public final PoiDynamicParamsConfig LJI() {
        return this.p1;
    }

    public final Boolean LJII() {
        return this.v1;
    }

    public final String LJIIIIZZ() {
        return this.F;
    }

    public final String LJIIIZ() {
        return this.G;
    }

    public final Boolean LJIIJ() {
        return this.a;
    }

    public final Boolean LJIIJJI() {
        return this.f11746J;
    }

    public final String LJIIL() {
        return this.V;
    }

    public final String LJIILIIL() {
        return this.W;
    }

    public final String LJIILJJIL() {
        return this.Q;
    }

    public final String LJIILL() {
        return this.P;
    }

    public final LocalLifeShareReflow LJIILLIIL() {
        return this.f11748X;
    }

    public final int LJIIZILJ() {
        return this.K;
    }

    public final Integer LJIJ() {
        return this.i;
    }

    public final Boolean LJIJI() {
        return this.b;
    }

    public final float LJIJJLI() {
        return this.Z;
    }

    public final Boolean LJIL() {
        return this.u1;
    }

    public final List<String> LJJ() {
        return this.S;
    }

    public final List<String> LJJIFFI() {
        return this.A;
    }

    public final PoiParamsVerify LJJIII() {
        return this.b1;
    }

    public final List<PoiPopupConfig> LJJIIJ() {
        return this.L0;
    }

    public final boolean LJJIIJZLJL() {
        return this.C1;
    }

    public final PoiRenderTaskConfig LJJIIZ() {
        return this.N;
    }

    public final int LJJIIZI() {
        return this.R;
    }

    public final boolean LJJIJIIJI() {
        return this.H1;
    }

    public final boolean LJJIJIIJIL() {
        return this.L1;
    }

    public final boolean LJJIJLIJ() {
        return this.P1;
    }

    public final PoiUploadImgConfig LJJIL() {
        return this.f11749Y;
    }

    public final List<String> LJJIZ() {
        return this.D;
    }

    public final List<String> LJJJ() {
        return this.H0;
    }

    public final String LJJJI() {
        return this.H;
    }

    public final String LJJJIL() {
        return this.I;
    }

    public final List<String> LJJJJ() {
        return this.B;
    }

    public final int LJJJJI() {
        return this.w;
    }

    public final boolean LJJJJIZL() {
        return this.P0;
    }

    public final String LJJIJIL() {
        String str = this.d;
        if (str == null) {
            return "aweme://lynxview_popup/?channel=poi_lynx_poi_shelf_list&bundle=spu_detail_list%2Ftemplate.js&group=poi_lynx_poi_shelf_list&dynamic=1&height_percent=75&close_by_gesture=1&use_bdx=1&type=1&mask_color=08161823&radius=16&is_mv=1&force_theme=light&close_by_mask=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fpoi_lynx%2Fpoi_lynx_poi_shelf_list%2Fspu_detail_list%2Ftemplate.js";
        }
        return str;
    }

    public final String LJJIJL() {
        String str = this.n;
        if (str == null) {
            return "/aweme/v1/dito/prefetch/";
        }
        return str;
    }

    public final Boolean LIZLLL() throws NullValueException {
        Boolean bool = this.v;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public final Integer LJFF() throws NullValueException {
        Integer num = this.u;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public final String LJIJJ() throws NullValueException {
        String str = this.r;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public final String LJJI() throws NullValueException {
        String str = this.f11751t;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public final Integer LJJII() throws NullValueException {
        Integer num = this.p;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public final String LJJIJ() throws NullValueException {
        String str = this.s;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public PoiSetting() {
        Boolean bool = Boolean.FALSE;
        this.a = bool;
        this.b = bool;
        Boolean bool2 = Boolean.TRUE;
        this.c = bool2;
        this.i = 1;
        this.k = 5;
        this.l = 5;
        this.p = 1;
        this.q = 10;
        this.w = 2;
        this.x = 3;
        this.y = 20;
        this.f11746J = bool2;
        this.K = 255;
        this.L = 0;
        this.R = 0;
        this.U = 0.0f;
        this.Z = 0.0f;
        this.P0 = true;
        this.u1 = bool2;
        this.v1 = bool2;
        this.x1 = 1;
        this.C1 = true;
        this.H1 = true;
        this.L1 = true;
        this.P1 = true;
    }

    public PoiSetting(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        Boolean bool = Boolean.FALSE;
        this.a = bool;
        this.b = bool;
        Boolean bool2 = Boolean.TRUE;
        this.c = bool2;
        this.i = 1;
        this.k = 5;
        this.l = 5;
        this.p = 1;
        this.q = 10;
        this.w = 2;
        this.x = 3;
        this.y = 20;
        this.f11746J = bool2;
        this.K = 255;
        this.L = 0;
        this.R = 0;
        this.U = 0.0f;
        this.Z = 0.0f;
        this.P0 = true;
        this.u1 = bool2;
        this.v1 = bool2;
        this.x1 = 1;
        this.C1 = true;
        this.H1 = true;
        this.L1 = true;
        this.P1 = true;
        if (parcel.readByte() == 0) {
            this.a = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.a = Boolean.valueOf(z);
        }
        if (parcel.readByte() == 0) {
            this.b = null;
        } else {
            if (parcel.readByte() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.b = Boolean.valueOf(z2);
        }
        if (parcel.readByte() == 0) {
            this.c = null;
        } else {
            if (parcel.readByte() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.c = Boolean.valueOf(z3);
        }
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        if (parcel.readByte() == 0) {
            this.i = null;
        } else {
            this.i = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.j = null;
        } else {
            this.j = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.k = null;
        } else {
            this.k = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.l = null;
        } else {
            this.l = Integer.valueOf(parcel.readInt());
        }
        this.f11750m = parcel.readString();
        this.n = parcel.readString();
        this.o = parcel.readString();
        if (parcel.readByte() == 0) {
            this.p = null;
        } else {
            this.p = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.q = null;
        } else {
            this.q = Integer.valueOf(parcel.readInt());
        }
        this.r = parcel.readString();
        this.s = parcel.readString();
        this.f11751t = parcel.readString();
        if (parcel.readByte() == 0) {
            this.u = null;
        } else {
            this.u = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.v = null;
        } else {
            if (parcel.readByte() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.v = Boolean.valueOf(z4);
        }
        this.w = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.x = null;
        } else {
            this.x = Integer.valueOf(parcel.readInt());
        }
        this.y = parcel.readInt();
        this.z = parcel.readString();
        this.A = parcel.createStringArrayList();
        this.B = parcel.createStringArrayList();
        this.C = parcel.readString();
        this.D = parcel.createStringArrayList();
        this.E = parcel.createStringArrayList();
        this.F = parcel.readString();
        this.G = parcel.readString();
        this.H = parcel.readString();
        this.I = parcel.readString();
        if (parcel.readByte() == 0) {
            this.f11746J = null;
        } else {
            if (parcel.readByte() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.f11746J = Boolean.valueOf(z5);
        }
        this.K = parcel.readInt();
        this.L = parcel.readInt();
        this.M = parcel.readString();
        this.N = (PoiRenderTaskConfig) parcel.readParcelable(PoiRenderTaskConfig.class.getClassLoader());
        this.f11747O = parcel.readHashMap(PoiSetting.class.getClassLoader());
        this.P = parcel.readString();
        this.Q = parcel.readString();
        this.R = parcel.readInt();
        this.S = parcel.createStringArrayList();
        this.T = parcel.createTypedArrayList(PoiCdnFontConfig.CREATOR);
        this.U = parcel.readFloat();
        this.V = parcel.readString();
        this.W = parcel.readString();
        this.f11748X = (LocalLifeShareReflow) parcel.readParcelable(LocalLifeShareReflow.class.getClassLoader());
        this.f11749Y = (PoiUploadImgConfig) parcel.readParcelable(PoiUploadImgConfig.class.getClassLoader());
        this.Z = parcel.readFloat();
        this.H0 = parcel.createStringArrayList();
        this.L0 = parcel.createTypedArrayList(PoiPopupConfig.CREATOR);
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.P0 = z6;
        this.V0 = parcel.createTypedArrayList(BackToPoiParam.CREATOR);
        this.b1 = (PoiParamsVerify) parcel.readParcelable(PoiParamsVerify.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.g1 = null;
        } else {
            if (parcel.readByte() != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.g1 = Boolean.valueOf(z7);
        }
        this.p1 = (PoiDynamicParamsConfig) parcel.readParcelable(PoiDynamicParamsConfig.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.u1 = null;
        } else {
            if (parcel.readByte() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            this.u1 = Boolean.valueOf(z8);
        }
        if (parcel.readByte() == 0) {
            this.v1 = null;
        } else {
            if (parcel.readByte() != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            this.v1 = Boolean.valueOf(z9);
        }
        this.x1 = parcel.readInt();
        this.y1 = (AutoScrollConfig) parcel.readParcelable(AutoScrollConfig.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.C1 = z10;
        if (parcel.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.H1 = z11;
        if (parcel.readByte() != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.L1 = z12;
        this.P1 = parcel.readByte() != 0;
    }
}
