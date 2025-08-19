package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C262750ABi;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MoreHighLightList__ProtoDecoder implements IProtoDecoder<MoreHighLightList> {
    public static final C262750ABi Companion;
    public static final InterfaceC21248117ym<MoreHighLightList> META;
    public static final InterfaceC21252217zR meta_background_colors;
    public static final InterfaceC21252217zR meta_desc;
    public static final InterfaceC21252217zR meta_episode_ids;
    public static final InterfaceC21252217zR meta_extension_type;
    public static final InterfaceC21252217zR meta_introduction_url;
    public static final InterfaceC21252217zR meta_sub_title;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262750ABi c262750ABi = new C262750ABi();
        Companion = c262750ABi;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("episode_ids", 3, new C1607280rop(c0a2z), null);
        meta_episode_ids = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("introduction_url", 5, c260390A2g, null);
        meta_introduction_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("sub_title", 1, c260390A2g, null);
        meta_sub_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("extension_type", 6, c0a2z, null);
        meta_extension_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("background_colors", 4, new C1607280rop(c260390A2g), null);
        meta_background_colors = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("desc", 2, c260390A2g, null);
        meta_desc = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk2, c21247917yk4, c21247917yk, c21247917yk6};
        MoreHighLightList__ProtoDecoder$Companion$META$1 moreHighLightList__ProtoDecoder$Companion$META$1 = new MoreHighLightList__ProtoDecoder$Companion$META$1(c262750ABi);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MoreHighLightList");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(MoreHighLightList.class, c21247617yh, arrayList, moreHighLightList__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MoreHighLightList decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262750ABi.LIZ(flexDataNode);
    }
}
