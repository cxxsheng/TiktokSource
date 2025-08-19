package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2577609wh;
import X.C2577709wi;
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
public final class SecretChatMessage__ProtoDecoder implements IProtoDecoder<C2577709wi> {
    public static final C2577609wh Companion;
    public static final InterfaceC21248117ym<C2577709wi> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_suffix_text;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2577609wh c2577609wh = new C2577609wh();
        Companion = c2577609wh;
        C21247917yk c21247917yk = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2181));
        meta_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, C260390A2g.LIZJ, null);
        meta_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("display_text", 4, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2178));
        meta_display_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("type", 5, C0A2Z.LIZJ, null);
        meta_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("public_area_common", 8, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(2179));
        meta_public_area_common = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("suffix_text", 9, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2180));
        meta_suffix_text = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2177));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk6, c21247917yk4, c21247917yk, c21247917yk3, c21247917yk2, c21247917yk5};
        SecretChatMessage__ProtoDecoder$Companion$META$1 secretChatMessage__ProtoDecoder$Companion$META$1 = new SecretChatMessage__ProtoDecoder$Companion$META$1(c2577609wh);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SecretChatMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C2577709wi.class, c21247617yh, arrayList, secretChatMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2577709wi decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2577609wh.LIZ(flexDataNode);
    }
}
