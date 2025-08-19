package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0ABF;
import X.C0ABG;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class VsTopicInfo_TimePoint__ProtoDecoder implements IProtoDecoder<C0ABG> {
    public static final C0ABF Companion;
    public static final InterfaceC21248117ym<C0ABG> META;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_start;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0ABF c0abf = new C0ABF();
        Companion = c0abf;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("start", 1, c0a2z, null);
        meta_start = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("duration", 2, c0a2z, null);
        meta_duration = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        VsTopicInfo_TimePoint__ProtoDecoder$Companion$META$1 vsTopicInfo_TimePoint__ProtoDecoder$Companion$META$1 = new VsTopicInfo_TimePoint__ProtoDecoder$Companion$META$1(c0abf);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TimePoint");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0ABG.class, c21247617yh, arrayList, vsTopicInfo_TimePoint__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ABG decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ABF.LIZ(flexDataNode);
    }
}
