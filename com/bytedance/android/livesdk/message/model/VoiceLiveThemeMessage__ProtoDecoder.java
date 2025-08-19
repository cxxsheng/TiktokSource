package com.bytedance.android.livesdk.message.model;

import X.C0A0Y;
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
public final class VoiceLiveThemeMessage__ProtoDecoder implements IProtoDecoder<VoiceLiveThemeMessage> {
    public static final C0A0Y Companion;
    public static final InterfaceC21248117ym<VoiceLiveThemeMessage> META;
    public static final InterfaceC21252217zR meta_ReviewPass;
    public static final InterfaceC21252217zR meta_bg_list;
    public static final InterfaceC21252217zR meta_bg_type;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_show_text;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C0A0Y c0a0y = new C0A0Y();
        Companion = c0a0y;
        C21247917yk c21247917yk = new C21247917yk("bg_list", 2, new C21247617yh("webcast.data.AudioBGData"), AFLambdaS301S0000000_5.get$arr$(2295));
        meta_bg_list = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("ReviewPass", 3, c260330A2a, null);
        meta_ReviewPass = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("bg_type", 4, c260330A2a, null);
        meta_bg_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("show_text", 5, C260390A2g.LIZJ, null);
        meta_show_text = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2296));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk3, c21247917yk5, c21247917yk};
        VoiceLiveThemeMessage__ProtoDecoder$Companion$META$1 voiceLiveThemeMessage__ProtoDecoder$Companion$META$1 = new VoiceLiveThemeMessage__ProtoDecoder$Companion$META$1(c0a0y);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AudioBGImgMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(VoiceLiveThemeMessage.class, c21247617yh, arrayList, arrayList2, voiceLiveThemeMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VoiceLiveThemeMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A0Y.LIZ(flexDataNode);
    }
}
