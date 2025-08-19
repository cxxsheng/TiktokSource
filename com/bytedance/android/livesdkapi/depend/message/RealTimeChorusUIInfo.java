package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2578009wl;
import X.C260360A2d;
import X.C260390A2g;
import X.C264510AIc;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class RealTimeChorusUIInfo implements InterfaceC2508409lX {
    public static final C264510AIc Companion = new C264510AIc();
    public static final InterfaceC21248117ym<RealTimeChorusUIInfo> META;
    public static final InterfaceC21252217zR meta_chorus_id;
    public static final InterfaceC21252217zR meta_chorus_id_str;
    public static final InterfaceC21252217zR meta_chorus_leader;
    public static final InterfaceC21252217zR meta_chorus_leader_str;
    public static final InterfaceC21252217zR meta_chorus_mode;
    public static final InterfaceC21252217zR meta_is_anchor_joined_chorus;
    public static final InterfaceC21252217zR meta_is_chorus_chat_mode;
    public static final InterfaceC21252217zR meta_open_user_infos;
    public static final InterfaceC21252217zR meta_segment;
    public static final InterfaceC21252217zR meta_user_infos;

    @SerializedName("chorus_id")
    public Long _chorusID;

    @SerializedName("chorus_id_str")
    public String _chorusIdStr;

    @SerializedName("chorus_leader")
    public List<Long> _chorusLeader;

    @SerializedName("chorus_leader_str")
    public List<String> _chorusLeaderIdStr;

    @SerializedName("chorus_mode")
    public int _chorusMode;

    @SerializedName("is_anchor_joined_chorus")
    public Boolean _isAnchorJoined;

    @SerializedName("is_chorus_chat_mode")
    public boolean _isChorusChatMode;

    @SerializedName("open_user_infos")
    public Map<String, UserChorusInfo> _openUserInfo;

    @SerializedName("segment")
    public Long _segment;

    @SerializedName("user_infos")
    public Map<Long, UserChorusInfo> _userInfo;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Deprecated(message = "use userInfoString，同构保留字段")
    public static /* synthetic */ void getOpenUserInfo$annotations() {
    }

    @Deprecated(message = "use userInfoString，同构保留字段")
    public static /* synthetic */ void getUserInfo$annotations() {
    }

    public final Long getChorusID() {
        return this._chorusID;
    }

    public final String getChorusIdStr() {
        return this._chorusIdStr;
    }

    public final List<Long> getChorusLeader() {
        return this._chorusLeader;
    }

    public final List<String> getChorusLeaderIdStr() {
        return this._chorusLeaderIdStr;
    }

    public final int getChorusMode() {
        return this._chorusMode;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Map<String, UserChorusInfo> getOpenUserInfo() {
        return this._openUserInfo;
    }

    public final Long getSegment() {
        return this._segment;
    }

    public final Map<Long, UserChorusInfo> getUserInfo() {
        return this._userInfo;
    }

    public final Long get_chorusID() {
        return this._chorusID;
    }

    public final String get_chorusIdStr() {
        return this._chorusIdStr;
    }

    public final List<Long> get_chorusLeader() {
        return this._chorusLeader;
    }

    public final List<String> get_chorusLeaderIdStr() {
        return this._chorusLeaderIdStr;
    }

    public final int get_chorusMode() {
        return this._chorusMode;
    }

    public final Boolean get_isAnchorJoined() {
        return this._isAnchorJoined;
    }

    public final boolean get_isChorusChatMode() {
        return this._isChorusChatMode;
    }

    public final Map<String, UserChorusInfo> get_openUserInfo() {
        return this._openUserInfo;
    }

    public final Long get_segment() {
        return this._segment;
    }

    public final Map<Long, UserChorusInfo> get_userInfo() {
        return this._userInfo;
    }

    public final Boolean isAnchorJoined() {
        return this._isAnchorJoined;
    }

    public final boolean isChorusChatMode() {
        return this._isChorusChatMode;
    }

    public final void setAnchorJoined(Boolean bool) {
        this._isAnchorJoined = bool;
    }

    public final void setChorusChatMode(boolean z) {
        this._isChorusChatMode = z;
    }

    public final void setChorusID(Long l) {
        this._chorusID = l;
    }

    public final void setChorusIdStr(String str) {
        this._chorusIdStr = str;
    }

    public final void setChorusLeader(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this._chorusLeader = list;
    }

    public final void setChorusLeaderIdStr(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this._chorusLeaderIdStr = list;
    }

    public final void setChorusMode(int i) {
        this._chorusMode = i;
    }

    public final void setOpenUserInfo(Map<String, UserChorusInfo> map) {
        this._openUserInfo = map;
    }

    public final void setSegment(Long l) {
        this._segment = l;
    }

    public final void setUserInfo(Map<Long, UserChorusInfo> map) {
        this._userInfo = map;
    }

    public final void set_chorusID(Long l) {
        this._chorusID = l;
    }

    public final void set_chorusIdStr(String str) {
        this._chorusIdStr = str;
    }

    public final void set_chorusLeader(List<Long> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._chorusLeader = value;
    }

    public final void set_chorusLeaderIdStr(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._chorusLeaderIdStr = value;
    }

    public final void set_chorusMode(int i) {
        this._chorusMode = i;
    }

    public final void set_isAnchorJoined(Boolean bool) {
        this._isAnchorJoined = bool;
    }

    public final void set_isChorusChatMode(boolean z) {
        this._isChorusChatMode = z;
    }

    public final void set_openUserInfo(Map<String, UserChorusInfo> map) {
        this._openUserInfo = map;
    }

    public final void set_segment(Long l) {
        this._segment = l;
    }

    public final void set_userInfo(Map<Long, UserChorusInfo> map) {
        this._userInfo = map;
    }

    public static final Type meta_open_user_infos$_anonymous_$0() {
        UserChorusInfo.Companion.getClass();
        return UserChorusInfo.META;
    }

    public static final Type meta_user_infos$_anonymous_() {
        UserChorusInfo.Companion.getClass();
        return UserChorusInfo.META;
    }

    public final Map<String, UserChorusInfo> getUserInfoString() {
        Map<Long, UserChorusInfo> userInfo = getUserInfo();
        getOpenUserInfo();
        return C2578009wl.LJFF(userInfo);
    }

    public RealTimeChorusUIInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._chorusLeader = new ArrayList();
        this._chorusLeaderIdStr = new ArrayList();
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("chorus_id", 1, c0a2z, null);
        meta_chorus_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("segment", 2, c0a2z, null);
        meta_segment = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user_infos", 3, new C1607300ror(c0a2z, new C21247617yh("webcast.data.UserChorusInfo")), new AObjectS15S0000000_5(348));
        meta_user_infos = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("open_user_infos", 5000, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.UserChorusInfo")), new AObjectS15S0000000_5(349));
        meta_open_user_infos = c21247917yk4;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("is_anchor_joined_chorus", 4, c260360A2d, null);
        meta_is_anchor_joined_chorus = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("chorus_mode", 5, c0a2z, null);
        meta_chorus_mode = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("chorus_leader", 6, new C1607280rop(c0a2z), null);
        meta_chorus_leader = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("chorus_leader_str", 9, new C1607280rop(c260390A2g), null);
        meta_chorus_leader_str = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("chorus_id_str", 8, c260390A2g, null);
        meta_chorus_id_str = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("is_chorus_chat_mode", 10, c260360A2d, null);
        meta_is_chorus_chat_mode = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk3, c21247917yk8, c21247917yk4, c21247917yk, c21247917yk2, c21247917yk7, c21247917yk10, c21247917yk9, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RealTimeChorusUIInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RealTimeChorusUIInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(RealTimeChorusUIInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setUserInfoString(Map<String, UserChorusInfo> map) {
        C2578009wl.LIZJ(map, new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdkapi.depend.message.RealTimeChorusUIInfo$userInfoString$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((RealTimeChorusUIInfo) this.receiver).getUserInfo();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((RealTimeChorusUIInfo) this.receiver).setUserInfo((Map) obj);
            }
        }, new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdkapi.depend.message.RealTimeChorusUIInfo$userInfoString$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((RealTimeChorusUIInfo) this.receiver).getOpenUserInfo();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((RealTimeChorusUIInfo) this.receiver).setOpenUserInfo((Map) obj);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RealTimeChorusUIInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._chorusLeader = new ArrayList();
        this._chorusLeaderIdStr = new ArrayList();
        getDataNode().initWith(reader, META);
        if (this._userInfo == null) {
            this._userInfo = new LinkedHashMap();
        }
        if (this._openUserInfo == null) {
            this._openUserInfo = new LinkedHashMap();
        }
    }
}
