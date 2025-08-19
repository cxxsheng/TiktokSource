package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0ALR;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C262090A8u;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerViolationReminderContent__ProtoDecoder implements IProtoDecoder<C262090A8u> {
    public static final C0ALR Companion;
    public static final InterfaceC21248117ym<C262090A8u> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ALR c0alr = new C0ALR();
        Companion = c0alr;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        meta_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, c260390A2g, null);
        meta_content = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        LinkerViolationReminderContent__ProtoDecoder$Companion$META$1 linkerViolationReminderContent__ProtoDecoder$Companion$META$1 = new LinkerViolationReminderContent__ProtoDecoder$Companion$META$1(c0alr);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerViolationReminderContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C262090A8u.class, c21247617yh, arrayList, linkerViolationReminderContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C262090A8u decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ALR.LIZ(flexDataNode);
    }
}
