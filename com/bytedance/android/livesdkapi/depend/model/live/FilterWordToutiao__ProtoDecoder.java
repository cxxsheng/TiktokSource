package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C263980AGb;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FilterWordToutiao__ProtoDecoder implements IProtoDecoder<FilterWordToutiao> {
    public static final C263980AGb Companion;
    public static final InterfaceC21248117ym<FilterWordToutiao> META;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_is_selected;
    public static final InterfaceC21252217zR meta_name;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C263980AGb c263980AGb = new C263980AGb();
        Companion = c263980AGb;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c260390A2g, null);
        meta_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("name", 3, c260390A2g, null);
        meta_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("is_selected", 2, C260360A2d.LIZJ, null);
        meta_is_selected = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        FilterWordToutiao__ProtoDecoder$Companion$META$1 filterWordToutiao__ProtoDecoder$Companion$META$1 = new FilterWordToutiao__ProtoDecoder$Companion$META$1(c263980AGb);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.FilterWord");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(FilterWordToutiao.class, c21247617yh, arrayList, filterWordToutiao__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FilterWordToutiao decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263980AGb.LIZ(flexDataNode);
    }
}
