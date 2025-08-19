package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2562209uD;
import X.C260330A2a;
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
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.CastScreenData")
/* loaded from: classes51.dex */
public final class CastScreenData implements InterfaceC2508409lX {
    public static final C2562209uD Companion = new C2562209uD();
    public static final InterfaceC21248117ym<CastScreenData> META;
    public static final InterfaceC21252217zR meta_allow_list;
    public static final InterfaceC21252217zR meta_force_cast_only;
    public static final InterfaceC21252217zR meta_permission;
    public static final InterfaceC21252217zR meta_sdk_version;
    public static final InterfaceC21252217zR meta_show_text;

    @SerializedName("allow_list")
    public List<Long> _allowDeviceList;

    @SerializedName("force_cast_only")
    public Integer _forceCastOnly;

    @SerializedName("permission")
    public CastOttPermission _permission;

    @SerializedName("sdk_version")
    public Integer _sdkVersion;

    @SerializedName("show_text")
    public String _xsgShowTips;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final List<Long> getAllowDeviceList() {
        return this._allowDeviceList;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Integer getForceCastOnly() {
        return this._forceCastOnly;
    }

    public final CastOttPermission getPermission() {
        return this._permission;
    }

    public final Integer getSdkVersion() {
        return this._sdkVersion;
    }

    public final String getXsgShowTips() {
        return this._xsgShowTips;
    }

    public final List<Long> get_allowDeviceList() {
        return this._allowDeviceList;
    }

    public final Integer get_forceCastOnly() {
        return this._forceCastOnly;
    }

    public final CastOttPermission get_permission() {
        return this._permission;
    }

    public final Integer get_sdkVersion() {
        return this._sdkVersion;
    }

    public final String get_xsgShowTips() {
        return this._xsgShowTips;
    }

    public final void setAllowDeviceList(List<Long> list) {
        this._allowDeviceList = list;
    }

    public final void setForceCastOnly(Integer num) {
        this._forceCastOnly = num;
    }

    public final void setPermission(CastOttPermission castOttPermission) {
        this._permission = castOttPermission;
    }

    public final void setSdkVersion(Integer num) {
        this._sdkVersion = num;
    }

    public final void setXsgShowTips(String str) {
        this._xsgShowTips = str;
    }

    public final void set_allowDeviceList(List<Long> list) {
        this._allowDeviceList = list;
    }

    public final void set_forceCastOnly(Integer num) {
        this._forceCastOnly = num;
    }

    public final void set_permission(CastOttPermission castOttPermission) {
        this._permission = castOttPermission;
    }

    public final void set_sdkVersion(Integer num) {
        this._sdkVersion = num;
    }

    public final void set_xsgShowTips(String str) {
        this._xsgShowTips = str;
    }

    public CastScreenData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._xsgShowTips = "";
        this._allowDeviceList = CollectionsKt__CollectionsKt.emptyList();
        this._sdkVersion = 0;
        this._forceCastOnly = 0;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("show_text", 1, C260390A2g.LIZJ, null);
        meta_show_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("allow_list", 2, new C1607280rop(C0A2Z.LIZJ), null);
        meta_allow_list = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("sdk_version", 3, c260330A2a, null);
        meta_sdk_version = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("permission", 4, new C21247617yh("webcast.data.CastOttPermission"), AFLambdaS301S0000000_5.get$arr$(2529));
        meta_permission = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("force_cast_only", 5, c260330A2a, null);
        meta_force_cast_only = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CastScreenData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CastScreenData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(CastScreenData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CastScreenData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._xsgShowTips = "";
        this._allowDeviceList = CollectionsKt__CollectionsKt.emptyList();
        this._sdkVersion = 0;
        this._forceCastOnly = 0;
        getDataNode().initWith(reader, META);
        if (this._allowDeviceList == null) {
            this._allowDeviceList = new ArrayList();
        }
    }
}
