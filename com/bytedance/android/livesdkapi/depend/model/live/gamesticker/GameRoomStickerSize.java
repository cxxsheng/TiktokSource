package com.bytedance.android.livesdkapi.depend.model.live.gamesticker;

import X.C0A2Z;
import X.C0AFQ;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GameRoomStickerSize implements InterfaceC2508409lX {
    public static final C0AFQ Companion = new C0AFQ();
    public static final InterfaceC21248117ym<GameRoomStickerSize> META;
    public static final InterfaceC21252217zR meta_height;
    public static final InterfaceC21252217zR meta_width;

    @SerializedName("height")
    public int _height;

    @SerializedName("width")
    public int _width;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameRoomStickerSize(ProtoReader reader) {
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

    public final int getHeight() {
        return this._height;
    }

    public final int getWidth() {
        return this._width;
    }

    public final int get_height() {
        return this._height;
    }

    public final int get_width() {
        return this._width;
    }

    public final void setHeight(int i) {
        this._height = i;
    }

    public final void setWidth(int i) {
        this._width = i;
    }

    public final void set_height(int i) {
        this._height = i;
    }

    public final void set_width(int i) {
        this._width = i;
    }

    public GameRoomStickerSize() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameRoomStickerSize(width=");
        sb.append(getWidth());
        sb.append(", height=");
        sb.append(getHeight());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("width", 1, c0a2z, null);
        meta_width = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("height", 2, c0a2z, null);
        meta_height = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameRoomStickerSize.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GameRoomStickerSize");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(GameRoomStickerSize.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
