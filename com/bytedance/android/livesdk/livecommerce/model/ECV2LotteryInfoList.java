package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C260770A3s;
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

@ProtoMessage("live.LotteryInfoList")
/* loaded from: classes51.dex */
public final class ECV2LotteryInfoList implements InterfaceC2508409lX {
    public static final C260770A3s Companion = new Object() { // from class: X.0A3s
    };
    public static final InterfaceC21248117ym<ECV2LotteryInfoList> META;
    public static final InterfaceC21252217zR meta_activity_id;
    public static final InterfaceC21252217zR meta_button_label;
    public static final InterfaceC21252217zR meta_elastic_title;
    public static final InterfaceC21252217zR meta_extra_info;
    public static final InterfaceC21252217zR meta_jump_url;
    public static final InterfaceC21252217zR meta_lottery_type;
    public static final InterfaceC21252217zR meta_open_time;
    public static final InterfaceC21252217zR meta_result_label;
    public static final InterfaceC21252217zR meta_task_type;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_user_activity_status;
    public static final InterfaceC21252217zR meta_win_record_id;

    @SerializedName("activity_id")
    public String activityId;

    @SerializedName("button_label")
    public String buttonLabel;
    public transient FlexDataNode dataNode;

    @SerializedName("elastic_title")
    public String elasticTitle;

    @SerializedName("extra_info")
    public String extraInfo;

    @SerializedName("jump_url")
    public String jumpUrl;

    @SerializedName("lottery_type")
    public int lotteryType;

    @SerializedName("open_time")
    public long openTime;

    @SerializedName("result_label")
    public String resultLabel;

    @SerializedName("task_type")
    public long taskType;

    @SerializedName("text")
    public List<String> text;

    @SerializedName("user_activity_status")
    public long userActivityStatus;

    @SerializedName("win_record_id")
    public String winRecordId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2LotteryInfoList(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.text == null) {
            this.text = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ECV2LotteryInfoList() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3s] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("activity_id", 1, c260390A2g, null);
        meta_activity_id = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("task_type", 2, c0a2z, null);
        meta_task_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("open_time", 3, c0a2z, null);
        meta_open_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("user_activity_status", 4, c0a2z, null);
        meta_user_activity_status = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("win_record_id", 5, c260390A2g, null);
        meta_win_record_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("result_label", 6, c260390A2g, null);
        meta_result_label = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("button_label", 7, c260390A2g, null);
        meta_button_label = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("text", 8, new C1607280rop(c260390A2g), null);
        meta_text = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("jump_url", 9, c260390A2g, null);
        meta_jump_url = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("lottery_type", 10, c0a2z, null);
        meta_lottery_type = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("elastic_title", 11, c260390A2g, null);
        meta_elastic_title = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("extra_info", 99, c260390A2g, null);
        meta_extra_info = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk12, c21247917yk5, c21247917yk, c21247917yk3, c21247917yk6, c21247917yk7, c21247917yk8, c21247917yk2, c21247917yk10, c21247917yk11, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2LotteryInfoList.class));
        C21247617yh c21247617yh = new C21247617yh("live.LotteryInfoList");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247717yi(ECV2LotteryInfoList.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
