package com.bytedance.android.livesdk.rank.setting.participate.model;

import X.C1607280rop;
import X.C1637020san;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.ranklist.GetRankListsStatusResponse.ResponseData")
/* loaded from: classes27.dex */
public final class ParticipateSettingModel implements InterfaceC2508409lX {
    public static final C1637020san Companion = new Object() { // from class: X.0san
    };
    public static final InterfaceC21248117ym<ParticipateSettingModel> META;
    public static final InterfaceC21252217zR meta_desc;
    public static final InterfaceC21252217zR meta_ranks;
    public static final InterfaceC21252217zR meta_title;
    public transient FlexDataNode dataNode;

    @SerializedName("desc")
    public String description;

    @SerializedName("ranks")
    public List<ParticipateStatusModel> statusList;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ParticipateSettingModel() {
        this.title = "";
        this.description = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0san] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        meta_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("desc", 3, c260390A2g, null);
        meta_desc = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("ranks", 1, new C1607280rop(new C21247617yh("webcast.api.ranklist.GetRankListsStatusResponse.RankListStatus")), AFLambdaS330S0000000_32.get$arr$(420));
        meta_ranks = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ParticipateSettingModel.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ranklist.GetRankListsStatusResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ParticipateSettingModel.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ParticipateSettingModel(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.title = "";
        this.description = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.statusList == null) {
            this.statusList = new ArrayList();
        }
    }
}
