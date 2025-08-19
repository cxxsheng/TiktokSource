package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C265380ALl;
import X.C265390ALm;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BattleMultipleMatchesUserInfo__ProtoDecoder implements IProtoDecoder<C265380ALl> {
    public static final C265390ALm Companion;
    public static final InterfaceC21248117ym<C265380ALl> META;
    public static final InterfaceC21252217zR meta_win_count;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265390ALm c265390ALm = new C265390ALm();
        Companion = c265390ALm;
        C21247917yk c21247917yk = new C21247917yk("win_count", 1, C0A2Z.LIZJ, null);
        meta_win_count = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        BattleMultipleMatchesUserInfo__ProtoDecoder$Companion$META$1 battleMultipleMatchesUserInfo__ProtoDecoder$Companion$META$1 = new BattleMultipleMatchesUserInfo__ProtoDecoder$Companion$META$1(c265390ALm);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultipleMatchesUserInfo");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C265380ALl.class, c21247617yh, arrayList, battleMultipleMatchesUserInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C265380ALl decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265390ALm.LIZ(flexDataNode);
    }
}
