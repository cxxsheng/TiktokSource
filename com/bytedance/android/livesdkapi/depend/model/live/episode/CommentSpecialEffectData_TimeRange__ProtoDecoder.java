package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0ABR;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CommentSpecialEffectData;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CommentSpecialEffectData_TimeRange__ProtoDecoder implements IProtoDecoder<CommentSpecialEffectData.TimeRange> {
    public static final C0ABR Companion;
    public static final InterfaceC21248117ym<CommentSpecialEffectData.TimeRange> META;
    public static final InterfaceC21252217zR meta_end_offset;
    public static final InterfaceC21252217zR meta_start_offset;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0ABR c0abr = new C0ABR();
        Companion = c0abr;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("end_offset", 2, c0a2z, null);
        meta_end_offset = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("start_offset", 1, c0a2z, null);
        meta_start_offset = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        CommentSpecialEffectData_TimeRange__ProtoDecoder$Companion$META$1 commentSpecialEffectData_TimeRange__ProtoDecoder$Companion$META$1 = new CommentSpecialEffectData_TimeRange__ProtoDecoder$Companion$META$1(c0abr);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CommentSpecialEffectData.TimeRange");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(CommentSpecialEffectData.TimeRange.class, c21247617yh, arrayList, arrayList2, commentSpecialEffectData_TimeRange__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public CommentSpecialEffectData.TimeRange decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ABR.LIZ(flexDataNode);
    }
}
