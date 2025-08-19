package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C260780A3t;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.RedpackActivityInfo")
/* loaded from: classes51.dex */
public final class ECV2RedpackActivityInfo implements InterfaceC2508409lX {
    public static final C260780A3t Companion = new Object() { // from class: X.0A3t
    };
    public static final InterfaceC21248117ym<ECV2RedpackActivityInfo> META;
    public static final InterfaceC21252217zR meta_author_avatar_url;
    public static final InterfaceC21252217zR meta_author_name;
    public static final InterfaceC21252217zR meta_end_apply_time;
    public static final InterfaceC21252217zR meta_max_amount;
    public static final InterfaceC21252217zR meta_pendant_background_url;
    public static final InterfaceC21252217zR meta_preheat_time;
    public static final InterfaceC21252217zR meta_redpack_activity_id;
    public static final InterfaceC21252217zR meta_redpack_activity_name;
    public static final InterfaceC21252217zR meta_redpack_after_background_url;
    public static final InterfaceC21252217zR meta_redpack_after_belt_url;
    public static final InterfaceC21252217zR meta_redpack_front_background_url;
    public static final InterfaceC21252217zR meta_redpack_label;
    public static final InterfaceC21252217zR meta_redpack_type;
    public static final InterfaceC21252217zR meta_scatter_time;
    public static final InterfaceC21252217zR meta_server_time;
    public static final InterfaceC21252217zR meta_show_type;
    public static final InterfaceC21252217zR meta_start_apply_time;
    public static final InterfaceC21252217zR meta_total_amount;

    @SerializedName("author_avatar_url")
    public String authorAvatarUrl;

    @SerializedName("author_name")
    public String authorName;
    public transient FlexDataNode dataNode;

    @SerializedName("end_apply_time")
    public long endApplyTime;

    @SerializedName("max_amount")
    public long maxAmount;

    @SerializedName("pendant_background_url")
    public String pendantBackgroundUrl;

    @SerializedName("preheat_time")
    public long preHeatTime;

    @SerializedName("redpack_activity_id")
    public String redPacketActivityId;

    @SerializedName("redpack_activity_name")
    public String redPacketActivityName;

    @SerializedName("redpack_type")
    public int redPacketType;

    @SerializedName("redpack_after_background_url")
    public String redpackAfterBackgroundUrl;

    @SerializedName("redpack_after_belt_url")
    public String redpackAfterBeltUrl;

    @SerializedName("redpack_front_background_url")
    public String redpackFrontBackgroundUrl;

    @SerializedName("redpack_label")
    public String redpackLabel;

    @SerializedName("scatter_time")
    public long scatterTime;

    @SerializedName("server_time")
    public long serverTime;

    @SerializedName("show_type")
    public int showType;

    @SerializedName("start_apply_time")
    public long startApplyTime;

    @SerializedName("total_amount")
    public long totalAmount;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ECV2RedpackActivityInfo() {
        this.showType = 1;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3t] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("redpack_type", 1, c0a2z, null);
        meta_redpack_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("redpack_activity_id", 2, c260390A2g, null);
        meta_redpack_activity_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("redpack_activity_name", 3, c260390A2g, null);
        meta_redpack_activity_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("start_apply_time", 4, c0a2z, null);
        meta_start_apply_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("end_apply_time", 5, c0a2z, null);
        meta_end_apply_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("preheat_time", 6, c0a2z, null);
        meta_preheat_time = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("total_amount", 7, c0a2z, null);
        meta_total_amount = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("author_avatar_url", 8, c260390A2g, null);
        meta_author_avatar_url = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("scatter_time", 15, c0a2z, null);
        meta_scatter_time = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("server_time", 16, c0a2z, null);
        meta_server_time = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("max_amount", 17, c0a2z, null);
        meta_max_amount = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("show_type", 18, c0a2z, null);
        meta_show_type = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("author_name", 9, c260390A2g, null);
        meta_author_name = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("pendant_background_url", 10, c260390A2g, null);
        meta_pendant_background_url = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("redpack_front_background_url", 11, c260390A2g, null);
        meta_redpack_front_background_url = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("redpack_label", 12, c260390A2g, null);
        meta_redpack_label = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("redpack_after_background_url", 13, c260390A2g, null);
        meta_redpack_after_background_url = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("redpack_after_belt_url", 14, c260390A2g, null);
        meta_redpack_after_belt_url = c21247917yk18;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk13, c21247917yk16, c21247917yk10, c21247917yk17, c21247917yk9, c21247917yk5, c21247917yk8, c21247917yk18, c21247917yk12, c21247917yk2, c21247917yk6, c21247917yk15, c21247917yk7, c21247917yk, c21247917yk14, c21247917yk11, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2RedpackActivityInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.RedpackActivityInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 18);
        META = new C21247717yi(ECV2RedpackActivityInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2RedpackActivityInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.showType = 1;
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
