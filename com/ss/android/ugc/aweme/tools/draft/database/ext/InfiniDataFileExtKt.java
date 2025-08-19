package com.ss.android.ugc.aweme.tools.draft.database.ext;

import O.O;
import X.C180700fy;
import X.C1898770zOy;
import X.C2268221DjV;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.InfiniDraftGson;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.ugc.aweme.creative.SecurityModel;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class InfiniDataFileExtKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0160 A[RETURN] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.io.File] */
    /* JADX WARN: Type inference failed for: r10v0, types: [T, java.io.File] */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.io.File] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData LIZIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft r14, final java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.database.ext.InfiniDataFileExtKt.LIZIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft, java.lang.String):com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
    }

    public static final boolean LIZ(AwemeDraft awemeDraft, String str, String str2) throws DraftAttachmentsError {
        boolean zRenameTo;
        File file = new File(str, "inf_data.json");
        if (FileUtils.LIZ(file.getAbsolutePath())) {
            zRenameTo = file.renameTo(new File(str, "inf_data_rename.json"));
        } else {
            zRenameTo = true;
        }
        if (!zRenameTo) {
            return false;
        }
        File file2 = new File(str, "inf_data.json");
        try {
            FileUtils.LIZJ(file2.getAbsolutePath(), true);
            FileWriter fileWriter = new FileWriter(file2);
            Throwable th = null;
            try {
                fileWriter.write(str2);
                fileWriter.flush();
                CloseableKt.closeFinally(fileWriter, null);
                try {
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.dr.dat1.ext2.inf14", "opt10sa", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failure: write_creation_data. ");
                    sb.append(Log.getStackTraceString(th2));
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                    if (!(th2 instanceof DraftAttachmentsError)) {
                        DraftMobUtils.LJ("check_creation_data_common", th2, awemeDraft);
                    } else {
                        DraftMobUtils.LJ("check_creation_data", th2, awemeDraft);
                        throw th2;
                    }
                }
                if (FileUtils.LIZ(file2.getAbsolutePath())) {
                    String absolutePath = file2.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    FileInputStream fileInputStream = new FileInputStream(C1898770zOy.LIZ(absolutePath, false));
                    try {
                        int i = fileInputStream.read();
                        if (Intrinsics.areEqual(String.valueOf((char) i), "{")) {
                            if (i != 0) {
                                CloseableKt.closeFinally(fileInputStream, null);
                                CreativeMonitorExperiment.LJII("write_infini_project_data", AFLambdaS371S0000000_16.get$arr$(413));
                                FileHelper.LJIJJ(new File(str, "inf_data_rename.json").getAbsolutePath());
                                if (awemeDraft.LJJIJ().getSecurity() == null) {
                                    awemeDraft.LJJIJ().setSecurity(new SecurityModel(null, null, null, null, null, new ArrayList(), null, null, null, new ArrayList()));
                                }
                                return true;
                            }
                            throw new DraftAttachmentsError("creation data文件损坏", null);
                        }
                        throw new DraftAttachmentsError("check creation data format error", null);
                    } finally {
                    }
                } else {
                    throw new DraftAttachmentsError("check creation data exist error", null);
                }
            } catch (Throwable th3) {
                try {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.t.dr.dat1.ext2.inf14", "opt10sa", "java/lang/Throwable", ProfileManager.VERSION);
                } catch (Throwable th4) {
                    th = th4;
                }
                try {
                    throw th3;
                } catch (Throwable th5) {
                    th = th5;
                    th = th3;
                    CloseableKt.closeFinally(fileWriter, th);
                    throw th;
                }
            }
        } catch (Throwable th6) {
            CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.t.dr.dat1.ext2.inf14", "opt10sa", "java/lang/Throwable", ProfileManager.VERSION);
            File file3 = new File(str, "inf_data_rename.json");
            if (FileUtils.LIZ(file3.getAbsolutePath())) {
                file3.renameTo(new File(str, "inf_data.json"));
            }
            String message = th6.getMessage();
            if (message == null) {
                message = th6.getStackTrace().toString();
            }
            CreativeMonitorExperiment.LJII("write_infini_project_data", new ALambdaS91S1200000_9(message, (String) awemeDraft, (AwemeDraft) AFLambdaS375S0000000_18.get$arr$(179), (Function1<? super EventMapBuilder, Unit>) 33));
            if (th6 instanceof DraftAttachmentsError) {
                throw new IllegalStateException(th6.getMsg());
            }
            throw th6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v48, types: [T, java.lang.String] */
    public static final synchronized boolean LIZJ(AwemeDraft draft, String creationId, InfiniProjectData infiniProjectData) {
        String strLIZIZ;
        String json;
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        int i = C180700fy.LIZ;
        if (i != 1 && infiniProjectData != null) {
            strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(creationId, DraftResourceType.INFINI_CORE);
            List<InfiniPackData> packData = infiniProjectData.getPackData();
            if (i != 2 && !packData.isEmpty()) {
                if (!(packData instanceof Collection) || !packData.isEmpty()) {
                    for (InfiniPackData infiniPackData : packData) {
                        if (!infiniPackData.getOriginDataList().isEmpty()) {
                            List<InfiniClipOriginalData> originDataList = infiniPackData.getOriginDataList();
                            if (!(originDataList instanceof Collection) || !originDataList.isEmpty()) {
                                Iterator<T> it = originDataList.iterator();
                                while (it.hasNext()) {
                                    if (((InfiniClipOriginalData) it.next()).getOriginResourcePath().length() == 0) {
                                    }
                                }
                            }
                        }
                    }
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                if (C180700fy.LIZ != 3) {
                    if (!(packData instanceof Collection) || !packData.isEmpty()) {
                        Iterator<T> it2 = packData.iterator();
                        while (it2.hasNext()) {
                            List<InfiniClipOriginalData> originDataList2 = ((InfiniPackData) it2.next()).getOriginDataList();
                            if (!(originDataList2 instanceof Collection) || !originDataList2.isEmpty()) {
                                for (InfiniClipOriginalData infiniClipOriginalData : originDataList2) {
                                    if (!NetworkUtils.LIZJ(infiniClipOriginalData.getDraftDirFilePath()) && (StringsKt__StringsKt.isBlank(infiniClipOriginalData.getDraftDirFilePath()) || !com.ss.android.ugc.tools.utils.FileUtils.LIZJ(infiniClipOriginalData.getDraftDirFilePath()))) {
                                        objectRef.element = infiniClipOriginalData.getDraftDirFilePath();
                                    }
                                }
                            }
                        }
                    }
                    json = GsonProtectorUtils.toJson(InfiniDraftGson.LIZ(), infiniProjectData);
                    if (C180700fy.LIZ == 4 || json == null) {
                        CreativeMonitorExperiment.LJII("write_infini_project_data", new ALambdaS91S1200000_9("infProjectDataJsonString is null", (String) draft, (AwemeDraft) AFLambdaS375S0000000_18.get$arr$(179), (Function1<? super EventMapBuilder, Unit>) 33));
                        throw new IllegalStateException("infProjectDataJsonString is null");
                    }
                }
                CreativeMonitorExperiment.LJII("write_infini_project_data", new ALambdaS91S1200000_9("infiniProjectData packData url is empty or not exist", (String) draft, (AwemeDraft) new ALambdaS893S0100000_9(objectRef, (Ref.ObjectRef<Creation>) 718), (Function1<? super EventMapBuilder, Unit>) 33));
                new StringBuilder();
                throw new IllegalStateException(O.C("infiniProjectData packData url is empty or not exist. clip not exist:", (String) objectRef.element));
            }
            CreativeMonitorExperiment.LJII("write_infini_project_data", new ALambdaS91S1200000_9("infiniProjectData packData is empty or fileUrl is empty", (String) draft, (AwemeDraft) AFLambdaS375S0000000_18.get$arr$(179), (Function1<? super EventMapBuilder, Unit>) 33));
            throw new IllegalStateException("infiniProjectData packData is empty or fileUrl is empty");
        }
        CreativeMonitorExperiment.LJII("write_infini_project_data", new ALambdaS91S1200000_9("infiniProjectData is null", (String) draft, (AwemeDraft) AFLambdaS375S0000000_18.get$arr$(179), (Function1<? super EventMapBuilder, Unit>) 33));
        throw new IllegalStateException("infiniProjectData is null");
        return LIZ(draft, strLIZIZ, json);
    }
}
