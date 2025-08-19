package com.bytedance.android.livesdk.livecommerce.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C260790A3u;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.UpdatedCampaignInfo")
/* loaded from: classes51.dex */
public final class ECV2UpdatedCampaignInfo implements InterfaceC2508409lX {
    public static final C260790A3u Companion = new Object() { // from class: X.0A3u
    };
    public static final InterfaceC21248117ym<ECV2UpdatedCampaignInfo> META;
    public static final InterfaceC21252217zR meta_campaign_id;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_is_preheat;
    public static final InterfaceC21252217zR meta_is_valid;
    public static final InterfaceC21252217zR meta_label;
    public static final InterfaceC21252217zR meta_pic;
    public static final InterfaceC21252217zR meta_price;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_time_end_label;
    public static final InterfaceC21252217zR meta_time_start_label;
    public static final InterfaceC21252217zR meta_user_limit;

    @SerializedName("campaign_id")
    public String campaignId;
    public transient FlexDataNode dataNode;

    @SerializedName("time_end_label")
    public String endLabel;

    @SerializedName("end_time")
    public String endTime;

    @SerializedName("is_preheat")
    public String isPreheat;

    @SerializedName("is_valid")
    public boolean isValid;

    @SerializedName("label")
    public String label;

    @IgnoreProtoFieldCheck
    @SerializedName("left_stock")
    public int leftStock;

    @IgnoreProtoFieldCheck
    @SerializedName("max_price")
    public int maxPrice;

    @SerializedName("pic")
    public String pic;

    @SerializedName("price")
    public String price;

    @IgnoreProtoFieldCheck
    @SerializedName("progress_style_type")
    public int progressStyleType;

    @IgnoreProtoFieldCheck
    @SerializedName("progress_text")
    public String progressText;

    @IgnoreProtoFieldCheck
    @SerializedName("sec_icon")
    public String secIcon;

    @SerializedName("time_start_label")
    public String startLabel;

    @SerializedName("start_time")
    public String startTime;

    @IgnoreProtoFieldCheck
    @SerializedName("stock")
    public int stock;

    @SerializedName("user_limit")
    public String userLimit;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2UpdatedCampaignInfo(ProtoReader reader) {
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

    public ECV2UpdatedCampaignInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3u] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("label", 2, c260390A2g, null);
        meta_label = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("price", 3, c260390A2g, null);
        meta_price = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("pic", 4, c260390A2g, null);
        meta_pic = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("start_time", 5, c260390A2g, null);
        meta_start_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("end_time", 6, c260390A2g, null);
        meta_end_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("time_start_label", 7, c260390A2g, null);
        meta_time_start_label = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("time_end_label", 8, c260390A2g, null);
        meta_time_end_label = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("user_limit", 9, c260390A2g, null);
        meta_user_limit = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("is_preheat", 10, c260390A2g, null);
        meta_is_preheat = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("is_valid", 1, C260360A2d.LIZJ, null);
        meta_is_valid = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("campaign_id", 11, c260390A2g, null);
        meta_campaign_id = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk9, c21247917yk2, c21247917yk7, c21247917yk10, c21247917yk5, c21247917yk, c21247917yk3, c21247917yk8, c21247917yk11, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2UpdatedCampaignInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.UpdatedCampaignInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247717yi(ECV2UpdatedCampaignInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
