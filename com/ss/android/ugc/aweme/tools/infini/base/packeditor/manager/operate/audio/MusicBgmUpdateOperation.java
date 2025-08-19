package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio;

import X.C712020Rpd;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MusicBgmUpdateOperation extends BaseOperation {
    public final MusicParams LIZLLL;

    public MusicBgmUpdateOperation(MusicParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
        if (params.LIZJ != null) {
            if (params.LJIJJLI == null) {
                LJI(" 0.init MusicBgmParams expected has musicId");
                return;
            }
            return;
        }
        throw new IllegalArgumentException("MusicBgmOperation.filePath can not be null");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        String uuid;
        NLETrack next;
        NLETrackSlot nLETrackSlot;
        String uuid2;
        String uuid3;
        NLETrackSlot next2;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            uuid = null;
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (Intrinsics.areEqual(C712020Rpd.LIZIZ(nLETrack), this.LIZLLL.LIZ.name())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack2 = next;
        if (nLETrack2 != null) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack2.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (NLESegmentAudio.dynamicCast((NLENode) next2.LJJLIIIJILLIZJL()) != null) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            nLETrackSlot = next2;
            if (nLETrackSlot == null) {
                nLETrackSlot = null;
            }
        } else {
            nLETrack2 = null;
            nLETrackSlot = null;
        }
        StringBuilder sb = new StringBuilder(" 1.find track ");
        if (nLETrack2 != null) {
            uuid2 = nLETrack2.getUUID();
        } else {
            uuid2 = null;
        }
        sb.append(uuid2);
        sb.append(" slot ");
        if (nLETrackSlot != null) {
            uuid3 = nLETrackSlot.getUUID();
        } else {
            uuid3 = null;
        }
        sb.append(uuid3);
        LJFF(sb.toString());
        if (nLETrackSlot != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" 2.update ");
            if (nLETrack2 != null) {
                uuid = nLETrack2.getUUID();
            }
            sb2.append(uuid);
            sb2.append(" slot ");
            sb2.append(nLETrackSlot.getUUID());
            sb2.append(' ');
            LJFF(StringBuilderCache.release(sb2));
            LJIIIIZZ(nLETrackSlot);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.bytedance.ies.nle.editor_jni.NLETrackSlot r7) {
        /*
            r6 = this;
            java.lang.String r0 = "slot"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.ies.nle.editor_jni.NLESegment r0 = r7.LJJLIIIJILLIZJL()
            com.bytedance.ies.nle.editor_jni.NLESegmentAudio r5 = com.bytedance.ies.nle.editor_jni.NLESegmentAudio.dynamicCast(r0)
            if (r5 == 0) goto L58
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams r0 = r6.LIZLLL
            java.lang.String r0 = r0.LJIJJLI
            r4 = 1
            if (r0 == 0) goto L2a
            com.bytedance.ies.nle.editor_jni.NLEResourceNode r3 = r5.getResource()
            com.bytedance.ies.nle.editor_jni.NLEMusicResourceProtocol r2 = new com.bytedance.ies.nle.editor_jni.NLEMusicResourceProtocol
            long r0 = com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI.new_NLEMusicResourceProtocol(r0)
            r2.<init>(r0, r4)
            java.lang.String r0 = r2.LIZIZ()
            r3.LJIILL(r0)
        L2a:
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams r0 = r6.LIZLLL
            boolean r0 = r0.LJIL
            if (r0 == 0) goto L7e
            int r0 = com.bytedance.ies.nle.editor_jni.NLESegmentAudio.getREPEAT_INFINITE()
        L34:
            r5.setRepeatCount(r0)
            com.bytedance.ies.nle.editor_jni.NLEResourceAV r2 = r5.getAVFile()
            if (r2 == 0) goto L58
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams r0 = r6.LIZLLL
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams$MVType r0 = r0.LJJ
            if (r0 == 0) goto L7b
            int[] r1 = X.C712120Rpn.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r4) goto L78
            r0 = 2
            if (r1 == r0) goto L75
            r0 = 3
            if (r1 != r0) goto L7b
            com.bytedance.ies.nle.editor_jni.NLEResType r0 = com.bytedance.ies.nle.editor_jni.NLEResType.MUSIC_MV_AUDIO
        L55:
            r2.LJIJ(r0)
        L58:
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams r0 = r6.LIZLLL
            java.lang.String r1 = r0.LJIJJLI
            if (r1 == 0) goto L68
            java.lang.String r0 = "d_bgmId"
            r7.setExtra(r0, r1)
            java.lang.String r0 = "slot_extra_music_id"
            r7.setExtra(r0, r1)
        L68:
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioUpdateOperation r1 = new com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioUpdateOperation
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams r0 = r6.LIZLLL
            r1.<init>(r0)
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams r0 = r6.LIZLLL
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioUpdateOperation.LJIIIIZZ(r7, r0)
            return
        L75:
            com.bytedance.ies.nle.editor_jni.NLEResType r0 = com.bytedance.ies.nle.editor_jni.NLEResType.ALGORITHM_MV_AUDIO
            goto L55
        L78:
            com.bytedance.ies.nle.editor_jni.NLEResType r0 = com.bytedance.ies.nle.editor_jni.NLEResType.NORMAL_MV_AUDIO
            goto L55
        L7b:
            com.bytedance.ies.nle.editor_jni.NLEResType r0 = com.bytedance.ies.nle.editor_jni.NLEResType.AUDIO
            goto L55
        L7e:
            int r0 = com.bytedance.ies.nle.editor_jni.NLESegmentAudio.getREPEAT_NORMAL()
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicBgmUpdateOperation.LJIIIIZZ(com.bytedance.ies.nle.editor_jni.NLETrackSlot):void");
    }
}
