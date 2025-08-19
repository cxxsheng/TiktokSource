package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C262710ABe;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ToolbarBackgroundConfig__ProtoDecoder implements IProtoDecoder<ToolbarBackgroundConfig> {
    public static final C262710ABe Companion;
    public static final InterfaceC21248117ym<ToolbarBackgroundConfig> META;
    public static final InterfaceC21252217zR meta_color;
    public static final InterfaceC21252217zR meta_image;
    public static final InterfaceC21252217zR meta_switch;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262710ABe c262710ABe = new C262710ABe();
        Companion = c262710ABe;
        C21247917yk c21247917yk = new C21247917yk("image", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2969));
        meta_image = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("switch", 3, C0A2Z.LIZJ, null);
        meta_switch = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("color", 1, C260390A2g.LIZJ, null);
        meta_color = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        ToolbarBackgroundConfig__ProtoDecoder$Companion$META$1 toolbarBackgroundConfig__ProtoDecoder$Companion$META$1 = new ToolbarBackgroundConfig__ProtoDecoder$Companion$META$1(c262710ABe);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ToolbarBackgroundConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ToolbarBackgroundConfig.class, c21247617yh, arrayList, toolbarBackgroundConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ToolbarBackgroundConfig decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262710ABe.LIZ(flexDataNode);
    }
}
