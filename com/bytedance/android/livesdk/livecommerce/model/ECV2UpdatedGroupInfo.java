package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C260800A3v;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.UpdatedGroupInfo")
/* loaded from: classes51.dex */
public final class ECV2UpdatedGroupInfo implements InterfaceC2508409lX {
    public static final C260800A3v Companion = new Object() { // from class: X.0A3v
    };
    public static final InterfaceC21248117ym<ECV2UpdatedGroupInfo> META;
    public static final InterfaceC21252217zR meta_avatar_list;
    public static final InterfaceC21252217zR meta_group_size;
    public static final InterfaceC21252217zR meta_joined;
    public static final InterfaceC21252217zR meta_persent;

    @SerializedName("avatar_list")
    public List<String> avatarList;
    public transient FlexDataNode dataNode;

    @SerializedName("group_size")
    public int groupSize;

    @SerializedName("joined")
    public int joined;

    @SerializedName("persent")
    public int persent;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2UpdatedGroupInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.avatarList == null) {
            this.avatarList = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ECV2UpdatedGroupInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3v] */
    static {
        C21247917yk c21247917yk = new C21247917yk("avatar_list", 1, new C1607280rop(C260390A2g.LIZJ), null);
        meta_avatar_list = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("joined", 2, c0a2z, null);
        meta_joined = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("group_size", 3, c0a2z, null);
        meta_group_size = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("persent", 4, c0a2z, null);
        meta_persent = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2UpdatedGroupInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.UpdatedGroupInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(ECV2UpdatedGroupInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
