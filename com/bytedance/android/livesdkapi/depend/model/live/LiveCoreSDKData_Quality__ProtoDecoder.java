package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AHC;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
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
public final class LiveCoreSDKData_Quality__ProtoDecoder implements IProtoDecoder<LiveCoreSDKData.Quality> {
    public static final C0AHC Companion;
    public static final InterfaceC21248117ym<LiveCoreSDKData.Quality> META;
    public static final InterfaceC21252217zR meta_additional_content;
    public static final InterfaceC21252217zR meta_disable;
    public static final InterfaceC21252217zR meta_fps;
    public static final InterfaceC21252217zR meta_level;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_resolution;
    public static final InterfaceC21252217zR meta_sdk_key;
    public static final InterfaceC21252217zR meta_v_codec;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AHC c0ahc = new C0AHC();
        Companion = c0ahc;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("sdk_key", 2, c260390A2g, null);
        meta_sdk_key = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("fps", 8, c260330A2a, null);
        meta_fps = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("v_codec", 3, c260390A2g, null);
        meta_v_codec = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("resolution", 4, c260390A2g, null);
        meta_resolution = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("additional_content", 7, c260390A2g, null);
        meta_additional_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("level", 5, c260330A2a, null);
        meta_level = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("name", 1, c260390A2g, null);
        meta_name = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("disable", 9, c260330A2a, null);
        meta_disable = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk8, c21247917yk2, c21247917yk7, c21247917yk, c21247917yk4, c21247917yk5, c21247917yk3};
        LiveCoreSDKData_Quality__ProtoDecoder$Companion$META$1 liveCoreSDKData_Quality__ProtoDecoder$Companion$META$1 = new LiveCoreSDKData_Quality__ProtoDecoder$Companion$META$1(c0ahc);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Options.Quality");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(LiveCoreSDKData.Quality.class, c21247617yh, arrayList, arrayList2, liveCoreSDKData_Quality__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LiveCoreSDKData.Quality decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AHC.LIZ(flexDataNode);
    }
}
