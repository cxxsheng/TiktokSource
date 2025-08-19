package com.ss.android.ugc.aweme.external;

import X.C01ZR;
import X.C02D8;
import X.C0GGK;
import X.C0HQ2;
import X.C0MDU;
import X.C0TT3;
import X.C0TT5;
import X.C0TT8;
import X.C0TTA;
import X.C0TTD;
import X.C197301121g;
import X.C1FEY;
import X.C2268221DjV;
import X.C2325508x8;
import X.C416000GCt;
import X.C426060GgT;
import X.C426320Ggt;
import X.C426890Gho;
import X.C427270GiQ;
import X.C427920GjT;
import X.C701980RYr;
import X.C702560RaN;
import X.C702680RaZ;
import X.C706770RhA;
import X.C749730TMi;
import X.C750130TNw;
import X.C751210TSa;
import X.C751220TSb;
import X.C751370TSq;
import X.C756580TfJ;
import X.C757470Tgk;
import X.C757880ThP;
import X.InterfaceC730080Sdf;
import X.InterfaceC744940T3x;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.draft.DraftFileUtils;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.external.AVDraftServiceImpl;
import com.ss.android.ugc.aweme.images.HDRInfo;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageFilterInfo;
import com.ss.android.ugc.aweme.images.ImageStickerInfo;
import com.ss.android.ugc.aweme.images.OriginalImageInfo;
import com.ss.android.ugc.aweme.images.PreviewImageInfo;
import com.ss.android.ugc.aweme.property.CreationEditSavePrivateText;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.services.effect.IEffectService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.services.external.draft.FunExtKt;
import com.ss.android.ugc.aweme.services.external.draft.IDraftDeleteService;
import com.ss.android.ugc.aweme.services.external.draft.IDraftQueryService;
import com.ss.android.ugc.aweme.services.external.draft.IDraftSaveService;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequestKt;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.tools.draft.database.DraftDatabaseService;
import com.ss.android.ugc.aweme.tools.draft.monitor.DraftDBLog;
import com.ss.android.ugc.aweme.tools.draft.security.fragment.XBizLocalCheckFragment;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.feedback.DraftFeedbackHelper;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransScanerKt;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.live.LiveModel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS113S1000000_18;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS97S1300000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.android.HandlerDispatcher;
import org.json.JSONArray;

