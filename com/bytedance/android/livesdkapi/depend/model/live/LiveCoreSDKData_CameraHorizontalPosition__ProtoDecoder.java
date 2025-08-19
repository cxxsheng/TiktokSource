package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260380A2f;
import X.C264120AGp;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiveCoreSDKData_CameraHorizontalPosition__ProtoDecoder implements IProtoDecoder<LiveCoreSDKData.CameraHorizontalPosition> {
    public static final C264120AGp Companion;
    public static final InterfaceC21248117ym<LiveCoreSDKData.CameraHorizontalPosition> META;
    public static final InterfaceC21252217zR meta_anchor;
    public static final InterfaceC21252217zR meta_h;
    public static final InterfaceC21252217zR meta_w;
    public static final InterfaceC21252217zR meta_x;
    public static final InterfaceC21252217zR meta_y;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C264120AGp c264120AGp = new C264120AGp();
        Companion = c264120AGp;
        C260380A2f c260380A2f = C260380A2f.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("y", 3, c260380A2f, null);
        meta_y = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("x", 2, c260380A2f, null);
        meta_x = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("w", 4, c260380A2f, null);
        meta_w = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("h", 5, c260380A2f, null);
        meta_h = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("anchor", 1, C260330A2a.LIZJ, null);
        meta_anchor = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk2, c21247917yk4, c21247917yk};
        LiveCoreSDKData_CameraHorizontalPosition__ProtoDecoder$Companion$META$1 liveCoreSDKData_CameraHorizontalPosition__ProtoDecoder$Companion$META$1 = new LiveCoreSDKData_CameraHorizontalPosition__ProtoDecoder$Companion$META$1(c264120AGp);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.CameraHorizontalPosition");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(LiveCoreSDKData.CameraHorizontalPosition.class, c21247617yh, arrayList, arrayList2, liveCoreSDKData_CameraHorizontalPosition__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LiveCoreSDKData.CameraHorizontalPosition decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264120AGp.LIZ(flexDataNode);
    }
}
