package com.bytedance.android.livesdkapi.message;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C265710AMs;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LandscapeAreaCommonApi__ProtoDecoder implements IProtoDecoder<LandscapeAreaCommonApi> {
    public static final C265710AMs Companion;
    public static final InterfaceC21248117ym<LandscapeAreaCommonApi> META;
    public static final InterfaceC21252217zR meta_comment_type_tags;
    public static final InterfaceC21252217zR meta_show_font_color;
    public static final InterfaceC21252217zR meta_show_head;
    public static final InterfaceC21252217zR meta_show_nickname;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265710AMs c265710AMs = new C265710AMs();
        Companion = c265710AMs;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("show_head", 1, c260360A2d, null);
        meta_show_head = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("show_nickname", 2, c260360A2d, null);
        meta_show_nickname = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("show_font_color", 3, c260360A2d, null);
        meta_show_font_color = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("comment_type_tags", 4, new C1607280rop(C260330A2a.LIZJ), null);
        meta_comment_type_tags = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk};
        LandscapeAreaCommonApi__ProtoDecoder$Companion$META$1 landscapeAreaCommonApi__ProtoDecoder$Companion$META$1 = new LandscapeAreaCommonApi__ProtoDecoder$Companion$META$1(c265710AMs);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.show.ShowChatResponse.LandscapeAreaCommon");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(LandscapeAreaCommonApi.class, c21247617yh, arrayList, arrayList2, landscapeAreaCommonApi__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LandscapeAreaCommonApi decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265710AMs.LIZ(flexDataNode);
    }
}
