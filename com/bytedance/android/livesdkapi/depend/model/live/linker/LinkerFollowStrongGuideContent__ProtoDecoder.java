package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C0ANI;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerFollowStrongGuideContent__ProtoDecoder implements IProtoDecoder<LinkerFollowStrongGuideContent> {
    public static final C0ANI Companion;
    public static final InterfaceC21248117ym<LinkerFollowStrongGuideContent> META;
    public static final InterfaceC21252217zR meta_from_user;
    public static final InterfaceC21252217zR meta_from_user_type;
    public static final InterfaceC21252217zR meta_to_user_id;
    public static final InterfaceC21252217zR meta_to_user_open_id;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ANI c0ani = new C0ANI();
        Companion = c0ani;
        C21247917yk c21247917yk = new C21247917yk("from_user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(3049));
        meta_from_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("to_user_id", 2, C0A2Z.LIZJ, null);
        meta_to_user_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("from_user_type", 3, C260330A2a.LIZJ, null);
        meta_from_user_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("to_user_open_id", 5000, C260390A2g.LIZJ, null);
        meta_to_user_open_id = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk};
        LinkerFollowStrongGuideContent__ProtoDecoder$Companion$META$1 linkerFollowStrongGuideContent__ProtoDecoder$Companion$META$1 = new LinkerFollowStrongGuideContent__ProtoDecoder$Companion$META$1(c0ani);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerFollowStrongGuideContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(LinkerFollowStrongGuideContent.class, c21247617yh, arrayList, arrayList2, linkerFollowStrongGuideContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerFollowStrongGuideContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ANI.LIZ(flexDataNode);
    }
}
