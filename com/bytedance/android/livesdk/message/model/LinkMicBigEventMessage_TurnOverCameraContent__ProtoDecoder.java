package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C2590609yn;
import X.C2590709yo;
import X.InterfaceC21248117ym;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicBigEventMessage_TurnOverCameraContent__ProtoDecoder implements IProtoDecoder<C2590709yo> {
    public static final C2590609yn Companion;
    public static final InterfaceC21248117ym<C2590709yo> META;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2590609yn c2590609yn = new C2590609yn();
        Companion = c2590609yn;
        META = new C21247717yi(C2590709yo.class, new C21247617yh("webcast.im.TurnOverCameraContent"), new ArrayList(), new LinkMicBigEventMessage_TurnOverCameraContent__ProtoDecoder$Companion$META$1(c2590609yn));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2590709yo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        new FlexDataNode().initWith(reader, META);
        return new C2590709yo();
    }
}
