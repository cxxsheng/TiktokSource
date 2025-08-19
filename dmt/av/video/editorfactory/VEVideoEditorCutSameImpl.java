package dmt.av.video.editorfactory;

import X.C0S1H;
import X.C1113650eye;
import X.C1389630m9m;
import X.C1787100wUr;
import X.C1787160wUx;
import X.C1G59;
import X.C433190Gry;
import X.C715310Ruw;
import X.C762270ToU;
import X.C765500Tth;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.ies.cutsame.cut_android.NLETemplateSource;
import com.bytedance.ies.cutsame.cut_android.TemplateFilesManager;
import com.bytedance.ies.cutsame.cut_android.TemplateSource;
import com.bytedance.ies.cutsame.effectfetcher.DavinciManagerSingleton;
import com.bytedance.ies.cutsame.effectfetcher.EffectManagerSingleton;
import com.bytedance.ies.cutsame.util.FileUtils;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoSegment;
import com.bytedance.ies.nle.editor_jni.CutSameConsumer;
import com.bytedance.ies.nle.editor_jni.CutSameJNI;
import com.bytedance.ies.nle.editor_jni.NLEAutoFillFrame;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEError;
import com.bytedance.ies.nle.editor_jni.NLEFTemplateDynamicSlotCutter;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETemplateEditor;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.smartvideo.SVMediaItem;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import dmt.av.video.VEPreviewParams;
import dmt.av.video.editorfactory.VEVideoEditorCutSameImpl;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class VEVideoEditorCutSameImpl extends VEVideoEditor {
    public NLEModel LJJIIZI;
    public NLEEditor LJJIJ;
    public VEPreviewParams LJJIJIIJI;

    public VEVideoEditorCutSameImpl(VideoEditorConfigure videoEditorConfigure) {
        super(videoEditorConfigure, ThreadPoolHelper.getScheduledExecutor());
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0357 A[Catch: all -> 0x03df, TryCatch #0 {all -> 0x03df, blocks: (B:40:0x00e0, B:42:0x00e8, B:43:0x00ec, B:45:0x00fa, B:46:0x00fe, B:48:0x0111, B:49:0x0115, B:51:0x012a, B:52:0x012e, B:55:0x0140, B:57:0x0146, B:59:0x014c, B:70:0x0169, B:73:0x0174, B:75:0x017a, B:77:0x0180, B:86:0x019a, B:87:0x01d7, B:90:0x01e5, B:92:0x01ef, B:93:0x01f3, B:94:0x0203, B:96:0x0209, B:97:0x021a, B:98:0x0223, B:100:0x0229, B:102:0x023a, B:103:0x023e, B:104:0x0242, B:106:0x0248, B:108:0x025c, B:109:0x0260, B:111:0x0268, B:113:0x026c, B:114:0x0278, B:116:0x0280, B:118:0x0289, B:120:0x028d, B:121:0x0291, B:122:0x02a1, B:124:0x02a7, B:125:0x02b8, B:126:0x02c1, B:128:0x02c7, B:130:0x02d8, B:131:0x02dc, B:132:0x02e0, B:134:0x02e6, B:136:0x02f2, B:138:0x02fc, B:140:0x0302, B:142:0x030c, B:143:0x0318, B:144:0x0353, B:146:0x0357, B:147:0x035b, B:148:0x036b, B:150:0x0371, B:151:0x0382, B:152:0x038b, B:154:0x0391, B:156:0x03a2, B:157:0x03a6, B:158:0x03aa, B:160:0x03b0, B:162:0x03c7, B:164:0x03cd, B:166:0x03d5, B:167:0x03d9, B:81:0x018a, B:83:0x0190, B:85:0x0196, B:63:0x0155, B:65:0x015b, B:67:0x0161), top: B:189:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0371 A[Catch: all -> 0x03df, LOOP:7: B:148:0x036b->B:150:0x0371, LOOP_END, TryCatch #0 {all -> 0x03df, blocks: (B:40:0x00e0, B:42:0x00e8, B:43:0x00ec, B:45:0x00fa, B:46:0x00fe, B:48:0x0111, B:49:0x0115, B:51:0x012a, B:52:0x012e, B:55:0x0140, B:57:0x0146, B:59:0x014c, B:70:0x0169, B:73:0x0174, B:75:0x017a, B:77:0x0180, B:86:0x019a, B:87:0x01d7, B:90:0x01e5, B:92:0x01ef, B:93:0x01f3, B:94:0x0203, B:96:0x0209, B:97:0x021a, B:98:0x0223, B:100:0x0229, B:102:0x023a, B:103:0x023e, B:104:0x0242, B:106:0x0248, B:108:0x025c, B:109:0x0260, B:111:0x0268, B:113:0x026c, B:114:0x0278, B:116:0x0280, B:118:0x0289, B:120:0x028d, B:121:0x0291, B:122:0x02a1, B:124:0x02a7, B:125:0x02b8, B:126:0x02c1, B:128:0x02c7, B:130:0x02d8, B:131:0x02dc, B:132:0x02e0, B:134:0x02e6, B:136:0x02f2, B:138:0x02fc, B:140:0x0302, B:142:0x030c, B:143:0x0318, B:144:0x0353, B:146:0x0357, B:147:0x035b, B:148:0x036b, B:150:0x0371, B:151:0x0382, B:152:0x038b, B:154:0x0391, B:156:0x03a2, B:157:0x03a6, B:158:0x03aa, B:160:0x03b0, B:162:0x03c7, B:164:0x03cd, B:166:0x03d5, B:167:0x03d9, B:81:0x018a, B:83:0x0190, B:85:0x0196, B:63:0x0155, B:65:0x015b, B:67:0x0161), top: B:189:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0391 A[Catch: all -> 0x03df, TryCatch #0 {all -> 0x03df, blocks: (B:40:0x00e0, B:42:0x00e8, B:43:0x00ec, B:45:0x00fa, B:46:0x00fe, B:48:0x0111, B:49:0x0115, B:51:0x012a, B:52:0x012e, B:55:0x0140, B:57:0x0146, B:59:0x014c, B:70:0x0169, B:73:0x0174, B:75:0x017a, B:77:0x0180, B:86:0x019a, B:87:0x01d7, B:90:0x01e5, B:92:0x01ef, B:93:0x01f3, B:94:0x0203, B:96:0x0209, B:97:0x021a, B:98:0x0223, B:100:0x0229, B:102:0x023a, B:103:0x023e, B:104:0x0242, B:106:0x0248, B:108:0x025c, B:109:0x0260, B:111:0x0268, B:113:0x026c, B:114:0x0278, B:116:0x0280, B:118:0x0289, B:120:0x028d, B:121:0x0291, B:122:0x02a1, B:124:0x02a7, B:125:0x02b8, B:126:0x02c1, B:128:0x02c7, B:130:0x02d8, B:131:0x02dc, B:132:0x02e0, B:134:0x02e6, B:136:0x02f2, B:138:0x02fc, B:140:0x0302, B:142:0x030c, B:143:0x0318, B:144:0x0353, B:146:0x0357, B:147:0x035b, B:148:0x036b, B:150:0x0371, B:151:0x0382, B:152:0x038b, B:154:0x0391, B:156:0x03a2, B:157:0x03a6, B:158:0x03aa, B:160:0x03b0, B:162:0x03c7, B:164:0x03cd, B:166:0x03d5, B:167:0x03d9, B:81:0x018a, B:83:0x0190, B:85:0x0196, B:63:0x0155, B:65:0x015b, B:67:0x0161), top: B:189:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03b0 A[Catch: all -> 0x03df, TryCatch #0 {all -> 0x03df, blocks: (B:40:0x00e0, B:42:0x00e8, B:43:0x00ec, B:45:0x00fa, B:46:0x00fe, B:48:0x0111, B:49:0x0115, B:51:0x012a, B:52:0x012e, B:55:0x0140, B:57:0x0146, B:59:0x014c, B:70:0x0169, B:73:0x0174, B:75:0x017a, B:77:0x0180, B:86:0x019a, B:87:0x01d7, B:90:0x01e5, B:92:0x01ef, B:93:0x01f3, B:94:0x0203, B:96:0x0209, B:97:0x021a, B:98:0x0223, B:100:0x0229, B:102:0x023a, B:103:0x023e, B:104:0x0242, B:106:0x0248, B:108:0x025c, B:109:0x0260, B:111:0x0268, B:113:0x026c, B:114:0x0278, B:116:0x0280, B:118:0x0289, B:120:0x028d, B:121:0x0291, B:122:0x02a1, B:124:0x02a7, B:125:0x02b8, B:126:0x02c1, B:128:0x02c7, B:130:0x02d8, B:131:0x02dc, B:132:0x02e0, B:134:0x02e6, B:136:0x02f2, B:138:0x02fc, B:140:0x0302, B:142:0x030c, B:143:0x0318, B:144:0x0353, B:146:0x0357, B:147:0x035b, B:148:0x036b, B:150:0x0371, B:151:0x0382, B:152:0x038b, B:154:0x0391, B:156:0x03a2, B:157:0x03a6, B:158:0x03aa, B:160:0x03b0, B:162:0x03c7, B:164:0x03cd, B:166:0x03d5, B:167:0x03d9, B:81:0x018a, B:83:0x0190, B:85:0x0196, B:63:0x0155, B:65:0x015b, B:67:0x0161), top: B:189:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01e5 A[Catch: all -> 0x03df, TRY_ENTER, TryCatch #0 {all -> 0x03df, blocks: (B:40:0x00e0, B:42:0x00e8, B:43:0x00ec, B:45:0x00fa, B:46:0x00fe, B:48:0x0111, B:49:0x0115, B:51:0x012a, B:52:0x012e, B:55:0x0140, B:57:0x0146, B:59:0x014c, B:70:0x0169, B:73:0x0174, B:75:0x017a, B:77:0x0180, B:86:0x019a, B:87:0x01d7, B:90:0x01e5, B:92:0x01ef, B:93:0x01f3, B:94:0x0203, B:96:0x0209, B:97:0x021a, B:98:0x0223, B:100:0x0229, B:102:0x023a, B:103:0x023e, B:104:0x0242, B:106:0x0248, B:108:0x025c, B:109:0x0260, B:111:0x0268, B:113:0x026c, B:114:0x0278, B:116:0x0280, B:118:0x0289, B:120:0x028d, B:121:0x0291, B:122:0x02a1, B:124:0x02a7, B:125:0x02b8, B:126:0x02c1, B:128:0x02c7, B:130:0x02d8, B:131:0x02dc, B:132:0x02e0, B:134:0x02e6, B:136:0x02f2, B:138:0x02fc, B:140:0x0302, B:142:0x030c, B:143:0x0318, B:144:0x0353, B:146:0x0357, B:147:0x035b, B:148:0x036b, B:150:0x0371, B:151:0x0382, B:152:0x038b, B:154:0x0391, B:156:0x03a2, B:157:0x03a6, B:158:0x03aa, B:160:0x03b0, B:162:0x03c7, B:164:0x03cd, B:166:0x03d5, B:167:0x03d9, B:81:0x018a, B:83:0x0190, B:85:0x0196, B:63:0x0155, B:65:0x015b, B:67:0x0161), top: B:189:0x00e0 }] */
    @Override // dmt.av.video.editorfactory.VEVideoEditor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.nle.editor_jni.NLEEditor LJFF(X.InterfaceC714950RuM r22) {
        /*
            Method dump skipped, instructions count: 1080
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dmt.av.video.editorfactory.VEVideoEditorCutSameImpl.LJFF(X.0RuM):com.bytedance.ies.nle.editor_jni.NLEEditor");
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final void LJJIFFI(String str, boolean z) {
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            NLEEditor nLEEditor = new NLEEditor();
            if (nLEEditor.LJIILIIL(str) == NLEError.SUCCESS) {
                C0S1H c0s1hLJJ = LJJ();
                NLEModel nLEModelLJIIIZ = nLEEditor.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                c0s1hLJJ.LJJJJL(nLEModelLJIIIZ);
            } else {
                NLETemplateEditor nLETemplateEditor = new NLETemplateEditor();
                nLETemplateEditor.LJIILIIL(str);
                C0S1H c0s1hLJJ2 = LJJ();
                NLEModel nLEModelLJIIIZ2 = nLETemplateEditor.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ2, "getModel(...)");
                c0s1hLJJ2.LJJJJL(nLEModelLJIIIZ2);
            }
            if (z) {
                C715310Ruw.LIZIZ(this, "", LJIJI(), AFLambdaS373S0000000_17.get$arr$(366));
            }
        }
    }

    public final void LJJIL(boolean z, final CutSource cutSource, String str, final ArrayList<MediaItem> arrayList, final ArrayList<TextItem> arrayList2) {
        NLEModel nLEModel = null;
        if (z) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            C433190Gry c433190Gry = C433190Gry.LIZIZ;
            C1G59.LJIILJJIL(c433190Gry, "VEVideoEditorCutSameImpl_", "prepareByNLETemplateSource start");
            final Context contextLIZIZ = C765500Tth.LIZIZ();
            NLETemplateSource nLETemplateSource = new NLETemplateSource(contextLIZIZ, cutSource, str, 8);
            nLETemplateSource.LJIIIIZZ(new C1787100wUr(new C1787160wUx(contextLIZIZ, null)));
            nLETemplateSource.LJIIJ(DavinciManagerSingleton.LIZ.LIZIZ(contextLIZIZ));
            nLETemplateSource.LIZ(new C762270ToU() { // from class: X.0eYW
                @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                public final void onSuccess(NLETemplateModel nLETemplateModel) {
                    VEVideoEditorCutSameImpl vEVideoEditorCutSameImpl = this;
                    if (nLETemplateModel != null) {
                        vEVideoEditorCutSameImpl.LJJIIZI = nLETemplateModel;
                        ArrayList<NLETrack> arrayListLJJLIIIJL = nLETemplateModel.LJJLIIIJL();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                        while (it.hasNext()) {
                            NLETrack next = it.next();
                            Intrinsics.checkNotNull(next);
                            C712030Rpe.LJJI(next);
                        }
                        NLEEditor nLEEditor = this.LJJIJ;
                        VEPreviewParams vEPreviewParams = null;
                        if (nLEEditor == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("nleEditor");
                            nLEEditor = null;
                        }
                        NLEModel nLEModel2 = this.LJJIIZI;
                        if (nLEModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("nModel");
                            nLEModel2 = null;
                        }
                        nLEEditor.LJIILLIIL(nLEModel2);
                        VEPreviewParams vEPreviewParams2 = this.LJJIJIIJI;
                        if (vEPreviewParams2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("param");
                        } else {
                            vEPreviewParams = vEPreviewParams2;
                        }
                        List<SVMediaItem> list = vEPreviewParams.selectedTemplateMediaItemList;
                        ArrayList<NLETrackSlot> arrayListLJLIIIL = nLETemplateModel.LJLIIIL();
                        if (arrayListLJLIIIL != null) {
                            Iterator<NLETrackSlot> it2 = arrayListLJLIIIL.iterator();
                            while (it2.hasNext()) {
                                NLETrackSlot next2 = it2.next();
                                NLESegment nLESegmentLJJLIIIJILLIZJL = next2.LJJLIIIJILLIZJL();
                                Intrinsics.checkNotNullExpressionValue(nLESegmentLJJLIIIJILLIZJL, "getMainSegment(...)");
                                String strLJIILL = C712030Rpe.LJIILL(nLESegmentLJJLIIIJILLIZJL);
                                Intrinsics.checkNotNull(list);
                                for (SVMediaItem sVMediaItem : list) {
                                    if (Intrinsics.areEqual(sVMediaItem.getMaterialId(), strLJIILL) && Intrinsics.areEqual(sVMediaItem.getGamePlayAlgorithm(), "optical_flow")) {
                                        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) next2.LJJLIIIJILLIZJL());
                                        if (nLESegmentVideoDynamicCast != null) {
                                            nLESegmentVideoDynamicCast.clearCurveSpeedPoint();
                                            nLESegmentVideoDynamicCast.setSpeed(1.0f);
                                            nLESegmentVideoDynamicCast.setTimeClipStart(0L);
                                            nLESegmentVideoDynamicCast.setTimeClipEnd(nLESegmentVideoDynamicCast.getTimeClipStart() + nLESegmentVideoDynamicCast.getAVFile().getDuration());
                                        }
                                        long j = 1000;
                                        sVMediaItem.setTargetStartTime(next2.LJIIJJI() / j);
                                        sVMediaItem.setDuration(next2.getDuration() / j);
                                        next2.LJJZZI(new NLEAutoFillFrame());
                                    }
                                }
                            }
                        }
                        C1G59.LJIILJJIL(C433190Gry.LIZIZ, "VEVideoEditorCutSameImpl_", "prepare success");
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
                @Override // X.C762270ToU, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                public final void onPreSuccess(NLETemplateModel nLETemplateModel) throws NoSuchAlgorithmException {
                    ArrayList arrayListEmptyList;
                    ArrayList arrayList3;
                    ArrayList<NLETrackSlot> arrayListLJLIIIL;
                    Object next;
                    if (nLETemplateModel != null) {
                        C1095240eUx.LIZJ(nLETemplateModel, contextLIZIZ, arrayList);
                        C1095240eUx.LIZLLL(nLETemplateModel, arrayList2);
                    }
                    VEPreviewParams vEPreviewParams = this.LJJIJIIJI;
                    if (vEPreviewParams == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("param");
                        vEPreviewParams = null;
                    }
                    if (vEPreviewParams.cutSameDynamicSlot) {
                        VEVideoEditorCutSameImpl vEVideoEditorCutSameImpl = this;
                        ArrayList<MediaItem> arrayList4 = arrayList;
                        vEVideoEditorCutSameImpl.getClass();
                        if (nLETemplateModel == null) {
                            arrayListEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        } else {
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList<NLETrackSlot> arrayListLJLIIIL2 = nLETemplateModel.LJLIIIL();
                            Intrinsics.checkNotNull(arrayListLJLIIIL2);
                            Iterator<NLETrackSlot> it = arrayListLJLIIIL2.iterator();
                            while (it.hasNext()) {
                                NLETrackSlot next2 = it.next();
                                NLESegment nLESegmentLJJLIIIJILLIZJL = next2.LJJLIIIJILLIZJL();
                                Intrinsics.checkNotNullExpressionValue(nLESegmentLJJLIIIJILLIZJL, "getMainSegment(...)");
                                String strLJIILL = C712030Rpe.LJIILL(nLESegmentLJJLIIIJILLIZJL);
                                if (!(arrayList4 instanceof Collection) || !arrayList4.isEmpty()) {
                                    Iterator<MediaItem> it2 = arrayList4.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            MediaItem next3 = it2.next();
                                            if (next3.l.length() > 0 && Intrinsics.areEqual(next3.a, strLJIILL)) {
                                                String uuid = next2.getUUID();
                                                uuid.toString();
                                                arrayList5.add(uuid);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("getFilliingSlotIDs[] ");
                            sb.append(arrayList5);
                            C1G59.LJIILJJIL(c433190Gry2, "VEVideoEditorCutSameImpl_", StringBuilderCache.release(sb));
                            arrayListEmptyList = arrayList5;
                        }
                        ArrayList arrayList6 = new ArrayList(arrayListEmptyList);
                        VEVideoEditorCutSameImpl vEVideoEditorCutSameImpl2 = this;
                        String str2 = cutSource.a;
                        int size = arrayListEmptyList.size();
                        vEVideoEditorCutSameImpl2.getClass();
                        String strLIZ = TemplateFilesManager.LIZ(str2);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(TemplateFilesManager.LIZIZ(C765500Tth.LIZIZ(), TemplateFilesManager.Directory.TEMPLATE_CACHE));
                        sb2.append('/');
                        sb2.append(strLIZ);
                        sb2.append("/Flexslots.json");
                        String strRelease = StringBuilderCache.release(sb2);
                        FileUtils fileUtils = FileUtils.LIZ;
                        Context contextLIZIZ2 = C765500Tth.LIZIZ();
                        fileUtils.getClass();
                        if (FileUtils.LJFF(contextLIZIZ2, strRelease)) {
                            arrayList3 = NLETemplateJNI.NLEFTemplateDynamicSlotCutter_fetchRecommendSlotDuratioinsFromLab(FileUtils.LJIIIIZZ(strRelease), size);
                            Intrinsics.checkNotNullExpressionValue(arrayList3, "fetchRecommendSlotDuratioinsFromLab(...)");
                        } else {
                            arrayList3 = new ArrayList();
                        }
                        NLEFTemplateDynamicSlotCutter.LIZ(arrayList6, arrayList3, nLETemplateModel);
                        VEVideoEditorCutSameImpl vEVideoEditorCutSameImpl3 = this;
                        vEVideoEditorCutSameImpl3.getClass();
                        if (nLETemplateModel != null && (arrayListLJLIIIL = nLETemplateModel.LJLIIIL()) != null) {
                            VEPreviewParams vEPreviewParams2 = vEVideoEditorCutSameImpl3.LJJIJIIJI;
                            if (vEPreviewParams2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("param");
                                vEPreviewParams2 = null;
                            }
                            List<SVMediaItem> list = vEPreviewParams2.selectedTemplateMediaItemList;
                            Iterator<NLETrackSlot> it3 = arrayListLJLIIIL.iterator();
                            while (it3.hasNext()) {
                                NLETrackSlot next4 = it3.next();
                                NLESegment nLESegmentLJJLIIIJILLIZJL2 = next4.LJJLIIIJILLIZJL();
                                Intrinsics.checkNotNullExpressionValue(nLESegmentLJJLIIIJILLIZJL2, "getMainSegment(...)");
                                String strLJIILL2 = C712030Rpe.LJIILL(nLESegmentLJJLIIIJILLIZJL2);
                                Intrinsics.checkNotNull(list);
                                Iterator it4 = list.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        next = it4.next();
                                        SVMediaItem sVMediaItem = (SVMediaItem) next;
                                        String source = sVMediaItem.getSource();
                                        if (source != null && source.length() != 0 && Intrinsics.areEqual(sVMediaItem.getMaterialId(), strLJIILL2)) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                SVMediaItem sVMediaItem2 = (SVMediaItem) next;
                                if (sVMediaItem2 != null) {
                                    long j = 1000;
                                    sVMediaItem2.setTargetStartTime(next4.LJIIJJI() / j);
                                    sVMediaItem2.setDuration(next4.getDuration() / j);
                                }
                            }
                        }
                    }
                }

                @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener, com.bytedance.ies.cutsame.cut_android.PrepareListener
                public final void onError(int i, String str2) {
                    C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("prepare error,code = ");
                    sb.append(i);
                    sb.append(", message = ");
                    sb.append(str2);
                    C1G59.LJII(c433190Gry2, "VEVideoEditorCutSameImpl_", StringBuilderCache.release(sb));
                }
            });
            C1G59.LJIILJJIL(c433190Gry, "VEVideoEditorCutSameImpl_", "prepare start");
            nLETemplateSource.LIZLLL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareByNLETemplateSource end: cost = ");
            sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
            sb.append("ms");
            C1G59.LJIILJJIL(c433190Gry, "VEVideoEditorCutSameImpl_", StringBuilderCache.release(sb));
            return;
        }
        Context contextLIZIZ2 = C765500Tth.LIZIZ();
        AFLambdaS348S0000000_50 aFLambdaS348S0000000_50 = AFLambdaS348S0000000_50.get$arr$(723);
        Intrinsics.checkNotNullParameter(aFLambdaS348S0000000_50, "<set-?>");
        EffectManagerSingleton.LIZIZ = aFLambdaS348S0000000_50;
        TemplateSource templateSource = new TemplateSource(contextLIZIZ2, cutSource, null, str);
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
        C1G59.LIZLLL(c433190Gry2, "VEVideoEditorCutSameImpl_", "downloadLvTemplateModel start");
        templateSource.LLJJJJJIL(new C1787100wUr(new C1787160wUx(contextLIZIZ2, null)));
        long jUptimeMillis3 = SystemClock.uptimeMillis();
        TemplateSource.nativePrepare(templateSource.c, 1);
        templateSource.LLJJJJ(jUptimeMillis3);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("downloadLvTemplateModel end: cost = ");
        sb2.append(SystemClock.uptimeMillis() - jUptimeMillis2);
        sb2.append("ms");
        C1G59.LJIILJJIL(c433190Gry2, "VEVideoEditorCutSameImpl_", StringBuilderCache.release(sb2));
        List<VideoSegment> listLLJJIJIIJIL = templateSource.LLJJIJIIJIL();
        Intrinsics.checkNotNullExpressionValue(listLLJJIJIIJIL, "getVideoSegment(...)");
        templateSource.LLJJLIIIJLLLLLLLZ(C1113650eye.LIZ(listLLJJIJIIJIL, arrayList));
        templateSource.LLJJL(C1113650eye.LIZIZ(arrayList2));
        NLEModel nLEModel2 = this.LJJIIZI;
        if (nLEModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nModel");
            nLEModel2 = null;
        }
        CutSameConsumer.LIZ(nLEModel2, templateSource.LLJJIII());
        NLEModel nLEModel3 = this.LJJIIZI;
        if (nLEModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nModel");
        } else {
            nLEModel = nLEModel3;
        }
        nLEModel.LJJLIIJ(CutSameJNI.CutSameConsumer_getRatio(C1389630m9m.LIZ(templateSource.LLJJIII())));
    }
}
