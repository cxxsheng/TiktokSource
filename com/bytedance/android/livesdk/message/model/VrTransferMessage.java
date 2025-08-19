package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2522509no;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.VrTransferMessage")
/* loaded from: classes51.dex */
public final class VrTransferMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C2522509no Companion = new C2522509no();
    public static final InterfaceC21248117ym<VrTransferMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_layer_status;
    public static final InterfaceC21252217zR meta_materail_id;
    public static final InterfaceC21252217zR meta_material_url;
    public static final InterfaceC21252217zR meta_time_stamp;
    public static final InterfaceC21252217zR meta_vr_transfer_type;
    public transient FlexDataNode dataNode;

    @SerializedName("layer_status")
    public Map<Long, Long> layerStatus;

    @SerializedName("materail_id")
    public long materailId;

    @SerializedName("material_url")
    public String materialUrl;

    @SerializedName("time_stamp")
    public long timeStamp;

    @SerializedName("vr_transfer_type")
    public Long vrTransferType;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public VrTransferMessage() {
        this.type = MessageType.VR_TRANSFER_MESSAGE;
        this.materialUrl = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final List<Integer> getLayerStatusList() {
        Collection<Long> collectionValues;
        Map<Long, Long> map = this.layerStatus;
        if (map != null && (collectionValues = map.values()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf((int) ((Number) it.next()).longValue()));
            }
            return arrayList;
        }
        return null;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("time_stamp", 1, c0a2z, null);
        meta_time_stamp = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("materail_id", 2, c0a2z, null);
        meta_materail_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("material_url", 3, C260390A2g.LIZJ, null);
        meta_material_url = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("layer_status", 4, new C1607300ror(c0a2z, c0a2z), null);
        meta_layer_status = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("vr_transfer_type", 5, c0a2z, null);
        meta_vr_transfer_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 100, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2297));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk, c21247917yk6, c21247917yk3, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VrTransferMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.VrTransferMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(VrTransferMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VrTransferMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.VR_TRANSFER_MESSAGE;
        this.materialUrl = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.layerStatus == null) {
            this.layerStatus = new LinkedHashMap();
        }
    }
}
