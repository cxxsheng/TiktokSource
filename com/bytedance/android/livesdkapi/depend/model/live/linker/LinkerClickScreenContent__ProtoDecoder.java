package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C0ANG;
import X.C0ANH;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerClickScreenContent__ProtoDecoder implements IProtoDecoder<C0ANH> {
    public static final C0ANG Companion;
    public static final InterfaceC21248117ym<C0ANH> META;
    public static final InterfaceC21252217zR meta_avatar_medium;
    public static final InterfaceC21252217zR meta_device_height;
    public static final InterfaceC21252217zR meta_device_width;
    public static final InterfaceC21252217zR meta_from_user_id;
    public static final InterfaceC21252217zR meta_point_x;
    public static final InterfaceC21252217zR meta_point_y;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ANG c0ang = new C0ANG();
        Companion = c0ang;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("from_user_id", 5, c0a2z, null);
        meta_from_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("device_width", 1, c0a2z, null);
        meta_device_width = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("device_height", 2, c0a2z, null);
        meta_device_height = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("point_x", 3, c0a2z, null);
        meta_point_x = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("point_y", 4, c0a2z, null);
        meta_point_y = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("avatar_medium", 6, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3038));
        meta_avatar_medium = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk4, c21247917yk};
        LinkerClickScreenContent__ProtoDecoder$Companion$META$1 linkerClickScreenContent__ProtoDecoder$Companion$META$1 = new LinkerClickScreenContent__ProtoDecoder$Companion$META$1(c0ang);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerClickScreenContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C0ANH.class, c21247617yh, arrayList, linkerClickScreenContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ANH decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ANG.LIZ(flexDataNode);
    }
}
