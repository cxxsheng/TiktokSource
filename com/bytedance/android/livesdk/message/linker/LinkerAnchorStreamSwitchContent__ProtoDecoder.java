package com.bytedance.android.livesdk.message.linker;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2471109fW;
import X.C260360A2d;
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
public final class LinkerAnchorStreamSwitchContent__ProtoDecoder implements IProtoDecoder<LinkerAnchorStreamSwitchContent> {
    public static final C2471109fW Companion;
    public static final InterfaceC21248117ym<LinkerAnchorStreamSwitchContent> META;
    public static final InterfaceC21252217zR meta_anchor_open_user_id;
    public static final InterfaceC21252217zR meta_anchor_user_id;
    public static final InterfaceC21252217zR meta_linked_users;
    public static final InterfaceC21252217zR meta_use_backup_stream;
    public static final InterfaceC21252217zR meta_version;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2471109fW c2471109fW = new C2471109fW();
        Companion = c2471109fW;
        C21247917yk c21247917yk = new C21247917yk("use_backup_stream", 1, C260360A2d.LIZJ, null);
        meta_use_backup_stream = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("linked_users", 3, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(1253));
        meta_linked_users = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("version", 4, c0a2z, null);
        meta_version = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("anchor_open_user_id", 5000, C260390A2g.LIZJ, null);
        meta_anchor_open_user_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("anchor_user_id", 2, c0a2z, null);
        meta_anchor_user_id = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk5, c21247917yk4, c21247917yk3};
        LinkerAnchorStreamSwitchContent__ProtoDecoder$Companion$META$1 linkerAnchorStreamSwitchContent__ProtoDecoder$Companion$META$1 = new LinkerAnchorStreamSwitchContent__ProtoDecoder$Companion$META$1(c2471109fW);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerAnchorStreamSwitchContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(LinkerAnchorStreamSwitchContent.class, c21247617yh, arrayList, arrayList2, linkerAnchorStreamSwitchContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerAnchorStreamSwitchContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2471109fW.LIZ(flexDataNode);
    }
}
