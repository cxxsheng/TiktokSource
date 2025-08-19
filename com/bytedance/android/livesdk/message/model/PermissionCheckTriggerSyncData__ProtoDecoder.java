package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1884407Jn;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2424309Ve;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PermissionCheckTriggerSyncData__ProtoDecoder implements IProtoDecoder<C1884407Jn> {
    public static final C2424309Ve Companion;
    public static final InterfaceC21248117ym<C1884407Jn> META;
    public static final InterfaceC21252217zR meta_max_delay_time;
    public static final InterfaceC21252217zR meta_trigger;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2424309Ve c2424309Ve = new C2424309Ve();
        Companion = c2424309Ve;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("trigger", 1, c0a2z, null);
        meta_trigger = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("max_delay_time", 2, c0a2z, null);
        meta_max_delay_time = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        PermissionCheckTriggerSyncData__ProtoDecoder$Companion$META$1 permissionCheckTriggerSyncData__ProtoDecoder$Companion$META$1 = new PermissionCheckTriggerSyncData__ProtoDecoder$Companion$META$1(c2424309Ve);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PermissionCheckTriggerSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1884407Jn.class, c21247617yh, arrayList, permissionCheckTriggerSyncData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1884407Jn decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2424309Ve.LIZ(flexDataNode);
    }
}
