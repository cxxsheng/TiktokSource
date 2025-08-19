package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260370A2e;
import X.C260390A2g;
import X.C268440AXf;
import X.C268450AXg;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AudioInfo__ProtoDecoder implements IProtoDecoder<C268450AXg> {
    public static final C268440AXf Companion;
    public static final InterfaceC21248117ym<C268450AXg> META;
    public static final InterfaceC21252217zR meta_audio_id;
    public static final InterfaceC21252217zR meta_file_hash;
    public static final InterfaceC21252217zR meta_song_patten;
    public static final InterfaceC21252217zR meta_url;
    public static final InterfaceC21252217zR meta_volume_lufs;
    public static final InterfaceC21252217zR meta_volume_peak;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C268440AXf c268440AXf = new C268440AXf();
        Companion = c268440AXf;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("song_patten", 2, c0a2z, null);
        meta_song_patten = c21247917yk;
        C260370A2e c260370A2e = C260370A2e.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("volume_lufs", 4, c260370A2e, null);
        meta_volume_lufs = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("audio_id", 3, c0a2z, null);
        meta_audio_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("volume_peak", 5, c260370A2e, null);
        meta_volume_peak = c21247917yk4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("url", 1, c260390A2g, null);
        meta_url = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("file_hash", 9, c260390A2g, null);
        meta_file_hash = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk, c21247917yk4, c21247917yk5, c21247917yk3};
        AudioInfo__ProtoDecoder$Companion$META$1 audioInfo__ProtoDecoder$Companion$META$1 = new AudioInfo__ProtoDecoder$Companion$META$1(c268440AXf);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.KtvSongStruct.AudioInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C268450AXg.class, c21247617yh, arrayList, audioInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C268450AXg decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C268440AXf.LIZ(flexDataNode);
    }
}
