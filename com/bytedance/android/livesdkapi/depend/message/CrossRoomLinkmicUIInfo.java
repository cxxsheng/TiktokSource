package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C0AIW;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2530909pA;
import X.C2578009wl;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class CrossRoomLinkmicUIInfo implements InterfaceC2508409lX {
    public static final C0AIW Companion = new C0AIW();
    public static final InterfaceC21248117ym<CrossRoomLinkmicUIInfo> META;
    public static final InterfaceC21252217zR meta_open_user_infos;
    public static final InterfaceC21252217zR meta_user_infos;

    @SerializedName("open_user_infos")
    public Map<String, C2530909pA> _openUserInfos;

    @SerializedName("user_infos")
    public Map<Long, C2530909pA> _userInfos;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CrossRoomLinkmicUIInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._userInfos == null) {
            this._userInfos = new LinkedHashMap();
        }
        if (this._openUserInfos == null) {
            this._openUserInfos = new LinkedHashMap();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Map<String, C2530909pA> getOpenUserInfos() {
        return this._openUserInfos;
    }

    public final Map<Long, C2530909pA> getUserInfos() {
        return this._userInfos;
    }

    public final Map<String, C2530909pA> get_openUserInfos() {
        return this._openUserInfos;
    }

    public final Map<Long, C2530909pA> get_userInfos() {
        return this._userInfos;
    }

    public final void setOpenUserInfos(Map<String, C2530909pA> map) {
        this._openUserInfos = map;
    }

    public final void setUserInfos(Map<Long, C2530909pA> map) {
        this._userInfos = map;
    }

    public final void set_openUserInfos(Map<String, C2530909pA> map) {
        this._openUserInfos = map;
    }

    public final void set_userInfos(Map<Long, C2530909pA> map) {
        this._userInfos = map;
    }

    public CrossRoomLinkmicUIInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final Map<String, C2530909pA> getUserInfoString() {
        Map<Long, C2530909pA> userInfos = getUserInfos();
        getOpenUserInfos();
        return C2578009wl.LJFF(userInfos);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user_infos", 2, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.CrossRoomLinkmicUIInfo.UserInfo")), new AObjectS15S0000000_5(346));
        meta_user_infos = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("open_user_infos", 5000, new C1607300ror(C260390A2g.LIZJ, new C21247617yh("webcast.data.CrossRoomLinkmicUIInfo.UserInfo")), new AObjectS15S0000000_5(347));
        meta_open_user_infos = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CrossRoomLinkmicUIInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CrossRoomLinkmicUIInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(CrossRoomLinkmicUIInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Map<String, C2530909pA> userInfoString = getUserInfoString();
        if (userInfoString != null) {
            for (Map.Entry<String, C2530909pA> entry : userInfoString.entrySet()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("<uid: ");
                sb2.append(entry.getKey());
                sb2.append(", position: ");
                sb2.append(entry.getValue().b);
                sb2.append(">,");
                sb.append(StringBuilderCache.release(sb2));
            }
        }
        sb.append("]");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void setUserInfoString(Map<String, C2530909pA> map) {
        C2578009wl.LIZJ(map, new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdkapi.depend.message.CrossRoomLinkmicUIInfo$userInfoString$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CrossRoomLinkmicUIInfo) this.receiver).getUserInfos();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CrossRoomLinkmicUIInfo) this.receiver).setUserInfos((Map) obj);
            }
        }, new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdkapi.depend.message.CrossRoomLinkmicUIInfo$userInfoString$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CrossRoomLinkmicUIInfo) this.receiver).getOpenUserInfos();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CrossRoomLinkmicUIInfo) this.receiver).setOpenUserInfos((Map) obj);
            }
        });
    }
}
