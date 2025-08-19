package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260370A2e;
import X.C260390A2g;
import X.C260740A3p;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.CouponMetaInfoMessage")
/* loaded from: classes39.dex */
public final class ECV2CouponMeta implements InterfaceC2508409lX {
    public static final C260740A3p Companion = new Object() { // from class: X.0A3p
    };
    public static final InterfaceC21248117ym<ECV2CouponMeta> META;
    public static final InterfaceC21252217zR meta_avatar;
    public static final InterfaceC21252217zR meta_can_continue_apply;
    public static final InterfaceC21252217zR meta_channel_id;
    public static final InterfaceC21252217zR meta_coupon_meta_id;
    public static final InterfaceC21252217zR meta_coupon_name;
    public static final InterfaceC21252217zR meta_coupon_reset;
    public static final InterfaceC21252217zR meta_coupon_source;
    public static final InterfaceC21252217zR meta_coupon_status;
    public static final InterfaceC21252217zR meta_coupon_string;
    public static final InterfaceC21252217zR meta_credit;
    public static final InterfaceC21252217zR meta_discount;
    public static final InterfaceC21252217zR meta_end_apply_time;
    public static final InterfaceC21252217zR meta_expire_time;
    public static final InterfaceC21252217zR meta_expire_time_timestamp;
    public static final InterfaceC21252217zR meta_extra_data;
    public static final InterfaceC21252217zR meta_has_applied;
    public static final InterfaceC21252217zR meta_has_available_goods;
    public static final InterfaceC21252217zR meta_is_show;
    public static final InterfaceC21252217zR meta_kol_uid;
    public static final InterfaceC21252217zR meta_kol_user_tag;
    public static final InterfaceC21252217zR meta_left_amount;
    public static final InterfaceC21252217zR meta_live_coupon_status;
    public static final InterfaceC21252217zR meta_max_apply_times;
    public static final InterfaceC21252217zR meta_max_discount_limit;
    public static final InterfaceC21252217zR meta_pay_type;
    public static final InterfaceC21252217zR meta_period_type;
    public static final InterfaceC21252217zR meta_platform_sub_type;
    public static final InterfaceC21252217zR meta_product_ids;
    public static final InterfaceC21252217zR meta_shop_id;
    public static final InterfaceC21252217zR meta_shop_logo;
    public static final InterfaceC21252217zR meta_shop_name;
    public static final InterfaceC21252217zR meta_start_apply_time;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_start_time_timestamp;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_threshold;
    public static final InterfaceC21252217zR meta_total_amount;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_type_detail;
    public static final InterfaceC21252217zR meta_type_string;
    public static final InterfaceC21252217zR meta_type_title;
    public static final InterfaceC21252217zR meta_url;
    public static final InterfaceC21252217zR meta_user_apply_times;
    public static final InterfaceC21252217zR meta_valid_period;
    public static final InterfaceC21252217zR meta_what_coupon;

    @SerializedName("avatar")
    public String avatar;

    @SerializedName("can_continue_apply")
    public boolean canContinueApply;

    @SerializedName("channel_id")
    public long channelId;

    @SerializedName("coupon_meta_id")
    public String couponMetaId;

    @SerializedName("coupon_name")
    public String couponName;

    @SerializedName("coupon_reset")
    public boolean couponReset;

    @SerializedName("coupon_source")
    public int couponSource;

    @SerializedName("coupon_status")
    public boolean couponStatus;

    @SerializedName("coupon_string")
    public String couponString;

    @SerializedName("credit")
    public long credit;
    public transient FlexDataNode dataNode;

    @SerializedName("discount")
    public double discount;

    @SerializedName("end_apply_time")
    public String endApplyTime;

    @SerializedName("expire_time")
    public String expireTime;

    @SerializedName("expire_time_timestamp")
    public long expireTimeStamp;

    @SerializedName("extra_data")
    public String extraData;

    @SerializedName("has_applied")
    public long hasApplied;

    @SerializedName("has_available_goods")
    public boolean hasAvailableGoods;

