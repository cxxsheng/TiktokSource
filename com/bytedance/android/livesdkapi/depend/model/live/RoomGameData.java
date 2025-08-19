package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C261460A6j;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameRoomSticker;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomGameData extends FlexModelBase<IRoomGameData> implements IRoomGameData, InterfaceC2508409lX, C07WH {
    public static final C261460A6j Companion = new C261460A6j();
    public static final InterfaceC21248117ym<RoomGameData> META;
    public static final InterfaceC21252217zR meta_game_room_sticker;
    public static final InterfaceC21252217zR meta_game_tag_info;
    public static final InterfaceC21252217zR meta_room_game_data_channel_config;
    public static final InterfaceC21252217zR meta_sandwich_border_info;

    @IgnoreProtoFieldCheck
    @SerializedName("game_room_sticker")
    public GameRoomSticker gameRoomSticker;
    public NullableCachedModelProperty<GameRoomSticker> gameRoomStickerDelegate;

    @IgnoreProtoFieldCheck
    @SerializedName("game_tag_info")
    public GameTagInfo gameTagInfo;
    public NullableCachedModelProperty<GameTagInfo> gameTagInfoDelegate;

    @SerializedName("room_game_data_channel_config")
    public RoomGameDataChannelConfig roomGameDataChannelConfig;
    public NullableCachedModelProperty<RoomGameDataChannelConfig> roomGameDataChannelConfigDelegate;

    @IgnoreProtoFieldCheck
    @SerializedName("sandwich_border_info")
    public SandwichBorderInfo sandwichBorderInfo;
    public NullableCachedModelProperty<SandwichBorderInfo> sandwichBorderInfoDelegate;

    public final GameRoomSticker getGameRoomSticker() {
        return this.gameRoomStickerDelegate.getValue();
    }

    public final GameTagInfo getGameTagInfo() {
        return this.gameTagInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomGameData
    public RoomGameDataChannelConfig getRoomGameDataChannelConfig() {
        return this.roomGameDataChannelConfigDelegate.getValue();
    }

    public final SandwichBorderInfo getSandwichBorderInfo() {
        return this.sandwichBorderInfoDelegate.getValue();
    }

    public final void setGameRoomSticker(GameRoomSticker gameRoomSticker) {
        this.gameRoomStickerDelegate.setValue(gameRoomSticker);
    }

    public final void setGameTagInfo(GameTagInfo gameTagInfo) {
        this.gameTagInfoDelegate.setValue(gameTagInfo);
    }

    public void setRoomGameDataChannelConfig(RoomGameDataChannelConfig roomGameDataChannelConfig) {
        this.roomGameDataChannelConfigDelegate.setValue(roomGameDataChannelConfig);
    }

    public final void setSandwichBorderInfo(SandwichBorderInfo sandwichBorderInfo) {
        this.sandwichBorderInfoDelegate.setValue(sandwichBorderInfo);
    }

    public static final Type meta_game_room_sticker$_anonymous_$2() {
        GameRoomSticker.Companion.getClass();
        return GameRoomSticker.META;
    }

    public static final Type meta_game_tag_info$_anonymous_$0() {
        GameTagInfo.Companion.getClass();
        return GameTagInfo.META;
    }

    public static final Type meta_room_game_data_channel_config$_anonymous_() {
        RoomGameDataChannelConfig.Companion.getClass();
        return RoomGameDataChannelConfig.META;
    }

    public static final Type meta_sandwich_border_info$_anonymous_$1() {
        SandwichBorderInfo.Companion.getClass();
        return SandwichBorderInfo.META;
    }

    public final long gameTagId() {
        GameTagInfo gameTagInfo = getGameTagInfo();
        if (gameTagInfo != null) {
            return gameTagInfo.getGameTagId();
        }
        return 0L;
    }

    public final int isGame() {
        GameTagInfo gameTagInfo = getGameTagInfo();
        if (gameTagInfo != null) {
            return gameTagInfo.isGame();
        }
        return 0;
    }

    public RoomGameData() {
        super(IRoomGameData.class);
        this.roomGameDataChannelConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_game_data_channel_config, null);
        this.gameTagInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_game_tag_info, null);
        this.sandwichBorderInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_sandwich_border_info, null);
        this.gameRoomStickerDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_game_room_sticker, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("room_game_data_channel_config", 1, new C21247617yh("webcast.data.RoomGameDataChannelConfig"), new AObjectS15S0000000_5(361));
        meta_room_game_data_channel_config = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("game_tag_info", 2, new C21247617yh("webcast.data.GameTagInfo"), new AObjectS15S0000000_5(363));
        meta_game_tag_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("sandwich_border_info", 3, new C21247617yh("webcast.data.SandwichBorderInfo"), new AObjectS15S0000000_5(366));
        meta_sandwich_border_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("game_room_sticker", 4, new C21247617yh("webcast.data.GameRoomSticker"), new AObjectS15S0000000_5(369));
        meta_game_room_sticker = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomGameData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomGameData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(RoomGameData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomGameData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.roomGameDataChannelConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_game_data_channel_config, null);
        this.gameTagInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_game_tag_info, null);
        this.sandwichBorderInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_sandwich_border_info, null);
        this.gameRoomStickerDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_game_room_sticker, null);
        getDataNode().initWith(reader, META);
    }
}
