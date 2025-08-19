package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260310A1y;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AudioChatMessage__ProtoDecoder implements IProtoDecoder<AudioChatMessage> {
    public static final C260310A1y Companion;
    public static final InterfaceC21248117ym<AudioChatMessage> META;
    public static final InterfaceC21252217zR meta_audio_duration;
    public static final InterfaceC21252217zR meta_audio_url;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_rtf_content;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C260310A1y c260310A1y = new C260310A1y();
        Companion = c260310A1y;
        C21247917yk c21247917yk = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1321));
        meta_user = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, c260390A2g, null);
        meta_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("rtf_content", 7, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1320));
        meta_rtf_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("audio_url", 4, c260390A2g, null);
        meta_audio_url = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("audio_duration", 5, C0A2Z.LIZJ, null);
        meta_audio_duration = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("public_area_common", 6, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1319));
        meta_public_area_common = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1318));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk7, c21247917yk3, c21247917yk4, c21247917yk, c21247917yk2, c21247917yk6};
        AudioChatMessage__ProtoDecoder$Companion$META$1 audioChatMessage__ProtoDecoder$Companion$META$1 = new AudioChatMessage__ProtoDecoder$Companion$META$1(c260310A1y);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AudioChatMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(AudioChatMessage.class, c21247617yh, arrayList, arrayList2, audioChatMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AudioChatMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C260310A1y.LIZ(flexDataNode);
    }
}
