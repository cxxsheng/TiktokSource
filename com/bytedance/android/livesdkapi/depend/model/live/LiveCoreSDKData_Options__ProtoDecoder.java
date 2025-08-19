package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AHA;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiveCoreSDKData_Options__ProtoDecoder implements IProtoDecoder<LiveCoreSDKData.Options> {
    public static final C0AHA Companion;
    public static final InterfaceC21248117ym<LiveCoreSDKData.Options> META;
    public static final InterfaceC21252217zR meta_default_quality;
    public static final InterfaceC21252217zR meta_qualities;
    public static final InterfaceC21252217zR meta_vpass_default;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AHA c0aha = new C0AHA();
        Companion = c0aha;
        C21247917yk c21247917yk = new C21247917yk("qualities", 2, new C1607280rop(new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Options.Quality")), AFLambdaS301S0000000_5.get$arr$(2563));
        meta_qualities = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("vpass_default", 3, C260360A2d.LIZJ, null);
        meta_vpass_default = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("default_quality", 1, new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Options.Quality"), AFLambdaS301S0000000_5.get$arr$(2562));
        meta_default_quality = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        LiveCoreSDKData_Options__ProtoDecoder$Companion$META$1 liveCoreSDKData_Options__ProtoDecoder$Companion$META$1 = new LiveCoreSDKData_Options__ProtoDecoder$Companion$META$1(c0aha);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Options");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LiveCoreSDKData.Options.class, c21247617yh, arrayList, arrayList2, liveCoreSDKData_Options__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LiveCoreSDKData.Options decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AHA.LIZ(flexDataNode);
    }
}
