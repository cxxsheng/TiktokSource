package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0ABI;
import X.C0ABJ;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class VSRoomIDData__ProtoDecoder implements IProtoDecoder<C0ABJ> {
    public static final C0ABI Companion;
    public static final InterfaceC21248117ym<C0ABJ> META;
    public static final InterfaceC21252217zR meta_episode;
    public static final InterfaceC21252217zR meta_episode_stage;
    public static final InterfaceC21252217zR meta_room;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0ABI c0abi = new C0ABI();
        Companion = c0abi;
        C21247917yk c21247917yk = new C21247917yk("episode_stage", 1, C260330A2a.LIZJ, null);
        meta_episode_stage = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("episode", 2, new C21247617yh("webcast.data.Episode"), AFLambdaS301S0000000_5.get$arr$(2999));
        meta_episode = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("room", 3, new C21247617yh("webcast.data.Room"), AFLambdaS301S0000000_5.get$arr$(3000));
        meta_room = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        VSRoomIDData__ProtoDecoder$Companion$META$1 vSRoomIDData__ProtoDecoder$Companion$META$1 = new VSRoomIDData__ProtoDecoder$Companion$META$1(c0abi);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.show.SchemaInfoData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0ABJ.class, c21247617yh, arrayList, vSRoomIDData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ABJ decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ABI.LIZ(flexDataNode);
    }
}
