package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C2590809yp;
import X.C2591009yr;
import X.InterfaceC21248117ym;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicGuideMessage_CallToLinkmicContent__ProtoDecoder implements IProtoDecoder<C2591009yr> {
    public static final C2590809yp Companion;
    public static final InterfaceC21248117ym<C2591009yr> META;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2590809yp c2590809yp = new C2590809yp();
        Companion = c2590809yp;
        META = new C21247717yi(C2591009yr.class, new C21247617yh("webcast.im.CallToLinkmicContent"), new ArrayList(), new LinkMicGuideMessage_CallToLinkmicContent__ProtoDecoder$Companion$META$1(c2590809yp));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2591009yr decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        new FlexDataNode().initWith(reader, META);
        return new C2591009yr();
    }
}
