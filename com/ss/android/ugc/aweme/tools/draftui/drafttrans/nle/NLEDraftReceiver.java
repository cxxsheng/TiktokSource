package com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle;

import X.C0G0D;
import X.C0TMS;
import X.C0TXE;
import X.C0TXF;
import X.C715230Ruo;
import X.C744300T1l;
import X.C750940TQz;
import X.C751110TRq;
import X.C754900Tcb;
import X.C754910Tcc;
import X.C754920Tcd;
import X.C754990Tck;
import X.C755030Tco;
import X.C755060Tcr;
import X.C755070Tcs;
import X.C755080Tct;
import X.C755100Tcv;
import X.C755120Tcx;
import X.C755130Tcy;
import X.C755180Td3;
import X.C755220Td7;
import X.C755280TdD;
import X.C755290TdE;
import X.C755300TdF;
import X.C755320TdH;
import X.C755330TdI;
import X.C755380TdN;
import X.C755390TdO;
import X.C755520Tdb;
import X.C765970TuS;
import X.InterfaceC1382700lyb;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentSubtitleSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.draft.StandardizedStickerType;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.creative.CommentModel;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import org.json.JSONException;

/* loaded from: classes11.dex */
public final class NLEDraftReceiver {
    public static final NLEDraftReceiver LIZ = new NLEDraftReceiver();

