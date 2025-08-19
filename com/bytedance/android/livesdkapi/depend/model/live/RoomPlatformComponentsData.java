package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0AFG;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.RoomPlatformComponentsData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomPlatformComponentsData extends FlexModelBase<IRoomPlatformComponentsData> implements IRoomPlatformComponentsData, InterfaceC2508409lX, C07WH {
    public static final C0AFG Companion = new C0AFG();
    public static final InterfaceC21248117ym<RoomPlatformComponentsData> META;
    public static final InterfaceC21252217zR meta_full_video_btn;
    public static final InterfaceC21252217zR meta_public_screen_info;
    public static final InterfaceC21252217zR meta_room_avator;
    public static final InterfaceC21252217zR meta_room_count;
    public static final InterfaceC21252217zR meta_room_title;
    public static final InterfaceC21252217zR meta_share_component_info;

    @SerializedName("full_video_btn")
    public final RoomFullVideoBtn fullVideoBtn;
    public NullableCachedModelProperty<RoomFullVideoBtn> fullVideoBtnDelegate;

    @SerializedName("public_screen_info")
    public RoomPublicScreenInfo publicScreenInfo;
    public NullableCachedModelProperty<RoomPublicScreenInfo> publicScreenInfoDelegate;

    @SerializedName("room_avator")
    public final RoomAvator roomAvator;
    public NullableCachedModelProperty<RoomAvator> roomAvatorDelegate;

    @SerializedName("room_count")
    public final RoomViewStats roomCount;
    public NullableCachedModelProperty<RoomViewStats> roomCountDelegate;

    @SerializedName("room_title")
    public RoomTitle roomTitle;
    public NullableCachedModelProperty<RoomTitle> roomTitleDelegate;

    @SerializedName("share_component_info")
    public ShareComponentInfo shareComponentInfo;
    public NullableCachedModelProperty<ShareComponentInfo> shareComponentInfoDelegate;

    public final RoomFullVideoBtn getFullVideoBtn() {
        return this.fullVideoBtnDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomPlatformComponentsData
    public RoomPublicScreenInfo getPublicScreenInfo() {
        return this.publicScreenInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomPlatformComponentsData
    public RoomAvator getRoomAvator() {
        return this.roomAvatorDelegate.getValue();
    }

    public final RoomViewStats getRoomCount() {
        return this.roomCountDelegate.getValue();
    }

    public final RoomTitle getRoomTitle() {
        return this.roomTitleDelegate.getValue();
    }

    public final ShareComponentInfo getShareComponentInfo() {
        return this.shareComponentInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomPlatformComponentsData
    public void setPublicScreenInfo(RoomPublicScreenInfo roomPublicScreenInfo) {
        this.publicScreenInfoDelegate.setValue(roomPublicScreenInfo);
    }

    public final void setRoomTitle(RoomTitle roomTitle) {
        this.roomTitleDelegate.setValue(roomTitle);
    }

    public final void setShareComponentInfo(ShareComponentInfo shareComponentInfo) {
        this.shareComponentInfoDelegate.setValue(shareComponentInfo);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("room_title", 1, new C21247617yh("webcast.data.RoomTitle"), AFLambdaS301S0000000_5.get$arr$(2695));
        meta_room_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_count", 2, new C21247617yh("webcast.data.RoomViewStats"), AFLambdaS301S0000000_5.get$arr$(2694));
        meta_room_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("room_avator", 3, new C21247617yh("webcast.data.RoomAvator"), AFLambdaS301S0000000_5.get$arr$(2693));
        meta_room_avator = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("public_screen_info", 4, new C21247617yh("webcast.data.RoomPublicScreenInfo"), AFLambdaS301S0000000_5.get$arr$(2692));
        meta_public_screen_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("full_video_btn", 5, new C21247617yh("webcast.data.RoomFullVideoBTN"), AFLambdaS301S0000000_5.get$arr$(2691));
        meta_full_video_btn = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("share_component_info", 8, new C21247617yh("webcast.data.ShareComponentInfo"), AFLambdaS301S0000000_5.get$arr$(2696));
        meta_share_component_info = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk6, c21247917yk4, c21247917yk, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomPlatformComponentsData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomPlatformComponentsData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(RoomPlatformComponentsData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public RoomPlatformComponentsData() {
        super(IRoomPlatformComponentsData.class);
        this.roomTitleDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_title, null);
        this.roomCountDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_count, null);
        this.roomAvatorDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_avator, null);
        this.publicScreenInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_public_screen_info, null);
        this.fullVideoBtnDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_full_video_btn, null);
        this.shareComponentInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_share_component_info, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomPlatformComponentsData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.roomTitleDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_title, null);
        this.roomCountDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_count, null);
        this.roomAvatorDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_avator, null);
        this.publicScreenInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_public_screen_info, null);
        this.fullVideoBtnDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_full_video_btn, null);
        this.shareComponentInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_share_component_info, null);
        getDataNode().initWith(reader, META);
    }
}
