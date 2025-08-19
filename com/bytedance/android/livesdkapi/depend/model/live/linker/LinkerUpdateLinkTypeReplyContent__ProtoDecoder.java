package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C264860AJl;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerUpdateLinkTypeReplyContent__ProtoDecoder implements IProtoDecoder<LinkerUpdateLinkTypeReplyContent> {
    public static final C264860AJl Companion;
    public static final InterfaceC21248117ym<LinkerUpdateLinkTypeReplyContent> META;
    public static final InterfaceC21252217zR meta_from_open_id;
    public static final InterfaceC21252217zR meta_from_user_id;
    public static final InterfaceC21252217zR meta_reply_prompts;
    public static final InterfaceC21252217zR meta_reply_type;
    public static final InterfaceC21252217zR meta_to_open_id;
    public static final InterfaceC21252217zR meta_to_user_id;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C264860AJl c264860AJl = new C264860AJl();
        Companion = c264860AJl;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("from_open_id", 5000, c260390A2g, null);
        meta_from_open_id = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("from_user_id", 1, c0a2z, null);
        meta_from_user_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("to_open_id", 5001, c260390A2g, null);
        meta_to_open_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("reply_type", 3, C260330A2a.LIZJ, null);
        meta_reply_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("to_user_id", 2, c0a2z, null);
        meta_to_user_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("reply_prompts", 4, c260390A2g, null);
        meta_reply_prompts = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk5, c21247917yk6, c21247917yk4, c21247917yk2};
        LinkerUpdateLinkTypeReplyContent__ProtoDecoder$Companion$META$1 linkerUpdateLinkTypeReplyContent__ProtoDecoder$Companion$META$1 = new LinkerUpdateLinkTypeReplyContent__ProtoDecoder$Companion$META$1(c264860AJl);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerUpdateLinkTypeReplyContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LinkerUpdateLinkTypeReplyContent.class, c21247617yh, arrayList, arrayList2, linkerUpdateLinkTypeReplyContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerUpdateLinkTypeReplyContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264860AJl.LIZ(flexDataNode);
    }
}
