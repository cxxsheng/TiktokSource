package com.bytedance.android.livesdkapi.eventbus;

import X.C0A7Q;
import X.C1607300ror;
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
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.InteractEffectSyncData")
/* loaded from: classes51.dex */
public final class InteractEffectSyncData implements InterfaceC2508409lX {
    public static final C0A7Q Companion = new C0A7Q();
    public static final InterfaceC21248117ym<InteractEffectSyncData> META;
    public static final InterfaceC21252217zR meta_anchor_id;
    public static final InterfaceC21252217zR meta_anchor_stickers;
    public static final InterfaceC21252217zR meta_room_id;

    @SerializedName("anchor_id")
    public String anchorID;
    public transient FlexDataNode dataNode;

    @SerializedName("room_id")
    public String roomID;

    @SerializedName("anchor_stickers")
    public Map<String, StickerInfoList> stickerInfoMap;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public InteractEffectSyncData() {
        this.anchorID = "";
        this.roomID = "";
        this.stickerInfoMap = MapsKt__MapsKt.emptyMap();
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("anchor_id", 1, c260390A2g, null);
        meta_anchor_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_id", 2, c260390A2g, null);
        meta_room_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("anchor_stickers", 3, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.Stickers")), AFLambdaS301S0000000_5.get$arr$(3176));
        meta_anchor_stickers = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractEffectSyncData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.InteractEffectSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(InteractEffectSyncData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractEffectSyncData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.anchorID = "";
        this.roomID = "";
        this.stickerInfoMap = MapsKt__MapsKt.emptyMap();
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