/* loaded from: classes11.dex */
public final class AVDraftServiceImpl implements IAVDraftService {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.external.AVDraftServiceImpl", f = "AVDraftServiceImpl.kt", i = {}, l = {519}, m = "getCover", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.external.AVDraftServiceImpl$getCover$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public static final class C2430831 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C2430831(Continuation<? super C2430831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AVDraftServiceImpl.this.getCover(null, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final void checkDraftEntranceNeedShow() {
    }

    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftService
    public final IDraftDeleteService getDeleteService() {
        return C0GGK.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftService
    public final IDraftQueryService getQueryService() {
        return C0GGK.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftService
    public final IDraftSaveService getSaveService() {
        return C0GGK.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final PublishCallback getXBizFragmentPublishMonitor() {
        return XBizLocalCheckFragment.PublishMonitor.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final void checkDraftEntranceActuallyShow() {
        Lazy lazy = DraftMobUtils.LIZ;
        CreativeMonitorExperiment.LJ("draft_entrance_actually_show");
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final ExecutorService executor() {
        ExecutorService executorService = C756580TfJ.LIZ;
        return C756580TfJ.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final String getCheckDraftEntranceActuallyShowUid() {
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        return DraftServiceOld.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final String getCheckDraftEntranceNeedShowUid() {
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        return DraftServiceOld.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final IDraftDataWatcher getDataWatcher() {
        return DraftServiceOld.LIZ.getDataWatcher();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final String getDBCreationTime() {
        return DraftDBLog.LIZIZ(DraftDBLog.LIZ, DraftDBLog.LIZLLL().getLong("short_creation_time", -1L));
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final String getDraftPublishContent() {
        DraftDBLog draftDBLog = DraftDBLog.LIZ;
        String string = ((Keva) DraftDBLog.LIZLLL.getValue()).getString("publish_draft_key", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final String getReadableDBPath() {
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        C427270GiQ.LIZ.getClass();
        return ((C751210TSa) C427270GiQ.LIZ()).LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final String getUploadDraftInfo() {
        String string = ((Keva) DraftFeedbackHelper.LIZJ.getValue()).getString("creation_id", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final int queryMyDraftListCountForMob() {
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        C427270GiQ.LIZ.getClass();
        return ((C751210TSa) C427270GiQ.LIZ()).LJJI();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final Pair<Integer, Long> getDraftCountAndStorageSize() {
        List<AwemeDraft> listQueryDraftList = queryDraftList(false);
        int size = listQueryDraftList.size();
        C426890Gho.LIZIZ(listQueryDraftList);
        Iterator<T> it = listQueryDraftList.iterator();
        long jLIZJ = 0;
        while (it.hasNext()) {
            jLIZJ += ((BriefAwemeDraft) it.next()).LIZJ();
        }
        return new Pair<>(Integer.valueOf(size), Long.valueOf(jLIZJ));
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final AwemeDraft queryFirstNormalDraft() {
        final ArrayList<String> publishingDraftKey = PublishScheduler.getPublishingDraftKey();
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        new Object() { // from class: X.0JY5
        };
        C427270GiQ.LIZ.getClass();
        BriefAwemeDraft briefAwemeDraftLJFF = ((DraftDatabaseService) C427270GiQ.LIZIZ()).LJFF();
        if (briefAwemeDraftLJFF != null) {
            return C426060GgT.LIZIZ(briefAwemeDraftLJFF);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final int queryMyVisibleDraftCount() {
        if (C416000GCt.LIZ()) {
            return C0GGK.LIZJ.queryVisibleDrafts(AwemeDraft.class, RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(116))).size();
        }
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        C427270GiQ.LIZ.getClass();
        return ((ArrayList) ((DraftDatabaseService) C427270GiQ.LIZIZ()).LJII(null)).size();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final String getDraftLifeCycle() {
        boolean z;
        String string;
        String str = "";
        String string2 = ((Keva) DraftFeedbackHelper.LIZJ.getValue()).getString("creation_id", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (string2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "";
        }
        try {
            String[] strArr = (String[]) C2325508x8.LIZ(string2, String[].class);
            Intrinsics.checkNotNull(strArr);
            String string3 = "";
            for (String str2 : strArr) {
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(string3);
                    Lazy lazy = DraftMonitorLog.LJ;
                    if (str2 == null) {
                        string = "";
                    } else {
                        string = DraftMonitorLog.LJIIIZ().getString(str2, "");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    sb.append(string);
                    sb.append('#');
                    string3 = sb.toString();
                } catch (Throwable th) {
                    th = th;
                    str = string3;
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ext.avd", "gdrlifcy", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return str;
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return string3;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final String getDBEventAsJSON() {
        Object objCreateFailure;
        BufferedReader bufferedReader;
        DraftDBLog draftDBLog = DraftDBLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        Throwable th = null;
        sb.append(C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(null));
        sb.append("draft_db_journey.log");
        String strRelease = StringBuilderCache.release(sb);
        ArrayList arrayList = new ArrayList();
        if (FileHelper.LIZ(strRelease)) {
            ArrayList arrayList2 = new ArrayList();
            try {
                File file = new File(strRelease);
                Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), Charsets.UTF_8);
                if (inputStreamReader instanceof BufferedReader) {
                    bufferedReader = (BufferedReader) inputStreamReader;
                } else {
                    bufferedReader = new BufferedReader(inputStreamReader, 8192);
                }
                try {
                    int i = 0;
                    for (String str : CollectionsKt___CollectionsKt.reversed(SequencesKt___SequencesKt.toList(TextStreamsKt.lineSequence(bufferedReader)))) {
                        if (i < 400) {
                            arrayList2.add(str);
                            i++;
                        }
                    }
                    CloseableKt.closeFinally(bufferedReader, null);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } finally {
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.dr.mon.dra31", "glatdbl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("check original log file please. get latest log error: ");
                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                arrayList2.add(StringBuilderCache.release(sb2));
            }
            arrayList.addAll(CollectionsKt___CollectionsKt.reversed(arrayList2));
        }
        String strLIZJ = C2325508x8.LIZJ(arrayList);
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "toJson(...)");
        return strLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final void consumeReShootGuideIfAny(String str) {
        ThreadExtensionKt.LIZLLL(1500L, new ALambdaS113S1000000_18(str, 1));
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final Observable<String> copyDrafts(final int i) {
        Observable<String> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0GHP
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<String> it) throws Throwable {
                Intrinsics.checkNotNullParameter(it, "it");
                List<AwemeDraft> listLIZIZ = DraftServiceOld.LIZ.LIZIZ(false, false);
                InterfaceC730080Sdf interfaceC730080SdfLJJIJL = C2268221DjV.LIZ().LJJIJL();
                int size = listLIZIZ.size();
                for (int i2 = 0; i2 < size; i2++) {
                    AwemeDraft awemeDraft = listLIZIZ.get(i2);
                    String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), awemeDraft);
                    String strLJJIII = awemeDraft.LJJIII();
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
                    String strLIZIZ = interfaceC730080SdfLJJIJL.LIZIZ(strLJJIII, null);
                    for (int i3 = 0; i3 < i; i3++) {
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        Intrinsics.checkNotNull(json);
                        String strReplace$default = StringsKt__StringsJVMKt.replace$default(json, strLJJIII, string, false, 4, (Object) null);
                        String strLIZIZ2 = interfaceC730080SdfLJJIJL.LIZIZ(string, null);
                        AwemeDraft awemeDraft2 = (AwemeDraft) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), strReplace$default, AwemeDraft.class);
                        FileUtils.LJ(strLIZIZ, strLIZIZ2);
                        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
                        DraftSaveFrom draftSaveFrom = DraftSaveFrom.COPY;
                        Intrinsics.checkNotNull(awemeDraft2);
                        draftServiceOld.LJJ(draftSaveFrom, awemeDraft2, false, null);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((i * i2) + i3);
                        sb.append(" / ");
                        sb.append(listLIZIZ.size() * i);
                        it.onNext(StringBuilderCache.release(sb));
                    }
                }
                it.onComplete();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final void setCheckDraftEntranceActuallyShowUid(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        DraftServiceOld.LIZJ = value;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final void setCheckDraftEntranceNeedShowUid(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        DraftServiceOld.LIZIZ = value;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.external.AVDraftServiceImpl$queryDraftListAsync$1", f = "AVDraftServiceImpl.kt", i = {}, l = {193}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.external.AVDraftServiceImpl$queryDraftListAsync$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2430841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $includingPublishing;
        public final /* synthetic */ Function1<List<? extends AwemeDraft>, Unit> $result;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2430841(boolean z, Function1<? super List<? extends AwemeDraft>, Unit> function1, Continuation<? super C2430841> continuation) {
            super(2, continuation);
            this.$includingPublishing = z;
            this.$result = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AVDraftServiceImpl.this.new C2430841(this.$includingPublishing, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.external.AVDraftServiceImpl$queryDraftListAsync$1$1", f = "AVDraftServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.external.AVDraftServiceImpl$queryDraftListAsync$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ List<AwemeDraft> $list;
            public final /* synthetic */ Function1<List<? extends AwemeDraft>, Unit> $result;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C02401(Function1<? super List<? extends AwemeDraft>, Unit> function1, List<? extends AwemeDraft> list, Continuation<? super C02401> continuation) {
                super(2, continuation);
                this.$result = function1;
                this.$list = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02401(this.$result, this.$list, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$result.invoke(this.$list);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                List<AwemeDraft> listQueryDraftList = AVDraftServiceImpl.this.queryDraftList(this.$includingPublishing);
                HandlerDispatcher handlerDispatcher = C0MDU.LIZ;
                C02401 c02401 = new C02401(this.$result, listQueryDraftList, null);
                this.label = 1;
                if (BuildersKt.withContext(handlerDispatcher, c02401, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.external.AVDraftServiceImpl$queryFirstNormalDraftAsync$1", f = "AVDraftServiceImpl.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.external.AVDraftServiceImpl$queryFirstNormalDraftAsync$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2430851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<AwemeDraft, Unit> $result;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2430851(Function1<? super AwemeDraft, Unit> function1, Continuation<? super C2430851> continuation) {
            super(2, continuation);
            this.$result = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AVDraftServiceImpl.this.new C2430851(this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.external.AVDraftServiceImpl$queryFirstNormalDraftAsync$1$1", f = "AVDraftServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.external.AVDraftServiceImpl$queryFirstNormalDraftAsync$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ AwemeDraft $awemeDraft;
            public final /* synthetic */ Function1<AwemeDraft, Unit> $result;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C02411(Function1<? super AwemeDraft, Unit> function1, AwemeDraft awemeDraft, Continuation<? super C02411> continuation) {
                super(2, continuation);
                this.$result = function1;
                this.$awemeDraft = awemeDraft;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02411(this.$result, this.$awemeDraft, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$result.invoke(this.$awemeDraft);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                AwemeDraft awemeDraftQueryFirstNormalDraft = AVDraftServiceImpl.this.queryFirstNormalDraft();
                HandlerDispatcher handlerDispatcher = C0MDU.LIZ;
                C02411 c02411 = new C02411(this.$result, awemeDraftQueryFirstNormalDraft, null);
                this.label = 1;
                if (BuildersKt.withContext(handlerDispatcher, c02411, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final List<AwemeDraft> queryDraftList(boolean z) {
        ArrayList<String> publishingDraftKey = PublishScheduler.getPublishingDraftKey();
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        C751220TSb c751220TSb = new C751220TSb(publishingDraftKey, z);
        C427270GiQ.LIZ.getClass();
        return ((C751210TSa) C427270GiQ.LIZ()).LJJIFFI(c751220TSb);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final void queryFirstNormalDraftAsync(Function1<? super AwemeDraft, Unit> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C2430851(result, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final List<Integer> queryUserDraftCounts(boolean z) {
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        C427270GiQ.LIZ.getClass();
        return ((C751210TSa) C427270GiQ.LIZ()).LJJ(z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final void recoverDraft(String tos) {
        Intrinsics.checkNotNullParameter(tos, "tos");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS97S1300000_30(new Ref.ObjectRef(), (Ref.ObjectRef<ProgressDialog>) ActivityStack.getTopActivity(), (Activity) this, (AVDraftServiceImpl) tos, (String) 6));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.external.AVDraftServiceImpl$updateDraft$1", f = "AVDraftServiceImpl.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.external.AVDraftServiceImpl$updateDraft$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public static final class C2430871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends AwemeDraft>>, Object> {
        public final /* synthetic */ AwemeDraft $draft;
        public final /* synthetic */ DraftSaveFrom $scene;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430871(AwemeDraft awemeDraft, DraftSaveFrom draftSaveFrom, Continuation<? super C2430871> continuation) {
            super(2, continuation);
            this.$draft = awemeDraft;
            this.$scene = draftSaveFrom;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AVDraftServiceImpl.this.new C2430871(this.$draft, this.$scene, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends AwemeDraft>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objMo961updateDraft0E7RQCE;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objMo961updateDraft0E7RQCE = ((Result) obj).m1875unboximpl();
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                AVDraftServiceImpl.this.getClass();
                DraftSaveService draftSaveService = C0GGK.LIZIZ;
                AwemeDraft awemeDraft = this.$draft;
                SaveRequest saveRequestSave = SaveRequestKt.save(this.$scene, AFLambdaS362S0000000_9.get$arr$(119));
                this.label = 1;
                objMo961updateDraft0E7RQCE = draftSaveService.mo961updateDraft0E7RQCE(awemeDraft, saveRequestSave, this);
                if (objMo961updateDraft0E7RQCE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Result.m1865boximpl(objMo961updateDraft0E7RQCE);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final void attachXbizFragment(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        XBizLocalCheckFragment xBizLocalCheckFragment = null;
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().enableXBizLocalCheck()) {
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("Creation.XBizLocalCheckFragment");
            if (fragmentFindFragmentByTag instanceof XBizLocalCheckFragment) {
                xBizLocalCheckFragment = (XBizLocalCheckFragment) fragmentFindFragmentByTag;
            }
            XBizLocalCheckFragment.c = xBizLocalCheckFragment;
            if (xBizLocalCheckFragment == null) {
                XBizLocalCheckFragment.c = new XBizLocalCheckFragment();
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                XBizLocalCheckFragment xBizLocalCheckFragment2 = XBizLocalCheckFragment.c;
                Intrinsics.checkNotNull(xBizLocalCheckFragment2);
                fragmentTransactionBeginTransaction.add(R.id.y_u_res_0x7f0aa511, xBizLocalCheckFragment2, "Creation.XBizLocalCheckFragment");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final int queryVisibleDraftCount(boolean z) {
        if (z) {
            if (C416000GCt.LIZ()) {
                return C0GGK.LIZJ.queryVisibleDrafts(BriefAwemeDraft.class, RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(117))).size();
            }
            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
            C427270GiQ.LIZ.getClass();
            return ((ArrayList) ((DraftDatabaseService) C427270GiQ.LIZIZ()).LJII(null)).size();
        }
        DraftServiceOld draftServiceOld2 = DraftServiceOld.LIZ;
        C427270GiQ.LIZ.getClass();
        return ((C751210TSa) C427270GiQ.LIZ()).LJJI();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.external.AVDraftServiceImpl$saveDraftForLocalFile$1", f = "AVDraftServiceImpl.kt", i = {1, 2}, l = {144, 542, 548}, m = "invokeSuspend", n = {"$this$onComplete$iv", "$this$onError$iv"}, s = {"L$0", "L$0"})
    /* renamed from: com.ss.android.ugc.aweme.external.AVDraftServiceImpl$saveDraftForLocalFile$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public static final class C2430861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IDraftSaveCallback $listener;
        public final /* synthetic */ VideoPublishEditModel $model;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430861(VideoPublishEditModel videoPublishEditModel, IDraftSaveCallback iDraftSaveCallback, Continuation<? super C2430861> continuation) {
            super(2, continuation);
            this.$model = videoPublishEditModel;
            this.$listener = iDraftSaveCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2430861(this.$model, this.$listener, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r9.label
                r7 = 3
                r3 = 2
                r8 = 1
                r5 = 0
                if (r0 == 0) goto L18
                if (r0 == r8) goto L3d
                if (r0 == r3) goto L62
                if (r0 != r7) goto L81
                kotlin.ResultKt.throwOnFailure(r10)
            L15:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L18:
                kotlin.ResultKt.throwOnFailure(r10)
                X.0Tsv r0 = X.C2268221DjV.LIZ()
                r0.LJJLIIIJL()
                com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r4 = X.C0GGK.LIZIZ
                com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r2 = r9.$model
                com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r1 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.LIVE
                r0 = 118(0x76, float:1.65E-43)
                kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
                kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r0
                com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.visibleSave(r1, r0)
                r9.label = r8
                java.lang.Object r4 = r4.mo960saveDraft0E7RQCE(r2, r0, r9)
                if (r4 != r6) goto L46
                return r6
            L3d:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlin.Result r10 = (kotlin.Result) r10
                java.lang.Object r4 = r10.m1875unboximpl()
            L46:
                kotlinx.coroutines.android.HandlerDispatcher r2 = X.C0MDU.LIZ
                com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback r1 = r9.$listener
                boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
                if (r0 != 0) goto L67
                if (r4 == 0) goto L67
                com.ss.android.ugc.aweme.external.AVDraftServiceImpl$saveDraftForLocalFile$1$invokeSuspend$$inlined$onComplete$1 r0 = new com.ss.android.ugc.aweme.external.AVDraftServiceImpl$saveDraftForLocalFile$1$invokeSuspend$$inlined$onComplete$1
                r0.<init>(r4, r5, r1)
                r9.L$0 = r4
                r9.label = r3
                java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r0, r9)
                if (r0 != r6) goto L67
                return r6
            L62:
                java.lang.Object r4 = r9.L$0
                kotlin.ResultKt.throwOnFailure(r10)
            L67:
                kotlinx.coroutines.android.HandlerDispatcher r3 = X.C0MDU.LIZ
                com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback r2 = r9.$listener
                java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r4)
                if (r1 == 0) goto L15
                com.ss.android.ugc.aweme.external.AVDraftServiceImpl$saveDraftForLocalFile$1$invokeSuspend$$inlined$onError$1 r0 = new com.ss.android.ugc.aweme.external.AVDraftServiceImpl$saveDraftForLocalFile$1$invokeSuspend$$inlined$onError$1
                r0.<init>(r1, r5, r2)
                r9.L$0 = r4
                r9.label = r7
                java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r0, r9)
                if (r0 != r6) goto L15
                return r6
            L81:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.external.AVDraftServiceImpl.C2430861.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final void restoreFeedbackDraft(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Feedback] restore: ");
        sb.append(path);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        File file = C757880ThP.LIZ;
        File fileResolve = FilesKt__UtilsKt.resolve(C757880ThP.LIZ, "unzip");
        if (fileResolve.isDirectory()) {
            FilesKt__UtilsKt.deleteRecursively(fileResolve);
        }
        fileResolve.mkdirs();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[Feedback] unzip: ");
        sb2.append(path);
        sb2.append(" -> ");
        sb2.append(fileResolve);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
        C0HQ2.LIZLLL(new File(path), fileResolve);
        Object objFromJson = GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), FilesKt__FileReadWriteKt.readText$default(FilesKt__UtilsKt.resolve(fileResolve, "mapping.json"), null, 1, null), new TypeToken<Map<String, ? extends String>>() { // from class: X.088x
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            File fileResolve2 = FilesKt__UtilsKt.resolve(fileResolve, str);
            if (fileResolve2.isDirectory()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[Feedback] restore dir: ");
                sb3.append(C427920GjT.LIZ(fileResolve2));
                sb3.append(" -> ");
                sb3.append(FileExtKt.LIZ(str2));
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
                DraftFileUtils.LIZIZ(C427920GjT.LIZ(fileResolve2), FileExtKt.LIZ(str2));
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[Feedback] restore file: ");
                sb4.append(fileResolve2.getAbsolutePath());
                sb4.append(" -> ");
                sb4.append(str2);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb4));
                DraftFileUtils.LIZJ(fileResolve2.getAbsolutePath(), str2);
            }
        }
        DraftMonitorLog.LIZIZ("[Feedback] save db");
        Iterator it = ((ArrayList) C01ZR.LIZLLL(new JSONArray(FilesKt__FileReadWriteKt.readText$default(FilesKt__UtilsKt.resolve(fileResolve, "db.json"), null, 1, null)))).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
            Map<String, ?> map = (Map) next;
            Intrinsics.checkNotNullParameter(map, "map");
            C427270GiQ.LIZ.getClass();
            ((C751210TSa) C427270GiQ.LIZ()).LJJIJIIJI(map);
        }
        FileUtils.LJIJI(path);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final String packFiles(String dir, List<? extends Pair<? extends File, String>> filePathEntries) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(filePathEntries, "filePathEntries");
        return C757880ThP.LIZLLL(dir, filePathEntries);
    }

    public static boolean LIZ(ImageEditBean imageEditBean, String str) {
        if (!Intrinsics.areEqual(imageEditBean.getOriginalImageInfo().getFilePath(), str) && !Intrinsics.areEqual(imageEditBean.getOriginalImageInfo().getOriginFilePath(), str)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final void debugXBizLocalCheckDialog(Context context, Function1<? super Function1<? super List<String>, Unit>, Unit> dataLoader) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataLoader, "dataLoader");
        XBizLocalCheckFragment.PublishSuccessCheckDialog.Companion.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new XBizLocalCheckFragment.PublishSuccessCheckDialog(context, null, null, true, dataLoader));
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final void loadAwemeDraftThumbCover(AwemeDraft draft, IEffectService.OnVideoCoverCallback callback) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AwemeDraftExtension.LJJI(draft, C706770RhA.LJIIIZ(C2268221DjV.LIZIZ()) / 3, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final void queryDraftListAsync(boolean z, Function1<? super List<? extends AwemeDraft>, Unit> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C2430841(z, result, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final boolean isDraftTransQRCode(Activity context, String content) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        Lazy lazy = DraftTransManager.LIZ;
        String DRAFT_DIR_NEW = C1FEY.LJ;
        Intrinsics.checkNotNullExpressionValue(DRAFT_DIR_NEW, "DRAFT_DIR_NEW");
        DraftTransManager.LIZJ(DRAFT_DIR_NEW, C2268221DjV.LIZ().LIZ().getFileProvider().LJ("DraftTrans"));
        return DraftTransScanerKt.LIZ(content, new WeakReference(context));
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    @Deprecated(message = "已废弃即将下线，勿用。有强需求请联系qiubo.chel")
    public final boolean updateDraft(DraftSaveFrom scene, AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (awemeDraft == null) {
            return false;
        }
        if (C416000GCt.LIZ()) {
            Result result = (Result) FunExtKt.syncGet(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new C2430871(awemeDraft, scene, null));
            if (result == null) {
                return false;
            }
            return Result.m1873isSuccessimpl(result.m1875unboximpl());
        }
        return DraftServiceOld.LIZ.LJ(scene.getUniqueCode(), null, awemeDraft);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getCover(com.ss.android.ugc.aweme.draft.model.AwemeDraft r6, kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.external.AVDraftServiceImpl.C2430831
            if (r0 == 0) goto L35
            r4 = r7
            com.ss.android.ugc.aweme.external.AVDraftServiceImpl$getCover$1 r4 = (com.ss.android.ugc.aweme.external.AVDraftServiceImpl.C2430831) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L35
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L29
            if (r1 != r0) goto L3d
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            X.0Gfx r3 = (X.AbstractC425740Gfx) r3
            if (r3 == 0) goto L3b
            java.lang.String r0 = r3.LIZ
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.label = r0
            java.lang.Object r3 = com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt.LIZ(r6, r4)
            if (r3 != r2) goto L22
            return r2
        L35:
            com.ss.android.ugc.aweme.external.AVDraftServiceImpl$getCover$1 r4 = new com.ss.android.ugc.aweme.external.AVDraftServiceImpl$getCover$1
            r4.<init>(r7)
            goto L12
        L3b:
            r0 = 0
            return r0
        L3d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.external.AVDraftServiceImpl.getCover(com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[LOOP:0: B:8:0x0018->B:29:?, LOOP_END, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.draft.model.AwemeDraft queryDraft(int r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = 1
            if (r9 == r0) goto L58
            r0 = 2
            r6 = 0
            if (r9 == r0) goto Ld
            return r6
        Ld:
            com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld r1 = com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld.LIZ
            r0 = 0
            java.util.List r0 = r1.LIZIZ(r0, r0)
            java.util.Iterator r7 = r0.iterator()
        L18:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L55
            java.lang.Object r5 = r7.next()
            r0 = r5
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r0
            java.lang.String r2 = r0.LJLJJLL()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L4c
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L3d
            r1.<init>(r2)     // Catch: org.json.JSONException -> L3d
            java.lang.String r0 = "mPoiRateId"
            java.lang.String r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r1, r0)     // Catch: org.json.JSONException -> L3d
            if (r0 != 0) goto L4e
            goto L4c
        L3d:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ext.avd"
            java.lang.String r0 = "gpoiratid"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L4c:
            java.lang.String r0 = ""
        L4e:
            boolean r0 = android.text.TextUtils.equals(r10, r0)
            if (r0 == 0) goto L18
            r6 = r5
        L55:
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r6 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r6
            return r6
        L58:
            com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld r0 = com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld.LIZ
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r0 = r0.queryDraft(r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.external.AVDraftServiceImpl.queryDraft(int, java.lang.String):com.ss.android.ugc.aweme.draft.model.AwemeDraft");
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final void deleteDraft(int i, AwemeDraft draft, String source) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[deleteDraft]: creation id = ");
        sb.append(draft.LJJIII());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        if (i == 2) {
            DraftServiceOld.LIZ.LIZJ(draft, "poi_rate", true, true);
        } else {
            DraftServiceOld.LIZ.LIZJ(draft, source, true, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final void deleteImage(final String str, final String imagePath, final Function1<? super Integer, Unit> deleteResult) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(deleteResult, "deleteResult");
        if (str != null && str.length() != 0) {
            ExecutorService executorService = C756580TfJ.LIZ;
            C756580TfJ.LIZ.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.external.AVDraftServiceImpl.deleteImage.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<ImageEditBean> imageAlbumItems;
                    AwemeDraft awemeDraftQueryDraft = AVDraftServiceImpl.this.queryDraft(1, str);
                    if (awemeDraftQueryDraft == null) {
                        deleteResult.invoke(2);
                        return;
                    }
                    ImageAlbumData imageAlbumDataLJJL = awemeDraftQueryDraft.LJJL();
                    List<ImageEditBean> imageAlbumItems2 = null;
                    if (imageAlbumDataLJJL != null && (imageAlbumItems = imageAlbumDataLJJL.getImageAlbumItems()) != null && !imageAlbumItems.isEmpty()) {
                        ImageAlbumData imageAlbumDataLJJL2 = awemeDraftQueryDraft.LJJL();
                        if (imageAlbumDataLJJL2 != null) {
                            imageAlbumItems2 = imageAlbumDataLJJL2.getImageAlbumItems();
                        }
                        AVDraftServiceImpl aVDraftServiceImpl = AVDraftServiceImpl.this;
                        String str2 = imagePath;
                        if (TypeIntrinsics.isMutableList(imageAlbumItems2) && C197301121g.LIZIZ(imageAlbumItems2, new ALambdaS142S1100000_17(aVDraftServiceImpl, str2, 3))) {
                            AVDraftServiceImpl.this.updateDraft(DraftSaveFrom.DELETE_IMAGE, awemeDraftQueryDraft);
                            deleteResult.invoke(0);
                            return;
                        } else {
                            deleteResult.invoke(4);
                            return;
                        }
                    }
                    deleteResult.invoke(3);
                }
            });
        } else {
            deleteResult.invoke(1);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final File copyLocalMusicToDraftSync(String str, String srcFile, String name) {
        Intrinsics.checkNotNullParameter(srcFile, "srcFile");
        Intrinsics.checkNotNullParameter(name, "name");
        InterfaceC730080Sdf interfaceC730080SdfLJJIJL = C2268221DjV.LIZ().LJJIJL();
        DraftResourceType draftResourceType = DraftResourceType.LOCAL_MUSIC;
        String strLIZIZ = interfaceC730080SdfLJJIJL.LIZIZ(str, draftResourceType);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZIZ);
        sb.append(File.separatorChar);
        sb.append(name);
        if (FileUtils.LIZJ(StringBuilderCache.release(sb))) {
            return new File(strLIZIZ, name);
        }
        return C2268221DjV.LIZ().LJLL().LJ(str).LIZJ(srcFile, name, draftResourceType);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final void saveDraftForLocalFile(String path, Intent extras, IDraftSaveCallback iDraftSaveCallback) {
        ChallengeCenter challengeCenter;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(extras, "extras");
        VideoPublishEditModel videoPublishEditModel = new VideoPublishEditModel();
        extras.putExtra("creation_id", UUID.randomUUID().toString());
        extras.putExtra("shoot_way", extras.getStringExtra("shoot_way"));
        videoPublishEditModel.setEditContextModel(C702560RaN.LIZIZ(extras));
        videoPublishEditModel.setEditReportModel(C702680RaZ.LIZIZ(extras));
        videoPublishEditModel.musicId = extras.getStringExtra("id");
        videoPublishEditModel.setCreationParamsConfig((CreationParamsConfig) extras.getSerializableExtra("creation_params_config"));
        if (extras.getParcelableExtra("challenge_center") != null) {
            challengeCenter = (ChallengeCenter) extras.getParcelableExtra("challenge_center");
        } else {
            challengeCenter = new ChallengeCenter();
        }
        videoPublishEditModel.setChallengeCenter(challengeCenter);
        videoPublishEditModel.setCommerceModel((CommerceModel) extras.getSerializableExtra("EXTRA_PUBLISH_COMMERCE_MODEL"));
        videoPublishEditModel.setPropCardPosition(extras.getIntExtra("extra_prop_card_position", 1));
        Serializable serializableExtra = extras.getSerializableExtra("challenge");
        if (serializableExtra instanceof AVChallenge) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(serializableExtra);
            videoPublishEditModel.setChallenges(arrayList);
        } else {
            videoPublishEditModel.setChallenges((List) serializableExtra);
        }
        C750130TNw.LIZ(videoPublishEditModel);
        if (extras.hasExtra("edit_page_insert_prop")) {
            videoPublishEditModel.setEditInsertPropParam((EditInsertPropParam) extras.getParcelableExtra("edit_page_insert_prop"));
        }
        videoPublishEditModel.getEditContextModel().setOriginal(0);
        EditImportModel origin = videoPublishEditModel.getEditImportModel();
        Intrinsics.checkNotNullParameter(origin, "origin");
        origin.setFastImport(true);
        origin.setFastImportForLog(true);
        origin.setFastImportResolution(C02D8.LIZ());
        origin.setVideoCount(1);
        origin.setFromCut(true);
        videoPublishEditModel.setEditImportModel(origin);
        VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(path);
        if (videoFileInfo != null) {
            VideoFileInfo videoFileInfoLJIIJ = EditPageModelExtension.LJIIJ(videoFileInfo);
            EditVideoSegment editVideoSegment = new EditVideoSegment(path, null, videoFileInfoLJIIJ);
            editVideoSegment.setVideoCutInfo(new VideoCutInfo(0L, editVideoSegment.getVideoFileInfo().getDuration(), 1.0f, 0));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(editVideoSegment);
            videoPublishEditModel.setPreviewInfo(new C701980RYr(C2268221DjV.LIZ().LJIJJ().getVideoWidth(), C2268221DjV.LIZ().LJIJJ().getVideoHeight(), 12).LIZ(arrayList2));
            videoPublishEditModel.setVideoLength((int) videoFileInfoLJIIJ.getDuration());
            videoPublishEditModel.videoWidth();
            ArrayList<ImportVideoInfo> arrayList3 = new ArrayList<>();
            arrayList3.add(C751370TSq.LIZ(videoFileInfo, path));
            videoPublishEditModel.importInfoList = arrayList3;
            videoPublishEditModel.mDir = C1FEY.LIZ;
            Workspace workspaceLIZ = C749730TMi.LIZ(videoPublishEditModel);
            videoPublishEditModel.mOutputFile = workspaceLIZ.NR().getPath();
            videoPublishEditModel.mEncodedAudioOutputFile = workspaceLIZ.KR().getPath();
            videoPublishEditModel.mParallelUploadOutputFile = workspaceLIZ.Qn().getPath();
            videoPublishEditModel.voiceVolume = 0.5f;
            videoPublishEditModel.getEditContextModel().setShootMode(-1);
            videoPublishEditModel.getEditDuetModel().setDuetItemId(null);
            videoPublishEditModel.setNewVersion(3);
            videoPublishEditModel.generateVideoCoverPath(videoPublishEditModel.getEditContextModel().getCreationId());
        }
        LiveModel liveModel = (LiveModel) extras.getSerializableExtra("live_publish_model");
        if (liveModel != null) {
            videoPublishEditModel.livePublishModel = liveModel;
            videoPublishEditModel.getPublishModel().setText(liveModel.getTitle());
            C750130TNw.LJI(videoPublishEditModel);
            String liveType = liveModel.getLiveType();
            if (Intrinsics.areEqual(liveType, EnterInfiniBlockUtil.LIVE_BACK_RECORD)) {
                videoPublishEditModel.setDraftType(20);
            } else if (Intrinsics.areEqual(liveType, EnterInfiniBlockUtil.LIVE_HIGHLIGHT)) {
                videoPublishEditModel.setDraftType(13);
            } else {
                videoPublishEditModel.setDraftType(14);
            }
            if (!TextUtils.isEmpty(liveModel.getPublicMissionParam())) {
                String publicMissionParam = liveModel.getPublicMissionParam();
                PublishModel publishModel = videoPublishEditModel.getPublishModel();
                Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
                C757470Tgk.LIZJ(publicMissionParam, publishModel);
                C757470Tgk.LIZ(videoPublishEditModel, liveModel.getPublicMissionParam());
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[saveDraftForLocalFile]: save draft creation id = ");
        sb.append(videoPublishEditModel.getEditContextModel().getCreationId());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        if (!C416000GCt.LIZ()) {
            AwemeDraft awemeDraftLIZLLL = C750130TNw.LIZLLL(videoPublishEditModel);
            Intrinsics.checkNotNullExpressionValue(awemeDraftLIZLLL, "convertToDraft(...)");
            awemeDraftLIZLLL.LJIIJ(System.currentTimeMillis());
            DraftServiceOld.LIZ.LJIJJLI(false, new C426320Ggt<>(DraftSaveFrom.LIVE, awemeDraftLIZLLL, videoPublishEditModel, DraftVisibility.VISIBLE), iDraftSaveCallback);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new C2430861(videoPublishEditModel, iDraftSaveCallback, null), 2, null);
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [X.0TSr] */
    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final View tryGetReshootGuideAfterPublish(Activity activity, Object obj, boolean z, String enterFrom) {
        String str;
        InterfaceC744940T3x interfaceC744940T3xD0;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C0TT3.LIZ.getClass();
        C0TTA c0tta = C0TT3.LIZIZ;
        if (c0tta != null) {
            C0TT3.LIZIZ = null;
            c0tta.hide();
        }
        C0TT5 c0tt5LIZIZ = C0TT3.LIZIZ(2, obj);
        if (c0tt5LIZIZ == null) {
            return null;
        }
        if (z) {
            if (obj != null && (interfaceC744940T3xD0 = CreationReviewerExtKt.D0(obj)) != null && Intrinsics.areEqual(interfaceC744940T3xD0.getQuickStoryModel().is24Story(), Boolean.TRUE)) {
                str = (String) CreationEditSavePrivateText.LIZ.getValue();
            } else {
                str = "已保存至个人主页私密页";
            }
        } else {
            str = "发布成功";
        }
        C0TTA c0ttaLIZJ = C0TT3.LIZJ(activity, str, "publish_success", c0tt5LIZIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_method", "publish_success_snack_bar"), TuplesKt.to("shoot_way", "publish_success_snack_bar"), TuplesKt.to("enter_from", enterFrom)), new C0TTD() { // from class: X.0TSr
            @Override // X.C0TTD
            public final void onHide() {
                C0TT3.LIZIZ = null;
            }

            @Override // X.C0TTD
            public final void onShow() {
            }
        });
        if (c0ttaLIZJ == null) {
            return null;
        }
        C0TT3.LIZIZ = c0ttaLIZJ;
        C0TT8 c0tt8 = (C0TT8) c0ttaLIZJ;
        c0tt8.show();
        return c0tt8.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public final void updateImage(final String str, final String id, final String imagePath, final String draftPath, final Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(draftPath, "draftPath");
        if (str != null && str.length() != 0) {
            ExecutorService executorService = C756580TfJ.LIZ;
            C756580TfJ.LIZ.execute(new Runnable() { // from class: X.0Rqt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AwemeDraft awemeDraftQueryDraft = this.a.queryDraft(1, str);
                    if (awemeDraftQueryDraft != null) {
                        AVDraftServiceImpl aVDraftServiceImpl = this.a;
                        String str2 = id;
                        String str3 = draftPath;
                        String str4 = imagePath;
                        Function1<Boolean, Unit> function12 = function1;
                        ImageAlbumData imageAlbumDataLJJL = awemeDraftQueryDraft.LJJL();
                        List<ImageEditBean> imageAlbumItems = null;
                        if (imageAlbumDataLJJL != null) {
                            imageAlbumItems = imageAlbumDataLJJL.getImageAlbumItems();
                        }
                        if (TypeIntrinsics.isMutableList(imageAlbumItems)) {
                            Iterator<ImageEditBean> it = imageAlbumItems.iterator();
                            int i = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    ImageEditBean next = it.next();
                                    aVDraftServiceImpl.getClass();
                                    if (AVDraftServiceImpl.LIZ(next, str2)) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                } else {
                                    i = -1;
                                    break;
                                }
                            }
                            Integer numValueOf = Integer.valueOf(i);
                            int iIntValue = numValueOf.intValue();
                            if (iIntValue >= 0 && iIntValue < imageAlbumItems.size()) {
                                imageAlbumItems.set(numValueOf.intValue(), new ImageEditBean(new OriginalImageInfo(str3, 0, 0, 1.0f, str4, str4), new ImageFilterInfo("", "", "", 0.0f, null, ""), new HDRInfo(false), new ImageStickerInfo(new ArrayList()), 0, 0, new ImageAdjustInfo(1.0f, 0.0f, 0.0f, 0, false, 0.0f, 0.0f), "", new PreviewImageInfo(null, false, null, false, null), null, null, null, null));
                                aVDraftServiceImpl.updateDraft(DraftSaveFrom.UPDATE_IMAGE, awemeDraftQueryDraft);
                                if (function12 != null) {
                                    function12.invoke(Boolean.TRUE);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    Function1<Boolean, Unit> function13 = function1;
                    if (function13 != null) {
                        function13.invoke(Boolean.FALSE);
                    }
                }
            });
        } else if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }
}
