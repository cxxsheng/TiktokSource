package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AO2;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ActivityRoomSkinInfo__ProtoDecoder implements IProtoDecoder<ActivityRoomSkinInfo> {
    public static final C0AO2 Companion;
    public static final InterfaceC21248117ym<ActivityRoomSkinInfo> META;
    public static final InterfaceC21252217zR meta_horizontal_screen;
    public static final InterfaceC21252217zR meta_vertical_screen;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_horizontal_screen$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_vertical_screen$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    static {
        C0AO2 c0ao2 = new C0AO2();
        Companion = c0ao2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("vertical_screen", 1, new C1607300ror(c260330A2a, new C21247617yh("webcast.data.Image")), new AObjectS15S0000000_5(357));
        meta_vertical_screen = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("horizontal_screen", 2, new C1607300ror(c260330A2a, new C21247617yh("webcast.data.Image")), new AObjectS15S0000000_5(359));
        meta_horizontal_screen = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        ActivityRoomSkinInfo__ProtoDecoder$Companion$META$1 activityRoomSkinInfo__ProtoDecoder$Companion$META$1 = new ActivityRoomSkinInfo__ProtoDecoder$Companion$META$1(c0ao2);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ActivityRoomSkinInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ActivityRoomSkinInfo.class, c21247617yh, arrayList, activityRoomSkinInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ActivityRoomSkinInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AO2.LIZ(flexDataNode);
    }
}
