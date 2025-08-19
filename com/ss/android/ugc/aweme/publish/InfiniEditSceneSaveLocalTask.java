package com.ss.android.ugc.aweme.publish;

import X.C1765130vvQ;
import X.C515440K3f;
import X.C540660L2f;
import X.C712030Rpe;
import X.InterfaceC1760420vnp;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aicreation.utils.AILivePhotoWatermarkConfig;
import com.ss.android.ugc.aweme.aicreation.utils.AILivePhotoWatermarkUtils;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionSaveLocalAB;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SaveLocalMedias;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.ToolsCompileImageHeifConfig;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.ToolsCompileImageHeifSaveLocalEnable;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.ToolsCompileWatermarkImageHeifEnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes11.dex */
public final class InfiniEditSceneSaveLocalTask extends AbsInfiniEditSceneSaveLocalTask {
    public CallbackRunnable _d_p;

    public static void LJJII(NLEModel nLEModel) {
        NLETrackSlot next;
        NLETrack nLETrackLJJJJI = nLEModel.LJJJJI("AudioTrackType", "BGM");
        if (nLETrackLJJJJI != null) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJJJI.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (NLESegmentAudio.dynamicCast((NLENode) next.LJJLIIIJILLIZJL()) != null) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NLETrackSlot nLETrackSlot = next;
            if (nLETrackSlot != null) {
                nLETrackLJJJJI.LJL(nLETrackSlot);
            }
        }
    }

    public static void LJJIII(NLEModel nLEModel) {
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            if (!nLETrack.LJJLIIIJ()) {
                Intrinsics.checkNotNull(nLETrack);
                if (Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack), "ORIGIN")) {
                }
            }
            arrayList.add(next);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayListLJJLIIIJLLLLLLLZ);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) next2).LJJLIIIJILLIZJL()) != null) {
                arrayList3.add(next2);
            }
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL2 = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
        ArrayList arrayList4 = new ArrayList();
        Iterator<NLETrack> it4 = arrayListLJJLIIIJL2.iterator();
        while (it4.hasNext()) {
            NLETrack next3 = it4.next();
            NLETrack nLETrack2 = next3;
            Intrinsics.checkNotNull(nLETrack2);
            String strLIZ = C712030Rpe.LIZ(nLETrack2);
            if (Intrinsics.areEqual(strLIZ, "ORIGIN_VOICE_CONVERSION") || Intrinsics.areEqual(strLIZ, "EFFECT_MUSIC_PGC") || Intrinsics.areEqual(strLIZ, "EFFECT_MUSIC_UGC")) {
                arrayList4.add(next3);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it5 = arrayList4.iterator();
        while (it5.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = ((NLETrack) it5.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList5, arrayListLJJLIIIJLLLLLLLZ2);
        }
        if (!arrayList5.isEmpty()) {
            return;
        }
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) it6.next()).LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast != null) {
                nLESegmentAudioDynamicCast.setVolume(1.0f);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniEditSceneSaveLocalTask(Context context, String str) {
        super(context, str);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static SaveLocalMedias LJJIFFI(CreationData creationData, InfiniPackData infiniPackData) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Integer numValueOf;
        SaveLocalModel saveLocalModel;
        AICreationEditModel aICreationEditModelLJJIFFI;
        AIGCUgcFusionToolsData fusionToolsData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fusion save isLivePhotoPack:");
        sb.append(InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData));
        sb.append("  saveLocalAILivePhotoWatermark:");
        SaveLocalModel saveLocalModel2 = creationData.getSaveLocalModel();
        if (saveLocalModel2 != null) {
            boolValueOf = Boolean.valueOf(saveLocalModel2.getSaveLocalAILivePhotoWatermark());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" isWaterMark:");
        UploadSaveModel saveModel = creationData.getPublishModel().getSaveModel();
        if (saveModel != null) {
            boolValueOf2 = Boolean.valueOf(saveModel.isWaterMark());
        } else {
            boolValueOf2 = null;
        }
        sb.append(boolValueOf2);
        sb.append(" watermarkStrategy:");
        UploadSaveModel saveModel2 = creationData.getPublishModel().getSaveModel();
        if (saveModel2 != null) {
            numValueOf = Integer.valueOf(saveModel2.getWatermarkStrategy());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" ab:");
        sb.append(AILivePhotoWatermarkConfig.LIZIZ());
        StringBuilderCache.release(sb);
        if (!CreationReviewerExtKt.w(creationData) || !InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData) || (saveLocalModel = creationData.getSaveLocalModel()) == null || !saveLocalModel.getSaveLocalAILivePhotoWatermark() || (aICreationEditModelLJJIFFI = CreationReviewerExtKt.LJJIFFI(creationData)) == null || (fusionToolsData = aICreationEditModelLJJIFFI.getFusionToolsData()) == null) {
            return null;
        }
        return fusionToolsData.getSaveLocalMedias();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x011f  */
    @Override // com.ss.android.ugc.aweme.publish.AbsInfiniEditSceneSaveLocalTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILL(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r23, kotlin.coroutines.Continuation<? super java.lang.String> r24) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveLocalTask.LJIILL(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object LJIL(CreationData creationData, InfiniPackData infiniPackData, ContinuationImpl continuationImpl) {
        SaveLocalMedias saveLocalMediasLJJIFFI;
        List<String> livePhotoVideoPaths;
        String str;
        if (((Boolean) AigcUgcFusionSaveLocalAB.LIZ.getValue()).booleanValue() && (saveLocalMediasLJJIFFI = LJJIFFI(creationData, infiniPackData)) != null && (livePhotoVideoPaths = saveLocalMediasLJJIFFI.getLivePhotoVideoPaths()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) livePhotoVideoPaths)) != null && str.length() != 0) {
            return str;
        }
        return LJIJJ(creationData, infiniPackData, 2, continuationImpl);
    }

    public static void LJIJ(String str, CreationData creationData, InfiniPackData infiniPackData) {
        SaveLocalModel saveLocalModel;
        if (!InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData) || (saveLocalModel = creationData.getSaveLocalModel()) == null || !saveLocalModel.getSaveLocalAILivePhotoWatermark() || !AILivePhotoWatermarkConfig.LIZIZ()) {
            return;
        }
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile == null) {
                return;
            }
            int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth();
            int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight();
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.eraseColor(0);
            canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 0.0f, 0.0f, (Paint) null);
            Bitmap bitmapLIZ = AILivePhotoWatermarkUtils.LIZ();
            if (bitmapLIZ != null) {
                float f = width;
                float fLJFF = AILivePhotoWatermarkConfig.LIZ().LJFF() * f;
                float height2 = (bitmapLIZ.getHeight() * fLJFF) / bitmapLIZ.getWidth();
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapLIZ, (int) fLJFF, (int) height2, true);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                float fLIZLLL = (f - fLJFF) - (AILivePhotoWatermarkConfig.LIZ().LIZLLL() * f);
                float f2 = height;
                canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, fLIZLLL, (f2 - height2) - (AILivePhotoWatermarkConfig.LIZ().LJ() * f2), (Paint) null);
                C540660L2f.LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                if (((Boolean) ToolsCompileWatermarkImageHeifEnable.LIZ.getValue()).booleanValue() && ((Boolean) ToolsCompileImageHeifSaveLocalEnable.LIZ.getValue()).booleanValue()) {
                    VEUtils.resizeBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, str, width, height, VEUtils.ImgType.Img_heif, ToolsCompileImageHeifConfig.LIZ());
                } else {
                    C1765130vvQ.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, str, Bitmap.CompressFormat.JPEG);
                }
            }
            C540660L2f.LJI(bitmapLIZ);
            C540660L2f.LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            C540660L2f.LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pu.InfiniEditSceneSaveLocalTask", "addAILivePhotoWatermarkToImage", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJJLI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r15, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r16, kotlin.coroutines.Continuation<? super java.lang.String> r17) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveLocalTask.LJIJJLI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r16, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r17, kotlin.coroutines.Continuation<? super java.lang.String> r18) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveLocalTask.LJJ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:0|2|(2:4|(1:6)(1:14))(0)|7|172|(1:(1:(1:(1:(8:13|115|116|117|128|(1:130)|131|(2:168|169)(6:134|(2:136|(1:138))|139|(1:141)(1:150)|142|(4:144|(1:146)(1:149)|147|148)(4:151|(7:153|181|154|157|(3:159|(1:161)|162)|163|(1:165))|166|167)))(2:15|16))(11:17|95|96|(8:98|(1:110)(3:100|(1:105)(1:104)|(0)(1:109))|128|(0)|131|(0)|168|169)(1:111)|117|128|(0)|131|(0)|168|169))(7:18|179|19|175|42|174|(8:44|(3:59|(3:61|(1:66)(1:65)|(3:68|(1:73)(1:72)|(1:75)))|117)(2:46|(5:170|48|(1:50)(1:53)|(0)(2:57|58)|117)(0))|128|(0)|131|(0)|168|169)(12:76|(3:78|(1:83)(1:82)|(3:85|(1:90)(1:89)|(11:92|(1:94)|96|(0)(0)|117|128|(0)|131|(0)|168|169)))|112|(1:114)|116|117|128|(0)|131|(0)|168|169)))(1:20))(4:21|(1:23)|24|(1:26)(1:27))|28|177|29|(3:31|(1:36)(1:35)|(8:38|117|128|(0)|131|(0)|168|169))|39|(1:41)|175|42|174|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0202, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0204, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0206, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01d7 A[Catch: all -> 0x0200, TryCatch #1 {all -> 0x0200, blocks: (B:115:0x01f7, B:116:0x01fa, B:117:0x01fc, B:95:0x01ac, B:96:0x01af, B:98:0x01b3, B:100:0x01b9, B:102:0x01bf, B:107:0x01ca, B:109:0x01d0, B:110:0x01d7), top: B:172:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x021e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010c A[Catch: all -> 0x0204, TryCatch #3 {all -> 0x0204, blocks: (B:42:0x0108, B:44:0x010c, B:46:0x0112, B:55:0x0126, B:57:0x012c), top: B:175:0x0108 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0134 A[Catch: all -> 0x0202, TryCatch #2 {all -> 0x0202, blocks: (B:58:0x012f, B:59:0x0134, B:61:0x013a, B:63:0x0144, B:68:0x014f, B:70:0x0159, B:75:0x0164, B:76:0x016b, B:78:0x0171, B:80:0x017b, B:85:0x0186, B:87:0x0190, B:92:0x019b, B:112:0x01df), top: B:174:0x010a }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016b A[Catch: all -> 0x0202, TryCatch #2 {all -> 0x0202, blocks: (B:58:0x012f, B:59:0x0134, B:61:0x013a, B:63:0x0144, B:68:0x014f, B:70:0x0159, B:75:0x0164, B:76:0x016b, B:78:0x0171, B:80:0x017b, B:85:0x0186, B:87:0x0190, B:92:0x019b, B:112:0x01df), top: B:174:0x010a }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b3 A[Catch: all -> 0x0200, TryCatch #1 {all -> 0x0200, blocks: (B:115:0x01f7, B:116:0x01fa, B:117:0x01fc, B:95:0x01ac, B:96:0x01af, B:98:0x01b3, B:100:0x01b9, B:102:0x01bf, B:107:0x01ca, B:109:0x01d0, B:110:0x01d7), top: B:172:0x002a }] */
    /* JADX WARN: Type inference failed for: r11v0, types: [int] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveLocalTask, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v18, types: [com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveLocalTask, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v19, types: [com.ss.android.ugc.aweme.publish.AbsInfiniEditSceneSaveLocalTask, com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveLocalTask, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20, types: [com.ss.android.ugc.aweme.publish.AbsInfiniEditSceneSaveLocalTask, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v26, types: [com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveLocalTask] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r14, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r15, kotlin.coroutines.Continuation<? super kotlin.Pair<X.C531260Kll, X.C531260Kll>> r16) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 857
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveLocalTask.LJIJI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object LJJI(final CreationData creationData, InfiniPackData infiniPackData, String str, ContinuationImpl continuationImpl) {
        boolean z;
        long jLongValue;
        Pair pair;
        Long coverPresentTimestampUS;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl), 1);
        cancellableContinuationImpl.initCancellability();
        final VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ = C515440K3f.LIZIZ(str);
        if (vEVideoFileInfoLIZIZ == null) {
            if (cancellableContinuationImpl.isActive()) {
                Result.m1866constructorimpl(null);
                cancellableContinuationImpl.resumeWith(null);
            }
        } else {
            if (Math.min(vEVideoFileInfoLIZIZ.width, vEVideoFileInfoLIZIZ.height) >= 1080) {
                z = true;
            } else {
                z = false;
            }
            InfiniPackLivePhotoData livePhotoData = infiniPackData.getLivePhotoData();
            if (livePhotoData != null && (coverPresentTimestampUS = livePhotoData.getCoverPresentTimestampUS()) != null) {
                jLongValue = coverPresentTimestampUS.longValue();
            } else {
                jLongValue = 0;
            }
            long j = jLongValue / 1000;
            InterfaceC1760420vnp interfaceC1760420vnp = new InterfaceC1760420vnp() { // from class: X.0Gkh
                /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
                /* JADX WARN: Removed duplicated region for block: B:37:0x00a8 A[Catch: all -> 0x00be, TryCatch #3 {all -> 0x00be, blocks: (B:23:0x0079, B:31:0x008a, B:33:0x0090, B:42:0x00ba, B:41:0x00b8, B:34:0x0099, B:36:0x009f, B:37:0x00a8, B:39:0x00ae), top: B:59:0x0079 }] */
                /* JADX WARN: Removed duplicated region for block: B:47:0x00d1  */
                /* JADX WARN: Removed duplicated region for block: B:50:0x00dc  */
                /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
                @Override // X.InterfaceC1760420vnp
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean processFrame(java.nio.ByteBuffer r10, int r11, int r12, int r13) throws java.lang.Throwable {
                    /*
                        r9 = this;
                        java.lang.String r6 = "1"
                        java.lang.String r5 = "processFrame"
                        java.lang.String r4 = "c.s.a.u.aw.pu.InfiniEditSceneSaveLocalTask$extractSlidesLivePhotoImage$2$veFrameAvailableListener$1"
                        android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
                        android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r11, r12, r0)
                        java.lang.String r0 = "createBitmap(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                        if (r10 == 0) goto L1d
                        r0 = 0
                        java.nio.Buffer r0 = r10.position(r0)
                        if (r0 == 0) goto L1d
                        r3.copyPixelsFromBuffer(r0)
                    L1d:
                        java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                        X.0Tsv r0 = X.C2268221DjV.LIZ()
                        X.0TZo r1 = r0.LJJIIJ()
                        com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r1
                        com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r0.getEditContextModel()
                        java.lang.String r0 = r0.getCreationId()
                        if (r0 != 0) goto L37
                        java.lang.String r0 = ""
                    L37:
                        java.lang.String r0 = r1.LIZJ(r0)
                        r2.append(r0)
                        java.util.UUID r0 = java.util.UUID.randomUUID()
                        r2.append(r0)
                        java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                        r8 = 0
                        java.io.BufferedOutputStream r7 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L67
                        java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L67
                        r0.<init>(r2)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L67
                        r7.<init>(r0)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L67
                        android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Exception -> L62 java.lang.Throwable -> Le6
                        r0 = 100
                        r3.compress(r1, r0, r7)     // Catch: java.lang.Exception -> L62 java.lang.Throwable -> Le6
                        r7.flush()     // Catch: java.lang.Exception -> L62 java.lang.Throwable -> Le6
                        X.C540660L2f.LJFF(r7)
                        goto L77
                    L62:
                        r1 = move-exception
                        goto L69
                    L64:
                        r0 = move-exception
                        goto Le8
                    L67:
                        r1 = move-exception
                        r7 = r8
                    L69:
                        java.lang.String r0 = "java/lang/Exception"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)     // Catch: java.lang.Throwable -> Le6
                        X.15wp r0 = X.C20726415wp.LIZIZ     // Catch: java.lang.Throwable -> Le6
                        X.C1G59.LJIIIZ(r0, r1)     // Catch: java.lang.Throwable -> Le6
                        X.C540660L2f.LJFF(r7)
                        r2 = r8
                    L77:
                        com.ss.android.vesdk.VEUtils$VEVideoFileInfo r0 = r3
                        int r1 = r0.rotation     // Catch: java.lang.Throwable -> Lbe
                        r0 = 90
                        java.lang.String r7 = "Orientation"
                        if (r1 == r0) goto La8
                        r0 = 180(0xb4, float:2.52E-43)
                        if (r1 == r0) goto L99
                        r0 = 270(0x10e, float:3.78E-43)
                        if (r1 == r0) goto L8a
                        goto Lb8
                    L8a:
                        java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface r1 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIIIZ(r2)     // Catch: java.lang.Throwable -> Lbe
                        if (r1 == 0) goto Lba
                        java.lang.String r0 = "8"
                        r1.LJJIJIIJIL(r7, r0)     // Catch: java.lang.Throwable -> Lbe
                        r1.LJJIIZ()     // Catch: java.lang.Throwable -> Lbe
                        goto Lb6
                    L99:
                        java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface r1 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIIIZ(r2)     // Catch: java.lang.Throwable -> Lbe
                        if (r1 == 0) goto Lba
                        java.lang.String r0 = "3"
                        r1.LJJIJIIJIL(r7, r0)     // Catch: java.lang.Throwable -> Lbe
                        r1.LJJIIZ()     // Catch: java.lang.Throwable -> Lbe
                        goto Lb6
                    La8:
                        java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface r1 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIIIZ(r2)     // Catch: java.lang.Throwable -> Lbe
                        if (r1 == 0) goto Lba
                        java.lang.String r0 = "6"
                        r1.LJJIJIIJIL(r7, r0)     // Catch: java.lang.Throwable -> Lbe
                        r1.LJJIIZ()     // Catch: java.lang.Throwable -> Lbe
                    Lb6:
                        r8 = r1
                        goto Lba
                    Lb8:
                        kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lbe
                    Lba:
                        kotlin.Result.m1866constructorimpl(r8)     // Catch: java.lang.Throwable -> Lbe
                        goto Lcb
                    Lbe:
                        r1 = move-exception
                        java.lang.String r0 = "java/lang/Throwable"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
                        java.lang.Object r0 = kotlin.ResultKt.createFailure(r1)
                        kotlin.Result.m1866constructorimpl(r0)
                    Lcb:
                        boolean r0 = r3.isRecycled()
                        if (r0 != 0) goto Ld4
                        r3.recycle()
                    Ld4:
                        kotlinx.coroutines.CancellableContinuation<java.lang.String> r0 = r2
                        boolean r0 = r0.isActive()
                        if (r0 == 0) goto Le4
                        kotlinx.coroutines.CancellableContinuation<java.lang.String> r0 = r2
                        kotlin.Result.m1866constructorimpl(r2)
                        r0.resumeWith(r2)
                    Le4:
                        r0 = 1
                        return r0
                    Le6:
                        r0 = move-exception
                        r8 = r7
                    Le8:
                        X.C540660L2f.LJFF(r8)
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C428680Gkh.processFrame(java.nio.ByteBuffer, int, int, int):boolean");
                }
            };
            int i = vEVideoFileInfoLIZIZ.rotation;
            if (i != 90 && i != 270) {
                pair = TuplesKt.to(Boxing.boxInt(vEVideoFileInfoLIZIZ.width), Boxing.boxInt(vEVideoFileInfoLIZIZ.height));
            } else {
                pair = TuplesKt.to(Boxing.boxInt(vEVideoFileInfoLIZIZ.height), Boxing.boxInt(vEVideoFileInfoLIZIZ.width));
            }
            VEUtils.getVideoFrames(str, new int[]{(int) j}, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), true, true, interfaceC1760420vnp, z);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJJ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r16, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r17, int r18, kotlin.coroutines.Continuation<? super java.lang.String> r19) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveLocalTask.LJIJJ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
