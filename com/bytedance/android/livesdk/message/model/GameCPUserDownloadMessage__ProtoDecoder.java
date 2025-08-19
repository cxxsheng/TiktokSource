package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2463609eJ;
import X.C2463709eK;
import X.C260330A2a;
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
public final class GameCPUserDownloadMessage__ProtoDecoder implements IProtoDecoder<C2463709eK> {
    public static final C2463609eJ Companion;
    public static final InterfaceC21248117ym<C2463709eK> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_download_game_name;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_user_download_content;
    public static final InterfaceC21252217zR meta_user_download_count;
    public static final InterfaceC21252217zR meta_user_nick_name;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2463609eJ c2463609eJ = new C2463609eJ();
        Companion = c2463609eJ;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_nick_name", 2, c260390A2g, null);
        meta_user_nick_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user_download_count", 3, C0A2Z.LIZJ, null);
        meta_user_download_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user_download_content", 4, c260390A2g, null);
        meta_user_download_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("download_game_name", 5, c260390A2g, null);
        meta_download_game_name = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("type", 6, C260330A2a.LIZJ, null);
        meta_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1481));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk2, c21247917yk, c21247917yk4, c21247917yk5, c21247917yk3};
        GameCPUserDownloadMessage__ProtoDecoder$Companion$META$1 gameCPUserDownloadMessage__ProtoDecoder$Companion$META$1 = new GameCPUserDownloadMessage__ProtoDecoder$Companion$META$1(c2463609eJ);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GameCPUserDownloadMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C2463709eK.class, c21247617yh, arrayList, gameCPUserDownloadMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2463709eK decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2463609eJ.LIZ(flexDataNode);
    }
}
