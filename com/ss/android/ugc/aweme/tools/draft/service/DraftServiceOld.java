package com.ss.android.ugc.aweme.tools.draft.service;

import X.C0GGK;
import X.C0TT3;
import X.C0TT5;
import X.C1301720jrz;
import X.C2268221DjV;
import X.C425890GgC;
import X.C426060GgT;
import X.C426320Ggt;
import X.C426380Ggz;
import X.C426430Gh4;
import X.C426860Ghl;
import X.C427100Gi9;
import X.C427270GiQ;
import X.C427810GjI;
import X.C427830GjK;
import X.C427840GjL;
import X.C428380GkD;
import X.C751210TSa;
import X.C755480TdX;
import X.C756580TfJ;
import X.C841800WtT;
import X.InterfaceC1900670zS2;
import X.InterfaceC426970Ghw;
import X.InterfaceC427000Ghz;
import X.InterfaceC703280RbX;
import android.app.Application;
import android.app.Dialog;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequestKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationDataTemporarySaver;
import com.ss.android.ugc.aweme.tools.draft.monitor.DraftDBLog;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.FileTrackNode;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS131S0110000_18;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.Job;

@Deprecated(message = "已停止维护，不要再使用，否则后续迁移会involve你")
/* loaded from: classes2.dex */
public final class DraftServiceOld implements InterfaceC427000Ghz {
    public static final DraftServiceOld LIZ = new DraftServiceOld();
    public static String LIZIZ = "";
    public static String LIZJ = "";
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(677));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(676));

    @Override // X.InterfaceC427000Ghz
    public final ExecutorService LJI() {
        ExecutorService executorService = C756580TfJ.LIZ;
        return C756580TfJ.LIZ;
    }

    @Override // X.InterfaceC427000Ghz
    public final List<AwemeDraft> LIZLLL() {
        C427270GiQ.LIZ.getClass();
        return ((C751210TSa) C427270GiQ.LIZ()).LJIJJ();
    }

    public final InterfaceC703280RbX LJIILJJIL() {
        return (InterfaceC703280RbX) LJ.getValue();
    }

    @Override // X.InterfaceC427000Ghz
    public final IDraftDataWatcher getDataWatcher() {
        return (IDraftDataWatcher) LIZLLL.getValue();
    }

    public final long LJIILL() {
        C427270GiQ.LIZ.getClass();
        List<AwemeDraft> listLJJII = ((C751210TSa) C427270GiQ.LIZ()).LJJII();
        C755480TdX c755480TdX = new C755480TdX();
        long jLIZ = 0;
        for (AwemeDraft source : listLJJII) {
            Intrinsics.checkNotNullParameter(source, "source");
            c755480TdX.LIZ = source;
            jLIZ += c755480TdX.LIZ();
        }
        return jLIZ;
    }

    public final List<File> LJIILIIL() {
        if (!SettingsManager.getInstance().getBooleanValue("enable_delete_unuse_draft_cache_file", true)) {
            List<File> listEmptyList = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList(...)");
            return listEmptyList;
        }
        File file = new File(C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(null));
        if (file.exists() && file.isDirectory()) {
            C427270GiQ.LIZ.getClass();
            List<AwemeDraft> listLJIJJLI = ((C751210TSa) C427270GiQ.LIZ()).LJIJJLI();
            if (listLJIJJLI != null && !listLJIJJLI.isEmpty()) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIJJLI, 10));
                Iterator<T> it = listLJIJJLI.iterator();
                while (it.hasNext()) {
                    arrayList.add(DraftMonitorLog.LJIIIIZZ((AwemeDraft) it.next()));
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIJJLI, 10));
                Iterator<T> it2 = listLJIJJLI.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((AwemeDraft) it2.next()).LJJIII());
                }
                ArrayList arrayList3 = new ArrayList();
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (File file2 : fileArrListFiles) {
                        Intrinsics.checkNotNull(file2);
                        if (C427100Gi9.LIZ(file2, arrayList2, arrayList)) {
                            arrayList4.add(file2);
                        }
                    }
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        File file3 = (File) it3.next();
                        if (!LIZ.LJIIZILJ(file3.getName())) {
                            Intrinsics.checkNotNull(file3);
                            arrayList3.add(file3);
                        }
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                for (Object obj : listLJIJJLI) {
                    if (C427100Gi9.LIZLLL((AwemeDraft) obj)) {
                        arrayList5.add(obj);
                    }
                }
                Iterator it4 = arrayList5.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(C427100Gi9.LIZIZ((AwemeDraft) it4.next()));
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj2 : listLJIJJLI) {
                    if (((AwemeDraft) obj2).LJIIL()) {
                        arrayList6.add(obj2);
                    }
                }
                Iterator it5 = arrayList6.iterator();
                while (it5.hasNext()) {
                    arrayList3.add(C427100Gi9.LIZIZ((AwemeDraft) it5.next()));
                }
                return arrayList3;
            }
            List<File> listEmptyList2 = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(listEmptyList2, "emptyList(...)");
            return listEmptyList2;
        }
        List<File> listEmptyList3 = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList3, "emptyList(...)");
        return listEmptyList3;
    }

    public final boolean LJIIJJI(Boolean bool) {
        if (bool != null) {
            bool.booleanValue();
            return bool.booleanValue();
        }
        return true;
    }

    public final boolean LJIIZILJ(String str) {
        C427270GiQ.LIZ.getClass();
        return ((C751210TSa) C427270GiQ.LIZ()).LJIILLIIL(str);
    }

    public final AwemeDraft LJIJI(String str) {
        C427270GiQ.LIZ.getClass();
        return ((C751210TSa) C427270GiQ.LIZ()).LJJIIJ(str);
    }

    @Override // X.InterfaceC427000Ghz
    public final AwemeDraft queryDraft(String str) {
        C427270GiQ.LIZ.getClass();
        return ((C751210TSa) C427270GiQ.LIZ()).LJIL(str);
    }

    @Override // X.InterfaceC427000Ghz
    public final void LJFF(AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
        C427270GiQ.LIZ.getClass();
        ((C751210TSa) C427270GiQ.LIZ()).LJJIJ(awemeDraft);
    }

    public final void LJIJJ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        DraftDBLog draftDBLog = DraftDBLog.LIZ;
        ((Keva) DraftDBLog.LIZLLL.getValue()).storeString("publish_draft_key", content);
    }

    public final Pair LJIIL(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        VideoPublishEditModel videoPublishEditModelLIZ = C2268221DjV.LIZ().LJIIZILJ().LIZ(intent, "SaveDraftInRecordScene");
        return new Pair(C2268221DjV.LIZ().LJIIZILJ().LJIIL(videoPublishEditModelLIZ, "SaveDraftInRecordScene", ""), videoPublishEditModelLIZ);
    }

    public final boolean LJIILLIIL(Object model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C0TT3.LIZ.getClass();
        C426430Gh4.LIZIZ("ReShootGuide", "try interceptSaveDraftSuccess");
        C0TT5 c0tt5LIZIZ = C0TT3.LIZIZ(3, model);
        C0TT3.LIZJ = c0tt5LIZIZ;
        if (c0tt5LIZIZ == null) {
            C0TT3.LIZLLL("[interceptSaveDraftSuccess]: fail!");
            return false;
        }
        C426430Gh4.LIZIZ("ReShootGuide", "[interceptSaveDraftSuccess]: success!");
        return true;
    }

    public final void LJII(boolean z) {
        if (SettingsManager.getInstance().getBooleanValue("enable_delete_unuse_draft_cache_file", true)) {
            C841800WtT c841800WtT = new C841800WtT(0);
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
            VideoRecordPreferences videoRecordPreferences = (VideoRecordPreferences) c841800WtT.LIZ(applicationLIZIZ, VideoRecordPreferences.class);
            long lastCleanDraftCacheTime = videoRecordPreferences.getLastCleanDraftCacheTime(0L);
            if (SystemClock.elapsedRealtime() < lastCleanDraftCacheTime) {
                videoRecordPreferences.setLastCleanDraftCacheTime(0L);
            }
            if (!z && lastCleanDraftCacheTime > 0 && SystemClock.elapsedRealtime() - lastCleanDraftCacheTime < TimeUnit.MINUTES.toMillis(10L)) {
                DraftMonitorLog.LIZIZ("[deleteUnUsedDraftDir]: within 10min return ");
            } else {
                videoRecordPreferences.setLastCleanDraftCacheTime(SystemClock.elapsedRealtime());
                C756580TfJ.LIZ.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.tools.draft.clean.DraftCacheFilesHelper$clearInvalidDraftFiles$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int size;
                        Object next;
                        File[] fileArrListFiles;
                        Unit unit;
                        C425890GgC c425890GgCLIZ;
                        C425890GgC c425890GgCLIZ2;
                        Lazy lazy = CreationDataTemporarySaver.LIZ;
                        if (!StringExtKt.isNotNullOrEmpty(CreationDataTemporarySaver.LIZIZ)) {
                            Function0 function0 = null;
                            File file = new File(C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(null));
                            if (file.exists() && file.isDirectory()) {
                                C427270GiQ.LIZ.getClass();
                                List<AwemeDraft> listLJIJJLI = ((C751210TSa) C427270GiQ.LIZ()).LJIJJLI();
                                File[] fileArrListFiles2 = file.listFiles();
                                boolean z2 = false;
                                if (fileArrListFiles2 == null) {
                                    size = 0;
                                } else {
                                    ArrayList arrayList = new ArrayList();
                                    for (File file2 : fileArrListFiles2) {
                                        if (file2.isDirectory()) {
                                            arrayList.add(file2);
                                        }
                                    }
                                    size = arrayList.size();
                                }
                                if ((listLJIJJLI == null || listLJIJJLI.isEmpty()) && size == 0) {
                                    DraftMonitorLog.LIZIZ("[deleteUnUsedDraftDir]: draft is empty in db & file_system");
                                    return;
                                }
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIJJLI, 10));
                                Iterator<T> it = listLJIJJLI.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add(DraftMonitorLog.LJIIIIZZ((AwemeDraft) it.next()));
                                }
                                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIJJLI, 10));
                                Iterator<T> it2 = listLJIJJLI.iterator();
                                while (it2.hasNext()) {
                                    arrayList3.add(((AwemeDraft) it2.next()).LJJIII());
                                }
                                File[] fileArrListFiles3 = file.listFiles();
                                if (fileArrListFiles3 != null) {
                                    ArrayList arrayList4 = new ArrayList();
                                    for (File file3 : fileArrListFiles3) {
                                        Intrinsics.checkNotNull(file3);
                                        if (C427100Gi9.LIZ(file3, arrayList3, arrayList2)) {
                                            arrayList4.add(file3);
                                        }
                                    }
                                    Iterator it3 = arrayList4.iterator();
                                    while (it3.hasNext()) {
                                        File file4 = (File) it3.next();
                                        if (!DraftServiceOld.LIZ.LJIIZILJ(file4.getName())) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("[deleteUnUsedDraftDir]: removeDir = ");
                                            sb.append(file4.getAbsolutePath());
                                            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                                            FileTrackNode fileTrackNode = FileTrackNode.CLEAN;
                                            String name = file4.getName();
                                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                            C426860Ghl.LIZLLL(null, fileTrackNode, name, "delete by clean_cache");
                                            Intrinsics.checkNotNull(file4);
                                            FileUtils.LJIIZILJ(file4);
                                        } else {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("[deleteUnUsedDraftDir]: but it in db = ");
                                            sb2.append(file4.getName());
                                            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                                            DraftMobUtils.LJIIJ(file4.getName());
                                        }
                                    }
                                }
                                List listQueryDrafts = C0GGK.LIZJ.queryDrafts(BriefAwemeDraft.class, RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(447)));
                                Iterator it4 = listQueryDrafts.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        next = it4.next();
                                        if (Intrinsics.areEqual(((BriefAwemeDraft) next).LIZIZ(), "check_point")) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                BriefAwemeDraft briefAwemeDraft = (BriefAwemeDraft) next;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("[DeletePrePublishDraft]: checkpoint creationId = ");
                                sb3.append((briefAwemeDraft == null || (c425890GgCLIZ2 = briefAwemeDraft.LIZ()) == null) ? null : c425890GgCLIZ2.LIZIZ());
                                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
                                ArrayList arrayList5 = new ArrayList();
                                for (Object obj : listQueryDrafts) {
                                    BriefAwemeDraft briefAwemeDraft2 = (BriefAwemeDraft) obj;
                                    if (!Intrinsics.areEqual(briefAwemeDraft2.LIZIZ(), "check_point")) {
                                        if (!Intrinsics.areEqual(briefAwemeDraft2.LIZIZ(), (briefAwemeDraft == null || (c425890GgCLIZ = briefAwemeDraft.LIZ()) == null) ? null : c425890GgCLIZ.LIZIZ()) && !Intrinsics.areEqual(briefAwemeDraft2.LIZIZ(), KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).getString("creation_id", ""))) {
                                            arrayList5.add(obj);
                                        }
                                    }
                                }
                                Iterator it5 = arrayList5.iterator();
                                while (it5.hasNext()) {
                                    BriefAwemeDraft briefAwemeDraft3 = (BriefAwemeDraft) it5.next();
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("[DeletePrePublishDraft]: creationId = ");
                                    C425890GgC c425890GgCLIZ3 = briefAwemeDraft3.LIZ();
                                    sb4.append(c425890GgCLIZ3 != null ? c425890GgCLIZ3.LIZIZ() : null);
                                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb4));
                                    C2268221DjV.LIZ().LJJIIZ();
                                    DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("clean_cache:");
                                    C425890GgC c425890GgCLIZ4 = briefAwemeDraft3.LIZ();
                                    sb5.append(c425890GgCLIZ4 != null ? c425890GgCLIZ4.LJIIIIZZ() : null);
                                    draftServiceOld.LIZJ(briefAwemeDraft3, StringBuilderCache.release(sb5), true, true);
                                }
                                ArrayList arrayList6 = new ArrayList();
                                for (Object obj2 : listLJIJJLI) {
                                    if (C427100Gi9.LIZLLL((AwemeDraft) obj2)) {
                                        arrayList6.add(obj2);
                                    }
                                }
                                Iterator it6 = arrayList6.iterator();
                                while (it6.hasNext()) {
                                    AwemeDraft awemeDraft = (AwemeDraft) it6.next();
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("[deleteUnUsedDraftDir]: deleteDBAndFiles = ");
                                    sb6.append(awemeDraft.LJJIII());
                                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb6));
                                    C2268221DjV.LIZ().LJJIIZ();
                                    DraftServiceOld draftServiceOld2 = DraftServiceOld.LIZ;
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("clean_cache:");
                                    sb7.append(awemeDraft.LJLJLLL());
                                    draftServiceOld2.LIZJ(awemeDraft, StringBuilderCache.release(sb7), true, true);
                                }
                                ArrayList arrayList7 = new ArrayList();
                                for (Object obj3 : listLJIJJLI) {
                                    if (((AwemeDraft) obj3).LJIIL()) {
                                        arrayList7.add(obj3);
                                    }
                                }
                                Iterator it7 = arrayList7.iterator();
                                while (it7.hasNext()) {
                                    AwemeDraft awemeDraft2 = (AwemeDraft) it7.next();
                                    C2268221DjV.LIZ().LJJIIZ();
                                    DraftServiceOld draftServiceOld3 = DraftServiceOld.LIZ;
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("forbid_save_draft:");
                                    sb8.append(awemeDraft2.LJLJLLL());
                                    draftServiceOld3.LIZJ(awemeDraft2, StringBuilderCache.release(sb8), true, true);
                                }
                                try {
                                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C2268221DjV.LIZIZ());
                                    Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "getCacheDir(...)");
                                    File[] fileArrListFiles4 = FilesKt__UtilsKt.resolve(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "drafts_archive").listFiles();
                                    if (fileArrListFiles4 != null) {
                                        for (File file5 : fileArrListFiles4) {
                                            Intrinsics.checkNotNull(file5);
                                            if (Intrinsics.areEqual(C427100Gi9.LIZJ(file5), Boolean.FALSE)) {
                                                FilesKt__UtilsKt.deleteRecursively(file5);
                                            }
                                        }
                                        unit = Unit.INSTANCE;
                                    } else {
                                        unit = null;
                                    }
                                    Result.m1866constructorimpl(unit);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.cle.DraftCacheFilesHelper$clearInvalidDraftFiles$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                                if (((Boolean) DraftClean4InfiniPreview.LIZIZ.getValue()).booleanValue()) {
                                    ArrayList arrayList8 = new ArrayList();
                                    for (String str : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"synthesis_im", "synthesis_", "parallel_upload_synthesis_"})) {
                                        StringBuilder sb9 = StringBuilderCache.get();
                                        sb9.append("need#delete_");
                                        sb9.append(str);
                                        arrayList8.add(StringBuilderCache.release(sb9));
                                        arrayList8.add(str);
                                    }
                                    File[] fileArrListFiles5 = new File(C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(null)).listFiles();
                                    if (fileArrListFiles5 != null) {
                                        ArrayList arrayList9 = new ArrayList();
                                        for (File file6 : fileArrListFiles5) {
                                            Intrinsics.checkNotNull(file6);
                                            if (C427100Gi9.LIZ(file6, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList())) {
                                                arrayList9.add(file6);
                                            }
                                        }
                                        Iterator it8 = arrayList9.iterator();
                                        while (it8.hasNext()) {
                                            File file7 = (File) it8.next();
                                            if (file7.isDirectory()) {
                                                File file8 = new File(file7, DraftResourceType.INFINI_PUBLISH.getNameSpace());
                                                if (file8.isDirectory()) {
                                                    String name2 = file7.getName();
                                                    Lazy lazy2 = CreationDataTemporarySaver.LIZ;
                                                    if (TextUtils.equals(CreationDataTemporarySaver.LIZIZ, name2)) {
                                                        StringBuilder sb10 = StringBuilderCache.get();
                                                        sb10.append("[cleanInfiniPreviewDir]: 当前草稿正在编辑中，跳过 | ");
                                                        sb10.append(file7.getAbsolutePath());
                                                        C427810GjI.LIZIZ(StringBuilderCache.release(sb10));
                                                    } else {
                                                        try {
                                                            File[] fileArrListFiles6 = file8.listFiles();
                                                            Intrinsics.checkNotNull(fileArrListFiles6);
                                                            int length = fileArrListFiles6.length;
                                                            int i = 0;
                                                            while (i < length) {
                                                                File file9 = fileArrListFiles6[i];
                                                                String name3 = file9.getName();
                                                                Iterator it9 = arrayList8.iterator();
                                                                boolean z3 = false;
                                                                while (it9.hasNext()) {
                                                                    String str2 = (String) it9.next();
                                                                    Intrinsics.checkNotNull(name3);
                                                                    if (StringsKt__StringsJVMKt.startsWith$default(name3, str2, z2, 2, function0)) {
                                                                        z3 = true;
                                                                    }
                                                                }
                                                                if (!z3) {
                                                                    StringBuilder sb11 = StringBuilderCache.get();
                                                                    sb11.append("[cleanInfiniPreviewDir]: 文件名不符合条件，跳过 | ");
                                                                    sb11.append(file9.getAbsolutePath());
                                                                    C427810GjI.LIZIZ(StringBuilderCache.release(sb11));
                                                                } else if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, function0, 1, function0).publishService().isPublishing()) {
                                                                    StringBuilder sb12 = StringBuilderCache.get();
                                                                    sb12.append("[cleanInfiniPreviewDir]: 正在发布流程中，跳过 | ");
                                                                    sb12.append(file9.getAbsolutePath());
                                                                    C427810GjI.LIZIZ(StringBuilderCache.release(sb12));
                                                                } else {
                                                                    long jCurrentTimeMillis = System.currentTimeMillis() - file9.lastModified();
                                                                    Lazy lazy3 = DraftClean4InfiniPreviewTime.LIZ;
                                                                    if (jCurrentTimeMillis < ((Number) lazy3.getValue()).longValue()) {
                                                                        StringBuilder sb13 = StringBuilderCache.get();
                                                                        sb13.append("[cleanInfiniPreviewDir]: 改动时间差值小于 ");
                                                                        sb13.append(((Number) lazy3.getValue()).longValue());
                                                                        sb13.append(" ms | 当前时间差值 ");
                                                                        try {
                                                                            sb13.append((System.currentTimeMillis() - file9.lastModified()) / 1000);
                                                                            sb13.append(" s | ");
                                                                            sb13.append(file9.getAbsolutePath());
                                                                            C427810GjI.LIZIZ(StringBuilderCache.release(sb13));
                                                                        } catch (Exception e) {
                                                                            e = e;
                                                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.cle.pre113", "cle1inf4pre4dir", "java/lang/Exception", ProfileManager.VERSION);
                                                                            function0 = null;
                                                                            z2 = false;
                                                                        }
                                                                    } else if (C427830GjK.LIZ[((OperationType) DraftClean4InfiniPreview.LIZJ.getValue()).ordinal()] == 1) {
                                                                        Intrinsics.checkNotNull(file9);
                                                                        FilesKt__UtilsKt.deleteRecursively(file9);
                                                                        FileTrackNode fileTrackNode2 = FileTrackNode.CLEAN;
                                                                        StringBuilder sb14 = StringBuilderCache.get();
                                                                        sb14.append("delete by cleanInfiniPreviewDir, root=");
                                                                        sb14.append(file9.getAbsolutePath());
                                                                        C426860Ghl.LIZLLL(null, fileTrackNode2, "infini_preview_file", StringBuilderCache.release(sb14));
                                                                        StringBuilder sb15 = StringBuilderCache.get();
                                                                        sb15.append("[cleanInfiniPreviewDir]: 硬删 | ");
                                                                        sb15.append(file9.getAbsolutePath());
                                                                        C427810GjI.LIZIZ(StringBuilderCache.release(sb15));
                                                                    }
                                                                }
                                                                i++;
                                                                function0 = null;
                                                                z2 = false;
                                                            }
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                C427810GjI.LIZ(new File(C2268221DjV.LIZ().LIZ().getFileProvider().LJ(null)), "ve_get_images", OperationType.FILE_DELETE);
                                File[] fileArrListFiles7 = new File(C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(null)).listFiles();
                                if (fileArrListFiles7 != null) {
                                    for (File file10 : fileArrListFiles7) {
                                        Intrinsics.checkNotNull(file10);
                                        C427810GjI.LIZ(file10, "infini_rgba", OperationType.FILE_DELETE);
                                    }
                                }
                                if (((Boolean) DraftClean4InfiniSaveLocal.LIZIZ.getValue()).booleanValue() && (fileArrListFiles = new File(C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(null)).listFiles()) != null) {
                                    ArrayList arrayList10 = new ArrayList();
                                    for (File file11 : fileArrListFiles) {
                                        Intrinsics.checkNotNull(file11);
                                        if (C427100Gi9.LIZ(file11, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList())) {
                                            arrayList10.add(file11);
                                        }
                                    }
                                    Iterator it10 = arrayList10.iterator();
                                    while (it10.hasNext()) {
                                        File file12 = (File) it10.next();
                                        if (file12.isDirectory()) {
                                            File file13 = new File(file12, DraftResourceType.INFINI_SAVE_LOCAL.getNameSpace());
                                            if (file13.isDirectory()) {
                                                String name4 = file12.getName();
                                                Lazy lazy4 = CreationDataTemporarySaver.LIZ;
                                                if (TextUtils.equals(CreationDataTemporarySaver.LIZIZ, name4)) {
                                                    StringBuilder sb16 = StringBuilderCache.get();
                                                    sb16.append("[cleanInfiniSaveLocal]: 当前草稿正在编辑中，跳过 | ");
                                                    sb16.append(file12.getAbsolutePath());
                                                    C427810GjI.LIZIZ(StringBuilderCache.release(sb16));
                                                } else {
                                                    try {
                                                        File[] fileArrListFiles8 = file13.listFiles();
                                                        Intrinsics.checkNotNull(fileArrListFiles8);
                                                        for (File file14 : fileArrListFiles8) {
                                                            file14.getName();
                                                            if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().isPublishing()) {
                                                                StringBuilder sb17 = StringBuilderCache.get();
                                                                sb17.append("[cleanInfiniSaveLocal]: 正在发布流程中，跳过 | ");
                                                                sb17.append(file14.getAbsolutePath());
                                                                C427810GjI.LIZIZ(StringBuilderCache.release(sb17));
                                                            } else {
                                                                long jCurrentTimeMillis2 = System.currentTimeMillis() - file14.lastModified();
                                                                Lazy lazy5 = DraftClean4InfiniSaveLocalTime.LIZ;
                                                                if (jCurrentTimeMillis2 < ((Number) lazy5.getValue()).longValue()) {
                                                                    StringBuilder sb18 = StringBuilderCache.get();
                                                                    sb18.append("[cleanInfiniSaveLocal]: 改动时间差值小于 ");
                                                                    sb18.append(((Number) lazy5.getValue()).longValue());
                                                                    sb18.append(" ms | 当前时间差值 ");
                                                                    sb18.append((System.currentTimeMillis() - file14.lastModified()) / 1000);
                                                                    sb18.append(" s | ");
                                                                    sb18.append(file14.getAbsolutePath());
                                                                    C427810GjI.LIZIZ(StringBuilderCache.release(sb18));
                                                                } else if (C427840GjL.LIZ[((OperationType) DraftClean4InfiniSaveLocal.LIZJ.getValue()).ordinal()] == 1) {
                                                                    Intrinsics.checkNotNull(file14);
                                                                    FilesKt__UtilsKt.deleteRecursively(file14);
                                                                    FileTrackNode fileTrackNode3 = FileTrackNode.CLEAN;
                                                                    StringBuilder sb19 = StringBuilderCache.get();
                                                                    sb19.append("delete by cleanInfiniSaveLocal, root=");
                                                                    sb19.append(file14.getAbsolutePath());
                                                                    C426860Ghl.LIZLLL(null, fileTrackNode3, "infini_save_local_file", StringBuilderCache.release(sb19));
                                                                    StringBuilder sb20 = StringBuilderCache.get();
                                                                    sb20.append("[cleanInfiniSaveLocal]: 硬删 | ");
                                                                    sb20.append(file14.getAbsolutePath());
                                                                    C427810GjI.LIZIZ(StringBuilderCache.release(sb20));
                                                                }
                                                            }
                                                        }
                                                    } catch (Exception e3) {
                                                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.dr.cle.sav25", "cle1inf4saloc", "java/lang/Exception", ProfileManager.VERSION);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((Boolean) DraftCleanResourceImageTplRes.LIZ.getValue()).booleanValue()) {
                                    Lazy lazy6 = CreationDataTemporarySaver.LIZ;
                                    if (!TextUtils.isEmpty(CreationDataTemporarySaver.LIZIZ)) {
                                        DraftMonitorLog.LIZIZ("[cleanResourceImageTplRes][not_usually]: 正在编辑中，跳过");
                                        return;
                                    }
                                    if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().isPublishing()) {
                                        DraftMonitorLog.LIZIZ("[cleanResourceImageTplRes][not_usually]: 正在发布流程中，跳过");
                                        return;
                                    }
                                    long jCurrentTimeMillis3 = System.currentTimeMillis() - ((Keva) CreationDataTemporarySaver.LIZ.getValue()).getLong("last_open_edit_page_time_ms", 0L);
                                    if (jCurrentTimeMillis3 < DraftCleanResourceImageTplResTime.LIZ()) {
                                        StringBuilder sb21 = StringBuilderCache.get();
                                        sb21.append("[cleanResourceImageTplRes][not_usually]: 进编辑页时间差值小于 ");
                                        sb21.append(DraftCleanResourceImageTplResTime.LIZ());
                                        sb21.append(" ms | 当前时间差值 ");
                                        sb21.append(jCurrentTimeMillis3 / 1000);
                                        sb21.append(" s");
                                        C427810GjI.LIZIZ(StringBuilderCache.release(sb21));
                                        return;
                                    }
                                    File file15 = new File(C428380GkD.LIZIZ);
                                    if (System.currentTimeMillis() - file15.lastModified() < DraftCleanResourceImageTplResTime.LIZ()) {
                                        StringBuilder sb22 = StringBuilderCache.get();
                                        sb22.append("[cleanResourceImageTplRes][not_usually]: 文件改动时间差值小于 ");
                                        sb22.append(DraftCleanResourceImageTplResTime.LIZ());
                                        sb22.append(" ms | 当前时间差值 ");
                                        sb22.append((System.currentTimeMillis() - file15.lastModified()) / 1000);
                                        sb22.append(" s | ");
                                        sb22.append(file15.getAbsolutePath());
                                        C427810GjI.LIZIZ(StringBuilderCache.release(sb22));
                                        return;
                                    }
                                    if (!file15.isDirectory()) {
                                        StringBuilder sb23 = StringBuilderCache.get();
                                        sb23.append("[cleanResourceImageTplRes][not_usually]: 该文件不是目录 | ");
                                        sb23.append(file15.getAbsolutePath());
                                        C427810GjI.LIZIZ(StringBuilderCache.release(sb23));
                                        return;
                                    }
                                    FilesKt__UtilsKt.deleteRecursively(file15);
                                    StringBuilder sb24 = StringBuilderCache.get();
                                    sb24.append("[cleanResourceImageTplRes][not_usually]: 删除成功 | ");
                                    sb24.append(file15.getAbsolutePath());
                                    C427810GjI.LIZIZ(StringBuilderCache.release(sb24));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        DraftMonitorLog.LIZIZ("[deleteUnUsedDraftDir]: skip clean");
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC427000Ghz
    public final List<AwemeDraft> LIZIZ(boolean z, boolean z2) {
        C427270GiQ.LIZ.getClass();
        return ((C751210TSa) C427270GiQ.LIZ()).LJJIII(z, z2);
    }

    public final void LJIJ(VideoPublishEditModel model, DraftSaveFrom saveFrom) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(saveFrom, "saveFrom");
        DraftMobUtils.LJIIZILJ(model, saveFrom);
    }

    public static int LJIIIIZZ(AwemeDraft draft, String source) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(source, "source");
        C427270GiQ.LIZ.getClass();
        return ((C751210TSa) C427270GiQ.LIZ()).LJIIIIZZ(draft, source).getFirst().intValue();
    }

    public final void LJIIIZ(AwemeDraft draft, String dataSource) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        AwemeDraft awemeDraftLIZIZ = C426060GgT.LIZIZ(draft);
        if (awemeDraftLIZIZ == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(LJIIIIZZ(awemeDraftLIZIZ, dataSource));
        if (numValueOf.intValue() > 0) {
            numValueOf.intValue();
            InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
            C425890GgC c425890GgCLIZ = awemeDraftLIZIZ.LIZ();
            if (c425890GgCLIZ == null || (strLIZIZ = c425890GgCLIZ.LIZIZ()) == null) {
                strLIZIZ = "error";
            }
            FileUtils.LJIJ(fileProvider.LIZJ(strLIZIZ));
            C1301720jrz.LIZIZ(new ALambdaS131S0110000_18(awemeDraftLIZIZ, false, 4));
        }
    }

    public final void LJIJJLI(boolean z, C426320Ggt<VideoPublishEditModel> params, IDraftSaveCallback iDraftSaveCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIL(z, params, null, iDraftSaveCallback);
    }

    @Override // X.InterfaceC427000Ghz
    @Deprecated(message = "严禁新增调用场景")
    public final boolean LJ(int i, DraftVisibility draftVisibility, AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        C427270GiQ.LIZ.getClass();
        return ((C751210TSa) C427270GiQ.LIZ()).LJJIJLIJ(i, draftVisibility, draft);
    }

    public static void LJIIJ(Job job, InterfaceC426970Ghw interfaceC426970Ghw, Dialog dialog) {
        Object objCreateFailure = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (interfaceC426970Ghw != null) {
            interfaceC426970Ghw.nk();
            return;
        }
        if (dialog != null) {
            try {
                dialog.dismiss();
                objCreateFailure = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.se.dra38", "disloa", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        Result.m1866constructorimpl(objCreateFailure);
        Result.m1865boximpl(objCreateFailure);
    }

    @Override // X.InterfaceC427000Ghz
    public final void LIZ(final DraftSaveFrom draftSaveFrom, final AwemeDraft draft, final boolean z, final IDraftSaveCallback iDraftSaveCallback) {
        Intrinsics.checkNotNullParameter(draftSaveFrom, "draftSaveFrom");
        Intrinsics.checkNotNullParameter(draft, "draft");
        C756580TfJ.LIZ.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld$asyncSaveDraftOnlyDB$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
                Pair<Boolean, String> pairLJJ = draftServiceOld.LJJ(draftSaveFrom, draft, false, null);
                C1301720jrz.LIZIZ(new ALambdaS529S0200000_4((Pair) pairLJJ, (Pair<Boolean, String>) iDraftSaveCallback, (IDraftSaveCallback) 101));
                if (pairLJJ.getFirst().booleanValue() && z) {
                    draftServiceOld.getDataWatcher().notifyDraftSave(draft);
                    draftServiceOld.getDataWatcher().notifyDraftUpdate(draft);
                }
            }
        });
    }

    @Override // X.InterfaceC427000Ghz
    public final void LIZJ(BriefAwemeDraft draft, String dataSource, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        AwemeDraft awemeDraftLIZIZ = C426060GgT.LIZIZ(draft);
        if (awemeDraftLIZIZ == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(LJIIIIZZ(awemeDraftLIZIZ, dataSource));
        if (numValueOf.intValue() > 0) {
            String strLIZIZ = null;
            if (1 != 0) {
                numValueOf.intValue();
                if (Intrinsics.areEqual(dataSource, "user_click")) {
                    C425890GgC c425890GgCLIZ = awemeDraftLIZIZ.LIZ();
                    if (c425890GgCLIZ != null) {
                        strLIZIZ = c425890GgCLIZ.LIZIZ();
                    }
                    DraftMonitorLog.LJIIJJI(strLIZIZ);
                }
                if (z2) {
                    C2268221DjV.LIZ().LJLL().LIZLLL().LIZIZ(awemeDraftLIZIZ, dataSource);
                }
                C1301720jrz.LIZIZ(new ALambdaS131S0110000_18(awemeDraftLIZIZ, z, 3));
            }
        }
    }

    public final Pair<Boolean, String> LJJ(DraftSaveFrom draftSaveFrom, AwemeDraft draft, boolean z, DraftVisibility draftVisibility) {
        Intrinsics.checkNotNullParameter(draftSaveFrom, "draftSaveFrom");
        Intrinsics.checkNotNullParameter(draft, "draft");
        C426380Ggz.LIZIZ(draftSaveFrom, draft);
        C427270GiQ.LIZ.getClass();
        Pair pairLJJIIZI = ((C751210TSa) C427270GiQ.LIZ()).LJJIIZI(draftSaveFrom.getUniqueCode(), draftVisibility, draft);
        if (((Number) pairLJJIIZI.getFirst()).longValue() < 0) {
            return new Pair<>(Boolean.FALSE, pairLJJIIZI.getSecond());
        }
        if (z) {
            getDataWatcher().notifyDraftSave(draft);
            getDataWatcher().notifyDraftUpdate(draft);
        }
        return new Pair<>(Boolean.TRUE, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008d A[PHI: r1
      0x008d: PHI (r1v5 android.app.Activity) = (r1v6 android.app.Activity), (r1v8 android.app.Activity) binds: [B:32:0x008b, B:30:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlinx.coroutines.Job] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(boolean r17, final X.C426320Ggt<com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel> r18, final X.InterfaceC426970Ghw r19, final com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback r20) {
        /*
            r16 = this;
            java.lang.String r0 = "params"
            r4 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[saveDraft]: from "
            r1.append(r0)
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r0 = r4.LIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.draft.DraftMonitorLog.LIZIZ(r0)
            int r1 = com.ss.android.ugc.aweme.setting.EnableDebugDraftFailed.getValue()
            r0 = 5
            java.lang.String r2 = "mock failed!"
            r8 = r20
            if (r1 != r0) goto L33
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r1 = r4.LIZ
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r0 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.PRE_PUBLISH
            if (r1 != r0) goto L33
            if (r8 == 0) goto L32
            r8.onDraftSaveFailed(r2)
        L32:
            return
        L33:
            int r1 = com.ss.android.ugc.aweme.setting.EnableDebugDraftFailed.getValue()
            r0 = 6
            if (r1 != r0) goto L4a
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r1 = r4.LIZ
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r0 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.PUBLISH
            if (r1 == r0) goto L44
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r0 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.IMAGE_PUBLISH
            if (r1 != r0) goto L4a
        L44:
            if (r8 == 0) goto L49
            r8.onDraftSaveFailed(r2)
        L49:
            return
        L4a:
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            r10 = 0
            r6 = r19
            if (r6 == 0) goto Lca
            android.app.Application r0 = X.C2317371Fga.LIZ
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131848375(0x7f116cb7, float:1.9330254E38)
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.app.Dialog r0 = r6.fC(r1)
        L6a:
            r7.element = r0
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            if (r17 == 0) goto Lc8
            T r0 = r7.element
            if (r0 != 0) goto Lc8
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()
            if (r1 != 0) goto L83
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getResumedActivity()
            if (r1 == 0) goto L89
        L83:
            boolean r0 = r1.isFinishing()
            if (r0 == 0) goto L8d
        L89:
            T r0 = r7.element
            if (r0 == 0) goto L9d
        L8d:
            kotlinx.coroutines.GlobalScope r9 = kotlinx.coroutines.GlobalScope.INSTANCE
            com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld$saveDraft$1 r12 = new com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld$saveDraft$1
            r12.<init>(r7, r1, r10)
            r13 = 3
            r11 = r10
            r14 = r10
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r9, r10, r11, r12, r13, r14)
            r5.element = r0
        L9d:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0Gi3 r0 = r0.LJLL()
            com.ss.android.ugc.aweme.tools.draft.repository.task.SaveDraftTask r0 = r0.LIZJ(r4)
            io.reactivex.Completable r2 = r0.LIZIZ()
            X.0Gh9 r10 = new X.0Gh9
            r11 = r4
            r12 = r5
            r13 = r6
            r14 = r7
            r15 = r8
            r10.<init>()
            kotlin.jvm.internal.ALambdaS24S0500000_9 r3 = new kotlin.jvm.internal.ALambdaS24S0500000_9
            r9 = 6
            r3.<init>(r4, r5, r6, r7, r8, r9)
            Y.AConsumerS97S0100000_9 r1 = new Y.AConsumerS97S0100000_9
            r0 = 87
            r1.<init>(r3, r0)
            r2.subscribe(r10, r1)
            return
        Lc8:
            r1 = r10
            goto L89
        Lca:
            r0 = r10
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld.LJIL(boolean, X.0Ggt, X.0Ghw, com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback):void");
    }
}
