package com.bytedance.android.livesdkapi.message;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C262250A9k;
import X.C262260A9l;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.api.IFlexImageStruct;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CommonBubbleConfig__ProtoDecoder implements IProtoDecoder<C262260A9l> {
    public static final C262250A9k Companion;
    public static final InterfaceC21248117ym<C262260A9l> META;
    public static final InterfaceC21252217zR meta_arrow_image;
    public static final InterfaceC21252217zR meta_arrow_position;
    public static final InterfaceC21252217zR meta_background_image;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_message_type;
    public static final InterfaceC21252217zR meta_rich_text;
    public static final InterfaceC21252217zR meta_scheme_url;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_arrow_image$_anonymous_$1() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_background_image$_anonymous_() {
        return C21247217yd.LIZJ(IFlexImageStruct.class);
    }

    public static final Type meta_rich_text$_anonymous_$0() {
        return C21247217yd.LIZJ(IText.class);
    }

    static {
        C262250A9k c262250A9k = new C262250A9k();
        Companion = c262250A9k;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 7, c260330A2a, null);
        meta_message_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 1, c260390A2g, null);
        meta_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("duration", 2, C0A2Z.LIZJ, null);
        meta_duration = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("scheme_url", 4, c260390A2g, null);
        meta_scheme_url = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("background_image", 5, new C21247617yh("webcast.im.FlexImageStruct"), new AObjectS15S0000000_5(433));
        meta_background_image = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("rich_text", 3, new C21247617yh("webcast.data.Text"), new AObjectS15S0000000_5(434));
        meta_rich_text = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("arrow_image", 6, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(435));
        meta_arrow_image = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("arrow_position", 8, c260330A2a, null);
        meta_arrow_position = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk7, c21247917yk4, c21247917yk6, c21247917yk, c21247917yk8, c21247917yk2};
        CommonBubbleConfig__ProtoDecoder$Companion$META$1 commonBubbleConfig__ProtoDecoder$Companion$META$1 = new CommonBubbleConfig__ProtoDecoder$Companion$META$1(c262250A9k);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CommonBubbleConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(C262260A9l.class, c21247617yh, arrayList, commonBubbleConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C262260A9l decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262250A9k.LIZ(flexDataNode);
    }
}
