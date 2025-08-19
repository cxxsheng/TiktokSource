package com.bytedance.android.livesdk.message.model;

import X.C0A01;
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
public final class KtvAtmosphereVideoMessage__ProtoDecoder implements IProtoDecoder<KtvAtmosphereVideoMessage> {
    public static final C0A01 Companion;
    public static final InterfaceC21248117ym<KtvAtmosphereVideoMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_ktv_atmosphere_video_content;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C0A01 c0a01 = new C0A01();
        Companion = c0a01;
        C21247917yk c21247917yk = new C21247917yk("ktv_atmosphere_video_content", 2, new C21247617yh("webcast.im.KtvAtmosphereVideoContent"), AFLambdaS301S0000000_5.get$arr$(1599));
        meta_ktv_atmosphere_video_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1598));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        KtvAtmosphereVideoMessage__ProtoDecoder$Companion$META$1 ktvAtmosphereVideoMessage__ProtoDecoder$Companion$META$1 = new KtvAtmosphereVideoMessage__ProtoDecoder$Companion$META$1(c0a01);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KtvAtmosphereVideoMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(KtvAtmosphereVideoMessage.class, c21247617yh, arrayList, arrayList2, ktvAtmosphereVideoMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public KtvAtmosphereVideoMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A01.LIZ(flexDataNode);
    }
}
