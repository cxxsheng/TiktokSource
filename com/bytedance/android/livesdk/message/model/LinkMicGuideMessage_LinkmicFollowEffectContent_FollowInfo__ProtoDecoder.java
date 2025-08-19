package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2595909ze;
import X.C2596009zf;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicGuideMessage_LinkmicFollowEffectContent_FollowInfo__ProtoDecoder implements IProtoDecoder<C2596009zf> {
    public static final C2595909ze Companion;
    public static final InterfaceC21248117ym<C2596009zf> META;
    public static final InterfaceC21252217zR meta_follow_status;
    public static final InterfaceC21252217zR meta_target_open_id;
    public static final InterfaceC21252217zR meta_target_user_id;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2595909ze c2595909ze = new C2595909ze();
        Companion = c2595909ze;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("target_user_id", 1, c0a2z, null);
        meta_target_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("target_open_id", 5000, C260390A2g.LIZJ, null);
        meta_target_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("follow_status", 2, c0a2z, null);
        meta_follow_status = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        LinkMicGuideMessage_LinkmicFollowEffectContent_FollowInfo__ProtoDecoder$Companion$META$1 linkMicGuideMessage_LinkmicFollowEffectContent_FollowInfo__ProtoDecoder$Companion$META$1 = new LinkMicGuideMessage_LinkmicFollowEffectContent_FollowInfo__ProtoDecoder$Companion$META$1(c2595909ze);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicFollowEffectContent.FollowInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2596009zf.class, c21247617yh, arrayList, linkMicGuideMessage_LinkmicFollowEffectContent_FollowInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2596009zf decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2595909ze.LIZ(flexDataNode);
    }
}
