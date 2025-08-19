package com.bytedance.android.livesdkapi.depend.model.live;

import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C266800AQx;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.base.model.ImageModel__ProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorTabLabel__ProtoDecoder implements IProtoDecoder<AnchorTabLabel> {
    public static final C266800AQx Companion;
    public static final InterfaceC21248117ym<AnchorTabLabel> META;
    public static final InterfaceC21252217zR meta_accessible_content;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_dsl_label;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_key;
    public static final InterfaceC21252217zR meta_label;
    public static final InterfaceC21252217zR meta_style;
    public static final InterfaceC21252217zR meta_track_params;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_dsl_label$_anonymous_$0() {
        LiveDSLModel.Companion.getClass();
        return LiveDSLModel.META;
    }

    public static final Type meta_icon$_anonymous_() {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    public static final Type meta_label$_anonymous_$1() {
        ImageModel__ProtoDecoder.Companion.getClass();
        return ImageModel__ProtoDecoder.META;
    }

    static {
        C266800AQx c266800AQx = new C266800AQx();
        Companion = c266800AQx;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("accessible_content", 7, c260390A2g, null);
        meta_accessible_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("track_params", 8, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_track_params = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 1, c260390A2g, null);
        meta_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("icon", 3, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(362));
        meta_icon = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("dsl_label", 9, new C21247617yh("webcast.data.DSLDetail"), new AObjectS15S0000000_5(364));
        meta_dsl_label = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("key", 6, c260390A2g, null);
        meta_key = c21247917yk6;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("style", 4, c260330A2a, null);
        meta_style = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("label", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(367));
        meta_label = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("type", 5, c260330A2a, null);
        meta_type = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk, c21247917yk7, c21247917yk8, c21247917yk9, c21247917yk5, c21247917yk3, c21247917yk6};
        AnchorTabLabel__ProtoDecoder$Companion$META$1 anchorTabLabel__ProtoDecoder$Companion$META$1 = new AnchorTabLabel__ProtoDecoder$Companion$META$1(c266800AQx);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AnchorTabLabel");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(AnchorTabLabel.class, c21247617yh, arrayList, anchorTabLabel__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AnchorTabLabel decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266800AQx.LIZ(flexDataNode);
    }
}
