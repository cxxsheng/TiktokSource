package com.bytedance.android.livesdk.message.model;

import X.C0A0L;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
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
public final class LinkMicAudienceKtvMessage__ProtoDecoder implements IProtoDecoder<LinkMicAudienceKtvMessage> {
    public static final C0A0L Companion;
    public static final InterfaceC21248117ym<LinkMicAudienceKtvMessage> META;
    public static final InterfaceC21252217zR meta_all_song_unique_list;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_is_downgrade;
    public static final InterfaceC21252217zR meta_list_info;
    public static final InterfaceC21252217zR meta_message_type;
    public static final InterfaceC21252217zR meta_sung_song_count;
    public static final InterfaceC21252217zR meta_want_sing_count;
    public static final InterfaceC21252217zR meta_want_sing_song_threshold;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C0A0L c0a0l = new C0A0L();
        Companion = c0a0l;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 2, c0a2z, null);
        meta_message_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("list_info", 3, new C1607280rop(new C21247617yh("webcast.im.LinkMicAudienceKtvMessage.ListInfo")), AFLambdaS301S0000000_5.get$arr$(1698));
        meta_list_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("want_sing_count", 4, c0a2z, null);
        meta_want_sing_count = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("want_sing_song_threshold", 5, c0a2z, null);
        meta_want_sing_song_threshold = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("sung_song_count", 6, c0a2z, null);
        meta_sung_song_count = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("is_downgrade", 7, C260360A2d.LIZJ, null);
        meta_is_downgrade = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("all_song_unique_list", 8, new C1607280rop(new C21247617yh("webcast.im.LinkMicAudienceKtvMessage.SongUniqueInfo")), AFLambdaS301S0000000_5.get$arr$(1696));
        meta_all_song_unique_list = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1697));
        meta_common = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk8, c21247917yk3, c21247917yk, c21247917yk2, c21247917yk5, c21247917yk4, c21247917yk7};
        LinkMicAudienceKtvMessage__ProtoDecoder$Companion$META$1 linkMicAudienceKtvMessage__ProtoDecoder$Companion$META$1 = new LinkMicAudienceKtvMessage__ProtoDecoder$Companion$META$1(c0a0l);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicAudienceKtvMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(LinkMicAudienceKtvMessage.class, c21247617yh, arrayList, arrayList2, linkMicAudienceKtvMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicAudienceKtvMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A0L.LIZ(flexDataNode);
    }
}
