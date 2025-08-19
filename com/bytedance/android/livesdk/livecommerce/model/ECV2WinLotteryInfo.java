package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A14;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.WinLotteryInfo")
/* loaded from: classes51.dex */
public final class ECV2WinLotteryInfo implements InterfaceC2508409lX {
    public static final C0A14 Companion = new Object() { // from class: X.0A14
    };
    public static final InterfaceC21248117ym<ECV2WinLotteryInfo> META;
    public static final InterfaceC21252217zR meta_activity_id;
    public static final InterfaceC21252217zR meta_activity_price;
    public static final InterfaceC21252217zR meta_alert;
    public static final InterfaceC21252217zR meta_button_bottom_desc;
    public static final InterfaceC21252217zR meta_button_label;
    public static final InterfaceC21252217zR meta_buy_time;
    public static final InterfaceC21252217zR meta_draw_prize_type;
    public static final InterfaceC21252217zR meta_extra_info;
    public static final InterfaceC21252217zR meta_img;
    public static final InterfaceC21252217zR meta_is_addressed;
    public static final InterfaceC21252217zR meta_is_win;
    public static final InterfaceC21252217zR meta_jump_url;
    public static final InterfaceC21252217zR meta_lottery_type;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_product_id;
    public static final InterfaceC21252217zR meta_product_id_str;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_win_record_id;

    @SerializedName("activity_id")
    public String activityId;

    @SerializedName("activity_price")
    public List<Long> activityPrice;

    @SerializedName("alert")
    public ECV2WinLotteryAlert alert;

    @SerializedName("button_bottom_desc")
    public String buttonBottomDesc;

    @SerializedName("button_label")
    public String buttonLabel;

    @SerializedName("buy_time")
    public long buyTime;
    public transient FlexDataNode dataNode;

    @SerializedName("draw_prize_type")
    public int drawPrizeType;

    @SerializedName("extra_info")
    public String extraInfo;

    @SerializedName("img")
    public String img;

    @SerializedName("is_addressed")
    public boolean isAddressed;

    @SerializedName("is_win")
    public boolean isWin;

    @SerializedName("jump_url")
    public String jumpUrl;

    @SerializedName("lottery_type")
    public int lotteryType;

    @SerializedName("name")
    public String name;

    @SerializedName("product_id")
    public long productId;

    @SerializedName("product_id_str")
    public String productIdStr;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("win_record_id")
    public String winRecordId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2WinLotteryInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.activityPrice == null) {
            this.activityPrice = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ECV2WinLotteryInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A14] */
    static {
        C21247917yk c21247917yk = new C21247917yk("alert", 8, new C21247617yh("live.WinLotteryAlert"), AFLambdaS301S0000000_5.get$arr$(1206));
        meta_alert = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        meta_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("name", 2, c260390A2g, null);
        meta_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("img", 3, c260390A2g, null);
        meta_img = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("button_label", 4, c260390A2g, null);
        meta_button_label = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("win_record_id", 5, c260390A2g, null);
        meta_win_record_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("activity_id", 6, c260390A2g, null);
        meta_activity_id = c21247917yk7;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("is_addressed", 7, c260360A2d, null);
        meta_is_addressed = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("is_win", 9, c260360A2d, null);
        meta_is_win = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("jump_url", 10, c260390A2g, null);
        meta_jump_url = c21247917yk10;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk11 = new C21247917yk("product_id", 11, c0a2z, null);
        meta_product_id = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("product_id_str", 15, c260390A2g, null);
        meta_product_id_str = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("activity_price", 12, new C1607280rop(c0a2z), null);
        meta_activity_price = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("buy_time", 13, c0a2z, null);
        meta_buy_time = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("lottery_type", 14, c0a2z, null);
        meta_lottery_type = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("draw_prize_type", 17, c0a2z, null);
        meta_draw_prize_type = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("button_bottom_desc", 18, c260390A2g, null);
        meta_button_bottom_desc = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("extra_info", 99, c260390A2g, null);
        meta_extra_info = c21247917yk18;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk6, c21247917yk8, c21247917yk12, c21247917yk16, c21247917yk17, c21247917yk9, c21247917yk2, c21247917yk14, c21247917yk10, c21247917yk18, c21247917yk, c21247917yk11, c21247917yk3, c21247917yk7, c21247917yk13, c21247917yk5, c21247917yk15};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2WinLotteryInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.WinLotteryInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 18);
        META = new C21247717yi(ECV2WinLotteryInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
