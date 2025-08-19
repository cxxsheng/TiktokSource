package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C262830ABq;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EpisodeStartHighLight__ProtoDecoder implements IProtoDecoder<EpisodeStartHighLight> {
    public static final C262830ABq Companion;
    public static final InterfaceC21248117ym<EpisodeStartHighLight> META;
    public static final InterfaceC21252217zR meta_description;
    public static final InterfaceC21252217zR meta_location;
    public static final InterfaceC21252217zR meta_standard;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262830ABq c262830ABq = new C262830ABq();
        Companion = c262830ABq;
        C21247917yk c21247917yk = new C21247917yk("standard", 1, C260360A2d.LIZJ, null);
        meta_standard = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_DESC, 2, C260390A2g.LIZJ, null);
        meta_description = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("location", 3, C0A2Z.LIZJ, null);
        meta_location = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        EpisodeStartHighLight__ProtoDecoder$Companion$META$1 episodeStartHighLight__ProtoDecoder$Companion$META$1 = new EpisodeStartHighLight__ProtoDecoder$Companion$META$1(c262830ABq);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EpisodeStartHighLight");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(EpisodeStartHighLight.class, c21247617yh, arrayList, arrayList2, episodeStartHighLight__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EpisodeStartHighLight decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262830ABq.LIZ(flexDataNode);
    }
}
