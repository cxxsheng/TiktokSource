package com.bytedance.android.livesdkapi.message;

import X.C0A2Z;
import X.C1621720sC7;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260350A2c;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS39S0000000_32;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.message.lazy.ITextWrapper;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CommonMessageData__ProtoDecoder implements IProtoDecoder<CommonMessageData> {
    public static final C1621720sC7 Companion;
    public static final InterfaceC21248117ym<CommonMessageData> META;
    public static final InterfaceC21252217zR meta_anchor_fold_duration;
    public static final InterfaceC21252217zR meta_anchor_fold_type;
    public static final InterfaceC21252217zR meta_anchor_fold_type_v2;
    public static final InterfaceC21252217zR meta_channel_id;
    public static final InterfaceC21252217zR meta_create_time;
    public static final InterfaceC21252217zR meta_describe;
    public static final InterfaceC21252217zR meta_diff_sei2abs_second;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_fold_type;
    public static final InterfaceC21252217zR meta_is_dispatch;
    public static final InterfaceC21252217zR meta_is_show_msg;
    public static final InterfaceC21252217zR meta_log_id;
    public static final InterfaceC21252217zR meta_method;
    public static final InterfaceC21252217zR meta_monitor;
    public static final InterfaceC21252217zR meta_msg_id;
    public static final InterfaceC21252217zR meta_msg_process_filter_k;
    public static final InterfaceC21252217zR meta_msg_process_filter_v;
    public static final InterfaceC21252217zR meta_priority_score;
    public static final InterfaceC21252217zR meta_process_at_sei_time_ms;
    public static final InterfaceC21252217zR meta_random_dispatch_ms;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_display_text$_anonymous_$0() {
        return C21247217yd.LIZJ(ITextWrapper.class);
    }

    public static final Type meta_user$_anonymous_() {
        return C21247217yd.LIZJ(IBaseUser.class);
    }

    static {
        C1621720sC7 c1621720sC7 = new C1621720sC7();
        Companion = c1621720sC7;
        C21247917yk c21247917yk = new C21247917yk("monitor", 5, C260330A2a.LIZJ, null);
        meta_monitor = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("fold_type", 9, c0a2z, null);
        meta_fold_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("msg_id", 2, c0a2z, null);
        meta_msg_id = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("msg_process_filter_k", 13, c260390A2g, null);
        meta_msg_process_filter_k = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("process_at_sei_time_ms", 18, c0a2z, null);
        meta_process_at_sei_time_ms = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("priority_score", 11, c0a2z, null);
        meta_priority_score = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("channel_id", 21, c0a2z, null);
        meta_channel_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("diff_sei2abs_second", 22, c0a2z, null);
        meta_diff_sei2abs_second = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("user", 15, new C21247617yh("webcast.data.User"), new AObjectS39S0000000_32(27));
        meta_user = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("create_time", 4, c0a2z, null);
        meta_create_time = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("random_dispatch_ms", 19, c0a2z, null);
        meta_random_dispatch_ms = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("anchor_fold_type_v2", 17, c0a2z, null);
        meta_anchor_fold_type_v2 = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("method", 1, c260390A2g, null);
        meta_method = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("anchor_fold_type", 10, c0a2z, null);
        meta_anchor_fold_type = c21247917yk14;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk15 = new C21247917yk("is_dispatch", 20, c260360A2d, null);
        meta_is_dispatch = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("room_id", 3, c0a2z, null);
        meta_room_id = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("anchor_fold_duration", 23, c0a2z, null);
        meta_anchor_fold_duration = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("describe", 7, c260390A2g, null);
        meta_describe = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("display_text", 8, C260350A2c.LIZ(ITextWrapper.class), new AObjectS39S0000000_32(28));
        meta_display_text = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("is_show_msg", 6, c260360A2d, null);
        meta_is_show_msg = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("log_id", 12, c260390A2g, null);
        meta_log_id = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("msg_process_filter_v", 14, c260390A2g, null);
        meta_msg_process_filter_v = c21247917yk22;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk16, c21247917yk21, c21247917yk10, c21247917yk13, c21247917yk2, c21247917yk8, c21247917yk15, c21247917yk14, c21247917yk, c21247917yk5, c21247917yk19, c21247917yk11, c21247917yk17, c21247917yk6, c21247917yk4, c21247917yk20, c21247917yk12, c21247917yk18, c21247917yk3, c21247917yk7, c21247917yk9, c21247917yk22};
        CommonMessageData__ProtoDecoder$Companion$META$1 commonMessageData__ProtoDecoder$Companion$META$1 = new CommonMessageData__ProtoDecoder$Companion$META$1(c1621720sC7);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.Common");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 22);
        META = new C21247817yj(CommonMessageData.class, c21247617yh, arrayList, arrayList2, commonMessageData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public CommonMessageData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1621720sC7.LIZ(flexDataNode);
    }
}
