package com.ss.android.ugc.aweme.tools.draft.service;

import X.C0GFS;
import X.C0GYK;
import X.C0T61;
import X.C1G59;
import X.C2045307t2;
import X.C2268221DjV;
import X.C425890GgC;
import X.C426860Ghl;
import X.C427100Gi9;
import X.C427190GiI;
import X.C427250GiO;
import X.C427270GiQ;
import X.C427280GiR;
import X.C756580TfJ;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftCode;
import com.ss.android.ugc.aweme.draft.repository.DraftCopyException;
import com.ss.android.ugc.aweme.draft.repository.DraftCopyResultCheckException;
import com.ss.android.ugc.aweme.draft.repository.DraftDatabaseSaveException;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$6;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.tools.draft.database.DraftDatabaseService;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftTrackEvent;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.FileTrackNode;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.PageTrackNode;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.ss.ugc.aweme.creative.ContextModel;
import com.ss.ugc.aweme.creative.ReportModel;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S2001000_9;
import kotlin.jvm.internal.ALambdaS1S2110000_9;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class DraftMobService {
    public static final DraftMobService LIZ = new DraftMobService();

    public final void LJIIIZ() {
        ExecutorService executorService = C756580TfJ.LIZ;
        C756580TfJ.LIZ.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.tools.draft.service.DraftMobService$mobDraftSizeInfo$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Ref.IntRef intRef = new Ref.IntRef();
                    File file = new File(C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(null));
                    if (file.exists() && file.isDirectory()) {
                        File[] fileArrListFiles = file.listFiles();
                        if (fileArrListFiles != null) {
                            ArrayList arrayList = new ArrayList();
                            for (File file2 : fileArrListFiles) {
                                Intrinsics.checkNotNull(file2);
                                if (C427100Gi9.LIZ(file2, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList())) {
                                    arrayList.add(file2);
                                }
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                intRef.element++;
                            }
                        }
                        CreativeMonitorExperiment.LJII("tool_performance_draft_info", new ALambdaS893S0100000_9(intRef, 732));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mobDraftSizeInfo in app_launch, cost ");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        sb.append("ms | thread(");
                        sb.append(ThreadMethodProxy.currentThread().getName());
                        sb.append(')');
                        StringBuilderCache.release(sb);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.se.DraftMobService$mobDraftSizeInfo$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                    EnsureManager.ensureNotReachHere(e, "DraftMobService.mobDraftSizeInfo");
                }
            }
        });
    }

    public final void LJFF() {
        C427270GiQ.LIZ.getClass();
        CreativeMonitorExperiment.LJII("brief_draft_info", new ALambdaS893S0100000_9(((DraftDatabaseService) C427270GiQ.LIZIZ()).LJI(), 730));
    }

    public final void LIZIZ(String str) {
        CreativeMonitorExperiment.LJII("draft_music_removed_by_copyright", new ALambdaS60S1000000_9(str, 38));
    }

    public static void LJIIL(DraftSaveFrom enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("save_draft_box_show", new ALambdaS893S0100000_9(enterFrom, 733));
    }

    public static String LIZJ(DraftSaveFrom draftSaveFrom) {
        switch (C0GYK.LIZ[draftSaveFrom.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return "video_edit_page";
            case 5:
                return "video_shoot_page";
            case 6:
                return "homepage_hot";
            case 7:
                return "crash_save";
            default:
                return "video_post_page";
        }
    }

    public static String LIZ(int i, String videoPath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        if (i == 1) {
            boolean zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(videoPath, "/data", false, 2, null);
            if (StringsKt__StringsJVMKt.startsWith$default(videoPath, "/storage/", false, 2, null)) {
                return "external_sdcard";
            }
            if (zStartsWith$default && StringsKt__StringsKt.contains$default((CharSequence) videoPath, (CharSequence) "/tmp/", false, 2, (Object) null)) {
                return "tmp_deleted";
            }
            if (zStartsWith$default) {
                if (StringsKt__StringsKt.contains$default((CharSequence) videoPath, (CharSequence) "/draft/", false, 2, (Object) null)) {
                    return "draft_deleted";
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) videoPath, (CharSequence) "/effect/", false, 2, (Object) null)) {
                    return "effect_deleted";
                }
                if (!StringsKt__StringsKt.contains$default((CharSequence) videoPath, (CharSequence) "/draft/", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) videoPath, (CharSequence) "-concat-v", false, 2, (Object) null)) {
                    return "concat_deleted";
                }
                return "other";
            }
            return "other";
        }
        return "";
    }

    public static void LJII(int i, String creationId, String str) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        CreativeMonitorExperiment.LJII("draft_recover", new ALambdaS1S2001000_9(creationId, i, str, 1));
    }

    public final void LIZLLL(String str, String album, boolean z) {
        Object obj;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(album, "album");
        try {
            FileTrackNode fileTrackNode = FileTrackNode.SAVE_LOCAL;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", z);
                if (str != null) {
                    jSONObject.put("creation_id", str);
                }
                Result.m1866constructorimpl(jSONObject);
                obj = jSONObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.se.dra56", "logDraftSaveLocal", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = null;
            }
            JSONObject jSONObject2 = (JSONObject) obj2;
            if (jSONObject2 == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            C426860Ghl.LIZLLL(null, fileTrackNode, album, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.dr.se.dra56", "logDraftSaveLocal", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void LJ(int i, Integer num, String str) {
        PageTrackNode pageTrackNode;
        Object obj;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        try {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        pageTrackNode = PageTrackNode.PUBLISH;
                    } else {
                        throw new IllegalArgumentException("unknown page");
                    }
                } else {
                    pageTrackNode = PageTrackNode.EDIT;
                }
            } else {
                pageTrackNode = PageTrackNode.SHOOT;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (str != null) {
                    jSONObject.put("creation_id", str);
                }
                if (num != null) {
                    jSONObject.put("page_hash", num.intValue());
                }
                Result.m1866constructorimpl(jSONObject);
                obj = jSONObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.se.dra56", "logEnterPage", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = null;
            }
            JSONObject jSONObject2 = (JSONObject) obj2;
            if (jSONObject2 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            C426860Ghl.LJ(pageTrackNode, null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.dr.se.dra56", "logEnterPage", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void LJIIJ(String str, String str2, String scene, String step) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        DraftMobUtils.LJIILL(str, str2, scene, step);
    }

    public static void LJIIJJI(DraftSaveFrom enterFrom, String str, String str2, boolean z, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("save_draft_fail", new ALambdaS1S2110000_9(enterFrom, str, str2, z, 0));
    }

    public static void LJI(final DraftLoadFrom from, final int i, final AwemeDraft draft, long j, final List list, final List list2, final String str) {
        String strLIZ;
        String string;
        String str2 = str;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(draft, "draft");
        final long jCurrentTimeMillis = System.currentTimeMillis() - j;
        DraftCode.Companion.getClass();
        boolean zLIZ = C427280GiR.LIZ(i);
        if (!zLIZ) {
            strLIZ = "";
            string = "";
        } else {
            strLIZ = AwemeDraftExtension.LIZ(draft);
            List<EditVideoSegment> listLJIIJJI = AwemeDraftExtension.LJIIJJI(draft);
            if (listLJIIJJI == null || listLJIIJJI.isEmpty()) {
                string = "";
            } else {
                StringBuilder sb = new StringBuilder();
                Iterator<T> it = listLJIIJJI.iterator();
                while (it.hasNext()) {
                    sb.append(((EditVideoSegment) it.next()).getVideoPath());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
        }
        final String strLIZ2 = LIZ(zLIZ ? 1 : 0, strLIZ);
        try {
            TerminalMonitor.monitorStatusRate("aweme_draft_invalid", zLIZ ? 1 : 0, new JSONObject());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.se.dra56", "mdrlo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        final String str3 = string;
        final String str4 = strLIZ;
        final int i2 = zLIZ ? 1 : 0;
        CreativeMonitorExperiment.LJII("draft_load", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.service.DraftMobService$mobDraftLoad$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String createAppVersion;
                int iIntValue;
                String contentType;
                ReportModel report;
                String contentSource;
                ReportModel report2;
                Integer numLJIIIIZZ;
                Integer numLJI;
                ContextModel context;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", draft.LJJIJIIJI());
                creativeMobEvent.appendParam("shoot_way", draft.LJLZ());
                creativeMobEvent.appendParam("load_draft_from", from.getEditDraftFrom());
                creativeMobEvent.appendParam("status", i2);
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
                creativeMobEvent.appendParam("is_fast_import", draft.LLJILJIL() ? 1 : 0);
                creativeMobEvent.appendParam("videoPath", str4);
                creativeMobEvent.appendParam("copy_video_path", str3);
                creativeMobEvent.appendParam("save_draft_time", C427190GiI.LIZ(draft.LIZLLL()));
                AwemeDraftModel awemeDraftModelLJJIJ = draft.LJJIJ();
                if (awemeDraftModelLJJIJ == null || (context = awemeDraftModelLJJIJ.getContext()) == null || (createAppVersion = context.getCreateAppVersion()) == null) {
                    createAppVersion = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
                }
                creativeMobEvent.appendParam("save_draft_version", createAppVersion);
                creativeMobEvent.appendParam("validity", String.valueOf(i));
                creativeMobEvent.appendParam("fail_reason", strLIZ2);
                creativeMobEvent.appendParam("draft_type", draft.LJJIJIL());
                C425890GgC c425890GgCLIZ = draft.LIZ();
                int iIntValue2 = -1;
                if (c425890GgCLIZ != null && (numLJI = c425890GgCLIZ.LJI()) != null) {
                    iIntValue = numLJI.intValue();
                } else {
                    iIntValue = -1;
                }
                creativeMobEvent.appendParam("draft_save_from", iIntValue);
                C425890GgC c425890GgCLIZ2 = draft.LIZ();
                if (c425890GgCLIZ2 != null && (numLJIIIIZZ = c425890GgCLIZ2.LJIIIIZZ()) != null) {
                    iIntValue2 = numLJIIIIZZ.intValue();
                }
                creativeMobEvent.appendParam("publish_stage", iIntValue2);
                AwemeDraftModel awemeDraftModelLJJIJ2 = draft.LJJIJ();
                String str5 = "";
                if (awemeDraftModelLJJIJ2 == null || (report2 = awemeDraftModelLJJIJ2.getReport()) == null || (contentType = report2.getContentType()) == null) {
                    contentType = "";
                }
                creativeMobEvent.appendParam("content_type", contentType);
                AwemeDraftModel awemeDraftModelLJJIJ3 = draft.LJJIJ();
                if (awemeDraftModelLJJIJ3 != null && (report = awemeDraftModelLJJIJ3.getReport()) != null && (contentSource = report.getContentSource()) != null) {
                    str5 = contentSource;
                }
                creativeMobEvent.appendParam("content_source", str5);
                creativeMobEvent.appendParam("failed_handler", DraftRepositoryUtilsKt.LIZJ(list));
                creativeMobEvent.appendParam("failed_res_id", DraftRepositoryUtilsKt.LIZJ(list2));
                creativeMobEvent.appendParam("other", str);
                int i3 = i2;
                Map<String, String> mapBuilder = creativeMobEvent.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                CreativeMonitorExperiment.LJIIIZ(i3, "aweme_draft_load_fail_rate", C2045307t2.LIZ(mapBuilder));
                return Unit.INSTANCE;
            }
        });
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            str2 = strLIZ;
        }
        if (i == 0) {
            RuntimeBehaviorManager.LJIIIIZZ("draft_load_success");
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("code: ");
            sb2.append(i);
            sb2.append(" msg: ");
            if (str2 == null) {
                str2 = "";
            }
            sb2.append(str2);
            RuntimeBehaviorManager.LJ("draft_load_error", StringBuilderCache.release(sb2), null, 12);
        }
        if (zLIZ) {
            CurdTrackNode curdTrackNode = CurdTrackNode.RESTORE;
            String strValueOf = String.valueOf(from.getEditDraftFrom());
            DraftTrackEvent.NodeStatus nodeStatus = DraftTrackEvent.NodeStatus.ERROR;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("lostReason=");
            sb3.append(strLIZ2);
            sb3.append(", extra=");
            sb3.append(str);
            C426860Ghl.LIZIZ(draft, curdTrackNode, strValueOf, nodeStatus, StringBuilderCache.release(sb3), Integer.valueOf(i));
        }
    }

    public static void LJIIIIZZ(long j, AwemeDraft draft, String str, DraftSaveFrom from, long j2, VideoPublishEditModel videoPublishEditModel, Throwable th, int i) {
        String strRelease;
        int i2;
        String strLIZ;
        String shootEnterFrom;
        String finalGenerator;
        String stickers;
        String str2;
        String propSelectFrom;
        String imprPosition;
        String propReqId;
        String contentSource;
        TrackExtKt$asTrackingContext$6 trackExtKt$asTrackingContext$6LJI;
        ReportModel report;
        String contentType;
        ReportModel report2;
        EditReportModel editReportModel;
        StickerInfo stickerInfo;
        String simpleName;
        Throwable th2 = th;
        VideoPublishEditModel videoPublishEditModel2 = videoPublishEditModel;
        if ((i & 64) != 0) {
            videoPublishEditModel2 = null;
        }
        if ((i & 128) != 0) {
            th2 = null;
        }
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(from, "from");
        if (th2 != null) {
            if (th2 instanceof DraftDatabaseSaveException) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("creation id = ");
                sb.append(draft.LJJIII());
                sb.append(" copy success, but save to draft failed!!");
                C1G59.LJI(C0GFS.LIZIZ, StringBuilderCache.release(sb));
                Throwable th3 = new Throwable();
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(th3, "draft save rows < 0");
                simpleName = "DraftDatabaseSaveException";
            } else {
                if (th2 instanceof DraftCopyException) {
                    strRelease = ((DraftCopyException) th2).getErrorHandlerName();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("creation id = ");
                    sb2.append(draft.LJJIII());
                    sb2.append(" copy failed!!");
                    C1G59.LJI(C0GFS.LIZIZ, StringBuilderCache.release(sb2));
                    simpleName = "DraftCopyException";
                } else if (th2 instanceof DraftCopyResultCheckException) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("DraftCopyResultCheckException ");
                    sb3.append(th2.getMessage());
                    strRelease = StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("creation id = ");
                    sb4.append(draft.LJJIII());
                    sb4.append(" draft not in draft dir!!");
                    C1G59.LJI(C0GFS.LIZIZ, StringBuilderCache.release(sb4));
                    simpleName = "DraftCopyResultCheckException";
                } else {
                    simpleName = Reflection.getOrCreateKotlinClass(th2.getClass()).getSimpleName();
                    if (simpleName == null) {
                        simpleName = "UNKNOWN";
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("creation id = ");
                    sb5.append(draft.LJJIII());
                    sb5.append(" copy failed!!");
                    C1G59.LJI(C0GFS.LIZIZ, StringBuilderCache.release(sb5));
                }
                CreativeMonitorExperiment.LJII("save_draft_fail", new ALambdaS1S2110000_9(from, simpleName, th2.getMessage(), false, 0));
            }
            strRelease = null;
            CreativeMonitorExperiment.LJII("save_draft_fail", new ALambdaS1S2110000_9(from, simpleName, th2.getMessage(), false, 0));
        } else {
            strRelease = null;
        }
        if (j >= 0) {
            LJIIL(from);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j2;
        if (j >= 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        String str3 = "";
        if (i2 == 0) {
            strLIZ = "";
        } else {
            strLIZ = AwemeDraftExtension.LIZ(draft);
        }
        String strLIZ2 = LIZ(i2, strLIZ);
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("creation_id", draft.LJJIII());
        eventJsonBuilderNewBuilder.addValuePair("shoot_way", draft.LJLZ());
        ReportModel report3 = draft.LJJIJ().getReport();
        if (report3 != null) {
            shootEnterFrom = report3.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        eventJsonBuilderNewBuilder.addValuePair("shoot_enter_from", shootEnterFrom);
        AIGCStickerModel aigcStickerModel = draft.LJJIJ().getAigcStickerModel();
        if (aigcStickerModel == null || (finalGenerator = aigcStickerModel.getFinalGenerator()) == null) {
            finalGenerator = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("aigc_enter_method", finalGenerator);
        if (videoPublishEditModel2 != null) {
            stickers = videoPublishEditModel2.getStickers();
        } else {
            stickers = null;
        }
        eventJsonBuilderNewBuilder.addValuePair("prop_list", stickers);
        if (videoPublishEditModel2 != null) {
            str2 = videoPublishEditModel2.isDefaultProp;
        } else {
            str2 = null;
        }
        eventJsonBuilderNewBuilder.addValuePair("is_default_prop", str2);
        if (videoPublishEditModel2 != null) {
            propSelectFrom = videoPublishEditModel2.getPropSelectFrom();
        } else {
            propSelectFrom = null;
        }
        eventJsonBuilderNewBuilder.addValuePair("prop_selected_from", propSelectFrom);
        if (videoPublishEditModel2 == null || (stickerInfo = videoPublishEditModel2.getStickerInfo()) == null || (imprPosition = stickerInfo.getImprPosition()) == null) {
            imprPosition = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("prop_impr_position", imprPosition);
        eventJsonBuilderNewBuilder.addValuePair("enter_from", draft.LJLZ());
        eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i2));
        if (videoPublishEditModel2 != null && (editReportModel = videoPublishEditModel2.getEditReportModel()) != null) {
            propReqId = editReportModel.getPropReqId();
        } else {
            propReqId = null;
        }
        eventJsonBuilderNewBuilder.addValuePair("prop_req_id", propReqId);
        AwemeDraftModel awemeDraftModelLJJIJ = draft.LJJIJ();
        if (awemeDraftModelLJJIJ == null || (report2 = awemeDraftModelLJJIJ.getReport()) == null || (contentSource = report2.getContentSource()) == null) {
            contentSource = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("content_source", contentSource);
        AwemeDraftModel awemeDraftModelLJJIJ2 = draft.LJJIJ();
        if (awemeDraftModelLJJIJ2 != null && (report = awemeDraftModelLJJIJ2.getReport()) != null && (contentType = report.getContentType()) != null) {
            str3 = contentType;
        }
        eventJsonBuilderNewBuilder.addValuePair("content_type", str3);
        eventJsonBuilderNewBuilder.addValuePair("draft_type", Integer.valueOf(draft.LJJIJIL()));
        eventJsonBuilderNewBuilder.addValuePair("save_draft_from", Integer.valueOf(from.getUniqueCode()));
        if (strRelease == null || strRelease.length() == 0) {
            strRelease = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        eventJsonBuilderNewBuilder.addValuePair("failed_handler", strRelease);
        eventJsonBuilderNewBuilder.addValuePair("duration", Long.valueOf(jCurrentTimeMillis));
        eventJsonBuilderNewBuilder.addValuePair("videoPath", strLIZ);
        eventJsonBuilderNewBuilder.addValuePair("lost_reason", strLIZ2);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("from: ");
        sb6.append(from.getUniqueCode());
        sb6.append(" msg: ");
        String strRelease2 = StringBuilderCache.release(sb6);
        if (i2 == 1) {
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(strRelease2);
                sb7.append(str);
                strRelease2 = StringBuilderCache.release(sb7);
            } else {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(strRelease2);
                sb8.append("error");
                strRelease2 = StringBuilderCache.release(sb8);
            }
            eventJsonBuilderNewBuilder.addValuePair("failed_reason", strRelease2);
        }
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        if (videoPublishEditModel2 != null) {
            trackExtKt$asTrackingContext$6LJI = C0T61.LJI(videoPublishEditModel2);
        } else {
            trackExtKt$asTrackingContext$6LJI = null;
        }
        CreativeMonitorExperiment.LJFF("draft_save", trackExtKt$asTrackingContext$6LJI, new ALambdaS893S0100000_9(jSONObjectBuild, 731));
        CreativeMonitorExperiment.LJIIIZ(i2, "aweme_draft_save_fail_rate", eventJsonBuilderNewBuilder.build());
        C427250GiO.LIZ(i2, strRelease2);
    }
}
