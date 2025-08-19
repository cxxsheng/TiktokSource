package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2555609t9;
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

@ProtoMessage("live.RoomTagOfflineInfo")
/* loaded from: classes51.dex */
public final class ECV2RoomTagOfflineInfo implements InterfaceC2508409lX {
    public static final C2555609t9 Companion = new Object() { // from class: X.09t9
    };
    public static final InterfaceC21248117ym<ECV2RoomTagOfflineInfo> META;
    public static final InterfaceC21252217zR meta_tag_type;
    public static final InterfaceC21252217zR meta_user_toast;
    public transient FlexDataNode dataNode;

    @SerializedName("tag_type")
    public long tagType;

    @SerializedName("user_toast")
    public String userToast;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2RoomTagOfflineInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ECV2RoomTagOfflineInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09t9] */
    static {
        C21247917yk c21247917yk = new C21247917yk("tag_type", 1, C0A2Z.LIZJ, null);
        meta_tag_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user_toast", 2, C260390A2g.LIZJ, null);
        meta_user_toast = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2RoomTagOfflineInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.RoomTagOfflineInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ECV2RoomTagOfflineInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
