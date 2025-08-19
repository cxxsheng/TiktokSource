package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1481430oXq;
import X.C1481440oXr;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RemindMessage__ProtoDecoder implements IProtoDecoder<C1481430oXq> {
    public static final C1481440oXr Companion;
    public static final InterfaceC21248117ym<C1481430oXq> META;
    public static final InterfaceC21252217zR meta_button_cancel;
    public static final InterfaceC21252217zR meta_button_confirm;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_countdown_time;
    public static final InterfaceC21252217zR meta_decoration_audited_content;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_education_task_record_id;
    public static final InterfaceC21252217zR meta_education_url;
    public static final InterfaceC21252217zR meta_event_name;
    public static final InterfaceC21252217zR meta_limit_notice_key;
    public static final InterfaceC21252217zR meta_log_extra;
    public static final InterfaceC21252217zR meta_notice_content;
    public static final InterfaceC21252217zR meta_notice_time;
    public static final InterfaceC21252217zR meta_notice_title;
    public static final InterfaceC21252217zR meta_notice_type;
    public static final InterfaceC21252217zR meta_popup_window_extra;
    public static final InterfaceC21252217zR meta_popup_window_url;
    public static final InterfaceC21252217zR meta_punish_time;
    public static final InterfaceC21252217zR meta_style;
    public static final InterfaceC21252217zR meta_tips_title;
    public static final InterfaceC21252217zR meta_tips_url;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_top_icon_url;
    public static final InterfaceC21252217zR meta_version;
    public static final InterfaceC21252217zR meta_violation_reason;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C1481440oXr c1481440oXr = new C1481440oXr();
        Companion = c1481440oXr;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, c260390A2g, null);
        meta_content = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("notice_type", 3, c0a2z, null);
        meta_notice_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("version", 24, c0a2z, null);
        meta_version = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("popup_window_url", 25, c260390A2g, null);
        meta_popup_window_url = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("popup_window_extra", 26, c260390A2g, null);
        meta_popup_window_extra = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("style", 4, c260390A2g, null);
        meta_style = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_TITLE, 5, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(169));
        meta_title = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("top_icon_url", 17, c260390A2g, null);
        meta_top_icon_url = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("violation_reason", 6, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(170));
        meta_violation_reason = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("display_text", 7, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(165));
        meta_display_text = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("tips_title", 8, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(168));
        meta_tips_title = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("tips_url", 9, c260390A2g, null);
        meta_tips_url = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("notice_title", 10, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(167));
        meta_notice_title = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("notice_content", 11, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(166));
        meta_notice_content = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("notice_time", 12, c0a2z, null);
        meta_notice_time = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("limit_notice_key", 13, c260390A2g, null);
        meta_limit_notice_key = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("button_confirm", 14, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(164));
        meta_button_confirm = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("button_cancel", 15, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(163));
        meta_button_cancel = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("event_name", 16, c260390A2g, null);
        meta_event_name = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("decoration_audited_content", 18, c260390A2g, null);
        meta_decoration_audited_content = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("punish_time", 19, c0a2z, null);
        meta_punish_time = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("countdown_time", 20, c0a2z, null);
        meta_countdown_time = c21247917yk22;
        C21247917yk c21247917yk23 = new C21247917yk("education_url", 21, c260390A2g, null);
        meta_education_url = c21247917yk23;
        C21247917yk c21247917yk24 = new C21247917yk("education_task_record_id", 22, c0a2z, null);
        meta_education_task_record_id = c21247917yk24;
        C21247917yk c21247917yk25 = new C21247917yk("log_extra", 23, c260390A2g, null);
        meta_log_extra = c21247917yk25;
        C21247917yk c21247917yk26 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(418));
        meta_common = c21247917yk26;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk13, c21247917yk21, c21247917yk9, c21247917yk22, c21247917yk14, c21247917yk5, c21247917yk7, c21247917yk10, c21247917yk, c21247917yk2, c21247917yk25, c21247917yk16, c21247917yk23, c21247917yk26, c21247917yk15, c21247917yk17, c21247917yk24, c21247917yk11, c21247917yk8, c21247917yk3, c21247917yk4, c21247917yk20, c21247917yk19, c21247917yk6, c21247917yk12, c21247917yk18};
        RemindMessage__ProtoDecoder$Companion$META$1 remindMessage__ProtoDecoder$Companion$META$1 = new RemindMessage__ProtoDecoder$Companion$META$1(c1481440oXr);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.NoticeMessage");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 26);
        META = new C21247717yi(C1481430oXq.class, c21247617yh, arrayList, remindMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1481430oXq decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1481440oXr.LIZ(flexDataNode);
    }
}
