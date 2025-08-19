package com.bytedance.android.livesdk.rank.setting.participate.model;

import X.C0A2Z;
import X.C1637030sao;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.rank.setting.participate.ParticipateStatus;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.ranklist.GetRankListsStatusResponse.RankListStatus")
/* loaded from: classes27.dex */
public final class ParticipateStatusModel implements InterfaceC2508409lX {
    public static final C1637030sao Companion = new Object() { // from class: X.0sao
    };
    public static final InterfaceC21248117ym<ParticipateStatusModel> META;
    public static final InterfaceC21252217zR meta_rank_index;
    public static final InterfaceC21252217zR meta_rank_level1;
    public static final InterfaceC21252217zR meta_rank_level2;
    public static final InterfaceC21252217zR meta_ranklist_desc;
    public static final InterfaceC21252217zR meta_ranklist_name;
    public static final InterfaceC21252217zR meta_ranklist_show_name;
    public static final InterfaceC21252217zR meta_status;

    @SerializedName("ranklist_desc")
    public String _description;

    @SerializedName("ranklist_name")
    public String _rankId;

    @SerializedName("rank_level1")
    public String _rankLevel1;

    @SerializedName("rank_level2")
    public String _rankLevel2;

    @SerializedName("ranklist_show_name")
    public String _rankName;

    @SerializedName("rank_index")
    public int _rankOrder;

    @SerializedName("status")
    public int _statusInt;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getDescription() {
        return this._description;
    }

    public final String getRankId() {
        return this._rankId;
    }

    public final String getRankLevel1() {
        return this._rankLevel1;
    }

    public final String getRankLevel2() {
        return this._rankLevel2;
    }

    public final String getRankName() {
        return this._rankName;
    }

    public final int getRankOrder() {
        return this._rankOrder;
    }

    public final int getStatusInt() {
        return this._statusInt;
    }

    public final String get_description() {
        return this._description;
    }

    public final String get_rankId() {
        return this._rankId;
    }

    public final String get_rankLevel1() {
        return this._rankLevel1;
    }

    public final String get_rankLevel2() {
        return this._rankLevel2;
    }

    public final String get_rankName() {
        return this._rankName;
    }

    public final int get_rankOrder() {
        return this._rankOrder;
    }

    public final int get_statusInt() {
        return this._statusInt;
    }

    public final void setDescription(String str) {
        this._description = str;
    }

    public final void setRankId(String str) {
        this._rankId = str;
    }

    public final void setRankLevel1(String str) {
        this._rankLevel1 = str;
    }

    public final void setRankLevel2(String str) {
        this._rankLevel2 = str;
    }

    public final void setRankName(String str) {
        this._rankName = str;
    }

    public final void setRankOrder(int i) {
        this._rankOrder = i;
    }

    public final void setStatusInt(int i) {
        this._statusInt = i;
    }

    public final void set_description(String str) {
        this._description = str;
    }

    public final void set_rankId(String str) {
        this._rankId = str;
    }

    public final void set_rankLevel1(String str) {
        this._rankLevel1 = str;
    }

    public final void set_rankLevel2(String str) {
        this._rankLevel2 = str;
    }

    public final void set_rankName(String str) {
        this._rankName = str;
    }

    public final void set_rankOrder(int i) {
        this._rankOrder = i;
    }

    public final void set_statusInt(int i) {
        this._statusInt = i;
    }

    public ParticipateStatusModel() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._rankId = "";
        this._rankName = "";
        this._description = "";
        this._rankLevel1 = "";
        this._rankLevel2 = "";
    }

    public final ParticipateStatus getStatus() {
        int statusInt = getStatusInt();
        if (statusInt != 0) {
            if (statusInt != 1) {
                if (statusInt != 2) {
                    if (statusInt != 3) {
                        return ParticipateStatus.Normal;
                    }
                    return ParticipateStatus.Banned;
                }
                return ParticipateStatus.Rejoin;
            }
            return ParticipateStatus.Exited;
        }
        return ParticipateStatus.Normal;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0sao] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("ranklist_name", 1, c260390A2g, null);
        meta_ranklist_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("ranklist_show_name", 2, c260390A2g, null);
        meta_ranklist_show_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("ranklist_desc", 3, c260390A2g, null);
        meta_ranklist_desc = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("status", 4, c0a2z, null);
        meta_status = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("rank_index", 5, c0a2z, null);
        meta_rank_index = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("rank_level1", 6, c260390A2g, null);
        meta_rank_level1 = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("rank_level2", 7, c260390A2g, null);
        meta_rank_level2 = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk7, c21247917yk3, c21247917yk, c21247917yk2, c21247917yk5, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ParticipateStatusModel.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ranklist.GetRankListsStatusResponse.RankListStatus");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(ParticipateStatusModel.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ParticipateStatusModel(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._rankId = "";
        this._rankName = "";
        this._description = "";
        this._rankLevel1 = "";
        this._rankLevel2 = "";
        getDataNode().initWith(reader, META);
    }
}
