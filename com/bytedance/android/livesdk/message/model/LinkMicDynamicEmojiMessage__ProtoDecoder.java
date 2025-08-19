package com.bytedance.android.livesdk.message.model;

import X.C0AD4;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicDynamicEmojiMessage__ProtoDecoder implements IProtoDecoder<LinkMicDynamicEmojiMessage> {
    public static final C0AD4 Companion;
    public static final InterfaceC21248117ym<LinkMicDynamicEmojiMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_emoji;
    public static final InterfaceC21252217zR meta_emoji_image_result;
    public static final InterfaceC21252217zR meta_from_user;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_to_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C0AD4 c0ad4 = new C0AD4();
        Companion = c0ad4;
        C21247917yk c21247917yk = new C21247917yk("from_user", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1740));
        meta_from_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("to_user", 5, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1742));
        meta_to_user = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("emoji", 3, new C21247617yh("webcast.data.LinkmicAudienceEmoji"), AFLambdaS301S0000000_5.get$arr$(1738));
        meta_emoji = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("emoji_image_result", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1739));
        meta_emoji_image_result = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("public_area_common", 7, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1741));
        meta_public_area_common = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1737));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk6, c21247917yk4, c21247917yk5, c21247917yk};
        LinkMicDynamicEmojiMessage__ProtoDecoder$Companion$META$1 linkMicDynamicEmojiMessage__ProtoDecoder$Companion$META$1 = new LinkMicDynamicEmojiMessage__ProtoDecoder$Companion$META$1(c0ad4);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicSendEmojiMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LinkMicDynamicEmojiMessage.class, c21247617yh, arrayList, arrayList2, linkMicDynamicEmojiMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicDynamicEmojiMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AD4.LIZ(flexDataNode);
    }
}