    /* JADX WARN: Removed duplicated region for block: B:134:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x07f0  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x081d  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0957  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x09e7 A[LOOP:12: B:273:0x09e1->B:275:0x09e7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0a02  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0a1c  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0a5b  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0a74  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0b98  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0b9c  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0b1e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r45, boolean r46, boolean r47, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.draft.model.AwemeDraft> r48) {
        /*
            Method dump skipped, instructions count: 2991
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLEDraftReceiver.LIZ(java.lang.String, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0Tcm] */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.0Tcm] */
    /* JADX WARN: Type inference failed for: r9v3, types: [X.0Tcm] */
    public static void LIZJ(NLEModel nLEModel, AwemeDraft awemeDraft) throws JSONException, Resources.NotFoundException {
        char c;
        CommentVideoModel commentVideoModel;
        String strLIZJ;
        C755130Tcy c755130Tcy = new C755130Tcy(nLEModel, awemeDraft);
        InfoStickerModel infoStickerModel = new InfoStickerModel(DraftPathService.Companion.LIZ(c755130Tcy.LIZIZ).LIZLLL(DraftResourceType.STICKER).toString());
        List<StickerItemModel> list = infoStickerModel.stickers;
        ArrayList arrayList = new ArrayList();
        ArrayList<NLETrack> arrayListLJJLIIIJL = c755130Tcy.LIZ.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            ArrayList arrayList2 = new ArrayList();
            Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (true) {
                c = 0;
                if (!it2.hasNext()) {
                    break;
                }
                NLETrackSlot next2 = it2.next();
                if (NLESegmentSticker.LIZ(next2.LJJLIIIJILLIZJL()) != null) {
                    arrayList2.add(next2);
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                final NLETrackSlot nLETrackSlot = (NLETrackSlot) it3.next();
                Gson gsonLIZIZ = C765970TuS.LIZIZ();
                NLESegment nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL();
                Intrinsics.checkNotNullExpressionValue(nLESegmentLJJLIIIJILLIZJL, "getMainSegment(...)");
                int iLIZ = ((C754920Tcd) GsonProtectorUtils.fromJson(gsonLIZIZ, C754990Tck.LIZ(nLESegmentLJJLIIIJILLIZJL), C754920Tcd.class)).LIZ();
                if (iLIZ == StandardizedStickerType.INFO.getType()) {
                    Intrinsics.checkNotNull(nLETrackSlot);
                    C755280TdD c755280TdD = new C755280TdD(nLETrackSlot, next.LIZJ(), c755130Tcy.LIZJ);
                    NLESegmentInfoSticker nLESegmentInfoStickerLJIIIZ = NLESegmentInfoSticker.LJIIIZ(c755280TdD.LIZ.LJJLIIIJILLIZJL());
                    NLEResourceNode nLEResourceNodeLJIIJJI = nLESegmentInfoStickerLJIIIZ.LJIIJJI();
                    String[] strArr = (String[]) GsonProtectorUtils.fromJson(C765970TuS.LIZIZ(), nLESegmentInfoStickerLJIIIZ.LIZLLL(), new TypeToken<String[]>() { // from class: X.0TdJ
                    }.getType());
                    NLEResourceNode nLEResourceNodeLJJLIIIJJIZ = c755280TdD.LIZ.LJJLIIIJJIZ();
                    Gson gsonLIZIZ2 = C765970TuS.LIZIZ();
                    Intrinsics.checkNotNull(nLESegmentInfoStickerLJIIIZ);
                    C755080Tct c755080Tct = (C755080Tct) GsonProtectorUtils.fromJson(gsonLIZIZ2, C754990Tck.LIZ(nLESegmentInfoStickerLJIIIZ), C755080Tct.class);
                    if (c755080Tct == null) {
                        "Failed requirement.".toString();
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String strLJFF = nLEResourceNodeLJIIJJI.LJFF();
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getResourceId(...)");
                    StickerItemModel stickerItemModelLJIIL = C754900Tcb.LJIIL(c755080Tct, strLJFF, null, strArr == null || strArr.length == 0 ? "" : strArr[c], 60);
                    stickerItemModelLJIIL.layerWeight = c755280TdD.LIZIZ;
                    C754900Tcb.LJIIJ(stickerItemModelLJIIL, nLEResourceNodeLJJLIIIJJIZ, c755280TdD.LIZJ);
                    C754900Tcb.LJIIJJI(c755280TdD.LIZ, stickerItemModelLJIIL);
                    stickerItemModelLJIIL.deletable = c755080Tct.LIZIZ();
                    stickerItemModelLJIIL.tabId = c755080Tct.LJFF();
                    stickerItemModelLJIIL.inStickerId = c755080Tct.LJ();
                    stickerItemModelLJIIL.inPath = c755080Tct.LIZLLL();
                    stickerItemModelLJIIL.inDuration = c755080Tct.LIZJ();
                    stickerItemModelLJIIL.extra2 = strArr.length > 1 ? strArr[1] : "";
                    stickerItemModelLJIIL.extra3 = strArr.length > 2 ? strArr[2] : "";
                    list.add(stickerItemModelLJIIL);
                } else if (iLIZ == StandardizedStickerType.MAGNIFIER.getType()) {
                    Intrinsics.checkNotNull(nLETrackSlot);
                    C755300TdF c755300TdF = new C755300TdF(nLETrackSlot, next.LIZJ(), c755130Tcy.LIZJ);
                    NLESegmentInfoSticker nLESegmentInfoStickerLJIIIZ2 = NLESegmentInfoSticker.LJIIIZ(c755300TdF.LIZ.LJJLIIIJILLIZJL());
                    NLEResourceNode nLEResourceNodeLJIIJJI2 = nLESegmentInfoStickerLJIIIZ2.LJIIJJI();
                    NLEResourceNode nLEResourceNodeLJJLIIIJJIZ2 = c755300TdF.LIZ.LJJLIIIJJIZ();
                    Gson gsonLIZIZ3 = C765970TuS.LIZIZ();
                    Intrinsics.checkNotNull(nLESegmentInfoStickerLJIIIZ2);
                    C754920Tcd c754920Tcd = (C754920Tcd) GsonProtectorUtils.fromJson(gsonLIZIZ3, C754990Tck.LIZ(nLESegmentInfoStickerLJIIIZ2), C755330TdI.class);
                    if (c754920Tcd == null) {
                        "Failed requirement.".toString();
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String strLJFF2 = nLEResourceNodeLJIIJJI2.LJFF();
                    Intrinsics.checkNotNullExpressionValue(strLJFF2, "getResourceId(...)");
                    StickerItemModel stickerItemModelLJIIL2 = C754900Tcb.LJIIL(c754920Tcd, strLJFF2, null, "MagnifierSticker", 60);
                    stickerItemModelLJIIL2.layerWeight = c755300TdF.LIZIZ;
                    C754900Tcb.LJIIJ(stickerItemModelLJIIL2, nLEResourceNodeLJJLIIIJJIZ2, c755300TdF.LIZJ);
                    C754900Tcb.LJIIJJI(c755300TdF.LIZ, stickerItemModelLJIIL2);
                    list.add(stickerItemModelLJIIL2);
                } else if (iLIZ == StandardizedStickerType.LYRIC.getType()) {
                    Intrinsics.checkNotNull(nLETrackSlot);
                    C755290TdE c755290TdE = new C755290TdE(nLETrackSlot, next.LIZJ(), C755520Tdb.LIZIZ(c755130Tcy.LIZIZ));
                    NLESegmentSubtitleSticker nLESegmentSubtitleStickerLJIIIZ = NLESegmentSubtitleSticker.LJIIIZ(c755290TdE.LIZ.LJJLIIIJILLIZJL());
                    NLEResourceNode nLEResourceNodeLJIIJJI3 = nLESegmentSubtitleStickerLJIIIZ.LJIIJJI();
                    NLEStyText nLEStyTextLJIILIIL = nLESegmentSubtitleStickerLJIIIZ.LJIILIIL();
                    NLEResourceNode nLEResourceNodeLJIIL = nLESegmentSubtitleStickerLJIIIZ.LJIIL();
                    Gson gsonLIZIZ4 = C765970TuS.LIZIZ();
                    Intrinsics.checkNotNull(nLESegmentSubtitleStickerLJIIIZ);
                    C754920Tcd c754920Tcd2 = (C754920Tcd) GsonProtectorUtils.fromJson(gsonLIZIZ4, C754990Tck.LIZ(nLESegmentSubtitleStickerLJIIIZ), C755320TdH.class);
                    if (c754920Tcd2 == null) {
                        "Failed requirement.".toString();
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String strLJFF3 = nLEResourceNodeLJIIJJI3.LJFF();
                    Intrinsics.checkNotNullExpressionValue(strLJFF3, "getResourceId(...)");
                    StickerItemModel stickerItemModelLJIIL3 = C754900Tcb.LJIIL(c754920Tcd2, strLJFF3, null, null, 124);
                    stickerItemModelLJIIL3.layerWeight = c755290TdE.LIZIZ;
                    C754900Tcb.LJIIJJI(c755290TdE.LIZ, stickerItemModelLJIIL3);
                    stickerItemModelLJIIL3.mLyricColor = (int) nLEStyTextLJIILIIL.LJIJ();
                    NLEResourceNode nLEResourceNodeLJIIJ = nLEStyTextLJIILIIL.LJIIJ();
                    stickerItemModelLJIIL3.mLyricFontId = nLEResourceNodeLJIIJ != null ? nLEResourceNodeLJIIJ.LJFF() : null;
                    String str = c755290TdE.LIZJ;
                    String strLJ = nLEResourceNodeLJIIL.LJ();
                    Intrinsics.checkNotNullExpressionValue(strLJ, "getResourceFile(...)");
                    stickerItemModelLJIIL3.lyricSrtPath = C0TXE.LIZJ(str, strLJ);
                    stickerItemModelLJIIL3.mLyricInPoint = 0;
                    long j = 1000;
                    stickerItemModelLJIIL3.mLyricStartTime = (int) (nLESegmentSubtitleStickerLJIIIZ.getTimeClipStart() / j);
                    stickerItemModelLJIIL3.mLyricOutPoint = (int) (nLESegmentSubtitleStickerLJIIIZ.getTimeClipEnd() / j);
                    try {
                        String strLIZLLL = nLESegmentSubtitleStickerLJIIIZ.LIZLLL();
                        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getEffectInfo(...)");
                        if (StringsKt__StringsKt.contains$default((CharSequence) strLIZLLL, (CharSequence) "MusicForwardingProtocol", false, 2, (Object) null)) {
                            stickerItemModelLJIIL3.extra = nLESegmentSubtitleStickerLJIIIZ.LIZLLL();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.nl.nle23", "panletra", "java/lang/Exception", ProfileManager.VERSION);
                        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                        EnsureManager.ensureNotReachHere(e, "NLELyricStickerReceiver parse extra failed");
                    }
                    list.add(stickerItemModelLJIIL3);
                } else if (iLIZ == StandardizedStickerType.TEXT.getType()) {
                    Intrinsics.checkNotNull(nLETrackSlot);
                    C755180Td3 c755180Td3 = new C755180Td3(next.LIZJ(), nLETrackSlot, c755130Tcy.LIZLLL, c755130Tcy.LIZJ);
                    NLESegmentImageSticker nLESegmentImageStickerLJIIIZ = NLESegmentImageSticker.LJIIIZ(c755180Td3.LIZ.LJJLIIIJILLIZJL());
                    NLEResourceNode nLEResourceNodeLJIIJ2 = nLESegmentImageStickerLJIIIZ.LJIIJ();
                    Gson gsonLIZIZ5 = C765970TuS.LIZIZ();
                    Intrinsics.checkNotNull(nLESegmentImageStickerLJIIIZ);
                    C754910Tcc c754910Tcc = (C754910Tcc) GsonProtectorUtils.fromJson(gsonLIZIZ5, C754990Tck.LIZ(nLESegmentImageStickerLJIIIZ), C754910Tcc.class);
                    if (c754910Tcc == null) {
                        "Failed requirement.".toString();
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String strLJFF4 = c754910Tcc.LJFF();
                    String str2 = c755180Td3.LIZLLL;
                    String strLJ2 = nLEResourceNodeLJIIJ2.LJ();
                    Intrinsics.checkNotNullExpressionValue(strLJ2, "getResourceFile(...)");
                    StickerItemModel stickerItemModelLJIIL4 = C754900Tcb.LJIIL(c754910Tcc, strLJFF4, C0TXE.LIZJ(str2, strLJ2), null, 92);
                    stickerItemModelLJIIL4.layerWeight = c755180Td3.LIZIZ;
                    C754900Tcb.LJIIIZ(c755180Td3.LIZ, stickerItemModelLJIIL4);
                    Gson gsonLIZIZ6 = C765970TuS.LIZIZ();
                    TextStickerData textStickerData = new TextStickerData(null, 0, 0, 0, null, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -1, 4194303, null);
                    String draftDir = c755180Td3.LIZLLL;
                    C750940TQz canvasInfo = c755180Td3.LIZJ;
                    Intrinsics.checkNotNullParameter(draftDir, "draftDir");
                    Intrinsics.checkNotNullParameter(canvasInfo, "canvasInfo");
                    textStickerData.setFontId(c754910Tcc.LJI().getFontId());
                    textStickerData.setFontSize(c754910Tcc.LJI().getFontSize());
                    textStickerData.setColor((int) c754910Tcc.LJI().getTextColor());
                    textStickerData.setBgMode(C754900Tcb.LIZLLL(c754910Tcc.LJI().getBgStyle()));
                    textStickerData.setAlign(C754900Tcb.LIZIZ(c754910Tcc.LJI().getAlignType()));
                    textStickerData.setX(C751110TRq.LIZIZ((float) c754910Tcc.LJ().getTransformx(), false) * C765970TuS.LIZLLL);
                    textStickerData.setY(C751110TRq.LIZIZ((float) c754910Tcc.LJ().getTransformy(), true) * C765970TuS.LIZ(canvasInfo.LIZJ));
                    textStickerData.setRotation(-((float) c754910Tcc.LJ().getRotation()));
                    textStickerData.setScale((float) c754910Tcc.LJ().getScale());
                    textStickerData.setStartTime(c754910Tcc.LJII().getStartTime());
                    textStickerData.setUiStartTime(c754910Tcc.LJII().getStartTime());
                    textStickerData.setEndTime(c754910Tcc.LJII().getEndTime());
                    textStickerData.setUiEndTime(c754910Tcc.LJII().getEndTime());
                    textStickerData.setHasReadTextAudio(c754910Tcc.LJIIIZ().LIZLLL());
                    String strLIZ = c754910Tcc.LJIIIZ().LIZ();
                    if (strLIZ == null || strLIZ.length() == 0 || (strLIZJ = C0TXE.LIZJ(draftDir, strLIZ)) == null) {
                        strLIZJ = null;
                    } else {
                        textStickerData.getAudioPathList().add(strLIZJ);
                    }
                    textStickerData.setAudioTrackFilePath(strLIZJ);
                    textStickerData.setAudioText(c754910Tcc.LJIIIZ().LIZIZ());
                    textStickerData.setSpeakerID(c754910Tcc.LJIIIZ().LIZJ());
                    textStickerData.setVoiceEffectId(c754910Tcc.LJIIIZ().LJ());
                    textStickerData.setTextExtraList(c754910Tcc.LJII().getTextExtra());
                    textStickerData.setDisallowEdit(!c754910Tcc.LJIIIIZZ());
                    textStickerData.setDeletable(c754910Tcc.LIZJ());
                    textStickerData.setTextWrapList(C744300T1l.LJ(c754910Tcc.LJII().getText()));
                    int i = C765970TuS.LIZLLL;
                    int iLIZ2 = C765970TuS.LIZ(canvasInfo.LIZJ);
                    Application application = C765970TuS.LIZ;
                    if (application == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("app");
                        application = null;
                    }
                    TextStickerEditText textStickerEditText = new TextStickerEditText(application, null);
                    Context context = textStickerEditText.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    int iDip2Px = (int) UIUtils.dip2Px(context, 32.0f);
                    Context context2 = textStickerEditText.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    int iDip2Px2 = (int) UIUtils.dip2Px(context2, 12.0f);
                    textStickerEditText.setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
                    textStickerEditText.LIZJ(textStickerData.getColor(), textStickerData.getBgFillMode());
                    textStickerEditText.setFontType(textStickerEditText.getFontType());
                    textStickerEditText.setAligin(textStickerEditText.getAlign());
                    textStickerEditText.setTextSize(textStickerData.getFontSize());
                    String first = textStickerData.getTextWrapList().get(0).getStrPair().getFirst();
                    textStickerEditText.LJ(first.length(), first);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textStickerEditText, new ViewGroup.LayoutParams(-1, -2));
                    textStickerEditText.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(iLIZ2, Integer.MIN_VALUE));
                    textStickerEditText.layout(0, 0, textStickerEditText.getMeasuredWidth(), textStickerEditText.getMeasuredHeight());
                    textStickerData.setTextWrapList(CollectionsKt__CollectionsKt.arrayListOf(C744300T1l.LIZLLL(null, textStickerEditText)));
                    textStickerData.setLeftAxis(c754910Tcc.LJ().getIsleftaxis());
                    textStickerData.setMaxTBPadding(c754910Tcc.LJ().getMaxtbpadding());
                    textStickerData.setCanUseUnderLine(c754910Tcc.LIZIZ());
                    textStickerData.setStartTime((int) C754990Tck.LIZLLL(c755180Td3.LIZ));
                    textStickerData.setEndTime((int) C754990Tck.LIZJ(c755180Td3.LIZ));
                    textStickerData.setUiStartTime(textStickerData.getStartTime());
                    textStickerData.setUiEndTime(textStickerData.getEndTime());
                    stickerItemModelLJIIL4.extra = GsonProtectorUtils.toJson(gsonLIZIZ6, textStickerData);
                    InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[NLETextStickerReceiver:parseNLETrack] , textData : ");
                    sb.append(stickerItemModelLJIIL4.extra);
                    interfaceC1382700lybLIZJ.w(StringBuilderCache.release(sb));
                    stickerItemModelLJIIL4.isImageStickerLayer = true;
                    InteractStickerStruct interactStickerStructLIZLLL = c754910Tcc.LIZLLL();
                    if (interactStickerStructLIZLLL != null) {
                        String stickerId = stickerItemModelLJIIL4.stickerId;
                        Intrinsics.checkNotNullExpressionValue(stickerId, "stickerId");
                        C0TXE.LIZIZ(interactStickerStructLIZLLL, stickerId);
                    }
                    InteractStickerStruct interactStickerStructLIZLLL2 = c754910Tcc.LIZLLL();
                    Pair pair = (interactStickerStructLIZLLL2 == null || interactStickerStructLIZLLL2.getType() != 13) ? new Pair(stickerItemModelLJIIL4, null) : new Pair(stickerItemModelLJIIL4, c754910Tcc.LIZLLL());
                    list.add(pair.getFirst());
                    if (pair.getSecond() != null) {
                        Object second = pair.getSecond();
                        Intrinsics.checkNotNull(second);
                        arrayList.add(second);
                    }
                } else if (iLIZ == StandardizedStickerType.CUSTOM.getType()) {
                    String str3 = c755130Tcy.LIZJ;
                    Intrinsics.checkNotNull(nLETrackSlot);
                    C755220Td7 c755220Td7 = new C755220Td7(next.LIZJ(), nLETrackSlot, c755130Tcy.LIZLLL, str3);
                    NLESegmentImageSticker nLESegmentImageStickerLJIIIZ2 = NLESegmentImageSticker.LJIIIZ(c755220Td7.LIZIZ.LJJLIIIJILLIZJL());
                    NLEResourceNode nLEResourceNodeLJIIJ3 = nLESegmentImageStickerLJIIIZ2.LJIIJ();
                    NLEResourceNode nLEResourceNodeLJJLIIIJJIZ3 = c755220Td7.LIZIZ.LJJLIIIJJIZ();
                    Gson gsonLIZIZ7 = C765970TuS.LIZIZ();
                    Intrinsics.checkNotNull(nLESegmentImageStickerLJIIIZ2);
                    C755100Tcv c755100Tcv = (C755100Tcv) GsonProtectorUtils.fromJson(gsonLIZIZ7, C754990Tck.LIZ(nLESegmentImageStickerLJIIIZ2), C755100Tcv.class);
                    if (c755100Tcv == null) {
                        "Failed requirement.".toString();
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String strLIZLLL2 = c755100Tcv.LIZLLL();
                    String str4 = c755220Td7.LIZ;
                    String strLJ3 = nLEResourceNodeLJIIJ3.LJ();
                    Intrinsics.checkNotNullExpressionValue(strLJ3, "getResourceFile(...)");
                    StickerItemModel stickerItemModelLJIIL5 = C754900Tcb.LJIIL(c755100Tcv, strLIZLLL2, C0TXE.LIZJ(str4, strLJ3), null, 92);
                    stickerItemModelLJIIL5.layerWeight = c755220Td7.LIZJ;
                    C754900Tcb.LJIIJ(stickerItemModelLJIIL5, nLEResourceNodeLJJLIIIJJIZ3, c755220Td7.LIZ);
                    C754900Tcb.LJIIIZ(c755220Td7.LIZIZ, stickerItemModelLJIIL5);
                    stickerItemModelLJIIL5.deletable = c755100Tcv.LIZIZ();
                    stickerItemModelLJIIL5.cutout = c755100Tcv.LIZJ();
                    list.add(stickerItemModelLJIIL5);
                } else if (iLIZ == StandardizedStickerType.EFFECT_POI.getType()) {
                    Intrinsics.checkNotNull(nLETrackSlot);
                    C755390TdO c755390TdO = new C755390TdO(nLETrackSlot, next.LIZJ());
                    NLESegmentTextSticker nLESegmentTextStickerLJIIIZ = NLESegmentTextSticker.LJIIIZ(c755390TdO.LIZ.LJJLIIIJILLIZJL());
                    Gson gsonLIZIZ8 = C765970TuS.LIZIZ();
                    Intrinsics.checkNotNull(nLESegmentTextStickerLJIIIZ);
                    C755030Tco c755030Tco = (C755030Tco) GsonProtectorUtils.fromJson(gsonLIZIZ8, C754990Tck.LIZ(nLESegmentTextStickerLJIIIZ), C755030Tco.class);
                    if (c755030Tco == null) {
                        "Failed requirement.".toString();
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String strLIZ2 = C0TXF.LIZ(c755030Tco.LIZLLL());
                    if (strLIZ2 == null) {
                        strLIZ2 = c755030Tco.LJ();
                    }
                    StickerItemModel stickerItemModelLJIIL6 = C754900Tcb.LJIIL(c755030Tco, strLIZ2, null, nLESegmentTextStickerLJIIIZ.LJIILL(), 60);
                    stickerItemModelLJIIL6.layerWeight = c755390TdO.LIZIZ;
                    c755030Tco.LIZLLL().setIndex(c755390TdO.LIZIZ);
                    stickerItemModelLJIIL6.deletable = c755030Tco.LIZIZ();
                    C754900Tcb.LJIIJJI(c755390TdO.LIZ, stickerItemModelLJIIL6);
                    InteractStickerStruct interactStickerStructLIZLLL3 = c755030Tco.LIZLLL();
                    String stickerId2 = stickerItemModelLJIIL6.stickerId;
                    Intrinsics.checkNotNullExpressionValue(stickerId2, "stickerId");
                    C0TXE.LIZIZ(interactStickerStructLIZLLL3, stickerId2);
                    InteractStickerStruct interactStickerStructLIZLLL4 = c755030Tco.LIZLLL();
                    String strLJ4 = c755030Tco.LJ();
                    List<String> listLIZJ = c755030Tco.LIZJ();
                    list.add(stickerItemModelLJIIL6);
                    arrayList.add(interactStickerStructLIZLLL4);
                    AwemeDraft awemeDraft2 = c755130Tcy.LIZIZ;
                    Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                    effect.setEffectId(strLJ4);
                    awemeDraft2.LLLLZI(effect);
                    AwemeDraft awemeDraft3 = c755130Tcy.LIZIZ;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
                    for (String str5 : listLIZJ) {
                        Effect effect2 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                        effect2.setEffectId(str5);
                        arrayList3.add(effect2);
                    }
                    awemeDraft3.LLLIILIL(new ArrayList<>(arrayList3));
                } else if (iLIZ == StandardizedStickerType.DAILY.getType()) {
                    Intrinsics.checkNotNull(nLETrackSlot);
                    C755380TdN c755380TdN = new C755380TdN(nLETrackSlot, next.LIZJ());
                    NLESegmentInfoSticker nLESegmentInfoStickerLJIIIZ3 = NLESegmentInfoSticker.LJIIIZ(c755380TdN.LIZ.LJJLIIIJILLIZJL());
                    NLEResourceNode resource = nLESegmentInfoStickerLJIIIZ3.getResource();
                    Gson gsonLIZIZ9 = C765970TuS.LIZIZ();
                    Intrinsics.checkNotNull(nLESegmentInfoStickerLJIIIZ3);
                    C755120Tcx c755120Tcx = (C755120Tcx) GsonProtectorUtils.fromJson(gsonLIZIZ9, C754990Tck.LIZ(nLESegmentInfoStickerLJIIIZ3), C755120Tcx.class);
                    if (c755120Tcx == null) {
                        "Failed requirement.".toString();
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String strLJFF5 = resource.LJFF();
                    Intrinsics.checkNotNullExpressionValue(strLJFF5, "getResourceId(...)");
                    StickerItemModel stickerItemModelLJIIL7 = C754900Tcb.LJIIL(c755120Tcx, strLJFF5, null, null, 124);
                    stickerItemModelLJIIL7.layerWeight = c755380TdN.LIZIZ;
                    c755120Tcx.LIZIZ().setIndex(c755380TdN.LIZIZ);
                    C754900Tcb.LJIIJJI(c755380TdN.LIZ, stickerItemModelLJIIL7);
                    stickerItemModelLJIIL7.tabId = c755120Tcx.LIZJ();
                    InteractStickerStruct interactStickerStructLIZIZ = c755120Tcx.LIZIZ();
                    String stickerId3 = stickerItemModelLJIIL7.stickerId;
                    Intrinsics.checkNotNullExpressionValue(stickerId3, "stickerId");
                    C0TXE.LIZIZ(interactStickerStructLIZIZ, stickerId3);
                    Pair pair2 = new Pair(stickerItemModelLJIIL7, c755120Tcx.LIZIZ());
                    list.add(pair2.getFirst());
                    arrayList.add(pair2.getSecond());
                } else if (iLIZ == StandardizedStickerType.POI.getType() || iLIZ == StandardizedStickerType.MENTION.getType() || iLIZ == StandardizedStickerType.HASH_TAG.getType() || iLIZ == StandardizedStickerType.NEARBY_HASH_TAG.getType()) {
                    Intrinsics.checkNotNull(nLETrackSlot);
                    final int iLIZJ = next.LIZJ();
                    final C750940TQz c750940TQz = c755130Tcy.LIZLLL;
                    final String str6 = c755130Tcy.LIZJ;
                    Pair<StickerItemModel, InteractStickerStruct> pairLIZ = new Object(iLIZJ, nLETrackSlot, c750940TQz, str6) { // from class: X.0Tcm
                        public final NLETrackSlot LIZ;
                        public final int LIZIZ;
                        public final C750940TQz LIZJ;
                        public final String LIZLLL;

                        public final Pair<StickerItemModel, InteractStickerStruct> LIZ() {
                            NLESegmentImageSticker nLESegmentImageStickerLJIIIZ3 = NLESegmentImageSticker.LJIIIZ(this.LIZ.LJJLIIIJILLIZJL());
                            NLEResourceNode nLEResourceNodeLJIIJ4 = nLESegmentImageStickerLJIIIZ3.LJIIJ();
                            Gson gsonLIZIZ10 = C765970TuS.LIZIZ();
                            Intrinsics.checkNotNull(nLESegmentImageStickerLJIIIZ3);
                            C755060Tcr c755060Tcr = (C755060Tcr) GsonProtectorUtils.fromJson(gsonLIZIZ10, C754990Tck.LIZ(nLESegmentImageStickerLJIIIZ3), C755060Tcr.class);
                            if (c755060Tcr != null) {
                                String strLIZLLL3 = c755060Tcr.LIZLLL();
                                String str7 = this.LIZLLL;
                                String strLJ5 = nLEResourceNodeLJIIJ4.LJ();
                                Intrinsics.checkNotNullExpressionValue(strLJ5, "getResourceFile(...)");
                                StickerItemModel stickerItemModelLJIIL8 = C754900Tcb.LJIIL(c755060Tcr, strLIZLLL3, C0TXE.LIZJ(str7, strLJ5), null, 92);
                                stickerItemModelLJIIL8.layerWeight = this.LIZIZ;
                                c755060Tcr.LIZJ().setIndex(this.LIZIZ);
                                C754900Tcb.LJIIIZ(this.LIZ, stickerItemModelLJIIL8);
                                stickerItemModelLJIIL8.tabId = c755060Tcr.LJ();
                                InteractStickerStruct interactStickerStructLIZJ = c755060Tcr.LIZJ();
                                int i2 = stickerItemModelLJIIL8.type;
                                if (i2 == 1 || i2 == 4 || i2 == 13 || i2 == 18 || i2 == 8 || i2 == 9 || i2 == 21 || i2 == 22) {
                                    stickerItemModelLJIIL8.isImageStickerLayer = true;
                                    NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(interactStickerStructLIZJ);
                                    Gson gsonLIZIZ11 = C765970TuS.LIZIZ();
                                    TextStickerData textStickerData2 = new TextStickerData(null, 0, 0, 0, null, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -1, 4194303, null);
                                    Float scale = normalTrackTimeStampLJ.getScale();
                                    Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
                                    textStickerData2.setScale(scale.floatValue());
                                    textStickerData2.setRotation(normalTrackTimeStampLJ.getRotation());
                                    textStickerData2.setX(normalTrackTimeStampLJ.getX() * C765970TuS.LIZLLL);
                                    textStickerData2.setY(normalTrackTimeStampLJ.getY() * C765970TuS.LIZ(this.LIZJ.LIZJ));
                                    textStickerData2.setStartTime(stickerItemModelLJIIL8.startTime);
                                    textStickerData2.setEndTime(stickerItemModelLJIIL8.endTime);
                                    textStickerData2.setUiStartTime(stickerItemModelLJIIL8.startTime);
                                    textStickerData2.setUiEndTime(stickerItemModelLJIIL8.endTime);
                                    stickerItemModelLJIIL8.extra = GsonProtectorUtils.toJson(gsonLIZIZ11, textStickerData2);
                                }
                                InteractStickerStruct interactStickerStructLIZJ2 = c755060Tcr.LIZJ();
                                String stickerId4 = stickerItemModelLJIIL8.stickerId;
                                Intrinsics.checkNotNullExpressionValue(stickerId4, "stickerId");
                                C0TXE.LIZIZ(interactStickerStructLIZJ2, stickerId4);
                                return new Pair<>(stickerItemModelLJIIL8, c755060Tcr.LIZJ());
                            }
                            "Failed requirement.".toString();
                            throw new IllegalArgumentException("Failed requirement.");
                        }

                        {
                            Intrinsics.checkNotNullParameter(nLETrackSlot, "nSlot");
                            Intrinsics.checkNotNullParameter(c750940TQz, "canvasInfo");
                            Intrinsics.checkNotNullParameter(str6, "draftDir");
                            this.LIZ = nLETrackSlot;
                            this.LIZIZ = iLIZJ;
                            this.LIZJ = c750940TQz;
                            this.LIZLLL = str6;
                        }
                    }.LIZ();
                    list.add(pairLIZ.getFirst());
                    arrayList.add(pairLIZ.getSecond());
                } else if (iLIZ == StandardizedStickerType.GROOT.getType()) {
                    Intrinsics.checkNotNull(nLETrackSlot);
                    final int iLIZJ2 = next.LIZJ();
                    final C750940TQz c750940TQz2 = c755130Tcy.LIZLLL;
                    final String str7 = c755130Tcy.LIZJ;
                    Pair<StickerItemModel, InteractStickerStruct> pairLIZ2 = new Object(iLIZJ2, nLETrackSlot, c750940TQz2, str7) { // from class: X.0Tcm
                        public final NLETrackSlot LIZ;
                        public final int LIZIZ;
                        public final C750940TQz LIZJ;
                        public final String LIZLLL;

                        public final Pair<StickerItemModel, InteractStickerStruct> LIZ() {
                            NLESegmentImageSticker nLESegmentImageStickerLJIIIZ3 = NLESegmentImageSticker.LJIIIZ(this.LIZ.LJJLIIIJILLIZJL());
                            NLEResourceNode nLEResourceNodeLJIIJ4 = nLESegmentImageStickerLJIIIZ3.LJIIJ();
                            Gson gsonLIZIZ10 = C765970TuS.LIZIZ();
                            Intrinsics.checkNotNull(nLESegmentImageStickerLJIIIZ3);
                            C755060Tcr c755060Tcr = (C755060Tcr) GsonProtectorUtils.fromJson(gsonLIZIZ10, C754990Tck.LIZ(nLESegmentImageStickerLJIIIZ3), C755060Tcr.class);
                            if (c755060Tcr != null) {
                                String strLIZLLL3 = c755060Tcr.LIZLLL();
                                String str72 = this.LIZLLL;
                                String strLJ5 = nLEResourceNodeLJIIJ4.LJ();
                                Intrinsics.checkNotNullExpressionValue(strLJ5, "getResourceFile(...)");
                                StickerItemModel stickerItemModelLJIIL8 = C754900Tcb.LJIIL(c755060Tcr, strLIZLLL3, C0TXE.LIZJ(str72, strLJ5), null, 92);
                                stickerItemModelLJIIL8.layerWeight = this.LIZIZ;
                                c755060Tcr.LIZJ().setIndex(this.LIZIZ);
                                C754900Tcb.LJIIIZ(this.LIZ, stickerItemModelLJIIL8);
                                stickerItemModelLJIIL8.tabId = c755060Tcr.LJ();
                                InteractStickerStruct interactStickerStructLIZJ = c755060Tcr.LIZJ();
                                int i2 = stickerItemModelLJIIL8.type;
                                if (i2 == 1 || i2 == 4 || i2 == 13 || i2 == 18 || i2 == 8 || i2 == 9 || i2 == 21 || i2 == 22) {
                                    stickerItemModelLJIIL8.isImageStickerLayer = true;
                                    NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(interactStickerStructLIZJ);
                                    Gson gsonLIZIZ11 = C765970TuS.LIZIZ();
                                    TextStickerData textStickerData2 = new TextStickerData(null, 0, 0, 0, null, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -1, 4194303, null);
                                    Float scale = normalTrackTimeStampLJ.getScale();
                                    Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
                                    textStickerData2.setScale(scale.floatValue());
                                    textStickerData2.setRotation(normalTrackTimeStampLJ.getRotation());
                                    textStickerData2.setX(normalTrackTimeStampLJ.getX() * C765970TuS.LIZLLL);
                                    textStickerData2.setY(normalTrackTimeStampLJ.getY() * C765970TuS.LIZ(this.LIZJ.LIZJ));
                                    textStickerData2.setStartTime(stickerItemModelLJIIL8.startTime);
                                    textStickerData2.setEndTime(stickerItemModelLJIIL8.endTime);
                                    textStickerData2.setUiStartTime(stickerItemModelLJIIL8.startTime);
                                    textStickerData2.setUiEndTime(stickerItemModelLJIIL8.endTime);
                                    stickerItemModelLJIIL8.extra = GsonProtectorUtils.toJson(gsonLIZIZ11, textStickerData2);
                                }
                                InteractStickerStruct interactStickerStructLIZJ2 = c755060Tcr.LIZJ();
                                String stickerId4 = stickerItemModelLJIIL8.stickerId;
                                Intrinsics.checkNotNullExpressionValue(stickerId4, "stickerId");
                                C0TXE.LIZIZ(interactStickerStructLIZJ2, stickerId4);
                                return new Pair<>(stickerItemModelLJIIL8, c755060Tcr.LIZJ());
                            }
                            "Failed requirement.".toString();
                            throw new IllegalArgumentException("Failed requirement.");
                        }

                        {
                            Intrinsics.checkNotNullParameter(nLETrackSlot, "nSlot");
                            Intrinsics.checkNotNullParameter(c750940TQz2, "canvasInfo");
                            Intrinsics.checkNotNullParameter(str7, "draftDir");
                            this.LIZ = nLETrackSlot;
                            this.LIZIZ = iLIZJ2;
                            this.LIZJ = c750940TQz2;
                            this.LIZLLL = str7;
                        }
                    }.LIZ();
                    list.add(pairLIZ2.getFirst());
                    arrayList.add(pairLIZ2.getSecond());
                    NLESegmentImageSticker nLESegmentImageStickerLJIIIZ3 = NLESegmentImageSticker.LJIIIZ(nLETrackSlot.LJJLIIIJILLIZJL());
                    Gson gsonLIZIZ10 = C765970TuS.LIZIZ();
                    Intrinsics.checkNotNull(nLESegmentImageStickerLJIIIZ3);
                    c755130Tcy.LIZIZ.LLLJIL((GrootModelResultStruct) GsonProtectorUtils.fromJson(C765970TuS.LIZIZ(), ((C755060Tcr) GsonProtectorUtils.fromJson(gsonLIZIZ10, C754990Tck.LIZ(nLESegmentImageStickerLJIIIZ3), C755060Tcr.class)).LIZIZ(), (Type) GrootModelResultStruct.class));
                    if (C0G0D.LIZIZ(c755130Tcy.LIZIZ.LJJJLL().getAiLabGrootInfos()).size() > 1) {
                        C0G0D.LIZIZ(c755130Tcy.LIZIZ.LJJJLL().getAiLabGrootInfos()).add(GrootDetailInfoStruct.buildDefaultStruct());
                    }
                } else if (iLIZ == StandardizedStickerType.COMMENT_REPLY.getType()) {
                    Intrinsics.checkNotNull(nLETrackSlot);
                    final int iLIZJ3 = next.LIZJ();
                    final C750940TQz c750940TQz3 = c755130Tcy.LIZLLL;
                    final String str8 = c755130Tcy.LIZJ;
                    Pair<StickerItemModel, InteractStickerStruct> pairLIZ3 = new Object(iLIZJ3, nLETrackSlot, c750940TQz3, str8) { // from class: X.0Tcm
                        public final NLETrackSlot LIZ;
                        public final int LIZIZ;
                        public final C750940TQz LIZJ;
                        public final String LIZLLL;

                        public final Pair<StickerItemModel, InteractStickerStruct> LIZ() {
                            NLESegmentImageSticker nLESegmentImageStickerLJIIIZ32 = NLESegmentImageSticker.LJIIIZ(this.LIZ.LJJLIIIJILLIZJL());
                            NLEResourceNode nLEResourceNodeLJIIJ4 = nLESegmentImageStickerLJIIIZ32.LJIIJ();
                            Gson gsonLIZIZ102 = C765970TuS.LIZIZ();
                            Intrinsics.checkNotNull(nLESegmentImageStickerLJIIIZ32);
                            C755060Tcr c755060Tcr = (C755060Tcr) GsonProtectorUtils.fromJson(gsonLIZIZ102, C754990Tck.LIZ(nLESegmentImageStickerLJIIIZ32), C755060Tcr.class);
                            if (c755060Tcr != null) {
                                String strLIZLLL3 = c755060Tcr.LIZLLL();
                                String str72 = this.LIZLLL;
                                String strLJ5 = nLEResourceNodeLJIIJ4.LJ();
                                Intrinsics.checkNotNullExpressionValue(strLJ5, "getResourceFile(...)");
                                StickerItemModel stickerItemModelLJIIL8 = C754900Tcb.LJIIL(c755060Tcr, strLIZLLL3, C0TXE.LIZJ(str72, strLJ5), null, 92);
                                stickerItemModelLJIIL8.layerWeight = this.LIZIZ;
                                c755060Tcr.LIZJ().setIndex(this.LIZIZ);
                                C754900Tcb.LJIIIZ(this.LIZ, stickerItemModelLJIIL8);
                                stickerItemModelLJIIL8.tabId = c755060Tcr.LJ();
                                InteractStickerStruct interactStickerStructLIZJ = c755060Tcr.LIZJ();
                                int i2 = stickerItemModelLJIIL8.type;
                                if (i2 == 1 || i2 == 4 || i2 == 13 || i2 == 18 || i2 == 8 || i2 == 9 || i2 == 21 || i2 == 22) {
                                    stickerItemModelLJIIL8.isImageStickerLayer = true;
                                    NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(interactStickerStructLIZJ);
                                    Gson gsonLIZIZ11 = C765970TuS.LIZIZ();
                                    TextStickerData textStickerData2 = new TextStickerData(null, 0, 0, 0, null, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -1, 4194303, null);
                                    Float scale = normalTrackTimeStampLJ.getScale();
                                    Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
                                    textStickerData2.setScale(scale.floatValue());
                                    textStickerData2.setRotation(normalTrackTimeStampLJ.getRotation());
                                    textStickerData2.setX(normalTrackTimeStampLJ.getX() * C765970TuS.LIZLLL);
                                    textStickerData2.setY(normalTrackTimeStampLJ.getY() * C765970TuS.LIZ(this.LIZJ.LIZJ));
                                    textStickerData2.setStartTime(stickerItemModelLJIIL8.startTime);
                                    textStickerData2.setEndTime(stickerItemModelLJIIL8.endTime);
                                    textStickerData2.setUiStartTime(stickerItemModelLJIIL8.startTime);
                                    textStickerData2.setUiEndTime(stickerItemModelLJIIL8.endTime);
                                    stickerItemModelLJIIL8.extra = GsonProtectorUtils.toJson(gsonLIZIZ11, textStickerData2);
                                }
                                InteractStickerStruct interactStickerStructLIZJ2 = c755060Tcr.LIZJ();
                                String stickerId4 = stickerItemModelLJIIL8.stickerId;
                                Intrinsics.checkNotNullExpressionValue(stickerId4, "stickerId");
                                C0TXE.LIZIZ(interactStickerStructLIZJ2, stickerId4);
                                return new Pair<>(stickerItemModelLJIIL8, c755060Tcr.LIZJ());
                            }
                            "Failed requirement.".toString();
                            throw new IllegalArgumentException("Failed requirement.");
                        }

                        {
                            Intrinsics.checkNotNullParameter(nLETrackSlot, "nSlot");
                            Intrinsics.checkNotNullParameter(c750940TQz3, "canvasInfo");
                            Intrinsics.checkNotNullParameter(str8, "draftDir");
                            this.LIZ = nLETrackSlot;
                            this.LIZIZ = iLIZJ3;
                            this.LIZJ = c750940TQz3;
                            this.LIZLLL = str8;
                        }
                    }.LIZ();
                    list.add(pairLIZ3.getFirst());
                    arrayList.add(pairLIZ3.getSecond());
                    Gson gsonLIZIZ11 = C765970TuS.LIZIZ();
                    NLESegment nLESegmentLJJLIIIJILLIZJL2 = nLETrackSlot.LJJLIIIJILLIZJL();
                    Intrinsics.checkNotNullExpressionValue(nLESegmentLJJLIIIJILLIZJL2, "getMainSegment(...)");
                    C755070Tcs c755070Tcs = (C755070Tcs) GsonProtectorUtils.fromJson(gsonLIZIZ11, C754990Tck.LIZ(nLESegmentLJJLIIIJILLIZJL2), C755070Tcs.class);
                    AwemeDraft awemeDraft4 = c755130Tcy.LIZIZ;
                    Intrinsics.checkNotNull(c755070Tcs);
                    Intrinsics.checkNotNullParameter(c755070Tcs, "<this>");
                    CommentModel commentModelLIZJ = c755070Tcs.LIZJ();
                    if (commentModelLIZJ != null) {
                        Emoji emoji = new Emoji();
                        emoji.setAnimateUrl(new com.ss.android.ugc.aweme.base.model.UrlModel());
                        com.ss.android.ugc.aweme.base.model.UrlModel animateUrl = emoji.getAnimateUrl();
                        Intrinsics.checkNotNull(animateUrl);
                        animateUrl.setUrlList(commentModelLIZJ.getEmoji());
                        emoji.setWidth(commentModelLIZJ.getEmojiWidth());
                        emoji.setHeight(commentModelLIZJ.getEmojiHeight());
                        com.ss.android.ugc.aweme.base.model.UrlModel urlModel = new com.ss.android.ugc.aweme.base.model.UrlModel();
                        urlModel.setUrlList(commentModelLIZJ.getUserAvatar());
                        String awemeId = commentModelLIZJ.getAwemeId();
                        int channelId = commentModelLIZJ.getChannelId();
                        String commentId = commentModelLIZJ.getCommentId();
                        String commentMsg = commentModelLIZJ.getCommentMsg();
                        String enterMethod = commentModelLIZJ.getEnterMethod();
                        String replyId = commentModelLIZJ.getReplyId();
                        String replyToReplyId = commentModelLIZJ.getReplyToReplyId();
                        String userId = commentModelLIZJ.getUserId();
                        String userName = commentModelLIZJ.getUserName();
                        int relationTag = commentModelLIZJ.getRelationTag();
                        int iIsAuthor = commentModelLIZJ.isAuthor();
                        int iIsDeleted = commentModelLIZJ.isDeleted();
                        int followStatus = commentModelLIZJ.getFollowStatus();
                        int followerStatus = commentModelLIZJ.getFollowerStatus();
                        Integer type = commentModelLIZJ.getType();
                        commentVideoModel = new CommentVideoModel(userId, userName, urlModel, commentMsg, commentId, awemeId, replyId, replyToReplyId, channelId, enterMethod, emoji, relationTag, iIsAuthor, iIsDeleted, followStatus, followerStatus, type != null ? type.intValue() : 0, commentModelLIZJ.getTitle(), commentModelLIZJ.getCoverImage(), commentModelLIZJ.getAwemeType(), false, "", "", 0, null, null, null, -1, 0, null);
                        InteractStickerStruct interactStickerStructLIZIZ2 = c755070Tcs.LIZIZ();
                        String trackList = interactStickerStructLIZIZ2.getTrackList();
                        if (trackList != null && trackList.length() != 0) {
                            try {
                                List list2 = (List) CreativeNetworkFactory.LIZLLL().fromJson(interactStickerStructLIZIZ2.getTrackList(), new TypeToken<List<? extends NormalTrackTimeStamp>>() { // from class: X.0Td8
                                }.getType());
                                if (list2 != null && !list2.isEmpty()) {
                                    NormalTrackTimeStamp normalTrackTimeStamp = (NormalTrackTimeStamp) list2.get(0);
                                    C765970TuS.LIZ(0.0f);
                                    normalTrackTimeStamp.getWidth();
                                    normalTrackTimeStamp.getHeight();
                                    commentVideoModel.setRotate(normalTrackTimeStamp.getRotation());
                                    Float scale = normalTrackTimeStamp.getScale();
                                    Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
                                    commentVideoModel.setScale(scale.floatValue());
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.dra.dra2.nl.nle22", "con14com1vimod", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    } else {
                        commentVideoModel = null;
                    }
                    awemeDraft4.LLJZIJLIL(commentVideoModel);
                } else if (iLIZ != StandardizedStickerType.VIDEO_REPLY.getType()) {
                    throw new IllegalStateException("Unsupported sticker types...");
                }
                c = 0;
            }
        }
        c755130Tcy.LIZIZ.LLLLIIIILLL(infoStickerModel);
        if (!arrayList.isEmpty()) {
            AwemeDraft awemeDraft5 = c755130Tcy.LIZIZ;
            awemeDraft5.LLLLIILLL(C0TMS.LIZ(awemeDraft5.LJJLIIJ(), arrayList, InteractTrackPage.TRACK_PAGE_EDIT));
        }
    }

    static {
        NLE.LIZ.LIZIZ(false);
        NLE.LIZLLL(LogLevel.LEVEL_DEBUG);
        NLE.LJ(new NLELoggerListener() { // from class: X.0lyd
            @Override // com.bytedance.ies.nle.editor_jni.NLELoggerListener
            public final void onLog(LogLevel logLevel, String str) {
                int i;
                if (logLevel == null) {
                    i = -1;
                } else {
                    i = C1097800eZ5.LIZ[logLevel.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("NLENative: ");
                                    sb.append(str);
                                    interfaceC1382700lybLIZJ.d(StringBuilderCache.release(sb));
                                    return;
                                }
                                InterfaceC1382700lyb interfaceC1382700lybLIZJ2 = C765970TuS.LIZJ();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("NLENative: ");
                                sb2.append(str);
                                interfaceC1382700lybLIZJ2.e(StringBuilderCache.release(sb2));
                                return;
                            }
                            InterfaceC1382700lyb interfaceC1382700lybLIZJ3 = C765970TuS.LIZJ();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("NLENative: ");
                            sb3.append(str);
                            interfaceC1382700lybLIZJ3.w(StringBuilderCache.release(sb3));
                            return;
                        }
                        InterfaceC1382700lyb interfaceC1382700lybLIZJ4 = C765970TuS.LIZJ();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("NLENative: ");
                        sb4.append(str);
                        interfaceC1382700lybLIZJ4.i(StringBuilderCache.release(sb4));
                        return;
                    }
                    InterfaceC1382700lyb interfaceC1382700lybLIZJ5 = C765970TuS.LIZJ();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("NLENative: ");
                    sb5.append(str);
                    interfaceC1382700lybLIZJ5.d(StringBuilderCache.release(sb5));
                    return;
                }
                InterfaceC1382700lyb interfaceC1382700lybLIZJ6 = C765970TuS.LIZJ();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("NLENative: ");
                sb6.append(str);
                interfaceC1382700lybLIZJ6.d(StringBuilderCache.release(sb6));
            }
        });
        NLE.LJFF(C715230Ruo.LIZ);
    }

    public static Object LIZIZ(String str, boolean z, boolean z2, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new NLEDraftReceiver$parseReceiveData$2(str, z, z2, null), continuation);
    }
}
