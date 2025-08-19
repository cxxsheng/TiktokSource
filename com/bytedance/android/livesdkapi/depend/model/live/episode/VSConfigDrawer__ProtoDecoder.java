package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C262550AAo;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class VSConfigDrawer__ProtoDecoder implements IProtoDecoder<VSConfigDrawer> {
    public static final C262550AAo Companion;
    public static final InterfaceC21248117ym<VSConfigDrawer> META;
    public static final InterfaceC21252217zR meta_drawer;
    public static final InterfaceC21252217zR meta_drawer_background;
    public static final InterfaceC21252217zR meta_drawer_label;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262550AAo c262550AAo = new C262550AAo();
        Companion = c262550AAo;
        C21247917yk c21247917yk = new C21247917yk("drawer_background", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2979));
        meta_drawer_background = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("drawer", 1, new C21247617yh("webcast.data.MatchDrawer"), AFLambdaS301S0000000_5.get$arr$(2978));
        meta_drawer = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("drawer_label", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2980));
        meta_drawer_label = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        VSConfigDrawer__ProtoDecoder$Companion$META$1 vSConfigDrawer__ProtoDecoder$Companion$META$1 = new VSConfigDrawer__ProtoDecoder$Companion$META$1(c262550AAo);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VSConfigDrawer");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(VSConfigDrawer.class, c21247617yh, arrayList, vSConfigDrawer__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VSConfigDrawer decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262550AAo.LIZ(flexDataNode);
    }
}
