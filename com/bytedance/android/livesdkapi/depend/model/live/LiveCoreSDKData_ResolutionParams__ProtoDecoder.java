package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AH5;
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
public final class LiveCoreSDKData_ResolutionParams__ProtoDecoder implements IProtoDecoder<LiveCoreSDKData.ResolutionParams> {
    public static final C0AH5 Companion;
    public static final InterfaceC21248117ym<LiveCoreSDKData.ResolutionParams> META;
    public static final InterfaceC21252217zR meta_default_bitrate;
    public static final InterfaceC21252217zR meta_fps;
    public static final InterfaceC21252217zR meta_height;
    public static final InterfaceC21252217zR meta_max_bitrate;
    public static final InterfaceC21252217zR meta_min_bitrate;
    public static final InterfaceC21252217zR meta_width;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AH5 c0ah5 = new C0AH5();
        Companion = c0ah5;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("height", 2, c0a2z, null);
        meta_height = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("fps", 6, c0a2z, null);
        meta_fps = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("min_bitrate", 4, c0a2z, null);
        meta_min_bitrate = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("default_bitrate", 3, c0a2z, null);
        meta_default_bitrate = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("width", 1, c0a2z, null);
        meta_width = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("max_bitrate", 5, c0a2z, null);
        meta_max_bitrate = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk4, c21247917yk6, c21247917yk3, c21247917yk};
        LiveCoreSDKData_ResolutionParams__ProtoDecoder$Companion$META$1 liveCoreSDKData_ResolutionParams__ProtoDecoder$Companion$META$1 = new LiveCoreSDKData_ResolutionParams__ProtoDecoder$Companion$META$1(c0ah5);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PushData.ResolutionParams");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LiveCoreSDKData.ResolutionParams.class, c21247617yh, arrayList, arrayList2, liveCoreSDKData_ResolutionParams__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LiveCoreSDKData.ResolutionParams decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AH5.LIZ(flexDataNode);
    }
}
