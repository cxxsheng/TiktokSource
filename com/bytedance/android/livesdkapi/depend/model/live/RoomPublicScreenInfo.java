package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AFP;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class RoomPublicScreenInfo implements InterfaceC2508409lX {
    public static final C0AFP Companion = new C0AFP();
    public static final InterfaceC21248117ym<RoomPublicScreenInfo> META;
    public static final InterfaceC21252217zR meta_attachments;
    public static final InterfaceC21252217zR meta_background_color;
    public static final InterfaceC21252217zR meta_long_press_color;

    @SerializedName("attachments")
    public RoomPublicScreenAttachments attachments;

    @SerializedName("background_color")
    public String backgroundColor;
    public transient FlexDataNode dataNode;

    @SerializedName("long_press_color")
    public String longPressColor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomPublicScreenInfo(ProtoReader reader) {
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

    public static final Type meta_attachments$_anonymous_() {
        RoomPublicScreenAttachments.Companion.getClass();
        return RoomPublicScreenAttachments.META;
    }

    public RoomPublicScreenInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("attachments", 1, new C21247617yh("webcast.data.RoomPublicScreenAttachments"), new AObjectS15S0000000_5(408));
        meta_attachments = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("background_color", 2, c260390A2g, null);
        meta_background_color = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("long_press_color", 3, c260390A2g, null);
        meta_long_press_color = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomPublicScreenInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomPublicScreenInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(RoomPublicScreenInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