    @SerializedName("is_show")
    public long isShow;

    @SerializedName("kol_uid")
    public long kolUid;

    @SerializedName("kol_user_tag")
    public long kolUserTag;

    @SerializedName("left_amount")
    public long leftAmount;

    @SerializedName("live_coupon_status")
    public int liveCouponStatus;

    @SerializedName("max_apply_times")
    public long maxApplyTimes;

    @SerializedName("max_discount_limit")
    public long maxDiscountLimit;

    @SerializedName("pay_type")
    public long payType;

    @SerializedName("period_type")
    public long periodType;

    @SerializedName("platform_sub_type")
    public long platformSubType;

    @SerializedName("product_ids")
    public List<Long> productIds;

    @SerializedName("shop_id")
    public String shopId;

    @SerializedName("shop_logo")
    public String shopLogo;

    @SerializedName("shop_name")
    public String shopName;

    @SerializedName("start_apply_time")
    public String startApplyTime;

    @SerializedName("start_time")
    public String startTime;

    @SerializedName("start_time_timestamp")
    public long startTimeStamp;

    @SerializedName("status")
    public long status;

    @SerializedName("threshold")
    public long threshold;

    @SerializedName("total_amount")
    public long totalAmount;

    @SerializedName("type")
    public long type;

    @SerializedName("type_detail")
    public String typeDetail;

    @SerializedName("type_string")
    public String typeString;

    @SerializedName("type_title")
    public String typeTitle;

    @SerializedName("url")
    public String url;

    @SerializedName("user_apply_times")
    public long userApplyTimes;

    @SerializedName("valid_period")
    public long validPeriod;

