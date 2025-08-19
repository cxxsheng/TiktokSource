package com.ss.android.ugc.aweme.shortvideo.infini.draft;

import X.C2268221DjV;
import X.C416000GCt;
import X.C426320Ggt;
import X.InterfaceC428300Gk5;
import X.InterfaceC730080Sdf;
import android.os.Parcel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.services.external.draft.FunExtKt;
import com.ss.android.ugc.aweme.setting.PublishSlidesNewPreviewStyleExperiment;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateInfoGCC;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.TemplateMusicInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.tools.draft.service.InfiniDraftMobService;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.ChallengeModel;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes2.dex */
public final class CreationDataDraftExtKt {
    public static final CreationData LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        try {
            parcelObtain.writeValue(creationData);
            parcelObtain.setDataPosition(0);
            Object value = parcelObtain.readValue(CreationData.class.getClassLoader());
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.CreationData");
            return (CreationData) value;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.dr.cre34", "copob", "java/lang/Exception", ProfileManager.VERSION);
            return creationData;
        } finally {
            parcelObtain.recycle();
        }
    }

    public static final AwemeDraft LIZIZ(CreationData creationData, DraftSaveFrom draftSaveFrom) {
        ChallengeCenter challengeCenter;
        InterfaceC730080Sdf interfaceC730080SdfLJJIJL = C2268221DjV.LIZ().LJJIJL();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        AwemeDraft awemeDraftLIZLLL = LIZLLL(null, creationData, "save_local_tmp");
        ChallengeModel challenge = awemeDraftLIZLLL.LJJIJ().getChallenge();
        if (challenge != null) {
            challengeCenter = challenge.getChallengeCenter();
        } else {
            challengeCenter = null;
        }
        ChallengeModel challenge2 = awemeDraftLIZLLL.LJJIJ().getChallenge();
        if (challenge2 != null) {
            challenge2.setChallengeCenter(null);
        }
        String json = GsonProtectorUtils.toJson(InfiniDraftGson.LIZ(), awemeDraftLIZLLL);
        String strLJJIII = awemeDraftLIZLLL.LJJIII();
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
        Intrinsics.checkNotNull(json);
        AwemeDraft awemeDraft = (AwemeDraft) GsonProtectorUtils.fromJson(InfiniDraftGson.LIZ(), StringsKt__StringsJVMKt.replace$default(json, strLJJIII, string, false, 4, (Object) null), AwemeDraft.class);
        awemeDraft.LJJIJ().setChallenge(awemeDraftLIZLLL.LJJIJ().getChallenge());
        ChallengeModel challenge3 = awemeDraft.LJJIJ().getChallenge();
        if (challenge3 != null) {
            challenge3.setChallengeCenter(challengeCenter);
        }
        FileUtils.LJ(interfaceC730080SdfLJJIJL.LIZIZ(strLJJIII, null), interfaceC730080SdfLJJIJL.LIZIZ(string, null));
        Intrinsics.checkNotNull(awemeDraft);
        CreationData creationDataLIZJ = LIZJ(awemeDraft, "save_local_tmp", null, null);
        if (creationDataLIZJ == null) {
            return null;
        }
        if (C416000GCt.LIZ()) {
            return (AwemeDraft) FunExtKt.syncGet(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new CreationDataDraftExtKt$createTempDraftForSaveLocal$2(creationDataLIZJ, draftSaveFrom, null));
        }
        return C2268221DjV.LIZ().LJIJI().LJIIIZ(new C426320Ggt(draftSaveFrom, null, creationDataLIZJ, DraftVisibility.INVISIBLE), false, AFLambdaS362S0000000_9.get$arr$(358));
    }

    public static final AwemeDraft LIZLLL(AwemeDraft awemeDraft, CreationData creationData, String enterFrom) {
        InfiniEditEffectData editPageEffectData;
        InfiniEditEffectData editPageEffectData2;
        AwemeDraft awemeDraft2 = awemeDraft;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (creationData.getEditContextModel().getCreationId() == null) {
            creationData.getEditContextModel().setCreationId(UUID.randomUUID().toString());
        }
        if (awemeDraft2 == null) {
            awemeDraft2 = new AwemeDraft();
        }
        awemeDraft2.LJIIJJI(C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        awemeDraft2.LJIIJ(System.currentTimeMillis());
        awemeDraft2.LLLLLJIL(3);
        for (InfiniPackData infiniPackData : creationData.getEditorData().getPackData()) {
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && editPageEffectData.getPreprocessingImageTemplate() != null && (editPageEffectData2 = infiniPackData.getEditPageEffectData()) != null) {
                editPageEffectData2.setSlideGenericTemplateModel(new SlideGenericTemplateModel(null, null, null, false, false, false, null, null, null, null, null, false, -1, null, null, null, null, null, null, null, null, new MvMobModel(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null), null, null, null, GenericTemplateSubType.Normal, false, null, new TemplateMusicInfo(null, 0.0f), false, null, null, new AigcTemplateInfoGCC(null, null)));
            }
        }
        if ((CreationReviewerExtKt.j(creationData) || CreationReviewerExtKt.k0(creationData)) && PublishSlidesNewPreviewStyleExperiment.getValue()) {
            creationData.getEditorData().setSaveDraftFromHitSlidesBigCoverAb(true);
        }
        awemeDraft2.LLLLII(creationData.getEditorData());
        Iterator it = C2268221DjV.LIZ().LJJIIJ().LJIIIZ(LIZ(creationData), awemeDraft2).iterator();
        while (it.hasNext()) {
            ((InterfaceC428300Gk5) it.next()).LIZLLL();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[convertToDraft] infini end: ");
        sb.append(System.currentTimeMillis());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        return awemeDraft2;
    }

    public static final CreationData LIZJ(AwemeDraft awemeDraft, String enterFrom, CreationData creationData, Set<String> set) {
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[convertFromDraft] infini start: ");
        sb.append(System.currentTimeMillis());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        String nleString = null;
        if (awemeDraft.LJJLIIIIJ() == null) {
            C2268221DjV.LIZ().LJJLIIIJLLLLLLLZ();
            InfiniDraftMobService.LIZ.LIZ(awemeDraft.LJJIJIL(), 1, enterFrom, "infini project data is null");
            return null;
        }
        if (creationData == null) {
            creationData = new CreationData();
        }
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
        Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
        creationData.setEditorData((InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ);
        Iterator it = SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(C2268221DjV.LIZ().LJJIIJ().LJIIIZ(creationData, awemeDraft)), new ALambdaS893S0100000_9(set, (Set<String>) 551)).iterator();
        while (it.hasNext()) {
            ((InterfaceC428300Gk5) it.next()).LIZ();
        }
        if (awemeDraft.LJJIJIIJIL() != DraftSaveFrom.CREATION_TO_CHECKPOINT.getUniqueCode()) {
            creationData.getEditorData().setEditorPrePage(enterFrom);
        }
        creationData.getPublishMobData().setReeditDuringPublish(Intrinsics.areEqual(enterFrom, "re_edit"));
        C2268221DjV.LIZ().LJJLIIIJLLLLLLLZ();
        InfiniDraftMobService.LIZ.LIZ(awemeDraft.LJJIJIL(), 0, enterFrom, null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[convertFromDraft] infini end: ");
        sb2.append(System.currentTimeMillis());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null) {
            nleString = infiniPackData.getNleString();
        }
        sb3.append(nleString);
        sb3.append("");
        StringBuilderCache.release(sb3);
        return creationData;
    }
}
