package com.bytedance.android.livesdkapi.depend.message;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C263580AEn;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.BaseStreamLiveMessage;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameRoomStickerSize;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.live.sdk.message.stream.IStreamMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GameRoomStickerOprMessage extends BaseStreamLiveMessage implements InterfaceC2508409lX {
    public static final C263580AEn Companion = new C263580AEn();
    public static final InterfaceC21248117ym<GameRoomStickerOprMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_data;
    public static final InterfaceC21252217zR meta_data_digest;
    public static final InterfaceC21252217zR meta_game_id;
    public static final InterfaceC21252217zR meta_opr_type;
    public static final InterfaceC21252217zR meta_record_id;
    public static final InterfaceC21252217zR meta_sticker_size;
    public static final InterfaceC21252217zR meta_sticker_type;
    public static final InterfaceC21252217zR meta_sticker_url;

    @SerializedName("game_id")
    public String _gameId;

    @SerializedName("opr_type")
    public int _oprType;

    @SerializedName("record_id")
    public String _recordId;

    @SerializedName("data")
    public String _stickerData;

    @SerializedName("data_digest")
    public String _stickerDigest;

    @SerializedName("sticker_size")
    public GameRoomStickerSize _stickerSize;

    @SerializedName("sticker_type")
    public int _stickerType;

    @SerializedName("sticker_url")
    public String _stickerUrl;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getGameId() {
        return this._gameId;
    }

    public final int getOprType() {
        return this._oprType;
    }

    public final String getRecordId() {
        return this._recordId;
    }

    public final String getStickerData() {
        return this._stickerData;
    }

    public final String getStickerDigest() {
        return this._stickerDigest;
    }

    public final GameRoomStickerSize getStickerSize() {
        return this._stickerSize;
    }

    public final int getStickerType() {
        return this._stickerType;
    }

    public final String getStickerUrl() {
        return this._stickerUrl;
    }

    public final String get_gameId() {
        return this._gameId;
    }

    public final int get_oprType() {
        return this._oprType;
    }

    public final String get_recordId() {
        return this._recordId;
    }

    public final String get_stickerData() {
        return this._stickerData;
    }

    public final String get_stickerDigest() {
        return this._stickerDigest;
    }

    public final GameRoomStickerSize get_stickerSize() {
        return this._stickerSize;
    }

    public final int get_stickerType() {
        return this._stickerType;
    }

    public final String get_stickerUrl() {
        return this._stickerUrl;
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessage
    public boolean isStreamMessage() {
        return true;
    }

    public final void setGameId(String str) {
        this._gameId = str;
    }

    public final void setOprType(int i) {
        this._oprType = i;
    }

    public final void setRecordId(String str) {
        this._recordId = str;
    }

    public final void setStickerData(String str) {
        this._stickerData = str;
    }

    public final void setStickerDigest(String str) {
        this._stickerDigest = str;
    }

    public final void setStickerSize(GameRoomStickerSize gameRoomStickerSize) {
        this._stickerSize = gameRoomStickerSize;
    }

    public final void setStickerType(int i) {
        this._stickerType = i;
    }

    public final void setStickerUrl(String str) {
        this._stickerUrl = str;
    }

    public final void set_gameId(String str) {
        this._gameId = str;
    }

    public final void set_oprType(int i) {
        this._oprType = i;
    }

    public final void set_recordId(String str) {
        this._recordId = str;
    }

    public final void set_stickerData(String str) {
        this._stickerData = str;
    }

    public final void set_stickerDigest(String str) {
        this._stickerDigest = str;
    }

    public final void set_stickerSize(GameRoomStickerSize gameRoomStickerSize) {
        this._stickerSize = gameRoomStickerSize;
    }

    public final void set_stickerType(int i) {
        this._stickerType = i;
    }

    public final void set_stickerUrl(String str) {
        this._stickerUrl = str;
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessage
    public IStreamMessage.DelayMode getDelayMode() {
        return IStreamMessage.DelayMode.DEFAULT;
    }

    public GameRoomStickerOprMessage() {
        this.type = MessageType.GAME_ROOM_STICKER_OPR_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._stickerData = "";
        this._stickerDigest = "";
        this._stickerUrl = "";
        this._recordId = "";
        this._gameId = "";
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("opr_type", 2, c260330A2a, null);
        meta_opr_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("sticker_type", 3, c260330A2a, null);
        meta_sticker_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("sticker_size", 4, new C21247617yh("webcast.im.GameRoomStickerSize"), AFLambdaS301S0000000_5.get$arr$(2419));
        meta_sticker_size = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("data", 5, c260390A2g, null);
        meta_data = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("data_digest", 6, c260390A2g, null);
        meta_data_digest = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("sticker_url", 7, c260390A2g, null);
        meta_sticker_url = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("record_id", 8, c260390A2g, null);
        meta_record_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("game_id", 10, c260390A2g, null);
        meta_game_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2418));
        meta_common = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk3, c21247917yk5, c21247917yk4, c21247917yk9, c21247917yk6, c21247917yk2, c21247917yk, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameRoomStickerOprMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GameRoomStickerOprMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(GameRoomStickerOprMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameRoomStickerOprMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.GAME_ROOM_STICKER_OPR_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._stickerData = "";
        this._stickerDigest = "";
        this._stickerUrl = "";
        this._recordId = "";
        this._gameId = "";
        getDataNode().initWith(reader, META);
    }
}
