package com.bytedance.android.livesdkapi.depend.model.broadcast;

import X.C0AEP;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.anchor.GetRoomClipStickerResponse.Data")
/* loaded from: classes51.dex */
public final class RoomClipStickerData implements InterfaceC2508409lX {
    public static final C0AEP Companion = new C0AEP();
    public static final InterfaceC21248117ym<RoomClipStickerData> META;
    public static final InterfaceC21252217zR meta_room_clip_sticker;

    @SerializedName("room_clip_sticker")
    public AnchorVideoSticker _anchorVideoSticker;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomClipStickerData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final AnchorVideoSticker getAnchorVideoSticker() {
        return this._anchorVideoSticker;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final AnchorVideoSticker get_anchorVideoSticker() {
        return this._anchorVideoSticker;
    }

    public final void setAnchorVideoSticker(AnchorVideoSticker anchorVideoSticker) {
        this._anchorVideoSticker = anchorVideoSticker;
    }

    public final void set_anchorVideoSticker(AnchorVideoSticker anchorVideoSticker) {
        this._anchorVideoSticker = anchorVideoSticker;
    }

    public RoomClipStickerData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("room_clip_sticker", 1, new C21247617yh("webcast.api.anchor.VideoSticker"), AFLambdaS301S0000000_5.get$arr$(2491));
        meta_room_clip_sticker = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomClipStickerData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.anchor.GetRoomClipStickerResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(RoomClipStickerData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
