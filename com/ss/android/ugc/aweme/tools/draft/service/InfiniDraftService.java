package com.ss.android.ugc.aweme.tools.draft.service;

import X.C0GEJ;
import X.C0GYX;
import X.C0RXV;
import X.C1120920fAN;
import X.C1898770zOy;
import X.C2268221DjV;
import X.C426320Ggt;
import X.C426340Ggv;
import X.C426380Ggz;
import X.C426820Ghh;
import X.C426860Ghl;
import X.C427270GiQ;
import X.C751210TSa;
import X.C756580TfJ;
import X.C757550Tgs;
import X.InterfaceC428300Gk5;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.CreativeDraftConstant;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.draft.repository.DraftSaveException;
import com.ss.android.ugc.aweme.publish.MaterialUtils;
import com.ss.android.ugc.aweme.publish.PublishFailOpt;
import com.ss.android.ugc.aweme.publish.PublishFailOpt2;
import com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher;
import com.ss.android.ugc.aweme.setting.EnableDebugDraftFailed;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.draft.infini.InfiniDraftLoadCheck;
import com.ss.android.ugc.aweme.tools.draft.infini.InfiniDraftSaveCheck;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftEventTracker;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftTrackEvent;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS1S2110000_9;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class InfiniDraftService implements C0GYX {
    public static final InfiniDraftService LIZ = new InfiniDraftService();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(678));

    public static void LIZLLL(DraftSaveFrom saveFrom, AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(saveFrom, "saveFrom");
        Iterator it = ((List) LIZIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((C0GEJ) it.next()).LIZ(saveFrom, draft);
        }
    }

    public final CreationData LJII(AwemeDraft draft, DraftLoadFrom from) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(from, "from");
        CreationData creationDataLIZJ = CreationDataDraftExtKt.LIZJ(draft, "publish_retry", null, null);
        if (creationDataLIZJ == null) {
            return null;
        }
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS534S0200000_9(creationDataLIZJ, from, 55));
        return creationDataLIZJ;
    }

    public static C426340Ggv LIZJ(CreationData creationData, DraftSaveFrom from) {
        String creationId;
        Intrinsics.checkNotNullParameter(from, "from");
        if (EnableDebugDraftFailed.isInfiniSaveFailed()) {
            return new C426340Ggv(-1000, 6);
        }
        if (creationData == null) {
            return new C426340Ggv(-30001, 6);
        }
        EditContextModel editContextModel = creationData.getEditContextModel();
        if (editContextModel != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        Pair pairLJ = InfiniDraftSaveCheck.LJ(creationId, creationData.getEditorData(), creationData, from);
        if (((Number) pairLJ.getFirst()).intValue() != 0) {
            return new C426340Ggv(creationData, ((Number) pairLJ.getFirst()).intValue(), (String) pairLJ.getSecond());
        }
        return new C426340Ggv(creationData, 0, "");
    }

    public final C426340Ggv LIZIZ(AwemeDraft awemeDraft, DraftLoadFrom from) {
        Pair pair;
        int i;
        Object objCreateFailure;
        int i2;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        Object objValueOf;
        String absolutePath;
        Object objValueOf2;
        String absolutePath2;
        String nleString;
        Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
        Intrinsics.checkNotNullParameter(from, "from");
        if (EnableDebugDraftFailed.isInfiniLoadFailed()) {
            return new C426340Ggv(-1000, 6);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        File databasePath = null;
        if (!awemeDraft.LLJILLL()) {
            String enterFrom = CreativeDraftConstant.getEnterEditMethod(from.getEditDraftFrom());
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[convertFromDraft] infini start: ");
            sb.append(System.currentTimeMillis());
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
            CreationData creationData = new CreationData();
            Iterator it = C2268221DjV.LIZ().LJJIIJ().LJIIIZ(creationData, awemeDraft).iterator();
            while (it.hasNext()) {
                ((InterfaceC428300Gk5) it.next()).LIZ();
            }
            if (awemeDraft.LJJIJIIJIL() != DraftSaveFrom.CREATION_TO_CHECKPOINT.getUniqueCode()) {
                creationData.getEditorData().setEditorPrePage(enterFrom);
            }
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
            } else {
                nleString = null;
            }
            sb3.append(nleString);
            sb3.append("");
            StringBuilderCache.release(sb3);
            return new C426340Ggv(creationData, 0, null);
        }
        CreationData creationDataLIZJ = CreationDataDraftExtKt.LIZJ(awemeDraft, CreativeDraftConstant.getEnterEditMethod(from.getEditDraftFrom()), null, null);
        if (creationDataLIZJ == null) {
            Object obj = "creationData is null";
            if (awemeDraft.LLILZLL()) {
                i2 = -40002;
            } else {
                try {
                    String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(awemeDraft.LIZIZ(), DraftResourceType.ROOT);
                    Application applicationLIZIZ = C2268221DjV.LIZIZ();
                    if (applicationLIZIZ != null) {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationLIZIZ);
                    } else {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = null;
                    }
                    Application applicationLIZIZ2 = C2268221DjV.LIZIZ();
                    if (applicationLIZIZ2 != null) {
                        databasePath = applicationLIZIZ2.getDatabasePath("aweme.db");
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("creationData is null");
                    sb4.append(". Draft:(exist)");
                    sb4.append(C1898770zOy.LIZ(strLIZIZ, false).exists());
                    sb4.append(".(path)");
                    sb4.append(strLIZIZ);
                    sb4.append(". Default:(exist)");
                    String str = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
                    if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
                        objValueOf = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
                    } else {
                        objValueOf = Boolean.valueOf(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.exists());
                    }
                    sb4.append(objValueOf);
                    sb4.append(".(path)");
                    if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null || (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath()) == null) {
                        absolutePath = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
                    }
                    sb4.append(absolutePath);
                    sb4.append(". Database:(exist)");
                    if (databasePath == null) {
                        objValueOf2 = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
                    } else {
                        objValueOf2 = Boolean.valueOf(databasePath.exists());
                    }
                    sb4.append(objValueOf2);
                    sb4.append(".(path)");
                    if (databasePath != null && (absolutePath2 = databasePath.getAbsolutePath()) != null) {
                        str = absolutePath2;
                    }
                    sb4.append(str);
                    objCreateFailure = StringBuilderCache.release(sb4);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.se.inf88", "checkLoadDraft", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                i2 = -30001;
            }
            C2268221DjV.LIZ().LJJLIIIJLLLLLLLZ();
            InfiniDraftMobService infiniDraftMobService = InfiniDraftMobService.LIZ;
            awemeDraft.LJJIJIL();
            infiniDraftMobService.LIZIZ(awemeDraft, from, jCurrentTimeMillis, i2, (String) obj);
            return new C426340Ggv(i2, 6);
        }
        InfiniProjectData editorData = creationDataLIZJ.getEditorData();
        if (editorData == null) {
            pair = new Pair(-30010, "project data is null");
        } else if (editorData.getPackData().isEmpty()) {
            pair = new Pair(-30011, "pack data is empty");
        } else {
            Iterator<T> it2 = editorData.getPackData().iterator();
            loop1: while (true) {
                if (it2.hasNext()) {
                    InfiniPackData infiniPackData2 = (InfiniPackData) it2.next();
                    if (infiniPackData2.getOriginDataList().isEmpty()) {
                        pair = new Pair(-30101, "origin list is empty");
                        break;
                    }
                    for (InfiniClipOriginalData infiniClipOriginalData : infiniPackData2.getOriginDataList()) {
                        if (infiniClipOriginalData.getDraftDirFilePath().length() == 0) {
                            pair = new Pair(-30102, "fileUrl is empty");
                            break loop1;
                        }
                        if (!NetworkUtils.LIZJ(infiniClipOriginalData.getDraftDirFilePath())) {
                            InfiniResourceMode type = infiniClipOriginalData.getType();
                            InfiniResourceMode infiniResourceMode = InfiniResourceMode.IMAGE;
                            if (type == infiniResourceMode) {
                                i = -30103;
                            } else {
                                i = -30104;
                            }
                            if (!FileUtils.LIZJ(infiniClipOriginalData.getDraftDirFilePath())) {
                                Integer numValueOf = Integer.valueOf(i);
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(infiniClipOriginalData.getDraftDirFilePath());
                                sb5.append(" not exist");
                                pair = new Pair(numValueOf, StringBuilderCache.release(sb5));
                                break loop1;
                            }
                            if (PublishFailOpt.LIZ().getDraftRestoreCheckOpt() && FileUtils.LJIIJ(infiniClipOriginalData.getDraftDirFilePath()) <= 0) {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append(infiniClipOriginalData.getDraftDirFilePath());
                                sb6.append(" file empty");
                                pair = new Pair(-30107, StringBuilderCache.release(sb6));
                                break loop1;
                            }
                            if (((PublishFailOpt2.Config) PublishFailOpt2.LIZIZ.getValue()).getDraftRestoreCheckOpt()) {
                                if (infiniClipOriginalData.getType() == InfiniResourceMode.VIDEO && !MaterialUtils.LIZ(infiniClipOriginalData.getDraftDirFilePath(), MaterialUtils.MaterialType.VIDEO)) {
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append(infiniClipOriginalData.getDraftDirFilePath());
                                    sb7.append(" video damage");
                                    pair = new Pair(-40003, StringBuilderCache.release(sb7));
                                    break loop1;
                                }
                                if (infiniClipOriginalData.getType() == infiniResourceMode && !MaterialUtils.LIZ(infiniClipOriginalData.getDraftDirFilePath(), MaterialUtils.MaterialType.IMAGE)) {
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append(infiniClipOriginalData.getDraftDirFilePath());
                                    sb8.append(" image damage");
                                    pair = new Pair(-40004, StringBuilderCache.release(sb8));
                                    break loop1;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                } else {
                    pair = new Pair(0, null);
                    break;
                }
            }
        }
        if (((Number) pair.getFirst()).intValue() != 0) {
            C2268221DjV.LIZ().LJJLIIIJLLLLLLLZ();
            InfiniDraftMobService infiniDraftMobService2 = InfiniDraftMobService.LIZ;
            awemeDraft.LJJIJIL();
            infiniDraftMobService2.LIZIZ(awemeDraft, from, jCurrentTimeMillis, ((Number) pair.getFirst()).intValue(), (String) pair.getSecond());
            return new C426340Ggv(creationDataLIZJ, ((Number) pair.getFirst()).intValue(), (String) pair.getSecond());
        }
        InfiniDraftLoadCheck.LIZ(creationDataLIZJ);
        C2268221DjV.LIZ().LJJLIIIJLLLLLLLZ();
        InfiniDraftMobService infiniDraftMobService3 = InfiniDraftMobService.LIZ;
        awemeDraft.LJJIJIL();
        infiniDraftMobService3.LIZIZ(awemeDraft, from, jCurrentTimeMillis, 0, "");
        return new C426340Ggv(creationDataLIZJ, 0, null);
    }

    public final void LJ(AwemeDraft draft, CreationData creationData, Set<String> set) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreationDataDraftExtKt.LIZJ(draft, "publish_retry", creationData, set);
    }

    public final void LJI(AwemeDraft draft, DraftLoadFrom from, Function1 onSuccess) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        C426340Ggv c426340GgvLIZIZ = LIZIZ(draft, from);
        if (c426340GgvLIZIZ.LIZ == 0) {
            C2268221DjV.LIZ().LJIJ();
            CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS534S0200000_9(c426340GgvLIZIZ, from, 54));
            onSuccess.invoke(c426340GgvLIZIZ.LIZIZ);
            return;
        }
        if (EnableDebugDraftFailed.isInfiniLoadFailed()) {
            return;
        }
        int i = c426340GgvLIZIZ.LIZ;
        if (i == -40001) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112668, C2268221DjV.LIZIZ().getApplicationContext());
        } else if (i == -40002) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112662, C2268221DjV.LIZIZ().getApplicationContext());
        } else if (i != -30104 || (str = c426340GgvLIZIZ.LIZJ) == null || StringsKt__StringsKt.isBlank(str) || ((str2 = c426340GgvLIZIZ.LIZJ) != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "draft", false, 2, (Object) null))) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f114f09, C2268221DjV.LIZIZ().getApplicationContext());
        } else {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f114f0a, C2268221DjV.LIZIZ().getApplicationContext());
        }
        onSuccess.invoke(null);
    }

    public final AwemeDraft LJIIIZ(C426320Ggt saveParams, boolean z, Function1 function1) {
        Object objCreateFailure;
        C426340Ggv c426340GgvLIZJ;
        Intrinsics.checkNotNullParameter(saveParams, "saveParams");
        long jCurrentTimeMillis = System.currentTimeMillis();
        DraftSaveFrom draftSaveFrom = saveParams.LIZ;
        CreationData creationData = (CreationData) saveParams.LIZJ;
        try {
            LIZ.getClass();
            c426340GgvLIZJ = LIZJ(creationData, draftSaveFrom);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.se.inf88", "sainf19drsy", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (c426340GgvLIZJ.LIZ == 0) {
            objCreateFailure = LJIIIIZZ(creationData, saveParams.LIZIZ, draftSaveFrom, function1, saveParams.LIZLLL);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                AwemeDraft awemeDraft = (AwemeDraft) objCreateFailure;
                C2268221DjV.LIZ().LJIJ();
                CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS534S0200000_9(creationData, (CreationData) saveParams, (C426320Ggt<CreationData>) 58));
                if (z) {
                    C2268221DjV.LIZ().LJJIIZ();
                    IDraftDataWatcher dataWatcher = DraftServiceOld.LIZ.getDataWatcher();
                    dataWatcher.notifyDraftSave(awemeDraft);
                    dataWatcher.notifyDraftUpdate(awemeDraft);
                }
                C426860Ghl.LIZIZ(awemeDraft, CurdTrackNode.SAVE, String.valueOf(draftSaveFrom.getUniqueCode()), DraftTrackEvent.NodeStatus.SUCCESS, null, null);
                LIZ.getClass();
                DraftMobService.LJIIL(draftSaveFrom);
                InfiniDraftMobService.LIZJ(0, null, creationData, draftSaveFrom, jCurrentTimeMillis, "");
                if (!CollectionsKt__CollectionsKt.listOf((Object[]) new DraftSaveFrom[]{DraftSaveFrom.BACH_SAVE_LOCAL, DraftSaveFrom.COMPOSER_SAVE_LOCAL, DraftSaveFrom.SAVE_DRAFT_WHILE_SAVE_LOCAL, DraftSaveFrom.SAVE_LOCAL, DraftSaveFrom.PRE_PUBLISH, DraftSaveFrom.EC}).contains(draftSaveFrom)) {
                    C0RXV.LIZLLL();
                }
                LIZLLL(draftSaveFrom, awemeDraft);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                CurdTrackNode node = CurdTrackNode.SAVE;
                String scene = draftSaveFrom.name();
                DraftTrackEvent.NodeStatus nodeStatus = DraftTrackEvent.NodeStatus.ERROR;
                thM1869exceptionOrNullimpl.getMessage();
                Intrinsics.checkNotNullParameter(node, "node");
                Intrinsics.checkNotNullParameter(scene, "scene");
                try {
                    DraftEventTracker draftEventTracker = DraftEventTracker.LIZ;
                    C426820Ghh c426820Ghh = new C426820Ghh(node);
                    c426820Ghh.LIZLLL = creationData;
                    c426820Ghh.LJ = scene;
                    c426820Ghh.LJFF = nodeStatus;
                    c426820Ghh.LJI = null;
                    DraftEventTracker.LIZ(c426820Ghh);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.dr.mon.tra8.BizExtKt", "draftCurdLog", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                InfiniDraftService infiniDraftService = LIZ;
                String simpleName = Reflection.getOrCreateKotlinClass(thM1869exceptionOrNullimpl.getClass()).getSimpleName();
                if (simpleName == null) {
                    simpleName = "";
                }
                String message = thM1869exceptionOrNullimpl.getMessage();
                infiniDraftService.getClass();
                LJFF(creationData, draftSaveFrom, jCurrentTimeMillis, simpleName, message);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            return (AwemeDraft) objCreateFailure;
        }
        throw new DraftSaveException(c426340GgvLIZJ);
    }

    public static void LJFF(CreationData creationData, DraftSaveFrom draftSaveFrom, long j, String tagName, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(draftSaveFrom, "draftSaveFrom");
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        InfiniDraftMobService.LIZJ(1, null, creationData, draftSaveFrom, j, str);
        CreativeMonitorExperiment.LJII("save_draft_fail", new ALambdaS1S2110000_9(draftSaveFrom, tagName, str, true, 0));
    }

    public static AwemeDraft LJIIIIZZ(CreationData creationData, AwemeDraft awemeDraft, DraftSaveFrom draftSaveFrom, Function1 function1, DraftVisibility draftVisibility) throws IOException {
        String creationId;
        InfiniEditEffectData editPageEffectData;
        SlideImageTemplateModel slideImageTemplateModel;
        AwemeDraft awemeDraftLIZLLL = CreationDataDraftExtKt.LIZLLL(awemeDraft, creationData, String.valueOf(draftSaveFrom.getUniqueCode()));
        C426380Ggz.LIZIZ(draftSaveFrom, awemeDraftLIZLLL);
        if (function1 != null) {
            function1.invoke(awemeDraftLIZLLL);
        }
        for (InfiniPackData infiniPackData : creationData.getEditorData().getPackData()) {
            if (InfiniPackDataReviewerExtKt.LJIJJ(infiniPackData) && C757550Tgs.LIZIZ(null) != null && (creationId = creationData.getEditContextModel().getCreationId()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C2268221DjV.LIZ().LJJIIJ().LJII(creationId));
                sb.append("image_template_");
                sb.append(UUID.randomUUID());
                sb.append(".jpg");
                File file = new File(StringBuilderCache.release(sb));
                if (!file.exists()) {
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    file.createNewFile();
                }
                if (C1120920fAN.LIZLLL(70, Bitmap.CompressFormat.JPEG, C757550Tgs.LIZIZ(null), file) && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (slideImageTemplateModel = editPageEffectData.getSlideImageTemplateModel()) != null) {
                    slideImageTemplateModel.setPreviewPath(file.getAbsolutePath());
                }
            }
        }
        C427270GiQ.LIZ.getClass();
        Pair pairLJJIIZI = ((C751210TSa) C427270GiQ.LIZ()).LJJIIZI(draftSaveFrom.getUniqueCode(), draftVisibility, awemeDraftLIZLLL);
        if (((Number) pairLJJIIZI.getFirst()).longValue() >= 0) {
            return awemeDraftLIZLLL;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("save db failed [");
        sb2.append(((Number) pairLJJIIZI.getFirst()).longValue());
        sb2.append(", ");
        sb2.append((String) pairLJJIIZI.getSecond());
        sb2.append(']');
        throw new DraftSaveException(new C426340Ggv(creationData, 1, StringBuilderCache.release(sb2)));
    }

    @Override // X.C0GYX
    public final void LIZ(final Context context, final C426320Ggt<CreationData> saveParams, final boolean z, final Function1<? super AwemeDraft, Unit> function1, final Function1<? super AwemeDraft, Unit> onSuccess, final Function2<? super AwemeDraft, ? super String, Unit> onFailed) {
        Intrinsics.checkNotNullParameter(saveParams, "saveParams");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final DraftSaveFrom draftSaveFrom = saveParams.LIZ;
        final CreationData creationData = (CreationData) saveParams.LIZJ;
        C2268221DjV.LIZ().LJJIIZ();
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        C756580TfJ.LIZ.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.tools.draft.service.InfiniDraftService$saveInfDraftAsync$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                C426340Ggv c426340GgvLIZJ;
                InfiniDraftService infiniDraftService = InfiniDraftService.LIZ;
                CreationData creationData2 = creationData;
                DraftSaveFrom draftSaveFrom2 = draftSaveFrom;
                C426320Ggt<CreationData> c426320Ggt = saveParams;
                Function1<AwemeDraft, Unit> function12 = function1;
                try {
                    infiniDraftService.getClass();
                    c426340GgvLIZJ = InfiniDraftService.LIZJ(creationData2, draftSaveFrom2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.se.InfiniDraftService$saveInfDraftAsync$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (c426340GgvLIZJ.LIZ == 0) {
                    objCreateFailure = InfiniDraftService.LJIIIIZZ(creationData2, c426320Ggt.LIZIZ, draftSaveFrom2, function12, c426320Ggt.LIZLLL);
                    Result.m1866constructorimpl(objCreateFailure);
                    boolean z2 = z;
                    DraftSaveFrom draftSaveFrom3 = draftSaveFrom;
                    CreationData creationData3 = creationData;
                    long j = jCurrentTimeMillis;
                    C426320Ggt<CreationData> c426320Ggt2 = saveParams;
                    Function1<AwemeDraft, Unit> function13 = onSuccess;
                    if (Result.m1873isSuccessimpl(objCreateFailure)) {
                        AwemeDraft awemeDraft = (AwemeDraft) objCreateFailure;
                        C2268221DjV.LIZ().LJIJ();
                        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS534S0200000_9(creationData3, (CreationData) c426320Ggt2, (C426320Ggt<CreationData>) 56));
                        if (z2) {
                            C2268221DjV.LIZ().LJJIIZ();
                            IDraftDataWatcher dataWatcher = DraftServiceOld.LIZ.getDataWatcher();
                            dataWatcher.notifyDraftSave(awemeDraft);
                            dataWatcher.notifyDraftUpdate(awemeDraft);
                        }
                        C426860Ghl.LIZIZ(awemeDraft, CurdTrackNode.SAVE, String.valueOf(draftSaveFrom3.getUniqueCode()), DraftTrackEvent.NodeStatus.SUCCESS, null, null);
                        InfiniDraftService.LIZ.getClass();
                        Intrinsics.checkNotNullParameter(creationData3, "creationData");
                        DraftMobService.LJIIL(draftSaveFrom3);
                        InfiniDraftMobService.LIZJ(0, null, creationData3, draftSaveFrom3, j, "");
                        C0RXV.LIZLLL();
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS534S0200000_9((Function1) function13, (Function1<? super AwemeDraft, Unit>) awemeDraft, (AwemeDraft) 57));
                        InfiniDraftService.LIZLLL(draftSaveFrom3, awemeDraft);
                    }
                    CreationData creationData4 = creationData;
                    DraftSaveFrom draftSaveFrom4 = draftSaveFrom;
                    long j2 = jCurrentTimeMillis;
                    Function2<AwemeDraft, String, Unit> function2 = onFailed;
                    Context context2 = context;
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        InfiniDraftService infiniDraftService2 = InfiniDraftService.LIZ;
                        String simpleName = Reflection.getOrCreateKotlinClass(thM1869exceptionOrNullimpl.getClass()).getSimpleName();
                        if (simpleName == null) {
                            simpleName = "";
                        }
                        String message = thM1869exceptionOrNullimpl.getMessage();
                        infiniDraftService2.getClass();
                        InfiniDraftService.LJFF(creationData4, draftSaveFrom4, j2, simpleName, message);
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS279S0300000_4((Function2) function2, (Function2<? super AwemeDraft, ? super String, Unit>) thM1869exceptionOrNullimpl, (Throwable) context2, (Context) 41));
                        return;
                    }
                    return;
                }
                throw new DraftSaveException(c426340GgvLIZJ);
            }
        });
    }
}
