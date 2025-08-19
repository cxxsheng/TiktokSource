package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C2590909yq;
import X.C2591109ys;
import X.InterfaceC21248117ym;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicGuideMessage_KtvAddSongGuideContent__ProtoDecoder implements IProtoDecoder<C2591109ys> {
    public static final C2590909yq Companion;
    public static final InterfaceC21248117ym<C2591109ys> META;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2590909yq c2590909yq = new C2590909yq();
        Companion = c2590909yq;
        META = new C21247717yi(C2591109ys.class, new C21247617yh("webcast.im.KtvAddSongGuideContent"), new ArrayList(), new LinkMicGuideMessage_KtvAddSongGuideContent__ProtoDecoder$Companion$META$1(c2590909yq));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2591109ys decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        new FlexDataNode().initWith(reader, META);
        return new C2591109ys();
    }
}
