package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2463509eI;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FansGroupGuideMessage__ProtoDecoder implements IProtoDecoder<FansGroupGuideMessage> {
    public static final C2463509eI Companion;
    public static final InterfaceC21248117ym<FansGroupGuideMessage> META;
    public static final InterfaceC21252217zR meta_auto_record_duration_ms;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_rich_text;
    public static final InterfaceC21252217zR meta_scheme_url;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2463509eI c2463509eI = new C2463509eI();
        Companion = c2463509eI;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null);
        meta_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 4, c260390A2g, null);
        meta_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("type", 2, C260330A2a.LIZJ, null);
        meta_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("auto_record_duration_ms", 5, C0A2Z.LIZJ, null);
        meta_auto_record_duration_ms = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("rich_text", 6, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1459));
        meta_rich_text = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("scheme_url", 7, c260390A2g, null);
        meta_scheme_url = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1458));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk6, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk3, c21247917yk2};
        FansGroupGuideMessage__ProtoDecoder$Companion$META$1 fansGroupGuideMessage__ProtoDecoder$Companion$META$1 = new FansGroupGuideMessage__ProtoDecoder$Companion$META$1(c2463509eI);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.FansGroupGuideMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(FansGroupGuideMessage.class, c21247617yh, arrayList, fansGroupGuideMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FansGroupGuideMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2463509eI.LIZ(flexDataNode);
    }
}
