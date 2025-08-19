package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0AF7;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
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

@ProtoMessage("webcast.data.PreviewExposeData.EtData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class PreviewEtData extends FlexModelBase<IPreviewEtData> implements IPreviewEtData, InterfaceC2508409lX, C07WH {
    public static final C0AF7 Companion = new C0AF7();
    public static final InterfaceC21248117ym<PreviewEtData> META;
    public static final InterfaceC21252217zR meta_type_enter_room;
    public static final InterfaceC21252217zR meta_type_first_room_mob_params;
    public static final InterfaceC21252217zR meta_type_first_room_params;
    public static final InterfaceC21252217zR meta_type_first_show_room_params;
    public static final InterfaceC21252217zR meta_type_mob_params;
    public static final InterfaceC21252217zR meta_type_params;

    @SerializedName("type_enter_room")
    public String enterRoom;

    @SerializedName("type_first_room_mob_params")
    public String firstRoomMobParams;

    @SerializedName("type_first_room_params")
    public String firstRoomParams;

    @SerializedName("type_first_show_room_params")
    public String firstShowRoomParams;

    @SerializedName("type_mob_params")
    public String mobParams;

    @SerializedName("type_params")
    public String params;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewEtData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewEtData
    public String getEnterRoom() {
        return (String) getDataNode().get(meta_type_enter_room, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewEtData
    public String getFirstRoomMobParams() {
        return (String) getDataNode().get(meta_type_first_room_mob_params, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewEtData
    public String getFirstRoomParams() {
        return (String) getDataNode().get(meta_type_first_room_params, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewEtData
    public String getFirstShowRoomParams() {
        return (String) getDataNode().get(meta_type_first_show_room_params, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewEtData
    public String getMobParams() {
        return (String) getDataNode().get(meta_type_mob_params, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewEtData
    public String getParams() {
        return (String) getDataNode().get(meta_type_params, null);
    }

    public void setEnterRoom(String str) {
        getDataNode().set(meta_type_enter_room, str);
    }

    public void setFirstRoomMobParams(String str) {
        getDataNode().set(meta_type_first_room_mob_params, str);
    }

    public void setFirstRoomParams(String str) {
        getDataNode().set(meta_type_first_room_params, str);
    }

    public void setFirstShowRoomParams(String str) {
        getDataNode().set(meta_type_first_show_room_params, str);
    }

    public void setMobParams(String str) {
        getDataNode().set(meta_type_mob_params, str);
    }

    public void setParams(String str) {
        getDataNode().set(meta_type_params, str);
    }

    public PreviewEtData() {
        super(IPreviewEtData.class);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("type_enter_room", 1, c260390A2g, null);
        meta_type_enter_room = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("type_mob_params", 2, c260390A2g, null);
        meta_type_mob_params = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("type_params", 3, c260390A2g, null);
        meta_type_params = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("type_first_room_params", 4, c260390A2g, null);
        meta_type_first_room_params = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("type_first_room_mob_params", 5, c260390A2g, null);
        meta_type_first_room_mob_params = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("type_first_show_room_params", 6, c260390A2g, null);
        meta_type_first_show_room_params = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreviewEtData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PreviewExposeData.EtData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(PreviewEtData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
