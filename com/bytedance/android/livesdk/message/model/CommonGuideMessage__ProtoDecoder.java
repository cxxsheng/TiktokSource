package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C0A7I;
import X.C0A7J;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CommonGuideMessage__ProtoDecoder implements IProtoDecoder<C0A7J> {
    public static final C0A7I Companion;
    public static final InterfaceC21248117ym<C0A7J> META;
    public static final InterfaceC21252217zR meta_button_action_schema;
    public static final InterfaceC21252217zR meta_button_content;
    public static final InterfaceC21252217zR meta_button_icon;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_is_rounded_icon;
    public static final InterfaceC21252217zR meta_main_content;
    public static final InterfaceC21252217zR meta_message_type;
    public static final InterfaceC21252217zR meta_secondary_content;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C0A7I c0a7i = new C0A7I();
        Companion = c0a7i;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 2, c0a2z, null);
        meta_message_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("main_content", 3, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1407));
        meta_main_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("secondary_content", 4, new C1607280rop(new C21247617yh("webcast.im.ComplexContent")), AFLambdaS301S0000000_5.get$arr$(1408));
        meta_secondary_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("icon", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1406));
        meta_icon = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("button_content", 6, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1403));
        meta_button_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("button_action_schema", 7, C260390A2g.LIZJ, null);
        meta_button_action_schema = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("button_icon", 8, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1404));
        meta_button_icon = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("duration", 9, c0a2z, null);
        meta_duration = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("is_rounded_icon", 10, C260360A2d.LIZJ, null);
        meta_is_rounded_icon = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1405));
        meta_common = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk3, c21247917yk5, c21247917yk10, c21247917yk4, c21247917yk9, c21247917yk, c21247917yk2, c21247917yk7, c21247917yk6};
        CommonGuideMessage__ProtoDecoder$Companion$META$1 commonGuideMessage__ProtoDecoder$Companion$META$1 = new CommonGuideMessage__ProtoDecoder$Companion$META$1(c0a7i);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CommonGuideMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(C0A7J.class, c21247617yh, arrayList, commonGuideMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0A7J decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A7I.LIZ(flexDataNode);
    }
}
