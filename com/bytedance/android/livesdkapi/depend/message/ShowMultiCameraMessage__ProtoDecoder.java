package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C0ACC;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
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
public final class ShowMultiCameraMessage__ProtoDecoder implements IProtoDecoder<ShowMultiCameraMessage> {
    public static final C0ACC Companion;
    public static final InterfaceC21248117ym<ShowMultiCameraMessage> META;
    public static final InterfaceC21252217zR meta_camera_infos;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_randomly_break_up_time;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0ACC c0acc = new C0ACC();
        Companion = c0acc;
        C21247917yk c21247917yk = new C21247917yk("camera_infos", 2, new C1607280rop(new C21247617yh("webcast.data.VSCameraInfo")), AFLambdaS301S0000000_5.get$arr$(2453));
        meta_camera_infos = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("randomly_break_up_time", 3, C0A2Z.LIZJ, null);
        meta_randomly_break_up_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2454));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        ShowMultiCameraMessage__ProtoDecoder$Companion$META$1 showMultiCameraMessage__ProtoDecoder$Companion$META$1 = new ShowMultiCameraMessage__ProtoDecoder$Companion$META$1(c0acc);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ShowMultiCameraChangeMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(ShowMultiCameraMessage.class, c21247617yh, arrayList, arrayList2, showMultiCameraMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ShowMultiCameraMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ACC.LIZ(flexDataNode);
    }
}
