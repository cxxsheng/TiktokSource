package com.bytedance.android.livesdkapi.depend.model.live.vr;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2522709nq;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@IgnoreProtoFieldCheck
@ProtoMessage("webcast.data.VrInfo")
/* loaded from: classes51.dex */
public final class VrInfo implements InterfaceC2508409lX {
    public static final C2522709nq Companion = new C2522709nq();
    public static final InterfaceC21248117ym<VrInfo> META;
    public static final InterfaceC21252217zR meta_stream_mapping;
    public static final InterfaceC21252217zR meta_vr_sixdof_transfer_info;
    public static final InterfaceC21252217zR meta_vr_transfer_type;

    @SerializedName("stream_mapping")
    public Map<String, Long> _streamMapping;

    @SerializedName("vr_sixdof_transfer_info")
    public VrSixdofTransferInfo _vrSixdofTransferInfo;

    @SerializedName("vr_transfer_type")
    public long _vrTransferType;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VrInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._streamMapping == null) {
            this._streamMapping = new LinkedHashMap();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Map<String, Long> getStreamMapping() {
        return this._streamMapping;
    }

    public final VrSixdofTransferInfo getVrSixdofTransferInfo() {
        return this._vrSixdofTransferInfo;
    }

    public final long getVrTransferType() {
        return this._vrTransferType;
    }

    public final Map<String, Long> get_streamMapping() {
        return this._streamMapping;
    }

    public final VrSixdofTransferInfo get_vrSixdofTransferInfo() {
        return this._vrSixdofTransferInfo;
    }

    public final long get_vrTransferType() {
        return this._vrTransferType;
    }

    public final void setStreamMapping(Map<String, Long> map) {
        this._streamMapping = map;
    }

    public final void setVrSixdofTransferInfo(VrSixdofTransferInfo vrSixdofTransferInfo) {
        this._vrSixdofTransferInfo = vrSixdofTransferInfo;
    }

    public final void setVrTransferType(long j) {
        this._vrTransferType = j;
    }

    public final void set_streamMapping(Map<String, Long> map) {
        this._streamMapping = map;
    }

    public final void set_vrSixdofTransferInfo(VrSixdofTransferInfo vrSixdofTransferInfo) {
        this._vrSixdofTransferInfo = vrSixdofTransferInfo;
    }

    public final void set_vrTransferType(long j) {
        this._vrTransferType = j;
    }

    public VrInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("vr_transfer_type", 1, c0a2z, null);
        meta_vr_transfer_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("stream_mapping", 2, new C1607300ror(C260390A2g.LIZJ, c0a2z), null);
        meta_stream_mapping = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("vr_sixdof_transfer_info", 3, new C21247617yh("webcast.data.VrInfo.VrSixdofTransferInfo"), AFLambdaS301S0000000_5.get$arr$(3169));
        meta_vr_sixdof_transfer_info = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VrInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VrInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(VrInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
