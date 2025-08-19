package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AH4;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PreviewSwitch__ProtoDecoder implements IProtoDecoder<PreviewSwitch> {
    public static final C0AH4 Companion;
    public static final InterfaceC21248117ym<PreviewSwitch> META;
    public static final InterfaceC21252217zR meta_assist_label;
    public static final InterfaceC21252217zR meta_dynamic_label;
    public static final InterfaceC21252217zR meta_extend_area;
    public static final InterfaceC21252217zR meta_preview_guide;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AH4 c0ah4 = new C0AH4();
        Companion = c0ah4;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("extend_area", 5, c260330A2a, null);
        meta_extend_area = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("dynamic_label", 3, c260330A2a, null);
        meta_dynamic_label = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("preview_guide", 2, c260330A2a, null);
        meta_preview_guide = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260330A2a, null);
        meta_title = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("assist_label", 4, c260330A2a, null);
        meta_assist_label = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3, c21247917yk4, c21247917yk5};
        PreviewSwitch__ProtoDecoder$Companion$META$1 previewSwitch__ProtoDecoder$Companion$META$1 = new PreviewSwitch__ProtoDecoder$Companion$META$1(c0ah4);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PreviewExposeData.PreviewSwitch");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(PreviewSwitch.class, c21247617yh, arrayList, arrayList2, previewSwitch__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PreviewSwitch decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AH4.LIZ(flexDataNode);
    }
}
