package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2582809xX;
import X.C260360A2d;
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
public final class EmojiChatMessage__ProtoDecoder implements IProtoDecoder<EmojiChatMessage> {
    public static final C2582809xX Companion;
    public static final InterfaceC21248117ym<EmojiChatMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_default_content;
    public static final InterfaceC21252217zR meta_emoji_content;
    public static final InterfaceC21252217zR meta_emoji_id;
    public static final InterfaceC21252217zR meta_from_intercom;
    public static final InterfaceC21252217zR meta_intercom_hide_user_card;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2582809xX c2582809xX = new C2582809xX();
        Companion = c2582809xX;
        C21247917yk c21247917yk = new C21247917yk("default_content", 5, C260390A2g.LIZJ, null);
        meta_default_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1451));
        meta_user = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("emoji_id", 3, C0A2Z.LIZJ, null);
        meta_emoji_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("emoji_content", 4, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1449));
        meta_emoji_content = c21247917yk4;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("from_intercom", 7, c260360A2d, null);
        meta_from_intercom = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("intercom_hide_user_card", 8, c260360A2d, null);
        meta_intercom_hide_user_card = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("public_area_common", 9, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1450));
        meta_public_area_common = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1448));
        meta_common = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk5, c21247917yk3, c21247917yk2, c21247917yk6, c21247917yk7, c21247917yk, c21247917yk4};
        EmojiChatMessage__ProtoDecoder$Companion$META$1 emojiChatMessage__ProtoDecoder$Companion$META$1 = new EmojiChatMessage__ProtoDecoder$Companion$META$1(c2582809xX);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.EmojiChatMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(EmojiChatMessage.class, c21247617yh, arrayList, arrayList2, emojiChatMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EmojiChatMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2582809xX.LIZ(flexDataNode);
    }
}
