package dmt.av.video.clean;

import X.C0LAF;
import X.C1339120kqJ;
import X.C1FEY;
import X.C1G59;
import X.C2268221DjV;
import X.C703270RbW;
import X.InterfaceC1900670zS2;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.tools.utils.FileUtils;
import dmt.av.video.clean.CleanRecordIntermediateFileUtils;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "dmt.av.video.clean.CleanRecordIntermediateFileUtils$internalCleanInvalidIntermediateFile$1", f = "CleanRecordIntermediateFileUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class CleanRecordIntermediateFileUtils$internalCleanInvalidIntermediateFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $scene;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanRecordIntermediateFileUtils$internalCleanInvalidIntermediateFile$1(String str, Continuation<? super CleanRecordIntermediateFileUtils$internalCleanInvalidIntermediateFile$1> continuation) {
        super(2, continuation);
        this.$scene = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CleanRecordIntermediateFileUtils$internalCleanInvalidIntermediateFile$1(this.$scene, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        File[] fileArrListFiles;
        EditVideoSegment editVideoSegment;
        String videoPath;
        List<EditVideoSegment> videoList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            Lazy lazy = CleanRecordIntermediateFileUtils.LIZ;
            List<AwemeDraft> listLIZLLL = AVServiceImpl.LIZIZ().draftService().LIZLLL();
            final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
            for (AwemeDraft awemeDraft : listLIZLLL) {
                C2268221DjV.LIZ().LJJIIZ();
                String strLegacyWorkDir = DraftServiceOld.LIZ.LJIILJJIL().LIZ(awemeDraft, "CleanRecordIntermediateFileUtils").legacyWorkDir();
                EditPreviewInfo editPreviewInfoLJIIIZ = AwemeDraftExtension.LJIIIZ(awemeDraft);
                String audioPath = null;
                if (editPreviewInfoLJIIIZ != null && (videoList = editPreviewInfoLJIIIZ.getVideoList()) != null) {
                    editVideoSegment = (EditVideoSegment) CollectionsKt___CollectionsKt.firstOrNull((List) videoList);
                } else {
                    editVideoSegment = null;
                }
                if (editVideoSegment != null) {
                    videoPath = editVideoSegment.getVideoPath();
                    audioPath = editVideoSegment.getAudioPath();
                } else {
                    videoPath = null;
                }
                Intrinsics.checkNotNull(strLegacyWorkDir);
                C703270RbW c703270RbW = new C703270RbW(videoPath, audioPath, strLegacyWorkDir);
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CleanRecordIntermediateFileUtils:item: ");
                sb.append(c703270RbW);
                C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
                arrayList.add(c703270RbW);
            }
            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CleanRecordIntermediateFileUtils: get draft list size = ");
            sb2.append(arrayList.size());
            sb2.append(", elapsedTime = ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C1G59.LJIILIIL(c1339120kqJ2, StringBuilderCache.release(sb2));
            File file = new File(C1FEY.LIZ);
            final Ref.LongRef longRef = new Ref.LongRef();
            final Ref.LongRef longRef2 = new Ref.LongRef();
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles(new FileFilter() { // from class: X.0RbV
                @Override // java.io.FileFilter
                public final boolean accept(File file2) {
                    String str;
                    if (!file2.isFile()) {
                        return false;
                    }
                    Lazy lazy2 = CleanRecordIntermediateFileUtils.LIZ;
                    Intrinsics.checkNotNull(file2);
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    long j = jCurrentTimeMillis;
                    if (!StringsKt__StringsJVMKt.startsWith$default(name, "synthetise_", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(name, "-concat-v", false, 2, null) || j - file2.lastModified() <= ((Number) CleanRecordIntermediateFileUtils.LIZ.getValue()).longValue()) {
                        String name2 = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        long j2 = jCurrentTimeMillis;
                        List<C703270RbW> list = arrayList;
                        if (((StringsKt__StringsJVMKt.startsWith$default(name2, "synthetise_", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(name2, "-concat-v", false, 2, null)) && !StringsKt__StringsJVMKt.endsWith$default(name2, "-concat-a", false, 2, null)) || j2 - file2.lastModified() < 86400000) {
                            return false;
                        }
                        for (Object obj2 : list) {
                            C703270RbW c703270RbW2 = (C703270RbW) obj2;
                            String str2 = c703270RbW2.LIZ;
                            if ((str2 != null && StringsKt__StringsJVMKt.endsWith$default(str2, name2, false, 2, null)) || ((str = c703270RbW2.LIZIZ) != null && StringsKt__StringsJVMKt.endsWith$default(str, name2, false, 2, null))) {
                                if (obj2 != null) {
                                    return false;
                                }
                                C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("CleanRecordIntermediateFileUtils: invalidConcatIntermediateFileName = ");
                                sb3.append(name2);
                                C1G59.LJIILIIL(c1339120kqJ3, StringBuilderCache.release(sb3));
                            }
                        }
                        C1339120kqJ c1339120kqJ32 = C1339120kqJ.LIZIZ;
                        StringBuilder sb32 = StringBuilderCache.get();
                        sb32.append("CleanRecordIntermediateFileUtils: invalidConcatIntermediateFileName = ");
                        sb32.append(name2);
                        C1G59.LJIILIIL(c1339120kqJ32, StringBuilderCache.release(sb32));
                    }
                    return true;
                }
            })) != null) {
                for (File file2 : fileArrListFiles) {
                    long length = file2.length();
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                        longRef.element++;
                        longRef2.element += length;
                        C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("CleanRecordIntermediateFileUtils: delete file = ");
                        sb3.append(file2);
                        C1G59.LJIILIIL(c1339120kqJ3, StringBuilderCache.release(sb3));
                    }
                }
            }
            final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            C1339120kqJ c1339120kqJ4 = C1339120kqJ.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("CleanRecordIntermediateFileUtils: delete file size = ");
            sb4.append(longRef.element);
            sb4.append(", length = ");
            sb4.append(longRef2.element);
            sb4.append(", elapsedTime = ");
            sb4.append(jCurrentTimeMillis2);
            C1G59.LJIILIIL(c1339120kqJ4, StringBuilderCache.release(sb4));
            InterfaceC1900670zS2 interfaceC1900670zS2 = (InterfaceC1900670zS2) CleanRecordIntermediateFileUtils.LIZIZ.getValue();
            String sLegacyDraftDir = C1FEY.LIZJ;
            Intrinsics.checkNotNullExpressionValue(sLegacyDraftDir, "sLegacyDraftDir");
            File file3 = interfaceC1900670zS2.getFile(sLegacyDraftDir);
            final Ref.LongRef longRef3 = new Ref.LongRef();
            final Ref.LongRef longRef4 = new Ref.LongRef();
            if (file3.exists() && file3.isDirectory()) {
                File[] fileArrListFiles2 = file3.listFiles(new FileFilter() { // from class: X.0RbU
                    @Override // java.io.FileFilter
                    public final boolean accept(File file4) {
                        Object next;
                        File[] fileArrListFiles3;
                        if (file4.isDirectory()) {
                            Lazy lazy2 = CleanRecordIntermediateFileUtils.LIZ;
                            Intrinsics.checkNotNull(file4);
                            Iterator<T> it = arrayList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    String str = ((C703270RbW) next).LIZJ;
                                    String name = file4.getName();
                                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                    if (StringsKt__StringsJVMKt.endsWith$default(str, name, false, 2, null)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            if (next == null && (fileArrListFiles3 = file4.listFiles()) != null) {
                                boolean z = false;
                                boolean z2 = false;
                                boolean z3 = false;
                                for (File file5 : fileArrListFiles3) {
                                    if (Intrinsics.areEqual(file5.getName(), "data.txt")) {
                                        z = true;
                                    }
                                    String name2 = file5.getName();
                                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                    if (StringsKt__StringsJVMKt.endsWith$default(name2, "_frag_a", false, 2, null)) {
                                        z2 = true;
                                    }
                                    String name3 = file5.getName();
                                    Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                                    if (StringsKt__StringsJVMKt.endsWith$default(name3, "_frag_v", false, 2, null)) {
                                        z3 = true;
                                    }
                                }
                                if (z && z2 && !z3) {
                                    return true;
                                }
                                if (fileArrListFiles3.length == 1 && z) {
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(fileArrListFiles2, "listFiles(...)");
                for (File file4 : fileArrListFiles2) {
                    long jLIZIZ = C0LAF.LIZIZ(file4.getPath());
                    Intrinsics.checkNotNull(file4);
                    FileUtils.LJIIZILJ(file4);
                    longRef3.element++;
                    longRef4.element += jLIZIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[internalCleanInvalidIntermediateFile] : delete draft dir = ");
                    sb5.append(file4);
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb5));
                    C1339120kqJ c1339120kqJ5 = C1339120kqJ.LIZIZ;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("CleanRecordIntermediateFileUtils: delete draft dir = ");
                    sb6.append(file4);
                    C1G59.LJIILIIL(c1339120kqJ5, StringBuilderCache.release(sb6));
                }
            }
            final long jCurrentTimeMillis3 = (System.currentTimeMillis() - jCurrentTimeMillis) - jCurrentTimeMillis2;
            C1339120kqJ c1339120kqJ6 = C1339120kqJ.LIZIZ;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("CleanRecordIntermediateFileUtils: delete dir size = ");
            sb7.append(longRef3.element);
            sb7.append(", length = ");
            sb7.append(longRef4.element);
            sb7.append(",  elapsedTime = ");
            sb7.append(jCurrentTimeMillis3);
            C1G59.LJIILIIL(c1339120kqJ6, StringBuilderCache.release(sb7));
            final String str = this.$scene;
            CreativeMonitorExperiment.LJII("tool_performance_clean_record_intermediate_file", new Function1<EventMapBuilder, Unit>() { // from class: dmt.av.video.clean.CleanRecordIntermediateFileUtils$internalCleanInvalidIntermediateFile$1.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam(Scene.SCENE_SERVICE, str);
                    creativeMobEvent.appendParam("clean_delete_file_size", longRef.element);
                    creativeMobEvent.appendParam("clean_delete_file_length", longRef2.element);
                    creativeMobEvent.appendParam("clean_delete_file_time", jCurrentTimeMillis2);
                    creativeMobEvent.appendParam("clean_delete_dir_size", longRef3.element);
                    creativeMobEvent.appendParam("clean_delete_dir_length", longRef4.element);
                    creativeMobEvent.appendParam("clean_delete_dir_time", jCurrentTimeMillis3);
                    return Unit.INSTANCE;
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
