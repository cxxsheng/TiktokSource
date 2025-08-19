package com.bytedance.android.livesdkapi.depend.model.live;

import X.C09VZ;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ChatMatchGroupInfo")
/* loaded from: classes51.dex */
public final class ChatMatchGroupInfo implements InterfaceC2508409lX {
    public static final C09VZ Companion = new C09VZ();
    public static final InterfaceC21248117ym<ChatMatchGroupInfo> META;
    public static final InterfaceC21252217zR meta_disband_time;
    public static final InterfaceC21252217zR meta_group_id;
    public static final InterfaceC21252217zR meta_group_user_list;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_tag_id;
    public static final InterfaceC21252217zR meta_version;

    @SerializedName("disband_time")
    public Long _disbandTime;

    @SerializedName("group_id")
    public String _groupId;

    @SerializedName("group_user_list")
    public List<? extends User> _groupUserList;

    @SerializedName("status")
    public Integer _status;

    @SerializedName("tag_id")
    public Long _tagId;

    @SerializedName("version")
    public Long _version;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Long getDisbandTime() {
        return this._disbandTime;
    }

    public final String getGroupId() {
        return this._groupId;
    }

    public final List<User> getGroupUserList() {
        return this._groupUserList;
    }

    public final Integer getStatus() {
        return this._status;
    }

    public final Long getTagId() {
        return this._tagId;
    }

    public final Long getVersion() {
        return this._version;
    }

    public final Long get_disbandTime() {
        return this._disbandTime;
    }

    public final String get_groupId() {
        return this._groupId;
    }

    public final List<User> get_groupUserList() {
        return this._groupUserList;
    }

    public final Integer get_status() {
        return this._status;
    }

    public final Long get_tagId() {
        return this._tagId;
    }

    public final Long get_version() {
        return this._version;
    }

    public final void setGroupId(String str) {
        this._groupId = str;
    }

    public final void set_disbandTime(Long l) {
        this._disbandTime = l;
    }

    public final void set_groupId(String str) {
        this._groupId = str;
    }

    public final void set_groupUserList(List<? extends User> list) {
        this._groupUserList = list;
    }

    public final void set_status(Integer num) {
        this._status = num;
    }

    public final void set_tagId(Long l) {
        this._tagId = l;
    }

    public final void set_version(Long l) {
        this._version = l;
    }

    public ChatMatchGroupInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._tagId = 0L;
        this._disbandTime = 0L;
        this._status = 0;
        this._version = 0L;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("group_id", 1, C260390A2g.LIZJ, null);
        meta_group_id = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("tag_id", 2, c0a2z, null);
        meta_tag_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("disband_time", 3, c0a2z, null);
        meta_disband_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("status", 4, C260330A2a.LIZJ, null);
        meta_status = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("group_user_list", 5, new C1607280rop(new C21247617yh("webcast.data.User")), AFLambdaS301S0000000_5.get$arr$(2531));
        meta_group_user_list = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("version", 6, c0a2z, null);
        meta_version = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk2, c21247917yk6, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChatMatchGroupInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChatMatchGroupInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(ChatMatchGroupInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatMatchGroupInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._tagId = 0L;
        this._disbandTime = 0L;
        this._status = 0;
        this._version = 0L;
        getDataNode().initWith(reader, META);
        if (this._groupUserList == null) {
            this._groupUserList = new ArrayList();
        }
    }
}
