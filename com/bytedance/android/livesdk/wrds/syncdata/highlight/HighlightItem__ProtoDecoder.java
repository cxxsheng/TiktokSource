package com.bytedance.android.livesdk.wrds.syncdata.highlight;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2425809Vt;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class HighlightItem__ProtoDecoder implements IProtoDecoder<HighlightItem> {
    public static final C2425809Vt Companion;
    public static final InterfaceC21248117ym<HighlightItem> META;
    public static final InterfaceC21252217zR meta_answer_data;
    public static final InterfaceC21252217zR meta_appointment_data;
    public static final InterfaceC21252217zR meta_buried_point;
    public static final InterfaceC21252217zR meta_comment_data;
    public static final InterfaceC21252217zR meta_common_picture_text_data;
    public static final InterfaceC21252217zR meta_data_type;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_highlight_area_priority_config;
    public static final InterfaceC21252217zR meta_im_common_data;
    public static final InterfaceC21252217zR meta_item_id;
    public static final InterfaceC21252217zR meta_micro_app_data;
    public static final InterfaceC21252217zR meta_position;
    public static final InterfaceC21252217zR meta_version;
    public static final InterfaceC21252217zR meta_video_data;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2425809Vt c2425809Vt = new C2425809Vt();
        Companion = c2425809Vt;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("item_id", 1, c0a2z, null);
        meta_item_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("version", 2, c0a2z, null);
        meta_version = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("end_time", 3, c0a2z, null);
        meta_end_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("position", 4, new C21247617yh("webcast.im.Position"), AFLambdaS301S0000000_5.get$arr$(2391));
        meta_position = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("data_type", 100, C260330A2a.LIZJ, null);
        meta_data_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("appointment_data", 102, new C21247617yh("webcast.im.HighlightDataAppointment"), AFLambdaS301S0000000_5.get$arr$(2385));
        meta_appointment_data = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("answer_data", 103, new C21247617yh("webcast.im.HighlightDataAnswer"), AFLambdaS301S0000000_5.get$arr$(2384));
        meta_answer_data = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("comment_data", 104, new C21247617yh("webcast.im.HighlightDataComment"), AFLambdaS301S0000000_5.get$arr$(2386));
        meta_comment_data = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("video_data", 105, new C21247617yh("webcast.im.HighlightDataVideo"), AFLambdaS301S0000000_5.get$arr$(2392));
        meta_video_data = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("micro_app_data", 106, new C21247617yh("webcast.im.HighlightDataMicroApp"), AFLambdaS301S0000000_5.get$arr$(2390));
        meta_micro_app_data = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("common_picture_text_data", 199, new C21247617yh("webcast.im.HighlightDataCommonPictureText"), AFLambdaS301S0000000_5.get$arr$(2387));
        meta_common_picture_text_data = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("im_common_data", 107, new C21247617yh("webcast.im.HighlightDataImCommon"), AFLambdaS301S0000000_5.get$arr$(2389));
        meta_im_common_data = c21247917yk12;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk13 = new C21247917yk("buried_point", CameraPositionSearchWaitTime.DEFAULT, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_buried_point = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("highlight_area_priority_config", 5, new C21247617yh("webcast.data.HighlightAreaPriorityConfig"), AFLambdaS301S0000000_5.get$arr$(2388));
        meta_highlight_area_priority_config = c21247917yk14;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk, c21247917yk14, c21247917yk3, c21247917yk10, c21247917yk7, c21247917yk2, c21247917yk6, c21247917yk8, c21247917yk11, c21247917yk12, c21247917yk13, c21247917yk5, c21247917yk4};
        HighlightItem__ProtoDecoder$Companion$META$1 highlightItem__ProtoDecoder$Companion$META$1 = new HighlightItem__ProtoDecoder$Companion$META$1(c2425809Vt);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.HighlightItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        META = new C21247717yi(HighlightItem.class, c21247617yh, arrayList, highlightItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public HighlightItem decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2425809Vt.LIZ(flexDataNode);
    }
}
