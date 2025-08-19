package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C263750AFe;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerResumeAudienceContent__ProtoDecoder implements IProtoDecoder<LinkerResumeAudienceContent> {
    public static final C263750AFe Companion;
    public static final InterfaceC21248117ym<LinkerResumeAudienceContent> META;
    public static final InterfaceC21252217zR meta_linked_users;
    public static final InterfaceC21252217zR meta_live_core_ext_info;
    public static final InterfaceC21252217zR meta_rtc_ext_info;
    public static final InterfaceC21252217zR meta_version;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C263750AFe c263750AFe = new C263750AFe();
        Companion = c263750AFe;
        C21247917yk c21247917yk = new C21247917yk("linked_users", 3, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(3065));
        meta_linked_users = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("version", 4, C0A2Z.LIZJ, null);
        meta_version = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("live_core_ext_info", 2, c260390A2g, null);
        meta_live_core_ext_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("rtc_ext_info", 1, c260390A2g, null);
        meta_rtc_ext_info = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk4, c21247917yk2};
        LinkerResumeAudienceContent__ProtoDecoder$Companion$META$1 linkerResumeAudienceContent__ProtoDecoder$Companion$META$1 = new LinkerResumeAudienceContent__ProtoDecoder$Companion$META$1(c263750AFe);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerResumeAudienceContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(LinkerResumeAudienceContent.class, c21247617yh, arrayList, arrayList2, linkerResumeAudienceContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerResumeAudienceContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263750AFe.LIZ(flexDataNode);
    }
}
