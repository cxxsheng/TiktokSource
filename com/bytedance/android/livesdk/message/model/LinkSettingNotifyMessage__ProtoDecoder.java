package com.bytedance.android.livesdk.message.model;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2453709ci;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkSettingNotifyMessage__ProtoDecoder implements IProtoDecoder<LinkSettingNotifyMessage> {
    public static final C2453709ci Companion;
    public static final InterfaceC21248117ym<LinkSettingNotifyMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_paied_or_time_limit_change_content;
    public static final InterfaceC21252217zR meta_settings;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2453709ci c2453709ci = new C2453709ci();
        Companion = c2453709ci;
        C21247917yk c21247917yk = new C21247917yk("settings", 2, new C1607280rop(new C21247617yh("webcast.data.LinkmicSetting")), AFLambdaS301S0000000_5.get$arr$(1817));
        meta_settings = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("paied_or_time_limit_change_content", 10, new C21247617yh("webcast.im.PaiedOrTimeLimitChangeContent"), AFLambdaS301S0000000_5.get$arr$(1816));
        meta_paied_or_time_limit_change_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1815));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        LinkSettingNotifyMessage__ProtoDecoder$Companion$META$1 linkSettingNotifyMessage__ProtoDecoder$Companion$META$1 = new LinkSettingNotifyMessage__ProtoDecoder$Companion$META$1(c2453709ci);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkSettingNotifyMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkSettingNotifyMessage.class, c21247617yh, arrayList, arrayList2, linkSettingNotifyMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkSettingNotifyMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2453709ci.LIZ(flexDataNode);
    }
}