    @SerializedName("what_coupon")
    public String whatCoupon;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2CouponMeta(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.productIds == null) {
            this.productIds = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ECV2CouponMeta() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3p] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("coupon_meta_id", 1, c260390A2g, null);
        meta_coupon_meta_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("start_time", 2, c260390A2g, null);
        meta_start_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("expire_time", 3, c260390A2g, null);
        meta_expire_time = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("period_type", 4, c0a2z, null);
        meta_period_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("valid_period", 5, c0a2z, null);
        meta_valid_period = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("start_apply_time", 6, c260390A2g, null);
        meta_start_apply_time = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("end_apply_time", 7, c260390A2g, null);
        meta_end_apply_time = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("coupon_name", 8, c260390A2g, null);
        meta_coupon_name = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("url", 9, c260390A2g, null);
        meta_url = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("threshold", 10, c0a2z, null);
        meta_threshold = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("credit", 11, c0a2z, null);
        meta_credit = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("max_apply_times", 12, c0a2z, null);
        meta_max_apply_times = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("type", 13, c0a2z, null);
        meta_type = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("type_detail", 14, c260390A2g, null);
        meta_type_detail = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("discount", 15, C260370A2e.LIZJ, null);
        meta_discount = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("shop_id", 16, c260390A2g, null);
        meta_shop_id = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("pay_type", 17, c0a2z, null);
        meta_pay_type = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("max_discount_limit", 18, c0a2z, null);
        meta_max_discount_limit = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("shop_name", 19, c260390A2g, null);
        meta_shop_name = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("type_string", 20, c260390A2g, null);
        meta_type_string = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("what_coupon", 21, c260390A2g, null);
        meta_what_coupon = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("coupon_string", 22, c260390A2g, null);
        meta_coupon_string = c21247917yk22;
        C21247917yk c21247917yk23 = new C21247917yk("channel_id", 23, c0a2z, null);
        meta_channel_id = c21247917yk23;
        C21247917yk c21247917yk24 = new C21247917yk("left_amount", 24, c0a2z, null);
        meta_left_amount = c21247917yk24;
        C21247917yk c21247917yk25 = new C21247917yk("has_applied", 25, c0a2z, null);
        meta_has_applied = c21247917yk25;
        C21247917yk c21247917yk26 = new C21247917yk("status", 26, c0a2z, null);
        meta_status = c21247917yk26;
        C21247917yk c21247917yk27 = new C21247917yk("shop_logo", 27, c260390A2g, null);
        meta_shop_logo = c21247917yk27;
        C21247917yk c21247917yk28 = new C21247917yk("is_show", 28, c0a2z, null);
        meta_is_show = c21247917yk28;
        C21247917yk c21247917yk29 = new C21247917yk("total_amount", 29, c0a2z, null);
        meta_total_amount = c21247917yk29;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk30 = new C21247917yk("live_coupon_status", 30, c260330A2a, null);
        meta_live_coupon_status = c21247917yk30;
        C21247917yk c21247917yk31 = new C21247917yk("coupon_source", 31, c260330A2a, null);
        meta_coupon_source = c21247917yk31;
        C21247917yk c21247917yk32 = new C21247917yk("user_apply_times", 32, c0a2z, null);
        meta_user_apply_times = c21247917yk32;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk33 = new C21247917yk("can_continue_apply", 33, c260360A2d, null);
        meta_can_continue_apply = c21247917yk33;
        C21247917yk c21247917yk34 = new C21247917yk("coupon_status", 34, c260360A2d, null);
        meta_coupon_status = c21247917yk34;
        C21247917yk c21247917yk35 = new C21247917yk("coupon_reset", 35, c260360A2d, null);
        meta_coupon_reset = c21247917yk35;
        C21247917yk c21247917yk36 = new C21247917yk("start_time_timestamp", 36, c0a2z, null);
        meta_start_time_timestamp = c21247917yk36;
        C21247917yk c21247917yk37 = new C21247917yk("expire_time_timestamp", 37, c0a2z, null);
        meta_expire_time_timestamp = c21247917yk37;
        C21247917yk c21247917yk38 = new C21247917yk("avatar", 38, c260390A2g, null);
        meta_avatar = c21247917yk38;
        C21247917yk c21247917yk39 = new C21247917yk("kol_uid", 39, c0a2z, null);
        meta_kol_uid = c21247917yk39;
        C21247917yk c21247917yk40 = new C21247917yk("product_ids", 40, new C1607280rop(c0a2z), null);
        meta_product_ids = c21247917yk40;
        C21247917yk c21247917yk41 = new C21247917yk("platform_sub_type", 41, c0a2z, null);
        meta_platform_sub_type = c21247917yk41;
        C21247917yk c21247917yk42 = new C21247917yk("has_available_goods", 42, c260360A2d, null);
        meta_has_available_goods = c21247917yk42;
        C21247917yk c21247917yk43 = new C21247917yk("type_title", 43, c260390A2g, null);
        meta_type_title = c21247917yk43;
        C21247917yk c21247917yk44 = new C21247917yk("kol_user_tag", 45, c0a2z, null);
        meta_kol_user_tag = c21247917yk44;
        C21247917yk c21247917yk45 = new C21247917yk("extra_data", 50, c260390A2g, null);
        meta_extra_data = c21247917yk45;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk7, c21247917yk22, c21247917yk15, c21247917yk10, c21247917yk13, c21247917yk27, c21247917yk8, c21247917yk14, c21247917yk21, c21247917yk30, c21247917yk44, c21247917yk12, c21247917yk20, c21247917yk31, c21247917yk17, c21247917yk25, c21247917yk39, c21247917yk42, c21247917yk11, c21247917yk36, c21247917yk37, c21247917yk18, c21247917yk41, c21247917yk3, c21247917yk38, c21247917yk19, c21247917yk9, c21247917yk28, c21247917yk, c21247917yk34, c21247917yk2, c21247917yk16, c21247917yk40, c21247917yk29, c21247917yk45, c21247917yk35, c21247917yk43, c21247917yk24, c21247917yk6, c21247917yk23, c21247917yk32, c21247917yk4, c21247917yk26, c21247917yk33};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2CouponMeta.class));
        C21247617yh c21247617yh = new C21247617yh("live.CouponMetaInfoMessage");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 45);
        META = new C21247717yi(ECV2CouponMeta.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
