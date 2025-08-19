package com.bytedance.android.livesdkapi.depend.model.live.room;

import X.C21247617yh;
import X.C21247717yi;
import X.C265290ALc;
import X.InterfaceC21248117ym;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EnterRoomBizParams__ProtoDecoder implements IProtoDecoder<EnterRoomBizParams> {
    public static final C265290ALc Companion;
    public static final InterfaceC21248117ym<EnterRoomBizParams> META;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265290ALc c265290ALc = new C265290ALc();
        Companion = c265290ALc;
        META = new C21247717yi(EnterRoomBizParams.class, new C21247617yh("webcast.api.room.EnterRoomBizParams"), new ArrayList(), new EnterRoomBizParams__ProtoDecoder$Companion$META$1(c265290ALc));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EnterRoomBizParams decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        new FlexDataNode().initWith(reader, META);
        return new EnterRoomBizParams();
    }
}
