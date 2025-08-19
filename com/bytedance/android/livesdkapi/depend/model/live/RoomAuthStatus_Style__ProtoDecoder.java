package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2384351IFi;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class RoomAuthStatus_Style__ProtoDecoder implements IProtoDecoder<RoomAuthStatus.Style> {
    public static final C2384351IFi Companion;
    public static final InterfaceC21248117ym<RoomAuthStatus.Style> META;
    public static final InterfaceC21252217zR meta_AnchorSwitch;
    public static final InterfaceC21252217zR meta_AnchorSwitchForPaidLive;
    public static final InterfaceC21252217zR meta_Content;
    public static final InterfaceC21252217zR meta_ContentForPaidLive;
    public static final InterfaceC21252217zR meta_SwitchStatusAnchorTipMsg;
    public static final InterfaceC21252217zR meta_SwitchStatusTipMsg;
    public static final InterfaceC21252217zR meta_UnableStyle;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C2384351IFi c2384351IFi = new C2384351IFi();
        Companion = c2384351IFi;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("AnchorSwitchForPaidLive", 7, c260330A2a, null);
        meta_AnchorSwitchForPaidLive = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("SwitchStatusTipMsg", 5, c260390A2g, null);
        meta_SwitchStatusTipMsg = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("Content", 2, c260390A2g, null);
        meta_Content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("ContentForPaidLive", 8, c260390A2g, null);
        meta_ContentForPaidLive = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("SwitchStatusAnchorTipMsg", 6, c260390A2g, null);
        meta_SwitchStatusAnchorTipMsg = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("UnableStyle", 1, c260330A2a, null);
        meta_UnableStyle = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("AnchorSwitch", 4, c260330A2a, null);
        meta_AnchorSwitch = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk5, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk, c21247917yk6};
        RoomAuthStatus_Style__ProtoDecoder$Companion$META$1 roomAuthStatus_Style__ProtoDecoder$Companion$META$1 = new RoomAuthStatus_Style__ProtoDecoder$Companion$META$1(c2384351IFi);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomAuthStatus.RoomAuthSpecialStyle.Style");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(RoomAuthStatus.Style.class, c21247617yh, arrayList, arrayList2, roomAuthStatus_Style__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomAuthStatus.Style decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384351IFi.LIZ(flexDataNode);
    }
}
