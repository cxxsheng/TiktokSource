package com.bytedance.android.livesdk.message.model.ag;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2426509Wa;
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
public final class ActivityMagicMessage__ProtoDecoder implements IProtoDecoder<ActivityMagicMessage> {
    public static final C2426509Wa Companion;
    public static final InterfaceC21248117ym<ActivityMagicMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_push_content;
    public static final InterfaceC21252217zR meta_push_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2426509Wa c2426509Wa = new C2426509Wa();
        Companion = c2426509Wa;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("push_id", 2, c260390A2g, null);
        meta_push_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("push_content", 3, c260390A2g, null);
        meta_push_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2319));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        ActivityMagicMessage__ProtoDecoder$Companion$META$1 activityMagicMessage__ProtoDecoder$Companion$META$1 = new ActivityMagicMessage__ProtoDecoder$Companion$META$1(c2426509Wa);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ActivityMagicMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ActivityMagicMessage.class, c21247617yh, arrayList, activityMagicMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ActivityMagicMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2426509Wa.LIZ(flexDataNode);
    }
}
