package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AOR;
import X.C0AOS;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CommentPinContent__ProtoDecoder implements IProtoDecoder<C0AOS> {
    public static final C0AOR Companion;
    public static final InterfaceC21248117ym<C0AOS> META;
    public static final InterfaceC21252217zR meta_comment_msg_id;
    public static final InterfaceC21252217zR meta_commenter_id;
    public static final InterfaceC21252217zR meta_commenter_nickname;
    public static final InterfaceC21252217zR meta_commenter_open_id;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_countdown_style;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_event_time;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_msg_time;
    public static final InterfaceC21252217zR meta_operator_id;
    public static final InterfaceC21252217zR meta_operator_openid;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AOR c0aor = new C0AOR();
        Companion = c0aor;
        C21247917yk c21247917yk = new C21247917yk("countdown_style", 9, C260330A2a.LIZJ, null);
        meta_countdown_style = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("id", 2, c0a2z, null);
        meta_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("commenter_id", 4, c0a2z, null);
        meta_commenter_id = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_CONTENT, 1, c260390A2g, null);
        meta_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("commenter_nickname", 5, c260390A2g, null);
        meta_commenter_nickname = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("commenter_open_id", 5001, c260390A2g, null);
        meta_commenter_open_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("operator_openid", 5000, c260390A2g, null);
        meta_operator_openid = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("event_time", 6, c0a2z, null);
        meta_event_time = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("comment_msg_id", 3, c0a2z, null);
        meta_comment_msg_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("end_time", 8, c0a2z, null);
        meta_end_time = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("operator_id", 10, c0a2z, null);
        meta_operator_id = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("msg_time", 7, c0a2z, null);
        meta_msg_time = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk11, c21247917yk6, c21247917yk10, c21247917yk, c21247917yk2, c21247917yk12, c21247917yk7, c21247917yk4, c21247917yk8, c21247917yk9};
        CommentPinContent__ProtoDecoder$Companion$META$1 commentPinContent__ProtoDecoder$Companion$META$1 = new CommentPinContent__ProtoDecoder$Companion$META$1(c0aor);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CommentWallInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247717yi(C0AOS.class, c21247617yh, arrayList, commentPinContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AOS decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AOR.LIZ(flexDataNode);
    }
}
