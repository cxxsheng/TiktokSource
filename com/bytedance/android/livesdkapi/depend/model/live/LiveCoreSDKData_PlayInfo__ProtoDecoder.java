package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AGN;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiveCoreSDKData_PlayInfo__ProtoDecoder implements IProtoDecoder<LiveCoreSDKData.PlayInfo> {
    public static final C0AGN Companion;
    public static final InterfaceC21248117ym<LiveCoreSDKData.PlayInfo> META;
    public static final InterfaceC21252217zR meta_quality_name;
    public static final InterfaceC21252217zR meta_url;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AGN c0agn = new C0AGN();
        Companion = c0agn;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("url", 1, c260390A2g, null);
        meta_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("quality_name", 2, c260390A2g, null);
        meta_quality_name = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        LiveCoreSDKData_PlayInfo__ProtoDecoder$Companion$META$1 liveCoreSDKData_PlayInfo__ProtoDecoder$Companion$META$1 = new LiveCoreSDKData_PlayInfo__ProtoDecoder$Companion$META$1(c0agn);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.PlayInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LiveCoreSDKData.PlayInfo.class, c21247617yh, arrayList, arrayList2, liveCoreSDKData_PlayInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LiveCoreSDKData.PlayInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AGN.LIZ(flexDataNode);
    }
}
