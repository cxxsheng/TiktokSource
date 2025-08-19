package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.fetcher;

import X.C713800RsV;
import X.C713950Rsk;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.NPNLEExtraKeyDefinition;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLEStyStickerAnim;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseFetcher;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class InfoStickerFetcher extends BaseFetcher<LinkedList<BaseStickerParams>> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0734  */
    /* JADX WARN: Type inference failed for: r4v25, types: [com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams, com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v156 */
    /* JADX WARN: Type inference failed for: r5v158 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.LinkedList<com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams> LIZJ(com.bytedance.ies.nle.editor_jni.NLEModel r29) {
        /*
            Method dump skipped, instructions count: 2439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.fetcher.InfoStickerFetcher.LIZJ(com.bytedance.ies.nle.editor_jni.NLEModel):java.util.LinkedList");
    }

    public static String LIZLLL(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Uri.parse(str).getQueryParameter("resource_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ba.pac.man.ope19.st.fet.InfoStickerFetcher", "getRelatedEffectId", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static void LIZIZ(BaseStickerParams baseStickerParams, NLETrackSlot nLETrackSlot) {
        ArrayList<String> arrayListLJJLI;
        boolean z;
        baseStickerParams.setLayer(nLETrackSlot.LIZJ());
        baseStickerParams.setSubLayer(baseStickerParams.getLayer() % 1000);
        long j = 1000;
        baseStickerParams.setStartTime(nLETrackSlot.LJIIJJI() / j);
        long jLIZIZ = -2;
        if (nLETrackSlot.LIZIZ() != -2) {
            jLIZIZ = nLETrackSlot.LIZIZ() / j;
        }
        baseStickerParams.setEndTime(jLIZIZ);
        baseStickerParams.setX(C713950Rsk.LIZJ(nLETrackSlot.LJIIL()));
        baseStickerParams.setY(C713950Rsk.LIZLLL(nLETrackSlot.LJIILIIL()));
        baseStickerParams.setRotation(nLETrackSlot.LJIIIZ());
        baseStickerParams.setScale(nLETrackSlot.LJIIJ());
        baseStickerParams.setMirrorX(nLETrackSlot.LJFF());
        baseStickerParams.setMirrorY(nLETrackSlot.LJI());
        baseStickerParams.setPreviewIconPath(nLETrackSlot.getExtra("previewIconPath"));
        ArrayList<NLETrackSlot> arrayListLJJL = nLETrackSlot.LJJL();
        boolean z2 = false;
        if ((arrayListLJJL == null || arrayListLJJL.isEmpty()) && ((arrayListLJJLI = nLETrackSlot.LJJLI()) == null || arrayListLJJLI.isEmpty())) {
            z = false;
        } else {
            z = true;
        }
        baseStickerParams.setHasKeyFrames(z);
        String extra = nLETrackSlot.getExtra(NPNLEExtraKeyDefinition.CUSTOM_INFO_NOT_EDITABLE());
        if (extra == null || extra.length() == 0) {
            z2 = true;
        }
        baseStickerParams.setEditable(z2);
        NLESegmentSticker nLESegmentStickerLIZ = NLESegmentSticker.LIZ(nLETrackSlot.LJJLIIIJILLIZJL());
        if (nLESegmentStickerLIZ != null) {
            baseStickerParams.setAlpha(nLESegmentStickerLIZ.getAlpha());
            if (nLESegmentStickerLIZ.LIZIZ() == null) {
                baseStickerParams.setAnimation(null);
            } else {
                NLEStyStickerAnim nLEStyStickerAnimLIZIZ = nLESegmentStickerLIZ.LIZIZ();
                if (nLEStyStickerAnimLIZIZ != null) {
                    if (baseStickerParams.getAnimation() == null) {
                        baseStickerParams.setAnimation(new C713800RsV());
                    }
                    C713800RsV animation = baseStickerParams.getAnimation();
                    if (animation != null) {
                        animation.LIZJ = Integer.valueOf(nLEStyStickerAnimLIZIZ.LIZJ() / 1000);
                        animation.LJ = Integer.valueOf(nLEStyStickerAnimLIZIZ.LJFF() / 1000);
                        animation.LIZ = nLEStyStickerAnimLIZIZ.LIZLLL();
                        NLEResourceNode nLEResourceNodeLIZIZ = nLEStyStickerAnimLIZIZ.LIZIZ();
                        if (nLEResourceNodeLIZIZ != null) {
                            animation.LIZIZ = nLEResourceNodeLIZIZ.LJ();
                        }
                        NLEResourceNode nLEResourceNodeLJ = nLEStyStickerAnimLIZIZ.LJ();
                        if (nLEResourceNodeLJ != null) {
                            animation.LIZLLL = nLEResourceNodeLJ.LJ();
                        }
                    }
                }
            }
        }
        baseStickerParams.setUuid(nLETrackSlot.getUUID());
        baseStickerParams.setSlot(nLETrackSlot);
    }
}
