package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0AFI;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.RoomSpecificSceneTypeInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomSpecificSceneTypeInfo extends FlexModelBase<IRoomSpecificSceneTypeInfo> implements IRoomSpecificSceneTypeInfo, InterfaceC2508409lX, C07WH {
    public static final C0AFI Companion = new C0AFI();
    public static final InterfaceC21248117ym<RoomSpecificSceneTypeInfo> META;
    public static final InterfaceC21252217zR meta_commentary_type;
    public static final InterfaceC21252217zR meta_is_lasted_goods_room;
    public static final InterfaceC21252217zR meta_is_life;
    public static final InterfaceC21252217zR meta_is_sub_orientation_vertical_room;
    public static final InterfaceC21252217zR meta_is_union_live_room;

    @SerializedName("commentary_type")
    public boolean isCommentaryRoom;

    @SerializedName("is_sub_orientation_vertical_room")
    public int isLandscapeVerticalRoom;

    @SerializedName("is_lasted_goods_room")
    public Integer isLastedGoodsRoom;

    @SerializedName("is_life")
    public boolean isLife;

    @SerializedName("is_union_live_room")
    public boolean isUnionLiveRoom;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomSpecificSceneTypeInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    private final Integer isLastedGoodsRoom() {
        return (Integer) getDataNode().get(meta_is_lasted_goods_room, 0);
    }

    private final void setLastedGoodsRoom(Integer num) {
        getDataNode().set(meta_is_lasted_goods_room, num);
    }

    public final boolean isCommentaryRoom() {
        return ((Boolean) getDataNode().get(meta_commentary_type, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo
    public int isLandscapeVerticalRoom() {
        return ((Integer) getDataNode().get(meta_is_sub_orientation_vertical_room, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo
    public boolean isLife() {
        return ((Boolean) getDataNode().get(meta_is_life, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo
    public boolean isUnionLiveRoom() {
        return ((Boolean) getDataNode().get(meta_is_union_live_room, Boolean.FALSE)).booleanValue();
    }

    public final void setCommentaryRoom(boolean z) {
        getDataNode().set(meta_commentary_type, Boolean.valueOf(z));
    }

    public void setLandscapeVerticalRoom(int i) {
        getDataNode().set(meta_is_sub_orientation_vertical_room, Integer.valueOf(i));
    }

    public void setLife(boolean z) {
        getDataNode().set(meta_is_life, Boolean.valueOf(z));
    }

    public void setUnionLiveRoom(boolean z) {
        getDataNode().set(meta_is_union_live_room, Boolean.valueOf(z));
    }

    public RoomSpecificSceneTypeInfo() {
        super(IRoomSpecificSceneTypeInfo.class);
    }

    public final boolean isLandscapeVertical() {
        if (isLandscapeVerticalRoom() == 1) {
            return true;
        }
        return false;
    }

    public final boolean getIsLastedGoodsRoom() {
        Integer numIsLastedGoodsRoom = isLastedGoodsRoom();
        if (numIsLastedGoodsRoom == null) {
            return false;
        }
        numIsLastedGoodsRoom.intValue();
        Integer numIsLastedGoodsRoom2 = isLastedGoodsRoom();
        if (numIsLastedGoodsRoom2 == null || numIsLastedGoodsRoom2.intValue() != 1) {
            return false;
        }
        return true;
    }

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("is_union_live_room", 1, c260360A2d, null);
        meta_is_union_live_room = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("is_life", 2, c260360A2d, null);
        meta_is_life = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("is_lasted_goods_room", 4, c260330A2a, null);
        meta_is_lasted_goods_room = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("commentary_type", 6, c260360A2d, null);
        meta_commentary_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("is_sub_orientation_vertical_room", 7, c260330A2a, null);
        meta_is_sub_orientation_vertical_room = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk5, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomSpecificSceneTypeInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomSpecificSceneTypeInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(RoomSpecificSceneTypeInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
