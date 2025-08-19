package com.bytedance.android.livesdkapi.eventbus;

import X.C0A2Z;
import X.C0ALV;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.StickerInfo")
/* loaded from: classes51.dex */
public final class StickerInfo implements InterfaceC2508409lX {
    public static final C0ALV Companion = new C0ALV();
    public static final InterfaceC21248117ym<StickerInfo> META;
    public static final InterfaceC21252217zR meta_effect_id;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_is_rendering;
    public static final InterfaceC21252217zR meta_use;
    public transient FlexDataNode dataNode;

    @SerializedName("effect_id")
    public long effectID;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("is_rendering")
    public boolean isRendering;

    @SerializedName("use")
    public boolean use;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public StickerInfo() {
        this.extra = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("effect_id", 1, C0A2Z.LIZJ, null);
        meta_effect_id = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("use", 2, c260360A2d, null);
        meta_use = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("is_rendering", 3, c260360A2d, null);
        meta_is_rendering = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_EXTRA, 4, C260390A2g.LIZJ, null);
        meta_extra = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(StickerInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StickerInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(StickerInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickerInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.extra = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
