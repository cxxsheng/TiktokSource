package com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle;

import X.C754980Tcj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLECanvasType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentTimeEffect;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETimeEffect;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.effect.EffectListModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.familiar.canvas.PhotoCanvasBackground;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class NLEAVExtraKt {
    public static final void LJFF(MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData) {
        if (multiEditVideoSegmentRecordData.startTime <= 0) {
            multiEditVideoSegmentRecordData.startTime = 0L;
        }
        if (multiEditVideoSegmentRecordData.endTime <= 0) {
            multiEditVideoSegmentRecordData.endTime = multiEditVideoSegmentRecordData.videoLength / 1000;
        }
    }

    public static final NLEStyCanvas LIZIZ(CanvasVideoData canvasVideoData) {
        if (canvasVideoData != null && canvasVideoData.getBackground() != null) {
            NLEStyCanvas nLEStyCanvas = new NLEStyCanvas();
            PhotoCanvasBackground background = canvasVideoData.getBackground();
            Intrinsics.checkNotNull(background);
            int type = background.getType();
            if (type != 0) {
                if (type != 2) {
                    if (type == 3) {
                        nLEStyCanvas.LJIJJ(NLECanvasType.IMAGE);
                        NLEResourceNode nLEResourceNode = new NLEResourceNode();
                        PhotoCanvasBackground background2 = canvasVideoData.getBackground();
                        Intrinsics.checkNotNull(background2);
                        nLEResourceNode.LJIILJJIL(background2.getFilePath());
                        nLEStyCanvas.LJIJ(nLEResourceNode);
                    }
                    return nLEStyCanvas;
                }
                nLEStyCanvas.LJIJJ(NLECanvasType.GRADIENT_COLOR);
                Intrinsics.checkNotNull(canvasVideoData.getBackground());
                nLEStyCanvas.LJIJI(r0.getStartColor());
                Intrinsics.checkNotNull(canvasVideoData.getBackground());
                nLEStyCanvas.LJIIZILJ(r0.getEndColor());
                return nLEStyCanvas;
            }
            nLEStyCanvas.LJIJJ(NLECanvasType.COLOR);
            Intrinsics.checkNotNull(canvasVideoData.getBackground());
            nLEStyCanvas.LJIILLIIL(r0.getStartColor());
            return nLEStyCanvas;
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.ies.nle.editor_jni.NLETimeEffect LIZLLL(com.ss.android.ugc.aweme.draft.model.AwemeDraft r8) {
        /*
            r4 = 0
            if (r8 != 0) goto L4
            return r4
        L4:
            com.ss.android.ugc.aweme.effect.EffectListModel r0 = r8.LJJJI()
            if (r0 == 0) goto L6d
            java.util.ArrayList r0 = r0.LIZ()
            if (r0 == 0) goto L6d
            java.util.Iterator r1 = r0.iterator()
        L14:
            boolean r0 = r1.hasNext()
            r3 = 2
            if (r0 == 0) goto L9f
            java.lang.Object r2 = r1.next()
            r0 = r2
            com.ss.android.ugc.aweme.effect.EffectPointModel r0 = (com.ss.android.ugc.aweme.effect.EffectPointModel) r0
            int r0 = r0.getType()
            if (r0 != r3) goto L14
        L28:
            com.ss.android.ugc.aweme.effect.EffectPointModel r2 = (com.ss.android.ugc.aweme.effect.EffectPointModel) r2
            if (r2 == 0) goto L6d
            X.0Tci r7 = new X.0Tci
            int r1 = r8.LLIIIILZ()
            int r0 = r8.LLF()
            r7.<init>(r2, r1, r0)
            com.bytedance.ies.nle.editor_jni.NLETimeEffect r4 = new com.bytedance.ies.nle.editor_jni.NLETimeEffect
            r4.<init>()
            com.bytedance.ies.nle.editor_jni.NLESegmentTimeEffect r2 = new com.bytedance.ies.nle.editor_jni.NLESegmentTimeEffect
            r2.<init>()
            com.ss.android.ugc.aweme.effect.EffectPointModel r1 = r7.LIZ
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r0 = r1.getType()
            if (r0 == r3) goto L6e
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLETimeEffectType r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLETimeEffectType.NORMAL
        L52:
            long r0 = r0.getType()
            r2.LIZLLL(r0)
            r4.LJJJJ(r2)
            int r0 = r7.LIZIZ
            long r5 = (long) r0
            r0 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r0
            long r5 = r5 * r2
            r4.LJJIJLIJ(r5)
            int r0 = r7.LIZJ
            long r0 = (long) r0
            long r0 = r0 * r2
            r4.LJJIII(r0)
        L6d:
            return r4
        L6e:
            java.lang.String r1 = r1.getKey()
            if (r1 == 0) goto L7b
            int r0 = r1.hashCode()
            switch(r0) {
                case 49: goto L94;
                case 50: goto L89;
                case 51: goto L7e;
                default: goto L7b;
            }
        L7b:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLETimeEffectType r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLETimeEffectType.NORMAL
            goto L52
        L7e:
            java.lang.String r0 = "3"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLETimeEffectType r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLETimeEffectType.SLOW
            goto L52
        L89:
            java.lang.String r0 = "2"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLETimeEffectType r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLETimeEffectType.REPEAT
            goto L52
        L94:
            java.lang.String r0 = "1"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLETimeEffectType r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLETimeEffectType.REWIND
            goto L52
        L9f:
            r2 = r4
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLEAVExtraKt.LIZLLL(com.ss.android.ugc.aweme.draft.model.AwemeDraft):com.bytedance.ies.nle.editor_jni.NLETimeEffect");
    }

    public static final String LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(StringsKt__StringsKt.removeSuffix(str, (CharSequence) str2));
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static final NLESegmentVideo LIZJ(EditVideoSegment editVideoSegment, CanvasVideoData canvasVideoData) {
        long start;
        long duration;
        float speed;
        Intrinsics.checkNotNullParameter(editVideoSegment, "<this>");
        NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
        VideoCutInfo videoCutInfo = editVideoSegment.getVideoCutInfo();
        if (videoCutInfo != null) {
            start = videoCutInfo.getStart();
        } else {
            start = 0;
        }
        long j = 1000;
        nLESegmentVideo.setTimeClipStart(start * j);
        VideoCutInfo videoCutInfo2 = editVideoSegment.getVideoCutInfo();
        if (videoCutInfo2 != null) {
            duration = videoCutInfo2.getEnd();
        } else {
            duration = editVideoSegment.getVideoFileInfo().getDuration();
        }
        nLESegmentVideo.setTimeClipEnd(duration * j);
        VideoCutInfo videoCutInfo3 = editVideoSegment.getVideoCutInfo();
        if (videoCutInfo3 != null) {
            speed = videoCutInfo3.getSpeed();
        } else {
            speed = 1.0f;
        }
        nLESegmentVideo.setSpeed(speed);
        nLESegmentVideo.setVolume(1.0f);
        nLESegmentVideo.setCanvasStyle(LIZIZ(canvasVideoData));
        return nLESegmentVideo;
    }

    public static final void LJ(NLETimeEffect nLETimeEffect, AwemeDraft draft) {
        String str;
        int iIntValue;
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (nLETimeEffect == null) {
            return;
        }
        C754980Tcj c754980Tcj = new C754980Tcj(nLETimeEffect);
        NLESegmentTimeEffect nLESegmentTimeEffectLIZ = NLESegmentTimeEffect.LIZ(c754980Tcj.LIZ.LJJJIL());
        EffectPointModel effectPointModel = new EffectPointModel();
        NLETimeEffect nLETimeEffect2 = c754980Tcj.LIZ;
        Intrinsics.checkNotNullParameter(nLETimeEffect2, "<this>");
        long j = 1000;
        effectPointModel.setStartPoint((int) (nLETimeEffect2.LJIIJJI() / j));
        effectPointModel.setEndPoint((int) (nLETimeEffect2.LIZIZ() / j));
        effectPointModel.setUiStartPoint((int) (nLETimeEffect2.LJIIJJI() / j));
        effectPointModel.setUiEndPoint((int) (nLETimeEffect2.LIZIZ() / j));
        long jLIZJ = nLESegmentTimeEffectLIZ.LIZJ();
        if (jLIZJ == NLETimeEffectType.REWIND.getType()) {
            str = ProfileManager.VERSION;
        } else if (jLIZJ == NLETimeEffectType.REPEAT.getType()) {
            str = "2";
        } else if (jLIZJ == NLETimeEffectType.SLOW.getType()) {
            str = "3";
        } else {
            str = "0";
        }
        effectPointModel.setKey(str);
        effectPointModel.setType(2);
        if (draft.LJJJI() == null) {
            EffectListModel effectListModel = new EffectListModel();
            effectListModel.LIZIZ(new ArrayList<>());
            draft.LLLIIL(effectListModel);
        }
        draft.LJJJI().LIZ().add(effectPointModel);
        String key = effectPointModel.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(key);
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        draft.LLLIIIL(iIntValue);
        draft.LLLZI(effectPointModel.getStartPoint());
        draft.LLLLZLL(effectPointModel.getEndPoint());
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJI(com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment r11, java.lang.String r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws kotlin.io.FileSystemException {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLEAVExtraKt.LJI(com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
