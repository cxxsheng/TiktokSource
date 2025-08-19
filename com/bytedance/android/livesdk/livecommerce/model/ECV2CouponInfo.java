package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C260720A3n;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.CouponInfo")
/* loaded from: classes51.dex */
public final class ECV2CouponInfo implements InterfaceC2508409lX {
    public static final C260720A3n Companion = new Object() { // from class: X.0A3n
    };
    public static final InterfaceC21248117ym<ECV2CouponInfo> META;
    public static final InterfaceC21252217zR meta_activity_info;
    public static final InterfaceC21252217zR meta_activity_json_str;
    public static final InterfaceC21252217zR meta_countdown;
    public static final InterfaceC21252217zR meta_coupon_meta;
    public static final InterfaceC21252217zR meta_coupon_type;
    public static final InterfaceC21252217zR meta_meta_id;
    public static final InterfaceC21252217zR meta_meta_id_str;
    public static final InterfaceC21252217zR meta_server_time;

    @SerializedName("activity_json_str")
    public String activity;

    @SerializedName("activity_info")
    public ECV2CouponActivityData activityData;

    @SerializedName("countdown")
    public long countDown;

    @SerializedName("coupon_meta")
    public ECV2CouponMeta couponMeta;

    @SerializedName("coupon_type")
    public int couponType;
    public transient FlexDataNode dataNode;

    @SerializedName("meta_id")
    public long metaId;

    @SerializedName("meta_id_str")
    public String metaIdString;

    @SerializedName("server_time")
    public long serverTime;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2CouponInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ECV2CouponInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3n] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("meta_id", 1, c0a2z, null);
        meta_meta_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("server_time", 2, c0a2z, null);
        meta_server_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("countdown", 3, c0a2z, null);
        meta_countdown = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("activity_json_str", 4, c260390A2g, null);
        meta_activity_json_str = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("coupon_type", 5, C260330A2a.LIZJ, null);
        meta_coupon_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("activity_info", 6, new C21247617yh("live.CouponActivityInfoMessage"), AFLambdaS301S0000000_5.get$arr$(1180));
        meta_activity_info = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("coupon_meta", 7, new C21247617yh("live.CouponMetaInfoMessage"), AFLambdaS301S0000000_5.get$arr$(1181));
        meta_coupon_meta = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("meta_id_str", 8, c260390A2g, null);
        meta_meta_id_str = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk7, c21247917yk, c21247917yk6, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2CouponInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.CouponInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(ECV2CouponInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
