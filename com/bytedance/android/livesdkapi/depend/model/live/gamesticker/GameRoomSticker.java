package com.bytedance.android.livesdkapi.depend.model.live.gamesticker;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2580409x9;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GameRoomSticker implements InterfaceC2508409lX {
    public static final C2580409x9 Companion = new C2580409x9();
    public static final InterfaceC21248117ym<GameRoomSticker> META;
    public static final InterfaceC21252217zR meta_need_render_sticker_list;
    public static final InterfaceC21252217zR meta_need_render_sticker_type;

    @SerializedName("need_render_sticker_type")
    public int _stickerType;

    @SerializedName("need_render_sticker_list")
    public List<Long> _stickerTypeList;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final int getStickerType() {
        return this._stickerType;
    }

    public final List<Long> getStickerTypeList() {
        return this._stickerTypeList;
    }

    public final int get_stickerType() {
        return this._stickerType;
    }

    public final List<Long> get_stickerTypeList() {
        return this._stickerTypeList;
    }

    public final void set_stickerType(int i) {
        this._stickerType = i;
    }

    public final void set_stickerTypeList(List<Long> list) {
        this._stickerTypeList = list;
    }

    public GameRoomSticker() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._stickerTypeList = CollectionsKt__CollectionsKt.emptyList();
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("need_render_sticker_type", 1, c0a2z, null);
        meta_need_render_sticker_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("need_render_sticker_list", 2, new C1607280rop(c0a2z), null);
        meta_need_render_sticker_list = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameRoomSticker.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GameRoomSticker");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(GameRoomSticker.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameRoomSticker(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._stickerTypeList = CollectionsKt__CollectionsKt.emptyList();
        getDataNode().initWith(reader, META);
        if (this._stickerTypeList == null) {
            this._stickerTypeList = new ArrayList();
        }
    }
}
