package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1941407cH;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2448409br;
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
public final class ProjectDTaskInfo__ProtoDecoder implements IProtoDecoder<C1941407cH> {
    public static final C2448409br Companion;
    public static final InterfaceC21248117ym<C1941407cH> META;
    public static final InterfaceC21252217zR meta_award_url;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_fallback_context;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_left_task_count;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2448409br c2448409br = new C2448409br();
        Companion = c2448409br;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("award_url", 6, c260390A2g, null);
        meta_award_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("left_task_count", 7, C0A2Z.LIZJ, null);
        meta_left_task_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("fallback_context", 5, c260390A2g, null);
        meta_fallback_context = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2053));
        meta_icon = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2052));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk5, c21247917yk3, c21247917yk4};
        ProjectDTaskInfo__ProtoDecoder$Companion$META$1 projectDTaskInfo__ProtoDecoder$Companion$META$1 = new ProjectDTaskInfo__ProtoDecoder$Companion$META$1(c2448409br);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ProjectDTaskInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C1941407cH.class, c21247617yh, arrayList, projectDTaskInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1941407cH decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2448409br.LIZ(flexDataNode);
    }
}
