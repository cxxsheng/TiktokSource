package com.ss.android.ugc.aweme.tools.infini.cutsame.helper;

import X.C03KO;
import X.C0RK7;
import X.C1094960eUV;
import X.C1096780eXR;
import X.C1097530eYe;
import X.C1378330lrY;
import X.C1G59;
import X.C712030Rpe;
import X.C759160TjT;
import X.C765500Tth;
import X.InterfaceC1097720eYx;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.nle.editor_jni.CutSameJNI;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLERenderSetting;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyStickerAnim;
import com.bytedance.ies.nle.editor_jni.NLETextTemplateClip;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.publish.EditorAnrCrashFixSwitch;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.cut_ui.ItemCrop;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class InfiniCutSameVideoPresenter implements InterfaceC1097720eYx {
    public final InfiniWindowsPreviewApi LIZ;
    public final LifecycleOwner LIZIZ;

    @Override // X.InterfaceC1378370lrc
    public final int LIZJ(boolean z) {
        return 0;
    }

    @Override // X.InterfaceC1097720eYx
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.InterfaceC1378190lrK
    public final int LJIILL() {
        return 0;
    }

    @Override // X.InterfaceC1378190lrK
    public final void LJIJJLI(boolean z) {
    }

    @Override // X.InterfaceC1378190lrK
    public final int getDuration() {
        return (int) this.LIZ.Op0();
    }

    @Override // X.InterfaceC1378190lrK
    public final boolean isPlaying() {
        return this.LIZ.isPlaying();
    }

    @Override // X.InterfaceC1378190lrK
    public final int[] LJIILLIIL() {
        return new int[]{-1, -1};
    }

    @Override // X.InterfaceC1378190lrK
    public final int[] LJIIZILJ() {
        return new int[]{-1, -1};
    }

    @Override // X.InterfaceC1378190lrK
    public final void LJIJ() {
        this.LIZ.Mc0(InfiniWindowsPreviewApi.LoopMode.SINGLE, "cut_same");
    }

    @Override // X.InterfaceC1378190lrK
    public final int pause() {
        this.LIZ.mj(C1097530eYe.LIZIZ);
        return 0;
    }

    @Override // X.InterfaceC1378370lrc
    public final NLEModel getModel() {
        return this.LIZ.r5().getEditor().LIZ.LJIIIZ();
    }

    @Override // X.InterfaceC1378190lrK
    public final int prepare() {
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        C1G59.LIZJ(c0rk7, "CutSameAccess, commitNLEModel:");
        NLEEditor nLEEditor = this.LIZ.r5().getEditor().LIZ;
        nLEEditor.LIZJ();
        C1G59.LIZJ(c0rk7, "CutSameAccess, videoPlayer.prepare():");
        nLEEditor.LJFF();
        nLEEditor.LJIIZILJ();
        return 0;
    }

    @Override // X.InterfaceC1378190lrK
    public final int play() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("play: ");
        if (this.LIZ.r5().getEditor().LJIJJ.invoke().LJIIJ().state() == NLEPlayerState.STOPPED) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        this.LIZ.r5().getEditor().LJIJJ.invoke().LJIIJ().prepare();
        this.LIZ.rW(C1097530eYe.LIZIZ);
        return 0;
    }

    @Override // X.InterfaceC1378190lrK
    public final void LJIJI(Function1<? super Long, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.L40().observe(this.LIZIZ, new C03KO(new ALambdaS900S0100000_16(listener, (Function1<? super Throwable, Unit>) 1013)));
    }

    @Override // X.InterfaceC1378370lrc
    public final void LJFF(float f) {
        NLERenderSetting nLERenderSettingLJJLI;
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        NLEModel model = getModel();
        float fLIZJ = 0.5625f;
        if (model != null) {
            model.LJJLIIJ(0.5625f);
        }
        NLEModel model2 = getModel();
        Boolean boolValueOf = null;
        if (model2 != null && (arrayListLJJLIIIJL = model2.LJJLIIIJL()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (Intrinsics.areEqual(C712030Rpe.LIZJ(nLETrack), "cutsame")) {
                    arrayList.add(next);
                }
            }
            boolValueOf = Boolean.valueOf(!arrayList.isEmpty());
        }
        if (C759160TjT.LIZLLL(boolValueOf)) {
            NLEModel model3 = getModel();
            CutSameJNI.CutSameConsumer_updateRelativeSizeWhileGlobalCanvasChanged(NLEModel.LJJJJL(model3), model3, 0.5625f, f);
        }
        NLEModel model4 = getModel();
        if (model4 != null) {
            NLEModel model5 = getModel();
            if (model5 != null && (nLERenderSettingLJJLI = model5.LJJLI()) != null) {
                fLIZJ = nLERenderSettingLJJLI.LIZJ() / nLERenderSettingLJJLI.LIZIZ();
            }
            model4.LJJLIIJ(fLIZJ);
        }
    }

    @Override // X.InterfaceC1378370lrc
    public final void LJ(TextItem item) {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        NLETextTemplateClip next;
        Intrinsics.checkNotNullParameter(item, "item");
        NLEModel model = getModel();
        if (model != null && (arrayListLJJLIIIJL = model.LJJLIIIJL()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next2 = it.next();
                if (next2.LJJLJ() == NLETrackType.STICKER) {
                    arrayList.add(next2);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it3.hasNext()) {
                    NLETrackSlot next3 = it3.next();
                    NLESegmentTextSticker nLESegmentTextStickerLJIIIZ = NLESegmentTextSticker.LJIIIZ(next3.LJJLIIIJILLIZJL());
                    if (nLESegmentTextStickerLJIIIZ == null || !Intrinsics.areEqual(item.getMaterialId(), nLESegmentTextStickerLJIIIZ.getExtra("material_id"))) {
                        NLESegmentTextTemplate nLESegmentTextTemplateLIZJ = NLESegmentTextTemplate.LIZJ(next3.LJJLIIIJILLIZJL());
                        if (nLESegmentTextTemplateLIZJ != null) {
                            ArrayList<NLETextTemplateClip> arrayListLJFF = nLESegmentTextTemplateLIZJ.LJFF();
                            Intrinsics.checkNotNullExpressionValue(arrayListLJFF, "getTextClips(...)");
                            Iterator<NLETextTemplateClip> it4 = arrayListLJFF.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    next = it4.next();
                                    if (Intrinsics.areEqual(next.getExtra("material_id"), item.getMaterialId())) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            NLETextTemplateClip nLETextTemplateClip = next;
                            if (nLETextTemplateClip != null) {
                                nLETextTemplateClip.LJ(item.getText());
                                return;
                            }
                        }
                    } else {
                        nLESegmentTextStickerLJIIIZ.LJIIL(item.getText());
                        next3.LJJIJIL((float) item.getRotation());
                        next3.LJJIJLIJ(item.getTargetStartTime() * 1000);
                        return;
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1378370lrc
    public final void LIZ(MediaItem item) {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        NLEResType nLEResType;
        Intrinsics.checkNotNullParameter(item, "item");
        Context contextLIZIZ = C765500Tth.LIZIZ();
        NLEModel model = getModel();
        if (model != null && (arrayListLJJLIIIJL = model.LJJLIIIJL()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                if (next.LJJLJ() == NLETrackType.VIDEO) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it3.hasNext()) {
                    NLETrackSlot next2 = it3.next();
                    if (Intrinsics.areEqual(item.a, next2.LJJLIIIJILLIZJL().getExtra("material_id"))) {
                        long j = 1000;
                        next2.LJJIJLIJ(item.b * j);
                        next2.LJJIJL(item.n);
                        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) next2.LJJLIIIJILLIZJL());
                        if (nLESegmentVideoDynamicCast != null) {
                            if (item.f) {
                                nLESegmentVideoDynamicCast.getResource().LJIILJJIL(item.q);
                                NLEResourceAV reversedAVFile = nLESegmentVideoDynamicCast.getReversedAVFile();
                                if (reversedAVFile != null) {
                                    reversedAVFile.LJIILJJIL(item.l);
                                }
                            } else {
                                nLESegmentVideoDynamicCast.getResource().LJIILJJIL(item.l);
                            }
                            nLESegmentVideoDynamicCast.getResource().LJIJI(item.i);
                            nLESegmentVideoDynamicCast.getResource().LJIILIIL(item.j);
                            ItemCrop itemCropLIZIZ = C1094960eUV.LIZIZ(contextLIZIZ, item.o, item.d, item.l, item.i, item.j);
                            NLEResourceNode resource = nLESegmentVideoDynamicCast.getResource();
                            String str = item.p;
                            if (!Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO) && Intrinsics.areEqual(str, UGCMonitor.TYPE_PHOTO)) {
                                nLEResType = NLEResType.IMAGE;
                            } else {
                                nLEResType = NLEResType.VIDEO;
                            }
                            resource.LJIJ(nLEResType);
                            nLESegmentVideoDynamicCast.setClip(C1094960eUV.LIZLLL(itemCropLIZIZ));
                            nLESegmentVideoDynamicCast.setCrop(C1094960eUV.LJ(itemCropLIZIZ));
                            nLESegmentVideoDynamicCast.setTimeClipStart(item.f13791m * j);
                            long timeClipStart = nLESegmentVideoDynamicCast.getTimeClipStart();
                            long j2 = item.k;
                            Long.signum(j2);
                            nLESegmentVideoDynamicCast.setTimeClipEnd(timeClipStart + (j2 * j));
                            nLESegmentVideoDynamicCast.setVolume(item.s);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    public InfiniCutSameVideoPresenter(InfiniWindowsPreviewApi previewApi, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = previewApi;
        this.LIZIZ = lifecycleOwner;
    }

    @Override // X.InterfaceC1378370lrc
    public final void LJI(String materialId, boolean z) {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        String extra;
        NLESegmentSticker nLESegmentStickerLIZ;
        NLEStyStickerAnim nLEStyStickerAnimLIZIZ;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        NLEModel model = getModel();
        if (model != null && (arrayListLJJLIIIJL = model.LJJLIIIJL()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                if (next.LJJLJ() == NLETrackType.STICKER) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                NLETrack nLETrack = (NLETrack) it2.next();
                if (nLETrack != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ()) != null) {
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it3.hasNext()) {
                        NLETrackSlot next2 = it3.next();
                        if (next2 != null && (nLESegmentLJJLIIIJILLIZJL = next2.LJJLIIIJILLIZJL()) != null) {
                            extra = nLESegmentLJJLIIIJILLIZJL.getExtra("material_id");
                        } else {
                            extra = null;
                        }
                        if (Intrinsics.areEqual(extra, materialId) && (nLESegmentStickerLIZ = NLESegmentSticker.LIZ(next2.LJJLIIIJILLIZJL())) != null && (nLEStyStickerAnimLIZIZ = nLESegmentStickerLIZ.LIZIZ()) != null) {
                            nLEStyStickerAnimLIZIZ.setEnable(z);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01d5  */
    @Override // X.InterfaceC1378370lrc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r21, android.graphics.RectF r22) {
        /*
            Method dump skipped, instructions count: 766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.cutsame.helper.InfiniCutSameVideoPresenter.LIZIZ(java.lang.String, android.graphics.RectF):void");
    }

    @Override // X.InterfaceC1378190lrK
    public final int LJIL(int i, boolean z, C1096780eXR c1096780eXR) {
        if (EditorAnrCrashFixSwitch.LIZ().getCutSameSeekTimeOpt()) {
            this.LIZ.dC(i, "seekTimeAsync", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, AFLambdaS323S0000000_25.get$arr$(521));
            return 0;
        }
        this.LIZ.tt0(i, "seekTime", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        return 0;
    }

    @Override // X.InterfaceC1378190lrK
    public final Integer LJIJJ(int[] timeStamps, int i, int i2, C1378330lrY listener) {
        Intrinsics.checkNotNullParameter(timeStamps, "timeStamps");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return 0;
    }
}
