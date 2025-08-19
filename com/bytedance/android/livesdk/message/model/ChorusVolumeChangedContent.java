package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2435009Zh;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.AccompanimentMode;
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

@ProtoMessage("webcast.im.ChorusVolumeChangedContent")
/* loaded from: classes51.dex */
public final class ChorusVolumeChangedContent implements InterfaceC2508409lX {
    public static final C21247717yi i;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("accompaniment_volume")
    public Long b;

    @SerializedName("leader_volume")
    public Long c;

    @SerializedName("singer_volume")
    public Long d;

    @SerializedName("accompaniment_mode")
    public Integer e;

    @SerializedName("chorus_accompaniment_info")
    public C2435009Zh f;

    @SerializedName("chorus_leader_linkmic_ids")
    public List<String> g;

    @SerializedName("anchor_linkmic_id")
    public String h;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public ChorusVolumeChangedContent() {
        this.a = new ReflectiveFlexDataNode(this);
        this.e = Integer.valueOf(AccompanimentMode.UNKNOWN.getValue());
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("accompaniment_volume", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("leader_volume", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("singer_volume", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("accompaniment_mode", 4, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk5 = new C21247917yk("chorus_accompaniment_info", 5, new C21247617yh("webcast.data.ChorusAccompanimentInfo"), AFLambdaS301S0000000_5.get$arr$(1396));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("chorus_leader_linkmic_ids", 6, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk7 = new C21247917yk("anchor_linkmic_id", 7, c260390A2g, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk6, c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChorusVolumeChangedContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ChorusVolumeChangedContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(ChorusVolumeChangedContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChorusVolumeChangedContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.e = Integer.valueOf(AccompanimentMode.UNKNOWN.getValue());
        reflectiveFlexDataNode.initWith(reader, i);
        if (this.g == null) {
            this.g = new ArrayList();
        }
    }
}
