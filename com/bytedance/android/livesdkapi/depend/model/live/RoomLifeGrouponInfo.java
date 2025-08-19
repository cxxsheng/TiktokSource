package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AFH;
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
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.LifeGrouponInfo")
/* loaded from: classes51.dex */
public final class RoomLifeGrouponInfo implements InterfaceC2508409lX {
    public static final C0AFH Companion = new C0AFH();
    public static final InterfaceC21248117ym<RoomLifeGrouponInfo> META;
    public static final InterfaceC21252217zR meta_agg_card_id;
    public static final InterfaceC21252217zR meta_dynamic_url;
    public static final InterfaceC21252217zR meta_icon_url;
    public static final InterfaceC21252217zR meta_life_live_pack_component_config;
    public static final InterfaceC21252217zR meta_permission_status;

    @SerializedName("agg_card_id")
    public Long _aggCardId;

    @SerializedName("dynamic_url")
    public String _dynamicUrl;

    @SerializedName("icon_url")
    public String _iconUrl;

    @SerializedName("life_live_pack_component_config")
    public String _lifeLivePackComponentConfig;

    @SerializedName("permission_status")
    public Long _permissionStatus;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomLifeGrouponInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final Long getAggCardId() {
        return this._aggCardId;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getDynamicUrl() {
        return this._dynamicUrl;
    }

    public final String getIconUrl() {
        return this._iconUrl;
    }

    public final String getLifeLivePackComponentConfig() {
        return this._lifeLivePackComponentConfig;
    }

    public final Long getPermissionStatus() {
        return this._permissionStatus;
    }

    public final Long get_aggCardId() {
        return this._aggCardId;
    }

    public final String get_dynamicUrl() {
        return this._dynamicUrl;
    }

    public final String get_iconUrl() {
        return this._iconUrl;
    }

    public final String get_lifeLivePackComponentConfig() {
        return this._lifeLivePackComponentConfig;
    }

    public final Long get_permissionStatus() {
        return this._permissionStatus;
    }

    public final void setPermissionStatus(Long l) {
        this._permissionStatus = l;
    }

    public final void set_aggCardId(Long l) {
        this._aggCardId = l;
    }

    public final void set_dynamicUrl(String str) {
        this._dynamicUrl = str;
    }

    public final void set_iconUrl(String str) {
        this._iconUrl = str;
    }

    public final void set_lifeLivePackComponentConfig(String str) {
        this._lifeLivePackComponentConfig = str;
    }

    public final void set_permissionStatus(Long l) {
        this._permissionStatus = l;
    }

    public RoomLifeGrouponInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("permission_status", 1, c0a2z, null);
        meta_permission_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("agg_card_id", 2, c0a2z, null);
        meta_agg_card_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("icon_url", 3, c260390A2g, null);
        meta_icon_url = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("dynamic_url", 4, c260390A2g, null);
        meta_dynamic_url = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("life_live_pack_component_config", 5, c260390A2g, null);
        meta_life_live_pack_component_config = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk4, c21247917yk2, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomLifeGrouponInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LifeGrouponInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(RoomLifeGrouponInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
