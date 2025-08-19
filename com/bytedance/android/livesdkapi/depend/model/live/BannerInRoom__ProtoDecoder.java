package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C266280AOx;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BannerInRoom__ProtoDecoder implements IProtoDecoder<BannerInRoom> {
    public static final C266280AOx Companion;
    public static final InterfaceC21248117ym<BannerInRoom> META;
    public static final InterfaceC21252217zR meta_action_type;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_frame_type;
    public static final InterfaceC21252217zR meta_height;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_image;
    public static final InterfaceC21252217zR meta_priority;
    public static final InterfaceC21252217zR meta_schema_url;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_tracking_type;
    public static final InterfaceC21252217zR meta_uid;
    public static final InterfaceC21252217zR meta_width;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_image$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    static {
        C266280AOx c266280AOx = new C266280AOx();
        Companion = c266280AOx;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("uid", 14, c0a2z, null);
        meta_uid = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("tracking_type", 19, new C1607280rop(c260390A2g), null);
        meta_tracking_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        meta_title = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("priority", 9, c0a2z, null);
        meta_priority = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk(MiPushMessage.KEY_EXTRA, 12, c260390A2g, null);
        meta_extra = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("frame_type", 11, c0a2z, null);
        meta_frame_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("image", 3, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(378));
        meta_image = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("height", 4, c0a2z, null);
        meta_height = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("text", 10, c260390A2g, null);
        meta_text = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("schema_url", 6, c260390A2g, null);
        meta_schema_url = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("width", 5, c0a2z, null);
        meta_width = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("action_type", 7, c0a2z, null);
        meta_action_type = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk3, c21247917yk13, c21247917yk4, c21247917yk5, c21247917yk7, c21247917yk2, c21247917yk6, c21247917yk12, c21247917yk11, c21247917yk, c21247917yk10, c21247917yk9};
        BannerInRoom__ProtoDecoder$Companion$META$1 bannerInRoom__ProtoDecoder$Companion$META$1 = new BannerInRoom__ProtoDecoder$Companion$META$1(c266280AOx);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Banner");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247817yj(BannerInRoom.class, c21247617yh, arrayList, arrayList2, bannerInRoom__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public BannerInRoom decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266280AOx.LIZ(flexDataNode);
    }
}
