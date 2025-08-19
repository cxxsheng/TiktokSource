package com.bytedance.android.livesdk.message.model.ag;

import X.C09XK;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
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
public final class VideoBigCard__ProtoDecoder implements IProtoDecoder<VideoBigCard> {
    public static final C09XK Companion;
    public static final InterfaceC21248117ym<VideoBigCard> META;
    public static final InterfaceC21252217zR meta_background_url;
    public static final InterfaceC21252217zR meta_card_type;
    public static final InterfaceC21252217zR meta_corner_mark;
    public static final InterfaceC21252217zR meta_cover_url;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_is_match;
    public static final InterfaceC21252217zR meta_link_info;
    public static final InterfaceC21252217zR meta_stats_param;
    public static final InterfaceC21252217zR meta_sub_title;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_unique_id;
    public static final InterfaceC21252217zR meta_video_size;
    public static final InterfaceC21252217zR meta_video_source;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09XK c09xk = new C09XK();
        Companion = c09xk;
        C21247917yk c21247917yk = new C21247917yk("card_type", 1, C260330A2a.LIZJ, null);
        meta_card_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("cover_url", 2, c260390A2g, null);
        meta_cover_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null);
        meta_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("sub_title", 4, c260390A2g, null);
        meta_sub_title = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("corner_mark", 5, new C21247617yh("webcast.im.VideoBigCard.CornerMark"), AFLambdaS301S0000000_5.get$arr$(2327));
        meta_corner_mark = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("video_size", 6, new C21247617yh("webcast.im.VideoCardSize"), AFLambdaS301S0000000_5.get$arr$(2330));
        meta_video_size = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("background_url", 7, c260390A2g, null);
        meta_background_url = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("unique_id", 8, c260390A2g, null);
        meta_unique_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("stats_param", 9, new C21247617yh("webcast.im.StatsParam"), AFLambdaS301S0000000_5.get$arr$(2329));
        meta_stats_param = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("video_source", 10, c260390A2g, null);
        meta_video_source = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("is_match", 11, C260360A2d.LIZJ, null);
        meta_is_match = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("link_info", 12, new C21247617yh("webcast.im.LinkInfo"), AFLambdaS301S0000000_5.get$arr$(2328));
        meta_link_info = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk(MiPushMessage.KEY_EXTRA, 255, c260390A2g, null);
        meta_extra = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk11, c21247917yk4, c21247917yk8, c21247917yk7, c21247917yk, c21247917yk3, c21247917yk6, c21247917yk9, c21247917yk13, c21247917yk5, c21247917yk12, c21247917yk10};
        VideoBigCard__ProtoDecoder$Companion$META$1 videoBigCard__ProtoDecoder$Companion$META$1 = new VideoBigCard__ProtoDecoder$Companion$META$1(c09xk);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.VideoBigCard");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247717yi(VideoBigCard.class, c21247617yh, arrayList, videoBigCard__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VideoBigCard decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09XK.LIZ(flexDataNode);
    }
}
