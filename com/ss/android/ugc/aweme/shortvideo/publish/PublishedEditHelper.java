package com.ss.android.ugc.aweme.shortvideo.publish;

import X.C0TQ4;
import X.C0TT4;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C3158014f;
import X.C416000GCt;
import X.C756580TfJ;
import X.C802830VUo;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.PublishDraftManager;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.property.EnterInfiniSafeSwitch;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.creative.ReportModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class PublishedEditHelper {
    public static final PublishedEditHelper LIZ = new PublishedEditHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(577));
    public static final Map<String, Record> LIZJ = new LinkedHashMap();
    public static boolean LIZLLL;

    public static final class Record {
        public final String awemeId;
        public final String creationId;
        public final boolean story;
        public final long timestamp;

        private Object[] getObjects() {
            return new Object[]{this.awemeId, this.creationId, Long.valueOf(this.timestamp), Boolean.valueOf(this.story)};
        }

        public final Record copy(String awemeId, String creationId, long j, boolean z) {
            Intrinsics.checkNotNullParameter(awemeId, "awemeId");
            Intrinsics.checkNotNullParameter(creationId, "creationId");
            return new Record(awemeId, creationId, j, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Record) {
                return CheckNpe.checkEqual(((Record) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("PublishedEditHelper$Record:%s,%s,%s,%s", getObjects());
        }

        public final String getAwemeId() {
            return this.awemeId;
        }

        public final String getCreationId() {
            return this.creationId;
        }

        public final boolean getStory() {
            return this.story;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public final boolean valid(long j) {
            if (this.awemeId.length() > 0 && this.creationId.length() > 0 && this.timestamp > 0) {
                if (j == 0 || C802830VUo.LIZ() - this.timestamp < j) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public Record(String awemeId, String creationId, long j, boolean z) {
            Intrinsics.checkNotNullParameter(awemeId, "awemeId");
            Intrinsics.checkNotNullParameter(creationId, "creationId");
            this.awemeId = awemeId;
            this.creationId = creationId;
            this.timestamp = j;
            this.story = z;
        }
    }

    public final synchronized void LIZLLL() {
        if (!LIZLLL) {
            LJI();
            LIZLLL = true;
        }
    }

    public static void LJI() {
        Sequence sequenceFilter;
        Sequence sequenceAsSequence;
        Sequence sequenceMapNotNull;
        String[] stringArray = ((Keva) LIZIZ.getValue()).getStringArray("records", null);
        if (stringArray != null && (sequenceAsSequence = ArraysKt___ArraysKt.asSequence(stringArray)) != null && (sequenceMapNotNull = SequencesKt___SequencesKt.mapNotNull(sequenceAsSequence, AFLambdaS362S0000000_9.get$arr$(368))) != null) {
            sequenceFilter = SequencesKt___SequencesKt.filter(sequenceMapNotNull, AFLambdaS362S0000000_9.get$arr$(369));
        } else {
            sequenceFilter = null;
        }
        Map<String, Record> map = LIZJ;
        synchronized (map) {
            ((LinkedHashMap) map).clear();
            if (sequenceFilter != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : sequenceFilter) {
                    linkedHashMap.put(((Record) obj).getAwemeId(), obj);
                }
                map.putAll(linkedHashMap);
            }
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PublishedEditHelper$readRepo$2(null), 2, null);
    }

    public static void LJII() {
        List<Record> list;
        Object objCreateFailure;
        Map<String, Record> map = LIZJ;
        synchronized (map) {
            list = CollectionsKt___CollectionsKt.toList(((LinkedHashMap) map).values());
        }
        LIZ.getClass();
        Keva keva = (Keva) LIZIZ.getValue();
        ArrayList arrayList = new ArrayList();
        for (Record record : list) {
            LIZ.getClass();
            if (record.valid(0L)) {
                try {
                    objCreateFailure = C2317371Fga.LIZIZ.toJson(record);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.pu.pub16", "tj", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                    arrayList.add(objCreateFailure);
                }
            }
        }
        keva.storeStringArray("records", (String[]) arrayList.toArray(new String[0]));
    }

    public final Record LIZJ(String str) {
        Record record;
        if (str == null) {
            return null;
        }
        LIZLLL();
        Map<String, Record> map = LIZJ;
        synchronized (map) {
            record = (Record) ((LinkedHashMap) map).get(str);
        }
        if (record != null) {
            LIZ.getClass();
            if (record.valid(SettingsManager.getInstance().getIntValue("deleted_aweme_max_edit_minutes", 30) * 60)) {
                return record;
            }
        }
        return null;
    }

    public final String LIZ(String str) {
        String str2 = null;
        if (str == null) {
            return null;
        }
        LIZLLL();
        Map<String, Record> map = LIZJ;
        synchronized (map) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                if (Intrinsics.areEqual(((Record) entry.getValue()).getCreationId(), str)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Set setKeySet = linkedHashMap.keySet();
            if (setKeySet != null) {
                str2 = (String) CollectionsKt___CollectionsKt.firstOrNull(setKeySet);
            }
        }
        return str2;
    }

    public static void LJ(CreateBaseAwemeResponse response, PublishModel publishModel) {
        CreateAwemeResponse createAwemeResponse;
        Aweme aweme;
        String aid;
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        DraftMonitorLog.LJIIJJI(publishModel.getCreationId());
        if (!(response instanceof CreateAwemeResponse) || (createAwemeResponse = (CreateAwemeResponse) response) == null || (aweme = createAwemeResponse.aweme) == null || aweme.getAwemeType() == 122 || (aid = aweme.getAid()) == null) {
            return;
        }
        Long lValueOf = Long.valueOf(aweme.getCreateTime());
        if (lValueOf.longValue() > 0) {
            jCurrentTimeMillis = lValueOf.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PublishedEditHelper$asyncAdd$1(new Record(aid, publishModel.getCreationId(), jCurrentTimeMillis, aweme.isStory()), null), 2, null);
    }

    @JvmStatic
    public static final C0TT4 LIZIZ(final AwemeDraft awemeDraft, boolean z, boolean z2) {
        if (awemeDraft == null || ((Number) AwemeDraftExtension.LJFF(7, awemeDraft).getFirst()).intValue() != 0 || awemeDraft.LJJIJIL() == 1060) {
            return null;
        }
        if (!awemeDraft.LLJILLL() && (EnterInfiniSafeSwitch.LIZ() & 64) != 0) {
            return null;
        }
        if (awemeDraft.LJLLILLLL() != null) {
            awemeDraft.LLLLLZIL(null);
            if (C416000GCt.LIZ()) {
                GlobalScope globalScope = GlobalScope.INSTANCE;
                C2268221DjV.LIZ().LJJIIZ();
                DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
                BuildersKt__Builders_commonKt.launch$default(globalScope, C756580TfJ.LIZIZ, null, new PublishedEditHelper$getEditAction$2$1(awemeDraft, null), 2, null);
            } else {
                C2268221DjV.LIZ().LJJIIZ();
                DraftServiceOld draftServiceOld2 = DraftServiceOld.LIZ;
                C756580TfJ.LIZ.execute(new Runnable() { // from class: X.0GCw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2268221DjV.LIZ().LJJIIZ();
                        DraftServiceOld.LIZ.LJ(DraftSaveFrom.REDPACKET_DELETE_REEDIT.getUniqueCode(), null, awemeDraft);
                        C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "redpacket", "updateDraft in reedit");
                    }
                });
            }
        }
        if (!awemeDraft.LLJILJILJ() || C3158014f.LIZ()) {
            if (z2) {
                PublishDraftManager.LIZ(awemeDraft.LJJIJIIJI());
            }
            return new C0TT4(awemeDraft, z);
        }
        return null;
    }

    @JvmStatic
    public static final boolean LJFF(Activity activity, String str, String shootWay, String enterFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Record recordLIZJ = LIZ.LIZJ(str);
        if (recordLIZJ != null) {
            C2268221DjV.LIZ().LJJIIZ();
            final AwemeDraft awemeDraftQueryDraft = DraftServiceOld.LIZ.queryDraft(recordLIZJ.getCreationId());
            if (awemeDraftQueryDraft != null) {
                if (awemeDraftQueryDraft.LJLLILLLL() != null) {
                    awemeDraftQueryDraft.LLLLLZIL(null);
                    if (C416000GCt.LIZ()) {
                        GlobalScope globalScope = GlobalScope.INSTANCE;
                        C2268221DjV.LIZ().LJJIIZ();
                        BuildersKt__Builders_commonKt.launch$default(globalScope, C756580TfJ.LIZIZ, null, new PublishedEditHelper$publishedDraftEdit$1$1$1(awemeDraftQueryDraft, null), 2, null);
                    } else {
                        C2268221DjV.LIZ().LJJIIZ();
                        C756580TfJ.LIZ.execute(new Runnable() { // from class: X.0GCx
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C2268221DjV.LIZ().LJJIIZ();
                                DraftServiceOld.LIZ.LJ(DraftSaveFrom.REDPACKET_DELETE_REEDIT.getUniqueCode(), null, awemeDraftQueryDraft);
                                C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "redpacket", "updateDraft in publishedDraftEdit");
                            }
                        });
                    }
                }
                ReportModel report = awemeDraftQueryDraft.LJJIJ().getReport();
                if (report != null) {
                    report.setShootWay(shootWay);
                }
                if (Intrinsics.areEqual(enterFrom, "re_edit_after_publish")) {
                    if (awemeDraftQueryDraft.LLJILLL() && awemeDraftQueryDraft.LJJIJIL() != 1055) {
                        PublishDraftManager.LIZ(awemeDraftQueryDraft.LJJIJIIJI());
                        if (!activity.isFinishing() && !activity.isDestroyed()) {
                            PublishDraftManager.LIZ(awemeDraftQueryDraft.LJJIJIIJI());
                            C2268221DjV.LIZ().LJJLL();
                            C0TQ4 c0tq4 = C0TQ4.LIZ;
                            awemeDraftQueryDraft.LLLLLLZ(57);
                            c0tq4.LIZIZ(activity, awemeDraftQueryDraft, new DraftLoadFrom(19, true), null, "re_edit_after_publish");
                            return true;
                        }
                    }
                    return false;
                }
                if (awemeDraftQueryDraft.LLJILJILJ() && !C3158014f.LIZ()) {
                    return false;
                }
                PublishDraftManager.LIZ(awemeDraftQueryDraft.LJJIJIIJI());
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    PublishDraftManager.LIZ(awemeDraftQueryDraft.LJJIJIIJI());
                    C2268221DjV.LIZ().LJJLL();
                    C0TQ4 c0tq42 = C0TQ4.LIZ;
                    awemeDraftQueryDraft.LLLLLLZ(57);
                    c0tq42.LIZIZ(activity, awemeDraftQueryDraft, new DraftLoadFrom(9, true), null, "re_edit_after_delete");
                    return true;
                }
            }
        }
        return false;
    }
}
