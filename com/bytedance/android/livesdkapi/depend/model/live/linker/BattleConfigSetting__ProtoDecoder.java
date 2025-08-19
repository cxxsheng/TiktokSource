package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C21247617yh;
import X.C21247817yj;
import X.C265280ALb;
import X.InterfaceC21248117ym;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BattleConfigSetting__ProtoDecoder implements IProtoDecoder<BattleConfigSetting> {
    public static final C265280ALb Companion;
    public static final InterfaceC21248117ym<BattleConfigSetting> META;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265280ALb c265280ALb = new C265280ALb();
        Companion = c265280ALb;
        META = new C21247817yj(BattleConfigSetting.class, new C21247617yh("webcast.data.BattleConfigSetting"), new ArrayList(), new ArrayList(), new BattleConfigSetting__ProtoDecoder$Companion$META$1(c265280ALb));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public BattleConfigSetting decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        BattleConfigSetting battleConfigSetting = new BattleConfigSetting();
        ((ReflectiveFlexDataNode) battleConfigSetting.getDataNode()).setupFieldValueMapFrom(flexDataNode);
        return battleConfigSetting;
    }
}
