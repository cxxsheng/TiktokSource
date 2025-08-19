package com.bytedance.android.livesdk.message.model;

import X.C0AO1;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class UserHighScoreSongTag__ProtoDecoder implements IProtoDecoder<UserHighScoreSongTag> {
    public static final C0AO1 Companion;
    public static final InterfaceC21248117ym<UserHighScoreSongTag> META;
    public static final InterfaceC21252217zR meta_bg_color;
    public static final InterfaceC21252217zR meta_high_score_song_count;
    public static final InterfaceC21252217zR meta_icon;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0AO1 c0ao1 = new C0AO1();
        Companion = c0ao1;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("icon", 2, c260390A2g, null);
        meta_icon = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("high_score_song_count", 1, c260390A2g, null);
        meta_high_score_song_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("bg_color", 3, new C1607280rop(c260390A2g), null);
        meta_bg_color = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        UserHighScoreSongTag__ProtoDecoder$Companion$META$1 userHighScoreSongTag__ProtoDecoder$Companion$META$1 = new UserHighScoreSongTag__ProtoDecoder$Companion$META$1(c0ao1);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.UserHighScoreSongTag");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(UserHighScoreSongTag.class, c21247617yh, arrayList, arrayList2, userHighScoreSongTag__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public UserHighScoreSongTag decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AO1.LIZ(flexDataNode);
    }
}
