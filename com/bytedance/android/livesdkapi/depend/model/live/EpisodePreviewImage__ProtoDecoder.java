package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0ACA;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EpisodePreviewImage__ProtoDecoder implements IProtoDecoder<EpisodePreviewImage> {
    public static final C0ACA Companion;
    public static final InterfaceC21248117ym<EpisodePreviewImage> META;
    public static final InterfaceC21252217zR meta_preview_type;
    public static final InterfaceC21252217zR meta_preview_uri_down;
    public static final InterfaceC21252217zR meta_preview_uri_up;
    public static final InterfaceC21252217zR meta_preview_word_down;
    public static final InterfaceC21252217zR meta_preview_word_up;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0ACA c0aca = new C0ACA();
        Companion = c0aca;
        C21247917yk c21247917yk = new C21247917yk("preview_uri_down", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2546));
        meta_preview_uri_down = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("preview_word_down", 5, c260390A2g, null);
        meta_preview_word_down = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("preview_type", 3, C260330A2a.LIZJ, null);
        meta_preview_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("preview_uri_up", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2547));
        meta_preview_uri_up = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("preview_word_up", 4, c260390A2g, null);
        meta_preview_word_up = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk2, c21247917yk, c21247917yk4};
        EpisodePreviewImage__ProtoDecoder$Companion$META$1 episodePreviewImage__ProtoDecoder$Companion$META$1 = new EpisodePreviewImage__ProtoDecoder$Companion$META$1(c0aca);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EpisodePreviewImage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(EpisodePreviewImage.class, c21247617yh, arrayList, arrayList2, episodePreviewImage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EpisodePreviewImage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ACA.LIZ(flexDataNode);
    }
}
