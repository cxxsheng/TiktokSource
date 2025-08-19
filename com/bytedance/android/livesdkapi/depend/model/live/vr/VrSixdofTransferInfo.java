package com.bytedance.android.livesdkapi.depend.model.live.vr;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2522609np;
import X.C260390A2g;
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
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@IgnoreProtoFieldCheck
@ProtoMessage("webcast.data.VrInfo.VrSixdofTransferInfo")
/* loaded from: classes51.dex */
public final class VrSixdofTransferInfo implements InterfaceC2508409lX {
    public static final C2522609np Companion = new C2522609np();
    public static final InterfaceC21248117ym<VrSixdofTransferInfo> META;
    public static final InterfaceC21252217zR meta_layer_status;
    public static final InterfaceC21252217zR meta_material_id;
    public static final InterfaceC21252217zR meta_material_url;

    @SerializedName("layer_status")
    public Map<String, Long> _layerStatus;

    @SerializedName("material_id")
    public long _materialId;

    @SerializedName("material_url")
    public String _materialUrl;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Map<String, Long> getLayerStatus() {
        return this._layerStatus;
    }

    public final long getMaterialId() {
        return this._materialId;
    }

    public final String getMaterialUrl() {
        return this._materialUrl;
    }

    public final Map<String, Long> get_layerStatus() {
        return this._layerStatus;
    }

    public final long get_materialId() {
        return this._materialId;
    }

    public final String get_materialUrl() {
        return this._materialUrl;
    }

    public final void setLayerStatus(Map<String, Long> map) {
        this._layerStatus = map;
    }

    public final void setMaterialId(long j) {
        this._materialId = j;
    }

    public final void setMaterialUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._materialUrl = str;
    }

    public final void set_layerStatus(Map<String, Long> map) {
        this._layerStatus = map;
    }

    public final void set_materialId(long j) {
        this._materialId = j;
    }

    public final void set_materialUrl(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._materialUrl = value;
    }

    public VrSixdofTransferInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._materialUrl = "";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("material_id", 1, c0a2z, null);
        meta_material_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("material_url", 2, c260390A2g, null);
        meta_material_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("layer_status", 3, new C1607300ror(c260390A2g, c0a2z), null);
        meta_layer_status = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VrSixdofTransferInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VrInfo.VrSixdofTransferInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(VrSixdofTransferInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VrSixdofTransferInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._materialUrl = "";
        getDataNode().initWith(reader, META);
        if (this._layerStatus == null) {
            this._layerStatus = new LinkedHashMap();
        }
    }
}
