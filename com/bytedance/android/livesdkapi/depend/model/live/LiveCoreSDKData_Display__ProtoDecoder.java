package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AHB;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiveCoreSDKData_Display__ProtoDecoder implements IProtoDecoder<LiveCoreSDKData.Display> {
    public static final C0AHB Companion;
    public static final InterfaceC21248117ym<LiveCoreSDKData.Display> META;
    public static final InterfaceC21252217zR meta_scale_height;
    public static final InterfaceC21252217zR meta_scale_width;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AHB c0ahb = new C0AHB();
        Companion = c0ahb;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("scale_width", 1, c0a2z, null);
        meta_scale_width = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("scale_height", 2, c0a2z, null);
        meta_scale_height = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        LiveCoreSDKData_Display__ProtoDecoder$Companion$META$1 liveCoreSDKData_Display__ProtoDecoder$Companion$META$1 = new LiveCoreSDKData_Display__ProtoDecoder$Companion$META$1(c0ahb);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Display");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LiveCoreSDKData.Display.class, c21247617yh, arrayList, arrayList2, liveCoreSDKData_Display__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LiveCoreSDKData.Display decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AHB.LIZ(flexDataNode);
    }
}
